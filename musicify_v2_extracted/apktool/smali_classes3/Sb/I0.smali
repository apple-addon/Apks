.class public final LSb/I0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZIILz0/n;I)V
    .locals 18

    .line 1
    const v0, -0x7a50826d

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p4

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v6

    .line 10
    move/from16 v0, p1

    .line 11
    .line 12
    invoke-virtual {v6, v0}, Lz0/q;->c(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/16 v1, 0x20

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v1, 0x10

    .line 22
    .line 23
    :goto_0
    or-int v1, p5, v1

    .line 24
    .line 25
    or-int/lit16 v9, v1, 0xd80

    .line 26
    .line 27
    and-int/lit16 v1, v9, 0x493

    .line 28
    .line 29
    const/16 v2, 0x492

    .line 30
    .line 31
    if-ne v1, v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    move-object/from16 v10, p0

    .line 44
    .line 45
    move/from16 v3, p2

    .line 46
    .line 47
    move/from16 v4, p3

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_2
    :goto_1
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-wide v2, v6, Lz0/q;->T:J

    .line 59
    .line 60
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    move-object/from16 v10, p0

    .line 69
    .line 70
    invoke-static {v10, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 75
    .line 76
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 80
    .line 81
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 82
    .line 83
    .line 84
    iget-boolean v7, v6, Lz0/q;->S:Z

    .line 85
    .line 86
    if-eqz v7, :cond_3

    .line 87
    .line 88
    invoke-virtual {v6, v5}, Lz0/q;->H(Loi/a;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 93
    .line 94
    .line 95
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 96
    .line 97
    invoke-static {v1, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 101
    .line 102
    invoke-static {v3, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 110
    .line 111
    invoke-static {v6, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 112
    .line 113
    .line 114
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 115
    .line 116
    invoke-static {v6, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 117
    .line 118
    .line 119
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 120
    .line 121
    invoke-static {v4, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    const/16 v1, 0x36

    .line 125
    .line 126
    const v11, 0x7f080649

    .line 127
    .line 128
    .line 129
    invoke-static {v11, v6, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 134
    .line 135
    invoke-virtual {v6, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Lbc/a;

    .line 140
    .line 141
    iget-wide v4, v2, Lbc/a;->C:J

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    const/4 v3, 0x0

    .line 145
    const/16 v7, 0x30

    .line 146
    .line 147
    const/4 v8, 0x4

    .line 148
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 149
    .line 150
    .line 151
    const/16 v1, 0xd

    .line 152
    .line 153
    invoke-static {v1}, LH/p0;->d(I)LH/N0;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    const/4 v4, 0x3

    .line 158
    invoke-static {v3, v4}, LH/p0;->e(LI/E;I)LH/N0;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-virtual {v2, v5}, LH/M0;->b(LH/M0;)LH/N0;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 167
    .line 168
    const/4 v7, 0x1

    .line 169
    int-to-long v12, v7

    .line 170
    const/16 v8, 0x20

    .line 171
    .line 172
    shl-long v14, v12, v8

    .line 173
    .line 174
    const-wide v16, 0xffffffffL

    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    and-long v12, v12, v16

    .line 180
    .line 181
    or-long/2addr v12, v14

    .line 182
    new-instance v8, LO1/l;

    .line 183
    .line 184
    invoke-direct {v8, v12, v13}, LO1/l;-><init>(J)V

    .line 185
    .line 186
    .line 187
    const/4 v12, 0x0

    .line 188
    const/high16 v13, 0x43c80000    # 400.0f

    .line 189
    .line 190
    invoke-static {v12, v13, v8, v7}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    and-int/lit8 v1, v1, 0x2

    .line 195
    .line 196
    if-eqz v1, :cond_4

    .line 197
    .line 198
    sget-object v5, LO0/c$a;->i:LO0/e;

    .line 199
    .line 200
    :cond_4
    sget-object v1, LH/E0;->a:LH/E0;

    .line 201
    .line 202
    invoke-static {v7, v5, v1}, LH/p0;->j(LI/E;LO0/c;Loi/l;)LH/P0;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-static {v3, v4}, LH/p0;->f(LI/E;I)LH/P0;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-virtual {v1, v3}, LH/O0;->b(LH/O0;)LH/P0;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    new-instance v3, LSb/H0;

    .line 215
    .line 216
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 217
    .line 218
    .line 219
    const v5, -0x112c1c0b

    .line 220
    .line 221
    .line 222
    const/4 v12, 0x1

    .line 223
    invoke-static {v5, v12, v3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    shr-int/lit8 v4, v9, 0x3

    .line 228
    .line 229
    and-int/lit8 v4, v4, 0xe

    .line 230
    .line 231
    const v5, 0x30d80

    .line 232
    .line 233
    .line 234
    or-int v8, v4, v5

    .line 235
    .line 236
    move-object v7, v6

    .line 237
    move-object v6, v3

    .line 238
    move-object v3, v2

    .line 239
    const/4 v2, 0x0

    .line 240
    const/4 v5, 0x0

    .line 241
    const/16 v9, 0x12

    .line 242
    .line 243
    move-object v4, v1

    .line 244
    move v1, v0

    .line 245
    invoke-static/range {v1 .. v9}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 246
    .line 247
    .line 248
    move-object v6, v7

    .line 249
    invoke-virtual {v6, v12}, Lz0/q;->Y(Z)V

    .line 250
    .line 251
    .line 252
    const v0, 0x7f0804ed

    .line 253
    .line 254
    .line 255
    move v3, v0

    .line 256
    move v4, v11

    .line 257
    :goto_3
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    if-eqz v6, :cond_5

    .line 262
    .line 263
    new-instance v0, LSb/G0;

    .line 264
    .line 265
    move/from16 v2, p1

    .line 266
    .line 267
    move/from16 v5, p5

    .line 268
    .line 269
    move-object v1, v10

    .line 270
    invoke-direct/range {v0 .. v5}, LSb/G0;-><init>(LO0/i;ZIII)V

    .line 271
    .line 272
    .line 273
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 274
    .line 275
    :cond_5
    return-void
.end method
