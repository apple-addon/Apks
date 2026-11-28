.class public final Lq0/c1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LV0/f0;JJFLH0/h;Lz0/n;II)V
    .locals 18

    .line 1
    move-wide/from16 v5, p4

    .line 2
    .line 3
    move/from16 v9, p9

    .line 4
    .line 5
    const v0, 0xa6081e7

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v1, v9, 0x6

    .line 15
    .line 16
    move-object/from16 v11, p0

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x2

    .line 29
    :goto_0
    or-int/2addr v1, v9

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v9

    .line 32
    :goto_1
    and-int/lit8 v2, p10, 0x2

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    or-int/lit8 v1, v1, 0x30

    .line 37
    .line 38
    :cond_2
    move-object/from16 v3, p1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 42
    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    move-object/from16 v3, p1

    .line 46
    .line 47
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    const/16 v4, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v4, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v4

    .line 59
    :goto_3
    and-int/lit16 v4, v9, 0x180

    .line 60
    .line 61
    move-wide/from16 v13, p2

    .line 62
    .line 63
    if-nez v4, :cond_6

    .line 64
    .line 65
    invoke-virtual {v0, v13, v14}, Lz0/q;->f(J)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_5

    .line 70
    .line 71
    const/16 v4, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v4, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v1, v4

    .line 77
    :cond_6
    and-int/lit16 v4, v9, 0xc00

    .line 78
    .line 79
    if-nez v4, :cond_8

    .line 80
    .line 81
    invoke-virtual {v0, v5, v6}, Lz0/q;->f(J)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_7

    .line 86
    .line 87
    const/16 v4, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/16 v4, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v1, v4

    .line 93
    :cond_8
    or-int/lit16 v4, v1, 0x6000

    .line 94
    .line 95
    and-int/lit8 v7, p10, 0x20

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    const v4, 0x36000

    .line 100
    .line 101
    .line 102
    or-int/2addr v4, v1

    .line 103
    :cond_9
    move/from16 v1, p6

    .line 104
    .line 105
    goto :goto_7

    .line 106
    :cond_a
    const/high16 v1, 0x30000

    .line 107
    .line 108
    and-int/2addr v1, v9

    .line 109
    if-nez v1, :cond_9

    .line 110
    .line 111
    move/from16 v1, p6

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Lz0/q;->d(F)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_b

    .line 118
    .line 119
    const/high16 v8, 0x20000

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/high16 v8, 0x10000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v4, v8

    .line 125
    :goto_7
    const/high16 v8, 0x180000

    .line 126
    .line 127
    and-int/2addr v8, v9

    .line 128
    if-nez v8, :cond_d

    .line 129
    .line 130
    move-object/from16 v8, p7

    .line 131
    .line 132
    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    if-eqz v10, :cond_c

    .line 137
    .line 138
    const/high16 v10, 0x100000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    const/high16 v10, 0x80000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v4, v10

    .line 144
    goto :goto_9

    .line 145
    :cond_d
    move-object/from16 v8, p7

    .line 146
    .line 147
    :goto_9
    const v10, 0x92493

    .line 148
    .line 149
    .line 150
    and-int/2addr v10, v4

    .line 151
    const v15, 0x92492

    .line 152
    .line 153
    .line 154
    const/16 p8, 0x1

    .line 155
    .line 156
    const/4 v12, 0x0

    .line 157
    if-eq v10, v15, :cond_e

    .line 158
    .line 159
    move/from16 v10, p8

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_e
    move v10, v12

    .line 163
    :goto_a
    and-int/lit8 v4, v4, 0x1

    .line 164
    .line 165
    invoke-virtual {v0, v4, v10}, Lz0/q;->s(IZ)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_13

    .line 170
    .line 171
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 172
    .line 173
    .line 174
    and-int/lit8 v4, v9, 0x1

    .line 175
    .line 176
    if-eqz v4, :cond_10

    .line 177
    .line 178
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_f

    .line 183
    .line 184
    goto :goto_b

    .line 185
    :cond_f
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 186
    .line 187
    .line 188
    move/from16 v16, v1

    .line 189
    .line 190
    move-object v12, v3

    .line 191
    goto :goto_d

    .line 192
    :cond_10
    :goto_b
    if-eqz v2, :cond_11

    .line 193
    .line 194
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_11
    move-object v2, v3

    .line 198
    :goto_c
    if-eqz v7, :cond_12

    .line 199
    .line 200
    int-to-float v1, v12

    .line 201
    :cond_12
    move/from16 v16, v1

    .line 202
    .line 203
    move-object v12, v2

    .line 204
    :goto_d
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 205
    .line 206
    .line 207
    sget-object v1, Lq0/Q;->b:Lz0/T;

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    check-cast v2, LO1/f;

    .line 214
    .line 215
    iget v2, v2, LO1/f;->a:F

    .line 216
    .line 217
    add-float v15, v2, v16

    .line 218
    .line 219
    sget-object v2, Lq0/x;->a:Lz0/T;

    .line 220
    .line 221
    new-instance v3, LV0/y;

    .line 222
    .line 223
    invoke-direct {v3, v5, v6}, LV0/y;-><init>(J)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    new-instance v3, LO1/f;

    .line 231
    .line 232
    invoke-direct {v3, v15}, LO1/f;-><init>(F)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    filled-new-array {v2, v1}, [Lz0/P0;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    new-instance v10, Lq0/X0;

    .line 244
    .line 245
    move/from16 v2, p8

    .line 246
    .line 247
    move-object/from16 v17, v8

    .line 248
    .line 249
    invoke-direct/range {v10 .. v17}, Lq0/X0;-><init>(LO0/i;LV0/f0;JFFLH0/h;)V

    .line 250
    .line 251
    .line 252
    const v3, -0x7776e959

    .line 253
    .line 254
    .line 255
    invoke-static {v3, v2, v10, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    const/16 v3, 0x38

    .line 260
    .line 261
    invoke-static {v1, v2, v0, v3}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 262
    .line 263
    .line 264
    move-object v2, v12

    .line 265
    move/from16 v7, v16

    .line 266
    .line 267
    goto :goto_e

    .line 268
    :cond_13
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 269
    .line 270
    .line 271
    move v7, v1

    .line 272
    move-object v2, v3

    .line 273
    :goto_e
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    if-eqz v11, :cond_14

    .line 278
    .line 279
    new-instance v0, Lq0/Y0;

    .line 280
    .line 281
    move-object/from16 v1, p0

    .line 282
    .line 283
    move-wide/from16 v3, p2

    .line 284
    .line 285
    move-object/from16 v8, p7

    .line 286
    .line 287
    move/from16 v10, p10

    .line 288
    .line 289
    invoke-direct/range {v0 .. v10}, Lq0/Y0;-><init>(LO0/i;LV0/f0;JJFLH0/h;II)V

    .line 290
    .line 291
    .line 292
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 293
    .line 294
    :cond_14
    return-void
.end method

.method public static final b(Loi/a;LO0/i;ZLV0/f0;JJFLQ/k;LH0/h;Lz0/n;II)V
    .locals 20

    .line 1
    move-wide/from16 v7, p6

    .line 2
    .line 3
    move/from16 v9, p8

    .line 4
    .line 5
    move/from16 v0, p12

    .line 6
    .line 7
    const v1, 0x7fa1c77a

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p11

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v2, v0, 0x6

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    move-object/from16 v2, p0

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v3, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v2, p0

    .line 34
    .line 35
    move v3, v0

    .line 36
    :goto_1
    and-int/lit8 v4, v0, 0x30

    .line 37
    .line 38
    move-object/from16 v10, p1

    .line 39
    .line 40
    if-nez v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v4, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v3, v4

    .line 54
    :cond_3
    and-int/lit8 v4, p13, 0x4

    .line 55
    .line 56
    if-eqz v4, :cond_5

    .line 57
    .line 58
    or-int/lit16 v3, v3, 0x180

    .line 59
    .line 60
    :cond_4
    move/from16 v5, p2

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    and-int/lit16 v5, v0, 0x180

    .line 64
    .line 65
    if-nez v5, :cond_4

    .line 66
    .line 67
    move/from16 v5, p2

    .line 68
    .line 69
    invoke-virtual {v1, v5}, Lz0/q;->c(Z)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_6

    .line 74
    .line 75
    const/16 v6, 0x100

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_6
    const/16 v6, 0x80

    .line 79
    .line 80
    :goto_3
    or-int/2addr v3, v6

    .line 81
    :goto_4
    and-int/lit16 v6, v0, 0xc00

    .line 82
    .line 83
    move-object/from16 v11, p3

    .line 84
    .line 85
    if-nez v6, :cond_8

    .line 86
    .line 87
    invoke-virtual {v1, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_7

    .line 92
    .line 93
    const/16 v6, 0x800

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_7
    const/16 v6, 0x400

    .line 97
    .line 98
    :goto_5
    or-int/2addr v3, v6

    .line 99
    :cond_8
    and-int/lit16 v6, v0, 0x6000

    .line 100
    .line 101
    move-wide/from16 v12, p4

    .line 102
    .line 103
    if-nez v6, :cond_a

    .line 104
    .line 105
    invoke-virtual {v1, v12, v13}, Lz0/q;->f(J)Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_9

    .line 110
    .line 111
    const/16 v6, 0x4000

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    const/16 v6, 0x2000

    .line 115
    .line 116
    :goto_6
    or-int/2addr v3, v6

    .line 117
    :cond_a
    const/high16 v6, 0x30000

    .line 118
    .line 119
    and-int/2addr v6, v0

    .line 120
    if-nez v6, :cond_c

    .line 121
    .line 122
    invoke-virtual {v1, v7, v8}, Lz0/q;->f(J)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_b

    .line 127
    .line 128
    const/high16 v6, 0x20000

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_b
    const/high16 v6, 0x10000

    .line 132
    .line 133
    :goto_7
    or-int/2addr v3, v6

    .line 134
    :cond_c
    and-int/lit8 v6, p13, 0x40

    .line 135
    .line 136
    const/high16 v14, 0x180000

    .line 137
    .line 138
    if-eqz v6, :cond_d

    .line 139
    .line 140
    or-int/2addr v3, v14

    .line 141
    goto :goto_9

    .line 142
    :cond_d
    and-int v6, v0, v14

    .line 143
    .line 144
    if-nez v6, :cond_f

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    invoke-virtual {v1, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eqz v6, :cond_e

    .line 152
    .line 153
    const/high16 v6, 0x100000

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_e
    const/high16 v6, 0x80000

    .line 157
    .line 158
    :goto_8
    or-int/2addr v3, v6

    .line 159
    :cond_f
    :goto_9
    const/high16 v6, 0xc00000

    .line 160
    .line 161
    and-int/2addr v6, v0

    .line 162
    if-nez v6, :cond_11

    .line 163
    .line 164
    invoke-virtual {v1, v9}, Lz0/q;->d(F)Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    if-eqz v6, :cond_10

    .line 169
    .line 170
    const/high16 v6, 0x800000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_10
    const/high16 v6, 0x400000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v3, v6

    .line 176
    :cond_11
    const/high16 v6, 0x6000000

    .line 177
    .line 178
    and-int/2addr v6, v0

    .line 179
    if-nez v6, :cond_13

    .line 180
    .line 181
    move-object/from16 v6, p9

    .line 182
    .line 183
    invoke-virtual {v1, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v14

    .line 187
    if-eqz v14, :cond_12

    .line 188
    .line 189
    const/high16 v14, 0x4000000

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_12
    const/high16 v14, 0x2000000

    .line 193
    .line 194
    :goto_b
    or-int/2addr v3, v14

    .line 195
    goto :goto_c

    .line 196
    :cond_13
    move-object/from16 v6, p9

    .line 197
    .line 198
    :goto_c
    const/high16 v14, 0x30000000

    .line 199
    .line 200
    and-int/2addr v14, v0

    .line 201
    if-nez v14, :cond_15

    .line 202
    .line 203
    move-object/from16 v14, p10

    .line 204
    .line 205
    invoke-virtual {v1, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v15

    .line 209
    if-eqz v15, :cond_14

    .line 210
    .line 211
    const/high16 v15, 0x20000000

    .line 212
    .line 213
    goto :goto_d

    .line 214
    :cond_14
    const/high16 v15, 0x10000000

    .line 215
    .line 216
    :goto_d
    or-int/2addr v3, v15

    .line 217
    goto :goto_e

    .line 218
    :cond_15
    move-object/from16 v14, p10

    .line 219
    .line 220
    :goto_e
    const v15, 0x12492493

    .line 221
    .line 222
    .line 223
    and-int/2addr v15, v3

    .line 224
    const/16 p11, 0x1

    .line 225
    .line 226
    const v0, 0x12492492

    .line 227
    .line 228
    .line 229
    if-eq v15, v0, :cond_16

    .line 230
    .line 231
    move/from16 v0, p11

    .line 232
    .line 233
    goto :goto_f

    .line 234
    :cond_16
    const/4 v0, 0x0

    .line 235
    :goto_f
    and-int/lit8 v3, v3, 0x1

    .line 236
    .line 237
    invoke-virtual {v1, v3, v0}, Lz0/q;->s(IZ)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_1a

    .line 242
    .line 243
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 244
    .line 245
    .line 246
    and-int/lit8 v0, p12, 0x1

    .line 247
    .line 248
    if-eqz v0, :cond_19

    .line 249
    .line 250
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_17

    .line 255
    .line 256
    goto :goto_11

    .line 257
    :cond_17
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 258
    .line 259
    .line 260
    :cond_18
    :goto_10
    move/from16 v17, v5

    .line 261
    .line 262
    goto :goto_12

    .line 263
    :cond_19
    :goto_11
    if-eqz v4, :cond_18

    .line 264
    .line 265
    move/from16 v5, p11

    .line 266
    .line 267
    goto :goto_10

    .line 268
    :goto_12
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 269
    .line 270
    .line 271
    sget-object v0, Lq0/Q;->b:Lz0/T;

    .line 272
    .line 273
    invoke-virtual {v1, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    check-cast v3, LO1/f;

    .line 278
    .line 279
    iget v3, v3, LO1/f;->a:F

    .line 280
    .line 281
    add-float/2addr v3, v9

    .line 282
    sget-object v4, Lq0/x;->a:Lz0/T;

    .line 283
    .line 284
    new-instance v5, LV0/y;

    .line 285
    .line 286
    invoke-direct {v5, v7, v8}, LV0/y;-><init>(J)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v4, v5}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    new-instance v5, LO1/f;

    .line 294
    .line 295
    invoke-direct {v5, v3}, LO1/f;-><init>(F)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v5}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    filled-new-array {v4, v0}, [Lz0/P0;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    new-instance v9, Lq0/Z0;

    .line 307
    .line 308
    move/from16 v15, p8

    .line 309
    .line 310
    move-object/from16 v18, v2

    .line 311
    .line 312
    move-object/from16 v16, v6

    .line 313
    .line 314
    move-object/from16 v19, v14

    .line 315
    .line 316
    move v14, v3

    .line 317
    invoke-direct/range {v9 .. v19}, Lq0/Z0;-><init>(LO0/i;LV0/f0;JFFLQ/k;ZLoi/a;LH0/h;)V

    .line 318
    .line 319
    .line 320
    const v2, -0x694c4546

    .line 321
    .line 322
    .line 323
    move/from16 v3, p11

    .line 324
    .line 325
    invoke-static {v2, v3, v9, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    const/16 v3, 0x38

    .line 330
    .line 331
    invoke-static {v0, v2, v1, v3}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 332
    .line 333
    .line 334
    move/from16 v3, v17

    .line 335
    .line 336
    goto :goto_13

    .line 337
    :cond_1a
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 338
    .line 339
    .line 340
    move v3, v5

    .line 341
    :goto_13
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    if-eqz v14, :cond_1b

    .line 346
    .line 347
    new-instance v0, Lq0/a1;

    .line 348
    .line 349
    move-object/from16 v1, p0

    .line 350
    .line 351
    move-object/from16 v2, p1

    .line 352
    .line 353
    move-object/from16 v4, p3

    .line 354
    .line 355
    move-wide/from16 v5, p4

    .line 356
    .line 357
    move/from16 v9, p8

    .line 358
    .line 359
    move-object/from16 v10, p9

    .line 360
    .line 361
    move-object/from16 v11, p10

    .line 362
    .line 363
    move/from16 v12, p12

    .line 364
    .line 365
    move/from16 v13, p13

    .line 366
    .line 367
    invoke-direct/range {v0 .. v13}, Lq0/a1;-><init>(Loi/a;LO0/i;ZLV0/f0;JJFLQ/k;LH0/h;II)V

    .line 368
    .line 369
    .line 370
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 371
    .line 372
    :cond_1b
    return-void
.end method

.method public static final c(FJLO0/i;LV0/f0;)LO0/i;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const-wide/16 v4, 0x0

    .line 3
    .line 4
    const/16 v6, 0x18

    .line 5
    .line 6
    move v1, p0

    .line 7
    move-object v0, p3

    .line 8
    move-object v2, p4

    .line 9
    invoke-static/range {v0 .. v6}, LS0/w;->a(LO0/i;FLV0/f0;ZJI)LO0/i;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 14
    .line 15
    invoke-interface {p0, p3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0, p1, p2, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final d(JLq0/P;FLz0/n;)J
    .locals 7

    .line 1
    sget-object v0, Lq0/p;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lq0/o;

    .line 8
    .line 9
    invoke-virtual {v0}, Lq0/o;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {p0, p1, v0, v1}, LV0/y;->c(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    const v0, -0x43084136

    .line 22
    .line 23
    .line 24
    invoke-interface {p4, v0}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    move-wide v2, p0

    .line 29
    move-object v1, p2

    .line 30
    move v4, p3

    .line 31
    move-object v5, p4

    .line 32
    invoke-interface/range {v1 .. v6}, Lq0/P;->a(JFLz0/n;I)J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    invoke-interface {v5}, Lz0/n;->J()V

    .line 37
    .line 38
    .line 39
    return-wide p0

    .line 40
    :cond_0
    move-wide v2, p0

    .line 41
    move-object v5, p4

    .line 42
    const p0, -0x4307372b

    .line 43
    .line 44
    .line 45
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v5}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    return-wide v2
.end method
