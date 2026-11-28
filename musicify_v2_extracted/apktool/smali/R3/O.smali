.class public final LR3/O;
.super LR3/a;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final h:LF3/n;

.field public final i:LF3/f$a;

.field public final j:Lz3/r;

.field public final k:J

.field public final l:LV3/i;

.field public final m:Z

.field public final n:LR3/M;

.field public final o:Lz3/w;

.field public p:LF3/C;


# direct methods
.method public constructor <init>(Lz3/w$j;LF3/f$a;LV3/i;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, LR3/a;-><init>()V

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    iput-object v2, v0, LR3/O;->i:LF3/f$a;

    .line 11
    .line 12
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    iput-wide v2, v0, LR3/O;->k:J

    .line 18
    .line 19
    move-object/from16 v4, p3

    .line 20
    .line 21
    iput-object v4, v0, LR3/O;->l:LV3/i;

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    iput-boolean v4, v0, LR3/O;->m:Z

    .line 25
    .line 26
    new-instance v5, Lz3/w$c$a;

    .line 27
    .line 28
    invoke-direct {v5}, Lz3/w$c$a;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v6, Lz3/w$e$a;

    .line 32
    .line 33
    invoke-direct {v6}, Lz3/w$e$a;-><init>()V

    .line 34
    .line 35
    .line 36
    sget-object v12, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 37
    .line 38
    sget-object v7, LUf/l0;->e:LUf/l0;

    .line 39
    .line 40
    new-instance v7, Lz3/w$f$a;

    .line 41
    .line 42
    invoke-direct {v7}, Lz3/w$f$a;-><init>()V

    .line 43
    .line 44
    .line 45
    sget-object v19, Lz3/w$h;->d:Lz3/w$h;

    .line 46
    .line 47
    sget-object v8, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 48
    .line 49
    iget-object v9, v1, Lz3/w$j;->a:Landroid/net/Uri;

    .line 50
    .line 51
    invoke-virtual {v9}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v17

    .line 55
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-static {v1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    invoke-static {v9}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    iget-object v9, v6, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 67
    .line 68
    if-eqz v9, :cond_1

    .line 69
    .line 70
    iget-object v9, v6, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 71
    .line 72
    if-eqz v9, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 v4, 0x0

    .line 76
    :cond_1
    :goto_0
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 77
    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    if-eqz v8, :cond_3

    .line 81
    .line 82
    move-object v9, v7

    .line 83
    new-instance v7, Lz3/w$g;

    .line 84
    .line 85
    iget-object v10, v6, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 86
    .line 87
    if-eqz v10, :cond_2

    .line 88
    .line 89
    new-instance v10, Lz3/w$e;

    .line 90
    .line 91
    invoke-direct {v10, v6}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 92
    .line 93
    .line 94
    :goto_1
    move-object v6, v9

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    move-object v10, v4

    .line 97
    goto :goto_1

    .line 98
    :goto_2
    const/4 v9, 0x0

    .line 99
    const/4 v11, 0x0

    .line 100
    const/4 v13, 0x0

    .line 101
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    invoke-direct/range {v7 .. v16}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 107
    .line 108
    .line 109
    move-object/from16 v16, v7

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_3
    move-object v6, v7

    .line 113
    move-object/from16 v16, v4

    .line 114
    .line 115
    :goto_3
    new-instance v13, Lz3/w;

    .line 116
    .line 117
    new-instance v15, Lz3/w$d;

    .line 118
    .line 119
    invoke-direct {v15, v5}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 120
    .line 121
    .line 122
    new-instance v5, Lz3/w$f;

    .line 123
    .line 124
    invoke-direct {v5, v6}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 125
    .line 126
    .line 127
    sget-object v18, Lz3/y;->L:Lz3/y;

    .line 128
    .line 129
    move-object/from16 v14, v17

    .line 130
    .line 131
    move-object/from16 v17, v5

    .line 132
    .line 133
    invoke-direct/range {v13 .. v19}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 134
    .line 135
    .line 136
    iput-object v13, v0, LR3/O;->o:Lz3/w;

    .line 137
    .line 138
    new-instance v5, Lz3/r$a;

    .line 139
    .line 140
    invoke-direct {v5}, Lz3/r$a;-><init>()V

    .line 141
    .line 142
    .line 143
    iget-object v6, v1, Lz3/w$j;->b:Ljava/lang/String;

    .line 144
    .line 145
    const-string v7, "text/x-unknown"

    .line 146
    .line 147
    invoke-static {v6, v7}, LTf/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    check-cast v6, Ljava/lang/String;

    .line 152
    .line 153
    invoke-static {v6}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    iput-object v6, v5, Lz3/r$a;->n:Ljava/lang/String;

    .line 158
    .line 159
    iget-object v6, v1, Lz3/w$j;->c:Ljava/lang/String;

    .line 160
    .line 161
    iput-object v6, v5, Lz3/r$a;->d:Ljava/lang/String;

    .line 162
    .line 163
    iget v6, v1, Lz3/w$j;->d:I

    .line 164
    .line 165
    iput v6, v5, Lz3/r$a;->e:I

    .line 166
    .line 167
    iget v6, v1, Lz3/w$j;->e:I

    .line 168
    .line 169
    iput v6, v5, Lz3/r$a;->f:I

    .line 170
    .line 171
    iget-object v6, v1, Lz3/w$j;->f:Ljava/lang/String;

    .line 172
    .line 173
    iput-object v6, v5, Lz3/r$a;->b:Ljava/lang/String;

    .line 174
    .line 175
    iget-object v6, v1, Lz3/w$j;->g:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v6, :cond_4

    .line 178
    .line 179
    move-object v4, v6

    .line 180
    :cond_4
    iput-object v4, v5, Lz3/r$a;->a:Ljava/lang/String;

    .line 181
    .line 182
    new-instance v4, Lz3/r;

    .line 183
    .line 184
    invoke-direct {v4, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 185
    .line 186
    .line 187
    iput-object v4, v0, LR3/O;->j:Lz3/r;

    .line 188
    .line 189
    sget-object v26, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 190
    .line 191
    const-string v4, "The uri must be set."

    .line 192
    .line 193
    iget-object v15, v1, Lz3/w$j;->a:Landroid/net/Uri;

    .line 194
    .line 195
    invoke-static {v15, v4}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    new-instance v14, LF3/n;

    .line 199
    .line 200
    const-wide/16 v22, -0x1

    .line 201
    .line 202
    const/16 v24, 0x0

    .line 203
    .line 204
    const-wide/16 v18, 0x0

    .line 205
    .line 206
    const/16 v16, 0x1

    .line 207
    .line 208
    const/16 v17, 0x0

    .line 209
    .line 210
    const-wide/16 v20, 0x0

    .line 211
    .line 212
    const/16 v25, 0x1

    .line 213
    .line 214
    invoke-direct/range {v14 .. v26}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 215
    .line 216
    .line 217
    iput-object v14, v0, LR3/O;->h:LF3/n;

    .line 218
    .line 219
    new-instance v1, LR3/M;

    .line 220
    .line 221
    const/4 v4, 0x1

    .line 222
    const/4 v5, 0x0

    .line 223
    move-object v6, v13

    .line 224
    invoke-direct/range {v1 .. v6}, LR3/M;-><init>(JZZLz3/w;)V

    .line 225
    .line 226
    .line 227
    iput-object v1, v0, LR3/O;->n:LR3/M;

    .line 228
    .line 229
    return-void
.end method


# virtual methods
.method public final b()Lz3/w;
    .locals 0

    .line 1
    iget-object p0, p0, LR3/O;->o:Lz3/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 11

    .line 1
    new-instance v0, LR3/N;

    .line 2
    .line 3
    iget-object v3, p0, LR3/O;->p:LF3/C;

    .line 4
    .line 5
    new-instance v8, LR3/z$a;

    .line 6
    .line 7
    iget-object p2, p0, LR3/a;->c:LR3/z$a;

    .line 8
    .line 9
    iget-object p2, p2, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-direct {v8, p2, p3, p1}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 13
    .line 14
    .line 15
    iget-object v7, p0, LR3/O;->l:LV3/i;

    .line 16
    .line 17
    iget-boolean v9, p0, LR3/O;->m:Z

    .line 18
    .line 19
    iget-object v1, p0, LR3/O;->h:LF3/n;

    .line 20
    .line 21
    iget-object v2, p0, LR3/O;->i:LF3/f$a;

    .line 22
    .line 23
    iget-object v4, p0, LR3/O;->j:Lz3/r;

    .line 24
    .line 25
    iget-wide v5, p0, LR3/O;->k:J

    .line 26
    .line 27
    const/4 v10, 0x0

    .line 28
    invoke-direct/range {v0 .. v10}, LR3/N;-><init>(LF3/n;LF3/f$a;LF3/C;Lz3/r;JLV3/i;LR3/z$a;ZLW3/a;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public final j(LR3/u;)V
    .locals 0

    .line 1
    check-cast p1, LR3/N;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    iget-object p1, p1, LR3/N;->j:LV3/j;

    .line 5
    .line 6
    invoke-virtual {p1, p0}, LV3/j;->c(LV3/j$e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final maybeThrowSourceInfoRefreshError()V
    .locals 0

    .line 1
    return-void
.end method

.method public final r(LF3/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR3/O;->p:LF3/C;

    .line 2
    .line 3
    iget-object p1, p0, LR3/O;->n:LR3/M;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR3/a;->s(Lz3/M;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final t()V
    .locals 0

    .line 1
    return-void
.end method
