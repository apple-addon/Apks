.class public final LV/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV/E;
.implements Lm1/b0;


# instance fields
.field public final a:LV/J;

.field public final b:I

.field public final c:Z

.field public final d:F

.field public final e:Lm1/b0;

.field public final f:F

.field public final g:Z

.field public final h:LNj/G;

.field public final i:LO1/c;

.field public final j:I

.field public final k:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "LO1/a;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final l:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Ljava/lang/Object;

.field public final n:I

.field public final o:I

.field public final p:I

.field public final q:LO/D0;

.field public final r:I

.field public final s:I


# direct methods
.method public constructor <init>(LV/J;IZFLm1/b0;FZLNj/G;LO1/c;ILoi/l;Loi/l;Ljava/util/List;IIILO/D0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/H;->a:LV/J;

    .line 5
    .line 6
    iput p2, p0, LV/H;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, LV/H;->c:Z

    .line 9
    .line 10
    iput p4, p0, LV/H;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LV/H;->e:Lm1/b0;

    .line 13
    .line 14
    iput p6, p0, LV/H;->f:F

    .line 15
    .line 16
    iput-boolean p7, p0, LV/H;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, LV/H;->h:LNj/G;

    .line 19
    .line 20
    iput-object p9, p0, LV/H;->i:LO1/c;

    .line 21
    .line 22
    iput p10, p0, LV/H;->j:I

    .line 23
    .line 24
    iput-object p11, p0, LV/H;->k:Loi/l;

    .line 25
    .line 26
    iput-object p12, p0, LV/H;->l:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, LV/H;->m:Ljava/lang/Object;

    .line 29
    .line 30
    iput p14, p0, LV/H;->n:I

    .line 31
    .line 32
    iput p15, p0, LV/H;->o:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, LV/H;->p:I

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, LV/H;->q:LO/D0;

    .line 41
    .line 42
    move/from16 p1, p18

    .line 43
    .line 44
    iput p1, p0, LV/H;->r:I

    .line 45
    .line 46
    move/from16 p1, p19

    .line 47
    .line 48
    iput p1, p0, LV/H;->s:I

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final a()LO/D0;
    .locals 0

    .line 1
    iget-object p0, p0, LV/H;->q:LO/D0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c()J
    .locals 6

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    int-to-long v0, v0

    .line 12
    const/16 v2, 0x20

    .line 13
    .line 14
    shl-long/2addr v0, v2

    .line 15
    int-to-long v2, p0

    .line 16
    const-wide v4, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v2, v4

    .line 22
    or-long/2addr v0, v2

    .line 23
    return-wide v0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->n:I

    .line 2
    .line 3
    neg-int p0, p0

    .line 4
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->r:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final h()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LV/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LV/H;->m:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public final j()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->j()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final k()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->p:I

    .line 2
    .line 3
    return p0
.end method

.method public final l()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->s:I

    .line 2
    .line 3
    return p0
.end method

.method public final m()I
    .locals 0

    .line 1
    iget p0, p0, LV/H;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public final n()V
    .locals 0

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lm1/H0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LV/H;->e:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->o()Loi/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final p(IZ)LV/H;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v0, LV/H;->g:Z

    .line 6
    .line 7
    if-nez v2, :cond_c

    .line 8
    .line 9
    iget-object v2, v0, LV/H;->m:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_c

    .line 16
    .line 17
    iget-object v3, v0, LV/H;->a:LV/J;

    .line 18
    .line 19
    if-eqz v3, :cond_c

    .line 20
    .line 21
    iget v4, v0, LV/H;->b:I

    .line 22
    .line 23
    sub-int v5, v4, v1

    .line 24
    .line 25
    if-ltz v5, :cond_c

    .line 26
    .line 27
    iget v3, v3, LV/J;->g:I

    .line 28
    .line 29
    if-ge v5, v3, :cond_c

    .line 30
    .line 31
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, LV/I;

    .line 36
    .line 37
    invoke-static {v2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LV/I;

    .line 42
    .line 43
    iget-boolean v6, v3, LV/I;->x:Z

    .line 44
    .line 45
    if-nez v6, :cond_c

    .line 46
    .line 47
    iget-boolean v6, v4, LV/I;->x:Z

    .line 48
    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    goto/16 :goto_c

    .line 52
    .line 53
    :cond_0
    iget v6, v0, LV/H;->o:I

    .line 54
    .line 55
    iget v7, v0, LV/H;->n:I

    .line 56
    .line 57
    iget-object v8, v0, LV/H;->q:LO/D0;

    .line 58
    .line 59
    if-gez v1, :cond_1

    .line 60
    .line 61
    invoke-static {v3, v8}, LJi/e;->f(LV/n;LO/D0;)I

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    iget v3, v3, LV/I;->p:I

    .line 66
    .line 67
    add-int/2addr v9, v3

    .line 68
    sub-int/2addr v9, v7

    .line 69
    invoke-static {v4, v8}, LJi/e;->f(LV/n;LO/D0;)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    iget v4, v4, LV/I;->p:I

    .line 74
    .line 75
    add-int/2addr v3, v4

    .line 76
    sub-int/2addr v3, v6

    .line 77
    invoke-static {v9, v3}, Ljava/lang/Math;->min(II)I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    neg-int v4, v1

    .line 82
    if-le v3, v4, :cond_c

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    invoke-static {v3, v8}, LJi/e;->f(LV/n;LO/D0;)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    sub-int/2addr v7, v3

    .line 90
    invoke-static {v4, v8}, LJi/e;->f(LV/n;LO/D0;)I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    sub-int/2addr v6, v3

    .line 95
    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-le v3, v1, :cond_c

    .line 100
    .line 101
    :goto_0
    move-object v3, v2

    .line 102
    check-cast v3, Ljava/util/Collection;

    .line 103
    .line 104
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    const/4 v6, 0x0

    .line 109
    :goto_1
    if-ge v6, v3, :cond_9

    .line 110
    .line 111
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    check-cast v7, LV/I;

    .line 116
    .line 117
    iget-boolean v8, v7, LV/I;->x:Z

    .line 118
    .line 119
    if-eqz v8, :cond_2

    .line 120
    .line 121
    move-object v14, v2

    .line 122
    move/from16 v19, v3

    .line 123
    .line 124
    move v9, v5

    .line 125
    goto/16 :goto_9

    .line 126
    .line 127
    :cond_2
    iget-wide v8, v7, LV/I;->u:J

    .line 128
    .line 129
    iget-boolean v10, v7, LV/I;->c:Z

    .line 130
    .line 131
    const/16 v11, 0x20

    .line 132
    .line 133
    if-eqz v10, :cond_3

    .line 134
    .line 135
    shr-long v12, v8, v11

    .line 136
    .line 137
    long-to-int v12, v12

    .line 138
    goto :goto_2

    .line 139
    :cond_3
    shr-long v12, v8, v11

    .line 140
    .line 141
    long-to-int v12, v12

    .line 142
    add-int/2addr v12, v1

    .line 143
    :goto_2
    const-wide v13, 0xffffffffL

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    if-eqz v10, :cond_4

    .line 149
    .line 150
    and-long/2addr v8, v13

    .line 151
    long-to-int v8, v8

    .line 152
    add-int/2addr v8, v1

    .line 153
    :goto_3
    move v9, v5

    .line 154
    goto :goto_4

    .line 155
    :cond_4
    and-long/2addr v8, v13

    .line 156
    long-to-int v8, v8

    .line 157
    goto :goto_3

    .line 158
    :goto_4
    int-to-long v4, v12

    .line 159
    shl-long/2addr v4, v11

    .line 160
    move/from16 v16, v11

    .line 161
    .line 162
    int-to-long v11, v8

    .line 163
    and-long/2addr v11, v13

    .line 164
    or-long/2addr v4, v11

    .line 165
    iput-wide v4, v7, LV/I;->u:J

    .line 166
    .line 167
    if-eqz p2, :cond_8

    .line 168
    .line 169
    iget-object v4, v7, LV/I;->h:Ljava/util/List;

    .line 170
    .line 171
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    const/4 v5, 0x0

    .line 176
    :goto_5
    if-ge v5, v4, :cond_8

    .line 177
    .line 178
    iget-object v8, v7, LV/I;->k:LW/A;

    .line 179
    .line 180
    iget-object v11, v7, LV/I;->b:Ljava/lang/Object;

    .line 181
    .line 182
    invoke-virtual {v8, v5, v11}, LW/A;->a(ILjava/lang/Object;)LW/s;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    if-eqz v8, :cond_7

    .line 187
    .line 188
    iget-wide v11, v8, LW/s;->l:J

    .line 189
    .line 190
    if-eqz v10, :cond_5

    .line 191
    .line 192
    move-wide/from16 v17, v13

    .line 193
    .line 194
    shr-long v13, v11, v16

    .line 195
    .line 196
    long-to-int v13, v13

    .line 197
    goto :goto_6

    .line 198
    :cond_5
    move-wide/from16 v17, v13

    .line 199
    .line 200
    shr-long v13, v11, v16

    .line 201
    .line 202
    long-to-int v13, v13

    .line 203
    add-int/2addr v13, v1

    .line 204
    :goto_6
    if-eqz v10, :cond_6

    .line 205
    .line 206
    and-long v11, v11, v17

    .line 207
    .line 208
    long-to-int v11, v11

    .line 209
    add-int/2addr v11, v1

    .line 210
    goto :goto_7

    .line 211
    :cond_6
    and-long v11, v11, v17

    .line 212
    .line 213
    long-to-int v11, v11

    .line 214
    :goto_7
    int-to-long v12, v13

    .line 215
    shl-long v12, v12, v16

    .line 216
    .line 217
    move-object v14, v2

    .line 218
    move/from16 v19, v3

    .line 219
    .line 220
    int-to-long v2, v11

    .line 221
    and-long v2, v2, v17

    .line 222
    .line 223
    or-long/2addr v2, v12

    .line 224
    iput-wide v2, v8, LW/s;->l:J

    .line 225
    .line 226
    goto :goto_8

    .line 227
    :cond_7
    move/from16 v19, v3

    .line 228
    .line 229
    move-wide/from16 v17, v13

    .line 230
    .line 231
    move-object v14, v2

    .line 232
    :goto_8
    add-int/lit8 v5, v5, 0x1

    .line 233
    .line 234
    move-object v2, v14

    .line 235
    move-wide/from16 v13, v17

    .line 236
    .line 237
    move/from16 v3, v19

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_8
    move-object v14, v2

    .line 241
    move/from16 v19, v3

    .line 242
    .line 243
    :goto_9
    add-int/lit8 v6, v6, 0x1

    .line 244
    .line 245
    move v5, v9

    .line 246
    move-object v2, v14

    .line 247
    move/from16 v3, v19

    .line 248
    .line 249
    goto/16 :goto_1

    .line 250
    .line 251
    :cond_9
    move-object v14, v2

    .line 252
    move v9, v5

    .line 253
    iget-boolean v2, v0, LV/H;->c:Z

    .line 254
    .line 255
    if-nez v2, :cond_b

    .line 256
    .line 257
    if-lez v1, :cond_a

    .line 258
    .line 259
    goto :goto_a

    .line 260
    :cond_a
    const/4 v6, 0x0

    .line 261
    goto :goto_b

    .line 262
    :cond_b
    :goto_a
    const/4 v4, 0x1

    .line 263
    move v6, v4

    .line 264
    :goto_b
    int-to-float v7, v1

    .line 265
    new-instance v3, LV/H;

    .line 266
    .line 267
    iget-object v12, v0, LV/H;->i:LO1/c;

    .line 268
    .line 269
    move-object/from16 v16, v14

    .line 270
    .line 271
    iget-object v14, v0, LV/H;->k:Loi/l;

    .line 272
    .line 273
    iget-object v15, v0, LV/H;->l:Loi/l;

    .line 274
    .line 275
    iget v1, v0, LV/H;->r:I

    .line 276
    .line 277
    iget v2, v0, LV/H;->s:I

    .line 278
    .line 279
    iget-object v4, v0, LV/H;->a:LV/J;

    .line 280
    .line 281
    iget-object v8, v0, LV/H;->e:Lm1/b0;

    .line 282
    .line 283
    move v5, v9

    .line 284
    iget v9, v0, LV/H;->f:F

    .line 285
    .line 286
    iget-boolean v10, v0, LV/H;->g:Z

    .line 287
    .line 288
    iget-object v11, v0, LV/H;->h:LNj/G;

    .line 289
    .line 290
    iget v13, v0, LV/H;->j:I

    .line 291
    .line 292
    move/from16 v21, v1

    .line 293
    .line 294
    iget v1, v0, LV/H;->n:I

    .line 295
    .line 296
    move/from16 v17, v1

    .line 297
    .line 298
    iget v1, v0, LV/H;->o:I

    .line 299
    .line 300
    move/from16 v18, v1

    .line 301
    .line 302
    iget v1, v0, LV/H;->p:I

    .line 303
    .line 304
    iget-object v0, v0, LV/H;->q:LO/D0;

    .line 305
    .line 306
    move-object/from16 v20, v0

    .line 307
    .line 308
    move/from16 v19, v1

    .line 309
    .line 310
    move/from16 v22, v2

    .line 311
    .line 312
    invoke-direct/range {v3 .. v22}, LV/H;-><init>(LV/J;IZFLm1/b0;FZLNj/G;LO1/c;ILoi/l;Loi/l;Ljava/util/List;IIILO/D0;II)V

    .line 313
    .line 314
    .line 315
    return-object v3

    .line 316
    :cond_c
    :goto_c
    const/4 v0, 0x0

    .line 317
    return-object v0
.end method
