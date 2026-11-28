.class public final Lq0/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/F;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LSa/F;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lq0/z0;->a:Lz0/E1;

    .line 13
    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    int-to-float v0, v0

    .line 17
    sput v0, Lq0/z0;->b:F

    .line 18
    .line 19
    return-void
.end method

.method public static final a(LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;I)V
    .locals 49

    .line 1
    const v0, 0x43afe2ad

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p21

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v1, 0x36d86d96

    .line 11
    .line 12
    .line 13
    or-int v1, p22, v1

    .line 14
    .line 15
    const v2, 0x12492493

    .line 16
    .line 17
    .line 18
    and-int/2addr v2, v1

    .line 19
    const/4 v3, 0x1

    .line 20
    const v4, 0x12492492

    .line 21
    .line 22
    .line 23
    if-ne v2, v4, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v2, v3

    .line 28
    :goto_0
    and-int/2addr v1, v3

    .line 29
    invoke-virtual {v0, v1, v2}, Lz0/q;->s(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_5

    .line 34
    .line 35
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 36
    .line 37
    .line 38
    and-int/lit8 v1, p22, 0x1

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    move-object/from16 v2, p0

    .line 53
    .line 54
    move-object/from16 v3, p1

    .line 55
    .line 56
    move-object/from16 v4, p2

    .line 57
    .line 58
    move-object/from16 v5, p3

    .line 59
    .line 60
    move-object/from16 v6, p4

    .line 61
    .line 62
    move/from16 v8, p6

    .line 63
    .line 64
    move/from16 v9, p7

    .line 65
    .line 66
    move-object/from16 v10, p8

    .line 67
    .line 68
    move/from16 v11, p9

    .line 69
    .line 70
    move-wide/from16 v12, p10

    .line 71
    .line 72
    move-wide/from16 v14, p12

    .line 73
    .line 74
    move-wide/from16 v16, p14

    .line 75
    .line 76
    move-wide/from16 v18, p16

    .line 77
    .line 78
    move-wide/from16 v20, p18

    .line 79
    .line 80
    :goto_1
    const/4 v1, 0x0

    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :cond_2
    :goto_2
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 84
    .line 85
    sget-object v2, Lq0/N;->Closed:Lq0/N;

    .line 86
    .line 87
    invoke-static {v2, v0}, Lq0/L;->a(Lq0/N;Lz0/n;)Lq0/M;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 92
    .line 93
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    if-ne v6, v4, :cond_3

    .line 98
    .line 99
    new-instance v6, Lq0/N0;

    .line 100
    .line 101
    invoke-direct {v6}, Lq0/N0;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-interface {v0, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    check-cast v6, Lq0/N0;

    .line 108
    .line 109
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    if-ne v7, v4, :cond_4

    .line 114
    .line 115
    new-instance v7, Lq0/B0;

    .line 116
    .line 117
    invoke-direct {v7, v2, v6}, Lq0/B0;-><init>(Lq0/M;Lq0/N0;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    move-object v2, v7

    .line 124
    check-cast v2, Lq0/B0;

    .line 125
    .line 126
    sget-object v4, Lq0/t;->a:LH0/h;

    .line 127
    .line 128
    sget-object v6, Lq0/t;->b:LH0/h;

    .line 129
    .line 130
    sget-object v7, Lq0/t;->c:LH0/h;

    .line 131
    .line 132
    sget-object v8, Lq0/D0;->a:Lz0/E1;

    .line 133
    .line 134
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    check-cast v8, Lq0/C0;

    .line 139
    .line 140
    iget-object v8, v8, Lq0/C0;->c:La0/g;

    .line 141
    .line 142
    sget v9, Lq0/K;->a:F

    .line 143
    .line 144
    sget-object v10, Lq0/p;->a:Lz0/E1;

    .line 145
    .line 146
    invoke-virtual {v0, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v11

    .line 150
    check-cast v11, Lq0/o;

    .line 151
    .line 152
    invoke-virtual {v11}, Lq0/o;->c()J

    .line 153
    .line 154
    .line 155
    move-result-wide v11

    .line 156
    invoke-static {v11, v12, v0}, Lq0/p;->a(JLz0/n;)J

    .line 157
    .line 158
    .line 159
    move-result-wide v13

    .line 160
    sget-object v15, Lq0/p;->a:Lz0/E1;

    .line 161
    .line 162
    invoke-interface {v0, v15}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v15

    .line 166
    check-cast v15, Lq0/o;

    .line 167
    .line 168
    move-object/from16 p0, v4

    .line 169
    .line 170
    invoke-virtual {v15}, Lq0/o;->a()J

    .line 171
    .line 172
    .line 173
    move-result-wide v3

    .line 174
    const v15, 0x3ea3d70a    # 0.32f

    .line 175
    .line 176
    .line 177
    invoke-static {v3, v4, v15}, LV0/y;->b(JF)J

    .line 178
    .line 179
    .line 180
    move-result-wide v3

    .line 181
    invoke-virtual {v0, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    check-cast v10, Lq0/o;

    .line 186
    .line 187
    iget-object v10, v10, Lq0/o;->e:Lz0/C0;

    .line 188
    .line 189
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    check-cast v10, LV0/y;

    .line 194
    .line 195
    move-object/from16 p1, v6

    .line 196
    .line 197
    iget-wide v5, v10, LV0/y;->a:J

    .line 198
    .line 199
    invoke-static {v5, v6, v0}, Lq0/p;->a(JLz0/n;)J

    .line 200
    .line 201
    .line 202
    move-result-wide v16

    .line 203
    const/4 v10, 0x2

    .line 204
    move v15, v10

    .line 205
    move-object v10, v8

    .line 206
    move v8, v15

    .line 207
    move-wide/from16 v18, v5

    .line 208
    .line 209
    move-object v6, v7

    .line 210
    move-wide v14, v13

    .line 211
    move-wide/from16 v20, v16

    .line 212
    .line 213
    move-object/from16 v5, p1

    .line 214
    .line 215
    move-wide/from16 v16, v3

    .line 216
    .line 217
    move-wide v12, v11

    .line 218
    move-object/from16 v4, p0

    .line 219
    .line 220
    move-object v3, v2

    .line 221
    move v11, v9

    .line 222
    const/4 v9, 0x1

    .line 223
    move-object v2, v1

    .line 224
    goto/16 :goto_1

    .line 225
    .line 226
    :goto_3
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 227
    .line 228
    .line 229
    int-to-float v1, v1

    .line 230
    const/16 v7, 0xe

    .line 231
    .line 232
    move-object/from16 v23, v0

    .line 233
    .line 234
    const/4 v0, 0x0

    .line 235
    invoke-static {v1, v0, v7}, LS/x1;->a(FFI)LS/K;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    const v24, 0x36db6c30

    .line 240
    .line 241
    .line 242
    const v25, 0x6000186

    .line 243
    .line 244
    .line 245
    move-object/from16 v7, p5

    .line 246
    .line 247
    move-object/from16 v22, p20

    .line 248
    .line 249
    invoke-static/range {v1 .. v25}, Lq0/z0;->b(LS/K;LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;II)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v27, v2

    .line 253
    .line 254
    move-object/from16 v28, v3

    .line 255
    .line 256
    move-object/from16 v29, v4

    .line 257
    .line 258
    move-object/from16 v30, v5

    .line 259
    .line 260
    move-object/from16 v31, v6

    .line 261
    .line 262
    move/from16 v33, v8

    .line 263
    .line 264
    move/from16 v34, v9

    .line 265
    .line 266
    move-object/from16 v35, v10

    .line 267
    .line 268
    move/from16 v36, v11

    .line 269
    .line 270
    move-wide/from16 v37, v12

    .line 271
    .line 272
    move-wide/from16 v39, v14

    .line 273
    .line 274
    move-wide/from16 v41, v16

    .line 275
    .line 276
    move-wide/from16 v43, v18

    .line 277
    .line 278
    move-wide/from16 v45, v20

    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_5
    move-object/from16 v23, v0

    .line 282
    .line 283
    invoke-virtual/range {v23 .. v23}, Lz0/q;->I()V

    .line 284
    .line 285
    .line 286
    move-object/from16 v27, p0

    .line 287
    .line 288
    move-object/from16 v28, p1

    .line 289
    .line 290
    move-object/from16 v29, p2

    .line 291
    .line 292
    move-object/from16 v30, p3

    .line 293
    .line 294
    move-object/from16 v31, p4

    .line 295
    .line 296
    move/from16 v33, p6

    .line 297
    .line 298
    move/from16 v34, p7

    .line 299
    .line 300
    move-object/from16 v35, p8

    .line 301
    .line 302
    move/from16 v36, p9

    .line 303
    .line 304
    move-wide/from16 v37, p10

    .line 305
    .line 306
    move-wide/from16 v39, p12

    .line 307
    .line 308
    move-wide/from16 v41, p14

    .line 309
    .line 310
    move-wide/from16 v43, p16

    .line 311
    .line 312
    move-wide/from16 v45, p18

    .line 313
    .line 314
    :goto_4
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    if-eqz v0, :cond_6

    .line 319
    .line 320
    new-instance v26, Lq0/t0;

    .line 321
    .line 322
    move-object/from16 v32, p5

    .line 323
    .line 324
    move-object/from16 v47, p20

    .line 325
    .line 326
    move/from16 v48, p22

    .line 327
    .line 328
    invoke-direct/range {v26 .. v48}, Lq0/t0;-><init>(LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;I)V

    .line 329
    .line 330
    .line 331
    move-object/from16 v1, v26

    .line 332
    .line 333
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 334
    .line 335
    :cond_6
    return-void
.end method

.method public static final b(LS/K;LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;II)V
    .locals 37

    move-object/from16 v1, p0

    move-object/from16 v14, p1

    move/from16 v15, p23

    move/from16 v0, p24

    const v2, 0x2fc112f

    move-object/from16 v3, p22

    .line 1
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v2

    and-int/lit8 v3, v15, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v15

    goto :goto_1

    :cond_1
    move v3, v15

    :goto_1
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_3

    invoke-virtual {v2, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v3, v6

    :cond_3
    and-int/lit16 v6, v15, 0x180

    move-object/from16 v13, p2

    if-nez v6, :cond_5

    invoke-virtual {v2, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v3, v6

    :cond_5
    and-int/lit16 v6, v15, 0xc00

    const/16 v12, 0x800

    if-nez v6, :cond_7

    move-object/from16 v6, p3

    invoke-virtual {v2, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_6

    move/from16 v16, v12

    goto :goto_4

    :cond_6
    const/16 v16, 0x400

    :goto_4
    or-int v3, v3, v16

    goto :goto_5

    :cond_7
    move-object/from16 v6, p3

    :goto_5
    and-int/lit16 v4, v15, 0x6000

    const/16 v16, 0x2000

    const/16 v17, 0x4000

    if-nez v4, :cond_9

    move-object/from16 v4, p4

    invoke-virtual {v2, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_8

    move/from16 v18, v17

    goto :goto_6

    :cond_8
    move/from16 v18, v16

    :goto_6
    or-int v3, v3, v18

    goto :goto_7

    :cond_9
    move-object/from16 v4, p4

    :goto_7
    const/high16 v18, 0x30000

    and-int v19, v15, v18

    const/high16 v20, 0x10000

    const/high16 v21, 0x20000

    move-object/from16 v7, p5

    if-nez v19, :cond_b

    invoke-virtual {v2, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_a

    move/from16 v22, v21

    goto :goto_8

    :cond_a
    move/from16 v22, v20

    :goto_8
    or-int v3, v3, v22

    :cond_b
    const/high16 v22, 0x180000

    and-int v23, v15, v22

    const/high16 v24, 0x80000

    const/high16 v25, 0x100000

    move-object/from16 v8, p6

    if-nez v23, :cond_d

    invoke-virtual {v2, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_c

    move/from16 v26, v25

    goto :goto_9

    :cond_c
    move/from16 v26, v24

    :goto_9
    or-int v3, v3, v26

    :cond_d
    const/high16 v26, 0xc00000

    and-int v27, v15, v26

    const/high16 v28, 0x400000

    const/high16 v29, 0x800000

    move/from16 v9, p7

    if-nez v27, :cond_f

    invoke-virtual {v2, v9}, Lz0/q;->e(I)Z

    move-result v30

    if-eqz v30, :cond_e

    move/from16 v30, v29

    goto :goto_a

    :cond_e
    move/from16 v30, v28

    :goto_a
    or-int v3, v3, v30

    :cond_f
    const/high16 v30, 0x6000000

    and-int v31, v15, v30

    const/high16 v32, 0x2000000

    const/high16 v33, 0x4000000

    const/4 v5, 0x0

    if-nez v31, :cond_11

    invoke-virtual {v2, v5}, Lz0/q;->c(Z)Z

    move-result v31

    if-eqz v31, :cond_10

    move/from16 v31, v33

    goto :goto_b

    :cond_10
    move/from16 v31, v32

    :goto_b
    or-int v3, v3, v31

    :cond_11
    const/high16 v31, 0x30000000

    and-int v31, v15, v31

    if-nez v31, :cond_13

    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/high16 v5, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v5, 0x10000000

    :goto_c
    or-int/2addr v3, v5

    :cond_13
    move/from16 v34, v3

    and-int/lit8 v3, v0, 0x6

    if-nez v3, :cond_15

    move/from16 v3, p8

    invoke-virtual {v2, v3}, Lz0/q;->c(Z)Z

    move-result v5

    if-eqz v5, :cond_14

    const/4 v5, 0x4

    goto :goto_d

    :cond_14
    const/4 v5, 0x2

    :goto_d
    or-int/2addr v5, v0

    goto :goto_e

    :cond_15
    move/from16 v3, p8

    move v5, v0

    :goto_e
    and-int/lit8 v35, v0, 0x30

    move-object/from16 v15, p9

    if-nez v35, :cond_17

    invoke-virtual {v2, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v35

    if-eqz v35, :cond_16

    const/16 v23, 0x20

    goto :goto_f

    :cond_16
    const/16 v23, 0x10

    :goto_f
    or-int v5, v5, v23

    :cond_17
    and-int/lit16 v10, v0, 0x180

    if-nez v10, :cond_19

    move/from16 v10, p10

    invoke-virtual {v2, v10}, Lz0/q;->d(F)Z

    move-result v19

    if-eqz v19, :cond_18

    const/16 v27, 0x100

    goto :goto_10

    :cond_18
    const/16 v27, 0x80

    :goto_10
    or-int v5, v5, v27

    goto :goto_11

    :cond_19
    move/from16 v10, p10

    :goto_11
    and-int/lit16 v11, v0, 0xc00

    move-wide/from16 v14, p11

    if-nez v11, :cond_1b

    invoke-virtual {v2, v14, v15}, Lz0/q;->f(J)Z

    move-result v11

    if-eqz v11, :cond_1a

    move v11, v12

    goto :goto_12

    :cond_1a
    const/16 v11, 0x400

    :goto_12
    or-int/2addr v5, v11

    :cond_1b
    and-int/lit16 v11, v0, 0x6000

    if-nez v11, :cond_1d

    move-wide/from16 v11, p13

    invoke-virtual {v2, v11, v12}, Lz0/q;->f(J)Z

    move-result v19

    if-eqz v19, :cond_1c

    move/from16 v16, v17

    :cond_1c
    or-int v5, v5, v16

    goto :goto_13

    :cond_1d
    move-wide/from16 v11, p13

    :goto_13
    and-int v16, v0, v18

    move-wide/from16 v14, p15

    if-nez v16, :cond_1f

    invoke-virtual {v2, v14, v15}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_1e

    move/from16 v20, v21

    :cond_1e
    or-int v5, v5, v20

    :cond_1f
    and-int v16, v0, v22

    move-wide/from16 v3, p17

    if-nez v16, :cond_21

    invoke-virtual {v2, v3, v4}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_20

    move/from16 v24, v25

    :cond_20
    or-int v5, v5, v24

    :cond_21
    and-int v16, v0, v26

    move-wide/from16 v3, p19

    if-nez v16, :cond_23

    invoke-virtual {v2, v3, v4}, Lz0/q;->f(J)Z

    move-result v16

    if-eqz v16, :cond_22

    move/from16 v28, v29

    :cond_22
    or-int v5, v5, v28

    :cond_23
    and-int v16, v0, v30

    move-object/from16 v0, p21

    if-nez v16, :cond_25

    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_24

    move/from16 v32, v33

    :cond_24
    or-int v5, v5, v32

    :cond_25
    const v16, 0x12492493

    and-int v0, v34, v16

    const v3, 0x12492492

    const/4 v4, 0x1

    if-ne v0, v3, :cond_27

    const v0, 0x2492493

    and-int/2addr v0, v5

    const v3, 0x2492492

    if-eq v0, v3, :cond_26

    goto :goto_14

    :cond_26
    const/4 v0, 0x0

    goto :goto_15

    :cond_27
    :goto_14
    move v0, v4

    :goto_15
    and-int/lit8 v3, v34, 0x1

    invoke-virtual {v2, v3, v0}, Lz0/q;->s(IZ)Z

    move-result v0

    if-eqz v0, :cond_2d

    invoke-virtual {v2}, Lz0/q;->z0()V

    and-int/lit8 v0, p23, 0x1

    if-eqz v0, :cond_29

    invoke-virtual {v2}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_28

    goto :goto_16

    .line 2
    :cond_28
    invoke-virtual {v2}, Lz0/q;->I()V

    :cond_29
    :goto_16
    invoke-virtual {v2}, Lz0/q;->Z()V

    and-int/lit8 v0, v34, 0xe

    const/4 v3, 0x4

    if-ne v0, v3, :cond_2a

    move v0, v4

    goto :goto_17

    :cond_2a
    const/4 v0, 0x0

    .line 3
    :goto_17
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_2b

    .line 4
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v0, :cond_2c

    .line 5
    :cond_2b
    new-instance v3, Lq0/k0;

    invoke-direct {v3, v1}, Lq0/k0;-><init>(LS/t1;)V

    .line 6
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 7
    :cond_2c
    check-cast v3, Lq0/k0;

    .line 8
    new-instance v0, Lq0/u0;

    move-object/from16 v11, p4

    move-object v14, v2

    move v15, v4

    move-object v12, v7

    move-object v10, v8

    move v7, v9

    move-object/from16 v9, p21

    move-object v2, v1

    move-object v1, v3

    move-object v8, v6

    move-wide/from16 v3, p17

    move-wide/from16 v5, p19

    invoke-direct/range {v0 .. v13}, Lq0/u0;-><init>(Lq0/k0;LS/K;JJILH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Lq0/B0;)V

    const v1, -0x49b75a84

    invoke-static {v1, v15, v0, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const v1, 0x537d9634

    .line 9
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    shr-int/lit8 v1, v34, 0x3

    and-int/lit8 v1, v1, 0xe

    or-int/lit8 v1, v1, 0x30

    .line 10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-virtual {v0, v2, v14, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 11
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    goto :goto_18

    :cond_2d
    move-object v14, v2

    move-object/from16 v2, p1

    .line 12
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 13
    :goto_18
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_2e

    move-object v1, v0

    new-instance v0, Lq0/v0;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    move-wide/from16 v12, p11

    move-wide/from16 v14, p13

    move-wide/from16 v16, p15

    move-wide/from16 v18, p17

    move-wide/from16 v20, p19

    move-object/from16 v22, p21

    move/from16 v23, p23

    move/from16 v24, p24

    move-object/from16 v36, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v24}, Lq0/v0;-><init>(LS/K;LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;II)V

    move-object/from16 v1, v36

    .line 14
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_2e
    return-void
.end method

.method public static final c(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    const v0, 0x283ddabc

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p7

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lz0/q;->c(Z)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x4

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    move v2, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x2

    .line 21
    :goto_0
    or-int v2, p8, v2

    .line 22
    .line 23
    move/from16 v8, p0

    .line 24
    .line 25
    invoke-virtual {v0, v8}, Lz0/q;->e(I)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const/16 v5, 0x20

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    move v4, v5

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v4, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v2, v4

    .line 38
    move-object/from16 v6, p1

    .line 39
    .line 40
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    const/16 v7, 0x100

    .line 45
    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    move v4, v7

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v2, v4

    .line 53
    move-object/from16 v12, p2

    .line 54
    .line 55
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_3

    .line 60
    .line 61
    const/16 v4, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v4, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v2, v4

    .line 67
    move-object/from16 v4, p4

    .line 68
    .line 69
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    const/high16 v11, 0x20000

    .line 74
    .line 75
    if-eqz v10, :cond_4

    .line 76
    .line 77
    move v10, v11

    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const/high16 v10, 0x10000

    .line 80
    .line 81
    :goto_4
    or-int/2addr v2, v10

    .line 82
    move-object/from16 v10, p5

    .line 83
    .line 84
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const/high16 v14, 0x100000

    .line 89
    .line 90
    if-eqz v13, :cond_5

    .line 91
    .line 92
    move v13, v14

    .line 93
    goto :goto_5

    .line 94
    :cond_5
    const/high16 v13, 0x80000

    .line 95
    .line 96
    :goto_5
    or-int/2addr v2, v13

    .line 97
    move-object/from16 v13, p6

    .line 98
    .line 99
    invoke-virtual {v0, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    if-eqz v15, :cond_6

    .line 104
    .line 105
    const/high16 v15, 0x800000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_6
    const/high16 v15, 0x400000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v2, v15

    .line 111
    const v15, 0x492493

    .line 112
    .line 113
    .line 114
    and-int/2addr v15, v2

    .line 115
    const v9, 0x492492

    .line 116
    .line 117
    .line 118
    if-eq v15, v9, :cond_7

    .line 119
    .line 120
    const/4 v9, 0x1

    .line 121
    goto :goto_7

    .line 122
    :cond_7
    const/4 v9, 0x0

    .line 123
    :goto_7
    and-int/lit8 v15, v2, 0x1

    .line 124
    .line 125
    invoke-virtual {v0, v15, v9}, Lz0/q;->s(IZ)Z

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_12

    .line 130
    .line 131
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 136
    .line 137
    if-ne v9, v15, :cond_8

    .line 138
    .line 139
    new-instance v9, Lq0/y0;

    .line 140
    .line 141
    invoke-direct {v9}, Lq0/y0;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_8
    check-cast v9, Lq0/y0;

    .line 148
    .line 149
    and-int/lit16 v1, v2, 0x380

    .line 150
    .line 151
    if-ne v1, v7, :cond_9

    .line 152
    .line 153
    const/4 v1, 0x1

    .line 154
    goto :goto_8

    .line 155
    :cond_9
    const/4 v1, 0x0

    .line 156
    :goto_8
    const/high16 v7, 0x380000

    .line 157
    .line 158
    and-int/2addr v7, v2

    .line 159
    if-ne v7, v14, :cond_a

    .line 160
    .line 161
    const/4 v7, 0x1

    .line 162
    goto :goto_9

    .line 163
    :cond_a
    const/4 v7, 0x0

    .line 164
    :goto_9
    or-int/2addr v1, v7

    .line 165
    const/high16 v7, 0x70000

    .line 166
    .line 167
    and-int/2addr v7, v2

    .line 168
    if-ne v7, v11, :cond_b

    .line 169
    .line 170
    const/4 v7, 0x1

    .line 171
    goto :goto_a

    .line 172
    :cond_b
    const/4 v7, 0x0

    .line 173
    :goto_a
    or-int/2addr v1, v7

    .line 174
    and-int/lit8 v7, v2, 0x70

    .line 175
    .line 176
    if-ne v7, v5, :cond_c

    .line 177
    .line 178
    const/4 v5, 0x1

    .line 179
    goto :goto_b

    .line 180
    :cond_c
    const/4 v5, 0x0

    .line 181
    :goto_b
    or-int/2addr v1, v5

    .line 182
    and-int/lit8 v5, v2, 0xe

    .line 183
    .line 184
    if-ne v5, v3, :cond_d

    .line 185
    .line 186
    const/4 v3, 0x1

    .line 187
    goto :goto_c

    .line 188
    :cond_d
    const/4 v3, 0x0

    .line 189
    :goto_c
    or-int/2addr v1, v3

    .line 190
    const/high16 v3, 0x1c00000

    .line 191
    .line 192
    and-int/2addr v3, v2

    .line 193
    const/high16 v5, 0x800000

    .line 194
    .line 195
    if-ne v3, v5, :cond_e

    .line 196
    .line 197
    const/4 v3, 0x1

    .line 198
    goto :goto_d

    .line 199
    :cond_e
    const/4 v3, 0x0

    .line 200
    :goto_d
    or-int/2addr v1, v3

    .line 201
    and-int/lit16 v2, v2, 0x1c00

    .line 202
    .line 203
    const/16 v3, 0x800

    .line 204
    .line 205
    if-ne v2, v3, :cond_f

    .line 206
    .line 207
    const/4 v2, 0x1

    .line 208
    goto :goto_e

    .line 209
    :cond_f
    const/4 v2, 0x0

    .line 210
    :goto_e
    or-int/2addr v1, v2

    .line 211
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    if-nez v1, :cond_10

    .line 216
    .line 217
    if-ne v2, v15, :cond_11

    .line 218
    .line 219
    :cond_10
    new-instance v4, Lq0/x0;

    .line 220
    .line 221
    move-object v5, v10

    .line 222
    move-object v10, v9

    .line 223
    move-object v9, v5

    .line 224
    move-object/from16 v7, p4

    .line 225
    .line 226
    move-object v5, v6

    .line 227
    move-object v11, v13

    .line 228
    move-object/from16 v6, p3

    .line 229
    .line 230
    invoke-direct/range {v4 .. v12}, Lq0/x0;-><init>(LH0/h;LH0/h;LH0/h;ILS/t1;Lq0/y0;LH0/h;LH0/h;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    move-object v2, v4

    .line 237
    :cond_11
    check-cast v2, Loi/p;

    .line 238
    .line 239
    const/4 v1, 0x0

    .line 240
    const/4 v3, 0x0

    .line 241
    const/4 v4, 0x1

    .line 242
    invoke-static {v1, v2, v0, v3, v4}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    goto :goto_f

    .line 246
    :cond_12
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 247
    .line 248
    .line 249
    :goto_f
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    if-eqz v0, :cond_13

    .line 254
    .line 255
    new-instance v4, Lk8/K0;

    .line 256
    .line 257
    move/from16 v5, p0

    .line 258
    .line 259
    move-object/from16 v6, p1

    .line 260
    .line 261
    move-object/from16 v7, p2

    .line 262
    .line 263
    move-object/from16 v8, p3

    .line 264
    .line 265
    move-object/from16 v9, p4

    .line 266
    .line 267
    move-object/from16 v10, p5

    .line 268
    .line 269
    move-object/from16 v11, p6

    .line 270
    .line 271
    move/from16 v12, p8

    .line 272
    .line 273
    invoke-direct/range {v4 .. v12}, Lk8/K0;-><init>(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;I)V

    .line 274
    .line 275
    .line 276
    iput-object v4, v0, Lz0/S0;->d:Loi/p;

    .line 277
    .line 278
    :cond_13
    return-void
.end method
