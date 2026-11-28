.class public final Lcom/apple/android/music/ui/modal/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p7

    .line 4
    .line 5
    const-string v2, "onDismissRequest"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x58498bf3

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p6

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    and-int/lit8 v3, v1, 0x6

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x2

    .line 32
    :goto_0
    or-int/2addr v3, v1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v3, v1

    .line 35
    :goto_1
    and-int/lit8 v4, v1, 0x30

    .line 36
    .line 37
    if-nez v4, :cond_3

    .line 38
    .line 39
    move-object/from16 v4, p1

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v3, v5

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move-object/from16 v4, p1

    .line 55
    .line 56
    :goto_3
    and-int/lit8 v5, p8, 0x4

    .line 57
    .line 58
    if-eqz v5, :cond_5

    .line 59
    .line 60
    or-int/lit16 v3, v3, 0x180

    .line 61
    .line 62
    :cond_4
    move-object/from16 v6, p2

    .line 63
    .line 64
    goto :goto_5

    .line 65
    :cond_5
    and-int/lit16 v6, v1, 0x180

    .line 66
    .line 67
    if-nez v6, :cond_4

    .line 68
    .line 69
    move-object/from16 v6, p2

    .line 70
    .line 71
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_6

    .line 76
    .line 77
    const/16 v7, 0x100

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    const/16 v7, 0x80

    .line 81
    .line 82
    :goto_4
    or-int/2addr v3, v7

    .line 83
    :goto_5
    and-int/lit8 v7, p8, 0x8

    .line 84
    .line 85
    if-eqz v7, :cond_8

    .line 86
    .line 87
    or-int/lit16 v3, v3, 0xc00

    .line 88
    .line 89
    :cond_7
    move-object/from16 v8, p3

    .line 90
    .line 91
    goto :goto_7

    .line 92
    :cond_8
    and-int/lit16 v8, v1, 0xc00

    .line 93
    .line 94
    if-nez v8, :cond_7

    .line 95
    .line 96
    move-object/from16 v8, p3

    .line 97
    .line 98
    invoke-virtual {v2, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    if-eqz v9, :cond_9

    .line 103
    .line 104
    const/16 v9, 0x800

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_9
    const/16 v9, 0x400

    .line 108
    .line 109
    :goto_6
    or-int/2addr v3, v9

    .line 110
    :goto_7
    and-int/lit8 v9, p8, 0x10

    .line 111
    .line 112
    if-eqz v9, :cond_b

    .line 113
    .line 114
    or-int/lit16 v3, v3, 0x6000

    .line 115
    .line 116
    :cond_a
    move-object/from16 v10, p4

    .line 117
    .line 118
    goto :goto_9

    .line 119
    :cond_b
    and-int/lit16 v10, v1, 0x6000

    .line 120
    .line 121
    if-nez v10, :cond_a

    .line 122
    .line 123
    move-object/from16 v10, p4

    .line 124
    .line 125
    invoke-virtual {v2, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    if-eqz v11, :cond_c

    .line 130
    .line 131
    const/16 v11, 0x4000

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_c
    const/16 v11, 0x2000

    .line 135
    .line 136
    :goto_8
    or-int/2addr v3, v11

    .line 137
    :goto_9
    const/high16 v11, 0x30000

    .line 138
    .line 139
    and-int/2addr v11, v1

    .line 140
    if-nez v11, :cond_e

    .line 141
    .line 142
    move-object/from16 v11, p5

    .line 143
    .line 144
    invoke-virtual {v2, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v12

    .line 148
    if-eqz v12, :cond_d

    .line 149
    .line 150
    const/high16 v12, 0x20000

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_d
    const/high16 v12, 0x10000

    .line 154
    .line 155
    :goto_a
    or-int/2addr v3, v12

    .line 156
    goto :goto_b

    .line 157
    :cond_e
    move-object/from16 v11, p5

    .line 158
    .line 159
    :goto_b
    const v12, 0x12493

    .line 160
    .line 161
    .line 162
    and-int/2addr v12, v3

    .line 163
    const v13, 0x12492

    .line 164
    .line 165
    .line 166
    if-ne v12, v13, :cond_10

    .line 167
    .line 168
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    if-nez v12, :cond_f

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_f
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    move-object/from16 v17, v2

    .line 179
    .line 180
    move-object v3, v6

    .line 181
    move-object v4, v8

    .line 182
    move-object v5, v10

    .line 183
    goto :goto_e

    .line 184
    :cond_10
    :goto_c
    if-eqz v5, :cond_11

    .line 185
    .line 186
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 187
    .line 188
    goto :goto_d

    .line 189
    :cond_11
    move-object v5, v6

    .line 190
    :goto_d
    const/4 v6, 0x0

    .line 191
    if-eqz v7, :cond_12

    .line 192
    .line 193
    move-object v8, v6

    .line 194
    :cond_12
    if-eqz v9, :cond_13

    .line 195
    .line 196
    move-object v10, v6

    .line 197
    :cond_13
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 198
    .line 199
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    check-cast v6, Lbc/f;

    .line 204
    .line 205
    iget-object v6, v6, Lbc/f;->a:La0/g;

    .line 206
    .line 207
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 208
    .line 209
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    check-cast v7, Lbc/a;

    .line 214
    .line 215
    iget-wide v12, v7, Lbc/a;->q:J

    .line 216
    .line 217
    and-int/lit16 v7, v3, 0x1ffe

    .line 218
    .line 219
    shl-int/lit8 v3, v3, 0x3

    .line 220
    .line 221
    const/high16 v9, 0x70000

    .line 222
    .line 223
    and-int/2addr v9, v3

    .line 224
    or-int/2addr v7, v9

    .line 225
    const/high16 v9, 0x380000

    .line 226
    .line 227
    and-int/2addr v3, v9

    .line 228
    or-int v18, v7, v3

    .line 229
    .line 230
    const/4 v15, 0x0

    .line 231
    const/16 v16, 0x0

    .line 232
    .line 233
    move-object v4, v10

    .line 234
    const-wide/16 v9, 0x0

    .line 235
    .line 236
    move-object v3, v8

    .line 237
    move-wide v7, v12

    .line 238
    const-wide/16 v11, 0x0

    .line 239
    .line 240
    const-wide/16 v13, 0x0

    .line 241
    .line 242
    const/16 v19, 0x0

    .line 243
    .line 244
    const/16 v20, 0x3e10

    .line 245
    .line 246
    move-object/from16 v1, p1

    .line 247
    .line 248
    move-object/from16 v17, v2

    .line 249
    .line 250
    move-object v2, v5

    .line 251
    move-object/from16 v5, p5

    .line 252
    .line 253
    invoke-static/range {v0 .. v20}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    .line 254
    .line 255
    .line 256
    move-object v5, v4

    .line 257
    move-object v4, v3

    .line 258
    move-object v3, v2

    .line 259
    :goto_e
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    if-eqz v9, :cond_14

    .line 264
    .line 265
    new-instance v0, Lcom/apple/android/music/ui/modal/n;

    .line 266
    .line 267
    move-object/from16 v1, p0

    .line 268
    .line 269
    move-object/from16 v2, p1

    .line 270
    .line 271
    move-object/from16 v6, p5

    .line 272
    .line 273
    move/from16 v7, p7

    .line 274
    .line 275
    move/from16 v8, p8

    .line 276
    .line 277
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/n;-><init>(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;II)V

    .line 278
    .line 279
    .line 280
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 281
    .line 282
    :cond_14
    return-void
.end method

.method public static final b(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;Lz0/n;II)V
    .locals 14

    .line 1
    move-object/from16 v7, p3

    .line 2
    .line 3
    move-object/from16 v8, p5

    .line 4
    .line 5
    move/from16 v9, p7

    .line 6
    .line 7
    const-string v1, "onDismissRequest"

    .line 8
    .line 9
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v1, -0x4b6f575e

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p6

    .line 16
    .line 17
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    and-int/lit8 v1, v9, 0x6

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x2

    .line 34
    :goto_0
    or-int/2addr v1, v9

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v1, v9

    .line 37
    :goto_1
    and-int/lit8 v2, p8, 0x2

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    or-int/lit8 v1, v1, 0x30

    .line 42
    .line 43
    :cond_2
    move-object v3, p1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 46
    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    move-object v3, p1

    .line 50
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_4

    .line 55
    .line 56
    const/16 v5, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    const/16 v5, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v1, v5

    .line 62
    :goto_3
    and-int/lit8 v5, p8, 0x4

    .line 63
    .line 64
    if-eqz v5, :cond_6

    .line 65
    .line 66
    or-int/lit16 v1, v1, 0x180

    .line 67
    .line 68
    :cond_5
    move-object/from16 v6, p2

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_6
    and-int/lit16 v6, v9, 0x180

    .line 72
    .line 73
    if-nez v6, :cond_5

    .line 74
    .line 75
    move-object/from16 v6, p2

    .line 76
    .line 77
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-eqz v10, :cond_7

    .line 82
    .line 83
    const/16 v10, 0x100

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_7
    const/16 v10, 0x80

    .line 87
    .line 88
    :goto_4
    or-int/2addr v1, v10

    .line 89
    :goto_5
    and-int/lit16 v10, v9, 0xc00

    .line 90
    .line 91
    if-nez v10, :cond_9

    .line 92
    .line 93
    invoke-virtual {v4, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    if-eqz v10, :cond_8

    .line 98
    .line 99
    const/16 v10, 0x800

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_8
    const/16 v10, 0x400

    .line 103
    .line 104
    :goto_6
    or-int/2addr v1, v10

    .line 105
    :cond_9
    and-int/lit8 v10, p8, 0x10

    .line 106
    .line 107
    if-eqz v10, :cond_b

    .line 108
    .line 109
    or-int/lit16 v1, v1, 0x6000

    .line 110
    .line 111
    :cond_a
    move-object/from16 v11, p4

    .line 112
    .line 113
    goto :goto_8

    .line 114
    :cond_b
    and-int/lit16 v11, v9, 0x6000

    .line 115
    .line 116
    if-nez v11, :cond_a

    .line 117
    .line 118
    move-object/from16 v11, p4

    .line 119
    .line 120
    invoke-virtual {v4, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    if-eqz v12, :cond_c

    .line 125
    .line 126
    const/16 v12, 0x4000

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_c
    const/16 v12, 0x2000

    .line 130
    .line 131
    :goto_7
    or-int/2addr v1, v12

    .line 132
    :goto_8
    const/high16 v12, 0x30000

    .line 133
    .line 134
    and-int/2addr v12, v9

    .line 135
    if-nez v12, :cond_e

    .line 136
    .line 137
    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v12

    .line 141
    if-eqz v12, :cond_d

    .line 142
    .line 143
    const/high16 v12, 0x20000

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_d
    const/high16 v12, 0x10000

    .line 147
    .line 148
    :goto_9
    or-int/2addr v1, v12

    .line 149
    :cond_e
    const v12, 0x12493

    .line 150
    .line 151
    .line 152
    and-int/2addr v12, v1

    .line 153
    const v13, 0x12492

    .line 154
    .line 155
    .line 156
    if-ne v12, v13, :cond_10

    .line 157
    .line 158
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 159
    .line 160
    .line 161
    move-result v12

    .line 162
    if-nez v12, :cond_f

    .line 163
    .line 164
    goto :goto_b

    .line 165
    :cond_f
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 166
    .line 167
    .line 168
    move-object v2, v3

    .line 169
    move-object v3, v6

    .line 170
    :goto_a
    move-object v5, v11

    .line 171
    goto :goto_e

    .line 172
    :cond_10
    :goto_b
    if-eqz v2, :cond_11

    .line 173
    .line 174
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 175
    .line 176
    goto :goto_c

    .line 177
    :cond_11
    move-object v2, v3

    .line 178
    :goto_c
    if-eqz v5, :cond_12

    .line 179
    .line 180
    new-instance v3, LS1/H;

    .line 181
    .line 182
    const/4 v5, 0x7

    .line 183
    const/4 v6, 0x0

    .line 184
    invoke-direct {v3, v5, v6, v6}, LS1/H;-><init>(IZZ)V

    .line 185
    .line 186
    .line 187
    goto :goto_d

    .line 188
    :cond_12
    move-object v3, v6

    .line 189
    :goto_d
    if-eqz v10, :cond_13

    .line 190
    .line 191
    const/4 v5, 0x0

    .line 192
    move-object v11, v5

    .line 193
    :cond_13
    new-instance v5, Lcom/apple/android/music/ui/modal/o;

    .line 194
    .line 195
    invoke-direct {v5, v7, v11, v8}, Lcom/apple/android/music/ui/modal/o;-><init>(LH0/h;Loi/p;LH0/h;)V

    .line 196
    .line 197
    .line 198
    const v6, 0x7fa4f2a8

    .line 199
    .line 200
    .line 201
    const/4 v10, 0x1

    .line 202
    invoke-static {v6, v10, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    and-int/lit8 v6, v1, 0xe

    .line 207
    .line 208
    or-int/lit16 v6, v6, 0xc00

    .line 209
    .line 210
    and-int/lit8 v10, v1, 0x70

    .line 211
    .line 212
    or-int/2addr v6, v10

    .line 213
    and-int/lit16 v1, v1, 0x380

    .line 214
    .line 215
    or-int/2addr v1, v6

    .line 216
    const/4 v6, 0x0

    .line 217
    move-object v0, v5

    .line 218
    move v5, v1

    .line 219
    move-object v1, v2

    .line 220
    move-object v2, v3

    .line 221
    move-object v3, v0

    .line 222
    move-object v0, p0

    .line 223
    invoke-static/range {v0 .. v6}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 224
    .line 225
    .line 226
    move-object v3, v2

    .line 227
    move-object v2, v1

    .line 228
    goto :goto_a

    .line 229
    :goto_e
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 230
    .line 231
    .line 232
    move-result-object v10

    .line 233
    if-eqz v10, :cond_14

    .line 234
    .line 235
    new-instance v0, Lcb/u;

    .line 236
    .line 237
    move-object v1, p0

    .line 238
    move-object v4, v7

    .line 239
    move-object v6, v8

    .line 240
    move v7, v9

    .line 241
    move/from16 v8, p8

    .line 242
    .line 243
    invoke-direct/range {v0 .. v8}, Lcb/u;-><init>(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;II)V

    .line 244
    .line 245
    .line 246
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 247
    .line 248
    :cond_14
    return-void
.end method
