.class public final Landroidx/glance/appwidget/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/content/Context;Loi/l;)Z
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Loi/l<",
            "-",
            "Lc3/b$a;",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, LZ2/W;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "vivo"

    .line 14
    .line 15
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v3, 0x23

    .line 24
    .line 25
    if-ge v1, v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return v2

    .line 29
    :cond_1
    :goto_0
    invoke-static {}, Lc3/b;->I()Lc3/b$a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    move-object/from16 v3, p1

    .line 34
    .line 35
    invoke-interface {v3, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lc3/b;

    .line 43
    .line 44
    const-string v3, "context"

    .line 45
    .line 46
    move-object/from16 v4, p0

    .line 47
    .line 48
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v4}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const-string v4, "getInstance(...)"

    .line 56
    .line 57
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v4, LM5/u$a;

    .line 61
    .line 62
    const-class v5, Landroidx/glance/appwidget/AsyncRequestWorker;

    .line 63
    .line 64
    invoke-direct {v4, v5}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 68
    .line 69
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    :try_start_0
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/x;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    new-array v9, v8, [B

    .line 78
    .line 79
    sget-object v10, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 80
    .line 81
    new-instance v10, Landroidx/glance/appwidget/protobuf/l$b;

    .line 82
    .line 83
    invoke-direct {v10, v9, v8}, Landroidx/glance/appwidget/protobuf/l$b;-><init>([BI)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v10}, Landroidx/glance/appwidget/protobuf/x;->b(Landroidx/glance/appwidget/protobuf/l;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10}, Landroidx/glance/appwidget/protobuf/l$b;->D()I

    .line 90
    .line 91
    .line 92
    move-result v10
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    if-nez v10, :cond_4

    .line 94
    .line 95
    sget v1, LM5/f;->a:I

    .line 96
    .line 97
    new-array v1, v8, [Ljava/lang/Byte;

    .line 98
    .line 99
    :goto_1
    if-ge v2, v8, :cond_2

    .line 100
    .line 101
    aget-byte v10, v9, v2

    .line 102
    .line 103
    invoke-static {v10}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    aput-object v10, v1, v2

    .line 108
    .line 109
    add-int/2addr v2, v0

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const-string v2, "request"

    .line 112
    .line 113
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    new-instance v1, Landroidx/work/b;

    .line 117
    .line 118
    invoke-direct {v1, v6}, Landroidx/work/b;-><init>(Ljava/util/LinkedHashMap;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v1}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 122
    .line 123
    .line 124
    iget-object v2, v4, LM5/E$a;->b:LU5/z;

    .line 125
    .line 126
    iput-object v1, v2, LU5/z;->e:Landroidx/work/b;

    .line 127
    .line 128
    invoke-virtual {v4}, LM5/E$a;->a()LM5/E;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-nez v2, :cond_3

    .line 141
    .line 142
    new-instance v2, LN5/C;

    .line 143
    .line 144
    sget-object v4, LM5/j;->KEEP:LM5/j;

    .line 145
    .line 146
    invoke-direct {v2, v3, v7, v4, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, LN5/C;->h1()LM5/v;

    .line 150
    .line 151
    .line 152
    new-instance v1, LM5/u$a;

    .line 153
    .line 154
    invoke-direct {v1, v5}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 155
    .line 156
    .line 157
    const-wide/16 v5, 0xe42

    .line 158
    .line 159
    sget-object v2, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 160
    .line 161
    invoke-virtual {v1, v5, v6, v2}, LM5/E$a;->d(JLjava/util/concurrent/TimeUnit;)LM5/E$a;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, LM5/u$a;

    .line 166
    .line 167
    new-instance v9, Landroidx/work/impl/utils/h;

    .line 168
    .line 169
    invoke-direct {v9, v7}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 170
    .line 171
    .line 172
    sget-object v10, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 173
    .line 174
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-static {v2}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 180
    .line 181
    .line 182
    move-result-object v19

    .line 183
    new-instance v8, LM5/e;

    .line 184
    .line 185
    const/4 v12, 0x0

    .line 186
    const-wide/16 v15, -0x1

    .line 187
    .line 188
    const/4 v11, 0x1

    .line 189
    const/4 v13, 0x0

    .line 190
    const/4 v14, 0x0

    .line 191
    move-wide/from16 v17, v15

    .line 192
    .line 193
    invoke-direct/range {v8 .. v19}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 194
    .line 195
    .line 196
    iget-object v2, v1, LM5/E$a;->b:LU5/z;

    .line 197
    .line 198
    iput-object v8, v2, LU5/z;->j:LM5/e;

    .line 199
    .line 200
    invoke-virtual {v1}, LM5/E$a;->a()LM5/E;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    check-cast v1, LM5/u;

    .line 205
    .line 206
    const-string v2, "updateRequestWorkerKeepEnabled"

    .line 207
    .line 208
    invoke-virtual {v3, v2, v4, v1}, LM5/D;->a(Ljava/lang/String;LM5/j;LM5/u;)LM5/v;

    .line 209
    .line 210
    .line 211
    return v0

    .line 212
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 213
    .line 214
    const-string v1, "enqueue needs at least one WorkRequest."

    .line 215
    .line 216
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v0

    .line 220
    :cond_4
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 221
    .line 222
    const-string v2, "Did not write as much data as expected."

    .line 223
    .line 224
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 228
    :catch_0
    move-exception v0

    .line 229
    new-instance v2, Ljava/lang/RuntimeException;

    .line 230
    .line 231
    const-string v3, "byte array"

    .line 232
    .line 233
    invoke-virtual {v1, v3}, Landroidx/glance/appwidget/protobuf/a;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-direct {v2, v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 238
    .line 239
    .line 240
    throw v2
.end method
