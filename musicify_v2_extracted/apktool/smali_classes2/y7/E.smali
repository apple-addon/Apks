.class public final Ly7/E;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILz0/n;I)V
    .locals 20

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x1c4467c4

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v10

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x2

    .line 24
    :goto_0
    or-int/2addr v2, v1

    .line 25
    invoke-virtual {v10, v0}, Lz0/q;->e(I)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/16 v5, 0x20

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    move v3, v5

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v3, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v2, v3

    .line 38
    and-int/lit8 v3, v2, 0x13

    .line 39
    .line 40
    const/16 v6, 0x12

    .line 41
    .line 42
    if-ne v3, v6, :cond_3

    .line 43
    .line 44
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_3
    :goto_2
    const v3, -0x4db9faa7

    .line 57
    .line 58
    .line 59
    invoke-virtual {v10, v3}, Lz0/q;->P(I)V

    .line 60
    .line 61
    .line 62
    and-int/lit8 v3, v2, 0x70

    .line 63
    .line 64
    const/4 v13, 0x1

    .line 65
    const/4 v6, 0x0

    .line 66
    if-ne v3, v5, :cond_4

    .line 67
    .line 68
    move v3, v13

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move v3, v6

    .line 71
    :goto_3
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    if-nez v3, :cond_5

    .line 76
    .line 77
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 78
    .line 79
    if-ne v5, v3, :cond_6

    .line 80
    .line 81
    :cond_5
    new-instance v3, Lq8/W2;

    .line 82
    .line 83
    invoke-direct {v3}, Lq8/W2;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v0}, Lq8/W2;->t(I)I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_6
    check-cast v5, Ljava/lang/Number;

    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 104
    .line 105
    .line 106
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 107
    .line 108
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 109
    .line 110
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Lbc/l;

    .line 115
    .line 116
    iget v15, v3, Lbc/l;->b:F

    .line 117
    .line 118
    sget v17, Ly7/G;->k:F

    .line 119
    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    const/16 v18, 0x0

    .line 123
    .line 124
    const/16 v19, 0xa

    .line 125
    .line 126
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    sget v5, Ly7/G;->j:F

    .line 131
    .line 132
    invoke-static {v3, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 137
    .line 138
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    iget-wide v6, v10, Lz0/q;->T:J

    .line 143
    .line 144
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-static {v3, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 157
    .line 158
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 162
    .line 163
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 164
    .line 165
    .line 166
    iget-boolean v11, v10, Lz0/q;->S:Z

    .line 167
    .line 168
    if-eqz v11, :cond_7

    .line 169
    .line 170
    invoke-virtual {v10, v9}, Lz0/q;->H(Loi/a;)V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_7
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 175
    .line 176
    .line 177
    :goto_4
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 178
    .line 179
    invoke-static {v5, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 183
    .line 184
    invoke-static {v7, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 192
    .line 193
    invoke-static {v10, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 194
    .line 195
    .line 196
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 197
    .line 198
    invoke-static {v10, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 199
    .line 200
    .line 201
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 202
    .line 203
    invoke-static {v3, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    sget-object v3, LS/q;->a:LS/q;

    .line 207
    .line 208
    invoke-virtual {v3}, LS/q;->b()LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    sget v5, Ly7/G;->l:F

    .line 213
    .line 214
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    invoke-static {v3, v5}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 223
    .line 224
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    check-cast v5, Lbc/a;

    .line 229
    .line 230
    iget-wide v5, v5, Lbc/a;->y:J

    .line 231
    .line 232
    new-instance v7, LV0/y;

    .line 233
    .line 234
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 235
    .line 236
    .line 237
    shl-int/lit8 v2, v2, 0x3

    .line 238
    .line 239
    and-int/lit8 v2, v2, 0x70

    .line 240
    .line 241
    or-int/lit16 v11, v2, 0x180

    .line 242
    .line 243
    const/4 v6, 0x0

    .line 244
    const/4 v9, 0x0

    .line 245
    const/high16 v5, 0x3f800000    # 1.0f

    .line 246
    .line 247
    const/16 v12, 0x48

    .line 248
    .line 249
    invoke-static/range {v3 .. v12}, Lv7/p;->b(LO0/i;Ljava/lang/String;FLm1/k;LV0/y;ILoi/l;Lz0/n;II)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    :goto_5
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    if-eqz v2, :cond_8

    .line 260
    .line 261
    new-instance v3, Ly7/y;

    .line 262
    .line 263
    invoke-direct {v3, v0, v1}, Ly7/y;-><init>(II)V

    .line 264
    .line 265
    .line 266
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 267
    .line 268
    :cond_8
    return-void
.end method

.method public static final b(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    move-object/from16 v9, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v14, p6

    .line 14
    .line 15
    move-object/from16 v15, p7

    .line 16
    .line 17
    move-object/from16 v11, p8

    .line 18
    .line 19
    const-string v2, "state"

    .line 20
    .line 21
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "item"

    .line 25
    .line 26
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "colors"

    .line 30
    .line 31
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v2, "layoutSpec"

    .line 35
    .line 36
    invoke-static {v14, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v2, "divider"

    .line 40
    .line 41
    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v2, "onEvent"

    .line 45
    .line 46
    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const v2, -0x513e9239

    .line 50
    .line 51
    .line 52
    move-object/from16 v3, p9

    .line 53
    .line 54
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 55
    .line 56
    .line 57
    move-result-object v12

    .line 58
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    const/4 v2, 0x4

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v2, 0x2

    .line 67
    :goto_0
    or-int v2, p10, v2

    .line 68
    .line 69
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    const/16 v3, 0x20

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/16 v3, 0x10

    .line 79
    .line 80
    :goto_1
    or-int/2addr v2, v3

    .line 81
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_2

    .line 86
    .line 87
    const/16 v3, 0x100

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    const/16 v3, 0x80

    .line 91
    .line 92
    :goto_2
    or-int/2addr v2, v3

    .line 93
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_3

    .line 98
    .line 99
    const/16 v3, 0x800

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    const/16 v3, 0x400

    .line 103
    .line 104
    :goto_3
    or-int/2addr v2, v3

    .line 105
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    const/16 v3, 0x4000

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    const/16 v3, 0x2000

    .line 115
    .line 116
    :goto_4
    or-int/2addr v2, v3

    .line 117
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_5

    .line 122
    .line 123
    const/high16 v3, 0x20000

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_5
    const/high16 v3, 0x10000

    .line 127
    .line 128
    :goto_5
    or-int/2addr v2, v3

    .line 129
    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_6

    .line 134
    .line 135
    const/high16 v3, 0x100000

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :cond_6
    const/high16 v3, 0x80000

    .line 139
    .line 140
    :goto_6
    or-int/2addr v2, v3

    .line 141
    invoke-virtual {v12, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_7

    .line 146
    .line 147
    const/high16 v3, 0x800000

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_7
    const/high16 v3, 0x400000

    .line 151
    .line 152
    :goto_7
    or-int/2addr v2, v3

    .line 153
    invoke-virtual {v12, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_8

    .line 158
    .line 159
    const/high16 v3, 0x4000000

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_8
    const/high16 v3, 0x2000000

    .line 163
    .line 164
    :goto_8
    or-int/2addr v2, v3

    .line 165
    const v3, 0x2492493

    .line 166
    .line 167
    .line 168
    and-int/2addr v3, v2

    .line 169
    const v4, 0x2492492

    .line 170
    .line 171
    .line 172
    if-ne v3, v4, :cond_a

    .line 173
    .line 174
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-nez v3, :cond_9

    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_9
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_d

    .line 185
    .line 186
    :cond_a
    :goto_9
    iget-boolean v3, v8, Ly7/P;->a:Z

    .line 187
    .line 188
    const/4 v4, 0x1

    .line 189
    xor-int/2addr v3, v4

    .line 190
    move/from16 v16, v3

    .line 191
    .line 192
    iget-object v3, v9, LD7/h;->d:LD7/t;

    .line 193
    .line 194
    instance-of v7, v3, LD7/t$a;

    .line 195
    .line 196
    if-eqz v7, :cond_b

    .line 197
    .line 198
    sget v10, Ly7/G;->g:F

    .line 199
    .line 200
    :goto_a
    move/from16 v17, v10

    .line 201
    .line 202
    goto :goto_b

    .line 203
    :cond_b
    sget v10, Ly7/G;->h:F

    .line 204
    .line 205
    goto :goto_a

    .line 206
    :goto_b
    const-string v10, "com.apple.android.music:id/collection_list_item"

    .line 207
    .line 208
    invoke-static {v1, v10, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    shr-int/lit8 v18, v2, 0x3

    .line 213
    .line 214
    const v13, 0xff80

    .line 215
    .line 216
    .line 217
    and-int v13, v18, v13

    .line 218
    .line 219
    shr-int/lit8 v2, v2, 0x9

    .line 220
    .line 221
    const/high16 v19, 0x70000

    .line 222
    .line 223
    and-int v2, v2, v19

    .line 224
    .line 225
    or-int/2addr v13, v2

    .line 226
    move v2, v7

    .line 227
    iget-object v7, v0, Ly7/Q;->a:Ly7/F;

    .line 228
    .line 229
    move-object/from16 v22, v10

    .line 230
    .line 231
    move-object v10, v6

    .line 232
    move-object/from16 v6, v22

    .line 233
    .line 234
    invoke-static/range {v6 .. v13}, Ly7/E;->f(LO0/i;Ly7/F;Ly7/P;LD7/h;LSb/z5;Loi/l;Lz0/n;I)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v13

    .line 238
    move-object v6, v10

    .line 239
    move-object v10, v7

    .line 240
    iget-object v7, v0, Ly7/Q;->c:LSb/J5;

    .line 241
    .line 242
    invoke-virtual {v6, v7}, LSb/z5;->a(LSb/J5;)J

    .line 243
    .line 244
    .line 245
    move-result-wide v19

    .line 246
    if-eqz v2, :cond_c

    .line 247
    .line 248
    sget v2, Ly7/G;->d:F

    .line 249
    .line 250
    goto :goto_c

    .line 251
    :cond_c
    sget v2, Ly7/G;->c:F

    .line 252
    .line 253
    :goto_c
    invoke-static {v12}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    if-eqz v7, :cond_d

    .line 258
    .line 259
    sget v7, Ly7/G;->f:F

    .line 260
    .line 261
    add-float/2addr v2, v7

    .line 262
    :cond_d
    move v11, v2

    .line 263
    new-instance v2, Ly7/A;

    .line 264
    .line 265
    move v7, v4

    .line 266
    iget-object v4, v9, LD7/h;->c:LD7/n;

    .line 267
    .line 268
    iget-boolean v8, v0, Ly7/Q;->b:Z

    .line 269
    .line 270
    move v0, v7

    .line 271
    move/from16 v7, v16

    .line 272
    .line 273
    invoke-direct/range {v2 .. v8}, Ly7/A;-><init>(LD7/t;LD7/n;LD7/u;LSb/z5;ZZ)V

    .line 274
    .line 275
    .line 276
    const v3, -0x11ceefa8

    .line 277
    .line 278
    .line 279
    invoke-static {v3, v0, v2, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 280
    .line 281
    .line 282
    move-result-object v16

    .line 283
    new-instance v2, Ly7/B;

    .line 284
    .line 285
    invoke-direct {v2, v4, v6, v7, v14}, Ly7/B;-><init>(LD7/n;LSb/z5;ZLSb/B5;)V

    .line 286
    .line 287
    .line 288
    const v3, 0xb1408f7

    .line 289
    .line 290
    .line 291
    invoke-static {v3, v0, v2, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 292
    .line 293
    .line 294
    move-result-object v21

    .line 295
    new-instance v2, Ly7/C;

    .line 296
    .line 297
    move-object/from16 v4, p1

    .line 298
    .line 299
    move-object v3, v9

    .line 300
    move-object v5, v10

    .line 301
    move-object v8, v14

    .line 302
    move-object/from16 v9, p8

    .line 303
    .line 304
    invoke-direct/range {v2 .. v9}, Ly7/C;-><init>(LD7/h;LD7/u;Ly7/F;LSb/z5;ZLSb/B5;Loi/l;)V

    .line 305
    .line 306
    .line 307
    move-object v3, v2

    .line 308
    move-object v2, v6

    .line 309
    const v4, 0x27f70196

    .line 310
    .line 311
    .line 312
    invoke-static {v4, v0, v3, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    const/high16 v3, 0x380000

    .line 317
    .line 318
    and-int v3, v18, v3

    .line 319
    .line 320
    const/high16 v4, 0x36c00000

    .line 321
    .line 322
    or-int/2addr v3, v4

    .line 323
    iget-wide v6, v2, LSb/z5;->i:J

    .line 324
    .line 325
    const/4 v9, 0x0

    .line 326
    move v8, v11

    .line 327
    move-object v14, v12

    .line 328
    move-object v2, v13

    .line 329
    move-object v10, v15

    .line 330
    move-object/from16 v11, v16

    .line 331
    .line 332
    move-wide/from16 v4, v19

    .line 333
    .line 334
    move-object/from16 v12, v21

    .line 335
    .line 336
    move-object v13, v0

    .line 337
    move v15, v3

    .line 338
    move/from16 v3, v17

    .line 339
    .line 340
    invoke-static/range {v2 .. v15}, LSb/I5;->a(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 341
    .line 342
    .line 343
    move-object v12, v14

    .line 344
    :goto_d
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 345
    .line 346
    .line 347
    move-result-object v11

    .line 348
    if-eqz v11, :cond_e

    .line 349
    .line 350
    new-instance v0, Ly7/w;

    .line 351
    .line 352
    move-object/from16 v2, p1

    .line 353
    .line 354
    move-object/from16 v3, p2

    .line 355
    .line 356
    move-object/from16 v4, p3

    .line 357
    .line 358
    move-object/from16 v5, p4

    .line 359
    .line 360
    move-object/from16 v6, p5

    .line 361
    .line 362
    move-object/from16 v7, p6

    .line 363
    .line 364
    move-object/from16 v8, p7

    .line 365
    .line 366
    move-object/from16 v9, p8

    .line 367
    .line 368
    move/from16 v10, p10

    .line 369
    .line 370
    invoke-direct/range {v0 .. v10}, Ly7/w;-><init>(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;I)V

    .line 371
    .line 372
    .line 373
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 374
    .line 375
    :cond_e
    return-void
.end method

.method public static final c(LO0/i;LD7/t;LD7/n;LD7/u;LSb/z5;ZZLz0/n;I)V
    .locals 21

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
    move/from16 v6, p5

    .line 10
    .line 11
    const v0, 0x220c1263

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p7

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    or-int/lit8 v0, p8, 0x6

    .line 21
    .line 22
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 v1, 0x10

    .line 32
    .line 33
    :goto_0
    or-int/2addr v0, v1

    .line 34
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/16 v1, 0x100

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v1, 0x80

    .line 44
    .line 45
    :goto_1
    or-int/2addr v0, v1

    .line 46
    invoke-virtual {v14, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const/16 v1, 0x800

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v1, 0x400

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v1

    .line 58
    invoke-virtual {v14, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    const/16 v1, 0x4000

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v1, 0x2000

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v1

    .line 70
    invoke-virtual {v14, v6}, Lz0/q;->c(Z)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    const/high16 v1, 0x20000

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const/high16 v1, 0x10000

    .line 80
    .line 81
    :goto_4
    or-int/2addr v0, v1

    .line 82
    move/from16 v1, p6

    .line 83
    .line 84
    invoke-virtual {v14, v1}, Lz0/q;->c(Z)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_5

    .line 89
    .line 90
    const/high16 v7, 0x100000

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    const/high16 v7, 0x80000

    .line 94
    .line 95
    :goto_5
    or-int/2addr v0, v7

    .line 96
    const v7, 0x92493

    .line 97
    .line 98
    .line 99
    and-int/2addr v7, v0

    .line 100
    const v8, 0x92492

    .line 101
    .line 102
    .line 103
    if-ne v7, v8, :cond_7

    .line 104
    .line 105
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-nez v7, :cond_6

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_6
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 113
    .line 114
    .line 115
    move-object/from16 v1, p0

    .line 116
    .line 117
    goto/16 :goto_a

    .line 118
    .line 119
    :cond_7
    :goto_6
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 120
    .line 121
    instance-of v8, v2, LD7/t$b;

    .line 122
    .line 123
    instance-of v9, v4, LD7/u$a;

    .line 124
    .line 125
    if-eqz v9, :cond_8

    .line 126
    .line 127
    move-object v9, v4

    .line 128
    check-cast v9, LD7/u$a;

    .line 129
    .line 130
    iget-boolean v9, v9, LD7/u$a;->d:Z

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_8
    sget-object v9, LD7/u$b;->a:LD7/u$b;

    .line 134
    .line 135
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eqz v9, :cond_c

    .line 140
    .line 141
    const/4 v9, 0x0

    .line 142
    :goto_7
    if-eqz v8, :cond_9

    .line 143
    .line 144
    sget v10, Ly7/G;->n:F

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_9
    sget v10, Ly7/G;->m:F

    .line 148
    .line 149
    :goto_8
    invoke-static {v10, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->h(FLz0/n;)F

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    sget-object v11, LO0/c$a;->k:LO0/e$b;

    .line 154
    .line 155
    sget-object v12, LS/e;->b:LS/e$d;

    .line 156
    .line 157
    const/16 v13, 0x36

    .line 158
    .line 159
    invoke-static {v12, v11, v14, v13}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    iget-wide v12, v14, Lz0/q;->T:J

    .line 164
    .line 165
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    invoke-static {v7, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v15

    .line 177
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 178
    .line 179
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    move/from16 p7, v0

    .line 183
    .line 184
    sget-object v0, Lo1/g$a;->b:Lo1/E$a;

    .line 185
    .line 186
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 187
    .line 188
    .line 189
    iget-boolean v1, v14, Lz0/q;->S:Z

    .line 190
    .line 191
    if-eqz v1, :cond_a

    .line 192
    .line 193
    invoke-virtual {v14, v0}, Lz0/q;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_a
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 198
    .line 199
    .line 200
    :goto_9
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {v11, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v13, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {v14, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {v14, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {v15, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 230
    .line 231
    invoke-virtual {v14, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Lbc/l;

    .line 236
    .line 237
    iget v0, v0, Lbc/l;->b:F

    .line 238
    .line 239
    invoke-static {v7, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    sget v18, LSb/v3;->b:F

    .line 244
    .line 245
    const/16 v17, 0x0

    .line 246
    .line 247
    const/16 v19, 0x0

    .line 248
    .line 249
    const/16 v16, 0x0

    .line 250
    .line 251
    const/16 v20, 0xb

    .line 252
    .line 253
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    iget-boolean v1, v3, LD7/n;->i:Z

    .line 258
    .line 259
    invoke-static {v1, v9}, LSb/z3;->d(ZZ)LSb/A3;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    iget-object v1, v5, LSb/z5;->f:Lbc/s;

    .line 264
    .line 265
    invoke-virtual {v1, v6}, Lbc/s;->a(Z)J

    .line 266
    .line 267
    .line 268
    move-result-wide v11

    .line 269
    iget-object v1, v5, LSb/z5;->f:Lbc/s;

    .line 270
    .line 271
    invoke-virtual {v1, v6}, Lbc/s;->a(Z)J

    .line 272
    .line 273
    .line 274
    move-result-wide v15

    .line 275
    move v1, v10

    .line 276
    move-wide v10, v11

    .line 277
    move-wide v12, v15

    .line 278
    const/16 v16, 0x2

    .line 279
    .line 280
    move v15, v8

    .line 281
    const/4 v8, 0x0

    .line 282
    move/from16 v17, v15

    .line 283
    .line 284
    const/4 v15, 0x0

    .line 285
    move-object/from16 p0, v7

    .line 286
    .line 287
    move-object v7, v0

    .line 288
    move v0, v1

    .line 289
    move/from16 v1, v17

    .line 290
    .line 291
    invoke-static/range {v7 .. v16}, LSb/z3;->c(LO0/i;LO0/i;LSb/A3;JJLz0/n;II)V

    .line 292
    .line 293
    .line 294
    sget v11, Ly7/G;->o:F

    .line 295
    .line 296
    const/4 v10, 0x0

    .line 297
    const/4 v12, 0x0

    .line 298
    const/4 v9, 0x0

    .line 299
    const/16 v13, 0xb

    .line 300
    .line 301
    move-object/from16 v8, p0

    .line 302
    .line 303
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    move-object/from16 v17, v8

    .line 308
    .line 309
    invoke-static {v7, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    const-string v7, "<this>"

    .line 314
    .line 315
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    new-instance v7, Lcom/apple/android/music/utils/d0;

    .line 319
    .line 320
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 321
    .line 322
    .line 323
    invoke-static {v0, v7}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    sget-object v10, LO0/c$a;->h:LO0/e;

    .line 328
    .line 329
    invoke-static/range {p6 .. p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    new-instance v0, Ly7/D;

    .line 334
    .line 335
    invoke-direct {v0, v5, v6, v2, v1}, Ly7/D;-><init>(LSb/z5;ZLD7/t;Z)V

    .line 336
    .line 337
    .line 338
    const v1, -0x511d1da4

    .line 339
    .line 340
    .line 341
    const/4 v9, 0x1

    .line 342
    invoke-static {v1, v9, v0, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 343
    .line 344
    .line 345
    move-result-object v13

    .line 346
    shr-int/lit8 v0, p7, 0x12

    .line 347
    .line 348
    and-int/lit8 v0, v0, 0xe

    .line 349
    .line 350
    const v1, 0x180c00

    .line 351
    .line 352
    .line 353
    or-int v15, v0, v1

    .line 354
    .line 355
    const/4 v11, 0x0

    .line 356
    const/4 v12, 0x0

    .line 357
    move v0, v9

    .line 358
    const/4 v9, 0x0

    .line 359
    const/16 v16, 0x34

    .line 360
    .line 361
    invoke-static/range {v7 .. v16}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 365
    .line 366
    .line 367
    move-object/from16 v1, v17

    .line 368
    .line 369
    :goto_a
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 370
    .line 371
    .line 372
    move-result-object v9

    .line 373
    if-eqz v9, :cond_b

    .line 374
    .line 375
    new-instance v0, Ly7/x;

    .line 376
    .line 377
    move/from16 v7, p6

    .line 378
    .line 379
    move/from16 v8, p8

    .line 380
    .line 381
    invoke-direct/range {v0 .. v8}, Ly7/x;-><init>(LO0/i;LD7/t;LD7/n;LD7/u;LSb/z5;ZZI)V

    .line 382
    .line 383
    .line 384
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 385
    .line 386
    :cond_b
    return-void

    .line 387
    :cond_c
    new-instance v0, Lai/n;

    .line 388
    .line 389
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 390
    .line 391
    .line 392
    throw v0
.end method

.method public static final d(LO0/i;LD7/h;LD7/u;Ly7/F;LSb/z5;ZZLoi/l;Lz0/n;I)V
    .locals 39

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
    move/from16 v6, p5

    .line 10
    .line 11
    move/from16 v7, p6

    .line 12
    .line 13
    move-object/from16 v8, p7

    .line 14
    .line 15
    const/4 v9, 0x6

    .line 16
    const-string v10, "item"

    .line 17
    .line 18
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v10, "state"

    .line 22
    .line 23
    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v10, "mode"

    .line 27
    .line 28
    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v10, "colors"

    .line 32
    .line 33
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v10, "onEvent"

    .line 37
    .line 38
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const v10, 0xd8208f2

    .line 42
    .line 43
    .line 44
    move-object/from16 v11, p8

    .line 45
    .line 46
    invoke-interface {v11, v10}, Lz0/n;->i(I)Lz0/q;

    .line 47
    .line 48
    .line 49
    move-result-object v10

    .line 50
    or-int/lit8 v11, p9, 0x6

    .line 51
    .line 52
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v12

    .line 56
    if-eqz v12, :cond_0

    .line 57
    .line 58
    const/16 v12, 0x20

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/16 v12, 0x10

    .line 62
    .line 63
    :goto_0
    or-int/2addr v11, v12

    .line 64
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v12

    .line 68
    if-eqz v12, :cond_1

    .line 69
    .line 70
    const/16 v12, 0x100

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/16 v12, 0x80

    .line 74
    .line 75
    :goto_1
    or-int/2addr v11, v12

    .line 76
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_2

    .line 81
    .line 82
    const/16 v12, 0x800

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/16 v12, 0x400

    .line 86
    .line 87
    :goto_2
    or-int/2addr v11, v12

    .line 88
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v12

    .line 92
    if-eqz v12, :cond_3

    .line 93
    .line 94
    const/16 v12, 0x4000

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    const/16 v12, 0x2000

    .line 98
    .line 99
    :goto_3
    or-int/2addr v11, v12

    .line 100
    invoke-virtual {v10, v6}, Lz0/q;->c(Z)Z

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    if-eqz v12, :cond_4

    .line 105
    .line 106
    const/high16 v12, 0x20000

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_4
    const/high16 v12, 0x10000

    .line 110
    .line 111
    :goto_4
    or-int/2addr v11, v12

    .line 112
    invoke-virtual {v10, v7}, Lz0/q;->c(Z)Z

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    if-eqz v12, :cond_5

    .line 117
    .line 118
    const/high16 v12, 0x100000

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_5
    const/high16 v12, 0x80000

    .line 122
    .line 123
    :goto_5
    or-int/2addr v11, v12

    .line 124
    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    if-eqz v12, :cond_6

    .line 129
    .line 130
    const/high16 v12, 0x800000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_6
    const/high16 v12, 0x400000

    .line 134
    .line 135
    :goto_6
    or-int v36, v11, v12

    .line 136
    .line 137
    const v11, 0x492493

    .line 138
    .line 139
    .line 140
    and-int v11, v36, v11

    .line 141
    .line 142
    const v12, 0x492492

    .line 143
    .line 144
    .line 145
    if-ne v11, v12, :cond_8

    .line 146
    .line 147
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    if-nez v11, :cond_7

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_7
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 155
    .line 156
    .line 157
    move-object/from16 v1, p0

    .line 158
    .line 159
    move-object v11, v10

    .line 160
    goto/16 :goto_1a

    .line 161
    .line 162
    :cond_8
    :goto_7
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 163
    .line 164
    instance-of v12, v3, LD7/u$a;

    .line 165
    .line 166
    if-eqz v12, :cond_a

    .line 167
    .line 168
    move-object v15, v3

    .line 169
    check-cast v15, LD7/u$a;

    .line 170
    .line 171
    iget-object v13, v15, LD7/u$a;->b:Ljava/lang/Float;

    .line 172
    .line 173
    if-eqz v13, :cond_9

    .line 174
    .line 175
    sget-object v13, LD7/o;->a:LD7/o$b;

    .line 176
    .line 177
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    sget-object v13, LD7/o$b;->d:LD7/o$a;

    .line 181
    .line 182
    goto :goto_8

    .line 183
    :cond_9
    iget-object v13, v15, LD7/u$a;->a:LD7/o;

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_a
    sget-object v13, LD7/u$b;->a:LD7/u$b;

    .line 187
    .line 188
    invoke-virtual {v3, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    if-eqz v13, :cond_29

    .line 193
    .line 194
    sget-object v13, LD7/o$c;->b:LD7/o$c;

    .line 195
    .line 196
    :goto_8
    if-eqz v12, :cond_b

    .line 197
    .line 198
    move-object v15, v3

    .line 199
    check-cast v15, LD7/u$a;

    .line 200
    .line 201
    iget-object v15, v15, LD7/u$a;->b:Ljava/lang/Float;

    .line 202
    .line 203
    :goto_9
    const/16 v37, 0x1

    .line 204
    .line 205
    goto :goto_a

    .line 206
    :cond_b
    sget-object v15, LD7/u$b;->a:LD7/u$b;

    .line 207
    .line 208
    invoke-virtual {v3, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v15

    .line 212
    if-eqz v15, :cond_28

    .line 213
    .line 214
    const/4 v15, 0x0

    .line 215
    goto :goto_9

    .line 216
    :goto_a
    if-eqz v12, :cond_c

    .line 217
    .line 218
    move-object v12, v3

    .line 219
    check-cast v12, LD7/u$a;

    .line 220
    .line 221
    iget-boolean v12, v12, LD7/u$a;->c:Z

    .line 222
    .line 223
    goto :goto_b

    .line 224
    :cond_c
    sget-object v12, LD7/u$b;->a:LD7/u$b;

    .line 225
    .line 226
    invoke-virtual {v3, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v12

    .line 230
    if-eqz v12, :cond_27

    .line 231
    .line 232
    const/4 v12, 0x0

    .line 233
    :goto_b
    sget-object v14, LO0/c$a;->k:LO0/e$b;

    .line 234
    .line 235
    sget-object v9, LS/e;->a:LS/e$k;

    .line 236
    .line 237
    const/16 v0, 0x30

    .line 238
    .line 239
    invoke-static {v9, v14, v10, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-wide v1, v10, Lz0/q;->T:J

    .line 244
    .line 245
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-static {v11, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 258
    .line 259
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 263
    .line 264
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 265
    .line 266
    .line 267
    move/from16 v17, v1

    .line 268
    .line 269
    iget-boolean v1, v10, Lz0/q;->S:Z

    .line 270
    .line 271
    if-eqz v1, :cond_d

    .line 272
    .line 273
    invoke-virtual {v10, v14}, Lz0/q;->H(Loi/a;)V

    .line 274
    .line 275
    .line 276
    goto :goto_c

    .line 277
    :cond_d
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 278
    .line 279
    .line 280
    :goto_c
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 281
    .line 282
    invoke-static {v0, v1, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 283
    .line 284
    .line 285
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 286
    .line 287
    invoke-static {v2, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 295
    .line 296
    invoke-static {v10, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 297
    .line 298
    .line 299
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 300
    .line 301
    invoke-static {v10, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 302
    .line 303
    .line 304
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 305
    .line 306
    invoke-static {v9, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 307
    .line 308
    .line 309
    const v0, 0x28e9f6e2

    .line 310
    .line 311
    .line 312
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 313
    .line 314
    .line 315
    instance-of v0, v4, Ly7/F$c;

    .line 316
    .line 317
    if-eqz v0, :cond_24

    .line 318
    .line 319
    sget-object v0, LE7/g;->a:LE7/g;

    .line 320
    .line 321
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    const-string v0, "<this>"

    .line 325
    .line 326
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    sget-object v0, LD7/o$c;->b:LD7/o$c;

    .line 330
    .line 331
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_e

    .line 336
    .line 337
    :goto_d
    const/4 v0, 0x0

    .line 338
    goto :goto_e

    .line 339
    :cond_e
    instance-of v0, v13, LD7/o$a;

    .line 340
    .line 341
    if-eqz v0, :cond_23

    .line 342
    .line 343
    check-cast v13, LD7/o$a;

    .line 344
    .line 345
    sget-object v0, LD7/i$c;->a:LD7/i$c;

    .line 346
    .line 347
    iget-object v1, v13, LD7/o$a;->b:LD7/i;

    .line 348
    .line 349
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_f

    .line 354
    .line 355
    goto :goto_d

    .line 356
    :cond_f
    sget-object v0, LD7/i$f;->a:LD7/i$f;

    .line 357
    .line 358
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-eqz v0, :cond_10

    .line 363
    .line 364
    const/16 v0, 0x8

    .line 365
    .line 366
    goto :goto_e

    .line 367
    :cond_10
    sget-object v0, LD7/i$b;->a:LD7/i$b;

    .line 368
    .line 369
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-eqz v0, :cond_11

    .line 374
    .line 375
    const/4 v0, 0x2

    .line 376
    goto :goto_e

    .line 377
    :cond_11
    sget-object v0, LD7/i$e;->a:LD7/i$e;

    .line 378
    .line 379
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    if-eqz v0, :cond_12

    .line 384
    .line 385
    const/16 v0, 0x9

    .line 386
    .line 387
    goto :goto_e

    .line 388
    :cond_12
    sget-object v0, LD7/i$a;->a:LD7/i$a;

    .line 389
    .line 390
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    if-eqz v0, :cond_13

    .line 395
    .line 396
    const/4 v0, 0x3

    .line 397
    goto :goto_e

    .line 398
    :cond_13
    sget-object v0, LD7/i$d;->a:LD7/i$d;

    .line 399
    .line 400
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-eqz v0, :cond_22

    .line 405
    .line 406
    const/16 v0, 0xa

    .line 407
    .line 408
    :goto_e
    if-eqz v15, :cond_14

    .line 409
    .line 410
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    :goto_f
    move-object/from16 v2, p1

    .line 415
    .line 416
    move v13, v1

    .line 417
    goto :goto_10

    .line 418
    :cond_14
    const/4 v1, 0x0

    .line 419
    goto :goto_f

    .line 420
    :goto_10
    iget-object v1, v2, LD7/h;->c:LD7/n;

    .line 421
    .line 422
    new-instance v15, LSb/g5;

    .line 423
    .line 424
    xor-int/lit8 v9, v6, 0x1

    .line 425
    .line 426
    const/16 v14, 0xf

    .line 427
    .line 428
    invoke-direct {v15, v14, v9, v12}, LSb/g5;-><init>(IZZ)V

    .line 429
    .line 430
    .line 431
    const/16 v18, 0x21

    .line 432
    .line 433
    move-object v9, v11

    .line 434
    const/4 v11, 0x0

    .line 435
    iget v14, v1, LD7/n;->e:I

    .line 436
    .line 437
    const/16 v17, 0x0

    .line 438
    .line 439
    move v12, v0

    .line 440
    move-object/from16 v16, v10

    .line 441
    .line 442
    const/16 v0, 0x20

    .line 443
    .line 444
    move-object v10, v9

    .line 445
    const/high16 v9, 0x800000

    .line 446
    .line 447
    invoke-static/range {v11 .. v18}, LSb/f5;->d(LO0/i;IFILSb/g5;Lz0/n;II)V

    .line 448
    .line 449
    .line 450
    move-object/from16 v11, v16

    .line 451
    .line 452
    const v12, 0x28ea38d8

    .line 453
    .line 454
    .line 455
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 456
    .line 457
    .line 458
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 459
    .line 460
    if-eqz v7, :cond_1c

    .line 461
    .line 462
    iget-object v1, v1, LD7/n;->f:Ljava/lang/Long;

    .line 463
    .line 464
    if-eqz v1, :cond_1c

    .line 465
    .line 466
    sget-object v13, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 467
    .line 468
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v13

    .line 472
    check-cast v13, Landroid/content/Context;

    .line 473
    .line 474
    const v14, 0x28ea456b

    .line 475
    .line 476
    .line 477
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v14

    .line 484
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v15

    .line 488
    if-nez v14, :cond_15

    .line 489
    .line 490
    if-ne v15, v12, :cond_16

    .line 491
    .line 492
    :cond_15
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 493
    .line 494
    .line 495
    move-result-wide v14

    .line 496
    invoke-static {v14, v15}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->d(J)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v15

    .line 500
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    :cond_16
    check-cast v15, Ljava/lang/String;

    .line 504
    .line 505
    const/4 v14, 0x0

    .line 506
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 507
    .line 508
    .line 509
    const v14, 0x28ea54fe

    .line 510
    .line 511
    .line 512
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v14

    .line 519
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    move-result v16

    .line 523
    or-int v14, v14, v16

    .line 524
    .line 525
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    if-nez v14, :cond_18

    .line 530
    .line 531
    if-ne v0, v12, :cond_17

    .line 532
    .line 533
    goto :goto_11

    .line 534
    :cond_17
    move-object/from16 v38, v10

    .line 535
    .line 536
    goto :goto_13

    .line 537
    :cond_18
    :goto_11
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 538
    .line 539
    .line 540
    move-result-wide v0

    .line 541
    const/16 v14, 0x3e8

    .line 542
    .line 543
    move-object/from16 v38, v10

    .line 544
    .line 545
    int-to-long v9, v14

    .line 546
    div-long/2addr v0, v9

    .line 547
    const/16 v9, 0xe10

    .line 548
    .line 549
    int-to-long v9, v9

    .line 550
    move-wide/from16 v16, v0

    .line 551
    .line 552
    div-long v0, v16, v9

    .line 553
    .line 554
    long-to-int v0, v0

    .line 555
    rem-long v9, v16, v9

    .line 556
    .line 557
    const/16 v1, 0x3c

    .line 558
    .line 559
    move-wide/from16 v21, v9

    .line 560
    .line 561
    int-to-long v9, v1

    .line 562
    move-wide/from16 v23, v9

    .line 563
    .line 564
    div-long v9, v21, v23

    .line 565
    .line 566
    long-to-int v1, v9

    .line 567
    rem-long v9, v16, v23

    .line 568
    .line 569
    long-to-int v9, v9

    .line 570
    if-lez v0, :cond_19

    .line 571
    .line 572
    invoke-static {v13, v0, v1, v9}, Lcom/apple/android/music/utils/J;->q(Landroid/content/Context;III)Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    goto :goto_12

    .line 577
    :cond_19
    invoke-static {v13, v1, v9}, Lcom/apple/android/music/utils/J;->r(Landroid/content/Context;II)Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    :goto_12
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 582
    .line 583
    .line 584
    :goto_13
    check-cast v0, Ljava/lang/String;

    .line 585
    .line 586
    const/4 v14, 0x0

    .line 587
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 588
    .line 589
    .line 590
    sget v1, Ly7/G;->r:F

    .line 591
    .line 592
    move-object/from16 v9, v38

    .line 593
    .line 594
    invoke-static {v9, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    const v10, 0x28ea7a4f

    .line 599
    .line 600
    .line 601
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v10

    .line 608
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v13

    .line 612
    if-nez v10, :cond_1a

    .line 613
    .line 614
    if-ne v13, v12, :cond_1b

    .line 615
    .line 616
    :cond_1a
    new-instance v13, LU5/I;

    .line 617
    .line 618
    const/4 v10, 0x2

    .line 619
    invoke-direct {v13, v0, v10}, LU5/I;-><init>(Ljava/lang/String;I)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    :cond_1b
    check-cast v13, Loi/l;

    .line 626
    .line 627
    const/4 v14, 0x0

    .line 628
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 629
    .line 630
    .line 631
    invoke-static {v1, v14, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 636
    .line 637
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    check-cast v1, Lbc/g;

    .line 642
    .line 643
    iget-object v1, v1, Lbc/g;->y:Lg8/a;

    .line 644
    .line 645
    invoke-virtual {v1, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 646
    .line 647
    .line 648
    move-result-object v31

    .line 649
    iget-object v1, v5, LSb/z5;->b:Lbc/s;

    .line 650
    .line 651
    invoke-virtual {v1, v6}, Lbc/s;->a(Z)J

    .line 652
    .line 653
    .line 654
    move-result-wide v13

    .line 655
    new-instance v1, LK1/h;

    .line 656
    .line 657
    const/4 v10, 0x6

    .line 658
    invoke-direct {v1, v10}, LK1/h;-><init>(I)V

    .line 659
    .line 660
    .line 661
    const/16 v30, 0x0

    .line 662
    .line 663
    const/16 v33, 0x0

    .line 664
    .line 665
    move-object/from16 v32, v11

    .line 666
    .line 667
    move-object v11, v15

    .line 668
    const-wide/16 v15, 0x0

    .line 669
    .line 670
    const/16 v17, 0x0

    .line 671
    .line 672
    const/16 v18, 0x0

    .line 673
    .line 674
    const/16 v19, 0x0

    .line 675
    .line 676
    const-wide/16 v20, 0x0

    .line 677
    .line 678
    const/16 v22, 0x0

    .line 679
    .line 680
    const-wide/16 v24, 0x0

    .line 681
    .line 682
    const/16 v26, 0x0

    .line 683
    .line 684
    const/16 v27, 0x0

    .line 685
    .line 686
    const/16 v28, 0x1

    .line 687
    .line 688
    const/16 v29, 0x0

    .line 689
    .line 690
    const/16 v34, 0x6000

    .line 691
    .line 692
    const v35, 0x1bbf8

    .line 693
    .line 694
    .line 695
    move-object/from16 v23, v12

    .line 696
    .line 697
    move-object v12, v0

    .line 698
    move-object/from16 v0, v23

    .line 699
    .line 700
    move-object/from16 v23, v1

    .line 701
    .line 702
    invoke-static/range {v11 .. v35}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 703
    .line 704
    .line 705
    move-object/from16 v11, v32

    .line 706
    .line 707
    sget v1, Ly7/G;->q:F

    .line 708
    .line 709
    invoke-static {v9, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    invoke-static {v1, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 714
    .line 715
    .line 716
    :goto_14
    const/4 v14, 0x0

    .line 717
    goto :goto_15

    .line 718
    :cond_1c
    move-object v9, v10

    .line 719
    move-object v0, v12

    .line 720
    goto :goto_14

    .line 721
    :goto_15
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 722
    .line 723
    .line 724
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 725
    .line 726
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    check-cast v1, Lbc/l;

    .line 731
    .line 732
    iget v1, v1, Lbc/l;->b:F

    .line 733
    .line 734
    const/16 v17, 0x0

    .line 735
    .line 736
    const/16 v19, 0x0

    .line 737
    .line 738
    const/16 v16, 0x0

    .line 739
    .line 740
    const/16 v20, 0xb

    .line 741
    .line 742
    move/from16 v18, v1

    .line 743
    .line 744
    move-object v15, v9

    .line 745
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 746
    .line 747
    .line 748
    move-result-object v1

    .line 749
    iget-object v10, v5, LSb/z5;->g:Lbc/s;

    .line 750
    .line 751
    invoke-virtual {v10, v6}, Lbc/s;->a(Z)J

    .line 752
    .line 753
    .line 754
    move-result-wide v12

    .line 755
    const v10, 0x28ead742

    .line 756
    .line 757
    .line 758
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 759
    .line 760
    .line 761
    const/high16 v10, 0x1c00000

    .line 762
    .line 763
    and-int v10, v36, v10

    .line 764
    .line 765
    const/high16 v14, 0x800000

    .line 766
    .line 767
    if-ne v10, v14, :cond_1d

    .line 768
    .line 769
    move/from16 v10, v37

    .line 770
    .line 771
    goto :goto_16

    .line 772
    :cond_1d
    const/4 v10, 0x0

    .line 773
    :goto_16
    and-int/lit8 v14, v36, 0x70

    .line 774
    .line 775
    const/16 v15, 0x20

    .line 776
    .line 777
    if-ne v14, v15, :cond_1e

    .line 778
    .line 779
    move/from16 v14, v37

    .line 780
    .line 781
    goto :goto_17

    .line 782
    :cond_1e
    const/4 v14, 0x0

    .line 783
    :goto_17
    or-int/2addr v10, v14

    .line 784
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v14

    .line 788
    if-nez v10, :cond_1f

    .line 789
    .line 790
    if-ne v14, v0, :cond_20

    .line 791
    .line 792
    :cond_1f
    new-instance v14, LSb/K;

    .line 793
    .line 794
    const/4 v0, 0x5

    .line 795
    invoke-direct {v14, v8, v0, v2}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 799
    .line 800
    .line 801
    :cond_20
    move-object v15, v14

    .line 802
    check-cast v15, Loi/a;

    .line 803
    .line 804
    const/4 v14, 0x0

    .line 805
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 806
    .line 807
    .line 808
    const/16 v17, 0x0

    .line 809
    .line 810
    const/4 v14, 0x0

    .line 811
    move-object/from16 v16, v11

    .line 812
    .line 813
    move-object v11, v1

    .line 814
    invoke-static/range {v11 .. v17}, LSb/f6;->a(LO0/i;JLjava/lang/String;Loi/a;Lz0/n;I)V

    .line 815
    .line 816
    .line 817
    move-object/from16 v11, v16

    .line 818
    .line 819
    :cond_21
    :goto_18
    const/4 v14, 0x0

    .line 820
    goto :goto_19

    .line 821
    :cond_22
    new-instance v0, Lai/n;

    .line 822
    .line 823
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 824
    .line 825
    .line 826
    throw v0

    .line 827
    :cond_23
    new-instance v0, Lai/n;

    .line 828
    .line 829
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 830
    .line 831
    .line 832
    throw v0

    .line 833
    :cond_24
    move-object/from16 v2, p1

    .line 834
    .line 835
    move-object v9, v11

    .line 836
    move-object v11, v10

    .line 837
    instance-of v0, v4, Ly7/F$a;

    .line 838
    .line 839
    if-nez v0, :cond_21

    .line 840
    .line 841
    instance-of v0, v4, Ly7/F$b;

    .line 842
    .line 843
    if-eqz v0, :cond_25

    .line 844
    .line 845
    goto :goto_18

    .line 846
    :cond_25
    new-instance v0, Lai/n;

    .line 847
    .line 848
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 849
    .line 850
    .line 851
    throw v0

    .line 852
    :goto_19
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 853
    .line 854
    .line 855
    move/from16 v0, v37

    .line 856
    .line 857
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 858
    .line 859
    .line 860
    move-object v1, v9

    .line 861
    :goto_1a
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 862
    .line 863
    .line 864
    move-result-object v10

    .line 865
    if-eqz v10, :cond_26

    .line 866
    .line 867
    new-instance v0, Ly7/z;

    .line 868
    .line 869
    move/from16 v9, p9

    .line 870
    .line 871
    invoke-direct/range {v0 .. v9}, Ly7/z;-><init>(LO0/i;LD7/h;LD7/u;Ly7/F;LSb/z5;ZZLoi/l;I)V

    .line 872
    .line 873
    .line 874
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 875
    .line 876
    :cond_26
    return-void

    .line 877
    :cond_27
    new-instance v0, Lai/n;

    .line 878
    .line 879
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 880
    .line 881
    .line 882
    throw v0

    .line 883
    :cond_28
    new-instance v0, Lai/n;

    .line 884
    .line 885
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 886
    .line 887
    .line 888
    throw v0

    .line 889
    :cond_29
    new-instance v0, Lai/n;

    .line 890
    .line 891
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 892
    .line 893
    .line 894
    throw v0
.end method

.method public static final e(LO0/i;LSb/z5;Loi/a;Lz0/n;I)LO0/i;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LSb/z5;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x36fa8bef

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    move v5, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v5, v0

    .line 19
    :goto_0
    const v2, 0x53308eea

    .line 20
    .line 21
    .line 22
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 30
    .line 31
    if-ne v2, v3, :cond_1

    .line 32
    .line 33
    invoke-static {p3}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    :cond_1
    check-cast v2, LQ/k;

    .line 38
    .line 39
    invoke-interface {p3}, Lz0/n;->J()V

    .line 40
    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    iget-wide v6, p1, LSb/z5;->j:J

    .line 44
    .line 45
    const/4 p1, 0x3

    .line 46
    invoke-static {v4, p1, v6, v7, v0}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const p1, 0x53309d58

    .line 51
    .line 52
    .line 53
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    and-int/lit16 p1, p4, 0x380

    .line 57
    .line 58
    xor-int/lit16 p1, p1, 0x180

    .line 59
    .line 60
    const/16 v6, 0x100

    .line 61
    .line 62
    if-le p1, v6, :cond_2

    .line 63
    .line 64
    invoke-interface {p3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    :cond_2
    and-int/lit16 p1, p4, 0x180

    .line 71
    .line 72
    if-ne p1, v6, :cond_4

    .line 73
    .line 74
    :cond_3
    move v0, v1

    .line 75
    :cond_4
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-nez v0, :cond_5

    .line 80
    .line 81
    if-ne p1, v3, :cond_6

    .line 82
    .line 83
    :cond_5
    new-instance p1, Lcb/a1;

    .line 84
    .line 85
    const/4 p4, 0x2

    .line 86
    invoke-direct {p1, p4, p2}, Lcb/a1;-><init>(ILoi/a;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p3, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_6
    move-object v7, p1

    .line 93
    check-cast v7, Loi/a;

    .line 94
    .line 95
    invoke-interface {p3}, Lz0/n;->J()V

    .line 96
    .line 97
    .line 98
    const/16 v8, 0x18

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    move-object v3, v2

    .line 102
    move-object v2, p0

    .line 103
    invoke-static/range {v2 .. v8}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-interface {p3}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    return-object p0
.end method

.method public static final f(LO0/i;Ly7/F;Ly7/P;LD7/h;LSb/z5;Loi/l;Lz0/n;I)LO0/i;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ly7/F;",
            "Ly7/P;",
            "LD7/h;",
            "LSb/z5;",
            "Loi/l<",
            "-",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move/from16 v5, p7

    .line 12
    .line 13
    const-string v6, "<this>"

    .line 14
    .line 15
    move-object/from16 v7, p0

    .line 16
    .line 17
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v6, "mode"

    .line 21
    .line 22
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v6, "item"

    .line 26
    .line 27
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v6, "colors"

    .line 31
    .line 32
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v6, "onEvent"

    .line 36
    .line 37
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v6, 0x2f7fd451

    .line 41
    .line 42
    .line 43
    invoke-interface {v4, v6}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    instance-of v0, v0, Ly7/F$c;

    .line 47
    .line 48
    const v6, -0x3a160974

    .line 49
    .line 50
    .line 51
    invoke-interface {v4, v6}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-ne v6, v8, :cond_0

    .line 61
    .line 62
    invoke-static {v4}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    :cond_0
    check-cast v6, LQ/k;

    .line 67
    .line 68
    invoke-interface {v4}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    const/4 v9, 0x0

    .line 72
    iget-wide v10, v2, LSb/z5;->j:J

    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    const/4 v12, 0x3

    .line 76
    invoke-static {v9, v12, v10, v11, v2}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    const v10, -0x3a15f117

    .line 81
    .line 82
    .line 83
    invoke-interface {v4, v10}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    const/high16 v10, 0x70000

    .line 87
    .line 88
    const/16 v11, 0x800

    .line 89
    .line 90
    const/4 v12, 0x1

    .line 91
    const/high16 v13, 0x20000

    .line 92
    .line 93
    const/high16 v14, 0x30000

    .line 94
    .line 95
    if-eqz v0, :cond_9

    .line 96
    .line 97
    const v0, -0x3a15ed63

    .line 98
    .line 99
    .line 100
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 101
    .line 102
    .line 103
    and-int v0, v5, v10

    .line 104
    .line 105
    xor-int/2addr v0, v14

    .line 106
    if-le v0, v13, :cond_1

    .line 107
    .line 108
    invoke-interface {v4, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_2

    .line 113
    .line 114
    :cond_1
    and-int v0, v5, v14

    .line 115
    .line 116
    if-ne v0, v13, :cond_3

    .line 117
    .line 118
    :cond_2
    move v0, v12

    .line 119
    goto :goto_0

    .line 120
    :cond_3
    move v0, v2

    .line 121
    :goto_0
    and-int/lit16 v15, v5, 0x1c00

    .line 122
    .line 123
    xor-int/lit16 v15, v15, 0xc00

    .line 124
    .line 125
    if-le v15, v11, :cond_4

    .line 126
    .line 127
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    if-nez v15, :cond_5

    .line 132
    .line 133
    :cond_4
    and-int/lit16 v15, v5, 0xc00

    .line 134
    .line 135
    if-ne v15, v11, :cond_6

    .line 136
    .line 137
    :cond_5
    move v15, v12

    .line 138
    goto :goto_1

    .line 139
    :cond_6
    move v15, v2

    .line 140
    :goto_1
    or-int/2addr v0, v15

    .line 141
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v15

    .line 145
    if-nez v0, :cond_7

    .line 146
    .line 147
    if-ne v15, v8, :cond_8

    .line 148
    .line 149
    :cond_7
    new-instance v15, Lg0/y;

    .line 150
    .line 151
    const/4 v0, 0x1

    .line 152
    invoke-direct {v15, v3, v0, v1}, Lg0/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v4, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_8
    check-cast v15, Loi/a;

    .line 159
    .line 160
    invoke-interface {v4}, Lz0/n;->J()V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_9
    const/4 v15, 0x0

    .line 165
    :goto_2
    invoke-interface {v4}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    const v0, -0x3a15fae7

    .line 169
    .line 170
    .line 171
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 172
    .line 173
    .line 174
    and-int v0, v5, v10

    .line 175
    .line 176
    xor-int/2addr v0, v14

    .line 177
    if-le v0, v13, :cond_a

    .line 178
    .line 179
    invoke-interface {v4, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_b

    .line 184
    .line 185
    :cond_a
    and-int v0, v5, v14

    .line 186
    .line 187
    if-ne v0, v13, :cond_c

    .line 188
    .line 189
    :cond_b
    move v0, v12

    .line 190
    goto :goto_3

    .line 191
    :cond_c
    move v0, v2

    .line 192
    :goto_3
    and-int/lit16 v10, v5, 0x1c00

    .line 193
    .line 194
    xor-int/lit16 v10, v10, 0xc00

    .line 195
    .line 196
    if-le v10, v11, :cond_d

    .line 197
    .line 198
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    if-nez v10, :cond_e

    .line 203
    .line 204
    :cond_d
    and-int/lit16 v5, v5, 0xc00

    .line 205
    .line 206
    if-ne v5, v11, :cond_f

    .line 207
    .line 208
    :cond_e
    move v2, v12

    .line 209
    :cond_f
    or-int/2addr v0, v2

    .line 210
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    if-nez v0, :cond_10

    .line 215
    .line 216
    if-ne v2, v8, :cond_11

    .line 217
    .line 218
    :cond_10
    new-instance v2, LSb/U1;

    .line 219
    .line 220
    const/4 v0, 0x2

    .line 221
    invoke-direct {v2, v3, v0, v1}, LSb/U1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    :cond_11
    move-object v12, v2

    .line 228
    check-cast v12, Loi/a;

    .line 229
    .line 230
    invoke-interface {v4}, Lz0/n;->J()V

    .line 231
    .line 232
    .line 233
    const/16 v13, 0x1b8

    .line 234
    .line 235
    move-object/from16 v0, p2

    .line 236
    .line 237
    iget-boolean v10, v0, Ly7/P;->c:Z

    .line 238
    .line 239
    move-object v8, v6

    .line 240
    move-object v11, v15

    .line 241
    invoke-static/range {v7 .. v13}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-interface {v4}, Lz0/n;->J()V

    .line 246
    .line 247
    .line 248
    return-object v0
.end method
