.class public final LX5/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX5/g;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Li6/c;

.field public final c:Lai/t;

.field public final d:Ln6/j;

.field public final e:LD1/v;

.field public final f:LUj/d;

.field public final g:Li6/n;

.field public final h:LX5/b;

.field public final i:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Li6/c;Lai/t;Lai/t;Lai/t;LX5/b;Ln6/j;LD1/v;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX5/n;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LX5/n;->b:Li6/c;

    .line 7
    .line 8
    iput-object p3, p0, LX5/n;->c:Lai/t;

    .line 9
    .line 10
    iput-object p7, p0, LX5/n;->d:Ln6/j;

    .line 11
    .line 12
    iput-object p8, p0, LX5/n;->e:LD1/v;

    .line 13
    .line 14
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object p2, LUj/q;->a:LOj/e;

    .line 21
    .line 22
    invoke-virtual {p2}, LOj/e;->z0()LOj/e;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, LX5/m;

    .line 31
    .line 32
    invoke-direct {p2, p0}, LX5/m;-><init>(LX5/n;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, p2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LX5/n;->f:LUj/d;

    .line 44
    .line 45
    new-instance p1, Ln6/l;

    .line 46
    .line 47
    invoke-direct {p1, p0}, Ln6/l;-><init>(LX5/n;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, Li6/n;

    .line 51
    .line 52
    invoke-direct {p2, p0, p1}, Li6/n;-><init>(LX5/n;Ln6/l;)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, LX5/n;->g:Li6/n;

    .line 56
    .line 57
    new-instance p3, LX5/b$a;

    .line 58
    .line 59
    invoke-direct {p3, p6}, LX5/b$a;-><init>(LX5/b;)V

    .line 60
    .line 61
    .line 62
    new-instance p6, Lf6/c;

    .line 63
    .line 64
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    const-class v0, Ljk/u;

    .line 68
    .line 69
    invoke-virtual {p3, p6, v0}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 70
    .line 71
    .line 72
    new-instance p6, Lf6/g;

    .line 73
    .line 74
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    const-class v0, Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p3, p6, v0}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    new-instance p6, Lf6/b;

    .line 83
    .line 84
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    const-class v0, Landroid/net/Uri;

    .line 88
    .line 89
    invoke-virtual {p3, p6, v0}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 90
    .line 91
    .line 92
    new-instance p6, Lf6/f;

    .line 93
    .line 94
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, p6, v0}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 98
    .line 99
    .line 100
    new-instance p6, Lf6/e;

    .line 101
    .line 102
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 103
    .line 104
    .line 105
    const-class v1, Ljava/lang/Integer;

    .line 106
    .line 107
    invoke-virtual {p3, p6, v1}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 108
    .line 109
    .line 110
    new-instance p6, Lf6/a;

    .line 111
    .line 112
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    const-class v1, [B

    .line 116
    .line 117
    invoke-virtual {p3, p6, v1}, LX5/b$a;->b(Lf6/d;Ljava/lang/Class;)V

    .line 118
    .line 119
    .line 120
    new-instance p6, Le6/c;

    .line 121
    .line 122
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    iget-object v1, p3, LX5/b$a;->c:Ljava/util/ArrayList;

    .line 126
    .line 127
    new-instance v2, Lkotlin/Pair;

    .line 128
    .line 129
    invoke-direct {v2, p6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    new-instance p6, Le6/a;

    .line 136
    .line 137
    iget-boolean v2, p7, Ln6/j;->a:Z

    .line 138
    .line 139
    invoke-direct {p6, v2}, Le6/a;-><init>(Z)V

    .line 140
    .line 141
    .line 142
    new-instance v2, Lkotlin/Pair;

    .line 143
    .line 144
    const-class v3, Ljava/io/File;

    .line 145
    .line 146
    invoke-direct {v2, p6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    new-instance p6, Lc6/j$a;

    .line 153
    .line 154
    iget-boolean v1, p7, Ln6/j;->c:Z

    .line 155
    .line 156
    invoke-direct {p6, p5, p4, v1}, Lc6/j$a;-><init>(Lai/t;Lai/t;Z)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p3, p6, v0}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 160
    .line 161
    .line 162
    new-instance p4, Lc6/i$a;

    .line 163
    .line 164
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p3, p4, v3}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 168
    .line 169
    .line 170
    new-instance p4, Lc6/a$a;

    .line 171
    .line 172
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p3, p4, v0}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 176
    .line 177
    .line 178
    new-instance p4, Lc6/d$a;

    .line 179
    .line 180
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p3, p4, v0}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 184
    .line 185
    .line 186
    new-instance p4, Lc6/l$a;

    .line 187
    .line 188
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p3, p4, v0}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 192
    .line 193
    .line 194
    new-instance p4, Lc6/e$a;

    .line 195
    .line 196
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 197
    .line 198
    .line 199
    const-class p5, Landroid/graphics/drawable/Drawable;

    .line 200
    .line 201
    invoke-virtual {p3, p4, p5}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 202
    .line 203
    .line 204
    new-instance p4, Lc6/b$a;

    .line 205
    .line 206
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 207
    .line 208
    .line 209
    const-class p5, Landroid/graphics/Bitmap;

    .line 210
    .line 211
    invoke-virtual {p3, p4, p5}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 212
    .line 213
    .line 214
    new-instance p4, Lc6/c$a;

    .line 215
    .line 216
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 217
    .line 218
    .line 219
    const-class p5, Ljava/nio/ByteBuffer;

    .line 220
    .line 221
    invoke-virtual {p3, p4, p5}, LX5/b$a;->a(Lc6/h$a;Ljava/lang/Class;)V

    .line 222
    .line 223
    .line 224
    new-instance p4, LZ5/b$b;

    .line 225
    .line 226
    iget p5, p7, Ln6/j;->d:I

    .line 227
    .line 228
    iget-object p6, p7, Ln6/j;->e:LZ5/l;

    .line 229
    .line 230
    invoke-direct {p4, p5, p6}, LZ5/b$b;-><init>(ILZ5/l;)V

    .line 231
    .line 232
    .line 233
    iget-object p5, p3, LX5/b$a;->e:Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    invoke-virtual {p3}, LX5/b$a;->c()LX5/b;

    .line 239
    .line 240
    .line 241
    move-result-object p3

    .line 242
    iput-object p3, p0, LX5/n;->h:LX5/b;

    .line 243
    .line 244
    iget-object p3, p3, LX5/b;->a:Ljava/util/List;

    .line 245
    .line 246
    check-cast p3, Ljava/util/Collection;

    .line 247
    .line 248
    new-instance p4, Ld6/a;

    .line 249
    .line 250
    invoke-direct {p4, p0, p1, p2, p8}, Ld6/a;-><init>(LX5/n;Ln6/l;Li6/n;LD1/v;)V

    .line 251
    .line 252
    .line 253
    invoke-static {p4, p3}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    iput-object p1, p0, LX5/n;->i:Ljava/util/ArrayList;

    .line 258
    .line 259
    new-instance p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 260
    .line 261
    const/4 p1, 0x0

    .line 262
    invoke-direct {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public static final c(LX5/n;Li6/g;ILgi/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    instance-of v2, v0, LX5/k;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, LX5/k;

    .line 16
    .line 17
    iget v3, v2, LX5/k;->h:I

    .line 18
    .line 19
    const/high16 v5, -0x80000000

    .line 20
    .line 21
    and-int v6, v3, v5

    .line 22
    .line 23
    if-eqz v6, :cond_0

    .line 24
    .line 25
    sub-int/2addr v3, v5

    .line 26
    iput v3, v2, LX5/k;->h:I

    .line 27
    .line 28
    :goto_0
    move-object v0, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance v2, LX5/k;

    .line 31
    .line 32
    invoke-direct {v2, v1, v0}, LX5/k;-><init>(LX5/n;Lgi/c;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :goto_1
    iget-object v2, v0, LX5/k;->f:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    iget v3, v0, LX5/k;->h:I

    .line 41
    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x2

    .line 44
    const/4 v11, 0x1

    .line 45
    const/4 v12, 0x0

    .line 46
    if-eqz v3, :cond_4

    .line 47
    .line 48
    if-eq v3, v11, :cond_3

    .line 49
    .line 50
    if-eq v3, v10, :cond_2

    .line 51
    .line 52
    if-ne v3, v9, :cond_1

    .line 53
    .line 54
    iget-object v1, v0, LX5/k;->d:LX5/c;

    .line 55
    .line 56
    iget-object v3, v0, LX5/k;->c:Li6/g;

    .line 57
    .line 58
    iget-object v4, v0, LX5/k;->b:Li6/m;

    .line 59
    .line 60
    iget-object v5, v0, LX5/k;->a:LX5/n;

    .line 61
    .line 62
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    move-object v15, v5

    .line 66
    goto/16 :goto_7

    .line 67
    .line 68
    :catchall_0
    move-exception v0

    .line 69
    move-object v2, v1

    .line 70
    move-object v1, v5

    .line 71
    goto/16 :goto_b

    .line 72
    .line 73
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_2
    iget-object v1, v0, LX5/k;->e:Landroid/graphics/Bitmap;

    .line 82
    .line 83
    iget-object v3, v0, LX5/k;->d:LX5/c;

    .line 84
    .line 85
    iget-object v4, v0, LX5/k;->c:Li6/g;

    .line 86
    .line 87
    iget-object v5, v0, LX5/k;->b:Li6/m;

    .line 88
    .line 89
    iget-object v6, v0, LX5/k;->a:LX5/n;

    .line 90
    .line 91
    :try_start_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    .line 94
    move-object/from16 v18, v1

    .line 95
    .line 96
    move-object/from16 v17, v3

    .line 97
    .line 98
    move-object v14, v4

    .line 99
    move-object v4, v5

    .line 100
    move-object v15, v6

    .line 101
    goto/16 :goto_5

    .line 102
    .line 103
    :catchall_1
    move-exception v0

    .line 104
    move-object v2, v3

    .line 105
    move-object v3, v4

    .line 106
    move-object v4, v5

    .line 107
    move-object v1, v6

    .line 108
    goto/16 :goto_b

    .line 109
    .line 110
    :cond_3
    iget-object v1, v0, LX5/k;->d:LX5/c;

    .line 111
    .line 112
    iget-object v3, v0, LX5/k;->c:Li6/g;

    .line 113
    .line 114
    iget-object v4, v0, LX5/k;->b:Li6/m;

    .line 115
    .line 116
    iget-object v5, v0, LX5/k;->a:LX5/n;

    .line 117
    .line 118
    :try_start_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    .line 120
    .line 121
    move-object v2, v1

    .line 122
    move-object v1, v5

    .line 123
    goto :goto_4

    .line 124
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v2}, LNj/u0;->k(Lei/e;)LNj/r0;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    iget-object v2, v1, LX5/n;->g:Li6/n;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    iget-object v6, v4, Li6/g;->v:Landroidx/lifecycle/u;

    .line 141
    .line 142
    iget-object v3, v4, Li6/g;->c:Lk6/a;

    .line 143
    .line 144
    instance-of v5, v3, Lk6/b;

    .line 145
    .line 146
    if-eqz v5, :cond_5

    .line 147
    .line 148
    new-instance v5, Li6/r;

    .line 149
    .line 150
    iget-object v2, v2, Li6/n;->a:LX5/n;

    .line 151
    .line 152
    check-cast v3, Lk6/b;

    .line 153
    .line 154
    move-object/from16 v20, v3

    .line 155
    .line 156
    move-object v3, v2

    .line 157
    move-object v2, v5

    .line 158
    move-object/from16 v5, v20

    .line 159
    .line 160
    invoke-direct/range {v2 .. v7}, Li6/r;-><init>(LX5/n;Li6/g;Lk6/b;Landroidx/lifecycle/u;LNj/r0;)V

    .line 161
    .line 162
    .line 163
    :goto_2
    move-object v4, v2

    .line 164
    goto :goto_3

    .line 165
    :cond_5
    new-instance v2, Li6/a;

    .line 166
    .line 167
    invoke-direct {v2, v6, v7}, Li6/a;-><init>(Landroidx/lifecycle/u;LNj/r0;)V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :goto_3
    invoke-interface {v4}, Li6/m;->m()V

    .line 172
    .line 173
    .line 174
    invoke-static/range {p1 .. p1}, Li6/g;->a(Li6/g;)Li6/g$a;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    iget-object v3, v1, LX5/n;->b:Li6/c;

    .line 179
    .line 180
    iput-object v3, v2, Li6/g$a;->b:Li6/c;

    .line 181
    .line 182
    iput-object v12, v2, Li6/g$a;->w:Lj6/f;

    .line 183
    .line 184
    invoke-virtual {v2}, Li6/g$a;->a()Li6/g;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    sget-object v2, LX5/c;->a:LX5/c$a;

    .line 189
    .line 190
    :try_start_3
    iget-object v5, v3, Li6/g;->b:Ljava/lang/Object;

    .line 191
    .line 192
    sget-object v6, Li6/i;->a:Li6/i;

    .line 193
    .line 194
    if-eq v5, v6, :cond_d

    .line 195
    .line 196
    invoke-interface {v4}, Li6/m;->start()V

    .line 197
    .line 198
    .line 199
    if-nez p2, :cond_6

    .line 200
    .line 201
    iget-object v5, v3, Li6/g;->v:Landroidx/lifecycle/u;

    .line 202
    .line 203
    iput-object v1, v0, LX5/k;->a:LX5/n;

    .line 204
    .line 205
    iput-object v4, v0, LX5/k;->b:Li6/m;

    .line 206
    .line 207
    iput-object v3, v0, LX5/k;->c:Li6/g;

    .line 208
    .line 209
    iput-object v2, v0, LX5/k;->d:LX5/c;

    .line 210
    .line 211
    iput v11, v0, LX5/k;->h:I

    .line 212
    .line 213
    invoke-static {v5, v0}, Ln6/e;->a(Landroidx/lifecycle/u;Lgi/c;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    if-ne v5, v8, :cond_6

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :catchall_2
    move-exception v0

    .line 221
    goto/16 :goto_b

    .line 222
    .line 223
    :cond_6
    :goto_4
    invoke-virtual {v1}, LX5/n;->d()Lg6/b;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-eqz v5, :cond_7

    .line 228
    .line 229
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    :cond_7
    iget-object v5, v3, Li6/g;->E:Li6/c;

    .line 233
    .line 234
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    iget-object v5, v3, Li6/g;->A:Landroid/graphics/drawable/ColorDrawable;

    .line 238
    .line 239
    iget-object v6, v3, Li6/g;->z:Ljava/lang/Integer;

    .line 240
    .line 241
    invoke-static {v3, v5, v6}, Ln6/f;->b(Li6/g;Landroid/graphics/drawable/ColorDrawable;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    iget-object v6, v3, Li6/g;->c:Lk6/a;

    .line 246
    .line 247
    if-eqz v6, :cond_8

    .line 248
    .line 249
    invoke-interface {v6, v5}, Lk6/a;->b(Landroid/graphics/drawable/Drawable;)V

    .line 250
    .line 251
    .line 252
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    iget-object v5, v3, Li6/g;->w:Lj6/h;

    .line 256
    .line 257
    iput-object v1, v0, LX5/k;->a:LX5/n;

    .line 258
    .line 259
    iput-object v4, v0, LX5/k;->b:Li6/m;

    .line 260
    .line 261
    iput-object v3, v0, LX5/k;->c:Li6/g;

    .line 262
    .line 263
    iput-object v2, v0, LX5/k;->d:LX5/c;

    .line 264
    .line 265
    iput-object v12, v0, LX5/k;->e:Landroid/graphics/Bitmap;

    .line 266
    .line 267
    iput v10, v0, LX5/k;->h:I

    .line 268
    .line 269
    invoke-interface {v5, v0}, Lj6/h;->a(LX5/k;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 273
    if-ne v5, v8, :cond_9

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_9
    move-object v15, v1

    .line 277
    move-object/from16 v17, v2

    .line 278
    .line 279
    move-object v14, v3

    .line 280
    move-object v2, v5

    .line 281
    move-object/from16 v18, v12

    .line 282
    .line 283
    :goto_5
    :try_start_4
    move-object/from16 v16, v2

    .line 284
    .line 285
    check-cast v16, Lj6/g;

    .line 286
    .line 287
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    iget-object v1, v14, Li6/g;->r:LNj/C;

    .line 291
    .line 292
    new-instance v13, LX5/l;

    .line 293
    .line 294
    const/16 v19, 0x0

    .line 295
    .line 296
    invoke-direct/range {v13 .. v19}, LX5/l;-><init>(Li6/g;LX5/n;Lj6/g;LX5/c;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 297
    .line 298
    .line 299
    move-object/from16 v2, v17

    .line 300
    .line 301
    :try_start_5
    iput-object v15, v0, LX5/k;->a:LX5/n;

    .line 302
    .line 303
    iput-object v4, v0, LX5/k;->b:Li6/m;

    .line 304
    .line 305
    iput-object v14, v0, LX5/k;->c:Li6/g;

    .line 306
    .line 307
    iput-object v2, v0, LX5/k;->d:LX5/c;

    .line 308
    .line 309
    iput-object v12, v0, LX5/k;->e:Landroid/graphics/Bitmap;

    .line 310
    .line 311
    iput v9, v0, LX5/k;->h:I

    .line 312
    .line 313
    invoke-static {v1, v13, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 317
    if-ne v0, v8, :cond_a

    .line 318
    .line 319
    :goto_6
    return-object v8

    .line 320
    :cond_a
    move-object v1, v2

    .line 321
    move-object v3, v14

    .line 322
    move-object v2, v0

    .line 323
    :goto_7
    :try_start_6
    check-cast v2, Li6/h;

    .line 324
    .line 325
    instance-of v0, v2, Li6/o;

    .line 326
    .line 327
    if-eqz v0, :cond_b

    .line 328
    .line 329
    move-object v0, v2

    .line 330
    check-cast v0, Li6/o;

    .line 331
    .line 332
    iget-object v5, v3, Li6/g;->c:Lk6/a;

    .line 333
    .line 334
    invoke-virtual {v15, v0, v5, v1}, LX5/n;->f(Li6/o;Lk6/a;LX5/c;)V

    .line 335
    .line 336
    .line 337
    goto :goto_9

    .line 338
    :catchall_3
    move-exception v0

    .line 339
    move-object v2, v1

    .line 340
    :goto_8
    move-object v1, v15

    .line 341
    goto :goto_b

    .line 342
    :cond_b
    instance-of v0, v2, Li6/e;

    .line 343
    .line 344
    if-eqz v0, :cond_c

    .line 345
    .line 346
    move-object v0, v2

    .line 347
    check-cast v0, Li6/e;

    .line 348
    .line 349
    iget-object v5, v3, Li6/g;->c:Lk6/a;

    .line 350
    .line 351
    invoke-virtual {v15, v0, v5, v1}, LX5/n;->e(Li6/e;Lk6/a;LX5/c;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 352
    .line 353
    .line 354
    :cond_c
    :goto_9
    invoke-interface {v4}, Li6/m;->u()V

    .line 355
    .line 356
    .line 357
    return-object v2

    .line 358
    :catchall_4
    move-exception v0

    .line 359
    :goto_a
    move-object v3, v14

    .line 360
    goto :goto_8

    .line 361
    :catchall_5
    move-exception v0

    .line 362
    move-object/from16 v2, v17

    .line 363
    .line 364
    goto :goto_a

    .line 365
    :cond_d
    :try_start_7
    new-instance v0, Li6/j;

    .line 366
    .line 367
    const-string v5, "The request\'s data is null."

    .line 368
    .line 369
    invoke-direct {v0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 373
    :goto_b
    :try_start_8
    instance-of v5, v0, Ljava/util/concurrent/CancellationException;

    .line 374
    .line 375
    if-eqz v5, :cond_f

    .line 376
    .line 377
    iget-object v1, v1, LX5/n;->e:LD1/v;

    .line 378
    .line 379
    if-eqz v1, :cond_e

    .line 380
    .line 381
    new-instance v5, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    const-string v6, "\ud83c\udfd7  Cancelled - "

    .line 384
    .line 385
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    iget-object v6, v3, Li6/g;->b:Ljava/lang/Object;

    .line 389
    .line 390
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    const-string v6, "RealImageLoader"

    .line 398
    .line 399
    const/4 v7, 0x4

    .line 400
    invoke-virtual {v1, v6, v7, v5, v12}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 401
    .line 402
    .line 403
    :cond_e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    throw v0

    .line 410
    :catchall_6
    move-exception v0

    .line 411
    goto :goto_c

    .line 412
    :cond_f
    iget-object v5, v1, LX5/n;->g:Li6/n;

    .line 413
    .line 414
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 415
    .line 416
    .line 417
    invoke-static {v3, v0}, Li6/n;->a(Li6/g;Ljava/lang/Throwable;)Li6/e;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    iget-object v3, v3, Li6/g;->c:Lk6/a;

    .line 422
    .line 423
    invoke-virtual {v1, v0, v3, v2}, LX5/n;->e(Li6/e;Lk6/a;LX5/c;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 424
    .line 425
    .line 426
    invoke-interface {v4}, Li6/m;->u()V

    .line 427
    .line 428
    .line 429
    return-object v0

    .line 430
    :goto_c
    invoke-interface {v4}, Li6/m;->u()V

    .line 431
    .line 432
    .line 433
    throw v0
.end method


# virtual methods
.method public final a()Li6/c;
    .locals 0

    .line 1
    iget-object p0, p0, LX5/n;->b:Li6/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Li6/g;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LX5/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, LX5/j;-><init>(LX5/n;Li6/g;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p2}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final d()Lg6/b;
    .locals 0

    .line 1
    iget-object p0, p0, LX5/n;->c:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg6/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e(Li6/e;Lk6/a;LX5/c;)V
    .locals 5

    .line 1
    iget-object v0, p1, Li6/e;->b:Li6/g;

    .line 2
    .line 3
    iget-object p0, p0, LX5/n;->e:LD1/v;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "\ud83d\udea8 Failed - "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Li6/g;->b:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, " - "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v2, p1, Li6/e;->c:Ljava/lang/Throwable;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x0

    .line 34
    const-string v3, "RealImageLoader"

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    invoke-virtual {p0, v3, v4, v1, v2}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    instance-of p0, p2, Lm6/d;

    .line 41
    .line 42
    if-nez p0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p0, p1, Li6/e;->b:Li6/g;

    .line 46
    .line 47
    iget-object p0, p0, Li6/g;->h:Lm6/c$a;

    .line 48
    .line 49
    move-object v1, p2

    .line 50
    check-cast v1, Lm6/d;

    .line 51
    .line 52
    invoke-interface {p0, v1, p1}, Lm6/c$a;->a(Lm6/d;Li6/h;)Lm6/c;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    instance-of p1, p0, Lm6/b;

    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-interface {p0}, Lm6/c;->a()V

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final f(Li6/o;Lk6/a;LX5/c;)V
    .locals 6

    .line 1
    iget-object v0, p1, Li6/o;->b:Li6/g;

    .line 2
    .line 3
    iget-object p0, p0, LX5/n;->e:LD1/v;

    .line 4
    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    sget-object v2, Ln6/g$a;->a:[I

    .line 15
    .line 16
    iget-object v3, p1, Li6/o;->c:LZ5/f;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    aget v2, v2, v4

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    const/4 v5, 0x4

    .line 26
    if-eq v2, v4, :cond_2

    .line 27
    .line 28
    const/4 v4, 0x2

    .line 29
    if-eq v2, v4, :cond_2

    .line 30
    .line 31
    const/4 v4, 0x3

    .line 32
    if-eq v2, v4, :cond_1

    .line 33
    .line 34
    if-ne v2, v5, :cond_0

    .line 35
    .line 36
    const-string v2, "\u2601\ufe0f "

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance p0, Lai/n;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    const-string v2, "\ud83d\udcbe"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-string v2, "\ud83e\udde0"

    .line 49
    .line 50
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, " Successful ("

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, ") - "

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-object v2, v0, Li6/g;->b:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const/4 v2, 0x0

    .line 80
    const-string v3, "RealImageLoader"

    .line 81
    .line 82
    invoke-virtual {p0, v3, v5, v1, v2}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    instance-of p0, p2, Lm6/d;

    .line 86
    .line 87
    iget-object v1, p1, Li6/o;->a:Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    if-nez p0, :cond_4

    .line 90
    .line 91
    if-eqz p2, :cond_6

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    iget-object p0, p1, Li6/o;->b:Li6/g;

    .line 95
    .line 96
    iget-object p0, p0, Li6/g;->h:Lm6/c$a;

    .line 97
    .line 98
    move-object v2, p2

    .line 99
    check-cast v2, Lm6/d;

    .line 100
    .line 101
    invoke-interface {p0, v2, p1}, Lm6/c$a;->a(Lm6/d;Li6/h;)Lm6/c;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    instance-of p1, p0, Lm6/b;

    .line 106
    .line 107
    if-eqz p1, :cond_5

    .line 108
    .line 109
    :goto_1
    invoke-interface {p2, v1}, Lk6/a;->a(Landroid/graphics/drawable/Drawable;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_5
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-interface {p0}, Lm6/c;->a()V

    .line 117
    .line 118
    .line 119
    :cond_6
    :goto_2
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    return-void
.end method
