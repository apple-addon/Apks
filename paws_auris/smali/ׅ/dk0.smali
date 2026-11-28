.class public final Lׅ/dk0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final C:I

.field public static final c:Ljava/lang/String;

.field public static final С:Ljava/lang/String;

.field public static final с:Lׅ/kc0;


# instance fields
.field public A:Z

.field public final B:Lcom/auris/widget/MsgBus;

.field public H:I

.field public K:I

.field public O:Ljava/lang/Integer;

.field public P:Z

.field public X:Lׅ/c5;

.field public o:J

.field public p:Z

.field public x:Lׅ/c5;

.field public y:Ljava/lang/String;

.field public final А:Lׅ/mg1;

.field public final В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

.field public К:I

.field public Н:I

.field public О:Z

.field public Р:I

.field public Х:Z

.field public о:I

.field public р:Z

.field public у:I

.field public х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0xc

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x6

    .line 11
    :goto_0
    sput v0, Lׅ/dk0;->C:I

    .line 12
    .line 13
    const-string v0, "SELECT COUNT(folder_files._id) FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE tag_status=0 AND is_cue=0"

    .line 14
    .line 15
    sput-object v0, Lׅ/dk0;->С:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "DELETE FROM embedded_cue_handoffs WHERE EXISTS (SELECT 1 FROM folder_files AS source INNER JOIN folders AS parent ON parent._id=source.folder_id WHERE source._id=embedded_cue_handoffs.source_file_id AND source.tag_status=0 AND parent.is_cue=0)"

    .line 18
    .line 19
    sput-object v0, Lׅ/dk0;->c:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v0, Lׅ/kc0;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lׅ/dk0;->с:Lׅ/kc0;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/scanner/ScanDispatcherService;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 5
    .line 6
    const v0, 0x7f0d015b

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "RestLibrary"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lׅ/mg1;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iput-object p1, p0, Lׅ/dk0;->А:Lׅ/mg1;

    .line 30
    .line 31
    new-instance p1, Lׅ/c5;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-direct {p1, v0}, Lׅ/c5;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lׅ/dk0;->X:Lׅ/c5;

    .line 38
    .line 39
    new-instance p1, Lׅ/c5;

    .line 40
    .line 41
    invoke-direct {p1, v0}, Lׅ/c5;-><init>(I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lׅ/dk0;->x:Lׅ/c5;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public static X(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 7

    .line 1
    const-string v0, "LibraryScanner3"

    .line 2
    .line 3
    const-string v1, "forcing scan for the lyrics tags"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    sget-object v0, Lׅ/l50;->Р:Lׅ/cc0;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v0, Lׅ/l50;->о:Lkotlin/enums/EnumEntries;

    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    move-object v3, v2

    .line 38
    check-cast v3, Lׅ/l50;

    .line 39
    .line 40
    iget-boolean v3, v3, Lׅ/l50;->y:Z

    .line 41
    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string v2, ","

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const/16 v6, 0x3e

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-static/range {v1 .. v6}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "tag_status"

    .line 60
    .line 61
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-string v2, "file_type"

    .line 66
    .line 67
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const/16 v3, 0xb

    .line 72
    .line 73
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 74
    .line 75
    const-string v4, "UPDATE"

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    aput-object v4, v3, v5

    .line 79
    .line 80
    const-string v4, "folder_files"

    .line 81
    .line 82
    const/4 v5, 0x1

    .line 83
    aput-object v4, v3, v5

    .line 84
    .line 85
    const-string v4, "SET"

    .line 86
    .line 87
    const/4 v5, 0x2

    .line 88
    aput-object v4, v3, v5

    .line 89
    .line 90
    const/4 v4, 0x3

    .line 91
    aput-object v1, v3, v4

    .line 92
    .line 93
    const-string v1, "="

    .line 94
    .line 95
    const/4 v4, 0x4

    .line 96
    aput-object v1, v3, v4

    .line 97
    .line 98
    const-string v1, "0"

    .line 99
    .line 100
    const/4 v4, 0x5

    .line 101
    aput-object v1, v3, v4

    .line 102
    .line 103
    const-string v1, " WHERE"

    .line 104
    .line 105
    const/4 v4, 0x6

    .line 106
    aput-object v1, v3, v4

    .line 107
    .line 108
    const/4 v1, 0x7

    .line 109
    aput-object v2, v3, v1

    .line 110
    .line 111
    const-string v1, "IN("

    .line 112
    .line 113
    const/16 v2, 0x8

    .line 114
    .line 115
    aput-object v1, v3, v2

    .line 116
    .line 117
    const/16 v1, 0x9

    .line 118
    .line 119
    aput-object v0, v3, v1

    .line 120
    .line 121
    const-string v0, ")"

    .line 122
    .line 123
    const/16 v1, 0xa

    .line 124
    .line 125
    aput-object v0, v3, v1

    .line 126
    .line 127
    invoke-static {v3}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 143
    .line 144
    .line 145
    throw v0
.end method


# virtual methods
.method public final A(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Lׅ/zj;Lׅ/ck0;J)Lׅ/gz1;
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    sget-object v12, Lׅ/gz1;->B:Lׅ/gz1;

    .line 6
    .line 7
    sget-object v13, Lׅ/gz1;->A:Lׅ/gz1;

    .line 8
    .line 9
    sget-object v0, Lׅ/ez1;->B:Lׅ/ez1;

    .line 10
    .line 11
    sget-object v14, Lׅ/ez1;->A:Lׅ/ez1;

    .line 12
    .line 13
    sget-object v15, Lׅ/ez1;->x:Lׅ/ez1;

    .line 14
    .line 15
    sget-object v16, Lׅ/ez1;->X:Lׅ/ez1;

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v17

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v19

    .line 25
    sget-object v2, Lׅ/dk0;->С:Ljava/lang/String;

    .line 26
    .line 27
    const-string v3, "LibraryScanner3"

    .line 28
    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    invoke-static {v3, v6, v2, v4, v5}, Lׅ/l2;->x(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v7

    .line 35
    long-to-int v2, v7

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    iput-object v7, v1, Lׅ/dk0;->O:Ljava/lang/Integer;

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    invoke-virtual {v1, v7, v7}, Lׅ/dk0;->Х(II)V

    .line 44
    .line 45
    .line 46
    sget v8, Lׅ/dk0;->C:I

    .line 47
    .line 48
    const/4 v9, 0x1

    .line 49
    if-gtz v2, :cond_0

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/16 v10, 0xa

    .line 54
    .line 55
    if-ge v2, v10, :cond_1

    .line 56
    .line 57
    const/4 v8, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-static {v2, v8}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    :goto_0
    new-instance v10, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 64
    .line 65
    const/16 v11, 0x1f4

    .line 66
    .line 67
    invoke-direct {v10, v11, v7}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(IZ)V

    .line 68
    .line 69
    .line 70
    new-instance v11, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v11, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 73
    .line 74
    .line 75
    if-nez v8, :cond_2

    .line 76
    .line 77
    move-object/from16 v21, v14

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move-object/from16 v21, v0

    .line 81
    .line 82
    :goto_1
    sget v22, Lׅ/us;->В:I

    .line 83
    .line 84
    move-wide/from16 v22, v4

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    :goto_2
    const/4 v5, 0x0

    .line 88
    if-ge v4, v8, :cond_3

    .line 89
    .line 90
    move/from16 v24, v2

    .line 91
    .line 92
    :try_start_0
    new-instance v2, Lׅ/ln1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 93
    .line 94
    move-object/from16 v25, v3

    .line 95
    .line 96
    :try_start_1
    iget-object v3, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 97
    .line 98
    move-object/from16 v26, v5

    .line 99
    .line 100
    iget-object v5, v1, Lׅ/dk0;->А:Lׅ/mg1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    .line 102
    move-object/from16 v9, p4

    .line 103
    .line 104
    move/from16 v22, v8

    .line 105
    .line 106
    move-object v7, v10

    .line 107
    move-object/from16 v27, v12

    .line 108
    .line 109
    move-object/from16 v23, v13

    .line 110
    .line 111
    move-object/from16 v13, v25

    .line 112
    .line 113
    move-object/from16 v8, p3

    .line 114
    .line 115
    move-object v12, v11

    .line 116
    move-wide/from16 v10, p5

    .line 117
    .line 118
    :try_start_2
    invoke-direct/range {v2 .. v11}, Lׅ/ln1;-><init>(Landroid/content/Context;ILׅ/mg1;Landroid/database/sqlite/SQLiteDatabase;Ljava/util/concurrent/ArrayBlockingQueue;Lׅ/zj;Lׅ/ck0;J)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 125
    .line 126
    .line 127
    add-int/lit8 v4, v4, 0x1

    .line 128
    .line 129
    move-object v10, v7

    .line 130
    move-object v11, v12

    .line 131
    move-object v3, v13

    .line 132
    move/from16 v8, v22

    .line 133
    .line 134
    move-object/from16 v13, v23

    .line 135
    .line 136
    move/from16 v2, v24

    .line 137
    .line 138
    move-object/from16 v12, v27

    .line 139
    .line 140
    const/4 v7, 0x0

    .line 141
    const/4 v9, 0x1

    .line 142
    const-wide/16 v22, 0x0

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    :goto_3
    move-object v5, v0

    .line 147
    const/4 v7, 0x0

    .line 148
    goto/16 :goto_15

    .line 149
    .line 150
    :catchall_1
    move-exception v0

    .line 151
    move-object/from16 v27, v12

    .line 152
    .line 153
    move-object/from16 v23, v13

    .line 154
    .line 155
    move-object/from16 v13, v25

    .line 156
    .line 157
    :goto_4
    move-object v12, v11

    .line 158
    goto :goto_3

    .line 159
    :catchall_2
    move-exception v0

    .line 160
    move-object/from16 v27, v12

    .line 161
    .line 162
    move-object/from16 v23, v13

    .line 163
    .line 164
    move-object v13, v3

    .line 165
    goto :goto_4

    .line 166
    :cond_3
    move/from16 v24, v2

    .line 167
    .line 168
    move/from16 v22, v8

    .line 169
    .line 170
    move-object v7, v10

    .line 171
    move-object/from16 v27, v12

    .line 172
    .line 173
    move-object/from16 v23, v13

    .line 174
    .line 175
    move-object v13, v3

    .line 176
    move-object v12, v11

    .line 177
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 178
    .line 179
    const/16 v3, 0x1d

    .line 180
    .line 181
    if-lt v2, v3, :cond_4

    .line 182
    .line 183
    const/16 v2, 0x7d2

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_4
    const/16 v2, 0x3ea

    .line 187
    .line 188
    :goto_5
    sget v3, Lׅ/s41;->о:I

    .line 189
    .line 190
    const/16 v4, 0x40

    .line 191
    .line 192
    const/16 v5, 0x200

    .line 193
    .line 194
    invoke-static {v3, v4, v5}, Lcom/auris/utils/Utils;->у(III)I

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    int-to-float v4, v3

    .line 199
    const/high16 v5, 0x42800000    # 64.0f

    .line 200
    .line 201
    const/high16 v8, 0x44000000    # 512.0f

    .line 202
    .line 203
    invoke-static {v4, v5, v8}, Lcom/auris/utils/Utils;->H(FFF)F

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    const/16 v5, 0x102

    .line 208
    .line 209
    int-to-float v8, v5

    .line 210
    int-to-float v9, v2

    .line 211
    invoke-static {v4, v8, v9}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    invoke-static {v4, v5, v2}, Lcom/auris/utils/Utils;->у(III)I

    .line 220
    .line 221
    .line 222
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 223
    if-lez v22, :cond_5

    .line 224
    .line 225
    const/4 v4, 0x1

    .line 226
    goto :goto_6

    .line 227
    :cond_5
    const/4 v4, 0x0

    .line 228
    :goto_6
    const/16 v5, 0x3e8

    .line 229
    .line 230
    move/from16 p3, v4

    .line 231
    .line 232
    const/16 p5, 0x0

    .line 233
    .line 234
    const-wide/16 v4, 0x0

    .line 235
    .line 236
    const/16 v8, 0x3e8

    .line 237
    .line 238
    const/4 v9, 0x1

    .line 239
    const/4 v11, 0x0

    .line 240
    :goto_7
    if-eqz p3, :cond_17

    .line 241
    .line 242
    :try_start_3
    sget-boolean v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 243
    .line 244
    sget-boolean v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 245
    .line 246
    if-eqz v22, :cond_6

    .line 247
    .line 248
    move-object/from16 v1, v16

    .line 249
    .line 250
    const/4 v9, 0x1

    .line 251
    :goto_8
    move/from16 v25, v11

    .line 252
    .line 253
    goto/16 :goto_12

    .line 254
    .line 255
    :cond_6
    sget v10, Lׅ/s41;->о:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    .line 256
    .line 257
    move/from16 v25, v11

    .line 258
    .line 259
    :try_start_4
    new-instance v11, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v1, "scan pass="

    .line 265
    .line 266
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    const-string v1, " (lastId="

    .line 273
    .line 274
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v11, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    const-string v1, ") limit="

    .line 281
    .line 282
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v1, " memoryMb="

    .line 289
    .line 290
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v1, " MAX_MEMORY="

    .line 297
    .line 298
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-static {v13, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 309
    .line 310
    .line 311
    new-instance v1, Ljava/lang/StringBuilder;

    .line 312
    .line 313
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 314
    .line 315
    .line 316
    const-string v10, "SELECT folder_files._id, COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), folder_files.file_type, folder_files.name_without_number,  folder_files.track_number, folder_files.track_number_alt  FROM folder_files  INNER JOIN folders ON folders._id=folder_files.folder_id  WHERE folder_files._id>"

    .line 317
    .line 318
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    const-string v10, " AND tag_status=0 AND is_cue=0 ORDER BY folder_files._id LIMIT "

    .line 325
    .line 326
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    move-object/from16 v10, p1

    .line 337
    .line 338
    const/4 v11, 0x0

    .line 339
    invoke-virtual {v10, v1, v11}, Lcom/auris/audioplayer/rest/RestProvider;->х(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 340
    .line 341
    .line 342
    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 343
    if-eqz v1, :cond_10

    .line 344
    .line 345
    :try_start_5
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 346
    .line 347
    .line 348
    move-result v26

    .line 349
    if-gtz v26, :cond_7

    .line 350
    .line 351
    move/from16 v11, p5

    .line 352
    .line 353
    move/from16 v29, v2

    .line 354
    .line 355
    move/from16 v32, v3

    .line 356
    .line 357
    const/4 v2, 0x0

    .line 358
    move/from16 v3, p3

    .line 359
    .line 360
    goto/16 :goto_d

    .line 361
    .line 362
    :cond_7
    :goto_9
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 363
    .line 364
    .line 365
    move-result v26

    .line 366
    if-eqz v26, :cond_f

    .line 367
    .line 368
    const/4 v11, 0x0

    .line 369
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 370
    .line 371
    .line 372
    move-result-wide v30

    .line 373
    new-instance v29, Lׅ/bn1;

    .line 374
    .line 375
    const/4 v11, 0x1

    .line 376
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v28

    .line 380
    if-nez v28, :cond_8

    .line 381
    .line 382
    const-string v28, ""

    .line 383
    .line 384
    :cond_8
    move-object/from16 v32, v28

    .line 385
    .line 386
    const/4 v11, 0x2

    .line 387
    goto :goto_a

    .line 388
    :catchall_3
    move-exception v0

    .line 389
    move-object v2, v0

    .line 390
    move/from16 v7, v25

    .line 391
    .line 392
    goto/16 :goto_f

    .line 393
    .line 394
    :goto_a
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 395
    .line 396
    .line 397
    move-result v33

    .line 398
    const/4 v11, 0x3

    .line 399
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v34

    .line 403
    const/4 v11, 0x4

    .line 404
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 405
    .line 406
    .line 407
    move-result v35

    .line 408
    const/4 v11, 0x5

    .line 409
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 410
    .line 411
    .line 412
    move-result v36

    .line 413
    invoke-direct/range {v29 .. v36}, Lׅ/bn1;-><init>(JLjava/lang/String;ILjava/lang/String;II)V

    .line 414
    .line 415
    .line 416
    move-object/from16 v11, v29

    .line 417
    .line 418
    move/from16 v29, v2

    .line 419
    .line 420
    new-instance v2, Lׅ/rb;

    .line 421
    .line 422
    move/from16 v32, v3

    .line 423
    .line 424
    const/4 v3, 0x7

    .line 425
    invoke-direct {v2, v3}, Lׅ/rb;-><init>(I)V

    .line 426
    .line 427
    .line 428
    sget-object v3, Lׅ/kz1;->B:Lׅ/kz1;

    .line 429
    .line 430
    invoke-static {v7, v11, v2, v3}, Lׅ/lp1;->e(Ljava/util/concurrent/ArrayBlockingQueue;Lׅ/bn1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/ea1;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    if-eqz v3, :cond_a

    .line 439
    .line 440
    const/4 v11, 0x1

    .line 441
    if-eq v3, v11, :cond_a

    .line 442
    .line 443
    const/4 v11, 0x2

    .line 444
    if-eq v3, v11, :cond_a

    .line 445
    .line 446
    const/4 v11, 0x3

    .line 447
    if-ne v3, v11, :cond_9

    .line 448
    .line 449
    goto :goto_b

    .line 450
    :cond_9
    new-instance v0, Lׅ/qn;

    .line 451
    .line 452
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 453
    .line 454
    .line 455
    throw v0

    .line 456
    :cond_a
    :goto_b
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    if-eqz v2, :cond_e

    .line 461
    .line 462
    const/4 v11, 0x1

    .line 463
    if-eq v2, v11, :cond_b

    .line 464
    .line 465
    const/4 v11, 0x2

    .line 466
    if-eq v2, v11, :cond_d

    .line 467
    .line 468
    const/4 v11, 0x3

    .line 469
    if-ne v2, v11, :cond_c

    .line 470
    .line 471
    move-object/from16 v21, v16

    .line 472
    .line 473
    :cond_b
    const/4 v2, 0x0

    .line 474
    const/4 v3, 0x1

    .line 475
    goto :goto_c

    .line 476
    :cond_c
    new-instance v0, Lׅ/qn;

    .line 477
    .line 478
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 479
    .line 480
    .line 481
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 482
    :cond_d
    move/from16 v3, p5

    .line 483
    .line 484
    move-object/from16 v21, v15

    .line 485
    .line 486
    const/4 v2, 0x0

    .line 487
    goto :goto_c

    .line 488
    :cond_e
    add-int/lit8 v25, v25, 0x1

    .line 489
    .line 490
    move/from16 v2, v29

    .line 491
    .line 492
    move-wide/from16 v4, v30

    .line 493
    .line 494
    move/from16 v3, v32

    .line 495
    .line 496
    const/4 v11, 0x0

    .line 497
    goto/16 :goto_9

    .line 498
    .line 499
    :cond_f
    move/from16 v29, v2

    .line 500
    .line 501
    move/from16 v32, v3

    .line 502
    .line 503
    move/from16 v2, p3

    .line 504
    .line 505
    move/from16 v3, p5

    .line 506
    .line 507
    :goto_c
    move v11, v3

    .line 508
    move v3, v2

    .line 509
    const/4 v2, 0x1

    .line 510
    :goto_d
    :try_start_6
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 511
    .line 512
    .line 513
    goto :goto_10

    .line 514
    :catchall_4
    move-exception v0

    .line 515
    :goto_e
    move-object v5, v0

    .line 516
    move/from16 v7, v25

    .line 517
    .line 518
    goto/16 :goto_15

    .line 519
    .line 520
    :goto_f
    :try_start_7
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 521
    :catchall_5
    move-exception v0

    .line 522
    :try_start_8
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 523
    .line 524
    .line 525
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 526
    :catchall_6
    move-exception v0

    .line 527
    move-object v5, v0

    .line 528
    goto/16 :goto_15

    .line 529
    .line 530
    :cond_10
    move/from16 v29, v2

    .line 531
    .line 532
    move/from16 v32, v3

    .line 533
    .line 534
    move/from16 v3, p3

    .line 535
    .line 536
    move/from16 v11, p5

    .line 537
    .line 538
    const/4 v2, 0x0

    .line 539
    :goto_10
    if-eqz v3, :cond_16

    .line 540
    .line 541
    if-nez v2, :cond_11

    .line 542
    .line 543
    :try_start_9
    sget-object v1, Lׅ/fz1;->A:Lׅ/fz1;

    .line 544
    .line 545
    goto :goto_11

    .line 546
    :cond_11
    const/4 v1, 0x1

    .line 547
    if-gt v8, v1, :cond_12

    .line 548
    .line 549
    sget-object v1, Lׅ/fz1;->X:Lׅ/fz1;

    .line 550
    .line 551
    goto :goto_11

    .line 552
    :cond_12
    sget-object v1, Lׅ/fz1;->B:Lׅ/fz1;

    .line 553
    .line 554
    :goto_11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    if-eqz v1, :cond_15

    .line 559
    .line 560
    const/4 v2, 0x1

    .line 561
    if-eq v1, v2, :cond_14

    .line 562
    .line 563
    const/4 v2, 0x2

    .line 564
    if-ne v1, v2, :cond_13

    .line 565
    .line 566
    const-string v1, "stopping tag pagination at MAX_CYCLES with pending work left"

    .line 567
    .line 568
    invoke-static {v13, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 569
    .line 570
    .line 571
    move-object/from16 v1, p0

    .line 572
    .line 573
    move/from16 v11, v25

    .line 574
    .line 575
    move/from16 v2, v29

    .line 576
    .line 577
    move/from16 v3, v32

    .line 578
    .line 579
    const/16 p3, 0x0

    .line 580
    .line 581
    const/16 p5, 0x1

    .line 582
    .line 583
    goto/16 :goto_7

    .line 584
    .line 585
    :cond_13
    new-instance v0, Lׅ/qn;

    .line 586
    .line 587
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 588
    .line 589
    .line 590
    throw v0

    .line 591
    :cond_14
    move-object/from16 v1, p0

    .line 592
    .line 593
    move/from16 p5, v11

    .line 594
    .line 595
    move/from16 v11, v25

    .line 596
    .line 597
    move/from16 v2, v29

    .line 598
    .line 599
    move/from16 v3, v32

    .line 600
    .line 601
    const/16 p3, 0x0

    .line 602
    .line 603
    goto/16 :goto_7

    .line 604
    .line 605
    :cond_15
    add-int/lit8 v8, v8, -0x1

    .line 606
    .line 607
    add-int/lit8 v9, v9, 0x1

    .line 608
    .line 609
    :cond_16
    move-object/from16 v1, p0

    .line 610
    .line 611
    move/from16 p3, v3

    .line 612
    .line 613
    move/from16 p5, v11

    .line 614
    .line 615
    move/from16 v11, v25

    .line 616
    .line 617
    move/from16 v2, v29

    .line 618
    .line 619
    move/from16 v3, v32

    .line 620
    .line 621
    goto/16 :goto_7

    .line 622
    .line 623
    :catchall_7
    move-exception v0

    .line 624
    move/from16 v25, v11

    .line 625
    .line 626
    goto :goto_e

    .line 627
    :cond_17
    move/from16 v9, p5

    .line 628
    .line 629
    move-object/from16 v1, v21

    .line 630
    .line 631
    goto/16 :goto_8

    .line 632
    .line 633
    :goto_12
    if-ne v1, v0, :cond_1d

    .line 634
    .line 635
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    const/4 v3, 0x0

    .line 640
    :goto_13
    if-ge v3, v2, :cond_1c

    .line 641
    .line 642
    sget-object v4, Lׅ/bn1;->X:Lׅ/bn1;

    .line 643
    .line 644
    new-instance v5, Lׅ/rb;

    .line 645
    .line 646
    const/16 v8, 0x8

    .line 647
    .line 648
    invoke-direct {v5, v8}, Lׅ/rb;-><init>(I)V

    .line 649
    .line 650
    .line 651
    sget-object v8, Lׅ/lz1;->B:Lׅ/lz1;

    .line 652
    .line 653
    invoke-static {v7, v4, v5, v8}, Lׅ/lp1;->e(Ljava/util/concurrent/ArrayBlockingQueue;Lׅ/bn1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/ea1;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 658
    .line 659
    .line 660
    move-result v4

    .line 661
    if-eqz v4, :cond_1b

    .line 662
    .line 663
    const/4 v11, 0x1

    .line 664
    if-eq v4, v11, :cond_18

    .line 665
    .line 666
    const/4 v11, 0x2

    .line 667
    if-eq v4, v11, :cond_1a

    .line 668
    .line 669
    const/4 v5, 0x3

    .line 670
    if-ne v4, v5, :cond_19

    .line 671
    .line 672
    :cond_18
    move-object/from16 v1, v16

    .line 673
    .line 674
    const/4 v9, 0x1

    .line 675
    goto :goto_14

    .line 676
    :cond_19
    new-instance v0, Lׅ/qn;

    .line 677
    .line 678
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 679
    .line 680
    .line 681
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 682
    :cond_1a
    move-object v1, v15

    .line 683
    goto :goto_14

    .line 684
    :cond_1b
    const/4 v5, 0x3

    .line 685
    const/4 v11, 0x2

    .line 686
    add-int/lit8 v3, v3, 0x1

    .line 687
    .line 688
    goto :goto_13

    .line 689
    :cond_1c
    :goto_14
    if-ne v1, v0, :cond_1d

    .line 690
    .line 691
    move-object v1, v14

    .line 692
    :cond_1d
    move/from16 v11, v25

    .line 693
    .line 694
    const/4 v5, 0x0

    .line 695
    goto :goto_16

    .line 696
    :goto_15
    instance-of v0, v5, Ljava/lang/InterruptedException;

    .line 697
    .line 698
    if-eqz v0, :cond_1e

    .line 699
    .line 700
    move-object/from16 v16, v15

    .line 701
    .line 702
    :cond_1e
    move v11, v7

    .line 703
    move-object/from16 v1, v16

    .line 704
    .line 705
    const/4 v9, 0x1

    .line 706
    :goto_16
    new-instance v2, Lׅ/yf0;

    .line 707
    .line 708
    invoke-direct {v2, v6, v12}, Lׅ/yf0;-><init>(Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;)V

    .line 709
    .line 710
    .line 711
    sget-object v3, Lׅ/dk0;->с:Lׅ/kc0;

    .line 712
    .line 713
    new-instance v4, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 714
    .line 715
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 716
    .line 717
    .line 718
    if-ne v1, v15, :cond_1f

    .line 719
    .line 720
    const/4 v7, 0x1

    .line 721
    goto :goto_17

    .line 722
    :cond_1f
    const/4 v7, 0x0

    .line 723
    :goto_17
    iput-boolean v7, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 724
    .line 725
    new-instance v35, Ljava/util/HashMap;

    .line 726
    .line 727
    invoke-direct/range {v35 .. v35}, Ljava/util/HashMap;-><init>()V

    .line 728
    .line 729
    .line 730
    if-eqz v5, :cond_20

    .line 731
    .line 732
    instance-of v0, v5, Ljava/lang/Exception;

    .line 733
    .line 734
    if-nez v0, :cond_20

    .line 735
    .line 736
    const/4 v7, 0x1

    .line 737
    goto :goto_18

    .line 738
    :cond_20
    const/4 v7, 0x0

    .line 739
    :goto_18
    :try_start_a
    invoke-static {v2, v4}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 740
    .line 741
    .line 742
    if-ne v1, v14, :cond_21

    .line 743
    .line 744
    const/4 v0, 0x1

    .line 745
    goto :goto_19

    .line 746
    :cond_21
    const/4 v0, 0x0

    .line 747
    :goto_19
    if-eqz v0, :cond_23

    .line 748
    .line 749
    iget-boolean v1, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 750
    .line 751
    if-nez v1, :cond_23

    .line 752
    .line 753
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 754
    .line 755
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 756
    .line 757
    if-eqz v1, :cond_22

    .line 758
    .line 759
    goto :goto_1c

    .line 760
    :cond_22
    const/4 v1, 0x0

    .line 761
    goto :goto_1d

    .line 762
    :goto_1a
    move-object v1, v2

    .line 763
    move-object v3, v4

    .line 764
    :goto_1b
    move-object/from16 v2, p0

    .line 765
    .line 766
    goto/16 :goto_3d

    .line 767
    .line 768
    :catchall_8
    move-exception v0

    .line 769
    goto :goto_1a

    .line 770
    :cond_23
    :goto_1c
    const/4 v1, 0x1

    .line 771
    :goto_1d
    if-eqz v0, :cond_27

    .line 772
    .line 773
    if-nez v1, :cond_27

    .line 774
    .line 775
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    move v8, v9

    .line 780
    move v9, v1

    .line 781
    const/4 v1, 0x0

    .line 782
    :cond_24
    :goto_1e
    if-ge v1, v0, :cond_28

    .line 783
    .line 784
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v10

    .line 788
    add-int/lit8 v1, v1, 0x1

    .line 789
    .line 790
    invoke-static {v2, v4}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 791
    .line 792
    .line 793
    iget-boolean v14, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 794
    .line 795
    if-eqz v14, :cond_25

    .line 796
    .line 797
    :goto_1f
    const/4 v9, 0x1

    .line 798
    goto :goto_20

    .line 799
    :cond_25
    invoke-virtual {v3, v10}, Lׅ/kc0;->A(Ljava/lang/Object;)Lׅ/ii0;

    .line 800
    .line 801
    .line 802
    move-result-object v10

    .line 803
    iget-boolean v14, v10, Lׅ/ii0;->B:Z

    .line 804
    .line 805
    if-eqz v14, :cond_26

    .line 806
    .line 807
    const/4 v14, 0x1

    .line 808
    iput-boolean v14, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 809
    .line 810
    goto :goto_1f

    .line 811
    :cond_26
    iget-boolean v10, v10, Lׅ/ii0;->В:Z

    .line 812
    .line 813
    if-eqz v10, :cond_24

    .line 814
    .line 815
    const/4 v8, 0x1

    .line 816
    const/4 v9, 0x1

    .line 817
    goto :goto_1e

    .line 818
    :cond_27
    move v8, v9

    .line 819
    move v9, v1

    .line 820
    :cond_28
    :goto_20
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 821
    .line 822
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 823
    .line 824
    if-eqz v0, :cond_29

    .line 825
    .line 826
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 827
    .line 828
    .line 829
    move-result v0

    .line 830
    if-nez v0, :cond_29

    .line 831
    .line 832
    const/4 v8, 0x1

    .line 833
    :cond_29
    if-eqz v9, :cond_2f

    .line 834
    .line 835
    new-instance v0, Ljava/util/ArrayList;

    .line 836
    .line 837
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 841
    .line 842
    .line 843
    move-result v1

    .line 844
    const/4 v9, 0x0

    .line 845
    :cond_2a
    :goto_21
    if-ge v9, v1, :cond_2b

    .line 846
    .line 847
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v10

    .line 851
    add-int/lit8 v9, v9, 0x1

    .line 852
    .line 853
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 854
    .line 855
    .line 856
    move-object v14, v10

    .line 857
    check-cast v14, Lׅ/ln1;

    .line 858
    .line 859
    invoke-virtual {v14}, Ljava/lang/Thread;->isAlive()Z

    .line 860
    .line 861
    .line 862
    move-result v14

    .line 863
    if-eqz v14, :cond_2a

    .line 864
    .line 865
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 866
    .line 867
    .line 868
    goto :goto_21

    .line 869
    :cond_2b
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 870
    .line 871
    .line 872
    move-result v1

    .line 873
    const/4 v9, 0x0

    .line 874
    :goto_22
    if-ge v9, v1, :cond_2c

    .line 875
    .line 876
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v10

    .line 880
    add-int/lit8 v9, v9, 0x1

    .line 881
    .line 882
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 883
    .line 884
    .line 885
    move-object v14, v10

    .line 886
    check-cast v14, Lׅ/ln1;

    .line 887
    .line 888
    const/4 v15, 0x1

    .line 889
    iput-boolean v15, v14, Lׅ/ln1;->p:Z

    .line 890
    .line 891
    check-cast v10, Lׅ/ln1;

    .line 892
    .line 893
    invoke-virtual {v10}, Ljava/lang/Thread;->interrupt()V

    .line 894
    .line 895
    .line 896
    goto :goto_22

    .line 897
    :cond_2c
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 898
    .line 899
    .line 900
    move-result v0

    .line 901
    move v9, v8

    .line 902
    const/4 v1, 0x0

    .line 903
    :cond_2d
    :goto_23
    if-ge v1, v0, :cond_30

    .line 904
    .line 905
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v8

    .line 909
    add-int/lit8 v1, v1, 0x1

    .line 910
    .line 911
    invoke-static {v2, v4}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 912
    .line 913
    .line 914
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 915
    .line 916
    .line 917
    move-object v10, v8

    .line 918
    check-cast v10, Lׅ/ln1;

    .line 919
    .line 920
    invoke-virtual {v10}, Ljava/lang/Thread;->isAlive()Z

    .line 921
    .line 922
    .line 923
    move-result v10

    .line 924
    if-eqz v10, :cond_2d

    .line 925
    .line 926
    invoke-virtual {v3, v8}, Lׅ/kc0;->A(Ljava/lang/Object;)Lׅ/ii0;

    .line 927
    .line 928
    .line 929
    move-result-object v8

    .line 930
    iget-boolean v10, v8, Lׅ/ii0;->B:Z

    .line 931
    .line 932
    if-eqz v10, :cond_2e

    .line 933
    .line 934
    const/4 v14, 0x1

    .line 935
    iput-boolean v14, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 936
    .line 937
    :cond_2e
    iget-boolean v8, v8, Lׅ/ii0;->В:Z

    .line 938
    .line 939
    if-eqz v8, :cond_2d

    .line 940
    .line 941
    const/4 v9, 0x1

    .line 942
    goto :goto_23

    .line 943
    :cond_2f
    move v9, v8

    .line 944
    :cond_30
    new-instance v0, Ljava/util/ArrayList;

    .line 945
    .line 946
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 947
    .line 948
    .line 949
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 950
    .line 951
    .line 952
    move-result v1

    .line 953
    const/4 v8, 0x0

    .line 954
    :cond_31
    :goto_24
    if-ge v8, v1, :cond_32

    .line 955
    .line 956
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 957
    .line 958
    .line 959
    move-result-object v10

    .line 960
    add-int/lit8 v8, v8, 0x1

    .line 961
    .line 962
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 963
    .line 964
    .line 965
    move-object v14, v10

    .line 966
    check-cast v14, Lׅ/ln1;

    .line 967
    .line 968
    invoke-virtual {v14}, Ljava/lang/Thread;->isAlive()Z

    .line 969
    .line 970
    .line 971
    move-result v14

    .line 972
    if-nez v14, :cond_31

    .line 973
    .line 974
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 975
    .line 976
    .line 977
    goto :goto_24

    .line 978
    :cond_32
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 979
    .line 980
    .line 981
    move-result v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 982
    const-string v8, "Count overflow has happened."

    .line 983
    .line 984
    if-eqz v1, :cond_33

    .line 985
    .line 986
    const/4 v10, 0x0

    .line 987
    goto :goto_26

    .line 988
    :cond_33
    :try_start_b
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 989
    .line 990
    .line 991
    move-result v1

    .line 992
    const/4 v10, 0x0

    .line 993
    const/4 v14, 0x0

    .line 994
    :cond_34
    :goto_25
    if-ge v14, v1, :cond_36

    .line 995
    .line 996
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v15

    .line 1000
    add-int/lit8 v14, v14, 0x1

    .line 1001
    .line 1002
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1003
    .line 1004
    .line 1005
    check-cast v15, Lׅ/ln1;

    .line 1006
    .line 1007
    iget-object v15, v15, Lׅ/ln1;->P:Ljava/lang/Exception;

    .line 1008
    .line 1009
    if-eqz v15, :cond_34

    .line 1010
    .line 1011
    add-int/lit8 v10, v10, 0x1

    .line 1012
    .line 1013
    if-ltz v10, :cond_35

    .line 1014
    .line 1015
    goto :goto_25

    .line 1016
    :cond_35
    new-instance v0, Ljava/lang/ArithmeticException;

    .line 1017
    .line 1018
    invoke-direct {v0, v8}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 1019
    .line 1020
    .line 1021
    throw v0

    .line 1022
    :cond_36
    :goto_26
    if-lez v10, :cond_37

    .line 1023
    .line 1024
    const/4 v9, 0x1

    .line 1025
    :cond_37
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1026
    .line 1027
    .line 1028
    move-result v1

    .line 1029
    if-eqz v1, :cond_38

    .line 1030
    .line 1031
    const/4 v10, 0x0

    .line 1032
    goto :goto_28

    .line 1033
    :cond_38
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 1034
    .line 1035
    .line 1036
    move-result v1

    .line 1037
    const/4 v10, 0x0

    .line 1038
    const/4 v14, 0x0

    .line 1039
    :cond_39
    :goto_27
    if-ge v14, v1, :cond_3b

    .line 1040
    .line 1041
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v15

    .line 1045
    add-int/lit8 v14, v14, 0x1

    .line 1046
    .line 1047
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1048
    .line 1049
    .line 1050
    check-cast v15, Lׅ/ln1;

    .line 1051
    .line 1052
    invoke-virtual {v15}, Ljava/lang/Thread;->isAlive()Z

    .line 1053
    .line 1054
    .line 1055
    move-result v15

    .line 1056
    if-eqz v15, :cond_39

    .line 1057
    .line 1058
    add-int/lit8 v10, v10, 0x1

    .line 1059
    .line 1060
    if-ltz v10, :cond_3a

    .line 1061
    .line 1062
    goto :goto_27

    .line 1063
    :cond_3a
    new-instance v0, Ljava/lang/ArithmeticException;

    .line 1064
    .line 1065
    invoke-direct {v0, v8}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 1066
    .line 1067
    .line 1068
    throw v0

    .line 1069
    :cond_3b
    :goto_28
    if-lez v10, :cond_3c

    .line 1070
    .line 1071
    const/4 v9, 0x1

    .line 1072
    :cond_3c
    iget-object v1, v2, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1073
    .line 1074
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 1075
    .line 1076
    const-string v8, "PRAGMA synchronous=0"

    .line 1077
    .line 1078
    invoke-static {v1, v13, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 1079
    .line 1080
    .line 1081
    invoke-static {v2, v4}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1082
    .line 1083
    .line 1084
    iget-boolean v1, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 1085
    .line 1086
    if-nez v1, :cond_40

    .line 1087
    .line 1088
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1089
    .line 1090
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1091
    .line 1092
    if-nez v1, :cond_40

    .line 1093
    .line 1094
    if-nez v7, :cond_40

    .line 1095
    .line 1096
    new-instance v1, Ljava/util/ArrayList;

    .line 1097
    .line 1098
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1102
    .line 1103
    .line 1104
    move-result v7

    .line 1105
    const/4 v8, 0x0

    .line 1106
    :cond_3d
    :goto_29
    if-ge v8, v7, :cond_3f

    .line 1107
    .line 1108
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v10

    .line 1112
    add-int/lit8 v8, v8, 0x1

    .line 1113
    .line 1114
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1115
    .line 1116
    .line 1117
    move-object v14, v10

    .line 1118
    check-cast v14, Lׅ/ln1;

    .line 1119
    .line 1120
    iget-object v14, v14, Lׅ/ln1;->P:Ljava/lang/Exception;

    .line 1121
    .line 1122
    if-nez v14, :cond_3e

    .line 1123
    .line 1124
    const/4 v14, 0x1

    .line 1125
    goto :goto_2a

    .line 1126
    :cond_3e
    const/4 v14, 0x0

    .line 1127
    :goto_2a
    if-eqz v14, :cond_3d

    .line 1128
    .line 1129
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1130
    .line 1131
    .line 1132
    goto :goto_29

    .line 1133
    :cond_3f
    :goto_2b
    move-object/from16 v30, v1

    .line 1134
    .line 1135
    goto :goto_2c

    .line 1136
    :cond_40
    sget-object v1, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 1137
    .line 1138
    goto :goto_2b

    .line 1139
    :goto_2c
    invoke-interface/range {v30 .. v30}, Ljava/util/Collection;->isEmpty()Z

    .line 1140
    .line 1141
    .line 1142
    move-result v0

    .line 1143
    if-nez v0, :cond_46

    .line 1144
    .line 1145
    new-instance v33, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 1146
    .line 1147
    invoke-direct/range {v33 .. v33}, Ljava/lang/Object;-><init>()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 1148
    .line 1149
    .line 1150
    :try_start_c
    new-instance v29, Lׅ/jz1;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_b

    .line 1151
    .line 1152
    move-object/from16 v32, v2

    .line 1153
    .line 1154
    move-object/from16 v34, v3

    .line 1155
    .line 1156
    move-object/from16 v31, v4

    .line 1157
    .line 1158
    :try_start_d
    invoke-direct/range {v29 .. v35}, Lׅ/jz1;-><init>(Ljava/util/List;Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/kc0;Ljava/util/HashMap;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 1159
    .line 1160
    .line 1161
    move-object/from16 v0, v29

    .line 1162
    .line 1163
    move-object/from16 v3, v31

    .line 1164
    .line 1165
    move-object/from16 v1, v32

    .line 1166
    .line 1167
    move-object/from16 v2, v34

    .line 1168
    .line 1169
    move-object/from16 v4, v35

    .line 1170
    .line 1171
    :try_start_e
    invoke-virtual {v1, v0}, Lׅ/yf0;->р(Lׅ/jz1;)Lׅ/l32;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 1175
    move-object v7, v0

    .line 1176
    const/4 v0, 0x0

    .line 1177
    goto :goto_2f

    .line 1178
    :catchall_9
    move-exception v0

    .line 1179
    goto :goto_2e

    .line 1180
    :catchall_a
    move-exception v0

    .line 1181
    move-object/from16 v3, v31

    .line 1182
    .line 1183
    move-object/from16 v1, v32

    .line 1184
    .line 1185
    move-object/from16 v2, v34

    .line 1186
    .line 1187
    :goto_2d
    move-object/from16 v4, v35

    .line 1188
    .line 1189
    goto :goto_2e

    .line 1190
    :catchall_b
    move-exception v0

    .line 1191
    move-object v1, v2

    .line 1192
    move-object v2, v3

    .line 1193
    move-object v3, v4

    .line 1194
    goto :goto_2d

    .line 1195
    :goto_2e
    const/4 v7, 0x0

    .line 1196
    :goto_2f
    if-eqz v0, :cond_42

    .line 1197
    .line 1198
    if-eqz v5, :cond_41

    .line 1199
    .line 1200
    :try_start_f
    invoke-static {v5, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 1201
    .line 1202
    .line 1203
    goto :goto_30

    .line 1204
    :catchall_c
    move-exception v0

    .line 1205
    goto/16 :goto_1b

    .line 1206
    .line 1207
    :cond_41
    move-object v5, v0

    .line 1208
    :goto_30
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 1209
    .line 1210
    .line 1211
    const/4 v7, 0x0

    .line 1212
    const/4 v9, 0x1

    .line 1213
    const/4 v14, 0x1

    .line 1214
    goto :goto_33

    .line 1215
    :cond_42
    if-eqz v7, :cond_44

    .line 1216
    .line 1217
    iget-boolean v0, v7, Lׅ/l32;->B:Z

    .line 1218
    .line 1219
    const/4 v14, 0x1

    .line 1220
    if-ne v0, v14, :cond_43

    .line 1221
    .line 1222
    const/4 v7, 0x1

    .line 1223
    goto :goto_32

    .line 1224
    :cond_43
    :goto_31
    const/4 v7, 0x0

    .line 1225
    goto :goto_32

    .line 1226
    :cond_44
    const/4 v14, 0x1

    .line 1227
    goto :goto_31

    .line 1228
    :goto_32
    if-nez v7, :cond_45

    .line 1229
    .line 1230
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 1231
    .line 1232
    .line 1233
    const/4 v7, 0x0

    .line 1234
    const/4 v9, 0x1

    .line 1235
    goto :goto_33

    .line 1236
    :cond_45
    const/4 v7, 0x1

    .line 1237
    goto :goto_33

    .line 1238
    :cond_46
    move-object v1, v2

    .line 1239
    move-object v2, v3

    .line 1240
    move-object v3, v4

    .line 1241
    move-object/from16 v4, v35

    .line 1242
    .line 1243
    const/4 v14, 0x1

    .line 1244
    const/4 v7, 0x0

    .line 1245
    :goto_33
    invoke-static {v1, v3}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1246
    .line 1247
    .line 1248
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1249
    .line 1250
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1251
    .line 1252
    if-eqz v0, :cond_47

    .line 1253
    .line 1254
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1255
    .line 1256
    .line 1257
    move-result v0

    .line 1258
    if-nez v0, :cond_47

    .line 1259
    .line 1260
    const/4 v9, 0x1

    .line 1261
    :cond_47
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 1262
    .line 1263
    .line 1264
    move-result v0

    .line 1265
    move v10, v9

    .line 1266
    const/4 v8, 0x0

    .line 1267
    const/4 v9, 0x0

    .line 1268
    :cond_48
    :goto_34
    if-ge v9, v0, :cond_4e

    .line 1269
    .line 1270
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v15

    .line 1274
    add-int/lit8 v9, v9, 0x1

    .line 1275
    .line 1276
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1277
    .line 1278
    .line 1279
    move-object/from16 v16, v15

    .line 1280
    .line 1281
    check-cast v16, Lׅ/ln1;

    .line 1282
    .line 1283
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Thread;->isAlive()Z

    .line 1284
    .line 1285
    .line 1286
    move-result v16

    .line 1287
    if-nez v16, :cond_48

    .line 1288
    .line 1289
    if-eqz v7, :cond_49

    .line 1290
    .line 1291
    invoke-virtual {v4, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v16

    .line 1295
    check-cast v16, Ljava/lang/Integer;

    .line 1296
    .line 1297
    if-eqz v16, :cond_49

    .line 1298
    .line 1299
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 1300
    .line 1301
    .line 1302
    move-result v16

    .line 1303
    move/from16 v14, v16

    .line 1304
    .line 1305
    goto :goto_35

    .line 1306
    :cond_49
    const/4 v14, 0x0

    .line 1307
    :goto_35
    invoke-virtual {v2, v14, v15}, Lׅ/kc0;->А(ILjava/lang/Object;)Lׅ/jb2;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v14

    .line 1311
    move/from16 p1, v0

    .line 1312
    .line 1313
    iget-boolean v0, v14, Lׅ/jb2;->В:Z

    .line 1314
    .line 1315
    if-nez v0, :cond_4d

    .line 1316
    .line 1317
    check-cast v15, Lׅ/ln1;

    .line 1318
    .line 1319
    invoke-virtual {v15}, Ljava/lang/Thread;->isAlive()Z

    .line 1320
    .line 1321
    .line 1322
    move-result v0

    .line 1323
    if-eqz v0, :cond_4a

    .line 1324
    .line 1325
    const/4 v10, 0x1

    .line 1326
    :cond_4a
    iget-object v0, v14, Lׅ/jb2;->А:Ljava/lang/Exception;

    .line 1327
    .line 1328
    if-eqz v0, :cond_4c

    .line 1329
    .line 1330
    if-eqz v5, :cond_4b

    .line 1331
    .line 1332
    invoke-static {v5, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 1333
    .line 1334
    .line 1335
    goto :goto_36

    .line 1336
    :cond_4b
    move-object v5, v0

    .line 1337
    :cond_4c
    :goto_36
    move/from16 v0, p1

    .line 1338
    .line 1339
    const/4 v14, 0x1

    .line 1340
    goto :goto_34

    .line 1341
    :cond_4d
    iget v0, v14, Lׅ/jb2;->B:I

    .line 1342
    .line 1343
    add-int/2addr v8, v0

    .line 1344
    iget-object v0, v14, Lׅ/jb2;->А:Ljava/lang/Exception;

    .line 1345
    .line 1346
    if-eqz v0, :cond_4c

    .line 1347
    .line 1348
    if-eqz v5, :cond_4b

    .line 1349
    .line 1350
    invoke-static {v5, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    .line 1351
    .line 1352
    .line 1353
    goto :goto_36

    .line 1354
    :cond_4e
    invoke-static {v1, v3}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1355
    .line 1356
    .line 1357
    iget-boolean v0, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 1358
    .line 1359
    if-eqz v0, :cond_4f

    .line 1360
    .line 1361
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1362
    .line 1363
    .line 1364
    move-result v0

    .line 1365
    if-nez v0, :cond_4f

    .line 1366
    .line 1367
    const/4 v9, 0x1

    .line 1368
    goto :goto_37

    .line 1369
    :cond_4f
    move v9, v10

    .line 1370
    :goto_37
    sget v0, Lׅ/us;->В:I

    .line 1371
    .line 1372
    invoke-static {v1, v3}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1373
    .line 1374
    .line 1375
    iget-boolean v0, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 1376
    .line 1377
    if-eqz v0, :cond_50

    .line 1378
    .line 1379
    move-object/from16 v0, v23

    .line 1380
    .line 1381
    :goto_38
    move-object/from16 v2, p0

    .line 1382
    .line 1383
    goto :goto_39

    .line 1384
    :cond_50
    move-object/from16 v0, v27

    .line 1385
    .line 1386
    goto :goto_38

    .line 1387
    :goto_39
    iget v1, v2, Lׅ/dk0;->Р:I

    .line 1388
    .line 1389
    add-int/2addr v1, v8

    .line 1390
    iput v1, v2, Lׅ/dk0;->Р:I

    .line 1391
    .line 1392
    if-nez v5, :cond_56

    .line 1393
    .line 1394
    move-object/from16 v1, v23

    .line 1395
    .line 1396
    if-ne v0, v1, :cond_51

    .line 1397
    .line 1398
    return-object v1

    .line 1399
    :cond_51
    move/from16 v1, v24

    .line 1400
    .line 1401
    if-nez v9, :cond_52

    .line 1402
    .line 1403
    if-eq v11, v1, :cond_52

    .line 1404
    .line 1405
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1406
    .line 1407
    const-string v3, "filesProcessed="

    .line 1408
    .line 1409
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1410
    .line 1411
    .line 1412
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1413
    .line 1414
    .line 1415
    const-string v3, " != totalFilesCount="

    .line 1416
    .line 1417
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1418
    .line 1419
    .line 1420
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1421
    .line 1422
    .line 1423
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v0

    .line 1427
    invoke-static {v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1428
    .line 1429
    .line 1430
    goto :goto_3a

    .line 1431
    :cond_52
    if-eqz v9, :cond_53

    .line 1432
    .line 1433
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1434
    .line 1435
    const-string v3, "incomplete tag input accepted="

    .line 1436
    .line 1437
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1438
    .line 1439
    .line 1440
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1441
    .line 1442
    .line 1443
    const-string v3, " initial="

    .line 1444
    .line 1445
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1446
    .line 1447
    .line 1448
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1449
    .line 1450
    .line 1451
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v0

    .line 1455
    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1456
    .line 1457
    .line 1458
    :cond_53
    :goto_3a
    if-eqz v9, :cond_54

    .line 1459
    .line 1460
    sget-object v0, Lׅ/dk0;->С:Ljava/lang/String;

    .line 1461
    .line 1462
    const-wide/16 v3, 0x0

    .line 1463
    .line 1464
    invoke-static {v13, v6, v0, v3, v4}, Lׅ/l2;->x(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 1465
    .line 1466
    .line 1467
    move-result-wide v3

    .line 1468
    long-to-int v0, v3

    .line 1469
    sub-int v0, v1, v0

    .line 1470
    .line 1471
    const/4 v11, 0x0

    .line 1472
    invoke-static {v0, v11, v1}, Lkotlin/text/CharsKt;->А(III)I

    .line 1473
    .line 1474
    .line 1475
    move-result v0

    .line 1476
    :goto_3b
    move-object/from16 v9, p4

    .line 1477
    .line 1478
    goto :goto_3c

    .line 1479
    :cond_54
    const/4 v11, 0x0

    .line 1480
    move v0, v1

    .line 1481
    goto :goto_3b

    .line 1482
    :goto_3c
    iput v0, v9, Lׅ/ck0;->В:I

    .line 1483
    .line 1484
    invoke-virtual {v2, v0, v11}, Lׅ/dk0;->Х(II)V

    .line 1485
    .line 1486
    .line 1487
    if-lez v1, :cond_55

    .line 1488
    .line 1489
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1490
    .line 1491
    .line 1492
    move-result-wide v3

    .line 1493
    sub-long v3, v3, v19

    .line 1494
    .line 1495
    int-to-float v0, v1

    .line 1496
    long-to-float v5, v3

    .line 1497
    div-float v6, v0, v5

    .line 1498
    .line 1499
    const v7, 0x461c4000    # 10000.0f

    .line 1500
    .line 1501
    .line 1502
    mul-float v6, v6, v7

    .line 1503
    .line 1504
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 1505
    .line 1506
    .line 1507
    move-result v6

    .line 1508
    int-to-float v6, v6

    .line 1509
    const/high16 v7, 0x41200000    # 10.0f

    .line 1510
    .line 1511
    div-float/2addr v6, v7

    .line 1512
    div-float/2addr v5, v0

    .line 1513
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1514
    .line 1515
    const-string v7, "Scanned and committed tags in "

    .line 1516
    .line 1517
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1518
    .line 1519
    .line 1520
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1521
    .line 1522
    .line 1523
    const-string v3, "ms, files per sec "

    .line 1524
    .line 1525
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1526
    .line 1527
    .line 1528
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 1529
    .line 1530
    .line 1531
    const-string v3, ", "

    .line 1532
    .line 1533
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1534
    .line 1535
    .line 1536
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 1537
    .line 1538
    .line 1539
    const-string v3, "ms per file"

    .line 1540
    .line 1541
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1542
    .line 1543
    .line 1544
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v0

    .line 1548
    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1549
    .line 1550
    .line 1551
    :cond_55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1552
    .line 1553
    .line 1554
    move-result-wide v3

    .line 1555
    sub-long v3, v3, v17

    .line 1556
    .line 1557
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1558
    .line 1559
    const-string v5, "Processed files in="

    .line 1560
    .line 1561
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1562
    .line 1563
    .line 1564
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1565
    .line 1566
    .line 1567
    const-string v3, "ms files="

    .line 1568
    .line 1569
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1570
    .line 1571
    .line 1572
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1573
    .line 1574
    .line 1575
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1576
    .line 1577
    .line 1578
    move-result-object v0

    .line 1579
    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1580
    .line 1581
    .line 1582
    return-object v27

    .line 1583
    :cond_56
    throw v5

    .line 1584
    :goto_3d
    invoke-static {v1, v3}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1585
    .line 1586
    .line 1587
    iget-boolean v4, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 1588
    .line 1589
    if-eqz v4, :cond_57

    .line 1590
    .line 1591
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1592
    .line 1593
    .line 1594
    move-result v4

    .line 1595
    :cond_57
    sget v4, Lׅ/us;->В:I

    .line 1596
    .line 1597
    invoke-static {v1, v3}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 1598
    .line 1599
    .line 1600
    throw v0
.end method

.method public final B(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/dk0;->А:Lׅ/mg1;

    .line 2
    .line 3
    const-string v1, "LibraryScanner3"

    .line 4
    .line 5
    const-string v2, "erasing tag info"

    .line 6
    .line 7
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    new-instance v1, Landroid/content/ContentValues;

    .line 14
    .line 15
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/content/ContentValues;->clear()V

    .line 19
    .line 20
    .line 21
    const-string v2, "updated_at"

    .line 22
    .line 23
    const-wide/16 v3, -0x1

    .line 24
    .line 25
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 30
    .line 31
    .line 32
    const-string v2, "is_cue>=1"

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/dk0;->y:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    const-string v2, "is_cue>=1 AND path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 40
    .line 41
    filled-new-array {v3}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    move-object v3, v4

    .line 49
    :goto_0
    invoke-virtual {v0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v5}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {p1, v5, v1, v2, v3}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/ContentValues;->clear()V

    .line 61
    .line 62
    .line 63
    const-string v2, "tag_status"

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v1, v2, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 71
    .line 72
    .line 73
    iget-object v2, p0, Lׅ/dk0;->y:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    const-string v2, "cue_folder_id"

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    const-string v2, "cached_lyrics_id"

    .line 83
    .line 84
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v2, "cached_lyrics_loading_started_at"

    .line 92
    .line 93
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v2, p0, Lׅ/dk0;->y:Ljava/lang/String;

    .line 101
    .line 102
    if-eqz v2, :cond_2

    .line 103
    .line 104
    const-string v4, " AND file_path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 105
    .line 106
    :cond_2
    invoke-virtual {v0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {p1, v2, v1, v4, v3}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lׅ/dk0;->y:Ljava/lang/String;

    .line 118
    .line 119
    if-nez p1, :cond_3

    .line 120
    .line 121
    const-string p1, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id IS NOT NULL AND cue_folder_id NOT IN (SELECT virtual_folder_id FROM cue_parse_states WHERE state=0 AND virtual_folder_id IS NOT NULL)"

    .line 122
    .line 123
    invoke-virtual {p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_3
    invoke-virtual {v0}, Lׅ/mg1;->getLyrics()Lׅ/ji1;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {p2}, Lׅ/ji1;->t1(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :goto_1
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 144
    .line 145
    .line 146
    throw p1
.end method

.method public final А(Landroid/content/Intent;)V
    .locals 56

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "trackContentChanged"

    .line 6
    .line 7
    const-string v4, "data_changed_flags"

    .line 8
    .line 9
    const-string v5, "com.auris.audioplayer.ACTION_FAST_TAGS_SCAN_FINISHED"

    .line 10
    .line 11
    const-string v6, "com.auris.audioplayer.ACTION_TAGS_SCAN_FINISHED"

    .line 12
    .line 13
    const-string v7, " tracksChanged=>"

    .line 14
    .line 15
    const-string v8, " lrcFilesTagsChanged="

    .line 16
    .line 17
    const-string v9, " changedAfterFoldersScan=>"

    .line 18
    .line 19
    const-string v10, " touchedPlaylistEntries="

    .line 20
    .line 21
    const-string v11, " newTracksCommitted="

    .line 22
    .line 23
    const-string v12, " tracksDeleted="

    .line 24
    .line 25
    const-string v13, " postScanStats="

    .line 26
    .line 27
    const-string v14, " preScanStats="

    .line 28
    .line 29
    const-string v15, " deletedCueTracks="

    .line 30
    .line 31
    move-object/from16 v16, v3

    .line 32
    .line 33
    const-string v3, " deletedMinTracks="

    .line 34
    .line 35
    move-object/from16 v17, v4

    .line 36
    .line 37
    const-string v4, " totalCommitted="

    .line 38
    .line 39
    move-object/from16 v18, v5

    .line 40
    .line 41
    const-string v5, " committedCueFiles="

    .line 42
    .line 43
    move-object/from16 v19, v6

    .line 44
    .line 45
    const-string v6, "committedFiles="

    .line 46
    .line 47
    move-object/from16 v20, v7

    .line 48
    .line 49
    const-string v7, "LibraryScanner3"

    .line 50
    .line 51
    const-string v0, "fastScan"

    .line 52
    .line 53
    move-object/from16 v21, v8

    .line 54
    .line 55
    const/4 v8, 0x0

    .line 56
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput-boolean v0, v1, Lׅ/dk0;->A:Z

    .line 61
    .line 62
    const-string v0, "fullRescan"

    .line 63
    .line 64
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 65
    .line 66
    .line 67
    const-string v0, "eraseTags"

    .line 68
    .line 69
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput-boolean v0, v1, Lׅ/dk0;->х:Z

    .line 74
    .line 75
    const-string v0, "resolvePlaylists"

    .line 76
    .line 77
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iput-boolean v0, v1, Lׅ/dk0;->P:Z

    .line 82
    .line 83
    const-string v0, "importSystemPlaylists"

    .line 84
    .line 85
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_1

    .line 90
    .line 91
    const-string v0, "dbWasEmpty"

    .line 92
    .line 93
    const/4 v8, 0x0

    .line 94
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_0

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    const/4 v0, 0x0

    .line 102
    goto :goto_1

    .line 103
    :cond_1
    const/4 v8, 0x0

    .line 104
    :goto_0
    const/4 v0, 0x1

    .line 105
    :goto_1
    iput-boolean v0, v1, Lׅ/dk0;->р:Z

    .line 106
    .line 107
    const-string v0, "reparsePlaylists"

    .line 108
    .line 109
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput-boolean v0, v1, Lׅ/dk0;->p:Z

    .line 114
    .line 115
    const-string v0, "rescanLyricsTags"

    .line 116
    .line 117
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iput-boolean v0, v1, Lׅ/dk0;->О:Z

    .line 122
    .line 123
    sget-object v0, Lׅ/m30;->P:Lׅ/xu1;

    .line 124
    .line 125
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 126
    .line 127
    iput-boolean v0, v1, Lׅ/dk0;->Х:Z

    .line 128
    .line 129
    const-string v0, "path"

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_2

    .line 136
    .line 137
    invoke-static {v0}, Lׅ/qq0;->N(Ljava/lang/String;)Lׅ/in1;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_2

    .line 142
    :cond_2
    const/4 v0, 0x0

    .line 143
    :goto_2
    if-eqz v0, :cond_3

    .line 144
    .line 145
    iget-object v0, v0, Lׅ/in1;->B:Lׅ/hn1;

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_3
    const/4 v0, 0x0

    .line 149
    :goto_3
    if-eqz v0, :cond_4

    .line 150
    .line 151
    iget-boolean v8, v0, Lׅ/hn1;->B:Z

    .line 152
    .line 153
    if-eqz v8, :cond_4

    .line 154
    .line 155
    iget-object v8, v0, Lׅ/hn1;->Х:Ljava/lang/String;

    .line 156
    .line 157
    iput-object v8, v1, Lׅ/dk0;->y:Ljava/lang/String;

    .line 158
    .line 159
    :cond_4
    iget-boolean v8, v1, Lׅ/dk0;->A:Z

    .line 160
    .line 161
    if-nez v8, :cond_5

    .line 162
    .line 163
    iget-boolean v8, v1, Lׅ/dk0;->P:Z

    .line 164
    .line 165
    if-nez v8, :cond_5

    .line 166
    .line 167
    iget-object v8, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 168
    .line 169
    move-object/from16 v24, v0

    .line 170
    .line 171
    const v0, 0x7f0d0047

    .line 172
    .line 173
    .line 174
    move-object/from16 v25, v9

    .line 175
    .line 176
    move-object/from16 v26, v10

    .line 177
    .line 178
    const/4 v9, 0x0

    .line 179
    const/4 v10, 0x0

    .line 180
    invoke-interface {v8, v0, v10, v10, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-boolean v0, v1, Lׅ/dk0;->A:Z

    .line 184
    .line 185
    if-nez v0, :cond_6

    .line 186
    .line 187
    new-instance v0, Landroid/content/Intent;

    .line 188
    .line 189
    const-string v8, "com.auris.audioplayer.ACTION_TAGS_SCAN_STARTED"

    .line 190
    .line 191
    invoke-direct {v0, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v8, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 195
    .line 196
    invoke-virtual {v8, v0}, Landroid/content/Context;->sendStickyBroadcast(Landroid/content/Intent;)V

    .line 197
    .line 198
    .line 199
    move-object v9, v0

    .line 200
    goto :goto_4

    .line 201
    :cond_5
    move-object/from16 v24, v0

    .line 202
    .line 203
    move-object/from16 v25, v9

    .line 204
    .line 205
    move-object/from16 v26, v10

    .line 206
    .line 207
    :cond_6
    const/4 v9, 0x0

    .line 208
    :goto_4
    sget-object v0, Lׅ/b40;->U0:Lׅ/av1;

    .line 209
    .line 210
    iget v0, v0, Lׅ/qg0;->А:I

    .line 211
    .line 212
    if-lez v0, :cond_7

    .line 213
    .line 214
    const/16 v10, 0x1e

    .line 215
    .line 216
    invoke-static {v0, v10}, Ljava/lang/Math;->min(II)I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    mul-int/lit16 v0, v0, 0x3e8

    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_7
    const/4 v0, -0x1

    .line 224
    :goto_5
    iput v0, v1, Lׅ/dk0;->у:I

    .line 225
    .line 226
    new-instance v0, Lׅ/c5;

    .line 227
    .line 228
    const-string v10, "pre_scan_stats"

    .line 229
    .line 230
    invoke-virtual {v2, v10}, Landroid/content/Intent;->getLongArrayExtra(Ljava/lang/String;)[J

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    const/4 v8, 0x1

    .line 235
    invoke-direct {v0, v8}, Lׅ/c5;-><init>(I)V

    .line 236
    .line 237
    .line 238
    if-eqz v10, :cond_8

    .line 239
    .line 240
    array-length v8, v10

    .line 241
    const/4 v2, 0x4

    .line 242
    if-lt v8, v2, :cond_8

    .line 243
    .line 244
    invoke-static {v10, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    iput-object v2, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 249
    .line 250
    :cond_8
    iput-object v0, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 251
    .line 252
    const/4 v8, 0x0

    .line 253
    iput v8, v1, Lׅ/dk0;->Р:I

    .line 254
    .line 255
    iput v8, v1, Lׅ/dk0;->K:I

    .line 256
    .line 257
    iput v8, v1, Lׅ/dk0;->К:I

    .line 258
    .line 259
    iput v8, v1, Lׅ/dk0;->Н:I

    .line 260
    .line 261
    iput v8, v1, Lׅ/dk0;->H:I

    .line 262
    .line 263
    :try_start_0
    iget-object v0, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 264
    .line 265
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 266
    .line 267
    .line 268
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_8
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 269
    const/high16 v28, 0x20000

    .line 270
    .line 271
    :try_start_1
    const-string v8, "__RestProvider"

    .line 272
    .line 273
    invoke-virtual {v0, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_7
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 278
    .line 279
    const-string v8, "no prov"

    .line 280
    .line 281
    if-nez v0, :cond_15

    .line 282
    .line 283
    :try_start_2
    new-instance v0, Ljava/lang/Exception;

    .line 284
    .line 285
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-static {v7, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 289
    .line 290
    .line 291
    const/16 v22, 0x0

    .line 292
    .line 293
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 294
    .line 295
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 296
    .line 297
    iget v8, v1, Lׅ/dk0;->K:I

    .line 298
    .line 299
    add-int/2addr v0, v8

    .line 300
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 301
    .line 302
    invoke-virtual {v8}, Lׅ/c5;->c()I

    .line 303
    .line 304
    .line 305
    move-result v8

    .line 306
    const/4 v10, -0x1

    .line 307
    const/high16 v29, 0x10000

    .line 308
    .line 309
    if-eq v8, v10, :cond_9

    .line 310
    .line 311
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 312
    .line 313
    invoke-virtual {v8}, Lׅ/c5;->c()I

    .line 314
    .line 315
    .line 316
    move-result v8

    .line 317
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 318
    .line 319
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 320
    .line 321
    .line 322
    move-result v10

    .line 323
    if-ge v8, v10, :cond_9

    .line 324
    .line 325
    const/4 v8, 0x1

    .line 326
    goto :goto_6

    .line 327
    :cond_9
    const/4 v8, 0x0

    .line 328
    :goto_6
    iget v10, v1, Lׅ/dk0;->К:I

    .line 329
    .line 330
    sub-int v10, v0, v10

    .line 331
    .line 332
    iget v2, v1, Lׅ/dk0;->Н:I

    .line 333
    .line 334
    sub-int/2addr v10, v2

    .line 335
    if-lez v10, :cond_a

    .line 336
    .line 337
    const/4 v2, 0x1

    .line 338
    goto :goto_7

    .line 339
    :cond_a
    const/4 v2, 0x0

    .line 340
    :goto_7
    if-nez v8, :cond_c

    .line 341
    .line 342
    if-nez v2, :cond_c

    .line 343
    .line 344
    iget-object v10, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 345
    .line 346
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 347
    .line 348
    .line 349
    move-result v10

    .line 350
    move-object/from16 v30, v9

    .line 351
    .line 352
    iget-object v9, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 353
    .line 354
    invoke-virtual {v9}, Lׅ/c5;->c()I

    .line 355
    .line 356
    .line 357
    move-result v9

    .line 358
    if-ne v10, v9, :cond_d

    .line 359
    .line 360
    iget-object v9, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 361
    .line 362
    iget-object v9, v9, Lׅ/c5;->A:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v9, [J

    .line 365
    .line 366
    const/16 v23, 0x1

    .line 367
    .line 368
    aget-wide v31, v9, v23

    .line 369
    .line 370
    iget-object v9, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 371
    .line 372
    iget-object v9, v9, Lׅ/c5;->A:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v9, [J

    .line 375
    .line 376
    aget-wide v33, v9, v23

    .line 377
    .line 378
    cmp-long v9, v31, v33

    .line 379
    .line 380
    if-nez v9, :cond_d

    .line 381
    .line 382
    iget v9, v1, Lׅ/dk0;->H:I

    .line 383
    .line 384
    if-lez v9, :cond_b

    .line 385
    .line 386
    goto :goto_8

    .line 387
    :cond_b
    const/4 v9, 0x0

    .line 388
    goto :goto_9

    .line 389
    :cond_c
    move-object/from16 v30, v9

    .line 390
    .line 391
    :cond_d
    :goto_8
    const/4 v9, 0x1

    .line 392
    :goto_9
    if-nez v9, :cond_f

    .line 393
    .line 394
    iget v10, v1, Lׅ/dk0;->К:I

    .line 395
    .line 396
    if-gtz v10, :cond_f

    .line 397
    .line 398
    iget v10, v1, Lׅ/dk0;->Н:I

    .line 399
    .line 400
    if-lez v10, :cond_e

    .line 401
    .line 402
    goto :goto_b

    .line 403
    :cond_e
    const/4 v10, 0x0

    .line 404
    :goto_a
    move-object/from16 v31, v7

    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_f
    :goto_b
    const/4 v10, 0x1

    .line 408
    goto :goto_a

    .line 409
    :goto_c
    iget v7, v1, Lׅ/dk0;->Р:I

    .line 410
    .line 411
    move/from16 v24, v9

    .line 412
    .line 413
    iget v9, v1, Lׅ/dk0;->K:I

    .line 414
    .line 415
    move/from16 v27, v10

    .line 416
    .line 417
    iget v10, v1, Lׅ/dk0;->К:I

    .line 418
    .line 419
    move/from16 v32, v2

    .line 420
    .line 421
    iget v2, v1, Lׅ/dk0;->Н:I

    .line 422
    .line 423
    move-object/from16 v33, v11

    .line 424
    .line 425
    iget-object v11, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 426
    .line 427
    move/from16 v34, v8

    .line 428
    .line 429
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 430
    .line 431
    move-object/from16 v35, v12

    .line 432
    .line 433
    iget v12, v1, Lׅ/dk0;->H:I

    .line 434
    .line 435
    move/from16 v36, v12

    .line 436
    .line 437
    iget v12, v1, Lׅ/dk0;->о:I

    .line 438
    .line 439
    invoke-static {v6, v7, v5, v9, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    invoke-static {v4, v0, v3, v10, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    move-object/from16 v2, v35

    .line 462
    .line 463
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    move/from16 v0, v34

    .line 467
    .line 468
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    move-object/from16 v7, v33

    .line 472
    .line 473
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    move/from16 v0, v32

    .line 477
    .line 478
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    move-object/from16 v9, v26

    .line 482
    .line 483
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    move/from16 v0, v36

    .line 487
    .line 488
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    move-object/from16 v10, v25

    .line 492
    .line 493
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    move/from16 v0, v27

    .line 497
    .line 498
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    move-object/from16 v11, v21

    .line 502
    .line 503
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    move-object/from16 v12, v20

    .line 510
    .line 511
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    move/from16 v2, v24

    .line 515
    .line 516
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    move-object/from16 v8, v31

    .line 524
    .line 525
    invoke-static {v8, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 526
    .line 527
    .line 528
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 529
    .line 530
    if-nez v3, :cond_11

    .line 531
    .line 532
    if-eqz v30, :cond_10

    .line 533
    .line 534
    iget-object v3, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 535
    .line 536
    move-object/from16 v4, v30

    .line 537
    .line 538
    invoke-virtual {v3, v4}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 539
    .line 540
    .line 541
    :cond_10
    new-instance v3, Landroid/content/Intent;

    .line 542
    .line 543
    move-object/from16 v4, v19

    .line 544
    .line 545
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    :goto_d
    move-object/from16 v4, p1

    .line 549
    .line 550
    move-object/from16 v5, v17

    .line 551
    .line 552
    const/4 v8, 0x0

    .line 553
    goto :goto_e

    .line 554
    :cond_11
    new-instance v3, Landroid/content/Intent;

    .line 555
    .line 556
    move-object/from16 v4, v18

    .line 557
    .line 558
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    goto :goto_d

    .line 562
    :goto_e
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    if-eqz v2, :cond_12

    .line 567
    .line 568
    or-int v4, v4, v29

    .line 569
    .line 570
    :cond_12
    if-eqz v0, :cond_13

    .line 571
    .line 572
    or-int v4, v4, v28

    .line 573
    .line 574
    :cond_13
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 575
    .line 576
    const v5, 0x7f0d0048

    .line 577
    .line 578
    .line 579
    const/4 v9, 0x0

    .line 580
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    if-eqz v2, :cond_14

    .line 584
    .line 585
    :goto_f
    move-object/from16 v2, v16

    .line 586
    .line 587
    :goto_10
    const/4 v8, 0x1

    .line 588
    invoke-virtual {v3, v2, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 589
    .line 590
    .line 591
    :cond_14
    iget-object v0, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 592
    .line 593
    invoke-virtual {v0, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 594
    .line 595
    .line 596
    return-void

    .line 597
    :catchall_0
    move-exception v0

    .line 598
    move-object v8, v7

    .line 599
    move-object/from16 v41, v9

    .line 600
    .line 601
    move-object v7, v11

    .line 602
    move-object v2, v12

    .line 603
    move-object/from16 v37, v16

    .line 604
    .line 605
    move-object/from16 v38, v17

    .line 606
    .line 607
    move-object/from16 v39, v18

    .line 608
    .line 609
    move-object/from16 v40, v19

    .line 610
    .line 611
    move-object/from16 v12, v20

    .line 612
    .line 613
    move-object/from16 v11, v21

    .line 614
    .line 615
    move-object/from16 v10, v25

    .line 616
    .line 617
    move-object/from16 v9, v26

    .line 618
    .line 619
    const/high16 v29, 0x10000

    .line 620
    .line 621
    move-object/from16 v22, v8

    .line 622
    .line 623
    move-object v8, v7

    .line 624
    move-object/from16 v7, v22

    .line 625
    .line 626
    move-object/from16 v51, v37

    .line 627
    .line 628
    move-object/from16 v52, v38

    .line 629
    .line 630
    move-object/from16 v53, v39

    .line 631
    .line 632
    move-object/from16 v54, v40

    .line 633
    .line 634
    move-object/from16 v55, v41

    .line 635
    .line 636
    :goto_11
    const/16 v22, 0x0

    .line 637
    .line 638
    goto/16 :goto_41

    .line 639
    .line 640
    :catch_0
    move-exception v0

    .line 641
    move-object v8, v7

    .line 642
    move-object/from16 v41, v9

    .line 643
    .line 644
    move-object v7, v11

    .line 645
    move-object v2, v12

    .line 646
    move-object/from16 v37, v16

    .line 647
    .line 648
    move-object/from16 v38, v17

    .line 649
    .line 650
    move-object/from16 v39, v18

    .line 651
    .line 652
    move-object/from16 v40, v19

    .line 653
    .line 654
    move-object/from16 v12, v20

    .line 655
    .line 656
    move-object/from16 v11, v21

    .line 657
    .line 658
    move-object/from16 v10, v25

    .line 659
    .line 660
    move-object/from16 v9, v26

    .line 661
    .line 662
    const/high16 v29, 0x10000

    .line 663
    .line 664
    move-object/from16 v16, v7

    .line 665
    .line 666
    move-object v7, v2

    .line 667
    move-object v2, v8

    .line 668
    move-object/from16 v8, v16

    .line 669
    .line 670
    move-object/from16 v16, v37

    .line 671
    .line 672
    move-object/from16 v49, v38

    .line 673
    .line 674
    move-object/from16 v50, v41

    .line 675
    .line 676
    goto/16 :goto_37

    .line 677
    .line 678
    :cond_15
    move-object/from16 v41, v9

    .line 679
    .line 680
    move-object v2, v12

    .line 681
    move-object/from16 v37, v16

    .line 682
    .line 683
    move-object/from16 v38, v17

    .line 684
    .line 685
    move-object/from16 v39, v18

    .line 686
    .line 687
    move-object/from16 v40, v19

    .line 688
    .line 689
    move-object/from16 v10, v25

    .line 690
    .line 691
    move-object/from16 v9, v26

    .line 692
    .line 693
    const/high16 v29, 0x10000

    .line 694
    .line 695
    move-object/from16 v16, v0

    .line 696
    .line 697
    move-object v12, v7

    .line 698
    move-object v7, v11

    .line 699
    move-object/from16 v11, v21

    .line 700
    .line 701
    :try_start_3
    invoke-virtual/range {v16 .. v16}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 702
    .line 703
    .line 704
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 705
    if-nez v0, :cond_21

    .line 706
    .line 707
    :try_start_4
    new-instance v0, Ljava/lang/Exception;

    .line 708
    .line 709
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 710
    .line 711
    .line 712
    invoke-static {v12, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 713
    .line 714
    .line 715
    const/16 v22, 0x0

    .line 716
    .line 717
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 718
    .line 719
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 720
    .line 721
    iget v8, v1, Lׅ/dk0;->K:I

    .line 722
    .line 723
    add-int/2addr v0, v8

    .line 724
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 725
    .line 726
    invoke-virtual {v8}, Lׅ/c5;->c()I

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    move-object/from16 v31, v12

    .line 731
    .line 732
    const/4 v12, -0x1

    .line 733
    if-eq v8, v12, :cond_16

    .line 734
    .line 735
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 736
    .line 737
    invoke-virtual {v8}, Lׅ/c5;->c()I

    .line 738
    .line 739
    .line 740
    move-result v8

    .line 741
    iget-object v12, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 742
    .line 743
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 744
    .line 745
    .line 746
    move-result v12

    .line 747
    if-ge v8, v12, :cond_16

    .line 748
    .line 749
    const/4 v8, 0x1

    .line 750
    goto :goto_12

    .line 751
    :cond_16
    const/4 v8, 0x0

    .line 752
    :goto_12
    iget v12, v1, Lׅ/dk0;->К:I

    .line 753
    .line 754
    sub-int v12, v0, v12

    .line 755
    .line 756
    move/from16 v16, v12

    .line 757
    .line 758
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 759
    .line 760
    sub-int v12, v16, v12

    .line 761
    .line 762
    if-lez v12, :cond_17

    .line 763
    .line 764
    const/4 v12, 0x1

    .line 765
    goto :goto_13

    .line 766
    :cond_17
    const/4 v12, 0x0

    .line 767
    :goto_13
    if-nez v8, :cond_19

    .line 768
    .line 769
    if-nez v12, :cond_19

    .line 770
    .line 771
    move-object/from16 v21, v11

    .line 772
    .line 773
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 774
    .line 775
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 776
    .line 777
    .line 778
    move-result v11

    .line 779
    move-object/from16 v25, v10

    .line 780
    .line 781
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 782
    .line 783
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 784
    .line 785
    .line 786
    move-result v10

    .line 787
    if-ne v11, v10, :cond_1a

    .line 788
    .line 789
    iget-object v10, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 790
    .line 791
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 792
    .line 793
    check-cast v10, [J

    .line 794
    .line 795
    const/16 v23, 0x1

    .line 796
    .line 797
    aget-wide v16, v10, v23

    .line 798
    .line 799
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 800
    .line 801
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 802
    .line 803
    check-cast v10, [J

    .line 804
    .line 805
    aget-wide v18, v10, v23

    .line 806
    .line 807
    cmp-long v10, v16, v18

    .line 808
    .line 809
    if-nez v10, :cond_1a

    .line 810
    .line 811
    iget v10, v1, Lׅ/dk0;->H:I

    .line 812
    .line 813
    if-lez v10, :cond_18

    .line 814
    .line 815
    goto :goto_14

    .line 816
    :cond_18
    const/4 v10, 0x0

    .line 817
    goto :goto_15

    .line 818
    :cond_19
    move-object/from16 v25, v10

    .line 819
    .line 820
    move-object/from16 v21, v11

    .line 821
    .line 822
    :cond_1a
    :goto_14
    const/4 v10, 0x1

    .line 823
    :goto_15
    if-nez v10, :cond_1c

    .line 824
    .line 825
    iget v11, v1, Lׅ/dk0;->К:I

    .line 826
    .line 827
    if-gtz v11, :cond_1c

    .line 828
    .line 829
    iget v11, v1, Lׅ/dk0;->Н:I

    .line 830
    .line 831
    if-lez v11, :cond_1b

    .line 832
    .line 833
    goto :goto_17

    .line 834
    :cond_1b
    const/4 v11, 0x0

    .line 835
    :goto_16
    move/from16 v16, v10

    .line 836
    .line 837
    goto :goto_18

    .line 838
    :cond_1c
    :goto_17
    const/4 v11, 0x1

    .line 839
    goto :goto_16

    .line 840
    :goto_18
    iget v10, v1, Lׅ/dk0;->Р:I

    .line 841
    .line 842
    move/from16 v17, v11

    .line 843
    .line 844
    iget v11, v1, Lׅ/dk0;->K:I

    .line 845
    .line 846
    move-object/from16 v26, v9

    .line 847
    .line 848
    iget v9, v1, Lׅ/dk0;->К:I

    .line 849
    .line 850
    move/from16 v18, v12

    .line 851
    .line 852
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 853
    .line 854
    move-object/from16 v33, v7

    .line 855
    .line 856
    iget-object v7, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 857
    .line 858
    move/from16 v19, v8

    .line 859
    .line 860
    iget-object v8, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 861
    .line 862
    move-object/from16 v35, v2

    .line 863
    .line 864
    iget v2, v1, Lׅ/dk0;->H:I

    .line 865
    .line 866
    move/from16 v24, v2

    .line 867
    .line 868
    iget v2, v1, Lׅ/dk0;->о:I

    .line 869
    .line 870
    invoke-static {v6, v10, v5, v11, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 871
    .line 872
    .line 873
    move-result-object v4

    .line 874
    invoke-static {v4, v0, v3, v9, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 878
    .line 879
    .line 880
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 881
    .line 882
    .line 883
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 890
    .line 891
    .line 892
    move-object/from16 v7, v35

    .line 893
    .line 894
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 895
    .line 896
    .line 897
    move/from16 v0, v19

    .line 898
    .line 899
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 900
    .line 901
    .line 902
    move-object/from16 v8, v33

    .line 903
    .line 904
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    move/from16 v0, v18

    .line 908
    .line 909
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 910
    .line 911
    .line 912
    move-object/from16 v9, v26

    .line 913
    .line 914
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 915
    .line 916
    .line 917
    move/from16 v0, v24

    .line 918
    .line 919
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 920
    .line 921
    .line 922
    move-object/from16 v10, v25

    .line 923
    .line 924
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 925
    .line 926
    .line 927
    move/from16 v0, v17

    .line 928
    .line 929
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 930
    .line 931
    .line 932
    move-object/from16 v11, v21

    .line 933
    .line 934
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 935
    .line 936
    .line 937
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 938
    .line 939
    .line 940
    move-object/from16 v12, v20

    .line 941
    .line 942
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    move/from16 v2, v16

    .line 946
    .line 947
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 948
    .line 949
    .line 950
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v3

    .line 954
    move-object/from16 v4, v31

    .line 955
    .line 956
    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 957
    .line 958
    .line 959
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 960
    .line 961
    if-nez v3, :cond_1e

    .line 962
    .line 963
    move-object/from16 v3, v41

    .line 964
    .line 965
    if-eqz v3, :cond_1d

    .line 966
    .line 967
    iget-object v4, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 968
    .line 969
    invoke-virtual {v4, v3}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 970
    .line 971
    .line 972
    :cond_1d
    new-instance v3, Landroid/content/Intent;

    .line 973
    .line 974
    move-object/from16 v4, v40

    .line 975
    .line 976
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    :goto_19
    move-object/from16 v4, p1

    .line 980
    .line 981
    move-object/from16 v5, v38

    .line 982
    .line 983
    const/4 v8, 0x0

    .line 984
    goto :goto_1a

    .line 985
    :cond_1e
    new-instance v3, Landroid/content/Intent;

    .line 986
    .line 987
    move-object/from16 v4, v39

    .line 988
    .line 989
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 990
    .line 991
    .line 992
    goto :goto_19

    .line 993
    :goto_1a
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 994
    .line 995
    .line 996
    move-result v4

    .line 997
    if-eqz v2, :cond_1f

    .line 998
    .line 999
    or-int v4, v4, v29

    .line 1000
    .line 1001
    :cond_1f
    if-eqz v0, :cond_20

    .line 1002
    .line 1003
    or-int v4, v4, v28

    .line 1004
    .line 1005
    :cond_20
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 1006
    .line 1007
    const v5, 0x7f0d0048

    .line 1008
    .line 1009
    .line 1010
    const/4 v9, 0x0

    .line 1011
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1012
    .line 1013
    .line 1014
    if-eqz v2, :cond_14

    .line 1015
    .line 1016
    :goto_1b
    move-object/from16 v2, v37

    .line 1017
    .line 1018
    goto/16 :goto_10

    .line 1019
    .line 1020
    :catchall_1
    move-exception v0

    .line 1021
    move-object v8, v7

    .line 1022
    move-object/from16 v42, v38

    .line 1023
    .line 1024
    move-object/from16 v18, v39

    .line 1025
    .line 1026
    move-object/from16 v19, v40

    .line 1027
    .line 1028
    move-object/from16 v43, v41

    .line 1029
    .line 1030
    move-object v7, v2

    .line 1031
    move-object v2, v12

    .line 1032
    move-object/from16 v12, v20

    .line 1033
    .line 1034
    move-object/from16 v22, v7

    .line 1035
    .line 1036
    move-object v7, v2

    .line 1037
    move-object/from16 v2, v22

    .line 1038
    .line 1039
    move-object/from16 v53, v18

    .line 1040
    .line 1041
    move-object/from16 v54, v19

    .line 1042
    .line 1043
    move-object/from16 v51, v37

    .line 1044
    .line 1045
    move-object/from16 v52, v42

    .line 1046
    .line 1047
    move-object/from16 v55, v43

    .line 1048
    .line 1049
    goto/16 :goto_11

    .line 1050
    .line 1051
    :catch_1
    move-exception v0

    .line 1052
    move-object v8, v7

    .line 1053
    move-object/from16 v42, v38

    .line 1054
    .line 1055
    move-object/from16 v18, v39

    .line 1056
    .line 1057
    move-object/from16 v19, v40

    .line 1058
    .line 1059
    move-object/from16 v43, v41

    .line 1060
    .line 1061
    move-object v7, v2

    .line 1062
    move-object v2, v12

    .line 1063
    move-object/from16 v12, v20

    .line 1064
    .line 1065
    move-object/from16 v16, v37

    .line 1066
    .line 1067
    move-object/from16 v49, v42

    .line 1068
    .line 1069
    move-object/from16 v50, v43

    .line 1070
    .line 1071
    goto/16 :goto_37

    .line 1072
    .line 1073
    :cond_21
    move-object v8, v7

    .line 1074
    move-object/from16 v42, v38

    .line 1075
    .line 1076
    move-object/from16 v18, v39

    .line 1077
    .line 1078
    move-object/from16 v19, v40

    .line 1079
    .line 1080
    move-object/from16 v43, v41

    .line 1081
    .line 1082
    move-object v7, v2

    .line 1083
    move-object v2, v12

    .line 1084
    move-object/from16 v12, v20

    .line 1085
    .line 1086
    :try_start_5
    sget-boolean v17, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1087
    .line 1088
    sget-boolean v17, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 1089
    .line 1090
    if-eqz v17, :cond_2d

    .line 1091
    .line 1092
    const/16 v22, 0x0

    .line 1093
    .line 1094
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 1095
    .line 1096
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 1097
    .line 1098
    move/from16 v16, v0

    .line 1099
    .line 1100
    iget v0, v1, Lׅ/dk0;->K:I

    .line 1101
    .line 1102
    add-int v0, v16, v0

    .line 1103
    .line 1104
    move-object/from16 v31, v2

    .line 1105
    .line 1106
    iget-object v2, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1107
    .line 1108
    invoke-virtual {v2}, Lׅ/c5;->c()I

    .line 1109
    .line 1110
    .line 1111
    move-result v2

    .line 1112
    move-object/from16 v20, v12

    .line 1113
    .line 1114
    const/4 v12, -0x1

    .line 1115
    if-eq v2, v12, :cond_22

    .line 1116
    .line 1117
    iget-object v2, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1118
    .line 1119
    invoke-virtual {v2}, Lׅ/c5;->c()I

    .line 1120
    .line 1121
    .line 1122
    move-result v2

    .line 1123
    iget-object v12, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1124
    .line 1125
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 1126
    .line 1127
    .line 1128
    move-result v12

    .line 1129
    if-ge v2, v12, :cond_22

    .line 1130
    .line 1131
    const/4 v2, 0x1

    .line 1132
    goto :goto_1c

    .line 1133
    :cond_22
    const/4 v2, 0x0

    .line 1134
    :goto_1c
    iget v12, v1, Lׅ/dk0;->К:I

    .line 1135
    .line 1136
    sub-int v12, v0, v12

    .line 1137
    .line 1138
    move/from16 v16, v12

    .line 1139
    .line 1140
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 1141
    .line 1142
    sub-int v12, v16, v12

    .line 1143
    .line 1144
    if-lez v12, :cond_23

    .line 1145
    .line 1146
    const/4 v12, 0x1

    .line 1147
    goto :goto_1d

    .line 1148
    :cond_23
    const/4 v12, 0x0

    .line 1149
    :goto_1d
    if-nez v2, :cond_25

    .line 1150
    .line 1151
    if-nez v12, :cond_25

    .line 1152
    .line 1153
    move-object/from16 v21, v11

    .line 1154
    .line 1155
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1156
    .line 1157
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 1158
    .line 1159
    .line 1160
    move-result v11

    .line 1161
    move-object/from16 v25, v10

    .line 1162
    .line 1163
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1164
    .line 1165
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 1166
    .line 1167
    .line 1168
    move-result v10

    .line 1169
    if-ne v11, v10, :cond_26

    .line 1170
    .line 1171
    iget-object v10, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1172
    .line 1173
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 1174
    .line 1175
    check-cast v10, [J

    .line 1176
    .line 1177
    const/16 v23, 0x1

    .line 1178
    .line 1179
    aget-wide v16, v10, v23

    .line 1180
    .line 1181
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1182
    .line 1183
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 1184
    .line 1185
    check-cast v10, [J

    .line 1186
    .line 1187
    aget-wide v26, v10, v23

    .line 1188
    .line 1189
    cmp-long v10, v16, v26

    .line 1190
    .line 1191
    if-nez v10, :cond_26

    .line 1192
    .line 1193
    iget v10, v1, Lׅ/dk0;->H:I

    .line 1194
    .line 1195
    if-lez v10, :cond_24

    .line 1196
    .line 1197
    goto :goto_1e

    .line 1198
    :cond_24
    const/4 v10, 0x0

    .line 1199
    goto :goto_1f

    .line 1200
    :cond_25
    move-object/from16 v25, v10

    .line 1201
    .line 1202
    move-object/from16 v21, v11

    .line 1203
    .line 1204
    :cond_26
    :goto_1e
    const/4 v10, 0x1

    .line 1205
    :goto_1f
    if-nez v10, :cond_28

    .line 1206
    .line 1207
    iget v11, v1, Lׅ/dk0;->К:I

    .line 1208
    .line 1209
    if-gtz v11, :cond_28

    .line 1210
    .line 1211
    iget v11, v1, Lׅ/dk0;->Н:I

    .line 1212
    .line 1213
    if-lez v11, :cond_27

    .line 1214
    .line 1215
    goto :goto_21

    .line 1216
    :cond_27
    const/4 v11, 0x0

    .line 1217
    :goto_20
    move/from16 v16, v10

    .line 1218
    .line 1219
    goto :goto_22

    .line 1220
    :cond_28
    :goto_21
    const/4 v11, 0x1

    .line 1221
    goto :goto_20

    .line 1222
    :goto_22
    iget v10, v1, Lׅ/dk0;->Р:I

    .line 1223
    .line 1224
    move/from16 v17, v11

    .line 1225
    .line 1226
    iget v11, v1, Lׅ/dk0;->K:I

    .line 1227
    .line 1228
    move-object/from16 v26, v9

    .line 1229
    .line 1230
    iget v9, v1, Lׅ/dk0;->К:I

    .line 1231
    .line 1232
    move/from16 v24, v12

    .line 1233
    .line 1234
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 1235
    .line 1236
    move-object/from16 v33, v8

    .line 1237
    .line 1238
    iget-object v8, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1239
    .line 1240
    move/from16 v27, v2

    .line 1241
    .line 1242
    iget-object v2, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1243
    .line 1244
    move-object/from16 v35, v7

    .line 1245
    .line 1246
    iget v7, v1, Lׅ/dk0;->H:I

    .line 1247
    .line 1248
    move/from16 v30, v7

    .line 1249
    .line 1250
    iget v7, v1, Lׅ/dk0;->о:I

    .line 1251
    .line 1252
    invoke-static {v6, v10, v5, v11, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v4

    .line 1256
    invoke-static {v4, v0, v3, v9, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 1257
    .line 1258
    .line 1259
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1263
    .line 1264
    .line 1265
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1266
    .line 1267
    .line 1268
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1272
    .line 1273
    .line 1274
    move-object/from16 v2, v35

    .line 1275
    .line 1276
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1277
    .line 1278
    .line 1279
    move/from16 v0, v27

    .line 1280
    .line 1281
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1282
    .line 1283
    .line 1284
    move-object/from16 v8, v33

    .line 1285
    .line 1286
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1287
    .line 1288
    .line 1289
    move/from16 v0, v24

    .line 1290
    .line 1291
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1292
    .line 1293
    .line 1294
    move-object/from16 v9, v26

    .line 1295
    .line 1296
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1297
    .line 1298
    .line 1299
    move/from16 v0, v30

    .line 1300
    .line 1301
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1302
    .line 1303
    .line 1304
    move-object/from16 v10, v25

    .line 1305
    .line 1306
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1307
    .line 1308
    .line 1309
    move/from16 v0, v17

    .line 1310
    .line 1311
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1312
    .line 1313
    .line 1314
    move-object/from16 v11, v21

    .line 1315
    .line 1316
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1317
    .line 1318
    .line 1319
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1320
    .line 1321
    .line 1322
    move-object/from16 v12, v20

    .line 1323
    .line 1324
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1325
    .line 1326
    .line 1327
    move/from16 v2, v16

    .line 1328
    .line 1329
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1330
    .line 1331
    .line 1332
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v3

    .line 1336
    move-object/from16 v7, v31

    .line 1337
    .line 1338
    invoke-static {v7, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1339
    .line 1340
    .line 1341
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 1342
    .line 1343
    if-nez v3, :cond_2a

    .line 1344
    .line 1345
    move-object/from16 v3, v43

    .line 1346
    .line 1347
    if-eqz v3, :cond_29

    .line 1348
    .line 1349
    iget-object v4, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 1350
    .line 1351
    invoke-virtual {v4, v3}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 1352
    .line 1353
    .line 1354
    :cond_29
    new-instance v3, Landroid/content/Intent;

    .line 1355
    .line 1356
    move-object/from16 v4, v19

    .line 1357
    .line 1358
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1359
    .line 1360
    .line 1361
    :goto_23
    move-object/from16 v4, p1

    .line 1362
    .line 1363
    move-object/from16 v5, v42

    .line 1364
    .line 1365
    const/4 v8, 0x0

    .line 1366
    goto :goto_24

    .line 1367
    :cond_2a
    new-instance v3, Landroid/content/Intent;

    .line 1368
    .line 1369
    move-object/from16 v4, v18

    .line 1370
    .line 1371
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1372
    .line 1373
    .line 1374
    goto :goto_23

    .line 1375
    :goto_24
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1376
    .line 1377
    .line 1378
    move-result v4

    .line 1379
    if-eqz v2, :cond_2b

    .line 1380
    .line 1381
    or-int v4, v4, v29

    .line 1382
    .line 1383
    :cond_2b
    if-eqz v0, :cond_2c

    .line 1384
    .line 1385
    or-int v4, v4, v28

    .line 1386
    .line 1387
    :cond_2c
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 1388
    .line 1389
    const v5, 0x7f0d0048

    .line 1390
    .line 1391
    .line 1392
    const/4 v9, 0x0

    .line 1393
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1394
    .line 1395
    .line 1396
    if-eqz v2, :cond_14

    .line 1397
    .line 1398
    goto/16 :goto_1b

    .line 1399
    .line 1400
    :cond_2d
    move-object/from16 v44, v7

    .line 1401
    .line 1402
    move-object v7, v2

    .line 1403
    move-object/from16 v2, v44

    .line 1404
    .line 1405
    move-object/from16 v46, v18

    .line 1406
    .line 1407
    move-object/from16 v47, v19

    .line 1408
    .line 1409
    move-object/from16 v44, v37

    .line 1410
    .line 1411
    move-object/from16 v45, v42

    .line 1412
    .line 1413
    move-object/from16 v48, v43

    .line 1414
    .line 1415
    :try_start_6
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 1416
    .line 1417
    .line 1418
    move-result v17
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1419
    if-eqz v17, :cond_2e

    .line 1420
    .line 1421
    move-object/from16 v21, v11

    .line 1422
    .line 1423
    move-object/from16 v20, v12

    .line 1424
    .line 1425
    move-object/from16 v11, v16

    .line 1426
    .line 1427
    move-object/from16 v12, v24

    .line 1428
    .line 1429
    :try_start_7
    invoke-virtual {v1, v11, v0, v12}, Lׅ/dk0;->В(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Lׅ/hn1;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 1430
    .line 1431
    .line 1432
    :goto_25
    const/16 v22, 0x0

    .line 1433
    .line 1434
    goto :goto_27

    .line 1435
    :catchall_2
    move-exception v0

    .line 1436
    move-object/from16 v12, v20

    .line 1437
    .line 1438
    move-object/from16 v11, v21

    .line 1439
    .line 1440
    move-object/from16 v51, v44

    .line 1441
    .line 1442
    move-object/from16 v52, v45

    .line 1443
    .line 1444
    move-object/from16 v53, v46

    .line 1445
    .line 1446
    move-object/from16 v54, v47

    .line 1447
    .line 1448
    move-object/from16 v55, v48

    .line 1449
    .line 1450
    goto/16 :goto_11

    .line 1451
    .line 1452
    :catch_2
    move-exception v0

    .line 1453
    move-object v11, v7

    .line 1454
    move-object v7, v2

    .line 1455
    move-object v2, v11

    .line 1456
    :goto_26
    move-object/from16 v11, v21

    .line 1457
    .line 1458
    move-object/from16 v16, v44

    .line 1459
    .line 1460
    move-object/from16 v49, v45

    .line 1461
    .line 1462
    move-object/from16 v18, v46

    .line 1463
    .line 1464
    move-object/from16 v19, v47

    .line 1465
    .line 1466
    move-object/from16 v50, v48

    .line 1467
    .line 1468
    goto/16 :goto_37

    .line 1469
    .line 1470
    :cond_2e
    move-object/from16 v21, v11

    .line 1471
    .line 1472
    move-object/from16 v20, v12

    .line 1473
    .line 1474
    :try_start_8
    const-string v0, "db is closed, skipping scan"

    .line 1475
    .line 1476
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 1477
    .line 1478
    .line 1479
    goto :goto_25

    .line 1480
    :goto_27
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 1481
    .line 1482
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 1483
    .line 1484
    iget v11, v1, Lׅ/dk0;->K:I

    .line 1485
    .line 1486
    add-int/2addr v0, v11

    .line 1487
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1488
    .line 1489
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 1490
    .line 1491
    .line 1492
    move-result v11

    .line 1493
    const/4 v12, -0x1

    .line 1494
    if-eq v11, v12, :cond_2f

    .line 1495
    .line 1496
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1497
    .line 1498
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 1499
    .line 1500
    .line 1501
    move-result v11

    .line 1502
    iget-object v12, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1503
    .line 1504
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 1505
    .line 1506
    .line 1507
    move-result v12

    .line 1508
    if-ge v11, v12, :cond_2f

    .line 1509
    .line 1510
    const/4 v11, 0x1

    .line 1511
    goto :goto_28

    .line 1512
    :cond_2f
    const/4 v11, 0x0

    .line 1513
    :goto_28
    iget v12, v1, Lׅ/dk0;->К:I

    .line 1514
    .line 1515
    sub-int v12, v0, v12

    .line 1516
    .line 1517
    move/from16 v16, v12

    .line 1518
    .line 1519
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 1520
    .line 1521
    sub-int v12, v16, v12

    .line 1522
    .line 1523
    if-lez v12, :cond_30

    .line 1524
    .line 1525
    const/4 v12, 0x1

    .line 1526
    goto :goto_29

    .line 1527
    :cond_30
    const/4 v12, 0x0

    .line 1528
    :goto_29
    if-nez v11, :cond_32

    .line 1529
    .line 1530
    if-nez v12, :cond_32

    .line 1531
    .line 1532
    move-object/from16 v31, v7

    .line 1533
    .line 1534
    iget-object v7, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1535
    .line 1536
    invoke-virtual {v7}, Lׅ/c5;->c()I

    .line 1537
    .line 1538
    .line 1539
    move-result v7

    .line 1540
    move-object/from16 v25, v10

    .line 1541
    .line 1542
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1543
    .line 1544
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 1545
    .line 1546
    .line 1547
    move-result v10

    .line 1548
    if-ne v7, v10, :cond_33

    .line 1549
    .line 1550
    iget-object v7, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1551
    .line 1552
    iget-object v7, v7, Lׅ/c5;->A:Ljava/lang/Object;

    .line 1553
    .line 1554
    check-cast v7, [J

    .line 1555
    .line 1556
    const/16 v23, 0x1

    .line 1557
    .line 1558
    aget-wide v16, v7, v23

    .line 1559
    .line 1560
    iget-object v7, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1561
    .line 1562
    iget-object v7, v7, Lׅ/c5;->A:Ljava/lang/Object;

    .line 1563
    .line 1564
    check-cast v7, [J

    .line 1565
    .line 1566
    aget-wide v18, v7, v23

    .line 1567
    .line 1568
    cmp-long v7, v16, v18

    .line 1569
    .line 1570
    if-nez v7, :cond_33

    .line 1571
    .line 1572
    iget v7, v1, Lׅ/dk0;->H:I

    .line 1573
    .line 1574
    if-lez v7, :cond_31

    .line 1575
    .line 1576
    goto :goto_2a

    .line 1577
    :cond_31
    const/4 v7, 0x0

    .line 1578
    goto :goto_2b

    .line 1579
    :cond_32
    move-object/from16 v31, v7

    .line 1580
    .line 1581
    move-object/from16 v25, v10

    .line 1582
    .line 1583
    :cond_33
    :goto_2a
    const/4 v7, 0x1

    .line 1584
    :goto_2b
    if-nez v7, :cond_35

    .line 1585
    .line 1586
    iget v10, v1, Lׅ/dk0;->К:I

    .line 1587
    .line 1588
    if-gtz v10, :cond_35

    .line 1589
    .line 1590
    iget v10, v1, Lׅ/dk0;->Н:I

    .line 1591
    .line 1592
    if-lez v10, :cond_34

    .line 1593
    .line 1594
    goto :goto_2d

    .line 1595
    :cond_34
    const/4 v10, 0x0

    .line 1596
    :goto_2c
    move/from16 v16, v7

    .line 1597
    .line 1598
    goto :goto_2e

    .line 1599
    :cond_35
    :goto_2d
    const/4 v10, 0x1

    .line 1600
    goto :goto_2c

    .line 1601
    :goto_2e
    iget v7, v1, Lׅ/dk0;->Р:I

    .line 1602
    .line 1603
    move/from16 v17, v10

    .line 1604
    .line 1605
    iget v10, v1, Lׅ/dk0;->K:I

    .line 1606
    .line 1607
    move-object/from16 v26, v9

    .line 1608
    .line 1609
    iget v9, v1, Lׅ/dk0;->К:I

    .line 1610
    .line 1611
    move/from16 v18, v12

    .line 1612
    .line 1613
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 1614
    .line 1615
    move-object/from16 v33, v8

    .line 1616
    .line 1617
    iget-object v8, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 1618
    .line 1619
    move/from16 v19, v11

    .line 1620
    .line 1621
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1622
    .line 1623
    move-object/from16 v35, v2

    .line 1624
    .line 1625
    iget v2, v1, Lׅ/dk0;->H:I

    .line 1626
    .line 1627
    move/from16 v24, v2

    .line 1628
    .line 1629
    iget v2, v1, Lׅ/dk0;->о:I

    .line 1630
    .line 1631
    invoke-static {v6, v7, v5, v10, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v4

    .line 1635
    invoke-static {v4, v0, v3, v9, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 1636
    .line 1637
    .line 1638
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1639
    .line 1640
    .line 1641
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1642
    .line 1643
    .line 1644
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1645
    .line 1646
    .line 1647
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1648
    .line 1649
    .line 1650
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1651
    .line 1652
    .line 1653
    move-object/from16 v7, v35

    .line 1654
    .line 1655
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1656
    .line 1657
    .line 1658
    move/from16 v0, v19

    .line 1659
    .line 1660
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1661
    .line 1662
    .line 1663
    move-object/from16 v8, v33

    .line 1664
    .line 1665
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1666
    .line 1667
    .line 1668
    move/from16 v0, v18

    .line 1669
    .line 1670
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1671
    .line 1672
    .line 1673
    move-object/from16 v9, v26

    .line 1674
    .line 1675
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1676
    .line 1677
    .line 1678
    move/from16 v0, v24

    .line 1679
    .line 1680
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1681
    .line 1682
    .line 1683
    move-object/from16 v10, v25

    .line 1684
    .line 1685
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1686
    .line 1687
    .line 1688
    move/from16 v0, v17

    .line 1689
    .line 1690
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1691
    .line 1692
    .line 1693
    move-object/from16 v11, v21

    .line 1694
    .line 1695
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1696
    .line 1697
    .line 1698
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1699
    .line 1700
    .line 1701
    move-object/from16 v12, v20

    .line 1702
    .line 1703
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1704
    .line 1705
    .line 1706
    move/from16 v2, v16

    .line 1707
    .line 1708
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1709
    .line 1710
    .line 1711
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v3

    .line 1715
    move-object/from16 v4, v31

    .line 1716
    .line 1717
    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1718
    .line 1719
    .line 1720
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 1721
    .line 1722
    if-nez v3, :cond_37

    .line 1723
    .line 1724
    move-object/from16 v3, v48

    .line 1725
    .line 1726
    if-eqz v3, :cond_36

    .line 1727
    .line 1728
    iget-object v4, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 1729
    .line 1730
    invoke-virtual {v4, v3}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 1731
    .line 1732
    .line 1733
    :cond_36
    new-instance v3, Landroid/content/Intent;

    .line 1734
    .line 1735
    move-object/from16 v4, v47

    .line 1736
    .line 1737
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1738
    .line 1739
    .line 1740
    :goto_2f
    move-object/from16 v4, p1

    .line 1741
    .line 1742
    move-object/from16 v5, v45

    .line 1743
    .line 1744
    const/4 v8, 0x0

    .line 1745
    goto :goto_30

    .line 1746
    :cond_37
    new-instance v3, Landroid/content/Intent;

    .line 1747
    .line 1748
    move-object/from16 v4, v46

    .line 1749
    .line 1750
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1751
    .line 1752
    .line 1753
    goto :goto_2f

    .line 1754
    :goto_30
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1755
    .line 1756
    .line 1757
    move-result v4

    .line 1758
    if-eqz v2, :cond_38

    .line 1759
    .line 1760
    or-int v4, v4, v29

    .line 1761
    .line 1762
    :cond_38
    if-eqz v0, :cond_39

    .line 1763
    .line 1764
    or-int v4, v4, v28

    .line 1765
    .line 1766
    :cond_39
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 1767
    .line 1768
    const v5, 0x7f0d0048

    .line 1769
    .line 1770
    .line 1771
    const/4 v9, 0x0

    .line 1772
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1773
    .line 1774
    .line 1775
    if-eqz v2, :cond_14

    .line 1776
    .line 1777
    move-object/from16 v2, v44

    .line 1778
    .line 1779
    goto/16 :goto_10

    .line 1780
    .line 1781
    :catchall_3
    move-exception v0

    .line 1782
    move-object v11, v7

    .line 1783
    move-object v7, v2

    .line 1784
    move-object v2, v11

    .line 1785
    move-object/from16 v12, v20

    .line 1786
    .line 1787
    move-object/from16 v11, v21

    .line 1788
    .line 1789
    :goto_31
    move-object/from16 v16, v44

    .line 1790
    .line 1791
    move-object/from16 v49, v45

    .line 1792
    .line 1793
    move-object/from16 v18, v46

    .line 1794
    .line 1795
    move-object/from16 v19, v47

    .line 1796
    .line 1797
    move-object/from16 v50, v48

    .line 1798
    .line 1799
    :goto_32
    move-object/from16 v22, v7

    .line 1800
    .line 1801
    move-object v7, v2

    .line 1802
    move-object/from16 v2, v22

    .line 1803
    .line 1804
    move-object/from16 v51, v16

    .line 1805
    .line 1806
    move-object/from16 v53, v18

    .line 1807
    .line 1808
    move-object/from16 v54, v19

    .line 1809
    .line 1810
    :goto_33
    move-object/from16 v52, v49

    .line 1811
    .line 1812
    move-object/from16 v55, v50

    .line 1813
    .line 1814
    goto/16 :goto_11

    .line 1815
    .line 1816
    :catch_3
    move-exception v0

    .line 1817
    move-object v11, v7

    .line 1818
    move-object v7, v2

    .line 1819
    move-object v2, v11

    .line 1820
    move-object/from16 v12, v20

    .line 1821
    .line 1822
    goto/16 :goto_26

    .line 1823
    .line 1824
    :catchall_4
    move-exception v0

    .line 1825
    move-object/from16 v16, v7

    .line 1826
    .line 1827
    move-object v7, v2

    .line 1828
    move-object/from16 v2, v16

    .line 1829
    .line 1830
    goto :goto_31

    .line 1831
    :catch_4
    move-exception v0

    .line 1832
    move-object/from16 v16, v7

    .line 1833
    .line 1834
    move-object v7, v2

    .line 1835
    move-object/from16 v2, v16

    .line 1836
    .line 1837
    move-object/from16 v16, v44

    .line 1838
    .line 1839
    move-object/from16 v49, v45

    .line 1840
    .line 1841
    move-object/from16 v18, v46

    .line 1842
    .line 1843
    move-object/from16 v19, v47

    .line 1844
    .line 1845
    move-object/from16 v50, v48

    .line 1846
    .line 1847
    :goto_34
    move-object/from16 v20, v12

    .line 1848
    .line 1849
    goto/16 :goto_37

    .line 1850
    .line 1851
    :catchall_5
    move-exception v0

    .line 1852
    move-object/from16 v16, v37

    .line 1853
    .line 1854
    move-object/from16 v49, v42

    .line 1855
    .line 1856
    move-object/from16 v50, v43

    .line 1857
    .line 1858
    goto :goto_32

    .line 1859
    :catch_5
    move-exception v0

    .line 1860
    move-object/from16 v16, v37

    .line 1861
    .line 1862
    move-object/from16 v49, v42

    .line 1863
    .line 1864
    move-object/from16 v50, v43

    .line 1865
    .line 1866
    goto :goto_34

    .line 1867
    :catchall_6
    move-exception v0

    .line 1868
    move-object v8, v7

    .line 1869
    move-object/from16 v16, v37

    .line 1870
    .line 1871
    move-object/from16 v49, v38

    .line 1872
    .line 1873
    move-object/from16 v18, v39

    .line 1874
    .line 1875
    move-object/from16 v19, v40

    .line 1876
    .line 1877
    move-object/from16 v50, v41

    .line 1878
    .line 1879
    move-object v7, v2

    .line 1880
    move-object v2, v12

    .line 1881
    move-object/from16 v12, v20

    .line 1882
    .line 1883
    goto :goto_32

    .line 1884
    :catch_6
    move-exception v0

    .line 1885
    move-object v8, v7

    .line 1886
    move-object/from16 v16, v37

    .line 1887
    .line 1888
    move-object/from16 v49, v38

    .line 1889
    .line 1890
    move-object/from16 v18, v39

    .line 1891
    .line 1892
    move-object/from16 v19, v40

    .line 1893
    .line 1894
    move-object/from16 v50, v41

    .line 1895
    .line 1896
    move-object v7, v2

    .line 1897
    move-object v2, v12

    .line 1898
    move-object/from16 v12, v20

    .line 1899
    .line 1900
    goto/16 :goto_37

    .line 1901
    .line 1902
    :catchall_7
    move-exception v0

    .line 1903
    move-object v2, v7

    .line 1904
    move-object/from16 v50, v9

    .line 1905
    .line 1906
    move-object v8, v11

    .line 1907
    move-object v7, v12

    .line 1908
    move-object/from16 v49, v17

    .line 1909
    .line 1910
    move-object/from16 v12, v20

    .line 1911
    .line 1912
    move-object/from16 v11, v21

    .line 1913
    .line 1914
    move-object/from16 v10, v25

    .line 1915
    .line 1916
    move-object/from16 v9, v26

    .line 1917
    .line 1918
    :goto_35
    const/high16 v29, 0x10000

    .line 1919
    .line 1920
    goto :goto_32

    .line 1921
    :catch_7
    move-exception v0

    .line 1922
    move-object v2, v7

    .line 1923
    move-object/from16 v50, v9

    .line 1924
    .line 1925
    move-object v8, v11

    .line 1926
    move-object v7, v12

    .line 1927
    move-object/from16 v49, v17

    .line 1928
    .line 1929
    move-object/from16 v12, v20

    .line 1930
    .line 1931
    move-object/from16 v11, v21

    .line 1932
    .line 1933
    move-object/from16 v10, v25

    .line 1934
    .line 1935
    move-object/from16 v9, v26

    .line 1936
    .line 1937
    :goto_36
    const/high16 v29, 0x10000

    .line 1938
    .line 1939
    goto :goto_37

    .line 1940
    :catchall_8
    move-exception v0

    .line 1941
    move-object v2, v7

    .line 1942
    move-object/from16 v50, v9

    .line 1943
    .line 1944
    move-object v8, v11

    .line 1945
    move-object v7, v12

    .line 1946
    move-object/from16 v49, v17

    .line 1947
    .line 1948
    move-object/from16 v12, v20

    .line 1949
    .line 1950
    move-object/from16 v11, v21

    .line 1951
    .line 1952
    move-object/from16 v10, v25

    .line 1953
    .line 1954
    move-object/from16 v9, v26

    .line 1955
    .line 1956
    const/high16 v28, 0x20000

    .line 1957
    .line 1958
    goto :goto_35

    .line 1959
    :catch_8
    move-exception v0

    .line 1960
    move-object v2, v7

    .line 1961
    move-object/from16 v50, v9

    .line 1962
    .line 1963
    move-object v8, v11

    .line 1964
    move-object v7, v12

    .line 1965
    move-object/from16 v49, v17

    .line 1966
    .line 1967
    move-object/from16 v12, v20

    .line 1968
    .line 1969
    move-object/from16 v11, v21

    .line 1970
    .line 1971
    move-object/from16 v10, v25

    .line 1972
    .line 1973
    move-object/from16 v9, v26

    .line 1974
    .line 1975
    const/high16 v28, 0x20000

    .line 1976
    .line 1977
    goto :goto_36

    .line 1978
    :goto_37
    :try_start_9
    const-string v12, "failed to scan"

    .line 1979
    .line 1980
    invoke-static {v2, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 1981
    .line 1982
    .line 1983
    const/16 v22, 0x0

    .line 1984
    .line 1985
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 1986
    .line 1987
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 1988
    .line 1989
    iget v12, v1, Lׅ/dk0;->K:I

    .line 1990
    .line 1991
    add-int/2addr v0, v12

    .line 1992
    iget-object v12, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 1993
    .line 1994
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 1995
    .line 1996
    .line 1997
    move-result v12

    .line 1998
    move-object/from16 v31, v2

    .line 1999
    .line 2000
    const/4 v2, -0x1

    .line 2001
    if-eq v12, v2, :cond_3a

    .line 2002
    .line 2003
    iget-object v2, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2004
    .line 2005
    invoke-virtual {v2}, Lׅ/c5;->c()I

    .line 2006
    .line 2007
    .line 2008
    move-result v2

    .line 2009
    iget-object v12, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2010
    .line 2011
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 2012
    .line 2013
    .line 2014
    move-result v12

    .line 2015
    if-ge v2, v12, :cond_3a

    .line 2016
    .line 2017
    const/4 v2, 0x1

    .line 2018
    goto :goto_38

    .line 2019
    :cond_3a
    const/4 v2, 0x0

    .line 2020
    :goto_38
    iget v12, v1, Lׅ/dk0;->К:I

    .line 2021
    .line 2022
    sub-int v12, v0, v12

    .line 2023
    .line 2024
    move/from16 v17, v12

    .line 2025
    .line 2026
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 2027
    .line 2028
    sub-int v12, v17, v12

    .line 2029
    .line 2030
    if-lez v12, :cond_3b

    .line 2031
    .line 2032
    const/4 v12, 0x1

    .line 2033
    goto :goto_39

    .line 2034
    :cond_3b
    const/4 v12, 0x0

    .line 2035
    :goto_39
    if-nez v2, :cond_3d

    .line 2036
    .line 2037
    if-nez v12, :cond_3d

    .line 2038
    .line 2039
    move-object/from16 v21, v11

    .line 2040
    .line 2041
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2042
    .line 2043
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 2044
    .line 2045
    .line 2046
    move-result v11

    .line 2047
    move-object/from16 v25, v10

    .line 2048
    .line 2049
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2050
    .line 2051
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 2052
    .line 2053
    .line 2054
    move-result v10

    .line 2055
    if-ne v11, v10, :cond_3e

    .line 2056
    .line 2057
    iget-object v10, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2058
    .line 2059
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2060
    .line 2061
    check-cast v10, [J

    .line 2062
    .line 2063
    const/16 v23, 0x1

    .line 2064
    .line 2065
    aget-wide v26, v10, v23

    .line 2066
    .line 2067
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2068
    .line 2069
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2070
    .line 2071
    check-cast v10, [J

    .line 2072
    .line 2073
    aget-wide v32, v10, v23

    .line 2074
    .line 2075
    cmp-long v10, v26, v32

    .line 2076
    .line 2077
    if-nez v10, :cond_3e

    .line 2078
    .line 2079
    iget v10, v1, Lׅ/dk0;->H:I

    .line 2080
    .line 2081
    if-lez v10, :cond_3c

    .line 2082
    .line 2083
    goto :goto_3a

    .line 2084
    :cond_3c
    const/4 v10, 0x0

    .line 2085
    goto :goto_3b

    .line 2086
    :cond_3d
    move-object/from16 v25, v10

    .line 2087
    .line 2088
    move-object/from16 v21, v11

    .line 2089
    .line 2090
    :cond_3e
    :goto_3a
    const/4 v10, 0x1

    .line 2091
    :goto_3b
    if-nez v10, :cond_40

    .line 2092
    .line 2093
    iget v11, v1, Lׅ/dk0;->К:I

    .line 2094
    .line 2095
    if-gtz v11, :cond_40

    .line 2096
    .line 2097
    iget v11, v1, Lׅ/dk0;->Н:I

    .line 2098
    .line 2099
    if-lez v11, :cond_3f

    .line 2100
    .line 2101
    goto :goto_3d

    .line 2102
    :cond_3f
    const/4 v11, 0x0

    .line 2103
    :goto_3c
    move/from16 v17, v10

    .line 2104
    .line 2105
    goto :goto_3e

    .line 2106
    :cond_40
    :goto_3d
    const/4 v11, 0x1

    .line 2107
    goto :goto_3c

    .line 2108
    :goto_3e
    iget v10, v1, Lׅ/dk0;->Р:I

    .line 2109
    .line 2110
    move/from16 v24, v11

    .line 2111
    .line 2112
    iget v11, v1, Lׅ/dk0;->K:I

    .line 2113
    .line 2114
    move-object/from16 v26, v9

    .line 2115
    .line 2116
    iget v9, v1, Lׅ/dk0;->К:I

    .line 2117
    .line 2118
    move/from16 v27, v12

    .line 2119
    .line 2120
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 2121
    .line 2122
    move-object/from16 v33, v8

    .line 2123
    .line 2124
    iget-object v8, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2125
    .line 2126
    move/from16 v30, v2

    .line 2127
    .line 2128
    iget-object v2, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2129
    .line 2130
    move-object/from16 v35, v7

    .line 2131
    .line 2132
    iget v7, v1, Lׅ/dk0;->H:I

    .line 2133
    .line 2134
    move/from16 v32, v7

    .line 2135
    .line 2136
    iget v7, v1, Lׅ/dk0;->о:I

    .line 2137
    .line 2138
    invoke-static {v6, v10, v5, v11, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v4

    .line 2142
    invoke-static {v4, v0, v3, v9, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 2143
    .line 2144
    .line 2145
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2146
    .line 2147
    .line 2148
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2149
    .line 2150
    .line 2151
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2152
    .line 2153
    .line 2154
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2155
    .line 2156
    .line 2157
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2158
    .line 2159
    .line 2160
    move-object/from16 v2, v35

    .line 2161
    .line 2162
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2163
    .line 2164
    .line 2165
    move/from16 v0, v30

    .line 2166
    .line 2167
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2168
    .line 2169
    .line 2170
    move-object/from16 v8, v33

    .line 2171
    .line 2172
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2173
    .line 2174
    .line 2175
    move/from16 v0, v27

    .line 2176
    .line 2177
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2178
    .line 2179
    .line 2180
    move-object/from16 v9, v26

    .line 2181
    .line 2182
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2183
    .line 2184
    .line 2185
    move/from16 v0, v32

    .line 2186
    .line 2187
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2188
    .line 2189
    .line 2190
    move-object/from16 v10, v25

    .line 2191
    .line 2192
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2193
    .line 2194
    .line 2195
    move/from16 v0, v24

    .line 2196
    .line 2197
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2198
    .line 2199
    .line 2200
    move-object/from16 v11, v21

    .line 2201
    .line 2202
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2203
    .line 2204
    .line 2205
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2206
    .line 2207
    .line 2208
    move-object/from16 v12, v20

    .line 2209
    .line 2210
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2211
    .line 2212
    .line 2213
    move/from16 v2, v17

    .line 2214
    .line 2215
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2216
    .line 2217
    .line 2218
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2219
    .line 2220
    .line 2221
    move-result-object v3

    .line 2222
    move-object/from16 v7, v31

    .line 2223
    .line 2224
    invoke-static {v7, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 2225
    .line 2226
    .line 2227
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 2228
    .line 2229
    if-nez v3, :cond_42

    .line 2230
    .line 2231
    move-object/from16 v3, v50

    .line 2232
    .line 2233
    if-eqz v3, :cond_41

    .line 2234
    .line 2235
    iget-object v4, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 2236
    .line 2237
    invoke-virtual {v4, v3}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 2238
    .line 2239
    .line 2240
    :cond_41
    new-instance v3, Landroid/content/Intent;

    .line 2241
    .line 2242
    move-object/from16 v4, v19

    .line 2243
    .line 2244
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 2245
    .line 2246
    .line 2247
    :goto_3f
    move-object/from16 v4, p1

    .line 2248
    .line 2249
    move-object/from16 v5, v49

    .line 2250
    .line 2251
    const/4 v8, 0x0

    .line 2252
    goto :goto_40

    .line 2253
    :cond_42
    new-instance v3, Landroid/content/Intent;

    .line 2254
    .line 2255
    move-object/from16 v4, v18

    .line 2256
    .line 2257
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 2258
    .line 2259
    .line 2260
    goto :goto_3f

    .line 2261
    :goto_40
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 2262
    .line 2263
    .line 2264
    move-result v4

    .line 2265
    if-eqz v2, :cond_43

    .line 2266
    .line 2267
    or-int v4, v4, v29

    .line 2268
    .line 2269
    :cond_43
    if-eqz v0, :cond_44

    .line 2270
    .line 2271
    or-int v4, v4, v28

    .line 2272
    .line 2273
    :cond_44
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 2274
    .line 2275
    const v5, 0x7f0d0048

    .line 2276
    .line 2277
    .line 2278
    const/4 v9, 0x0

    .line 2279
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2280
    .line 2281
    .line 2282
    if-eqz v2, :cond_14

    .line 2283
    .line 2284
    goto/16 :goto_f

    .line 2285
    .line 2286
    :catchall_9
    move-exception v0

    .line 2287
    move-object v12, v7

    .line 2288
    move-object v7, v2

    .line 2289
    move-object v2, v12

    .line 2290
    move-object/from16 v51, v16

    .line 2291
    .line 2292
    move-object/from16 v53, v18

    .line 2293
    .line 2294
    move-object/from16 v54, v19

    .line 2295
    .line 2296
    move-object/from16 v12, v20

    .line 2297
    .line 2298
    goto/16 :goto_33

    .line 2299
    .line 2300
    :goto_41
    sput v22, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 2301
    .line 2302
    move-object/from16 v16, v0

    .line 2303
    .line 2304
    iget v0, v1, Lׅ/dk0;->Р:I

    .line 2305
    .line 2306
    move/from16 v17, v0

    .line 2307
    .line 2308
    iget v0, v1, Lׅ/dk0;->K:I

    .line 2309
    .line 2310
    add-int v0, v17, v0

    .line 2311
    .line 2312
    move-object/from16 v31, v7

    .line 2313
    .line 2314
    iget-object v7, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2315
    .line 2316
    invoke-virtual {v7}, Lׅ/c5;->c()I

    .line 2317
    .line 2318
    .line 2319
    move-result v7

    .line 2320
    move-object/from16 v20, v12

    .line 2321
    .line 2322
    const/4 v12, -0x1

    .line 2323
    if-eq v7, v12, :cond_45

    .line 2324
    .line 2325
    iget-object v7, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2326
    .line 2327
    invoke-virtual {v7}, Lׅ/c5;->c()I

    .line 2328
    .line 2329
    .line 2330
    move-result v7

    .line 2331
    iget-object v12, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2332
    .line 2333
    invoke-virtual {v12}, Lׅ/c5;->c()I

    .line 2334
    .line 2335
    .line 2336
    move-result v12

    .line 2337
    if-ge v7, v12, :cond_45

    .line 2338
    .line 2339
    const/4 v7, 0x1

    .line 2340
    goto :goto_42

    .line 2341
    :cond_45
    const/4 v7, 0x0

    .line 2342
    :goto_42
    iget v12, v1, Lׅ/dk0;->К:I

    .line 2343
    .line 2344
    sub-int v12, v0, v12

    .line 2345
    .line 2346
    move/from16 v17, v12

    .line 2347
    .line 2348
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 2349
    .line 2350
    sub-int v12, v17, v12

    .line 2351
    .line 2352
    if-lez v12, :cond_46

    .line 2353
    .line 2354
    const/4 v12, 0x1

    .line 2355
    goto :goto_43

    .line 2356
    :cond_46
    const/4 v12, 0x0

    .line 2357
    :goto_43
    if-nez v7, :cond_48

    .line 2358
    .line 2359
    if-nez v12, :cond_48

    .line 2360
    .line 2361
    move-object/from16 v21, v11

    .line 2362
    .line 2363
    iget-object v11, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2364
    .line 2365
    invoke-virtual {v11}, Lׅ/c5;->c()I

    .line 2366
    .line 2367
    .line 2368
    move-result v11

    .line 2369
    move-object/from16 v25, v10

    .line 2370
    .line 2371
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2372
    .line 2373
    invoke-virtual {v10}, Lׅ/c5;->c()I

    .line 2374
    .line 2375
    .line 2376
    move-result v10

    .line 2377
    if-ne v11, v10, :cond_49

    .line 2378
    .line 2379
    iget-object v10, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2380
    .line 2381
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2382
    .line 2383
    check-cast v10, [J

    .line 2384
    .line 2385
    const/16 v23, 0x1

    .line 2386
    .line 2387
    aget-wide v17, v10, v23

    .line 2388
    .line 2389
    iget-object v10, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2390
    .line 2391
    iget-object v10, v10, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2392
    .line 2393
    check-cast v10, [J

    .line 2394
    .line 2395
    aget-wide v26, v10, v23

    .line 2396
    .line 2397
    cmp-long v10, v17, v26

    .line 2398
    .line 2399
    if-nez v10, :cond_49

    .line 2400
    .line 2401
    iget v10, v1, Lׅ/dk0;->H:I

    .line 2402
    .line 2403
    if-lez v10, :cond_47

    .line 2404
    .line 2405
    goto :goto_44

    .line 2406
    :cond_47
    const/4 v10, 0x0

    .line 2407
    goto :goto_45

    .line 2408
    :cond_48
    move-object/from16 v25, v10

    .line 2409
    .line 2410
    move-object/from16 v21, v11

    .line 2411
    .line 2412
    :cond_49
    :goto_44
    const/4 v10, 0x1

    .line 2413
    :goto_45
    if-nez v10, :cond_4b

    .line 2414
    .line 2415
    iget v11, v1, Lׅ/dk0;->К:I

    .line 2416
    .line 2417
    if-gtz v11, :cond_4b

    .line 2418
    .line 2419
    iget v11, v1, Lׅ/dk0;->Н:I

    .line 2420
    .line 2421
    if-lez v11, :cond_4a

    .line 2422
    .line 2423
    goto :goto_47

    .line 2424
    :cond_4a
    const/4 v11, 0x0

    .line 2425
    :goto_46
    move/from16 v17, v10

    .line 2426
    .line 2427
    goto :goto_48

    .line 2428
    :cond_4b
    :goto_47
    const/4 v11, 0x1

    .line 2429
    goto :goto_46

    .line 2430
    :goto_48
    iget v10, v1, Lׅ/dk0;->Р:I

    .line 2431
    .line 2432
    move/from16 v18, v11

    .line 2433
    .line 2434
    iget v11, v1, Lׅ/dk0;->K:I

    .line 2435
    .line 2436
    move-object/from16 v26, v9

    .line 2437
    .line 2438
    iget v9, v1, Lׅ/dk0;->К:I

    .line 2439
    .line 2440
    move/from16 v19, v12

    .line 2441
    .line 2442
    iget v12, v1, Lׅ/dk0;->Н:I

    .line 2443
    .line 2444
    move-object/from16 v33, v8

    .line 2445
    .line 2446
    iget-object v8, v1, Lׅ/dk0;->X:Lׅ/c5;

    .line 2447
    .line 2448
    move/from16 v24, v7

    .line 2449
    .line 2450
    iget-object v7, v1, Lׅ/dk0;->x:Lׅ/c5;

    .line 2451
    .line 2452
    move-object/from16 v35, v2

    .line 2453
    .line 2454
    iget v2, v1, Lׅ/dk0;->H:I

    .line 2455
    .line 2456
    move/from16 v27, v2

    .line 2457
    .line 2458
    iget v2, v1, Lׅ/dk0;->о:I

    .line 2459
    .line 2460
    invoke-static {v6, v10, v5, v11, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 2461
    .line 2462
    .line 2463
    move-result-object v4

    .line 2464
    invoke-static {v4, v0, v3, v9, v15}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 2465
    .line 2466
    .line 2467
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2468
    .line 2469
    .line 2470
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2471
    .line 2472
    .line 2473
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2474
    .line 2475
    .line 2476
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2477
    .line 2478
    .line 2479
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2480
    .line 2481
    .line 2482
    move-object/from16 v7, v35

    .line 2483
    .line 2484
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2485
    .line 2486
    .line 2487
    move/from16 v0, v24

    .line 2488
    .line 2489
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2490
    .line 2491
    .line 2492
    move-object/from16 v8, v33

    .line 2493
    .line 2494
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2495
    .line 2496
    .line 2497
    move/from16 v0, v19

    .line 2498
    .line 2499
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2500
    .line 2501
    .line 2502
    move-object/from16 v9, v26

    .line 2503
    .line 2504
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2505
    .line 2506
    .line 2507
    move/from16 v0, v27

    .line 2508
    .line 2509
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2510
    .line 2511
    .line 2512
    move-object/from16 v10, v25

    .line 2513
    .line 2514
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2515
    .line 2516
    .line 2517
    move/from16 v0, v18

    .line 2518
    .line 2519
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2520
    .line 2521
    .line 2522
    move-object/from16 v11, v21

    .line 2523
    .line 2524
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2525
    .line 2526
    .line 2527
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2528
    .line 2529
    .line 2530
    move-object/from16 v12, v20

    .line 2531
    .line 2532
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2533
    .line 2534
    .line 2535
    move/from16 v2, v17

    .line 2536
    .line 2537
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2538
    .line 2539
    .line 2540
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2541
    .line 2542
    .line 2543
    move-result-object v3

    .line 2544
    move-object/from16 v4, v31

    .line 2545
    .line 2546
    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 2547
    .line 2548
    .line 2549
    iget-boolean v3, v1, Lׅ/dk0;->A:Z

    .line 2550
    .line 2551
    if-nez v3, :cond_4d

    .line 2552
    .line 2553
    move-object/from16 v3, v55

    .line 2554
    .line 2555
    if-eqz v3, :cond_4c

    .line 2556
    .line 2557
    iget-object v4, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 2558
    .line 2559
    invoke-virtual {v4, v3}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 2560
    .line 2561
    .line 2562
    :cond_4c
    new-instance v3, Landroid/content/Intent;

    .line 2563
    .line 2564
    move-object/from16 v4, v54

    .line 2565
    .line 2566
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 2567
    .line 2568
    .line 2569
    :goto_49
    move-object/from16 v4, p1

    .line 2570
    .line 2571
    move-object/from16 v5, v52

    .line 2572
    .line 2573
    const/4 v8, 0x0

    .line 2574
    goto :goto_4a

    .line 2575
    :cond_4d
    new-instance v3, Landroid/content/Intent;

    .line 2576
    .line 2577
    move-object/from16 v4, v53

    .line 2578
    .line 2579
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 2580
    .line 2581
    .line 2582
    goto :goto_49

    .line 2583
    :goto_4a
    invoke-virtual {v4, v5, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 2584
    .line 2585
    .line 2586
    move-result v4

    .line 2587
    if-eqz v2, :cond_4e

    .line 2588
    .line 2589
    or-int v4, v4, v29

    .line 2590
    .line 2591
    :cond_4e
    if-eqz v0, :cond_4f

    .line 2592
    .line 2593
    or-int v4, v4, v28

    .line 2594
    .line 2595
    :cond_4f
    iget-object v0, v1, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 2596
    .line 2597
    const v5, 0x7f0d0048

    .line 2598
    .line 2599
    .line 2600
    const/4 v9, 0x0

    .line 2601
    invoke-interface {v0, v5, v2, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2602
    .line 2603
    .line 2604
    if-eqz v2, :cond_50

    .line 2605
    .line 2606
    move-object/from16 v2, v51

    .line 2607
    .line 2608
    const/4 v8, 0x1

    .line 2609
    invoke-virtual {v3, v2, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 2610
    .line 2611
    .line 2612
    :cond_50
    iget-object v0, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 2613
    .line 2614
    invoke-virtual {v0, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 2615
    .line 2616
    .line 2617
    throw v16
.end method

.method public final В(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Lׅ/hn1;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const-string v8, "PRAGMA synchronous=1"

    .line 6
    .line 7
    const-string v0, "Imported playlists="

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    invoke-static {v9}, Landroid/os/Process;->setThreadPriority(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v10

    .line 17
    const/16 v3, 0x3e8

    .line 18
    .line 19
    int-to-long v3, v3

    .line 20
    div-long v3, v10, v3

    .line 21
    .line 22
    iput-wide v3, v1, Lׅ/dk0;->o:J

    .line 23
    .line 24
    const-string v3, "PRAGMA synchronous=0"

    .line 25
    .line 26
    const-string v12, "LibraryScanner3"

    .line 27
    .line 28
    invoke-static {v2, v12, v3}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v5, Lׅ/ck0;

    .line 32
    .line 33
    invoke-direct {v5, v1}, Lׅ/ck0;-><init>(Lׅ/dk0;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    new-instance v4, Lׅ/zj;

    .line 37
    .line 38
    iget-object v3, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 39
    .line 40
    iget-wide v6, v1, Lׅ/dk0;->o:J

    .line 41
    .line 42
    invoke-direct {v4, v3, v2, v6, v7}, Lׅ/zj;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_23

    .line 43
    .line 44
    .line 45
    :try_start_1
    new-instance v15, Lׅ/sl1;

    .line 46
    .line 47
    invoke-direct {v15}, Lׅ/sl1;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_20

    .line 48
    .line 49
    .line 50
    :try_start_2
    iget-boolean v3, v1, Lׅ/dk0;->х:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_18

    .line 51
    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    :try_start_3
    invoke-virtual/range {p0 .. p2}, Lׅ/dk0;->B(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    :goto_0
    move-object v3, v0

    .line 60
    move-object v14, v1

    .line 61
    move-object v13, v4

    .line 62
    move-object v9, v5

    .line 63
    move-object v1, v15

    .line 64
    :goto_1
    const-wide/16 v18, 0x0

    .line 65
    .line 66
    goto/16 :goto_1c

    .line 67
    .line 68
    :cond_0
    :goto_2
    :try_start_4
    iget-boolean v3, v1, Lׅ/dk0;->О:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_18

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    :try_start_5
    invoke-static {v2}, Lׅ/dk0;->X(Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 73
    .line 74
    .line 75
    :cond_1
    :try_start_6
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1d

    .line 76
    .line 77
    .line 78
    :try_start_7
    sget-object v3, Lׅ/dk0;->c:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 81
    .line 82
    .line 83
    move-result-object v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_19

    .line 84
    :try_start_8
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1a

    .line 88
    .line 89
    .line 90
    :try_start_9
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_19

    .line 91
    .line 92
    .line 93
    :try_start_a
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1d

    .line 94
    .line 95
    .line 96
    :try_start_b
    iget-wide v6, v1, Lׅ/dk0;->o:J
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_18

    .line 97
    .line 98
    move-object v3, v2

    .line 99
    move-object/from16 v2, p1

    .line 100
    .line 101
    :try_start_c
    invoke-virtual/range {v1 .. v7}, Lׅ/dk0;->A(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Lׅ/zj;Lׅ/ck0;J)Lׅ/gz1;

    .line 102
    .line 103
    .line 104
    move-result-object v6
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_17

    .line 105
    :try_start_d
    sget-object v2, Lׅ/gz1;->A:Lׅ/gz1;

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    if-eq v6, v2, :cond_1c

    .line 109
    .line 110
    sget-boolean v2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 111
    .line 112
    sget-boolean v2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 113
    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    move-object/from16 v2, p2

    .line 117
    .line 118
    move-object v14, v1

    .line 119
    move-object v7, v3

    .line 120
    move-object v13, v4

    .line 121
    move-object v9, v5

    .line 122
    move-object v1, v15

    .line 123
    goto/16 :goto_19

    .line 124
    .line 125
    :cond_2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 126
    .line 127
    .line 128
    move-result-wide v16

    .line 129
    iget-boolean v2, v1, Lׅ/dk0;->р:Z
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_14

    .line 130
    .line 131
    const/4 v6, 0x0

    .line 132
    if-eqz v2, :cond_3

    .line 133
    .line 134
    :try_start_e
    iget-object v2, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 135
    .line 136
    iget-object v7, v1, Lׅ/dk0;->А:Lׅ/mg1;

    .line 137
    .line 138
    invoke-static {v2, v7, v9}, Lׅ/uh;->С(Landroid/content/Context;Lׅ/mg1;Z)[I

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-eqz v2, :cond_3

    .line 143
    .line 144
    aget v2, v2, v6

    .line 145
    .line 146
    if-lez v2, :cond_3

    .line 147
    .line 148
    new-instance v7, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :catchall_1
    move-exception v0

    .line 165
    move-object/from16 v2, p2

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_3
    :goto_3
    :try_start_f
    iget-boolean v0, v1, Lׅ/dk0;->Х:Z
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_14

    .line 169
    .line 170
    if-eqz v0, :cond_4

    .line 171
    .line 172
    :try_start_10
    new-instance v0, Lׅ/gr;

    .line 173
    .line 174
    iget-object v2, v1, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 175
    .line 176
    move-object v7, v3

    .line 177
    iget-object v3, v1, Lׅ/dk0;->А:Lׅ/mg1;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 178
    .line 179
    move-object/from16 v18, v5

    .line 180
    .line 181
    const/16 v19, 0x0

    .line 182
    .line 183
    :try_start_11
    iget-wide v5, v1, Lׅ/dk0;->o:J

    .line 184
    .line 185
    move-object/from16 v20, v7

    .line 186
    .line 187
    iget-boolean v7, v1, Lׅ/dk0;->х:Z
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 188
    .line 189
    move-object v14, v1

    .line 190
    move-object v1, v2

    .line 191
    move-object/from16 v22, v18

    .line 192
    .line 193
    move-object/from16 v9, v20

    .line 194
    .line 195
    const/4 v13, 0x0

    .line 196
    const/16 v21, 0x1

    .line 197
    .line 198
    move-object/from16 v2, p2

    .line 199
    .line 200
    :try_start_12
    invoke-direct/range {v0 .. v7}, Lׅ/gr;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/zj;JZ)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_2

    .line 201
    .line 202
    .line 203
    move-object v1, v4

    .line 204
    move-object v3, v0

    .line 205
    goto :goto_5

    .line 206
    :catchall_2
    move-exception v0

    .line 207
    move-object v1, v4

    .line 208
    :goto_4
    move-object v3, v0

    .line 209
    move-object v13, v1

    .line 210
    move-object v1, v15

    .line 211
    move-object/from16 v9, v22

    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :catchall_3
    move-exception v0

    .line 216
    move-object/from16 v2, p2

    .line 217
    .line 218
    move-object v14, v1

    .line 219
    move-object v1, v4

    .line 220
    move-object/from16 v22, v18

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :catchall_4
    move-exception v0

    .line 224
    move-object/from16 v2, p2

    .line 225
    .line 226
    move-object v14, v1

    .line 227
    move-object v1, v4

    .line 228
    move-object/from16 v22, v5

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_4
    move-object/from16 v2, p2

    .line 232
    .line 233
    move-object v14, v1

    .line 234
    move-object v9, v3

    .line 235
    move-object v1, v4

    .line 236
    move-object/from16 v22, v5

    .line 237
    .line 238
    const/4 v13, 0x0

    .line 239
    const/16 v21, 0x1

    .line 240
    .line 241
    :goto_5
    if-eqz v3, :cond_6

    .line 242
    .line 243
    move-object/from16 v0, p1

    .line 244
    .line 245
    :try_start_13
    invoke-virtual {v3, v0, v15}, Lׅ/gr;->A(Lcom/auris/audioplayer/rest/RestProvider;Lׅ/sl1;)Lׅ/fr;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    sget-object v4, Lׅ/fr;->A:Lׅ/fr;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 250
    .line 251
    if-ne v0, v4, :cond_6

    .line 252
    .line 253
    :try_start_14
    invoke-virtual {v3}, Lׅ/gr;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_7

    .line 254
    .line 255
    .line 256
    :try_start_15
    invoke-static {v15, v9}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    .line 257
    .line 258
    .line 259
    :try_start_16
    invoke-static {v1, v9}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_5

    .line 267
    .line 268
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 269
    .line 270
    .line 271
    :cond_5
    invoke-static {v2, v12, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :catchall_5
    move-exception v0

    .line 276
    move-object/from16 v9, v22

    .line 277
    .line 278
    :goto_6
    const-wide/16 v18, 0x0

    .line 279
    .line 280
    goto/16 :goto_1e

    .line 281
    .line 282
    :catchall_6
    move-exception v0

    .line 283
    move-object v13, v1

    .line 284
    move-object/from16 v9, v22

    .line 285
    .line 286
    const-wide/16 v18, 0x0

    .line 287
    .line 288
    :goto_7
    move-object v1, v0

    .line 289
    goto/16 :goto_1d

    .line 290
    .line 291
    :catchall_7
    move-exception v0

    .line 292
    goto :goto_4

    .line 293
    :catchall_8
    move-exception v0

    .line 294
    move-object v13, v1

    .line 295
    move-object v1, v15

    .line 296
    move-object/from16 v9, v22

    .line 297
    .line 298
    const-wide/16 v18, 0x0

    .line 299
    .line 300
    move-object v15, v3

    .line 301
    goto/16 :goto_14

    .line 302
    .line 303
    :cond_6
    :try_start_17
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 304
    .line 305
    .line 306
    move-result v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_11

    .line 307
    if-nez v0, :cond_7

    .line 308
    .line 309
    :try_start_18
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_8

    .line 310
    .line 311
    .line 312
    :cond_7
    :try_start_19
    iget v0, v14, Lׅ/dk0;->у:I

    .line 313
    .line 314
    if-ltz v0, :cond_8

    .line 315
    .line 316
    const-string v4, "folder_files"

    .line 317
    .line 318
    new-instance v5, Ljava/lang/StringBuilder;

    .line 319
    .line 320
    const-string v6, "cue_folder_id IS NULL AND duration>0 AND duration<"

    .line 321
    .line 322
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {v2, v4, v0, v9}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    iput v0, v14, Lׅ/dk0;->К:I

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_8
    iput v13, v14, Lׅ/dk0;->К:I
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    .line 340
    .line 341
    :goto_8
    if-eqz v3, :cond_9

    .line 342
    .line 343
    :try_start_1a
    invoke-virtual {v3}, Lׅ/gr;->А()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_8

    .line 344
    .line 345
    .line 346
    :cond_9
    :try_start_1b
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 347
    .line 348
    .line 349
    move-result v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_11

    .line 350
    if-eqz v0, :cond_a

    .line 351
    .line 352
    :try_start_1c
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_8

    .line 356
    .line 357
    .line 358
    :cond_a
    :try_start_1d
    iget-object v0, v14, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 359
    .line 360
    iget-boolean v4, v14, Lׅ/dk0;->х:Z
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_11

    .line 361
    .line 362
    if-nez v4, :cond_c

    .line 363
    .line 364
    :try_start_1e
    iget-boolean v4, v14, Lׅ/dk0;->p:Z
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_8

    .line 365
    .line 366
    if-eqz v4, :cond_b

    .line 367
    .line 368
    goto :goto_9

    .line 369
    :cond_b
    const/4 v6, 0x0

    .line 370
    goto :goto_a

    .line 371
    :cond_c
    :goto_9
    const/4 v6, 0x1

    .line 372
    :goto_a
    :try_start_1f
    iget-wide v4, v14, Lׅ/dk0;->o:J

    .line 373
    .line 374
    new-instance v7, Lׅ/О;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_11

    .line 375
    .line 376
    const/16 v13, 0x10

    .line 377
    .line 378
    move-object/from16 v9, v22

    .line 379
    .line 380
    :try_start_20
    invoke-direct {v7, v13, v9}, Lׅ/О;-><init>(ILjava/lang/Object;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 381
    .line 382
    .line 383
    move-object v13, v1

    .line 384
    move-object v1, v2

    .line 385
    move-object v2, v15

    .line 386
    move-object v15, v3

    .line 387
    move v3, v6

    .line 388
    move-wide v5, v4

    .line 389
    move-object/from16 v4, p3

    .line 390
    .line 391
    :try_start_21
    invoke-static/range {v0 .. v7}, Lׅ/lp1;->d(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;ZLׅ/hn1;JLׅ/О;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_f

    .line 392
    .line 393
    .line 394
    move-object/from16 v23, v2

    .line 395
    .line 396
    move-object v2, v1

    .line 397
    move-object/from16 v1, v23

    .line 398
    .line 399
    :try_start_22
    iget v0, v9, Lׅ/ck0;->В:I

    .line 400
    .line 401
    iget v3, v9, Lׅ/ck0;->B:I

    .line 402
    .line 403
    invoke-virtual {v14, v0, v3}, Lׅ/dk0;->Х(II)V

    .line 404
    .line 405
    .line 406
    iget v0, v14, Lׅ/dk0;->о:I

    .line 407
    .line 408
    iget-object v3, v14, Lׅ/dk0;->В:Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 409
    .line 410
    iget-boolean v4, v14, Lׅ/dk0;->х:Z

    .line 411
    .line 412
    iget-object v5, v14, Lׅ/dk0;->y:Ljava/lang/String;

    .line 413
    .line 414
    new-instance v6, Lׅ/mo0;

    .line 415
    .line 416
    invoke-direct {v6, v3, v2, v1}, Lׅ/mo0;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_9

    .line 417
    .line 418
    .line 419
    :try_start_23
    sget-boolean v3, Lׅ/mo0;->y:Z

    .line 420
    .line 421
    if-eqz v3, :cond_d

    .line 422
    .line 423
    goto :goto_b

    .line 424
    :cond_d
    const-string v3, "CREATE TABLE IF NOT EXISTS lrc_resolve_state (_id INTEGER PRIMARY KEY CHECK(_id = 1))"

    .line 425
    .line 426
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    sput-boolean v21, Lׅ/mo0;->y:Z

    .line 430
    .line 431
    :goto_b
    if-eqz v4, :cond_f

    .line 432
    .line 433
    const-string v3, "lrc_files.tag_status"

    .line 434
    .line 435
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    new-instance v7, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    move/from16 v21, v0

    .line 442
    .line 443
    const-string v0, "UPDATE lrc_files SET tag_status=0 WHERE "

    .line 444
    .line 445
    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    const-string v0, " IS NOT 0"

    .line 452
    .line 453
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    if-eqz v5, :cond_e

    .line 461
    .line 462
    const-string v3, "lrc_files.folder_path"

    .line 463
    .line 464
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    new-instance v7, Ljava/lang/StringBuilder;

    .line 469
    .line 470
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    const-string v0, " AND "

    .line 477
    .line 478
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    const-string v0, " LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 485
    .line 486
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    filled-new-array {v5}, [Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    invoke-virtual {v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 498
    .line 499
    .line 500
    goto :goto_c

    .line 501
    :cond_e
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    goto :goto_c

    .line 505
    :cond_f
    move/from16 v21, v0

    .line 506
    .line 507
    :goto_c
    invoke-static {v6, v4, v5}, Lׅ/mo0;->В(Lׅ/mo0;ZLjava/lang/String;)I

    .line 508
    .line 509
    .line 510
    move-result v0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_e

    .line 511
    :try_start_24
    iget-object v3, v6, Lׅ/mo0;->x:Ljava/util/concurrent/ExecutorService;

    .line 512
    .line 513
    if-eqz v3, :cond_10

    .line 514
    .line 515
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    :cond_10
    add-int v0, v21, v0

    .line 519
    .line 520
    iput v0, v14, Lׅ/dk0;->о:I

    .line 521
    .line 522
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    if-nez v0, :cond_11

    .line 527
    .line 528
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 529
    .line 530
    .line 531
    goto :goto_e

    .line 532
    :catchall_9
    move-exception v0

    .line 533
    :goto_d
    const-wide/16 v18, 0x0

    .line 534
    .line 535
    goto/16 :goto_14

    .line 536
    .line 537
    :cond_11
    :goto_e
    iget-object v0, v14, Lׅ/dk0;->А:Lׅ/mg1;

    .line 538
    .line 539
    invoke-virtual {v0, v2}, Lׅ/mg1;->Н(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 540
    .line 541
    .line 542
    iget-boolean v0, v14, Lׅ/dk0;->A:Z

    .line 543
    .line 544
    if-nez v0, :cond_12

    .line 545
    .line 546
    sget-object v0, Lׅ/b40;->o1:Lׅ/xu1;

    .line 547
    .line 548
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 549
    .line 550
    if-nez v0, :cond_13

    .line 551
    .line 552
    :cond_12
    iget-boolean v0, v14, Lׅ/dk0;->P:Z

    .line 553
    .line 554
    if-eqz v0, :cond_14

    .line 555
    .line 556
    :cond_13
    iget-object v0, v14, Lׅ/dk0;->А:Lׅ/mg1;

    .line 557
    .line 558
    invoke-virtual {v0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    invoke-virtual {v0, v2}, Lׅ/ri1;->c1(Landroid/database/sqlite/SQLiteDatabase;)I

    .line 563
    .line 564
    .line 565
    move-result v0

    .line 566
    iput v0, v14, Lׅ/dk0;->H:I

    .line 567
    .line 568
    :cond_14
    invoke-static {v2}, Lׅ/qq0;->d(Landroid/database/sqlite/SQLiteDatabase;)Lׅ/c5;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    iput-object v0, v14, Lׅ/dk0;->x:Lׅ/c5;

    .line 573
    .line 574
    invoke-virtual {v14, v2}, Lׅ/dk0;->х(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    if-eqz v0, :cond_15

    .line 582
    .line 583
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 584
    .line 585
    .line 586
    :cond_15
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 587
    .line 588
    .line 589
    move-result-wide v3
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_9

    .line 590
    sub-long v3, v3, v16

    .line 591
    .line 592
    if-eqz v15, :cond_16

    .line 593
    .line 594
    :try_start_25
    iget v6, v15, Lׅ/gr;->y:I

    .line 595
    .line 596
    goto :goto_f

    .line 597
    :catchall_a
    move-exception v0

    .line 598
    move-wide/from16 v18, v3

    .line 599
    .line 600
    goto/16 :goto_14

    .line 601
    .line 602
    :cond_16
    const/4 v6, 0x0

    .line 603
    :goto_f
    iput v6, v14, Lׅ/dk0;->Н:I

    .line 604
    .line 605
    if-eqz v15, :cond_17

    .line 606
    .line 607
    iget v6, v15, Lׅ/gr;->x:I

    .line 608
    .line 609
    goto :goto_10

    .line 610
    :cond_17
    const/4 v6, 0x0

    .line 611
    :goto_10
    iput v6, v14, Lׅ/dk0;->K:I
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_a

    .line 612
    .line 613
    if-eqz v15, :cond_18

    .line 614
    .line 615
    :try_start_26
    invoke-virtual {v15}, Lׅ/gr;->close()V
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_b

    .line 616
    .line 617
    .line 618
    :cond_18
    const/4 v7, 0x0

    .line 619
    goto :goto_12

    .line 620
    :catchall_b
    move-exception v0

    .line 621
    move-wide/from16 v18, v3

    .line 622
    .line 623
    :goto_11
    move-object v3, v0

    .line 624
    goto/16 :goto_1c

    .line 625
    .line 626
    :goto_12
    :try_start_27
    invoke-static {v1, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_d

    .line 627
    .line 628
    .line 629
    :try_start_28
    invoke-static {v13, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_c

    .line 630
    .line 631
    .line 632
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    if-eqz v0, :cond_19

    .line 637
    .line 638
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 639
    .line 640
    .line 641
    :cond_19
    invoke-static {v2, v12, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    goto/16 :goto_1f

    .line 645
    .line 646
    :catchall_c
    move-exception v0

    .line 647
    move-wide/from16 v18, v3

    .line 648
    .line 649
    goto/16 :goto_1e

    .line 650
    .line 651
    :catchall_d
    move-exception v0

    .line 652
    move-object v1, v0

    .line 653
    move-wide/from16 v18, v3

    .line 654
    .line 655
    goto/16 :goto_1d

    .line 656
    .line 657
    :catchall_e
    move-exception v0

    .line 658
    :try_start_29
    iget-object v3, v6, Lׅ/mo0;->x:Ljava/util/concurrent/ExecutorService;

    .line 659
    .line 660
    if-eqz v3, :cond_1a

    .line 661
    .line 662
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 663
    .line 664
    .line 665
    :cond_1a
    throw v0
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_9

    .line 666
    :catchall_f
    move-exception v0

    .line 667
    move-object/from16 v23, v2

    .line 668
    .line 669
    move-object v2, v1

    .line 670
    move-object/from16 v1, v23

    .line 671
    .line 672
    goto/16 :goto_d

    .line 673
    .line 674
    :catchall_10
    move-exception v0

    .line 675
    move-object v13, v1

    .line 676
    move-object v1, v15

    .line 677
    :goto_13
    move-object v15, v3

    .line 678
    goto/16 :goto_d

    .line 679
    .line 680
    :catchall_11
    move-exception v0

    .line 681
    move-object v13, v1

    .line 682
    move-object v1, v15

    .line 683
    move-object/from16 v9, v22

    .line 684
    .line 685
    goto :goto_13

    .line 686
    :catchall_12
    move-exception v0

    .line 687
    move-object v13, v1

    .line 688
    move-object v1, v15

    .line 689
    move-object/from16 v9, v22

    .line 690
    .line 691
    goto :goto_13

    .line 692
    :goto_14
    if-eqz v15, :cond_1b

    .line 693
    .line 694
    :try_start_2a
    invoke-virtual {v15}, Lׅ/gr;->close()V

    .line 695
    .line 696
    .line 697
    goto :goto_15

    .line 698
    :catchall_13
    move-exception v0

    .line 699
    goto :goto_11

    .line 700
    :cond_1b
    :goto_15
    throw v0
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_13

    .line 701
    :catchall_14
    move-exception v0

    .line 702
    move-object/from16 v2, p2

    .line 703
    .line 704
    :goto_16
    move-object v14, v1

    .line 705
    :goto_17
    move-object v13, v4

    .line 706
    move-object v9, v5

    .line 707
    move-object v1, v15

    .line 708
    :goto_18
    move-object v3, v0

    .line 709
    goto/16 :goto_1

    .line 710
    .line 711
    :cond_1c
    move-object/from16 v2, p2

    .line 712
    .line 713
    move-object v14, v1

    .line 714
    move-object v13, v4

    .line 715
    move-object v9, v5

    .line 716
    move-object v1, v15

    .line 717
    move-object v7, v3

    .line 718
    :goto_19
    :try_start_2b
    invoke-static {v1, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_16

    .line 719
    .line 720
    .line 721
    :try_start_2c
    invoke-static {v13, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_15

    .line 722
    .line 723
    .line 724
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 725
    .line 726
    .line 727
    move-result v0

    .line 728
    if-eqz v0, :cond_1d

    .line 729
    .line 730
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 731
    .line 732
    .line 733
    :cond_1d
    invoke-static {v2, v12, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    return-void

    .line 737
    :catchall_15
    move-exception v0

    .line 738
    goto/16 :goto_6

    .line 739
    .line 740
    :catchall_16
    move-exception v0

    .line 741
    :goto_1a
    move-object v1, v0

    .line 742
    const-wide/16 v18, 0x0

    .line 743
    .line 744
    goto :goto_1d

    .line 745
    :catchall_17
    move-exception v0

    .line 746
    move-object v14, v1

    .line 747
    move-object v2, v3

    .line 748
    goto :goto_17

    .line 749
    :catchall_18
    move-exception v0

    .line 750
    goto :goto_16

    .line 751
    :catchall_19
    move-exception v0

    .line 752
    move-object v14, v1

    .line 753
    move-object v13, v4

    .line 754
    move-object v9, v5

    .line 755
    move-object v1, v15

    .line 756
    goto :goto_1b

    .line 757
    :catchall_1a
    move-exception v0

    .line 758
    move-object v14, v1

    .line 759
    move-object v13, v4

    .line 760
    move-object v9, v5

    .line 761
    move-object v1, v15

    .line 762
    :try_start_2d
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 763
    .line 764
    .line 765
    throw v0
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_1b

    .line 766
    :catchall_1b
    move-exception v0

    .line 767
    :goto_1b
    :try_start_2e
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 768
    .line 769
    .line 770
    throw v0
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_1c

    .line 771
    :catchall_1c
    move-exception v0

    .line 772
    goto :goto_18

    .line 773
    :catchall_1d
    move-exception v0

    .line 774
    move-object v14, v1

    .line 775
    goto :goto_17

    .line 776
    :goto_1c
    :try_start_2f
    throw v3
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_1e

    .line 777
    :catchall_1e
    move-exception v0

    .line 778
    :try_start_30
    invoke-static {v1, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 779
    .line 780
    .line 781
    throw v0
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_1f

    .line 782
    :catchall_1f
    move-exception v0

    .line 783
    goto/16 :goto_7

    .line 784
    .line 785
    :catchall_20
    move-exception v0

    .line 786
    move-object v14, v1

    .line 787
    move-object v13, v4

    .line 788
    move-object v9, v5

    .line 789
    goto :goto_1a

    .line 790
    :goto_1d
    :try_start_31
    throw v1
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_21

    .line 791
    :catchall_21
    move-exception v0

    .line 792
    :try_start_32
    invoke-static {v13, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 793
    .line 794
    .line 795
    throw v0
    :try_end_32
    .catchall {:try_start_32 .. :try_end_32} :catchall_22

    .line 796
    :catchall_22
    move-exception v0

    .line 797
    goto :goto_1e

    .line 798
    :catchall_23
    move-exception v0

    .line 799
    move-object v14, v1

    .line 800
    move-object v9, v5

    .line 801
    goto/16 :goto_6

    .line 802
    .line 803
    :goto_1e
    :try_start_33
    const-string v1, "failed processFiles"

    .line 804
    .line 805
    invoke-static {v12, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_27

    .line 806
    .line 807
    .line 808
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-eqz v0, :cond_1e

    .line 813
    .line 814
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 815
    .line 816
    .line 817
    :cond_1e
    invoke-static {v2, v12, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    move-wide/from16 v3, v18

    .line 821
    .line 822
    :goto_1f
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 823
    .line 824
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 825
    .line 826
    if-eqz v0, :cond_1f

    .line 827
    .line 828
    return-void

    .line 829
    :cond_1f
    iget-boolean v0, v14, Lׅ/dk0;->х:Z

    .line 830
    .line 831
    if-eqz v0, :cond_21

    .line 832
    .line 833
    :try_start_34
    const-string v0, "PRAGMA wal_checkpoint"
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_26

    .line 834
    .line 835
    :try_start_35
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 836
    .line 837
    .line 838
    move-result-object v1
    :try_end_35
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_35 .. :try_end_35} :catch_0
    .catchall {:try_start_35 .. :try_end_35} :catchall_26

    .line 839
    :try_start_36
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;
    :try_end_36
    .catchall {:try_start_36 .. :try_end_36} :catchall_24

    .line 840
    .line 841
    .line 842
    :try_start_37
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_37
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_37 .. :try_end_37} :catch_0
    .catchall {:try_start_37 .. :try_end_37} :catchall_26

    .line 843
    .line 844
    .line 845
    goto :goto_21

    .line 846
    :catchall_24
    move-exception v0

    .line 847
    move-object v2, v0

    .line 848
    if-eqz v1, :cond_20

    .line 849
    .line 850
    :try_start_38
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_38
    .catchall {:try_start_38 .. :try_end_38} :catchall_25

    .line 851
    .line 852
    .line 853
    goto :goto_20

    .line 854
    :catchall_25
    move-exception v0

    .line 855
    :try_start_39
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 856
    .line 857
    .line 858
    :cond_20
    :goto_20
    throw v2
    :try_end_39
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_39 .. :try_end_39} :catch_0
    .catchall {:try_start_39 .. :try_end_39} :catchall_26

    .line 859
    :catchall_26
    move-exception v0

    .line 860
    const-string v1, ""

    .line 861
    .line 862
    invoke-static {v12, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 863
    .line 864
    .line 865
    :catch_0
    :cond_21
    :goto_21
    iget-wide v0, v9, Lׅ/ck0;->А:J

    .line 866
    .line 867
    const v2, 0xf4240

    .line 868
    .line 869
    .line 870
    int-to-long v5, v2

    .line 871
    div-long/2addr v0, v5

    .line 872
    iget-wide v7, v9, Lׅ/ck0;->A:J

    .line 873
    .line 874
    div-long/2addr v7, v5

    .line 875
    div-long/2addr v3, v5

    .line 876
    new-instance v2, Ljava/lang/StringBuilder;

    .line 877
    .line 878
    const-string v5, "tag reads total="

    .line 879
    .line 880
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    const-string v0, "ms file db commits total="

    .line 887
    .line 888
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 889
    .line 890
    .line 891
    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 892
    .line 893
    .line 894
    const-string v0, "ms  post-files processing in="

    .line 895
    .line 896
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 897
    .line 898
    .line 899
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 900
    .line 901
    .line 902
    const-string v0, "ms"

    .line 903
    .line 904
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 912
    .line 913
    .line 914
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 915
    .line 916
    .line 917
    move-result-wide v0

    .line 918
    sub-long/2addr v0, v10

    .line 919
    iget-boolean v2, v14, Lׅ/dk0;->A:Z

    .line 920
    .line 921
    new-instance v3, Ljava/lang/StringBuilder;

    .line 922
    .line 923
    const-string v4, "Scan in "

    .line 924
    .line 925
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 929
    .line 930
    .line 931
    const-string v0, "ms fast="

    .line 932
    .line 933
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 934
    .line 935
    .line 936
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 937
    .line 938
    .line 939
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 944
    .line 945
    .line 946
    return-void

    .line 947
    :catchall_27
    move-exception v0

    .line 948
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 949
    .line 950
    .line 951
    move-result v1

    .line 952
    if-eqz v1, :cond_22

    .line 953
    .line 954
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 955
    .line 956
    .line 957
    :cond_22
    invoke-static {v2, v12, v8}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 958
    .line 959
    .line 960
    throw v0
.end method

.method public final Х(II)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/dk0;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d03d6

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/dk0;->O:Ljava/lang/Integer;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/dk0;->B:Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    invoke-interface {v2, v0, p1, p2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final х(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 11

    .line 1
    const-string v0, "SELECT EXISTS(SELECT 1 FROM lrc_resolve_state)"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x1

    .line 15
    cmp-long v7, v1, v3

    .line 16
    .line 17
    if-eqz v7, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/dk0;->А:Lׅ/mg1;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/mg1;->getLyrics()Lׅ/ji1;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-boolean v2, p0, Lׅ/dk0;->х:Z

    .line 32
    .line 33
    iget-object v3, p0, Lׅ/dk0;->X:Lׅ/c5;

    .line 34
    .line 35
    iget-object v4, p0, Lׅ/dk0;->x:Lׅ/c5;

    .line 36
    .line 37
    iget v7, p0, Lׅ/dk0;->о:I

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    if-nez v2, :cond_2

    .line 43
    .line 44
    if-gtz v7, :cond_2

    .line 45
    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    iget-object v0, v3, Lׅ/c5;->A:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, [J

    .line 51
    .line 52
    sget-object v1, Lׅ/c5;->X:[J

    .line 53
    .line 54
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([J[J)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {v3}, Lׅ/c5;->с()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {v4}, Lׅ/c5;->с()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-ne v0, v1, :cond_2

    .line 69
    .line 70
    iget-object v0, v3, Lׅ/c5;->A:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, [J

    .line 73
    .line 74
    const/4 v1, 0x3

    .line 75
    aget-wide v7, v0, v1

    .line 76
    .line 77
    iget-object v0, v4, Lׅ/c5;->A:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, [J

    .line 80
    .line 81
    aget-wide v9, v0, v1

    .line 82
    .line 83
    cmp-long v0, v7, v9

    .line 84
    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    const/4 v0, 0x0

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 91
    :goto_2
    const/4 v1, 0x0

    .line 92
    const-string v7, "RestLyrics"

    .line 93
    .line 94
    if-nez v2, :cond_3

    .line 95
    .line 96
    invoke-virtual {v3}, Lׅ/c5;->с()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-lez v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v4}, Lׅ/c5;->с()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-nez v2, :cond_4

    .line 107
    .line 108
    :cond_3
    const-string v2, "UPDATE folder_files SET lrc_files_id=NULL, lrc_files_prio=0 WHERE lrc_files_id IS NOT NULL OR lrc_files_prio IS NOT 0"

    .line 109
    .line 110
    invoke-static {p1, v7, v2, v1}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    :cond_4
    invoke-virtual {v4}, Lׅ/c5;->с()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_5

    .line 118
    .line 119
    goto/16 :goto_4

    .line 120
    .line 121
    :cond_5
    if-eqz v0, :cond_6

    .line 122
    .line 123
    const-string v2, "folder_files.lrc_files_prio BETWEEN -1 AND ? OR folder_files.lrc_files_id IS NULL"

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    const-string v2, "folder_files.lrc_files_prio>=0 AND folder_files.lrc_files_id IS NULL"

    .line 127
    .line 128
    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=1000, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN albums ON lf.album=albums.album COLLATE NOCASE \n                INNER JOIN artists ON lf.artist=artists.artist COLLATE NOCASE\n                INNER JOIN folders ON lf.folder_path=folders.path COLLATE NOCASE\n                WHERE lf.title=folder_files.title_tag COLLATE NOCASE \n                    AND folders._id=folder_files.folder_id\n                    AND albums._id=folder_files.album_id \n                    AND artists._id=folder_files.artist_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n            ) WHERE ("

    .line 131
    .line 132
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v4, ") \n                AND folder_files.album_id!=1000 \n                AND folder_files.artist_id!=1000\n                AND folder_files.file_type!=23 \n                AND +folder_files.tag_status=1 \n            "

    .line 139
    .line 140
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    const/16 v4, 0x3e8

    .line 152
    .line 153
    invoke-static {v4, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-virtual {p1, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    new-instance v3, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=900, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN artists ON lf.artist=artists.artist COLLATE NOCASE\n                INNER JOIN folders ON lf.folder_path=folders.path COLLATE NOCASE\n                WHERE lf.title=folder_files.title_tag COLLATE NOCASE \n                    AND folders._id=folder_files.folder_id\n                    AND artists._id=folder_files.artist_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n            ) WHERE ("

    .line 163
    .line 164
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v4, ") \n                AND +folder_files.tag_status=1 \n                AND folder_files.file_type!=23 \n                AND folder_files.artist_id!=1000\n            "

    .line 171
    .line 172
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    const/16 v4, 0x384

    .line 184
    .line 185
    invoke-static {v4, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {p1, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    new-instance v3, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=800, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN albums ON lf.album=albums.album COLLATE NOCASE \n                INNER JOIN artists ON lf.artist=artists.artist COLLATE NOCASE \n                WHERE lf.title=folder_files.title_tag COLLATE NOCASE \n                    AND albums._id=folder_files.album_id \n                    AND artists._id=folder_files.artist_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n            ) WHERE ("

    .line 195
    .line 196
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v4, ") \n                AND +tag_status=1 \n                AND file_type!=23 \n                AND album_id!=1000 \n                AND artist_id!=1000\n            "

    .line 203
    .line 204
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    const/16 v4, 0x320

    .line 216
    .line 217
    invoke-static {v4, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {p1, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    new-instance v3, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=700, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN artists ON lf.artist=artists.artist COLLATE NOCASE \n                WHERE lf.title=folder_files.title_tag COLLATE NOCASE \n                    AND artists._id=folder_files.artist_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n            ) WHERE ("

    .line 227
    .line 228
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v4, ") \n                AND file_type!=23 \n                AND artist_id!=1000\n                AND +tag_status=1 \n            "

    .line 235
    .line 236
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    const/16 v4, 0x2bc

    .line 248
    .line 249
    invoke-static {v4, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    invoke-virtual {p1, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    new-instance v3, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=600, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN folders ON lf.folder_path=folders.path COLLATE NOCASE\n                WHERE folders._id=folder_files.folder_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n                    AND (folder_files.name LIKE REPLACE(REPLACE(REPLACE(lf.simple_filename,\'\\\',\'\\\\\'), \'_\', \'\\_\'), \'%\', \'\\%\')||\'.___%\' ESCAPE \'\\\'\n                         OR folder_files.name_without_number=lf.simple_filename COLLATE NOCASE)\n            ) WHERE ("

    .line 259
    .line 260
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v4, ") \n                AND folder_files.name IS NOT NULL\n                AND folder_files.file_type!=23 \n                AND +folder_files.tag_status=1 \n            "

    .line 267
    .line 268
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    const/16 v4, 0x258

    .line 280
    .line 281
    invoke-static {v4, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    invoke-virtual {p1, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    new-instance v3, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    const-string v4, "\n            UPDATE folder_files SET lrc_files_prio=500, lrc_files_id=(\n                SELECT lf._id FROM lrc_files AS lf \n                INNER JOIN folders ON lf.folder_path=folders.path COLLATE NOCASE\n                WHERE folders._id=folder_files.folder_id\n                    AND (lf.length IS NULL OR lf.length BETWEEN folder_files.duration-2000 \n                        AND folder_files.duration+2000) \n                    AND folder_files.title_tag=lf.title COLLATE NOCASE\n            ) WHERE ("

    .line 291
    .line 292
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    const-string v2, ")\n                AND folder_files.title_tag IS NOT NULL\n                AND folder_files.file_type!=23 \n                AND +tag_status=1 \n            "

    .line 299
    .line 300
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-static {v2}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    const/16 v3, 0x1f4

    .line 312
    .line 313
    invoke-static {v3, v0}, Lׅ/ji1;->u1(IZ)[Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {p1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    new-array v0, v6, [Ljava/lang/CharSequence;

    .line 321
    .line 322
    const-string v2, "UPDATE folder_files SET lrc_files_prio=-1 WHERE folder_files.lrc_files_id IS NULL AND folder_files.lrc_files_prio IS NOT -1"

    .line 323
    .line 324
    aput-object v2, v0, v5

    .line 325
    .line 326
    invoke-static {v0}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-static {p1, v7, v0, v1}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 331
    .line 332
    .line 333
    :goto_4
    const-string v0, "DELETE FROM lrc_resolve_state"

    .line 334
    .line 335
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    return-void

    .line 339
    :catchall_0
    move-exception p1

    .line 340
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 341
    :catchall_1
    move-exception v1

    .line 342
    invoke-static {v0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 343
    .line 344
    .line 345
    throw v1
.end method
