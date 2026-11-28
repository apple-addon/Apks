.class public final Lcom/maxmpz/audioplayer/scanner/folder/В;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;
.source "_"

# interfaces
.implements Lׅ/hv0;
.implements Lׅ/dj;
.implements Lׅ/ej;


# static fields
.field public static final k:[Ljava/lang/String;


# instance fields
.field public final C:Landroid/content/Context;

.field public final a:Z

.field public final b:Z

.field public final c:Lׅ/sx1;

.field public final d:Z

.field public final e:Ljava/lang/String;

.field public final f:Lׅ/p40;

.field public final g:Ljava/lang/ThreadLocal;

.field public final h:Lׅ/du;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final С:Landroid/database/sqlite/SQLiteDatabase;

.field public final с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v0, "lrc"

    .line 2
    .line 3
    const-string v1, "lrc8"

    .line 4
    .line 5
    const-string v2, "cue"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lׅ/z30;->P:[Ljava/lang/String;

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    add-int/lit8 v3, v2, 0x3

    .line 15
    .line 16
    sget-object v4, Lׅ/vp0;->B:[Ljava/lang/String;

    .line 17
    .line 18
    add-int/lit8 v5, v2, 0xc

    .line 19
    .line 20
    new-array v5, v5, [Ljava/lang/String;

    .line 21
    .line 22
    sput-object v5, Lcom/maxmpz/audioplayer/scanner/folder/В;->k:[Ljava/lang/String;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    invoke-static {v1, v6, v5, v6, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-static {v0, v6, v5, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    sget-object v1, Lׅ/s41;->O:[Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v6, v5, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x7

    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    invoke-static {v4, v6, v5, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;JZZZZLjava/lang/String;ILׅ/p40;)V
    .locals 13

    .line 1
    move/from16 v0, p8

    .line 2
    .line 3
    move-object/from16 v2, p10

    .line 4
    .line 5
    const/4 v10, 0x0

    .line 6
    const/16 v12, 0x40

    .line 7
    .line 8
    const/4 v5, 0x1

    .line 9
    sget-object v6, Lcom/maxmpz/audioplayer/scanner/folder/В;->k:[Ljava/lang/String;

    .line 10
    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x1

    .line 13
    const/4 v9, 0x1

    .line 14
    move-object v3, p0

    .line 15
    move-object v4, p1

    .line 16
    move/from16 v11, p11

    .line 17
    .line 18
    invoke-direct/range {v3 .. v12}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;-><init>(Landroid/content/Context;Z[Ljava/lang/String;ZZZLׅ/gk1;II)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->С:Landroid/database/sqlite/SQLiteDatabase;

    .line 24
    .line 25
    move-object/from16 v3, p3

    .line 26
    .line 27
    iput-object v3, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->c:Lׅ/sx1;

    .line 28
    .line 29
    move/from16 v5, p6

    .line 30
    .line 31
    iput-boolean v5, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 32
    .line 33
    move/from16 v6, p7

    .line 34
    .line 35
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->a:Z

    .line 36
    .line 37
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->b:Z

    .line 38
    .line 39
    move/from16 v4, p9

    .line 40
    .line 41
    iput-boolean v4, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->d:Z

    .line 42
    .line 43
    iput-object v2, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->e:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v4, p12

    .line 46
    .line 47
    iput-object v4, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->f:Lׅ/p40;

    .line 48
    .line 49
    new-instance v10, Ljava/lang/ThreadLocal;

    .line 50
    .line 51
    invoke-direct {v10}, Ljava/lang/ThreadLocal;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v10, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 55
    .line 56
    new-instance v0, Lׅ/du;

    .line 57
    .line 58
    const/4 v4, 0x1

    .line 59
    const/4 v11, 0x0

    .line 60
    if-nez p8, :cond_1

    .line 61
    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    const/4 v7, 0x0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    const/4 v7, 0x1

    .line 68
    :goto_1
    if-eqz v2, :cond_2

    .line 69
    .line 70
    const/4 v8, 0x1

    .line 71
    :goto_2
    move-object v1, p2

    .line 72
    move-object v2, v3

    .line 73
    move-wide/from16 v3, p4

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_2
    const/4 v8, 0x0

    .line 77
    goto :goto_2

    .line 78
    :goto_3
    invoke-direct/range {v0 .. v8}, Lׅ/du;-><init>(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;JZZZZ)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 82
    .line 83
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 84
    .line 85
    invoke-direct {v0, v11}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 89
    .line 90
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 91
    .line 92
    invoke-direct {v0, v11}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 96
    .line 97
    new-instance v0, Lׅ/eu;

    .line 98
    .line 99
    invoke-direct {v0, p2}, Lׅ/eu;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v10, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method


# virtual methods
.method public final A(JJLjava/lang/String;Lׅ/zt;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/zt;->А:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static/range {p5 .. p5}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    cmp-long v6, p1, v4

    .line 14
    .line 15
    if-gez v6, :cond_0

    .line 16
    .line 17
    move-wide v6, v4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v6, p1

    .line 20
    .line 21
    :goto_0
    iget-object v8, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 22
    .line 23
    invoke-virtual {v8}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    check-cast v8, Lׅ/eu;

    .line 31
    .line 32
    new-instance v9, Lׅ/tp;

    .line 33
    .line 34
    invoke-direct {v9, v0}, Lׅ/tp;-><init>(Lׅ/zt;)V

    .line 35
    .line 36
    .line 37
    iput-wide v6, v9, Lׅ/tp;->A:J

    .line 38
    .line 39
    cmp-long v0, p3, v4

    .line 40
    .line 41
    if-gez v0, :cond_1

    .line 42
    .line 43
    move-wide v10, v4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-wide/from16 v10, p3

    .line 46
    .line 47
    :goto_1
    iput-wide v10, v9, Lׅ/tp;->х:J

    .line 48
    .line 49
    iput-object v3, v9, Lׅ/tp;->Х:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v0, v8, Lׅ/eu;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    const/4 v8, 0x1

    .line 54
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 v10, 0x2

    .line 58
    invoke-virtual {v0, v10, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 v11, 0x3

    .line 62
    invoke-virtual {v0, v11, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 63
    .line 64
    .line 65
    const/4 v12, 0x4

    .line 66
    invoke-virtual {v0, v12, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x5

    .line 70
    invoke-virtual {v0, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    const-string v0, ""

    .line 80
    .line 81
    :cond_2
    move-object v12, v0

    .line 82
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_3

    .line 87
    .line 88
    iput v11, v9, Lׅ/tp;->B:I

    .line 89
    .line 90
    iput-wide v4, v9, Lׅ/tp;->А:J

    .line 91
    .line 92
    goto/16 :goto_5

    .line 93
    .line 94
    :cond_3
    const/16 v0, 0x7c

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    const/4 v3, 0x6

    .line 98
    invoke-static {v12, v0, v2, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    if-lez v14, :cond_c

    .line 103
    .line 104
    invoke-static {v12, v0, v2, v3}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-ne v14, v0, :cond_c

    .line 109
    .line 110
    const-wide/16 v16, 0x0

    .line 111
    .line 112
    const/16 v18, 0x0

    .line 113
    .line 114
    const/4 v13, 0x0

    .line 115
    const/16 v15, 0xa

    .line 116
    .line 117
    invoke-static/range {v12 .. v18}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    invoke-static {v12}, Lkotlin/text/StringsKt;->H(Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    const/4 v11, 0x0

    .line 126
    if-ne v14, v0, :cond_4

    .line 127
    .line 128
    move-object v0, v11

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    add-int/lit8 v13, v14, 0x1

    .line 131
    .line 132
    const-wide/high16 v16, -0x8000000000000000L

    .line 133
    .line 134
    const/16 v18, 0x0

    .line 135
    .line 136
    const/4 v14, -0x1

    .line 137
    const/16 v15, 0xa

    .line 138
    .line 139
    invoke-static/range {v12 .. v18}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 140
    .line 141
    .line 142
    move-result-wide v13

    .line 143
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :goto_2
    cmp-long v13, v2, v4

    .line 148
    .line 149
    if-lez v13, :cond_b

    .line 150
    .line 151
    if-nez v0, :cond_5

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 155
    .line 156
    .line 157
    move-result-wide v13

    .line 158
    const-wide/high16 v15, -0x8000000000000000L

    .line 159
    .line 160
    cmp-long v17, v13, v15

    .line 161
    .line 162
    if-eqz v17, :cond_b

    .line 163
    .line 164
    :goto_3
    if-eqz v0, :cond_6

    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 167
    .line 168
    .line 169
    move-result-wide v12

    .line 170
    cmp-long v14, v12, v4

    .line 171
    .line 172
    if-ltz v14, :cond_6

    .line 173
    .line 174
    move-object v11, v0

    .line 175
    :cond_6
    iput-wide v2, v9, Lׅ/tp;->А:J

    .line 176
    .line 177
    if-eqz v11, :cond_9

    .line 178
    .line 179
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 180
    .line 181
    .line 182
    move-result-wide v2

    .line 183
    cmp-long v0, v2, v6

    .line 184
    .line 185
    if-eqz v0, :cond_7

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_7
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->b:Z

    .line 189
    .line 190
    if-eqz v0, :cond_8

    .line 191
    .line 192
    iput v10, v9, Lׅ/tp;->B:I

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_8
    iput v8, v9, Lׅ/tp;->B:I

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_9
    :goto_4
    iput v10, v9, Lׅ/tp;->B:I

    .line 199
    .line 200
    :goto_5
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 201
    .line 202
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 203
    .line 204
    iget-object v3, v0, Lׅ/du;->X:Ljava/lang/Object;

    .line 205
    .line 206
    monitor-enter v3

    .line 207
    :try_start_0
    iget-object v4, v0, Lׅ/du;->v:Lׅ/xu1;

    .line 208
    .line 209
    invoke-virtual {v4}, Lׅ/xu1;->y()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    if-eqz v4, :cond_a

    .line 214
    .line 215
    invoke-virtual {v0, v8, v2}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 216
    .line 217
    .line 218
    goto :goto_6

    .line 219
    :catchall_0
    move-exception v0

    .line 220
    goto :goto_7

    .line 221
    :cond_a
    :goto_6
    iget-object v0, v0, Lׅ/du;->v:Lׅ/xu1;

    .line 222
    .line 223
    invoke-virtual {v0, v9}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 224
    .line 225
    .line 226
    monitor-exit v3

    .line 227
    return-void

    .line 228
    :goto_7
    monitor-exit v3

    .line 229
    throw v0

    .line 230
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 231
    .line 232
    const-string v2, "Unexpected cue folder lookup result="

    .line 233
    .line 234
    invoke-virtual {v2, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v0

    .line 242
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 243
    .line 244
    const-string v2, "Unexpected cue folder lookup result="

    .line 245
    .line 246
    invoke-virtual {v2, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw v0
.end method

.method public final X()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/eu;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v2, v1, Lׅ/eu;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 14
    .line 15
    .line 16
    iget-object v1, v1, Lׅ/eu;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/du;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lׅ/du;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Lׅ/du;->К:Landroid/database/sqlite/SQLiteStatement;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, Lׅ/du;->у:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lׅ/du;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lׅ/du;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 31
    .line 32
    .line 33
    iget-object v1, v0, Lׅ/du;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lׅ/du;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 41
    .line 42
    .line 43
    iget-object v1, v0, Lׅ/du;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 46
    .line 47
    .line 48
    iget-object v1, v0, Lׅ/du;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 51
    .line 52
    .line 53
    iget-object v1, v0, Lׅ/du;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 56
    .line 57
    .line 58
    iget-object v1, v0, Lׅ/du;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 61
    .line 62
    .line 63
    iget-object v1, v0, Lׅ/du;->Н:Landroid/database/sqlite/SQLiteStatement;

    .line 64
    .line 65
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lׅ/du;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lׅ/du;->i:Landroid/database/sqlite/SQLiteStatement;

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, Lׅ/du;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, Lׅ/du;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 86
    .line 87
    .line 88
    iget-object v1, v0, Lׅ/du;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, Lׅ/du;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, Lׅ/du;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 99
    .line 100
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 101
    .line 102
    .line 103
    iget-object v1, v0, Lׅ/du;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 104
    .line 105
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, Lׅ/du;->f:Landroid/database/sqlite/SQLiteStatement;

    .line 109
    .line 110
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 111
    .line 112
    .line 113
    iget-object v1, v0, Lׅ/du;->g:Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 116
    .line 117
    .line 118
    iget-object v1, v0, Lׅ/du;->h:Landroid/database/sqlite/SQLiteStatement;

    .line 119
    .line 120
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 121
    .line 122
    .line 123
    iget-object v1, v0, Lׅ/du;->j:Landroid/database/sqlite/SQLiteStatement;

    .line 124
    .line 125
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 126
    .line 127
    .line 128
    iget-object v1, v0, Lׅ/du;->l:Landroid/database/sqlite/SQLiteStatement;

    .line 129
    .line 130
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lׅ/du;->m:Landroid/database/sqlite/SQLiteStatement;

    .line 134
    .line 135
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 136
    .line 137
    .line 138
    iget-object v1, v0, Lׅ/du;->n:Landroid/database/sqlite/SQLiteStatement;

    .line 139
    .line 140
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lׅ/du;->q:Landroid/database/sqlite/SQLiteStatement;

    .line 144
    .line 145
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 146
    .line 147
    .line 148
    iget-object v0, v0, Lׅ/du;->r:Ljava/util/HashMap;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_1

    .line 163
    .line 164
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    check-cast v1, Landroid/database/sqlite/SQLiteStatement;

    .line 169
    .line 170
    if-eqz v1, :cond_0

    .line 171
    .line 172
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/folder/В;->X()V

    .line 177
    .line 178
    .line 179
    invoke-super {p0}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public final endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->e:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, v0}, Lׅ/s21;->х(Ljava/lang/String;Ljava/lang/String;)Lׅ/rl1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lׅ/rl1;->X:Lׅ/rl1;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    if-nez p2, :cond_1

    .line 18
    .line 19
    const-string p2, "Scan.DirWalker"

    .line 20
    .line 21
    const-string v0, "endDirectory dirContext == null fullPath="

    .line 22
    .line 23
    invoke-static {v0, p1, p2}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/scanner/folder/В;->Х(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move-wide/from16 v4, p5

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    if-nez p14, :cond_0

    .line 11
    .line 12
    return v8

    .line 13
    :cond_0
    move-object/from16 v7, p14

    .line 14
    .line 15
    check-cast v7, Lׅ/zt;

    .line 16
    .line 17
    iget-boolean v2, v7, Lׅ/zt;->р:Z

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    move-object v13, v1

    .line 23
    const/4 v12, 0x1

    .line 24
    goto/16 :goto_d

    .line 25
    .line 26
    :cond_1
    if-nez p12, :cond_2

    .line 27
    .line 28
    invoke-static {v6}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    move-object v11, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move-object/from16 v11, p12

    .line 35
    .line 36
    :goto_0
    invoke-static {v6}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v16

    .line 40
    packed-switch v0, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    :cond_3
    :goto_1
    move-object v13, v1

    .line 44
    const/4 v12, 0x1

    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :pswitch_0
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 48
    .line 49
    iget-object v9, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 50
    .line 51
    iget-object v10, v2, Lׅ/du;->X:Ljava/lang/Object;

    .line 52
    .line 53
    monitor-enter v10

    .line 54
    :try_start_0
    iget-object v12, v2, Lׅ/du;->w:Lׅ/xu1;

    .line 55
    .line 56
    invoke-virtual {v12}, Lׅ/xu1;->y()Z

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    if-eqz v12, :cond_4

    .line 61
    .line 62
    invoke-virtual {v2, v3, v9}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    :goto_2
    iget-object v2, v2, Lׅ/du;->w:Lׅ/xu1;

    .line 69
    .line 70
    new-instance v9, Lׅ/i41;

    .line 71
    .line 72
    move-wide/from16 v12, p9

    .line 73
    .line 74
    invoke-direct {v9, v12, v13, v6, v11}, Lׅ/i41;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v9}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    monitor-exit v10

    .line 81
    :goto_3
    move-object v13, v1

    .line 82
    const/4 v12, 0x1

    .line 83
    goto :goto_7

    .line 84
    :goto_4
    monitor-exit v10

    .line 85
    throw v0

    .line 86
    :pswitch_1
    sget-object v2, Lׅ/p20;->e2:Lׅ/mt1;

    .line 87
    .line 88
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 89
    .line 90
    if-eqz v2, :cond_6

    .line 91
    .line 92
    const-wide/16 v9, 0x20

    .line 93
    .line 94
    cmp-long v12, v4, v9

    .line 95
    .line 96
    if-ltz v12, :cond_6

    .line 97
    .line 98
    const-wide/32 v9, 0x100000

    .line 99
    .line 100
    .line 101
    cmp-long v12, v4, v9

    .line 102
    .line 103
    if-gtz v12, :cond_6

    .line 104
    .line 105
    iget-object v9, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 106
    .line 107
    const/16 v2, 0x22

    .line 108
    .line 109
    if-ne v0, v2, :cond_5

    .line 110
    .line 111
    const/4 v14, 0x1

    .line 112
    goto :goto_5

    .line 113
    :cond_5
    const/4 v14, 0x0

    .line 114
    :goto_5
    iget-object v15, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 115
    .line 116
    move-wide/from16 v12, p7

    .line 117
    .line 118
    move-object v10, v7

    .line 119
    invoke-virtual/range {v9 .. v15}, Lׅ/du;->B(Lׅ/zt;Ljava/lang/String;JZLׅ/gk1;)V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    const-string v9, "Scan.DirWalker"

    .line 124
    .line 125
    new-instance v10, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    const-string v12, "fileFound IGNORE lrc_scan="

    .line 128
    .line 129
    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v2, " size="

    .line 136
    .line 137
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v10, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v2, " lrc="

    .line 144
    .line 145
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-static {v9, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :pswitch_2
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->d:Z

    .line 160
    .line 161
    if-eqz v2, :cond_3

    .line 162
    .line 163
    if-nez v16, :cond_3

    .line 164
    .line 165
    iput-boolean v3, v7, Lׅ/zt;->Н:Z

    .line 166
    .line 167
    move-wide/from16 v2, p7

    .line 168
    .line 169
    const/4 v12, 0x1

    .line 170
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/audioplayer/scanner/folder/В;->A(JJLjava/lang/String;Lׅ/zt;)V

    .line 171
    .line 172
    .line 173
    move-object v13, v1

    .line 174
    const/4 v3, 0x1

    .line 175
    goto :goto_7

    .line 176
    :goto_6
    const/4 v3, 0x0

    .line 177
    :goto_7
    if-eqz v3, :cond_7

    .line 178
    .line 179
    iget-object v1, v13, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 180
    .line 181
    invoke-virtual {v1, v12}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    .line 182
    .line 183
    .line 184
    invoke-virtual {v13, v8, v12}, Lcom/maxmpz/audioplayer/scanner/folder/В;->y(ZZ)V

    .line 185
    .line 186
    .line 187
    :cond_7
    iget-boolean v1, v13, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 188
    .line 189
    if-eqz v1, :cond_8

    .line 190
    .line 191
    iget v1, v7, Lׅ/zt;->B:I

    .line 192
    .line 193
    if-ne v1, v12, :cond_8

    .line 194
    .line 195
    goto/16 :goto_d

    .line 196
    .line 197
    :cond_8
    if-nez v3, :cond_9

    .line 198
    .line 199
    iget-object v1, v13, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 200
    .line 201
    invoke-virtual {v1, v12}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    .line 202
    .line 203
    .line 204
    invoke-virtual {v13, v8, v12}, Lcom/maxmpz/audioplayer/scanner/folder/В;->y(ZZ)V

    .line 205
    .line 206
    .line 207
    :cond_9
    const/4 v1, -0x1

    .line 208
    if-eq v0, v1, :cond_16

    .line 209
    .line 210
    packed-switch v0, :pswitch_data_1

    .line 211
    .line 212
    .line 213
    const/16 v1, 0x1f

    .line 214
    .line 215
    if-le v0, v1, :cond_a

    .line 216
    .line 217
    const-string v1, "Scan.DirWalker"

    .line 218
    .line 219
    new-instance v2, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    const-string v3, "wrong extensionIndex="

    .line 222
    .line 223
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    const-string v0, " for "

    .line 230
    .line 231
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    return v12

    .line 245
    :cond_a
    iput-boolean v12, v7, Lׅ/zt;->H:Z

    .line 246
    .line 247
    if-gtz p3, :cond_b

    .line 248
    .line 249
    const/16 v1, 0x2710

    .line 250
    .line 251
    const/16 v5, 0x2710

    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_b
    move/from16 v5, p3

    .line 255
    .line 256
    :goto_8
    if-eqz p11, :cond_d

    .line 257
    .line 258
    invoke-virtual/range {p11 .. p11}, Ljava/lang/String;->length()I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-nez v1, :cond_c

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_c
    move-object/from16 v4, p11

    .line 266
    .line 267
    goto :goto_a

    .line 268
    :cond_d
    :goto_9
    move-object v4, v11

    .line 269
    :goto_a
    new-instance v0, Lׅ/v30;

    .line 270
    .line 271
    if-eqz v16, :cond_e

    .line 272
    .line 273
    move-object v2, v6

    .line 274
    move-wide/from16 v8, p7

    .line 275
    .line 276
    move-object/from16 v10, p13

    .line 277
    .line 278
    move-object v1, v7

    .line 279
    move-object v3, v11

    .line 280
    move/from16 v7, p2

    .line 281
    .line 282
    move/from16 v6, p4

    .line 283
    .line 284
    goto :goto_b

    .line 285
    :cond_e
    const/4 v1, 0x0

    .line 286
    move-object v2, v1

    .line 287
    move/from16 v6, p4

    .line 288
    .line 289
    move-wide/from16 v8, p7

    .line 290
    .line 291
    move-object/from16 v10, p13

    .line 292
    .line 293
    move-object v1, v7

    .line 294
    move-object v3, v11

    .line 295
    move/from16 v7, p2

    .line 296
    .line 297
    :goto_b
    invoke-direct/range {v0 .. v10}, Lׅ/v30;-><init>(Lׅ/zt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJLjava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget-object v1, v13, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 301
    .line 302
    iget-object v2, v13, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 303
    .line 304
    invoke-virtual {v1, v0, v2}, Lׅ/du;->В(Lׅ/v30;Lׅ/gk1;)V

    .line 305
    .line 306
    .line 307
    return v12

    .line 308
    :pswitch_3
    if-eqz v16, :cond_f

    .line 309
    .line 310
    goto/16 :goto_d

    .line 311
    .line 312
    :cond_f
    sget v0, Lׅ/gk0;->В:I

    .line 313
    .line 314
    int-to-long v0, v0

    .line 315
    cmp-long v2, v4, v0

    .line 316
    .line 317
    if-lez v2, :cond_10

    .line 318
    .line 319
    goto :goto_d

    .line 320
    :cond_10
    iget v0, v7, Lׅ/zt;->К:I

    .line 321
    .line 322
    const/4 v1, 0x5

    .line 323
    const/16 v2, 0xa

    .line 324
    .line 325
    if-lt v0, v2, :cond_11

    .line 326
    .line 327
    if-ne v0, v2, :cond_12

    .line 328
    .line 329
    iget v0, v7, Lׅ/zt;->K:I

    .line 330
    .line 331
    int-to-long v9, v0

    .line 332
    cmp-long v0, v4, v9

    .line 333
    .line 334
    if-lez v0, :cond_12

    .line 335
    .line 336
    :cond_11
    const-string v0, "folder"

    .line 337
    .line 338
    const/4 v3, 0x6

    .line 339
    invoke-static {v8, v11, v3, v0}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-nez v0, :cond_15

    .line 344
    .line 345
    const-string v0, "cover"

    .line 346
    .line 347
    invoke-static {v8, v11, v1, v0}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-nez v0, :cond_15

    .line 352
    .line 353
    const-string v0, "albumart"

    .line 354
    .line 355
    const/16 v3, 0x8

    .line 356
    .line 357
    invoke-static {v8, v11, v3, v0}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_12

    .line 362
    .line 363
    goto :goto_c

    .line 364
    :cond_12
    iget v0, v7, Lׅ/zt;->К:I

    .line 365
    .line 366
    if-ge v0, v1, :cond_13

    .line 367
    .line 368
    const-string v0, "front"

    .line 369
    .line 370
    invoke-static {v8, v11, v1, v0}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    if-eqz v0, :cond_13

    .line 375
    .line 376
    long-to-int v0, v4

    .line 377
    iput v0, v7, Lׅ/zt;->K:I

    .line 378
    .line 379
    iput v1, v7, Lׅ/zt;->К:I

    .line 380
    .line 381
    iput-object v11, v7, Lׅ/zt;->у:Ljava/lang/String;

    .line 382
    .line 383
    return v12

    .line 384
    :cond_13
    iget v0, v7, Lׅ/zt;->К:I

    .line 385
    .line 386
    if-ne v0, v12, :cond_14

    .line 387
    .line 388
    iget v1, v7, Lׅ/zt;->K:I

    .line 389
    .line 390
    int-to-long v1, v1

    .line 391
    cmp-long v3, v4, v1

    .line 392
    .line 393
    if-lez v3, :cond_14

    .line 394
    .line 395
    long-to-int v0, v4

    .line 396
    iput v0, v7, Lׅ/zt;->K:I

    .line 397
    .line 398
    iput-object v11, v7, Lׅ/zt;->у:Ljava/lang/String;

    .line 399
    .line 400
    return v12

    .line 401
    :cond_14
    if-nez v0, :cond_16

    .line 402
    .line 403
    const-wide/16 v0, 0x1000

    .line 404
    .line 405
    cmp-long v2, v4, v0

    .line 406
    .line 407
    if-ltz v2, :cond_16

    .line 408
    .line 409
    iput v12, v7, Lׅ/zt;->К:I

    .line 410
    .line 411
    long-to-int v0, v4

    .line 412
    iput v0, v7, Lׅ/zt;->K:I

    .line 413
    .line 414
    iput-object v11, v7, Lׅ/zt;->у:Ljava/lang/String;

    .line 415
    .line 416
    return v12

    .line 417
    :cond_15
    :goto_c
    long-to-int v0, v4

    .line 418
    iput v0, v7, Lׅ/zt;->K:I

    .line 419
    .line 420
    iput v2, v7, Lׅ/zt;->К:I

    .line 421
    .line 422
    iput-object v11, v7, Lׅ/zt;->у:Ljava/lang/String;

    .line 423
    .line 424
    :cond_16
    :goto_d
    :pswitch_4
    return v12

    :pswitch_data_0
    .packed-switch 0x20
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x20
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method

.method public final startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->e:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v6, v0}, Lׅ/s21;->х(Ljava/lang/String;Ljava/lang/String;)Lׅ/rl1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    sget-object v3, Lׅ/rl1;->X:Lׅ/rl1;

    .line 17
    .line 18
    if-ne v0, v3, :cond_1

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_1
    move-object/from16 v10, p7

    .line 22
    .line 23
    check-cast v10, Lׅ/zt;

    .line 24
    .line 25
    const/4 v14, 0x1

    .line 26
    if-eqz v10, :cond_2

    .line 27
    .line 28
    iput-boolean v14, v10, Lׅ/zt;->Р:Z

    .line 29
    .line 30
    :cond_2
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    check-cast v2, Lׅ/eu;

    .line 40
    .line 41
    iget-object v2, v2, Lׅ/eu;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 42
    .line 43
    invoke-virtual {v2, v14, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-nez v2, :cond_3

    .line 51
    .line 52
    const-string v2, ""

    .line 53
    .line 54
    :cond_3
    move-object v15, v2

    .line 55
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const/4 v3, 0x2

    .line 60
    const/4 v4, 0x0

    .line 61
    const-wide/16 v7, 0x0

    .line 62
    .line 63
    if-nez v2, :cond_4

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v2, 0x7c

    .line 68
    .line 69
    const/4 v5, 0x6

    .line 70
    invoke-static {v15, v2, v4, v5}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-lez v9, :cond_c

    .line 75
    .line 76
    invoke-static {v15}, Lkotlin/text/StringsKt;->H(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-eq v9, v11, :cond_c

    .line 81
    .line 82
    invoke-static {v15, v2, v4, v5}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-ne v9, v2, :cond_c

    .line 87
    .line 88
    const-wide/16 v19, 0x0

    .line 89
    .line 90
    const/16 v21, 0x0

    .line 91
    .line 92
    const/16 v16, 0x0

    .line 93
    .line 94
    const/16 v18, 0xa

    .line 95
    .line 96
    move/from16 v17, v9

    .line 97
    .line 98
    invoke-static/range {v15 .. v21}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 99
    .line 100
    .line 101
    move-result-wide v11

    .line 102
    add-int/lit8 v16, v17, 0x1

    .line 103
    .line 104
    const-wide/high16 v19, -0x8000000000000000L

    .line 105
    .line 106
    const/16 v17, -0x1

    .line 107
    .line 108
    invoke-static/range {v15 .. v21}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 109
    .line 110
    .line 111
    move-result-wide v16

    .line 112
    cmp-long v2, v11, v7

    .line 113
    .line 114
    if-lez v2, :cond_b

    .line 115
    .line 116
    cmp-long v2, v16, v7

    .line 117
    .line 118
    if-ltz v2, :cond_b

    .line 119
    .line 120
    cmp-long v2, p4, v16

    .line 121
    .line 122
    if-nez v2, :cond_5

    .line 123
    .line 124
    cmp-long v2, p4, v7

    .line 125
    .line 126
    if-eqz v2, :cond_5

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    const/4 v2, 0x2

    .line 131
    :goto_1
    move v5, v2

    .line 132
    move-wide v7, v11

    .line 133
    :goto_2
    new-instance v2, Lׅ/zt;

    .line 134
    .line 135
    move-wide v3, v7

    .line 136
    const/4 v7, 0x2

    .line 137
    const/4 v9, 0x0

    .line 138
    move-object/from16 v8, p2

    .line 139
    .line 140
    move-object/from16 v7, p2

    .line 141
    .line 142
    move-object/from16 v9, p3

    .line 143
    .line 144
    move-wide/from16 v11, p4

    .line 145
    .line 146
    move/from16 v13, p6

    .line 147
    .line 148
    const/4 v15, 0x2

    .line 149
    invoke-direct/range {v2 .. v13}, Lׅ/zt;-><init>(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lׅ/zt;JI)V

    .line 150
    .line 151
    .line 152
    sget-object v6, Lׅ/rl1;->B:Lׅ/rl1;

    .line 153
    .line 154
    if-ne v0, v6, :cond_6

    .line 155
    .line 156
    iput-boolean v14, v2, Lׅ/zt;->р:Z

    .line 157
    .line 158
    :cond_6
    if-nez v5, :cond_8

    .line 159
    .line 160
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 161
    .line 162
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 163
    .line 164
    iget-object v4, v0, Lׅ/du;->X:Ljava/lang/Object;

    .line 165
    .line 166
    monitor-enter v4

    .line 167
    :try_start_0
    iget-object v5, v0, Lׅ/du;->s:Lׅ/xu1;

    .line 168
    .line 169
    invoke-virtual {v5}, Lׅ/xu1;->y()Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_7

    .line 174
    .line 175
    invoke-virtual {v0, v14, v3}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :catchall_0
    move-exception v0

    .line 180
    goto :goto_4

    .line 181
    :cond_7
    :goto_3
    iget-object v0, v0, Lׅ/du;->s:Lׅ/xu1;

    .line 182
    .line 183
    invoke-virtual {v0, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 184
    .line 185
    .line 186
    monitor-exit v4

    .line 187
    return-object v2

    .line 188
    :goto_4
    monitor-exit v4

    .line 189
    throw v0

    .line 190
    :cond_8
    if-eqz v10, :cond_a

    .line 191
    .line 192
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 193
    .line 194
    if-eqz v0, :cond_a

    .line 195
    .line 196
    iget v0, v10, Lׅ/zt;->B:I

    .line 197
    .line 198
    if-ne v0, v15, :cond_a

    .line 199
    .line 200
    iget-boolean v0, v10, Lׅ/zt;->р:Z

    .line 201
    .line 202
    if-nez v0, :cond_a

    .line 203
    .line 204
    iget-object v0, v10, Lׅ/zt;->о:Lׅ/dx;

    .line 205
    .line 206
    if-nez v0, :cond_9

    .line 207
    .line 208
    new-instance v0, Lׅ/dx;

    .line 209
    .line 210
    const/16 v5, 0x8

    .line 211
    .line 212
    const/4 v9, 0x0

    .line 213
    invoke-direct {v0, v5, v9}, Lׅ/dx;-><init>(IZ)V

    .line 214
    .line 215
    .line 216
    iput-object v0, v10, Lׅ/zt;->о:Lׅ/dx;

    .line 217
    .line 218
    :cond_9
    invoke-virtual {v0, v3, v4}, Lׅ/dx;->В(J)V

    .line 219
    .line 220
    .line 221
    :cond_a
    return-object v2

    .line 222
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 223
    .line 224
    const-string v2, "Unexpected folder lookup result="

    .line 225
    .line 226
    invoke-virtual {v2, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw v0

    .line 234
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 235
    .line 236
    const-string v2, "Unexpected folder lookup result="

    .line 237
    .line 238
    invoke-virtual {v2, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw v0
.end method

.method public final x(Ljava/util/ArrayList;)Lׅ/tl1;
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 12
    .line 13
    new-instance v2, Lׅ/eu;

    .line 14
    .line 15
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->С:Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    invoke-direct {v2, v3}, Lׅ/eu;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v9, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v10, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v11

    .line 37
    const/4 v12, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    :goto_0
    if-ge v13, v11, :cond_28

    .line 40
    .line 41
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 42
    .line 43
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    sget-object v0, Lׅ/kl1;->A:Lׅ/kl1;

    .line 48
    .line 49
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0

    .line 54
    :cond_1
    move-object/from16 v14, p1

    .line 55
    .line 56
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v0}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v15

    .line 66
    invoke-static {v15}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v16

    .line 70
    const-wide/16 v2, 0x0

    .line 71
    .line 72
    if-eqz v16, :cond_4

    .line 73
    .line 74
    const-string v0, "getMtimeSAFRoot SAF root="

    .line 75
    .line 76
    const-string v4, "Scan.DirWalker"

    .line 77
    .line 78
    iget-object v5, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 79
    .line 80
    iget-object v6, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v5, v6, v15}, Lׅ/gk1;->H(Landroid/content/Context;Ljava/lang/String;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    cmp-long v7, v5, v2

    .line 87
    .line 88
    if-ltz v7, :cond_2

    .line 89
    .line 90
    const-wide/16 v7, 0x3e8

    .line 91
    .line 92
    div-long/2addr v5, v7

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-static {v15}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_3

    .line 99
    .line 100
    new-instance v7, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v0, " BAD mtime="

    .line 109
    .line 110
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_3
    new-instance v7, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v0, " is not available mtime="

    .line 133
    .line 134
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    :goto_1
    move-wide/from16 v17, v2

    .line 148
    .line 149
    move-wide v2, v5

    .line 150
    goto/16 :goto_3

    .line 151
    .line 152
    :cond_4
    const-string v4, "Scan.DirWalker"

    .line 153
    .line 154
    const-wide/16 v5, -0x2

    .line 155
    .line 156
    const-wide/16 v7, -0x1

    .line 157
    .line 158
    :try_start_0
    invoke-static {v15}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 159
    .line 160
    .line 161
    move-result-object v0
    :try_end_0
    .catch Landroid/system/ErrnoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    move-wide/from16 v17, v2

    .line 163
    .line 164
    iget v2, v0, Landroid/system/StructStat;->st_mode:I

    .line 165
    .line 166
    invoke-static {v2}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-nez v2, :cond_5

    .line 171
    .line 172
    iget v0, v0, Landroid/system/StructStat;->st_mode:I

    .line 173
    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v3, "probeFsRootMtime not a directory root="

    .line 177
    .line 178
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v3, " st_mode="

    .line 185
    .line 186
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_5
    iget-wide v2, v0, Landroid/system/StructStat;->st_mtime:J

    .line 201
    .line 202
    cmp-long v0, v2, v17

    .line 203
    .line 204
    if-gez v0, :cond_6

    .line 205
    .line 206
    move-wide/from16 v7, v17

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_6
    move-wide v7, v2

    .line 210
    goto :goto_2

    .line 211
    :catch_0
    move-exception v0

    .line 212
    move-wide/from16 v17, v2

    .line 213
    .line 214
    iget v2, v0, Landroid/system/ErrnoException;->errno:I

    .line 215
    .line 216
    sget v3, Landroid/system/OsConstants;->ENOENT:I

    .line 217
    .line 218
    if-eq v2, v3, :cond_8

    .line 219
    .line 220
    iget v2, v0, Landroid/system/ErrnoException;->errno:I

    .line 221
    .line 222
    sget v3, Landroid/system/OsConstants;->ENOTDIR:I

    .line 223
    .line 224
    if-ne v2, v3, :cond_7

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 228
    .line 229
    const-string v7, "probeFsRootMtime FAIL root="

    .line 230
    .line 231
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    const-string v7, " errno="

    .line 238
    .line 239
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 250
    .line 251
    .line 252
    move-wide v7, v5

    .line 253
    :cond_8
    :goto_2
    cmp-long v0, v7, v5

    .line 254
    .line 255
    if-nez v0, :cond_9

    .line 256
    .line 257
    const-string v0, "Scan.DirWalker"

    .line 258
    .line 259
    const-string v2, "scanMultiple root probe FAILED root="

    .line 260
    .line 261
    invoke-static {v2, v15, v0}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    .line 265
    .line 266
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    return-object v0

    .line 271
    :cond_9
    move-wide v2, v7

    .line 272
    :goto_3
    cmp-long v0, v2, v17

    .line 273
    .line 274
    if-ltz v0, :cond_a

    .line 275
    .line 276
    const/4 v0, 0x1

    .line 277
    goto :goto_4

    .line 278
    :cond_a
    const/4 v0, 0x0

    .line 279
    :goto_4
    if-nez v0, :cond_b

    .line 280
    .line 281
    iget-object v5, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->c:Lׅ/sx1;

    .line 282
    .line 283
    iget-object v6, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 284
    .line 285
    invoke-virtual {v5, v15, v6, v2, v3}, Lׅ/sx1;->A(Ljava/lang/String;Lׅ/gk1;J)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-eqz v5, :cond_b

    .line 290
    .line 291
    const/4 v5, 0x1

    .line 292
    goto :goto_5

    .line 293
    :cond_b
    const/4 v5, 0x0

    .line 294
    :goto_5
    if-eqz v0, :cond_26

    .line 295
    .line 296
    invoke-static {v15}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 297
    .line 298
    .line 299
    move-result v17

    .line 300
    const/4 v6, 0x0

    .line 301
    if-eqz v17, :cond_20

    .line 302
    .line 303
    new-instance v7, Lׅ/bx;

    .line 304
    .line 305
    invoke-direct {v7}, Lׅ/bx;-><init>()V

    .line 306
    .line 307
    .line 308
    new-instance v0, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 311
    .line 312
    .line 313
    :try_start_1
    iget-object v8, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 314
    .line 315
    iget-object v5, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 316
    .line 317
    invoke-virtual {v8, v5, v15}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    iget-object v8, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 322
    .line 323
    iget-object v4, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 324
    .line 325
    invoke-virtual {v8, v4, v5, v12}, Lׅ/gk1;->Р(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    iget-object v8, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 333
    .line 334
    iget-object v12, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 335
    .line 336
    invoke-virtual {v8, v12, v15}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    if-eqz v8, :cond_17

    .line 341
    .line 342
    const-string v12, "com.maxmpz.audioplayer:get_dir_metadata"

    .line 343
    .line 344
    invoke-virtual {v8}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    invoke-virtual {v4, v12, v8, v6}, Landroid/content/ContentProviderClient;->call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    if-eqz v8, :cond_17

    .line 353
    .line 354
    const-string v12, "ancestors"

    .line 355
    .line 356
    invoke-virtual {v8, v12}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v12

    .line 360
    if-nez v12, :cond_c

    .line 361
    .line 362
    move-wide/from16 v21, v2

    .line 363
    .line 364
    move/from16 v29, v11

    .line 365
    .line 366
    move/from16 v25, v13

    .line 367
    .line 368
    const/4 v13, 0x1

    .line 369
    goto/16 :goto_18

    .line 370
    .line 371
    :cond_c
    array-length v8, v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_b

    .line 372
    move-object/from16 v27, v6

    .line 373
    .line 374
    move-object/from16 v26, v7

    .line 375
    .line 376
    const/4 v7, 0x0

    .line 377
    :goto_6
    if-ge v7, v8, :cond_16

    .line 378
    .line 379
    :try_start_2
    aget-object v6, v12, v7

    .line 380
    .line 381
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v5, v6}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 385
    .line 386
    .line 387
    move-result-object v21

    .line 388
    sget-object v22, Lׅ/tt0;->K:[Ljava/lang/String;

    .line 389
    .line 390
    const/16 v24, 0x0

    .line 391
    .line 392
    const/16 v25, 0x0

    .line 393
    .line 394
    const/16 v23, 0x0

    .line 395
    .line 396
    move-object/from16 v20, v4

    .line 397
    .line 398
    invoke-virtual/range {v20 .. v25}, Landroid/content/ContentProviderClient;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 399
    .line 400
    .line 401
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_a

    .line 402
    if-eqz v4, :cond_15

    .line 403
    .line 404
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 405
    .line 406
    .line 407
    move-result v21
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 408
    if-eqz v21, :cond_15

    .line 409
    .line 410
    move-wide/from16 v21, v2

    .line 411
    .line 412
    const/4 v2, 0x4

    .line 413
    :try_start_4
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 414
    .line 415
    .line 416
    move-result-wide v2

    .line 417
    move-wide/from16 v23, v2

    .line 418
    .line 419
    const/16 v2, 0x3e8

    .line 420
    .line 421
    int-to-long v2, v2

    .line 422
    div-long v2, v23, v2

    .line 423
    .line 424
    move-wide/from16 v23, v2

    .line 425
    .line 426
    const/4 v2, 0x1

    .line 427
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    if-nez v3, :cond_d

    .line 432
    .line 433
    move-object v3, v6

    .line 434
    :cond_d
    const/4 v2, 0x0

    .line 435
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 436
    .line 437
    .line 438
    invoke-static {v5}, Lׅ/fk1;->P(Landroid/net/Uri;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    if-eqz v2, :cond_e

    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 445
    .line 446
    .line 447
    move-result v25

    .line 448
    if-nez v25, :cond_f

    .line 449
    .line 450
    :cond_e
    move-object/from16 v28, v0

    .line 451
    .line 452
    move-object/from16 v24, v5

    .line 453
    .line 454
    move/from16 v19, v7

    .line 455
    .line 456
    move/from16 v18, v8

    .line 457
    .line 458
    move/from16 v29, v11

    .line 459
    .line 460
    move-object/from16 v23, v12

    .line 461
    .line 462
    move/from16 v25, v13

    .line 463
    .line 464
    move-object/from16 v11, v26

    .line 465
    .line 466
    move-object/from16 v8, v27

    .line 467
    .line 468
    const/4 v13, 0x1

    .line 469
    move-object v12, v4

    .line 470
    goto/16 :goto_11

    .line 471
    .line 472
    :cond_f
    invoke-static {v2}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-static {v6}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    move-object/from16 v25, v3

    .line 484
    .line 485
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->lastIndexOf(Ljava/lang/String;)I

    .line 486
    .line 487
    .line 488
    move-result v3

    .line 489
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 490
    .line 491
    .line 492
    move-result v28

    .line 493
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    sub-int v2, v28, v2

    .line 498
    .line 499
    if-ne v3, v2, :cond_10

    .line 500
    .line 501
    goto :goto_7

    .line 502
    :cond_10
    invoke-static {v6}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v2

    .line 506
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    :goto_7
    invoke-static {v0}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    const/4 v3, 0x7

    .line 517
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 518
    .line 519
    .line 520
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 521
    const/16 v19, 0x1

    .line 522
    .line 523
    and-int/lit8 v3, v3, 0x1

    .line 524
    .line 525
    if-eqz v3, :cond_11

    .line 526
    .line 527
    move-object v3, v2

    .line 528
    goto :goto_8

    .line 529
    :cond_11
    const/4 v3, 0x0

    .line 530
    :goto_8
    if-nez v7, :cond_12

    .line 531
    .line 532
    :try_start_5
    iget-object v6, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 533
    .line 534
    move-object/from16 v28, v0

    .line 535
    .line 536
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 537
    .line 538
    move-object/from16 v18, v3

    .line 539
    .line 540
    const v1, 0x7f080351

    .line 541
    .line 542
    .line 543
    :try_start_6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v3

    .line 547
    invoke-virtual {v6, v0, v2, v3}, Lׅ/gk1;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lׅ/qx1;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    iget-object v0, v0, Lׅ/qx1;->B:Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 552
    .line 553
    :goto_9
    move v3, v7

    .line 554
    goto :goto_b

    .line 555
    :catchall_0
    move-exception v0

    .line 556
    :goto_a
    move-object/from16 v1, p0

    .line 557
    .line 558
    move-object v2, v0

    .line 559
    move-object v12, v4

    .line 560
    move/from16 v29, v11

    .line 561
    .line 562
    move/from16 v25, v13

    .line 563
    .line 564
    move-object/from16 v11, v26

    .line 565
    .line 566
    move-object/from16 v6, v27

    .line 567
    .line 568
    const/4 v13, 0x1

    .line 569
    goto/16 :goto_13

    .line 570
    .line 571
    :catchall_1
    move-exception v0

    .line 572
    const v1, 0x7f080351

    .line 573
    .line 574
    .line 575
    goto :goto_a

    .line 576
    :cond_12
    move-object/from16 v28, v0

    .line 577
    .line 578
    move-object/from16 v18, v3

    .line 579
    .line 580
    const v1, 0x7f080351

    .line 581
    .line 582
    .line 583
    const/4 v0, 0x0

    .line 584
    goto :goto_9

    .line 585
    :goto_b
    const/4 v7, -0x1

    .line 586
    move-wide/from16 v36, v23

    .line 587
    .line 588
    move-object/from16 v24, v5

    .line 589
    .line 590
    move-wide/from16 v5, v36

    .line 591
    .line 592
    move-object/from16 v1, p0

    .line 593
    .line 594
    move/from16 v19, v3

    .line 595
    .line 596
    move/from16 v29, v11

    .line 597
    .line 598
    move-object/from16 v23, v12

    .line 599
    .line 600
    move-object/from16 v3, v25

    .line 601
    .line 602
    move-object/from16 v11, v26

    .line 603
    .line 604
    move-object v12, v4

    .line 605
    move/from16 v25, v13

    .line 606
    .line 607
    const/4 v13, 0x1

    .line 608
    move-object v4, v0

    .line 609
    move-object/from16 v0, v18

    .line 610
    .line 611
    move/from16 v18, v8

    .line 612
    .line 613
    move-object/from16 v8, v27

    .line 614
    .line 615
    :try_start_7
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/audioplayer/scanner/folder/В;->startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v27

    .line 619
    invoke-static/range {v27 .. v27}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 620
    .line 621
    .line 622
    if-eqz v0, :cond_13

    .line 623
    .line 624
    :try_start_8
    move-object/from16 v2, v27

    .line 625
    .line 626
    check-cast v2, Lׅ/zt;

    .line 627
    .line 628
    iput-object v0, v2, Lׅ/zt;->у:Ljava/lang/String;

    .line 629
    .line 630
    goto :goto_d

    .line 631
    :goto_c
    move-object v2, v0

    .line 632
    move-object/from16 v6, v27

    .line 633
    .line 634
    goto :goto_13

    .line 635
    :cond_13
    :goto_d
    move-object/from16 v0, v27

    .line 636
    .line 637
    check-cast v0, Lׅ/zt;

    .line 638
    .line 639
    iput-boolean v13, v0, Lׅ/zt;->р:Z

    .line 640
    .line 641
    iget v2, v0, Lׅ/zt;->B:I

    .line 642
    .line 643
    if-nez v2, :cond_14

    .line 644
    .line 645
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 646
    .line 647
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 648
    .line 649
    iget-object v4, v2, Lׅ/du;->X:Ljava/lang/Object;

    .line 650
    .line 651
    monitor-enter v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 652
    :try_start_9
    invoke-virtual {v2, v13, v3}, Lׅ/du;->Х(ZLׅ/gk1;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 653
    .line 654
    .line 655
    :try_start_a
    monitor-exit v4

    .line 656
    goto :goto_e

    .line 657
    :catchall_2
    move-exception v0

    .line 658
    monitor-exit v4

    .line 659
    throw v0

    .line 660
    :catchall_3
    move-exception v0

    .line 661
    goto :goto_c

    .line 662
    :cond_14
    :goto_e
    invoke-virtual {v11, v0}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 663
    .line 664
    .line 665
    goto :goto_12

    .line 666
    :catchall_4
    move-exception v0

    .line 667
    :goto_f
    move-object v2, v0

    .line 668
    move-object v6, v8

    .line 669
    goto :goto_13

    .line 670
    :catchall_5
    move-exception v0

    .line 671
    :goto_10
    move-object v12, v4

    .line 672
    move/from16 v29, v11

    .line 673
    .line 674
    move/from16 v25, v13

    .line 675
    .line 676
    move-object/from16 v11, v26

    .line 677
    .line 678
    move-object/from16 v8, v27

    .line 679
    .line 680
    const/4 v13, 0x1

    .line 681
    goto :goto_f

    .line 682
    :goto_11
    move-object/from16 v27, v8

    .line 683
    .line 684
    :goto_12
    const/4 v2, 0x0

    .line 685
    goto :goto_14

    .line 686
    :cond_15
    move-object/from16 v28, v0

    .line 687
    .line 688
    move-wide/from16 v21, v2

    .line 689
    .line 690
    move-object/from16 v24, v5

    .line 691
    .line 692
    move/from16 v19, v7

    .line 693
    .line 694
    move/from16 v18, v8

    .line 695
    .line 696
    move/from16 v29, v11

    .line 697
    .line 698
    move-object/from16 v23, v12

    .line 699
    .line 700
    move/from16 v25, v13

    .line 701
    .line 702
    move-object/from16 v11, v26

    .line 703
    .line 704
    move-object/from16 v8, v27

    .line 705
    .line 706
    const/4 v13, 0x1

    .line 707
    move-object v12, v4

    .line 708
    goto :goto_11

    .line 709
    :catchall_6
    move-exception v0

    .line 710
    move-wide/from16 v21, v2

    .line 711
    .line 712
    goto :goto_10

    .line 713
    :goto_13
    :try_start_b
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 714
    :catchall_7
    move-exception v0

    .line 715
    :try_start_c
    invoke-static {v12, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 716
    .line 717
    .line 718
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 719
    :catchall_8
    move-exception v0

    .line 720
    goto :goto_15

    .line 721
    :goto_14
    :try_start_d
    invoke-static {v12, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 722
    .line 723
    .line 724
    add-int/lit8 v7, v19, 0x1

    .line 725
    .line 726
    move-object/from16 v26, v11

    .line 727
    .line 728
    move/from16 v8, v18

    .line 729
    .line 730
    move-object/from16 v4, v20

    .line 731
    .line 732
    move-wide/from16 v2, v21

    .line 733
    .line 734
    move-object/from16 v12, v23

    .line 735
    .line 736
    move-object/from16 v5, v24

    .line 737
    .line 738
    move/from16 v13, v25

    .line 739
    .line 740
    move-object/from16 v0, v28

    .line 741
    .line 742
    move/from16 v11, v29

    .line 743
    .line 744
    const/4 v6, 0x0

    .line 745
    goto/16 :goto_6

    .line 746
    .line 747
    :catchall_9
    move-exception v0

    .line 748
    move-object/from16 v6, v27

    .line 749
    .line 750
    goto :goto_15

    .line 751
    :catchall_a
    move-exception v0

    .line 752
    move-wide/from16 v21, v2

    .line 753
    .line 754
    move/from16 v29, v11

    .line 755
    .line 756
    move/from16 v25, v13

    .line 757
    .line 758
    move-object/from16 v11, v26

    .line 759
    .line 760
    move-object/from16 v8, v27

    .line 761
    .line 762
    const/4 v13, 0x1

    .line 763
    move-object v6, v8

    .line 764
    goto :goto_15

    .line 765
    :cond_16
    move-wide/from16 v21, v2

    .line 766
    .line 767
    move/from16 v29, v11

    .line 768
    .line 769
    move/from16 v25, v13

    .line 770
    .line 771
    move-object/from16 v11, v26

    .line 772
    .line 773
    move-object/from16 v8, v27

    .line 774
    .line 775
    const/4 v13, 0x1

    .line 776
    move-object v6, v8

    .line 777
    goto :goto_16

    .line 778
    :catchall_b
    move-exception v0

    .line 779
    move-wide/from16 v21, v2

    .line 780
    .line 781
    move/from16 v29, v11

    .line 782
    .line 783
    move/from16 v25, v13

    .line 784
    .line 785
    const/4 v13, 0x1

    .line 786
    move-object v11, v7

    .line 787
    const/4 v6, 0x0

    .line 788
    goto :goto_15

    .line 789
    :cond_17
    move-wide/from16 v21, v2

    .line 790
    .line 791
    move/from16 v29, v11

    .line 792
    .line 793
    move/from16 v25, v13

    .line 794
    .line 795
    const/4 v13, 0x1

    .line 796
    move-object v11, v7

    .line 797
    const/4 v6, 0x0

    .line 798
    goto :goto_16

    .line 799
    :goto_15
    instance-of v2, v0, Ljava/lang/Exception;

    .line 800
    .line 801
    if-eqz v2, :cond_1f

    .line 802
    .line 803
    const-string v2, "Scan.DirWalker"

    .line 804
    .line 805
    invoke-static {v2, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 806
    .line 807
    .line 808
    :goto_16
    iget v0, v11, Lׅ/bx;->A:I

    .line 809
    .line 810
    if-lez v0, :cond_19

    .line 811
    .line 812
    iget-object v2, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 813
    .line 814
    add-int/lit8 v3, v0, -0x1

    .line 815
    .line 816
    div-int/lit8 v0, v0, 0x2

    .line 817
    .line 818
    const/4 v4, 0x0

    .line 819
    :goto_17
    if-ge v4, v0, :cond_18

    .line 820
    .line 821
    sub-int v5, v3, v4

    .line 822
    .line 823
    aget-object v7, v2, v4

    .line 824
    .line 825
    aget-object v8, v2, v5

    .line 826
    .line 827
    aput-object v8, v2, v4

    .line 828
    .line 829
    aput-object v7, v2, v5

    .line 830
    .line 831
    add-int/lit8 v4, v4, 0x1

    .line 832
    .line 833
    goto :goto_17

    .line 834
    :cond_18
    invoke-static {v10, v11}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 835
    .line 836
    .line 837
    :cond_19
    :goto_18
    if-eqz v6, :cond_1e

    .line 838
    .line 839
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 840
    .line 841
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 842
    .line 843
    :try_start_e
    invoke-virtual {v2, v0, v15}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 844
    .line 845
    .line 846
    move-result-object v31

    .line 847
    if-eqz v31, :cond_1c

    .line 848
    .line 849
    invoke-virtual {v2, v0, v15}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    const/4 v4, 0x0

    .line 854
    invoke-virtual {v2, v0, v3, v4}, Lׅ/gk1;->Р(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 855
    .line 856
    .line 857
    move-result-object v30

    .line 858
    invoke-static/range {v30 .. v30}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 859
    .line 860
    .line 861
    sget-object v32, Lׅ/fk1;->A:[Ljava/lang/String;

    .line 862
    .line 863
    const/16 v34, 0x0

    .line 864
    .line 865
    const/16 v35, 0x0

    .line 866
    .line 867
    const/16 v33, 0x0

    .line 868
    .line 869
    invoke-virtual/range {v30 .. v35}, Landroid/content/ContentProviderClient;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 870
    .line 871
    .line 872
    move-result-object v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    .line 873
    if-eqz v2, :cond_1c

    .line 874
    .line 875
    :try_start_f
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 876
    .line 877
    .line 878
    move-result v0

    .line 879
    if-eqz v0, :cond_1b

    .line 880
    .line 881
    new-instance v0, Lׅ/qx1;

    .line 882
    .line 883
    const/4 v4, 0x0

    .line 884
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v3

    .line 888
    if-nez v3, :cond_1a

    .line 889
    .line 890
    move-object v3, v15

    .line 891
    :cond_1a
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 892
    .line 893
    .line 894
    move-result v4

    .line 895
    const/4 v5, 0x2

    .line 896
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 897
    .line 898
    .line 899
    move-result v5

    .line 900
    const/4 v7, 0x0

    .line 901
    invoke-direct {v0, v4, v3, v5, v7}, Lׅ/qx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_d

    .line 902
    .line 903
    .line 904
    :try_start_10
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 905
    .line 906
    .line 907
    const/4 v11, 0x0

    .line 908
    goto :goto_1c

    .line 909
    :catchall_c
    move-exception v0

    .line 910
    goto :goto_1a

    .line 911
    :catchall_d
    move-exception v0

    .line 912
    move-object v3, v0

    .line 913
    goto :goto_19

    .line 914
    :cond_1b
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_c

    .line 915
    .line 916
    .line 917
    goto :goto_1b

    .line 918
    :goto_19
    :try_start_11
    throw v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_e

    .line 919
    :catchall_e
    move-exception v0

    .line 920
    :try_start_12
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 921
    .line 922
    .line 923
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    .line 924
    :goto_1a
    instance-of v2, v0, Ljava/lang/Exception;

    .line 925
    .line 926
    if-eqz v2, :cond_1d

    .line 927
    .line 928
    const-string v2, "Scan.DirWalker"

    .line 929
    .line 930
    const-string v3, ""

    .line 931
    .line 932
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 933
    .line 934
    .line 935
    :cond_1c
    :goto_1b
    new-instance v0, Lׅ/qx1;

    .line 936
    .line 937
    const/4 v2, 0x0

    .line 938
    const/4 v11, 0x0

    .line 939
    invoke-direct {v0, v11, v15, v11, v2}, Lׅ/qx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 940
    .line 941
    .line 942
    :goto_1c
    move-object v8, v6

    .line 943
    move-object v6, v0

    .line 944
    goto :goto_1d

    .line 945
    :cond_1d
    throw v0

    .line 946
    :cond_1e
    const/4 v2, 0x0

    .line 947
    const/4 v11, 0x0

    .line 948
    move-object v8, v6

    .line 949
    move-object v6, v2

    .line 950
    goto :goto_1d

    .line 951
    :cond_1f
    throw v0

    .line 952
    :cond_20
    move-wide/from16 v21, v2

    .line 953
    .line 954
    move-object v2, v6

    .line 955
    move/from16 v29, v11

    .line 956
    .line 957
    move/from16 v25, v13

    .line 958
    .line 959
    const/4 v11, 0x0

    .line 960
    const/4 v13, 0x1

    .line 961
    move-object v8, v6

    .line 962
    :goto_1d
    if-nez v6, :cond_21

    .line 963
    .line 964
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 965
    .line 966
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 967
    .line 968
    const v3, 0x7f080351

    .line 969
    .line 970
    .line 971
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 972
    .line 973
    .line 974
    move-result-object v3

    .line 975
    invoke-virtual {v0, v2, v15, v3}, Lׅ/gk1;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lׅ/qx1;

    .line 976
    .line 977
    .line 978
    move-result-object v6

    .line 979
    :cond_21
    move-object v0, v6

    .line 980
    iget-object v3, v0, Lׅ/qx1;->В:Ljava/lang/String;

    .line 981
    .line 982
    iget-object v4, v0, Lׅ/qx1;->B:Ljava/lang/String;

    .line 983
    .line 984
    const/4 v7, -0x1

    .line 985
    move-object v2, v15

    .line 986
    move-wide/from16 v5, v21

    .line 987
    .line 988
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/audioplayer/scanner/folder/В;->startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v6

    .line 992
    move-object v7, v1

    .line 993
    if-eqz v17, :cond_22

    .line 994
    .line 995
    iget v0, v0, Lׅ/qx1;->А:I

    .line 996
    .line 997
    and-int/2addr v0, v13

    .line 998
    if-eqz v0, :cond_22

    .line 999
    .line 1000
    move-object v0, v6

    .line 1001
    check-cast v0, Lׅ/zt;

    .line 1002
    .line 1003
    if-eqz v0, :cond_22

    .line 1004
    .line 1005
    iput-object v2, v0, Lׅ/zt;->у:Ljava/lang/String;

    .line 1006
    .line 1007
    :cond_22
    if-nez v6, :cond_24

    .line 1008
    .line 1009
    const-string v0, "Scan.DirWalker"

    .line 1010
    .line 1011
    const-string v1, "scanMultiple !dirObj root="

    .line 1012
    .line 1013
    invoke-static {v1, v2, v0}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1017
    .line 1018
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1019
    .line 1020
    if-eqz v0, :cond_23

    .line 1021
    .line 1022
    sget-object v0, Lׅ/kl1;->A:Lׅ/kl1;

    .line 1023
    .line 1024
    goto :goto_1e

    .line 1025
    :cond_23
    sget-object v0, Lׅ/kl1;->X:Lׅ/kl1;

    .line 1026
    .line 1027
    :goto_1e
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    return-object v0

    .line 1032
    :cond_24
    if-nez v16, :cond_25

    .line 1033
    .line 1034
    new-instance v0, Lׅ/nl1;

    .line 1035
    .line 1036
    const/16 v1, 0x1f

    .line 1037
    .line 1038
    invoke-direct {v0, v1, v6, v2, v13}, Lׅ/nl1;-><init>(ILjava/lang/Object;Ljava/lang/String;Z)V

    .line 1039
    .line 1040
    .line 1041
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1042
    .line 1043
    .line 1044
    const-string v0, "Scan.DirWalker"

    .line 1045
    .line 1046
    iget-boolean v1, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 1047
    .line 1048
    iget-boolean v3, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->a:Z

    .line 1049
    .line 1050
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1051
    .line 1052
    const-string v5, "Starting scan="

    .line 1053
    .line 1054
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1058
    .line 1059
    .line 1060
    const-string v2, " fast="

    .line 1061
    .line 1062
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1063
    .line 1064
    .line 1065
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1066
    .line 1067
    .line 1068
    const-string v1, " full="

    .line 1069
    .line 1070
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1074
    .line 1075
    .line 1076
    const-string v1, " rootKind=direct-fs dispatch=fs-job"

    .line 1077
    .line 1078
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v1

    .line 1085
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1086
    .line 1087
    .line 1088
    goto/16 :goto_1f

    .line 1089
    .line 1090
    :cond_25
    new-instance v0, Lׅ/ok1;

    .line 1091
    .line 1092
    iget-object v1, v7, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 1093
    .line 1094
    iget-object v3, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->C:Landroid/content/Context;

    .line 1095
    .line 1096
    invoke-virtual {v1, v3, v2}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v1

    .line 1100
    invoke-direct {v0, v2, v6, v1}, Lׅ/ok1;-><init>(Ljava/lang/String;Ljava/lang/Object;Landroid/net/Uri;)V

    .line 1101
    .line 1102
    .line 1103
    new-instance v1, Lׅ/ol1;

    .line 1104
    .line 1105
    invoke-static {v2}, Lׅ/fk1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    const/16 v5, 0x20

    .line 1110
    .line 1111
    move-object v3, v2

    .line 1112
    move-object v2, v0

    .line 1113
    invoke-direct/range {v1 .. v6}, Lׅ/ol1;-><init>(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 1114
    .line 1115
    .line 1116
    move-object v2, v3

    .line 1117
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1118
    .line 1119
    .line 1120
    const-string v0, "Scan.DirWalker"

    .line 1121
    .line 1122
    iget-boolean v1, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 1123
    .line 1124
    iget-boolean v3, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->a:Z

    .line 1125
    .line 1126
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1127
    .line 1128
    const-string v5, "Starting scan="

    .line 1129
    .line 1130
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1131
    .line 1132
    .line 1133
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1134
    .line 1135
    .line 1136
    const-string v2, " fast="

    .line 1137
    .line 1138
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1139
    .line 1140
    .line 1141
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1142
    .line 1143
    .line 1144
    const-string v1, " full="

    .line 1145
    .line 1146
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1150
    .line 1151
    .line 1152
    const-string v1, " rootKind=saf-or-provider dispatch=saf-job"

    .line 1153
    .line 1154
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v1

    .line 1161
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1162
    .line 1163
    .line 1164
    goto :goto_1f

    .line 1165
    :cond_26
    move-object v7, v1

    .line 1166
    move/from16 v29, v11

    .line 1167
    .line 1168
    move/from16 v25, v13

    .line 1169
    .line 1170
    move-object v2, v15

    .line 1171
    const/4 v11, 0x0

    .line 1172
    if-eqz v5, :cond_27

    .line 1173
    .line 1174
    iget-object v0, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->c:Lׅ/sx1;

    .line 1175
    .line 1176
    sget-object v1, Lׅ/j1;->X:Lׅ/j1;

    .line 1177
    .line 1178
    iget-object v0, v0, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 1179
    .line 1180
    check-cast v0, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 1181
    .line 1182
    invoke-static {v2}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v3

    .line 1186
    invoke-virtual {v0, v3, v1}, Ljava/util/concurrent/ConcurrentSkipListMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    const-string v0, "Scan.DirWalker"

    .line 1190
    .line 1191
    const-string v1, "scanMultiple IGNORE inaccessible root="

    .line 1192
    .line 1193
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v1

    .line 1197
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1198
    .line 1199
    .line 1200
    goto :goto_1f

    .line 1201
    :cond_27
    iget-object v1, v7, Lcom/maxmpz/audioplayer/scanner/folder/В;->С:Landroid/database/sqlite/SQLiteDatabase;

    .line 1202
    .line 1203
    invoke-static {v2}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v0

    .line 1207
    const-string v2, "%"

    .line 1208
    .line 1209
    invoke-static {v0, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v0

    .line 1213
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v0

    .line 1217
    :try_start_13
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 1218
    .line 1219
    .line 1220
    const-string v2, "folder_files"

    .line 1221
    .line 1222
    const-string v3, "folder_id IN (SELECT _id FROM folders WHERE path LIKE ? ESCAPE \'\\\' COLLATE NOCASE)"

    .line 1223
    .line 1224
    invoke-virtual {v1, v2, v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 1225
    .line 1226
    .line 1227
    const-string v2, "folders"

    .line 1228
    .line 1229
    const-string v3, "path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 1230
    .line 1231
    invoke-virtual {v1, v2, v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 1232
    .line 1233
    .line 1234
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 1235
    .line 1236
    .line 1237
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1238
    .line 1239
    .line 1240
    :goto_1f
    add-int/lit8 v13, v25, 0x1

    .line 1241
    .line 1242
    move-object v1, v7

    .line 1243
    move/from16 v11, v29

    .line 1244
    .line 1245
    const/4 v12, 0x0

    .line 1246
    goto/16 :goto_0

    .line 1247
    .line 1248
    :catchall_f
    move-exception v0

    .line 1249
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1250
    .line 1251
    .line 1252
    throw v0

    .line 1253
    :cond_28
    move-object v7, v1

    .line 1254
    const/4 v11, 0x0

    .line 1255
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1256
    .line 1257
    .line 1258
    move-result v0

    .line 1259
    if-nez v0, :cond_2e

    .line 1260
    .line 1261
    :try_start_14
    new-instance v0, Lׅ/ll1;

    .line 1262
    .line 1263
    iget v1, v7, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->p:I

    .line 1264
    .line 1265
    iget v2, v7, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->р:I

    .line 1266
    .line 1267
    invoke-direct {v0, v1, v2}, Lׅ/ll1;-><init>(II)V

    .line 1268
    .line 1269
    .line 1270
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1271
    .line 1272
    .line 1273
    move-result v1

    .line 1274
    const/4 v2, 0x0

    .line 1275
    :goto_20
    if-ge v2, v1, :cond_29

    .line 1276
    .line 1277
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v3

    .line 1281
    add-int/lit8 v2, v2, 0x1

    .line 1282
    .line 1283
    check-cast v3, Lׅ/ql1;

    .line 1284
    .line 1285
    invoke-virtual {v0, v3}, Lׅ/ll1;->Х(Lׅ/ql1;)V

    .line 1286
    .line 1287
    .line 1288
    goto :goto_20

    .line 1289
    :catch_1
    move-exception v0

    .line 1290
    goto :goto_21

    .line 1291
    :cond_29
    invoke-virtual {v0}, Lׅ/ll1;->х()V

    .line 1292
    .line 1293
    .line 1294
    invoke-virtual {v7, v0}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->А(Lׅ/ll1;)Lׅ/tl1;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v0
    :try_end_14
    .catch Ljava/lang/IllegalStateException; {:try_start_14 .. :try_end_14} :catch_1

    .line 1298
    goto :goto_22

    .line 1299
    :goto_21
    const-string v1, "DirAndSAFScanner"

    .line 1300
    .line 1301
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v0

    .line 1305
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1306
    .line 1307
    .line 1308
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    .line 1309
    .line 1310
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v0

    .line 1314
    :goto_22
    iget-object v1, v0, Lׅ/tl1;->В:Lׅ/yl1;

    .line 1315
    .line 1316
    sget-object v2, Lׅ/yl1;->A:Lׅ/yl1;

    .line 1317
    .line 1318
    if-ne v1, v2, :cond_2d

    .line 1319
    .line 1320
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1321
    .line 1322
    .line 1323
    move-result v0

    .line 1324
    const/4 v12, 0x0

    .line 1325
    :cond_2a
    if-ge v12, v0, :cond_2e

    .line 1326
    .line 1327
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v1

    .line 1331
    add-int/lit8 v12, v12, 0x1

    .line 1332
    .line 1333
    sget-boolean v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1334
    .line 1335
    sget-boolean v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1336
    .line 1337
    if-eqz v2, :cond_2b

    .line 1338
    .line 1339
    sget-object v0, Lׅ/kl1;->A:Lׅ/kl1;

    .line 1340
    .line 1341
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v0

    .line 1345
    return-object v0

    .line 1346
    :cond_2b
    invoke-virtual {v7, v1}, Lcom/maxmpz/audioplayer/scanner/folder/В;->Х(Ljava/lang/Object;)Z

    .line 1347
    .line 1348
    .line 1349
    move-result v1

    .line 1350
    if-nez v1, :cond_2a

    .line 1351
    .line 1352
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1353
    .line 1354
    if-eqz v0, :cond_2c

    .line 1355
    .line 1356
    sget-object v0, Lׅ/kl1;->A:Lׅ/kl1;

    .line 1357
    .line 1358
    goto :goto_23

    .line 1359
    :cond_2c
    sget-object v0, Lׅ/kl1;->X:Lׅ/kl1;

    .line 1360
    .line 1361
    :goto_23
    invoke-static {v0}, Lׅ/ww0;->B(Lׅ/kl1;)Lׅ/tl1;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v0

    .line 1365
    :cond_2d
    return-object v0

    .line 1366
    :cond_2e
    sget-object v0, Lׅ/tl1;->А:Lׅ/tl1;

    .line 1367
    .line 1368
    return-object v0
.end method

.method public final y(ZZ)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 p1, p1, 0xf

    .line 16
    .line 17
    const/16 v2, 0x8

    .line 18
    .line 19
    if-ne p1, v2, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    and-int/lit8 p2, p2, 0x1f

    .line 35
    .line 36
    const/16 v3, 0x10

    .line 37
    .line 38
    if-ne p2, v3, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v0, p1

    .line 42
    :goto_1
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->f:Lׅ/p40;

    .line 61
    .line 62
    invoke-virtual {v0, p1, p2}, Lׅ/p40;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_2
    return-void
.end method

.method public final Х(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.scanner.folder.DirContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/zt;

    .line 7
    .line 8
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 9
    .line 10
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p1, Lׅ/zt;->P:Z

    .line 18
    .line 19
    iget v2, p1, Lׅ/zt;->B:I

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/zt;->В()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    iget-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/audioplayer/scanner/folder/В;->y(ZZ)V

    .line 35
    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    if-ne v2, v0, :cond_4

    .line 39
    .line 40
    iget-boolean v2, p1, Lׅ/zt;->p:Z

    .line 41
    .line 42
    if-nez v2, :cond_4

    .line 43
    .line 44
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->с:Z

    .line 45
    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    iget-object v2, p1, Lׅ/zt;->X:Lׅ/zt;

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    iget v2, v2, Lׅ/zt;->B:I

    .line 53
    .line 54
    if-eq v2, v0, :cond_3

    .line 55
    .line 56
    :cond_2
    const/4 v2, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/4 v2, 0x3

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    const/4 v2, 0x0

    .line 61
    :goto_0
    if-nez v2, :cond_6

    .line 62
    .line 63
    iget-boolean v2, p1, Lׅ/zt;->р:Z

    .line 64
    .line 65
    if-nez v2, :cond_5

    .line 66
    .line 67
    const/4 v2, 0x2

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    const/4 v2, 0x1

    .line 70
    :cond_6
    :goto_1
    iget-object v3, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 71
    .line 72
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    .line 73
    .line 74
    .line 75
    iget-object v3, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 76
    .line 77
    new-instance v4, Lׅ/r51;

    .line 78
    .line 79
    invoke-direct {v4, p1, v2}, Lׅ/r51;-><init>(Lׅ/zt;I)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 83
    .line 84
    iget-object v2, v3, Lׅ/du;->X:Ljava/lang/Object;

    .line 85
    .line 86
    monitor-enter v2

    .line 87
    :try_start_0
    iget-object v5, v3, Lׅ/du;->u:Lׅ/xu1;

    .line 88
    .line 89
    invoke-virtual {v5}, Lׅ/xu1;->y()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_7

    .line 94
    .line 95
    invoke-virtual {v3, v0, p1}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    goto :goto_3

    .line 101
    :cond_7
    :goto_2
    iget-object p1, v3, Lׅ/du;->u:Lׅ/xu1;

    .line 102
    .line 103
    invoke-virtual {p1, v4}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    monitor-exit v2

    .line 107
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/audioplayer/scanner/folder/В;->y(ZZ)V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :goto_3
    monitor-exit v2

    .line 112
    throw p1
.end method

.method public final х()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/du;->X:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    iget-object v3, v0, Lׅ/du;->t:Lׅ/xu1;

    .line 9
    .line 10
    iget v3, v3, Lׅ/bx;->A:I

    .line 11
    .line 12
    if-gtz v3, :cond_0

    .line 13
    .line 14
    iget-object v3, v0, Lׅ/du;->s:Lׅ/xu1;

    .line 15
    .line 16
    iget v3, v3, Lׅ/bx;->A:I

    .line 17
    .line 18
    if-gtz v3, :cond_0

    .line 19
    .line 20
    iget-object v3, v0, Lׅ/du;->u:Lׅ/xu1;

    .line 21
    .line 22
    iget v3, v3, Lׅ/bx;->A:I

    .line 23
    .line 24
    if-gtz v3, :cond_0

    .line 25
    .line 26
    iget-object v3, v0, Lׅ/du;->v:Lׅ/xu1;

    .line 27
    .line 28
    iget v3, v3, Lׅ/bx;->A:I

    .line 29
    .line 30
    if-gtz v3, :cond_0

    .line 31
    .line 32
    iget-object v3, v0, Lׅ/du;->w:Lׅ/xu1;

    .line 33
    .line 34
    iget v3, v3, Lׅ/bx;->A:I

    .line 35
    .line 36
    if-gtz v3, :cond_0

    .line 37
    .line 38
    iget-object v3, v0, Lׅ/du;->z:Lׅ/xu1;

    .line 39
    .line 40
    iget v3, v3, Lׅ/bx;->A:I

    .line 41
    .line 42
    if-lez v3, :cond_1

    .line 43
    .line 44
    :cond_0
    const/4 v3, 0x0

    .line 45
    invoke-virtual {v0, v3, v1}, Lׅ/du;->Х(ZLׅ/gk1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    :cond_1
    monitor-exit v2

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    monitor-exit v2

    .line 52
    throw v0
.end method
