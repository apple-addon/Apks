.class public final LS1/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    const v0, 0x3145f7ad

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit8 v0, v8, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v8

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v8

    .line 34
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 35
    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const/16 v3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v0, v3

    .line 50
    :cond_3
    move v12, v0

    .line 51
    and-int/lit16 v0, v12, 0x93

    .line 52
    .line 53
    const/4 v13, 0x1

    .line 54
    const/16 v3, 0x92

    .line 55
    .line 56
    const/4 v14, 0x0

    .line 57
    if-eq v0, v3, :cond_4

    .line 58
    .line 59
    move v0, v13

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v0, v14

    .line 62
    :goto_3
    and-int/lit8 v3, v12, 0x1

    .line 63
    .line 64
    invoke-virtual {v9, v3, v0}, Lz0/q;->s(IZ)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_e

    .line 69
    .line 70
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 71
    .line 72
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    move-object v3, v0

    .line 77
    check-cast v3, Landroid/view/View;

    .line 78
    .line 79
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 80
    .line 81
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v5, v0

    .line 86
    check-cast v5, LO1/c;

    .line 87
    .line 88
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 89
    .line 90
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    move-object v4, v0

    .line 95
    check-cast v4, LO1/n;

    .line 96
    .line 97
    invoke-virtual {v9}, Lz0/q;->L()Lz0/q$b;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    invoke-static {v7, v9}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-array v6, v14, [Ljava/lang/Object;

    .line 106
    .line 107
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v14

    .line 111
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 112
    .line 113
    if-ne v14, v11, :cond_5

    .line 114
    .line 115
    sget-object v14, LS1/g;->a:LS1/g;

    .line 116
    .line 117
    invoke-virtual {v9, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    check-cast v14, Loi/a;

    .line 121
    .line 122
    const/16 v10, 0x30

    .line 123
    .line 124
    invoke-static {v6, v14, v9, v10}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    check-cast v6, Ljava/util/UUID;

    .line 129
    .line 130
    invoke-virtual {v9, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    or-int/2addr v10, v14

    .line 139
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    if-nez v10, :cond_6

    .line 144
    .line 145
    if-ne v14, v11, :cond_7

    .line 146
    .line 147
    :cond_6
    move-object v10, v0

    .line 148
    new-instance v0, LS1/J;

    .line 149
    .line 150
    invoke-direct/range {v0 .. v6}, LS1/J;-><init>(Loi/a;LS1/H;Landroid/view/View;LO1/n;LO1/c;Ljava/util/UUID;)V

    .line 151
    .line 152
    .line 153
    new-instance v3, LS1/f;

    .line 154
    .line 155
    invoke-direct {v3, v10}, LS1/f;-><init>(Lz0/t0;)V

    .line 156
    .line 157
    .line 158
    new-instance v5, LH0/h;

    .line 159
    .line 160
    const v6, 0x14ae31cc

    .line 161
    .line 162
    .line 163
    invoke-direct {v5, v6, v3, v13}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 164
    .line 165
    .line 166
    iget-object v3, v0, LS1/J;->g:LS1/G;

    .line 167
    .line 168
    invoke-virtual {v3, v15}, Lp1/a;->setParentCompositionContext(Lz0/x;)V

    .line 169
    .line 170
    .line 171
    iget-object v6, v3, LS1/G;->l:Lz0/C0;

    .line 172
    .line 173
    invoke-virtual {v6, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iput-boolean v13, v3, LS1/G;->L:Z

    .line 177
    .line 178
    invoke-virtual {v3}, Lp1/a;->c()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v9, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    move-object v14, v0

    .line 185
    :cond_7
    check-cast v14, LS1/J;

    .line 186
    .line 187
    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    if-nez v0, :cond_8

    .line 196
    .line 197
    if-ne v3, v11, :cond_9

    .line 198
    .line 199
    :cond_8
    new-instance v3, LS1/b;

    .line 200
    .line 201
    invoke-direct {v3, v14}, LS1/b;-><init>(LS1/J;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_9
    check-cast v3, Loi/l;

    .line 208
    .line 209
    invoke-static {v14, v3, v9}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    and-int/lit8 v3, v12, 0xe

    .line 217
    .line 218
    const/4 v5, 0x4

    .line 219
    if-ne v3, v5, :cond_a

    .line 220
    .line 221
    move v3, v13

    .line 222
    goto :goto_4

    .line 223
    :cond_a
    const/4 v3, 0x0

    .line 224
    :goto_4
    or-int/2addr v0, v3

    .line 225
    and-int/lit8 v3, v12, 0x70

    .line 226
    .line 227
    const/16 v5, 0x20

    .line 228
    .line 229
    if-ne v3, v5, :cond_b

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_b
    const/4 v13, 0x0

    .line 233
    :goto_5
    or-int/2addr v0, v13

    .line 234
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    invoke-virtual {v9, v3}, Lz0/q;->e(I)Z

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    or-int/2addr v0, v3

    .line 243
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-nez v0, :cond_c

    .line 248
    .line 249
    if-ne v3, v11, :cond_d

    .line 250
    .line 251
    :cond_c
    new-instance v3, LS1/c;

    .line 252
    .line 253
    invoke-direct {v3, v14, v1, v2, v4}, LS1/c;-><init>(LS1/J;Loi/a;LS1/H;LO1/n;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_d
    check-cast v3, Loi/a;

    .line 260
    .line 261
    invoke-virtual {v9, v3}, Lz0/q;->D(Loi/a;)V

    .line 262
    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_e
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 266
    .line 267
    .line 268
    :goto_6
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    if-eqz v0, :cond_f

    .line 273
    .line 274
    new-instance v3, LS1/d;

    .line 275
    .line 276
    invoke-direct {v3, v1, v2, v7, v8}, LS1/d;-><init>(Loi/a;LS1/H;LH0/h;I)V

    .line 277
    .line 278
    .line 279
    iput-object v3, v0, Lz0/S0;->d:Loi/p;

    .line 280
    .line 281
    :cond_f
    return-void
.end method

.method public static final b(LO0/i;Loi/p;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x4100086b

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
    if-eq v1, v2, :cond_4

    .line 46
    .line 47
    move v1, v3

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    const/4 v1, 0x0

    .line 50
    :goto_3
    and-int/lit8 v2, v0, 0x1

    .line 51
    .line 52
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_7

    .line 57
    .line 58
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-ne v1, v2, :cond_5

    .line 65
    .line 66
    sget-object v1, LS1/h;->a:LS1/h;

    .line 67
    .line 68
    invoke-virtual {p2, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_5
    check-cast v1, Lm1/a0;

    .line 72
    .line 73
    shr-int/lit8 v2, v0, 0x3

    .line 74
    .line 75
    and-int/lit8 v2, v2, 0xe

    .line 76
    .line 77
    or-int/lit16 v2, v2, 0x180

    .line 78
    .line 79
    shl-int/lit8 v0, v0, 0x3

    .line 80
    .line 81
    and-int/lit8 v0, v0, 0x70

    .line 82
    .line 83
    or-int/2addr v0, v2

    .line 84
    iget-wide v4, p2, Lz0/q;->T:J

    .line 85
    .line 86
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {p0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 104
    .line 105
    shl-int/lit8 v0, v0, 0x6

    .line 106
    .line 107
    and-int/lit16 v0, v0, 0x380

    .line 108
    .line 109
    or-int/lit8 v0, v0, 0x6

    .line 110
    .line 111
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 112
    .line 113
    .line 114
    iget-boolean v7, p2, Lz0/q;->S:Z

    .line 115
    .line 116
    if-eqz v7, :cond_6

    .line 117
    .line 118
    invoke-virtual {p2, v6}, Lz0/q;->H(Loi/a;)V

    .line 119
    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_6
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 123
    .line 124
    .line 125
    :goto_4
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 126
    .line 127
    invoke-static {v1, v6, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 131
    .line 132
    invoke-static {v4, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 140
    .line 141
    invoke-static {p2, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 142
    .line 143
    .line 144
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 145
    .line 146
    invoke-static {p2, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 147
    .line 148
    .line 149
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {v5, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    shr-int/lit8 v0, v0, 0x6

    .line 155
    .line 156
    and-int/lit8 v0, v0, 0xe

    .line 157
    .line 158
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-interface {p1, p2, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 166
    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_7
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 170
    .line 171
    .line 172
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    if-eqz p2, :cond_8

    .line 177
    .line 178
    new-instance v0, LS1/i;

    .line 179
    .line 180
    invoke-direct {v0, p0, p1, p3}, LS1/i;-><init>(LO0/i;Loi/p;I)V

    .line 181
    .line 182
    .line 183
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 184
    .line 185
    :cond_8
    return-void
.end method
