.class public final Lpc/W;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;FLX2/s$a;ILjava/lang/Integer;FLH0/h;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v8, p8

    .line 8
    .line 9
    const v0, 0x6565a6f7

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p7

    .line 13
    .line 14
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    and-int/lit8 v3, v8, 0x6

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v3, v4

    .line 32
    :goto_0
    or-int/2addr v3, v8

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v3, v8

    .line 35
    :goto_1
    and-int/lit8 v6, v8, 0x30

    .line 36
    .line 37
    if-nez v6, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Lz0/q;->d(F)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v6, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v6, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v3, v6

    .line 51
    :cond_3
    or-int/lit16 v6, v3, 0x180

    .line 52
    .line 53
    and-int/lit16 v7, v8, 0xc00

    .line 54
    .line 55
    if-nez v7, :cond_4

    .line 56
    .line 57
    or-int/lit16 v6, v3, 0x580

    .line 58
    .line 59
    :cond_4
    and-int/lit16 v3, v8, 0x6000

    .line 60
    .line 61
    if-nez v3, :cond_6

    .line 62
    .line 63
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_5

    .line 68
    .line 69
    const/16 v3, 0x4000

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_5
    const/16 v3, 0x2000

    .line 73
    .line 74
    :goto_3
    or-int/2addr v6, v3

    .line 75
    :cond_6
    const/high16 v3, 0x30000

    .line 76
    .line 77
    or-int/2addr v3, v6

    .line 78
    const/high16 v6, 0x180000

    .line 79
    .line 80
    and-int/2addr v6, v8

    .line 81
    const/high16 v7, 0x100000

    .line 82
    .line 83
    move-object/from16 v12, p6

    .line 84
    .line 85
    if-nez v6, :cond_8

    .line 86
    .line 87
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_7

    .line 92
    .line 93
    move v6, v7

    .line 94
    goto :goto_4

    .line 95
    :cond_7
    const/high16 v6, 0x80000

    .line 96
    .line 97
    :goto_4
    or-int/2addr v3, v6

    .line 98
    :cond_8
    const v6, 0x92493

    .line 99
    .line 100
    .line 101
    and-int/2addr v6, v3

    .line 102
    const v9, 0x92492

    .line 103
    .line 104
    .line 105
    if-ne v6, v9, :cond_a

    .line 106
    .line 107
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-nez v6, :cond_9

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    move-object/from16 v3, p2

    .line 118
    .line 119
    move/from16 v4, p3

    .line 120
    .line 121
    move/from16 v6, p5

    .line 122
    .line 123
    goto/16 :goto_c

    .line 124
    .line 125
    :cond_a
    :goto_5
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 126
    .line 127
    .line 128
    and-int/lit8 v6, v8, 0x1

    .line 129
    .line 130
    const/4 v14, 0x0

    .line 131
    const/4 v9, 0x1

    .line 132
    if-eqz v6, :cond_c

    .line 133
    .line 134
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_b

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_b
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 142
    .line 143
    .line 144
    and-int/lit16 v3, v3, -0x1c01

    .line 145
    .line 146
    move/from16 v10, p5

    .line 147
    .line 148
    move v6, v3

    .line 149
    move v11, v4

    .line 150
    move-object/from16 v3, p2

    .line 151
    .line 152
    move/from16 v4, p3

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_c
    :goto_6
    sget-object v6, LX2/s$a;->a:LX2/s$a;

    .line 156
    .line 157
    and-int/lit16 v3, v3, -0x1c01

    .line 158
    .line 159
    int-to-float v10, v14

    .line 160
    move-object v11, v6

    .line 161
    move v6, v3

    .line 162
    move-object v3, v11

    .line 163
    move v11, v4

    .line 164
    move v4, v9

    .line 165
    :goto_7
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 166
    .line 167
    .line 168
    sget v13, Loc/b;->j:F

    .line 169
    .line 170
    sget v15, Loc/b;->m:F

    .line 171
    .line 172
    sub-float v17, v13, v15

    .line 173
    .line 174
    if-nez v1, :cond_d

    .line 175
    .line 176
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    if-eqz v9, :cond_14

    .line 181
    .line 182
    new-instance v0, Lpc/P;

    .line 183
    .line 184
    move v6, v10

    .line 185
    move-object v7, v12

    .line 186
    invoke-direct/range {v0 .. v8}, Lpc/P;-><init>(Ljava/util/List;FLX2/s$a;ILjava/lang/Integer;FLH0/h;I)V

    .line 187
    .line 188
    .line 189
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 190
    .line 191
    return-void

    .line 192
    :cond_d
    int-to-float v1, v11

    .line 193
    mul-float/2addr v15, v1

    .line 194
    add-float v13, v15, p1

    .line 195
    .line 196
    sget-object v2, LX2/j;->a:Lz0/E1;

    .line 197
    .line 198
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    check-cast v2, LO1/h;

    .line 203
    .line 204
    iget-wide v11, v2, LO1/h;->a:J

    .line 205
    .line 206
    invoke-static {v11, v12}, LO1/h;->c(J)F

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    mul-float v1, v1, v17

    .line 211
    .line 212
    sub-float/2addr v2, v1

    .line 213
    if-eqz p4, :cond_f

    .line 214
    .line 215
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Integer;->intValue()I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    :cond_e
    :goto_8
    move v11, v1

    .line 220
    goto :goto_9

    .line 221
    :cond_f
    div-float/2addr v2, v13

    .line 222
    float-to-int v1, v2

    .line 223
    const/4 v2, 0x3

    .line 224
    invoke-static {v1, v9, v2}, Lui/j;->h(III)I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    if-ge v1, v9, :cond_e

    .line 229
    .line 230
    move v1, v9

    .line 231
    goto :goto_8

    .line 232
    :goto_9
    move-object/from16 v1, p0

    .line 233
    .line 234
    check-cast v1, Ljava/lang/Iterable;

    .line 235
    .line 236
    invoke-static {v1, v11}, Lbi/v;->S(Ljava/lang/Iterable;I)Ljava/util/ArrayList;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-static {v3}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 241
    .line 242
    .line 243
    move-result-object v16

    .line 244
    const/16 v18, 0x0

    .line 245
    .line 246
    const/16 v20, 0x0

    .line 247
    .line 248
    const/16 v21, 0xa

    .line 249
    .line 250
    move/from16 v19, v17

    .line 251
    .line 252
    invoke-static/range {v16 .. v21}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    const v5, -0x10763771

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    const/high16 v8, 0x380000

    .line 267
    .line 268
    and-int/2addr v8, v6

    .line 269
    if-ne v8, v7, :cond_10

    .line 270
    .line 271
    move v7, v9

    .line 272
    goto :goto_a

    .line 273
    :cond_10
    move v7, v14

    .line 274
    :goto_a
    or-int/2addr v5, v7

    .line 275
    invoke-virtual {v0, v11}, Lz0/q;->e(I)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    or-int/2addr v5, v7

    .line 280
    invoke-virtual {v0, v13}, Lz0/q;->d(F)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    or-int/2addr v5, v7

    .line 285
    const/high16 v7, 0x70000

    .line 286
    .line 287
    and-int/2addr v6, v7

    .line 288
    const/high16 v7, 0x20000

    .line 289
    .line 290
    if-ne v6, v7, :cond_11

    .line 291
    .line 292
    goto :goto_b

    .line 293
    :cond_11
    move v9, v14

    .line 294
    :goto_b
    or-int/2addr v5, v9

    .line 295
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    if-nez v5, :cond_12

    .line 300
    .line 301
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 302
    .line 303
    if-ne v6, v5, :cond_13

    .line 304
    .line 305
    :cond_12
    new-instance v8, Lpc/Q;

    .line 306
    .line 307
    move-object/from16 v12, p6

    .line 308
    .line 309
    move-object v9, v1

    .line 310
    invoke-direct/range {v8 .. v13}, Lpc/Q;-><init>(Ljava/util/ArrayList;FILH0/h;F)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    move-object v6, v8

    .line 317
    :cond_13
    check-cast v6, Loi/l;

    .line 318
    .line 319
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 320
    .line 321
    .line 322
    invoke-static {v2, v4, v6, v0, v14}, Lb3/t;->a(LX2/s;ILoi/l;Lz0/n;I)V

    .line 323
    .line 324
    .line 325
    move v6, v10

    .line 326
    :goto_c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    if-eqz v9, :cond_14

    .line 331
    .line 332
    new-instance v0, Lpc/S;

    .line 333
    .line 334
    move-object/from16 v1, p0

    .line 335
    .line 336
    move/from16 v2, p1

    .line 337
    .line 338
    move-object/from16 v5, p4

    .line 339
    .line 340
    move-object/from16 v7, p6

    .line 341
    .line 342
    move/from16 v8, p8

    .line 343
    .line 344
    invoke-direct/range {v0 .. v8}, Lpc/S;-><init>(Ljava/util/List;FLX2/s$a;ILjava/lang/Integer;FLH0/h;I)V

    .line 345
    .line 346
    .line 347
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 348
    .line 349
    :cond_14
    return-void
.end method
