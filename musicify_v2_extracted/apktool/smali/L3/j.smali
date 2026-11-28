.class public final LL3/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/J;


# instance fields
.field public final a:I

.field public final b:LL3/m;

.field public c:I


# direct methods
.method public constructor <init>(LL3/m;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL3/j;->b:LL3/m;

    .line 5
    .line 6
    iput p2, p0, LL3/j;->a:I

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, LL3/j;->c:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LI3/b0;LH3/f;I)I
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget v4, v0, LL3/j;->c:I

    .line 9
    .line 10
    const/4 v5, -0x3

    .line 11
    if-ne v4, v5, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    invoke-virtual {v2, v0}, LH3/a;->a(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, -0x4

    .line 18
    return v0

    .line 19
    :cond_0
    invoke-virtual {v0}, LL3/j;->c()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_e

    .line 24
    .line 25
    iget v4, v0, LL3/j;->c:I

    .line 26
    .line 27
    iget-object v0, v0, LL3/j;->b:LL3/m;

    .line 28
    .line 29
    invoke-virtual {v0}, LL3/m;->t()Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    goto/16 :goto_6

    .line 36
    .line 37
    :cond_1
    iget-object v6, v0, LL3/m;->L:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    const/4 v8, 0x0

    .line 44
    if-nez v7, :cond_8

    .line 45
    .line 46
    move v7, v8

    .line 47
    :goto_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    sub-int/2addr v9, v3

    .line 52
    if-ge v7, v9, :cond_4

    .line 53
    .line 54
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    check-cast v9, LL3/g;

    .line 59
    .line 60
    iget v9, v9, LL3/g;->k:I

    .line 61
    .line 62
    iget-object v10, v0, LL3/m;->Y:[LL3/m$b;

    .line 63
    .line 64
    array-length v10, v10

    .line 65
    move v11, v8

    .line 66
    :goto_1
    if-ge v11, v10, :cond_3

    .line 67
    .line 68
    iget-object v12, v0, LL3/m;->q0:[Z

    .line 69
    .line 70
    aget-boolean v12, v12, v11

    .line 71
    .line 72
    if-eqz v12, :cond_2

    .line 73
    .line 74
    iget-object v12, v0, LL3/m;->Y:[LL3/m$b;

    .line 75
    .line 76
    aget-object v12, v12, v11

    .line 77
    .line 78
    invoke-virtual {v12}, LR3/I;->w()J

    .line 79
    .line 80
    .line 81
    move-result-wide v12

    .line 82
    int-to-long v14, v9

    .line 83
    cmp-long v12, v12, v14

    .line 84
    .line 85
    if-nez v12, :cond_2

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    add-int/2addr v11, v3

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    add-int/2addr v7, v3

    .line 91
    goto :goto_0

    .line 92
    :cond_4
    :goto_2
    sget v9, LC3/d0;->a:I

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    if-gt v7, v9, :cond_7

    .line 99
    .line 100
    if-ltz v7, :cond_7

    .line 101
    .line 102
    if-eqz v7, :cond_5

    .line 103
    .line 104
    invoke-virtual {v6, v8, v7}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-interface {v7}, Ljava/util/List;->clear()V

    .line 109
    .line 110
    .line 111
    :cond_5
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    check-cast v7, LL3/g;

    .line 116
    .line 117
    iget-object v12, v7, LS3/b;->d:Lz3/r;

    .line 118
    .line 119
    iget-object v9, v0, LL3/m;->j0:Lz3/r;

    .line 120
    .line 121
    invoke-virtual {v12, v9}, Lz3/r;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-nez v9, :cond_6

    .line 126
    .line 127
    iget-object v9, v0, LL3/m;->x:LR3/z$a;

    .line 128
    .line 129
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    move-object v10, v9

    .line 133
    new-instance v9, LR3/t;

    .line 134
    .line 135
    iget-wide v13, v7, LS3/b;->g:J

    .line 136
    .line 137
    invoke-static {v13, v14}, LC3/d0;->e0(J)J

    .line 138
    .line 139
    .line 140
    move-result-wide v15

    .line 141
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    move-object v11, v10

    .line 147
    const/4 v10, 0x1

    .line 148
    move-object v13, v11

    .line 149
    iget v11, v0, LL3/m;->b:I

    .line 150
    .line 151
    move-object v14, v13

    .line 152
    iget v13, v7, LS3/b;->e:I

    .line 153
    .line 154
    iget-object v7, v7, LS3/b;->f:Ljava/lang/Object;

    .line 155
    .line 156
    move-object/from16 v19, v14

    .line 157
    .line 158
    move-object v14, v7

    .line 159
    move-object/from16 v7, v19

    .line 160
    .line 161
    invoke-direct/range {v9 .. v18}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 162
    .line 163
    .line 164
    new-instance v10, LJ4/X0;

    .line 165
    .line 166
    invoke-direct {v10, v7, v3, v9}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v7, v10}, LR3/z$a;->a(LC3/o;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    iput-object v12, v0, LL3/m;->j0:Lz3/r;

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 178
    .line 179
    .line 180
    throw v0

    .line 181
    :cond_8
    :goto_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    if-nez v7, :cond_9

    .line 186
    .line 187
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    check-cast v7, LL3/g;

    .line 192
    .line 193
    invoke-virtual {v7}, LL3/g;->c()Z

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    if-nez v7, :cond_9

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_9
    iget-object v5, v0, LL3/m;->Y:[LL3/m$b;

    .line 201
    .line 202
    aget-object v5, v5, v4

    .line 203
    .line 204
    iget-boolean v7, v0, LL3/m;->w0:Z

    .line 205
    .line 206
    move/from16 v9, p3

    .line 207
    .line 208
    invoke-virtual {v5, v1, v2, v9, v7}, LR3/I;->x(LI3/b0;LH3/f;IZ)I

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    const/4 v5, -0x5

    .line 213
    if-ne v2, v5, :cond_d

    .line 214
    .line 215
    iget-object v5, v1, LI3/b0;->b:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v5, Lz3/r;

    .line 218
    .line 219
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    .line 221
    .line 222
    iget v7, v0, LL3/m;->e0:I

    .line 223
    .line 224
    if-ne v4, v7, :cond_c

    .line 225
    .line 226
    iget-object v7, v0, LL3/m;->Y:[LL3/m$b;

    .line 227
    .line 228
    aget-object v4, v7, v4

    .line 229
    .line 230
    invoke-virtual {v4}, LR3/I;->w()J

    .line 231
    .line 232
    .line 233
    move-result-wide v9

    .line 234
    invoke-static {v9, v10}, LYf/b;->i1(J)I

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    if-ge v8, v7, :cond_a

    .line 243
    .line 244
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    check-cast v7, LL3/g;

    .line 249
    .line 250
    iget v7, v7, LL3/g;->k:I

    .line 251
    .line 252
    if-eq v7, v4, :cond_a

    .line 253
    .line 254
    add-int/2addr v8, v3

    .line 255
    goto :goto_4

    .line 256
    :cond_a
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    if-ge v8, v3, :cond_b

    .line 261
    .line 262
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, LL3/g;

    .line 267
    .line 268
    iget-object v0, v0, LS3/b;->d:Lz3/r;

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_b
    iget-object v0, v0, LL3/m;->i0:Lz3/r;

    .line 272
    .line 273
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    :goto_5
    invoke-virtual {v5, v0}, Lz3/r;->d(Lz3/r;)Lz3/r;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    :cond_c
    iput-object v5, v1, LI3/b0;->b:Ljava/lang/Object;

    .line 281
    .line 282
    :cond_d
    return v2

    .line 283
    :cond_e
    :goto_6
    return v5
.end method

.method public final b()V
    .locals 6

    .line 1
    iget v0, p0, LL3/j;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LL3/j;->b:LL3/m;

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v4, "bindSampleQueueToSampleStream() trackGroupIndex: "

    .line 18
    .line 19
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget v4, p0, LL3/j;->a:I

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, LL3/m;->l()V

    .line 35
    .line 36
    .line 37
    iget-object v3, v0, LL3/m;->n0:[I

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, LL3/m;->n0:[I

    .line 43
    .line 44
    aget v3, v3, v4

    .line 45
    .line 46
    const/4 v5, -0x2

    .line 47
    if-ne v3, v2, :cond_2

    .line 48
    .line 49
    iget-object v1, v0, LL3/m;->m0:Ljava/util/Set;

    .line 50
    .line 51
    iget-object v0, v0, LL3/m;->l0:LR3/T;

    .line 52
    .line 53
    invoke-virtual {v0, v4}, LR3/T;->a(I)Lz3/N;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    const/4 v3, -0x3

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    :goto_1
    move v3, v5

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    iget-object v0, v0, LL3/m;->q0:[Z

    .line 68
    .line 69
    aget-boolean v2, v0, v3

    .line 70
    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    aput-boolean v1, v0, v3

    .line 75
    .line 76
    :goto_2
    iput v3, p0, LL3/j;->c:I

    .line 77
    .line 78
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget p0, p0, LL3/j;->c:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, -0x3

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, -0x2

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final isReady()Z
    .locals 2

    .line 1
    iget v0, p0, LL3/j;->c:I

    .line 2
    .line 3
    const/4 v1, -0x3

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, LL3/j;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, LL3/j;->c:I

    .line 13
    .line 14
    iget-object p0, p0, LL3/j;->b:LL3/m;

    .line 15
    .line 16
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 23
    .line 24
    aget-object v0, v1, v0

    .line 25
    .line 26
    iget-boolean p0, p0, LL3/m;->w0:Z

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LR3/I;->t(Z)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method public final maybeThrowError()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LL3/j;->c:I

    .line 2
    .line 3
    iget-object v1, p0, LL3/j;->b:LL3/m;

    .line 4
    .line 5
    const/4 v2, -0x2

    .line 6
    if-eq v0, v2, :cond_3

    .line 7
    .line 8
    const/4 p0, -0x1

    .line 9
    if-ne v0, p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LL3/m;->v()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 p0, -0x3

    .line 16
    if-eq v0, p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v1}, LL3/m;->v()V

    .line 19
    .line 20
    .line 21
    iget-object p0, v1, LL3/m;->Y:[LL3/m$b;

    .line 22
    .line 23
    aget-object p0, p0, v0

    .line 24
    .line 25
    iget-object v0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    if-eq v0, v1, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object p0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 38
    .line 39
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/f;->getError()Landroidx/media3/exoplayer/drm/f$a;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    throw p0

    .line 47
    :cond_2
    :goto_0
    return-void

    .line 48
    :cond_3
    new-instance v0, LL3/o;

    .line 49
    .line 50
    invoke-virtual {v1}, LL3/m;->l()V

    .line 51
    .line 52
    .line 53
    iget-object v1, v1, LL3/m;->l0:LR3/T;

    .line 54
    .line 55
    iget p0, p0, LL3/j;->a:I

    .line 56
    .line 57
    invoke-virtual {v1, p0}, LR3/T;->a(I)Lz3/N;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iget-object p0, p0, Lz3/N;->d:[Lz3/r;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    aget-object p0, p0, v1

    .line 65
    .line 66
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 67
    .line 68
    const-string v1, "Unable to bind a sample queue to TrackGroup with MIME type "

    .line 69
    .line 70
    const-string v2, "."

    .line 71
    .line 72
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v0
.end method

.method public final skipData(J)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LL3/j;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    iget v0, p0, LL3/j;->c:I

    .line 8
    .line 9
    iget-object p0, p0, LL3/j;->b:LL3/m;

    .line 10
    .line 11
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 19
    .line 20
    aget-object v1, v1, v0

    .line 21
    .line 22
    iget-boolean v2, p0, LL3/m;->w0:Z

    .line 23
    .line 24
    invoke-virtual {v1, p1, p2, v2}, LR3/I;->r(JZ)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget-object p0, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 29
    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p2, 0x1

    .line 40
    invoke-static {p2, p0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_4

    .line 54
    .line 55
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    move-object p0, p2

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 68
    :goto_1
    check-cast p0, LL3/g;

    .line 69
    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, LL3/g;->c()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_5

    .line 77
    .line 78
    invoke-virtual {v1}, LR3/I;->p()I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    invoke-virtual {p0, v0}, LL3/g;->b(I)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    sub-int/2addr p0, p2

    .line 87
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    :cond_5
    invoke-virtual {v1, p1}, LR3/I;->C(I)V

    .line 92
    .line 93
    .line 94
    return p1

    .line 95
    :cond_6
    :goto_2
    const/4 p0, 0x0

    .line 96
    return p0
.end method
