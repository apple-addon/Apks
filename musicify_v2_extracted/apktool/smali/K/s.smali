.class public final LK/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLoi/l;Lz0/n;I)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const v2, 0xcf76ac2

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v8

    .line 10
    and-int/lit8 p3, p4, 0x6

    .line 11
    .line 12
    if-nez p3, :cond_1

    .line 13
    .line 14
    invoke-virtual {v8, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    const/4 p3, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p3, 0x2

    .line 23
    :goto_0
    or-int/2addr p3, p4

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move p3, p4

    .line 26
    :goto_1
    or-int/lit8 v2, p3, 0x30

    .line 27
    .line 28
    and-int/lit16 v3, p4, 0x180

    .line 29
    .line 30
    if-nez v3, :cond_2

    .line 31
    .line 32
    or-int/lit16 v2, p3, 0xb0

    .line 33
    .line 34
    :cond_2
    or-int/lit16 p3, v2, 0xc00

    .line 35
    .line 36
    and-int/lit16 v2, p4, 0x6000

    .line 37
    .line 38
    const/16 v3, 0x4000

    .line 39
    .line 40
    if-nez v2, :cond_4

    .line 41
    .line 42
    invoke-virtual {v8, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    move v2, v3

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/16 v2, 0x2000

    .line 51
    .line 52
    :goto_2
    or-int/2addr p3, v2

    .line 53
    :cond_4
    and-int/lit16 v2, p3, 0x2493

    .line 54
    .line 55
    const/16 v4, 0x2492

    .line 56
    .line 57
    if-eq v2, v4, :cond_5

    .line 58
    .line 59
    move v2, v1

    .line 60
    goto :goto_3

    .line 61
    :cond_5
    move v2, v0

    .line 62
    :goto_3
    and-int/lit8 v4, p3, 0x1

    .line 63
    .line 64
    invoke-virtual {v8, v4, v2}, Lz0/q;->s(IZ)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_10

    .line 69
    .line 70
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 71
    .line 72
    .line 73
    and-int/lit8 v2, p4, 0x1

    .line 74
    .line 75
    if-eqz v2, :cond_7

    .line 76
    .line 77
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 85
    .line 86
    .line 87
    and-int/lit16 p3, p3, -0x381

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    :goto_4
    and-int/lit16 p3, p3, -0x381

    .line 91
    .line 92
    move p1, v1

    .line 93
    :goto_5
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    if-ne v2, v4, :cond_8

    .line 103
    .line 104
    sget-object v2, Lz0/V;->a:Lz0/S;

    .line 105
    .line 106
    invoke-virtual {v8}, Lz0/q;->p()Lei/e;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {v2, v8}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :cond_8
    check-cast v2, LNj/G;

    .line 115
    .line 116
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    if-ne v5, v4, :cond_9

    .line 121
    .line 122
    new-instance v5, LK/m;

    .line 123
    .line 124
    invoke-direct {v5, v2}, LK/A;-><init>(LNj/G;)V

    .line 125
    .line 126
    .line 127
    new-instance v2, Landroid/graphics/Matrix;

    .line 128
    .line 129
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_9
    check-cast v5, LK/m;

    .line 136
    .line 137
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    if-ne v2, v4, :cond_a

    .line 142
    .line 143
    new-instance v2, LK/o;

    .line 144
    .line 145
    invoke-direct {v2, v0}, LK/o;-><init>(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v8, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_a
    check-cast v2, Loi/l;

    .line 152
    .line 153
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    if-ne v6, v4, :cond_b

    .line 158
    .line 159
    new-instance v6, LK/p;

    .line 160
    .line 161
    invoke-direct {v6, v0}, LK/p;-><init>(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_b
    check-cast v6, Loi/l;

    .line 168
    .line 169
    const-wide/16 v9, 0x0

    .line 170
    .line 171
    invoke-virtual {v8, v9, v10}, Lz0/q;->f(J)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    or-int/2addr v7, v9

    .line 180
    const v9, 0xe000

    .line 181
    .line 182
    .line 183
    and-int/2addr v9, p3

    .line 184
    if-ne v9, v3, :cond_c

    .line 185
    .line 186
    move v3, v1

    .line 187
    goto :goto_6

    .line 188
    :cond_c
    move v3, v0

    .line 189
    :goto_6
    or-int/2addr v3, v7

    .line 190
    and-int/lit8 v7, p3, 0x70

    .line 191
    .line 192
    const/16 v9, 0x20

    .line 193
    .line 194
    if-ne v7, v9, :cond_d

    .line 195
    .line 196
    move v0, v1

    .line 197
    :cond_d
    or-int/2addr v0, v3

    .line 198
    const/4 v1, 0x0

    .line 199
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    or-int/2addr v0, v1

    .line 204
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    if-nez v0, :cond_e

    .line 209
    .line 210
    if-ne v1, v4, :cond_f

    .line 211
    .line 212
    :cond_e
    new-instance v1, LK/q;

    .line 213
    .line 214
    invoke-direct {v1, v5, p2, p1}, LK/q;-><init>(LK/m;Loi/l;Z)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_f
    move-object v7, v1

    .line 221
    check-cast v7, Loi/l;

    .line 222
    .line 223
    shl-int/lit8 p3, p3, 0x3

    .line 224
    .line 225
    and-int/lit8 p3, p3, 0x70

    .line 226
    .line 227
    or-int/lit16 v9, p3, 0x186

    .line 228
    .line 229
    const/16 v10, 0x8

    .line 230
    .line 231
    move-object v5, v6

    .line 232
    const/4 v6, 0x0

    .line 233
    move-object v4, p0

    .line 234
    move-object v3, v2

    .line 235
    invoke-static/range {v3 .. v10}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 236
    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_10
    move-object v4, p0

    .line 240
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 241
    .line 242
    .line 243
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    if-eqz p0, :cond_11

    .line 248
    .line 249
    new-instance p3, LK/r;

    .line 250
    .line 251
    invoke-direct {p3, v4, p1, p2, p4}, LK/r;-><init>(LO0/i;ZLoi/l;I)V

    .line 252
    .line 253
    .line 254
    iput-object p3, p0, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_11
    return-void
.end method
