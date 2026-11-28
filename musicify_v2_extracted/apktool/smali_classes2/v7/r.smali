.class public final Lv7/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lv7/F;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "buttonState"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "callbacks"

    .line 11
    .line 12
    move-object/from16 v3, p2

    .line 13
    .line 14
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x51e2eed8

    .line 18
    .line 19
    .line 20
    move-object/from16 v4, p4

    .line 21
    .line 22
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int v0, p5, v0

    .line 36
    .line 37
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/16 v5, 0x10

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v4, v5

    .line 49
    :goto_1
    or-int/2addr v0, v4

    .line 50
    move-object/from16 v4, p3

    .line 51
    .line 52
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    const/16 v6, 0x800

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v6, 0x400

    .line 62
    .line 63
    :goto_2
    or-int/2addr v0, v6

    .line 64
    and-int/lit16 v6, v0, 0x493

    .line 65
    .line 66
    const/16 v7, 0x492

    .line 67
    .line 68
    if-ne v6, v7, :cond_4

    .line 69
    .line 70
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-nez v6, :cond_3

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_7

    .line 81
    .line 82
    :cond_4
    :goto_3
    invoke-static {v11}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const v7, 0x13683e33

    .line 87
    .line 88
    .line 89
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    iget-object v9, v6, LRb/b;->c:Lm7/d;

    .line 101
    .line 102
    if-nez v7, :cond_5

    .line 103
    .line 104
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-ne v8, v7, :cond_a

    .line 107
    .line 108
    :cond_5
    sget v7, Ls7/b;->g:F

    .line 109
    .line 110
    const v7, 0x3ca3d70a    # 0.02f

    .line 111
    .line 112
    .line 113
    const v8, 0x3d23d70a    # 0.04f

    .line 114
    .line 115
    .line 116
    iget-boolean v6, v6, LRb/b;->a:Z

    .line 117
    .line 118
    if-eqz v6, :cond_6

    .line 119
    .line 120
    move v10, v8

    .line 121
    goto :goto_4

    .line 122
    :cond_6
    move v10, v7

    .line 123
    :goto_4
    if-eqz v6, :cond_7

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_7
    const v8, 0x3d4ccccd    # 0.05f

    .line 127
    .line 128
    .line 129
    :goto_5
    add-float/2addr v7, v10

    .line 130
    add-float/2addr v7, v8

    .line 131
    if-eqz v6, :cond_8

    .line 132
    .line 133
    sget-wide v12, LV0/y;->e:J

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_8
    sget-wide v12, LV0/y;->b:J

    .line 137
    .line 138
    :goto_6
    invoke-static {v12, v13, v10}, LV0/y;->b(JF)J

    .line 139
    .line 140
    .line 141
    move-result-wide v15

    .line 142
    invoke-static {v12, v13, v8}, LV0/y;->b(JF)J

    .line 143
    .line 144
    .line 145
    move-result-wide v17

    .line 146
    invoke-static {v12, v13, v7}, LV0/y;->b(JF)J

    .line 147
    .line 148
    .line 149
    move-result-wide v19

    .line 150
    if-eqz v6, :cond_9

    .line 151
    .line 152
    const/16 v5, 0x11

    .line 153
    .line 154
    :cond_9
    move/from16 v21, v5

    .line 155
    .line 156
    iget v5, v9, Lm7/d;->a:I

    .line 157
    .line 158
    invoke-static {v5}, LF3/m;->c(I)J

    .line 159
    .line 160
    .line 161
    move-result-wide v22

    .line 162
    iget v5, v9, Lm7/d;->b:I

    .line 163
    .line 164
    invoke-static {v5}, LF3/m;->c(I)J

    .line 165
    .line 166
    .line 167
    move-result-wide v24

    .line 168
    new-instance v14, Ls7/b;

    .line 169
    .line 170
    invoke-direct/range {v14 .. v25}, Ls7/b;-><init>(JJJIJJ)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    move-object v8, v14

    .line 177
    :cond_a
    check-cast v8, Ls7/b;

    .line 178
    .line 179
    const/4 v5, 0x0

    .line 180
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 184
    .line 185
    iget-object v6, v1, Lv7/F;->l:Lv7/t;

    .line 186
    .line 187
    iget v7, v6, Lv7/t;->a:F

    .line 188
    .line 189
    invoke-static {v5, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-static {v5, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 194
    .line 195
    .line 196
    iget v5, v9, Lm7/d;->a:I

    .line 197
    .line 198
    invoke-static {v5}, LF3/m;->c(I)J

    .line 199
    .line 200
    .line 201
    move-result-wide v9

    .line 202
    shl-int/lit8 v0, v0, 0x3

    .line 203
    .line 204
    const v5, 0xff80

    .line 205
    .line 206
    .line 207
    and-int v12, v0, v5

    .line 208
    .line 209
    const/4 v2, 0x0

    .line 210
    move-object v3, v8

    .line 211
    move-wide v7, v9

    .line 212
    iget-object v9, v1, Lv7/F;->d:LS/e$e;

    .line 213
    .line 214
    iget v10, v6, Lv7/t;->b:F

    .line 215
    .line 216
    move-object/from16 v5, p2

    .line 217
    .line 218
    move-object v6, v4

    .line 219
    move-object/from16 v4, p1

    .line 220
    .line 221
    invoke-static/range {v2 .. v12}, Lv7/r;->b(LO0/i$a;Ls7/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;JLS/e$e;FLz0/n;I)V

    .line 222
    .line 223
    .line 224
    :goto_7
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    if-eqz v7, :cond_b

    .line 229
    .line 230
    new-instance v0, LX6/f;

    .line 231
    .line 232
    const/4 v6, 0x2

    .line 233
    move-object/from16 v2, p1

    .line 234
    .line 235
    move-object/from16 v3, p2

    .line 236
    .line 237
    move-object/from16 v4, p3

    .line 238
    .line 239
    move/from16 v5, p5

    .line 240
    .line 241
    invoke-direct/range {v0 .. v6}, LX6/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 242
    .line 243
    .line 244
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 245
    .line 246
    :cond_b
    return-void
.end method

.method public static final b(LO0/i$a;Ls7/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;JLS/e$e;FLz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v8, p3

    .line 6
    .line 7
    move-object/from16 v9, p7

    .line 8
    .line 9
    move/from16 v10, p8

    .line 10
    .line 11
    move/from16 v11, p10

    .line 12
    .line 13
    const-string v0, "collectionActionButtonStyle"

    .line 14
    .line 15
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "buttonState"

    .line 19
    .line 20
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "callbacks"

    .line 24
    .line 25
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x6929657b

    .line 29
    .line 30
    .line 31
    move-object/from16 v1, p9

    .line 32
    .line 33
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    or-int/lit8 v0, v11, 0x6

    .line 38
    .line 39
    and-int/lit8 v1, v11, 0x30

    .line 40
    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    const/16 v1, 0x20

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/16 v1, 0x10

    .line 53
    .line 54
    :goto_0
    or-int/2addr v0, v1

    .line 55
    :cond_1
    and-int/lit16 v1, v11, 0x180

    .line 56
    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    const/16 v1, 0x100

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/16 v1, 0x80

    .line 69
    .line 70
    :goto_1
    or-int/2addr v0, v1

    .line 71
    :cond_3
    and-int/lit16 v1, v11, 0xc00

    .line 72
    .line 73
    if-nez v1, :cond_5

    .line 74
    .line 75
    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_4

    .line 80
    .line 81
    const/16 v1, 0x800

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    const/16 v1, 0x400

    .line 85
    .line 86
    :goto_2
    or-int/2addr v0, v1

    .line 87
    :cond_5
    and-int/lit16 v1, v11, 0x6000

    .line 88
    .line 89
    move-object/from16 v5, p4

    .line 90
    .line 91
    if-nez v1, :cond_7

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_6

    .line 98
    .line 99
    const/16 v1, 0x4000

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_6
    const/16 v1, 0x2000

    .line 103
    .line 104
    :goto_3
    or-int/2addr v0, v1

    .line 105
    :cond_7
    const/high16 v1, 0x30000

    .line 106
    .line 107
    and-int/2addr v1, v11

    .line 108
    move-wide/from16 v13, p5

    .line 109
    .line 110
    if-nez v1, :cond_9

    .line 111
    .line 112
    invoke-virtual {v4, v13, v14}, Lz0/q;->f(J)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_8

    .line 117
    .line 118
    const/high16 v1, 0x20000

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_8
    const/high16 v1, 0x10000

    .line 122
    .line 123
    :goto_4
    or-int/2addr v0, v1

    .line 124
    :cond_9
    const/high16 v1, 0x180000

    .line 125
    .line 126
    and-int/2addr v1, v11

    .line 127
    if-nez v1, :cond_b

    .line 128
    .line 129
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_a

    .line 134
    .line 135
    const/high16 v1, 0x100000

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_a
    const/high16 v1, 0x80000

    .line 139
    .line 140
    :goto_5
    or-int/2addr v0, v1

    .line 141
    :cond_b
    const/high16 v1, 0xc00000

    .line 142
    .line 143
    and-int/2addr v1, v11

    .line 144
    if-nez v1, :cond_d

    .line 145
    .line 146
    invoke-virtual {v4, v10}, Lz0/q;->d(F)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_c

    .line 151
    .line 152
    const/high16 v1, 0x800000

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_c
    const/high16 v1, 0x400000

    .line 156
    .line 157
    :goto_6
    or-int/2addr v0, v1

    .line 158
    :cond_d
    move v7, v0

    .line 159
    const v0, 0x492493

    .line 160
    .line 161
    .line 162
    and-int/2addr v0, v7

    .line 163
    const v1, 0x492492

    .line 164
    .line 165
    .line 166
    if-ne v0, v1, :cond_f

    .line 167
    .line 168
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_e

    .line 173
    .line 174
    goto :goto_7

    .line 175
    :cond_e
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    move-object/from16 v1, p0

    .line 179
    .line 180
    goto/16 :goto_d

    .line 181
    .line 182
    :cond_f
    :goto_7
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 183
    .line 184
    const/high16 v0, 0x3f800000    # 1.0f

    .line 185
    .line 186
    invoke-static {v12, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 191
    .line 192
    sget-object v3, LS/e;->a:LS/e$k;

    .line 193
    .line 194
    const/16 v15, 0x30

    .line 195
    .line 196
    invoke-static {v3, v1, v4, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iget-wide v2, v4, Lz0/q;->T:J

    .line 201
    .line 202
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-static {v0, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 215
    .line 216
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 220
    .line 221
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 222
    .line 223
    .line 224
    move/from16 p0, v2

    .line 225
    .line 226
    iget-boolean v2, v4, Lz0/q;->S:Z

    .line 227
    .line 228
    if-eqz v2, :cond_10

    .line 229
    .line 230
    invoke-virtual {v4, v15}, Lz0/q;->H(Loi/a;)V

    .line 231
    .line 232
    .line 233
    goto :goto_8

    .line 234
    :cond_10
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 235
    .line 236
    .line 237
    :goto_8
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 238
    .line 239
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 243
    .line 244
    invoke-static {v3, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 245
    .line 246
    .line 247
    invoke-static/range {p0 .. p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 252
    .line 253
    invoke-static {v4, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 254
    .line 255
    .line 256
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 257
    .line 258
    invoke-static {v4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 259
    .line 260
    .line 261
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 262
    .line 263
    invoke-static {v0, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 264
    .line 265
    .line 266
    const v0, -0x180e54fc    # -2.28249E24f

    .line 267
    .line 268
    .line 269
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 270
    .line 271
    .line 272
    sget-object v0, LS/e;->e:LS/e$c;

    .line 273
    .line 274
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    const v18, 0x7f7fffff    # Float.MAX_VALUE

    .line 279
    .line 280
    .line 281
    const-string v19, "invalid weight; must be greater than zero"

    .line 282
    .line 283
    const-wide/16 v20, 0x0

    .line 284
    .line 285
    const/high16 v15, 0x3f000000    # 0.5f

    .line 286
    .line 287
    const/4 v1, 0x1

    .line 288
    if-eqz v0, :cond_13

    .line 289
    .line 290
    float-to-double v2, v15

    .line 291
    cmpl-double v0, v2, v20

    .line 292
    .line 293
    if-lez v0, :cond_11

    .line 294
    .line 295
    goto :goto_9

    .line 296
    :cond_11
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :goto_9
    new-instance v0, LS/x0;

    .line 300
    .line 301
    cmpl-float v2, v15, v18

    .line 302
    .line 303
    if-lez v2, :cond_12

    .line 304
    .line 305
    move/from16 v2, v18

    .line 306
    .line 307
    goto :goto_a

    .line 308
    :cond_12
    move v2, v15

    .line 309
    :goto_a
    invoke-direct {v0, v2, v1}, LS/x0;-><init>(FZ)V

    .line 310
    .line 311
    .line 312
    invoke-static {v0, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 313
    .line 314
    .line 315
    :cond_13
    const/4 v0, 0x0

    .line 316
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 317
    .line 318
    .line 319
    const-string v2, "com.apple.android.music:id/button_shuffle"

    .line 320
    .line 321
    invoke-static {v12, v2, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    shr-int/lit8 v3, v7, 0x9

    .line 326
    .line 327
    and-int/lit8 v3, v3, 0x70

    .line 328
    .line 329
    move/from16 p9, v7

    .line 330
    .line 331
    shl-int/lit8 v7, p9, 0x3

    .line 332
    .line 333
    and-int/lit16 v0, v7, 0x380

    .line 334
    .line 335
    or-int/2addr v0, v3

    .line 336
    iget-object v3, v8, LB7/c;->d:Loi/a;

    .line 337
    .line 338
    move-object v1, v5

    .line 339
    const/4 v9, 0x0

    .line 340
    move v5, v0

    .line 341
    move-object v0, v2

    .line 342
    move-object/from16 v2, p1

    .line 343
    .line 344
    invoke-static/range {v0 .. v5}, Ls7/u;->d(LO0/i;Lmh/w;Ls7/b;Loi/a;Lz0/n;I)V

    .line 345
    .line 346
    .line 347
    invoke-static {v12, v10}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v0, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 352
    .line 353
    .line 354
    const-string v0, "com.apple.android.music:id/button_play"

    .line 355
    .line 356
    invoke-static {v12, v0, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    shr-int/lit8 v1, p9, 0xc

    .line 361
    .line 362
    and-int/lit8 v1, v1, 0x70

    .line 363
    .line 364
    iget-object v2, v8, LB7/c;->c:Loi/a;

    .line 365
    .line 366
    move/from16 v16, v15

    .line 367
    .line 368
    move-object v15, v0

    .line 369
    move-object v0, v12

    .line 370
    move v12, v1

    .line 371
    move/from16 v1, v16

    .line 372
    .line 373
    move-object/from16 v16, v2

    .line 374
    .line 375
    move-object/from16 v17, v4

    .line 376
    .line 377
    invoke-static/range {v12 .. v17}, Ls7/u;->c(IJLO0/i;Loi/a;Lz0/n;)V

    .line 378
    .line 379
    .line 380
    const v2, -0x180dfdc7

    .line 381
    .line 382
    .line 383
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 384
    .line 385
    .line 386
    iget-boolean v2, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->d:Z

    .line 387
    .line 388
    if-eqz v2, :cond_14

    .line 389
    .line 390
    invoke-static {v0, v10}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    invoke-static {v2, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 395
    .line 396
    .line 397
    const-string v2, "com.apple.android.music:id/collection_state_menu_item"

    .line 398
    .line 399
    invoke-static {v0, v2, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    shr-int/lit8 v3, p9, 0x6

    .line 404
    .line 405
    and-int/lit16 v3, v3, 0x380

    .line 406
    .line 407
    and-int/lit16 v5, v7, 0x1c00

    .line 408
    .line 409
    or-int/2addr v3, v5

    .line 410
    const v5, 0xe000

    .line 411
    .line 412
    .line 413
    shl-int/lit8 v7, p9, 0x9

    .line 414
    .line 415
    and-int/2addr v5, v7

    .line 416
    or-int v7, v3, v5

    .line 417
    .line 418
    move-object v3, v0

    .line 419
    const/4 v0, 0x0

    .line 420
    iget-object v5, v8, LB7/c;->e:Loi/a;

    .line 421
    .line 422
    move v13, v1

    .line 423
    move-object v1, v2

    .line 424
    move-object v12, v3

    .line 425
    move-object v3, v6

    .line 426
    move-object/from16 v2, p4

    .line 427
    .line 428
    move-object v6, v4

    .line 429
    move-object/from16 v4, p1

    .line 430
    .line 431
    invoke-static/range {v0 .. v7}, Ls7/u;->a(LO0/i;LO0/i;Lmh/w;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;Ls7/b;Loi/a;Lz0/n;I)V

    .line 432
    .line 433
    .line 434
    move-object v4, v6

    .line 435
    goto :goto_b

    .line 436
    :cond_14
    move-object v12, v0

    .line 437
    move v13, v1

    .line 438
    :goto_b
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 439
    .line 440
    .line 441
    float-to-double v0, v13

    .line 442
    cmpl-double v0, v0, v20

    .line 443
    .line 444
    if-lez v0, :cond_15

    .line 445
    .line 446
    goto :goto_c

    .line 447
    :cond_15
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    :goto_c
    new-instance v0, LS/x0;

    .line 451
    .line 452
    cmpl-float v1, v13, v18

    .line 453
    .line 454
    if-lez v1, :cond_16

    .line 455
    .line 456
    move/from16 v13, v18

    .line 457
    .line 458
    :cond_16
    const/4 v1, 0x1

    .line 459
    invoke-direct {v0, v13, v1}, LS/x0;-><init>(FZ)V

    .line 460
    .line 461
    .line 462
    invoke-static {v0, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 466
    .line 467
    .line 468
    move-object v1, v12

    .line 469
    :goto_d
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 470
    .line 471
    .line 472
    move-result-object v12

    .line 473
    if-eqz v12, :cond_17

    .line 474
    .line 475
    new-instance v0, Lv7/q;

    .line 476
    .line 477
    move-object/from16 v2, p1

    .line 478
    .line 479
    move-object/from16 v3, p2

    .line 480
    .line 481
    move-object/from16 v5, p4

    .line 482
    .line 483
    move-wide/from16 v6, p5

    .line 484
    .line 485
    move-object v4, v8

    .line 486
    move v9, v10

    .line 487
    move v10, v11

    .line 488
    move-object/from16 v8, p7

    .line 489
    .line 490
    invoke-direct/range {v0 .. v10}, Lv7/q;-><init>(LO0/i$a;Ls7/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;JLS/e$e;FI)V

    .line 491
    .line 492
    .line 493
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 494
    .line 495
    :cond_17
    return-void
.end method
