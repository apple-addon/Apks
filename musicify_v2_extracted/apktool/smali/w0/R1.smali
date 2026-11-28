.class public final Lw0/R1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    sget v1, Ly0/N;->d:F

    .line 4
    .line 5
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lw0/R1;->a:LO0/i;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(LV0/g;LO0/i;JLz0/n;I)V
    .locals 9

    .line 1
    const v0, -0x41176538

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    const/4 p4, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p4, 0x2

    .line 17
    :goto_0
    or-int/2addr p4, p5

    .line 18
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x100

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x80

    .line 28
    .line 29
    :goto_1
    or-int/2addr p4, v0

    .line 30
    and-int/lit16 v0, p5, 0xc00

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v6, p2, p3}, Lz0/q;->f(J)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    const/16 v0, 0x800

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v0, 0x400

    .line 44
    .line 45
    :goto_2
    or-int/2addr p4, v0

    .line 46
    :cond_3
    and-int/lit16 v0, p4, 0x493

    .line 47
    .line 48
    const/16 v1, 0x492

    .line 49
    .line 50
    if-eq v0, v1, :cond_4

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/4 v0, 0x0

    .line 55
    :goto_3
    and-int/lit8 v1, p4, 0x1

    .line 56
    .line 57
    invoke-virtual {v6, v1, v0}, Lz0/q;->s(IZ)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_9

    .line 62
    .line 63
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 64
    .line 65
    .line 66
    and-int/lit8 v0, p5, 0x1

    .line 67
    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_5
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    :cond_6
    :goto_4
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-nez v0, :cond_7

    .line 92
    .line 93
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    if-ne v1, v0, :cond_8

    .line 96
    .line 97
    :cond_7
    new-instance v1, LZ0/a;

    .line 98
    .line 99
    invoke-direct {v1, p0}, LZ0/a;-><init>(LV0/O;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_8
    check-cast v1, LZ0/a;

    .line 106
    .line 107
    and-int/lit16 v7, p4, 0x1ff0

    .line 108
    .line 109
    const/4 v8, 0x0

    .line 110
    const/4 v2, 0x0

    .line 111
    move-object v3, p1

    .line 112
    move-wide v4, p2

    .line 113
    invoke-static/range {v1 .. v8}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 114
    .line 115
    .line 116
    move-object p2, v3

    .line 117
    move-wide p3, v4

    .line 118
    goto :goto_5

    .line 119
    :cond_9
    move-wide p3, p2

    .line 120
    move-object p2, p1

    .line 121
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 122
    .line 123
    .line 124
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_a

    .line 129
    .line 130
    move-object p1, p0

    .line 131
    new-instance p0, Lw0/P1;

    .line 132
    .line 133
    invoke-direct/range {p0 .. p5}, Lw0/P1;-><init>(LV0/g;LO0/i;JI)V

    .line 134
    .line 135
    .line 136
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 137
    .line 138
    :cond_a
    return-void
.end method

.method public static final b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-wide/from16 v4, p3

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    const/4 v1, 0x1

    .line 9
    const v3, -0x7faffaf9

    .line 10
    .line 11
    .line 12
    move-object/from16 v7, p5

    .line 13
    .line 14
    invoke-interface {v7, v3}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    and-int/lit8 v7, v6, 0x6

    .line 19
    .line 20
    move-object/from16 v9, p0

    .line 21
    .line 22
    if-nez v7, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-eqz v7, :cond_0

    .line 29
    .line 30
    move v7, v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v7, 0x2

    .line 33
    :goto_0
    or-int/2addr v7, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v7, v6

    .line 36
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 37
    .line 38
    const/16 v10, 0x20

    .line 39
    .line 40
    if-nez v8, :cond_3

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    move v8, v10

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v8, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v7, v8

    .line 53
    :cond_3
    and-int/lit8 v0, p7, 0x4

    .line 54
    .line 55
    if-eqz v0, :cond_5

    .line 56
    .line 57
    or-int/lit16 v7, v7, 0x180

    .line 58
    .line 59
    :cond_4
    move-object/from16 v8, p2

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_5
    and-int/lit16 v8, v6, 0x180

    .line 63
    .line 64
    if-nez v8, :cond_4

    .line 65
    .line 66
    move-object/from16 v8, p2

    .line 67
    .line 68
    invoke-virtual {v3, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    if-eqz v11, :cond_6

    .line 73
    .line 74
    const/16 v11, 0x100

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_6
    const/16 v11, 0x80

    .line 78
    .line 79
    :goto_3
    or-int/2addr v7, v11

    .line 80
    :goto_4
    and-int/lit16 v11, v6, 0xc00

    .line 81
    .line 82
    const/16 v12, 0x800

    .line 83
    .line 84
    if-nez v11, :cond_8

    .line 85
    .line 86
    invoke-virtual {v3, v4, v5}, Lz0/q;->f(J)Z

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    if-eqz v11, :cond_7

    .line 91
    .line 92
    move v11, v12

    .line 93
    goto :goto_5

    .line 94
    :cond_7
    const/16 v11, 0x400

    .line 95
    .line 96
    :goto_5
    or-int/2addr v7, v11

    .line 97
    :cond_8
    and-int/lit16 v11, v7, 0x493

    .line 98
    .line 99
    const/16 v13, 0x492

    .line 100
    .line 101
    const/4 v15, 0x0

    .line 102
    if-eq v11, v13, :cond_9

    .line 103
    .line 104
    move v11, v1

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    move v11, v15

    .line 107
    :goto_6
    and-int/lit8 v13, v7, 0x1

    .line 108
    .line 109
    invoke-virtual {v3, v13, v11}, Lz0/q;->s(IZ)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_19

    .line 114
    .line 115
    invoke-virtual {v3}, Lz0/q;->z0()V

    .line 116
    .line 117
    .line 118
    and-int/lit8 v11, v6, 0x1

    .line 119
    .line 120
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 121
    .line 122
    if-eqz v11, :cond_c

    .line 123
    .line 124
    invoke-virtual {v3}, Lz0/q;->g0()Z

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    if-eqz v11, :cond_a

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_a
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 132
    .line 133
    .line 134
    :cond_b
    :goto_7
    move-object v0, v8

    .line 135
    goto :goto_9

    .line 136
    :cond_c
    :goto_8
    if-eqz v0, :cond_b

    .line 137
    .line 138
    move-object v8, v13

    .line 139
    goto :goto_7

    .line 140
    :goto_9
    invoke-virtual {v3}, Lz0/q;->Z()V

    .line 141
    .line 142
    .line 143
    and-int/lit16 v8, v7, 0x1c00

    .line 144
    .line 145
    xor-int/lit16 v8, v8, 0xc00

    .line 146
    .line 147
    if-le v8, v12, :cond_d

    .line 148
    .line 149
    invoke-virtual {v3, v4, v5}, Lz0/q;->f(J)Z

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    if-nez v8, :cond_e

    .line 154
    .line 155
    :cond_d
    and-int/lit16 v8, v7, 0xc00

    .line 156
    .line 157
    if-ne v8, v12, :cond_f

    .line 158
    .line 159
    :cond_e
    move v8, v1

    .line 160
    goto :goto_a

    .line 161
    :cond_f
    move v8, v15

    .line 162
    :goto_a
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 167
    .line 168
    if-nez v8, :cond_11

    .line 169
    .line 170
    if-ne v11, v12, :cond_10

    .line 171
    .line 172
    goto :goto_b

    .line 173
    :cond_10
    move-object v1, v11

    .line 174
    goto :goto_d

    .line 175
    :cond_11
    :goto_b
    sget-wide v1, LV0/y;->i:J

    .line 176
    .line 177
    invoke-static {v4, v5, v1, v2}, LV0/y;->c(JJ)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_12

    .line 182
    .line 183
    const/4 v1, 0x0

    .line 184
    goto :goto_c

    .line 185
    :cond_12
    new-instance v1, LV0/r;

    .line 186
    .line 187
    const/4 v2, 0x5

    .line 188
    invoke-direct {v1, v4, v5, v2}, LV0/r;-><init>(JI)V

    .line 189
    .line 190
    .line 191
    :goto_c
    invoke-virtual {v3, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :goto_d
    check-cast v1, LV0/z;

    .line 195
    .line 196
    if-eqz p1, :cond_16

    .line 197
    .line 198
    const v2, -0x2001d503

    .line 199
    .line 200
    .line 201
    invoke-virtual {v3, v2}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    and-int/lit8 v2, v7, 0x70

    .line 205
    .line 206
    if-ne v2, v10, :cond_13

    .line 207
    .line 208
    const/4 v2, 0x1

    .line 209
    goto :goto_e

    .line 210
    :cond_13
    move v2, v15

    .line 211
    :goto_e
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    if-nez v2, :cond_15

    .line 216
    .line 217
    if-ne v7, v12, :cond_14

    .line 218
    .line 219
    goto :goto_f

    .line 220
    :cond_14
    move-object/from16 v2, p1

    .line 221
    .line 222
    goto :goto_10

    .line 223
    :cond_15
    :goto_f
    new-instance v7, Lw0/L0;

    .line 224
    .line 225
    move-object/from16 v2, p1

    .line 226
    .line 227
    const/4 v11, 0x1

    .line 228
    invoke-direct {v7, v2, v11}, Lw0/L0;-><init>(Ljava/lang/String;I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v3, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :goto_10
    check-cast v7, Loi/l;

    .line 235
    .line 236
    invoke-static {v13, v15, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 241
    .line 242
    .line 243
    goto :goto_11

    .line 244
    :cond_16
    move-object/from16 v2, p1

    .line 245
    .line 246
    const v7, -0x1fff68c5

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3, v7}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    move-object v7, v13

    .line 256
    :goto_11
    sget-object v8, Lp1/G0;->a:Lp1/G0$a;

    .line 257
    .line 258
    invoke-virtual {v9}, LZ0/c;->h()J

    .line 259
    .line 260
    .line 261
    move-result-wide v11

    .line 262
    move-object/from16 p2, v1

    .line 263
    .line 264
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    invoke-static {v11, v12, v1, v2}, LU0/f;->a(JJ)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-nez v1, :cond_17

    .line 274
    .line 275
    invoke-virtual {v9}, LZ0/c;->h()J

    .line 276
    .line 277
    .line 278
    move-result-wide v1

    .line 279
    shr-long v10, v1, v10

    .line 280
    .line 281
    long-to-int v8, v10

    .line 282
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 283
    .line 284
    .line 285
    move-result v8

    .line 286
    invoke-static {v8}, Ljava/lang/Float;->isInfinite(F)Z

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_18

    .line 291
    .line 292
    const-wide v10, 0xffffffffL

    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    and-long/2addr v1, v10

    .line 298
    long-to-int v1, v1

    .line 299
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-eqz v1, :cond_18

    .line 308
    .line 309
    :cond_17
    sget-object v13, Lw0/R1;->a:LO0/i;

    .line 310
    .line 311
    :cond_18
    invoke-interface {v0, v13}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    sget-object v11, Lm1/k$a;->b:Lm1/k$a$e;

    .line 316
    .line 317
    const/4 v10, 0x0

    .line 318
    const/4 v12, 0x0

    .line 319
    const/16 v14, 0x16

    .line 320
    .line 321
    move-object/from16 v13, p2

    .line 322
    .line 323
    invoke-static/range {v8 .. v14}, LS0/r;->a(LO0/i;LZ0/c;LO0/c;Lm1/k;FLV0/z;I)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-interface {v1, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-static {v1, v3, v15}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 332
    .line 333
    .line 334
    move-object v8, v0

    .line 335
    goto :goto_12

    .line 336
    :cond_19
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 337
    .line 338
    .line 339
    :goto_12
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 340
    .line 341
    .line 342
    move-result-object v9

    .line 343
    if-eqz v9, :cond_1a

    .line 344
    .line 345
    new-instance v0, Lw0/Q1;

    .line 346
    .line 347
    move-object/from16 v1, p0

    .line 348
    .line 349
    move-object/from16 v2, p1

    .line 350
    .line 351
    move/from16 v7, p7

    .line 352
    .line 353
    move-object v3, v8

    .line 354
    invoke-direct/range {v0 .. v7}, Lw0/Q1;-><init>(LZ0/c;Ljava/lang/String;LO0/i;JII)V

    .line 355
    .line 356
    .line 357
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 358
    .line 359
    :cond_1a
    return-void
.end method

.method public static final c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V
    .locals 15

    .line 1
    move/from16 v6, p6

    .line 2
    .line 3
    const v0, -0x79033cc

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p5

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v12

    .line 12
    and-int/lit8 v0, v6, 0x6

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v12, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int/2addr v0, v6

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v0, v6

    .line 28
    :goto_1
    and-int/lit8 v1, v6, 0x30

    .line 29
    .line 30
    move-object/from16 v8, p1

    .line 31
    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/16 v1, 0x20

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v1, 0x10

    .line 44
    .line 45
    :goto_2
    or-int/2addr v0, v1

    .line 46
    :cond_3
    and-int/lit8 v1, p7, 0x4

    .line 47
    .line 48
    if-eqz v1, :cond_5

    .line 49
    .line 50
    or-int/lit16 v0, v0, 0x180

    .line 51
    .line 52
    :cond_4
    move-object/from16 v2, p2

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_5
    and-int/lit16 v2, v6, 0x180

    .line 56
    .line 57
    if-nez v2, :cond_4

    .line 58
    .line 59
    move-object/from16 v2, p2

    .line 60
    .line 61
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_6

    .line 66
    .line 67
    const/16 v3, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_6
    const/16 v3, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v0, v3

    .line 73
    :goto_4
    and-int/lit16 v3, v6, 0xc00

    .line 74
    .line 75
    if-nez v3, :cond_9

    .line 76
    .line 77
    and-int/lit8 v3, p7, 0x8

    .line 78
    .line 79
    if-nez v3, :cond_7

    .line 80
    .line 81
    move-wide/from16 v3, p3

    .line 82
    .line 83
    invoke-virtual {v12, v3, v4}, Lz0/q;->f(J)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 88
    .line 89
    const/16 v5, 0x800

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move-wide/from16 v3, p3

    .line 93
    .line 94
    :cond_8
    const/16 v5, 0x400

    .line 95
    .line 96
    :goto_5
    or-int/2addr v0, v5

    .line 97
    goto :goto_6

    .line 98
    :cond_9
    move-wide/from16 v3, p3

    .line 99
    .line 100
    :goto_6
    and-int/lit16 v5, v0, 0x493

    .line 101
    .line 102
    const/16 v7, 0x492

    .line 103
    .line 104
    if-eq v5, v7, :cond_a

    .line 105
    .line 106
    const/4 v5, 0x1

    .line 107
    goto :goto_7

    .line 108
    :cond_a
    const/4 v5, 0x0

    .line 109
    :goto_7
    and-int/lit8 v7, v0, 0x1

    .line 110
    .line 111
    invoke-virtual {v12, v7, v5}, Lz0/q;->s(IZ)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_10

    .line 116
    .line 117
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 118
    .line 119
    .line 120
    and-int/lit8 v5, v6, 0x1

    .line 121
    .line 122
    if-eqz v5, :cond_d

    .line 123
    .line 124
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    if-eqz v5, :cond_b

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_b
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 132
    .line 133
    .line 134
    and-int/lit8 v1, p7, 0x8

    .line 135
    .line 136
    if-eqz v1, :cond_c

    .line 137
    .line 138
    and-int/lit16 v0, v0, -0x1c01

    .line 139
    .line 140
    :cond_c
    move-object v9, v2

    .line 141
    :goto_8
    move-wide v10, v3

    .line 142
    goto :goto_b

    .line 143
    :cond_d
    :goto_9
    if-eqz v1, :cond_e

    .line 144
    .line 145
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 146
    .line 147
    goto :goto_a

    .line 148
    :cond_e
    move-object v1, v2

    .line 149
    :goto_a
    and-int/lit8 v2, p7, 0x8

    .line 150
    .line 151
    if-eqz v2, :cond_f

    .line 152
    .line 153
    sget-object v2, Lw0/w0;->a:Lz0/T;

    .line 154
    .line 155
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    check-cast v2, LV0/y;

    .line 160
    .line 161
    iget-wide v2, v2, LV0/y;->a:J

    .line 162
    .line 163
    and-int/lit16 v0, v0, -0x1c01

    .line 164
    .line 165
    move-object v9, v1

    .line 166
    move-wide v10, v2

    .line 167
    goto :goto_b

    .line 168
    :cond_f
    move-object v9, v1

    .line 169
    goto :goto_8

    .line 170
    :goto_b
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 171
    .line 172
    .line 173
    invoke-static {p0, v12}, Lb1/o;->b(Lb1/d;Lz0/n;)Lb1/n;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    and-int/lit8 v1, v0, 0x70

    .line 178
    .line 179
    const/16 v2, 0x8

    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    and-int/lit16 v2, v0, 0x380

    .line 183
    .line 184
    or-int/2addr v1, v2

    .line 185
    and-int/lit16 v0, v0, 0x1c00

    .line 186
    .line 187
    or-int v13, v1, v0

    .line 188
    .line 189
    const/4 v14, 0x0

    .line 190
    invoke-static/range {v7 .. v14}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 191
    .line 192
    .line 193
    move-object v3, v9

    .line 194
    move-wide v4, v10

    .line 195
    goto :goto_c

    .line 196
    :cond_10
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 197
    .line 198
    .line 199
    move-wide v4, v3

    .line 200
    move-object v3, v2

    .line 201
    :goto_c
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    if-eqz v8, :cond_11

    .line 206
    .line 207
    new-instance v0, Lw0/O1;

    .line 208
    .line 209
    move-object v1, p0

    .line 210
    move-object/from16 v2, p1

    .line 211
    .line 212
    move/from16 v7, p7

    .line 213
    .line 214
    invoke-direct/range {v0 .. v7}, Lw0/O1;-><init>(Lb1/d;Ljava/lang/String;LO0/i;JII)V

    .line 215
    .line 216
    .line 217
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 218
    .line 219
    :cond_11
    return-void
.end method
