.class public final Ls7/u;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls7/u$a;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;LO0/i;Lmh/w;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;Ls7/b;Loi/a;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v10, p5

    .line 10
    .line 11
    move/from16 v0, p7

    .line 12
    .line 13
    const-string v1, "actionButtonState"

    .line 14
    .line 15
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "colors"

    .line 19
    .line 20
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "onClick"

    .line 24
    .line 25
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v1, 0x47a006

    .line 29
    .line 30
    .line 31
    move-object/from16 v6, p6

    .line 32
    .line 33
    invoke-interface {v6, v1}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    or-int/lit8 v6, v0, 0x6

    .line 38
    .line 39
    and-int/lit8 v7, v0, 0x30

    .line 40
    .line 41
    if-nez v7, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_0

    .line 48
    .line 49
    const/16 v7, 0x20

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/16 v7, 0x10

    .line 53
    .line 54
    :goto_0
    or-int/2addr v6, v7

    .line 55
    :cond_1
    and-int/lit16 v7, v0, 0x180

    .line 56
    .line 57
    if-nez v7, :cond_3

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    const/16 v7, 0x100

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/16 v7, 0x80

    .line 69
    .line 70
    :goto_1
    or-int/2addr v6, v7

    .line 71
    :cond_3
    and-int/lit16 v7, v0, 0xc00

    .line 72
    .line 73
    if-nez v7, :cond_5

    .line 74
    .line 75
    invoke-virtual {v1, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_4

    .line 80
    .line 81
    const/16 v7, 0x800

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    const/16 v7, 0x400

    .line 85
    .line 86
    :goto_2
    or-int/2addr v6, v7

    .line 87
    :cond_5
    and-int/lit16 v7, v0, 0x6000

    .line 88
    .line 89
    if-nez v7, :cond_7

    .line 90
    .line 91
    invoke-virtual {v1, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_6

    .line 96
    .line 97
    const/16 v7, 0x4000

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    const/16 v7, 0x2000

    .line 101
    .line 102
    :goto_3
    or-int/2addr v6, v7

    .line 103
    :cond_7
    const/high16 v7, 0x30000

    .line 104
    .line 105
    and-int/2addr v7, v0

    .line 106
    if-nez v7, :cond_9

    .line 107
    .line 108
    invoke-virtual {v1, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_8

    .line 113
    .line 114
    const/high16 v7, 0x20000

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_8
    const/high16 v7, 0x10000

    .line 118
    .line 119
    :goto_4
    or-int/2addr v6, v7

    .line 120
    :cond_9
    const v7, 0x12493

    .line 121
    .line 122
    .line 123
    and-int/2addr v7, v6

    .line 124
    const v8, 0x12492

    .line 125
    .line 126
    .line 127
    if-ne v7, v8, :cond_b

    .line 128
    .line 129
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    if-nez v7, :cond_a

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_a
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 137
    .line 138
    .line 139
    move-object/from16 v19, v1

    .line 140
    .line 141
    move-object/from16 v1, p0

    .line 142
    .line 143
    goto/16 :goto_9

    .line 144
    .line 145
    :cond_b
    :goto_5
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 146
    .line 147
    sget-object v8, Ls7/u$a;->a:[I

    .line 148
    .line 149
    iget-object v9, v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 150
    .line 151
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    aget v8, v8, v9

    .line 156
    .line 157
    const/4 v9, 0x3

    .line 158
    const/4 v11, 0x1

    .line 159
    if-eq v8, v11, :cond_10

    .line 160
    .line 161
    const/4 v12, 0x2

    .line 162
    if-eq v8, v12, :cond_f

    .line 163
    .line 164
    if-eq v8, v9, :cond_e

    .line 165
    .line 166
    const/4 v12, 0x4

    .line 167
    if-eq v8, v12, :cond_d

    .line 168
    .line 169
    const/4 v12, 0x5

    .line 170
    if-ne v8, v12, :cond_c

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_c
    new-instance v0, Lai/n;

    .line 174
    .line 175
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 176
    .line 177
    .line 178
    throw v0

    .line 179
    :cond_d
    :goto_6
    const v8, 0x7f0804bf

    .line 180
    .line 181
    .line 182
    :goto_7
    move v12, v6

    .line 183
    goto :goto_8

    .line 184
    :cond_e
    const v8, 0x7f0805ea

    .line 185
    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_f
    const v8, 0x7f0805e9

    .line 189
    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_10
    const v8, 0x7f0805e8

    .line 193
    .line 194
    .line 195
    goto :goto_7

    .line 196
    :goto_8
    invoke-static {v7, v5, v3}, Ls7/u;->e(LO0/i;Ls7/b;Lmh/w;)LO0/i;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    sget v13, Ls7/v;->a:F

    .line 201
    .line 202
    new-instance v14, Ls7/r;

    .line 203
    .line 204
    invoke-direct {v14, v4, v2, v5, v8}, Ls7/r;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LO0/i;Ls7/b;I)V

    .line 205
    .line 206
    .line 207
    const v8, -0x15f37d6d

    .line 208
    .line 209
    .line 210
    invoke-static {v8, v11, v14, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 211
    .line 212
    .line 213
    move-result-object v18

    .line 214
    const v8, 0xe000

    .line 215
    .line 216
    .line 217
    shr-int/lit8 v9, v12, 0x3

    .line 218
    .line 219
    and-int/2addr v8, v9

    .line 220
    or-int/lit16 v8, v8, 0x180

    .line 221
    .line 222
    sget v15, Ls7/b;->g:F

    .line 223
    .line 224
    iget v9, v5, Ls7/b;->d:I

    .line 225
    .line 226
    const/16 v17, 0x0

    .line 227
    .line 228
    move-object v11, v7

    .line 229
    const/4 v7, 0x0

    .line 230
    move/from16 v16, v9

    .line 231
    .line 232
    iget-boolean v9, v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->c:Z

    .line 233
    .line 234
    move-object v14, v11

    .line 235
    iget-wide v11, v5, Ls7/b;->a:J

    .line 236
    .line 237
    move/from16 v20, v8

    .line 238
    .line 239
    move v8, v13

    .line 240
    move-object/from16 v19, v14

    .line 241
    .line 242
    iget-wide v13, v5, Ls7/b;->c:J

    .line 243
    .line 244
    const/16 v21, 0x202

    .line 245
    .line 246
    move-object/from16 v22, v19

    .line 247
    .line 248
    move-object/from16 v19, v1

    .line 249
    .line 250
    move-object/from16 v1, v22

    .line 251
    .line 252
    invoke-static/range {v6 .. v21}, LSb/e0;->a(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;Lz0/n;II)V

    .line 253
    .line 254
    .line 255
    :goto_9
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    if-eqz v8, :cond_11

    .line 260
    .line 261
    new-instance v0, Ls7/p;

    .line 262
    .line 263
    move-object/from16 v6, p5

    .line 264
    .line 265
    move/from16 v7, p7

    .line 266
    .line 267
    invoke-direct/range {v0 .. v7}, Ls7/p;-><init>(LO0/i;LO0/i;Lmh/w;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;Ls7/b;Loi/a;I)V

    .line 268
    .line 269
    .line 270
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 271
    .line 272
    :cond_11
    return-void
.end method

.method public static final b(LO0/i;JLz1/X;FFFLjava/lang/String;JLjava/lang/String;Loi/a;Lz0/n;II)V
    .locals 23

    .line 1
    move-object/from16 v6, p10

    .line 2
    .line 3
    move-object/from16 v12, p11

    .line 4
    .line 5
    move/from16 v13, p13

    .line 6
    .line 7
    const-string v0, "text"

    .line 8
    .line 9
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onClick"

    .line 13
    .line 14
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x531f190c

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p12

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    and-int/lit8 v0, v13, 0x6

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    const/4 v2, 0x4

    .line 30
    move-object/from16 v9, p0

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v8, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    move v0, v2

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v0, v1

    .line 43
    :goto_0
    or-int/2addr v0, v13

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v0, v13

    .line 46
    :goto_1
    or-int/lit8 v3, v0, 0x30

    .line 47
    .line 48
    and-int/lit16 v4, v13, 0x180

    .line 49
    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    or-int/lit16 v3, v0, 0xb0

    .line 53
    .line 54
    :cond_2
    const v0, 0x36c00

    .line 55
    .line 56
    .line 57
    or-int/2addr v0, v3

    .line 58
    const/high16 v3, 0x180000

    .line 59
    .line 60
    and-int/2addr v3, v13

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    move-object/from16 v3, p7

    .line 64
    .line 65
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    const/high16 v4, 0x100000

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    const/high16 v4, 0x80000

    .line 75
    .line 76
    :goto_2
    or-int/2addr v0, v4

    .line 77
    goto :goto_3

    .line 78
    :cond_4
    move-object/from16 v3, p7

    .line 79
    .line 80
    :goto_3
    const/high16 v4, 0xc00000

    .line 81
    .line 82
    and-int/2addr v4, v13

    .line 83
    move-wide/from16 v10, p8

    .line 84
    .line 85
    if-nez v4, :cond_6

    .line 86
    .line 87
    invoke-virtual {v8, v10, v11}, Lz0/q;->f(J)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_5

    .line 92
    .line 93
    const/high16 v4, 0x800000

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    const/high16 v4, 0x400000

    .line 97
    .line 98
    :goto_4
    or-int/2addr v0, v4

    .line 99
    :cond_6
    const/high16 v4, 0x6000000

    .line 100
    .line 101
    and-int/2addr v4, v13

    .line 102
    if-nez v4, :cond_8

    .line 103
    .line 104
    const v4, 0x7f0803b4

    .line 105
    .line 106
    .line 107
    invoke-virtual {v8, v4}, Lz0/q;->e(I)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_7

    .line 112
    .line 113
    const/high16 v4, 0x4000000

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    const/high16 v4, 0x2000000

    .line 117
    .line 118
    :goto_5
    or-int/2addr v0, v4

    .line 119
    :cond_8
    const/high16 v4, 0x30000000

    .line 120
    .line 121
    and-int/2addr v4, v13

    .line 122
    if-nez v4, :cond_a

    .line 123
    .line 124
    invoke-virtual {v8, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_9

    .line 129
    .line 130
    const/high16 v4, 0x20000000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_9
    const/high16 v4, 0x10000000

    .line 134
    .line 135
    :goto_6
    or-int/2addr v0, v4

    .line 136
    :cond_a
    and-int/lit8 v4, p14, 0x6

    .line 137
    .line 138
    if-nez v4, :cond_c

    .line 139
    .line 140
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_b

    .line 145
    .line 146
    goto :goto_7

    .line 147
    :cond_b
    move v2, v1

    .line 148
    :goto_7
    or-int v2, p14, v2

    .line 149
    .line 150
    move v14, v2

    .line 151
    goto :goto_8

    .line 152
    :cond_c
    move/from16 v14, p14

    .line 153
    .line 154
    :goto_8
    const v2, 0x12492493

    .line 155
    .line 156
    .line 157
    and-int/2addr v2, v0

    .line 158
    const v4, 0x12492492

    .line 159
    .line 160
    .line 161
    if-ne v2, v4, :cond_e

    .line 162
    .line 163
    and-int/lit8 v2, v14, 0x3

    .line 164
    .line 165
    if-ne v2, v1, :cond_e

    .line 166
    .line 167
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-nez v1, :cond_d

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_d
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 175
    .line 176
    .line 177
    move-wide/from16 v2, p1

    .line 178
    .line 179
    move-object/from16 v4, p3

    .line 180
    .line 181
    move/from16 v5, p4

    .line 182
    .line 183
    move/from16 v6, p5

    .line 184
    .line 185
    move/from16 v7, p6

    .line 186
    .line 187
    move-object v0, v8

    .line 188
    goto/16 :goto_c

    .line 189
    .line 190
    :cond_e
    :goto_9
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 191
    .line 192
    .line 193
    and-int/lit8 v1, v13, 0x1

    .line 194
    .line 195
    if-eqz v1, :cond_10

    .line 196
    .line 197
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-eqz v1, :cond_f

    .line 202
    .line 203
    goto :goto_a

    .line 204
    :cond_f
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 205
    .line 206
    .line 207
    and-int/lit16 v0, v0, -0x381

    .line 208
    .line 209
    move-wide/from16 v1, p1

    .line 210
    .line 211
    move-object/from16 v7, p3

    .line 212
    .line 213
    move/from16 v5, p4

    .line 214
    .line 215
    move/from16 v15, p6

    .line 216
    .line 217
    move/from16 v16, v0

    .line 218
    .line 219
    move/from16 v0, p5

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_10
    :goto_a
    sget-wide v1, LV0/y;->b:J

    .line 223
    .line 224
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 225
    .line 226
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    check-cast v4, Lbc/g;

    .line 231
    .line 232
    iget-object v4, v4, Lbc/g;->r:Lg8/a;

    .line 233
    .line 234
    invoke-virtual {v4, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    and-int/lit16 v0, v0, -0x381

    .line 239
    .line 240
    sget v5, Ls7/v;->c:F

    .line 241
    .line 242
    sget v7, Ls7/v;->d:F

    .line 243
    .line 244
    sget v15, Ls7/v;->b:F

    .line 245
    .line 246
    move/from16 v16, v0

    .line 247
    .line 248
    move v0, v7

    .line 249
    move-object v7, v4

    .line 250
    :goto_b
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 251
    .line 252
    .line 253
    invoke-static {v15}, La0/h;->a(F)La0/g;

    .line 254
    .line 255
    .line 256
    move-result-object v17

    .line 257
    move-wide v3, v1

    .line 258
    move v1, v5

    .line 259
    move v5, v0

    .line 260
    new-instance v0, Ls7/s;

    .line 261
    .line 262
    move-object/from16 v2, p7

    .line 263
    .line 264
    invoke-direct/range {v0 .. v7}, Ls7/s;-><init>(FLjava/lang/String;JFLjava/lang/String;Lz1/X;)V

    .line 265
    .line 266
    .line 267
    move/from16 v21, v1

    .line 268
    .line 269
    move-wide/from16 v18, v3

    .line 270
    .line 271
    move/from16 v22, v5

    .line 272
    .line 273
    move-object/from16 v20, v7

    .line 274
    .line 275
    const v1, 0x428f8a99

    .line 276
    .line 277
    .line 278
    const/4 v2, 0x1

    .line 279
    invoke-static {v1, v2, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    and-int/lit8 v0, v16, 0xe

    .line 284
    .line 285
    or-int/lit16 v0, v0, 0x6000

    .line 286
    .line 287
    shr-int/lit8 v1, v16, 0x12

    .line 288
    .line 289
    and-int/lit8 v1, v1, 0x70

    .line 290
    .line 291
    or-int/2addr v0, v1

    .line 292
    shl-int/lit8 v1, v14, 0x9

    .line 293
    .line 294
    and-int/lit16 v1, v1, 0x1c00

    .line 295
    .line 296
    or-int v7, v0, v1

    .line 297
    .line 298
    move-object v6, v8

    .line 299
    move-object v0, v9

    .line 300
    move-wide v1, v10

    .line 301
    move-object v4, v12

    .line 302
    move-object/from16 v3, v17

    .line 303
    .line 304
    invoke-static/range {v0 .. v7}, LUb/u;->a(LO0/i;JLV0/f0;Loi/a;LH0/h;Lz0/n;I)V

    .line 305
    .line 306
    .line 307
    move-object v0, v6

    .line 308
    move v7, v15

    .line 309
    move-wide/from16 v2, v18

    .line 310
    .line 311
    move-object/from16 v4, v20

    .line 312
    .line 313
    move/from16 v5, v21

    .line 314
    .line 315
    move/from16 v6, v22

    .line 316
    .line 317
    :goto_c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 318
    .line 319
    .line 320
    move-result-object v15

    .line 321
    if-eqz v15, :cond_11

    .line 322
    .line 323
    new-instance v0, Ls7/q;

    .line 324
    .line 325
    move-object/from16 v1, p0

    .line 326
    .line 327
    move-object/from16 v8, p7

    .line 328
    .line 329
    move-wide/from16 v9, p8

    .line 330
    .line 331
    move-object/from16 v11, p10

    .line 332
    .line 333
    move-object/from16 v12, p11

    .line 334
    .line 335
    move/from16 v14, p14

    .line 336
    .line 337
    invoke-direct/range {v0 .. v14}, Ls7/q;-><init>(LO0/i;JLz1/X;FFFLjava/lang/String;JLjava/lang/String;Loi/a;II)V

    .line 338
    .line 339
    .line 340
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 341
    .line 342
    :cond_11
    return-void
.end method

.method public static final c(IJLO0/i;Loi/a;Lz0/n;)V
    .locals 20

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    const-string v0, "onClick"

    .line 8
    .line 9
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x79293b9b

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p5

    .line 16
    .line 17
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    and-int/lit8 v2, v1, 0x6

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x2

    .line 34
    :goto_0
    or-int/2addr v2, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v2, v1

    .line 37
    :goto_1
    and-int/lit8 v3, v1, 0x30

    .line 38
    .line 39
    move-wide/from16 v13, p1

    .line 40
    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0, v13, v14}, Lz0/q;->f(J)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    const/16 v3, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v3, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v2, v3

    .line 55
    :cond_3
    and-int/lit16 v3, v1, 0x180

    .line 56
    .line 57
    if-nez v3, :cond_5

    .line 58
    .line 59
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_4

    .line 64
    .line 65
    const/16 v3, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v3, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v2, v3

    .line 71
    :cond_5
    and-int/lit16 v3, v2, 0x93

    .line 72
    .line 73
    const/16 v6, 0x92

    .line 74
    .line 75
    if-ne v3, v6, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_6

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 85
    .line 86
    .line 87
    move-object/from16 v17, v0

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    :goto_4
    sget v3, Ls7/v;->e:F

    .line 91
    .line 92
    sget v6, Ls7/v;->a:F

    .line 93
    .line 94
    invoke-static {v4, v3, v6}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const v6, 0x7f1407d1

    .line 99
    .line 100
    .line 101
    invoke-static {v0, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v15

    .line 105
    invoke-static {v0, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    shl-int/lit8 v6, v2, 0x12

    .line 110
    .line 111
    const/high16 v7, 0x1c00000

    .line 112
    .line 113
    and-int/2addr v6, v7

    .line 114
    const/high16 v7, 0x6000000

    .line 115
    .line 116
    or-int v18, v6, v7

    .line 117
    .line 118
    shr-int/lit8 v2, v2, 0x6

    .line 119
    .line 120
    and-int/lit8 v19, v2, 0xe

    .line 121
    .line 122
    const/4 v10, 0x0

    .line 123
    const/4 v11, 0x0

    .line 124
    const-wide/16 v6, 0x0

    .line 125
    .line 126
    const/4 v8, 0x0

    .line 127
    const/4 v9, 0x0

    .line 128
    move-object/from16 v17, v0

    .line 129
    .line 130
    move-object/from16 v16, v5

    .line 131
    .line 132
    move-object v5, v3

    .line 133
    invoke-static/range {v5 .. v19}, Ls7/u;->b(LO0/i;JLz1/X;FFFLjava/lang/String;JLjava/lang/String;Loi/a;Lz0/n;II)V

    .line 134
    .line 135
    .line 136
    :goto_5
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v6, :cond_8

    .line 141
    .line 142
    new-instance v0, Ls7/o;

    .line 143
    .line 144
    move-wide/from16 v2, p1

    .line 145
    .line 146
    move-object/from16 v5, p4

    .line 147
    .line 148
    invoke-direct/range {v0 .. v5}, Ls7/o;-><init>(IJLO0/i;Loi/a;)V

    .line 149
    .line 150
    .line 151
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 152
    .line 153
    :cond_8
    return-void
.end method

.method public static final d(LO0/i;Lmh/w;Ls7/b;Loi/a;Lz0/n;I)V
    .locals 20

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
    move/from16 v0, p5

    .line 10
    .line 11
    const-string v5, "colors"

    .line 12
    .line 13
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v5, "onClick"

    .line 17
    .line 18
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v5, 0x772f6bb

    .line 22
    .line 23
    .line 24
    move-object/from16 v6, p4

    .line 25
    .line 26
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    and-int/lit8 v6, v0, 0x6

    .line 31
    .line 32
    if-nez v6, :cond_1

    .line 33
    .line 34
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_0

    .line 39
    .line 40
    const/4 v6, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v6, 0x2

    .line 43
    :goto_0
    or-int/2addr v6, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v6, v0

    .line 46
    :goto_1
    and-int/lit8 v7, v0, 0x30

    .line 47
    .line 48
    if-nez v7, :cond_3

    .line 49
    .line 50
    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_2

    .line 55
    .line 56
    const/16 v7, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v7, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v6, v7

    .line 62
    :cond_3
    and-int/lit16 v7, v0, 0x180

    .line 63
    .line 64
    if-nez v7, :cond_5

    .line 65
    .line 66
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    const/16 v7, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 v7, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v6, v7

    .line 78
    :cond_5
    and-int/lit16 v7, v0, 0xc00

    .line 79
    .line 80
    if-nez v7, :cond_7

    .line 81
    .line 82
    invoke-virtual {v5, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_6

    .line 87
    .line 88
    const/16 v7, 0x800

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    const/16 v7, 0x400

    .line 92
    .line 93
    :goto_4
    or-int/2addr v6, v7

    .line 94
    :cond_7
    and-int/lit16 v7, v6, 0x493

    .line 95
    .line 96
    const/16 v8, 0x492

    .line 97
    .line 98
    if-ne v7, v8, :cond_9

    .line 99
    .line 100
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-nez v7, :cond_8

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_8
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 108
    .line 109
    .line 110
    move-object/from16 v17, v5

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_9
    :goto_5
    invoke-static {v1, v3, v2}, Ls7/u;->e(LO0/i;Ls7/b;Lmh/w;)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    move v7, v6

    .line 118
    sget v6, Ls7/v;->a:F

    .line 119
    .line 120
    new-instance v8, Ls7/t;

    .line 121
    .line 122
    invoke-direct {v8, v3}, Ls7/t;-><init>(Ls7/b;)V

    .line 123
    .line 124
    .line 125
    const v9, 0xb736f88

    .line 126
    .line 127
    .line 128
    const/4 v10, 0x1

    .line 129
    invoke-static {v9, v10, v8, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 130
    .line 131
    .line 132
    move-result-object v16

    .line 133
    shl-int/lit8 v7, v7, 0x3

    .line 134
    .line 135
    const v8, 0xe000

    .line 136
    .line 137
    .line 138
    and-int/2addr v7, v8

    .line 139
    or-int/lit16 v7, v7, 0x180

    .line 140
    .line 141
    sget v13, Ls7/b;->g:F

    .line 142
    .line 143
    iget v14, v3, Ls7/b;->d:I

    .line 144
    .line 145
    const/4 v15, 0x0

    .line 146
    move-object/from16 v17, v5

    .line 147
    .line 148
    const/4 v5, 0x0

    .line 149
    move/from16 v18, v7

    .line 150
    .line 151
    const/4 v7, 0x0

    .line 152
    iget-wide v9, v3, Ls7/b;->a:J

    .line 153
    .line 154
    iget-wide v11, v3, Ls7/b;->c:J

    .line 155
    .line 156
    const/16 v19, 0x20a

    .line 157
    .line 158
    move-object/from16 v8, p3

    .line 159
    .line 160
    invoke-static/range {v4 .. v19}, LSb/e0;->a(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;Lz0/n;II)V

    .line 161
    .line 162
    .line 163
    :goto_6
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    if-eqz v7, :cond_a

    .line 168
    .line 169
    new-instance v0, LSb/d1;

    .line 170
    .line 171
    const/4 v6, 0x1

    .line 172
    move-object/from16 v4, p3

    .line 173
    .line 174
    move/from16 v5, p5

    .line 175
    .line 176
    invoke-direct/range {v0 .. v6}, LSb/d1;-><init>(LO0/i;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 177
    .line 178
    .line 179
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 180
    .line 181
    :cond_a
    return-void
.end method

.method public static final e(LO0/i;Ls7/b;Lmh/w;)LO0/i;
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "colors"

    .line 7
    .line 8
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, La0/h;->a:La0/g;

    .line 12
    .line 13
    invoke-static {p0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v1, Lmh/x;

    .line 18
    .line 19
    new-instance v4, Lmh/z;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    move-object v5, v2

    .line 23
    iget-wide v2, p1, Ls7/b;->b:J

    .line 24
    .line 25
    iget p1, p1, Ls7/b;->d:I

    .line 26
    .line 27
    invoke-direct {v4, v2, v3, p1, v5}, Lmh/z;-><init>(JILV0/v;)V

    .line 28
    .line 29
    .line 30
    sget v5, Ls7/b;->h:F

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/16 v7, 0x10

    .line 34
    .line 35
    invoke-direct/range {v1 .. v7}, Lmh/x;-><init>(JLmh/z;FFI)V

    .line 36
    .line 37
    .line 38
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance p1, LK/p;

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    invoke-direct {p1, v0}, LK/p;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-static {p0, p2, v1, p1}, Lmh/h;->a(LO0/i;Lmh/w;Lmh/x;Loi/l;)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method
