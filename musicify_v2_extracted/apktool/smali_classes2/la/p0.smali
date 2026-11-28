.class public final Lla/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Lla/p0;->a:F

    .line 4
    .line 5
    return-void
.end method

.method public static final a(Lla/v0;JLO0/i;ZFLoi/r;Lz0/n;II)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lla/v0;",
            "J",
            "LO0/i;",
            "ZF",
            "Loi/r<",
            "-",
            "Lmh/w;",
            "-",
            "Lla/c;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const-string v0, "headerInfo"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x334d5ce8    # -9.365728E7f

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p7

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v9

    .line 19
    and-int/lit8 v0, v8, 0x6

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x2

    .line 32
    :goto_0
    or-int/2addr v0, v8

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v0, v8

    .line 35
    :goto_1
    and-int/lit8 v2, v8, 0x30

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v9, p1, p2}, Lz0/q;->f(J)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    const/16 v5, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v5, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v5

    .line 51
    :cond_3
    and-int/lit16 v5, v8, 0x180

    .line 52
    .line 53
    if-nez v5, :cond_5

    .line 54
    .line 55
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_4

    .line 60
    .line 61
    const/16 v5, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v5, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v5

    .line 67
    :cond_5
    and-int/lit8 v5, p9, 0x8

    .line 68
    .line 69
    if-eqz v5, :cond_7

    .line 70
    .line 71
    or-int/lit16 v0, v0, 0xc00

    .line 72
    .line 73
    :cond_6
    move/from16 v6, p4

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_7
    and-int/lit16 v6, v8, 0xc00

    .line 77
    .line 78
    if-nez v6, :cond_6

    .line 79
    .line 80
    move/from16 v6, p4

    .line 81
    .line 82
    invoke-virtual {v9, v6}, Lz0/q;->c(Z)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_8

    .line 87
    .line 88
    const/16 v7, 0x800

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_8
    const/16 v7, 0x400

    .line 92
    .line 93
    :goto_4
    or-int/2addr v0, v7

    .line 94
    :goto_5
    and-int/lit16 v7, v8, 0x6000

    .line 95
    .line 96
    if-nez v7, :cond_a

    .line 97
    .line 98
    move/from16 v7, p5

    .line 99
    .line 100
    invoke-virtual {v9, v7}, Lz0/q;->d(F)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_9

    .line 105
    .line 106
    const/16 v10, 0x4000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_9
    const/16 v10, 0x2000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v0, v10

    .line 112
    goto :goto_7

    .line 113
    :cond_a
    move/from16 v7, p5

    .line 114
    .line 115
    :goto_7
    and-int/lit8 v10, p9, 0x20

    .line 116
    .line 117
    const/high16 v11, 0x30000

    .line 118
    .line 119
    if-eqz v10, :cond_c

    .line 120
    .line 121
    or-int/2addr v0, v11

    .line 122
    :cond_b
    move-object/from16 v11, p6

    .line 123
    .line 124
    goto :goto_9

    .line 125
    :cond_c
    and-int/2addr v11, v8

    .line 126
    if-nez v11, :cond_b

    .line 127
    .line 128
    move-object/from16 v11, p6

    .line 129
    .line 130
    invoke-virtual {v9, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    if-eqz v12, :cond_d

    .line 135
    .line 136
    const/high16 v12, 0x20000

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_d
    const/high16 v12, 0x10000

    .line 140
    .line 141
    :goto_8
    or-int/2addr v0, v12

    .line 142
    :goto_9
    const v12, 0x12493

    .line 143
    .line 144
    .line 145
    and-int/2addr v0, v12

    .line 146
    const v12, 0x12492

    .line 147
    .line 148
    .line 149
    if-ne v0, v12, :cond_f

    .line 150
    .line 151
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-nez v0, :cond_e

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_e
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    move v5, v6

    .line 162
    move-object v7, v11

    .line 163
    move-object v11, v4

    .line 164
    move-object v4, v9

    .line 165
    goto/16 :goto_f

    .line 166
    .line 167
    :cond_f
    :goto_a
    const/4 v0, 0x0

    .line 168
    if-eqz v5, :cond_10

    .line 169
    .line 170
    move v5, v0

    .line 171
    goto :goto_b

    .line 172
    :cond_10
    move v5, v6

    .line 173
    :goto_b
    if-eqz v10, :cond_11

    .line 174
    .line 175
    sget-object v6, Lla/H1;->a:LH0/h;

    .line 176
    .line 177
    goto :goto_c

    .line 178
    :cond_11
    move-object v6, v11

    .line 179
    :goto_c
    const/4 v10, 0x1

    .line 180
    iget-object v11, p0, Lla/v0;->b:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v11, :cond_13

    .line 183
    .line 184
    invoke-static {v11}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v11, :cond_12

    .line 189
    .line 190
    goto :goto_d

    .line 191
    :cond_12
    move v11, v0

    .line 192
    goto :goto_e

    .line 193
    :cond_13
    :goto_d
    move v11, v10

    .line 194
    :goto_e
    xor-int/lit8 v2, v11, 0x1

    .line 195
    .line 196
    iget-object v3, p0, Lla/v0;->d:Ljava/lang/String;

    .line 197
    .line 198
    if-eqz v3, :cond_14

    .line 199
    .line 200
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_15

    .line 205
    .line 206
    :cond_14
    move v0, v10

    .line 207
    :cond_15
    xor-int/lit8 v3, v0, 0x1

    .line 208
    .line 209
    if-eqz v11, :cond_16

    .line 210
    .line 211
    if-eqz v0, :cond_16

    .line 212
    .line 213
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 214
    .line 215
    .line 216
    move-result-object v10

    .line 217
    if-eqz v10, :cond_17

    .line 218
    .line 219
    new-instance v0, Lla/h0;

    .line 220
    .line 221
    move v1, v7

    .line 222
    move-object v7, v6

    .line 223
    move v6, v1

    .line 224
    move-object v1, p0

    .line 225
    move-wide v2, p1

    .line 226
    move/from16 v9, p9

    .line 227
    .line 228
    invoke-direct/range {v0 .. v9}, Lla/h0;-><init>(Lla/v0;JLO0/i;ZFLoi/r;II)V

    .line 229
    .line 230
    .line 231
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 232
    .line 233
    return-void

    .line 234
    :cond_16
    move-object v11, v4

    .line 235
    move v7, v5

    .line 236
    move-object v8, v6

    .line 237
    const/high16 v0, 0x3f800000    # 1.0f

    .line 238
    .line 239
    invoke-static {v11, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    sget-object v1, LO0/c$a;->j:LO0/e$b;

    .line 244
    .line 245
    invoke-static {v0, v1, v10}, LS/f1;->u(LO0/i;LO0/c$c;Z)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v12

    .line 249
    new-instance v0, Lla/p0$a;

    .line 250
    .line 251
    move-object v1, p0

    .line 252
    move-wide v5, p1

    .line 253
    move/from16 v4, p5

    .line 254
    .line 255
    invoke-direct/range {v0 .. v8}, Lla/p0$a;-><init>(Lla/v0;ZZFJZLoi/r;)V

    .line 256
    .line 257
    .line 258
    const v1, 0x1d408eee

    .line 259
    .line 260
    .line 261
    invoke-static {v1, v10, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    const/4 v6, 0x6

    .line 266
    const/4 v2, 0x0

    .line 267
    const/16 v5, 0xc00

    .line 268
    .line 269
    move-object v4, v9

    .line 270
    move-object v1, v12

    .line 271
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 272
    .line 273
    .line 274
    move v5, v7

    .line 275
    move-object v7, v8

    .line 276
    :goto_f
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    if-eqz v10, :cond_17

    .line 281
    .line 282
    new-instance v0, Lla/i0;

    .line 283
    .line 284
    move-object v1, p0

    .line 285
    move-wide v2, p1

    .line 286
    move/from16 v6, p5

    .line 287
    .line 288
    move/from16 v8, p8

    .line 289
    .line 290
    move/from16 v9, p9

    .line 291
    .line 292
    move-object v4, v11

    .line 293
    invoke-direct/range {v0 .. v9}, Lla/i0;-><init>(Lla/v0;JLO0/i;ZFLoi/r;II)V

    .line 294
    .line 295
    .line 296
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 297
    .line 298
    :cond_17
    return-void
.end method

.method public static final b(Lmh/w;Lla/c;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "hazeState"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "geometry"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v3, 0x7a12668e

    .line 18
    .line 19
    .line 20
    move-object/from16 v4, p2

    .line 21
    .line 22
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    and-int/lit8 v4, v2, 0x6

    .line 27
    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v2

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v2

    .line 42
    :goto_1
    and-int/lit8 v6, v2, 0x30

    .line 43
    .line 44
    if-nez v6, :cond_3

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    const/16 v6, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v6, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v4, v6

    .line 58
    :cond_3
    and-int/lit8 v4, v4, 0x13

    .line 59
    .line 60
    const/16 v6, 0x12

    .line 61
    .line 62
    if-ne v4, v6, :cond_5

    .line 63
    .line 64
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_4

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_a

    .line 75
    .line 76
    :cond_5
    :goto_3
    invoke-static {v3}, LRb/I;->e(Lz0/n;)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_13

    .line 87
    .line 88
    new-instance v4, Lla/g0;

    .line 89
    .line 90
    invoke-direct {v4, v0, v1, v2}, Lla/g0;-><init>(Lmh/w;Lla/c;I)V

    .line 91
    .line 92
    .line 93
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 94
    .line 95
    return-void

    .line 96
    :cond_6
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 97
    .line 98
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, LO1/c;

    .line 103
    .line 104
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 105
    .line 106
    invoke-virtual {v3, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Landroid/content/res/Configuration;

    .line 111
    .line 112
    iget v6, v6, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 113
    .line 114
    int-to-float v6, v6

    .line 115
    iget v7, v1, Lla/c;->a:F

    .line 116
    .line 117
    const/high16 v8, 0x40000000    # 2.0f

    .line 118
    .line 119
    mul-float v9, v7, v8

    .line 120
    .line 121
    invoke-interface {v4, v9}, LO1/c;->A1(F)F

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    iget v11, v1, Lla/c;->c:F

    .line 126
    .line 127
    invoke-interface {v4, v11}, LO1/c;->A1(F)F

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    const v13, 0x3ecccccd    # 0.4f

    .line 132
    .line 133
    .line 134
    mul-float/2addr v10, v13

    .line 135
    div-float/2addr v12, v8

    .line 136
    div-float/2addr v12, v8

    .line 137
    mul-float/2addr v10, v10

    .line 138
    mul-float/2addr v12, v12

    .line 139
    sub-float/2addr v10, v12

    .line 140
    const/4 v12, 0x0

    .line 141
    cmpl-float v13, v10, v12

    .line 142
    .line 143
    if-lez v13, :cond_7

    .line 144
    .line 145
    float-to-double v13, v10

    .line 146
    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    .line 147
    .line 148
    .line 149
    move-result-wide v13

    .line 150
    double-to-float v10, v13

    .line 151
    goto :goto_4

    .line 152
    :cond_7
    move v10, v12

    .line 153
    :goto_4
    invoke-interface {v4, v10}, LO1/c;->r1(F)F

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    new-instance v13, LO1/f;

    .line 158
    .line 159
    invoke-direct {v13, v6}, LO1/f;-><init>(F)V

    .line 160
    .line 161
    .line 162
    sget v14, Lla/b;->b:F

    .line 163
    .line 164
    iget v15, v1, Lla/c;->d:F

    .line 165
    .line 166
    add-float/2addr v14, v15

    .line 167
    move/from16 p2, v8

    .line 168
    .line 169
    new-instance v8, LO1/f;

    .line 170
    .line 171
    invoke-direct {v8, v14}, LO1/f;-><init>(F)V

    .line 172
    .line 173
    .line 174
    invoke-static {v13, v8}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    check-cast v8, LO1/f;

    .line 179
    .line 180
    iget v8, v8, LO1/f;->a:F

    .line 181
    .line 182
    sub-float/2addr v8, v10

    .line 183
    new-instance v13, LO1/f;

    .line 184
    .line 185
    invoke-direct {v13, v8}, LO1/f;-><init>(F)V

    .line 186
    .line 187
    .line 188
    const/4 v8, 0x0

    .line 189
    int-to-float v14, v8

    .line 190
    new-instance v5, LO1/f;

    .line 191
    .line 192
    invoke-direct {v5, v14}, LO1/f;-><init>(F)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v13, v5}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 196
    .line 197
    .line 198
    move-result v16

    .line 199
    if-gez v16, :cond_8

    .line 200
    .line 201
    move-object v13, v5

    .line 202
    :cond_8
    iget v5, v13, LO1/f;->a:F

    .line 203
    .line 204
    invoke-static {v5, v14}, LO1/f;->a(FF)I

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-gtz v13, :cond_9

    .line 209
    .line 210
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    if-eqz v3, :cond_13

    .line 215
    .line 216
    new-instance v4, Lla/r;

    .line 217
    .line 218
    const/4 v5, 0x1

    .line 219
    invoke-direct {v4, v2, v5, v0, v1}, Lla/r;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 223
    .line 224
    return-void

    .line 225
    :cond_9
    new-instance v13, LO1/f;

    .line 226
    .line 227
    invoke-direct {v13, v15}, LO1/f;-><init>(F)V

    .line 228
    .line 229
    .line 230
    new-instance v14, LO1/f;

    .line 231
    .line 232
    invoke-direct {v14, v6}, LO1/f;-><init>(F)V

    .line 233
    .line 234
    .line 235
    new-instance v6, LO1/f;

    .line 236
    .line 237
    iget v15, v1, Lla/c;->e:F

    .line 238
    .line 239
    invoke-direct {v6, v15}, LO1/f;-><init>(F)V

    .line 240
    .line 241
    .line 242
    invoke-static {v14, v6}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    invoke-static {v13, v6}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    check-cast v6, LO1/f;

    .line 251
    .line 252
    const v13, 0x334dd95c

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3, v13}, Lz0/q;->P(I)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v13

    .line 262
    invoke-virtual {v3, v7}, Lz0/q;->d(F)Z

    .line 263
    .line 264
    .line 265
    move-result v14

    .line 266
    or-int/2addr v13, v14

    .line 267
    invoke-virtual {v3, v10}, Lz0/q;->d(F)Z

    .line 268
    .line 269
    .line 270
    move-result v14

    .line 271
    or-int/2addr v13, v14

    .line 272
    invoke-virtual {v3, v5}, Lz0/q;->d(F)Z

    .line 273
    .line 274
    .line 275
    move-result v14

    .line 276
    or-int/2addr v13, v14

    .line 277
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v14

    .line 281
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 282
    .line 283
    if-nez v13, :cond_b

    .line 284
    .line 285
    if-ne v14, v15, :cond_a

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_a
    move/from16 v16, v12

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_b
    :goto_5
    invoke-interface {v4, v5}, LO1/c;->A1(F)F

    .line 292
    .line 293
    .line 294
    move-result v13

    .line 295
    sget-object v14, Lla/b;->a:Ljava/util/List;

    .line 296
    .line 297
    check-cast v14, Ljava/util/Collection;

    .line 298
    .line 299
    move/from16 v16, v12

    .line 300
    .line 301
    new-array v12, v8, [Lkotlin/Pair;

    .line 302
    .line 303
    invoke-interface {v14, v12}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v12

    .line 307
    check-cast v12, [Lkotlin/Pair;

    .line 308
    .line 309
    array-length v14, v12

    .line 310
    invoke-static {v12, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v12

    .line 314
    check-cast v12, [Lkotlin/Pair;

    .line 315
    .line 316
    cmpl-float v14, v13, v16

    .line 317
    .line 318
    if-lez v14, :cond_c

    .line 319
    .line 320
    invoke-interface {v4, v10}, LO1/c;->A1(F)F

    .line 321
    .line 322
    .line 323
    move-result v8

    .line 324
    neg-float v8, v8

    .line 325
    div-float/2addr v8, v13

    .line 326
    goto :goto_6

    .line 327
    :cond_c
    move/from16 v8, v16

    .line 328
    .line 329
    :goto_6
    if-lez v14, :cond_d

    .line 330
    .line 331
    invoke-interface {v4, v9}, LO1/c;->A1(F)F

    .line 332
    .line 333
    .line 334
    move-result v14

    .line 335
    div-float/2addr v14, v13

    .line 336
    goto :goto_7

    .line 337
    :cond_d
    move/from16 v14, v16

    .line 338
    .line 339
    :goto_7
    invoke-static {v12, v8, v14}, Lla/p0;->e([Lkotlin/Pair;FF)Lla/q0;

    .line 340
    .line 341
    .line 342
    move-result-object v14

    .line 343
    invoke-virtual {v3, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :goto_8
    check-cast v14, LV0/d0;

    .line 347
    .line 348
    const/4 v8, 0x0

    .line 349
    invoke-virtual {v3, v8}, Lz0/q;->Y(Z)V

    .line 350
    .line 351
    .line 352
    const v8, 0x334efb1b

    .line 353
    .line 354
    .line 355
    invoke-virtual {v3, v8}, Lz0/q;->P(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v3, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    iget v6, v6, LO1/f;->a:F

    .line 363
    .line 364
    invoke-virtual {v3, v6}, Lz0/q;->d(F)Z

    .line 365
    .line 366
    .line 367
    move-result v12

    .line 368
    or-int/2addr v8, v12

    .line 369
    invoke-virtual {v3, v7}, Lz0/q;->d(F)Z

    .line 370
    .line 371
    .line 372
    move-result v7

    .line 373
    or-int/2addr v7, v8

    .line 374
    invoke-virtual {v3, v11}, Lz0/q;->d(F)Z

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    or-int/2addr v7, v8

    .line 379
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    if-nez v7, :cond_e

    .line 384
    .line 385
    if-ne v8, v15, :cond_10

    .line 386
    .line 387
    :cond_e
    sget-object v7, Lla/b;->a:Ljava/util/List;

    .line 388
    .line 389
    invoke-interface {v4, v6}, LO1/c;->A1(F)F

    .line 390
    .line 391
    .line 392
    move-result v6

    .line 393
    invoke-interface {v4, v11}, LO1/c;->A1(F)F

    .line 394
    .line 395
    .line 396
    move-result v8

    .line 397
    invoke-interface {v4, v9}, LO1/c;->A1(F)F

    .line 398
    .line 399
    .line 400
    move-result v9

    .line 401
    cmpg-float v11, v9, v16

    .line 402
    .line 403
    if-gtz v11, :cond_f

    .line 404
    .line 405
    move/from16 v6, v16

    .line 406
    .line 407
    goto :goto_9

    .line 408
    :cond_f
    div-float v8, v8, p2

    .line 409
    .line 410
    div-float v8, v8, p2

    .line 411
    .line 412
    mul-float/2addr v6, v6

    .line 413
    mul-float/2addr v8, v8

    .line 414
    add-float/2addr v8, v6

    .line 415
    float-to-double v11, v8

    .line 416
    invoke-static {v11, v12}, Ljava/lang/Math;->sqrt(D)D

    .line 417
    .line 418
    .line 419
    move-result-wide v11

    .line 420
    double-to-float v6, v11

    .line 421
    div-float/2addr v6, v9

    .line 422
    :goto_9
    invoke-static {v6, v7}, Lla/p0;->f(FLjava/util/List;)F

    .line 423
    .line 424
    .line 425
    move-result v6

    .line 426
    const v7, 0x43a99999    # 339.19998f

    .line 427
    .line 428
    .line 429
    mul-float/2addr v6, v7

    .line 430
    invoke-interface {v4, v6}, LO1/c;->A1(F)F

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    invoke-static {v4}, Lla/p0;->g(F)Lmh/p;

    .line 435
    .line 436
    .line 437
    move-result-object v8

    .line 438
    invoke-virtual {v3, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    :cond_10
    check-cast v8, Lmh/p;

    .line 442
    .line 443
    const/4 v4, 0x0

    .line 444
    invoke-virtual {v3, v4}, Lz0/q;->Y(Z)V

    .line 445
    .line 446
    .line 447
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 448
    .line 449
    const/high16 v6, 0x3f800000    # 1.0f

    .line 450
    .line 451
    invoke-static {v4, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 452
    .line 453
    .line 454
    move-result-object v4

    .line 455
    const/4 v6, 0x1

    .line 456
    move/from16 v7, v16

    .line 457
    .line 458
    invoke-static {v4, v7, v10, v6}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 459
    .line 460
    .line 461
    move-result-object v4

    .line 462
    invoke-static {v4, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    const v5, 0x334f7e60

    .line 467
    .line 468
    .line 469
    invoke-virtual {v3, v5}, Lz0/q;->P(I)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v3, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    invoke-virtual {v3, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v6

    .line 480
    or-int/2addr v5, v6

    .line 481
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    if-nez v5, :cond_11

    .line 486
    .line 487
    if-ne v6, v15, :cond_12

    .line 488
    .line 489
    :cond_11
    new-instance v6, LW/u;

    .line 490
    .line 491
    const/4 v5, 0x3

    .line 492
    invoke-direct {v6, v8, v5, v14}, LW/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v3, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    :cond_12
    check-cast v6, Loi/l;

    .line 499
    .line 500
    const/4 v8, 0x0

    .line 501
    invoke-virtual {v3, v8}, Lz0/q;->Y(Z)V

    .line 502
    .line 503
    .line 504
    const/4 v5, 0x0

    .line 505
    const/4 v7, 0x2

    .line 506
    invoke-static {v4, v0, v5, v6, v7}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 507
    .line 508
    .line 509
    move-result-object v4

    .line 510
    invoke-static {v4, v3, v8}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 511
    .line 512
    .line 513
    :goto_a
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 514
    .line 515
    .line 516
    move-result-object v3

    .line 517
    if-eqz v3, :cond_13

    .line 518
    .line 519
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/a;

    .line 520
    .line 521
    const/4 v5, 0x1

    .line 522
    invoke-direct {v4, v2, v5, v0, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/a;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 526
    .line 527
    :cond_13
    return-void
.end method

.method public static final c(Lla/v0;Ljava/lang/String;LSb/R2;Loi/a;Loi/l;FFLm1/k;LO0/i;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p5

    .line 6
    .line 7
    move/from16 v12, p6

    .line 8
    .line 9
    const v3, -0x1a6085b5

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p9

    .line 13
    .line 14
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int v3, p10, v3

    .line 28
    .line 29
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v3, v4

    .line 41
    move-object/from16 v13, p2

    .line 42
    .line 43
    invoke-virtual {v9, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    const/16 v4, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v4, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v3, v4

    .line 55
    move-object/from16 v14, p3

    .line 56
    .line 57
    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_3

    .line 62
    .line 63
    const/16 v4, 0x800

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/16 v4, 0x400

    .line 67
    .line 68
    :goto_3
    or-int/2addr v3, v4

    .line 69
    move-object/from16 v5, p4

    .line 70
    .line 71
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    const/16 v4, 0x4000

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    const/16 v4, 0x2000

    .line 81
    .line 82
    :goto_4
    or-int/2addr v3, v4

    .line 83
    invoke-virtual {v9, v0}, Lz0/q;->d(F)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_5

    .line 88
    .line 89
    const/high16 v4, 0x20000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v4, 0x10000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v3, v4

    .line 95
    invoke-virtual {v9, v12}, Lz0/q;->d(F)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_6

    .line 100
    .line 101
    const/high16 v4, 0x100000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    const/high16 v4, 0x80000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v3, v4

    .line 107
    move-object/from16 v15, p7

    .line 108
    .line 109
    invoke-virtual {v9, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_7

    .line 114
    .line 115
    const/high16 v4, 0x800000

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    const/high16 v4, 0x400000

    .line 119
    .line 120
    :goto_7
    or-int/2addr v3, v4

    .line 121
    move-object/from16 v4, p8

    .line 122
    .line 123
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-eqz v7, :cond_8

    .line 128
    .line 129
    const/high16 v7, 0x4000000

    .line 130
    .line 131
    goto :goto_8

    .line 132
    :cond_8
    const/high16 v7, 0x2000000

    .line 133
    .line 134
    :goto_8
    or-int v16, v3, v7

    .line 135
    .line 136
    const v3, 0x2492493

    .line 137
    .line 138
    .line 139
    and-int v3, v16, v3

    .line 140
    .line 141
    const v7, 0x2492492

    .line 142
    .line 143
    .line 144
    if-ne v3, v7, :cond_a

    .line 145
    .line 146
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-nez v3, :cond_9

    .line 151
    .line 152
    goto :goto_9

    .line 153
    :cond_9
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_c

    .line 157
    .line 158
    :cond_a
    :goto_9
    const v17, 0xe000

    .line 159
    .line 160
    .line 161
    const/4 v3, 0x0

    .line 162
    if-eqz v2, :cond_f

    .line 163
    .line 164
    const v7, -0x1051d4db

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-static {v4}, LKf/f;->g(LO0/i;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 175
    .line 176
    invoke-static {v8, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    iget-wide v10, v9, Lz0/q;->T:J

    .line 181
    .line 182
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-static {v7, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 195
    .line 196
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 200
    .line 201
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 202
    .line 203
    .line 204
    iget-boolean v6, v9, Lz0/q;->S:Z

    .line 205
    .line 206
    if-eqz v6, :cond_b

    .line 207
    .line 208
    invoke-virtual {v9, v3}, Lz0/q;->H(Loi/a;)V

    .line 209
    .line 210
    .line 211
    goto :goto_a

    .line 212
    :cond_b
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 213
    .line 214
    .line 215
    :goto_a
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 216
    .line 217
    invoke-static {v8, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 218
    .line 219
    .line 220
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 221
    .line 222
    invoke-static {v11, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 230
    .line 231
    invoke-static {v9, v3, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 232
    .line 233
    .line 234
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 235
    .line 236
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 237
    .line 238
    .line 239
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 240
    .line 241
    invoke-static {v7, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 245
    .line 246
    invoke-static {v3, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    const/high16 v7, 0x3f800000    # 1.0f

    .line 251
    .line 252
    const/4 v8, 0x1

    .line 253
    invoke-static {v6, v7, v8}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    const v10, -0x5464baf7

    .line 258
    .line 259
    .line 260
    invoke-virtual {v9, v10}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    const/high16 v10, 0x380000

    .line 264
    .line 265
    and-int v11, v16, v10

    .line 266
    .line 267
    const/high16 v7, 0x100000

    .line 268
    .line 269
    if-ne v11, v7, :cond_c

    .line 270
    .line 271
    move v7, v8

    .line 272
    goto :goto_b

    .line 273
    :cond_c
    const/4 v7, 0x0

    .line 274
    :goto_b
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    if-nez v7, :cond_d

    .line 279
    .line 280
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 281
    .line 282
    if-ne v11, v7, :cond_e

    .line 283
    .line 284
    :cond_d
    new-instance v11, Lla/l0;

    .line 285
    .line 286
    invoke-direct {v11, v12}, Lla/l0;-><init>(F)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v9, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_e
    check-cast v11, Loi/l;

    .line 293
    .line 294
    const/4 v7, 0x0

    .line 295
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 296
    .line 297
    .line 298
    invoke-static {v6, v11}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    iget-object v4, v1, Lla/v0;->g:Ljava/lang/String;

    .line 303
    .line 304
    move v11, v7

    .line 305
    sget-object v7, LSb/O1;->PlainTexture:LSb/O1;

    .line 306
    .line 307
    and-int/lit8 v18, v16, 0x70

    .line 308
    .line 309
    const v19, 0x36000

    .line 310
    .line 311
    .line 312
    or-int v18, v18, v19

    .line 313
    .line 314
    shl-int/lit8 v19, v16, 0x6

    .line 315
    .line 316
    and-int v10, v19, v10

    .line 317
    .line 318
    or-int v10, v18, v10

    .line 319
    .line 320
    iget-object v5, v1, Lla/v0;->a:Ljava/lang/String;

    .line 321
    .line 322
    move-object v2, v6

    .line 323
    const-string v6, "EditorialHero"

    .line 324
    .line 325
    move/from16 v18, v11

    .line 326
    .line 327
    const/4 v11, 0x0

    .line 328
    move-object/from16 v8, p4

    .line 329
    .line 330
    move-object v0, v3

    .line 331
    const/high16 v12, 0x3f800000    # 1.0f

    .line 332
    .line 333
    move-object/from16 v3, p1

    .line 334
    .line 335
    invoke-static/range {v2 .. v11}, LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V

    .line 336
    .line 337
    .line 338
    invoke-static {v0, v12}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object v7

    .line 342
    shr-int/lit8 v0, v16, 0x6

    .line 343
    .line 344
    and-int/lit8 v0, v0, 0xe

    .line 345
    .line 346
    or-int/lit16 v0, v0, 0xc00

    .line 347
    .line 348
    shr-int/lit8 v2, v16, 0xf

    .line 349
    .line 350
    and-int/lit16 v2, v2, 0x380

    .line 351
    .line 352
    or-int/2addr v0, v2

    .line 353
    shl-int/lit8 v2, v16, 0x3

    .line 354
    .line 355
    and-int v2, v2, v17

    .line 356
    .line 357
    or-int v10, v0, v2

    .line 358
    .line 359
    iget v5, v1, Lla/v0;->f:I

    .line 360
    .line 361
    move-object v4, v13

    .line 362
    move-object v8, v14

    .line 363
    move-object v6, v15

    .line 364
    invoke-static/range {v4 .. v10}, LSb/V2;->a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V

    .line 365
    .line 366
    .line 367
    const/4 v0, 0x1

    .line 368
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 369
    .line 370
    .line 371
    const/4 v7, 0x0

    .line 372
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    goto :goto_c

    .line 376
    :cond_f
    const v0, -0x10254329

    .line 377
    .line 378
    .line 379
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 380
    .line 381
    .line 382
    iget v5, v1, Lla/v0;->f:I

    .line 383
    .line 384
    shr-int/lit8 v0, v16, 0x6

    .line 385
    .line 386
    and-int/lit8 v0, v0, 0xe

    .line 387
    .line 388
    shr-int/lit8 v2, v16, 0xf

    .line 389
    .line 390
    and-int/lit16 v3, v2, 0x380

    .line 391
    .line 392
    or-int/2addr v0, v3

    .line 393
    and-int/lit16 v2, v2, 0x1c00

    .line 394
    .line 395
    or-int/2addr v0, v2

    .line 396
    shl-int/lit8 v2, v16, 0x3

    .line 397
    .line 398
    and-int v2, v2, v17

    .line 399
    .line 400
    or-int v10, v0, v2

    .line 401
    .line 402
    move-object/from16 v4, p2

    .line 403
    .line 404
    move-object/from16 v8, p3

    .line 405
    .line 406
    move-object/from16 v6, p7

    .line 407
    .line 408
    move-object/from16 v7, p8

    .line 409
    .line 410
    invoke-static/range {v4 .. v10}, LSb/V2;->a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V

    .line 411
    .line 412
    .line 413
    const/4 v7, 0x0

    .line 414
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    :goto_c
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    if-eqz v11, :cond_10

    .line 422
    .line 423
    new-instance v0, Lla/m0;

    .line 424
    .line 425
    move-object/from16 v2, p1

    .line 426
    .line 427
    move-object/from16 v3, p2

    .line 428
    .line 429
    move-object/from16 v4, p3

    .line 430
    .line 431
    move-object/from16 v5, p4

    .line 432
    .line 433
    move/from16 v6, p5

    .line 434
    .line 435
    move/from16 v7, p6

    .line 436
    .line 437
    move-object/from16 v8, p7

    .line 438
    .line 439
    move-object/from16 v9, p8

    .line 440
    .line 441
    move/from16 v10, p10

    .line 442
    .line 443
    invoke-direct/range {v0 .. v10}, Lla/m0;-><init>(Lla/v0;Ljava/lang/String;LSb/R2;Loi/a;Loi/l;FFLm1/k;LO0/i;I)V

    .line 444
    .line 445
    .line 446
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 447
    .line 448
    :cond_10
    return-void
.end method

.method public static final d(LY0/e;FFFLO0/i;Lz0/n;I)V
    .locals 8

    .line 1
    const-string v0, "heroLayer"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x4f13dc1a

    .line 7
    .line 8
    .line 9
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p5

    .line 13
    and-int/lit8 v0, p6, 0x6

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    and-int/lit8 v0, p6, 0x8

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move v0, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x2

    .line 36
    :goto_1
    or-int/2addr v0, p6

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v0, p6

    .line 39
    :goto_2
    and-int/lit8 v2, p6, 0x30

    .line 40
    .line 41
    const/16 v3, 0x20

    .line 42
    .line 43
    if-nez v2, :cond_4

    .line 44
    .line 45
    invoke-virtual {p5, p1}, Lz0/q;->d(F)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    move v2, v3

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    const/16 v2, 0x10

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v2

    .line 56
    :cond_4
    and-int/lit16 v2, p6, 0x180

    .line 57
    .line 58
    const/16 v4, 0x100

    .line 59
    .line 60
    if-nez v2, :cond_6

    .line 61
    .line 62
    invoke-virtual {p5, p2}, Lz0/q;->d(F)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_5

    .line 67
    .line 68
    move v2, v4

    .line 69
    goto :goto_4

    .line 70
    :cond_5
    const/16 v2, 0x80

    .line 71
    .line 72
    :goto_4
    or-int/2addr v0, v2

    .line 73
    :cond_6
    and-int/lit16 v2, p6, 0xc00

    .line 74
    .line 75
    if-nez v2, :cond_8

    .line 76
    .line 77
    invoke-virtual {p5, p3}, Lz0/q;->d(F)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_7

    .line 82
    .line 83
    const/16 v2, 0x800

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_7
    const/16 v2, 0x400

    .line 87
    .line 88
    :goto_5
    or-int/2addr v0, v2

    .line 89
    :cond_8
    and-int/lit16 v2, p6, 0x6000

    .line 90
    .line 91
    if-nez v2, :cond_a

    .line 92
    .line 93
    invoke-virtual {p5, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_9

    .line 98
    .line 99
    const/16 v2, 0x4000

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_9
    const/16 v2, 0x2000

    .line 103
    .line 104
    :goto_6
    or-int/2addr v0, v2

    .line 105
    :cond_a
    and-int/lit16 v2, v0, 0x2493

    .line 106
    .line 107
    const/16 v5, 0x2492

    .line 108
    .line 109
    if-ne v2, v5, :cond_c

    .line 110
    .line 111
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_b

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_b
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    goto :goto_b

    .line 122
    :cond_c
    :goto_7
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 123
    .line 124
    invoke-virtual {p5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, LO1/c;

    .line 129
    .line 130
    const/high16 v5, 0x3f800000    # 1.0f

    .line 131
    .line 132
    invoke-interface {v2, v5}, LO1/c;->r1(F)F

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    neg-float v5, v2

    .line 137
    const/4 v6, 0x0

    .line 138
    const/4 v7, 0x1

    .line 139
    invoke-static {p4, v6, v5, v7}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    add-float/2addr v2, p3

    .line 144
    invoke-static {v5, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {v2}, LKf/f;->g(LO0/i;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    const v5, -0xd7f7f72

    .line 153
    .line 154
    .line 155
    invoke-virtual {p5, v5}, Lz0/q;->P(I)V

    .line 156
    .line 157
    .line 158
    and-int/lit8 v5, v0, 0x70

    .line 159
    .line 160
    const/4 v6, 0x0

    .line 161
    if-ne v5, v3, :cond_d

    .line 162
    .line 163
    move v3, v7

    .line 164
    goto :goto_8

    .line 165
    :cond_d
    move v3, v6

    .line 166
    :goto_8
    and-int/lit16 v5, v0, 0x380

    .line 167
    .line 168
    if-ne v5, v4, :cond_e

    .line 169
    .line 170
    move v4, v7

    .line 171
    goto :goto_9

    .line 172
    :cond_e
    move v4, v6

    .line 173
    :goto_9
    or-int/2addr v3, v4

    .line 174
    and-int/lit8 v4, v0, 0xe

    .line 175
    .line 176
    if-eq v4, v1, :cond_10

    .line 177
    .line 178
    and-int/lit8 v0, v0, 0x8

    .line 179
    .line 180
    if-eqz v0, :cond_f

    .line 181
    .line 182
    invoke-virtual {p5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_f

    .line 187
    .line 188
    goto :goto_a

    .line 189
    :cond_f
    move v7, v6

    .line 190
    :cond_10
    :goto_a
    or-int v0, v3, v7

    .line 191
    .line 192
    invoke-virtual {p5}, Lz0/q;->A()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    if-nez v0, :cond_11

    .line 197
    .line 198
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 199
    .line 200
    if-ne v1, v0, :cond_12

    .line 201
    .line 202
    :cond_11
    new-instance v1, Lla/j0;

    .line 203
    .line 204
    invoke-direct {v1, p1, p2, p0}, Lla/j0;-><init>(FFLY0/e;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    :cond_12
    check-cast v1, Loi/l;

    .line 211
    .line 212
    invoke-virtual {p5, v6}, Lz0/q;->Y(Z)V

    .line 213
    .line 214
    .line 215
    invoke-static {v2, v1}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {v0, p5, v6}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 220
    .line 221
    .line 222
    :goto_b
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 223
    .line 224
    .line 225
    move-result-object p5

    .line 226
    if-eqz p5, :cond_13

    .line 227
    .line 228
    new-instance v0, Lla/k0;

    .line 229
    .line 230
    move-object v1, p0

    .line 231
    move v2, p1

    .line 232
    move v3, p2

    .line 233
    move v4, p3

    .line 234
    move-object v5, p4

    .line 235
    move v6, p6

    .line 236
    invoke-direct/range {v0 .. v6}, Lla/k0;-><init>(LY0/e;FFFLO0/i;I)V

    .line 237
    .line 238
    .line 239
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 240
    .line 241
    :cond_13
    return-void
.end method

.method public static final e([Lkotlin/Pair;FF)Lla/q0;
    .locals 7

    .line 1
    const-string v0, "colorStops"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    array-length v1, p0

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    if-ge v3, v1, :cond_0

    .line 16
    .line 17
    aget-object v4, p0, v3

    .line 18
    .line 19
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    array-length v3, p0

    .line 42
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    array-length v3, p0

    .line 46
    :goto_1
    if-ge v2, v3, :cond_1

    .line 47
    .line 48
    aget-object v4, p0, v2

    .line 49
    .line 50
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, LV0/y;

    .line 55
    .line 56
    iget-wide v4, v4, LV0/y;->a:J

    .line 57
    .line 58
    new-instance v6, LV0/y;

    .line 59
    .line 60
    invoke-direct {v6, v4, v5}, LV0/y;-><init>(J)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance p0, Lla/q0;

    .line 70
    .line 71
    invoke-direct {p0, p1, p2, v1, v0}, Lla/q0;-><init>(FFLjava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method

.method public static final f(FLjava/util/List;)F
    .locals 7

    .line 1
    const-string v0, "stops"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lkotlin/Pair;

    .line 11
    .line 12
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    cmpg-float v1, p0, v1

    .line 23
    .line 24
    if-gtz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, LV0/y;

    .line 31
    .line 32
    iget-wide p0, p0, LV0/y;->a:J

    .line 33
    .line 34
    invoke-static {p0, p1}, LV0/y;->d(J)F

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x1

    .line 44
    move v2, v1

    .line 45
    :goto_0
    if-ge v2, v0, :cond_3

    .line 46
    .line 47
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lkotlin/Pair;

    .line 52
    .line 53
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, LV0/y;

    .line 68
    .line 69
    iget-wide v5, v3, LV0/y;->a:J

    .line 70
    .line 71
    cmpl-float v3, p0, v4

    .line 72
    .line 73
    if-gtz v3, :cond_2

    .line 74
    .line 75
    sub-int/2addr v2, v1

    .line 76
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lkotlin/Pair;

    .line 81
    .line 82
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, LV0/y;

    .line 97
    .line 98
    iget-wide v1, p1, LV0/y;->a:J

    .line 99
    .line 100
    sub-float/2addr v4, v0

    .line 101
    const/4 p1, 0x0

    .line 102
    cmpg-float p1, v4, p1

    .line 103
    .line 104
    if-gtz p1, :cond_1

    .line 105
    .line 106
    invoke-static {v5, v6}, LV0/y;->d(J)F

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    return p0

    .line 111
    :cond_1
    invoke-static {v1, v2}, LV0/y;->d(J)F

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    invoke-static {v5, v6}, LV0/y;->d(J)F

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    invoke-static {v1, v2}, LV0/y;->d(J)F

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    sub-float/2addr v3, v1

    .line 124
    sub-float/2addr p0, v0

    .line 125
    div-float/2addr p0, v4

    .line 126
    mul-float/2addr p0, v3

    .line 127
    add-float/2addr p0, p1

    .line 128
    return p0

    .line 129
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_3
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast p0, Lkotlin/Pair;

    .line 137
    .line 138
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, LV0/y;

    .line 143
    .line 144
    iget-wide p0, p0, LV0/y;->a:J

    .line 145
    .line 146
    invoke-static {p0, p1}, LV0/y;->d(J)F

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    return p0
.end method

.method public static final g(F)Lmh/p;
    .locals 2

    .line 1
    const/high16 v0, 0x43160000    # 150.0f

    .line 2
    .line 3
    cmpg-float v1, p0, v0

    .line 4
    .line 5
    if-gtz v1, :cond_0

    .line 6
    .line 7
    sget-object p0, Lmh/p$c;->a:Lmh/p$c;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    div-float/2addr v0, p0

    .line 11
    const/high16 p0, 0x3f000000    # 0.5f

    .line 12
    .line 13
    cmpg-float v1, v0, p0

    .line 14
    .line 15
    if-gez v1, :cond_1

    .line 16
    .line 17
    move v0, p0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    cmpl-float p0, v0, p0

    .line 20
    .line 21
    if-lez p0, :cond_2

    .line 22
    .line 23
    const/high16 p0, 0x3f800000    # 1.0f

    .line 24
    .line 25
    cmpg-float p0, v0, p0

    .line 26
    .line 27
    if-gtz p0, :cond_2

    .line 28
    .line 29
    new-instance p0, Lmh/p$b;

    .line 30
    .line 31
    invoke-direct {p0, v0}, Lmh/p$b;-><init>(F)V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string v0, "scale needs to be in the range 0 < x <= 1f"

    .line 38
    .line 39
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static final h(FFLz0/n;)F
    .locals 2

    .line 1
    const v0, -0x30e501ad

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    int-to-float v0, v0

    .line 9
    invoke-static {p1, v0}, LO1/f;->a(FF)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p2}, Lz0/n;->J()V

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :cond_0
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 20
    .line 21
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LO1/c;

    .line 26
    .line 27
    const/high16 v1, 0x45800000    # 4096.0f

    .line 28
    .line 29
    invoke-interface {v0, v1}, LO1/c;->r1(F)F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    div-float/2addr v0, p1

    .line 34
    const/high16 p1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    cmpg-float v1, v0, p1

    .line 37
    .line 38
    if-gez v1, :cond_1

    .line 39
    .line 40
    move v0, p1

    .line 41
    :cond_1
    cmpl-float p1, p0, v0

    .line 42
    .line 43
    if-lez p1, :cond_2

    .line 44
    .line 45
    move p0, v0

    .line 46
    :cond_2
    invoke-interface {p2}, Lz0/n;->J()V

    .line 47
    .line 48
    .line 49
    return p0
.end method

.method public static final i(FF)F
    .locals 2

    .line 1
    sub-float v0, p1, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v1, v0, v1

    .line 5
    .line 6
    if-gtz v1, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    sget p1, Lla/p0;->a:F

    .line 10
    .line 11
    div-float/2addr v0, p1

    .line 12
    float-to-double v0, v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    double-to-float v0, v0

    .line 18
    mul-float/2addr v0, p1

    .line 19
    add-float/2addr v0, p0

    .line 20
    return v0
.end method

.method public static final j(FJFZZFLz0/n;II)Lla/D1;
    .locals 28

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    move/from16 v2, p3

    .line 4
    .line 5
    move-object/from16 v11, p7

    .line 6
    .line 7
    const v3, -0x1a1412bd

    .line 8
    .line 9
    .line 10
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    and-int/lit8 v3, p9, 0x4

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v6, v4

    .line 21
    :goto_0
    and-int/lit8 v3, p9, 0x10

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    :goto_1
    move/from16 v3, p0

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    move/from16 v8, p4

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :goto_2
    invoke-static {v3, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v2, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    invoke-static/range {p6 .. p7}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 45
    .line 46
    invoke-interface {v11, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    move-object v13, v5

    .line 51
    check-cast v13, LO1/c;

    .line 52
    .line 53
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 54
    .line 55
    invoke-interface {v11, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    check-cast v5, Landroid/content/res/Resources;

    .line 60
    .line 61
    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 62
    .line 63
    invoke-interface {v11, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    check-cast v7, Landroid/content/res/Configuration;

    .line 68
    .line 69
    const v9, 0x52a5e7cc

    .line 70
    .line 71
    .line 72
    invoke-interface {v11, v9}, Lz0/n;->P(I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    or-int/2addr v7, v9

    .line 84
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-nez v7, :cond_2

    .line 91
    .line 92
    if-ne v9, v14, :cond_3

    .line 93
    .line 94
    :cond_2
    const v7, 0x7f0701b4

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-interface {v11, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    check-cast v9, Ljava/lang/Number;

    .line 109
    .line 110
    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    invoke-interface {v11}, Lz0/n;->J()V

    .line 115
    .line 116
    .line 117
    const/4 v15, 0x0

    .line 118
    cmpl-float v7, v3, v15

    .line 119
    .line 120
    const/high16 v9, 0x3f800000    # 1.0f

    .line 121
    .line 122
    if-lez v7, :cond_4

    .line 123
    .line 124
    sub-float v5, v3, v5

    .line 125
    .line 126
    div-float/2addr v5, v3

    .line 127
    invoke-static {v5, v15, v9}, Lui/j;->g(FFF)F

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    goto :goto_3

    .line 132
    :cond_4
    move v5, v15

    .line 133
    :goto_3
    sget v7, Lla/E1;->a:F

    .line 134
    .line 135
    invoke-interface {v13, v7}, LO1/c;->A1(F)F

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    move/from16 v16, v9

    .line 140
    .line 141
    move v9, v6

    .line 142
    move v6, v7

    .line 143
    move/from16 v7, p5

    .line 144
    .line 145
    invoke-static/range {v3 .. v10}, Lla/p0;->k(FFFFZZZF)Lla/C1;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    move/from16 v27, v9

    .line 150
    .line 151
    move v9, v6

    .line 152
    move/from16 v6, v27

    .line 153
    .line 154
    move/from16 p0, v15

    .line 155
    .line 156
    const v15, 0x52a747ef

    .line 157
    .line 158
    .line 159
    invoke-interface {v11, v15}, Lz0/n;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v11, v7}, Lz0/n;->c(Z)Z

    .line 163
    .line 164
    .line 165
    move-result v15

    .line 166
    iget v12, v10, Lla/C1;->a:F

    .line 167
    .line 168
    invoke-interface {v11, v12}, Lz0/n;->d(F)Z

    .line 169
    .line 170
    .line 171
    move-result v17

    .line 172
    or-int v15, v15, v17

    .line 173
    .line 174
    move/from16 p4, v3

    .line 175
    .line 176
    iget v3, v10, Lla/C1;->b:F

    .line 177
    .line 178
    invoke-interface {v11, v3}, Lz0/n;->d(F)Z

    .line 179
    .line 180
    .line 181
    move-result v17

    .line 182
    or-int v15, v15, v17

    .line 183
    .line 184
    invoke-interface {v11, v0, v1}, Lz0/n;->f(J)Z

    .line 185
    .line 186
    .line 187
    move-result v17

    .line 188
    or-int v15, v15, v17

    .line 189
    .line 190
    move/from16 v17, v3

    .line 191
    .line 192
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    if-nez v15, :cond_6

    .line 197
    .line 198
    if-ne v3, v14, :cond_5

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_5
    move/from16 p9, v4

    .line 202
    .line 203
    move/from16 v18, v5

    .line 204
    .line 205
    move/from16 v20, v6

    .line 206
    .line 207
    goto/16 :goto_7

    .line 208
    .line 209
    :cond_6
    :goto_4
    if-eqz v7, :cond_8

    .line 210
    .line 211
    move/from16 p9, v4

    .line 212
    .line 213
    sget-wide v3, LV0/y;->h:J

    .line 214
    .line 215
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 216
    .line 217
    .line 218
    move-result v15

    .line 219
    move/from16 v18, v5

    .line 220
    .line 221
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    invoke-static {v15, v5}, Lq8/T1;->d(II)[I

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    sub-float v15, v17, v12

    .line 230
    .line 231
    move-object/from16 v19, v5

    .line 232
    .line 233
    new-instance v5, Lci/b;

    .line 234
    .line 235
    move/from16 v20, v6

    .line 236
    .line 237
    const/16 v6, 0x15

    .line 238
    .line 239
    invoke-direct {v5, v6}, Lci/b;-><init>(I)V

    .line 240
    .line 241
    .line 242
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    new-instance v7, LV0/y;

    .line 247
    .line 248
    invoke-direct {v7, v3, v4}, LV0/y;-><init>(J)V

    .line 249
    .line 250
    .line 251
    new-instance v3, Lkotlin/Pair;

    .line 252
    .line 253
    invoke-direct {v3, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v5, v3}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    const/4 v3, 0x0

    .line 260
    const/4 v4, 0x0

    .line 261
    :goto_5
    const/16 v6, 0x14

    .line 262
    .line 263
    if-ge v3, v6, :cond_7

    .line 264
    .line 265
    aget v6, v19, v3

    .line 266
    .line 267
    add-int/lit8 v7, v4, 0x1

    .line 268
    .line 269
    invoke-static {v6}, LF3/m;->c(I)J

    .line 270
    .line 271
    .line 272
    move-result-wide v21

    .line 273
    invoke-static/range {v21 .. v22}, LV0/y;->d(J)F

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    invoke-static {v0, v1}, LV0/y;->d(J)F

    .line 278
    .line 279
    .line 280
    move-result v17

    .line 281
    mul-float v6, v6, v17

    .line 282
    .line 283
    int-to-float v4, v4

    .line 284
    move/from16 v17, v3

    .line 285
    .line 286
    const/16 v3, 0x13

    .line 287
    .line 288
    int-to-float v3, v3

    .line 289
    div-float/2addr v4, v3

    .line 290
    mul-float/2addr v4, v15

    .line 291
    add-float/2addr v4, v12

    .line 292
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    move v4, v7

    .line 297
    invoke-static {v0, v1, v6}, LV0/y;->b(JF)J

    .line 298
    .line 299
    .line 300
    move-result-wide v6

    .line 301
    move/from16 v21, v4

    .line 302
    .line 303
    new-instance v4, LV0/y;

    .line 304
    .line 305
    invoke-direct {v4, v6, v7}, LV0/y;-><init>(J)V

    .line 306
    .line 307
    .line 308
    new-instance v6, Lkotlin/Pair;

    .line 309
    .line 310
    invoke-direct {v6, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v5, v6}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    add-int/lit8 v3, v17, 0x1

    .line 317
    .line 318
    move/from16 v4, v21

    .line 319
    .line 320
    goto :goto_5

    .line 321
    :cond_7
    invoke-static {v5}, LBd/c;->d(Lci/b;)Lci/b;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    const/4 v4, 0x0

    .line 326
    new-array v4, v4, [Lkotlin/Pair;

    .line 327
    .line 328
    invoke-virtual {v3, v4}, Lci/b;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    check-cast v3, [Lkotlin/Pair;

    .line 333
    .line 334
    goto :goto_6

    .line 335
    :cond_8
    move/from16 p9, v4

    .line 336
    .line 337
    move/from16 v18, v5

    .line 338
    .line 339
    move/from16 v20, v6

    .line 340
    .line 341
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    sget-wide v4, LV0/y;->h:J

    .line 346
    .line 347
    new-instance v6, LV0/y;

    .line 348
    .line 349
    invoke-direct {v6, v4, v5}, LV0/y;-><init>(J)V

    .line 350
    .line 351
    .line 352
    new-instance v7, Lkotlin/Pair;

    .line 353
    .line 354
    invoke-direct {v7, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    new-instance v6, LV0/y;

    .line 362
    .line 363
    invoke-direct {v6, v4, v5}, LV0/y;-><init>(J)V

    .line 364
    .line 365
    .line 366
    new-instance v4, Lkotlin/Pair;

    .line 367
    .line 368
    invoke-direct {v4, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    new-instance v5, LV0/y;

    .line 376
    .line 377
    invoke-direct {v5, v0, v1}, LV0/y;-><init>(J)V

    .line 378
    .line 379
    .line 380
    new-instance v6, Lkotlin/Pair;

    .line 381
    .line 382
    invoke-direct {v6, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    new-instance v5, LV0/y;

    .line 390
    .line 391
    invoke-direct {v5, v0, v1}, LV0/y;-><init>(J)V

    .line 392
    .line 393
    .line 394
    new-instance v12, Lkotlin/Pair;

    .line 395
    .line 396
    invoke-direct {v12, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    filled-new-array {v7, v4, v6, v12}, [Lkotlin/Pair;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    :goto_6
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    :goto_7
    check-cast v3, [Lkotlin/Pair;

    .line 407
    .line 408
    invoke-interface {v11}, Lz0/n;->J()V

    .line 409
    .line 410
    .line 411
    const v4, 0x52a7916b

    .line 412
    .line 413
    .line 414
    invoke-interface {v11, v4}, Lz0/n;->P(I)V

    .line 415
    .line 416
    .line 417
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v4

    .line 421
    iget v5, v10, Lla/C1;->c:F

    .line 422
    .line 423
    invoke-interface {v11, v5}, Lz0/n;->d(F)Z

    .line 424
    .line 425
    .line 426
    move-result v6

    .line 427
    or-int/2addr v4, v6

    .line 428
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    if-nez v4, :cond_9

    .line 433
    .line 434
    if-ne v6, v14, :cond_a

    .line 435
    .line 436
    :cond_9
    array-length v4, v3

    .line 437
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    move-object/from16 v21, v3

    .line 442
    .line 443
    check-cast v21, [Lkotlin/Pair;

    .line 444
    .line 445
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    int-to-long v3, v3

    .line 450
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    int-to-long v6, v6

    .line 455
    const/16 v10, 0x20

    .line 456
    .line 457
    shl-long/2addr v3, v10

    .line 458
    const-wide v22, 0xffffffffL

    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    and-long v6, v6, v22

    .line 464
    .line 465
    or-long/2addr v3, v6

    .line 466
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    int-to-long v6, v6

    .line 471
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 472
    .line 473
    .line 474
    move-result v5

    .line 475
    move/from16 p0, v10

    .line 476
    .line 477
    int-to-long v10, v5

    .line 478
    shl-long v5, v6, p0

    .line 479
    .line 480
    and-long v10, v10, v22

    .line 481
    .line 482
    or-long v24, v5, v10

    .line 483
    .line 484
    const/16 v26, 0x8

    .line 485
    .line 486
    move-wide/from16 v22, v3

    .line 487
    .line 488
    invoke-static/range {v21 .. v26}, LV0/v$a;->d([Lkotlin/Pair;JJI)LV0/S;

    .line 489
    .line 490
    .line 491
    move-result-object v6

    .line 492
    move-object/from16 v11, p7

    .line 493
    .line 494
    invoke-interface {v11, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    :cond_a
    move-object v10, v6

    .line 498
    check-cast v10, LV0/v;

    .line 499
    .line 500
    invoke-interface {v11}, Lz0/n;->J()V

    .line 501
    .line 502
    .line 503
    invoke-static {v0, v1}, LV0/y;->d(J)F

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    cmpg-float v0, v0, v16

    .line 508
    .line 509
    if-gez v0, :cond_b

    .line 510
    .line 511
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 512
    .line 513
    goto :goto_8

    .line 514
    :cond_b
    move/from16 v0, p6

    .line 515
    .line 516
    invoke-static {v0, v2}, Lla/p0;->i(FF)F

    .line 517
    .line 518
    .line 519
    move-result v0

    .line 520
    invoke-interface {v13, v0}, LO1/c;->A1(F)F

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    move/from16 v0, p4

    .line 525
    .line 526
    move/from16 v4, p5

    .line 527
    .line 528
    move/from16 v1, p9

    .line 529
    .line 530
    move v5, v8

    .line 531
    move v3, v9

    .line 532
    move/from16 v2, v18

    .line 533
    .line 534
    move/from16 v6, v20

    .line 535
    .line 536
    invoke-static/range {v0 .. v7}, Lla/p0;->k(FFFFZZZF)Lla/C1;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    iget v1, v0, Lla/C1;->b:F

    .line 541
    .line 542
    iget v0, v0, Lla/C1;->c:F

    .line 543
    .line 544
    mul-float/2addr v1, v0

    .line 545
    invoke-interface {v13, v1}, LO1/c;->r1(F)F

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    :goto_8
    const v1, 0x52a82977

    .line 550
    .line 551
    .line 552
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 553
    .line 554
    .line 555
    invoke-interface {v11, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    invoke-interface {v11, v0}, Lz0/n;->d(F)Z

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    or-int/2addr v1, v2

    .line 564
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    if-nez v1, :cond_c

    .line 569
    .line 570
    if-ne v2, v14, :cond_d

    .line 571
    .line 572
    :cond_c
    new-instance v2, Lla/D1;

    .line 573
    .line 574
    invoke-direct {v2, v10, v0}, Lla/D1;-><init>(LV0/v;F)V

    .line 575
    .line 576
    .line 577
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    :cond_d
    check-cast v2, Lla/D1;

    .line 581
    .line 582
    invoke-interface {v11}, Lz0/n;->J()V

    .line 583
    .line 584
    .line 585
    invoke-interface {v11}, Lz0/n;->J()V

    .line 586
    .line 587
    .line 588
    return-object v2
.end method

.method public static final k(FFFFZZZF)Lla/C1;
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    new-instance p0, Lla/C1;

    .line 6
    .line 7
    invoke-direct {p0, p2, v0, p7}, Lla/C1;-><init>(FFF)V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    const p2, 0x3f266666    # 0.65f

    .line 12
    .line 13
    .line 14
    const/high16 p4, 0x40000000    # 2.0f

    .line 15
    .line 16
    const/high16 v1, 0x3e800000    # 0.25f

    .line 17
    .line 18
    if-eqz p5, :cond_1

    .line 19
    .line 20
    new-instance p0, Lla/C1;

    .line 21
    .line 22
    mul-float/2addr p7, p4

    .line 23
    invoke-direct {p0, v1, p2, p7}, Lla/C1;-><init>(FFF)V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    const/4 p5, 0x0

    .line 28
    if-eqz p6, :cond_4

    .line 29
    .line 30
    new-instance p3, Lla/C1;

    .line 31
    .line 32
    mul-float/2addr p0, p4

    .line 33
    cmpg-float p6, p0, p5

    .line 34
    .line 35
    if-lez p6, :cond_3

    .line 36
    .line 37
    cmpg-float p5, p1, p5

    .line 38
    .line 39
    if-gtz p5, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    div-float/2addr p1, p0

    .line 43
    const/high16 p0, 0x3f000000    # 0.5f

    .line 44
    .line 45
    invoke-static {p1, p0, p2}, Lui/j;->g(FFF)F

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    :cond_3
    :goto_0
    mul-float/2addr p7, p4

    .line 50
    invoke-direct {p3, v1, p2, p7}, Lla/C1;-><init>(FFF)V

    .line 51
    .line 52
    .line 53
    return-object p3

    .line 54
    :cond_4
    cmpl-float p2, p0, p5

    .line 55
    .line 56
    if-lez p2, :cond_5

    .line 57
    .line 58
    div-float p0, p7, p0

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    move p0, v0

    .line 62
    :goto_1
    mul-float/2addr p3, p0

    .line 63
    add-float/2addr p3, p7

    .line 64
    new-instance p0, Lla/C1;

    .line 65
    .line 66
    cmpl-float p2, p1, p5

    .line 67
    .line 68
    if-lez p2, :cond_6

    .line 69
    .line 70
    div-float/2addr p3, p1

    .line 71
    invoke-static {p3, v1, v0}, Lui/j;->g(FFF)F

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    goto :goto_2

    .line 76
    :cond_6
    move p2, v1

    .line 77
    :goto_2
    invoke-direct {p0, v1, p2, p1}, Lla/C1;-><init>(FFF)V

    .line 78
    .line 79
    .line 80
    return-object p0
.end method

.method public static final l(LV0/M;F)V
    .locals 6

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LV0/M;->c()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v0, v2

    .line 16
    long-to-int v0, v0

    .line 17
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    cmpl-float v0, v0, v1

    .line 23
    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, LV0/M;->c()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    and-long/2addr v0, v2

    .line 31
    long-to-int v0, v0

    .line 32
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/high16 v1, 0x41800000    # 16.0f

    .line 37
    .line 38
    add-float/2addr v0, v1

    .line 39
    invoke-interface {p0}, LV0/M;->c()J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    and-long v1, v4, v2

    .line 44
    .line 45
    long-to-int v1, v1

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    div-float/2addr v0, v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 53
    .line 54
    :goto_0
    mul-float/2addr p1, v0

    .line 55
    invoke-interface {p0, p1}, LV0/M;->r0(F)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, p1}, LV0/M;->f1(F)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
