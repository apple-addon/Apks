.class public final LSb/E1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/n;II)V
    .locals 3

    .line 1
    const v0, 0x59c633d0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p3, 0x1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    or-int/lit8 v2, p2, 0x6

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v2, v1

    .line 25
    :goto_0
    or-int/2addr v2, p2

    .line 26
    :goto_1
    and-int/lit8 v2, v2, 0x3

    .line 27
    .line 28
    if-ne v2, v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 42
    .line 43
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    :cond_4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-static {p0, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, p1, v1, v1}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 53
    .line 54
    .line 55
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    new-instance v0, LSb/D1;

    .line 62
    .line 63
    invoke-direct {v0, p2, p3, p0}, LSb/D1;-><init>(IILO0/i;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 67
    .line 68
    :cond_5
    return-void
.end method

.method public static final b(LO0/i;Lz0/n;II)V
    .locals 12

    .line 1
    const v0, 0x3199a255

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    and-int/lit8 p1, p3, 0x1

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    or-int/lit8 v1, p2, 0x6

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v1, v0

    .line 25
    :goto_0
    or-int/2addr v1, p2

    .line 26
    :goto_1
    and-int/lit8 v1, v1, 0x3

    .line 27
    .line 28
    if-ne v1, v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    .line 43
    .line 44
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 45
    .line 46
    :cond_4
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 47
    .line 48
    const/high16 v0, 0x3f800000    # 1.0f

    .line 49
    .line 50
    invoke-static {p0, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const v0, -0x3a95a622

    .line 55
    .line 56
    .line 57
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne v0, v2, :cond_5

    .line 67
    .line 68
    invoke-static {v9}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_5
    check-cast v0, LQ/k;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    const v3, -0x3a959987

    .line 76
    .line 77
    .line 78
    invoke-static {v3, v9, v8}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-ne v3, v2, :cond_6

    .line 83
    .line 84
    new-instance v3, LSb/B1;

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-direct {v3, v2}, LSb/B1;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_6
    move-object v6, v3

    .line 94
    check-cast v6, Loi/a;

    .line 95
    .line 96
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 97
    .line 98
    .line 99
    const/4 v4, 0x0

    .line 100
    const/4 v5, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/16 v7, 0x1c

    .line 103
    .line 104
    move-object v2, v0

    .line 105
    invoke-static/range {v1 .. v7}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {p1, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-wide v1, v9, Lz0/q;->T:J

    .line 114
    .line 115
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 128
    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 133
    .line 134
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 135
    .line 136
    .line 137
    iget-boolean v4, v9, Lz0/q;->S:Z

    .line 138
    .line 139
    if-eqz v4, :cond_7

    .line 140
    .line 141
    invoke-virtual {v9, v3}, Lz0/q;->H(Loi/a;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_7
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 146
    .line 147
    .line 148
    :goto_3
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 149
    .line 150
    invoke-static {p1, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 154
    .line 155
    invoke-static {v2, p1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 163
    .line 164
    invoke-static {v9, p1, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 165
    .line 166
    .line 167
    sget-object p1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 168
    .line 169
    invoke-static {v9, p1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 170
    .line 171
    .line 172
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 173
    .line 174
    invoke-static {v0, p1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 175
    .line 176
    .line 177
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 178
    .line 179
    invoke-virtual {v9, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Lbc/a;

    .line 184
    .line 185
    iget-wide v2, p1, Lbc/a;->z:J

    .line 186
    .line 187
    const/4 v7, 0x0

    .line 188
    const/4 v8, 0x0

    .line 189
    const/4 v1, 0x0

    .line 190
    const/4 v4, 0x0

    .line 191
    const-wide/16 v5, 0x0

    .line 192
    .line 193
    const/4 v10, 0x0

    .line 194
    const/16 v11, 0x3d

    .line 195
    .line 196
    invoke-static/range {v1 .. v11}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 197
    .line 198
    .line 199
    const/4 p1, 0x1

    .line 200
    invoke-virtual {v9, p1}, Lz0/q;->Y(Z)V

    .line 201
    .line 202
    .line 203
    :goto_4
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    if-eqz p1, :cond_8

    .line 208
    .line 209
    new-instance v0, LSb/C1;

    .line 210
    .line 211
    invoke-direct {v0, p2, p3, p0}, LSb/C1;-><init>(IILO0/i;)V

    .line 212
    .line 213
    .line 214
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 215
    .line 216
    :cond_8
    return-void
.end method
