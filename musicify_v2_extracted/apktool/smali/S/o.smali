.class public final LS/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final a:LO0/c;

.field public final b:Z


# direct methods
.method public constructor <init>(LO0/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/o;->a:LO0/c;

    .line 5
    .line 6
    iput-boolean p2, p0, LS/o;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LS/o;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, LS/o;

    .line 10
    .line 11
    iget-object v0, p1, LS/o;->a:LO0/c;

    .line 12
    .line 13
    iget-object v1, p0, LS/o;->a:LO0/c;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget-boolean p0, p0, LS/o;->b:Z

    .line 23
    .line 24
    iget-boolean p1, p1, LS/o;->b:Z

    .line 25
    .line 26
    if-eq p0, p1, :cond_3

    .line 27
    .line 28
    :goto_0
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    sget-object v7, Lbi/y;->a:Lbi/y;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    new-instance v4, LQ9/k;

    .line 23
    .line 24
    invoke-direct {v4, v0}, LQ9/k;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v3, v1, v2, v7, v4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    move-object/from16 v6, p0

    .line 33
    .line 34
    iget-boolean v1, v6, LS/o;->b:Z

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    move-wide/from16 v4, p3

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const-wide v4, -0x1fffffffdL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long v4, p3, v4

    .line 47
    .line 48
    :goto_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    const/4 v9, 0x0

    .line 53
    if-ne v1, v0, :cond_8

    .line 54
    .line 55
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    move-object v2, v1

    .line 60
    check-cast v2, Lm1/Z;

    .line 61
    .line 62
    sget-object v1, LS/l;->a:LF/K;

    .line 63
    .line 64
    invoke-interface {v2}, Lm1/u;->d()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    instance-of v10, v1, LS/i;

    .line 69
    .line 70
    if-eqz v10, :cond_2

    .line 71
    .line 72
    move-object v8, v1

    .line 73
    check-cast v8, LS/i;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const/4 v8, 0x0

    .line 77
    :goto_1
    if-eqz v8, :cond_3

    .line 78
    .line 79
    iget-boolean v1, v8, LS/i;->M:Z

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    move v1, v9

    .line 83
    :goto_2
    if-nez v1, :cond_4

    .line 84
    .line 85
    invoke-interface {v2, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    iget v4, v0, Lm1/y0;->a:I

    .line 94
    .line 95
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    iget v5, v0, Lm1/y0;->b:I

    .line 104
    .line 105
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    :goto_3
    move v5, v4

    .line 110
    move v4, v1

    .line 111
    move-object v1, v0

    .line 112
    goto :goto_6

    .line 113
    :cond_4
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-ltz v5, :cond_5

    .line 130
    .line 131
    move v10, v0

    .line 132
    goto :goto_4

    .line 133
    :cond_5
    move v10, v9

    .line 134
    :goto_4
    if-ltz v8, :cond_6

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_6
    move v0, v9

    .line 138
    :goto_5
    and-int/2addr v0, v10

    .line 139
    if-nez v0, :cond_7

    .line 140
    .line 141
    const-string v0, "width and height must be >= 0"

    .line 142
    .line 143
    invoke-static {v0}, LO1/i;->a(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_7
    invoke-static {v5, v5, v8, v8}, LO1/b;->h(IIII)J

    .line 147
    .line 148
    .line 149
    move-result-wide v8

    .line 150
    invoke-interface {v2, v8, v9}, Lm1/Z;->z(J)Lm1/y0;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    goto :goto_3

    .line 155
    :goto_6
    new-instance v0, LS/m;

    .line 156
    .line 157
    invoke-direct/range {v0 .. v6}, LS/m;-><init>(Lm1/y0;Lm1/Z;Lm1/d0;IILS/o;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v3, v4, v5, v7, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    return-object v0

    .line 165
    :cond_8
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    new-array v1, v1, [Lm1/y0;

    .line 170
    .line 171
    new-instance v6, Lkotlin/jvm/internal/D;

    .line 172
    .line 173
    invoke-direct {v6}, Lkotlin/jvm/internal/D;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    iput v10, v6, Lkotlin/jvm/internal/D;->a:I

    .line 181
    .line 182
    new-instance v10, Lkotlin/jvm/internal/D;

    .line 183
    .line 184
    invoke-direct {v10}, Lkotlin/jvm/internal/D;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    iput v11, v10, Lkotlin/jvm/internal/D;->a:I

    .line 192
    .line 193
    move-object v11, v2

    .line 194
    check-cast v11, Ljava/util/Collection;

    .line 195
    .line 196
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 197
    .line 198
    .line 199
    move-result v12

    .line 200
    move v13, v9

    .line 201
    move v14, v13

    .line 202
    :goto_7
    if-ge v13, v12, :cond_c

    .line 203
    .line 204
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    check-cast v15, Lm1/Z;

    .line 209
    .line 210
    sget-object v16, LS/l;->a:LF/K;

    .line 211
    .line 212
    move/from16 v16, v0

    .line 213
    .line 214
    invoke-interface {v15}, Lm1/u;->d()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    instance-of v8, v0, LS/i;

    .line 219
    .line 220
    if-eqz v8, :cond_9

    .line 221
    .line 222
    check-cast v0, LS/i;

    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_9
    const/4 v0, 0x0

    .line 226
    :goto_8
    if-eqz v0, :cond_a

    .line 227
    .line 228
    iget-boolean v0, v0, LS/i;->M:Z

    .line 229
    .line 230
    goto :goto_9

    .line 231
    :cond_a
    move v0, v9

    .line 232
    :goto_9
    if-nez v0, :cond_b

    .line 233
    .line 234
    invoke-interface {v15, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    aput-object v0, v1, v13

    .line 239
    .line 240
    iget v8, v6, Lkotlin/jvm/internal/D;->a:I

    .line 241
    .line 242
    iget v15, v0, Lm1/y0;->a:I

    .line 243
    .line 244
    invoke-static {v8, v15}, Ljava/lang/Math;->max(II)I

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    iput v8, v6, Lkotlin/jvm/internal/D;->a:I

    .line 249
    .line 250
    iget v8, v10, Lkotlin/jvm/internal/D;->a:I

    .line 251
    .line 252
    iget v0, v0, Lm1/y0;->b:I

    .line 253
    .line 254
    invoke-static {v8, v0}, Ljava/lang/Math;->max(II)I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    iput v0, v10, Lkotlin/jvm/internal/D;->a:I

    .line 259
    .line 260
    goto :goto_a

    .line 261
    :cond_b
    move/from16 v14, v16

    .line 262
    .line 263
    :goto_a
    add-int/lit8 v13, v13, 0x1

    .line 264
    .line 265
    move/from16 v0, v16

    .line 266
    .line 267
    goto :goto_7

    .line 268
    :cond_c
    move/from16 v16, v0

    .line 269
    .line 270
    if-eqz v14, :cond_12

    .line 271
    .line 272
    iget v0, v6, Lkotlin/jvm/internal/D;->a:I

    .line 273
    .line 274
    const v4, 0x7fffffff

    .line 275
    .line 276
    .line 277
    if-eq v0, v4, :cond_d

    .line 278
    .line 279
    move v5, v0

    .line 280
    goto :goto_b

    .line 281
    :cond_d
    move v5, v9

    .line 282
    :goto_b
    iget v8, v10, Lkotlin/jvm/internal/D;->a:I

    .line 283
    .line 284
    if-eq v8, v4, :cond_e

    .line 285
    .line 286
    move v4, v8

    .line 287
    goto :goto_c

    .line 288
    :cond_e
    move v4, v9

    .line 289
    :goto_c
    invoke-static {v5, v0, v4, v8}, LO1/b;->a(IIII)J

    .line 290
    .line 291
    .line 292
    move-result-wide v4

    .line 293
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    move v8, v9

    .line 298
    :goto_d
    if-ge v8, v0, :cond_12

    .line 299
    .line 300
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v11

    .line 304
    check-cast v11, Lm1/Z;

    .line 305
    .line 306
    sget-object v12, LS/l;->a:LF/K;

    .line 307
    .line 308
    invoke-interface {v11}, Lm1/u;->d()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v12

    .line 312
    instance-of v13, v12, LS/i;

    .line 313
    .line 314
    if-eqz v13, :cond_f

    .line 315
    .line 316
    check-cast v12, LS/i;

    .line 317
    .line 318
    goto :goto_e

    .line 319
    :cond_f
    const/4 v12, 0x0

    .line 320
    :goto_e
    if-eqz v12, :cond_10

    .line 321
    .line 322
    iget-boolean v12, v12, LS/i;->M:Z

    .line 323
    .line 324
    goto :goto_f

    .line 325
    :cond_10
    move v12, v9

    .line 326
    :goto_f
    if-eqz v12, :cond_11

    .line 327
    .line 328
    invoke-interface {v11, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    aput-object v11, v1, v8

    .line 333
    .line 334
    :cond_11
    add-int/lit8 v8, v8, 0x1

    .line 335
    .line 336
    goto :goto_d

    .line 337
    :cond_12
    iget v8, v6, Lkotlin/jvm/internal/D;->a:I

    .line 338
    .line 339
    iget v9, v10, Lkotlin/jvm/internal/D;->a:I

    .line 340
    .line 341
    new-instance v0, LS/n;

    .line 342
    .line 343
    move-object v4, v6

    .line 344
    move-object v5, v10

    .line 345
    move-object/from16 v6, p0

    .line 346
    .line 347
    invoke-direct/range {v0 .. v6}, LS/n;-><init>([Lm1/y0;Ljava/util/List;Lm1/d0;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;LS/o;)V

    .line 348
    .line 349
    .line 350
    invoke-interface {v3, v8, v9, v7, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LS/o;->a:LO0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-boolean p0, p0, LS/o;->b:Z

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "BoxMeasurePolicy(alignment="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LS/o;->a:LO0/c;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", propagateMinConstraints="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean p0, p0, LS/o;->b:Z

    .line 19
    .line 20
    const/16 v1, 0x29

    .line 21
    .line 22
    invoke-static {v0, p0, v1}, LI8/a;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
