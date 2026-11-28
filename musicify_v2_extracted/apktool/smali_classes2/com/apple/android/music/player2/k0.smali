.class public final Lcom/apple/android/music/player2/k0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LO0/i;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "eyebrowText"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x7426e7c

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p2

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int v3, p3, v3

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v4, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v3, v4

    .line 42
    and-int/lit8 v4, v3, 0x13

    .line 43
    .line 44
    const/16 v5, 0x12

    .line 45
    .line 46
    if-ne v4, v5, :cond_3

    .line 47
    .line 48
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-nez v4, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    move-object v1, v2

    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_3
    :goto_2
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 62
    .line 63
    sget-object v5, LS/e;->a:LS/e$k;

    .line 64
    .line 65
    const/16 v6, 0x30

    .line 66
    .line 67
    invoke-static {v5, v4, v2, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    iget-wide v5, v2, Lz0/q;->T:J

    .line 72
    .line 73
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-static {v1, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 86
    .line 87
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 91
    .line 92
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 93
    .line 94
    .line 95
    iget-boolean v9, v2, Lz0/q;->S:Z

    .line 96
    .line 97
    if-eqz v9, :cond_4

    .line 98
    .line 99
    invoke-virtual {v2, v8}, Lz0/q;->H(Loi/a;)V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 104
    .line 105
    .line 106
    :goto_3
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 107
    .line 108
    invoke-static {v4, v8, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 112
    .line 113
    invoke-static {v6, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 121
    .line 122
    invoke-static {v2, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 123
    .line 124
    .line 125
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 126
    .line 127
    invoke-static {v2, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 128
    .line 129
    .line 130
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 131
    .line 132
    invoke-static {v7, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 136
    .line 137
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    check-cast v4, Lbc/g;

    .line 142
    .line 143
    iget-object v4, v4, Lbc/g;->x:Lg8/a;

    .line 144
    .line 145
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 146
    .line 147
    .line 148
    move-result-object v20

    .line 149
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 150
    .line 151
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Lbc/a;

    .line 156
    .line 157
    iget-wide v4, v4, Lbc/a;->z:J

    .line 158
    .line 159
    new-instance v12, LK1/h;

    .line 160
    .line 161
    const/4 v6, 0x5

    .line 162
    invoke-direct {v12, v6}, LK1/h;-><init>(I)V

    .line 163
    .line 164
    .line 165
    shr-int/lit8 v3, v3, 0x3

    .line 166
    .line 167
    and-int/lit8 v22, v3, 0xe

    .line 168
    .line 169
    const/16 v18, 0x0

    .line 170
    .line 171
    const/16 v19, 0x0

    .line 172
    .line 173
    const/4 v1, 0x0

    .line 174
    move-object/from16 v21, v2

    .line 175
    .line 176
    move-wide v2, v4

    .line 177
    const-wide/16 v4, 0x0

    .line 178
    .line 179
    const/4 v6, 0x0

    .line 180
    const/4 v7, 0x0

    .line 181
    const/4 v8, 0x0

    .line 182
    const-wide/16 v9, 0x0

    .line 183
    .line 184
    const/4 v11, 0x0

    .line 185
    const-wide/16 v13, 0x0

    .line 186
    .line 187
    const/4 v15, 0x0

    .line 188
    const/16 v16, 0x0

    .line 189
    .line 190
    const/16 v17, 0x0

    .line 191
    .line 192
    const/16 v23, 0x0

    .line 193
    .line 194
    const v24, 0x1fbfa

    .line 195
    .line 196
    .line 197
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 198
    .line 199
    .line 200
    move-object/from16 v1, v21

    .line 201
    .line 202
    const/4 v2, 0x1

    .line 203
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 204
    .line 205
    .line 206
    :goto_4
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    if-eqz v1, :cond_5

    .line 211
    .line 212
    new-instance v2, Lcom/apple/android/music/player2/j0;

    .line 213
    .line 214
    move-object/from16 v3, p1

    .line 215
    .line 216
    move/from16 v4, p3

    .line 217
    .line 218
    invoke-direct {v2, v4, v3, v0}, Lcom/apple/android/music/player2/j0;-><init>(ILO0/i;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 222
    .line 223
    :cond_5
    return-void
.end method
