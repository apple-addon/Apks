.class public final Ll3/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V
    .locals 9

    .line 1
    const v0, -0xb7f9811

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, p6, 0x2

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    or-int/lit8 v0, v0, 0x30

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    and-int/lit8 v2, p5, 0x30

    .line 26
    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v2

    .line 41
    :cond_3
    :goto_2
    invoke-virtual {p4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    const/16 v2, 0x100

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    const/16 v2, 0x80

    .line 51
    .line 52
    :goto_3
    or-int/2addr v0, v2

    .line 53
    and-int/lit8 v2, p6, 0x8

    .line 54
    .line 55
    if-eqz v2, :cond_5

    .line 56
    .line 57
    or-int/lit16 v0, v0, 0xc00

    .line 58
    .line 59
    goto :goto_5

    .line 60
    :cond_5
    and-int/lit16 v3, p5, 0xc00

    .line 61
    .line 62
    if-nez v3, :cond_7

    .line 63
    .line 64
    invoke-virtual {p4, p3}, Lz0/q;->e(I)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_6

    .line 69
    .line 70
    const/16 v3, 0x800

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_6
    const/16 v3, 0x400

    .line 74
    .line 75
    :goto_4
    or-int/2addr v0, v3

    .line 76
    :cond_7
    :goto_5
    and-int/lit16 v0, v0, 0x493

    .line 77
    .line 78
    const/16 v3, 0x492

    .line 79
    .line 80
    if-ne v0, v3, :cond_9

    .line 81
    .line 82
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_8

    .line 87
    .line 88
    goto :goto_7

    .line 89
    :cond_8
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    :goto_6
    move-object v4, p1

    .line 93
    move v6, p3

    .line 94
    goto/16 :goto_b

    .line 95
    .line 96
    :cond_9
    :goto_7
    invoke-virtual {p4}, Lz0/q;->z0()V

    .line 97
    .line 98
    .line 99
    and-int/lit8 v0, p5, 0x1

    .line 100
    .line 101
    if-eqz v0, :cond_b

    .line 102
    .line 103
    invoke-virtual {p4}, Lz0/q;->g0()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_a

    .line 108
    .line 109
    goto :goto_8

    .line 110
    :cond_a
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    goto :goto_9

    .line 114
    :cond_b
    :goto_8
    if-eqz v1, :cond_c

    .line 115
    .line 116
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 117
    .line 118
    :cond_c
    if-eqz v2, :cond_d

    .line 119
    .line 120
    const p3, 0x7fffffff

    .line 121
    .line 122
    .line 123
    :cond_d
    :goto_9
    invoke-virtual {p4}, Lz0/q;->Z()V

    .line 124
    .line 125
    .line 126
    const v0, 0x6e3c21fe

    .line 127
    .line 128
    .line 129
    invoke-virtual {p4, v0}, Lz0/q;->z(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-ne v0, v1, :cond_e

    .line 139
    .line 140
    sget-object v0, Ll3/e$a;->a:Ll3/e$a;

    .line 141
    .line 142
    invoke-virtual {p4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_e
    check-cast v0, Lvi/g;

    .line 146
    .line 147
    const/4 v1, 0x0

    .line 148
    invoke-virtual {p4, v1}, Lz0/q;->Y(Z)V

    .line 149
    .line 150
    .line 151
    check-cast v0, Loi/a;

    .line 152
    .line 153
    const v2, -0x428332f6

    .line 154
    .line 155
    .line 156
    invoke-virtual {p4, v2}, Lz0/q;->z(I)V

    .line 157
    .line 158
    .line 159
    const v2, 0x7076b8d0

    .line 160
    .line 161
    .line 162
    invoke-virtual {p4, v2}, Lz0/q;->z(I)V

    .line 163
    .line 164
    .line 165
    iget-object v2, p4, Lz0/q;->a:Lp/b;

    .line 166
    .line 167
    instance-of v2, v2, LX2/b;

    .line 168
    .line 169
    if-eqz v2, :cond_13

    .line 170
    .line 171
    invoke-virtual {p4}, Lz0/q;->l()V

    .line 172
    .line 173
    .line 174
    iget-boolean v2, p4, Lz0/q;->S:Z

    .line 175
    .line 176
    if-eqz v2, :cond_f

    .line 177
    .line 178
    new-instance v2, LX2/t;

    .line 179
    .line 180
    invoke-direct {v2, v0}, LX2/t;-><init>(Loi/a;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p4, v2}, Lz0/q;->H(Loi/a;)V

    .line 184
    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_f
    invoke-virtual {p4}, Lz0/q;->r()V

    .line 188
    .line 189
    .line 190
    :goto_a
    new-instance v0, LQj/s;

    .line 191
    .line 192
    const/4 v2, 0x2

    .line 193
    invoke-direct {v0, v2}, LQj/s;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-static {p0, v0, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    new-instance v0, LL0/c;

    .line 200
    .line 201
    const/4 v2, 0x1

    .line 202
    invoke-direct {v0, v2}, LL0/c;-><init>(I)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1, v0, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 206
    .line 207
    .line 208
    new-instance v0, LW/t0;

    .line 209
    .line 210
    const/4 v2, 0x1

    .line 211
    invoke-direct {v0, v2}, LW/t0;-><init>(I)V

    .line 212
    .line 213
    .line 214
    invoke-static {p2, v0, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    new-instance v0, LK/o1;

    .line 218
    .line 219
    const/4 v2, 0x1

    .line 220
    invoke-direct {v0, v2}, LK/o1;-><init>(I)V

    .line 221
    .line 222
    .line 223
    iget-boolean v2, p4, Lz0/q;->S:Z

    .line 224
    .line 225
    if-nez v2, :cond_10

    .line 226
    .line 227
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    if-nez v2, :cond_11

    .line 240
    .line 241
    :cond_10
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {p4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {p4, v2, v0}, Lz0/q;->a(Ljava/lang/Object;Loi/p;)V

    .line 253
    .line 254
    .line 255
    :cond_11
    const/4 v0, 0x1

    .line 256
    invoke-static {p4, v0, v1, v1}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_6

    .line 260
    .line 261
    :goto_b
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    if-eqz p1, :cond_12

    .line 266
    .line 267
    new-instance v2, Ll3/d;

    .line 268
    .line 269
    move-object v3, p0

    .line 270
    move-object v5, p2

    .line 271
    move v7, p5

    .line 272
    move v8, p6

    .line 273
    invoke-direct/range {v2 .. v8}, Ll3/d;-><init>(Ljava/lang/String;LX2/s;Ll3/f;III)V

    .line 274
    .line 275
    .line 276
    iput-object v2, p1, Lz0/S0;->d:Loi/p;

    .line 277
    .line 278
    :cond_12
    return-void

    .line 279
    :cond_13
    invoke-static {}, LNj/K;->g()V

    .line 280
    .line 281
    .line 282
    const/4 p0, 0x0

    .line 283
    throw p0
.end method
