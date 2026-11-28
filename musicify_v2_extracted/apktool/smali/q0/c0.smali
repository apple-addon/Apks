.class public final Lq0/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lq0/c0;->a:F

    .line 5
    .line 6
    const/16 v0, 0x30

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lq0/c0;->b:F

    .line 10
    .line 11
    const/16 v0, 0x14

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lq0/c0;->c:F

    .line 15
    .line 16
    return-void
.end method

.method public static final a(Loi/a;LO0/i$a;La0/a;JJLq0/F;Lz0/n;I)V
    .locals 19

    .line 1
    const v0, -0x59d29563

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p8

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v10

    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x20

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x10

    .line 22
    .line 23
    :goto_0
    or-int v0, p9, v0

    .line 24
    .line 25
    const v2, 0x2496d80

    .line 26
    .line 27
    .line 28
    or-int/2addr v0, v2

    .line 29
    const v2, 0x2492493

    .line 30
    .line 31
    .line 32
    and-int/2addr v2, v0

    .line 33
    const v3, 0x2492492

    .line 34
    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    if-eq v2, v3, :cond_1

    .line 38
    .line 39
    move v2, v4

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v2, 0x0

    .line 42
    :goto_1
    and-int/lit8 v3, v0, 0x1

    .line 43
    .line 44
    invoke-virtual {v10, v3, v2}, Lz0/q;->s(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_6

    .line 49
    .line 50
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 51
    .line 52
    .line 53
    and-int/lit8 v2, p9, 0x1

    .line 54
    .line 55
    const v3, -0xfff0001

    .line 56
    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    and-int/2addr v0, v3

    .line 71
    move-object/from16 v3, p2

    .line 72
    .line 73
    move-wide/from16 v6, p3

    .line 74
    .line 75
    move-wide/from16 v8, p5

    .line 76
    .line 77
    move-object/from16 v2, p7

    .line 78
    .line 79
    move v5, v0

    .line 80
    move-object/from16 v0, p1

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    :goto_2
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 84
    .line 85
    sget-object v5, Lq0/D0;->a:Lz0/E1;

    .line 86
    .line 87
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    check-cast v5, Lq0/C0;

    .line 92
    .line 93
    iget-object v5, v5, Lq0/C0;->a:La0/g;

    .line 94
    .line 95
    new-instance v6, La0/e;

    .line 96
    .line 97
    const/16 v7, 0x32

    .line 98
    .line 99
    int-to-float v7, v7

    .line 100
    invoke-direct {v6, v7}, La0/e;-><init>(F)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    new-instance v5, La0/g;

    .line 107
    .line 108
    invoke-direct {v5, v6, v6, v6, v6}, La0/a;-><init>(La0/b;La0/b;La0/b;La0/b;)V

    .line 109
    .line 110
    .line 111
    sget-object v6, Lq0/p;->a:Lz0/E1;

    .line 112
    .line 113
    invoke-virtual {v10, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Lq0/o;

    .line 118
    .line 119
    iget-object v6, v6, Lq0/o;->c:Lz0/C0;

    .line 120
    .line 121
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    check-cast v6, LV0/y;

    .line 126
    .line 127
    iget-wide v6, v6, LV0/y;->a:J

    .line 128
    .line 129
    invoke-static {v6, v7, v10}, Lq0/p;->a(JLz0/n;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v8

    .line 133
    const/4 v11, 0x6

    .line 134
    int-to-float v11, v11

    .line 135
    const/16 v12, 0xc

    .line 136
    .line 137
    int-to-float v12, v12

    .line 138
    const/16 v13, 0x8

    .line 139
    .line 140
    int-to-float v14, v13

    .line 141
    int-to-float v13, v13

    .line 142
    invoke-interface {v10, v11}, Lz0/n;->d(F)Z

    .line 143
    .line 144
    .line 145
    move-result v15

    .line 146
    invoke-interface {v10, v12}, Lz0/n;->d(F)Z

    .line 147
    .line 148
    .line 149
    move-result v16

    .line 150
    or-int v15, v15, v16

    .line 151
    .line 152
    invoke-interface {v10, v14}, Lz0/n;->d(F)Z

    .line 153
    .line 154
    .line 155
    move-result v16

    .line 156
    or-int v15, v15, v16

    .line 157
    .line 158
    invoke-interface {v10, v13}, Lz0/n;->d(F)Z

    .line 159
    .line 160
    .line 161
    move-result v16

    .line 162
    or-int v15, v15, v16

    .line 163
    .line 164
    move/from16 p8, v3

    .line 165
    .line 166
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    if-nez v15, :cond_4

    .line 171
    .line 172
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 173
    .line 174
    if-ne v3, v15, :cond_5

    .line 175
    .line 176
    :cond_4
    new-instance v3, Lq0/F;

    .line 177
    .line 178
    invoke-direct {v3, v11, v12, v14, v13}, Lq0/F;-><init>(FFFF)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v10, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_5
    check-cast v3, Lq0/F;

    .line 185
    .line 186
    and-int v0, v0, p8

    .line 187
    .line 188
    move-object/from16 v17, v5

    .line 189
    .line 190
    move v5, v0

    .line 191
    move-object v0, v2

    .line 192
    move-object v2, v3

    .line 193
    move-object/from16 v3, v17

    .line 194
    .line 195
    :goto_3
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 196
    .line 197
    .line 198
    sget v11, Lq0/c0;->b:F

    .line 199
    .line 200
    const/4 v12, 0x0

    .line 201
    const/16 v13, 0xc

    .line 202
    .line 203
    invoke-static {v0, v11, v11, v12, v13}, LS/f1;->r(LO0/i;FFFI)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v11

    .line 207
    new-instance v12, LX2/y;

    .line 208
    .line 209
    const/4 v13, 0x3

    .line 210
    invoke-direct {v12, v13}, LX2/y;-><init>(I)V

    .line 211
    .line 212
    .line 213
    const v13, -0x211f4725

    .line 214
    .line 215
    .line 216
    invoke-static {v13, v4, v12, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    shr-int/lit8 v5, v5, 0x3

    .line 221
    .line 222
    and-int/lit8 v5, v5, 0xe

    .line 223
    .line 224
    const v12, 0xc00180

    .line 225
    .line 226
    .line 227
    or-int/2addr v5, v12

    .line 228
    move-wide/from16 v17, v8

    .line 229
    .line 230
    move-object v8, v2

    .line 231
    move-object v9, v4

    .line 232
    move-object v2, v11

    .line 233
    move v11, v5

    .line 234
    move-wide v4, v6

    .line 235
    move-wide/from16 v6, v17

    .line 236
    .line 237
    invoke-static/range {v1 .. v11}, Lq0/c0;->b(Loi/a;LO0/i;La0/a;JJLq0/F;LH0/h;Lz0/n;I)V

    .line 238
    .line 239
    .line 240
    move-object v2, v0

    .line 241
    goto :goto_4

    .line 242
    :cond_6
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 243
    .line 244
    .line 245
    move-object/from16 v2, p1

    .line 246
    .line 247
    move-object/from16 v3, p2

    .line 248
    .line 249
    move-wide/from16 v4, p3

    .line 250
    .line 251
    move-wide/from16 v6, p5

    .line 252
    .line 253
    move-object/from16 v8, p7

    .line 254
    .line 255
    :goto_4
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    if-eqz v10, :cond_7

    .line 260
    .line 261
    new-instance v0, Lq0/Y;

    .line 262
    .line 263
    move-object/from16 v1, p0

    .line 264
    .line 265
    move/from16 v9, p9

    .line 266
    .line 267
    invoke-direct/range {v0 .. v9}, Lq0/Y;-><init>(Loi/a;LO0/i$a;La0/a;JJLq0/F;I)V

    .line 268
    .line 269
    .line 270
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 271
    .line 272
    :cond_7
    return-void
.end method

.method public static final b(Loi/a;LO0/i;La0/a;JJLq0/F;LH0/h;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-wide/from16 v6, p5

    .line 4
    .line 5
    move-object/from16 v0, p7

    .line 6
    .line 7
    move-object/from16 v1, p8

    .line 8
    .line 9
    move/from16 v3, p10

    .line 10
    .line 11
    const v4, -0x1cc51c1d

    .line 12
    .line 13
    .line 14
    move-object/from16 v5, p9

    .line 15
    .line 16
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    and-int/lit8 v4, v3, 0x6

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    move-object/from16 v4, p0

    .line 25
    .line 26
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    const/4 v5, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v5, 0x2

    .line 35
    :goto_0
    or-int/2addr v5, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object/from16 v4, p0

    .line 38
    .line 39
    move v5, v3

    .line 40
    :goto_1
    and-int/lit8 v8, v3, 0x30

    .line 41
    .line 42
    if-nez v8, :cond_3

    .line 43
    .line 44
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    if-eqz v8, :cond_2

    .line 49
    .line 50
    const/16 v8, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v8, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v5, v8

    .line 56
    :cond_3
    and-int/lit16 v8, v3, 0x180

    .line 57
    .line 58
    if-nez v8, :cond_5

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-virtual {v14, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    const/16 v8, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v8, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v5, v8

    .line 73
    :cond_5
    and-int/lit16 v8, v3, 0xc00

    .line 74
    .line 75
    if-nez v8, :cond_7

    .line 76
    .line 77
    move-object/from16 v8, p2

    .line 78
    .line 79
    invoke-virtual {v14, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_6

    .line 84
    .line 85
    const/16 v9, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v9, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v5, v9

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move-object/from16 v8, p2

    .line 93
    .line 94
    :goto_5
    and-int/lit16 v9, v3, 0x6000

    .line 95
    .line 96
    if-nez v9, :cond_9

    .line 97
    .line 98
    move-wide/from16 v9, p3

    .line 99
    .line 100
    invoke-virtual {v14, v9, v10}, Lz0/q;->f(J)Z

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    if-eqz v11, :cond_8

    .line 105
    .line 106
    const/16 v11, 0x4000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_8
    const/16 v11, 0x2000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v5, v11

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    move-wide/from16 v9, p3

    .line 114
    .line 115
    :goto_7
    const/high16 v11, 0x30000

    .line 116
    .line 117
    and-int/2addr v11, v3

    .line 118
    if-nez v11, :cond_b

    .line 119
    .line 120
    invoke-virtual {v14, v6, v7}, Lz0/q;->f(J)Z

    .line 121
    .line 122
    .line 123
    move-result v11

    .line 124
    if-eqz v11, :cond_a

    .line 125
    .line 126
    const/high16 v11, 0x20000

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_a
    const/high16 v11, 0x10000

    .line 130
    .line 131
    :goto_8
    or-int/2addr v5, v11

    .line 132
    :cond_b
    const/high16 v11, 0x180000

    .line 133
    .line 134
    and-int/2addr v11, v3

    .line 135
    if-nez v11, :cond_d

    .line 136
    .line 137
    invoke-virtual {v14, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    if-eqz v11, :cond_c

    .line 142
    .line 143
    const/high16 v11, 0x100000

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_c
    const/high16 v11, 0x80000

    .line 147
    .line 148
    :goto_9
    or-int/2addr v5, v11

    .line 149
    :cond_d
    const/high16 v11, 0xc00000

    .line 150
    .line 151
    and-int/2addr v11, v3

    .line 152
    if-nez v11, :cond_f

    .line 153
    .line 154
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v11

    .line 158
    if-eqz v11, :cond_e

    .line 159
    .line 160
    const/high16 v11, 0x800000

    .line 161
    .line 162
    goto :goto_a

    .line 163
    :cond_e
    const/high16 v11, 0x400000

    .line 164
    .line 165
    :goto_a
    or-int/2addr v5, v11

    .line 166
    :cond_f
    const v11, 0x492493

    .line 167
    .line 168
    .line 169
    and-int/2addr v11, v5

    .line 170
    const v12, 0x492492

    .line 171
    .line 172
    .line 173
    const/4 v15, 0x0

    .line 174
    if-eq v11, v12, :cond_10

    .line 175
    .line 176
    const/4 v11, 0x1

    .line 177
    goto :goto_b

    .line 178
    :cond_10
    move v11, v15

    .line 179
    :goto_b
    and-int/lit8 v12, v5, 0x1

    .line 180
    .line 181
    invoke-virtual {v14, v12, v11}, Lz0/q;->s(IZ)Z

    .line 182
    .line 183
    .line 184
    move-result v11

    .line 185
    if-eqz v11, :cond_24

    .line 186
    .line 187
    invoke-virtual {v14}, Lz0/q;->z0()V

    .line 188
    .line 189
    .line 190
    and-int/lit8 v11, v3, 0x1

    .line 191
    .line 192
    if-eqz v11, :cond_12

    .line 193
    .line 194
    invoke-virtual {v14}, Lz0/q;->g0()Z

    .line 195
    .line 196
    .line 197
    move-result v11

    .line 198
    if-eqz v11, :cond_11

    .line 199
    .line 200
    goto :goto_c

    .line 201
    :cond_11
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 202
    .line 203
    .line 204
    :cond_12
    :goto_c
    invoke-virtual {v14}, Lz0/q;->Z()V

    .line 205
    .line 206
    .line 207
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 208
    .line 209
    const v12, 0x225d0d8

    .line 210
    .line 211
    .line 212
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    if-ne v12, v11, :cond_13

    .line 220
    .line 221
    invoke-static {v14}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    :cond_13
    check-cast v12, LQ/k;

    .line 226
    .line 227
    invoke-virtual {v14, v15}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v13

    .line 234
    if-ne v13, v11, :cond_14

    .line 235
    .line 236
    new-instance v13, LK/a0;

    .line 237
    .line 238
    const/16 v11, 0xa

    .line 239
    .line 240
    invoke-direct {v13, v11}, LK/a0;-><init>(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v14, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_14
    check-cast v13, Loi/l;

    .line 247
    .line 248
    invoke-static {v2, v15, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 249
    .line 250
    .line 251
    move-result-object v11

    .line 252
    shr-int/lit8 v13, v5, 0xf

    .line 253
    .line 254
    and-int/lit8 v13, v13, 0x70

    .line 255
    .line 256
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    const v15, -0x1c84f447

    .line 260
    .line 261
    .line 262
    invoke-interface {v14, v15}, Lz0/n;->P(I)V

    .line 263
    .line 264
    .line 265
    and-int/lit8 v15, v13, 0xe

    .line 266
    .line 267
    xor-int/lit8 v15, v15, 0x6

    .line 268
    .line 269
    const/16 v16, 0x0

    .line 270
    .line 271
    const/16 v17, 0x1

    .line 272
    .line 273
    const/4 v2, 0x4

    .line 274
    if-le v15, v2, :cond_15

    .line 275
    .line 276
    invoke-interface {v14, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v18

    .line 280
    if-nez v18, :cond_16

    .line 281
    .line 282
    :cond_15
    and-int/lit8 v3, v13, 0x6

    .line 283
    .line 284
    if-ne v3, v2, :cond_17

    .line 285
    .line 286
    :cond_16
    move/from16 v3, v17

    .line 287
    .line 288
    goto :goto_d

    .line 289
    :cond_17
    move/from16 v3, v16

    .line 290
    .line 291
    :goto_d
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    move/from16 v19, v3

    .line 296
    .line 297
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 298
    .line 299
    if-nez v19, :cond_18

    .line 300
    .line 301
    if-ne v2, v3, :cond_19

    .line 302
    .line 303
    :cond_18
    new-instance v2, Lq0/X;

    .line 304
    .line 305
    iget v4, v0, Lq0/F;->b:F

    .line 306
    .line 307
    iget v8, v0, Lq0/F;->c:F

    .line 308
    .line 309
    iget v9, v0, Lq0/F;->a:F

    .line 310
    .line 311
    iget v10, v0, Lq0/F;->d:F

    .line 312
    .line 313
    invoke-direct {v2, v9, v4, v8, v10}, Lq0/X;-><init>(FFFF)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v14, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    :cond_19
    check-cast v2, Lq0/X;

    .line 320
    .line 321
    invoke-interface {v14, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v4

    .line 325
    and-int/lit8 v8, v13, 0x70

    .line 326
    .line 327
    xor-int/lit8 v8, v8, 0x30

    .line 328
    .line 329
    const/16 v9, 0x20

    .line 330
    .line 331
    if-le v8, v9, :cond_1a

    .line 332
    .line 333
    invoke-interface {v14, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v8

    .line 337
    if-nez v8, :cond_1b

    .line 338
    .line 339
    :cond_1a
    and-int/lit8 v8, v13, 0x30

    .line 340
    .line 341
    if-ne v8, v9, :cond_1c

    .line 342
    .line 343
    :cond_1b
    move/from16 v8, v17

    .line 344
    .line 345
    goto :goto_e

    .line 346
    :cond_1c
    move/from16 v8, v16

    .line 347
    .line 348
    :goto_e
    or-int/2addr v4, v8

    .line 349
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    const/4 v9, 0x0

    .line 354
    if-nez v4, :cond_1d

    .line 355
    .line 356
    if-ne v8, v3, :cond_1e

    .line 357
    .line 358
    :cond_1d
    new-instance v8, Lq0/C;

    .line 359
    .line 360
    invoke-direct {v8, v2, v0, v9}, Lq0/C;-><init>(Lq0/X;Lq0/F;Lkotlin/coroutines/Continuation;)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v14, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    :cond_1e
    check-cast v8, Loi/p;

    .line 367
    .line 368
    invoke-static {v0, v8, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 369
    .line 370
    .line 371
    const/4 v4, 0x4

    .line 372
    if-le v15, v4, :cond_1f

    .line 373
    .line 374
    invoke-interface {v14, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    if-nez v8, :cond_20

    .line 379
    .line 380
    :cond_1f
    and-int/lit8 v8, v13, 0x6

    .line 381
    .line 382
    if-ne v8, v4, :cond_21

    .line 383
    .line 384
    :cond_20
    move/from16 v16, v17

    .line 385
    .line 386
    :cond_21
    invoke-interface {v14, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    or-int v4, v16, v4

    .line 391
    .line 392
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v8

    .line 396
    if-nez v4, :cond_22

    .line 397
    .line 398
    if-ne v8, v3, :cond_23

    .line 399
    .line 400
    :cond_22
    new-instance v8, Lq0/E;

    .line 401
    .line 402
    invoke-direct {v8, v12, v2, v9}, Lq0/E;-><init>(LQ/k;Lq0/X;Lkotlin/coroutines/Continuation;)V

    .line 403
    .line 404
    .line 405
    invoke-interface {v14, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_23
    check-cast v8, Loi/p;

    .line 409
    .line 410
    invoke-static {v12, v8, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 411
    .line 412
    .line 413
    iget-object v2, v2, Lq0/X;->e:LI/c;

    .line 414
    .line 415
    iget-object v2, v2, LI/c;->c:LI/n;

    .line 416
    .line 417
    invoke-interface {v14}, Lz0/n;->J()V

    .line 418
    .line 419
    .line 420
    iget-object v2, v2, LI/n;->b:Lz0/C0;

    .line 421
    .line 422
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    check-cast v2, LO1/f;

    .line 427
    .line 428
    iget v2, v2, LO1/f;->a:F

    .line 429
    .line 430
    new-instance v3, Lq0/Z;

    .line 431
    .line 432
    invoke-direct {v3, v6, v7, v1}, Lq0/Z;-><init>(JLH0/h;)V

    .line 433
    .line 434
    .line 435
    const v4, -0x6caf9816

    .line 436
    .line 437
    .line 438
    const/4 v8, 0x1

    .line 439
    invoke-static {v4, v8, v3, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 440
    .line 441
    .line 442
    move-result-object v13

    .line 443
    and-int/lit8 v3, v5, 0xe

    .line 444
    .line 445
    const/high16 v4, 0x30000000

    .line 446
    .line 447
    or-int/2addr v3, v4

    .line 448
    and-int/lit16 v4, v5, 0x1c00

    .line 449
    .line 450
    or-int/2addr v3, v4

    .line 451
    const v4, 0xe000

    .line 452
    .line 453
    .line 454
    and-int/2addr v4, v5

    .line 455
    or-int/2addr v3, v4

    .line 456
    const/high16 v4, 0x70000

    .line 457
    .line 458
    and-int/2addr v4, v5

    .line 459
    or-int v15, v3, v4

    .line 460
    .line 461
    const/16 v16, 0x44

    .line 462
    .line 463
    const/4 v5, 0x0

    .line 464
    move-object/from16 v3, p0

    .line 465
    .line 466
    move-wide v9, v6

    .line 467
    move-object v4, v11

    .line 468
    move-object/from16 v6, p2

    .line 469
    .line 470
    move-wide/from16 v7, p3

    .line 471
    .line 472
    move v11, v2

    .line 473
    invoke-static/range {v3 .. v16}, Lq0/c1;->b(Loi/a;LO0/i;ZLV0/f0;JJFLQ/k;LH0/h;Lz0/n;II)V

    .line 474
    .line 475
    .line 476
    goto :goto_f

    .line 477
    :cond_24
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 478
    .line 479
    .line 480
    :goto_f
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 481
    .line 482
    .line 483
    move-result-object v11

    .line 484
    if-eqz v11, :cond_25

    .line 485
    .line 486
    new-instance v0, Lq0/a0;

    .line 487
    .line 488
    move-object/from16 v2, p1

    .line 489
    .line 490
    move-object/from16 v3, p2

    .line 491
    .line 492
    move-wide/from16 v4, p3

    .line 493
    .line 494
    move-wide/from16 v6, p5

    .line 495
    .line 496
    move-object/from16 v8, p7

    .line 497
    .line 498
    move/from16 v10, p10

    .line 499
    .line 500
    move-object v9, v1

    .line 501
    move-object/from16 v1, p0

    .line 502
    .line 503
    invoke-direct/range {v0 .. v10}, Lq0/a0;-><init>(Loi/a;LO0/i;La0/a;JJLq0/F;LH0/h;I)V

    .line 504
    .line 505
    .line 506
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 507
    .line 508
    :cond_25
    return-void
.end method
