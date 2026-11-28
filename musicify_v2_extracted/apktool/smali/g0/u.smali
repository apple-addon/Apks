.class public final Lg0/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lz0/n;I)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const v2, 0x2f1e7ec1

    .line 3
    .line 4
    .line 5
    invoke-interface {p2, v2}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    const/4 v2, 0x6

    .line 10
    and-int/lit8 v4, p3, 0x6

    .line 11
    .line 12
    const/4 v5, 0x2

    .line 13
    if-nez v4, :cond_1

    .line 14
    .line 15
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    const/4 v4, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v4, v5

    .line 24
    :goto_0
    or-int/2addr v4, p3

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v4, p3

    .line 27
    :goto_1
    and-int/lit8 v7, p3, 0x30

    .line 28
    .line 29
    if-nez v7, :cond_3

    .line 30
    .line 31
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_2

    .line 36
    .line 37
    const/16 v7, 0x20

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/16 v7, 0x10

    .line 41
    .line 42
    :goto_2
    or-int/2addr v4, v7

    .line 43
    :cond_3
    and-int/lit8 v7, v4, 0x13

    .line 44
    .line 45
    const/16 v8, 0x12

    .line 46
    .line 47
    const/4 v9, 0x1

    .line 48
    if-eq v7, v8, :cond_4

    .line 49
    .line 50
    move v7, v9

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    move v7, v0

    .line 53
    :goto_3
    and-int/2addr v4, v9

    .line 54
    invoke-virtual {v6, v4, v7}, Lz0/q;->s(IZ)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_7

    .line 59
    .line 60
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne v4, v7, :cond_5

    .line 67
    .line 68
    sget-object v4, Lz0/v0;->a:Lz0/v0;

    .line 69
    .line 70
    new-instance v8, Lz0/C0;

    .line 71
    .line 72
    const/4 v10, 0x0

    .line 73
    invoke-direct {v8, v10, v4}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object v4, v8

    .line 80
    :cond_5
    check-cast v4, Lz0/t0;

    .line 81
    .line 82
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    if-ne v8, v7, :cond_6

    .line 87
    .line 88
    new-instance v8, Lg0/s;

    .line 89
    .line 90
    invoke-direct {v8, v4, v0}, Lg0/s;-><init>(Lz0/t0;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_6
    check-cast v8, Loi/a;

    .line 97
    .line 98
    sget-object v0, Lg0/o;->a:LS1/T;

    .line 99
    .line 100
    sget-object v0, Lg0/k;->b:LH0/h;

    .line 101
    .line 102
    invoke-static {v0, v6, v2}, Li0/g;->b(LH0/h;Lz0/n;I)Li0/c;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v8, v6, v5}, Lg0/h;->c(Loi/a;Lz0/n;I)Lg0/b;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    sget-object v5, Li0/j;->b:Lz0/T;

    .line 111
    .line 112
    invoke-virtual {v5, v2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    sget-object v5, Li0/j;->a:Lz0/T;

    .line 117
    .line 118
    invoke-virtual {v5, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    filled-new-array {v2, v5}, [Lz0/P0;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    move-object v2, v4

    .line 127
    move-object v4, v0

    .line 128
    new-instance v0, Lg0/t;

    .line 129
    .line 130
    move-object v1, p0

    .line 131
    move-object v3, p1

    .line 132
    move-object v5, v8

    .line 133
    invoke-direct/range {v0 .. v5}, Lg0/t;-><init>(LO0/i;Lz0/t0;LH0/h;Li0/c;Loi/a;)V

    .line 134
    .line 135
    .line 136
    const v2, 0x3fd00381

    .line 137
    .line 138
    .line 139
    invoke-static {v2, v9, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const/16 v2, 0x38

    .line 144
    .line 145
    invoke-static {v7, v0, v6, v2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 146
    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 150
    .line 151
    .line 152
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    new-instance v2, Lcb/b1;

    .line 159
    .line 160
    invoke-direct {v2, p0, p1, p3}, Lcb/b1;-><init>(LO0/i;LH0/h;I)V

    .line 161
    .line 162
    .line 163
    iput-object v2, v0, Lz0/S0;->d:Loi/p;

    .line 164
    .line 165
    :cond_8
    return-void
.end method

.method public static final b(LO0/i;LH0/h;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x94b3c0e

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 41
    .line 42
    const/16 v2, 0x12

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    const/4 v4, 0x0

    .line 46
    if-eq v1, v2, :cond_4

    .line 47
    .line 48
    move v1, v3

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    move v1, v4

    .line 51
    :goto_3
    and-int/lit8 v2, v0, 0x1

    .line 52
    .line 53
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_b

    .line 58
    .line 59
    sget-object v1, Li0/j;->a:Lz0/T;

    .line 60
    .line 61
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_5

    .line 66
    .line 67
    move v1, v3

    .line 68
    goto :goto_4

    .line 69
    :cond_5
    move v1, v4

    .line 70
    :goto_4
    sget-object v2, Li0/j;->b:Lz0/T;

    .line 71
    .line 72
    invoke-virtual {p2, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_6

    .line 77
    .line 78
    move v2, v3

    .line 79
    goto :goto_5

    .line 80
    :cond_6
    move v2, v4

    .line 81
    :goto_5
    if-eqz v1, :cond_8

    .line 82
    .line 83
    if-eqz v2, :cond_8

    .line 84
    .line 85
    const v1, -0x75d97e52    # -8.016999E-33f

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 89
    .line 90
    .line 91
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 92
    .line 93
    invoke-static {v1, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-wide v5, p2, Lz0/q;->T:J

    .line 98
    .line 99
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-static {p0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 112
    .line 113
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 117
    .line 118
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 119
    .line 120
    .line 121
    iget-boolean v8, p2, Lz0/q;->S:Z

    .line 122
    .line 123
    if-eqz v8, :cond_7

    .line 124
    .line 125
    invoke-virtual {p2, v7}, Lz0/q;->H(Loi/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_7
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 130
    .line 131
    .line 132
    :goto_6
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 133
    .line 134
    invoke-static {v1, v7, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 138
    .line 139
    invoke-static {v5, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 147
    .line 148
    invoke-static {p2, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 149
    .line 150
    .line 151
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 152
    .line 153
    invoke-static {p2, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 154
    .line 155
    .line 156
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 157
    .line 158
    invoke-static {v6, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    shr-int/lit8 v0, v0, 0x3

    .line 162
    .line 163
    and-int/lit8 v0, v0, 0xe

    .line 164
    .line 165
    invoke-static {v0, p1, p2, v3, v4}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 166
    .line 167
    .line 168
    goto :goto_7

    .line 169
    :cond_8
    if-eqz v1, :cond_9

    .line 170
    .line 171
    const v1, -0x75d6974a

    .line 172
    .line 173
    .line 174
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 175
    .line 176
    .line 177
    and-int/lit8 v0, v0, 0x7e

    .line 178
    .line 179
    invoke-static {p0, p1, p2, v0}, Lg0/h;->a(LO0/i;LH0/h;Lz0/n;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 183
    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_9
    if-eqz v2, :cond_a

    .line 187
    .line 188
    const v1, -0x75d44a4a

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    and-int/lit8 v0, v0, 0x7e

    .line 195
    .line 196
    invoke-static {p0, p1, p2, v0}, Lg0/o;->d(LO0/i;LH0/h;Lz0/n;I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 200
    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_a
    const v1, -0x75d24cd9

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 207
    .line 208
    .line 209
    and-int/lit8 v0, v0, 0x7e

    .line 210
    .line 211
    invoke-static {p0, p1, p2, v0}, Lg0/u;->a(LO0/i;LH0/h;Lz0/n;I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 215
    .line 216
    .line 217
    goto :goto_7

    .line 218
    :cond_b
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 219
    .line 220
    .line 221
    :goto_7
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    if-eqz p2, :cond_c

    .line 226
    .line 227
    new-instance v0, Lg0/r;

    .line 228
    .line 229
    const/4 v1, 0x0

    .line 230
    invoke-direct {v0, p0, p1, p3, v1}, Lg0/r;-><init>(LO0/i;Lai/f;II)V

    .line 231
    .line 232
    .line 233
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 234
    .line 235
    :cond_c
    return-void
.end method
