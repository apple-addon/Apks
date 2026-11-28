.class public final Ll0/P0;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/r;
.implements Lo1/h;
.implements Lo1/t;
.implements Lo1/G0;


# instance fields
.field public Q:Z

.field public T:Z

.field public U:Ll0/l1;

.field public V:Ll0/m1;

.field public W:Lm0/q;

.field public X:LV0/i0;

.field public Y:Z

.field public Z:LK/p1;

.field public a0:LO/D0;

.field public b0:Lh0/q;

.field public c0:Lp0/s;

.field public d0:Ll0/D;

.field public e0:LNj/J0;

.field public f0:Lz1/W;

.field public g0:LU0/d;

.field public h0:I

.field public i0:I

.field public final j0:Lm0/g;

.field public final k0:Lh0/o;


# direct methods
.method public constructor <init>(ZZLl0/l1;Ll0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ll0/P0;->Q:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Ll0/P0;->T:Z

    .line 7
    .line 8
    iput-object p3, p0, Ll0/P0;->U:Ll0/l1;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/P0;->V:Ll0/m1;

    .line 11
    .line 12
    iput-object p5, p0, Ll0/P0;->W:Lm0/q;

    .line 13
    .line 14
    iput-object p6, p0, Ll0/P0;->X:LV0/i0;

    .line 15
    .line 16
    iput-boolean p7, p0, Ll0/P0;->Y:Z

    .line 17
    .line 18
    iput-object p8, p0, Ll0/P0;->Z:LK/p1;

    .line 19
    .line 20
    iput-object p9, p0, Ll0/P0;->a0:LO/D0;

    .line 21
    .line 22
    iput-object p10, p0, Ll0/P0;->b0:Lh0/q;

    .line 23
    .line 24
    iput-object p11, p0, Ll0/P0;->c0:Lp0/s;

    .line 25
    .line 26
    new-instance p6, LU0/d;

    .line 27
    .line 28
    const/high16 p7, -0x40800000    # -1.0f

    .line 29
    .line 30
    invoke-direct {p6, p7, p7, p7, p7}, LU0/d;-><init>(FFFF)V

    .line 31
    .line 32
    .line 33
    iput-object p6, p0, Ll0/P0;->g0:LU0/d;

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 43
    :goto_1
    sget-object p2, LK/N0;->a:Lw1/K;

    .line 44
    .line 45
    new-instance p2, Lm0/i;

    .line 46
    .line 47
    invoke-direct {p2, p4, p5, p3, p1}, Lm0/i;-><init>(Ll0/m1;Lm0/q;Ll0/l1;Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, Ll0/P0;->j0:Lm0/g;

    .line 54
    .line 55
    new-instance p1, Lh0/o;

    .line 56
    .line 57
    iget-object p2, p0, Ll0/P0;->b0:Lh0/q;

    .line 58
    .line 59
    new-instance p3, Ll0/Q0;

    .line 60
    .line 61
    const/4 p4, 0x0

    .line 62
    invoke-direct {p3, p0, p4}, Ll0/Q0;-><init>(Ll0/P0;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    new-instance p5, Ll0/R0;

    .line 66
    .line 67
    invoke-direct {p5, p0, p4}, Ll0/R0;-><init>(Ll0/P0;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    new-instance p4, Lcom/apple/android/music/library3/e;

    .line 71
    .line 72
    const/4 p6, 0x3

    .line 73
    invoke-direct {p4, p0, p6}, Lcom/apple/android/music/library3/e;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-direct {p1, p2, p3, p5, p4}, Lh0/o;-><init>(Lh0/q;Loi/l;Loi/l;Loi/l;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Ll0/P0;->k0:Lh0/o;

    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/P0;->j0:Lm0/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm0/g;->I0(Lw1/L;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(Lo1/H;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lo1/H;->Z1()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Ll0/P0;->V:Ll0/m1;

    .line 7
    .line 8
    invoke-virtual {v1}, Ll0/m1;->d()Lk0/b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, v0, Ll0/P0;->U:Ll0/l1;

    .line 13
    .line 14
    invoke-virtual {v2}, Ll0/l1;->c()Lz1/Q;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v3, v1, Lk0/b;->f:Lkotlin/Pair;

    .line 22
    .line 23
    if-eqz v3, :cond_5

    .line 24
    .line 25
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Lk0/g;

    .line 30
    .line 31
    iget v4, v4, Lk0/g;->a:I

    .line 32
    .line 33
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lz1/W;

    .line 38
    .line 39
    iget-wide v5, v3, Lz1/W;->a:J

    .line 40
    .line 41
    invoke-static {v5, v6}, Lz1/W;->d(J)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-static {v5, v6}, Lz1/W;->g(J)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-static {v5, v6}, Lz1/W;->f(J)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    invoke-virtual {v2, v3, v5}, Lz1/Q;->j(II)LV0/k;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    const/4 v3, 0x1

    .line 61
    if-ne v4, v3, :cond_4

    .line 62
    .line 63
    iget-object v3, v2, Lz1/Q;->a:Lz1/P;

    .line 64
    .line 65
    iget-object v3, v3, Lz1/P;->b:Lz1/X;

    .line 66
    .line 67
    iget-object v4, v3, Lz1/X;->a:Lz1/L;

    .line 68
    .line 69
    iget-object v4, v4, Lz1/L;->a:LK1/k;

    .line 70
    .line 71
    invoke-interface {v4}, LK1/k;->d()LV0/v;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    if-eqz v8, :cond_2

    .line 76
    .line 77
    const/4 v10, 0x0

    .line 78
    const/16 v13, 0x38

    .line 79
    .line 80
    const v9, 0x3e4ccccd    # 0.2f

    .line 81
    .line 82
    .line 83
    const/4 v11, 0x0

    .line 84
    const/4 v12, 0x0

    .line 85
    move-object/from16 v6, p1

    .line 86
    .line 87
    invoke-static/range {v6 .. v13}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-virtual {v3}, Lz1/X;->b()J

    .line 92
    .line 93
    .line 94
    move-result-wide v3

    .line 95
    const-wide/16 v5, 0x10

    .line 96
    .line 97
    cmp-long v5, v3, v5

    .line 98
    .line 99
    if-eqz v5, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    sget-wide v3, LV0/y;->b:J

    .line 103
    .line 104
    :goto_0
    invoke-static {v3, v4}, LV0/y;->d(J)F

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    const v6, 0x3e4ccccd    # 0.2f

    .line 109
    .line 110
    .line 111
    mul-float/2addr v5, v6

    .line 112
    invoke-static {v3, v4, v5}, LV0/y;->b(JF)J

    .line 113
    .line 114
    .line 115
    move-result-wide v8

    .line 116
    const/4 v11, 0x0

    .line 117
    const/16 v12, 0x3c

    .line 118
    .line 119
    const/4 v10, 0x0

    .line 120
    move-object/from16 v6, p1

    .line 121
    .line 122
    invoke-static/range {v6 .. v12}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_4
    sget-object v3, Lp0/B0;->a:Lz0/T;

    .line 127
    .line 128
    invoke-static {v0, v3}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    check-cast v3, Lp0/A0;

    .line 133
    .line 134
    iget-wide v8, v3, Lp0/A0;->b:J

    .line 135
    .line 136
    const/4 v11, 0x0

    .line 137
    const/16 v12, 0x3c

    .line 138
    .line 139
    const/4 v10, 0x0

    .line 140
    move-object/from16 v6, p1

    .line 141
    .line 142
    invoke-static/range {v6 .. v12}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 143
    .line 144
    .line 145
    :cond_5
    :goto_1
    iget-wide v3, v1, Lk0/b;->d:J

    .line 146
    .line 147
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    iget-object v1, v1, Lk0/b;->f:Lkotlin/Pair;

    .line 152
    .line 153
    if-eqz v5, :cond_9

    .line 154
    .line 155
    invoke-interface/range {p1 .. p1}, LX0/e;->E1()LX0/a$b;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-static {v3, v2}, Lz1/V;->a(LV0/x;Lz1/Q;)V

    .line 164
    .line 165
    .line 166
    if-nez v1, :cond_b

    .line 167
    .line 168
    iget-object v1, v0, Ll0/P0;->d0:Ll0/D;

    .line 169
    .line 170
    const/4 v2, 0x0

    .line 171
    if-eqz v1, :cond_6

    .line 172
    .line 173
    iget-object v1, v1, Ll0/D;->c:Lz0/z0;

    .line 174
    .line 175
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    move/from16 v21, v1

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_6
    move/from16 v21, v2

    .line 183
    .line 184
    :goto_2
    cmpg-float v1, v21, v2

    .line 185
    .line 186
    if-nez v1, :cond_7

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_7
    invoke-virtual {v0}, Ll0/P0;->u2()Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_8

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_8
    iget-object v1, v0, Ll0/P0;->W:Lm0/q;

    .line 197
    .line 198
    invoke-virtual {v1}, Lm0/q;->k()LU0/d;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iget-object v15, v0, Ll0/P0;->X:LV0/i0;

    .line 203
    .line 204
    iget v2, v1, LU0/d;->c:F

    .line 205
    .line 206
    iget v3, v1, LU0/d;->a:F

    .line 207
    .line 208
    sub-float v20, v2, v3

    .line 209
    .line 210
    const/high16 v2, 0x40000000    # 2.0f

    .line 211
    .line 212
    div-float v2, v20, v2

    .line 213
    .line 214
    add-float/2addr v2, v3

    .line 215
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    int-to-long v2, v2

    .line 220
    iget v4, v1, LU0/d;->b:F

    .line 221
    .line 222
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    int-to-long v4, v4

    .line 227
    const/16 v6, 0x20

    .line 228
    .line 229
    shl-long/2addr v2, v6

    .line 230
    const-wide v6, 0xffffffffL

    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    and-long/2addr v4, v6

    .line 236
    or-long v16, v2, v4

    .line 237
    .line 238
    invoke-virtual {v1}, LU0/d;->c()J

    .line 239
    .line 240
    .line 241
    move-result-wide v18

    .line 242
    move-object/from16 v14, p1

    .line 243
    .line 244
    invoke-interface/range {v14 .. v21}, LX0/e;->j0(LV0/i0;JJFF)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_9
    if-nez v1, :cond_a

    .line 249
    .line 250
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-eq v1, v3, :cond_a

    .line 259
    .line 260
    sget-object v4, Lp0/B0;->a:Lz0/T;

    .line 261
    .line 262
    invoke-static {v0, v4}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    check-cast v4, Lp0/A0;

    .line 267
    .line 268
    iget-wide v4, v4, Lp0/A0;->b:J

    .line 269
    .line 270
    invoke-virtual {v2, v1, v3}, Lz1/Q;->j(II)LV0/k;

    .line 271
    .line 272
    .line 273
    move-result-object v15

    .line 274
    const/16 v19, 0x0

    .line 275
    .line 276
    const/16 v20, 0x3c

    .line 277
    .line 278
    const/16 v18, 0x0

    .line 279
    .line 280
    move-object/from16 v14, p1

    .line 281
    .line 282
    move-wide/from16 v16, v4

    .line 283
    .line 284
    invoke-static/range {v14 .. v20}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 285
    .line 286
    .line 287
    :cond_a
    invoke-interface/range {p1 .. p1}, LX0/e;->E1()LX0/a$b;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-static {v1, v2}, Lz1/V;->a(LV0/x;Lz1/Q;)V

    .line 296
    .line 297
    .line 298
    :cond_b
    :goto_3
    iget-object v0, v0, Ll0/P0;->j0:Lm0/g;

    .line 299
    .line 300
    move-object/from16 v6, p1

    .line 301
    .line 302
    invoke-virtual {v0, v6}, Lm0/g;->i(Lo1/H;)V

    .line 303
    .line 304
    .line 305
    return-void
.end method

.method public final j2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/P0;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/P0;->u2()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ll0/P0;->v2()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/P0;->U:Ll0/l1;

    .line 2
    .line 3
    iget-object v0, v0, Ll0/l1;->d:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Ll0/P0;->j0:Lm0/g;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lm0/g;->m(Lo1/d0;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 10

    .line 1
    iget-object v0, p0, Ll0/P0;->a0:LO/D0;

    .line 2
    .line 3
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 4
    .line 5
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v9, 0x7

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const v8, 0x7fffffff

    .line 14
    .line 15
    .line 16
    move-wide v3, p3

    .line 17
    invoke-static/range {v3 .. v9}, LO1/a;->a(JIIIII)J

    .line 18
    .line 19
    .line 20
    move-result-wide p3

    .line 21
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget p3, p2, Lm1/y0;->b:I

    .line 26
    .line 27
    invoke-static {v3, v4}, LO1/a;->g(J)I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iget p4, p2, Lm1/y0;->a:I

    .line 36
    .line 37
    new-instance v0, Ll0/O0;

    .line 38
    .line 39
    invoke-direct {v0, p0, p3, p2, p1}, Ll0/O0;-><init>(Ll0/P0;ILm1/y0;Lm1/d0;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p4, p3, v2, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    move-wide v3, p3

    .line 48
    const v6, 0x7fffffff

    .line 49
    .line 50
    .line 51
    const/16 v9, 0xd

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    invoke-static/range {v3 .. v9}, LO1/a;->a(JIIIII)J

    .line 57
    .line 58
    .line 59
    move-result-wide p3

    .line 60
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget p3, p2, Lm1/y0;->a:I

    .line 65
    .line 66
    invoke-static {v3, v4}, LO1/a;->h(J)I

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    iget p4, p2, Lm1/y0;->b:I

    .line 75
    .line 76
    new-instance v0, Ll0/N0;

    .line 77
    .line 78
    invoke-direct {v0, p0, p3, p2, p1}, Ll0/N0;-><init>(Ll0/P0;ILm1/y0;Lm1/d0;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, p3, p4, v2, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method

.method public final u2()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Ll0/P0;->Y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Ll0/P0;->Q:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Ll0/P0;->T:Z

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Ll0/P0;->X:LV0/i0;

    .line 14
    .line 15
    sget v0, Ll0/M0;->a:F

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    iget-wide v0, p0, LV0/i0;->a:J

    .line 20
    .line 21
    const-wide/16 v2, 0x10

    .line 22
    .line 23
    cmp-long p0, v0, v2

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public final v2()V
    .locals 4

    .line 1
    iget-object v0, p0, Ll0/P0;->d0:Ll0/D;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ll0/D;

    .line 6
    .line 7
    sget-object v1, Lp1/o0;->w:Lz0/E1;

    .line 8
    .line 9
    invoke-static {p0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Ll0/D;-><init>(Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Ll0/P0;->d0:Ll0/D;

    .line 23
    .line 24
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Ll0/P0$a;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {v1, p0, v2}, Ll0/P0$a;-><init>(Ll0/P0;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Ll0/P0;->e0:LNj/J0;

    .line 43
    .line 44
    return-void
.end method

.method public final w2(Lm1/y0$a;IIJLO1/n;)V
    .locals 9

    .line 1
    iget-object v0, p0, Ll0/P0;->Z:LK/p1;

    .line 2
    .line 3
    iget-object v0, v0, LK/p1;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Lz0/q1;->f(I)V

    .line 6
    .line 7
    .line 8
    sub-int v0, p3, p2

    .line 9
    .line 10
    iget-object v1, p0, Ll0/P0;->Z:LK/p1;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LK/p1;->f(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Ll0/P0;->f0:Lz1/W;

    .line 16
    .line 17
    const-wide v1, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget v3, Lz1/W;->c:I

    .line 25
    .line 26
    and-long v3, p4, v1

    .line 27
    .line 28
    long-to-int v3, v3

    .line 29
    iget-wide v4, v0, Lz1/W;->a:J

    .line 30
    .line 31
    and-long v6, v4, v1

    .line 32
    .line 33
    long-to-int v0, v6

    .line 34
    if-ne v3, v0, :cond_1

    .line 35
    .line 36
    const/16 v0, 0x20

    .line 37
    .line 38
    shr-long v1, p4, v0

    .line 39
    .line 40
    long-to-int v1, v1

    .line 41
    shr-long v2, v4, v0

    .line 42
    .line 43
    long-to-int v0, v2

    .line 44
    if-ne v1, v0, :cond_2

    .line 45
    .line 46
    iget v0, p0, Ll0/P0;->h0:I

    .line 47
    .line 48
    if-ne p3, v0, :cond_2

    .line 49
    .line 50
    iget v0, p0, Ll0/P0;->i0:I

    .line 51
    .line 52
    if-eq p2, v0, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v1, -0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    sget v0, Lz1/W;->c:I

    .line 58
    .line 59
    and-long v0, p4, v1

    .line 60
    .line 61
    long-to-int v1, v0

    .line 62
    :cond_2
    :goto_0
    if-ltz v1, :cond_11

    .line 63
    .line 64
    invoke-virtual {p0}, Ll0/P0;->u2()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    goto/16 :goto_9

    .line 71
    .line 72
    :cond_3
    iget-object v0, p0, Ll0/P0;->U:Ll0/l1;

    .line 73
    .line 74
    invoke-virtual {v0}, Ll0/l1;->c()Lz1/Q;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_4
    new-instance v2, Lui/f;

    .line 83
    .line 84
    iget-object v3, v0, Lz1/Q;->a:Lz1/P;

    .line 85
    .line 86
    iget-object v3, v3, Lz1/P;->a:Lz1/c;

    .line 87
    .line 88
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    const/4 v4, 0x0

    .line 95
    const/4 v5, 0x1

    .line 96
    invoke-direct {v2, v4, v3, v5}, Lui/d;-><init>(III)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1, v2}, Lui/j;->i(ILui/f;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-virtual {v0, v1}, Lz1/Q;->c(I)LU0/d;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sget-object v1, LO1/n;->Rtl:LO1/n;

    .line 108
    .line 109
    if-ne p6, v1, :cond_5

    .line 110
    .line 111
    move p6, v5

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    move p6, v4

    .line 114
    :goto_1
    sget v1, Ll0/M0;->a:F

    .line 115
    .line 116
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    iget v1, v0, LU0/d;->a:F

    .line 121
    .line 122
    iget v2, v0, LU0/d;->c:F

    .line 123
    .line 124
    if-eqz p6, :cond_6

    .line 125
    .line 126
    int-to-float v3, p3

    .line 127
    sub-float/2addr v3, v2

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    move v3, v1

    .line 130
    :goto_2
    if-eqz p6, :cond_7

    .line 131
    .line 132
    int-to-float p6, p3

    .line 133
    sub-float/2addr p6, v2

    .line 134
    int-to-float p1, p1

    .line 135
    add-float/2addr p6, p1

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    int-to-float p1, p1

    .line 138
    add-float p6, v1, p1

    .line 139
    .line 140
    :goto_3
    const/16 p1, 0xa

    .line 141
    .line 142
    invoke-static {v0, v3, p6, p1}, LU0/d;->b(LU0/d;FFI)LU0/d;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iget-object p6, p0, Ll0/P0;->g0:LU0/d;

    .line 147
    .line 148
    iget v1, p6, LU0/d;->a:F

    .line 149
    .line 150
    iget v2, p1, LU0/d;->a:F

    .line 151
    .line 152
    cmpg-float v1, v2, v1

    .line 153
    .line 154
    iget v3, p1, LU0/d;->b:F

    .line 155
    .line 156
    if-nez v1, :cond_9

    .line 157
    .line 158
    iget p6, p6, LU0/d;->b:F

    .line 159
    .line 160
    cmpg-float p6, v3, p6

    .line 161
    .line 162
    if-nez p6, :cond_9

    .line 163
    .line 164
    iget p6, p0, Ll0/P0;->h0:I

    .line 165
    .line 166
    if-eq p3, p6, :cond_8

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_8
    move p6, p3

    .line 170
    move p3, v4

    .line 171
    goto :goto_5

    .line 172
    :cond_9
    :goto_4
    move p6, p3

    .line 173
    move p3, v5

    .line 174
    :goto_5
    if-nez p3, :cond_a

    .line 175
    .line 176
    iget v1, p0, Ll0/P0;->i0:I

    .line 177
    .line 178
    if-eq p2, v1, :cond_11

    .line 179
    .line 180
    :cond_a
    iget-object v1, p0, Ll0/P0;->a0:LO/D0;

    .line 181
    .line 182
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 183
    .line 184
    if-ne v1, v6, :cond_b

    .line 185
    .line 186
    move v4, v5

    .line 187
    :cond_b
    if-eqz v4, :cond_c

    .line 188
    .line 189
    move v2, v3

    .line 190
    :cond_c
    if-eqz v4, :cond_d

    .line 191
    .line 192
    iget v1, p1, LU0/d;->d:F

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_d
    iget v1, p1, LU0/d;->c:F

    .line 196
    .line 197
    :goto_6
    iget-object v3, p0, Ll0/P0;->Z:LK/p1;

    .line 198
    .line 199
    iget-object v3, v3, LK/p1;->a:Lz0/A0;

    .line 200
    .line 201
    invoke-virtual {v3}, Lz0/q1;->p()I

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    add-int v4, v3, p2

    .line 206
    .line 207
    int-to-float v4, v4

    .line 208
    cmpl-float v6, v1, v4

    .line 209
    .line 210
    if-lez v6, :cond_e

    .line 211
    .line 212
    :goto_7
    sub-float/2addr v1, v4

    .line 213
    goto :goto_8

    .line 214
    :cond_e
    int-to-float v3, v3

    .line 215
    cmpg-float v6, v2, v3

    .line 216
    .line 217
    if-gez v6, :cond_f

    .line 218
    .line 219
    sub-float v7, v1, v2

    .line 220
    .line 221
    int-to-float v8, p2

    .line 222
    cmpl-float v7, v7, v8

    .line 223
    .line 224
    if-lez v7, :cond_f

    .line 225
    .line 226
    goto :goto_7

    .line 227
    :cond_f
    if-gez v6, :cond_10

    .line 228
    .line 229
    sub-float/2addr v1, v2

    .line 230
    int-to-float v4, p2

    .line 231
    cmpg-float v1, v1, v4

    .line 232
    .line 233
    if-gtz v1, :cond_10

    .line 234
    .line 235
    sub-float v1, v2, v3

    .line 236
    .line 237
    goto :goto_8

    .line 238
    :cond_10
    const/4 v1, 0x0

    .line 239
    :goto_8
    new-instance v2, Lz1/W;

    .line 240
    .line 241
    invoke-direct {v2, p4, p5}, Lz1/W;-><init>(J)V

    .line 242
    .line 243
    .line 244
    iput-object v2, p0, Ll0/P0;->f0:Lz1/W;

    .line 245
    .line 246
    iput-object p1, p0, Ll0/P0;->g0:LU0/d;

    .line 247
    .line 248
    iput p2, p0, Ll0/P0;->i0:I

    .line 249
    .line 250
    iput p6, p0, Ll0/P0;->h0:I

    .line 251
    .line 252
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 253
    .line 254
    .line 255
    move-result-object p6

    .line 256
    sget-object v2, LNj/I;->UNDISPATCHED:LNj/I;

    .line 257
    .line 258
    move-object p1, p0

    .line 259
    new-instance p0, Ll0/S0;

    .line 260
    .line 261
    const/4 p5, 0x0

    .line 262
    move-object p4, v0

    .line 263
    move p2, v1

    .line 264
    invoke-direct/range {p0 .. p5}, Ll0/S0;-><init>(Ll0/P0;FZLU0/d;Lkotlin/coroutines/Continuation;)V

    .line 265
    .line 266
    .line 267
    const/4 p1, 0x0

    .line 268
    invoke-static {p6, p1, v2, p0, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 269
    .line 270
    .line 271
    :cond_11
    :goto_9
    return-void
.end method
