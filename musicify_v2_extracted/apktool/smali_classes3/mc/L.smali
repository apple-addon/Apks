.class public final Lmc/L;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x7cbbc4e6

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_1
    :goto_0
    const p0, 0x7f0701be

    .line 23
    .line 24
    .line 25
    invoke-static {v5, p0}, LE1/M;->f(Lz0/n;I)F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 30
    .line 31
    invoke-static {p0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-static {v1, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-wide v3, v5, Lz0/q;->T:J

    .line 43
    .line 44
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 62
    .line 63
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 64
    .line 65
    .line 66
    iget-boolean v7, v5, Lz0/q;->S:Z

    .line 67
    .line 68
    if-eqz v7, :cond_2

    .line 69
    .line 70
    invoke-virtual {v5, v6}, Lz0/q;->H(Loi/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 75
    .line 76
    .line 77
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 78
    .line 79
    invoke-static {v1, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 83
    .line 84
    invoke-static {v4, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 92
    .line 93
    invoke-static {v5, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 94
    .line 95
    .line 96
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 97
    .line 98
    invoke-static {v5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 99
    .line 100
    .line 101
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 102
    .line 103
    invoke-static {v0, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 107
    .line 108
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    check-cast v1, Lbc/a;

    .line 113
    .line 114
    iget-wide v3, v1, Lbc/a;->q:J

    .line 115
    .line 116
    const/4 v7, 0x1

    .line 117
    const/4 v1, 0x0

    .line 118
    const/4 v6, 0x0

    .line 119
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 120
    .line 121
    .line 122
    const v1, 0x7f070585

    .line 123
    .line 124
    .line 125
    invoke-static {v5, v1}, LE1/M;->f(Lz0/n;I)F

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    const/4 v9, 0x0

    .line 130
    const/4 v10, 0x0

    .line 131
    const/4 v8, 0x0

    .line 132
    const/16 v11, 0xe

    .line 133
    .line 134
    move-object v6, p0

    .line 135
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Lbc/a;

    .line 144
    .line 145
    iget-wide v3, p0, Lbc/a;->G:J

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v7, 0x0

    .line 149
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 150
    .line 151
    .line 152
    const/4 p0, 0x1

    .line 153
    invoke-virtual {v5, p0}, Lz0/q;->Y(Z)V

    .line 154
    .line 155
    .line 156
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    if-eqz p0, :cond_3

    .line 161
    .line 162
    new-instance v0, LZ2/b;

    .line 163
    .line 164
    invoke-direct {v0, p1}, LZ2/b;-><init>(I)V

    .line 165
    .line 166
    .line 167
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 168
    .line 169
    :cond_3
    return-void
.end method

.method public static final b(Ljava/util/List;Lja/E0;LO0/i;Lz0/n;I)V
    .locals 11

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "preferencesManager"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x110f06b6

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    const/4 p3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p3, 0x2

    .line 27
    :goto_0
    or-int/2addr p3, p4

    .line 28
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr p3, v0

    .line 40
    or-int/lit16 p3, p3, 0xd80

    .line 41
    .line 42
    and-int/lit16 v0, p3, 0x493

    .line 43
    .line 44
    const/16 v1, 0x492

    .line 45
    .line 46
    if-ne v0, v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :cond_3
    :goto_2
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 61
    .line 62
    sget-object v0, LS/e;->c:LS/e$l;

    .line 63
    .line 64
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    invoke-static {v0, v1, v5, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-wide v1, v5, Lz0/q;->T:J

    .line 72
    .line 73
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-static {p2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 91
    .line 92
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 93
    .line 94
    .line 95
    iget-boolean v6, v5, Lz0/q;->S:Z

    .line 96
    .line 97
    if-eqz v6, :cond_4

    .line 98
    .line 99
    invoke-virtual {v5, v4}, Lz0/q;->H(Loi/a;)V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 104
    .line 105
    .line 106
    :goto_3
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 107
    .line 108
    invoke-static {v0, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 112
    .line 113
    invoke-static {v2, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 121
    .line 122
    invoke-static {v5, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 123
    .line 124
    .line 125
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 126
    .line 127
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 128
    .line 129
    .line 130
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 131
    .line 132
    invoke-static {v3, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    const v0, 0x4b7df75

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 139
    .line 140
    .line 141
    move-object v0, p0

    .line 142
    check-cast v0, Ljava/lang/Iterable;

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    move v1, v8

    .line 149
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    const/4 v3, 0x1

    .line 154
    if-eqz v2, :cond_9

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    add-int/lit8 v9, v1, 0x1

    .line 161
    .line 162
    if-ltz v1, :cond_8

    .line 163
    .line 164
    check-cast v2, Lcom/apple/android/music/settings2/model/b$b;

    .line 165
    .line 166
    invoke-static {p0}, Lbi/o;->s(Ljava/util/List;)I

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-ne v1, v4, :cond_5

    .line 171
    .line 172
    move v10, v3

    .line 173
    goto :goto_5

    .line 174
    :cond_5
    move v10, v8

    .line 175
    :goto_5
    if-nez v1, :cond_6

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_6
    move v3, v8

    .line 179
    :goto_6
    invoke-static {v3, v10, v5}, Lmc/L;->d(ZZLz0/n;)LV0/f0;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-static {p2, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 188
    .line 189
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Lbc/a;

    .line 194
    .line 195
    iget-wide v3, v3, Lbc/a;->q:J

    .line 196
    .line 197
    sget-object v6, LV0/a0;->a:LV0/a0$a;

    .line 198
    .line 199
    invoke-static {v1, v3, v4, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    shl-int/lit8 v1, p3, 0x3

    .line 204
    .line 205
    and-int/lit16 v1, v1, 0x380

    .line 206
    .line 207
    const/16 v3, 0x30

    .line 208
    .line 209
    or-int v6, v3, v1

    .line 210
    .line 211
    const/4 v7, 0x0

    .line 212
    move-object v1, v2

    .line 213
    const/4 v2, 0x0

    .line 214
    move-object v3, p1

    .line 215
    invoke-static/range {v1 .. v7}, LSb/r2;->a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V

    .line 216
    .line 217
    .line 218
    const v2, 0x4b81d0e

    .line 219
    .line 220
    .line 221
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    if-nez v10, :cond_7

    .line 225
    .line 226
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/b$b;->b()Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-eqz v1, :cond_7

    .line 231
    .line 232
    invoke-static {v5, v8}, Lmc/L;->a(Lz0/n;I)V

    .line 233
    .line 234
    .line 235
    :cond_7
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 236
    .line 237
    .line 238
    move v1, v9

    .line 239
    goto :goto_4

    .line 240
    :cond_8
    invoke-static {}, Lbi/o;->z()V

    .line 241
    .line 242
    .line 243
    const/4 p0, 0x0

    .line 244
    throw p0

    .line 245
    :cond_9
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v5, v3}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    :goto_7
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 252
    .line 253
    .line 254
    move-result-object p3

    .line 255
    if-eqz p3, :cond_a

    .line 256
    .line 257
    new-instance v0, LO/T0;

    .line 258
    .line 259
    invoke-direct {v0, p0, p1, p2, p4}, LO/T0;-><init>(Ljava/util/List;Lja/E0;LO0/i;I)V

    .line 260
    .line 261
    .line 262
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 263
    .line 264
    :cond_a
    return-void
.end method

.method public static final c(ILO0/i;Ljava/lang/String;Loi/a;Lz0/n;Z)V
    .locals 29

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p5

    .line 8
    .line 9
    const-string v0, "title"

    .line 10
    .line 11
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "onClick"

    .line 15
    .line 16
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, 0x603e5e1f

    .line 20
    .line 21
    .line 22
    move-object/from16 v1, p4

    .line 23
    .line 24
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v10, 0x2

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v1, v10

    .line 38
    :goto_0
    or-int v1, p0, v1

    .line 39
    .line 40
    invoke-virtual {v0, v5}, Lz0/q;->c(Z)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_1

    .line 45
    .line 46
    const/16 v6, 0x20

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v6, 0x10

    .line 50
    .line 51
    :goto_1
    or-int/2addr v1, v6

    .line 52
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    const/16 v6, 0x100

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v6, 0x80

    .line 62
    .line 63
    :goto_2
    or-int/2addr v1, v6

    .line 64
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_3

    .line 69
    .line 70
    const/16 v6, 0x800

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/16 v6, 0x400

    .line 74
    .line 75
    :goto_3
    or-int/2addr v1, v6

    .line 76
    and-int/lit16 v6, v1, 0x493

    .line 77
    .line 78
    const/16 v7, 0x492

    .line 79
    .line 80
    if-ne v6, v7, :cond_5

    .line 81
    .line 82
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-nez v6, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    move-object v8, v0

    .line 93
    goto/16 :goto_7

    .line 94
    .line 95
    :cond_5
    :goto_4
    const/high16 v11, 0x3f800000    # 1.0f

    .line 96
    .line 97
    invoke-static {v2, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    const v7, 0x7f070543

    .line 102
    .line 103
    .line 104
    invoke-static {v0, v7}, LE1/M;->f(Lz0/n;I)F

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    const/4 v12, 0x0

    .line 109
    invoke-static {v6, v7, v12, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    new-instance v7, Lw1/l;

    .line 114
    .line 115
    const/4 v8, 0x3

    .line 116
    invoke-direct {v7, v8}, Lw1/l;-><init>(I)V

    .line 117
    .line 118
    .line 119
    const/16 v9, 0xa

    .line 120
    .line 121
    move-object v4, v6

    .line 122
    const/4 v6, 0x0

    .line 123
    move-object/from16 v8, p3

    .line 124
    .line 125
    invoke-static/range {v4 .. v9}, LZ/c;->b(LO0/i;ZZLw1/l;Loi/a;I)LO0/i;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    const v5, 0x7f070585

    .line 130
    .line 131
    .line 132
    invoke-static {v0, v5}, LE1/M;->f(Lz0/n;I)F

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    invoke-static {v4, v5, v12, v10}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 141
    .line 142
    sget-object v6, LS/e;->a:LS/e$k;

    .line 143
    .line 144
    const/16 v7, 0x30

    .line 145
    .line 146
    invoke-static {v6, v5, v0, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    iget-wide v6, v0, Lz0/q;->T:J

    .line 151
    .line 152
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 165
    .line 166
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 170
    .line 171
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 172
    .line 173
    .line 174
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 175
    .line 176
    if-eqz v9, :cond_6

    .line 177
    .line 178
    invoke-virtual {v0, v8}, Lz0/q;->H(Loi/a;)V

    .line 179
    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_6
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 183
    .line 184
    .line 185
    :goto_5
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 186
    .line 187
    invoke-static {v5, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 191
    .line 192
    invoke-static {v7, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 200
    .line 201
    invoke-static {v0, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 202
    .line 203
    .line 204
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 205
    .line 206
    invoke-static {v0, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 207
    .line 208
    .line 209
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 210
    .line 211
    invoke-static {v4, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    float-to-double v4, v11

    .line 215
    const-wide/16 v6, 0x0

    .line 216
    .line 217
    cmpl-double v4, v4, v6

    .line 218
    .line 219
    if-lez v4, :cond_7

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_7
    const-string v4, "invalid weight; must be greater than zero"

    .line 223
    .line 224
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    :goto_6
    new-instance v4, LS/x0;

    .line 228
    .line 229
    const/4 v5, 0x1

    .line 230
    invoke-direct {v4, v11, v5}, LS/x0;-><init>(FZ)V

    .line 231
    .line 232
    .line 233
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    check-cast v6, Lbc/g;

    .line 240
    .line 241
    iget-object v6, v6, Lbc/g;->l:Lg8/a;

    .line 242
    .line 243
    invoke-virtual {v6, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 244
    .line 245
    .line 246
    move-result-object v23

    .line 247
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 248
    .line 249
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    check-cast v7, Lbc/a;

    .line 254
    .line 255
    iget-wide v7, v7, Lbc/a;->z:J

    .line 256
    .line 257
    and-int/lit8 v25, v1, 0xe

    .line 258
    .line 259
    const/16 v21, 0x0

    .line 260
    .line 261
    const/16 v22, 0x0

    .line 262
    .line 263
    move v1, v5

    .line 264
    move-object v9, v6

    .line 265
    move-wide v5, v7

    .line 266
    const-wide/16 v7, 0x0

    .line 267
    .line 268
    move-object v10, v9

    .line 269
    const/4 v9, 0x0

    .line 270
    move-object v11, v10

    .line 271
    const/4 v10, 0x0

    .line 272
    move-object v12, v11

    .line 273
    const/4 v11, 0x0

    .line 274
    move-object v14, v12

    .line 275
    const-wide/16 v12, 0x0

    .line 276
    .line 277
    move-object v15, v14

    .line 278
    const/4 v14, 0x0

    .line 279
    move-object/from16 v16, v15

    .line 280
    .line 281
    const/4 v15, 0x0

    .line 282
    move-object/from16 v18, v16

    .line 283
    .line 284
    const-wide/16 v16, 0x0

    .line 285
    .line 286
    move-object/from16 v19, v18

    .line 287
    .line 288
    const/16 v18, 0x0

    .line 289
    .line 290
    move-object/from16 v20, v19

    .line 291
    .line 292
    const/16 v19, 0x0

    .line 293
    .line 294
    move-object/from16 v24, v20

    .line 295
    .line 296
    const/16 v20, 0x0

    .line 297
    .line 298
    const/16 v26, 0x0

    .line 299
    .line 300
    const v27, 0x1fff8

    .line 301
    .line 302
    .line 303
    move-object/from16 v28, v24

    .line 304
    .line 305
    move-object/from16 v24, v0

    .line 306
    .line 307
    move-object/from16 v0, v28

    .line 308
    .line 309
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 310
    .line 311
    .line 312
    move-object/from16 v8, v24

    .line 313
    .line 314
    const v3, -0x47515b5b

    .line 315
    .line 316
    .line 317
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 318
    .line 319
    .line 320
    if-eqz p5, :cond_8

    .line 321
    .line 322
    const v3, 0x7f0804ef

    .line 323
    .line 324
    .line 325
    const/4 v4, 0x6

    .line 326
    invoke-static {v3, v8, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    check-cast v0, Lbc/a;

    .line 335
    .line 336
    iget-wide v6, v0, Lbc/a;->J:J

    .line 337
    .line 338
    const/4 v4, 0x0

    .line 339
    const/4 v5, 0x0

    .line 340
    const/16 v9, 0x38

    .line 341
    .line 342
    const/4 v10, 0x4

    .line 343
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 344
    .line 345
    .line 346
    :cond_8
    const/4 v0, 0x0

    .line 347
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 351
    .line 352
    .line 353
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    if-eqz v6, :cond_9

    .line 358
    .line 359
    new-instance v0, Lmc/K;

    .line 360
    .line 361
    move/from16 v1, p0

    .line 362
    .line 363
    move-object/from16 v3, p2

    .line 364
    .line 365
    move-object/from16 v4, p3

    .line 366
    .line 367
    move/from16 v5, p5

    .line 368
    .line 369
    invoke-direct/range {v0 .. v5}, Lmc/K;-><init>(ILO0/i;Ljava/lang/String;Loi/a;Z)V

    .line 370
    .line 371
    .line 372
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 373
    .line 374
    :cond_9
    return-void
.end method

.method public static final d(ZZLz0/n;)LV0/f0;
    .locals 2

    .line 1
    const v0, 0x37dd42b4

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0700d8

    .line 8
    .line 9
    .line 10
    invoke-static {p2, v0}, LE1/M;->f(Lz0/n;I)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-static {v0}, La0/h;->a(F)La0/g;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const/16 p0, 0xc

    .line 27
    .line 28
    invoke-static {v0, v0, v1, v1, p0}, La0/h;->b(FFFFI)La0/g;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    if-eqz p1, :cond_2

    .line 34
    .line 35
    const/4 p0, 0x3

    .line 36
    invoke-static {v1, v1, v0, v0, p0}, La0/h;->b(FFFFI)La0/g;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p0, LV0/a0;->a:LV0/a0$a;

    .line 42
    .line 43
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method
