.class public final LSb/z3;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/z3$a;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;JLz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x57a727ce

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v0, p4, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p1, p2}, Lz0/q;->f(J)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p3, v0

    .line 40
    :cond_3
    and-int/lit8 v0, p3, 0x13

    .line 41
    .line 42
    const/16 v1, 0x12

    .line 43
    .line 44
    if-ne v0, v1, :cond_5

    .line 45
    .line 46
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    move-object v3, p0

    .line 57
    move-wide v4, p1

    .line 58
    goto :goto_4

    .line 59
    :cond_5
    :goto_3
    const v0, 0x7f080680

    .line 60
    .line 61
    .line 62
    const/16 v1, 0x36

    .line 63
    .line 64
    invoke-static {v0, v6, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    shl-int/lit8 p3, p3, 0x6

    .line 69
    .line 70
    and-int/lit16 v0, p3, 0x380

    .line 71
    .line 72
    or-int/lit8 v0, v0, 0x30

    .line 73
    .line 74
    and-int/lit16 p3, p3, 0x1c00

    .line 75
    .line 76
    or-int v7, v0, p3

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v2, 0x0

    .line 80
    move-object v3, p0

    .line 81
    move-wide v4, p1

    .line 82
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 83
    .line 84
    .line 85
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p0, :cond_6

    .line 90
    .line 91
    new-instance p1, LSb/y3;

    .line 92
    .line 93
    invoke-direct {p1, v3, v4, v5, p4}, LSb/y3;-><init>(LO0/i;JI)V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 97
    .line 98
    :cond_6
    return-void
.end method

.method public static final b(LO0/i;JLz0/n;I)V
    .locals 9

    .line 1
    const v0, -0x26885899

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v0, p4, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p1, p2}, Lz0/q;->f(J)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p3, v0

    .line 40
    :cond_3
    and-int/lit8 v0, p3, 0x13

    .line 41
    .line 42
    const/16 v1, 0x12

    .line 43
    .line 44
    if-ne v0, v1, :cond_5

    .line 45
    .line 46
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    move-object v3, p0

    .line 57
    move-wide v4, p1

    .line 58
    goto :goto_4

    .line 59
    :cond_5
    :goto_3
    const v0, 0x7f080642

    .line 60
    .line 61
    .line 62
    const/16 v1, 0x36

    .line 63
    .line 64
    invoke-static {v0, v6, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    shl-int/lit8 p3, p3, 0x6

    .line 69
    .line 70
    and-int/lit16 v0, p3, 0x380

    .line 71
    .line 72
    or-int/lit8 v0, v0, 0x30

    .line 73
    .line 74
    and-int/lit16 p3, p3, 0x1c00

    .line 75
    .line 76
    or-int v7, v0, p3

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v2, 0x0

    .line 80
    move-object v3, p0

    .line 81
    move-wide v4, p1

    .line 82
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 83
    .line 84
    .line 85
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p0, :cond_6

    .line 90
    .line 91
    new-instance p1, LSb/x3;

    .line 92
    .line 93
    invoke-direct {p1, v3, v4, v5, p4}, LSb/x3;-><init>(LO0/i;JI)V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 97
    .line 98
    :cond_6
    return-void
.end method

.method public static final c(LO0/i;LO0/i;LSb/A3;JJLz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    const-string v0, "spacerIcon"

    .line 4
    .line 5
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v0, -0x2eba7801

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p7

    .line 12
    .line 13
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    and-int/lit8 v1, p9, 0x1

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    or-int/lit8 v4, p8, 0x6

    .line 23
    .line 24
    move v5, v4

    .line 25
    move-object/from16 v4, p0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move-object/from16 v4, p0

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    const/4 v5, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v5, v2

    .line 39
    :goto_0
    or-int v5, p8, v5

    .line 40
    .line 41
    :goto_1
    or-int/lit8 v5, v5, 0x30

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_2

    .line 48
    .line 49
    const/16 v6, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v6, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v5, v6

    .line 55
    and-int/lit8 v6, p9, 0x8

    .line 56
    .line 57
    if-nez v6, :cond_3

    .line 58
    .line 59
    move-wide/from16 v6, p3

    .line 60
    .line 61
    invoke-virtual {v0, v6, v7}, Lz0/q;->f(J)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    const/16 v8, 0x800

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-wide/from16 v6, p3

    .line 71
    .line 72
    :cond_4
    const/16 v8, 0x400

    .line 73
    .line 74
    :goto_3
    or-int/2addr v5, v8

    .line 75
    and-int/lit8 v8, p9, 0x10

    .line 76
    .line 77
    if-nez v8, :cond_5

    .line 78
    .line 79
    move-wide/from16 v8, p5

    .line 80
    .line 81
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_6

    .line 86
    .line 87
    const/16 v10, 0x4000

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_5
    move-wide/from16 v8, p5

    .line 91
    .line 92
    :cond_6
    const/16 v10, 0x2000

    .line 93
    .line 94
    :goto_4
    or-int/2addr v5, v10

    .line 95
    and-int/lit16 v10, v5, 0x2493

    .line 96
    .line 97
    const/16 v11, 0x2492

    .line 98
    .line 99
    if-ne v10, v11, :cond_8

    .line 100
    .line 101
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    if-nez v10, :cond_7

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_7
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 109
    .line 110
    .line 111
    move-object/from16 v2, p1

    .line 112
    .line 113
    :goto_5
    move-object v1, v4

    .line 114
    move-wide v4, v6

    .line 115
    move-wide v6, v8

    .line 116
    goto/16 :goto_b

    .line 117
    .line 118
    :cond_8
    :goto_6
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 119
    .line 120
    .line 121
    and-int/lit8 v10, p8, 0x1

    .line 122
    .line 123
    const v11, -0xe001

    .line 124
    .line 125
    .line 126
    if-eqz v10, :cond_c

    .line 127
    .line 128
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    if-eqz v10, :cond_9

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    and-int/lit8 v1, p9, 0x8

    .line 139
    .line 140
    if-eqz v1, :cond_a

    .line 141
    .line 142
    and-int/lit16 v5, v5, -0x1c01

    .line 143
    .line 144
    :cond_a
    and-int/lit8 v1, p9, 0x10

    .line 145
    .line 146
    if-eqz v1, :cond_b

    .line 147
    .line 148
    and-int/2addr v5, v11

    .line 149
    :cond_b
    move-object/from16 v1, p1

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_c
    :goto_7
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 153
    .line 154
    if-eqz v1, :cond_d

    .line 155
    .line 156
    move-object v4, v10

    .line 157
    :cond_d
    sget v1, LSb/v3;->a:F

    .line 158
    .line 159
    invoke-static {v10, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    and-int/lit8 v10, p9, 0x8

    .line 164
    .line 165
    if-eqz v10, :cond_e

    .line 166
    .line 167
    invoke-static {v0}, LRb/a;->e(Lz0/n;)J

    .line 168
    .line 169
    .line 170
    move-result-wide v6

    .line 171
    and-int/lit16 v5, v5, -0x1c01

    .line 172
    .line 173
    :cond_e
    and-int/lit8 v10, p9, 0x10

    .line 174
    .line 175
    if-eqz v10, :cond_f

    .line 176
    .line 177
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 178
    .line 179
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    check-cast v8, Lbc/a;

    .line 184
    .line 185
    iget-wide v8, v8, Lbc/a;->J:J

    .line 186
    .line 187
    and-int/2addr v5, v11

    .line 188
    :cond_f
    :goto_8
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 189
    .line 190
    .line 191
    sget-object v10, LO0/c$a;->e:LO0/e;

    .line 192
    .line 193
    const/4 v11, 0x0

    .line 194
    invoke-static {v10, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    iget-wide v12, v0, Lz0/q;->T:J

    .line 199
    .line 200
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 201
    .line 202
    .line 203
    move-result v12

    .line 204
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 205
    .line 206
    .line 207
    move-result-object v13

    .line 208
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v14

    .line 212
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 213
    .line 214
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 218
    .line 219
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 220
    .line 221
    .line 222
    iget-boolean v11, v0, Lz0/q;->S:Z

    .line 223
    .line 224
    if-eqz v11, :cond_10

    .line 225
    .line 226
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 227
    .line 228
    .line 229
    goto :goto_9

    .line 230
    :cond_10
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 231
    .line 232
    .line 233
    :goto_9
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 234
    .line 235
    invoke-static {v10, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 239
    .line 240
    invoke-static {v13, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 241
    .line 242
    .line 243
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v10

    .line 247
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 248
    .line 249
    invoke-static {v0, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 250
    .line 251
    .line 252
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 253
    .line 254
    invoke-static {v0, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 255
    .line 256
    .line 257
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 258
    .line 259
    invoke-static {v14, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    sget-object v10, LSb/z3$a;->a:[I

    .line 263
    .line 264
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 265
    .line 266
    .line 267
    move-result v11

    .line 268
    aget v10, v10, v11

    .line 269
    .line 270
    const/4 v11, 0x6

    .line 271
    const/4 v12, 0x1

    .line 272
    if-eq v10, v12, :cond_13

    .line 273
    .line 274
    if-eq v10, v2, :cond_12

    .line 275
    .line 276
    const/4 v2, 0x3

    .line 277
    if-ne v10, v2, :cond_11

    .line 278
    .line 279
    const v2, 0x6fdf7e16

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 283
    .line 284
    .line 285
    const/4 v2, 0x0

    .line 286
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 287
    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_11
    const/4 v2, 0x0

    .line 291
    const v1, 0x4dee385d    # 4.995839E8f

    .line 292
    .line 293
    .line 294
    invoke-static {v1, v0, v2}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    throw v0

    .line 299
    :cond_12
    const/4 v2, 0x0

    .line 300
    const v10, 0x6fdca3e4

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 304
    .line 305
    .line 306
    shr-int/2addr v5, v11

    .line 307
    and-int/lit8 v5, v5, 0x70

    .line 308
    .line 309
    or-int/2addr v5, v11

    .line 310
    invoke-static {v1, v6, v7, v0, v5}, LSb/z3;->a(LO0/i;JLz0/n;I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    goto :goto_a

    .line 317
    :cond_13
    const/4 v2, 0x0

    .line 318
    const v10, 0x6fd99980

    .line 319
    .line 320
    .line 321
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 322
    .line 323
    .line 324
    shr-int/lit8 v5, v5, 0x9

    .line 325
    .line 326
    and-int/lit8 v5, v5, 0x70

    .line 327
    .line 328
    or-int/2addr v5, v11

    .line 329
    invoke-static {v1, v8, v9, v0, v5}, LSb/z3;->b(LO0/i;JLz0/n;I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 333
    .line 334
    .line 335
    :goto_a
    invoke-virtual {v0, v12}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    move-object v2, v1

    .line 339
    goto/16 :goto_5

    .line 340
    .line 341
    :goto_b
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 342
    .line 343
    .line 344
    move-result-object v10

    .line 345
    if-eqz v10, :cond_14

    .line 346
    .line 347
    new-instance v0, LSb/w3;

    .line 348
    .line 349
    move/from16 v8, p8

    .line 350
    .line 351
    move/from16 v9, p9

    .line 352
    .line 353
    invoke-direct/range {v0 .. v9}, LSb/w3;-><init>(LO0/i;LO0/i;LSb/A3;JJII)V

    .line 354
    .line 355
    .line 356
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 357
    .line 358
    :cond_14
    return-void
.end method

.method public static final d(ZZ)LSb/A3;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p0, LSb/A3;->None:LSb/A3;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object p0, LSb/A3;->FavoriteIcon:LSb/A3;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_1
    sget-object p0, LSb/A3;->PopularityIcon:LSb/A3;

    .line 14
    .line 15
    return-object p0
.end method
