.class public final LVb/u0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;LVb/I;Lz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    const v0, -0x7589b93b

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p4

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    :goto_0
    or-int v0, p5, v0

    .line 24
    .line 25
    move-object/from16 v2, p1

    .line 26
    .line 27
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v0, v4

    .line 39
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    const/16 v4, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v4

    .line 51
    or-int/lit16 v0, v0, 0x400

    .line 52
    .line 53
    and-int/lit16 v4, v0, 0x493

    .line 54
    .line 55
    const/16 v5, 0x492

    .line 56
    .line 57
    if-ne v4, v5, :cond_4

    .line 58
    .line 59
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    move-object/from16 v4, p3

    .line 70
    .line 71
    goto/16 :goto_7

    .line 72
    .line 73
    :cond_4
    :goto_3
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 74
    .line 75
    .line 76
    and-int/lit8 v4, p5, 0x1

    .line 77
    .line 78
    if-eqz v4, :cond_6

    .line 79
    .line 80
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_5

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 88
    .line 89
    .line 90
    and-int/lit16 v0, v0, -0x1c01

    .line 91
    .line 92
    move v10, v0

    .line 93
    move-object/from16 v0, p3

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_6
    :goto_4
    invoke-static {v7}, LVb/J;->a(Lz0/n;)LVb/I;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    and-int/lit16 v0, v0, -0x1c01

    .line 101
    .line 102
    move v10, v0

    .line 103
    move-object v0, v4

    .line 104
    :goto_5
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 105
    .line 106
    .line 107
    invoke-static {v2}, Lc9/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    sget-object v11, LO0/c$a;->n:LO0/e$a;

    .line 112
    .line 113
    sget-object v5, LS/e;->c:LS/e$l;

    .line 114
    .line 115
    const/16 v6, 0x30

    .line 116
    .line 117
    invoke-static {v5, v11, v7, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    iget-wide v8, v7, Lz0/q;->T:J

    .line 122
    .line 123
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 136
    .line 137
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 141
    .line 142
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 143
    .line 144
    .line 145
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 146
    .line 147
    if-eqz v13, :cond_7

    .line 148
    .line 149
    invoke-virtual {v7, v12}, Lz0/q;->H(Loi/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_7
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 154
    .line 155
    .line 156
    :goto_6
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 157
    .line 158
    invoke-static {v5, v12, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 162
    .line 163
    invoke-static {v8, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 171
    .line 172
    invoke-static {v7, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 173
    .line 174
    .line 175
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 176
    .line 177
    invoke-static {v7, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 178
    .line 179
    .line 180
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 181
    .line 182
    invoke-static {v9, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 186
    .line 187
    const/high16 v5, 0x3f800000    # 1.0f

    .line 188
    .line 189
    invoke-static {v12, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    new-instance v6, LVb/t0;

    .line 194
    .line 195
    const/4 v8, 0x0

    .line 196
    invoke-direct {v6, v4, v8, v3}, LVb/t0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    const v4, -0x3cad4e87

    .line 200
    .line 201
    .line 202
    const/4 v13, 0x1

    .line 203
    invoke-static {v4, v13, v6, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    const/4 v9, 0x6

    .line 208
    move-object v4, v5

    .line 209
    const/4 v5, 0x0

    .line 210
    const/16 v8, 0xc06

    .line 211
    .line 212
    invoke-static/range {v4 .. v9}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 213
    .line 214
    .line 215
    sget v4, LVb/v0;->a:F

    .line 216
    .line 217
    invoke-static {v12, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-static {v4, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 225
    .line 226
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    check-cast v4, Lbc/g;

    .line 231
    .line 232
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 233
    .line 234
    invoke-virtual {v4, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 235
    .line 236
    .line 237
    move-result-object v24

    .line 238
    move-object/from16 v25, v7

    .line 239
    .line 240
    iget-wide v6, v0, LVb/I;->a:J

    .line 241
    .line 242
    new-instance v5, LS/e0;

    .line 243
    .line 244
    invoke-direct {v5, v11}, LS/e0;-><init>(LO0/e$a;)V

    .line 245
    .line 246
    .line 247
    shr-int/lit8 v4, v10, 0x3

    .line 248
    .line 249
    and-int/lit8 v26, v4, 0xe

    .line 250
    .line 251
    const/16 v22, 0x0

    .line 252
    .line 253
    const/16 v23, 0x0

    .line 254
    .line 255
    const-wide/16 v8, 0x0

    .line 256
    .line 257
    const/4 v10, 0x0

    .line 258
    const/4 v11, 0x0

    .line 259
    const/4 v12, 0x0

    .line 260
    move v4, v13

    .line 261
    const-wide/16 v13, 0x0

    .line 262
    .line 263
    const/4 v15, 0x0

    .line 264
    const/16 v16, 0x0

    .line 265
    .line 266
    const-wide/16 v17, 0x0

    .line 267
    .line 268
    const/16 v19, 0x0

    .line 269
    .line 270
    const/16 v20, 0x0

    .line 271
    .line 272
    const/16 v21, 0x1

    .line 273
    .line 274
    const/16 v27, 0x6000

    .line 275
    .line 276
    const v28, 0x1bff8

    .line 277
    .line 278
    .line 279
    move/from16 v29, v4

    .line 280
    .line 281
    move-object v4, v2

    .line 282
    move/from16 v2, v29

    .line 283
    .line 284
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 285
    .line 286
    .line 287
    move-object/from16 v7, v25

    .line 288
    .line 289
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 290
    .line 291
    .line 292
    move-object v4, v0

    .line 293
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    if-eqz v6, :cond_8

    .line 298
    .line 299
    new-instance v0, LVb/s0;

    .line 300
    .line 301
    move-object/from16 v2, p1

    .line 302
    .line 303
    move/from16 v5, p5

    .line 304
    .line 305
    invoke-direct/range {v0 .. v5}, LVb/s0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;LVb/I;I)V

    .line 306
    .line 307
    .line 308
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 309
    .line 310
    :cond_8
    return-void
.end method
