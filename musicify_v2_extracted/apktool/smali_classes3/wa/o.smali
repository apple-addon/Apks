.class public final Lwa/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ILjava/util/List;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, -0x4793bfe

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    invoke-virtual {v9, p1}, Lz0/q;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x20

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x10

    .line 18
    .line 19
    :goto_0
    or-int/2addr v0, p4

    .line 20
    invoke-virtual {v9, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const/16 v1, 0x100

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/16 v1, 0x80

    .line 30
    .line 31
    :goto_1
    or-int/2addr v0, v1

    .line 32
    and-int/lit16 v0, v0, 0x93

    .line 33
    .line 34
    const/16 v1, 0x92

    .line 35
    .line 36
    if-ne v0, v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 46
    .line 47
    .line 48
    goto :goto_6

    .line 49
    :cond_3
    :goto_2
    const/4 v0, -0x1

    .line 50
    if-ne p1, v0, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    add-int/lit16 v0, p1, -0x7df

    .line 54
    .line 55
    rem-int/lit8 v0, v0, 0xa

    .line 56
    .line 57
    :goto_3
    invoke-static {v9}, LB3/h;->m(Lz0/n;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    sget-object v1, Lwa/P0;->b:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Ljava/util/List;

    .line 74
    .line 75
    :goto_4
    move-object v5, v0

    .line 76
    goto :goto_5

    .line 77
    :cond_5
    sget-object v1, Lwa/P0;->a:Ljava/lang/Object;

    .line 78
    .line 79
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Ljava/util/List;

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :goto_5
    move-object v0, v5

    .line 91
    check-cast v0, Ljava/util/Collection;

    .line 92
    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_6

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_6
    const/4 v0, 0x0

    .line 103
    invoke-static {v0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v6, v0

    .line 108
    check-cast v6, Landroid/graphics/Bitmap;

    .line 109
    .line 110
    const/4 v0, 0x1

    .line 111
    invoke-static {v0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    move-object v7, v0

    .line 116
    check-cast v7, Landroid/graphics/Bitmap;

    .line 117
    .line 118
    const/4 v0, 0x2

    .line 119
    invoke-static {v0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    move-object v8, v0

    .line 124
    check-cast v8, Landroid/graphics/Bitmap;

    .line 125
    .line 126
    const/4 v10, 0x6

    .line 127
    move-object v4, p0

    .line 128
    invoke-static/range {v4 .. v10}, Lwa/o;->b(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lz0/n;I)V

    .line 129
    .line 130
    .line 131
    :cond_7
    :goto_6
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    if-eqz v6, :cond_8

    .line 136
    .line 137
    new-instance v0, LV/q;

    .line 138
    .line 139
    const/4 v5, 0x2

    .line 140
    move-object v1, p0

    .line 141
    move v2, p1

    .line 142
    move-object v3, p2

    .line 143
    move v4, p4

    .line 144
    invoke-direct/range {v0 .. v5}, LV/q;-><init>(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 145
    .line 146
    .line 147
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 148
    .line 149
    :cond_8
    return-void
.end method

.method public static final b(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lz0/n;I)V
    .locals 20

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
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    const v0, 0x5ee6f399

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p5

    .line 17
    .line 18
    invoke-interface {v7, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v11

    .line 22
    and-int/lit8 v0, v6, 0x6

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int/2addr v0, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v0, v6

    .line 38
    :goto_1
    and-int/lit8 v7, v6, 0x30

    .line 39
    .line 40
    if-nez v7, :cond_3

    .line 41
    .line 42
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    const/16 v7, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v7, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v7

    .line 54
    :cond_3
    and-int/lit16 v7, v6, 0x180

    .line 55
    .line 56
    if-nez v7, :cond_5

    .line 57
    .line 58
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_4

    .line 63
    .line 64
    const/16 v7, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v7, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v7

    .line 70
    :cond_5
    and-int/lit16 v7, v6, 0xc00

    .line 71
    .line 72
    if-nez v7, :cond_7

    .line 73
    .line 74
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_6

    .line 79
    .line 80
    const/16 v7, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v7, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v7

    .line 86
    :cond_7
    and-int/lit16 v7, v6, 0x6000

    .line 87
    .line 88
    if-nez v7, :cond_9

    .line 89
    .line 90
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_8

    .line 95
    .line 96
    const/16 v7, 0x4000

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v7, 0x2000

    .line 100
    .line 101
    :goto_5
    or-int/2addr v0, v7

    .line 102
    :cond_9
    and-int/lit16 v0, v0, 0x2493

    .line 103
    .line 104
    const/16 v7, 0x2492

    .line 105
    .line 106
    if-ne v0, v7, :cond_b

    .line 107
    .line 108
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_a

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_a
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_b

    .line 119
    .line 120
    :cond_b
    :goto_6
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 121
    .line 122
    const/4 v14, 0x0

    .line 123
    invoke-static {v0, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-wide v7, v11, Lz0/q;->T:J

    .line 128
    .line 129
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 142
    .line 143
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 147
    .line 148
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 149
    .line 150
    .line 151
    iget-boolean v12, v11, Lz0/q;->S:Z

    .line 152
    .line 153
    if-eqz v12, :cond_c

    .line 154
    .line 155
    invoke-virtual {v11, v10}, Lz0/q;->H(Loi/a;)V

    .line 156
    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 160
    .line 161
    .line 162
    :goto_7
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 163
    .line 164
    invoke-static {v0, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 168
    .line 169
    invoke-static {v8, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 177
    .line 178
    invoke-static {v11, v0, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 179
    .line 180
    .line 181
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 182
    .line 183
    invoke-static {v11, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 184
    .line 185
    .line 186
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 187
    .line 188
    invoke-static {v9, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 189
    .line 190
    .line 191
    sget-object v0, LS/q;->a:LS/q;

    .line 192
    .line 193
    invoke-static {v14, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    check-cast v7, LV0/y;

    .line 198
    .line 199
    const v8, -0x11c7fe1d

    .line 200
    .line 201
    .line 202
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    sget-object v15, LO0/c$a;->c:LO0/e;

    .line 206
    .line 207
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 208
    .line 209
    if-eqz v3, :cond_d

    .line 210
    .line 211
    if-eqz v7, :cond_d

    .line 212
    .line 213
    invoke-virtual {v0, v8, v15}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    sget v10, Lwa/p;->a:F

    .line 218
    .line 219
    const/4 v12, 0x0

    .line 220
    invoke-static {v9, v10, v10, v12}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    new-instance v10, LV0/g;

    .line 225
    .line 226
    invoke-direct {v10, v3}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 227
    .line 228
    .line 229
    iget-wide v12, v7, LV0/y;->a:J

    .line 230
    .line 231
    move-object v7, v10

    .line 232
    move-wide/from16 v18, v12

    .line 233
    .line 234
    move-object v13, v8

    .line 235
    move-object v8, v9

    .line 236
    move-wide/from16 v9, v18

    .line 237
    .line 238
    const/16 v12, 0x30

    .line 239
    .line 240
    invoke-static/range {v7 .. v12}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 241
    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_d
    move-object v13, v8

    .line 245
    :goto_8
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    const/4 v7, 0x1

    .line 249
    invoke-static {v7, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    check-cast v8, LV0/y;

    .line 254
    .line 255
    const v9, -0x11c7bc3b

    .line 256
    .line 257
    .line 258
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 259
    .line 260
    .line 261
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 262
    .line 263
    const/4 v10, 0x0

    .line 264
    if-eqz v4, :cond_e

    .line 265
    .line 266
    if-eqz v8, :cond_e

    .line 267
    .line 268
    invoke-virtual {v0, v13, v15}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v12

    .line 272
    sget v14, Lwa/p;->c:F

    .line 273
    .line 274
    invoke-static {v12, v10, v14, v7}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 275
    .line 276
    .line 277
    move-result-object v12

    .line 278
    sget v14, Lwa/p;->b:F

    .line 279
    .line 280
    invoke-static {v12, v14, v14, v9}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v12

    .line 284
    move v14, v7

    .line 285
    new-instance v7, LV0/g;

    .line 286
    .line 287
    invoke-direct {v7, v4}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 288
    .line 289
    .line 290
    move-object/from16 v16, v12

    .line 291
    .line 292
    const/16 v12, 0x30

    .line 293
    .line 294
    move-object/from16 v17, v11

    .line 295
    .line 296
    iget-wide v10, v8, LV0/y;->a:J

    .line 297
    .line 298
    move-object v14, v9

    .line 299
    move-wide v9, v10

    .line 300
    move-object/from16 v8, v16

    .line 301
    .line 302
    move-object/from16 v11, v17

    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    invoke-static/range {v7 .. v12}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 306
    .line 307
    .line 308
    :goto_9
    const/4 v7, 0x0

    .line 309
    goto :goto_a

    .line 310
    :cond_e
    move-object v14, v9

    .line 311
    move v1, v10

    .line 312
    goto :goto_9

    .line 313
    :goto_a
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    const/4 v7, 0x2

    .line 317
    invoke-static {v7, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    check-cast v8, LV0/y;

    .line 322
    .line 323
    const v9, -0x11c77dd6

    .line 324
    .line 325
    .line 326
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 327
    .line 328
    .line 329
    if-eqz v5, :cond_f

    .line 330
    .line 331
    if-eqz v8, :cond_f

    .line 332
    .line 333
    const/high16 v9, 0x3f800000    # 1.0f

    .line 334
    .line 335
    invoke-static {v13, v9}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 336
    .line 337
    .line 338
    move-result-object v9

    .line 339
    invoke-virtual {v0, v9, v15}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    sget v9, Lwa/p;->e:F

    .line 344
    .line 345
    invoke-static {v0, v9, v1, v7}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    sget v1, Lwa/p;->d:F

    .line 350
    .line 351
    invoke-static {v0, v1, v1, v14}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    new-instance v7, LV0/g;

    .line 356
    .line 357
    invoke-direct {v7, v5}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 358
    .line 359
    .line 360
    const/16 v12, 0x30

    .line 361
    .line 362
    iget-wide v9, v8, LV0/y;->a:J

    .line 363
    .line 364
    move-object v8, v0

    .line 365
    invoke-static/range {v7 .. v12}, Lw0/R1;->a(LV0/g;LO0/i;JLz0/n;I)V

    .line 366
    .line 367
    .line 368
    :cond_f
    const/4 v7, 0x0

    .line 369
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 370
    .line 371
    .line 372
    const/4 v14, 0x1

    .line 373
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 374
    .line 375
    .line 376
    :goto_b
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    if-eqz v7, :cond_10

    .line 381
    .line 382
    new-instance v0, Lwa/n;

    .line 383
    .line 384
    move-object/from16 v1, p0

    .line 385
    .line 386
    invoke-direct/range {v0 .. v6}, Lwa/n;-><init>(LO0/i;Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V

    .line 387
    .line 388
    .line 389
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 390
    .line 391
    :cond_10
    return-void
.end method
