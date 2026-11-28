.class public final Lw7/W;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLoi/l;Lz0/n;I)V
    .locals 20

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "onCheckChanged"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, -0x40c55cbf

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p2

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v9

    .line 21
    invoke-virtual {v9, v0}, Lz0/q;->c(Z)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v3, 0x10

    .line 31
    .line 32
    :goto_0
    or-int/2addr v3, v2

    .line 33
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    const/16 v4, 0x100

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x80

    .line 43
    .line 44
    :goto_1
    or-int/2addr v3, v4

    .line 45
    and-int/lit16 v3, v3, 0x93

    .line 46
    .line 47
    const/16 v4, 0x92

    .line 48
    .line 49
    if-ne v3, v4, :cond_3

    .line 50
    .line 51
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_3
    :goto_2
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 64
    .line 65
    invoke-virtual {v9, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Landroid/content/Context;

    .line 70
    .line 71
    new-instance v4, Lkotlin/jvm/internal/B;

    .line 72
    .line 73
    invoke-direct {v4}, Lkotlin/jvm/internal/B;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-boolean v0, v4, Lkotlin/jvm/internal/B;->a:Z

    .line 77
    .line 78
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 79
    .line 80
    const/16 v5, 0x14

    .line 81
    .line 82
    int-to-float v5, v5

    .line 83
    invoke-static {v12, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    new-instance v7, LS/r1;

    .line 88
    .line 89
    invoke-direct {v7}, LS/r1;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-interface {v6, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    const/4 v13, 0x1

    .line 97
    int-to-float v7, v13

    .line 98
    sget-wide v10, LV0/y;->e:J

    .line 99
    .line 100
    sget-object v8, La0/h;->a:La0/g;

    .line 101
    .line 102
    invoke-static {v7, v10, v11, v6, v8}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    new-instance v7, LU5/L;

    .line 107
    .line 108
    const/4 v8, 0x4

    .line 109
    invoke-direct {v7, v4, v8, v3}, LU5/L;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const/4 v3, 0x0

    .line 113
    invoke-static {v6, v3, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v14

    .line 117
    new-instance v6, Lcom/apple/android/music/collection2/fragment/b;

    .line 118
    .line 119
    const/4 v7, 0x3

    .line 120
    invoke-direct {v6, v4, v7, v1}, Lcom/apple/android/music/collection2/fragment/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    const/16 v17, 0x0

    .line 126
    .line 127
    const/4 v15, 0x0

    .line 128
    const/16 v19, 0xf

    .line 129
    .line 130
    move-object/from16 v18, v6

    .line 131
    .line 132
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 137
    .line 138
    invoke-static {v7, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    iget-wide v7, v9, Lz0/q;->T:J

    .line 143
    .line 144
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    invoke-static {v6, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 157
    .line 158
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 162
    .line 163
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 164
    .line 165
    .line 166
    iget-boolean v11, v9, Lz0/q;->S:Z

    .line 167
    .line 168
    if-eqz v11, :cond_4

    .line 169
    .line 170
    invoke-virtual {v9, v10}, Lz0/q;->H(Loi/a;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_4
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 175
    .line 176
    .line 177
    :goto_3
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 178
    .line 179
    invoke-static {v3, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 183
    .line 184
    invoke-static {v8, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 192
    .line 193
    invoke-static {v9, v3, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 194
    .line 195
    .line 196
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 197
    .line 198
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 199
    .line 200
    .line 201
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 202
    .line 203
    invoke-static {v6, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v12, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    iget-boolean v4, v4, Lkotlin/jvm/internal/B;->a:Z

    .line 211
    .line 212
    if-eqz v4, :cond_5

    .line 213
    .line 214
    const/high16 v4, 0x3f800000    # 1.0f

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_5
    const/4 v4, 0x0

    .line 218
    :goto_4
    invoke-static {v3, v4}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    const v3, 0x7f080799

    .line 223
    .line 224
    .line 225
    const/16 v4, 0x36

    .line 226
    .line 227
    invoke-static {v3, v9, v4}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 232
    .line 233
    invoke-virtual {v9, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    check-cast v3, Lbc/a;

    .line 238
    .line 239
    iget-wide v7, v3, Lbc/a;->l:J

    .line 240
    .line 241
    const/4 v11, 0x0

    .line 242
    const/4 v5, 0x0

    .line 243
    const/16 v10, 0x30

    .line 244
    .line 245
    invoke-static/range {v4 .. v11}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v9, v13}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    const/16 v3, 0xa

    .line 252
    .line 253
    int-to-float v3, v3

    .line 254
    invoke-static {v12, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v3, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 259
    .line 260
    .line 261
    :goto_5
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    if-eqz v3, :cond_6

    .line 266
    .line 267
    new-instance v4, Lw7/J;

    .line 268
    .line 269
    invoke-direct {v4, v2, v1, v0}, Lw7/J;-><init>(ILoi/l;Z)V

    .line 270
    .line 271
    .line 272
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 273
    .line 274
    :cond_6
    return-void
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IIZLoi/a;Loi/l;ZLH0/h;Lz0/n;I)V
    .locals 28
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnrememberedMutableState"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p1

    .line 2
    .line 3
    move/from16 v5, p3

    .line 4
    .line 5
    move/from16 v6, p5

    .line 6
    .line 7
    move/from16 v14, p11

    .line 8
    .line 9
    const v0, -0x1e7d46c6

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p10

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    and-int/lit8 v0, v14, 0x6

    .line 19
    .line 20
    move-object/from16 v10, p0

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v15, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x2

    .line 33
    :goto_0
    or-int/2addr v0, v14

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v0, v14

    .line 36
    :goto_1
    and-int/lit8 v2, v14, 0x30

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    const/16 v2, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v2, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v2

    .line 52
    :cond_3
    and-int/lit16 v2, v14, 0x180

    .line 53
    .line 54
    move-object/from16 v11, p2

    .line 55
    .line 56
    if-nez v2, :cond_5

    .line 57
    .line 58
    invoke-virtual {v15, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    const/16 v2, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v2, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v2

    .line 70
    :cond_5
    and-int/lit16 v2, v14, 0xc00

    .line 71
    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    invoke-virtual {v15, v5}, Lz0/q;->e(I)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_6

    .line 79
    .line 80
    const/16 v2, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v2, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v2

    .line 86
    :cond_7
    const/high16 v2, 0x30000

    .line 87
    .line 88
    and-int/2addr v2, v14

    .line 89
    if-nez v2, :cond_9

    .line 90
    .line 91
    invoke-virtual {v15, v6}, Lz0/q;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_8

    .line 96
    .line 97
    const/high16 v2, 0x20000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/high16 v2, 0x10000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v0, v2

    .line 103
    :cond_9
    const/high16 v2, 0x180000

    .line 104
    .line 105
    and-int/2addr v2, v14

    .line 106
    if-nez v2, :cond_b

    .line 107
    .line 108
    move-object/from16 v2, p6

    .line 109
    .line 110
    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-eqz v8, :cond_a

    .line 115
    .line 116
    const/high16 v8, 0x100000

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v8, 0x80000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v0, v8

    .line 122
    goto :goto_7

    .line 123
    :cond_b
    move-object/from16 v2, p6

    .line 124
    .line 125
    :goto_7
    const/high16 v8, 0xc00000

    .line 126
    .line 127
    and-int/2addr v8, v14

    .line 128
    if-nez v8, :cond_d

    .line 129
    .line 130
    move-object/from16 v8, p7

    .line 131
    .line 132
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-eqz v9, :cond_c

    .line 137
    .line 138
    const/high16 v9, 0x800000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    const/high16 v9, 0x400000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v0, v9

    .line 144
    goto :goto_9

    .line 145
    :cond_d
    move-object/from16 v8, p7

    .line 146
    .line 147
    :goto_9
    const/high16 v9, 0x6000000

    .line 148
    .line 149
    and-int/2addr v9, v14

    .line 150
    if-nez v9, :cond_f

    .line 151
    .line 152
    move/from16 v9, p8

    .line 153
    .line 154
    invoke-virtual {v15, v9}, Lz0/q;->c(Z)Z

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    if-eqz v12, :cond_e

    .line 159
    .line 160
    const/high16 v12, 0x4000000

    .line 161
    .line 162
    goto :goto_a

    .line 163
    :cond_e
    const/high16 v12, 0x2000000

    .line 164
    .line 165
    :goto_a
    or-int/2addr v0, v12

    .line 166
    goto :goto_b

    .line 167
    :cond_f
    move/from16 v9, p8

    .line 168
    .line 169
    :goto_b
    const/high16 v12, 0x30000000

    .line 170
    .line 171
    and-int/2addr v12, v14

    .line 172
    if-nez v12, :cond_11

    .line 173
    .line 174
    move-object/from16 v12, p9

    .line 175
    .line 176
    invoke-virtual {v15, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v13

    .line 180
    if-eqz v13, :cond_10

    .line 181
    .line 182
    const/high16 v13, 0x20000000

    .line 183
    .line 184
    goto :goto_c

    .line 185
    :cond_10
    const/high16 v13, 0x10000000

    .line 186
    .line 187
    :goto_c
    or-int/2addr v0, v13

    .line 188
    goto :goto_d

    .line 189
    :cond_11
    move-object/from16 v12, p9

    .line 190
    .line 191
    :goto_d
    const v13, 0x12490493

    .line 192
    .line 193
    .line 194
    and-int/2addr v13, v0

    .line 195
    const v3, 0x12490492

    .line 196
    .line 197
    .line 198
    if-ne v13, v3, :cond_13

    .line 199
    .line 200
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-nez v3, :cond_12

    .line 205
    .line 206
    goto :goto_e

    .line 207
    :cond_12
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 208
    .line 209
    .line 210
    move-object v9, v15

    .line 211
    goto/16 :goto_14

    .line 212
    .line 213
    :cond_13
    :goto_e
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 214
    .line 215
    sget-object v13, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;

    .line 216
    .line 217
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Item;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v7, "newBuilder(...)"

    .line 222
    .line 223
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v13, v1}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;

    .line 227
    .line 228
    .line 229
    move-result-object v18

    .line 230
    const v1, 0x83a5eba

    .line 231
    .line 232
    .line 233
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    if-ne v1, v3, :cond_14

    .line 241
    .line 242
    new-instance v1, LT0/A;

    .line 243
    .line 244
    invoke-direct {v1}, LT0/A;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_14
    check-cast v1, LT0/A;

    .line 251
    .line 252
    const/4 v7, 0x0

    .line 253
    const v13, 0x83a7364

    .line 254
    .line 255
    .line 256
    invoke-static {v13, v15, v7}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    if-ne v13, v3, :cond_15

    .line 261
    .line 262
    invoke-static {v15}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    :cond_15
    check-cast v13, LQ/k;

    .line 267
    .line 268
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v19

    .line 275
    move-object/from16 v7, v19

    .line 276
    .line 277
    check-cast v7, LV0/y;

    .line 278
    .line 279
    move-object/from16 v19, v1

    .line 280
    .line 281
    iget-wide v1, v7, LV0/y;->a:J

    .line 282
    .line 283
    const v7, 0x83a7d99

    .line 284
    .line 285
    .line 286
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v15, v1, v2}, Lz0/q;->f(J)Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    const/high16 v2, 0x70000

    .line 294
    .line 295
    and-int/2addr v2, v0

    .line 296
    const/high16 v7, 0x20000

    .line 297
    .line 298
    if-ne v2, v7, :cond_16

    .line 299
    .line 300
    const/4 v2, 0x1

    .line 301
    goto :goto_f

    .line 302
    :cond_16
    const/4 v2, 0x0

    .line 303
    :goto_f
    or-int/2addr v1, v2

    .line 304
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    if-nez v1, :cond_17

    .line 309
    .line 310
    if-ne v2, v3, :cond_19

    .line 311
    .line 312
    :cond_17
    if-eqz v6, :cond_18

    .line 313
    .line 314
    invoke-interface/range {p6 .. p6}, Loi/a;->invoke()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    check-cast v1, LV0/y;

    .line 319
    .line 320
    iget-wide v1, v1, LV0/y;->a:J

    .line 321
    .line 322
    goto :goto_10

    .line 323
    :cond_18
    sget-wide v1, LV0/y;->h:J

    .line 324
    .line 325
    :goto_10
    new-instance v7, LV0/y;

    .line 326
    .line 327
    invoke-direct {v7, v1, v2}, LV0/y;-><init>(J)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    move-object v2, v7

    .line 334
    :cond_19
    check-cast v2, LV0/y;

    .line 335
    .line 336
    iget-wide v1, v2, LV0/y;->a:J

    .line 337
    .line 338
    const/4 v7, 0x0

    .line 339
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 340
    .line 341
    .line 342
    sget-object v7, LI/D;->d:LI/C;

    .line 343
    .line 344
    const/16 v6, 0x64

    .line 345
    .line 346
    const/4 v8, 0x2

    .line 347
    const/4 v9, 0x0

    .line 348
    invoke-static {v6, v9, v7, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    invoke-static {v1, v2, v6, v15}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    const v2, 0x83aaeb2

    .line 357
    .line 358
    .line 359
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    if-ne v2, v3, :cond_1a

    .line 367
    .line 368
    new-instance v2, Lz0/A0;

    .line 369
    .line 370
    invoke-direct {v2, v9}, Lz0/A0;-><init>(I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    :cond_1a
    check-cast v2, Lz0/r0;

    .line 377
    .line 378
    invoke-virtual {v15, v9}, Lz0/q;->Y(Z)V

    .line 379
    .line 380
    .line 381
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 382
    .line 383
    invoke-virtual {v15, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    check-cast v6, Landroid/content/Context;

    .line 388
    .line 389
    new-instance v7, Ljava/lang/StringBuilder;

    .line 390
    .line 391
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    const-string v9, ""

    .line 399
    .line 400
    if-nez v8, :cond_1b

    .line 401
    .line 402
    move-object v8, v9

    .line 403
    :cond_1b
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    const-string v8, ", "

    .line 407
    .line 408
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v8

    .line 415
    if-nez v8, :cond_1c

    .line 416
    .line 417
    goto :goto_11

    .line 418
    :cond_1c
    move-object v9, v8

    .line 419
    :goto_11
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    const-string v8, ". "

    .line 423
    .line 424
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    add-int/lit8 v8, v5, 0x1

    .line 428
    .line 429
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    const v9, 0x7f14010f

    .line 438
    .line 439
    .line 440
    invoke-virtual {v6, v9, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    const/16 v8, 0x50

    .line 452
    .line 453
    int-to-float v8, v8

    .line 454
    iget v9, v4, Lq7/k;->g:I

    .line 455
    .line 456
    move-object/from16 v16, v1

    .line 457
    .line 458
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 459
    .line 460
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    check-cast v1, Lbc/a;

    .line 465
    .line 466
    move-object/from16 v17, v2

    .line 467
    .line 468
    iget-wide v1, v1, Lbc/a;->n:J

    .line 469
    .line 470
    sget-object v21, Lw7/c;->a:LH0/h;

    .line 471
    .line 472
    move-wide/from16 v23, v1

    .line 473
    .line 474
    const v1, 0x83b25e8

    .line 475
    .line 476
    .line 477
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v1

    .line 484
    and-int/lit16 v2, v0, 0x1c00

    .line 485
    .line 486
    move/from16 v26, v0

    .line 487
    .line 488
    const/16 v0, 0x800

    .line 489
    .line 490
    if-ne v2, v0, :cond_1d

    .line 491
    .line 492
    const/4 v0, 0x1

    .line 493
    goto :goto_12

    .line 494
    :cond_1d
    const/4 v0, 0x0

    .line 495
    :goto_12
    or-int/2addr v0, v1

    .line 496
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    if-nez v0, :cond_1e

    .line 501
    .line 502
    if-ne v1, v3, :cond_1f

    .line 503
    .line 504
    :cond_1e
    new-instance v1, Lw7/L;

    .line 505
    .line 506
    invoke-direct {v1, v4, v5}, Lw7/L;-><init>(Lq7/k;I)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    :cond_1f
    move-object/from16 v22, v1

    .line 513
    .line 514
    check-cast v22, Loi/a;

    .line 515
    .line 516
    const/4 v0, 0x0

    .line 517
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 518
    .line 519
    .line 520
    new-instance v20, LSb/m4;

    .line 521
    .line 522
    move/from16 v25, v8

    .line 523
    .line 524
    invoke-direct/range {v20 .. v25}, LSb/m4;-><init>(LH0/h;Loi/a;JF)V

    .line 525
    .line 526
    .line 527
    invoke-static/range {v20 .. v20}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 528
    .line 529
    .line 530
    move-result-object v27

    .line 531
    const v0, 0x7f060423

    .line 532
    .line 533
    .line 534
    invoke-static {v15, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 535
    .line 536
    .line 537
    move-result-wide v23

    .line 538
    sget-object v21, Lw7/c;->b:LH0/h;

    .line 539
    .line 540
    const v0, 0x83b8e65

    .line 541
    .line 542
    .line 543
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    const/16 v1, 0x800

    .line 551
    .line 552
    if-ne v2, v1, :cond_20

    .line 553
    .line 554
    const/4 v1, 0x1

    .line 555
    goto :goto_13

    .line 556
    :cond_20
    const/4 v1, 0x0

    .line 557
    :goto_13
    or-int/2addr v0, v1

    .line 558
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    if-nez v0, :cond_21

    .line 563
    .line 564
    if-ne v1, v3, :cond_22

    .line 565
    .line 566
    :cond_21
    new-instance v1, Lw7/M;

    .line 567
    .line 568
    invoke-direct {v1, v4, v5}, Lw7/M;-><init>(Lq7/k;I)V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 572
    .line 573
    .line 574
    :cond_22
    move-object/from16 v22, v1

    .line 575
    .line 576
    check-cast v22, Loi/a;

    .line 577
    .line 578
    const/4 v0, 0x0

    .line 579
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 580
    .line 581
    .line 582
    new-instance v20, LSb/m4;

    .line 583
    .line 584
    invoke-direct/range {v20 .. v25}, LSb/m4;-><init>(LH0/h;Loi/a;JF)V

    .line 585
    .line 586
    .line 587
    invoke-static/range {v20 .. v20}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 588
    .line 589
    .line 590
    move-result-object v20

    .line 591
    const v0, 0x83afecd

    .line 592
    .line 593
    .line 594
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    if-nez v0, :cond_23

    .line 606
    .line 607
    if-ne v1, v3, :cond_24

    .line 608
    .line 609
    :cond_23
    new-instance v1, LSb/k0;

    .line 610
    .line 611
    const/16 v0, 0x8

    .line 612
    .line 613
    invoke-direct {v1, v4, v0}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    :cond_24
    move-object/from16 v21, v1

    .line 620
    .line 621
    check-cast v21, Loi/l;

    .line 622
    .line 623
    const/4 v0, 0x0

    .line 624
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 625
    .line 626
    .line 627
    new-instance v0, Lw7/T;

    .line 628
    .line 629
    move-object/from16 v1, v16

    .line 630
    .line 631
    move/from16 v16, v9

    .line 632
    .line 633
    move-object v9, v1

    .line 634
    move/from16 v8, p5

    .line 635
    .line 636
    move-object v3, v7

    .line 637
    move-object v2, v13

    .line 638
    move-object/from16 v13, v17

    .line 639
    .line 640
    move-object/from16 v1, v19

    .line 641
    .line 642
    const/4 v14, 0x1

    .line 643
    move-object/from16 v7, p7

    .line 644
    .line 645
    invoke-direct/range {v0 .. v13}, Lw7/T;-><init>(LT0/A;LQ/k;Ljava/lang/String;Lq7/k;ILandroid/content/Context;Loi/l;ZLz0/D1;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;LH0/h;Lz0/r0;)V

    .line 646
    .line 647
    .line 648
    const v1, -0x44dbce48

    .line 649
    .line 650
    .line 651
    invoke-static {v1, v14, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 652
    .line 653
    .line 654
    move-result-object v8

    .line 655
    shr-int/lit8 v0, v26, 0x9

    .line 656
    .line 657
    and-int/lit8 v0, v0, 0xe

    .line 658
    .line 659
    const v1, 0x6000180

    .line 660
    .line 661
    .line 662
    or-int/2addr v0, v1

    .line 663
    shr-int/lit8 v1, v26, 0x15

    .line 664
    .line 665
    and-int/lit8 v1, v1, 0x70

    .line 666
    .line 667
    or-int v10, v0, v1

    .line 668
    .line 669
    const/4 v7, 0x0

    .line 670
    move/from16 v0, p3

    .line 671
    .line 672
    move/from16 v1, p8

    .line 673
    .line 674
    move-object v9, v15

    .line 675
    move/from16 v5, v16

    .line 676
    .line 677
    move-object/from16 v4, v20

    .line 678
    .line 679
    move-object/from16 v6, v21

    .line 680
    .line 681
    move/from16 v2, v25

    .line 682
    .line 683
    move-object/from16 v3, v27

    .line 684
    .line 685
    invoke-static/range {v0 .. v10}, LSb/B4;->a(IZFLjava/util/List;Ljava/util/List;ILoi/l;LSb/n4;LH0/h;Lz0/n;I)V

    .line 686
    .line 687
    .line 688
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Item;

    .line 689
    .line 690
    .line 691
    :goto_14
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 692
    .line 693
    .line 694
    move-result-object v12

    .line 695
    if-eqz v12, :cond_25

    .line 696
    .line 697
    new-instance v0, Lw7/N;

    .line 698
    .line 699
    move-object/from16 v1, p0

    .line 700
    .line 701
    move-object/from16 v2, p1

    .line 702
    .line 703
    move-object/from16 v3, p2

    .line 704
    .line 705
    move/from16 v4, p3

    .line 706
    .line 707
    move/from16 v5, p4

    .line 708
    .line 709
    move/from16 v6, p5

    .line 710
    .line 711
    move-object/from16 v7, p6

    .line 712
    .line 713
    move-object/from16 v8, p7

    .line 714
    .line 715
    move/from16 v9, p8

    .line 716
    .line 717
    move-object/from16 v10, p9

    .line 718
    .line 719
    move/from16 v11, p11

    .line 720
    .line 721
    invoke-direct/range {v0 .. v11}, Lw7/N;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IIZLoi/a;Loi/l;ZLH0/h;I)V

    .line 722
    .line 723
    .line 724
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 725
    .line 726
    :cond_25
    return-void
.end method

.method public static final c(LU/d;LO0/i;Lq7/j;Lq7/k;LCk/r0;IILcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Ld1/a;Loi/a;ZZLoi/l;Lz0/n;I)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v3, p2

    move-object/from16 v15, p4

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v7, p11

    move/from16 v1, p16

    const-string v2, "<this>"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "playlistAudioPreviewState"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "playlistVerticalDragState"

    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onMoveItemStarted"

    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onMoveItemEnd"

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "hapticFeedback"

    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "firstTrackBgColor"

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, -0x1c6e6fdc

    move-object/from16 v4, p15

    .line 1
    invoke-interface {v4, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v2

    and-int/lit8 v4, v1, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v1

    goto :goto_1

    :cond_1
    move v4, v1

    :goto_1
    and-int/lit16 v8, v1, 0x180

    if-nez v8, :cond_3

    invoke-virtual {v2, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x100

    goto :goto_2

    :cond_2
    const/16 v8, 0x80

    :goto_2
    or-int/2addr v4, v8

    :cond_3
    and-int/lit16 v8, v1, 0xc00

    const/16 v16, 0x800

    if-nez v8, :cond_5

    move-object/from16 v8, p3

    invoke-virtual {v2, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_4

    move/from16 v17, v16

    goto :goto_3

    :cond_4
    const/16 v17, 0x400

    :goto_3
    or-int v4, v4, v17

    goto :goto_4

    :cond_5
    move-object/from16 v8, p3

    :goto_4
    and-int/lit16 v5, v1, 0x6000

    const/16 v17, 0x4000

    const/16 v18, 0x2000

    if-nez v5, :cond_7

    invoke-virtual {v2, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    move/from16 v5, v17

    goto :goto_5

    :cond_6
    move/from16 v5, v18

    :goto_5
    or-int/2addr v4, v5

    :cond_7
    const/high16 v5, 0x30000

    and-int/2addr v5, v1

    if-nez v5, :cond_9

    move/from16 v5, p5

    invoke-virtual {v2, v5}, Lz0/q;->e(I)Z

    move-result v19

    if-eqz v19, :cond_8

    const/high16 v19, 0x20000

    goto :goto_6

    :cond_8
    const/high16 v19, 0x10000

    :goto_6
    or-int v4, v4, v19

    goto :goto_7

    :cond_9
    move/from16 v5, p5

    :goto_7
    const/high16 v19, 0x180000

    and-int v19, v1, v19

    move/from16 v6, p6

    if-nez v19, :cond_b

    invoke-virtual {v2, v6}, Lz0/q;->e(I)Z

    move-result v20

    if-eqz v20, :cond_a

    const/high16 v20, 0x100000

    goto :goto_8

    :cond_a
    const/high16 v20, 0x80000

    :goto_8
    or-int v4, v4, v20

    :cond_b
    const/high16 v20, 0xc00000

    and-int v20, v1, v20

    move-object/from16 v12, p7

    if-nez v20, :cond_d

    invoke-virtual {v2, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_c

    const/high16 v21, 0x800000

    goto :goto_9

    :cond_c
    const/high16 v21, 0x400000

    :goto_9
    or-int v4, v4, v21

    :cond_d
    const/high16 v21, 0x6000000

    and-int v21, v1, v21

    if-nez v21, :cond_f

    invoke-virtual {v2, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_e

    const/high16 v21, 0x4000000

    goto :goto_a

    :cond_e
    const/high16 v21, 0x2000000

    :goto_a
    or-int v4, v4, v21

    :cond_f
    const/high16 v21, 0x30000000

    and-int v21, v1, v21

    if-nez v21, :cond_11

    invoke-virtual {v2, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_10

    const/high16 v21, 0x20000000

    goto :goto_b

    :cond_10
    const/high16 v21, 0x10000000

    :goto_b
    or-int v4, v4, v21

    :cond_11
    move/from16 v21, v4

    invoke-virtual {v2, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    const/16 v19, 0x4

    goto :goto_c

    :cond_12
    const/16 v19, 0x2

    :goto_c
    invoke-virtual {v2, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_13

    const/16 v4, 0x20

    goto :goto_d

    :cond_13
    const/16 v4, 0x10

    :goto_d
    or-int v4, v19, v4

    move/from16 v13, p12

    invoke-virtual {v2, v13}, Lz0/q;->c(Z)Z

    move-result v19

    if-eqz v19, :cond_14

    const/16 v20, 0x100

    goto :goto_e

    :cond_14
    const/16 v20, 0x80

    :goto_e
    or-int v4, v4, v20

    move/from16 v14, p13

    invoke-virtual {v2, v14}, Lz0/q;->c(Z)Z

    move-result v19

    if-eqz v19, :cond_15

    goto :goto_f

    :cond_15
    const/16 v16, 0x400

    :goto_f
    or-int v4, v4, v16

    move-object/from16 v0, p14

    invoke-virtual {v2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_16

    goto :goto_10

    :cond_16
    move/from16 v17, v18

    :goto_10
    or-int v4, v4, v17

    const v16, 0x12492483

    and-int v0, v21, v16

    const v1, 0x12492482

    if-ne v0, v1, :cond_18

    and-int/lit16 v0, v4, 0x2493

    const/16 v1, 0x2492

    if-ne v0, v1, :cond_18

    invoke-virtual {v2}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_11

    .line 2
    :cond_17
    invoke-virtual {v2}, Lz0/q;->I()V

    move-object v0, v2

    goto :goto_12

    .line 3
    :cond_18
    :goto_11
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 4
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 5
    check-cast v0, Landroid/content/Context;

    .line 6
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    sget-object v17, LO0/i$a;->a:LO0/i$a;

    new-instance v1, Lw7/V;

    move v4, v14

    move-object v14, v0

    move-object v0, v2

    move-object v2, v12

    move-object v12, v11

    move-object v11, v9

    move v9, v4

    move v4, v13

    move-object v13, v10

    move v10, v4

    move-object v4, v3

    move-object v3, v8

    move-object/from16 v8, p14

    invoke-direct/range {v1 .. v14}, Lw7/V;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IILoi/a;Loi/l;ZZLoi/a;Ld1/a;Loi/a;Landroid/content/Context;)V

    const v2, 0x46c0fd0a

    const/4 v3, 0x1

    invoke-static {v2, v3, v1, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v6

    and-int/lit8 v1, v21, 0xe

    const/high16 v2, 0x1b0000

    or-int/2addr v1, v2

    shr-int/lit8 v2, v21, 0x9

    and-int/lit8 v3, v2, 0x70

    or-int/2addr v1, v3

    and-int/lit16 v2, v2, 0x380

    or-int v8, v1, v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v7, v0

    move-object v1, v15

    move-object/from16 v2, v16

    move-object/from16 v5, v17

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, LCk/n0;->a(LU/d;LCk/r0;Ljava/lang/Integer;LO0/i;ZLO0/i;LH0/h;Lz0/n;I)V

    move-object v0, v7

    .line 7
    :goto_12
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_19

    move-object v1, v0

    new-instance v0, Lw7/K;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    move/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move-object/from16 v22, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v16}, Lw7/K;-><init>(LU/d;LO0/i;Lq7/j;Lq7/k;LCk/r0;IILcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Ld1/a;Loi/a;ZZLoi/l;I)V

    move-object/from16 v1, v22

    .line 8
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_19
    return-void
.end method
