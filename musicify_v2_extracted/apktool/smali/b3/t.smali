.class public final Lb3/t;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX2/s;ILoi/l;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x3f35334c

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p4

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p3, p1}, Lz0/q;->e(I)Z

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
    and-int/lit16 v1, p4, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v1

    .line 56
    :cond_5
    and-int/lit16 v0, v0, 0x93

    .line 57
    .line 58
    const/16 v1, 0x92

    .line 59
    .line 60
    if-ne v0, v1, :cond_7

    .line 61
    .line 62
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_7

    .line 73
    .line 74
    :cond_7
    :goto_4
    invoke-virtual {p3}, Lz0/q;->z0()V

    .line 75
    .line 76
    .line 77
    and-int/lit8 v0, p4, 0x1

    .line 78
    .line 79
    if-eqz v0, :cond_9

    .line 80
    .line 81
    invoke-virtual {p3}, Lz0/q;->g0()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_8

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_8
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 89
    .line 90
    .line 91
    :cond_9
    :goto_5
    invoke-virtual {p3}, Lz0/q;->Z()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-ne v0, v1, :cond_a

    .line 101
    .line 102
    sget-object v0, Lb3/o;->a:Lb3/o;

    .line 103
    .line 104
    invoke-virtual {p3, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_a
    check-cast v0, Lvi/g;

    .line 108
    .line 109
    check-cast v0, Loi/a;

    .line 110
    .line 111
    new-instance v1, Lg3/a;

    .line 112
    .line 113
    const/4 v2, 0x1

    .line 114
    invoke-direct {v1, p1, v2}, Lg3/a;-><init>(II)V

    .line 115
    .line 116
    .line 117
    new-instance v3, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    new-instance v4, Lb3/s;

    .line 123
    .line 124
    invoke-direct {v4, v3}, Lb3/s;-><init>(Ljava/util/ArrayList;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p2, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    new-instance v4, Lb3/i;

    .line 131
    .line 132
    const/4 v5, 0x0

    .line 133
    invoke-direct {v4, v3, v5, v1}, Lb3/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance v1, LH0/h;

    .line 137
    .line 138
    const v3, -0x42b999c2

    .line 139
    .line 140
    .line 141
    invoke-direct {v1, v3, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 142
    .line 143
    .line 144
    const v3, -0x28c122f7

    .line 145
    .line 146
    .line 147
    invoke-virtual {p3, v3}, Lz0/q;->z(I)V

    .line 148
    .line 149
    .line 150
    const v3, -0x20ad3f64

    .line 151
    .line 152
    .line 153
    invoke-virtual {p3, v3}, Lz0/q;->z(I)V

    .line 154
    .line 155
    .line 156
    iget-object v3, p3, Lz0/q;->a:Lp/b;

    .line 157
    .line 158
    instance-of v3, v3, LX2/b;

    .line 159
    .line 160
    if-eqz v3, :cond_d

    .line 161
    .line 162
    invoke-virtual {p3}, Lz0/q;->l()V

    .line 163
    .line 164
    .line 165
    iget-boolean v3, p3, Lz0/q;->S:Z

    .line 166
    .line 167
    if-eqz v3, :cond_b

    .line 168
    .line 169
    invoke-virtual {p3, v0}, Lz0/q;->H(Loi/a;)V

    .line 170
    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_b
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 174
    .line 175
    .line 176
    :goto_6
    new-instance v0, Lb3/m;

    .line 177
    .line 178
    const/4 v3, 0x0

    .line 179
    invoke-direct {v0, v3}, Lb3/m;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-static {p0, v0, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    new-instance v0, Lg3/a$a;

    .line 186
    .line 187
    invoke-direct {v0, p1}, Lg3/a$a;-><init>(I)V

    .line 188
    .line 189
    .line 190
    new-instance v3, LL1/b;

    .line 191
    .line 192
    const/4 v4, 0x2

    .line 193
    invoke-direct {v3, v4}, LL1/b;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-static {v0, v3, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    const/4 v0, 0x0

    .line 200
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-virtual {v1, p3, v3}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    invoke-static {p3, v2, v0, v0}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 208
    .line 209
    .line 210
    :goto_7
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    if-eqz p3, :cond_c

    .line 215
    .line 216
    new-instance v0, Lb3/n;

    .line 217
    .line 218
    invoke-direct {v0, p0, p1, p2, p4}, Lb3/n;-><init>(LX2/s;ILoi/l;I)V

    .line 219
    .line 220
    .line 221
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 222
    .line 223
    :cond_c
    return-void

    .line 224
    :cond_d
    invoke-static {}, LNj/K;->g()V

    .line 225
    .line 226
    .line 227
    const/4 p0, 0x0

    .line 228
    throw p0
.end method

.method public static final b(JLg3/a;LH0/h;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x4b761f87    # 1.6129927E7f

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0, p1}, Lz0/q;->f(J)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p5

    .line 18
    invoke-virtual {p4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    and-int/lit16 v0, v0, 0x93

    .line 31
    .line 32
    const/16 v1, 0x92

    .line 33
    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_3
    :goto_2
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v1, 0x466c7cde

    .line 52
    .line 53
    .line 54
    invoke-virtual {p4, v1, v0}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    if-ne v0, v1, :cond_4

    .line 64
    .line 65
    sget-object v0, Lb3/p;->a:Lb3/p;

    .line 66
    .line 67
    invoke-virtual {p4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    check-cast v0, Lvi/g;

    .line 71
    .line 72
    check-cast v0, Loi/a;

    .line 73
    .line 74
    const v1, -0x28c122f7

    .line 75
    .line 76
    .line 77
    invoke-virtual {p4, v1}, Lz0/q;->z(I)V

    .line 78
    .line 79
    .line 80
    const v1, -0x20ad3f64

    .line 81
    .line 82
    .line 83
    invoke-virtual {p4, v1}, Lz0/q;->z(I)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p4, Lz0/q;->a:Lp/b;

    .line 87
    .line 88
    instance-of v1, v1, LX2/b;

    .line 89
    .line 90
    if-eqz v1, :cond_7

    .line 91
    .line 92
    invoke-virtual {p4}, Lz0/q;->l()V

    .line 93
    .line 94
    .line 95
    iget-boolean v1, p4, Lz0/q;->S:Z

    .line 96
    .line 97
    if-eqz v1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p4, v0}, Lz0/q;->H(Loi/a;)V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_5
    invoke-virtual {p4}, Lz0/q;->r()V

    .line 104
    .line 105
    .line 106
    :goto_3
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LL0/t;

    .line 111
    .line 112
    const/4 v2, 0x2

    .line 113
    invoke-direct {v1, v2}, LL0/t;-><init>(I)V

    .line 114
    .line 115
    .line 116
    invoke-static {v0, v1, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    new-instance v0, Lb3/k;

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    invoke-direct {v0, v1}, Lb3/k;-><init>(I)V

    .line 123
    .line 124
    .line 125
    invoke-static {p2, v0, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    const/4 v0, 0x6

    .line 129
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {p3, p4, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    const/4 v0, 0x1

    .line 137
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 138
    .line 139
    .line 140
    const/4 v0, 0x0

    .line 141
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 148
    .line 149
    .line 150
    :goto_4
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    if-eqz p4, :cond_6

    .line 155
    .line 156
    new-instance v0, Lb3/l;

    .line 157
    .line 158
    move-wide v1, p0

    .line 159
    move-object v3, p2

    .line 160
    move-object v4, p3

    .line 161
    move v5, p5

    .line 162
    invoke-direct/range {v0 .. v5}, Lb3/l;-><init>(JLg3/a;LH0/h;I)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_6
    return-void

    .line 168
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 169
    .line 170
    .line 171
    const/4 p0, 0x0

    .line 172
    throw p0
.end method
