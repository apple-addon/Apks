.class public final LM0/c;
.super LM0/b;
.source "MusicApp"


# instance fields
.field public final o:LM0/b;

.field public p:Z


# direct methods
.method public constructor <init>(JLM0/l;Loi/l;Loi/l;LM0/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LM0/l;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "LM0/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p5}, LM0/b;-><init>(JLM0/l;Loi/l;Loi/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p6, p0, LM0/c;->o:LM0/b;

    .line 5
    .line 6
    invoke-virtual {p6}, LM0/b;->k()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LM0/b;->c()V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, LM0/c;->p:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LM0/c;->p:Z

    .line 14
    .line 15
    iget-object p0, p0, LM0/c;->o:LM0/b;

    .line 16
    .line 17
    invoke-virtual {p0}, LM0/b;->l()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final w()LM0/i;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LM0/c;->o:LM0/b;

    .line 3
    .line 4
    iget-boolean v2, v1, LM0/b;->m:Z

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    iget-boolean v2, v1, LM0/g;->c:Z

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    :cond_0
    move-object v3, p0

    .line 13
    goto/16 :goto_7

    .line 14
    .line 15
    :cond_1
    iget-object v6, p0, LM0/b;->h:LF/L;

    .line 16
    .line 17
    iget-wide v9, p0, LM0/g;->b:J

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v6, :cond_2

    .line 21
    .line 22
    invoke-virtual {v1}, LM0/g;->g()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    iget-object v1, p0, LM0/c;->o:LM0/b;

    .line 27
    .line 28
    invoke-virtual {v1}, LM0/g;->d()LM0/l;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v3, v4, p0, v1}, LM0/n;->b(JLM0/b;LM0/l;)Ljava/util/HashMap;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    move-object v7, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object v7, v2

    .line 39
    :goto_0
    sget-object v1, LM0/n;->c:Ljava/lang/Object;

    .line 40
    .line 41
    monitor-enter v1

    .line 42
    :try_start_0
    invoke-static {p0}, LM0/n;->c(LM0/g;)V

    .line 43
    .line 44
    .line 45
    if-eqz v6, :cond_3

    .line 46
    .line 47
    iget v3, v6, LF/X;->d:I

    .line 48
    .line 49
    if-nez v3, :cond_4

    .line 50
    .line 51
    :cond_3
    move-object v3, p0

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    iget-object v3, p0, LM0/c;->o:LM0/b;

    .line 54
    .line 55
    invoke-virtual {v3}, LM0/g;->g()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    iget-object v3, p0, LM0/c;->o:LM0/b;

    .line 60
    .line 61
    invoke-virtual {v3}, LM0/g;->d()LM0/l;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    move-object v3, p0

    .line 66
    invoke-virtual/range {v3 .. v8}, LM0/b;->z(JLF/L;Ljava/util/HashMap;LM0/l;)LM0/i;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v4, LM0/i$b;->a:LM0/i$b;

    .line 71
    .line 72
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    if-nez v4, :cond_5

    .line 77
    .line 78
    monitor-exit v1

    .line 79
    return-object p0

    .line 80
    :cond_5
    :try_start_1
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 81
    .line 82
    invoke-virtual {p0}, LM0/b;->x()LF/L;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0, v6}, LF/L;->j(LF/X;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 93
    .line 94
    invoke-virtual {p0, v6}, LM0/b;->B(LF/L;)V

    .line 95
    .line 96
    .line 97
    iput-object v2, v3, LM0/b;->h:LF/L;

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object p0, v0

    .line 102
    goto/16 :goto_6

    .line 103
    .line 104
    :goto_1
    invoke-virtual {v3}, LM0/g;->a()V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    :goto_2
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 110
    .line 111
    invoke-virtual {p0}, LM0/g;->g()J

    .line 112
    .line 113
    .line 114
    move-result-wide v4

    .line 115
    invoke-static {v4, v5, v9, v10}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-gez p0, :cond_7

    .line 120
    .line 121
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 122
    .line 123
    invoke-virtual {p0}, LM0/b;->v()V

    .line 124
    .line 125
    .line 126
    :cond_7
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 127
    .line 128
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2, v9, v10}, LM0/l;->e(J)LM0/l;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iget-object v4, v3, LM0/b;->j:LM0/l;

    .line 137
    .line 138
    invoke-virtual {v2, v4}, LM0/l;->d(LM0/l;)LM0/l;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {p0, v2}, LM0/g;->r(LM0/l;)V

    .line 143
    .line 144
    .line 145
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 146
    .line 147
    invoke-virtual {p0, v9, v10}, LM0/b;->A(J)V

    .line 148
    .line 149
    .line 150
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 151
    .line 152
    iget v2, v3, LM0/g;->d:I

    .line 153
    .line 154
    const/4 v4, -0x1

    .line 155
    iput v4, v3, LM0/g;->d:I

    .line 156
    .line 157
    if-ltz v2, :cond_8

    .line 158
    .line 159
    iget-object v4, p0, LM0/b;->k:[I

    .line 160
    .line 161
    const-string v5, "<this>"

    .line 162
    .line 163
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    array-length v5, v4

    .line 167
    add-int/lit8 v6, v5, 0x1

    .line 168
    .line 169
    invoke-static {v4, v6}, Ljava/util/Arrays;->copyOf([II)[I

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    aput v2, v4, v5

    .line 174
    .line 175
    iput-object v4, p0, LM0/b;->k:[I

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    :goto_3
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 182
    .line 183
    iget-object v2, v3, LM0/b;->j:LM0/l;

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    monitor-enter v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 189
    :try_start_2
    iget-object v4, p0, LM0/b;->j:LM0/l;

    .line 190
    .line 191
    invoke-virtual {v4, v2}, LM0/l;->g(LM0/l;)LM0/l;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    iput-object v2, p0, LM0/b;->j:LM0/l;

    .line 196
    .line 197
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 198
    .line 199
    :try_start_3
    monitor-exit v1

    .line 200
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 201
    .line 202
    iget-object v2, v3, LM0/b;->k:[I

    .line 203
    .line 204
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    array-length v4, v2

    .line 208
    if-nez v4, :cond_9

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_9
    iget-object v4, p0, LM0/b;->k:[I

    .line 212
    .line 213
    array-length v5, v4

    .line 214
    if-nez v5, :cond_a

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_a
    invoke-static {v4, v2}, Lla/f0;->E([I[I)[I

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    :goto_4
    iput-object v2, p0, LM0/b;->k:[I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 222
    .line 223
    :goto_5
    monitor-exit v1

    .line 224
    iput-boolean v0, v3, LM0/b;->m:Z

    .line 225
    .line 226
    iget-boolean p0, v3, LM0/c;->p:Z

    .line 227
    .line 228
    if-nez p0, :cond_b

    .line 229
    .line 230
    iput-boolean v0, v3, LM0/c;->p:Z

    .line 231
    .line 232
    iget-object p0, v3, LM0/c;->o:LM0/b;

    .line 233
    .line 234
    invoke-virtual {p0}, LM0/b;->l()V

    .line 235
    .line 236
    .line 237
    :cond_b
    sget-object p0, LM0/i$b;->a:LM0/i$b;

    .line 238
    .line 239
    return-object p0

    .line 240
    :catchall_1
    move-exception v0

    .line 241
    move-object p0, v0

    .line 242
    :try_start_4
    monitor-exit v1

    .line 243
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 244
    :goto_6
    monitor-exit v1

    .line 245
    throw p0

    .line 246
    :goto_7
    new-instance p0, LM0/i$a;

    .line 247
    .line 248
    invoke-direct {p0, v3}, LM0/i$a;-><init>(LM0/b;)V

    .line 249
    .line 250
    .line 251
    return-object p0
.end method
