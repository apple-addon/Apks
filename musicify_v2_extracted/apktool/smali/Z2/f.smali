.class public final LZ2/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V
    .locals 3

    .line 1
    const v0, -0x2695d401

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p3

    .line 18
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, v0, 0x13

    .line 31
    .line 32
    const/16 v2, 0x12

    .line 33
    .line 34
    if-ne v1, v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_2
    and-int/lit8 v1, v0, 0xe

    .line 48
    .line 49
    or-int/lit16 v1, v1, 0xc30

    .line 50
    .line 51
    shl-int/lit8 v0, v0, 0x3

    .line 52
    .line 53
    and-int/lit16 v0, v0, 0x380

    .line 54
    .line 55
    or-int/2addr v0, v1

    .line 56
    invoke-static {p0, p1, p2, v0}, LZ2/f;->b(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V

    .line 57
    .line 58
    .line 59
    :goto_3
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-eqz p2, :cond_4

    .line 64
    .line 65
    new-instance v0, LZ2/d;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-direct {v0, p3, v1, p0, p1}, LZ2/d;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 72
    .line 73
    :cond_4
    return-void
.end method

.method public static final b(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V
    .locals 7

    .line 1
    sget-object v0, LZ2/C;->a:LH0/h;

    .line 2
    .line 3
    const v1, 0x2ed2a07b

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    and-int/lit8 v1, p3, 0x6

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x2

    .line 23
    :goto_0
    or-int/2addr v1, p3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, p3

    .line 26
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 27
    .line 28
    const/4 v3, -0x1

    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p2, v3}, Lz0/q;->e(I)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    const/16 v2, 0x20

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/16 v2, 0x10

    .line 41
    .line 42
    :goto_2
    or-int/2addr v1, v2

    .line 43
    :cond_3
    and-int/lit16 v2, p3, 0x180

    .line 44
    .line 45
    if-nez v2, :cond_5

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    const/16 v2, 0x100

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    const/16 v2, 0x80

    .line 57
    .line 58
    :goto_3
    or-int/2addr v1, v2

    .line 59
    :cond_5
    and-int/lit16 v2, p3, 0xc00

    .line 60
    .line 61
    if-nez v2, :cond_7

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_6

    .line 68
    .line 69
    const/16 v2, 0x800

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_6
    const/16 v2, 0x400

    .line 73
    .line 74
    :goto_4
    or-int/2addr v1, v2

    .line 75
    :cond_7
    and-int/lit16 v2, v1, 0x493

    .line 76
    .line 77
    const/16 v4, 0x492

    .line 78
    .line 79
    if-ne v2, v4, :cond_9

    .line 80
    .line 81
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_8

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_8
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_7

    .line 92
    .line 93
    :cond_9
    :goto_5
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 98
    .line 99
    if-ne v2, v4, :cond_a

    .line 100
    .line 101
    sget-object v2, LZ2/e;->a:LZ2/e;

    .line 102
    .line 103
    invoke-virtual {p2, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_a
    check-cast v2, Lvi/g;

    .line 107
    .line 108
    check-cast v2, Loi/a;

    .line 109
    .line 110
    shr-int/lit8 v1, v1, 0x3

    .line 111
    .line 112
    and-int/lit16 v1, v1, 0x380

    .line 113
    .line 114
    const/4 v4, 0x6

    .line 115
    or-int/2addr v1, v4

    .line 116
    const v5, -0x28c122f7

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, v5}, Lz0/q;->z(I)V

    .line 120
    .line 121
    .line 122
    and-int/lit16 v1, v1, 0x380

    .line 123
    .line 124
    or-int/2addr v1, v4

    .line 125
    const v5, -0x20ad3f64

    .line 126
    .line 127
    .line 128
    invoke-virtual {p2, v5}, Lz0/q;->z(I)V

    .line 129
    .line 130
    .line 131
    iget-object v5, p2, Lz0/q;->a:Lp/b;

    .line 132
    .line 133
    instance-of v5, v5, LX2/b;

    .line 134
    .line 135
    if-eqz v5, :cond_f

    .line 136
    .line 137
    invoke-virtual {p2}, Lz0/q;->l()V

    .line 138
    .line 139
    .line 140
    iget-boolean v5, p2, Lz0/q;->S:Z

    .line 141
    .line 142
    if-eqz v5, :cond_b

    .line 143
    .line 144
    invoke-virtual {p2, v2}, Lz0/q;->H(Loi/a;)V

    .line 145
    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_b
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 149
    .line 150
    .line 151
    :goto_6
    new-instance v2, LNj/x;

    .line 152
    .line 153
    const/4 v5, 0x1

    .line 154
    invoke-direct {v2, v5}, LNj/x;-><init>(I)V

    .line 155
    .line 156
    .line 157
    invoke-static {p0, v2, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    new-instance v2, LZ2/b;

    .line 161
    .line 162
    invoke-direct {v2}, LZ2/b;-><init>()V

    .line 163
    .line 164
    .line 165
    iget-boolean v5, p2, Lz0/q;->S:Z

    .line 166
    .line 167
    if-nez v5, :cond_c

    .line 168
    .line 169
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-nez v5, :cond_d

    .line 182
    .line 183
    :cond_c
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {p2, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {p2, v3, v2}, Lz0/q;->a(Ljava/lang/Object;Loi/p;)V

    .line 195
    .line 196
    .line 197
    :cond_d
    new-instance v2, LNj/z;

    .line 198
    .line 199
    const/4 v3, 0x2

    .line 200
    const/4 v5, 0x0

    .line 201
    invoke-direct {v2, v3, v5}, LNj/z;-><init>(IB)V

    .line 202
    .line 203
    .line 204
    invoke-static {p1, v2, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 205
    .line 206
    .line 207
    shr-int/2addr v1, v4

    .line 208
    and-int/lit8 v1, v1, 0xe

    .line 209
    .line 210
    const/4 v2, 0x1

    .line 211
    const/4 v3, 0x0

    .line 212
    invoke-static {v1, v0, p2, v2, v3}, LG4/c;->e(ILH0/h;Lz0/q;ZZ)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 216
    .line 217
    .line 218
    :goto_7
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    if-eqz p2, :cond_e

    .line 223
    .line 224
    new-instance v0, LZ2/c;

    .line 225
    .line 226
    const/4 v1, 0x0

    .line 227
    invoke-direct {v0, p3, v1, p0, p1}, LZ2/c;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 231
    .line 232
    :cond_e
    return-void

    .line 233
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 234
    .line 235
    .line 236
    const/4 p0, 0x0

    .line 237
    throw p0
.end method
