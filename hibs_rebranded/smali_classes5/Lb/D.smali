.class public LLb/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/z;


# instance fields
.field public a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LLb/C;",
            "LLb/C;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ldb/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LLb/D;->a:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ldb/d;Ljava/lang/String;[Ldb/y;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LLb/D;->a:Ljava/util/Map;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, p5, :cond_1

    .line 13
    .line 14
    add-int v4, p4, v3

    .line 15
    .line 16
    :try_start_0
    aget-object v4, p3, v4

    .line 17
    .line 18
    const-class v5, LLb/C;

    .line 19
    .line 20
    invoke-interface {v4, v5}, Ldb/y;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, LLb/C;

    .line 25
    .line 26
    iget-object v5, p0, LLb/D;->a:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, LLb/C;

    .line 33
    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    iget v6, v5, LLb/C;->e:I

    .line 37
    .line 38
    iput v6, v4, LLb/C;->e:I

    .line 39
    .line 40
    iget-object v6, v5, LLb/C;->f:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v6, v4, LLb/C;->f:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v5, v5, LLb/C;->g:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v5, v4, LLb/C;->g:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_3

    .line 51
    :cond_0
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-lez p3, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    new-array p3, p3, [LLb/C;

    .line 68
    .line 69
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    check-cast p3, [LLb/C;

    .line 74
    .line 75
    invoke-virtual {p0, p2, p1, p3}, LLb/D;->i(Ljava/lang/String;Ldb/d;[Ldb/y;)V

    .line 76
    .line 77
    .line 78
    :goto_2
    array-length p1, p3

    .line 79
    if-ge v2, p1, :cond_2

    .line 80
    .line 81
    iget-object p1, p0, LLb/D;->a:Ljava/util/Map;

    .line 82
    .line 83
    aget-object p2, p3, v2

    .line 84
    .line 85
    invoke-interface {p1, p2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    add-int/lit8 v2, v2, 0x1

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    monitor-exit v1

    .line 92
    return-void

    .line 93
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    throw p1
.end method

.method public b(Ldb/d;Ljava/lang/String;I)Ljava/util/Map;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/Map<",
            "Ldb/y;",
            "Ljava/util/List<",
            "Ldb/y;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p2}, LLb/D;->g(Ldb/d;Ljava/lang/String;)LLb/C;

    .line 4
    .line 5
    .line 6
    move-result-object v7

    .line 7
    move-object/from16 v8, p0

    .line 8
    .line 9
    iget-object v9, v8, LLb/D;->a:Ljava/util/Map;

    .line 10
    .line 11
    monitor-enter v9

    .line 12
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "ncacn_np:"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, "[\\PIPE\\samr]"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object/from16 v10, p1

    .line 35
    .line 36
    invoke-static {v1, v10}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 37
    .line 38
    .line 39
    move-result-object v11
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    :try_start_1
    new-instance v1, Lhb/v$j;

    .line 41
    .line 42
    invoke-direct {v1}, Lhb/v$j;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v12, Lhb/s;

    .line 46
    .line 47
    const/high16 v2, 0x2000000

    .line 48
    .line 49
    invoke-direct {v12, v11, v0, v2}, Lhb/s;-><init>(Lgb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 50
    .line 51
    .line 52
    :try_start_2
    new-instance v13, Lhb/r;

    .line 53
    .line 54
    invoke-direct {v13, v11, v12, v2, v7}, Lhb/r;-><init>(Lgb/f;Lhb/s;ILgb/l$b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 55
    .line 56
    .line 57
    :try_start_3
    new-instance v14, Lhb/d;

    .line 58
    .line 59
    const v2, 0xffff

    .line 60
    .line 61
    .line 62
    invoke-direct {v14, v13, v2, v1}, Lhb/d;-><init>(Lhb/r;ILhb/v$j;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v11, v14}, Lgb/f;->a0(Lgb/g;)V

    .line 66
    .line 67
    .line 68
    iget v1, v14, Lhb/v$d;->g:I

    .line 69
    .line 70
    if-nez v1, :cond_4

    .line 71
    .line 72
    new-instance v6, Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    :goto_0
    iget-object v1, v14, Lhb/v$d;->k:Lhb/v$j;

    .line 79
    .line 80
    iget v2, v1, Lhb/v$j;->a:I

    .line 81
    .line 82
    if-ge v5, v2, :cond_3

    .line 83
    .line 84
    iget-object v1, v1, Lhb/v$j;->b:[Lhb/v$k;

    .line 85
    .line 86
    aget-object v4, v1, v5

    .line 87
    .line 88
    iget v3, v4, Lhb/v$k;->a:I

    .line 89
    .line 90
    move-object/from16 v1, p0

    .line 91
    .line 92
    move-object/from16 v2, p1

    .line 93
    .line 94
    move/from16 v16, v3

    .line 95
    .line 96
    move-object/from16 v3, p2

    .line 97
    .line 98
    move-object v15, v4

    .line 99
    move-object v4, v7

    .line 100
    move/from16 v17, v5

    .line 101
    .line 102
    move/from16 v5, v16

    .line 103
    .line 104
    move-object v0, v6

    .line 105
    move/from16 v6, p3

    .line 106
    .line 107
    invoke-virtual/range {v1 .. v6}, LLb/D;->f(Ldb/d;Ljava/lang/String;Ldb/y;II)[LLb/C;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    new-instance v2, LLb/C;

    .line 112
    .line 113
    iget v3, v15, Lhb/v$k;->a:I

    .line 114
    .line 115
    invoke-direct {v2, v7, v3}, LLb/C;-><init>(LLb/C;I)V

    .line 116
    .line 117
    .line 118
    const/4 v3, 0x4

    .line 119
    iput v3, v2, LLb/C;->e:I

    .line 120
    .line 121
    invoke-virtual {v7}, LLb/C;->j()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iput-object v3, v2, LLb/C;->f:Ljava/lang/String;

    .line 126
    .line 127
    new-instance v3, Lgb/k;

    .line 128
    .line 129
    iget-object v4, v15, Lhb/v$k;->b:Lgb/l$c;

    .line 130
    .line 131
    const/4 v5, 0x0

    .line 132
    invoke-direct {v3, v4, v5}, Lgb/k;-><init>(Lgb/l$c;Z)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3}, Lgb/k;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    iput-object v3, v2, LLb/C;->g:Ljava/lang/String;

    .line 140
    .line 141
    const/4 v5, 0x0

    .line 142
    :goto_1
    array-length v3, v1

    .line 143
    if-ge v5, v3, :cond_2

    .line 144
    .line 145
    aget-object v3, v1, v5

    .line 146
    .line 147
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Ljava/util/List;

    .line 152
    .line 153
    if-nez v3, :cond_0

    .line 154
    .line 155
    new-instance v3, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    aget-object v4, v1, v5

    .line 161
    .line 162
    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :catchall_0
    move-exception v0

    .line 167
    move-object v1, v0

    .line 168
    goto :goto_3

    .line 169
    :cond_0
    :goto_2
    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-nez v4, :cond_1

    .line 174
    .line 175
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 176
    .line 177
    .line 178
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_2
    add-int/lit8 v5, v17, 0x1

    .line 182
    .line 183
    move-object v6, v0

    .line 184
    move-object/from16 v0, p2

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_3
    move-object v0, v6

    .line 188
    :try_start_4
    invoke-virtual {v13}, Lhb/r;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 189
    .line 190
    .line 191
    :try_start_5
    invoke-virtual {v12}, Lhb/s;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 192
    .line 193
    .line 194
    :try_start_6
    invoke-virtual {v11}, Lgb/f;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 195
    .line 196
    .line 197
    :try_start_7
    monitor-exit v9
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 198
    return-object v0

    .line 199
    :catchall_1
    move-exception v0

    .line 200
    goto :goto_a

    .line 201
    :catch_0
    move-exception v0

    .line 202
    goto :goto_9

    .line 203
    :catchall_2
    move-exception v0

    .line 204
    move-object v1, v0

    .line 205
    goto :goto_7

    .line 206
    :catchall_3
    move-exception v0

    .line 207
    move-object v1, v0

    .line 208
    goto :goto_5

    .line 209
    :cond_4
    :try_start_8
    new-instance v0, LLb/O;

    .line 210
    .line 211
    iget v1, v14, Lhb/v$d;->g:I

    .line 212
    .line 213
    const/4 v2, 0x0

    .line 214
    invoke-direct {v0, v1, v2}, LLb/O;-><init>(IZ)V

    .line 215
    .line 216
    .line 217
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 218
    :goto_3
    :try_start_9
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 219
    :catchall_4
    move-exception v0

    .line 220
    move-object v2, v0

    .line 221
    :try_start_a
    invoke-virtual {v13}, Lhb/r;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 222
    .line 223
    .line 224
    goto :goto_4

    .line 225
    :catchall_5
    move-exception v0

    .line 226
    move-object v3, v0

    .line 227
    :try_start_b
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    :goto_4
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 231
    :goto_5
    :try_start_c
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 232
    :catchall_6
    move-exception v0

    .line 233
    move-object v2, v0

    .line 234
    :try_start_d
    invoke-virtual {v12}, Lhb/s;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 235
    .line 236
    .line 237
    goto :goto_6

    .line 238
    :catchall_7
    move-exception v0

    .line 239
    move-object v3, v0

    .line 240
    :try_start_e
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 241
    .line 242
    .line 243
    :goto_6
    throw v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 244
    :goto_7
    :try_start_f
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 245
    :catchall_8
    move-exception v0

    .line 246
    move-object v2, v0

    .line 247
    if-eqz v11, :cond_5

    .line 248
    .line 249
    :try_start_10
    invoke-virtual {v11}, Lgb/f;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 250
    .line 251
    .line 252
    goto :goto_8

    .line 253
    :catchall_9
    move-exception v0

    .line 254
    move-object v3, v0

    .line 255
    :try_start_11
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 256
    .line 257
    .line 258
    :cond_5
    :goto_8
    throw v2
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 259
    :goto_9
    :try_start_12
    new-instance v1, Ldb/e;

    .line 260
    .line 261
    const-string v2, "Failed to resolve groups"

    .line 262
    .line 263
    invoke-direct {v1, v2, v0}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw v1

    .line 267
    :goto_a
    monitor-exit v9
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 268
    throw v0
.end method

.method public bridge synthetic c(Ldb/d;Ljava/lang/String;)Ldb/y;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/D;->g(Ldb/d;Ljava/lang/String;)LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Ldb/d;Ljava/lang/String;[Ldb/y;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LLb/D;->a:Ljava/util/Map;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    :try_start_0
    array-length v4, p3

    .line 13
    if-ge v3, v4, :cond_1

    .line 14
    .line 15
    aget-object v4, p3, v3

    .line 16
    .line 17
    const-class v5, LLb/C;

    .line 18
    .line 19
    invoke-interface {v4, v5}, Ldb/y;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, LLb/C;

    .line 24
    .line 25
    iget-object v5, p0, LLb/D;->a:Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    check-cast v5, LLb/C;

    .line 32
    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    iget v6, v5, LLb/C;->e:I

    .line 36
    .line 37
    iput v6, v4, LLb/C;->e:I

    .line 38
    .line 39
    iget-object v6, v5, LLb/C;->f:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v6, v4, LLb/C;->f:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v5, v5, LLb/C;->g:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v5, v4, LLb/C;->g:Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_3

    .line 50
    :cond_0
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    if-lez p3, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    new-array p3, p3, [LLb/C;

    .line 67
    .line 68
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    check-cast p3, [LLb/C;

    .line 73
    .line 74
    invoke-virtual {p0, p2, p1, p3}, LLb/D;->i(Ljava/lang/String;Ldb/d;[Ldb/y;)V

    .line 75
    .line 76
    .line 77
    :goto_2
    array-length p1, p3

    .line 78
    if-ge v2, p1, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, LLb/D;->a:Ljava/util/Map;

    .line 81
    .line 82
    aget-object p2, p3, v2

    .line 83
    .line 84
    invoke-interface {p1, p2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    monitor-exit v1

    .line 91
    return-void

    .line 92
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    throw p1
.end method

.method public bridge synthetic e(Ldb/d;Ljava/lang/String;Ldb/y;II)[Ldb/y;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p5}, LLb/D;->f(Ldb/d;Ljava/lang/String;Ldb/y;II)[LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Ldb/d;Ljava/lang/String;Ldb/y;II)[LLb/C;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    new-instance v2, Lhb/t$k;

    .line 6
    .line 7
    invoke-direct {v2}, Lhb/t$k;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v1, LLb/D;->a:Ljava/util/Map;

    .line 11
    .line 12
    monitor-enter v3

    .line 13
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v5, "ncacn_np:"

    .line 19
    .line 20
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v5, "[\\PIPE\\samr]"

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    move-object/from16 v5, p1

    .line 36
    .line 37
    invoke-static {v4, v5}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 38
    .line 39
    .line 40
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 41
    :try_start_1
    new-instance v5, Lhb/s;

    .line 42
    .line 43
    const/16 v6, 0x30

    .line 44
    .line 45
    invoke-direct {v5, v4, v0, v6}, Lhb/s;-><init>(Lgb/f;Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lhb/r;

    .line 49
    .line 50
    const-class v6, Lgb/l$b;

    .line 51
    .line 52
    move-object/from16 v7, p3

    .line 53
    .line 54
    invoke-interface {v7, v6}, Ldb/y;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Lgb/l$b;

    .line 59
    .line 60
    const/16 v7, 0x200

    .line 61
    .line 62
    invoke-direct {v0, v4, v5, v7, v6}, Lhb/r;-><init>(Lgb/f;Lhb/s;ILgb/l$b;)V

    .line 63
    .line 64
    .line 65
    new-instance v5, Lhb/q;

    .line 66
    .line 67
    const v6, 0x2000c

    .line 68
    .line 69
    .line 70
    move/from16 v7, p4

    .line 71
    .line 72
    invoke-direct {v5, v4, v0, v6, v7}, Lhb/q;-><init>(Lgb/f;Lhb/r;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 73
    .line 74
    .line 75
    :try_start_2
    new-instance v0, Lhb/e;

    .line 76
    .line 77
    invoke-direct {v0, v5, v2}, Lhb/e;-><init>(Lhb/q;Lhb/t$k;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v0}, Lgb/f;->a0(Lgb/g;)V

    .line 81
    .line 82
    .line 83
    iget v2, v0, Lhb/v$e;->g:I

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    iget-object v2, v0, Lhb/v$e;->i:Lhb/t$k;

    .line 89
    .line 90
    iget v2, v2, Lhb/t$k;->a:I

    .line 91
    .line 92
    new-array v7, v2, [LLb/C;

    .line 93
    .line 94
    invoke-virtual {v4}, Lgb/f;->u()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-virtual {v4}, Lgb/f;->D()Ldb/d;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    :goto_0
    if-ge v6, v2, :cond_0

    .line 103
    .line 104
    new-instance v15, LLb/C;

    .line 105
    .line 106
    iget-object v10, v0, Lhb/v$e;->i:Lhb/t$k;

    .line 107
    .line 108
    iget-object v10, v10, Lhb/t$k;->b:[Lhb/t$l;

    .line 109
    .line 110
    aget-object v10, v10, v6

    .line 111
    .line 112
    iget-object v11, v10, Lhb/t$l;->a:Lgb/l$b;

    .line 113
    .line 114
    const/4 v14, 0x0

    .line 115
    const/16 v16, 0x0

    .line 116
    .line 117
    const/4 v12, 0x0

    .line 118
    const/4 v13, 0x0

    .line 119
    move-object v10, v15

    .line 120
    move-object/from16 p1, v0

    .line 121
    .line 122
    move-object v0, v15

    .line 123
    move/from16 v15, v16

    .line 124
    .line 125
    invoke-direct/range {v10 .. v15}, LLb/C;-><init>(Lgb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    aput-object v0, v7, v6

    .line 129
    .line 130
    iput-object v8, v0, LLb/C;->h:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v9, v0, LLb/C;->i:Ldb/d;

    .line 133
    .line 134
    add-int/lit8 v6, v6, 0x1

    .line 135
    .line 136
    move-object/from16 v0, p1

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :catchall_0
    move-exception v0

    .line 140
    move-object v2, v0

    .line 141
    goto :goto_1

    .line 142
    :cond_0
    if-lez v2, :cond_1

    .line 143
    .line 144
    and-int/lit8 v0, p5, 0x1

    .line 145
    .line 146
    if-eqz v0, :cond_1

    .line 147
    .line 148
    invoke-virtual {v1, v9, v8, v7}, LLb/D;->d(Ldb/d;Ljava/lang/String;[Ldb/y;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 149
    .line 150
    .line 151
    :cond_1
    :try_start_3
    invoke-virtual {v5}, Lhb/q;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 152
    .line 153
    .line 154
    :try_start_4
    invoke-virtual {v4}, Lgb/f;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 155
    .line 156
    .line 157
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 158
    return-object v7

    .line 159
    :catchall_1
    move-exception v0

    .line 160
    goto :goto_6

    .line 161
    :catch_0
    move-exception v0

    .line 162
    goto :goto_5

    .line 163
    :catchall_2
    move-exception v0

    .line 164
    move-object v2, v0

    .line 165
    goto :goto_3

    .line 166
    :cond_2
    move-object/from16 p1, v0

    .line 167
    .line 168
    :try_start_6
    new-instance v0, LLb/O;

    .line 169
    .line 170
    move-object/from16 v2, p1

    .line 171
    .line 172
    iget v2, v2, Lhb/v$e;->g:I

    .line 173
    .line 174
    invoke-direct {v0, v2, v6}, LLb/O;-><init>(IZ)V

    .line 175
    .line 176
    .line 177
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 178
    :goto_1
    :try_start_7
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 179
    :catchall_3
    move-exception v0

    .line 180
    move-object v6, v0

    .line 181
    :try_start_8
    invoke-virtual {v5}, Lhb/q;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :catchall_4
    move-exception v0

    .line 186
    move-object v5, v0

    .line 187
    :try_start_9
    invoke-virtual {v2, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 188
    .line 189
    .line 190
    :goto_2
    throw v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 191
    :goto_3
    :try_start_a
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 192
    :catchall_5
    move-exception v0

    .line 193
    move-object v5, v0

    .line 194
    if-eqz v4, :cond_3

    .line 195
    .line 196
    :try_start_b
    invoke-virtual {v4}, Lgb/f;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    :catchall_6
    move-exception v0

    .line 201
    move-object v4, v0

    .line 202
    :try_start_c
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 203
    .line 204
    .line 205
    :cond_3
    :goto_4
    throw v5
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 206
    :goto_5
    :try_start_d
    new-instance v2, Ldb/e;

    .line 207
    .line 208
    const-string v4, "Failed to get group member SIDs"

    .line 209
    .line 210
    invoke-direct {v2, v4, v0}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 211
    .line 212
    .line 213
    throw v2

    .line 214
    :goto_6
    monitor-exit v3
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 215
    throw v0
.end method

.method public g(Ldb/d;Ljava/lang/String;)LLb/C;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Lhb/t$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lhb/t$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LLb/D;->a:Ljava/util/Map;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "ncacn_np:"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, "[\\PIPE\\lsarpc]"

    .line 23
    .line 24
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p2, p1}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 32
    .line 33
    .line 34
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    :try_start_1
    new-instance p2, Lhb/a;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-direct {p2, p1, v2, v3}, Lhb/a;-><init>(Lgb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    :try_start_2
    new-instance v2, Lhb/i;

    .line 43
    .line 44
    const/4 v3, 0x5

    .line 45
    invoke-direct {v2, p2, v3, v0}, Lhb/i;-><init>(Lhb/a;SLib/e;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v2}, Lgb/f;->a0(Lgb/g;)V

    .line 49
    .line 50
    .line 51
    iget v3, v2, Lhb/t$i;->g:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    :try_start_3
    invoke-virtual {p2}, Lhb/a;->close()V

    .line 57
    .line 58
    .line 59
    new-instance p2, LLb/C;

    .line 60
    .line 61
    iget-object v6, v0, Lhb/t$c;->b:Lgb/l$b;

    .line 62
    .line 63
    new-instance v2, Lgb/k;

    .line 64
    .line 65
    iget-object v0, v0, Lhb/t$c;->a:Lgb/l$c;

    .line 66
    .line 67
    invoke-direct {v2, v0, v4}, Lgb/k;-><init>(Lgb/l$c;Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Lgb/k;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const/4 v7, 0x3

    .line 77
    move-object v5, p2

    .line 78
    invoke-direct/range {v5 .. v10}, LLb/C;-><init>(Lgb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    .line 80
    .line 81
    :try_start_4
    invoke-virtual {p1}, Lgb/f;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 82
    .line 83
    .line 84
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 85
    return-object p2

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    goto :goto_4

    .line 88
    :catch_0
    move-exception p1

    .line 89
    goto :goto_3

    .line 90
    :catchall_1
    move-exception p2

    .line 91
    goto :goto_1

    .line 92
    :cond_0
    :try_start_6
    new-instance v0, LLb/O;

    .line 93
    .line 94
    iget v2, v2, Lhb/t$i;->g:I

    .line 95
    .line 96
    invoke-direct {v0, v2, v4}, LLb/O;-><init>(IZ)V

    .line 97
    .line 98
    .line 99
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 100
    :catchall_2
    move-exception v0

    .line 101
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 102
    :catchall_3
    move-exception v2

    .line 103
    :try_start_8
    invoke-virtual {p2}, Lhb/a;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catchall_4
    move-exception p2

    .line 108
    :try_start_9
    invoke-virtual {v0, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :goto_0
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 112
    :goto_1
    :try_start_a
    throw p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 113
    :catchall_5
    move-exception v0

    .line 114
    if-eqz p1, :cond_1

    .line 115
    .line 116
    :try_start_b
    invoke-virtual {p1}, Lgb/f;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :catchall_6
    move-exception p1

    .line 121
    :try_start_c
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    :cond_1
    :goto_2
    throw v0
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 125
    :goto_3
    :try_start_d
    new-instance p2, Ldb/e;

    .line 126
    .line 127
    const-string v0, "Failed to get SID from server"

    .line 128
    .line 129
    invoke-direct {p2, v0, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    throw p2

    .line 133
    :goto_4
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 134
    throw p1
.end method

.method public h(Lgb/f;Lhb/a;[Ldb/y;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lhb/f;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Lhb/f;-><init>(Lhb/a;[Ldb/y;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lgb/f;->a0(Lgb/g;)V

    .line 7
    .line 8
    .line 9
    iget p1, v0, Lhb/t$d;->g:I

    .line 10
    .line 11
    const p2, -0x3fffff8d    # -2.0000274f

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eq p1, p2, :cond_1

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/16 p2, 0x107

    .line 20
    .line 21
    if-ne p1, p2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, LLb/O;

    .line 25
    .line 26
    iget p2, v0, Lhb/t$d;->g:I

    .line 27
    .line 28
    invoke-direct {p1, p2, v1}, LLb/O;-><init>(IZ)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 33
    :goto_1
    array-length p2, p3

    .line 34
    if-ge p1, p2, :cond_3

    .line 35
    .line 36
    aget-object p2, p3, p1

    .line 37
    .line 38
    const-class v2, LLb/C;

    .line 39
    .line 40
    invoke-interface {p2, v2}, Ldb/y;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, LLb/C;

    .line 45
    .line 46
    iget-object v2, v0, Lhb/t$d;->k:Lhb/t$m;

    .line 47
    .line 48
    iget-object v2, v2, Lhb/t$m;->b:[Lhb/t$o;

    .line 49
    .line 50
    aget-object v2, v2, p1

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    iput-object v3, p2, LLb/C;->f:Ljava/lang/String;

    .line 54
    .line 55
    iget-short v4, v2, Lhb/t$o;->a:S

    .line 56
    .line 57
    const/4 v5, 0x1

    .line 58
    if-eq v4, v5, :cond_2

    .line 59
    .line 60
    const/4 v5, 0x2

    .line 61
    if-eq v4, v5, :cond_2

    .line 62
    .line 63
    const/4 v5, 0x3

    .line 64
    if-eq v4, v5, :cond_2

    .line 65
    .line 66
    const/4 v5, 0x4

    .line 67
    if-eq v4, v5, :cond_2

    .line 68
    .line 69
    const/4 v5, 0x5

    .line 70
    if-eq v4, v5, :cond_2

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    iget-object v4, v0, Lhb/t$d;->j:Lhb/t$j;

    .line 74
    .line 75
    iget-object v4, v4, Lhb/t$j;->b:[Lhb/t$q;

    .line 76
    .line 77
    iget v5, v2, Lhb/t$o;->c:I

    .line 78
    .line 79
    aget-object v4, v4, v5

    .line 80
    .line 81
    iget-object v4, v4, Lhb/t$q;->a:Lgb/l$c;

    .line 82
    .line 83
    new-instance v5, Lgb/k;

    .line 84
    .line 85
    invoke-direct {v5, v4, v1}, Lgb/k;-><init>(Lgb/l$c;Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5}, Lgb/k;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    iput-object v4, p2, LLb/C;->f:Ljava/lang/String;

    .line 93
    .line 94
    :goto_2
    new-instance v4, Lgb/k;

    .line 95
    .line 96
    iget-object v5, v2, Lhb/t$o;->b:Lgb/l$c;

    .line 97
    .line 98
    invoke-direct {v4, v5, v1}, Lgb/k;-><init>(Lgb/l$c;Z)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Lgb/k;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    iput-object v4, p2, LLb/C;->g:Ljava/lang/String;

    .line 106
    .line 107
    iget-short v2, v2, Lhb/t$o;->a:S

    .line 108
    .line 109
    iput v2, p2, LLb/C;->e:I

    .line 110
    .line 111
    iput-object v3, p2, LLb/C;->h:Ljava/lang/String;

    .line 112
    .line 113
    iput-object v3, p2, LLb/C;->i:Ldb/d;

    .line 114
    .line 115
    add-int/lit8 p1, p1, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    return-void
.end method

.method public i(Ljava/lang/String;Ldb/d;[Ldb/y;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/D;->a:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v2, "ncacn_np:"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, "[\\PIPE\\lsarpc]"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1, p2}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 27
    .line 28
    .line 29
    move-result-object p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 30
    const/16 v1, 0x2e

    .line 31
    .line 32
    :try_start_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-lez v1, :cond_0

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_3

    .line 56
    :cond_0
    :goto_0
    new-instance v1, Lhb/a;

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v3, "\\\\"

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const/16 v2, 0x800

    .line 76
    .line 77
    invoke-direct {v1, p2, p1, v2}, Lhb/a;-><init>(Lgb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    .line 80
    :try_start_2
    invoke-virtual {p0, p2, v1, p3}, LLb/D;->h(Lgb/f;Lhb/a;[Ldb/y;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 81
    .line 82
    .line 83
    :try_start_3
    invoke-virtual {v1}, Lhb/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 84
    .line 85
    .line 86
    if-eqz p2, :cond_1

    .line 87
    .line 88
    :try_start_4
    invoke-virtual {p2}, Lgb/f;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catchall_1
    move-exception p1

    .line 93
    goto :goto_6

    .line 94
    :catch_0
    move-exception p1

    .line 95
    goto :goto_5

    .line 96
    :cond_1
    :goto_1
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 97
    return-void

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    :catchall_3
    move-exception p3

    .line 101
    :try_start_7
    invoke-virtual {v1}, Lhb/a;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catchall_4
    move-exception v1

    .line 106
    :try_start_8
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_2
    throw p3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 110
    :goto_3
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 111
    :catchall_5
    move-exception p3

    .line 112
    if-eqz p2, :cond_2

    .line 113
    .line 114
    :try_start_a
    invoke-virtual {p2}, Lgb/f;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :catchall_6
    move-exception p2

    .line 119
    :try_start_b
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    :goto_4
    throw p3
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 123
    :goto_5
    :try_start_c
    new-instance p2, Ldb/e;

    .line 124
    .line 125
    const-string p3, "Failed to resolve SIDs"

    .line 126
    .line 127
    invoke-direct {p2, p3, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    throw p2

    .line 131
    :goto_6
    monitor-exit v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 132
    throw p1
.end method
