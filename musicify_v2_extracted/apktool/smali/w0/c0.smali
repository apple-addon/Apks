.class public final Lw0/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/c0$a;
    }
.end annotation


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Lw0/c0;->a:F

    .line 4
    .line 5
    const/16 v1, 0x14

    .line 6
    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Lw0/c0;->b:F

    .line 9
    .line 10
    sput v0, Lw0/c0;->c:F

    .line 11
    .line 12
    return-void
.end method

.method public static final a(ZLoi/l;LO0/i;ZLw0/V;Lz0/n;II)V
    .locals 22

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    const/4 v3, 0x1

    .line 7
    const/16 v4, 0x10

    .line 8
    .line 9
    const v5, -0x53d92a91

    .line 10
    .line 11
    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v13

    .line 18
    invoke-virtual {v13, v1}, Lz0/q;->c(Z)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    move v5, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v5, 0x2

    .line 27
    :goto_0
    or-int v5, p6, v5

    .line 28
    .line 29
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    const/16 v7, 0x20

    .line 34
    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    move v6, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v6, v4

    .line 40
    :goto_1
    or-int/2addr v5, v6

    .line 41
    and-int/lit8 v6, p7, 0x4

    .line 42
    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    or-int/lit16 v5, v5, 0x180

    .line 46
    .line 47
    move-object/from16 v8, p2

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_2
    move-object/from16 v8, p2

    .line 51
    .line 52
    invoke-virtual {v13, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_3

    .line 57
    .line 58
    const/16 v9, 0x100

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/16 v9, 0x80

    .line 62
    .line 63
    :goto_2
    or-int/2addr v5, v9

    .line 64
    :goto_3
    or-int/lit16 v5, v5, 0xc00

    .line 65
    .line 66
    and-int/lit8 v9, p7, 0x10

    .line 67
    .line 68
    if-nez v9, :cond_4

    .line 69
    .line 70
    move-object/from16 v9, p4

    .line 71
    .line 72
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-eqz v10, :cond_5

    .line 77
    .line 78
    const/16 v10, 0x4000

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    move-object/from16 v9, p4

    .line 82
    .line 83
    :cond_5
    const/16 v10, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v5, v10

    .line 86
    const/high16 v10, 0x30000

    .line 87
    .line 88
    or-int/2addr v5, v10

    .line 89
    const v10, 0x12493

    .line 90
    .line 91
    .line 92
    and-int/2addr v10, v5

    .line 93
    const v11, 0x12492

    .line 94
    .line 95
    .line 96
    const/4 v12, 0x0

    .line 97
    if-eq v10, v11, :cond_6

    .line 98
    .line 99
    move v10, v3

    .line 100
    goto :goto_5

    .line 101
    :cond_6
    move v10, v12

    .line 102
    :goto_5
    and-int/lit8 v11, v5, 0x1

    .line 103
    .line 104
    invoke-virtual {v13, v11, v10}, Lz0/q;->s(IZ)Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-eqz v10, :cond_12

    .line 109
    .line 110
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 111
    .line 112
    .line 113
    and-int/lit8 v10, p6, 0x1

    .line 114
    .line 115
    const v11, -0xe001

    .line 116
    .line 117
    .line 118
    if-eqz v10, :cond_9

    .line 119
    .line 120
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    if-eqz v10, :cond_7

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_7
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 128
    .line 129
    .line 130
    and-int/lit8 v4, p7, 0x10

    .line 131
    .line 132
    if-eqz v4, :cond_8

    .line 133
    .line 134
    and-int/2addr v5, v11

    .line 135
    :cond_8
    move/from16 v11, p3

    .line 136
    .line 137
    :goto_6
    move-object v10, v8

    .line 138
    goto :goto_8

    .line 139
    :cond_9
    :goto_7
    if-eqz v6, :cond_a

    .line 140
    .line 141
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 142
    .line 143
    move-object v8, v6

    .line 144
    :cond_a
    and-int/lit8 v4, p7, 0x10

    .line 145
    .line 146
    if-eqz v4, :cond_b

    .line 147
    .line 148
    sget v4, Lw0/W;->a:F

    .line 149
    .line 150
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 151
    .line 152
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Lw0/o0;

    .line 157
    .line 158
    invoke-static {v4}, Lw0/W;->a(Lw0/o0;)Lw0/V;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    and-int/2addr v5, v11

    .line 163
    move-object v9, v4

    .line 164
    :cond_b
    move v11, v3

    .line 165
    goto :goto_6

    .line 166
    :goto_8
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 167
    .line 168
    .line 169
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 170
    .line 171
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, LO1/c;

    .line 176
    .line 177
    sget v6, Lw0/W;->a:F

    .line 178
    .line 179
    invoke-interface {v4, v6}, LO1/c;->A1(F)F

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    float-to-double v14, v4

    .line 184
    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    .line 185
    .line 186
    .line 187
    move-result-wide v14

    .line 188
    double-to-float v4, v14

    .line 189
    if-eqz v1, :cond_c

    .line 190
    .line 191
    sget-object v6, Ly1/a;->On:Ly1/a;

    .line 192
    .line 193
    goto :goto_9

    .line 194
    :cond_c
    sget-object v6, Ly1/a;->Off:Ly1/a;

    .line 195
    .line 196
    :goto_9
    if-eqz v2, :cond_11

    .line 197
    .line 198
    const v8, 0x7b26fdf6

    .line 199
    .line 200
    .line 201
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    and-int/lit8 v8, v5, 0x70

    .line 205
    .line 206
    if-ne v8, v7, :cond_d

    .line 207
    .line 208
    move v7, v3

    .line 209
    goto :goto_a

    .line 210
    :cond_d
    move v7, v12

    .line 211
    :goto_a
    and-int/lit8 v8, v5, 0xe

    .line 212
    .line 213
    if-ne v8, v0, :cond_e

    .line 214
    .line 215
    goto :goto_b

    .line 216
    :cond_e
    move v3, v12

    .line 217
    :goto_b
    or-int v0, v7, v3

    .line 218
    .line 219
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    if-nez v0, :cond_f

    .line 224
    .line 225
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 226
    .line 227
    if-ne v3, v0, :cond_10

    .line 228
    .line 229
    :cond_f
    new-instance v3, Lw0/X;

    .line 230
    .line 231
    invoke-direct {v3, v2, v1}, Lw0/X;-><init>(Loi/l;Z)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_10
    check-cast v3, Loi/a;

    .line 238
    .line 239
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 240
    .line 241
    .line 242
    :goto_c
    move-object v7, v3

    .line 243
    goto :goto_d

    .line 244
    :cond_11
    const v0, 0x7b27fe8f

    .line 245
    .line 246
    .line 247
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    const/4 v3, 0x0

    .line 254
    goto :goto_c

    .line 255
    :goto_d
    new-instance v8, LX0/j;

    .line 256
    .line 257
    const/16 v17, 0x2

    .line 258
    .line 259
    const/16 v18, 0x0

    .line 260
    .line 261
    const/16 v20, 0x0

    .line 262
    .line 263
    const/16 v21, 0x1a

    .line 264
    .line 265
    move/from16 v19, v4

    .line 266
    .line 267
    move-object/from16 v16, v8

    .line 268
    .line 269
    invoke-direct/range {v16 .. v21}, LX0/j;-><init>(IIFFI)V

    .line 270
    .line 271
    .line 272
    new-instance v16, LX0/j;

    .line 273
    .line 274
    const/16 v17, 0x0

    .line 275
    .line 276
    const/16 v21, 0x1e

    .line 277
    .line 278
    invoke-direct/range {v16 .. v21}, LX0/j;-><init>(IIFFI)V

    .line 279
    .line 280
    .line 281
    shl-int/lit8 v0, v5, 0x6

    .line 282
    .line 283
    const v3, 0x1ffe000

    .line 284
    .line 285
    .line 286
    and-int v14, v0, v3

    .line 287
    .line 288
    move-object v12, v9

    .line 289
    move-object/from16 v9, v16

    .line 290
    .line 291
    invoke-static/range {v6 .. v14}, Lw0/c0;->c(Ly1/a;Loi/a;LX0/j;LX0/j;LO0/i;ZLw0/V;Lz0/n;I)V

    .line 292
    .line 293
    .line 294
    move-object v3, v10

    .line 295
    move v4, v11

    .line 296
    move-object v5, v12

    .line 297
    goto :goto_e

    .line 298
    :cond_12
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 299
    .line 300
    .line 301
    move/from16 v4, p3

    .line 302
    .line 303
    move-object v3, v8

    .line 304
    move-object v5, v9

    .line 305
    :goto_e
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    if-eqz v8, :cond_13

    .line 310
    .line 311
    new-instance v0, Lw0/Y;

    .line 312
    .line 313
    move/from16 v6, p6

    .line 314
    .line 315
    move/from16 v7, p7

    .line 316
    .line 317
    invoke-direct/range {v0 .. v7}, Lw0/Y;-><init>(ZLoi/l;LO0/i;ZLw0/V;II)V

    .line 318
    .line 319
    .line 320
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 321
    .line 322
    :cond_13
    return-void
.end method

.method public static final b(ZLy1/a;LO0/i;Lw0/V;LX0/j;LX0/j;Lz0/n;I)V
    .locals 23

    .line 1
    move/from16 v1, p0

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
    move-object/from16 v12, p4

    .line 10
    .line 11
    move-object/from16 v8, p5

    .line 12
    .line 13
    move/from16 v0, p7

    .line 14
    .line 15
    const v5, -0x35209ea0    # -7319728.0f

    .line 16
    .line 17
    .line 18
    move-object/from16 v6, p6

    .line 19
    .line 20
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    and-int/lit8 v6, v0, 0x6

    .line 25
    .line 26
    const/4 v7, 0x2

    .line 27
    if-nez v6, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5, v1}, Lz0/q;->c(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_0

    .line 34
    .line 35
    const/4 v6, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v6, v7

    .line 38
    :goto_0
    or-int/2addr v6, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v6, v0

    .line 41
    :goto_1
    and-int/lit8 v9, v0, 0x30

    .line 42
    .line 43
    if-nez v9, :cond_3

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    invoke-virtual {v5, v9}, Lz0/q;->e(I)Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    const/16 v9, 0x20

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v9, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v6, v9

    .line 61
    :cond_3
    and-int/lit16 v9, v0, 0x180

    .line 62
    .line 63
    if-nez v9, :cond_5

    .line 64
    .line 65
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_4

    .line 70
    .line 71
    const/16 v9, 0x100

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_4
    const/16 v9, 0x80

    .line 75
    .line 76
    :goto_3
    or-int/2addr v6, v9

    .line 77
    :cond_5
    and-int/lit16 v9, v0, 0xc00

    .line 78
    .line 79
    if-nez v9, :cond_7

    .line 80
    .line 81
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    const/16 v9, 0x800

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v9, 0x400

    .line 91
    .line 92
    :goto_4
    or-int/2addr v6, v9

    .line 93
    :cond_7
    and-int/lit16 v9, v0, 0x6000

    .line 94
    .line 95
    if-nez v9, :cond_9

    .line 96
    .line 97
    invoke-virtual {v5, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-eqz v9, :cond_8

    .line 102
    .line 103
    const/16 v9, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v9, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v6, v9

    .line 109
    :cond_9
    const/high16 v9, 0x30000

    .line 110
    .line 111
    and-int/2addr v9, v0

    .line 112
    if-nez v9, :cond_b

    .line 113
    .line 114
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_a

    .line 119
    .line 120
    const/high16 v9, 0x20000

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_a
    const/high16 v9, 0x10000

    .line 124
    .line 125
    :goto_6
    or-int/2addr v6, v9

    .line 126
    :cond_b
    const v9, 0x12493

    .line 127
    .line 128
    .line 129
    and-int/2addr v9, v6

    .line 130
    const v10, 0x12492

    .line 131
    .line 132
    .line 133
    const/4 v11, 0x1

    .line 134
    if-eq v9, v10, :cond_c

    .line 135
    .line 136
    move v9, v11

    .line 137
    goto :goto_7

    .line 138
    :cond_c
    const/4 v9, 0x0

    .line 139
    :goto_7
    and-int/lit8 v10, v6, 0x1

    .line 140
    .line 141
    invoke-virtual {v5, v10, v9}, Lz0/q;->s(IZ)Z

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    if-eqz v9, :cond_2d

    .line 146
    .line 147
    const/4 v9, 0x3

    .line 148
    shr-int/2addr v6, v9

    .line 149
    and-int/lit8 v6, v6, 0xe

    .line 150
    .line 151
    const/4 v10, 0x0

    .line 152
    invoke-static {v2, v10, v5, v6, v7}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    sget-object v10, Ly0/A;->DefaultSpatial:Ly0/A;

    .line 157
    .line 158
    invoke-static {v10, v5}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    sget-object v17, LI/i1;->a:LI/T0;

    .line 163
    .line 164
    iget-object v14, v6, LI/C0;->a:LI/b0;

    .line 165
    .line 166
    iget-object v15, v14, LI/b0;->b:Lz0/C0;

    .line 167
    .line 168
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v15

    .line 172
    check-cast v15, Ly1/a;

    .line 173
    .line 174
    const v13, -0x2dcb949a

    .line 175
    .line 176
    .line 177
    invoke-virtual {v5, v13}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    sget-object v20, Lw0/c0$a;->a:[I

    .line 181
    .line 182
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 183
    .line 184
    .line 185
    move-result v15

    .line 186
    aget v15, v20, v15

    .line 187
    .line 188
    const/16 v21, 0x0

    .line 189
    .line 190
    const/high16 v22, 0x3f800000    # 1.0f

    .line 191
    .line 192
    if-eq v15, v11, :cond_d

    .line 193
    .line 194
    if-eq v15, v7, :cond_f

    .line 195
    .line 196
    if-ne v15, v9, :cond_e

    .line 197
    .line 198
    :cond_d
    move/from16 v16, v22

    .line 199
    .line 200
    :goto_8
    const/4 v15, 0x0

    .line 201
    goto :goto_9

    .line 202
    :cond_e
    new-instance v0, Lai/n;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 205
    .line 206
    .line 207
    throw v0

    .line 208
    :cond_f
    move/from16 v16, v21

    .line 209
    .line 210
    goto :goto_8

    .line 211
    :goto_9
    invoke-virtual {v5, v15}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 215
    .line 216
    .line 217
    move-result-object v15

    .line 218
    iget-object v9, v6, LI/C0;->d:Lz0/C0;

    .line 219
    .line 220
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v16

    .line 224
    check-cast v16, Ly1/a;

    .line 225
    .line 226
    invoke-virtual {v5, v13}, Lz0/q;->P(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    aget v13, v20, v13

    .line 234
    .line 235
    if-eq v13, v11, :cond_10

    .line 236
    .line 237
    if-eq v13, v7, :cond_12

    .line 238
    .line 239
    const/4 v7, 0x3

    .line 240
    if-ne v13, v7, :cond_11

    .line 241
    .line 242
    :cond_10
    move/from16 v13, v22

    .line 243
    .line 244
    :goto_a
    const/4 v7, 0x0

    .line 245
    goto :goto_b

    .line 246
    :cond_11
    new-instance v0, Lai/n;

    .line 247
    .line 248
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :cond_12
    move/from16 v13, v21

    .line 253
    .line 254
    goto :goto_a

    .line 255
    :goto_b
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    .line 256
    .line 257
    .line 258
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 259
    .line 260
    .line 261
    move-result-object v7

    .line 262
    invoke-virtual {v6}, LI/C0;->e()LI/C0$b;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    const v11, 0x6a24c466

    .line 267
    .line 268
    .line 269
    invoke-virtual {v5, v11}, Lz0/q;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v13}, LI/C0$b;->e()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    sget-object v0, Ly1/a;->Off:Ly1/a;

    .line 277
    .line 278
    const/16 v1, 0x64

    .line 279
    .line 280
    if-ne v11, v0, :cond_14

    .line 281
    .line 282
    :cond_13
    move-object/from16 v16, v10

    .line 283
    .line 284
    :goto_c
    const/4 v11, 0x0

    .line 285
    goto :goto_d

    .line 286
    :cond_14
    invoke-interface {v13}, LI/C0$b;->b()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v11

    .line 290
    if-ne v11, v0, :cond_13

    .line 291
    .line 292
    new-instance v11, LI/j0;

    .line 293
    .line 294
    invoke-direct {v11, v1}, LI/j0;-><init>(I)V

    .line 295
    .line 296
    .line 297
    move-object/from16 v16, v11

    .line 298
    .line 299
    goto :goto_c

    .line 300
    :goto_d
    invoke-virtual {v5, v11}, Lz0/q;->Y(Z)V

    .line 301
    .line 302
    .line 303
    const/16 v19, 0x0

    .line 304
    .line 305
    move-object/from16 v18, v5

    .line 306
    .line 307
    move-object v13, v6

    .line 308
    move v5, v11

    .line 309
    move-object v6, v14

    .line 310
    move-object v14, v15

    .line 311
    move-object v15, v7

    .line 312
    invoke-static/range {v13 .. v19}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    move-object/from16 v11, v18

    .line 317
    .line 318
    iget-object v6, v6, LI/b0;->b:Lz0/C0;

    .line 319
    .line 320
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    check-cast v6, Ly1/a;

    .line 325
    .line 326
    const v14, 0x6dad01af

    .line 327
    .line 328
    .line 329
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    aget v6, v20, v6

    .line 337
    .line 338
    const/4 v15, 0x1

    .line 339
    if-eq v6, v15, :cond_16

    .line 340
    .line 341
    const/4 v15, 0x2

    .line 342
    if-eq v6, v15, :cond_16

    .line 343
    .line 344
    const/4 v15, 0x3

    .line 345
    if-ne v6, v15, :cond_15

    .line 346
    .line 347
    move/from16 v6, v22

    .line 348
    .line 349
    goto :goto_e

    .line 350
    :cond_15
    new-instance v0, Lai/n;

    .line 351
    .line 352
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 353
    .line 354
    .line 355
    throw v0

    .line 356
    :cond_16
    move/from16 v6, v21

    .line 357
    .line 358
    :goto_e
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 359
    .line 360
    .line 361
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 362
    .line 363
    .line 364
    move-result-object v6

    .line 365
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v9

    .line 369
    check-cast v9, Ly1/a;

    .line 370
    .line 371
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 375
    .line 376
    .line 377
    move-result v9

    .line 378
    aget v9, v20, v9

    .line 379
    .line 380
    const/4 v15, 0x1

    .line 381
    if-eq v9, v15, :cond_18

    .line 382
    .line 383
    const/4 v15, 0x2

    .line 384
    if-eq v9, v15, :cond_18

    .line 385
    .line 386
    const/4 v15, 0x3

    .line 387
    if-ne v9, v15, :cond_17

    .line 388
    .line 389
    move/from16 v21, v22

    .line 390
    .line 391
    goto :goto_f

    .line 392
    :cond_17
    new-instance v0, Lai/n;

    .line 393
    .line 394
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 395
    .line 396
    .line 397
    throw v0

    .line 398
    :cond_18
    :goto_f
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 399
    .line 400
    .line 401
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 402
    .line 403
    .line 404
    move-result-object v15

    .line 405
    invoke-virtual {v13}, LI/C0;->e()LI/C0$b;

    .line 406
    .line 407
    .line 408
    move-result-object v9

    .line 409
    const v14, 0x25991aaf

    .line 410
    .line 411
    .line 412
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 413
    .line 414
    .line 415
    invoke-interface {v9}, LI/C0$b;->e()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v14

    .line 419
    if-ne v14, v0, :cond_1a

    .line 420
    .line 421
    invoke-static {}, LI/m;->d()LI/j0;

    .line 422
    .line 423
    .line 424
    move-result-object v10

    .line 425
    :cond_19
    :goto_10
    move-object/from16 v16, v10

    .line 426
    .line 427
    goto :goto_11

    .line 428
    :cond_1a
    invoke-interface {v9}, LI/C0$b;->b()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v9

    .line 432
    if-ne v9, v0, :cond_19

    .line 433
    .line 434
    new-instance v10, LI/j0;

    .line 435
    .line 436
    invoke-direct {v10, v1}, LI/j0;-><init>(I)V

    .line 437
    .line 438
    .line 439
    goto :goto_10

    .line 440
    :goto_11
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 441
    .line 442
    .line 443
    move-object v14, v6

    .line 444
    move-object/from16 v18, v11

    .line 445
    .line 446
    invoke-static/range {v13 .. v19}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 447
    .line 448
    .line 449
    move-result-object v11

    .line 450
    move-object/from16 v1, v18

    .line 451
    .line 452
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 457
    .line 458
    if-ne v6, v9, :cond_1b

    .line 459
    .line 460
    new-instance v6, Lw0/U;

    .line 461
    .line 462
    invoke-direct {v6, v5}, Lw0/U;-><init>(I)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v1, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    :cond_1b
    move-object v13, v6

    .line 469
    check-cast v13, Lw0/U;

    .line 470
    .line 471
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 472
    .line 473
    .line 474
    if-ne v2, v0, :cond_1c

    .line 475
    .line 476
    iget-wide v14, v4, Lw0/V;->b:J

    .line 477
    .line 478
    goto :goto_12

    .line 479
    :cond_1c
    iget-wide v14, v4, Lw0/V;->a:J

    .line 480
    .line 481
    :goto_12
    invoke-static {v2, v1}, Lw0/V;->a(Ly1/a;Lz0/n;)LI/E;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-static {v14, v15, v0, v1}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    if-eqz p0, :cond_1f

    .line 490
    .line 491
    sget-object v6, Lw0/V$a;->a:[I

    .line 492
    .line 493
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 494
    .line 495
    .line 496
    move-result v10

    .line 497
    aget v6, v6, v10

    .line 498
    .line 499
    const/4 v15, 0x1

    .line 500
    if-eq v6, v15, :cond_1e

    .line 501
    .line 502
    const/4 v15, 0x2

    .line 503
    if-eq v6, v15, :cond_1e

    .line 504
    .line 505
    const/4 v15, 0x3

    .line 506
    if-ne v6, v15, :cond_1d

    .line 507
    .line 508
    iget-wide v14, v4, Lw0/V;->d:J

    .line 509
    .line 510
    goto :goto_13

    .line 511
    :cond_1d
    new-instance v0, Lai/n;

    .line 512
    .line 513
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 514
    .line 515
    .line 516
    throw v0

    .line 517
    :cond_1e
    iget-wide v14, v4, Lw0/V;->c:J

    .line 518
    .line 519
    goto :goto_13

    .line 520
    :cond_1f
    sget-object v6, Lw0/V$a;->a:[I

    .line 521
    .line 522
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 523
    .line 524
    .line 525
    move-result v10

    .line 526
    aget v6, v6, v10

    .line 527
    .line 528
    const/4 v15, 0x1

    .line 529
    if-eq v6, v15, :cond_22

    .line 530
    .line 531
    const/4 v15, 0x2

    .line 532
    if-eq v6, v15, :cond_21

    .line 533
    .line 534
    const/4 v15, 0x3

    .line 535
    if-ne v6, v15, :cond_20

    .line 536
    .line 537
    iget-wide v14, v4, Lw0/V;->f:J

    .line 538
    .line 539
    goto :goto_13

    .line 540
    :cond_20
    new-instance v0, Lai/n;

    .line 541
    .line 542
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 543
    .line 544
    .line 545
    throw v0

    .line 546
    :cond_21
    iget-wide v14, v4, Lw0/V;->g:J

    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_22
    iget-wide v14, v4, Lw0/V;->e:J

    .line 550
    .line 551
    :goto_13
    if-eqz p0, :cond_23

    .line 552
    .line 553
    const v6, 0x1d912603

    .line 554
    .line 555
    .line 556
    invoke-virtual {v1, v6}, Lz0/q;->P(I)V

    .line 557
    .line 558
    .line 559
    invoke-static {v2, v1}, Lw0/V;->a(Ly1/a;Lz0/n;)LI/E;

    .line 560
    .line 561
    .line 562
    move-result-object v6

    .line 563
    invoke-static {v14, v15, v6, v1}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 564
    .line 565
    .line 566
    move-result-object v6

    .line 567
    invoke-virtual {v1, v5}, Lz0/q;->Y(Z)V

    .line 568
    .line 569
    .line 570
    goto :goto_14

    .line 571
    :cond_23
    const v6, 0x1d928665

    .line 572
    .line 573
    .line 574
    invoke-virtual {v1, v6}, Lz0/q;->P(I)V

    .line 575
    .line 576
    .line 577
    new-instance v6, LV0/y;

    .line 578
    .line 579
    invoke-direct {v6, v14, v15}, LV0/y;-><init>(J)V

    .line 580
    .line 581
    .line 582
    invoke-static {v6, v1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 583
    .line 584
    .line 585
    move-result-object v6

    .line 586
    invoke-virtual {v1, v5}, Lz0/q;->Y(Z)V

    .line 587
    .line 588
    .line 589
    :goto_14
    if-eqz p0, :cond_26

    .line 590
    .line 591
    sget-object v10, Lw0/V$a;->a:[I

    .line 592
    .line 593
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 594
    .line 595
    .line 596
    move-result v14

    .line 597
    aget v10, v10, v14

    .line 598
    .line 599
    const/4 v15, 0x1

    .line 600
    if-eq v10, v15, :cond_25

    .line 601
    .line 602
    const/4 v15, 0x2

    .line 603
    if-eq v10, v15, :cond_25

    .line 604
    .line 605
    const/4 v15, 0x3

    .line 606
    if-ne v10, v15, :cond_24

    .line 607
    .line 608
    iget-wide v14, v4, Lw0/V;->i:J

    .line 609
    .line 610
    goto :goto_15

    .line 611
    :cond_24
    new-instance v0, Lai/n;

    .line 612
    .line 613
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 614
    .line 615
    .line 616
    throw v0

    .line 617
    :cond_25
    iget-wide v14, v4, Lw0/V;->h:J

    .line 618
    .line 619
    goto :goto_15

    .line 620
    :cond_26
    sget-object v10, Lw0/V$a;->a:[I

    .line 621
    .line 622
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 623
    .line 624
    .line 625
    move-result v14

    .line 626
    aget v10, v10, v14

    .line 627
    .line 628
    const/4 v15, 0x1

    .line 629
    if-eq v10, v15, :cond_29

    .line 630
    .line 631
    const/4 v15, 0x2

    .line 632
    if-eq v10, v15, :cond_28

    .line 633
    .line 634
    const/4 v15, 0x3

    .line 635
    if-ne v10, v15, :cond_27

    .line 636
    .line 637
    iget-wide v14, v4, Lw0/V;->k:J

    .line 638
    .line 639
    goto :goto_15

    .line 640
    :cond_27
    new-instance v0, Lai/n;

    .line 641
    .line 642
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 643
    .line 644
    .line 645
    throw v0

    .line 646
    :cond_28
    iget-wide v14, v4, Lw0/V;->l:J

    .line 647
    .line 648
    goto :goto_15

    .line 649
    :cond_29
    iget-wide v14, v4, Lw0/V;->j:J

    .line 650
    .line 651
    :goto_15
    if-eqz p0, :cond_2a

    .line 652
    .line 653
    const v10, 0x25be58c6

    .line 654
    .line 655
    .line 656
    invoke-virtual {v1, v10}, Lz0/q;->P(I)V

    .line 657
    .line 658
    .line 659
    invoke-static {v2, v1}, Lw0/V;->a(Ly1/a;Lz0/n;)LI/E;

    .line 660
    .line 661
    .line 662
    move-result-object v10

    .line 663
    invoke-static {v14, v15, v10, v1}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 664
    .line 665
    .line 666
    move-result-object v10

    .line 667
    invoke-virtual {v1, v5}, Lz0/q;->Y(Z)V

    .line 668
    .line 669
    .line 670
    goto :goto_16

    .line 671
    :cond_2a
    const v10, 0x25bfb928

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1, v10}, Lz0/q;->P(I)V

    .line 675
    .line 676
    .line 677
    new-instance v10, LV0/y;

    .line 678
    .line 679
    invoke-direct {v10, v14, v15}, LV0/y;-><init>(J)V

    .line 680
    .line 681
    .line 682
    invoke-static {v10, v1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 683
    .line 684
    .line 685
    move-result-object v10

    .line 686
    invoke-virtual {v1, v5}, Lz0/q;->Y(Z)V

    .line 687
    .line 688
    .line 689
    :goto_16
    sget-object v14, LO0/c$a;->e:LO0/e;

    .line 690
    .line 691
    const/4 v15, 0x2

    .line 692
    invoke-static {v3, v14, v15}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 693
    .line 694
    .line 695
    move-result-object v14

    .line 696
    sget v15, Lw0/c0;->b:F

    .line 697
    .line 698
    invoke-static {v14, v15}, LS/f1;->k(LO0/i;F)LO0/i;

    .line 699
    .line 700
    .line 701
    move-result-object v14

    .line 702
    invoke-virtual {v1, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v15

    .line 706
    invoke-virtual {v1, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    move-result v16

    .line 710
    or-int v15, v15, v16

    .line 711
    .line 712
    invoke-virtual {v1, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v16

    .line 716
    or-int v15, v15, v16

    .line 717
    .line 718
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    move-result v16

    .line 722
    or-int v15, v15, v16

    .line 723
    .line 724
    invoke-virtual {v1, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 725
    .line 726
    .line 727
    move-result v16

    .line 728
    or-int v15, v15, v16

    .line 729
    .line 730
    invoke-virtual {v1, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v16

    .line 734
    or-int v15, v15, v16

    .line 735
    .line 736
    invoke-virtual {v1, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v16

    .line 740
    or-int v15, v15, v16

    .line 741
    .line 742
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v5

    .line 746
    if-nez v15, :cond_2c

    .line 747
    .line 748
    if-ne v5, v9, :cond_2b

    .line 749
    .line 750
    goto :goto_17

    .line 751
    :cond_2b
    const/4 v15, 0x0

    .line 752
    goto :goto_18

    .line 753
    :cond_2c
    :goto_17
    new-instance v5, Lw0/a0;

    .line 754
    .line 755
    move-object v9, v10

    .line 756
    move-object v10, v7

    .line 757
    move-object v7, v9

    .line 758
    move-object v9, v0

    .line 759
    const/4 v15, 0x0

    .line 760
    invoke-direct/range {v5 .. v13}, Lw0/a0;-><init>(Lz0/D1;Lz0/D1;LX0/j;Lz0/D1;LI/C0$d;LI/C0$d;LX0/j;Lw0/U;)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 764
    .line 765
    .line 766
    :goto_18
    check-cast v5, Loi/l;

    .line 767
    .line 768
    invoke-static {v14, v5, v1, v15}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 769
    .line 770
    .line 771
    goto :goto_19

    .line 772
    :cond_2d
    move-object v1, v5

    .line 773
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 774
    .line 775
    .line 776
    :goto_19
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 777
    .line 778
    .line 779
    move-result-object v8

    .line 780
    if-eqz v8, :cond_2e

    .line 781
    .line 782
    new-instance v0, Lw0/b0;

    .line 783
    .line 784
    move/from16 v1, p0

    .line 785
    .line 786
    move-object/from16 v5, p4

    .line 787
    .line 788
    move-object/from16 v6, p5

    .line 789
    .line 790
    move/from16 v7, p7

    .line 791
    .line 792
    invoke-direct/range {v0 .. v7}, Lw0/b0;-><init>(ZLy1/a;LO0/i;Lw0/V;LX0/j;LX0/j;I)V

    .line 793
    .line 794
    .line 795
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 796
    .line 797
    :cond_2e
    return-void
.end method

.method public static final c(Ly1/a;Loi/a;LX0/j;LX0/j;LO0/i;ZLw0/V;Lz0/n;I)V
    .locals 15

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v6, p5

    .line 6
    .line 7
    move/from16 v0, p8

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const v3, -0x1836c9b1

    .line 11
    .line 12
    .line 13
    move-object/from16 v4, p7

    .line 14
    .line 15
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v12

    .line 19
    and-int/lit8 v3, v0, 0x6

    .line 20
    .line 21
    const/4 v4, 0x4

    .line 22
    const/4 v7, 0x2

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {v12, v3}, Lz0/q;->e(I)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    move v3, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v3, v7

    .line 38
    :goto_0
    or-int/2addr v3, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v3, v0

    .line 41
    :goto_1
    and-int/lit8 v8, v0, 0x30

    .line 42
    .line 43
    if-nez v8, :cond_3

    .line 44
    .line 45
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_2

    .line 50
    .line 51
    const/16 v8, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v8, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v3, v8

    .line 57
    :cond_3
    and-int/lit16 v8, v0, 0x180

    .line 58
    .line 59
    move-object/from16 v10, p2

    .line 60
    .line 61
    if-nez v8, :cond_5

    .line 62
    .line 63
    invoke-virtual {v12, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_4

    .line 68
    .line 69
    const/16 v8, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v8, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v3, v8

    .line 75
    :cond_5
    and-int/lit16 v8, v0, 0xc00

    .line 76
    .line 77
    move-object/from16 v11, p3

    .line 78
    .line 79
    if-nez v8, :cond_7

    .line 80
    .line 81
    invoke-virtual {v12, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_6

    .line 86
    .line 87
    const/16 v8, 0x800

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v8, 0x400

    .line 91
    .line 92
    :goto_4
    or-int/2addr v3, v8

    .line 93
    :cond_7
    and-int/lit16 v8, v0, 0x6000

    .line 94
    .line 95
    if-nez v8, :cond_9

    .line 96
    .line 97
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_8

    .line 102
    .line 103
    const/16 v8, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v8, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v3, v8

    .line 109
    :cond_9
    const/high16 v8, 0x30000

    .line 110
    .line 111
    and-int/2addr v8, v0

    .line 112
    if-nez v8, :cond_b

    .line 113
    .line 114
    invoke-virtual {v12, v6}, Lz0/q;->c(Z)Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    if-eqz v8, :cond_a

    .line 119
    .line 120
    const/high16 v8, 0x20000

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_a
    const/high16 v8, 0x10000

    .line 124
    .line 125
    :goto_6
    or-int/2addr v3, v8

    .line 126
    :cond_b
    const/high16 v8, 0x180000

    .line 127
    .line 128
    and-int/2addr v8, v0

    .line 129
    move-object/from16 v9, p6

    .line 130
    .line 131
    if-nez v8, :cond_d

    .line 132
    .line 133
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-eqz v8, :cond_c

    .line 138
    .line 139
    const/high16 v8, 0x100000

    .line 140
    .line 141
    goto :goto_7

    .line 142
    :cond_c
    const/high16 v8, 0x80000

    .line 143
    .line 144
    :goto_7
    or-int/2addr v3, v8

    .line 145
    :cond_d
    const/high16 v8, 0xc00000

    .line 146
    .line 147
    and-int/2addr v8, v0

    .line 148
    if-nez v8, :cond_f

    .line 149
    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-eqz v8, :cond_e

    .line 156
    .line 157
    const/high16 v8, 0x800000

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_e
    const/high16 v8, 0x400000

    .line 161
    .line 162
    :goto_8
    or-int/2addr v3, v8

    .line 163
    :cond_f
    const v8, 0x492493

    .line 164
    .line 165
    .line 166
    and-int/2addr v8, v3

    .line 167
    const v13, 0x492492

    .line 168
    .line 169
    .line 170
    const/4 v14, 0x0

    .line 171
    if-eq v8, v13, :cond_10

    .line 172
    .line 173
    move v8, v1

    .line 174
    goto :goto_9

    .line 175
    :cond_10
    move v8, v14

    .line 176
    :goto_9
    and-int/lit8 v13, v3, 0x1

    .line 177
    .line 178
    invoke-virtual {v12, v13, v8}, Lz0/q;->s(IZ)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_15

    .line 183
    .line 184
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 185
    .line 186
    .line 187
    and-int/lit8 v8, v0, 0x1

    .line 188
    .line 189
    if-eqz v8, :cond_12

    .line 190
    .line 191
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    if-eqz v8, :cond_11

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :cond_11
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 199
    .line 200
    .line 201
    :cond_12
    :goto_a
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 202
    .line 203
    .line 204
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 205
    .line 206
    if-eqz v2, :cond_13

    .line 207
    .line 208
    sget v13, Ly0/i;->d:F

    .line 209
    .line 210
    int-to-float v7, v7

    .line 211
    div-float/2addr v13, v7

    .line 212
    const-wide/16 v1, 0x0

    .line 213
    .line 214
    invoke-static {v13, v4, v1, v2, v14}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    new-instance v2, Lw1/l;

    .line 219
    .line 220
    const/4 v7, 0x1

    .line 221
    invoke-direct {v2, v7}, Lw1/l;-><init>(I)V

    .line 222
    .line 223
    .line 224
    move-object/from16 v4, p1

    .line 225
    .line 226
    invoke-static {v4, v1, v2, p0, v6}, LZ/g;->c(Loi/a;Lw0/D3;Lw1/l;Ly1/a;Z)LO0/i;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    goto :goto_b

    .line 231
    :cond_13
    move-object v4, v2

    .line 232
    move-object v1, v8

    .line 233
    :goto_b
    if-eqz v4, :cond_14

    .line 234
    .line 235
    sget-object v2, Lw0/W1;->a:Lm1/o;

    .line 236
    .line 237
    sget-object v8, Lw0/k2;->a:Lw0/k2;

    .line 238
    .line 239
    :cond_14
    invoke-interface {v5, v8}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-interface {v2, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    sget v2, Lw0/c0;->a:F

    .line 248
    .line 249
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    shr-int/lit8 v1, v3, 0xf

    .line 254
    .line 255
    and-int/lit8 v1, v1, 0xe

    .line 256
    .line 257
    shl-int/lit8 v2, v3, 0x3

    .line 258
    .line 259
    and-int/lit8 v2, v2, 0x70

    .line 260
    .line 261
    or-int/2addr v1, v2

    .line 262
    shr-int/lit8 v2, v3, 0x9

    .line 263
    .line 264
    and-int/lit16 v2, v2, 0x1c00

    .line 265
    .line 266
    or-int/2addr v1, v2

    .line 267
    shl-int/lit8 v2, v3, 0x6

    .line 268
    .line 269
    const v3, 0xe000

    .line 270
    .line 271
    .line 272
    and-int/2addr v3, v2

    .line 273
    or-int/2addr v1, v3

    .line 274
    const/high16 v3, 0x70000

    .line 275
    .line 276
    and-int/2addr v2, v3

    .line 277
    or-int v13, v1, v2

    .line 278
    .line 279
    move-object v7, p0

    .line 280
    invoke-static/range {v6 .. v13}, Lw0/c0;->b(ZLy1/a;LO0/i;Lw0/V;LX0/j;LX0/j;Lz0/n;I)V

    .line 281
    .line 282
    .line 283
    goto :goto_c

    .line 284
    :cond_15
    move-object v4, v2

    .line 285
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 286
    .line 287
    .line 288
    :goto_c
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    if-eqz v9, :cond_16

    .line 293
    .line 294
    new-instance v0, Lw0/Z;

    .line 295
    .line 296
    move-object v1, p0

    .line 297
    move-object/from16 v3, p2

    .line 298
    .line 299
    move/from16 v6, p5

    .line 300
    .line 301
    move-object/from16 v7, p6

    .line 302
    .line 303
    move/from16 v8, p8

    .line 304
    .line 305
    move-object v2, v4

    .line 306
    move-object/from16 v4, p3

    .line 307
    .line 308
    invoke-direct/range {v0 .. v8}, Lw0/Z;-><init>(Ly1/a;Loi/a;LX0/j;LX0/j;LO0/i;ZLw0/V;I)V

    .line 309
    .line 310
    .line 311
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 312
    .line 313
    :cond_16
    return-void
.end method
