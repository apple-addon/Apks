.class public final Lw1/C;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LU0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LU0/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/high16 v2, 0x41200000    # 10.0f

    .line 5
    .line 6
    invoke-direct {v0, v1, v1, v2, v2}, LU0/d;-><init>(FFFF)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lw1/C;->a:LU0/d;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Lw1/B;Loi/l;)LF/B;
    .locals 7

    .line 1
    const-string v0, "getAllUncoveredSemanticsNodesToIntObjectMap"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lw1/B;->a()Lw1/y;

    .line 7
    .line 8
    .line 9
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object p0, v2, Lw1/y;->c:Lo1/E;

    .line 11
    .line 12
    :try_start_1
    invoke-virtual {p0}, Lo1/E;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, LF/B;

    .line 26
    .line 27
    const/16 p0, 0x30

    .line 28
    .line 29
    invoke-direct {v3, p0}, LF/B;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lw1/o;

    .line 33
    .line 34
    invoke-direct {v1}, Lw1/o;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Lw1/y;->g()LU0/d;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, LC3/b;->l(LU0/d;)LO1/k;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v1, p0}, Lw1/o;->b(LO1/k;)V

    .line 46
    .line 47
    .line 48
    new-instance v6, Lw1/o;

    .line 49
    .line 50
    invoke-direct {v6}, Lw1/o;-><init>()V

    .line 51
    .line 52
    .line 53
    move-object v5, v2

    .line 54
    move-object v4, p1

    .line 55
    invoke-static/range {v1 .. v6}, Lw1/C;->b(Lw1/o;Lw1/y;LF/B;Loi/l;Lw1/y;Lw1/o;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 59
    .line 60
    .line 61
    return-object v3

    .line 62
    :cond_1
    :goto_0
    :try_start_2
    const-string p0, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>"

    .line 63
    .line 64
    sget-object p1, LF/l;->a:LF/B;

    .line 65
    .line 66
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    move-object p0, v0

    .line 75
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 76
    .line 77
    .line 78
    throw p0
.end method

.method public static final b(Lw1/o;Lw1/y;LF/B;Loi/l;Lw1/y;Lw1/o;)V
    .locals 10

    .line 1
    iget-object v0, p4, Lw1/y;->c:Lo1/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/E;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    iget-object v3, p4, Lw1/y;->c:Lo1/E;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v3}, Lo1/E;->b()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    move v0, v2

    .line 21
    :goto_0
    move-object v4, p0

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    move v0, v1

    .line 24
    goto :goto_0

    .line 25
    :goto_2
    iget-object p0, v4, Lw1/o;->a:Landroid/graphics/Region;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/graphics/Region;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    iget v6, p1, Lw1/y;->g:I

    .line 32
    .line 33
    iget v7, p4, Lw1/y;->g:I

    .line 34
    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    if-ne v7, v6, :cond_e

    .line 38
    .line 39
    :cond_2
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-boolean v0, p4, Lw1/y;->e:Z

    .line 42
    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    goto/16 :goto_7

    .line 46
    .line 47
    :cond_3
    invoke-virtual {p4}, Lw1/y;->f()Lo1/G0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    iget-object v0, v3, Lo1/E;->i0:Lo1/b0;

    .line 54
    .line 55
    iget-object v0, v0, Lo1/b0;->c:Lo1/v;

    .line 56
    .line 57
    invoke-virtual {v0}, Lo1/d0;->a2()LU0/d;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-interface {v0}, Lo1/j;->g()LO0/i$c;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sget-object v3, Lw1/p;->b:Lw1/K;

    .line 67
    .line 68
    iget-object v5, p4, Lw1/y;->d:Lw1/q;

    .line 69
    .line 70
    invoke-static {v5, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-eqz v3, :cond_5

    .line 75
    .line 76
    move v2, v1

    .line 77
    :cond_5
    iget-object v3, v0, LO0/i$c;->a:LO0/i$c;

    .line 78
    .line 79
    iget-boolean v3, v3, LO0/i$c;->H:Z

    .line 80
    .line 81
    if-nez v3, :cond_6

    .line 82
    .line 83
    sget-object v0, LU0/d;->e:LU0/d;

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    const/16 v3, 0x8

    .line 87
    .line 88
    if-nez v2, :cond_7

    .line 89
    .line 90
    invoke-static {v0, v3}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v2, v0, v1}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_3

    .line 103
    :cond_7
    invoke-static {v0, v3}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lo1/d0;->a2()LU0/d;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :goto_3
    invoke-static {v0}, LC3/b;->l(LU0/d;)LO1/k;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p5, v0}, Lw1/o;->b(LO1/k;)V

    .line 116
    .line 117
    .line 118
    const/4 v2, -0x1

    .line 119
    if-ne v7, v6, :cond_8

    .line 120
    .line 121
    move v7, v2

    .line 122
    :cond_8
    iget-object v3, p5, Lw1/o;->a:Landroid/graphics/Region;

    .line 123
    .line 124
    sget-object v5, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    .line 125
    .line 126
    invoke-virtual {v3, p0, v5}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-eqz v3, :cond_b

    .line 131
    .line 132
    new-instance v3, Lw1/A;

    .line 133
    .line 134
    invoke-virtual {p5}, Lw1/o;->a()LO1/k;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-direct {v3, p4, v5}, Lw1/A;-><init>(Lw1/y;LO1/k;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v7, v3}, LF/B;->i(ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    const/4 v3, 0x4

    .line 145
    invoke-static {v3, p4}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    sub-int/2addr v5, v1

    .line 154
    move v1, v5

    .line 155
    :goto_4
    if-ge v2, v1, :cond_a

    .line 156
    .line 157
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    invoke-interface {p3, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    check-cast v5, Ljava/lang/Boolean;

    .line 166
    .line 167
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_9

    .line 172
    .line 173
    move-object v5, p1

    .line 174
    move-object v6, p2

    .line 175
    move-object v7, p3

    .line 176
    move-object v9, p5

    .line 177
    goto :goto_5

    .line 178
    :cond_9
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    move-object v8, v5

    .line 183
    check-cast v8, Lw1/y;

    .line 184
    .line 185
    move-object v5, p1

    .line 186
    move-object v6, p2

    .line 187
    move-object v7, p3

    .line 188
    move-object v9, p5

    .line 189
    invoke-static/range {v4 .. v9}, Lw1/C;->b(Lw1/o;Lw1/y;LF/B;Loi/l;Lw1/y;Lw1/o;)V

    .line 190
    .line 191
    .line 192
    :goto_5
    add-int/lit8 v1, v1, -0x1

    .line 193
    .line 194
    move-object p1, v5

    .line 195
    move-object p2, v6

    .line 196
    move-object p3, v7

    .line 197
    move-object p5, v9

    .line 198
    goto :goto_4

    .line 199
    :cond_a
    invoke-static {p4}, Lw1/C;->d(Lw1/y;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_e

    .line 204
    .line 205
    sget-object p5, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 206
    .line 207
    iget p1, v0, LO1/k;->a:I

    .line 208
    .line 209
    iget p2, v0, LO1/k;->b:I

    .line 210
    .line 211
    iget p3, v0, LO1/k;->c:I

    .line 212
    .line 213
    iget p4, v0, LO1/k;->d:I

    .line 214
    .line 215
    invoke-virtual/range {p0 .. p5}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_b
    move-object v6, p2

    .line 220
    move-object v9, p5

    .line 221
    iget-boolean p0, p4, Lw1/y;->e:Z

    .line 222
    .line 223
    if-eqz p0, :cond_d

    .line 224
    .line 225
    invoke-virtual {p4}, Lw1/y;->l()Lw1/y;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    if-eqz p0, :cond_c

    .line 230
    .line 231
    iget-object p1, p0, Lw1/y;->c:Lo1/E;

    .line 232
    .line 233
    if-eqz p1, :cond_c

    .line 234
    .line 235
    invoke-virtual {p1}, Lo1/E;->h()Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-ne p1, v1, :cond_c

    .line 240
    .line 241
    invoke-virtual {p0}, Lw1/y;->g()LU0/d;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    goto :goto_6

    .line 246
    :cond_c
    sget-object p0, Lw1/C;->a:LU0/d;

    .line 247
    .line 248
    :goto_6
    new-instance p1, Lw1/A;

    .line 249
    .line 250
    invoke-static {p0}, LC3/b;->l(LU0/d;)LO1/k;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-direct {p1, p4, p0}, Lw1/A;-><init>(Lw1/y;LO1/k;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v6, v7, p1}, LF/B;->i(ILjava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_d
    if-ne v7, v2, :cond_e

    .line 262
    .line 263
    new-instance p0, Lw1/A;

    .line 264
    .line 265
    invoke-virtual {v9}, Lw1/o;->a()LO1/k;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    invoke-direct {p0, p4, p1}, Lw1/A;-><init>(Lw1/y;LO1/k;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v6, v7, p0}, LF/B;->i(ILjava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_e
    :goto_7
    return-void
.end method

.method public static final c(Lw1/y;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lw1/y;->d()Lo1/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lo1/d0;->D1()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-nez v0, :cond_2

    .line 15
    .line 16
    sget-object v0, Lw1/D;->a:Lw1/K;

    .line 17
    .line 18
    sget-object v0, Lw1/D;->p:Lw1/K;

    .line 19
    .line 20
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 21
    .line 22
    iget-object v2, p0, Lw1/q;->a:LF/K;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    sget-object v0, Lw1/D;->o:Lw1/K;

    .line 31
    .line 32
    iget-object p0, p0, Lw1/q;->a:LF/K;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    return v1

    .line 42
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method public static final d(Lw1/y;)Z
    .locals 14

    .line 1
    invoke-static {p0}, Lw1/C;->c(Lw1/y;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_4

    .line 7
    .line 8
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 9
    .line 10
    iget-boolean v0, p0, Lw1/q;->c:Z

    .line 11
    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-object p0, p0, Lw1/q;->a:LF/K;

    .line 15
    .line 16
    iget-object v0, p0, LF/V;->b:[Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v2, p0, LF/V;->c:[Ljava/lang/Object;

    .line 19
    .line 20
    iget-object p0, p0, LF/V;->a:[J

    .line 21
    .line 22
    array-length v3, p0

    .line 23
    add-int/lit8 v3, v3, -0x2

    .line 24
    .line 25
    if-ltz v3, :cond_4

    .line 26
    .line 27
    move v4, v1

    .line 28
    :goto_0
    aget-wide v5, p0, v4

    .line 29
    .line 30
    not-long v7, v5

    .line 31
    const/4 v9, 0x7

    .line 32
    shl-long/2addr v7, v9

    .line 33
    and-long/2addr v7, v5

    .line 34
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v7, v9

    .line 40
    cmp-long v7, v7, v9

    .line 41
    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    sub-int v7, v4, v3

    .line 45
    .line 46
    not-int v7, v7

    .line 47
    ushr-int/lit8 v7, v7, 0x1f

    .line 48
    .line 49
    const/16 v8, 0x8

    .line 50
    .line 51
    rsub-int/lit8 v7, v7, 0x8

    .line 52
    .line 53
    move v9, v1

    .line 54
    :goto_1
    if-ge v9, v7, :cond_1

    .line 55
    .line 56
    const-wide/16 v10, 0xff

    .line 57
    .line 58
    and-long/2addr v10, v5

    .line 59
    const-wide/16 v12, 0x80

    .line 60
    .line 61
    cmp-long v10, v10, v12

    .line 62
    .line 63
    if-gez v10, :cond_0

    .line 64
    .line 65
    shl-int/lit8 v10, v4, 0x3

    .line 66
    .line 67
    add-int/2addr v10, v9

    .line 68
    aget-object v11, v0, v10

    .line 69
    .line 70
    aget-object v10, v2, v10

    .line 71
    .line 72
    check-cast v11, Lw1/K;

    .line 73
    .line 74
    iget-boolean v10, v11, Lw1/K;->c:Z

    .line 75
    .line 76
    if-eqz v10, :cond_0

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_0
    shr-long/2addr v5, v8

    .line 80
    add-int/lit8 v9, v9, 0x1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    if-ne v7, v8, :cond_4

    .line 84
    .line 85
    :cond_2
    if-eq v4, v3, :cond_4

    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 91
    return p0

    .line 92
    :cond_4
    return v1
.end method
