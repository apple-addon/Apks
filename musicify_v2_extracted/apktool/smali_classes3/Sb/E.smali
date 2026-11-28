.class public final LSb/E;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LH0/h;Ljava/util/List;ZLoi/a;Loi/l;Lz0/n;II)V
    .locals 21

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x4

    .line 11
    const-string v3, "buttons"

    .line 12
    .line 13
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "getToolbarHeight"

    .line 17
    .line 18
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v3, -0x2ffbca48

    .line 22
    .line 23
    .line 24
    move-object/from16 v7, p5

    .line 25
    .line 26
    invoke-interface {v7, v3}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v14

    .line 30
    and-int/lit8 v3, v6, 0x6

    .line 31
    .line 32
    move-object/from16 v7, p0

    .line 33
    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    invoke-virtual {v14, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    move v3, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v3, 0x2

    .line 45
    :goto_0
    or-int/2addr v3, v6

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v3, v6

    .line 48
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 49
    .line 50
    const/16 v9, 0x10

    .line 51
    .line 52
    if-nez v8, :cond_3

    .line 53
    .line 54
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_2

    .line 59
    .line 60
    const/16 v8, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move v8, v9

    .line 64
    :goto_2
    or-int/2addr v3, v8

    .line 65
    :cond_3
    and-int/lit8 v1, p7, 0x4

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    or-int/lit16 v3, v3, 0x180

    .line 70
    .line 71
    :cond_4
    move/from16 v8, p2

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    and-int/lit16 v8, v6, 0x180

    .line 75
    .line 76
    if-nez v8, :cond_4

    .line 77
    .line 78
    move/from16 v8, p2

    .line 79
    .line 80
    invoke-virtual {v14, v8}, Lz0/q;->c(Z)Z

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    if-eqz v10, :cond_6

    .line 85
    .line 86
    const/16 v10, 0x100

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    const/16 v10, 0x80

    .line 90
    .line 91
    :goto_3
    or-int/2addr v3, v10

    .line 92
    :goto_4
    and-int/lit16 v10, v6, 0xc00

    .line 93
    .line 94
    if-nez v10, :cond_8

    .line 95
    .line 96
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v10

    .line 100
    if-eqz v10, :cond_7

    .line 101
    .line 102
    const/16 v10, 0x800

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_7
    const/16 v10, 0x400

    .line 106
    .line 107
    :goto_5
    or-int/2addr v3, v10

    .line 108
    :cond_8
    and-int/lit16 v10, v6, 0x6000

    .line 109
    .line 110
    const/16 v11, 0x4000

    .line 111
    .line 112
    if-nez v10, :cond_a

    .line 113
    .line 114
    invoke-virtual {v14, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_9

    .line 119
    .line 120
    move v10, v11

    .line 121
    goto :goto_6

    .line 122
    :cond_9
    const/16 v10, 0x2000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v3, v10

    .line 125
    :cond_a
    and-int/lit16 v10, v3, 0x2493

    .line 126
    .line 127
    const/16 v12, 0x2492

    .line 128
    .line 129
    if-ne v10, v12, :cond_c

    .line 130
    .line 131
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    if-nez v10, :cond_b

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_b
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 139
    .line 140
    .line 141
    move v3, v8

    .line 142
    goto/16 :goto_a

    .line 143
    .line 144
    :cond_c
    :goto_7
    if-eqz v1, :cond_d

    .line 145
    .line 146
    move v1, v0

    .line 147
    goto :goto_8

    .line 148
    :cond_d
    move v1, v8

    .line 149
    :goto_8
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 150
    .line 151
    sget-object v10, LRb/n;->c:Lz0/E1;

    .line 152
    .line 153
    invoke-virtual {v14, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    check-cast v10, Lbc/l;

    .line 158
    .line 159
    iget v10, v10, Lbc/l;->u:F

    .line 160
    .line 161
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 162
    .line 163
    const/16 v17, 0x0

    .line 164
    .line 165
    const/16 v19, 0x0

    .line 166
    .line 167
    const/16 v20, 0xa

    .line 168
    .line 169
    move/from16 v18, v10

    .line 170
    .line 171
    move/from16 v16, v10

    .line 172
    .line 173
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    const v12, -0x5e13331f

    .line 178
    .line 179
    .line 180
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 181
    .line 182
    .line 183
    const v12, 0xe000

    .line 184
    .line 185
    .line 186
    and-int/2addr v12, v3

    .line 187
    const/4 v13, 0x1

    .line 188
    if-ne v12, v11, :cond_e

    .line 189
    .line 190
    move v11, v13

    .line 191
    goto :goto_9

    .line 192
    :cond_e
    move v11, v0

    .line 193
    :goto_9
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    if-nez v11, :cond_f

    .line 198
    .line 199
    if-ne v12, v8, :cond_10

    .line 200
    .line 201
    :cond_f
    new-instance v12, LSb/w;

    .line 202
    .line 203
    invoke-direct {v12, v5, v0}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_10
    check-cast v12, Loi/l;

    .line 210
    .line 211
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    invoke-static {v10, v12}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    sget v0, Lw0/k6;->a:F

    .line 219
    .line 220
    sget-object v0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 221
    .line 222
    invoke-static {v14}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-static {v14}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 227
    .line 228
    .line 229
    move-result-object v10

    .line 230
    new-instance v11, LS/k1;

    .line 231
    .line 232
    iget-object v10, v10, LS/w1;->b:LS/b;

    .line 233
    .line 234
    iget-object v0, v0, LS/w1;->g:LS/b;

    .line 235
    .line 236
    invoke-direct {v11, v0, v10}, LS/k1;-><init>(LS/t1;LS/t1;)V

    .line 237
    .line 238
    .line 239
    sget v0, LS/B1;->e:I

    .line 240
    .line 241
    or-int/2addr v0, v9

    .line 242
    new-instance v12, LS/z0;

    .line 243
    .line 244
    invoke-direct {v12, v11, v0}, LS/z0;-><init>(LS/t1;I)V

    .line 245
    .line 246
    .line 247
    sget-wide v9, LV0/y;->h:J

    .line 248
    .line 249
    invoke-static {v9, v10, v14}, Lw0/k6;->a(JLz0/n;)Lw0/j6;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    new-instance v9, LSb/B;

    .line 254
    .line 255
    invoke-direct {v9, v4, v1}, LSb/B;-><init>(Loi/a;Z)V

    .line 256
    .line 257
    .line 258
    const v10, 0x602c1e7e

    .line 259
    .line 260
    .line 261
    invoke-static {v10, v13, v9, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    new-instance v10, LSb/C;

    .line 266
    .line 267
    invoke-direct {v10, v2}, LSb/C;-><init>(Ljava/util/List;)V

    .line 268
    .line 269
    .line 270
    const v11, -0x5260a459

    .line 271
    .line 272
    .line 273
    invoke-static {v11, v13, v10, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 274
    .line 275
    .line 276
    move-result-object v10

    .line 277
    and-int/lit8 v3, v3, 0xe

    .line 278
    .line 279
    or-int/lit16 v15, v3, 0xd80

    .line 280
    .line 281
    const/16 v16, 0x90

    .line 282
    .line 283
    const/4 v11, 0x0

    .line 284
    move-object v13, v0

    .line 285
    invoke-static/range {v7 .. v16}, Lw0/v;->b(LH0/h;LO0/i;LH0/h;Loi/q;FLS/z0;Lw0/j6;Lz0/n;II)V

    .line 286
    .line 287
    .line 288
    move v3, v1

    .line 289
    :goto_a
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    if-eqz v8, :cond_11

    .line 294
    .line 295
    new-instance v0, LSb/x;

    .line 296
    .line 297
    move-object/from16 v1, p0

    .line 298
    .line 299
    move/from16 v7, p7

    .line 300
    .line 301
    invoke-direct/range {v0 .. v7}, LSb/x;-><init>(LH0/h;Ljava/util/List;ZLoi/a;Loi/l;II)V

    .line 302
    .line 303
    .line 304
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 305
    .line 306
    :cond_11
    return-void
.end method

.method public static final b(ZJLoi/a;Lz0/n;I)V
    .locals 12

    .line 1
    const-string v0, "onClick"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x650fca14

    .line 7
    .line 8
    .line 9
    move-object/from16 v2, p4

    .line 10
    .line 11
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v7

    .line 15
    invoke-virtual {v7, p0}, Lz0/q;->c(Z)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    :goto_0
    or-int v0, p5, v0

    .line 25
    .line 26
    or-int/lit8 v0, v0, 0x10

    .line 27
    .line 28
    invoke-virtual {v7, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    const/16 v2, 0x100

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v2, 0x80

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v2

    .line 40
    and-int/lit16 v2, v0, 0x93

    .line 41
    .line 42
    const/16 v4, 0x92

    .line 43
    .line 44
    if-ne v2, v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    move-wide v2, p1

    .line 57
    goto :goto_5

    .line 58
    :cond_3
    :goto_2
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 59
    .line 60
    .line 61
    and-int/lit8 v2, p5, 0x1

    .line 62
    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    and-int/lit8 v0, v0, -0x71

    .line 76
    .line 77
    move-wide v10, p1

    .line 78
    goto :goto_4

    .line 79
    :cond_5
    :goto_3
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 80
    .line 81
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lbc/a;

    .line 86
    .line 87
    iget-wide v4, v2, Lbc/a;->l:J

    .line 88
    .line 89
    and-int/lit8 v0, v0, -0x71

    .line 90
    .line 91
    move-wide v10, v4

    .line 92
    :goto_4
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 93
    .line 94
    .line 95
    new-instance v2, LSb/D;

    .line 96
    .line 97
    invoke-direct {v2, v10, v11, p0}, LSb/D;-><init>(JZ)V

    .line 98
    .line 99
    .line 100
    const v4, 0x7ff42a56

    .line 101
    .line 102
    .line 103
    const/4 v5, 0x1

    .line 104
    invoke-static {v4, v5, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    shr-int/lit8 v0, v0, 0x3

    .line 109
    .line 110
    and-int/lit8 v0, v0, 0x70

    .line 111
    .line 112
    or-int/lit8 v8, v0, 0x6

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    const-wide/16 v5, 0x0

    .line 116
    .line 117
    const/16 v9, 0xc

    .line 118
    .line 119
    move-object v3, p3

    .line 120
    invoke-static/range {v2 .. v9}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 121
    .line 122
    .line 123
    move-wide v2, v10

    .line 124
    :goto_5
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    if-eqz v6, :cond_6

    .line 129
    .line 130
    new-instance v0, LSb/y;

    .line 131
    .line 132
    move v1, p0

    .line 133
    move-object v4, p3

    .line 134
    move/from16 v5, p5

    .line 135
    .line 136
    invoke-direct/range {v0 .. v5}, LSb/y;-><init>(ZJLoi/a;I)V

    .line 137
    .line 138
    .line 139
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 140
    .line 141
    :cond_6
    return-void
.end method
