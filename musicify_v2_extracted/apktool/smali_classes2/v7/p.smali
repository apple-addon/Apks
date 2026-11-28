.class public final Lv7/p;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Landroid/view/animation/PathInterpolator;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const v1, 0x3f266666    # 0.65f

    .line 4
    .line 5
    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const v3, 0x3efae148    # 0.49f

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v0, v3, v4, v1, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lv7/p;->a:Landroid/view/animation/PathInterpolator;

    .line 16
    .line 17
    return-void
.end method

.method public static final a(LO0/i;Ljava/lang/String;FILV0/y;Lz0/n;I)V
    .locals 17

    .line 1
    move/from16 v6, p6

    .line 2
    .line 3
    const v0, 0x78795cae

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p5

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v14

    .line 12
    and-int/lit8 v0, v6, 0x6

    .line 13
    .line 14
    move-object/from16 v1, p0

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v6

    .line 30
    :goto_1
    and-int/lit8 v2, v6, 0x30

    .line 31
    .line 32
    const/16 v3, 0x20

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    move-object/from16 v2, p1

    .line 37
    .line 38
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    move v4, v3

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v4

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move-object/from16 v2, p1

    .line 51
    .line 52
    :goto_3
    and-int/lit16 v4, v6, 0x180

    .line 53
    .line 54
    move/from16 v9, p2

    .line 55
    .line 56
    if-nez v4, :cond_5

    .line 57
    .line 58
    invoke-virtual {v14, v9}, Lz0/q;->d(F)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    const/16 v4, 0x100

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    const/16 v4, 0x80

    .line 68
    .line 69
    :goto_4
    or-int/2addr v0, v4

    .line 70
    :cond_5
    and-int/lit16 v4, v6, 0xc00

    .line 71
    .line 72
    move/from16 v12, p3

    .line 73
    .line 74
    if-nez v4, :cond_7

    .line 75
    .line 76
    invoke-virtual {v14, v12}, Lz0/q;->e(I)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_6

    .line 81
    .line 82
    const/16 v4, 0x800

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_6
    const/16 v4, 0x400

    .line 86
    .line 87
    :goto_5
    or-int/2addr v0, v4

    .line 88
    :cond_7
    and-int/lit16 v4, v6, 0x6000

    .line 89
    .line 90
    move-object/from16 v11, p4

    .line 91
    .line 92
    if-nez v4, :cond_9

    .line 93
    .line 94
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_8

    .line 99
    .line 100
    const/16 v4, 0x4000

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/16 v4, 0x2000

    .line 104
    .line 105
    :goto_6
    or-int/2addr v0, v4

    .line 106
    :cond_9
    and-int/lit16 v4, v0, 0x2493

    .line 107
    .line 108
    const/16 v5, 0x2492

    .line 109
    .line 110
    if-ne v4, v5, :cond_b

    .line 111
    .line 112
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_a

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_a
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    goto :goto_9

    .line 123
    :cond_b
    :goto_7
    sget-object v10, Lm1/k$a;->b:Lm1/k$a$e;

    .line 124
    .line 125
    const v4, 0x734230c0

    .line 126
    .line 127
    .line 128
    invoke-virtual {v14, v4}, Lz0/q;->P(I)V

    .line 129
    .line 130
    .line 131
    and-int/lit8 v4, v0, 0x70

    .line 132
    .line 133
    const/4 v5, 0x0

    .line 134
    if-ne v4, v3, :cond_c

    .line 135
    .line 136
    const/4 v3, 0x1

    .line 137
    goto :goto_8

    .line 138
    :cond_c
    move v3, v5

    .line 139
    :goto_8
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    if-nez v3, :cond_d

    .line 144
    .line 145
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 146
    .line 147
    if-ne v7, v3, :cond_e

    .line 148
    .line 149
    :cond_d
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/h0;

    .line 150
    .line 151
    const/4 v3, 0x5

    .line 152
    invoke-direct {v7, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/h0;-><init>(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v14, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_e
    move-object v13, v7

    .line 159
    check-cast v13, Loi/l;

    .line 160
    .line 161
    invoke-virtual {v14, v5}, Lz0/q;->Y(Z)V

    .line 162
    .line 163
    .line 164
    and-int/lit8 v3, v0, 0xe

    .line 165
    .line 166
    or-int/lit16 v3, v3, 0xc00

    .line 167
    .line 168
    or-int/2addr v3, v4

    .line 169
    and-int/lit16 v4, v0, 0x380

    .line 170
    .line 171
    or-int/2addr v3, v4

    .line 172
    const v4, 0xe000

    .line 173
    .line 174
    .line 175
    and-int/2addr v4, v0

    .line 176
    or-int/2addr v3, v4

    .line 177
    const/high16 v4, 0x70000

    .line 178
    .line 179
    shl-int/lit8 v0, v0, 0x6

    .line 180
    .line 181
    and-int/2addr v0, v4

    .line 182
    or-int v15, v3, v0

    .line 183
    .line 184
    const/16 v16, 0x0

    .line 185
    .line 186
    move-object v7, v1

    .line 187
    move-object v8, v2

    .line 188
    invoke-static/range {v7 .. v16}, Lv7/p;->b(LO0/i;Ljava/lang/String;FLm1/k;LV0/y;ILoi/l;Lz0/n;II)V

    .line 189
    .line 190
    .line 191
    :goto_9
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    if-eqz v7, :cond_f

    .line 196
    .line 197
    new-instance v0, Lv7/f;

    .line 198
    .line 199
    move-object/from16 v1, p0

    .line 200
    .line 201
    move-object/from16 v2, p1

    .line 202
    .line 203
    move/from16 v3, p2

    .line 204
    .line 205
    move/from16 v4, p3

    .line 206
    .line 207
    move-object/from16 v5, p4

    .line 208
    .line 209
    invoke-direct/range {v0 .. v6}, Lv7/f;-><init>(LO0/i;Ljava/lang/String;FILV0/y;I)V

    .line 210
    .line 211
    .line 212
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 213
    .line 214
    :cond_f
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;FLm1/k;LV0/y;ILoi/l;Lz0/n;II)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "F",
            "Lm1/k;",
            "LV0/y;",
            "I",
            "Loi/l<",
            "-",
            "LY5/b$b$b;",
            "Lkotlin/Unit;",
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
    move-object/from16 v0, p4

    .line 6
    .line 7
    move/from16 v3, p8

    .line 8
    .line 9
    const v4, 0x42ec86a1

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p7

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    and-int/lit8 v4, v3, 0x6

    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v4, 0x2

    .line 31
    :goto_0
    or-int/2addr v4, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v4, v3

    .line 34
    :goto_1
    and-int/lit8 v5, v3, 0x30

    .line 35
    .line 36
    if-nez v5, :cond_3

    .line 37
    .line 38
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    const/16 v5, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v5, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v4, v5

    .line 50
    :cond_3
    and-int/lit16 v5, v3, 0x180

    .line 51
    .line 52
    if-nez v5, :cond_5

    .line 53
    .line 54
    move/from16 v5, p2

    .line 55
    .line 56
    invoke-virtual {v15, v5}, Lz0/q;->d(F)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_4

    .line 61
    .line 62
    const/16 v6, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v6, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v4, v6

    .line 68
    goto :goto_4

    .line 69
    :cond_5
    move/from16 v5, p2

    .line 70
    .line 71
    :goto_4
    and-int/lit8 v6, p9, 0x8

    .line 72
    .line 73
    if-eqz v6, :cond_7

    .line 74
    .line 75
    or-int/lit16 v4, v4, 0xc00

    .line 76
    .line 77
    :cond_6
    move-object/from16 v7, p3

    .line 78
    .line 79
    goto :goto_6

    .line 80
    :cond_7
    and-int/lit16 v7, v3, 0xc00

    .line 81
    .line 82
    if-nez v7, :cond_6

    .line 83
    .line 84
    move-object/from16 v7, p3

    .line 85
    .line 86
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_8

    .line 91
    .line 92
    const/16 v8, 0x800

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_8
    const/16 v8, 0x400

    .line 96
    .line 97
    :goto_5
    or-int/2addr v4, v8

    .line 98
    :goto_6
    and-int/lit16 v8, v3, 0x6000

    .line 99
    .line 100
    if-nez v8, :cond_a

    .line 101
    .line 102
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_9

    .line 107
    .line 108
    const/16 v8, 0x4000

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_9
    const/16 v8, 0x2000

    .line 112
    .line 113
    :goto_7
    or-int/2addr v4, v8

    .line 114
    :cond_a
    and-int/lit8 v8, p9, 0x20

    .line 115
    .line 116
    const/high16 v9, 0x30000

    .line 117
    .line 118
    if-eqz v8, :cond_c

    .line 119
    .line 120
    or-int/2addr v4, v9

    .line 121
    :cond_b
    move/from16 v9, p5

    .line 122
    .line 123
    goto :goto_9

    .line 124
    :cond_c
    and-int/2addr v9, v3

    .line 125
    if-nez v9, :cond_b

    .line 126
    .line 127
    move/from16 v9, p5

    .line 128
    .line 129
    invoke-virtual {v15, v9}, Lz0/q;->e(I)Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_d

    .line 134
    .line 135
    const/high16 v10, 0x20000

    .line 136
    .line 137
    goto :goto_8

    .line 138
    :cond_d
    const/high16 v10, 0x10000

    .line 139
    .line 140
    :goto_8
    or-int/2addr v4, v10

    .line 141
    :goto_9
    and-int/lit8 v10, p9, 0x40

    .line 142
    .line 143
    const/high16 v11, 0x180000

    .line 144
    .line 145
    if-eqz v10, :cond_f

    .line 146
    .line 147
    or-int/2addr v4, v11

    .line 148
    :cond_e
    move-object/from16 v12, p6

    .line 149
    .line 150
    goto :goto_b

    .line 151
    :cond_f
    and-int v12, v3, v11

    .line 152
    .line 153
    if-nez v12, :cond_e

    .line 154
    .line 155
    move-object/from16 v12, p6

    .line 156
    .line 157
    invoke-virtual {v15, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    if-eqz v13, :cond_10

    .line 162
    .line 163
    const/high16 v13, 0x100000

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_10
    const/high16 v13, 0x80000

    .line 167
    .line 168
    :goto_a
    or-int/2addr v4, v13

    .line 169
    :goto_b
    const v13, 0x92493

    .line 170
    .line 171
    .line 172
    and-int/2addr v13, v4

    .line 173
    const v14, 0x92492

    .line 174
    .line 175
    .line 176
    if-ne v13, v14, :cond_12

    .line 177
    .line 178
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    if-nez v13, :cond_11

    .line 183
    .line 184
    goto :goto_c

    .line 185
    :cond_11
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 186
    .line 187
    .line 188
    move-object v4, v7

    .line 189
    move v6, v9

    .line 190
    move-object v7, v12

    .line 191
    goto/16 :goto_12

    .line 192
    .line 193
    :cond_12
    :goto_c
    if-eqz v6, :cond_13

    .line 194
    .line 195
    sget-object v6, Lm1/k$a;->a:Lm1/k$a$a;

    .line 196
    .line 197
    move-object v7, v6

    .line 198
    :cond_13
    const/4 v6, 0x0

    .line 199
    if-eqz v8, :cond_14

    .line 200
    .line 201
    move v8, v6

    .line 202
    goto :goto_d

    .line 203
    :cond_14
    move v8, v9

    .line 204
    :goto_d
    const/4 v9, 0x0

    .line 205
    if-eqz v10, :cond_15

    .line 206
    .line 207
    move-object v14, v9

    .line 208
    goto :goto_e

    .line 209
    :cond_15
    move-object v14, v12

    .line 210
    :goto_e
    const v10, -0x25d3967f

    .line 211
    .line 212
    .line 213
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    if-eqz v8, :cond_16

    .line 217
    .line 218
    shr-int/lit8 v9, v4, 0xf

    .line 219
    .line 220
    and-int/lit8 v9, v9, 0xe

    .line 221
    .line 222
    invoke-static {v8, v15, v9}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 223
    .line 224
    .line 225
    move-result-object v9

    .line 226
    :cond_16
    move-object v12, v9

    .line 227
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 231
    .line 232
    if-nez v2, :cond_18

    .line 233
    .line 234
    const v4, 0x6b62d3ef

    .line 235
    .line 236
    .line 237
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 238
    .line 239
    .line 240
    const v4, -0x25d37425

    .line 241
    .line 242
    .line 243
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    if-nez v0, :cond_17

    .line 247
    .line 248
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 249
    .line 250
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    check-cast v4, Lbc/a;

    .line 255
    .line 256
    iget-wide v10, v4, Lbc/a;->q:J

    .line 257
    .line 258
    goto :goto_f

    .line 259
    :cond_17
    iget-wide v10, v0, LV0/y;->a:J

    .line 260
    .line 261
    :goto_f
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 262
    .line 263
    .line 264
    invoke-static {v1, v10, v11, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    invoke-static {v4, v15, v6}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 272
    .line 273
    .line 274
    move/from16 v19, v8

    .line 275
    .line 276
    goto :goto_11

    .line 277
    :cond_18
    const v10, 0x6b663e1c

    .line 278
    .line 279
    .line 280
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 281
    .line 282
    .line 283
    if-eqz v0, :cond_19

    .line 284
    .line 285
    move-object/from16 p3, v7

    .line 286
    .line 287
    iget-wide v6, v0, LV0/y;->a:J

    .line 288
    .line 289
    goto :goto_10

    .line 290
    :cond_19
    move-object/from16 p3, v7

    .line 291
    .line 292
    sget-wide v6, LV0/y;->h:J

    .line 293
    .line 294
    :goto_10
    invoke-static {v1, v6, v7, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    shr-int/lit8 v7, v4, 0x3

    .line 299
    .line 300
    and-int/lit8 v7, v7, 0x70

    .line 301
    .line 302
    or-int/2addr v7, v11

    .line 303
    shl-int/lit8 v9, v4, 0x3

    .line 304
    .line 305
    and-int/lit16 v9, v9, 0x380

    .line 306
    .line 307
    or-int/2addr v7, v9

    .line 308
    const/high16 v9, 0x70000

    .line 309
    .line 310
    shl-int/lit8 v10, v4, 0x6

    .line 311
    .line 312
    and-int/2addr v9, v10

    .line 313
    or-int v16, v7, v9

    .line 314
    .line 315
    shr-int/lit8 v4, v4, 0xc

    .line 316
    .line 317
    and-int/lit16 v4, v4, 0x380

    .line 318
    .line 319
    const/16 v7, 0x8

    .line 320
    .line 321
    or-int v17, v7, v4

    .line 322
    .line 323
    const/4 v11, 0x0

    .line 324
    const/4 v13, 0x0

    .line 325
    const/4 v5, 0x0

    .line 326
    move-object v2, v6

    .line 327
    const/4 v6, 0x0

    .line 328
    move v9, v8

    .line 329
    const/4 v8, 0x0

    .line 330
    move v4, v9

    .line 331
    const/4 v9, 0x0

    .line 332
    const/4 v10, 0x0

    .line 333
    const/16 v18, 0xb98

    .line 334
    .line 335
    move/from16 v3, p2

    .line 336
    .line 337
    move-object/from16 v7, p3

    .line 338
    .line 339
    move/from16 v19, v4

    .line 340
    .line 341
    const/4 v0, 0x0

    .line 342
    move-object/from16 v4, p1

    .line 343
    .line 344
    invoke-static/range {v2 .. v18}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 348
    .line 349
    .line 350
    :goto_11
    move-object v4, v7

    .line 351
    move-object v7, v14

    .line 352
    move/from16 v6, v19

    .line 353
    .line 354
    :goto_12
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    if-eqz v10, :cond_1a

    .line 359
    .line 360
    new-instance v0, Lv7/j;

    .line 361
    .line 362
    move-object/from16 v2, p1

    .line 363
    .line 364
    move/from16 v3, p2

    .line 365
    .line 366
    move-object/from16 v5, p4

    .line 367
    .line 368
    move/from16 v8, p8

    .line 369
    .line 370
    move/from16 v9, p9

    .line 371
    .line 372
    invoke-direct/range {v0 .. v9}, Lv7/j;-><init>(LO0/i;Ljava/lang/String;FLm1/k;LV0/y;ILoi/l;II)V

    .line 373
    .line 374
    .line 375
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 376
    .line 377
    :cond_1a
    return-void
.end method

.method public static final c(LO0/i;Ljava/lang/String;Ljava/lang/String;LV0/y;FLjava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, -0x7397a734

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p7

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v2, v8, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v8

    .line 30
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 31
    .line 32
    move-object/from16 v10, p1

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v2, v3

    .line 48
    :cond_3
    and-int/lit16 v3, v8, 0x180

    .line 49
    .line 50
    if-nez v3, :cond_5

    .line 51
    .line 52
    move-object/from16 v3, p2

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    const/16 v4, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v4, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v4

    .line 66
    goto :goto_4

    .line 67
    :cond_5
    move-object/from16 v3, p2

    .line 68
    .line 69
    :goto_4
    and-int/lit16 v4, v8, 0xc00

    .line 70
    .line 71
    move-object/from16 v13, p3

    .line 72
    .line 73
    if-nez v4, :cond_7

    .line 74
    .line 75
    invoke-virtual {v0, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_6

    .line 80
    .line 81
    const/16 v4, 0x800

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_6
    const/16 v4, 0x400

    .line 85
    .line 86
    :goto_5
    or-int/2addr v2, v4

    .line 87
    :cond_7
    and-int/lit16 v4, v8, 0x6000

    .line 88
    .line 89
    move/from16 v11, p4

    .line 90
    .line 91
    if-nez v4, :cond_9

    .line 92
    .line 93
    invoke-virtual {v0, v11}, Lz0/q;->d(F)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_8

    .line 98
    .line 99
    const/16 v4, 0x4000

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_8
    const/16 v4, 0x2000

    .line 103
    .line 104
    :goto_6
    or-int/2addr v2, v4

    .line 105
    :cond_9
    const/high16 v4, 0x30000

    .line 106
    .line 107
    and-int v5, v8, v4

    .line 108
    .line 109
    move-object/from16 v6, p5

    .line 110
    .line 111
    if-nez v5, :cond_b

    .line 112
    .line 113
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_a

    .line 118
    .line 119
    const/high16 v5, 0x20000

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_a
    const/high16 v5, 0x10000

    .line 123
    .line 124
    :goto_7
    or-int/2addr v2, v5

    .line 125
    :cond_b
    const/high16 v5, 0x180000

    .line 126
    .line 127
    and-int/2addr v5, v8

    .line 128
    move-object/from16 v7, p6

    .line 129
    .line 130
    if-nez v5, :cond_d

    .line 131
    .line 132
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_c

    .line 137
    .line 138
    const/high16 v5, 0x100000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    const/high16 v5, 0x80000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v2, v5

    .line 144
    :cond_d
    const/high16 v5, 0xc00000

    .line 145
    .line 146
    and-int/2addr v5, v8

    .line 147
    const-string v9, "EditorialHero"

    .line 148
    .line 149
    if-nez v5, :cond_f

    .line 150
    .line 151
    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_e

    .line 156
    .line 157
    const/high16 v5, 0x800000

    .line 158
    .line 159
    goto :goto_9

    .line 160
    :cond_e
    const/high16 v5, 0x400000

    .line 161
    .line 162
    :goto_9
    or-int/2addr v2, v5

    .line 163
    :cond_f
    const v5, 0x492493

    .line 164
    .line 165
    .line 166
    and-int/2addr v5, v2

    .line 167
    const v12, 0x492492

    .line 168
    .line 169
    .line 170
    if-ne v5, v12, :cond_11

    .line 171
    .line 172
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-nez v5, :cond_10

    .line 177
    .line 178
    goto :goto_a

    .line 179
    :cond_10
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_c

    .line 183
    .line 184
    :cond_11
    :goto_a
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 185
    .line 186
    const/4 v12, 0x0

    .line 187
    invoke-static {v5, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    iget-wide v14, v0, Lz0/q;->T:J

    .line 192
    .line 193
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 198
    .line 199
    .line 200
    move-result-object v14

    .line 201
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 206
    .line 207
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    move/from16 p7, v4

    .line 211
    .line 212
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 213
    .line 214
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 215
    .line 216
    .line 217
    iget-boolean v1, v0, Lz0/q;->S:Z

    .line 218
    .line 219
    if-eqz v1, :cond_12

    .line 220
    .line 221
    invoke-virtual {v0, v4}, Lz0/q;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_12
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 226
    .line 227
    .line 228
    :goto_b
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 229
    .line 230
    invoke-static {v5, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 231
    .line 232
    .line 233
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 234
    .line 235
    invoke-static {v14, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-static {v0, v1, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 245
    .line 246
    .line 247
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 248
    .line 249
    invoke-static {v0, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 250
    .line 251
    .line 252
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 253
    .line 254
    invoke-static {v15, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v1, LS/q;->a:LS/q;

    .line 258
    .line 259
    move-object v4, v9

    .line 260
    invoke-virtual {v1}, LS/q;->b()LO0/i;

    .line 261
    .line 262
    .line 263
    move-result-object v9

    .line 264
    sget-object v12, Lm1/k$a;->a:Lm1/k$a$a;

    .line 265
    .line 266
    and-int/lit8 v5, v2, 0x70

    .line 267
    .line 268
    or-int/lit16 v5, v5, 0xc00

    .line 269
    .line 270
    shr-int/lit8 v14, v2, 0x6

    .line 271
    .line 272
    and-int/lit16 v15, v14, 0x380

    .line 273
    .line 274
    or-int/2addr v5, v15

    .line 275
    shl-int/lit8 v15, v2, 0x3

    .line 276
    .line 277
    const v19, 0xe000

    .line 278
    .line 279
    .line 280
    and-int v15, v15, v19

    .line 281
    .line 282
    or-int v17, v5, v15

    .line 283
    .line 284
    move v5, v14

    .line 285
    const/4 v14, 0x0

    .line 286
    const/4 v15, 0x0

    .line 287
    const/16 v18, 0x60

    .line 288
    .line 289
    move-object/from16 v16, v0

    .line 290
    .line 291
    invoke-static/range {v9 .. v18}, Lv7/p;->b(LO0/i;Ljava/lang/String;FLm1/k;LV0/y;ILoi/l;Lz0/n;II)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1}, LS/q;->b()LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    sget-object v14, LSb/O1;->PlainTexture:LSb/O1;

    .line 299
    .line 300
    shr-int/lit8 v0, v2, 0x3

    .line 301
    .line 302
    and-int/lit8 v0, v0, 0x70

    .line 303
    .line 304
    or-int v0, v0, p7

    .line 305
    .line 306
    shr-int/lit8 v1, v2, 0xc

    .line 307
    .line 308
    and-int/lit16 v1, v1, 0x380

    .line 309
    .line 310
    or-int/2addr v0, v1

    .line 311
    and-int/lit16 v1, v5, 0x1c00

    .line 312
    .line 313
    or-int/2addr v0, v1

    .line 314
    shr-int/lit8 v1, v2, 0x9

    .line 315
    .line 316
    and-int v1, v1, v19

    .line 317
    .line 318
    or-int v17, v0, v1

    .line 319
    .line 320
    const/16 v18, 0x40

    .line 321
    .line 322
    move-object v10, v3

    .line 323
    move-object v13, v4

    .line 324
    move-object v12, v6

    .line 325
    move-object v11, v7

    .line 326
    invoke-static/range {v9 .. v18}, LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V

    .line 327
    .line 328
    .line 329
    move-object/from16 v0, v16

    .line 330
    .line 331
    const/4 v1, 0x1

    .line 332
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 333
    .line 334
    .line 335
    :goto_c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 336
    .line 337
    .line 338
    move-result-object v9

    .line 339
    if-eqz v9, :cond_13

    .line 340
    .line 341
    new-instance v0, Lv7/g;

    .line 342
    .line 343
    move-object/from16 v1, p0

    .line 344
    .line 345
    move-object/from16 v2, p1

    .line 346
    .line 347
    move-object/from16 v3, p2

    .line 348
    .line 349
    move-object/from16 v4, p3

    .line 350
    .line 351
    move/from16 v5, p4

    .line 352
    .line 353
    move-object/from16 v6, p5

    .line 354
    .line 355
    move-object/from16 v7, p6

    .line 356
    .line 357
    invoke-direct/range {v0 .. v8}, Lv7/g;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;LV0/y;FLjava/lang/String;Ljava/lang/String;I)V

    .line 358
    .line 359
    .line 360
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 361
    .line 362
    :cond_13
    return-void
.end method

.method public static final d(JLz0/n;I)V
    .locals 4

    .line 1
    const v0, -0x3450d7e7    # -2.295813E7f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0, p1}, Lz0/q;->f(J)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v2, 0x4

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    or-int/2addr v0, p3

    .line 20
    and-int/lit8 v3, v0, 0x3

    .line 21
    .line 22
    if-ne v3, v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_2
    :goto_1
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    const/high16 v3, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-static {v1, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v3, -0x2ebb43e4

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v3}, Lz0/q;->P(I)V

    .line 47
    .line 48
    .line 49
    and-int/lit8 v0, v0, 0xe

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    if-ne v0, v2, :cond_3

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move v0, v3

    .line 57
    :goto_2
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 64
    .line 65
    if-ne v2, v0, :cond_5

    .line 66
    .line 67
    :cond_4
    new-instance v2, Lv7/o;

    .line 68
    .line 69
    invoke-direct {v2, p0, p1}, Lv7/o;-><init>(J)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    check-cast v2, Loi/l;

    .line 76
    .line 77
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 78
    .line 79
    .line 80
    invoke-static {v1, v2}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0, p2}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    :goto_3
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_6

    .line 92
    .line 93
    new-instance v0, Lv7/b;

    .line 94
    .line 95
    invoke-direct {v0, p0, p1, p3}, Lv7/b;-><init>(JI)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 99
    .line 100
    :cond_6
    return-void
.end method

.method public static final e(LO0/i;LB7/a;FLjava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const v0, 0x3376b73b

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p5

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    and-int/lit8 v0, v6, 0x6

    .line 15
    .line 16
    move-object/from16 v7, p0

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v6

    .line 32
    :goto_1
    and-int/lit8 v1, v6, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_4

    .line 35
    .line 36
    and-int/lit8 v1, v6, 0x40

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    :goto_2
    if-eqz v1, :cond_3

    .line 50
    .line 51
    const/16 v1, 0x20

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    const/16 v1, 0x10

    .line 55
    .line 56
    :goto_3
    or-int/2addr v0, v1

    .line 57
    :cond_4
    and-int/lit16 v1, v6, 0x180

    .line 58
    .line 59
    move/from16 v9, p2

    .line 60
    .line 61
    if-nez v1, :cond_6

    .line 62
    .line 63
    invoke-virtual {v12, v9}, Lz0/q;->d(F)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    const/16 v1, 0x100

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    const/16 v1, 0x80

    .line 73
    .line 74
    :goto_4
    or-int/2addr v0, v1

    .line 75
    :cond_6
    and-int/lit16 v1, v6, 0xc00

    .line 76
    .line 77
    move-object/from16 v4, p3

    .line 78
    .line 79
    if-nez v1, :cond_8

    .line 80
    .line 81
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_7

    .line 86
    .line 87
    const/16 v1, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/16 v1, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v1

    .line 93
    :cond_8
    and-int/lit16 v1, v6, 0x6000

    .line 94
    .line 95
    move-object/from16 v13, p4

    .line 96
    .line 97
    if-nez v1, :cond_a

    .line 98
    .line 99
    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_9

    .line 104
    .line 105
    const/16 v1, 0x4000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_9
    const/16 v1, 0x2000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v0, v1

    .line 111
    :cond_a
    const/high16 v1, 0x30000

    .line 112
    .line 113
    and-int/2addr v1, v6

    .line 114
    if-nez v1, :cond_c

    .line 115
    .line 116
    const-string v1, "EditorialHero"

    .line 117
    .line 118
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_b

    .line 123
    .line 124
    const/high16 v1, 0x20000

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_b
    const/high16 v1, 0x10000

    .line 128
    .line 129
    :goto_7
    or-int/2addr v0, v1

    .line 130
    :cond_c
    const v1, 0x12493

    .line 131
    .line 132
    .line 133
    and-int/2addr v1, v0

    .line 134
    const v3, 0x12492

    .line 135
    .line 136
    .line 137
    if-ne v1, v3, :cond_e

    .line 138
    .line 139
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_d

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_d
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 147
    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_e
    :goto_8
    instance-of v1, v2, LB7/a$a;

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    if-eqz v1, :cond_f

    .line 154
    .line 155
    const v1, 0x4f728f4f

    .line 156
    .line 157
    .line 158
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 159
    .line 160
    .line 161
    move-object v1, v2

    .line 162
    check-cast v1, LB7/a$a;

    .line 163
    .line 164
    iget-object v9, v1, LB7/a$a;->a:Ljava/lang/String;

    .line 165
    .line 166
    and-int/lit8 v5, v0, 0xe

    .line 167
    .line 168
    shl-int/lit8 v0, v0, 0x6

    .line 169
    .line 170
    const v8, 0xe000

    .line 171
    .line 172
    .line 173
    and-int/2addr v8, v0

    .line 174
    or-int/2addr v5, v8

    .line 175
    const/high16 v8, 0x70000

    .line 176
    .line 177
    and-int/2addr v8, v0

    .line 178
    or-int/2addr v5, v8

    .line 179
    const/high16 v8, 0x380000

    .line 180
    .line 181
    and-int/2addr v8, v0

    .line 182
    or-int/2addr v5, v8

    .line 183
    const/high16 v8, 0x1c00000

    .line 184
    .line 185
    and-int/2addr v0, v8

    .line 186
    or-int v15, v5, v0

    .line 187
    .line 188
    iget-object v8, v1, LB7/a$a;->b:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v10, v1, LB7/a$a;->c:LV0/y;

    .line 191
    .line 192
    move/from16 v11, p2

    .line 193
    .line 194
    move-object v14, v12

    .line 195
    move-object v12, v4

    .line 196
    invoke-static/range {v7 .. v15}, Lv7/p;->c(LO0/i;Ljava/lang/String;Ljava/lang/String;LV0/y;FLjava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 197
    .line 198
    .line 199
    move-object v12, v14

    .line 200
    invoke-virtual {v12, v3}, Lz0/q;->Y(Z)V

    .line 201
    .line 202
    .line 203
    goto :goto_9

    .line 204
    :cond_f
    instance-of v1, v2, LB7/a$b;

    .line 205
    .line 206
    if-eqz v1, :cond_11

    .line 207
    .line 208
    const v1, 0x4f72c1b2

    .line 209
    .line 210
    .line 211
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    move-object v1, v2

    .line 215
    check-cast v1, LB7/a$b;

    .line 216
    .line 217
    and-int/lit16 v13, v0, 0x38e

    .line 218
    .line 219
    iget-object v8, v1, LB7/a$b;->a:Ljava/lang/String;

    .line 220
    .line 221
    iget v10, v1, LB7/a$b;->b:I

    .line 222
    .line 223
    iget-object v11, v1, LB7/a$b;->c:LV0/y;

    .line 224
    .line 225
    move-object/from16 v7, p0

    .line 226
    .line 227
    move/from16 v9, p2

    .line 228
    .line 229
    invoke-static/range {v7 .. v13}, Lv7/p;->a(LO0/i;Ljava/lang/String;FILV0/y;Lz0/n;I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v12, v3}, Lz0/q;->Y(Z)V

    .line 233
    .line 234
    .line 235
    :goto_9
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    if-eqz v7, :cond_10

    .line 240
    .line 241
    new-instance v0, Lv7/c;

    .line 242
    .line 243
    move-object/from16 v1, p0

    .line 244
    .line 245
    move/from16 v3, p2

    .line 246
    .line 247
    move-object/from16 v4, p3

    .line 248
    .line 249
    move-object/from16 v5, p4

    .line 250
    .line 251
    invoke-direct/range {v0 .. v6}, Lv7/c;-><init>(LO0/i;LB7/a;FLjava/lang/String;Ljava/lang/String;I)V

    .line 252
    .line 253
    .line 254
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    :cond_10
    return-void

    .line 257
    :cond_11
    const v0, 0x4f7288ce

    .line 258
    .line 259
    .line 260
    invoke-static {v0, v12, v3}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    throw v0
.end method

.method public static final f(LO0/i;LB7/a;FFJLoi/a;Lmh/w;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v9, p4

    .line 6
    .line 7
    move-object/from16 v0, p6

    .line 8
    .line 9
    move-object/from16 v11, p7

    .line 10
    .line 11
    move/from16 v12, p8

    .line 12
    .line 13
    move/from16 v13, p13

    .line 14
    .line 15
    const-string v3, "scrollEffect"

    .line 16
    .line 17
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const v3, 0x2dc06c9d

    .line 21
    .line 22
    .line 23
    move-object/from16 v4, p12

    .line 24
    .line 25
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    and-int/lit8 v3, v13, 0x6

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v3, 0x2

    .line 42
    :goto_0
    or-int/2addr v3, v13

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v3, v13

    .line 45
    :goto_1
    and-int/lit8 v4, v13, 0x30

    .line 46
    .line 47
    if-nez v4, :cond_4

    .line 48
    .line 49
    and-int/lit8 v4, v13, 0x40

    .line 50
    .line 51
    if-nez v4, :cond_2

    .line 52
    .line 53
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    :goto_2
    if-eqz v4, :cond_3

    .line 63
    .line 64
    const/16 v4, 0x20

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v4, 0x10

    .line 68
    .line 69
    :goto_3
    or-int/2addr v3, v4

    .line 70
    :cond_4
    and-int/lit16 v4, v13, 0x180

    .line 71
    .line 72
    move/from16 v15, p2

    .line 73
    .line 74
    if-nez v4, :cond_6

    .line 75
    .line 76
    invoke-virtual {v7, v15}, Lz0/q;->d(F)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_5

    .line 81
    .line 82
    const/16 v4, 0x100

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    const/16 v4, 0x80

    .line 86
    .line 87
    :goto_4
    or-int/2addr v3, v4

    .line 88
    :cond_6
    and-int/lit16 v4, v13, 0xc00

    .line 89
    .line 90
    if-nez v4, :cond_8

    .line 91
    .line 92
    move/from16 v4, p3

    .line 93
    .line 94
    invoke-virtual {v7, v4}, Lz0/q;->d(F)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_7

    .line 99
    .line 100
    const/16 v6, 0x800

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_7
    const/16 v6, 0x400

    .line 104
    .line 105
    :goto_5
    or-int/2addr v3, v6

    .line 106
    goto :goto_6

    .line 107
    :cond_8
    move/from16 v4, p3

    .line 108
    .line 109
    :goto_6
    and-int/lit16 v6, v13, 0x6000

    .line 110
    .line 111
    if-nez v6, :cond_a

    .line 112
    .line 113
    invoke-virtual {v7, v9, v10}, Lz0/q;->f(J)Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_9

    .line 118
    .line 119
    const/16 v6, 0x4000

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_9
    const/16 v6, 0x2000

    .line 123
    .line 124
    :goto_7
    or-int/2addr v3, v6

    .line 125
    :cond_a
    const/high16 v6, 0x30000

    .line 126
    .line 127
    and-int v8, v13, v6

    .line 128
    .line 129
    if-nez v8, :cond_c

    .line 130
    .line 131
    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_b

    .line 136
    .line 137
    const/high16 v8, 0x20000

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_b
    const/high16 v8, 0x10000

    .line 141
    .line 142
    :goto_8
    or-int/2addr v3, v8

    .line 143
    :cond_c
    const/high16 v8, 0x180000

    .line 144
    .line 145
    and-int/2addr v8, v13

    .line 146
    if-nez v8, :cond_e

    .line 147
    .line 148
    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-eqz v8, :cond_d

    .line 153
    .line 154
    const/high16 v8, 0x100000

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_d
    const/high16 v8, 0x80000

    .line 158
    .line 159
    :goto_9
    or-int/2addr v3, v8

    .line 160
    :cond_e
    const/high16 v8, 0xc00000

    .line 161
    .line 162
    and-int/2addr v8, v13

    .line 163
    if-nez v8, :cond_10

    .line 164
    .line 165
    invoke-virtual {v7, v12}, Lz0/q;->c(Z)Z

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-eqz v8, :cond_f

    .line 170
    .line 171
    const/high16 v8, 0x800000

    .line 172
    .line 173
    goto :goto_a

    .line 174
    :cond_f
    const/high16 v8, 0x400000

    .line 175
    .line 176
    :goto_a
    or-int/2addr v3, v8

    .line 177
    :cond_10
    const/high16 v8, 0x6000000

    .line 178
    .line 179
    and-int/2addr v8, v13

    .line 180
    if-nez v8, :cond_12

    .line 181
    .line 182
    move-object/from16 v8, p9

    .line 183
    .line 184
    invoke-virtual {v7, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v16

    .line 188
    if-eqz v16, :cond_11

    .line 189
    .line 190
    const/high16 v16, 0x4000000

    .line 191
    .line 192
    goto :goto_b

    .line 193
    :cond_11
    const/high16 v16, 0x2000000

    .line 194
    .line 195
    :goto_b
    or-int v3, v3, v16

    .line 196
    .line 197
    goto :goto_c

    .line 198
    :cond_12
    move-object/from16 v8, p9

    .line 199
    .line 200
    :goto_c
    const/high16 v16, 0x30000000

    .line 201
    .line 202
    and-int v16, v13, v16

    .line 203
    .line 204
    move/from16 p12, v6

    .line 205
    .line 206
    move-object/from16 v6, p10

    .line 207
    .line 208
    if-nez v16, :cond_14

    .line 209
    .line 210
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v16

    .line 214
    if-eqz v16, :cond_13

    .line 215
    .line 216
    const/high16 v16, 0x20000000

    .line 217
    .line 218
    goto :goto_d

    .line 219
    :cond_13
    const/high16 v16, 0x10000000

    .line 220
    .line 221
    :goto_d
    or-int v3, v3, v16

    .line 222
    .line 223
    :cond_14
    const v16, 0x12492493

    .line 224
    .line 225
    .line 226
    and-int v14, v3, v16

    .line 227
    .line 228
    const v5, 0x12492492

    .line 229
    .line 230
    .line 231
    if-ne v14, v5, :cond_16

    .line 232
    .line 233
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    if-nez v5, :cond_15

    .line 238
    .line 239
    goto :goto_e

    .line 240
    :cond_15
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 241
    .line 242
    .line 243
    move-object/from16 v12, p11

    .line 244
    .line 245
    goto/16 :goto_16

    .line 246
    .line 247
    :cond_16
    :goto_e
    const v5, 0x141164b1

    .line 248
    .line 249
    .line 250
    invoke-virtual {v7, v5}, Lz0/q;->P(I)V

    .line 251
    .line 252
    .line 253
    and-int/lit16 v5, v3, 0x1c00

    .line 254
    .line 255
    const/16 v14, 0x800

    .line 256
    .line 257
    if-ne v5, v14, :cond_17

    .line 258
    .line 259
    const/4 v5, 0x1

    .line 260
    goto :goto_f

    .line 261
    :cond_17
    const/4 v5, 0x0

    .line 262
    :goto_f
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v14

    .line 266
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 267
    .line 268
    if-nez v5, :cond_18

    .line 269
    .line 270
    if-ne v14, v2, :cond_19

    .line 271
    .line 272
    :cond_18
    invoke-static {v4}, La0/h;->a(F)La0/g;

    .line 273
    .line 274
    .line 275
    move-result-object v14

    .line 276
    invoke-virtual {v7, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_19
    move-object/from16 v16, v14

    .line 280
    .line 281
    check-cast v16, La0/g;

    .line 282
    .line 283
    const/4 v5, 0x0

    .line 284
    invoke-virtual {v7, v5}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    invoke-static {v7}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    if-eqz v12, :cond_1a

    .line 292
    .line 293
    const/high16 v19, 0x40000000    # 2.0f

    .line 294
    .line 295
    move/from16 v14, v19

    .line 296
    .line 297
    :goto_10
    move/from16 v21, v3

    .line 298
    .line 299
    const/high16 v19, 0x3f800000    # 1.0f

    .line 300
    .line 301
    goto :goto_11

    .line 302
    :cond_1a
    const/high16 v14, 0x3f800000    # 1.0f

    .line 303
    .line 304
    goto :goto_10

    .line 305
    :goto_11
    const-string v3, "<this>"

    .line 306
    .line 307
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    new-instance v4, LU5/V;

    .line 311
    .line 312
    const/16 v6, 0x8

    .line 313
    .line 314
    invoke-direct {v4, v0, v6}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 315
    .line 316
    .line 317
    invoke-static {v1, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 322
    .line 323
    const/4 v1, 0x0

    .line 324
    invoke-static {v6, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    iget-wide v12, v7, Lz0/q;->T:J

    .line 329
    .line 330
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 335
    .line 336
    .line 337
    move-result-object v12

    .line 338
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 343
    .line 344
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    .line 346
    .line 347
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 348
    .line 349
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 350
    .line 351
    .line 352
    move/from16 v20, v1

    .line 353
    .line 354
    iget-boolean v1, v7, Lz0/q;->S:Z

    .line 355
    .line 356
    if-eqz v1, :cond_1b

    .line 357
    .line 358
    invoke-virtual {v7, v13}, Lz0/q;->H(Loi/a;)V

    .line 359
    .line 360
    .line 361
    goto :goto_12

    .line 362
    :cond_1b
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 363
    .line 364
    .line 365
    :goto_12
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 366
    .line 367
    invoke-static {v6, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 368
    .line 369
    .line 370
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 371
    .line 372
    invoke-static {v12, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 373
    .line 374
    .line 375
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v12

    .line 379
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 380
    .line 381
    invoke-static {v7, v12, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 382
    .line 383
    .line 384
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 385
    .line 386
    invoke-static {v7, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 387
    .line 388
    .line 389
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 390
    .line 391
    invoke-static {v4, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 392
    .line 393
    .line 394
    sget-object v4, LS/q;->a:LS/q;

    .line 395
    .line 396
    move-object/from16 v20, v4

    .line 397
    .line 398
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 399
    .line 400
    invoke-virtual/range {v20 .. v20}, LS/q;->b()LO0/i;

    .line 401
    .line 402
    .line 403
    move-result-object v9

    .line 404
    new-instance v10, Lv7/d;

    .line 405
    .line 406
    invoke-direct {v10, v14}, Lv7/d;-><init>(F)V

    .line 407
    .line 408
    .line 409
    invoke-static {v9, v10}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    sget-object v10, Lt7/d;->Artwork:Lt7/d;

    .line 414
    .line 415
    invoke-static {v9, v11, v10}, LGj/r;->c(LO0/i;Lmh/w;Lt7/d;)LO0/i;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    invoke-static {v9, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    new-instance v3, LBa/X;

    .line 423
    .line 424
    const/16 v10, 0xb

    .line 425
    .line 426
    invoke-direct {v3, v0, v10}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 427
    .line 428
    .line 429
    invoke-static {v9, v3}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 430
    .line 431
    .line 432
    move-result-object v3

    .line 433
    sget-object v9, LO0/c$a;->e:LO0/e;

    .line 434
    .line 435
    const/4 v10, 0x0

    .line 436
    invoke-static {v9, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 437
    .line 438
    .line 439
    move-result-object v9

    .line 440
    iget-wide v10, v7, Lz0/q;->T:J

    .line 441
    .line 442
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 443
    .line 444
    .line 445
    move-result v10

    .line 446
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 447
    .line 448
    .line 449
    move-result-object v11

    .line 450
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 455
    .line 456
    .line 457
    move/from16 v20, v14

    .line 458
    .line 459
    iget-boolean v14, v7, Lz0/q;->S:Z

    .line 460
    .line 461
    if-eqz v14, :cond_1c

    .line 462
    .line 463
    invoke-virtual {v7, v13}, Lz0/q;->H(Loi/a;)V

    .line 464
    .line 465
    .line 466
    goto :goto_13

    .line 467
    :cond_1c
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 468
    .line 469
    .line 470
    :goto_13
    invoke-static {v9, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 471
    .line 472
    .line 473
    invoke-static {v11, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 474
    .line 475
    .line 476
    invoke-static {v10, v7, v8, v7, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 477
    .line 478
    .line 479
    invoke-static {v3, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    const v1, -0xd81ec08

    .line 483
    .line 484
    .line 485
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 486
    .line 487
    .line 488
    if-eqz p8, :cond_1d

    .line 489
    .line 490
    iget-wide v5, v5, LRb/d;->e:J

    .line 491
    .line 492
    const/4 v10, 0x0

    .line 493
    invoke-static {v5, v6, v7, v10}, Lv7/p;->d(JLz0/n;I)V

    .line 494
    .line 495
    .line 496
    goto :goto_14

    .line 497
    :cond_1d
    const/4 v10, 0x0

    .line 498
    :goto_14
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 499
    .line 500
    .line 501
    const v1, -0xd81d051

    .line 502
    .line 503
    .line 504
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 505
    .line 506
    .line 507
    const/high16 v1, 0x70000

    .line 508
    .line 509
    and-int v1, v21, v1

    .line 510
    .line 511
    const/high16 v3, 0x20000

    .line 512
    .line 513
    if-ne v1, v3, :cond_1e

    .line 514
    .line 515
    const/4 v1, 0x1

    .line 516
    goto :goto_15

    .line 517
    :cond_1e
    const/4 v1, 0x0

    .line 518
    :goto_15
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    if-nez v1, :cond_1f

    .line 523
    .line 524
    if-ne v3, v2, :cond_20

    .line 525
    .line 526
    :cond_1f
    new-instance v3, Lcb/a1;

    .line 527
    .line 528
    const/4 v1, 0x1

    .line 529
    invoke-direct {v3, v1, v0}, Lcb/a1;-><init>(ILoi/a;)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    :cond_20
    check-cast v3, Loi/a;

    .line 536
    .line 537
    const/4 v10, 0x0

    .line 538
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 539
    .line 540
    .line 541
    const v1, -0x14b91677

    .line 542
    .line 543
    .line 544
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 545
    .line 546
    .line 547
    const v1, -0x5d88b455

    .line 548
    .line 549
    .line 550
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    move-result v1

    .line 557
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v5

    .line 561
    if-nez v1, :cond_21

    .line 562
    .line 563
    if-ne v5, v2, :cond_22

    .line 564
    .line 565
    :cond_21
    new-instance v5, LVb/A0;

    .line 566
    .line 567
    const/4 v1, 0x6

    .line 568
    invoke-direct {v5, v3, v1}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 572
    .line 573
    .line 574
    :cond_22
    check-cast v5, Loi/l;

    .line 575
    .line 576
    const/4 v10, 0x0

    .line 577
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 578
    .line 579
    .line 580
    invoke-static {v4, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 581
    .line 582
    .line 583
    move-result-object v1

    .line 584
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 585
    .line 586
    .line 587
    div-float v14, v19, v20

    .line 588
    .line 589
    invoke-static {v1, v14}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 590
    .line 591
    .line 592
    move-result-object v14

    .line 593
    sget-wide v18, LV0/y;->b:J

    .line 594
    .line 595
    const/16 v20, 0xc

    .line 596
    .line 597
    const/16 v17, 0x0

    .line 598
    .line 599
    move/from16 v15, p2

    .line 600
    .line 601
    const/4 v1, 0x1

    .line 602
    invoke-static/range {v14 .. v20}, LS0/w;->a(LO0/i;FLV0/f0;ZJI)LO0/i;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    move-object/from16 v14, v16

    .line 607
    .line 608
    int-to-float v3, v1

    .line 609
    move-wide/from16 v9, p4

    .line 610
    .line 611
    invoke-static {v3, v9, v10, v2, v14}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 612
    .line 613
    .line 614
    move-result-object v2

    .line 615
    invoke-static {v2, v14}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 616
    .line 617
    .line 618
    move-result-object v2

    .line 619
    and-int/lit8 v3, v21, 0x70

    .line 620
    .line 621
    or-int/lit16 v3, v3, 0x180

    .line 622
    .line 623
    shr-int/lit8 v4, v21, 0xf

    .line 624
    .line 625
    and-int/lit16 v5, v4, 0x1c00

    .line 626
    .line 627
    or-int/2addr v3, v5

    .line 628
    const v5, 0xe000

    .line 629
    .line 630
    .line 631
    and-int/2addr v4, v5

    .line 632
    or-int/2addr v3, v4

    .line 633
    or-int v8, v3, p12

    .line 634
    .line 635
    const/high16 v4, 0x3f800000    # 1.0f

    .line 636
    .line 637
    move-object/from16 v3, p1

    .line 638
    .line 639
    move-object/from16 v5, p9

    .line 640
    .line 641
    move-object/from16 v6, p10

    .line 642
    .line 643
    invoke-static/range {v2 .. v8}, Lv7/p;->e(LO0/i;LB7/a;FLjava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 650
    .line 651
    .line 652
    const-string v1, "EditorialHero"

    .line 653
    .line 654
    move-object v12, v1

    .line 655
    :goto_16
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 656
    .line 657
    .line 658
    move-result-object v14

    .line 659
    if-eqz v14, :cond_23

    .line 660
    .line 661
    new-instance v0, Lv7/i;

    .line 662
    .line 663
    move-object/from16 v1, p0

    .line 664
    .line 665
    move-object/from16 v2, p1

    .line 666
    .line 667
    move/from16 v3, p2

    .line 668
    .line 669
    move/from16 v4, p3

    .line 670
    .line 671
    move-object/from16 v7, p6

    .line 672
    .line 673
    move-object/from16 v8, p7

    .line 674
    .line 675
    move-object/from16 v11, p10

    .line 676
    .line 677
    move/from16 v13, p13

    .line 678
    .line 679
    move-wide v5, v9

    .line 680
    move/from16 v9, p8

    .line 681
    .line 682
    move-object/from16 v10, p9

    .line 683
    .line 684
    invoke-direct/range {v0 .. v13}, Lv7/i;-><init>(LO0/i;LB7/a;FFJLoi/a;Lmh/w;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 685
    .line 686
    .line 687
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 688
    .line 689
    :cond_23
    return-void
.end method

.method public static final g(LB7/a;Loi/a;Lmh/w;LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v9, p3

    .line 8
    .line 9
    move/from16 v10, p8

    .line 10
    .line 11
    const-string v0, "scrollEffect"

    .line 12
    .line 13
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, 0x784f3d46

    .line 17
    .line 18
    .line 19
    move-object/from16 v2, p7

    .line 20
    .line 21
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    and-int/lit8 v0, v10, 0x6

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    and-int/lit8 v0, v10, 0x8

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :goto_0
    if-eqz v0, :cond_1

    .line 43
    .line 44
    const/4 v0, 0x4

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v0, 0x2

    .line 47
    :goto_1
    or-int/2addr v0, v10

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move v0, v10

    .line 50
    :goto_2
    and-int/lit8 v2, v10, 0x30

    .line 51
    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    invoke-virtual {v5, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    const/16 v2, 0x20

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v2, 0x10

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v2

    .line 66
    :cond_4
    and-int/lit16 v2, v10, 0x180

    .line 67
    .line 68
    if-nez v2, :cond_6

    .line 69
    .line 70
    invoke-virtual {v5, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_5

    .line 75
    .line 76
    const/16 v2, 0x100

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_5
    const/16 v2, 0x80

    .line 80
    .line 81
    :goto_4
    or-int/2addr v0, v2

    .line 82
    :cond_6
    and-int/lit16 v2, v10, 0xc00

    .line 83
    .line 84
    if-nez v2, :cond_8

    .line 85
    .line 86
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_7

    .line 91
    .line 92
    const/16 v2, 0x800

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    const/16 v2, 0x400

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v2

    .line 98
    :cond_8
    or-int/lit16 v0, v0, 0x6000

    .line 99
    .line 100
    const/high16 v2, 0x30000

    .line 101
    .line 102
    and-int/2addr v2, v10

    .line 103
    move-object/from16 v3, p4

    .line 104
    .line 105
    if-nez v2, :cond_a

    .line 106
    .line 107
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_9

    .line 112
    .line 113
    const/high16 v2, 0x20000

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_9
    const/high16 v2, 0x10000

    .line 117
    .line 118
    :goto_6
    or-int/2addr v0, v2

    .line 119
    :cond_a
    const/high16 v2, 0x180000

    .line 120
    .line 121
    and-int/2addr v2, v10

    .line 122
    move-object/from16 v4, p5

    .line 123
    .line 124
    if-nez v2, :cond_c

    .line 125
    .line 126
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_b

    .line 131
    .line 132
    const/high16 v2, 0x100000

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_b
    const/high16 v2, 0x80000

    .line 136
    .line 137
    :goto_7
    or-int/2addr v0, v2

    .line 138
    :cond_c
    const/high16 v2, 0xc00000

    .line 139
    .line 140
    or-int/2addr v0, v2

    .line 141
    const v2, 0x492493

    .line 142
    .line 143
    .line 144
    and-int/2addr v2, v0

    .line 145
    const v6, 0x492492

    .line 146
    .line 147
    .line 148
    if-ne v2, v6, :cond_e

    .line 149
    .line 150
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_d

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_d
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    move-object/from16 v0, p6

    .line 161
    .line 162
    goto/16 :goto_b

    .line 163
    .line 164
    :cond_e
    :goto_8
    invoke-static {v5}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    sget-object v6, Lt7/d;->Artwork:Lt7/d;

    .line 169
    .line 170
    invoke-static {v9, v8, v6}, LGj/r;->c(LO0/i;Lmh/w;Lt7/d;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    new-instance v11, LI/b1;

    .line 175
    .line 176
    const/4 v12, 0x7

    .line 177
    invoke-direct {v11, v12}, LI/b1;-><init>(I)V

    .line 178
    .line 179
    .line 180
    invoke-static {v6, v11}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    const-string v11, "<this>"

    .line 185
    .line 186
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    new-instance v12, LBa/X;

    .line 190
    .line 191
    const/16 v13, 0xb

    .line 192
    .line 193
    invoke-direct {v12, v7, v13}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 194
    .line 195
    .line 196
    invoke-static {v6, v12}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    new-instance v11, Lt7/c;

    .line 204
    .line 205
    const/4 v12, 0x0

    .line 206
    invoke-direct {v11, v12, v7}, Lt7/c;-><init>(ILoi/a;)V

    .line 207
    .line 208
    .line 209
    invoke-static {v6, v11}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 214
    .line 215
    const/4 v12, 0x0

    .line 216
    invoke-static {v11, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 217
    .line 218
    .line 219
    move-result-object v11

    .line 220
    iget-wide v13, v5, Lz0/q;->T:J

    .line 221
    .line 222
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    invoke-static {v6, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 235
    .line 236
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 240
    .line 241
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 242
    .line 243
    .line 244
    iget-boolean v12, v5, Lz0/q;->S:Z

    .line 245
    .line 246
    if-eqz v12, :cond_f

    .line 247
    .line 248
    invoke-virtual {v5, v15}, Lz0/q;->H(Loi/a;)V

    .line 249
    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_f
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 253
    .line 254
    .line 255
    :goto_9
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 256
    .line 257
    invoke-static {v11, v12, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 261
    .line 262
    invoke-static {v14, v11, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 270
    .line 271
    invoke-static {v5, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 272
    .line 273
    .line 274
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 275
    .line 276
    invoke-static {v5, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 277
    .line 278
    .line 279
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 280
    .line 281
    invoke-static {v6, v11, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 282
    .line 283
    .line 284
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 285
    .line 286
    const/high16 v11, 0x3f800000    # 1.0f

    .line 287
    .line 288
    invoke-static {v6, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    const/high16 v11, 0x3f400000    # 0.75f

    .line 293
    .line 294
    const/4 v12, 0x0

    .line 295
    invoke-static {v6, v11, v12}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    const v11, 0x4191196

    .line 300
    .line 301
    .line 302
    invoke-virtual {v5, v11}, Lz0/q;->P(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v5, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v11

    .line 309
    const v12, 0xe000

    .line 310
    .line 311
    .line 312
    and-int v13, v0, v12

    .line 313
    .line 314
    const/4 v14, 0x1

    .line 315
    const/16 v15, 0x4000

    .line 316
    .line 317
    if-ne v13, v15, :cond_10

    .line 318
    .line 319
    move v13, v14

    .line 320
    goto :goto_a

    .line 321
    :cond_10
    const/4 v13, 0x0

    .line 322
    :goto_a
    or-int/2addr v11, v13

    .line 323
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v13

    .line 327
    if-nez v11, :cond_11

    .line 328
    .line 329
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 330
    .line 331
    if-ne v13, v11, :cond_12

    .line 332
    .line 333
    :cond_11
    new-instance v13, LU5/N;

    .line 334
    .line 335
    const/16 v11, 0x8

    .line 336
    .line 337
    invoke-direct {v13, v2, v11}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v5, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    :cond_12
    check-cast v13, Loi/l;

    .line 344
    .line 345
    const/4 v2, 0x0

    .line 346
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 347
    .line 348
    .line 349
    invoke-static {v6, v13}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    shl-int/lit8 v6, v0, 0x3

    .line 354
    .line 355
    and-int/lit8 v6, v6, 0x70

    .line 356
    .line 357
    or-int/lit16 v6, v6, 0x180

    .line 358
    .line 359
    shr-int/lit8 v0, v0, 0x6

    .line 360
    .line 361
    and-int/lit16 v11, v0, 0x1c00

    .line 362
    .line 363
    or-int/2addr v6, v11

    .line 364
    and-int v11, v0, v12

    .line 365
    .line 366
    or-int/2addr v6, v11

    .line 367
    const/high16 v11, 0x70000

    .line 368
    .line 369
    and-int/2addr v0, v11

    .line 370
    or-int/2addr v6, v0

    .line 371
    move-object v0, v2

    .line 372
    const/high16 v2, 0x3f400000    # 0.75f

    .line 373
    .line 374
    invoke-static/range {v0 .. v6}, Lv7/p;->e(LO0/i;LB7/a;FLjava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v5, v14}, Lz0/q;->Y(Z)V

    .line 378
    .line 379
    .line 380
    const-string v0, "EditorialHero"

    .line 381
    .line 382
    :goto_b
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 383
    .line 384
    .line 385
    move-result-object v11

    .line 386
    if-eqz v11, :cond_13

    .line 387
    .line 388
    move-object v7, v0

    .line 389
    new-instance v0, Lv7/k;

    .line 390
    .line 391
    move-object/from16 v1, p0

    .line 392
    .line 393
    move-object/from16 v2, p1

    .line 394
    .line 395
    move-object/from16 v5, p4

    .line 396
    .line 397
    move-object/from16 v6, p5

    .line 398
    .line 399
    move-object v3, v8

    .line 400
    move-object v4, v9

    .line 401
    move v8, v10

    .line 402
    invoke-direct/range {v0 .. v8}, Lv7/k;-><init>(LB7/a;Loi/a;Lmh/w;LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 403
    .line 404
    .line 405
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 406
    .line 407
    :cond_13
    return-void
.end method

.method public static final h(LO0/i;JFLz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x5a0d477f

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p5

    .line 18
    invoke-virtual {p4, p1, p2}, Lz0/q;->f(J)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x20

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    move v1, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v1, 0x10

    .line 29
    .line 30
    :goto_1
    or-int/2addr v0, v1

    .line 31
    or-int/lit16 v0, v0, 0x180

    .line 32
    .line 33
    and-int/lit16 v1, v0, 0x93

    .line 34
    .line 35
    const/16 v3, 0x92

    .line 36
    .line 37
    if-ne v1, v3, :cond_3

    .line 38
    .line 39
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_2
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    :goto_2
    move v5, p3

    .line 50
    goto :goto_5

    .line 51
    :cond_3
    :goto_3
    sget p3, Lv7/a;->a:F

    .line 52
    .line 53
    const v1, 0x3fe7cfc4

    .line 54
    .line 55
    .line 56
    invoke-virtual {p4, v1}, Lz0/q;->P(I)V

    .line 57
    .line 58
    .line 59
    and-int/lit8 v0, v0, 0x70

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    if-ne v0, v2, :cond_4

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    move v0, v1

    .line 67
    :goto_4
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-nez v0, :cond_5

    .line 72
    .line 73
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 74
    .line 75
    if-ne v2, v0, :cond_6

    .line 76
    .line 77
    :cond_5
    new-instance v2, Lv7/l;

    .line 78
    .line 79
    invoke-direct {v2, p1, p2, p3}, Lv7/l;-><init>(JF)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    check-cast v2, Loi/l;

    .line 86
    .line 87
    invoke-virtual {p4, v1}, Lz0/q;->Y(Z)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0, v2}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, p4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :goto_5
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    if-eqz p3, :cond_7

    .line 103
    .line 104
    new-instance v1, Lv7/m;

    .line 105
    .line 106
    move-object v2, p0

    .line 107
    move-wide v3, p1

    .line 108
    move v6, p5

    .line 109
    invoke-direct/range {v1 .. v6}, Lv7/m;-><init>(LO0/i;JFI)V

    .line 110
    .line 111
    .line 112
    iput-object v1, p3, Lz0/S0;->d:Loi/p;

    .line 113
    .line 114
    :cond_7
    return-void
.end method
