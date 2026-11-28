.class public final Lw0/l;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:LS/T0;

.field public static final f:LS/T0;

.field public static final g:LS/T0;

.field public static final h:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x118

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/l;->a:F

    .line 5
    .line 6
    const/16 v0, 0x230

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lw0/l;->b:F

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lw0/l;->c:F

    .line 15
    .line 16
    const/16 v0, 0xc

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    sput v0, Lw0/l;->d:F

    .line 20
    .line 21
    const/16 v0, 0x18

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    new-instance v1, LS/T0;

    .line 25
    .line 26
    invoke-direct {v1, v0, v0, v0, v0}, LS/T0;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Lw0/l;->e:LS/T0;

    .line 30
    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    int-to-float v1, v1

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v3, 0x7

    .line 36
    invoke-static {v2, v2, v2, v1, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v2, v2, v1, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sput-object v1, Lw0/l;->f:LS/T0;

    .line 44
    .line 45
    invoke-static {v2, v2, v2, v0, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lw0/l;->g:LS/T0;

    .line 50
    .line 51
    new-instance v0, LBa/k0;

    .line 52
    .line 53
    const/4 v1, 0x6

    .line 54
    invoke-direct {v0, v1}, LBa/k0;-><init>(I)V

    .line 55
    .line 56
    .line 57
    new-instance v1, Lz0/T;

    .line 58
    .line 59
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 60
    .line 61
    .line 62
    sput-object v1, Lw0/l;->h:Lz0/T;

    .line 63
    .line 64
    return-void
.end method

.method public static final a(LH0/h;LO0/i$a;Loi/p;LH0/h;LV0/f0;JFJJJJLz0/n;I)V
    .locals 30

    .line 1
    const v0, 0x522d8af1

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p16

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v11

    .line 10
    or-int/lit8 v0, p17, 0x30

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x100

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/16 v1, 0x80

    .line 23
    .line 24
    :goto_0
    or-int/2addr v0, v1

    .line 25
    move-object/from16 v15, p2

    .line 26
    .line 27
    invoke-virtual {v11, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    const/16 v1, 0x800

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v1, 0x400

    .line 37
    .line 38
    :goto_1
    or-int/2addr v0, v1

    .line 39
    move-object/from16 v14, p3

    .line 40
    .line 41
    invoke-virtual {v11, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    const/16 v1, 0x4000

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v1, 0x2000

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v1

    .line 53
    move-object/from16 v2, p4

    .line 54
    .line 55
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    const/high16 v1, 0x20000

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/high16 v1, 0x10000

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v1

    .line 67
    move-wide/from16 v3, p5

    .line 68
    .line 69
    invoke-virtual {v11, v3, v4}, Lz0/q;->f(J)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    const/high16 v1, 0x100000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/high16 v1, 0x80000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v0, v1

    .line 81
    move/from16 v7, p7

    .line 82
    .line 83
    invoke-virtual {v11, v7}, Lz0/q;->d(F)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_5

    .line 88
    .line 89
    const/high16 v1, 0x800000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v1, 0x400000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v0, v1

    .line 95
    move-wide/from16 v5, p8

    .line 96
    .line 97
    invoke-virtual {v11, v5, v6}, Lz0/q;->f(J)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_6

    .line 102
    .line 103
    const/high16 v1, 0x4000000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    const/high16 v1, 0x2000000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v0, v1

    .line 109
    move-wide/from16 v8, p10

    .line 110
    .line 111
    invoke-virtual {v11, v8, v9}, Lz0/q;->f(J)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_7

    .line 116
    .line 117
    const/high16 v1, 0x20000000

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_7
    const/high16 v1, 0x10000000

    .line 121
    .line 122
    :goto_7
    or-int/2addr v0, v1

    .line 123
    move-wide/from16 v12, p12

    .line 124
    .line 125
    invoke-virtual {v11, v12, v13}, Lz0/q;->f(J)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_8

    .line 130
    .line 131
    const/4 v1, 0x4

    .line 132
    :goto_8
    move/from16 p16, v0

    .line 133
    .line 134
    move v10, v1

    .line 135
    move-wide/from16 v0, p14

    .line 136
    .line 137
    goto :goto_9

    .line 138
    :cond_8
    const/4 v1, 0x2

    .line 139
    goto :goto_8

    .line 140
    :goto_9
    invoke-virtual {v11, v0, v1}, Lz0/q;->f(J)Z

    .line 141
    .line 142
    .line 143
    move-result v16

    .line 144
    if-eqz v16, :cond_9

    .line 145
    .line 146
    const/16 v16, 0x20

    .line 147
    .line 148
    goto :goto_a

    .line 149
    :cond_9
    const/16 v16, 0x10

    .line 150
    .line 151
    :goto_a
    or-int v10, v10, v16

    .line 152
    .line 153
    const v16, 0x12492493

    .line 154
    .line 155
    .line 156
    and-int v0, p16, v16

    .line 157
    .line 158
    const v1, 0x12492492

    .line 159
    .line 160
    .line 161
    const/4 v2, 0x1

    .line 162
    if-ne v0, v1, :cond_b

    .line 163
    .line 164
    and-int/lit8 v0, v10, 0x13

    .line 165
    .line 166
    const/16 v1, 0x12

    .line 167
    .line 168
    if-eq v0, v1, :cond_a

    .line 169
    .line 170
    goto :goto_b

    .line 171
    :cond_a
    const/4 v0, 0x0

    .line 172
    goto :goto_c

    .line 173
    :cond_b
    :goto_b
    move v0, v2

    .line 174
    :goto_c
    and-int/lit8 v1, p16, 0x1

    .line 175
    .line 176
    invoke-virtual {v11, v1, v0}, Lz0/q;->s(IZ)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_c

    .line 181
    .line 182
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 183
    .line 184
    new-instance v12, Lw0/f;

    .line 185
    .line 186
    move-object/from16 v23, p0

    .line 187
    .line 188
    move-wide/from16 v17, p12

    .line 189
    .line 190
    move-wide/from16 v19, p14

    .line 191
    .line 192
    move-wide/from16 v21, v5

    .line 193
    .line 194
    move-object v13, v15

    .line 195
    move-wide v15, v8

    .line 196
    invoke-direct/range {v12 .. v23}, Lw0/f;-><init>(Loi/p;LH0/h;JJJJLH0/h;)V

    .line 197
    .line 198
    .line 199
    const v0, -0x26e8eb4a

    .line 200
    .line 201
    .line 202
    invoke-static {v0, v2, v12, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    shr-int/lit8 v0, p16, 0xc

    .line 207
    .line 208
    and-int/lit8 v2, v0, 0x70

    .line 209
    .line 210
    const v5, 0xc00006

    .line 211
    .line 212
    .line 213
    or-int/2addr v2, v5

    .line 214
    and-int/lit16 v0, v0, 0x380

    .line 215
    .line 216
    or-int/2addr v0, v2

    .line 217
    shr-int/lit8 v2, p16, 0x9

    .line 218
    .line 219
    const v5, 0xe000

    .line 220
    .line 221
    .line 222
    and-int/2addr v2, v5

    .line 223
    or-int v12, v0, v2

    .line 224
    .line 225
    const/4 v8, 0x0

    .line 226
    const/4 v9, 0x0

    .line 227
    const-wide/16 v5, 0x0

    .line 228
    .line 229
    const/16 v13, 0x68

    .line 230
    .line 231
    move-object/from16 v2, p4

    .line 232
    .line 233
    invoke-static/range {v1 .. v13}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 234
    .line 235
    .line 236
    move-object v14, v1

    .line 237
    goto :goto_d

    .line 238
    :cond_c
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 239
    .line 240
    .line 241
    move-object/from16 v14, p1

    .line 242
    .line 243
    :goto_d
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    if-eqz v0, :cond_d

    .line 248
    .line 249
    new-instance v12, Lw0/c;

    .line 250
    .line 251
    move-object/from16 v13, p0

    .line 252
    .line 253
    move-object/from16 v15, p2

    .line 254
    .line 255
    move-object/from16 v16, p3

    .line 256
    .line 257
    move-object/from16 v17, p4

    .line 258
    .line 259
    move-wide/from16 v18, p5

    .line 260
    .line 261
    move/from16 v20, p7

    .line 262
    .line 263
    move-wide/from16 v21, p8

    .line 264
    .line 265
    move-wide/from16 v23, p10

    .line 266
    .line 267
    move-wide/from16 v25, p12

    .line 268
    .line 269
    move-wide/from16 v27, p14

    .line 270
    .line 271
    move/from16 v29, p17

    .line 272
    .line 273
    invoke-direct/range {v12 .. v29}, Lw0/c;-><init>(LH0/h;LO0/i$a;Loi/p;LH0/h;LV0/f0;JFJJJJI)V

    .line 274
    .line 275
    .line 276
    iput-object v12, v0, Lz0/S0;->d:Loi/p;

    .line 277
    .line 278
    :cond_d
    return-void
.end method

.method public static final b(LH0/h;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x36b20a24    # -843613.75f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit16 v0, p2, 0x93

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/16 v2, 0x92

    .line 12
    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    move v0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    and-int/lit8 v2, p2, 0x1

    .line 19
    .line 20
    invoke-virtual {p1, v2, v0}, Lz0/q;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    if-ne v0, v2, :cond_1

    .line 33
    .line 34
    new-instance v0, Lw0/h;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    check-cast v0, Lm1/a0;

    .line 43
    .line 44
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 45
    .line 46
    invoke-interface {p1}, Lz0/n;->K()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 64
    .line 65
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 66
    .line 67
    .line 68
    iget-boolean v6, p1, Lz0/q;->S:Z

    .line 69
    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    invoke-virtual {p1, v5}, Lz0/q;->H(Loi/a;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 77
    .line 78
    .line 79
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 80
    .line 81
    invoke-static {v0, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 82
    .line 83
    .line 84
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 85
    .line 86
    invoke-static {v4, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 87
    .line 88
    .line 89
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 90
    .line 91
    iget-boolean v4, p1, Lz0/q;->S:Z

    .line 92
    .line 93
    if-nez v4, :cond_3

    .line 94
    .line 95
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_4

    .line 108
    .line 109
    :cond_3
    invoke-static {v3, p1, v3, v0}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 113
    .line 114
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    const/4 v0, 0x6

    .line 118
    invoke-static {v0, p0, p1, v1}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 123
    .line 124
    .line 125
    :goto_2
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    new-instance v0, Lcb/C0;

    .line 132
    .line 133
    invoke-direct {v0, p0, p2}, Lcb/C0;-><init>(LH0/h;I)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 137
    .line 138
    :cond_6
    return-void
.end method

.method public static final c(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;II)V
    .locals 26

    .line 1
    move/from16 v0, p18

    .line 2
    .line 3
    move/from16 v1, p19

    .line 4
    .line 5
    const v2, -0x33b6c663    # -5.274994E7f

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p17

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v2, v0, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move-object/from16 v2, p0

    .line 19
    .line 20
    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    const/4 v5, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v5, 0x2

    .line 29
    :goto_0
    or-int/2addr v5, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 32
    .line 33
    move v5, v0

    .line 34
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 35
    .line 36
    if-nez v6, :cond_3

    .line 37
    .line 38
    move-object/from16 v6, p1

    .line 39
    .line 40
    invoke-virtual {v7, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    if-eqz v10, :cond_2

    .line 45
    .line 46
    const/16 v10, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v10, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v5, v10

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v6, p1

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v10, v0, 0x180

    .line 56
    .line 57
    if-nez v10, :cond_5

    .line 58
    .line 59
    move-object/from16 v10, p2

    .line 60
    .line 61
    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_4

    .line 66
    .line 67
    const/16 v13, 0x100

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v13, 0x80

    .line 71
    .line 72
    :goto_4
    or-int/2addr v5, v13

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    move-object/from16 v10, p2

    .line 75
    .line 76
    :goto_5
    and-int/lit16 v13, v0, 0xc00

    .line 77
    .line 78
    if-nez v13, :cond_7

    .line 79
    .line 80
    move-object/from16 v13, p3

    .line 81
    .line 82
    invoke-virtual {v7, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v16

    .line 86
    if-eqz v16, :cond_6

    .line 87
    .line 88
    const/16 v16, 0x800

    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v16, 0x400

    .line 92
    .line 93
    :goto_6
    or-int v5, v5, v16

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_7
    move-object/from16 v13, p3

    .line 97
    .line 98
    :goto_7
    and-int/lit16 v3, v0, 0x6000

    .line 99
    .line 100
    if-nez v3, :cond_9

    .line 101
    .line 102
    const/4 v3, 0x0

    .line 103
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_8

    .line 108
    .line 109
    const/16 v3, 0x4000

    .line 110
    .line 111
    goto :goto_8

    .line 112
    :cond_8
    const/16 v3, 0x2000

    .line 113
    .line 114
    :goto_8
    or-int/2addr v5, v3

    .line 115
    :cond_9
    const/high16 v3, 0x30000

    .line 116
    .line 117
    and-int/2addr v3, v0

    .line 118
    if-nez v3, :cond_b

    .line 119
    .line 120
    move-object/from16 v3, p4

    .line 121
    .line 122
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v16

    .line 126
    if-eqz v16, :cond_a

    .line 127
    .line 128
    const/high16 v16, 0x20000

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_a
    const/high16 v16, 0x10000

    .line 132
    .line 133
    :goto_9
    or-int v5, v5, v16

    .line 134
    .line 135
    goto :goto_a

    .line 136
    :cond_b
    move-object/from16 v3, p4

    .line 137
    .line 138
    :goto_a
    const/high16 v16, 0x180000

    .line 139
    .line 140
    and-int v16, v0, v16

    .line 141
    .line 142
    move-object/from16 v4, p5

    .line 143
    .line 144
    if-nez v16, :cond_d

    .line 145
    .line 146
    invoke-virtual {v7, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v17

    .line 150
    if-eqz v17, :cond_c

    .line 151
    .line 152
    const/high16 v17, 0x100000

    .line 153
    .line 154
    goto :goto_b

    .line 155
    :cond_c
    const/high16 v17, 0x80000

    .line 156
    .line 157
    :goto_b
    or-int v5, v5, v17

    .line 158
    .line 159
    :cond_d
    const/high16 v17, 0xc00000

    .line 160
    .line 161
    and-int v17, v0, v17

    .line 162
    .line 163
    move-object/from16 v8, p6

    .line 164
    .line 165
    if-nez v17, :cond_f

    .line 166
    .line 167
    invoke-virtual {v7, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v18

    .line 171
    if-eqz v18, :cond_e

    .line 172
    .line 173
    const/high16 v18, 0x800000

    .line 174
    .line 175
    goto :goto_c

    .line 176
    :cond_e
    const/high16 v18, 0x400000

    .line 177
    .line 178
    :goto_c
    or-int v5, v5, v18

    .line 179
    .line 180
    :cond_f
    const/high16 v18, 0x6000000

    .line 181
    .line 182
    and-int v18, v0, v18

    .line 183
    .line 184
    move-wide/from16 v9, p7

    .line 185
    .line 186
    if-nez v18, :cond_11

    .line 187
    .line 188
    invoke-virtual {v7, v9, v10}, Lz0/q;->f(J)Z

    .line 189
    .line 190
    .line 191
    move-result v19

    .line 192
    if-eqz v19, :cond_10

    .line 193
    .line 194
    const/high16 v19, 0x4000000

    .line 195
    .line 196
    goto :goto_d

    .line 197
    :cond_10
    const/high16 v19, 0x2000000

    .line 198
    .line 199
    :goto_d
    or-int v5, v5, v19

    .line 200
    .line 201
    :cond_11
    const/high16 v19, 0x30000000

    .line 202
    .line 203
    and-int v19, v0, v19

    .line 204
    .line 205
    move-wide/from16 v11, p9

    .line 206
    .line 207
    if-nez v19, :cond_13

    .line 208
    .line 209
    invoke-virtual {v7, v11, v12}, Lz0/q;->f(J)Z

    .line 210
    .line 211
    .line 212
    move-result v21

    .line 213
    if-eqz v21, :cond_12

    .line 214
    .line 215
    const/high16 v21, 0x20000000

    .line 216
    .line 217
    goto :goto_e

    .line 218
    :cond_12
    const/high16 v21, 0x10000000

    .line 219
    .line 220
    :goto_e
    or-int v5, v5, v21

    .line 221
    .line 222
    :cond_13
    and-int/lit8 v21, v1, 0x6

    .line 223
    .line 224
    move-wide/from16 v14, p11

    .line 225
    .line 226
    if-nez v21, :cond_15

    .line 227
    .line 228
    invoke-virtual {v7, v14, v15}, Lz0/q;->f(J)Z

    .line 229
    .line 230
    .line 231
    move-result v23

    .line 232
    if-eqz v23, :cond_14

    .line 233
    .line 234
    const/16 v16, 0x4

    .line 235
    .line 236
    goto :goto_f

    .line 237
    :cond_14
    const/16 v16, 0x2

    .line 238
    .line 239
    :goto_f
    or-int v16, v1, v16

    .line 240
    .line 241
    goto :goto_10

    .line 242
    :cond_15
    move/from16 v16, v1

    .line 243
    .line 244
    :goto_10
    and-int/lit8 v23, v1, 0x30

    .line 245
    .line 246
    move-wide/from16 v2, p13

    .line 247
    .line 248
    if-nez v23, :cond_17

    .line 249
    .line 250
    invoke-virtual {v7, v2, v3}, Lz0/q;->f(J)Z

    .line 251
    .line 252
    .line 253
    move-result v23

    .line 254
    if-eqz v23, :cond_16

    .line 255
    .line 256
    const/16 v17, 0x20

    .line 257
    .line 258
    goto :goto_11

    .line 259
    :cond_16
    const/16 v17, 0x10

    .line 260
    .line 261
    :goto_11
    or-int v16, v16, v17

    .line 262
    .line 263
    :cond_17
    and-int/lit16 v0, v1, 0x180

    .line 264
    .line 265
    if-nez v0, :cond_19

    .line 266
    .line 267
    move/from16 v0, p15

    .line 268
    .line 269
    invoke-virtual {v7, v0}, Lz0/q;->d(F)Z

    .line 270
    .line 271
    .line 272
    move-result v17

    .line 273
    if-eqz v17, :cond_18

    .line 274
    .line 275
    const/16 v19, 0x100

    .line 276
    .line 277
    goto :goto_12

    .line 278
    :cond_18
    const/16 v19, 0x80

    .line 279
    .line 280
    :goto_12
    or-int v16, v16, v19

    .line 281
    .line 282
    goto :goto_13

    .line 283
    :cond_19
    move/from16 v0, p15

    .line 284
    .line 285
    :goto_13
    and-int/lit16 v0, v1, 0xc00

    .line 286
    .line 287
    if-nez v0, :cond_1b

    .line 288
    .line 289
    move-object/from16 v0, p16

    .line 290
    .line 291
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v17

    .line 295
    if-eqz v17, :cond_1a

    .line 296
    .line 297
    const/16 v21, 0x800

    .line 298
    .line 299
    goto :goto_14

    .line 300
    :cond_1a
    const/16 v21, 0x400

    .line 301
    .line 302
    :goto_14
    or-int v16, v16, v21

    .line 303
    .line 304
    :goto_15
    move/from16 v0, v16

    .line 305
    .line 306
    goto :goto_16

    .line 307
    :cond_1b
    move-object/from16 v0, p16

    .line 308
    .line 309
    goto :goto_15

    .line 310
    :goto_16
    const v16, 0x12492493

    .line 311
    .line 312
    .line 313
    and-int v1, v5, v16

    .line 314
    .line 315
    const v2, 0x12492492

    .line 316
    .line 317
    .line 318
    const/4 v3, 0x1

    .line 319
    if-ne v1, v2, :cond_1d

    .line 320
    .line 321
    and-int/lit16 v1, v0, 0x493

    .line 322
    .line 323
    const/16 v2, 0x492

    .line 324
    .line 325
    if-eq v1, v2, :cond_1c

    .line 326
    .line 327
    goto :goto_17

    .line 328
    :cond_1c
    const/4 v1, 0x0

    .line 329
    goto :goto_18

    .line 330
    :cond_1d
    :goto_17
    move v1, v3

    .line 331
    :goto_18
    and-int/lit8 v2, v5, 0x1

    .line 332
    .line 333
    invoke-virtual {v7, v2, v1}, Lz0/q;->s(IZ)Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-eqz v1, :cond_1e

    .line 338
    .line 339
    new-instance v10, Lw0/k;

    .line 340
    .line 341
    move-wide/from16 v21, p13

    .line 342
    .line 343
    move/from16 v16, p15

    .line 344
    .line 345
    move-object/from16 v24, v6

    .line 346
    .line 347
    move-wide/from16 v17, v11

    .line 348
    .line 349
    move-object/from16 v23, v13

    .line 350
    .line 351
    move-wide/from16 v19, v14

    .line 352
    .line 353
    move-object/from16 v11, p4

    .line 354
    .line 355
    move-wide/from16 v14, p7

    .line 356
    .line 357
    move-object v12, v4

    .line 358
    move-object v13, v8

    .line 359
    invoke-direct/range {v10 .. v24}, Lw0/k;-><init>(Loi/p;LH0/h;LV0/f0;JFJJJLoi/p;LH0/h;)V

    .line 360
    .line 361
    .line 362
    const v1, 0x1f6fcd57

    .line 363
    .line 364
    .line 365
    invoke-static {v1, v3, v10, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    and-int/lit8 v1, v5, 0xe

    .line 370
    .line 371
    or-int/lit16 v1, v1, 0xc00

    .line 372
    .line 373
    shr-int/lit8 v2, v5, 0x3

    .line 374
    .line 375
    and-int/lit8 v2, v2, 0x70

    .line 376
    .line 377
    or-int/2addr v1, v2

    .line 378
    shr-int/lit8 v0, v0, 0x3

    .line 379
    .line 380
    and-int/lit16 v0, v0, 0x380

    .line 381
    .line 382
    or-int v8, v1, v0

    .line 383
    .line 384
    const/4 v9, 0x0

    .line 385
    move-object/from16 v3, p0

    .line 386
    .line 387
    move-object/from16 v4, p2

    .line 388
    .line 389
    move-object/from16 v5, p16

    .line 390
    .line 391
    invoke-static/range {v3 .. v9}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 392
    .line 393
    .line 394
    goto :goto_19

    .line 395
    :cond_1e
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 396
    .line 397
    .line 398
    :goto_19
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-eqz v0, :cond_1f

    .line 403
    .line 404
    move-object v1, v0

    .line 405
    new-instance v0, Lw0/b;

    .line 406
    .line 407
    move-object/from16 v2, p1

    .line 408
    .line 409
    move-object/from16 v3, p2

    .line 410
    .line 411
    move-object/from16 v4, p3

    .line 412
    .line 413
    move-object/from16 v5, p4

    .line 414
    .line 415
    move-object/from16 v6, p5

    .line 416
    .line 417
    move-object/from16 v7, p6

    .line 418
    .line 419
    move-wide/from16 v8, p7

    .line 420
    .line 421
    move-wide/from16 v10, p9

    .line 422
    .line 423
    move-wide/from16 v12, p11

    .line 424
    .line 425
    move-wide/from16 v14, p13

    .line 426
    .line 427
    move/from16 v16, p15

    .line 428
    .line 429
    move-object/from16 v17, p16

    .line 430
    .line 431
    move/from16 v18, p18

    .line 432
    .line 433
    move/from16 v19, p19

    .line 434
    .line 435
    move-object/from16 v25, v1

    .line 436
    .line 437
    move-object/from16 v1, p0

    .line 438
    .line 439
    invoke-direct/range {v0 .. v19}, Lw0/b;-><init>(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;II)V

    .line 440
    .line 441
    .line 442
    move-object/from16 v1, v25

    .line 443
    .line 444
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 445
    .line 446
    :cond_1f
    return-void
.end method

.method public static final d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V
    .locals 10

    .line 1
    const v0, 0x17c55da

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    and-int/lit8 v1, p5, 0x6

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p5

    .line 24
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    or-int/lit8 v1, v1, 0x30

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    and-int/lit8 v3, p5, 0x30

    .line 32
    .line 33
    if-nez v3, :cond_4

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    const/16 v3, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v3, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v1, v3

    .line 47
    :cond_4
    :goto_3
    and-int/lit8 v3, p6, 0x4

    .line 48
    .line 49
    if-eqz v3, :cond_5

    .line 50
    .line 51
    or-int/lit16 v1, v1, 0x180

    .line 52
    .line 53
    goto :goto_5

    .line 54
    :cond_5
    and-int/lit16 v6, p5, 0x180

    .line 55
    .line 56
    if-nez v6, :cond_7

    .line 57
    .line 58
    invoke-virtual {v0, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_6

    .line 63
    .line 64
    const/16 v6, 0x100

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_6
    const/16 v6, 0x80

    .line 68
    .line 69
    :goto_4
    or-int/2addr v1, v6

    .line 70
    :cond_7
    :goto_5
    and-int/lit16 v6, p5, 0xc00

    .line 71
    .line 72
    if-nez v6, :cond_9

    .line 73
    .line 74
    invoke-virtual {v0, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_8

    .line 79
    .line 80
    const/16 v6, 0x800

    .line 81
    .line 82
    goto :goto_6

    .line 83
    :cond_8
    const/16 v6, 0x400

    .line 84
    .line 85
    :goto_6
    or-int/2addr v1, v6

    .line 86
    :cond_9
    and-int/lit16 v6, v1, 0x493

    .line 87
    .line 88
    const/4 v7, 0x0

    .line 89
    const/16 v8, 0x492

    .line 90
    .line 91
    const/4 v9, 0x1

    .line 92
    if-eq v6, v8, :cond_a

    .line 93
    .line 94
    move v6, v9

    .line 95
    goto :goto_7

    .line 96
    :cond_a
    move v6, v7

    .line 97
    :goto_7
    and-int/2addr v1, v9

    .line 98
    invoke-virtual {v0, v1, v6}, Lz0/q;->s(IZ)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_d

    .line 103
    .line 104
    if-eqz v2, :cond_b

    .line 105
    .line 106
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 107
    .line 108
    :cond_b
    if-eqz v3, :cond_c

    .line 109
    .line 110
    new-instance p2, LS1/H;

    .line 111
    .line 112
    const/4 v1, 0x7

    .line 113
    invoke-direct {p2, v1, v7, v7}, LS1/H;-><init>(IZZ)V

    .line 114
    .line 115
    .line 116
    :cond_c
    sget-object v1, Lw0/l;->h:Lz0/T;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lw0/w;

    .line 123
    .line 124
    new-instance v2, Lw0/x;

    .line 125
    .line 126
    invoke-direct {v2, p0, p1, p2, p3}, Lw0/x;-><init>(Loi/a;LO0/i;LS1/H;LH0/h;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v1, v2, v0, v7}, Lw0/w;->a(Lw0/x;Lz0/n;I)V

    .line 130
    .line 131
    .line 132
    :goto_8
    move-object v2, p1

    .line 133
    move-object v3, p2

    .line 134
    goto :goto_9

    .line 135
    :cond_d
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    goto :goto_8

    .line 139
    :goto_9
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_e

    .line 144
    .line 145
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;

    .line 146
    .line 147
    move-object v1, p0

    .line 148
    move-object v4, p3

    .line 149
    move v5, p5

    .line 150
    move/from16 v6, p6

    .line 151
    .line 152
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;-><init>(Loi/a;LO0/i;LS1/H;LH0/h;II)V

    .line 153
    .line 154
    .line 155
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 156
    .line 157
    :cond_e
    return-void
.end method
