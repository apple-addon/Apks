.class public final Luc/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V
    .locals 21

    .line 1
    move/from16 v10, p10

    .line 2
    .line 3
    sget v0, Loc/b;->a:F

    .line 4
    .line 5
    const v0, -0x5e7e7b14

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p9

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    move-object/from16 v13, p0

    .line 15
    .line 16
    invoke-virtual {v5, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v10

    .line 26
    and-int/lit16 v1, v10, 0x180

    .line 27
    .line 28
    move/from16 v14, p1

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v5, v14}, Lz0/q;->e(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    const/16 v1, 0x100

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v1, 0x80

    .line 42
    .line 43
    :goto_1
    or-int/2addr v0, v1

    .line 44
    :cond_2
    move-object/from16 v3, p2

    .line 45
    .line 46
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    const/16 v1, 0x800

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    const/16 v1, 0x400

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v1

    .line 58
    move-object/from16 v4, p3

    .line 59
    .line 60
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    const/16 v1, 0x4000

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v1, 0x2000

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v1

    .line 72
    and-int/lit8 v1, p11, 0x20

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    const/high16 v2, 0x30000

    .line 77
    .line 78
    or-int/2addr v0, v2

    .line 79
    move-object/from16 v2, p4

    .line 80
    .line 81
    :goto_4
    move-object/from16 v6, p5

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_5
    move-object/from16 v2, p4

    .line 85
    .line 86
    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_6

    .line 91
    .line 92
    const/high16 v6, 0x20000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_6
    const/high16 v6, 0x10000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v6

    .line 98
    goto :goto_4

    .line 99
    :goto_6
    invoke-virtual {v5, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_7

    .line 104
    .line 105
    const/high16 v7, 0x100000

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_7
    const/high16 v7, 0x80000

    .line 109
    .line 110
    :goto_7
    or-int/2addr v0, v7

    .line 111
    move-object/from16 v7, p6

    .line 112
    .line 113
    invoke-virtual {v5, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_8

    .line 118
    .line 119
    const/high16 v8, 0x800000

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_8
    const/high16 v8, 0x400000

    .line 123
    .line 124
    :goto_8
    or-int/2addr v0, v8

    .line 125
    const/high16 v8, 0x6000000

    .line 126
    .line 127
    and-int/2addr v8, v10

    .line 128
    if-nez v8, :cond_a

    .line 129
    .line 130
    move/from16 v8, p7

    .line 131
    .line 132
    invoke-virtual {v5, v8}, Lz0/q;->c(Z)Z

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-eqz v9, :cond_9

    .line 137
    .line 138
    const/high16 v9, 0x4000000

    .line 139
    .line 140
    goto :goto_9

    .line 141
    :cond_9
    const/high16 v9, 0x2000000

    .line 142
    .line 143
    :goto_9
    or-int/2addr v0, v9

    .line 144
    :goto_a
    move-object/from16 v9, p8

    .line 145
    .line 146
    goto :goto_b

    .line 147
    :cond_a
    move/from16 v8, p7

    .line 148
    .line 149
    goto :goto_a

    .line 150
    :goto_b
    invoke-virtual {v5, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    if-eqz v11, :cond_b

    .line 155
    .line 156
    const/high16 v11, 0x20000000

    .line 157
    .line 158
    goto :goto_c

    .line 159
    :cond_b
    const/high16 v11, 0x10000000

    .line 160
    .line 161
    :goto_c
    or-int/2addr v0, v11

    .line 162
    const v11, 0x12492483

    .line 163
    .line 164
    .line 165
    and-int/2addr v0, v11

    .line 166
    const v11, 0x12492482

    .line 167
    .line 168
    .line 169
    if-ne v0, v11, :cond_d

    .line 170
    .line 171
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_c

    .line 176
    .line 177
    goto :goto_d

    .line 178
    :cond_c
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 179
    .line 180
    .line 181
    move-object/from16 v16, v2

    .line 182
    .line 183
    goto :goto_f

    .line 184
    :cond_d
    :goto_d
    if-eqz v1, :cond_e

    .line 185
    .line 186
    const/4 v0, 0x0

    .line 187
    move-object/from16 v16, v0

    .line 188
    .line 189
    goto :goto_e

    .line 190
    :cond_e
    move-object/from16 v16, v2

    .line 191
    .line 192
    :goto_e
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 193
    .line 194
    invoke-static {v0}, Lg3/B;->a(LX2/s;)LX2/s;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    sget v1, Loc/b;->a0:F

    .line 199
    .line 200
    invoke-static {v0, v1}, Lg3/B;->f(LX2/s;F)LX2/s;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    new-instance v11, Luc/p;

    .line 205
    .line 206
    move-object/from16 v17, v3

    .line 207
    .line 208
    move-object/from16 v18, v4

    .line 209
    .line 210
    move-object v15, v6

    .line 211
    move-object v12, v7

    .line 212
    move/from16 v19, v8

    .line 213
    .line 214
    move-object/from16 v20, v9

    .line 215
    .line 216
    invoke-direct/range {v11 .. v20}, Luc/p;-><init>(La3/m;Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V

    .line 217
    .line 218
    .line 219
    const v0, -0x2e39f9ca

    .line 220
    .line 221
    .line 222
    const/4 v2, 0x1

    .line 223
    invoke-static {v0, v2, v11, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    const/4 v3, 0x1

    .line 228
    const/16 v6, 0xc00

    .line 229
    .line 230
    const/4 v7, 0x0

    .line 231
    invoke-static/range {v1 .. v7}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 232
    .line 233
    .line 234
    :goto_f
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 235
    .line 236
    .line 237
    move-result-object v12

    .line 238
    if-eqz v12, :cond_f

    .line 239
    .line 240
    new-instance v0, Luc/m;

    .line 241
    .line 242
    move-object/from16 v1, p0

    .line 243
    .line 244
    move/from16 v2, p1

    .line 245
    .line 246
    move-object/from16 v3, p2

    .line 247
    .line 248
    move-object/from16 v4, p3

    .line 249
    .line 250
    move-object/from16 v6, p5

    .line 251
    .line 252
    move-object/from16 v7, p6

    .line 253
    .line 254
    move/from16 v8, p7

    .line 255
    .line 256
    move-object/from16 v9, p8

    .line 257
    .line 258
    move/from16 v11, p11

    .line 259
    .line 260
    move-object/from16 v5, v16

    .line 261
    .line 262
    invoke-direct/range {v0 .. v11}, Luc/m;-><init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;II)V

    .line 263
    .line 264
    .line 265
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 266
    .line 267
    :cond_f
    return-void
.end method

.method public static final b(ZLX2/s$a;LY2/e;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, -0x3935bee1

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p0}, Lz0/q;->c(Z)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    const/4 p3, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p3, v0

    .line 18
    :goto_0
    or-int/2addr p3, p4

    .line 19
    or-int/lit8 p3, p3, 0x30

    .line 20
    .line 21
    invoke-virtual {v4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0x100

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v1, 0x80

    .line 31
    .line 32
    :goto_1
    or-int/2addr p3, v1

    .line 33
    and-int/lit16 p3, p3, 0x93

    .line 34
    .line 35
    const/16 v1, 0x92

    .line 36
    .line 37
    if-ne p3, v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-nez p3, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :cond_3
    :goto_2
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 52
    .line 53
    sget-object p3, LX2/j;->b:Lz0/E1;

    .line 54
    .line 55
    invoke-virtual {v4, p3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    check-cast p3, Landroid/content/Context;

    .line 60
    .line 61
    if-eqz p0, :cond_4

    .line 62
    .line 63
    const v1, 0x7f08035d

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const v1, 0x7f08035e

    .line 68
    .line 69
    .line 70
    :goto_3
    if-eqz p0, :cond_5

    .line 71
    .line 72
    const v2, 0x7f1407b7

    .line 73
    .line 74
    .line 75
    :goto_4
    invoke-virtual {p3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    const v2, 0x7f1407d1

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :goto_5
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    sget-object v2, LX2/j;->e:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v4, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Lf3/a;

    .line 94
    .line 95
    iget-object v2, v2, Lf3/a;->e:Lm3/a;

    .line 96
    .line 97
    invoke-static {p1}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    new-instance v5, LX2/a;

    .line 102
    .line 103
    const v6, 0x7f08035c

    .line 104
    .line 105
    .line 106
    invoke-direct {v5, v6}, LX2/a;-><init>(I)V

    .line 107
    .line 108
    .line 109
    new-instance v6, LX2/f;

    .line 110
    .line 111
    new-instance v7, LX2/F;

    .line 112
    .line 113
    invoke-direct {v7, v2}, LX2/F;-><init>(Lm3/a;)V

    .line 114
    .line 115
    .line 116
    invoke-direct {v6, v7}, LX2/f;-><init>(LX2/F;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v3, v5, v6, v0}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    sget v3, Loc/b;->Q:F

    .line 124
    .line 125
    invoke-static {v0, v3}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    sget v6, Loc/b;->O:F

    .line 130
    .line 131
    sget v8, Loc/b;->P:F

    .line 132
    .line 133
    const/4 v7, 0x0

    .line 134
    const/4 v9, 0x0

    .line 135
    const/16 v10, 0xa

    .line 136
    .line 137
    invoke-static/range {v5 .. v10}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0, p2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v3, Luc/r;

    .line 146
    .line 147
    invoke-direct {v3, v1, p3, v2}, Luc/r;-><init>(ILjava/lang/String;Lm3/a;)V

    .line 148
    .line 149
    .line 150
    const p3, -0x146314ff

    .line 151
    .line 152
    .line 153
    const/4 v1, 0x1

    .line 154
    invoke-static {p3, v1, v3, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    const/4 v6, 0x2

    .line 159
    const/4 v2, 0x0

    .line 160
    const/16 v5, 0x180

    .line 161
    .line 162
    move-object v1, v0

    .line 163
    invoke-static/range {v1 .. v6}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 164
    .line 165
    .line 166
    :goto_6
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 167
    .line 168
    .line 169
    move-result-object p3

    .line 170
    if-eqz p3, :cond_6

    .line 171
    .line 172
    new-instance v0, Luc/g;

    .line 173
    .line 174
    invoke-direct {v0, p0, p1, p2, p4}, Luc/g;-><init>(ZLX2/s$a;LY2/e;I)V

    .line 175
    .line 176
    .line 177
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 178
    .line 179
    :cond_6
    return-void
.end method

.method public static final c(Ljava/util/ArrayList;ZZLz0/n;I)V
    .locals 13

    .line 1
    move/from16 v9, p4

    .line 2
    .line 3
    const v0, 0x27d4632a

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p3

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v10

    .line 12
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v9

    .line 22
    invoke-virtual {v10, p1}, Lz0/q;->c(Z)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 v1, 0x10

    .line 32
    .line 33
    :goto_1
    or-int/2addr v0, v1

    .line 34
    invoke-virtual {v10, p2}, Lz0/q;->c(Z)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/16 v1, 0x100

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v1, 0x80

    .line 44
    .line 45
    :goto_2
    or-int/2addr v0, v1

    .line 46
    and-int/lit16 v0, v0, 0x93

    .line 47
    .line 48
    const/16 v1, 0x92

    .line 49
    .line 50
    if-ne v0, v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 60
    .line 61
    .line 62
    move-object v5, v10

    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :cond_4
    :goto_3
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 66
    .line 67
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    move-object v2, v0

    .line 72
    check-cast v2, Landroid/content/Context;

    .line 73
    .line 74
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object v0, Lmc/O;->m:LQj/l0;

    .line 80
    .line 81
    invoke-static {v0, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    sget-object v0, Lmc/O;->k:LQj/l0;

    .line 86
    .line 87
    invoke-static {v0, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    const/4 v0, 0x0

    .line 92
    if-eqz p0, :cond_5

    .line 93
    .line 94
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lmc/H;

    .line 99
    .line 100
    move-object v3, v1

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    move-object v3, v0

    .line 103
    :goto_4
    sget v1, Loc/b;->U:F

    .line 104
    .line 105
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    check-cast v11, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_6

    .line 116
    .line 117
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lmc/O$d;

    .line 122
    .line 123
    iget-object v0, v0, Lmc/O$d;->e:Ljava/lang/String;

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_6
    if-eqz v3, :cond_7

    .line 127
    .line 128
    iget-object v0, v3, Lmc/H;->c:Ljava/lang/String;

    .line 129
    .line 130
    :cond_7
    :goto_5
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    check-cast v11, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-nez v11, :cond_9

    .line 141
    .line 142
    if-nez v3, :cond_8

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_8
    invoke-static {v3}, Lpc/I;->d(Lmc/a;)I

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    goto :goto_7

    .line 150
    :cond_9
    :goto_6
    const v11, 0x7f08078a

    .line 151
    .line 152
    .line 153
    :goto_7
    const/16 v12, 0x180

    .line 154
    .line 155
    invoke-static {v0, v11, v1, v10, v12}, Luc/G;->k(Ljava/lang/String;IFLz0/n;I)Landroid/graphics/Bitmap;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    new-instance v0, Luc/t;

    .line 160
    .line 161
    move-object v8, p0

    .line 162
    move v4, p1

    .line 163
    move v5, p2

    .line 164
    invoke-direct/range {v0 .. v8}, Luc/t;-><init>(Landroid/graphics/Bitmap;Landroid/content/Context;Lmc/H;ZZLz0/t0;Lz0/t0;Ljava/util/ArrayList;)V

    .line 165
    .line 166
    .line 167
    move-object v1, v0

    .line 168
    const v2, -0x24217bba

    .line 169
    .line 170
    .line 171
    const/4 v3, 0x1

    .line 172
    invoke-static {v2, v3, v1, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    const/4 v2, 0x0

    .line 177
    const/4 v3, 0x0

    .line 178
    const/4 v1, 0x0

    .line 179
    const/16 v6, 0xc00

    .line 180
    .line 181
    const/4 v7, 0x7

    .line 182
    move-object v5, v10

    .line 183
    invoke-static/range {v1 .. v7}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 184
    .line 185
    .line 186
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    if-eqz v1, :cond_a

    .line 191
    .line 192
    new-instance v2, Luc/i;

    .line 193
    .line 194
    invoke-direct {v2, p0, p1, p2, v9}, Luc/i;-><init>(Ljava/util/ArrayList;ZZI)V

    .line 195
    .line 196
    .line 197
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 198
    .line 199
    :cond_a
    return-void
.end method

.method public static final d(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V
    .locals 23

    .line 1
    move-object/from16 v8, p7

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    const v0, -0x42afeaf5

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p10

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    move-object/from16 v14, p0

    .line 15
    .line 16
    invoke-virtual {v5, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v11

    .line 26
    move/from16 v13, p1

    .line 27
    .line 28
    invoke-virtual {v5, v13}, Lz0/q;->d(F)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v1

    .line 40
    and-int/lit16 v1, v11, 0x180

    .line 41
    .line 42
    move/from16 v3, p2

    .line 43
    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v5, v3}, Lz0/q;->e(I)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const/16 v1, 0x100

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v1, 0x80

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v1

    .line 58
    :cond_3
    move-object/from16 v4, p3

    .line 59
    .line 60
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    const/16 v1, 0x800

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v1, 0x400

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v1

    .line 72
    move-object/from16 v1, p4

    .line 73
    .line 74
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    const/16 v2, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_5
    const/16 v2, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v2

    .line 86
    and-int/lit8 v2, p12, 0x20

    .line 87
    .line 88
    if-eqz v2, :cond_6

    .line 89
    .line 90
    const/high16 v6, 0x30000

    .line 91
    .line 92
    or-int/2addr v0, v6

    .line 93
    move-object/from16 v6, p5

    .line 94
    .line 95
    :goto_5
    move-object/from16 v7, p6

    .line 96
    .line 97
    goto :goto_7

    .line 98
    :cond_6
    move-object/from16 v6, p5

    .line 99
    .line 100
    invoke-virtual {v5, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_7

    .line 105
    .line 106
    const/high16 v7, 0x20000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_7
    const/high16 v7, 0x10000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v0, v7

    .line 112
    goto :goto_5

    .line 113
    :goto_7
    invoke-virtual {v5, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_8

    .line 118
    .line 119
    const/high16 v9, 0x100000

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_8
    const/high16 v9, 0x80000

    .line 123
    .line 124
    :goto_8
    or-int/2addr v0, v9

    .line 125
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_9

    .line 130
    .line 131
    const/high16 v9, 0x800000

    .line 132
    .line 133
    goto :goto_9

    .line 134
    :cond_9
    const/high16 v9, 0x400000

    .line 135
    .line 136
    :goto_9
    or-int/2addr v0, v9

    .line 137
    const/high16 v9, 0x6000000

    .line 138
    .line 139
    and-int/2addr v9, v11

    .line 140
    if-nez v9, :cond_b

    .line 141
    .line 142
    move/from16 v9, p8

    .line 143
    .line 144
    invoke-virtual {v5, v9}, Lz0/q;->c(Z)Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-eqz v10, :cond_a

    .line 149
    .line 150
    const/high16 v10, 0x4000000

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_a
    const/high16 v10, 0x2000000

    .line 154
    .line 155
    :goto_a
    or-int/2addr v0, v10

    .line 156
    :goto_b
    move-object/from16 v10, p9

    .line 157
    .line 158
    goto :goto_c

    .line 159
    :cond_b
    move/from16 v9, p8

    .line 160
    .line 161
    goto :goto_b

    .line 162
    :goto_c
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    if-eqz v12, :cond_c

    .line 167
    .line 168
    const/high16 v12, 0x20000000

    .line 169
    .line 170
    goto :goto_d

    .line 171
    :cond_c
    const/high16 v12, 0x10000000

    .line 172
    .line 173
    :goto_d
    or-int/2addr v0, v12

    .line 174
    const v12, 0x12492493

    .line 175
    .line 176
    .line 177
    and-int/2addr v0, v12

    .line 178
    const v12, 0x12492492

    .line 179
    .line 180
    .line 181
    if-ne v0, v12, :cond_e

    .line 182
    .line 183
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_d

    .line 188
    .line 189
    goto :goto_e

    .line 190
    :cond_d
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 191
    .line 192
    .line 193
    goto :goto_10

    .line 194
    :cond_e
    :goto_e
    if-eqz v2, :cond_f

    .line 195
    .line 196
    const/4 v0, 0x0

    .line 197
    move-object/from16 v19, v0

    .line 198
    .line 199
    goto :goto_f

    .line 200
    :cond_f
    move-object/from16 v19, v6

    .line 201
    .line 202
    :goto_f
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 203
    .line 204
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Landroid/content/Context;

    .line 209
    .line 210
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 219
    .line 220
    sget-object v2, LX2/s$a;->a:LX2/s$a;

    .line 221
    .line 222
    invoke-static {v2}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    sget v6, Loc/b;->j:F

    .line 227
    .line 228
    invoke-static {v2, v6}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-static {v2, v8}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    new-instance v12, Luc/x;

    .line 237
    .line 238
    move/from16 v20, v0

    .line 239
    .line 240
    move-object/from16 v21, v1

    .line 241
    .line 242
    move v15, v3

    .line 243
    move-object/from16 v22, v4

    .line 244
    .line 245
    move-object/from16 v16, v7

    .line 246
    .line 247
    move/from16 v17, v9

    .line 248
    .line 249
    move-object/from16 v18, v10

    .line 250
    .line 251
    invoke-direct/range {v12 .. v22}, Luc/x;-><init>(FLandroid/graphics/Bitmap;ILjava/lang/String;ZLY2/e;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    const v0, 0x35d48127

    .line 255
    .line 256
    .line 257
    const/4 v1, 0x1

    .line 258
    invoke-static {v0, v1, v12, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    move-object v1, v2

    .line 263
    const/4 v2, 0x0

    .line 264
    const/4 v3, 0x2

    .line 265
    const/16 v6, 0xc00

    .line 266
    .line 267
    const/4 v7, 0x2

    .line 268
    invoke-static/range {v1 .. v7}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 269
    .line 270
    .line 271
    move-object/from16 v6, v19

    .line 272
    .line 273
    :goto_10
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 274
    .line 275
    .line 276
    move-result-object v13

    .line 277
    if-eqz v13, :cond_10

    .line 278
    .line 279
    new-instance v0, Luc/l;

    .line 280
    .line 281
    move-object/from16 v1, p0

    .line 282
    .line 283
    move/from16 v2, p1

    .line 284
    .line 285
    move/from16 v3, p2

    .line 286
    .line 287
    move-object/from16 v4, p3

    .line 288
    .line 289
    move-object/from16 v5, p4

    .line 290
    .line 291
    move-object/from16 v7, p6

    .line 292
    .line 293
    move/from16 v9, p8

    .line 294
    .line 295
    move-object/from16 v10, p9

    .line 296
    .line 297
    move/from16 v12, p12

    .line 298
    .line 299
    invoke-direct/range {v0 .. v12}, Luc/l;-><init>(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;II)V

    .line 300
    .line 301
    .line 302
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 303
    .line 304
    :cond_10
    return-void
.end method

.method public static final e(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const v3, 0x737ea83d

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v3, 0x10

    .line 26
    .line 27
    :goto_0
    or-int/2addr v3, v1

    .line 28
    and-int/lit8 v4, v2, 0x4

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    or-int/lit16 v3, v3, 0x180

    .line 33
    .line 34
    move-object/from16 v5, p1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    move-object/from16 v5, p1

    .line 38
    .line 39
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v6, 0x100

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/16 v6, 0x80

    .line 49
    .line 50
    :goto_1
    or-int/2addr v3, v6

    .line 51
    :goto_2
    and-int/lit16 v6, v3, 0x93

    .line 52
    .line 53
    const/16 v7, 0x92

    .line 54
    .line 55
    if-ne v6, v7, :cond_4

    .line 56
    .line 57
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v14, v5

    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :cond_4
    :goto_3
    const/4 v6, 0x0

    .line 71
    if-eqz v4, :cond_5

    .line 72
    .line 73
    move-object v14, v6

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move-object v14, v5

    .line 76
    :goto_4
    sget-object v4, Luc/H;->Companion:Luc/H$a;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    const v4, 0x3573f3f9

    .line 82
    .line 83
    .line 84
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 85
    .line 86
    .line 87
    sget-object v4, LX2/j;->a:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, LO1/h;

    .line 94
    .line 95
    iget-wide v7, v5, LO1/h;->a:J

    .line 96
    .line 97
    invoke-static {v7, v8}, LO1/h;->c(J)F

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-static {}, Luc/H;->n()F

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    invoke-static {v5, v9}, LO1/f;->a(FF)I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-ltz v5, :cond_6

    .line 110
    .line 111
    invoke-static {v7, v8}, LO1/h;->b(J)F

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    invoke-static {}, Luc/H;->e()F

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    invoke-static {v5, v9}, LO1/f;->a(FF)I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-ltz v5, :cond_6

    .line 124
    .line 125
    invoke-static {v7, v8}, LO1/h;->b(J)F

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-static {}, Luc/H;->a()F

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    invoke-static {v5, v9}, LO1/f;->a(FF)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-gtz v5, :cond_6

    .line 138
    .line 139
    sget-object v5, Luc/H;->HORIZONTAL:Luc/H;

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_6
    invoke-static {v7, v8}, LO1/h;->c(J)F

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    invoke-static {}, Luc/H;->o()F

    .line 147
    .line 148
    .line 149
    move-result v9

    .line 150
    invoke-static {v5, v9}, LO1/f;->a(FF)I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-ltz v5, :cond_7

    .line 155
    .line 156
    invoke-static {v7, v8}, LO1/h;->b(J)F

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    invoke-static {}, Luc/H;->g()F

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    invoke-static {v5, v7}, LO1/f;->a(FF)I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-ltz v5, :cond_7

    .line 169
    .line 170
    sget-object v5, Luc/H;->VERTICAL:Luc/H;

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_7
    sget-object v5, Luc/H;->VERTICAL:Luc/H;

    .line 174
    .line 175
    :goto_5
    const/4 v15, 0x0

    .line 176
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 177
    .line 178
    .line 179
    sget-object v7, Lmc/O;->a:Lmc/O;

    .line 180
    .line 181
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    sget-object v7, Lmc/O;->m:LQj/l0;

    .line 185
    .line 186
    invoke-static {v7, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    const v8, -0x5f83fcc

    .line 191
    .line 192
    .line 193
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 194
    .line 195
    .line 196
    sget-object v8, Luc/H;->VERTICAL:Luc/H;

    .line 197
    .line 198
    const/4 v9, 0x1

    .line 199
    if-ne v5, v8, :cond_9

    .line 200
    .line 201
    if-eqz v14, :cond_8

    .line 202
    .line 203
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    check-cast v8, Ljava/lang/Boolean;

    .line 208
    .line 209
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 210
    .line 211
    .line 212
    move-result v8

    .line 213
    if-eqz v8, :cond_9

    .line 214
    .line 215
    :cond_8
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    check-cast v4, LO1/h;

    .line 220
    .line 221
    iget-wide v12, v4, LO1/h;->a:J

    .line 222
    .line 223
    invoke-static {v12, v13}, LO1/h;->b(J)F

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    sget v8, Loc/b;->W:F

    .line 228
    .line 229
    invoke-static {v4, v8}, LO1/f;->a(FF)I

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-gtz v4, :cond_9

    .line 234
    .line 235
    move v4, v9

    .line 236
    goto :goto_6

    .line 237
    :cond_9
    move v4, v15

    .line 238
    :goto_6
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 239
    .line 240
    .line 241
    if-eqz v4, :cond_b

    .line 242
    .line 243
    const v4, 0x46f3a26f

    .line 244
    .line 245
    .line 246
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    check-cast v4, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    if-eqz v4, :cond_a

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_a
    move-object v6, v14

    .line 263
    :goto_7
    shr-int/lit8 v3, v3, 0x3

    .line 264
    .line 265
    and-int/lit8 v3, v3, 0xe

    .line 266
    .line 267
    or-int/lit8 v3, v3, 0x30

    .line 268
    .line 269
    invoke-static {v0, v6, v11, v3}, Luc/G;->f(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 273
    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_b
    const v3, 0x46f74e7c

    .line 277
    .line 278
    .line 279
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    check-cast v3, Ljava/lang/Boolean;

    .line 287
    .line 288
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-eqz v3, :cond_c

    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_c
    move-object v6, v14

    .line 296
    :goto_8
    new-instance v3, Luc/y;

    .line 297
    .line 298
    invoke-direct {v3, v14, v5, v0, v7}, Luc/y;-><init>(Ljava/lang/String;Luc/H;Ljava/util/ArrayList;Lz0/t0;)V

    .line 299
    .line 300
    .line 301
    const v4, 0x21a012de

    .line 302
    .line 303
    .line 304
    invoke-static {v4, v9, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 305
    .line 306
    .line 307
    move-result-object v10

    .line 308
    const/4 v7, 0x0

    .line 309
    const/4 v8, 0x0

    .line 310
    const/4 v4, 0x1

    .line 311
    const/4 v5, 0x0

    .line 312
    move-object v9, v6

    .line 313
    const/4 v6, 0x0

    .line 314
    const v12, 0x180186

    .line 315
    .line 316
    .line 317
    const/16 v13, 0x1a

    .line 318
    .line 319
    invoke-static/range {v4 .. v13}, Lpc/l;->a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 323
    .line 324
    .line 325
    :goto_9
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    if-eqz v3, :cond_d

    .line 330
    .line 331
    new-instance v4, Lla/r;

    .line 332
    .line 333
    invoke-direct {v4, v0, v14, v1, v2}, Lla/r;-><init>(Ljava/util/ArrayList;Ljava/lang/String;II)V

    .line 334
    .line 335
    .line 336
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 337
    .line 338
    :cond_d
    return-void
.end method

.method public static final f(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, -0x51e83dbe

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v8

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v8, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x2

    .line 21
    :goto_0
    or-int/2addr p2, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p2, p3

    .line 24
    :goto_1
    and-int/lit8 v0, p3, 0x30

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v8, v1}, Lz0/q;->c(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v0, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v0, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr p2, v0

    .line 41
    :cond_3
    and-int/lit16 v0, p3, 0x180

    .line 42
    .line 43
    if-nez v0, :cond_5

    .line 44
    .line 45
    invoke-virtual {v8, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    const/16 v0, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v0, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr p2, v0

    .line 57
    :cond_5
    and-int/lit16 v0, p2, 0x93

    .line 58
    .line 59
    const/16 v2, 0x92

    .line 60
    .line 61
    if-ne v0, v2, :cond_7

    .line 62
    .line 63
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_6

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    move-object v6, p1

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    :goto_4
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 76
    .line 77
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/content/Context;

    .line 82
    .line 83
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v2, Lmc/O;->m:LQj/l0;

    .line 89
    .line 90
    invoke-static {v2, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    sget-object v3, Lmc/O;->k:LQj/l0;

    .line 95
    .line 96
    invoke-static {v3, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const v4, 0x7f1401fb

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    new-instance v5, Luc/z;

    .line 108
    .line 109
    invoke-direct {v5, v0, p0, v2, v3}, Luc/z;-><init>(Landroid/content/Context;Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V

    .line 110
    .line 111
    .line 112
    const v0, 0x3a98e6c7

    .line 113
    .line 114
    .line 115
    const/4 v2, 0x1

    .line 116
    invoke-static {v0, v2, v5, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    shr-int/lit8 v0, p2, 0x3

    .line 121
    .line 122
    and-int/lit8 v0, v0, 0xe

    .line 123
    .line 124
    const/high16 v2, 0x180000

    .line 125
    .line 126
    or-int/2addr v0, v2

    .line 127
    shl-int/lit8 p2, p2, 0x9

    .line 128
    .line 129
    const/high16 v2, 0x70000

    .line 130
    .line 131
    and-int/2addr p2, v2

    .line 132
    or-int v9, v0, p2

    .line 133
    .line 134
    move-object v2, v4

    .line 135
    const/4 v4, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v3, 0x0

    .line 138
    const/16 v10, 0x1c

    .line 139
    .line 140
    move-object v6, p1

    .line 141
    invoke-static/range {v1 .. v10}, Lpc/l;->a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 142
    .line 143
    .line 144
    :goto_5
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_8

    .line 149
    .line 150
    new-instance p2, Luc/j;

    .line 151
    .line 152
    invoke-direct {p2, p3, v6, p0}, Luc/j;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 153
    .line 154
    .line 155
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 156
    .line 157
    :cond_8
    return-void
.end method

.method public static final g(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;ZLz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v9, p8

    .line 4
    .line 5
    move/from16 v10, p10

    .line 6
    .line 7
    sget v0, Loc/b;->a:F

    .line 8
    .line 9
    const v0, -0x487c86fa

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p9

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    move-object/from16 v1, p0

    .line 19
    .line 20
    invoke-virtual {v15, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr v0, v10

    .line 30
    and-int/lit16 v2, v10, 0x180

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    move/from16 v2, p1

    .line 35
    .line 36
    invoke-virtual {v15, v2}, Lz0/q;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    const/16 v3, 0x100

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v3, 0x80

    .line 46
    .line 47
    :goto_1
    or-int/2addr v0, v3

    .line 48
    :goto_2
    move-object/from16 v3, p2

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    move/from16 v2, p1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :goto_3
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    const/16 v4, 0x800

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_3
    const/16 v4, 0x400

    .line 64
    .line 65
    :goto_4
    or-int/2addr v0, v4

    .line 66
    move-object/from16 v4, p3

    .line 67
    .line 68
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    const/16 v5, 0x4000

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_4
    const/16 v5, 0x2000

    .line 78
    .line 79
    :goto_5
    or-int/2addr v0, v5

    .line 80
    move-object/from16 v5, p4

    .line 81
    .line 82
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_5

    .line 87
    .line 88
    const/high16 v7, 0x20000

    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_5
    const/high16 v7, 0x10000

    .line 92
    .line 93
    :goto_6
    or-int/2addr v0, v7

    .line 94
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_6

    .line 99
    .line 100
    const/high16 v7, 0x100000

    .line 101
    .line 102
    goto :goto_7

    .line 103
    :cond_6
    const/high16 v7, 0x80000

    .line 104
    .line 105
    :goto_7
    or-int/2addr v0, v7

    .line 106
    const/high16 v7, 0xc00000

    .line 107
    .line 108
    and-int/2addr v7, v10

    .line 109
    if-nez v7, :cond_8

    .line 110
    .line 111
    move/from16 v7, p6

    .line 112
    .line 113
    invoke-virtual {v15, v7}, Lz0/q;->c(Z)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_7

    .line 118
    .line 119
    const/high16 v8, 0x800000

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_7
    const/high16 v8, 0x400000

    .line 123
    .line 124
    :goto_8
    or-int/2addr v0, v8

    .line 125
    :goto_9
    move-object/from16 v8, p7

    .line 126
    .line 127
    goto :goto_a

    .line 128
    :cond_8
    move/from16 v7, p6

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :goto_a
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-eqz v11, :cond_9

    .line 136
    .line 137
    const/high16 v11, 0x4000000

    .line 138
    .line 139
    goto :goto_b

    .line 140
    :cond_9
    const/high16 v11, 0x2000000

    .line 141
    .line 142
    :goto_b
    or-int/2addr v0, v11

    .line 143
    invoke-virtual {v15, v9}, Lz0/q;->c(Z)Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-eqz v11, :cond_a

    .line 148
    .line 149
    const/high16 v11, 0x20000000

    .line 150
    .line 151
    goto :goto_c

    .line 152
    :cond_a
    const/high16 v11, 0x10000000

    .line 153
    .line 154
    :goto_c
    or-int/2addr v0, v11

    .line 155
    const v11, 0x12492493

    .line 156
    .line 157
    .line 158
    and-int/2addr v0, v11

    .line 159
    const v11, 0x12492492

    .line 160
    .line 161
    .line 162
    if-ne v0, v11, :cond_c

    .line 163
    .line 164
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_b

    .line 169
    .line 170
    goto :goto_d

    .line 171
    :cond_b
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 172
    .line 173
    .line 174
    goto :goto_f

    .line 175
    :cond_c
    :goto_d
    if-eqz v9, :cond_d

    .line 176
    .line 177
    sget v0, Loc/b;->u:F

    .line 178
    .line 179
    goto :goto_e

    .line 180
    :cond_d
    sget v0, Loc/b;->j:F

    .line 181
    .line 182
    :goto_e
    sget-object v11, LX2/s$a;->a:LX2/s$a;

    .line 183
    .line 184
    invoke-static {v11}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    sget v12, Loc/b;->j:F

    .line 189
    .line 190
    invoke-static {v11, v12, v12, v12, v0}, Lg3/t;->c(LX2/s;FFFF)LX2/s;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {v0, v6}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    new-instance v16, Luc/C;

    .line 199
    .line 200
    move-object/from16 v17, v1

    .line 201
    .line 202
    move/from16 v18, v2

    .line 203
    .line 204
    move-object/from16 v20, v3

    .line 205
    .line 206
    move-object/from16 v21, v4

    .line 207
    .line 208
    move-object/from16 v19, v5

    .line 209
    .line 210
    move/from16 v22, v7

    .line 211
    .line 212
    move-object/from16 v23, v8

    .line 213
    .line 214
    invoke-direct/range {v16 .. v23}, Luc/C;-><init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V

    .line 215
    .line 216
    .line 217
    move-object/from16 v0, v16

    .line 218
    .line 219
    const v1, -0x183805b0

    .line 220
    .line 221
    .line 222
    const/4 v2, 0x1

    .line 223
    invoke-static {v1, v2, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 224
    .line 225
    .line 226
    move-result-object v14

    .line 227
    const/4 v12, 0x2

    .line 228
    const/4 v13, 0x0

    .line 229
    const/16 v16, 0xc00

    .line 230
    .line 231
    const/16 v17, 0x4

    .line 232
    .line 233
    invoke-static/range {v11 .. v17}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 234
    .line 235
    .line 236
    :goto_f
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 237
    .line 238
    .line 239
    move-result-object v11

    .line 240
    if-eqz v11, :cond_e

    .line 241
    .line 242
    new-instance v0, Luc/k;

    .line 243
    .line 244
    move-object/from16 v1, p0

    .line 245
    .line 246
    move/from16 v2, p1

    .line 247
    .line 248
    move-object/from16 v3, p2

    .line 249
    .line 250
    move-object/from16 v4, p3

    .line 251
    .line 252
    move-object/from16 v5, p4

    .line 253
    .line 254
    move/from16 v7, p6

    .line 255
    .line 256
    move-object/from16 v8, p7

    .line 257
    .line 258
    invoke-direct/range {v0 .. v10}, Luc/k;-><init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;ZI)V

    .line 259
    .line 260
    .line 261
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 262
    .line 263
    :cond_e
    return-void
.end method

.method public static final h(Ljava/util/ArrayList;ZZLz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    move/from16 v11, p4

    .line 8
    .line 9
    const v0, -0x196d6f84

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p3

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v12

    .line 18
    invoke-virtual {v12, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x2

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v1

    .line 28
    :goto_0
    or-int/2addr v0, v11

    .line 29
    invoke-virtual {v12, v6}, Lz0/q;->c(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v2

    .line 41
    invoke-virtual {v12, v7}, Lz0/q;->c(Z)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    const/16 v2, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v2, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v2

    .line 53
    and-int/lit16 v0, v0, 0x93

    .line 54
    .line 55
    const/16 v2, 0x92

    .line 56
    .line 57
    if-ne v0, v2, :cond_4

    .line 58
    .line 59
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    move v0, v6

    .line 70
    move v8, v7

    .line 71
    move-object v5, v12

    .line 72
    goto/16 :goto_a

    .line 73
    .line 74
    :cond_4
    :goto_3
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 75
    .line 76
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    move-object v3, v2

    .line 81
    check-cast v3, Landroid/content/Context;

    .line 82
    .line 83
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v2, Lmc/O;->m:LQj/l0;

    .line 89
    .line 90
    invoke-static {v2, v12}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    sget-object v2, Lmc/O;->k:LQj/l0;

    .line 95
    .line 96
    invoke-static {v2, v12}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Landroid/content/Context;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 115
    .line 116
    sget-object v2, LX2/j;->a:Lz0/E1;

    .line 117
    .line 118
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, LO1/h;

    .line 123
    .line 124
    iget-wide v4, v4, LO1/h;->a:J

    .line 125
    .line 126
    invoke-static {v4, v5}, LO1/h;->b(J)F

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    sget v5, Loc/b;->j:F

    .line 131
    .line 132
    int-to-float v1, v1

    .line 133
    mul-float/2addr v5, v1

    .line 134
    sub-float/2addr v4, v5

    .line 135
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    const/4 v5, 0x0

    .line 146
    if-eqz v1, :cond_5

    .line 147
    .line 148
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Lmc/O$d;

    .line 153
    .line 154
    iget-object v1, v1, Lmc/O$d;->e:Ljava/lang/String;

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_5
    if-eqz v10, :cond_6

    .line 158
    .line 159
    invoke-static {v10}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, Lmc/H;

    .line 164
    .line 165
    if-eqz v1, :cond_6

    .line 166
    .line 167
    iget-object v1, v1, Lmc/H;->c:Ljava/lang/String;

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_6
    move-object v1, v5

    .line 171
    :goto_4
    float-to-double v13, v0

    .line 172
    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    .line 173
    .line 174
    cmpl-double v0, v13, v15

    .line 175
    .line 176
    if-lez v0, :cond_7

    .line 177
    .line 178
    sget v0, Loc/b;->T:F

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_7
    sget v0, Loc/b;->S:F

    .line 182
    .line 183
    :goto_5
    invoke-static {v4, v0}, LO1/f;->a(FF)I

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    if-gez v13, :cond_8

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_8
    move v4, v0

    .line 191
    :goto_6
    if-eqz v10, :cond_9

    .line 192
    .line 193
    invoke-static {v10}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    move-object v5, v0

    .line 198
    check-cast v5, Lmc/H;

    .line 199
    .line 200
    :cond_9
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-nez v0, :cond_b

    .line 211
    .line 212
    if-nez v5, :cond_a

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :cond_a
    invoke-static {v5}, Lpc/I;->d(Lmc/a;)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    goto :goto_8

    .line 220
    :cond_b
    :goto_7
    const v0, 0x7f08078a

    .line 221
    .line 222
    .line 223
    :goto_8
    const/4 v13, 0x0

    .line 224
    invoke-static {v1, v0, v4, v12, v13}, Luc/G;->k(Ljava/lang/String;IFLz0/n;I)Landroid/graphics/Bitmap;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    const v0, 0x42b6e4b9

    .line 229
    .line 230
    .line 231
    invoke-virtual {v12, v0}, Lz0/q;->P(I)V

    .line 232
    .line 233
    .line 234
    if-nez v6, :cond_c

    .line 235
    .line 236
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, LO1/h;

    .line 241
    .line 242
    iget-wide v14, v0, LO1/h;->a:J

    .line 243
    .line 244
    invoke-static {v14, v15}, LO1/h;->b(J)F

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    sget v2, Loc/b;->W:F

    .line 249
    .line 250
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-lez v0, :cond_c

    .line 255
    .line 256
    move v2, v4

    .line 257
    move-object v4, v5

    .line 258
    const/4 v5, 0x1

    .line 259
    goto :goto_9

    .line 260
    :cond_c
    move v2, v4

    .line 261
    move-object v4, v5

    .line 262
    move v5, v13

    .line 263
    :goto_9
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    new-instance v0, Luc/E;

    .line 267
    .line 268
    invoke-direct/range {v0 .. v10}, Luc/E;-><init>(Landroid/graphics/Bitmap;FLandroid/content/Context;Lmc/H;ZZZLz0/t0;Lz0/t0;Ljava/util/ArrayList;)V

    .line 269
    .line 270
    .line 271
    move-object v1, v0

    .line 272
    move v0, v6

    .line 273
    move v8, v7

    .line 274
    const v2, 0x2059a3c6

    .line 275
    .line 276
    .line 277
    const/4 v3, 0x1

    .line 278
    invoke-static {v2, v3, v1, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    const/4 v2, 0x0

    .line 283
    const/4 v3, 0x0

    .line 284
    const/4 v1, 0x0

    .line 285
    const/16 v6, 0xc00

    .line 286
    .line 287
    const/4 v7, 0x7

    .line 288
    move-object v5, v12

    .line 289
    invoke-static/range {v1 .. v7}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 290
    .line 291
    .line 292
    :goto_a
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    if-eqz v1, :cond_d

    .line 297
    .line 298
    new-instance v2, Luc/h;

    .line 299
    .line 300
    invoke-direct {v2, v10, v0, v8, v11}, Luc/h;-><init>(Ljava/util/ArrayList;ZZI)V

    .line 301
    .line 302
    .line 303
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 304
    .line 305
    :cond_d
    return-void
.end method

.method public static final i(Lmc/H;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lmc/H;->e:Z

    .line 2
    .line 3
    iget-object p0, p0, Lmc/H;->b:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0

    .line 26
    :cond_1
    :goto_0
    return-object p0
.end method

.method public static final j(Ljava/util/ArrayList;ZLjava/lang/String;)Ljava/util/List;
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lmc/H;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p1, Lmc/H;->a:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-static {p0, v0}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :cond_2
    :goto_1
    return-object p0

    .line 34
    :cond_3
    invoke-static {p0, v0}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static final k(Ljava/lang/String;IFLz0/n;I)Landroid/graphics/Bitmap;
    .locals 11

    .line 1
    const v0, -0x36fe02a9

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {p2}, Loc/b;->a(F)F

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const v0, 0x1cd82d39

    .line 21
    .line 22
    .line 23
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    if-ne v0, v1, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    move-object v7, v0

    .line 43
    check-cast v7, Lz0/t0;

    .line 44
    .line 45
    invoke-interface {p3}, Lz0/n;->J()V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v9, LO1/f;

    .line 53
    .line 54
    invoke-direct {v9, p2}, LO1/f;-><init>(F)V

    .line 55
    .line 56
    .line 57
    const v2, 0x1cd83a82

    .line 58
    .line 59
    .line 60
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p3, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v6, 0x1

    .line 69
    invoke-interface {p3, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    or-int/2addr v2, v8

    .line 74
    and-int/lit16 v8, p4, 0x380

    .line 75
    .line 76
    xor-int/lit16 v8, v8, 0x180

    .line 77
    .line 78
    const/16 v10, 0x100

    .line 79
    .line 80
    if-le v8, v10, :cond_1

    .line 81
    .line 82
    invoke-interface {p3, p2}, Lz0/n;->d(F)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-nez v8, :cond_2

    .line 87
    .line 88
    :cond_1
    and-int/lit16 p4, p4, 0x180

    .line 89
    .line 90
    if-ne p4, v10, :cond_3

    .line 91
    .line 92
    :cond_2
    move v4, v6

    .line 93
    :cond_3
    or-int p4, v2, v4

    .line 94
    .line 95
    invoke-interface {p3, v5}, Lz0/n;->d(F)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    or-int/2addr p4, v2

    .line 100
    invoke-interface {p3, p1}, Lz0/n;->e(I)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    or-int/2addr p4, v2

    .line 105
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-nez p4, :cond_5

    .line 110
    .line 111
    if-ne v2, v1, :cond_4

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_4
    move-object v1, v2

    .line 115
    move-object v2, p0

    .line 116
    goto :goto_1

    .line 117
    :cond_5
    :goto_0
    new-instance v1, Luc/F;

    .line 118
    .line 119
    const/4 v8, 0x0

    .line 120
    move-object v2, p0

    .line 121
    move v6, p1

    .line 122
    move v4, p2

    .line 123
    invoke-direct/range {v1 .. v8}, Luc/F;-><init>(Ljava/lang/String;Landroid/content/Context;FFILz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p3, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    check-cast v1, Loi/p;

    .line 130
    .line 131
    invoke-interface {p3}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    invoke-static {v2, v0, v9, v1, p3}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, Landroid/graphics/Bitmap;

    .line 142
    .line 143
    invoke-interface {p3}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    return-object p0
.end method
