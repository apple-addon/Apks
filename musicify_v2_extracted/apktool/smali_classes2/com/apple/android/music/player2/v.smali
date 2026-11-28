.class public final Lcom/apple/android/music/player2/v;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILz0/n;I)V
    .locals 28

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, -0x6d9abacc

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
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->e(I)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v4

    .line 24
    :goto_0
    or-int/2addr v3, v1

    .line 25
    const/4 v5, 0x3

    .line 26
    and-int/2addr v3, v5

    .line 27
    if-ne v3, v4, :cond_3

    .line 28
    .line 29
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    :cond_2
    move-object/from16 v24, v2

    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_3
    :goto_1
    const v3, -0x8245d19

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-ne v3, v4, :cond_4

    .line 56
    .line 57
    new-instance v3, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/music/player2/m;->values()[Lcom/apple/android/music/player2/m;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v3, v4}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/player2/p;->values()[Lcom/apple/android/music/player2/p;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v3, v4}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_4
    check-cast v3, Ljava/util/List;

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 83
    .line 84
    .line 85
    check-cast v3, Ljava/lang/Iterable;

    .line 86
    .line 87
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    const/4 v6, 0x0

    .line 96
    if-eqz v4, :cond_6

    .line 97
    .line 98
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    move-object v7, v4

    .line 103
    check-cast v7, Lcom/apple/android/music/player2/l0;

    .line 104
    .line 105
    invoke-interface {v7}, Lcom/apple/android/music/player2/l0;->getId()I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-ne v7, v0, :cond_5

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_6
    move-object v4, v6

    .line 113
    :goto_2
    check-cast v4, Lcom/apple/android/music/player2/l0;

    .line 114
    .line 115
    if-eqz v4, :cond_7

    .line 116
    .line 117
    invoke-interface {v4}, Lcom/apple/android/music/player2/l0;->getTitle()I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    :cond_7
    if-eqz v6, :cond_2

    .line 126
    .line 127
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    invoke-static {v2, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 136
    .line 137
    const/high16 v6, 0x3f800000    # 1.0f

    .line 138
    .line 139
    invoke-static {v4, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    sget v6, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 144
    .line 145
    const/4 v7, 0x0

    .line 146
    const/4 v8, 0x1

    .line 147
    invoke-static {v4, v7, v6, v8}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 152
    .line 153
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    check-cast v6, Lbc/a;

    .line 158
    .line 159
    iget-wide v6, v6, Lbc/a;->z:J

    .line 160
    .line 161
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 162
    .line 163
    invoke-virtual {v2, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    check-cast v8, Lbc/g;

    .line 168
    .line 169
    iget-object v8, v8, Lbc/g;->j:Lg8/a;

    .line 170
    .line 171
    invoke-virtual {v8, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 172
    .line 173
    .line 174
    move-result-object v23

    .line 175
    new-instance v15, LK1/h;

    .line 176
    .line 177
    invoke-direct {v15, v5}, LK1/h;-><init>(I)V

    .line 178
    .line 179
    .line 180
    const/16 v22, 0x0

    .line 181
    .line 182
    const/16 v25, 0x30

    .line 183
    .line 184
    move-wide v5, v6

    .line 185
    const-wide/16 v7, 0x0

    .line 186
    .line 187
    const/4 v9, 0x0

    .line 188
    const/4 v10, 0x0

    .line 189
    const/4 v11, 0x0

    .line 190
    const-wide/16 v12, 0x0

    .line 191
    .line 192
    const/4 v14, 0x0

    .line 193
    const-wide/16 v16, 0x0

    .line 194
    .line 195
    const/16 v18, 0x0

    .line 196
    .line 197
    const/16 v19, 0x0

    .line 198
    .line 199
    const/16 v20, 0x0

    .line 200
    .line 201
    const/16 v21, 0x0

    .line 202
    .line 203
    const/16 v26, 0x0

    .line 204
    .line 205
    const v27, 0x1fbf8

    .line 206
    .line 207
    .line 208
    move-object/from16 v24, v2

    .line 209
    .line 210
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 211
    .line 212
    .line 213
    :goto_3
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    if-eqz v2, :cond_8

    .line 218
    .line 219
    new-instance v3, Lcom/apple/android/music/player2/u;

    .line 220
    .line 221
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/player2/u;-><init>(II)V

    .line 222
    .line 223
    .line 224
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 225
    .line 226
    :cond_8
    return-void
.end method

.method public static final b(Lz0/n;I)V
    .locals 20

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x3

    .line 5
    const v3, 0x5f353c8

    .line 6
    .line 7
    .line 8
    move-object/from16 v4, p0

    .line 9
    .line 10
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 24
    .line 25
    .line 26
    move-object/from16 v17, v3

    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_1
    :goto_0
    const v4, -0x2d643ccf

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 41
    .line 42
    if-ne v4, v5, :cond_3

    .line 43
    .line 44
    const-class v4, Lcom/apple/android/music/player2/v$b;

    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const/4 v4, 0x0

    .line 58
    :goto_1
    invoke-virtual {v3, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    check-cast v4, Ljava/lang/String;

    .line 62
    .line 63
    const/4 v6, 0x0

    .line 64
    invoke-virtual {v3, v6}, Lz0/q;->Y(Z)V

    .line 65
    .line 66
    .line 67
    invoke-static {v3}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    if-eqz v7, :cond_f

    .line 72
    .line 73
    instance-of v8, v7, Landroidx/lifecycle/q;

    .line 74
    .line 75
    if-eqz v8, :cond_4

    .line 76
    .line 77
    move-object v8, v7

    .line 78
    check-cast v8, Landroidx/lifecycle/q;

    .line 79
    .line 80
    invoke-interface {v8}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    sget-object v8, Ls3/a$a;->b:Ls3/a$a;

    .line 86
    .line 87
    :goto_2
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 88
    .line 89
    const-class v10, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 90
    .line 91
    invoke-virtual {v9, v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    invoke-static {v9, v7, v8, v3}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    check-cast v7, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 100
    .line 101
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 102
    .line 103
    invoke-virtual {v3, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    check-cast v8, Landroid/content/Context;

    .line 108
    .line 109
    invoke-static {v6, v3, v6, v2}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 110
    .line 111
    .line 112
    move-result-object v12

    .line 113
    invoke-virtual {v7}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getShowBottomSheet()Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_d

    .line 118
    .line 119
    invoke-virtual {v7}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelFadePlayerControlsJob()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    if-ne v9, v5, :cond_5

    .line 127
    .line 128
    sget-object v9, Lz0/V;->a:Lz0/S;

    .line 129
    .line 130
    invoke-virtual {v3}, Lz0/q;->p()Lei/e;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-static {v9, v3}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    :cond_5
    check-cast v9, LNj/G;

    .line 139
    .line 140
    const v10, -0x2d63d822

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v10}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    if-ne v10, v5, :cond_6

    .line 151
    .line 152
    new-instance v10, Landroidx/navigation/fragment/f;

    .line 153
    .line 154
    invoke-direct {v10, v9, v12, v7, v1}, Landroidx/navigation/fragment/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_6
    check-cast v10, Loi/a;

    .line 161
    .line 162
    const v9, -0x2d639b8e

    .line 163
    .line 164
    .line 165
    invoke-static {v9, v3, v6}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    if-ne v9, v5, :cond_7

    .line 170
    .line 171
    new-instance v9, Lcom/apple/android/music/player2/t;

    .line 172
    .line 173
    invoke-direct {v9, v7, v4, v10, v8}, Lcom/apple/android/music/player2/t;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;Loi/a;Landroid/content/Context;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_7
    check-cast v9, Loi/p;

    .line 180
    .line 181
    invoke-virtual {v3, v6}, Lz0/q;->Y(Z)V

    .line 182
    .line 183
    .line 184
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 185
    .line 186
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    check-cast v8, Lbc/l;

    .line 191
    .line 192
    iget v8, v8, Lbc/l;->C:F

    .line 193
    .line 194
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    check-cast v10, Lbc/l;

    .line 199
    .line 200
    iget v10, v10, Lbc/l;->b:F

    .line 201
    .line 202
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    check-cast v4, Lbc/l;

    .line 207
    .line 208
    iget v4, v4, Lbc/l;->b:F

    .line 209
    .line 210
    const/16 v11, 0x8

    .line 211
    .line 212
    const/4 v13, 0x0

    .line 213
    invoke-static {v10, v8, v4, v13, v11}, LS/O0;->b(FFFFI)LS/T0;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-virtual {v7}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getBottomSheetMenuId()I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    const v10, 0x7f0a08c9

    .line 222
    .line 223
    .line 224
    if-ne v8, v10, :cond_8

    .line 225
    .line 226
    sget v8, Lcom/apple/android/music/player2/s;->b:F

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_8
    sget v8, Lcom/apple/android/music/player2/s;->c:F

    .line 230
    .line 231
    :goto_3
    sget-wide v10, LV0/y;->h:J

    .line 232
    .line 233
    const v13, -0x2d617030

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v13}, Lz0/q;->P(I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v13

    .line 243
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    if-nez v13, :cond_9

    .line 248
    .line 249
    if-ne v14, v5, :cond_a

    .line 250
    .line 251
    :cond_9
    new-instance v14, LSa/o;

    .line 252
    .line 253
    const/4 v13, 0x7

    .line 254
    invoke-direct {v14, v7, v13}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    :cond_a
    move-object v13, v14

    .line 261
    check-cast v13, Loi/a;

    .line 262
    .line 263
    invoke-virtual {v3, v6}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    const v14, -0x2d6199dd

    .line 267
    .line 268
    .line 269
    invoke-virtual {v3, v14}, Lz0/q;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v3, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v14

    .line 276
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v15

    .line 280
    if-nez v14, :cond_b

    .line 281
    .line 282
    if-ne v15, v5, :cond_c

    .line 283
    .line 284
    :cond_b
    new-instance v15, LBa/d0;

    .line 285
    .line 286
    invoke-direct {v15, v7, v2, v9}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v3, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_c
    check-cast v15, Loi/l;

    .line 293
    .line 294
    invoke-virtual {v3, v6}, Lz0/q;->Y(Z)V

    .line 295
    .line 296
    .line 297
    new-instance v2, Lcom/apple/android/music/player2/v$a;

    .line 298
    .line 299
    invoke-direct {v2, v7}, Lcom/apple/android/music/player2/v$a;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 300
    .line 301
    .line 302
    const v5, -0x6d013e15

    .line 303
    .line 304
    .line 305
    invoke-static {v5, v1, v2, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 306
    .line 307
    .line 308
    move-result-object v16

    .line 309
    const/4 v14, 0x0

    .line 310
    const/16 v18, 0xc00

    .line 311
    .line 312
    move-object v5, v4

    .line 313
    const/4 v4, 0x0

    .line 314
    move v6, v8

    .line 315
    move-wide v7, v10

    .line 316
    const-wide/16 v9, 0x0

    .line 317
    .line 318
    const/4 v11, 0x0

    .line 319
    const/16 v19, 0x131

    .line 320
    .line 321
    move-object/from16 v17, v3

    .line 322
    .line 323
    invoke-static/range {v4 .. v19}, Lcom/apple/android/music/ui/modal/x0;->a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V

    .line 324
    .line 325
    .line 326
    goto :goto_4

    .line 327
    :cond_d
    move-object/from16 v17, v3

    .line 328
    .line 329
    invoke-virtual {v7}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetFadePlayerControlsJob()V

    .line 330
    .line 331
    .line 332
    :goto_4
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    if-eqz v1, :cond_e

    .line 337
    .line 338
    new-instance v2, LZ2/I0;

    .line 339
    .line 340
    invoke-direct {v2, v0}, LZ2/I0;-><init>(I)V

    .line 341
    .line 342
    .line 343
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 344
    .line 345
    :cond_e
    return-void

    .line 346
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 347
    .line 348
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 349
    .line 350
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    throw v0
.end method
