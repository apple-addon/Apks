.class public final LKf/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;
.implements Lcom/google/android/gms/internal/measurement/R3;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LKf/f;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final d(Lt7/i;LU4/e;LU/L;ILz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v10, p5

    .line 8
    .line 9
    const-string v0, "pagingItems"

    .line 10
    .line 11
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v0, -0x6728647b

    .line 15
    .line 16
    .line 17
    move-object/from16 v4, p4

    .line 18
    .line 19
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v11

    .line 23
    and-int/lit8 v0, v10, 0x6

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int/2addr v0, v10

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v0, v10

    .line 39
    :goto_1
    and-int/lit8 v5, v10, 0x30

    .line 40
    .line 41
    if-nez v5, :cond_4

    .line 42
    .line 43
    and-int/lit8 v5, v10, 0x40

    .line 44
    .line 45
    if-nez v5, :cond_2

    .line 46
    .line 47
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    :goto_2
    if-eqz v5, :cond_3

    .line 57
    .line 58
    const/16 v5, 0x20

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/16 v5, 0x10

    .line 62
    .line 63
    :goto_3
    or-int/2addr v0, v5

    .line 64
    :cond_4
    and-int/lit16 v5, v10, 0x180

    .line 65
    .line 66
    if-nez v5, :cond_6

    .line 67
    .line 68
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_5

    .line 73
    .line 74
    const/16 v5, 0x100

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_5
    const/16 v5, 0x80

    .line 78
    .line 79
    :goto_4
    or-int/2addr v0, v5

    .line 80
    :cond_6
    and-int/lit16 v5, v10, 0xc00

    .line 81
    .line 82
    if-nez v5, :cond_8

    .line 83
    .line 84
    move/from16 v5, p3

    .line 85
    .line 86
    invoke-virtual {v11, v5}, Lz0/q;->e(I)Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_7

    .line 91
    .line 92
    const/16 v9, 0x800

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    const/16 v9, 0x400

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v9

    .line 98
    goto :goto_6

    .line 99
    :cond_8
    move/from16 v5, p3

    .line 100
    .line 101
    :goto_6
    and-int/lit16 v9, v0, 0x493

    .line 102
    .line 103
    const/16 v12, 0x492

    .line 104
    .line 105
    if-ne v9, v12, :cond_a

    .line 106
    .line 107
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    if-nez v9, :cond_9

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_9
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_f

    .line 118
    .line 119
    :cond_a
    :goto_7
    sget-object v9, Lp1/o0;->h:Lz0/E1;

    .line 120
    .line 121
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    check-cast v9, LO1/c;

    .line 126
    .line 127
    iget v12, v1, Lt7/i;->b:F

    .line 128
    .line 129
    invoke-interface {v9, v12}, LO1/c;->x0(F)I

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    neg-int v9, v9

    .line 134
    const v12, 0x44ff4945

    .line 135
    .line 136
    .line 137
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 145
    .line 146
    if-ne v12, v13, :cond_b

    .line 147
    .line 148
    new-instance v12, LN5/B;

    .line 149
    .line 150
    const/16 v14, 0xf

    .line 151
    .line 152
    invoke-direct {v12, v3, v14}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    invoke-static {v12}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_b
    check-cast v12, Lz0/D1;

    .line 163
    .line 164
    const/4 v14, 0x0

    .line 165
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 166
    .line 167
    .line 168
    iget-object v15, v1, Lt7/i;->d:Loi/a;

    .line 169
    .line 170
    invoke-static {v15, v11}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 171
    .line 172
    .line 173
    move-result-object v15

    .line 174
    iget-object v14, v1, Lt7/i;->e:Loi/a;

    .line 175
    .line 176
    invoke-static {v14, v11}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 177
    .line 178
    .line 179
    move-result-object v14

    .line 180
    iget-boolean v7, v1, Lt7/i;->c:Z

    .line 181
    .line 182
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    iget-object v4, v1, Lt7/i;->a:Ljava/lang/String;

    .line 195
    .line 196
    filled-new-array {v4, v7, v8, v6}, [Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    const v6, 0x44ff7d1d

    .line 201
    .line 202
    .line 203
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 204
    .line 205
    .line 206
    and-int/lit8 v6, v0, 0xe

    .line 207
    .line 208
    const/4 v8, 0x4

    .line 209
    if-ne v6, v8, :cond_c

    .line 210
    .line 211
    const/4 v6, 0x1

    .line 212
    goto :goto_8

    .line 213
    :cond_c
    const/4 v6, 0x0

    .line 214
    :goto_8
    and-int/lit8 v8, v0, 0x70

    .line 215
    .line 216
    const/16 v7, 0x20

    .line 217
    .line 218
    if-eq v8, v7, :cond_e

    .line 219
    .line 220
    and-int/lit8 v7, v0, 0x40

    .line 221
    .line 222
    if-eqz v7, :cond_d

    .line 223
    .line 224
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    if-eqz v7, :cond_d

    .line 229
    .line 230
    goto :goto_9

    .line 231
    :cond_d
    const/4 v7, 0x0

    .line 232
    goto :goto_a

    .line 233
    :cond_e
    :goto_9
    const/4 v7, 0x1

    .line 234
    :goto_a
    or-int/2addr v6, v7

    .line 235
    and-int/lit16 v7, v0, 0x1c00

    .line 236
    .line 237
    const/16 v8, 0x800

    .line 238
    .line 239
    if-ne v7, v8, :cond_f

    .line 240
    .line 241
    const/4 v7, 0x1

    .line 242
    goto :goto_b

    .line 243
    :cond_f
    const/4 v7, 0x0

    .line 244
    :goto_b
    or-int/2addr v6, v7

    .line 245
    invoke-virtual {v11, v9}, Lz0/q;->e(I)Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    or-int/2addr v6, v7

    .line 250
    and-int/lit16 v0, v0, 0x380

    .line 251
    .line 252
    const/16 v7, 0x100

    .line 253
    .line 254
    if-ne v0, v7, :cond_10

    .line 255
    .line 256
    const/4 v7, 0x1

    .line 257
    goto :goto_c

    .line 258
    :cond_10
    const/4 v7, 0x0

    .line 259
    :goto_c
    or-int v0, v6, v7

    .line 260
    .line 261
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    or-int/2addr v0, v6

    .line 266
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    or-int/2addr v0, v6

    .line 271
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v6

    .line 275
    if-nez v0, :cond_12

    .line 276
    .line 277
    if-ne v6, v13, :cond_11

    .line 278
    .line 279
    goto :goto_d

    .line 280
    :cond_11
    move-object v12, v4

    .line 281
    goto :goto_e

    .line 282
    :cond_12
    :goto_d
    new-instance v0, Lt7/h;

    .line 283
    .line 284
    move v5, v9

    .line 285
    const/4 v9, 0x0

    .line 286
    move-object v6, v12

    .line 287
    move-object v12, v4

    .line 288
    move-object v4, v6

    .line 289
    move-object v6, v3

    .line 290
    move-object v8, v14

    .line 291
    move-object v7, v15

    .line 292
    move/from16 v3, p3

    .line 293
    .line 294
    invoke-direct/range {v0 .. v9}, Lt7/h;-><init>(Lt7/i;LU4/e;ILz0/D1;ILU/L;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    move-object v6, v0

    .line 301
    :goto_e
    check-cast v6, Loi/p;

    .line 302
    .line 303
    const/4 v0, 0x0

    .line 304
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 305
    .line 306
    .line 307
    invoke-static {v12, v6, v11}, Lz0/V;->h([Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    :goto_f
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 311
    .line 312
    .line 313
    move-result-object v6

    .line 314
    if-eqz v6, :cond_13

    .line 315
    .line 316
    new-instance v0, Lt7/f;

    .line 317
    .line 318
    move-object/from16 v1, p0

    .line 319
    .line 320
    move-object/from16 v2, p1

    .line 321
    .line 322
    move-object/from16 v3, p2

    .line 323
    .line 324
    move/from16 v4, p3

    .line 325
    .line 326
    move v5, v10

    .line 327
    invoke-direct/range {v0 .. v5}, Lt7/f;-><init>(Lt7/i;LU4/e;LU/L;II)V

    .line 328
    .line 329
    .line 330
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 331
    .line 332
    :cond_13
    return-void
.end method

.method public static final f(LO0/i;LV0/f0;)LO0/i;
    .locals 8

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v6, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const v7, 0x7e7ff

    .line 7
    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v5, p1

    .line 11
    invoke-static/range {v0 .. v7}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final g(LO0/i;)LO0/i;
    .locals 8

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const v7, 0x7efff

    .line 8
    .line 9
    .line 10
    move-object v0, p0

    .line 11
    invoke-static/range {v0 .. v7}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static h(D)J
    .locals 3

    .line 1
    invoke-static {p0, p1}, LKf/f;->i(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "not a normal value"

    .line 6
    .line 7
    invoke-static {v1, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, p1}, Ljava/lang/Math;->getExponent(D)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    const-wide v1, 0xfffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr p0, v1

    .line 24
    const/16 v1, -0x3ff

    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    shl-long/2addr p0, v0

    .line 30
    return-wide p0

    .line 31
    :cond_0
    const-wide/high16 v0, 0x10000000000000L

    .line 32
    .line 33
    or-long/2addr p0, v0

    .line 34
    return-wide p0
.end method

.method public static i(D)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->getExponent(D)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 p1, 0x3ff

    .line 6
    .line 7
    if-gt p0, p1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static final j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Class;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_3

    .line 15
    .line 16
    aget-object v4, v0, v3

    .line 17
    .line 18
    instance-of v4, v4, Lni/b;

    .line 19
    .line 20
    if-eqz v4, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    array-length v1, v0

    .line 31
    :goto_1
    if-ge v2, v1, :cond_1

    .line 32
    .line 33
    aget-object v3, v0, v2

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Ljava/lang/Class;->isPrimitive()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 70
    .line 71
    const-string v0, "Array contains no element matching the predicate."

    .line 72
    .line 73
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    return-object p0
.end method

.method public static final k(F[FI)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 3
    .line 4
    if-gez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, p0

    .line 8
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v2, v0, v1

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    move v0, v1

    .line 15
    :cond_1
    sub-float p0, v0, p0

    .line 16
    .line 17
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const v1, 0x358cedba    # 1.05E-6f

    .line 22
    .line 23
    .line 24
    cmpl-float p0, p0, v1

    .line 25
    .line 26
    if-lez p0, :cond_2

    .line 27
    .line 28
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 29
    .line 30
    :cond_2
    aput v0, p1, p2

    .line 31
    .line 32
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    xor-int/lit8 p0, p0, 0x1

    .line 37
    .line 38
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LKf/f;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->p()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    long-to-int p0, v0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/t5;->b:Lcom/google/android/gms/internal/measurement/t5;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t5;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/google/android/gms/internal/measurement/w5;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/w5;->c()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Class;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public c(Ljava/lang/Class;)Lcom/google/android/gms/internal/measurement/S3;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "This should never be called."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public e(Landroid/os/Bundle;)LMf/a;
    .locals 2

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    const-string v1, "is.error.remediable"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    new-instance p1, LMf/a;

    .line 17
    .line 18
    invoke-direct {p1, p0, v0}, LMf/a;-><init>(ILjava/lang/Exception;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method
