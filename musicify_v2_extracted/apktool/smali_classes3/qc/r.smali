.class public final Lqc/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    const v0, 0x2a3694d4

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p6

    .line 13
    .line 14
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int v0, p7, v0

    .line 28
    .line 29
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    const/16 v3, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v3, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v3

    .line 41
    invoke-virtual {v11, v4}, Lz0/q;->c(Z)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    const/16 v3, 0x800

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v3, 0x400

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v3

    .line 53
    move-object/from16 v12, p4

    .line 54
    .line 55
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_3

    .line 60
    .line 61
    const/16 v3, 0x4000

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v3, 0x2000

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v3

    .line 67
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    const/high16 v3, 0x20000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/high16 v3, 0x10000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v3

    .line 79
    const v3, 0x12493

    .line 80
    .line 81
    .line 82
    and-int/2addr v0, v3

    .line 83
    const v3, 0x12492

    .line 84
    .line 85
    .line 86
    if-ne v0, v3, :cond_6

    .line 87
    .line 88
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_5

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    move/from16 v3, p2

    .line 99
    .line 100
    goto :goto_8

    .line 101
    :cond_6
    :goto_5
    if-eqz v4, :cond_7

    .line 102
    .line 103
    sget v0, Lqc/s;->d:F

    .line 104
    .line 105
    sget v3, Loc/b;->r:F

    .line 106
    .line 107
    add-float/2addr v0, v3

    .line 108
    :goto_6
    move v15, v0

    .line 109
    goto :goto_7

    .line 110
    :cond_7
    sget v0, Lqc/s;->d:F

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :goto_7
    sget v13, Lqc/s;->d:F

    .line 114
    .line 115
    const/4 v14, 0x0

    .line 116
    const/16 v16, 0x0

    .line 117
    .line 118
    const/16 v17, 0xa

    .line 119
    .line 120
    invoke-static/range {v12 .. v17}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0, v6}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    new-instance v0, Lqc/i;

    .line 129
    .line 130
    move/from16 v3, p2

    .line 131
    .line 132
    invoke-direct {v0, v1, v2, v3}, Lqc/i;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 133
    .line 134
    .line 135
    const v5, 0x4e82f438    # 1.0985216E9f

    .line 136
    .line 137
    .line 138
    const/4 v8, 0x1

    .line 139
    invoke-static {v5, v8, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 140
    .line 141
    .line 142
    move-result-object v10

    .line 143
    const/4 v8, 0x0

    .line 144
    const/4 v9, 0x1

    .line 145
    const/16 v12, 0xc00

    .line 146
    .line 147
    const/4 v13, 0x2

    .line 148
    invoke-static/range {v7 .. v13}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 149
    .line 150
    .line 151
    :goto_8
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    if-eqz v8, :cond_8

    .line 156
    .line 157
    new-instance v0, Lqc/f;

    .line 158
    .line 159
    move-object/from16 v5, p4

    .line 160
    .line 161
    move/from16 v7, p7

    .line 162
    .line 163
    invoke-direct/range {v0 .. v7}, Lqc/f;-><init>(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;I)V

    .line 164
    .line 165
    .line 166
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 167
    .line 168
    :cond_8
    return-void
.end method

.method public static final b(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmc/O$c;ZZZLz0/n;I)V
    .locals 16
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    const v0, 0x5ace6caf

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p9

    .line 7
    .line 8
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v12

    .line 12
    invoke-virtual {v12, v1}, Lz0/q;->d(F)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int v0, p10, v0

    .line 22
    .line 23
    move-object/from16 v2, p1

    .line 24
    .line 25
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const/16 v3, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v3, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v3

    .line 37
    move-object/from16 v3, p2

    .line 38
    .line 39
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    const/16 v4, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v4

    .line 51
    move-object/from16 v4, p3

    .line 52
    .line 53
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_3

    .line 58
    .line 59
    const/16 v5, 0x800

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v5, 0x400

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v5

    .line 65
    move/from16 v5, p4

    .line 66
    .line 67
    invoke-virtual {v12, v5}, Lz0/q;->c(Z)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_4

    .line 72
    .line 73
    const/16 v6, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v6, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v6

    .line 79
    move-object/from16 v6, p5

    .line 80
    .line 81
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_5

    .line 86
    .line 87
    const/high16 v7, 0x20000

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_5
    const/high16 v7, 0x10000

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v7

    .line 93
    move/from16 v7, p6

    .line 94
    .line 95
    invoke-virtual {v12, v7}, Lz0/q;->c(Z)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_6

    .line 100
    .line 101
    const/high16 v8, 0x100000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    const/high16 v8, 0x80000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v0, v8

    .line 107
    move/from16 v8, p7

    .line 108
    .line 109
    invoke-virtual {v12, v8}, Lz0/q;->c(Z)Z

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    if-eqz v9, :cond_7

    .line 114
    .line 115
    const/high16 v9, 0x800000

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    const/high16 v9, 0x400000

    .line 119
    .line 120
    :goto_7
    or-int/2addr v0, v9

    .line 121
    move/from16 v9, p8

    .line 122
    .line 123
    invoke-virtual {v12, v9}, Lz0/q;->c(Z)Z

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    if-eqz v10, :cond_8

    .line 128
    .line 129
    const/high16 v10, 0x4000000

    .line 130
    .line 131
    goto :goto_8

    .line 132
    :cond_8
    const/high16 v10, 0x2000000

    .line 133
    .line 134
    :goto_8
    or-int/2addr v0, v10

    .line 135
    const v10, 0x2492493

    .line 136
    .line 137
    .line 138
    and-int/2addr v0, v10

    .line 139
    const v10, 0x2492492

    .line 140
    .line 141
    .line 142
    if-ne v0, v10, :cond_a

    .line 143
    .line 144
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_9

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_9
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 152
    .line 153
    .line 154
    move-object v8, v12

    .line 155
    goto/16 :goto_e

    .line 156
    .line 157
    :cond_a
    :goto_9
    sget-object v0, LX2/j;->a:Lz0/E1;

    .line 158
    .line 159
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    check-cast v10, LO1/h;

    .line 164
    .line 165
    iget-wide v10, v10, LO1/h;->a:J

    .line 166
    .line 167
    invoke-static {v10, v11}, LO1/h;->c(J)F

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    sget v11, Lqc/s;->n:F

    .line 172
    .line 173
    invoke-static {v10, v11}, LO1/f;->a(FF)I

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    const/4 v11, 0x0

    .line 178
    const/4 v13, 0x1

    .line 179
    if-ltz v10, :cond_b

    .line 180
    .line 181
    move v6, v13

    .line 182
    goto :goto_a

    .line 183
    :cond_b
    move v6, v11

    .line 184
    :goto_a
    const v10, 0x58ac637a

    .line 185
    .line 186
    .line 187
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 188
    .line 189
    .line 190
    if-nez v6, :cond_c

    .line 191
    .line 192
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, LO1/h;

    .line 197
    .line 198
    iget-wide v14, v0, LO1/h;->a:J

    .line 199
    .line 200
    invoke-static {v14, v15}, LO1/h;->c(J)F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    sget v10, Loc/b;->i:F

    .line 205
    .line 206
    invoke-static {v0, v10}, LO1/f;->a(FF)I

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-ltz v0, :cond_c

    .line 211
    .line 212
    move v7, v13

    .line 213
    goto :goto_b

    .line 214
    :cond_c
    move v7, v11

    .line 215
    :goto_b
    invoke-virtual {v12, v11}, Lz0/q;->Y(Z)V

    .line 216
    .line 217
    .line 218
    sget v0, Loc/b;->d:F

    .line 219
    .line 220
    invoke-static {v1, v0}, LO1/f;->a(FF)I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-gez v0, :cond_d

    .line 225
    .line 226
    sget v0, Lqc/s;->j:F

    .line 227
    .line 228
    :goto_c
    move v14, v0

    .line 229
    goto :goto_d

    .line 230
    :cond_d
    sget v0, Loc/b;->r:F

    .line 231
    .line 232
    goto :goto_c

    .line 233
    :goto_d
    new-instance v0, Lqc/m;

    .line 234
    .line 235
    move-object v10, v4

    .line 236
    move-object v4, v3

    .line 237
    move-object v3, v10

    .line 238
    move v10, v8

    .line 239
    move v11, v9

    .line 240
    move/from16 v9, p6

    .line 241
    .line 242
    move v8, v5

    .line 243
    move-object/from16 v5, p5

    .line 244
    .line 245
    invoke-direct/range {v0 .. v11}, Lqc/m;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V

    .line 246
    .line 247
    .line 248
    const v1, -0x8cedf6

    .line 249
    .line 250
    .line 251
    invoke-static {v1, v13, v0, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    const/4 v3, 0x0

    .line 256
    const/4 v6, 0x0

    .line 257
    const/4 v1, 0x1

    .line 258
    const/4 v2, 0x0

    .line 259
    const v9, 0x180186

    .line 260
    .line 261
    .line 262
    const/16 v10, 0x22

    .line 263
    .line 264
    move v4, v7

    .line 265
    move-object v8, v12

    .line 266
    move v5, v14

    .line 267
    move-object v7, v0

    .line 268
    invoke-static/range {v1 .. v10}, Lpc/l;->a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 269
    .line 270
    .line 271
    :goto_e
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    if-eqz v11, :cond_e

    .line 276
    .line 277
    new-instance v0, Lqc/e;

    .line 278
    .line 279
    move/from16 v1, p0

    .line 280
    .line 281
    move-object/from16 v2, p1

    .line 282
    .line 283
    move-object/from16 v3, p2

    .line 284
    .line 285
    move-object/from16 v4, p3

    .line 286
    .line 287
    move/from16 v5, p4

    .line 288
    .line 289
    move-object/from16 v6, p5

    .line 290
    .line 291
    move/from16 v7, p6

    .line 292
    .line 293
    move/from16 v8, p7

    .line 294
    .line 295
    move/from16 v9, p8

    .line 296
    .line 297
    move/from16 v10, p10

    .line 298
    .line 299
    invoke-direct/range {v0 .. v10}, Lqc/e;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmc/O$c;ZZZI)V

    .line 300
    .line 301
    .line 302
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 303
    .line 304
    :cond_e
    return-void
.end method

.method public static final c(ZLmc/O$c;ZZZLX2/s;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    const v0, -0x45d4280c

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v11

    .line 12
    move/from16 v1, p0

    .line 13
    .line 14
    invoke-virtual {v11, v1}, Lz0/q;->c(Z)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v2

    .line 24
    :goto_0
    or-int v0, p7, v0

    .line 25
    .line 26
    move-object/from16 v3, p1

    .line 27
    .line 28
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v4

    .line 40
    move/from16 v5, p2

    .line 41
    .line 42
    invoke-virtual {v11, v5}, Lz0/q;->c(Z)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v4, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v4

    .line 54
    move/from16 v4, p3

    .line 55
    .line 56
    invoke-virtual {v11, v4}, Lz0/q;->c(Z)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_3

    .line 61
    .line 62
    const/16 v7, 0x800

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v7, 0x400

    .line 66
    .line 67
    :goto_3
    or-int/2addr v0, v7

    .line 68
    move/from16 v7, p4

    .line 69
    .line 70
    invoke-virtual {v11, v7}, Lz0/q;->c(Z)Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    if-eqz v8, :cond_4

    .line 75
    .line 76
    const/16 v8, 0x4000

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const/16 v8, 0x2000

    .line 80
    .line 81
    :goto_4
    or-int/2addr v0, v8

    .line 82
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-eqz v8, :cond_5

    .line 87
    .line 88
    const/high16 v8, 0x20000

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    const/high16 v8, 0x10000

    .line 92
    .line 93
    :goto_5
    or-int/2addr v0, v8

    .line 94
    const v8, 0x12493

    .line 95
    .line 96
    .line 97
    and-int/2addr v0, v8

    .line 98
    const v8, 0x12492

    .line 99
    .line 100
    .line 101
    if-ne v0, v8, :cond_7

    .line 102
    .line 103
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_6

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    goto :goto_b

    .line 114
    :cond_7
    :goto_6
    sget-object v0, LX2/j;->a:Lz0/E1;

    .line 115
    .line 116
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, LO1/h;

    .line 121
    .line 122
    iget-wide v8, v0, LO1/h;->a:J

    .line 123
    .line 124
    invoke-static {v8, v9}, LO1/h;->c(J)F

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    sget v8, Lqc/s;->n:F

    .line 129
    .line 130
    invoke-static {v0, v8}, LO1/f;->a(FF)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/4 v8, 0x1

    .line 135
    if-ltz v0, :cond_8

    .line 136
    .line 137
    move v0, v8

    .line 138
    goto :goto_7

    .line 139
    :cond_8
    const/4 v0, 0x0

    .line 140
    :goto_7
    invoke-static {v8, v11}, Lpc/l;->b(ZLz0/n;)LX2/f;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    if-eqz v0, :cond_9

    .line 145
    .line 146
    new-instance v10, LX2/a;

    .line 147
    .line 148
    const v12, 0x7f08087b

    .line 149
    .line 150
    .line 151
    invoke-direct {v10, v12}, LX2/a;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-static {v6, v10, v9, v2}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    :goto_8
    move-object v12, v2

    .line 159
    goto :goto_9

    .line 160
    :cond_9
    new-instance v10, LX2/a;

    .line 161
    .line 162
    const v12, 0x7f08087a

    .line 163
    .line 164
    .line 165
    invoke-direct {v10, v12}, LX2/a;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-static {v6, v10, v9, v2}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    goto :goto_8

    .line 173
    :goto_9
    if-eqz v0, :cond_a

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_a
    sget v14, Lqc/s;->k:F

    .line 177
    .line 178
    const/4 v15, 0x0

    .line 179
    const/16 v16, 0x0

    .line 180
    .line 181
    const/4 v13, 0x0

    .line 182
    const/16 v17, 0xd

    .line 183
    .line 184
    invoke-static/range {v12 .. v17}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    :goto_a
    new-instance v0, Lqc/q;

    .line 189
    .line 190
    move v2, v4

    .line 191
    move v4, v1

    .line 192
    move-object v1, v3

    .line 193
    move v3, v7

    .line 194
    invoke-direct/range {v0 .. v5}, Lqc/q;-><init>(Lmc/O$c;ZZZZ)V

    .line 195
    .line 196
    .line 197
    const v1, -0x131c03f0

    .line 198
    .line 199
    .line 200
    invoke-static {v1, v8, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    const/4 v8, 0x0

    .line 205
    const/4 v9, 0x1

    .line 206
    move-object v7, v12

    .line 207
    const/16 v12, 0xc00

    .line 208
    .line 209
    const/4 v13, 0x2

    .line 210
    invoke-static/range {v7 .. v13}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 211
    .line 212
    .line 213
    :goto_b
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    if-eqz v8, :cond_b

    .line 218
    .line 219
    new-instance v0, Lqc/g;

    .line 220
    .line 221
    move/from16 v1, p0

    .line 222
    .line 223
    move-object/from16 v2, p1

    .line 224
    .line 225
    move/from16 v3, p2

    .line 226
    .line 227
    move/from16 v4, p3

    .line 228
    .line 229
    move/from16 v5, p4

    .line 230
    .line 231
    move/from16 v7, p7

    .line 232
    .line 233
    invoke-direct/range {v0 .. v7}, Lqc/g;-><init>(ZLmc/O$c;ZZZLX2/s;I)V

    .line 234
    .line 235
    .line 236
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 237
    .line 238
    :cond_b
    return-void
.end method
