.class public final LUb/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz1/c;ILjava/util/Map;LH/b0;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v10, p2

    .line 4
    .line 5
    move-object/from16 v11, p3

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x2

    .line 9
    const-string v3, "text"

    .line 10
    .line 11
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v3, -0x3f584bb4

    .line 15
    .line 16
    .line 17
    move-object/from16 v4, p5

    .line 18
    .line 19
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/16 v3, 0x20

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 v3, 0x10

    .line 33
    .line 34
    :goto_0
    or-int v3, p6, v3

    .line 35
    .line 36
    invoke-virtual {v7, v10}, Lz0/q;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const/16 v4, 0x100

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v4, 0x80

    .line 46
    .line 47
    :goto_1
    or-int/2addr v3, v4

    .line 48
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    const/16 v4, 0x800

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v4, 0x400

    .line 58
    .line 59
    :goto_2
    or-int/2addr v3, v4

    .line 60
    const/16 v4, 0xfa

    .line 61
    .line 62
    invoke-virtual {v7, v4}, Lz0/q;->e(I)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    const/16 v5, 0x4000

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/16 v5, 0x2000

    .line 72
    .line 73
    :goto_3
    or-int/2addr v3, v5

    .line 74
    const/high16 v5, 0x10000

    .line 75
    .line 76
    or-int/2addr v3, v5

    .line 77
    const v5, 0x12493

    .line 78
    .line 79
    .line 80
    and-int/2addr v5, v3

    .line 81
    const v6, 0x12492

    .line 82
    .line 83
    .line 84
    if-ne v5, v6, :cond_5

    .line 85
    .line 86
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-nez v5, :cond_4

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 94
    .line 95
    .line 96
    move-object/from16 v5, p4

    .line 97
    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :cond_5
    :goto_4
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 101
    .line 102
    .line 103
    and-int/lit8 v5, p6, 0x1

    .line 104
    .line 105
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    const/4 v8, 0x0

    .line 108
    const v9, -0x70001

    .line 109
    .line 110
    .line 111
    if-eqz v5, :cond_7

    .line 112
    .line 113
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_6

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_6
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 121
    .line 122
    .line 123
    and-int/2addr v3, v9

    .line 124
    move-object/from16 v12, p4

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_7
    :goto_5
    sget-object v5, LI/D;->d:LI/C;

    .line 128
    .line 129
    invoke-static {v4, v8, v5, v2}, LI/m;->f(IILI/B;I)LI/R0;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-static {v4, v2}, LH/p0;->e(LI/E;I)LH/N0;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    const/4 v5, 0x6

    .line 138
    const/high16 v12, 0x3f400000    # 0.75f

    .line 139
    .line 140
    const/4 v13, 0x0

    .line 141
    const/4 v14, 0x0

    .line 142
    invoke-static {v12, v13, v14, v5}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    const v13, 0x3f666666    # 0.9f

    .line 147
    .line 148
    .line 149
    invoke-static {v5, v13}, LH/p0;->g(LI/E;F)LH/N0;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v4, v5}, LH/M0;->b(LH/M0;)LH/N0;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    const/high16 v5, 0x42480000    # 50.0f

    .line 158
    .line 159
    const/4 v13, 0x4

    .line 160
    invoke-static {v12, v5, v14, v13}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    const v12, 0x483361c3

    .line 165
    .line 166
    .line 167
    invoke-virtual {v7, v12}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v12

    .line 174
    if-ne v12, v6, :cond_8

    .line 175
    .line 176
    new-instance v12, LI/h1;

    .line 177
    .line 178
    invoke-direct {v12, v2}, LI/h1;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_8
    check-cast v12, Loi/l;

    .line 185
    .line 186
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 187
    .line 188
    .line 189
    new-instance v13, LH/H0;

    .line 190
    .line 191
    invoke-direct {v13, v12}, LH/H0;-><init>(Loi/l;)V

    .line 192
    .line 193
    .line 194
    new-instance v12, LH/N0;

    .line 195
    .line 196
    new-instance v14, LH/f1;

    .line 197
    .line 198
    new-instance v15, LH/c1;

    .line 199
    .line 200
    invoke-direct {v15, v13, v5}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 201
    .line 202
    .line 203
    const/16 v18, 0x0

    .line 204
    .line 205
    const/16 v19, 0x0

    .line 206
    .line 207
    move-object/from16 v16, v15

    .line 208
    .line 209
    const/4 v15, 0x0

    .line 210
    const/16 v17, 0x0

    .line 211
    .line 212
    const/16 v20, 0x7d

    .line 213
    .line 214
    invoke-direct/range {v14 .. v20}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 215
    .line 216
    .line 217
    invoke-direct {v12, v14}, LH/N0;-><init>(LH/f1;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, v12}, LH/M0;->b(LH/M0;)LH/N0;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    sget-object v5, LH/O0;->a:LH/P0;

    .line 225
    .line 226
    sget v12, LH/c;->b:I

    .line 227
    .line 228
    new-instance v12, LH/b0;

    .line 229
    .line 230
    invoke-direct {v12, v4, v5}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 231
    .line 232
    .line 233
    and-int/2addr v3, v9

    .line 234
    :goto_6
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 235
    .line 236
    .line 237
    move v4, v3

    .line 238
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 239
    .line 240
    const v5, 0x48337950    # 183781.25f

    .line 241
    .line 242
    .line 243
    invoke-virtual {v7, v5}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v5

    .line 250
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    if-nez v5, :cond_9

    .line 255
    .line 256
    if-ne v9, v6, :cond_a

    .line 257
    .line 258
    :cond_9
    new-instance v9, LBa/W;

    .line 259
    .line 260
    invoke-direct {v9, v12, v2}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v7, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_a
    move-object v2, v9

    .line 267
    check-cast v2, Loi/l;

    .line 268
    .line 269
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 270
    .line 271
    .line 272
    new-instance v5, LUb/k;

    .line 273
    .line 274
    move-object/from16 v6, p0

    .line 275
    .line 276
    invoke-direct {v5, v6, v10, v11}, LUb/k;-><init>(LO0/i;ILjava/util/Map;)V

    .line 277
    .line 278
    .line 279
    const v8, 0x620b3728

    .line 280
    .line 281
    .line 282
    invoke-static {v8, v1, v5, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    shr-int/lit8 v4, v4, 0x3

    .line 287
    .line 288
    and-int/lit8 v4, v4, 0xe

    .line 289
    .line 290
    const v5, 0x180c30

    .line 291
    .line 292
    .line 293
    or-int v8, v4, v5

    .line 294
    .line 295
    const/4 v4, 0x0

    .line 296
    const/4 v5, 0x0

    .line 297
    const/16 v9, 0x30

    .line 298
    .line 299
    move-object/from16 v21, v6

    .line 300
    .line 301
    move-object v6, v1

    .line 302
    move-object/from16 v1, v21

    .line 303
    .line 304
    invoke-static/range {v0 .. v9}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 305
    .line 306
    .line 307
    move-object v5, v12

    .line 308
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    if-eqz v7, :cond_b

    .line 313
    .line 314
    new-instance v0, LUb/h;

    .line 315
    .line 316
    move-object/from16 v1, p0

    .line 317
    .line 318
    move-object/from16 v2, p1

    .line 319
    .line 320
    move/from16 v6, p6

    .line 321
    .line 322
    move v3, v10

    .line 323
    move-object v4, v11

    .line 324
    invoke-direct/range {v0 .. v6}, LUb/h;-><init>(LO0/i;Lz1/c;ILjava/util/Map;LH/b0;I)V

    .line 325
    .line 326
    .line 327
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 328
    .line 329
    :cond_b
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;IIFZLjava/util/Map;Loi/a;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v7, p6

    .line 6
    .line 7
    move/from16 v9, p9

    .line 8
    .line 9
    const v0, 0x4c2eb057    # 4.5793628E7f

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p8

    .line 13
    .line 14
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    and-int/lit8 v3, v9, 0x6

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v3, 0x2

    .line 31
    :goto_0
    or-int/2addr v3, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v3, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 35
    .line 36
    const/16 v5, 0x20

    .line 37
    .line 38
    if-nez v4, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    move v4, v5

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v3, v4

    .line 51
    :cond_3
    and-int/lit16 v4, v9, 0x180

    .line 52
    .line 53
    if-nez v4, :cond_5

    .line 54
    .line 55
    move/from16 v4, p2

    .line 56
    .line 57
    invoke-virtual {v0, v4}, Lz0/q;->e(I)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_4

    .line 62
    .line 63
    const/16 v8, 0x100

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v8, 0x80

    .line 67
    .line 68
    :goto_3
    or-int/2addr v3, v8

    .line 69
    goto :goto_4

    .line 70
    :cond_5
    move/from16 v4, p2

    .line 71
    .line 72
    :goto_4
    and-int/lit16 v8, v9, 0xc00

    .line 73
    .line 74
    if-nez v8, :cond_7

    .line 75
    .line 76
    move/from16 v8, p3

    .line 77
    .line 78
    invoke-virtual {v0, v8}, Lz0/q;->e(I)Z

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    if-eqz v11, :cond_6

    .line 83
    .line 84
    const/16 v11, 0x800

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_6
    const/16 v11, 0x400

    .line 88
    .line 89
    :goto_5
    or-int/2addr v3, v11

    .line 90
    goto :goto_6

    .line 91
    :cond_7
    move/from16 v8, p3

    .line 92
    .line 93
    :goto_6
    or-int/lit16 v3, v3, 0x6000

    .line 94
    .line 95
    const/high16 v11, 0x30000

    .line 96
    .line 97
    and-int/2addr v11, v9

    .line 98
    move/from16 v14, p5

    .line 99
    .line 100
    if-nez v11, :cond_9

    .line 101
    .line 102
    invoke-virtual {v0, v14}, Lz0/q;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v11

    .line 106
    if-eqz v11, :cond_8

    .line 107
    .line 108
    const/high16 v11, 0x20000

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_8
    const/high16 v11, 0x10000

    .line 112
    .line 113
    :goto_7
    or-int/2addr v3, v11

    .line 114
    :cond_9
    const/high16 v11, 0x180000

    .line 115
    .line 116
    and-int/2addr v11, v9

    .line 117
    if-nez v11, :cond_b

    .line 118
    .line 119
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v11

    .line 123
    if-eqz v11, :cond_a

    .line 124
    .line 125
    const/high16 v11, 0x100000

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_a
    const/high16 v11, 0x80000

    .line 129
    .line 130
    :goto_8
    or-int/2addr v3, v11

    .line 131
    :cond_b
    const/high16 v11, 0xc00000

    .line 132
    .line 133
    and-int/2addr v11, v9

    .line 134
    if-nez v11, :cond_d

    .line 135
    .line 136
    const/4 v11, 0x0

    .line 137
    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    if-eqz v11, :cond_c

    .line 142
    .line 143
    const/high16 v11, 0x800000

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_c
    const/high16 v11, 0x400000

    .line 147
    .line 148
    :goto_9
    or-int/2addr v3, v11

    .line 149
    :cond_d
    const/high16 v11, 0x6000000

    .line 150
    .line 151
    and-int/2addr v11, v9

    .line 152
    if-nez v11, :cond_f

    .line 153
    .line 154
    move-object/from16 v11, p7

    .line 155
    .line 156
    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    if-eqz v16, :cond_e

    .line 161
    .line 162
    const/high16 v16, 0x4000000

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_e
    const/high16 v16, 0x2000000

    .line 166
    .line 167
    :goto_a
    or-int v3, v3, v16

    .line 168
    .line 169
    goto :goto_b

    .line 170
    :cond_f
    move-object/from16 v11, p7

    .line 171
    .line 172
    :goto_b
    const v16, 0x2492493

    .line 173
    .line 174
    .line 175
    and-int v13, v3, v16

    .line 176
    .line 177
    const v10, 0x2492492

    .line 178
    .line 179
    .line 180
    if-ne v13, v10, :cond_11

    .line 181
    .line 182
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    if-nez v10, :cond_10

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_10
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 190
    .line 191
    .line 192
    move/from16 v5, p4

    .line 193
    .line 194
    goto/16 :goto_19

    .line 195
    .line 196
    :cond_11
    :goto_c
    const v10, 0x601714d4

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 200
    .line 201
    .line 202
    and-int/lit8 v10, v3, 0x70

    .line 203
    .line 204
    const/16 v20, 0x1

    .line 205
    .line 206
    if-ne v10, v5, :cond_12

    .line 207
    .line 208
    move/from16 v16, v20

    .line 209
    .line 210
    goto :goto_d

    .line 211
    :cond_12
    const/16 v16, 0x0

    .line 212
    .line 213
    :goto_d
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v17

    .line 217
    or-int v16, v16, v17

    .line 218
    .line 219
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 224
    .line 225
    if-nez v16, :cond_13

    .line 226
    .line 227
    if-ne v6, v5, :cond_16

    .line 228
    .line 229
    :cond_13
    const-string v6, " "

    .line 230
    .line 231
    filled-new-array {v6}, [Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v15

    .line 235
    const/4 v12, 0x6

    .line 236
    invoke-static {v2, v15, v12}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    check-cast v12, Ljava/lang/Iterable;

    .line 241
    .line 242
    new-instance v15, Ljava/util/ArrayList;

    .line 243
    .line 244
    const/16 v13, 0xa

    .line 245
    .line 246
    invoke-static {v12, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    invoke-direct {v15, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v12

    .line 257
    :goto_e
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v13

    .line 261
    if-eqz v13, :cond_15

    .line 262
    .line 263
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v13

    .line 267
    check-cast v13, Ljava/lang/String;

    .line 268
    .line 269
    new-instance v4, Lz1/c$b;

    .line 270
    .line 271
    invoke-direct {v4}, Lz1/c$b;-><init>()V

    .line 272
    .line 273
    .line 274
    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 275
    .line 276
    .line 277
    move-result-object v8

    .line 278
    invoke-interface {v8, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    if-eqz v8, :cond_14

    .line 283
    .line 284
    invoke-static {v4, v13}, Lb0/M0;->a(Lz1/c$b;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v4, v6}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    goto :goto_f

    .line 291
    :cond_14
    invoke-virtual {v4, v13}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4, v6}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    :goto_f
    invoke-virtual {v4}, Lz1/c$b;->i()Lz1/c;

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move/from16 v4, p2

    .line 305
    .line 306
    move/from16 v8, p3

    .line 307
    .line 308
    goto :goto_e

    .line 309
    :cond_15
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    move-object v6, v15

    .line 313
    :cond_16
    move-object v15, v6

    .line 314
    check-cast v15, Ljava/util/List;

    .line 315
    .line 316
    const/4 v4, 0x0

    .line 317
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    const v6, 0x60172fe3

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    if-ne v6, v5, :cond_17

    .line 335
    .line 336
    new-instance v6, LSa/l;

    .line 337
    .line 338
    const/4 v8, 0x2

    .line 339
    invoke-direct {v6, v8}, LSa/l;-><init>(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    :cond_17
    check-cast v6, Loi/a;

    .line 346
    .line 347
    const/4 v8, 0x0

    .line 348
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 349
    .line 350
    .line 351
    const/16 v12, 0x30

    .line 352
    .line 353
    invoke-static {v4, v6, v0, v12}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    check-cast v4, Lz0/r0;

    .line 358
    .line 359
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    const v12, 0x60173a78

    .line 364
    .line 365
    .line 366
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 367
    .line 368
    .line 369
    const/high16 v12, 0x70000

    .line 370
    .line 371
    and-int/2addr v12, v3

    .line 372
    const/high16 v13, 0x20000

    .line 373
    .line 374
    if-ne v12, v13, :cond_18

    .line 375
    .line 376
    move/from16 v12, v20

    .line 377
    .line 378
    goto :goto_10

    .line 379
    :cond_18
    move v12, v8

    .line 380
    :goto_10
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v13

    .line 384
    or-int/2addr v12, v13

    .line 385
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v13

    .line 389
    or-int/2addr v12, v13

    .line 390
    const v13, 0xe000

    .line 391
    .line 392
    .line 393
    and-int/2addr v13, v3

    .line 394
    const/16 v8, 0x4000

    .line 395
    .line 396
    if-ne v13, v8, :cond_19

    .line 397
    .line 398
    move/from16 v8, v20

    .line 399
    .line 400
    goto :goto_11

    .line 401
    :cond_19
    const/4 v8, 0x0

    .line 402
    :goto_11
    or-int/2addr v8, v12

    .line 403
    const/high16 v12, 0xe000000

    .line 404
    .line 405
    and-int/2addr v12, v3

    .line 406
    const/high16 v13, 0x4000000

    .line 407
    .line 408
    if-ne v12, v13, :cond_1a

    .line 409
    .line 410
    move/from16 v12, v20

    .line 411
    .line 412
    goto :goto_12

    .line 413
    :cond_1a
    const/4 v12, 0x0

    .line 414
    :goto_12
    or-int/2addr v8, v12

    .line 415
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v12

    .line 419
    const/high16 v18, 0x3f000000    # 0.5f

    .line 420
    .line 421
    if-nez v8, :cond_1c

    .line 422
    .line 423
    if-ne v12, v5, :cond_1b

    .line 424
    .line 425
    goto :goto_13

    .line 426
    :cond_1b
    move-object v8, v4

    .line 427
    const/high16 v4, 0x800000

    .line 428
    .line 429
    const/4 v11, 0x0

    .line 430
    goto :goto_14

    .line 431
    :cond_1c
    :goto_13
    new-instance v13, LUb/l;

    .line 432
    .line 433
    const/16 v19, 0x0

    .line 434
    .line 435
    move-object/from16 v17, v4

    .line 436
    .line 437
    move-object/from16 v16, v11

    .line 438
    .line 439
    const/high16 v4, 0x800000

    .line 440
    .line 441
    const/4 v11, 0x0

    .line 442
    invoke-direct/range {v13 .. v19}, LUb/l;-><init>(ZLjava/util/List;Loi/a;Lz0/r0;FLkotlin/coroutines/Continuation;)V

    .line 443
    .line 444
    .line 445
    move-object/from16 v8, v17

    .line 446
    .line 447
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    move-object v12, v13

    .line 451
    :goto_14
    check-cast v12, Loi/p;

    .line 452
    .line 453
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 454
    .line 455
    .line 456
    invoke-static {v2, v6, v12, v0}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 457
    .line 458
    .line 459
    const v6, 0x6017a093

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 463
    .line 464
    .line 465
    const/16 v6, 0x20

    .line 466
    .line 467
    if-ne v10, v6, :cond_1d

    .line 468
    .line 469
    move/from16 v13, v20

    .line 470
    .line 471
    goto :goto_15

    .line 472
    :cond_1d
    move v13, v11

    .line 473
    :goto_15
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    if-nez v13, :cond_1e

    .line 478
    .line 479
    if-ne v6, v5, :cond_1f

    .line 480
    .line 481
    :cond_1e
    new-instance v6, Lz1/c;

    .line 482
    .line 483
    invoke-direct {v6, v2}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    :cond_1f
    check-cast v6, Lz1/c;

    .line 490
    .line 491
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 492
    .line 493
    .line 494
    const/high16 v10, 0x3f800000    # 1.0f

    .line 495
    .line 496
    invoke-static {v1, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 497
    .line 498
    .line 499
    move-result-object v10

    .line 500
    const v12, 0x6017bdc7

    .line 501
    .line 502
    .line 503
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 504
    .line 505
    .line 506
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    move-result v12

    .line 510
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v13

    .line 514
    if-nez v12, :cond_20

    .line 515
    .line 516
    if-ne v13, v5, :cond_21

    .line 517
    .line 518
    :cond_20
    new-instance v13, LU5/V;

    .line 519
    .line 520
    const/4 v12, 0x1

    .line 521
    invoke-direct {v13, v6, v12}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    :cond_21
    check-cast v13, Loi/l;

    .line 528
    .line 529
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 530
    .line 531
    .line 532
    invoke-static {v10, v13}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 533
    .line 534
    .line 535
    move-result-object v10

    .line 536
    const v6, 0x6017cbfa

    .line 537
    .line 538
    .line 539
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    move-result v6

    .line 546
    and-int/lit16 v12, v3, 0x380

    .line 547
    .line 548
    const/16 v13, 0x100

    .line 549
    .line 550
    if-ne v12, v13, :cond_22

    .line 551
    .line 552
    move/from16 v13, v20

    .line 553
    .line 554
    goto :goto_16

    .line 555
    :cond_22
    move v13, v11

    .line 556
    :goto_16
    or-int/2addr v6, v13

    .line 557
    and-int/lit16 v12, v3, 0x1c00

    .line 558
    .line 559
    const/16 v13, 0x800

    .line 560
    .line 561
    if-ne v12, v13, :cond_23

    .line 562
    .line 563
    move/from16 v13, v20

    .line 564
    .line 565
    goto :goto_17

    .line 566
    :cond_23
    move v13, v11

    .line 567
    :goto_17
    or-int/2addr v6, v13

    .line 568
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v12

    .line 572
    or-int/2addr v6, v12

    .line 573
    const/high16 v12, 0x1c00000

    .line 574
    .line 575
    and-int/2addr v3, v12

    .line 576
    if-ne v3, v4, :cond_24

    .line 577
    .line 578
    move/from16 v13, v20

    .line 579
    .line 580
    goto :goto_18

    .line 581
    :cond_24
    move v13, v11

    .line 582
    :goto_18
    or-int v3, v6, v13

    .line 583
    .line 584
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v4

    .line 588
    or-int/2addr v3, v4

    .line 589
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v4

    .line 593
    if-nez v3, :cond_25

    .line 594
    .line 595
    if-ne v4, v5, :cond_26

    .line 596
    .line 597
    :cond_25
    new-instance v3, LUb/i;

    .line 598
    .line 599
    move/from16 v5, p2

    .line 600
    .line 601
    move/from16 v6, p3

    .line 602
    .line 603
    move-object v4, v15

    .line 604
    invoke-direct/range {v3 .. v8}, LUb/i;-><init>(Ljava/util/List;IILjava/util/Map;Lz0/r0;)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    move-object v4, v3

    .line 611
    :cond_26
    check-cast v4, Loi/p;

    .line 612
    .line 613
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 614
    .line 615
    .line 616
    invoke-static {v10, v4, v0, v11, v11}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 617
    .line 618
    .line 619
    move/from16 v5, v18

    .line 620
    .line 621
    :goto_19
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 622
    .line 623
    .line 624
    move-result-object v10

    .line 625
    if-eqz v10, :cond_27

    .line 626
    .line 627
    new-instance v0, LUb/j;

    .line 628
    .line 629
    move/from16 v3, p2

    .line 630
    .line 631
    move/from16 v4, p3

    .line 632
    .line 633
    move/from16 v6, p5

    .line 634
    .line 635
    move-object/from16 v7, p6

    .line 636
    .line 637
    move-object/from16 v8, p7

    .line 638
    .line 639
    invoke-direct/range {v0 .. v9}, LUb/j;-><init>(LO0/i;Ljava/lang/String;IIFZLjava/util/Map;Loi/a;I)V

    .line 640
    .line 641
    .line 642
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 643
    .line 644
    :cond_27
    return-void
.end method

.method public static final c(LO0/i;Lz1/c;IIZLI/M;Ljava/util/Map;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move/from16 v8, p8

    .line 10
    .line 11
    const-string v4, "text"

    .line 12
    .line 13
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v4, 0x59531d11

    .line 17
    .line 18
    .line 19
    move-object/from16 v5, p7

    .line 20
    .line 21
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    and-int/lit8 v4, v8, 0x6

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_0

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v4, v5

    .line 39
    :goto_0
    or-int/2addr v4, v8

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v8

    .line 42
    :goto_1
    and-int/lit8 v6, v8, 0x30

    .line 43
    .line 44
    const/16 v7, 0x20

    .line 45
    .line 46
    if-nez v6, :cond_3

    .line 47
    .line 48
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_2

    .line 53
    .line 54
    move v6, v7

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v6, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v4, v6

    .line 59
    :cond_3
    and-int/lit16 v6, v8, 0x180

    .line 60
    .line 61
    if-nez v6, :cond_5

    .line 62
    .line 63
    invoke-virtual {v9, v0}, Lz0/q;->e(I)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_4

    .line 68
    .line 69
    const/16 v6, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v6, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v4, v6

    .line 75
    :cond_5
    and-int/lit16 v6, v8, 0xc00

    .line 76
    .line 77
    move/from16 v15, p3

    .line 78
    .line 79
    if-nez v6, :cond_7

    .line 80
    .line 81
    invoke-virtual {v9, v15}, Lz0/q;->e(I)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_6

    .line 86
    .line 87
    const/16 v6, 0x800

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v6, 0x400

    .line 91
    .line 92
    :goto_4
    or-int/2addr v4, v6

    .line 93
    :cond_7
    and-int/lit16 v6, v8, 0x6000

    .line 94
    .line 95
    if-nez v6, :cond_9

    .line 96
    .line 97
    invoke-virtual {v9, v3}, Lz0/q;->c(Z)Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_8

    .line 102
    .line 103
    const/16 v6, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v6, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v4, v6

    .line 109
    :cond_9
    const/high16 v6, 0x30000

    .line 110
    .line 111
    and-int/2addr v6, v8

    .line 112
    if-nez v6, :cond_a

    .line 113
    .line 114
    const/high16 v6, 0x10000

    .line 115
    .line 116
    or-int/2addr v4, v6

    .line 117
    :cond_a
    const/high16 v6, 0x180000

    .line 118
    .line 119
    and-int/2addr v6, v8

    .line 120
    move-object/from16 v11, p6

    .line 121
    .line 122
    if-nez v6, :cond_c

    .line 123
    .line 124
    invoke-virtual {v9, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_b

    .line 129
    .line 130
    const/high16 v6, 0x100000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_b
    const/high16 v6, 0x80000

    .line 134
    .line 135
    :goto_6
    or-int/2addr v4, v6

    .line 136
    :cond_c
    const v6, 0x92493

    .line 137
    .line 138
    .line 139
    and-int/2addr v6, v4

    .line 140
    const v12, 0x92492

    .line 141
    .line 142
    .line 143
    if-ne v6, v12, :cond_e

    .line 144
    .line 145
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-nez v6, :cond_d

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_d
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    move-object/from16 v6, p5

    .line 156
    .line 157
    move-object/from16 v20, v9

    .line 158
    .line 159
    goto/16 :goto_12

    .line 160
    .line 161
    :cond_e
    :goto_7
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 162
    .line 163
    .line 164
    and-int/lit8 v6, v8, 0x1

    .line 165
    .line 166
    const/4 v12, 0x0

    .line 167
    const/4 v13, 0x0

    .line 168
    const v14, -0x70001

    .line 169
    .line 170
    .line 171
    if-eqz v6, :cond_10

    .line 172
    .line 173
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    if-eqz v6, :cond_f

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_f
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 181
    .line 182
    .line 183
    and-int/2addr v4, v14

    .line 184
    move-object/from16 v6, p5

    .line 185
    .line 186
    :goto_8
    move v14, v4

    .line 187
    goto :goto_a

    .line 188
    :cond_10
    :goto_9
    sget-object v6, LI/D;->d:LI/C;

    .line 189
    .line 190
    move/from16 p7, v14

    .line 191
    .line 192
    const/16 v14, 0x5dc

    .line 193
    .line 194
    invoke-static {v14, v13, v6, v5}, LI/m;->f(IILI/B;I)LI/R0;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    const/4 v6, 0x6

    .line 199
    invoke-static {v5, v12, v6}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    and-int v4, v4, p7

    .line 204
    .line 205
    move-object v6, v5

    .line 206
    goto :goto_8

    .line 207
    :goto_a
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 208
    .line 209
    .line 210
    const v4, -0x333e4b09    # -1.015582E8f

    .line 211
    .line 212
    .line 213
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 221
    .line 222
    if-ne v4, v5, :cond_11

    .line 223
    .line 224
    invoke-static {v12}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    invoke-virtual {v9, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :cond_11
    move-object v12, v4

    .line 232
    check-cast v12, Lz0/t0;

    .line 233
    .line 234
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 235
    .line 236
    .line 237
    const v4, -0x333e413c

    .line 238
    .line 239
    .line 240
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    and-int/lit8 v4, v14, 0x70

    .line 244
    .line 245
    const/16 v16, 0x1

    .line 246
    .line 247
    if-ne v4, v7, :cond_12

    .line 248
    .line 249
    move/from16 v17, v16

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_12
    move/from16 v17, v13

    .line 253
    .line 254
    :goto_b
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    if-nez v17, :cond_13

    .line 259
    .line 260
    if-ne v7, v5, :cond_14

    .line 261
    .line 262
    :cond_13
    const/4 v7, 0x0

    .line 263
    invoke-static {v7}, LI/e;->a(F)LI/c;

    .line 264
    .line 265
    .line 266
    move-result-object v7

    .line 267
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :cond_14
    check-cast v7, LI/c;

    .line 271
    .line 272
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 273
    .line 274
    .line 275
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 276
    .line 277
    .line 278
    move-result-object v13

    .line 279
    const v10, -0x333e36d7    # -1.0159956E8f

    .line 280
    .line 281
    .line 282
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 283
    .line 284
    .line 285
    const p5, 0xe000

    .line 286
    .line 287
    .line 288
    and-int v10, v14, p5

    .line 289
    .line 290
    const/16 v2, 0x4000

    .line 291
    .line 292
    if-ne v10, v2, :cond_15

    .line 293
    .line 294
    move/from16 p7, v16

    .line 295
    .line 296
    :goto_c
    const/16 v2, 0x20

    .line 297
    .line 298
    goto :goto_d

    .line 299
    :cond_15
    const/16 p7, 0x0

    .line 300
    .line 301
    goto :goto_c

    .line 302
    :goto_d
    if-ne v4, v2, :cond_16

    .line 303
    .line 304
    move/from16 v2, v16

    .line 305
    .line 306
    goto :goto_e

    .line 307
    :cond_16
    const/4 v2, 0x0

    .line 308
    :goto_e
    or-int v2, p7, v2

    .line 309
    .line 310
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    or-int/2addr v2, v4

    .line 315
    invoke-virtual {v9, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v4

    .line 319
    or-int/2addr v2, v4

    .line 320
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    if-nez v2, :cond_18

    .line 325
    .line 326
    if-ne v4, v5, :cond_17

    .line 327
    .line 328
    goto :goto_f

    .line 329
    :cond_17
    move-object v2, v4

    .line 330
    move-object v8, v5

    .line 331
    move-object/from16 v24, v6

    .line 332
    .line 333
    move-object v5, v7

    .line 334
    move-object/from16 v4, p1

    .line 335
    .line 336
    goto :goto_10

    .line 337
    :cond_18
    :goto_f
    new-instance v2, LUb/o;

    .line 338
    .line 339
    move-object v4, v5

    .line 340
    move-object v5, v7

    .line 341
    const/4 v7, 0x0

    .line 342
    move-object v8, v4

    .line 343
    move-object/from16 v4, p1

    .line 344
    .line 345
    invoke-direct/range {v2 .. v7}, LUb/o;-><init>(ZLz1/c;LI/c;LI/M;Lkotlin/coroutines/Continuation;)V

    .line 346
    .line 347
    .line 348
    move-object/from16 v24, v6

    .line 349
    .line 350
    invoke-virtual {v9, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    :goto_10
    check-cast v2, Loi/p;

    .line 354
    .line 355
    const/4 v6, 0x0

    .line 356
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 357
    .line 358
    .line 359
    invoke-static {v13, v4, v2, v9}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 360
    .line 361
    .line 362
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 363
    .line 364
    const v6, -0x333dfff8

    .line 365
    .line 366
    .line 367
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v6

    .line 374
    if-ne v6, v8, :cond_19

    .line 375
    .line 376
    new-instance v6, LSa/T;

    .line 377
    .line 378
    const/4 v7, 0x2

    .line 379
    invoke-direct {v6, v7}, LSa/T;-><init>(I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    :cond_19
    check-cast v6, Loi/l;

    .line 386
    .line 387
    const/4 v7, 0x0

    .line 388
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 389
    .line 390
    .line 391
    invoke-static {v2, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    const v6, -0x333debe9

    .line 396
    .line 397
    .line 398
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 399
    .line 400
    .line 401
    const/16 v6, 0x4000

    .line 402
    .line 403
    if-ne v10, v6, :cond_1a

    .line 404
    .line 405
    goto :goto_11

    .line 406
    :cond_1a
    const/16 v16, 0x0

    .line 407
    .line 408
    :goto_11
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    or-int v6, v16, v6

    .line 413
    .line 414
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    if-nez v6, :cond_1b

    .line 419
    .line 420
    if-ne v7, v8, :cond_1c

    .line 421
    .line 422
    :cond_1b
    new-instance v7, LUb/c;

    .line 423
    .line 424
    invoke-direct {v7, v3, v5, v12}, LUb/c;-><init>(ZLI/c;Lz0/t0;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    :cond_1c
    check-cast v7, Loi/l;

    .line 431
    .line 432
    const/4 v6, 0x0

    .line 433
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 434
    .line 435
    .line 436
    invoke-static {v2, v7}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 441
    .line 442
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    check-cast v5, Lbc/a;

    .line 447
    .line 448
    iget-wide v5, v5, Lbc/a;->z:J

    .line 449
    .line 450
    invoke-interface {v1, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 455
    .line 456
    invoke-virtual {v9, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    check-cast v7, Lbc/g;

    .line 461
    .line 462
    iget-object v7, v7, Lbc/g;->l:Lg8/a;

    .line 463
    .line 464
    invoke-virtual {v7, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 465
    .line 466
    .line 467
    move-result-object v19

    .line 468
    new-instance v10, LK1/h;

    .line 469
    .line 470
    invoke-direct {v10, v0}, LK1/h;-><init>(I)V

    .line 471
    .line 472
    .line 473
    const v7, -0x333c3770

    .line 474
    .line 475
    .line 476
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v7

    .line 483
    if-ne v7, v8, :cond_1d

    .line 484
    .line 485
    new-instance v7, LL0/g;

    .line 486
    .line 487
    const/4 v8, 0x2

    .line 488
    invoke-direct {v7, v12, v8}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    :cond_1d
    move-object/from16 v18, v7

    .line 495
    .line 496
    check-cast v18, Loi/l;

    .line 497
    .line 498
    const/4 v7, 0x0

    .line 499
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    shr-int/lit8 v7, v14, 0x3

    .line 503
    .line 504
    and-int/lit8 v21, v7, 0xe

    .line 505
    .line 506
    shr-int/lit8 v7, v14, 0x6

    .line 507
    .line 508
    and-int/lit8 v7, v7, 0xe

    .line 509
    .line 510
    const v8, 0xc00180

    .line 511
    .line 512
    .line 513
    or-int/2addr v7, v8

    .line 514
    shl-int/lit8 v8, v14, 0x3

    .line 515
    .line 516
    and-int v8, v8, p5

    .line 517
    .line 518
    or-int/2addr v7, v8

    .line 519
    const/high16 v8, 0x380000

    .line 520
    .line 521
    and-int/2addr v8, v14

    .line 522
    or-int v22, v7, v8

    .line 523
    .line 524
    const/4 v14, 0x0

    .line 525
    const/16 v16, 0x0

    .line 526
    .line 527
    move-wide v4, v5

    .line 528
    const-wide/16 v6, 0x0

    .line 529
    .line 530
    move-object/from16 v20, v9

    .line 531
    .line 532
    const-wide/16 v8, 0x0

    .line 533
    .line 534
    const-wide/16 v11, 0x0

    .line 535
    .line 536
    const/4 v13, 0x2

    .line 537
    const v23, 0xabf8

    .line 538
    .line 539
    .line 540
    move-object/from16 v17, p6

    .line 541
    .line 542
    move-object v3, v2

    .line 543
    move-object/from16 v2, p1

    .line 544
    .line 545
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 546
    .line 547
    .line 548
    move-object/from16 v6, v24

    .line 549
    .line 550
    :goto_12
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 551
    .line 552
    .line 553
    move-result-object v9

    .line 554
    if-eqz v9, :cond_1e

    .line 555
    .line 556
    new-instance v0, LUb/d;

    .line 557
    .line 558
    move-object/from16 v2, p1

    .line 559
    .line 560
    move/from16 v3, p2

    .line 561
    .line 562
    move/from16 v4, p3

    .line 563
    .line 564
    move/from16 v5, p4

    .line 565
    .line 566
    move-object/from16 v7, p6

    .line 567
    .line 568
    move/from16 v8, p8

    .line 569
    .line 570
    invoke-direct/range {v0 .. v8}, LUb/d;-><init>(LO0/i;Lz1/c;IIZLI/M;Ljava/util/Map;I)V

    .line 571
    .line 572
    .line 573
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 574
    .line 575
    :cond_1e
    return-void
.end method

.method public static final d(Ljava/util/List;IIILjava/util/Map;Lz0/n;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/c;",
            ">;III",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    const v0, -0x26452d8a

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p5

    .line 13
    .line 14
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v13

    .line 18
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int v0, p6, v0

    .line 28
    .line 29
    invoke-virtual {v13, v2}, Lz0/q;->e(I)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    const/16 v4, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v4, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v4

    .line 41
    invoke-virtual {v13, v3}, Lz0/q;->e(I)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    const/16 v4, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v4

    .line 53
    move/from16 v11, p3

    .line 54
    .line 55
    invoke-virtual {v13, v11}, Lz0/q;->e(I)Z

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
    or-int/2addr v0, v4

    .line 67
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_4

    .line 72
    .line 73
    const/16 v4, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v4, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v4

    .line 79
    and-int/lit16 v4, v0, 0x2493

    .line 80
    .line 81
    const/16 v6, 0x2492

    .line 82
    .line 83
    if-ne v4, v6, :cond_6

    .line 84
    .line 85
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_5

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 93
    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_6
    :goto_5
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 97
    .line 98
    const/high16 v6, 0x3f800000    # 1.0f

    .line 99
    .line 100
    invoke-static {v4, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    sget-object v8, LS/e;->c:LS/e$l;

    .line 105
    .line 106
    new-instance v4, LUb/p$a;

    .line 107
    .line 108
    invoke-direct {v4, v1, v2, v3, v5}, LUb/p$a;-><init>(Ljava/util/List;IILjava/util/Map;)V

    .line 109
    .line 110
    .line 111
    const v7, -0x743d6f25

    .line 112
    .line 113
    .line 114
    const/4 v9, 0x1

    .line 115
    invoke-static {v7, v9, v4, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    shl-int/lit8 v0, v0, 0x6

    .line 120
    .line 121
    const/high16 v4, 0x70000

    .line 122
    .line 123
    and-int/2addr v0, v4

    .line 124
    const v4, 0x180186

    .line 125
    .line 126
    .line 127
    or-int v14, v0, v4

    .line 128
    .line 129
    const/4 v9, 0x0

    .line 130
    const/4 v10, 0x0

    .line 131
    const/4 v7, 0x0

    .line 132
    const/16 v15, 0x1a

    .line 133
    .line 134
    invoke-static/range {v6 .. v15}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    :goto_6
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    if-eqz v7, :cond_7

    .line 142
    .line 143
    new-instance v0, LUb/b;

    .line 144
    .line 145
    move/from16 v4, p3

    .line 146
    .line 147
    move/from16 v6, p6

    .line 148
    .line 149
    invoke-direct/range {v0 .. v6}, LUb/b;-><init>(Ljava/util/List;IIILjava/util/Map;I)V

    .line 150
    .line 151
    .line 152
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 153
    .line 154
    :cond_7
    return-void
.end method

.method public static final e(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;Lz0/n;II)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lz1/c;",
            "I",
            "Lz1/X;",
            "JII",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v3, p10

    .line 8
    .line 9
    const-string v4, "text"

    .line 10
    .line 11
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v4, 0x4e1e59c8    # 6.64171E8f

    .line 15
    .line 16
    .line 17
    move-object/from16 v5, p9

    .line 18
    .line 19
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    and-int/lit8 v5, v3, 0x6

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    if-nez v5, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    const/4 v5, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v5, v6

    .line 37
    :goto_0
    or-int/2addr v5, v3

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v5, v3

    .line 40
    :goto_1
    and-int/lit8 v7, v3, 0x30

    .line 41
    .line 42
    if-nez v7, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    const/16 v7, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v7, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v5, v7

    .line 56
    :cond_3
    and-int/lit16 v7, v3, 0x180

    .line 57
    .line 58
    if-nez v7, :cond_5

    .line 59
    .line 60
    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-eqz v7, :cond_4

    .line 65
    .line 66
    const/16 v7, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v7, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v5, v7

    .line 72
    :cond_5
    and-int/lit16 v7, v3, 0xc00

    .line 73
    .line 74
    if-nez v7, :cond_6

    .line 75
    .line 76
    or-int/lit16 v5, v5, 0x400

    .line 77
    .line 78
    :cond_6
    and-int/lit16 v7, v3, 0x6000

    .line 79
    .line 80
    if-nez v7, :cond_7

    .line 81
    .line 82
    or-int/lit16 v5, v5, 0x2000

    .line 83
    .line 84
    :cond_7
    and-int/lit8 v7, p11, 0x20

    .line 85
    .line 86
    const/high16 v8, 0x30000

    .line 87
    .line 88
    if-eqz v7, :cond_9

    .line 89
    .line 90
    or-int/2addr v5, v8

    .line 91
    :cond_8
    move/from16 v8, p6

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_9
    and-int/2addr v8, v3

    .line 95
    if-nez v8, :cond_8

    .line 96
    .line 97
    move/from16 v8, p6

    .line 98
    .line 99
    invoke-virtual {v4, v8}, Lz0/q;->e(I)Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-eqz v9, :cond_a

    .line 104
    .line 105
    const/high16 v9, 0x20000

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_a
    const/high16 v9, 0x10000

    .line 109
    .line 110
    :goto_4
    or-int/2addr v5, v9

    .line 111
    :goto_5
    const/high16 v9, 0x180000

    .line 112
    .line 113
    or-int/2addr v5, v9

    .line 114
    const/high16 v9, 0xc00000

    .line 115
    .line 116
    and-int/2addr v9, v3

    .line 117
    if-nez v9, :cond_c

    .line 118
    .line 119
    move-object/from16 v9, p8

    .line 120
    .line 121
    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    if-eqz v10, :cond_b

    .line 126
    .line 127
    const/high16 v10, 0x800000

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_b
    const/high16 v10, 0x400000

    .line 131
    .line 132
    :goto_6
    or-int/2addr v5, v10

    .line 133
    goto :goto_7

    .line 134
    :cond_c
    move-object/from16 v9, p8

    .line 135
    .line 136
    :goto_7
    const v10, 0x492493

    .line 137
    .line 138
    .line 139
    and-int/2addr v10, v5

    .line 140
    const v11, 0x492492

    .line 141
    .line 142
    .line 143
    if-ne v10, v11, :cond_e

    .line 144
    .line 145
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    if-nez v10, :cond_d

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_d
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    move-wide/from16 v5, p4

    .line 156
    .line 157
    move-object v1, v4

    .line 158
    move v7, v8

    .line 159
    move-object/from16 v4, p3

    .line 160
    .line 161
    move/from16 v8, p7

    .line 162
    .line 163
    goto/16 :goto_d

    .line 164
    .line 165
    :cond_e
    :goto_8
    invoke-virtual {v4}, Lz0/q;->z0()V

    .line 166
    .line 167
    .line 168
    and-int/lit8 v10, v3, 0x1

    .line 169
    .line 170
    const v11, -0xfc01

    .line 171
    .line 172
    .line 173
    if-eqz v10, :cond_10

    .line 174
    .line 175
    invoke-virtual {v4}, Lz0/q;->g0()Z

    .line 176
    .line 177
    .line 178
    move-result v10

    .line 179
    if-eqz v10, :cond_f

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_f
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 183
    .line 184
    .line 185
    and-int/2addr v5, v11

    .line 186
    move-object/from16 v19, p3

    .line 187
    .line 188
    move-wide/from16 v12, p4

    .line 189
    .line 190
    move/from16 v6, p7

    .line 191
    .line 192
    move v15, v8

    .line 193
    goto :goto_b

    .line 194
    :cond_10
    :goto_9
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 195
    .line 196
    invoke-virtual {v4, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    check-cast v10, Lbc/g;

    .line 201
    .line 202
    iget-object v10, v10, Lbc/g;->l:Lg8/a;

    .line 203
    .line 204
    invoke-virtual {v10, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 209
    .line 210
    invoke-virtual {v4, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    check-cast v12, Lbc/a;

    .line 215
    .line 216
    iget-wide v12, v12, Lbc/a;->B:J

    .line 217
    .line 218
    and-int/2addr v5, v11

    .line 219
    if-eqz v7, :cond_11

    .line 220
    .line 221
    const v7, 0x7fffffff

    .line 222
    .line 223
    .line 224
    goto :goto_a

    .line 225
    :cond_11
    move v7, v8

    .line 226
    :goto_a
    move v15, v7

    .line 227
    move-object/from16 v19, v10

    .line 228
    .line 229
    :goto_b
    invoke-virtual {v4}, Lz0/q;->Z()V

    .line 230
    .line 231
    .line 232
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 233
    .line 234
    const/4 v8, 0x0

    .line 235
    invoke-static {v7, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    iget-wide v10, v4, Lz0/q;->T:J

    .line 240
    .line 241
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 242
    .line 243
    .line 244
    move-result v8

    .line 245
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 246
    .line 247
    .line 248
    move-result-object v10

    .line 249
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 254
    .line 255
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 259
    .line 260
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 261
    .line 262
    .line 263
    iget-boolean v1, v4, Lz0/q;->S:Z

    .line 264
    .line 265
    if-eqz v1, :cond_12

    .line 266
    .line 267
    invoke-virtual {v4, v14}, Lz0/q;->H(Loi/a;)V

    .line 268
    .line 269
    .line 270
    goto :goto_c

    .line 271
    :cond_12
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 272
    .line 273
    .line 274
    :goto_c
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 275
    .line 276
    invoke-static {v7, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 277
    .line 278
    .line 279
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 280
    .line 281
    invoke-static {v10, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 289
    .line 290
    invoke-static {v4, v1, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 291
    .line 292
    .line 293
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 294
    .line 295
    invoke-static {v4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 296
    .line 297
    .line 298
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 299
    .line 300
    invoke-static {v11, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 301
    .line 302
    .line 303
    new-instance v10, LK1/h;

    .line 304
    .line 305
    invoke-direct {v10, v0}, LK1/h;-><init>(I)V

    .line 306
    .line 307
    .line 308
    shr-int/lit8 v1, v5, 0x3

    .line 309
    .line 310
    and-int/lit8 v21, v1, 0xe

    .line 311
    .line 312
    shr-int/lit8 v7, v5, 0x6

    .line 313
    .line 314
    and-int/lit8 v7, v7, 0xe

    .line 315
    .line 316
    shr-int/lit8 v5, v5, 0xc

    .line 317
    .line 318
    and-int/lit16 v5, v5, 0x380

    .line 319
    .line 320
    or-int/2addr v5, v7

    .line 321
    const v7, 0xe000

    .line 322
    .line 323
    .line 324
    and-int/2addr v7, v1

    .line 325
    or-int/2addr v5, v7

    .line 326
    const/high16 v7, 0x380000

    .line 327
    .line 328
    and-int/2addr v1, v7

    .line 329
    or-int v22, v5, v1

    .line 330
    .line 331
    const/16 v16, 0x0

    .line 332
    .line 333
    const/16 v18, 0x0

    .line 334
    .line 335
    const/4 v3, 0x0

    .line 336
    move-object/from16 v20, v4

    .line 337
    .line 338
    move-wide v4, v12

    .line 339
    move v13, v6

    .line 340
    const-wide/16 v6, 0x0

    .line 341
    .line 342
    const-wide/16 v8, 0x0

    .line 343
    .line 344
    const-wide/16 v11, 0x0

    .line 345
    .line 346
    const/4 v14, 0x0

    .line 347
    const v23, 0x2abfa

    .line 348
    .line 349
    .line 350
    move-object/from16 v17, p8

    .line 351
    .line 352
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 353
    .line 354
    .line 355
    move-object/from16 v1, v20

    .line 356
    .line 357
    const/4 v2, 0x1

    .line 358
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 359
    .line 360
    .line 361
    move-wide v5, v4

    .line 362
    move v8, v13

    .line 363
    move v7, v15

    .line 364
    move-object/from16 v4, v19

    .line 365
    .line 366
    :goto_d
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 367
    .line 368
    .line 369
    move-result-object v12

    .line 370
    if-eqz v12, :cond_13

    .line 371
    .line 372
    new-instance v0, LUb/e;

    .line 373
    .line 374
    move-object/from16 v1, p0

    .line 375
    .line 376
    move-object/from16 v2, p1

    .line 377
    .line 378
    move/from16 v3, p2

    .line 379
    .line 380
    move-object/from16 v9, p8

    .line 381
    .line 382
    move/from16 v10, p10

    .line 383
    .line 384
    move/from16 v11, p11

    .line 385
    .line 386
    invoke-direct/range {v0 .. v11}, LUb/e;-><init>(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;II)V

    .line 387
    .line 388
    .line 389
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 390
    .line 391
    :cond_13
    return-void
.end method

.method public static final f(Ljava/util/List;IILjava/util/Map;Lz0/n;I)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/c;",
            ">;II",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const v0, 0x218c4f90

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p4

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    invoke-virtual {v12, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    :goto_0
    or-int v0, p5, v0

    .line 24
    .line 25
    invoke-virtual {v12, v2}, Lz0/q;->e(I)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v1, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v1

    .line 37
    move/from16 v10, p2

    .line 38
    .line 39
    invoke-virtual {v12, v10}, Lz0/q;->e(I)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 v1, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v1, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v1

    .line 51
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    const/16 v1, 0x800

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    const/16 v1, 0x400

    .line 61
    .line 62
    :goto_3
    or-int/2addr v0, v1

    .line 63
    and-int/lit16 v1, v0, 0x493

    .line 64
    .line 65
    const/16 v3, 0x492

    .line 66
    .line 67
    if-ne v1, v3, :cond_5

    .line 68
    .line 69
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-nez v1, :cond_4

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_5
    :goto_4
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 81
    .line 82
    const/high16 v3, 0x3f800000    # 1.0f

    .line 83
    .line 84
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    sget-object v7, LS/e;->c:LS/e$l;

    .line 89
    .line 90
    new-instance v1, LUb/p$b;

    .line 91
    .line 92
    invoke-direct {v1, p0, v2, v4}, LUb/p$b;-><init>(Ljava/util/List;ILjava/util/Map;)V

    .line 93
    .line 94
    .line 95
    const v3, 0x2a150875

    .line 96
    .line 97
    .line 98
    const/4 v6, 0x1

    .line 99
    invoke-static {v3, v6, v1, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    shl-int/lit8 v0, v0, 0x9

    .line 104
    .line 105
    const/high16 v1, 0x70000

    .line 106
    .line 107
    and-int/2addr v0, v1

    .line 108
    const v1, 0x180186

    .line 109
    .line 110
    .line 111
    or-int v13, v0, v1

    .line 112
    .line 113
    const/4 v8, 0x0

    .line 114
    const/4 v9, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    const/16 v14, 0x1a

    .line 117
    .line 118
    invoke-static/range {v5 .. v14}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 119
    .line 120
    .line 121
    :goto_5
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_6

    .line 126
    .line 127
    new-instance v0, LUb/g;

    .line 128
    .line 129
    move-object v1, p0

    .line 130
    move/from16 v3, p2

    .line 131
    .line 132
    move/from16 v5, p5

    .line 133
    .line 134
    invoke-direct/range {v0 .. v5}, LUb/g;-><init>(Ljava/util/List;IILjava/util/Map;I)V

    .line 135
    .line 136
    .line 137
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 138
    .line 139
    :cond_6
    return-void
.end method
