.class public final Lg3/y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX2/s;IILH0/h;Lz0/n;II)V
    .locals 9

    .line 1
    const v0, -0x4801b7a6

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v0, p6, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v1, p5, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x2

    .line 24
    :goto_0
    or-int/2addr v1, p5

    .line 25
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    or-int/lit8 v1, v1, 0x30

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    invoke-virtual {p4, p1}, Lz0/q;->e(I)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/16 v3, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v1, v3

    .line 44
    :goto_3
    and-int/lit8 v3, p6, 0x4

    .line 45
    .line 46
    if-eqz v3, :cond_4

    .line 47
    .line 48
    or-int/lit16 v1, v1, 0x180

    .line 49
    .line 50
    goto :goto_5

    .line 51
    :cond_4
    invoke-virtual {p4, p2}, Lz0/q;->e(I)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_5

    .line 56
    .line 57
    const/16 v4, 0x100

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    const/16 v4, 0x80

    .line 61
    .line 62
    :goto_4
    or-int/2addr v1, v4

    .line 63
    :goto_5
    and-int/lit16 v1, v1, 0x493

    .line 64
    .line 65
    const/16 v4, 0x492

    .line 66
    .line 67
    if-ne v1, v4, :cond_7

    .line 68
    .line 69
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-nez v1, :cond_6

    .line 74
    .line 75
    goto :goto_7

    .line 76
    :cond_6
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    :goto_6
    move-object v3, p0

    .line 80
    move v4, p1

    .line 81
    move v5, p2

    .line 82
    goto/16 :goto_9

    .line 83
    .line 84
    :cond_7
    :goto_7
    if-eqz v0, :cond_8

    .line 85
    .line 86
    sget-object p0, LX2/s$a;->a:LX2/s$a;

    .line 87
    .line 88
    :cond_8
    const/4 v0, 0x0

    .line 89
    if-eqz v2, :cond_9

    .line 90
    .line 91
    move p1, v0

    .line 92
    :cond_9
    if-eqz v3, :cond_a

    .line 93
    .line 94
    move p2, v0

    .line 95
    :cond_a
    const v1, 0x6e3c21fe

    .line 96
    .line 97
    .line 98
    invoke-virtual {p4, v1}, Lz0/q;->z(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    if-ne v1, v2, :cond_b

    .line 108
    .line 109
    sget-object v1, Lg3/x;->a:Lg3/x;

    .line 110
    .line 111
    invoke-virtual {p4, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_b
    check-cast v1, Lvi/g;

    .line 115
    .line 116
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 117
    .line 118
    .line 119
    check-cast v1, Loi/a;

    .line 120
    .line 121
    const v2, -0x28c122f7

    .line 122
    .line 123
    .line 124
    invoke-virtual {p4, v2}, Lz0/q;->z(I)V

    .line 125
    .line 126
    .line 127
    const v2, -0x20ad3f64

    .line 128
    .line 129
    .line 130
    invoke-virtual {p4, v2}, Lz0/q;->z(I)V

    .line 131
    .line 132
    .line 133
    iget-object v2, p4, Lz0/q;->a:Lp/b;

    .line 134
    .line 135
    instance-of v2, v2, LX2/b;

    .line 136
    .line 137
    if-eqz v2, :cond_e

    .line 138
    .line 139
    invoke-virtual {p4}, Lz0/q;->l()V

    .line 140
    .line 141
    .line 142
    iget-boolean v2, p4, Lz0/q;->S:Z

    .line 143
    .line 144
    if-eqz v2, :cond_c

    .line 145
    .line 146
    invoke-virtual {p4, v1}, Lz0/q;->H(Loi/a;)V

    .line 147
    .line 148
    .line 149
    goto :goto_8

    .line 150
    :cond_c
    invoke-virtual {p4}, Lz0/q;->r()V

    .line 151
    .line 152
    .line 153
    :goto_8
    new-instance v1, Lb3/k;

    .line 154
    .line 155
    const/4 v2, 0x1

    .line 156
    invoke-direct {v1, v2}, Lb3/k;-><init>(I)V

    .line 157
    .line 158
    .line 159
    invoke-static {p0, v1, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    new-instance v1, Lg3/a$b;

    .line 163
    .line 164
    invoke-direct {v1, p2}, Lg3/a$b;-><init>(I)V

    .line 165
    .line 166
    .line 167
    new-instance v2, Lg3/v;

    .line 168
    .line 169
    const/4 v3, 0x0

    .line 170
    invoke-direct {v2, v3}, Lg3/v;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v1, v2, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 174
    .line 175
    .line 176
    new-instance v1, Lg3/a$a;

    .line 177
    .line 178
    invoke-direct {v1, p1}, Lg3/a$a;-><init>(I)V

    .line 179
    .line 180
    .line 181
    new-instance v2, Lb3/m;

    .line 182
    .line 183
    const/4 v3, 0x1

    .line 184
    invoke-direct {v2, v3}, Lb3/m;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-static {v1, v2, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    sget-object v1, Lg3/A;->a:Lg3/A;

    .line 191
    .line 192
    const/16 v2, 0x36

    .line 193
    .line 194
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {p3, v1, p4, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    const/4 v1, 0x1

    .line 202
    invoke-virtual {p4, v1}, Lz0/q;->Y(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_6

    .line 212
    .line 213
    :goto_9
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    if-eqz p0, :cond_d

    .line 218
    .line 219
    new-instance v2, Lg3/w;

    .line 220
    .line 221
    move-object v6, p3

    .line 222
    move v7, p5

    .line 223
    move v8, p6

    .line 224
    invoke-direct/range {v2 .. v8}, Lg3/w;-><init>(LX2/s;IILH0/h;II)V

    .line 225
    .line 226
    .line 227
    iput-object v2, p0, Lz0/S0;->d:Loi/p;

    .line 228
    .line 229
    :cond_d
    return-void

    .line 230
    :cond_e
    invoke-static {}, LNj/K;->g()V

    .line 231
    .line 232
    .line 233
    const/4 p0, 0x0

    .line 234
    throw p0
.end method
