.class public final LE1/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# direct methods
.method public static final b(Lo1/L;Lm1/a;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lo1/L;->p0()Lo1/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "Child of "

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, " cannot be null when calculating alignment line"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0}, Lo1/L;->w0()Lm1/b0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Lm1/b0;->j()Ljava/util/Map;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/high16 v2, -0x80000000

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lo1/L;->w0()Lm1/b0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, Lm1/b0;->j()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/Integer;

    .line 59
    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_1
    invoke-virtual {v0, p1}, Lo1/L;->h(Lm1/a;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ne v1, v2, :cond_3

    .line 72
    .line 73
    :cond_2
    return v2

    .line 74
    :cond_3
    const/4 v2, 0x1

    .line 75
    iput-boolean v2, v0, Lo1/L;->k:Z

    .line 76
    .line 77
    iput-boolean v2, p0, Lo1/L;->l:Z

    .line 78
    .line 79
    invoke-virtual {p0}, Lo1/L;->O0()V

    .line 80
    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    iput-boolean v2, v0, Lo1/L;->k:Z

    .line 84
    .line 85
    iput-boolean v2, p0, Lo1/L;->l:Z

    .line 86
    .line 87
    instance-of p0, p1, Lm1/o;

    .line 88
    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0}, Lo1/L;->B0()J

    .line 92
    .line 93
    .line 94
    move-result-wide p0

    .line 95
    const-wide v2, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    and-long/2addr p0, v2

    .line 101
    long-to-int p0, p0

    .line 102
    add-int/2addr v1, p0

    .line 103
    return v1

    .line 104
    :cond_4
    invoke-virtual {v0}, Lo1/L;->B0()J

    .line 105
    .line 106
    .line 107
    move-result-wide p0

    .line 108
    const/16 v0, 0x20

    .line 109
    .line 110
    shr-long/2addr p0, v0

    .line 111
    long-to-int p0, p0

    .line 112
    add-int/2addr v1, p0

    .line 113
    return v1
.end method

.method public static final c(Loi/a;Lz0/n;)LY2/e;
    .locals 2

    .line 1
    const v0, -0xe770305

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 5
    .line 6
    .line 7
    const v0, -0x4cc22cdb

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Lz0/n;->K()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1}, Lz0/n;->N()V

    .line 22
    .line 23
    .line 24
    new-instance v1, LY2/e;

    .line 25
    .line 26
    invoke-direct {v1, v0, p0}, LY2/e;-><init>(Ljava/lang/String;Loi/a;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Lz0/n;->N()V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public static final d(LW/K0$a;IILjava/util/ArrayList;LF/i;IIIILoi/l;)Ljava/util/List;
    .locals 19

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz p0, :cond_13

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-nez v5, :cond_13

    .line 17
    .line 18
    iget v5, v2, LF/i;->b:I

    .line 19
    .line 20
    if-eqz v5, :cond_13

    .line 21
    .line 22
    sub-int v6, p2, v0

    .line 23
    .line 24
    const/4 v7, -0x1

    .line 25
    const/4 v8, 0x0

    .line 26
    if-ltz v6, :cond_3

    .line 27
    .line 28
    if-nez v5, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-static {v8, v5}, Lui/j;->n(II)Lui/f;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    iget v6, v5, Lui/d;->a:I

    .line 36
    .line 37
    iget v5, v5, Lui/d;->b:I

    .line 38
    .line 39
    move v9, v7

    .line 40
    if-gt v6, v5, :cond_1

    .line 41
    .line 42
    :goto_0
    invoke-virtual {v2, v6}, LF/i;->b(I)I

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    if-gt v10, v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2, v6}, LF/i;->b(I)I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-eq v6, v5, :cond_1

    .line 53
    .line 54
    add-int/2addr v6, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    if-ne v9, v7, :cond_2

    .line 57
    .line 58
    sget-object v0, LF/j;->a:LF/A;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    sget-object v0, LF/j;->a:LF/A;

    .line 62
    .line 63
    new-instance v0, LF/A;

    .line 64
    .line 65
    invoke-direct {v0, v4}, LF/A;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v9}, LF/A;->e(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    :goto_1
    sget-object v0, LF/j;->a:LF/A;

    .line 73
    .line 74
    :goto_2
    new-instance v5, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v6, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    invoke-direct {v6, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    move v10, v8

    .line 93
    :goto_3
    if-ge v10, v9, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    move-object v12, v11

    .line 100
    check-cast v12, LW/Y;

    .line 101
    .line 102
    invoke-interface {v12}, LW/Y;->getIndex()I

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    iget-object v13, v2, LF/i;->a:[I

    .line 107
    .line 108
    iget v14, v2, LF/i;->b:I

    .line 109
    .line 110
    move v15, v8

    .line 111
    :goto_4
    if-ge v15, v14, :cond_5

    .line 112
    .line 113
    move/from16 p6, v4

    .line 114
    .line 115
    aget v4, v13, v15

    .line 116
    .line 117
    if-ne v4, v12, :cond_4

    .line 118
    .line 119
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_4
    add-int/lit8 v15, v15, 0x1

    .line 124
    .line 125
    move/from16 v4, p6

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_5
    move/from16 p6, v4

    .line 129
    .line 130
    :goto_5
    add-int/lit8 v10, v10, 0x1

    .line 131
    .line 132
    move/from16 v4, p6

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_6
    move/from16 p6, v4

    .line 136
    .line 137
    iget-object v2, v0, LF/i;->a:[I

    .line 138
    .line 139
    iget v0, v0, LF/i;->b:I

    .line 140
    .line 141
    move v4, v8

    .line 142
    :goto_6
    if-ge v4, v0, :cond_12

    .line 143
    .line 144
    aget v9, v2, v4

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    move v11, v8

    .line 151
    :goto_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v12

    .line 155
    if-eqz v12, :cond_8

    .line 156
    .line 157
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    check-cast v12, LW/Y;

    .line 162
    .line 163
    invoke-interface {v12}, LW/Y;->getIndex()I

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    if-ne v12, v9, :cond_7

    .line 168
    .line 169
    goto :goto_8

    .line 170
    :cond_7
    add-int/lit8 v11, v11, 0x1

    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_8
    move v11, v7

    .line 174
    :goto_8
    if-ne v11, v7, :cond_9

    .line 175
    .line 176
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    move-object/from16 v12, p9

    .line 181
    .line 182
    invoke-interface {v12, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    check-cast v10, LW/Y;

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_9
    move-object/from16 v12, p9

    .line 190
    .line 191
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    check-cast v10, LW/Y;

    .line 196
    .line 197
    :goto_9
    invoke-interface {v10}, LW/Y;->j()I

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    const/16 p0, 0x20

    .line 202
    .line 203
    if-ne v11, v7, :cond_a

    .line 204
    .line 205
    const-wide p1, 0xffffffffL

    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    const/high16 v11, -0x80000000

    .line 211
    .line 212
    goto :goto_b

    .line 213
    :cond_a
    invoke-interface {v10, v8}, LW/Y;->m(I)J

    .line 214
    .line 215
    .line 216
    move-result-wide v17

    .line 217
    invoke-interface {v10}, LW/Y;->g()Z

    .line 218
    .line 219
    .line 220
    move-result v11

    .line 221
    if-eqz v11, :cond_b

    .line 222
    .line 223
    const-wide p1, 0xffffffffL

    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    and-long v14, v17, p1

    .line 229
    .line 230
    :goto_a
    long-to-int v11, v14

    .line 231
    goto :goto_b

    .line 232
    :cond_b
    const-wide p1, 0xffffffffL

    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    shr-long v14, v17, p0

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :goto_b
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 241
    .line 242
    .line 243
    move-result v14

    .line 244
    move v15, v8

    .line 245
    :goto_c
    if-ge v15, v14, :cond_d

    .line 246
    .line 247
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v16

    .line 251
    move-object/from16 v17, v16

    .line 252
    .line 253
    check-cast v17, LW/Y;

    .line 254
    .line 255
    invoke-interface/range {v17 .. v17}, LW/Y;->getIndex()I

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eq v7, v9, :cond_c

    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_c
    add-int/lit8 v15, v15, 0x1

    .line 263
    .line 264
    const/4 v7, -0x1

    .line 265
    goto :goto_c

    .line 266
    :cond_d
    const/16 v16, 0x0

    .line 267
    .line 268
    :goto_d
    move-object/from16 v7, v16

    .line 269
    .line 270
    check-cast v7, LW/Y;

    .line 271
    .line 272
    if-eqz v7, :cond_f

    .line 273
    .line 274
    invoke-interface {v7, v8}, LW/Y;->m(I)J

    .line 275
    .line 276
    .line 277
    move-result-wide v14

    .line 278
    invoke-interface {v7}, LW/Y;->g()Z

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    if-eqz v7, :cond_e

    .line 283
    .line 284
    and-long v14, v14, p1

    .line 285
    .line 286
    :goto_e
    long-to-int v7, v14

    .line 287
    goto :goto_f

    .line 288
    :cond_e
    shr-long v14, v14, p0

    .line 289
    .line 290
    goto :goto_e

    .line 291
    :goto_f
    const/high16 v9, -0x80000000

    .line 292
    .line 293
    goto :goto_10

    .line 294
    :cond_f
    const/high16 v7, -0x80000000

    .line 295
    .line 296
    goto :goto_f

    .line 297
    :goto_10
    if-ne v11, v9, :cond_10

    .line 298
    .line 299
    neg-int v11, v3

    .line 300
    goto :goto_11

    .line 301
    :cond_10
    neg-int v14, v3

    .line 302
    invoke-static {v14, v11}, Ljava/lang/Math;->max(II)I

    .line 303
    .line 304
    .line 305
    move-result v11

    .line 306
    :goto_11
    if-eq v7, v9, :cond_11

    .line 307
    .line 308
    sub-int/2addr v7, v13

    .line 309
    invoke-static {v11, v7}, Ljava/lang/Math;->min(II)I

    .line 310
    .line 311
    .line 312
    move-result v11

    .line 313
    :cond_11
    invoke-interface {v10}, LW/Y;->l()V

    .line 314
    .line 315
    .line 316
    move/from16 v7, p7

    .line 317
    .line 318
    move/from16 v9, p8

    .line 319
    .line 320
    invoke-interface {v10, v11, v8, v7, v9}, LW/Y;->i(IIII)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    add-int/lit8 v4, v4, 0x1

    .line 327
    .line 328
    const/4 v7, -0x1

    .line 329
    goto/16 :goto_6

    .line 330
    .line 331
    :cond_12
    return-object v5

    .line 332
    :cond_13
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 333
    .line 334
    return-object v0
.end method

.method public static final e(LMi/b;LMi/a;LEi/e;Ldj/f;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "from"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scopeOwner"

    .line 12
    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "name"

    .line 17
    .line 18
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final f(LMi/b;LMi/a;LEi/I;Ldj/f;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "from"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scopeOwner"

    .line 12
    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "name"

    .line 17
    .line 18
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, LEi/I;->c()Ldj/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 26
    .line 27
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p3}, Ldj/f;->e()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string p2, "asString(...)"

    .line 34
    .line 35
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p1, "packageFqName"

    .line 39
    .line 40
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final g(LE1/L;)Landroid/view/inputmethod/ExtractedText;
    .locals 4

    .line 1
    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LE1/L;->a:Lz1/c;

    .line 7
    .line 8
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    .line 23
    .line 24
    iget-wide v1, p0, LE1/L;->b:J

    .line 25
    .line 26
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    iput v3, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    .line 31
    .line 32
    invoke-static {v1, v2}, Lz1/W;->f(J)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    .line 37
    .line 38
    iget-object p0, p0, LE1/L;->a:Lz1/c;

    .line 39
    .line 40
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 41
    .line 42
    const/16 v1, 0xa

    .line 43
    .line 44
    invoke-static {p0, v1}, LGj/A;->G(Ljava/lang/CharSequence;C)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    xor-int/lit8 p0, p0, 0x1

    .line 49
    .line 50
    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    .line 51
    .line 52
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->b0()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
