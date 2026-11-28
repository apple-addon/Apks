.class public final LSb/P0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JLz0/n;I)V
    .locals 27

    .line 1
    const/4 v0, 0x6

    .line 2
    const v1, 0x4d1d3b38    # 1.64869E8f

    .line 3
    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 8
    .line 9
    .line 10
    move-result-object v7

    .line 11
    or-int/lit8 v1, p4, 0x6

    .line 12
    .line 13
    move-wide/from16 v12, p1

    .line 14
    .line 15
    invoke-virtual {v7, v12, v13}, Lz0/q;->f(J)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/16 v2, 0x20

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/16 v2, 0x10

    .line 25
    .line 26
    :goto_0
    or-int/2addr v1, v2

    .line 27
    and-int/lit8 v2, v1, 0x13

    .line 28
    .line 29
    const/16 v3, 0x12

    .line 30
    .line 31
    if-ne v2, v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    move-object/from16 v9, p0

    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_2
    :goto_1
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 48
    .line 49
    sget-object v2, LO0/c$a;->k:LO0/e$b;

    .line 50
    .line 51
    sget-object v3, LS/e;->a:LS/e$k;

    .line 52
    .line 53
    sget v3, LSb/N0;->a:F

    .line 54
    .line 55
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const/16 v4, 0x36

    .line 60
    .line 61
    invoke-static {v3, v2, v7, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    iget-wide v3, v7, Lz0/q;->T:J

    .line 66
    .line 67
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v10, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 85
    .line 86
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 87
    .line 88
    .line 89
    iget-boolean v8, v7, Lz0/q;->S:Z

    .line 90
    .line 91
    if-eqz v8, :cond_3

    .line 92
    .line 93
    invoke-virtual {v7, v6}, Lz0/q;->H(Loi/a;)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 98
    .line 99
    .line 100
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 101
    .line 102
    invoke-static {v2, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 103
    .line 104
    .line 105
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 106
    .line 107
    invoke-static {v4, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 115
    .line 116
    invoke-static {v7, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 117
    .line 118
    .line 119
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 120
    .line 121
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 122
    .line 123
    .line 124
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 125
    .line 126
    invoke-static {v5, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    const v2, 0x7f08062e

    .line 130
    .line 131
    .line 132
    invoke-static {v2, v7, v0}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    shl-int/lit8 v0, v1, 0x6

    .line 137
    .line 138
    and-int/lit16 v0, v0, 0x1c00

    .line 139
    .line 140
    const/16 v3, 0x38

    .line 141
    .line 142
    or-int v8, v3, v0

    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    const/4 v4, 0x0

    .line 146
    const/4 v9, 0x4

    .line 147
    move-wide v5, v12

    .line 148
    invoke-static/range {v2 .. v9}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 149
    .line 150
    .line 151
    const v0, 0x7f140233

    .line 152
    .line 153
    .line 154
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lbc/g;

    .line 165
    .line 166
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 167
    .line 168
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 169
    .line 170
    .line 171
    move-result-object v22

    .line 172
    shl-int/lit8 v0, v1, 0x3

    .line 173
    .line 174
    and-int/lit16 v0, v0, 0x380

    .line 175
    .line 176
    const/16 v20, 0x0

    .line 177
    .line 178
    const/16 v21, 0x0

    .line 179
    .line 180
    const/4 v3, 0x0

    .line 181
    move-object/from16 v23, v7

    .line 182
    .line 183
    const-wide/16 v6, 0x0

    .line 184
    .line 185
    const/4 v8, 0x0

    .line 186
    const/4 v9, 0x0

    .line 187
    move-object v1, v10

    .line 188
    const/4 v10, 0x0

    .line 189
    const-wide/16 v11, 0x0

    .line 190
    .line 191
    const/4 v13, 0x0

    .line 192
    const/4 v14, 0x0

    .line 193
    const-wide/16 v15, 0x0

    .line 194
    .line 195
    const/16 v17, 0x0

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const/16 v25, 0x0

    .line 202
    .line 203
    const v26, 0x1fffa

    .line 204
    .line 205
    .line 206
    move-wide/from16 v4, p1

    .line 207
    .line 208
    move/from16 v24, v0

    .line 209
    .line 210
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v7, v23

    .line 214
    .line 215
    const/4 v0, 0x1

    .line 216
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 217
    .line 218
    .line 219
    move-object v9, v1

    .line 220
    :goto_3
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    if-eqz v0, :cond_4

    .line 225
    .line 226
    new-instance v8, LSb/O0;

    .line 227
    .line 228
    const/4 v11, 0x0

    .line 229
    move-wide/from16 v12, p1

    .line 230
    .line 231
    move/from16 v10, p4

    .line 232
    .line 233
    invoke-direct/range {v8 .. v13}, LSb/O0;-><init>(Ljava/lang/Object;IIJ)V

    .line 234
    .line 235
    .line 236
    iput-object v8, v0, Lz0/S0;->d:Loi/p;

    .line 237
    .line 238
    :cond_4
    return-void
.end method
