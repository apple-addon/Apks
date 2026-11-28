.class public final Lp0/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lp0/r;LO0/c;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x40fab302

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-nez p3, :cond_2

    .line 12
    .line 13
    and-int/lit8 p3, p4, 0x8

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    :goto_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    move p3, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p3, 0x2

    .line 31
    :goto_1
    or-int/2addr p3, p4

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move p3, p4

    .line 34
    :goto_2
    and-int/lit8 v1, p4, 0x30

    .line 35
    .line 36
    const/16 v2, 0x20

    .line 37
    .line 38
    if-nez v1, :cond_4

    .line 39
    .line 40
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    move v1, v2

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    const/16 v1, 0x10

    .line 49
    .line 50
    :goto_3
    or-int/2addr p3, v1

    .line 51
    :cond_4
    and-int/lit16 v1, p4, 0x180

    .line 52
    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    const/16 v1, 0x100

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_5
    const/16 v1, 0x80

    .line 65
    .line 66
    :goto_4
    or-int/2addr p3, v1

    .line 67
    :cond_6
    and-int/lit16 v1, p3, 0x93

    .line 68
    .line 69
    const/16 v3, 0x92

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    const/4 v6, 0x0

    .line 73
    if-eq v1, v3, :cond_7

    .line 74
    .line 75
    move v1, v4

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    move v1, v6

    .line 78
    :goto_5
    and-int/lit8 v3, p3, 0x1

    .line 79
    .line 80
    invoke-virtual {v5, v3, v1}, Lz0/q;->s(IZ)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_d

    .line 85
    .line 86
    and-int/lit8 v1, p3, 0x70

    .line 87
    .line 88
    if-ne v1, v2, :cond_8

    .line 89
    .line 90
    move v1, v4

    .line 91
    goto :goto_6

    .line 92
    :cond_8
    move v1, v6

    .line 93
    :goto_6
    and-int/lit8 v2, p3, 0xe

    .line 94
    .line 95
    if-eq v2, v0, :cond_a

    .line 96
    .line 97
    and-int/lit8 v0, p3, 0x8

    .line 98
    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_9

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move v4, v6

    .line 109
    :cond_a
    :goto_7
    or-int v0, v1, v4

    .line 110
    .line 111
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-nez v0, :cond_b

    .line 116
    .line 117
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-ne v1, v0, :cond_c

    .line 120
    .line 121
    :cond_b
    new-instance v1, Lp0/p;

    .line 122
    .line 123
    invoke-direct {v1, p1, p0}, Lp0/p;-><init>(LO0/c;Lp0/r;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_c
    check-cast v1, Lp0/p;

    .line 130
    .line 131
    new-instance v3, LS1/T;

    .line 132
    .line 133
    sget-object v0, LS1/U;->Inherit:LS1/U;

    .line 134
    .line 135
    invoke-direct {v3, v6, v0, v6}, LS1/T;-><init>(ZLS1/U;Z)V

    .line 136
    .line 137
    .line 138
    shl-int/lit8 p3, p3, 0x3

    .line 139
    .line 140
    and-int/lit16 p3, p3, 0x1c00

    .line 141
    .line 142
    or-int/lit16 v6, p3, 0x180

    .line 143
    .line 144
    const/4 v7, 0x2

    .line 145
    const/4 v2, 0x0

    .line 146
    move-object v4, p2

    .line 147
    invoke-static/range {v1 .. v7}, LS1/k;->a(LS1/S;Loi/a;LS1/T;LH0/h;Lz0/n;II)V

    .line 148
    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_d
    move-object v4, p2

    .line 152
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-eqz p2, :cond_e

    .line 160
    .line 161
    new-instance p3, Lp0/h;

    .line 162
    .line 163
    invoke-direct {p3, p0, p1, v4, p4}, Lp0/h;-><init>(Lp0/r;LO0/c;LH0/h;I)V

    .line 164
    .line 165
    .line 166
    iput-object p3, p2, Lz0/S0;->d:Loi/p;

    .line 167
    .line 168
    :cond_e
    return-void
.end method

.method public static final b(Lp0/r;ZLK1/g;ZJFLO0/i;Lz0/n;II)V
    .locals 19

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move/from16 v9, p3

    .line 8
    .line 9
    move-object/from16 v10, p7

    .line 10
    .line 11
    move/from16 v11, p9

    .line 12
    .line 13
    const/4 v12, 0x1

    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    const v1, -0x1bcadee8

    .line 17
    .line 18
    .line 19
    move-object/from16 v2, p8

    .line 20
    .line 21
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v13

    .line 25
    and-int/lit8 v1, v11, 0x6

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    and-int/lit8 v1, v11, 0x8

    .line 31
    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    :goto_0
    if-eqz v1, :cond_1

    .line 44
    .line 45
    move v1, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v1, 0x2

    .line 48
    :goto_1
    or-int/2addr v1, v11

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v1, v11

    .line 51
    :goto_2
    and-int/lit8 v3, v11, 0x30

    .line 52
    .line 53
    const/16 v4, 0x20

    .line 54
    .line 55
    if-nez v3, :cond_4

    .line 56
    .line 57
    invoke-virtual {v13, v7}, Lz0/q;->c(Z)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    move v3, v4

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move v3, v0

    .line 66
    :goto_3
    or-int/2addr v1, v3

    .line 67
    :cond_4
    and-int/lit16 v3, v11, 0x180

    .line 68
    .line 69
    if-nez v3, :cond_6

    .line 70
    .line 71
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-virtual {v13, v3}, Lz0/q;->e(I)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_5

    .line 80
    .line 81
    const/16 v3, 0x100

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    const/16 v3, 0x80

    .line 85
    .line 86
    :goto_4
    or-int/2addr v1, v3

    .line 87
    :cond_6
    and-int/lit16 v3, v11, 0xc00

    .line 88
    .line 89
    if-nez v3, :cond_8

    .line 90
    .line 91
    invoke-virtual {v13, v9}, Lz0/q;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_7

    .line 96
    .line 97
    const/16 v3, 0x800

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_7
    const/16 v3, 0x400

    .line 101
    .line 102
    :goto_5
    or-int/2addr v1, v3

    .line 103
    :cond_8
    and-int/lit16 v3, v11, 0x6000

    .line 104
    .line 105
    if-nez v3, :cond_a

    .line 106
    .line 107
    and-int/lit8 v3, p10, 0x10

    .line 108
    .line 109
    move-wide/from16 v14, p4

    .line 110
    .line 111
    if-nez v3, :cond_9

    .line 112
    .line 113
    invoke-virtual {v13, v14, v15}, Lz0/q;->f(J)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_9

    .line 118
    .line 119
    const/16 v3, 0x4000

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_9
    const/16 v3, 0x2000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v1, v3

    .line 125
    goto :goto_7

    .line 126
    :cond_a
    move-wide/from16 v14, p4

    .line 127
    .line 128
    :goto_7
    const/high16 v3, 0x180000

    .line 129
    .line 130
    and-int/2addr v3, v11

    .line 131
    if-nez v3, :cond_c

    .line 132
    .line 133
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_b

    .line 138
    .line 139
    const/high16 v3, 0x100000

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_b
    const/high16 v3, 0x80000

    .line 143
    .line 144
    :goto_8
    or-int/2addr v1, v3

    .line 145
    :cond_c
    const v3, 0x82493

    .line 146
    .line 147
    .line 148
    and-int/2addr v3, v1

    .line 149
    const v5, 0x82492

    .line 150
    .line 151
    .line 152
    move/from16 v16, v0

    .line 153
    .line 154
    const/4 v0, 0x0

    .line 155
    if-eq v3, v5, :cond_d

    .line 156
    .line 157
    move v3, v12

    .line 158
    goto :goto_9

    .line 159
    :cond_d
    move v3, v0

    .line 160
    :goto_9
    and-int/lit8 v5, v1, 0x1

    .line 161
    .line 162
    invoke-virtual {v13, v5, v3}, Lz0/q;->s(IZ)Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_1e

    .line 167
    .line 168
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 169
    .line 170
    .line 171
    and-int/lit8 v3, v11, 0x1

    .line 172
    .line 173
    const v5, -0xe001

    .line 174
    .line 175
    .line 176
    if-eqz v3, :cond_f

    .line 177
    .line 178
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_e

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_e
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 186
    .line 187
    .line 188
    and-int/lit8 v3, p10, 0x10

    .line 189
    .line 190
    if-eqz v3, :cond_10

    .line 191
    .line 192
    and-int/2addr v1, v5

    .line 193
    goto :goto_b

    .line 194
    :cond_f
    :goto_a
    and-int/lit8 v3, p10, 0x10

    .line 195
    .line 196
    if-eqz v3, :cond_10

    .line 197
    .line 198
    and-int/2addr v1, v5

    .line 199
    const-wide v14, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    :cond_10
    :goto_b
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 205
    .line 206
    .line 207
    if-eqz v7, :cond_12

    .line 208
    .line 209
    sget v3, Lp0/S;->a:F

    .line 210
    .line 211
    sget-object v3, LK1/g;->Ltr:LK1/g;

    .line 212
    .line 213
    if-ne v8, v3, :cond_11

    .line 214
    .line 215
    if-eqz v9, :cond_16

    .line 216
    .line 217
    :cond_11
    sget-object v3, LK1/g;->Rtl:LK1/g;

    .line 218
    .line 219
    if-ne v8, v3, :cond_17

    .line 220
    .line 221
    if-eqz v9, :cond_17

    .line 222
    .line 223
    goto :goto_d

    .line 224
    :cond_12
    sget v3, Lp0/S;->a:F

    .line 225
    .line 226
    sget-object v3, LK1/g;->Ltr:LK1/g;

    .line 227
    .line 228
    if-ne v8, v3, :cond_13

    .line 229
    .line 230
    if-eqz v9, :cond_14

    .line 231
    .line 232
    :cond_13
    sget-object v3, LK1/g;->Rtl:LK1/g;

    .line 233
    .line 234
    if-ne v8, v3, :cond_15

    .line 235
    .line 236
    if-eqz v9, :cond_15

    .line 237
    .line 238
    :cond_14
    move v3, v12

    .line 239
    goto :goto_c

    .line 240
    :cond_15
    move v3, v0

    .line 241
    :goto_c
    if-nez v3, :cond_17

    .line 242
    .line 243
    :cond_16
    :goto_d
    move v3, v12

    .line 244
    goto :goto_e

    .line 245
    :cond_17
    move v3, v0

    .line 246
    :goto_e
    if-eqz v3, :cond_18

    .line 247
    .line 248
    sget-object v5, LO0/a;->b:LO0/d;

    .line 249
    .line 250
    goto :goto_f

    .line 251
    :cond_18
    sget-object v5, LO0/a;->a:LO0/d;

    .line 252
    .line 253
    :goto_f
    and-int/lit8 v12, v1, 0xe

    .line 254
    .line 255
    if-eq v12, v2, :cond_1a

    .line 256
    .line 257
    and-int/lit8 v2, v1, 0x8

    .line 258
    .line 259
    if-eqz v2, :cond_19

    .line 260
    .line 261
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    if-eqz v2, :cond_19

    .line 266
    .line 267
    goto :goto_10

    .line 268
    :cond_19
    move v2, v0

    .line 269
    goto :goto_11

    .line 270
    :cond_1a
    :goto_10
    const/4 v2, 0x1

    .line 271
    :goto_11
    and-int/lit8 v1, v1, 0x70

    .line 272
    .line 273
    if-ne v1, v4, :cond_1b

    .line 274
    .line 275
    const/4 v1, 0x1

    .line 276
    goto :goto_12

    .line 277
    :cond_1b
    move v1, v0

    .line 278
    :goto_12
    or-int/2addr v1, v2

    .line 279
    invoke-virtual {v13, v3}, Lz0/q;->c(Z)Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    or-int/2addr v1, v2

    .line 284
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    if-nez v1, :cond_1c

    .line 289
    .line 290
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 291
    .line 292
    if-ne v2, v1, :cond_1d

    .line 293
    .line 294
    :cond_1c
    new-instance v2, Lp0/e;

    .line 295
    .line 296
    invoke-direct {v2, v6, v7, v3}, Lp0/e;-><init>(Lp0/r;ZZ)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v13, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_1d
    check-cast v2, Loi/l;

    .line 303
    .line 304
    invoke-static {v10, v0, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sget-object v1, Lp1/o0;->s:Lz0/E1;

    .line 309
    .line 310
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    check-cast v1, Lp1/p1;

    .line 315
    .line 316
    move-object v2, v5

    .line 317
    move-object v5, v0

    .line 318
    new-instance v0, Lp0/f;

    .line 319
    .line 320
    move v4, v3

    .line 321
    move-wide/from16 v17, v14

    .line 322
    .line 323
    move-object v14, v2

    .line 324
    move-wide/from16 v2, v17

    .line 325
    .line 326
    invoke-direct/range {v0 .. v6}, Lp0/f;-><init>(Lp1/p1;JZLO0/i;Lp0/r;)V

    .line 327
    .line 328
    .line 329
    const v1, 0x515e2041

    .line 330
    .line 331
    .line 332
    const/4 v4, 0x1

    .line 333
    invoke-static {v1, v4, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    or-int/lit16 v1, v12, 0x180

    .line 338
    .line 339
    invoke-static {v6, v14, v0, v13, v1}, Lp0/j;->a(Lp0/r;LO0/c;LH0/h;Lz0/n;I)V

    .line 340
    .line 341
    .line 342
    move-wide v14, v2

    .line 343
    goto :goto_13

    .line 344
    :cond_1e
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 345
    .line 346
    .line 347
    :goto_13
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 348
    .line 349
    .line 350
    move-result-object v12

    .line 351
    if-eqz v12, :cond_1f

    .line 352
    .line 353
    new-instance v0, Lp0/g;

    .line 354
    .line 355
    move-object v1, v6

    .line 356
    move v2, v7

    .line 357
    move-object v3, v8

    .line 358
    move v4, v9

    .line 359
    move-object v8, v10

    .line 360
    move v9, v11

    .line 361
    move-wide v5, v14

    .line 362
    move/from16 v7, p6

    .line 363
    .line 364
    move/from16 v10, p10

    .line 365
    .line 366
    invoke-direct/range {v0 .. v10}, Lp0/g;-><init>(Lp0/r;ZLK1/g;ZJFLO0/i;II)V

    .line 367
    .line 368
    .line 369
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 370
    .line 371
    :cond_1f
    return-void
.end method

.method public static final c(LO0/i;Loi/a;ZLz0/n;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x7ddd909a

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p4

    .line 24
    :goto_1
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    const/16 v1, 0x20

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const/16 v1, 0x10

    .line 34
    .line 35
    :goto_2
    or-int/2addr v0, v1

    .line 36
    invoke-virtual {p3, p2}, Lz0/q;->c(Z)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const/16 v1, 0x100

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const/16 v1, 0x80

    .line 46
    .line 47
    :goto_3
    or-int/2addr v0, v1

    .line 48
    and-int/lit16 v1, v0, 0x93

    .line 49
    .line 50
    const/16 v2, 0x92

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    if-eq v1, v2, :cond_4

    .line 54
    .line 55
    move v1, v3

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    const/4 v1, 0x0

    .line 58
    :goto_4
    and-int/2addr v0, v3

    .line 59
    invoke-virtual {p3, v0, v1}, Lz0/q;->s(IZ)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    sget v0, Lp0/S;->a:F

    .line 66
    .line 67
    sget v1, Lp0/S;->b:F

    .line 68
    .line 69
    invoke-static {p0, v0, v1}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v1, Lp0/a;

    .line 74
    .line 75
    invoke-direct {v1, p1, p2}, Lp0/a;-><init>(Loi/a;Z)V

    .line 76
    .line 77
    .line 78
    sget-object v2, Lp1/G0;->a:Lp1/G0$a;

    .line 79
    .line 80
    invoke-static {v0, v2, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0, p3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_5
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 89
    .line 90
    .line 91
    :goto_5
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    if-eqz p3, :cond_6

    .line 96
    .line 97
    new-instance v0, Lp0/b;

    .line 98
    .line 99
    invoke-direct {v0, p0, p1, p2, p4}, Lp0/b;-><init>(LO0/i;Loi/a;ZI)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 103
    .line 104
    :cond_6
    return-void
.end method

.method public static final d(LS0/f;F)LV0/O;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v3, p1

    .line 4
    .line 5
    float-to-double v1, v3

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    double-to-float v1, v1

    .line 11
    float-to-int v1, v1

    .line 12
    mul-int/lit8 v1, v1, 0x2

    .line 13
    .line 14
    sget-object v2, LFd/d;->b:LV0/g;

    .line 15
    .line 16
    sget-object v4, LFd/d;->c:LV0/b;

    .line 17
    .line 18
    sget-object v5, LFd/d;->d:LX0/a;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    iget-object v6, v2, LV0/g;->a:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-gt v1, v7, :cond_1

    .line 31
    .line 32
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-le v1, v6, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    :goto_0
    move-object v10, v2

    .line 40
    move-object v11, v4

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 43
    invoke-static {v1, v1, v2}, Lcom/apple/android/music/library3/librarypin/o;->b(III)LV0/g;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sput-object v2, LFd/d;->b:LV0/g;

    .line 48
    .line 49
    invoke-static {v2}, Lla/f0;->b(LV0/g;)LV0/b;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    sput-object v4, LFd/d;->c:LV0/b;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :goto_2
    if-nez v5, :cond_2

    .line 57
    .line 58
    new-instance v5, LX0/a;

    .line 59
    .line 60
    invoke-direct {v5}, LX0/a;-><init>()V

    .line 61
    .line 62
    .line 63
    sput-object v5, LFd/d;->d:LX0/a;

    .line 64
    .line 65
    :cond_2
    move-object v12, v5

    .line 66
    iget-object v1, v0, LS0/f;->a:LS0/b;

    .line 67
    .line 68
    invoke-interface {v1}, LS0/b;->getLayoutDirection()LO1/n;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v2, v10, LV0/g;->a:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    int-to-float v4, v4

    .line 79
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    int-to-float v2, v2

    .line 84
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    int-to-long v4, v4

    .line 89
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    int-to-long v6, v2

    .line 94
    const/16 v2, 0x20

    .line 95
    .line 96
    shl-long/2addr v4, v2

    .line 97
    const-wide v8, 0xffffffffL

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    and-long/2addr v6, v8

    .line 103
    or-long/2addr v4, v6

    .line 104
    iget-object v6, v12, LX0/a;->a:LX0/a$a;

    .line 105
    .line 106
    iget-object v7, v6, LX0/a$a;->a:LO1/c;

    .line 107
    .line 108
    iget-object v13, v6, LX0/a$a;->b:LO1/n;

    .line 109
    .line 110
    iget-object v14, v6, LX0/a$a;->c:LV0/x;

    .line 111
    .line 112
    move-wide/from16 v22, v8

    .line 113
    .line 114
    move-object v9, v7

    .line 115
    iget-wide v7, v6, LX0/a$a;->d:J

    .line 116
    .line 117
    iput-object v0, v6, LX0/a$a;->a:LO1/c;

    .line 118
    .line 119
    iput-object v1, v6, LX0/a$a;->b:LO1/n;

    .line 120
    .line 121
    iput-object v11, v6, LX0/a$a;->c:LV0/x;

    .line 122
    .line 123
    iput-wide v4, v6, LX0/a$a;->d:J

    .line 124
    .line 125
    invoke-virtual {v11}, LV0/b;->save()V

    .line 126
    .line 127
    .line 128
    move-object v0, v13

    .line 129
    move-object v1, v14

    .line 130
    sget-wide v13, LV0/y;->b:J

    .line 131
    .line 132
    invoke-interface {v12}, LX0/e;->c()J

    .line 133
    .line 134
    .line 135
    move-result-wide v17

    .line 136
    const/16 v19, 0x0

    .line 137
    .line 138
    const/16 v20, 0x0

    .line 139
    .line 140
    const-wide/16 v15, 0x0

    .line 141
    .line 142
    const/16 v21, 0x3a

    .line 143
    .line 144
    invoke-static/range {v12 .. v21}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 145
    .line 146
    .line 147
    const-wide v4, 0xff000000L

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    invoke-static {v4, v5}, LF3/m;->e(J)J

    .line 153
    .line 154
    .line 155
    move-result-wide v13

    .line 156
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    move/from16 v24, v2

    .line 161
    .line 162
    int-to-long v2, v15

    .line 163
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 164
    .line 165
    .line 166
    move-result v15

    .line 167
    move-wide/from16 v25, v4

    .line 168
    .line 169
    int-to-long v4, v15

    .line 170
    shl-long v2, v2, v24

    .line 171
    .line 172
    and-long v4, v4, v22

    .line 173
    .line 174
    or-long v17, v2, v4

    .line 175
    .line 176
    const/16 v19, 0x0

    .line 177
    .line 178
    const/16 v20, 0x0

    .line 179
    .line 180
    const-wide/16 v15, 0x0

    .line 181
    .line 182
    const/16 v21, 0x78

    .line 183
    .line 184
    invoke-static/range {v12 .. v21}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 185
    .line 186
    .line 187
    invoke-static/range {v25 .. v26}, LF3/m;->e(J)J

    .line 188
    .line 189
    .line 190
    move-result-wide v2

    .line 191
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    int-to-long v4, v4

    .line 196
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 197
    .line 198
    .line 199
    move-result v13

    .line 200
    int-to-long v13, v13

    .line 201
    shl-long v4, v4, v24

    .line 202
    .line 203
    and-long v13, v13, v22

    .line 204
    .line 205
    or-long/2addr v4, v13

    .line 206
    move-wide v13, v7

    .line 207
    const/4 v7, 0x0

    .line 208
    const/4 v8, 0x0

    .line 209
    move-object v15, v6

    .line 210
    const/4 v6, 0x0

    .line 211
    move-object/from16 v16, v9

    .line 212
    .line 213
    const/16 v9, 0x78

    .line 214
    .line 215
    move-object/from16 v17, v11

    .line 216
    .line 217
    move-wide/from16 v27, v2

    .line 218
    .line 219
    move/from16 v3, p1

    .line 220
    .line 221
    move-wide/from16 v29, v13

    .line 222
    .line 223
    move-object v13, v0

    .line 224
    move-object v14, v1

    .line 225
    move-wide/from16 v1, v27

    .line 226
    .line 227
    move-object v0, v12

    .line 228
    move-object/from16 v12, v16

    .line 229
    .line 230
    move-object/from16 v16, v10

    .line 231
    .line 232
    move-wide/from16 v10, v29

    .line 233
    .line 234
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 235
    .line 236
    .line 237
    invoke-virtual/range {v17 .. v17}, LV0/b;->g()V

    .line 238
    .line 239
    .line 240
    iput-object v12, v15, LX0/a$a;->a:LO1/c;

    .line 241
    .line 242
    iput-object v13, v15, LX0/a$a;->b:LO1/n;

    .line 243
    .line 244
    iput-object v14, v15, LX0/a$a;->c:LV0/x;

    .line 245
    .line 246
    iput-wide v10, v15, LX0/a$a;->d:J

    .line 247
    .line 248
    return-object v16
.end method
