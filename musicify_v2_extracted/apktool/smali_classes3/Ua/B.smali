.class public final LUa/B;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lkotlin/Pair;LV0/n;LI/c;LI/c;FLz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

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
    const-string v0, "scale"

    .line 10
    .line 11
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "rotation"

    .line 15
    .line 16
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, -0x588a5e6d

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p5

    .line 23
    .line 24
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    const/4 v5, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v5, 0x2

    .line 37
    :goto_0
    or-int v5, p6, v5

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    const/16 v7, 0x20

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    move v6, v7

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v6, 0x10

    .line 50
    .line 51
    :goto_1
    or-int/2addr v5, v6

    .line 52
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    const/16 v8, 0x100

    .line 57
    .line 58
    if-eqz v6, :cond_2

    .line 59
    .line 60
    move v6, v8

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v6, 0x80

    .line 63
    .line 64
    :goto_2
    or-int/2addr v5, v6

    .line 65
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    const/16 v9, 0x800

    .line 70
    .line 71
    if-eqz v6, :cond_3

    .line 72
    .line 73
    move v6, v9

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    const/16 v6, 0x400

    .line 76
    .line 77
    :goto_3
    or-int/2addr v5, v6

    .line 78
    or-int/lit16 v5, v5, 0x6000

    .line 79
    .line 80
    and-int/lit16 v6, v5, 0x2493

    .line 81
    .line 82
    const/16 v10, 0x2492

    .line 83
    .line 84
    if-ne v6, v10, :cond_5

    .line 85
    .line 86
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-nez v6, :cond_4

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 94
    .line 95
    .line 96
    move/from16 v5, p4

    .line 97
    .line 98
    goto/16 :goto_9

    .line 99
    .line 100
    :cond_5
    :goto_4
    sget-object v6, LTa/T;->a:Lz0/E1;

    .line 101
    .line 102
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    check-cast v6, LTa/m0;

    .line 107
    .line 108
    const v10, -0x3827e321

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 119
    .line 120
    if-ne v10, v11, :cond_6

    .line 121
    .line 122
    new-instance v10, LUa/A;

    .line 123
    .line 124
    invoke-direct {v10, v1}, LUa/A;-><init>(Lkotlin/Pair;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    check-cast v10, LUa/A;

    .line 131
    .line 132
    const/4 v12, 0x0

    .line 133
    invoke-virtual {v0, v12}, Lz0/q;->Y(Z)V

    .line 134
    .line 135
    .line 136
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 137
    .line 138
    const/high16 v14, 0x3f800000    # 1.0f

    .line 139
    .line 140
    invoke-static {v13, v14}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    const v15, -0x38278fd0

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v15}, Lz0/q;->P(I)V

    .line 148
    .line 149
    .line 150
    and-int/lit8 v15, v5, 0x70

    .line 151
    .line 152
    const/16 v16, 0x1

    .line 153
    .line 154
    if-ne v15, v7, :cond_7

    .line 155
    .line 156
    move/from16 v7, v16

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_7
    move v7, v12

    .line 160
    :goto_5
    and-int/lit16 v15, v5, 0x380

    .line 161
    .line 162
    if-eq v15, v8, :cond_9

    .line 163
    .line 164
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-eqz v8, :cond_8

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_8
    move v8, v12

    .line 172
    goto :goto_7

    .line 173
    :cond_9
    :goto_6
    move/from16 v8, v16

    .line 174
    .line 175
    :goto_7
    or-int/2addr v7, v8

    .line 176
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    if-nez v7, :cond_a

    .line 181
    .line 182
    if-ne v8, v11, :cond_b

    .line 183
    .line 184
    :cond_a
    new-instance v8, LUa/m;

    .line 185
    .line 186
    invoke-direct {v8, v2, v3, v14}, LUa/m;-><init>(LV0/n;LI/c;F)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_b
    check-cast v8, Loi/l;

    .line 193
    .line 194
    invoke-virtual {v0, v12}, Lz0/q;->Y(Z)V

    .line 195
    .line 196
    .line 197
    invoke-static {v13, v8}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    const v8, -0x3827537b

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    and-int/lit16 v5, v5, 0x1c00

    .line 212
    .line 213
    if-eq v5, v9, :cond_d

    .line 214
    .line 215
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-eqz v5, :cond_c

    .line 220
    .line 221
    goto :goto_8

    .line 222
    :cond_c
    move/from16 v16, v12

    .line 223
    .line 224
    :cond_d
    :goto_8
    or-int v5, v8, v16

    .line 225
    .line 226
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v8

    .line 230
    or-int/2addr v5, v8

    .line 231
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    if-nez v5, :cond_e

    .line 236
    .line 237
    if-ne v8, v11, :cond_f

    .line 238
    .line 239
    :cond_e
    new-instance v8, LUa/n;

    .line 240
    .line 241
    invoke-direct {v8, v6, v10, v4}, LUa/n;-><init>(LTa/m0;LUa/A;LI/c;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_f
    check-cast v8, Loi/l;

    .line 248
    .line 249
    invoke-virtual {v0, v12}, Lz0/q;->Y(Z)V

    .line 250
    .line 251
    .line 252
    invoke-static {v7, v8}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-static {v5, v0, v12}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 257
    .line 258
    .line 259
    move v5, v14

    .line 260
    :goto_9
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    if-eqz v7, :cond_10

    .line 265
    .line 266
    new-instance v0, LUa/o;

    .line 267
    .line 268
    move/from16 v6, p6

    .line 269
    .line 270
    invoke-direct/range {v0 .. v6}, LUa/o;-><init>(Lkotlin/Pair;LV0/n;LI/c;LI/c;FI)V

    .line 271
    .line 272
    .line 273
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 274
    .line 275
    :cond_10
    return-void
.end method

.method public static final b(Lkotlin/Pair;LV0/n;LI/c;LI/c;FIIFFILz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v9, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p7

    .line 8
    .line 9
    move/from16 v0, p9

    .line 10
    .line 11
    const-string v1, "phaseShift"

    .line 12
    .line 13
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "amplitude"

    .line 17
    .line 18
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v1, -0x24aab29a

    .line 22
    .line 23
    .line 24
    move-object/from16 v3, p10

    .line 25
    .line 26
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_0
    or-int v3, p11, v3

    .line 42
    .line 43
    invoke-virtual {v1, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_1

    .line 48
    .line 49
    const/16 v7, 0x100

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/16 v7, 0x80

    .line 53
    .line 54
    :goto_1
    or-int/2addr v3, v7

    .line 55
    invoke-virtual {v1, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_2

    .line 60
    .line 61
    const/16 v7, 0x800

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    const/16 v7, 0x400

    .line 65
    .line 66
    :goto_2
    or-int/2addr v3, v7

    .line 67
    move/from16 v7, p4

    .line 68
    .line 69
    invoke-virtual {v1, v7}, Lz0/q;->d(F)Z

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    if-eqz v11, :cond_3

    .line 74
    .line 75
    const/16 v11, 0x4000

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_3
    const/16 v11, 0x2000

    .line 79
    .line 80
    :goto_3
    or-int/2addr v3, v11

    .line 81
    const/high16 v11, 0x30000

    .line 82
    .line 83
    or-int/2addr v3, v11

    .line 84
    move/from16 v11, p6

    .line 85
    .line 86
    invoke-virtual {v1, v11}, Lz0/q;->e(I)Z

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    if-eqz v13, :cond_4

    .line 91
    .line 92
    const/high16 v13, 0x100000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    const/high16 v13, 0x80000

    .line 96
    .line 97
    :goto_4
    or-int/2addr v3, v13

    .line 98
    invoke-virtual {v1, v5}, Lz0/q;->d(F)Z

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-eqz v13, :cond_5

    .line 103
    .line 104
    const/high16 v13, 0x800000

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_5
    const/high16 v13, 0x400000

    .line 108
    .line 109
    :goto_5
    or-int/2addr v3, v13

    .line 110
    const/high16 v13, 0x6000000

    .line 111
    .line 112
    or-int/2addr v3, v13

    .line 113
    invoke-virtual {v1, v0}, Lz0/q;->e(I)Z

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-eqz v13, :cond_6

    .line 118
    .line 119
    const/high16 v13, 0x20000000

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_6
    const/high16 v13, 0x10000000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v3, v13

    .line 125
    const v13, 0x12492491

    .line 126
    .line 127
    .line 128
    and-int/2addr v13, v3

    .line 129
    const v10, 0x12492490

    .line 130
    .line 131
    .line 132
    if-ne v13, v10, :cond_8

    .line 133
    .line 134
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    if-nez v10, :cond_7

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_7
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 142
    .line 143
    .line 144
    move/from16 v6, p5

    .line 145
    .line 146
    move/from16 v9, p8

    .line 147
    .line 148
    goto/16 :goto_1a

    .line 149
    .line 150
    :cond_8
    :goto_7
    sget-object v10, LTa/T;->a:Lz0/E1;

    .line 151
    .line 152
    invoke-virtual {v1, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    check-cast v10, LTa/m0;

    .line 157
    .line 158
    const v13, -0x32eefb63

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v13}, Lz0/q;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 169
    .line 170
    if-ne v13, v14, :cond_9

    .line 171
    .line 172
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    invoke-virtual {v1, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_9
    check-cast v13, LV0/X;

    .line 180
    .line 181
    const/4 v12, 0x0

    .line 182
    const v6, -0x32eef575

    .line 183
    .line 184
    .line 185
    invoke-static {v6, v1, v12}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    const p5, 0x3f666666    # 0.9f

    .line 190
    .line 191
    .line 192
    const/high16 v17, 0x3f800000    # 1.0f

    .line 193
    .line 194
    const v18, 0x3ee66666    # 0.45f

    .line 195
    .line 196
    .line 197
    const v12, 0x3dcccccd    # 0.1f

    .line 198
    .line 199
    .line 200
    const/4 v15, 0x0

    .line 201
    if-ne v6, v14, :cond_a

    .line 202
    .line 203
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    sget-wide v8, LV0/y;->b:J

    .line 208
    .line 209
    new-instance v15, LV0/y;

    .line 210
    .line 211
    invoke-direct {v15, v8, v9}, LV0/y;-><init>(J)V

    .line 212
    .line 213
    .line 214
    new-instance v8, Lkotlin/Pair;

    .line 215
    .line 216
    invoke-direct {v8, v6, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    iget-wide v4, v10, LTa/m0;->j:J

    .line 224
    .line 225
    invoke-static {v4, v5, v12}, LV0/y;->b(JF)J

    .line 226
    .line 227
    .line 228
    move-result-wide v4

    .line 229
    new-instance v9, LV0/y;

    .line 230
    .line 231
    invoke-direct {v9, v4, v5}, LV0/y;-><init>(J)V

    .line 232
    .line 233
    .line 234
    new-instance v4, Lkotlin/Pair;

    .line 235
    .line 236
    invoke-direct {v4, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    const v5, 0x3f39999a    # 0.725f

    .line 240
    .line 241
    .line 242
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    iget-wide v6, v10, LTa/m0;->e:J

    .line 247
    .line 248
    invoke-static {v6, v7, v12}, LV0/y;->b(JF)J

    .line 249
    .line 250
    .line 251
    move-result-wide v6

    .line 252
    new-instance v9, LV0/y;

    .line 253
    .line 254
    invoke-direct {v9, v6, v7}, LV0/y;-><init>(J)V

    .line 255
    .line 256
    .line 257
    new-instance v6, Lkotlin/Pair;

    .line 258
    .line 259
    invoke-direct {v6, v5, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    move v7, v3

    .line 267
    iget-wide v2, v10, LTa/m0;->b:J

    .line 268
    .line 269
    move-object v15, v13

    .line 270
    move-object v9, v14

    .line 271
    invoke-static {v2, v3, v12}, LV0/y;->b(JF)J

    .line 272
    .line 273
    .line 274
    move-result-wide v13

    .line 275
    move/from16 v19, v12

    .line 276
    .line 277
    new-instance v12, LV0/y;

    .line 278
    .line 279
    invoke-direct {v12, v13, v14}, LV0/y;-><init>(J)V

    .line 280
    .line 281
    .line 282
    new-instance v13, Lkotlin/Pair;

    .line 283
    .line 284
    invoke-direct {v13, v5, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    const v12, 0x3e99999a    # 0.3f

    .line 292
    .line 293
    .line 294
    invoke-static {v2, v3, v12}, LV0/y;->b(JF)J

    .line 295
    .line 296
    .line 297
    move-result-wide v2

    .line 298
    new-instance v12, LV0/y;

    .line 299
    .line 300
    invoke-direct {v12, v2, v3}, LV0/y;-><init>(J)V

    .line 301
    .line 302
    .line 303
    new-instance v2, Lkotlin/Pair;

    .line 304
    .line 305
    invoke-direct {v2, v5, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    filled-new-array {v8, v4, v6, v13, v2}, [Lkotlin/Pair;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    const/16 v3, 0xe

    .line 313
    .line 314
    const/4 v4, 0x0

    .line 315
    invoke-static {v2, v4, v4, v3}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    invoke-virtual {v1, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_a
    move v7, v3

    .line 324
    move/from16 v19, v12

    .line 325
    .line 326
    move-object v15, v13

    .line 327
    move-object v9, v14

    .line 328
    :goto_8
    check-cast v6, LV0/v;

    .line 329
    .line 330
    const/4 v2, 0x0

    .line 331
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 332
    .line 333
    .line 334
    const v2, -0x32eed05f

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v2}, Lz0/q;->P(I)V

    .line 338
    .line 339
    .line 340
    const/high16 v2, 0x70000000

    .line 341
    .line 342
    and-int/2addr v2, v7

    .line 343
    const/high16 v4, 0x20000000

    .line 344
    .line 345
    if-ne v2, v4, :cond_b

    .line 346
    .line 347
    const/4 v2, 0x1

    .line 348
    goto :goto_9

    .line 349
    :cond_b
    const/4 v2, 0x0

    .line 350
    :goto_9
    invoke-virtual {v1, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    or-int/2addr v2, v4

    .line 355
    const/high16 v4, 0x1c00000

    .line 356
    .line 357
    and-int/2addr v4, v7

    .line 358
    const/high16 v5, 0x800000

    .line 359
    .line 360
    if-ne v4, v5, :cond_c

    .line 361
    .line 362
    const/4 v5, 0x1

    .line 363
    goto :goto_a

    .line 364
    :cond_c
    const/4 v5, 0x0

    .line 365
    :goto_a
    or-int/2addr v2, v5

    .line 366
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    const v8, 0x3e4ccccd    # 0.2f

    .line 371
    .line 372
    .line 373
    if-nez v2, :cond_e

    .line 374
    .line 375
    if-ne v5, v9, :cond_d

    .line 376
    .line 377
    goto :goto_b

    .line 378
    :cond_d
    move/from16 v16, v4

    .line 379
    .line 380
    move-object/from16 v28, v9

    .line 381
    .line 382
    goto/16 :goto_c

    .line 383
    .line 384
    :cond_e
    :goto_b
    const/high16 v2, 0x3e800000    # 0.25f

    .line 385
    .line 386
    int-to-float v5, v0

    .line 387
    mul-float/2addr v5, v2

    .line 388
    sub-float v2, p7, v5

    .line 389
    .line 390
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    sget-wide v12, LV0/y;->b:J

    .line 395
    .line 396
    new-instance v14, LV0/y;

    .line 397
    .line 398
    invoke-direct {v14, v12, v13}, LV0/y;-><init>(J)V

    .line 399
    .line 400
    .line 401
    new-instance v12, Lkotlin/Pair;

    .line 402
    .line 403
    invoke-direct {v12, v2, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    const/high16 v2, 0x3f000000    # 0.5f

    .line 407
    .line 408
    mul-float/2addr v2, v5

    .line 409
    sub-float v13, p7, v2

    .line 410
    .line 411
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 412
    .line 413
    .line 414
    move-result-object v13

    .line 415
    move/from16 v16, v4

    .line 416
    .line 417
    iget-wide v3, v10, LTa/m0;->a:J

    .line 418
    .line 419
    new-instance v14, LV0/y;

    .line 420
    .line 421
    invoke-direct {v14, v3, v4}, LV0/y;-><init>(J)V

    .line 422
    .line 423
    .line 424
    new-instance v3, Lkotlin/Pair;

    .line 425
    .line 426
    invoke-direct {v3, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    mul-float v4, v5, v8

    .line 430
    .line 431
    sub-float v13, p7, v4

    .line 432
    .line 433
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 434
    .line 435
    .line 436
    move-result-object v13

    .line 437
    move-object/from16 v28, v9

    .line 438
    .line 439
    iget-wide v8, v10, LTa/m0;->j:J

    .line 440
    .line 441
    const v14, 0x3ecccccd    # 0.4f

    .line 442
    .line 443
    .line 444
    invoke-static {v8, v9, v14}, LV0/y;->b(JF)J

    .line 445
    .line 446
    .line 447
    move-result-wide v8

    .line 448
    new-instance v14, LV0/y;

    .line 449
    .line 450
    invoke-direct {v14, v8, v9}, LV0/y;-><init>(J)V

    .line 451
    .line 452
    .line 453
    new-instance v8, Lkotlin/Pair;

    .line 454
    .line 455
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    invoke-static/range {p7 .. p7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 459
    .line 460
    .line 461
    move-result-object v9

    .line 462
    iget-wide v13, v10, LTa/m0;->o:J

    .line 463
    .line 464
    const v0, 0x3e99999a    # 0.3f

    .line 465
    .line 466
    .line 467
    invoke-static {v13, v14, v0}, LV0/y;->b(JF)J

    .line 468
    .line 469
    .line 470
    move-result-wide v13

    .line 471
    new-instance v0, LV0/y;

    .line 472
    .line 473
    invoke-direct {v0, v13, v14}, LV0/y;-><init>(J)V

    .line 474
    .line 475
    .line 476
    new-instance v13, Lkotlin/Pair;

    .line 477
    .line 478
    invoke-direct {v13, v9, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 479
    .line 480
    .line 481
    add-float v0, p7, v4

    .line 482
    .line 483
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    move v4, v2

    .line 488
    move-object/from16 v21, v3

    .line 489
    .line 490
    iget-wide v2, v10, LTa/m0;->l:J

    .line 491
    .line 492
    move/from16 v9, v18

    .line 493
    .line 494
    invoke-static {v2, v3, v9}, LV0/y;->b(JF)J

    .line 495
    .line 496
    .line 497
    move-result-wide v2

    .line 498
    new-instance v9, LV0/y;

    .line 499
    .line 500
    invoke-direct {v9, v2, v3}, LV0/y;-><init>(J)V

    .line 501
    .line 502
    .line 503
    new-instance v2, Lkotlin/Pair;

    .line 504
    .line 505
    invoke-direct {v2, v0, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    add-float v0, p7, v4

    .line 509
    .line 510
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    iget-wide v3, v10, LTa/m0;->d:J

    .line 515
    .line 516
    const v9, 0x3e99999a    # 0.3f

    .line 517
    .line 518
    .line 519
    invoke-static {v3, v4, v9}, LV0/y;->b(JF)J

    .line 520
    .line 521
    .line 522
    move-result-wide v3

    .line 523
    new-instance v9, LV0/y;

    .line 524
    .line 525
    invoke-direct {v9, v3, v4}, LV0/y;-><init>(J)V

    .line 526
    .line 527
    .line 528
    new-instance v3, Lkotlin/Pair;

    .line 529
    .line 530
    invoke-direct {v3, v0, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    add-float v0, p7, v5

    .line 534
    .line 535
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    sget-wide v4, LV0/y;->h:J

    .line 540
    .line 541
    new-instance v9, LV0/y;

    .line 542
    .line 543
    invoke-direct {v9, v4, v5}, LV0/y;-><init>(J)V

    .line 544
    .line 545
    .line 546
    new-instance v4, Lkotlin/Pair;

    .line 547
    .line 548
    invoke-direct {v4, v0, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    move-object/from16 v24, v2

    .line 552
    .line 553
    move-object/from16 v25, v3

    .line 554
    .line 555
    move-object/from16 v26, v4

    .line 556
    .line 557
    move-object/from16 v22, v8

    .line 558
    .line 559
    move-object/from16 v20, v12

    .line 560
    .line 561
    move-object/from16 v23, v13

    .line 562
    .line 563
    filled-new-array/range {v20 .. v26}, [Lkotlin/Pair;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    const/16 v3, 0xe

    .line 568
    .line 569
    const/4 v4, 0x0

    .line 570
    invoke-static {v0, v4, v4, v3}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 571
    .line 572
    .line 573
    move-result-object v5

    .line 574
    invoke-virtual {v1, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 575
    .line 576
    .line 577
    :goto_c
    check-cast v5, LV0/v;

    .line 578
    .line 579
    const/4 v2, 0x0

    .line 580
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 581
    .line 582
    .line 583
    const v0, -0x32ee7c46

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1, v0}, Lz0/q;->P(I)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v1, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v0

    .line 593
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    move-object/from16 v9, v28

    .line 598
    .line 599
    if-nez v0, :cond_f

    .line 600
    .line 601
    if-ne v2, v9, :cond_10

    .line 602
    .line 603
    :cond_f
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    iget-wide v2, v10, LTa/m0;->f:J

    .line 608
    .line 609
    const v14, 0x3e4ccccd    # 0.2f

    .line 610
    .line 611
    .line 612
    invoke-static {v2, v3, v14}, LV0/y;->b(JF)J

    .line 613
    .line 614
    .line 615
    move-result-wide v2

    .line 616
    new-instance v4, LV0/y;

    .line 617
    .line 618
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 619
    .line 620
    .line 621
    new-instance v2, Lkotlin/Pair;

    .line 622
    .line 623
    invoke-direct {v2, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 624
    .line 625
    .line 626
    const v0, 0x3ea8f5c3    # 0.33f

    .line 627
    .line 628
    .line 629
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    iget-wide v3, v10, LTa/m0;->l:J

    .line 634
    .line 635
    const v8, 0x3eb33333    # 0.35f

    .line 636
    .line 637
    .line 638
    invoke-static {v3, v4, v8}, LV0/y;->b(JF)J

    .line 639
    .line 640
    .line 641
    move-result-wide v3

    .line 642
    new-instance v12, LV0/y;

    .line 643
    .line 644
    invoke-direct {v12, v3, v4}, LV0/y;-><init>(J)V

    .line 645
    .line 646
    .line 647
    new-instance v3, Lkotlin/Pair;

    .line 648
    .line 649
    invoke-direct {v3, v0, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 650
    .line 651
    .line 652
    const/high16 v0, 0x3f200000    # 0.625f

    .line 653
    .line 654
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    iget-wide v12, v10, LTa/m0;->h:J

    .line 659
    .line 660
    const v4, 0x3f0ccccd    # 0.55f

    .line 661
    .line 662
    .line 663
    invoke-static {v12, v13, v4}, LV0/y;->b(JF)J

    .line 664
    .line 665
    .line 666
    move-result-wide v12

    .line 667
    new-instance v4, LV0/y;

    .line 668
    .line 669
    invoke-direct {v4, v12, v13}, LV0/y;-><init>(J)V

    .line 670
    .line 671
    .line 672
    new-instance v12, Lkotlin/Pair;

    .line 673
    .line 674
    invoke-direct {v12, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 675
    .line 676
    .line 677
    const v0, 0x3f59999a    # 0.85f

    .line 678
    .line 679
    .line 680
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    iget-wide v13, v10, LTa/m0;->j:J

    .line 685
    .line 686
    invoke-static {v13, v14, v8}, LV0/y;->b(JF)J

    .line 687
    .line 688
    .line 689
    move-result-wide v13

    .line 690
    new-instance v4, LV0/y;

    .line 691
    .line 692
    invoke-direct {v4, v13, v14}, LV0/y;-><init>(J)V

    .line 693
    .line 694
    .line 695
    new-instance v8, Lkotlin/Pair;

    .line 696
    .line 697
    invoke-direct {v8, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 698
    .line 699
    .line 700
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    iget-wide v13, v10, LTa/m0;->d:J

    .line 705
    .line 706
    const v4, 0x3ee66666    # 0.45f

    .line 707
    .line 708
    .line 709
    invoke-static {v13, v14, v4}, LV0/y;->b(JF)J

    .line 710
    .line 711
    .line 712
    move-result-wide v13

    .line 713
    new-instance v4, LV0/y;

    .line 714
    .line 715
    invoke-direct {v4, v13, v14}, LV0/y;-><init>(J)V

    .line 716
    .line 717
    .line 718
    new-instance v10, Lkotlin/Pair;

    .line 719
    .line 720
    invoke-direct {v10, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 721
    .line 722
    .line 723
    filled-new-array {v2, v3, v12, v8, v10}, [Lkotlin/Pair;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    invoke-static {v0}, LV0/v$a;->b([Lkotlin/Pair;)LV0/S;

    .line 728
    .line 729
    .line 730
    move-result-object v2

    .line 731
    invoke-virtual {v1, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 732
    .line 733
    .line 734
    :cond_10
    move-object v12, v2

    .line 735
    check-cast v12, LV0/v;

    .line 736
    .line 737
    const/4 v2, 0x0

    .line 738
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 739
    .line 740
    .line 741
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 742
    .line 743
    move/from16 v2, v17

    .line 744
    .line 745
    invoke-static {v0, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 746
    .line 747
    .line 748
    move-result-object v0

    .line 749
    const v2, -0x32ee4d6a

    .line 750
    .line 751
    .line 752
    invoke-virtual {v1, v2}, Lz0/q;->P(I)V

    .line 753
    .line 754
    .line 755
    and-int/lit8 v2, v7, 0x70

    .line 756
    .line 757
    const/16 v3, 0x20

    .line 758
    .line 759
    if-ne v2, v3, :cond_11

    .line 760
    .line 761
    const/4 v2, 0x1

    .line 762
    goto :goto_d

    .line 763
    :cond_11
    const/4 v2, 0x0

    .line 764
    :goto_d
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v3

    .line 768
    if-nez v2, :cond_13

    .line 769
    .line 770
    if-ne v3, v9, :cond_12

    .line 771
    .line 772
    goto :goto_e

    .line 773
    :cond_12
    move-object/from16 v2, p1

    .line 774
    .line 775
    move/from16 v4, p5

    .line 776
    .line 777
    goto :goto_f

    .line 778
    :cond_13
    :goto_e
    new-instance v3, LUa/j;

    .line 779
    .line 780
    move-object/from16 v2, p1

    .line 781
    .line 782
    move/from16 v4, p5

    .line 783
    .line 784
    invoke-direct {v3, v2, v4}, LUa/j;-><init>(LV0/n;F)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {v1, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 788
    .line 789
    .line 790
    :goto_f
    check-cast v3, Loi/l;

    .line 791
    .line 792
    const/4 v8, 0x0

    .line 793
    invoke-virtual {v1, v8}, Lz0/q;->Y(Z)V

    .line 794
    .line 795
    .line 796
    invoke-static {v0, v3}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    const v3, -0x32ee35bb

    .line 801
    .line 802
    .line 803
    invoke-virtual {v1, v3}, Lz0/q;->P(I)V

    .line 804
    .line 805
    .line 806
    const v3, 0xe000

    .line 807
    .line 808
    .line 809
    and-int/2addr v3, v7

    .line 810
    const/16 v10, 0x4000

    .line 811
    .line 812
    if-ne v3, v10, :cond_14

    .line 813
    .line 814
    const/4 v3, 0x1

    .line 815
    :goto_10
    move/from16 v13, v16

    .line 816
    .line 817
    const/high16 v10, 0x800000

    .line 818
    .line 819
    goto :goto_11

    .line 820
    :cond_14
    move v3, v8

    .line 821
    goto :goto_10

    .line 822
    :goto_11
    if-ne v13, v10, :cond_15

    .line 823
    .line 824
    const/4 v10, 0x1

    .line 825
    goto :goto_12

    .line 826
    :cond_15
    move v10, v8

    .line 827
    :goto_12
    or-int/2addr v3, v10

    .line 828
    invoke-virtual {v1, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 829
    .line 830
    .line 831
    move-result v10

    .line 832
    or-int/2addr v3, v10

    .line 833
    const/high16 v10, 0x380000

    .line 834
    .line 835
    and-int/2addr v10, v7

    .line 836
    const/high16 v13, 0x100000

    .line 837
    .line 838
    if-ne v10, v13, :cond_16

    .line 839
    .line 840
    const/4 v10, 0x1

    .line 841
    goto :goto_13

    .line 842
    :cond_16
    move v10, v8

    .line 843
    :goto_13
    or-int/2addr v3, v10

    .line 844
    and-int/lit16 v10, v7, 0x1c00

    .line 845
    .line 846
    const/16 v13, 0x800

    .line 847
    .line 848
    if-eq v10, v13, :cond_18

    .line 849
    .line 850
    move-object/from16 v10, p3

    .line 851
    .line 852
    invoke-virtual {v1, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 853
    .line 854
    .line 855
    move-result v13

    .line 856
    if-eqz v13, :cond_17

    .line 857
    .line 858
    goto :goto_14

    .line 859
    :cond_17
    move v13, v8

    .line 860
    goto :goto_15

    .line 861
    :cond_18
    move-object/from16 v10, p3

    .line 862
    .line 863
    :goto_14
    const/4 v13, 0x1

    .line 864
    :goto_15
    or-int/2addr v3, v13

    .line 865
    and-int/lit16 v7, v7, 0x380

    .line 866
    .line 867
    const/16 v13, 0x100

    .line 868
    .line 869
    if-eq v7, v13, :cond_1a

    .line 870
    .line 871
    move-object/from16 v7, p2

    .line 872
    .line 873
    invoke-virtual {v1, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    move-result v13

    .line 877
    if-eqz v13, :cond_19

    .line 878
    .line 879
    goto :goto_16

    .line 880
    :cond_19
    move/from16 v27, v8

    .line 881
    .line 882
    goto :goto_17

    .line 883
    :cond_1a
    move-object/from16 v7, p2

    .line 884
    .line 885
    :goto_16
    const/16 v27, 0x1

    .line 886
    .line 887
    :goto_17
    or-int v3, v3, v27

    .line 888
    .line 889
    invoke-virtual {v1, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    move-result v13

    .line 893
    or-int/2addr v3, v13

    .line 894
    invoke-virtual {v1, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    move-result v13

    .line 898
    or-int/2addr v3, v13

    .line 899
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v13

    .line 903
    if-nez v3, :cond_1c

    .line 904
    .line 905
    if-ne v13, v9, :cond_1b

    .line 906
    .line 907
    goto :goto_18

    .line 908
    :cond_1b
    move v14, v4

    .line 909
    move-object v3, v13

    .line 910
    move v13, v8

    .line 911
    goto :goto_19

    .line 912
    :cond_1c
    :goto_18
    new-instance v3, LUa/k;

    .line 913
    .line 914
    move v14, v4

    .line 915
    move-object v9, v7

    .line 916
    move v13, v8

    .line 917
    move-object v8, v10

    .line 918
    move v7, v11

    .line 919
    move/from16 v4, p4

    .line 920
    .line 921
    move-object v11, v5

    .line 922
    move-object v10, v6

    .line 923
    move-object v6, v15

    .line 924
    move/from16 v5, p7

    .line 925
    .line 926
    invoke-direct/range {v3 .. v12}, LUa/k;-><init>(FFLV0/X;ILI/c;LI/c;LV0/v;LV0/v;LV0/v;)V

    .line 927
    .line 928
    .line 929
    invoke-virtual {v1, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 930
    .line 931
    .line 932
    :goto_19
    check-cast v3, Loi/l;

    .line 933
    .line 934
    invoke-virtual {v1, v13}, Lz0/q;->Y(Z)V

    .line 935
    .line 936
    .line 937
    invoke-static {v0, v3}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    invoke-static {v0, v1, v13}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 942
    .line 943
    .line 944
    const/16 v0, 0x1e

    .line 945
    .line 946
    move v6, v0

    .line 947
    move v9, v14

    .line 948
    :goto_1a
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 949
    .line 950
    .line 951
    move-result-object v12

    .line 952
    if-eqz v12, :cond_1d

    .line 953
    .line 954
    new-instance v0, LUa/l;

    .line 955
    .line 956
    move-object/from16 v1, p0

    .line 957
    .line 958
    move-object/from16 v3, p2

    .line 959
    .line 960
    move-object/from16 v4, p3

    .line 961
    .line 962
    move/from16 v5, p4

    .line 963
    .line 964
    move/from16 v7, p6

    .line 965
    .line 966
    move/from16 v8, p7

    .line 967
    .line 968
    move/from16 v10, p9

    .line 969
    .line 970
    move/from16 v11, p11

    .line 971
    .line 972
    invoke-direct/range {v0 .. v11}, LUa/l;-><init>(Lkotlin/Pair;LV0/n;LI/c;LI/c;FIIFFII)V

    .line 973
    .line 974
    .line 975
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 976
    .line 977
    :cond_1d
    return-void
.end method

.method public static final c(Lkotlin/Pair;LTa/m;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;",
            "LTa/m;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x750ad0e1

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x2

    .line 22
    :goto_0
    or-int/2addr p2, p3

    .line 23
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x20

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v0, 0x10

    .line 33
    .line 34
    :goto_1
    or-int/2addr p2, v0

    .line 35
    and-int/lit8 v0, p2, 0x13

    .line 36
    .line 37
    const/16 v1, 0x12

    .line 38
    .line 39
    if-ne v0, v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 49
    .line 50
    .line 51
    move-object v1, p0

    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :cond_3
    :goto_2
    const v0, 0x21038c3e

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne v0, v1, :cond_4

    .line 67
    .line 68
    const/high16 v0, 0x3f800000    # 1.0f

    .line 69
    .line 70
    invoke-static {v0}, LI/e;->a(F)LI/c;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    move-object v3, v0

    .line 78
    check-cast v3, LI/c;

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    const v2, 0x2103921e

    .line 82
    .line 83
    .line 84
    invoke-static {v2, v6, v0}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-ne v2, v1, :cond_5

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-static {v2}, LI/e;->a(F)LI/c;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v6, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    move-object v4, v2

    .line 99
    check-cast v4, LI/c;

    .line 100
    .line 101
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 102
    .line 103
    .line 104
    sget-object v2, LTa/s;->a:LTa/s;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object v2, LTa/s;->h:LQj/l0;

    .line 110
    .line 111
    invoke-static {v2, v6}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    sget-object v5, LTa/e;->PRE_INPUT_INPUT:LTa/e;

    .line 116
    .line 117
    sget-object v7, LTa/e;->GENERATION:LTa/e;

    .line 118
    .line 119
    filled-new-array {v5, v7}, [LTa/e;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-static {v5}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    check-cast v7, LTa/a;

    .line 132
    .line 133
    iget-object v7, v7, LTa/a;->a:Ljava/lang/Enum;

    .line 134
    .line 135
    invoke-interface {v5, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_6

    .line 140
    .line 141
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, LTa/a;

    .line 146
    .line 147
    iget-object v2, v2, LTa/a;->b:LTa/c;

    .line 148
    .line 149
    sget-object v5, LTa/c;->RUNNING:LTa/c;

    .line 150
    .line 151
    if-ne v2, v5, :cond_6

    .line 152
    .line 153
    const/4 v2, 0x1

    .line 154
    goto :goto_3

    .line 155
    :cond_6
    move v2, v0

    .line 156
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    const v7, 0x2103c59f

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6, v2}, Lz0/q;->c(Z)Z

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    or-int/2addr v7, v8

    .line 175
    invoke-virtual {v6, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    or-int/2addr v7, v8

    .line 180
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    if-nez v7, :cond_7

    .line 185
    .line 186
    if-ne v8, v1, :cond_8

    .line 187
    .line 188
    :cond_7
    new-instance v8, LUa/B$a;

    .line 189
    .line 190
    const/4 v1, 0x0

    .line 191
    invoke-direct {v8, v2, v3, v4, v1}, LUa/B$a;-><init>(ZLI/c;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v6, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    check-cast v8, Loi/p;

    .line 198
    .line 199
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 200
    .line 201
    .line 202
    invoke-static {v5, v8, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    and-int/lit8 p2, p2, 0xe

    .line 206
    .line 207
    or-int/lit16 v7, p2, 0x1200

    .line 208
    .line 209
    iget-object v2, p1, LTa/m;->a:LV0/n;

    .line 210
    .line 211
    const/4 v5, 0x0

    .line 212
    move-object v1, p0

    .line 213
    invoke-static/range {v1 .. v7}, LUa/B;->a(Lkotlin/Pair;LV0/n;LI/c;LI/c;FLz0/n;I)V

    .line 214
    .line 215
    .line 216
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    if-eqz p0, :cond_9

    .line 221
    .line 222
    new-instance p2, LUa/i;

    .line 223
    .line 224
    const/4 v0, 0x0

    .line 225
    invoke-direct {p2, p3, v0, v1, p1}, LUa/i;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 229
    .line 230
    :cond_9
    return-void
.end method

.method public static final d(Lkotlin/Pair;LTa/q;Lz0/n;I)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;",
            "LTa/q;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p1

    .line 2
    .line 3
    move/from16 v12, p3

    .line 4
    .line 5
    const-string v1, "params"

    .line 6
    .line 7
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v1, -0x40f28497

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p2

    .line 14
    .line 15
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v10

    .line 19
    invoke-virtual {v10, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, v12

    .line 29
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/16 v3, 0x20

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    move v2, v3

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v2, 0x10

    .line 40
    .line 41
    :goto_1
    or-int v7, v1, v2

    .line 42
    .line 43
    and-int/lit8 v1, v7, 0x13

    .line 44
    .line 45
    const/16 v2, 0x12

    .line 46
    .line 47
    if-ne v1, v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    move-object v13, v4

    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :cond_3
    :goto_2
    const v1, 0x2ad22a33

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-ne v1, v2, :cond_4

    .line 75
    .line 76
    iget-object v1, v4, LTa/q;->a:Lui/a;

    .line 77
    .line 78
    iget v1, v1, Lui/a;->a:F

    .line 79
    .line 80
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-static {v1}, LI/e;->a(F)LI/c;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v10, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    check-cast v1, LI/c;

    .line 96
    .line 97
    const/4 v8, 0x0

    .line 98
    const v5, 0x2ad2335a

    .line 99
    .line 100
    .line 101
    invoke-static {v5, v10, v8}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    if-ne v5, v2, :cond_5

    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    invoke-static {v5}, LI/e;->a(F)LI/c;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_5
    check-cast v5, LI/c;

    .line 116
    .line 117
    invoke-virtual {v10, v8}, Lz0/q;->Y(Z)V

    .line 118
    .line 119
    .line 120
    sget-object v6, LTa/s;->a:LTa/s;

    .line 121
    .line 122
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v6, LTa/s;->h:LQj/l0;

    .line 126
    .line 127
    invoke-static {v6, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    check-cast v9, LTa/a;

    .line 136
    .line 137
    iget-object v9, v9, LTa/a;->a:Ljava/lang/Enum;

    .line 138
    .line 139
    sget-object v11, LTa/e;->IDLE:LTa/e;

    .line 140
    .line 141
    const/4 v13, 0x1

    .line 142
    if-ne v9, v11, :cond_6

    .line 143
    .line 144
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    check-cast v6, LTa/a;

    .line 149
    .line 150
    iget-object v6, v6, LTa/a;->b:LTa/c;

    .line 151
    .line 152
    sget-object v9, LTa/c;->RUNNING:LTa/c;

    .line 153
    .line 154
    if-ne v6, v9, :cond_6

    .line 155
    .line 156
    move v6, v13

    .line 157
    goto :goto_3

    .line 158
    :cond_6
    move v6, v8

    .line 159
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    const v11, 0x2ad26028

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10, v11}, Lz0/q;->P(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10, v6}, Lz0/q;->c(Z)Z

    .line 170
    .line 171
    .line 172
    move-result v11

    .line 173
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    or-int/2addr v11, v14

    .line 178
    and-int/lit8 v14, v7, 0x70

    .line 179
    .line 180
    if-ne v14, v3, :cond_7

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_7
    move v13, v8

    .line 184
    :goto_4
    or-int v3, v11, v13

    .line 185
    .line 186
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    or-int/2addr v3, v11

    .line 191
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v11

    .line 195
    if-nez v3, :cond_8

    .line 196
    .line 197
    if-ne v11, v2, :cond_9

    .line 198
    .line 199
    :cond_8
    move-object v3, v1

    .line 200
    goto :goto_5

    .line 201
    :cond_9
    move-object v3, v1

    .line 202
    move-object v13, v4

    .line 203
    move-object v2, v5

    .line 204
    goto :goto_6

    .line 205
    :goto_5
    new-instance v1, LUa/B$b;

    .line 206
    .line 207
    move v2, v6

    .line 208
    const/4 v6, 0x0

    .line 209
    invoke-direct/range {v1 .. v6}, LUa/B$b;-><init>(ZLI/c;LTa/q;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 210
    .line 211
    .line 212
    move-object v13, v4

    .line 213
    move-object v2, v5

    .line 214
    invoke-virtual {v10, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    move-object v11, v1

    .line 218
    :goto_6
    check-cast v11, Loi/p;

    .line 219
    .line 220
    invoke-virtual {v10, v8}, Lz0/q;->Y(Z)V

    .line 221
    .line 222
    .line 223
    invoke-static {v9, v11, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 224
    .line 225
    .line 226
    iget v1, v13, LTa/q;->e:F

    .line 227
    .line 228
    float-to-int v9, v1

    .line 229
    and-int/lit8 v1, v7, 0xe

    .line 230
    .line 231
    or-int/lit16 v11, v1, 0x1200

    .line 232
    .line 233
    iget-object v1, v13, LTa/q;->f:LV0/n;

    .line 234
    .line 235
    iget v7, v13, LTa/q;->d:F

    .line 236
    .line 237
    const/4 v8, 0x0

    .line 238
    iget v4, v13, LTa/q;->c:F

    .line 239
    .line 240
    const/4 v5, 0x0

    .line 241
    iget v6, v13, LTa/q;->b:I

    .line 242
    .line 243
    move-object v0, p0

    .line 244
    invoke-static/range {v0 .. v11}, LUa/B;->b(Lkotlin/Pair;LV0/n;LI/c;LI/c;FIIFFILz0/n;I)V

    .line 245
    .line 246
    .line 247
    :goto_7
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-eqz v1, :cond_a

    .line 252
    .line 253
    new-instance v2, LUa/h;

    .line 254
    .line 255
    const/4 v3, 0x0

    .line 256
    invoke-direct {v2, v12, v3, p0, v13}, LUa/h;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 260
    .line 261
    :cond_a
    return-void
.end method
