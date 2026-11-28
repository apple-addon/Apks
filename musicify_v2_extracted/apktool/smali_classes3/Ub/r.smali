.class public final LUb/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lla/r0;LO0/e;LH0/h;Lz0/n;II)V
    .locals 9

    .line 1
    sget v0, Lla/F1;->a:F

    .line 2
    .line 3
    sget v1, Lla/F1;->b:F

    .line 4
    .line 5
    sget v2, Lla/F1;->c:F

    .line 6
    .line 7
    const v3, -0x623c25ea

    .line 8
    .line 9
    .line 10
    invoke-interface {p4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    and-int/lit8 v3, p6, 0x1

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    or-int/lit8 v5, p5, 0x6

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    const/4 v5, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v5, v4

    .line 31
    :goto_0
    or-int/2addr v5, p5

    .line 32
    :goto_1
    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_2

    .line 37
    .line 38
    const/16 v6, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/16 v6, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v5, v6

    .line 44
    const/high16 v6, 0x30000

    .line 45
    .line 46
    or-int/2addr v5, v6

    .line 47
    const v6, 0x92493

    .line 48
    .line 49
    .line 50
    and-int/2addr v5, v6

    .line 51
    const v6, 0x92492

    .line 52
    .line 53
    .line 54
    if-ne v5, v6, :cond_4

    .line 55
    .line 56
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-nez v5, :cond_3

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_3
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 64
    .line 65
    .line 66
    :goto_3
    move-object v3, p0

    .line 67
    move-object v5, p2

    .line 68
    goto :goto_6

    .line 69
    :cond_4
    :goto_4
    if-eqz v3, :cond_5

    .line 70
    .line 71
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    :cond_5
    sget-object p2, LO0/c$a;->e:LO0/e;

    .line 74
    .line 75
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const/4 v3, 0x3

    .line 80
    invoke-static {p0, v3}, LS/f1;->x(LO0/i;I)LO0/i;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-static {v3, v0, v5, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-wide v6, p1, Lla/r0;->b:J

    .line 94
    .line 95
    invoke-static {v0, v6, v7, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget v3, p1, Lla/r0;->d:F

    .line 100
    .line 101
    iget-wide v6, p1, Lla/r0;->c:J

    .line 102
    .line 103
    invoke-static {v3, v6, v7, v0, v2}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0, v1, v5, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-static {p2, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-wide v2, p4, Lz0/q;->T:J

    .line 117
    .line 118
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {p4}, Lz0/q;->T()Lz0/J0;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v0, p4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 131
    .line 132
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 136
    .line 137
    invoke-virtual {p4}, Lz0/q;->G()V

    .line 138
    .line 139
    .line 140
    iget-boolean v5, p4, Lz0/q;->S:Z

    .line 141
    .line 142
    if-eqz v5, :cond_6

    .line 143
    .line 144
    invoke-virtual {p4, v4}, Lz0/q;->H(Loi/a;)V

    .line 145
    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_6
    invoke-virtual {p4}, Lz0/q;->r()V

    .line 149
    .line 150
    .line 151
    :goto_5
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 152
    .line 153
    invoke-static {v1, v4, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 157
    .line 158
    invoke-static {v3, v1, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 166
    .line 167
    invoke-static {p4, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 168
    .line 169
    .line 170
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 171
    .line 172
    invoke-static {p4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 173
    .line 174
    .line 175
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 176
    .line 177
    invoke-static {v0, v1, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 178
    .line 179
    .line 180
    const/4 v0, 0x6

    .line 181
    const/4 v1, 0x1

    .line 182
    invoke-static {v0, p3, p4, v1}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :goto_6
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-eqz p0, :cond_7

    .line 191
    .line 192
    new-instance v2, LUb/q;

    .line 193
    .line 194
    move-object v4, p1

    .line 195
    move-object v6, p3

    .line 196
    move v7, p5

    .line 197
    move v8, p6

    .line 198
    invoke-direct/range {v2 .. v8}, LUb/q;-><init>(LO0/i;Lla/r0;LO0/e;LH0/h;II)V

    .line 199
    .line 200
    .line 201
    iput-object v2, p0, Lz0/S0;->d:Loi/p;

    .line 202
    .line 203
    :cond_7
    return-void
.end method
