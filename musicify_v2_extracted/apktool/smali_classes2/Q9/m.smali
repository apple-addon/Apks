.class public final LQ9/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IILz0/n;I)V
    .locals 29

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x6d64bda0

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3, v1}, Lz0/q;->e(I)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const/16 v4, 0x20

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v4, 0x10

    .line 26
    .line 27
    :goto_0
    or-int/2addr v4, v2

    .line 28
    and-int/lit8 v5, v4, 0x13

    .line 29
    .line 30
    const/16 v6, 0x12

    .line 31
    .line 32
    if-ne v5, v6, :cond_2

    .line 33
    .line 34
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    move-object/from16 v25, v3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 48
    .line 49
    const/high16 v6, 0x3f800000    # 1.0f

    .line 50
    .line 51
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    sget v9, LQ9/c;->b:F

    .line 56
    .line 57
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 58
    .line 59
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    check-cast v6, Lbc/l;

    .line 64
    .line 65
    iget v8, v6, Lbc/l;->b:F

    .line 66
    .line 67
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lbc/l;

    .line 72
    .line 73
    iget v10, v5, Lbc/l;->b:F

    .line 74
    .line 75
    const/16 v12, 0x8

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    move v6, v4

    .line 83
    invoke-static {v3, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v3, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    check-cast v7, Lbc/g;

    .line 94
    .line 95
    iget-object v7, v7, Lbc/g;->f:Lg8/a;

    .line 96
    .line 97
    invoke-virtual {v7, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 98
    .line 99
    .line 100
    move-result-object v24

    .line 101
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 102
    .line 103
    invoke-virtual {v3, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    check-cast v7, Lbc/a;

    .line 108
    .line 109
    iget-wide v7, v7, Lbc/a;->z:J

    .line 110
    .line 111
    new-instance v9, LK1/h;

    .line 112
    .line 113
    invoke-direct {v9, v1}, LK1/h;-><init>(I)V

    .line 114
    .line 115
    .line 116
    shr-int/lit8 v6, v6, 0x3

    .line 117
    .line 118
    and-int/lit8 v6, v6, 0xe

    .line 119
    .line 120
    or-int/lit16 v6, v6, 0x6000

    .line 121
    .line 122
    const/16 v23, 0x0

    .line 123
    .line 124
    const/16 v26, 0x0

    .line 125
    .line 126
    move/from16 v27, v6

    .line 127
    .line 128
    move-wide v6, v7

    .line 129
    move-object/from16 v16, v9

    .line 130
    .line 131
    const-wide/16 v8, 0x0

    .line 132
    .line 133
    const/4 v10, 0x0

    .line 134
    const/4 v11, 0x0

    .line 135
    const/4 v12, 0x0

    .line 136
    const-wide/16 v13, 0x0

    .line 137
    .line 138
    const/4 v15, 0x0

    .line 139
    const-wide/16 v17, 0x0

    .line 140
    .line 141
    const/16 v19, 0x0

    .line 142
    .line 143
    const/16 v20, 0x0

    .line 144
    .line 145
    const/16 v21, 0x2

    .line 146
    .line 147
    const/16 v22, 0x0

    .line 148
    .line 149
    const v28, 0x1bbf8

    .line 150
    .line 151
    .line 152
    move-object/from16 v25, v3

    .line 153
    .line 154
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 155
    .line 156
    .line 157
    :goto_2
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    if-eqz v3, :cond_3

    .line 162
    .line 163
    new-instance v4, LQ9/i;

    .line 164
    .line 165
    invoke-direct {v4, v0, v1, v2}, LQ9/i;-><init>(III)V

    .line 166
    .line 167
    .line 168
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 169
    .line 170
    :cond_3
    return-void
.end method

.method public static final b(ZZZLoi/a;Lz0/n;I)V
    .locals 22

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const-string v0, "onClickContinue"

    .line 8
    .line 9
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, -0xb6ace12

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p4

    .line 16
    .line 17
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-virtual {v12, v1}, Lz0/q;->c(Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x2

    .line 30
    :goto_0
    or-int v0, p5, v0

    .line 31
    .line 32
    move/from16 v8, p1

    .line 33
    .line 34
    invoke-virtual {v12, v8}, Lz0/q;->c(Z)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    const/16 v5, 0x20

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v5, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v0, v5

    .line 46
    invoke-virtual {v12, v3}, Lz0/q;->c(Z)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    const/16 v6, 0x100

    .line 51
    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    move v5, v6

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v5, 0x80

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v5

    .line 59
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    const/16 v7, 0x800

    .line 64
    .line 65
    if-eqz v5, :cond_3

    .line 66
    .line 67
    move v5, v7

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    const/16 v5, 0x400

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v5

    .line 72
    and-int/lit16 v5, v0, 0x493

    .line 73
    .line 74
    const/16 v9, 0x492

    .line 75
    .line 76
    if-ne v5, v9, :cond_5

    .line 77
    .line 78
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-nez v5, :cond_4

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_4
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_13

    .line 89
    .line 90
    :cond_5
    :goto_4
    const/4 v5, 0x0

    .line 91
    new-array v9, v5, [Ljava/lang/Object;

    .line 92
    .line 93
    const v10, -0x1da3c1cc

    .line 94
    .line 95
    .line 96
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-ne v10, v11, :cond_6

    .line 106
    .line 107
    new-instance v10, LQ9/d;

    .line 108
    .line 109
    const/4 v13, 0x0

    .line 110
    invoke-direct {v10, v13}, LQ9/d;-><init>(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v12, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    check-cast v10, Loi/a;

    .line 117
    .line 118
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 119
    .line 120
    .line 121
    const/16 v13, 0x30

    .line 122
    .line 123
    invoke-static {v9, v10, v12, v13}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    check-cast v9, Lz0/t0;

    .line 128
    .line 129
    sget-object v10, Lf/g;->a:Lz0/J;

    .line 130
    .line 131
    invoke-virtual {v12, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    instance-of v13, v10, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 136
    .line 137
    const/4 v14, 0x0

    .line 138
    if-eqz v13, :cond_7

    .line 139
    .line 140
    check-cast v10, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_7
    move-object v10, v14

    .line 144
    :goto_5
    const v13, -0x1da39caa

    .line 145
    .line 146
    .line 147
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    if-nez v13, :cond_8

    .line 159
    .line 160
    if-ne v15, v11, :cond_9

    .line 161
    .line 162
    :cond_8
    new-instance v15, LQ9/b;

    .line 163
    .line 164
    invoke-direct {v15, v10}, LQ9/b;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v12, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_9
    check-cast v15, LQ9/b;

    .line 171
    .line 172
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 173
    .line 174
    .line 175
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    const v13, -0x1da39191

    .line 178
    .line 179
    .line 180
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 181
    .line 182
    .line 183
    and-int/lit16 v13, v0, 0x380

    .line 184
    .line 185
    if-ne v13, v6, :cond_a

    .line 186
    .line 187
    const/16 v16, 0x1

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_a
    move/from16 v16, v5

    .line 191
    .line 192
    :goto_6
    invoke-virtual {v12, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v17

    .line 196
    or-int v16, v16, v17

    .line 197
    .line 198
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    if-nez v16, :cond_b

    .line 203
    .line 204
    if-ne v2, v11, :cond_c

    .line 205
    .line 206
    :cond_b
    new-instance v2, LQ9/j;

    .line 207
    .line 208
    invoke-direct {v2, v3, v15, v14}, LQ9/j;-><init>(ZLQ9/b;Lkotlin/coroutines/Continuation;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_c
    check-cast v2, Loi/p;

    .line 215
    .line 216
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 217
    .line 218
    .line 219
    invoke-static {v10, v2, v12}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 220
    .line 221
    .line 222
    const v2, -0x1da379a5

    .line 223
    .line 224
    .line 225
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 226
    .line 227
    .line 228
    if-ne v13, v6, :cond_d

    .line 229
    .line 230
    const/4 v2, 0x1

    .line 231
    goto :goto_7

    .line 232
    :cond_d
    move v2, v5

    .line 233
    :goto_7
    invoke-virtual {v12, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    or-int/2addr v2, v10

    .line 238
    and-int/lit16 v10, v0, 0x1c00

    .line 239
    .line 240
    if-ne v10, v7, :cond_e

    .line 241
    .line 242
    const/4 v7, 0x1

    .line 243
    goto :goto_8

    .line 244
    :cond_e
    move v7, v5

    .line 245
    :goto_8
    or-int/2addr v2, v7

    .line 246
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    if-nez v2, :cond_f

    .line 251
    .line 252
    if-ne v7, v11, :cond_10

    .line 253
    .line 254
    :cond_f
    new-instance v7, LQ9/e;

    .line 255
    .line 256
    invoke-direct {v7, v3, v15, v4}, LQ9/e;-><init>(ZLQ9/b;Loi/a;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_10
    check-cast v7, Loi/a;

    .line 263
    .line 264
    const v2, -0x1da34451

    .line 265
    .line 266
    .line 267
    invoke-static {v2, v12, v5}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    if-ne v2, v11, :cond_11

    .line 272
    .line 273
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_11
    check-cast v2, Ljava/lang/Boolean;

    .line 293
    .line 294
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 299
    .line 300
    .line 301
    const v10, -0x1da33b21

    .line 302
    .line 303
    .line 304
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v10

    .line 311
    if-ne v10, v11, :cond_12

    .line 312
    .line 313
    sget-object v10, LQb/a;->a:LQb/a;

    .line 314
    .line 315
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    invoke-static {}, LQb/a;->j()Z

    .line 319
    .line 320
    .line 321
    move-result v10

    .line 322
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    invoke-virtual {v12, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    :cond_12
    check-cast v10, Ljava/lang/Boolean;

    .line 330
    .line 331
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 332
    .line 333
    .line 334
    move-result v10

    .line 335
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    if-eqz v10, :cond_13

    .line 339
    .line 340
    const v2, 0x7f140825

    .line 341
    .line 342
    .line 343
    goto :goto_9

    .line 344
    :cond_13
    if-eqz v2, :cond_14

    .line 345
    .line 346
    const v2, 0x7f140824

    .line 347
    .line 348
    .line 349
    goto :goto_9

    .line 350
    :cond_14
    const v2, 0x7f140586

    .line 351
    .line 352
    .line 353
    :goto_9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    const v10, -0x1da2ff28

    .line 358
    .line 359
    .line 360
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 361
    .line 362
    .line 363
    if-eqz v1, :cond_1c

    .line 364
    .line 365
    const v10, 0x23fe567b

    .line 366
    .line 367
    .line 368
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 369
    .line 370
    .line 371
    sget-object v10, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 372
    .line 373
    invoke-virtual {v12, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    check-cast v10, Landroid/content/res/Resources;

    .line 378
    .line 379
    const v14, -0x7d8de8c9

    .line 380
    .line 381
    .line 382
    invoke-virtual {v12, v14}, Lz0/q;->P(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v14

    .line 389
    const v6, 0x7f03003b

    .line 390
    .line 391
    .line 392
    invoke-virtual {v12, v6}, Lz0/q;->e(I)Z

    .line 393
    .line 394
    .line 395
    move-result v18

    .line 396
    or-int v14, v14, v18

    .line 397
    .line 398
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    if-nez v14, :cond_16

    .line 403
    .line 404
    if-ne v5, v11, :cond_15

    .line 405
    .line 406
    goto :goto_a

    .line 407
    :cond_15
    move/from16 v19, v0

    .line 408
    .line 409
    move-object/from16 v20, v2

    .line 410
    .line 411
    goto/16 :goto_f

    .line 412
    .line 413
    :cond_16
    :goto_a
    invoke-virtual {v10, v6}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    const-string v6, "obtainTypedArray(...)"

    .line 418
    .line 419
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->length()I

    .line 423
    .line 424
    .line 425
    move-result v14

    .line 426
    move/from16 v19, v0

    .line 427
    .line 428
    const/4 v0, 0x0

    .line 429
    invoke-static {v0, v14}, Lui/j;->n(II)Lui/f;

    .line 430
    .line 431
    .line 432
    move-result-object v14

    .line 433
    new-instance v0, Ljava/util/ArrayList;

    .line 434
    .line 435
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v14}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 439
    .line 440
    .line 441
    move-result-object v14

    .line 442
    :goto_b
    move-object v1, v14

    .line 443
    check-cast v1, Lui/e;

    .line 444
    .line 445
    iget-boolean v1, v1, Lui/e;->c:Z

    .line 446
    .line 447
    if-eqz v1, :cond_1b

    .line 448
    .line 449
    move-object v1, v14

    .line 450
    check-cast v1, Lbi/D;

    .line 451
    .line 452
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    move-object/from16 v20, v2

    .line 457
    .line 458
    const/4 v2, 0x0

    .line 459
    invoke-virtual {v5, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    if-nez v1, :cond_17

    .line 464
    .line 465
    move-object/from16 v21, v5

    .line 466
    .line 467
    move-object/from16 v17, v6

    .line 468
    .line 469
    const/4 v2, 0x0

    .line 470
    const/4 v5, 0x2

    .line 471
    goto :goto_e

    .line 472
    :cond_17
    invoke-virtual {v10, v1}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v1, v2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 480
    .line 481
    .line 482
    move-result v4

    .line 483
    move-object/from16 v21, v5

    .line 484
    .line 485
    move-object/from16 v17, v6

    .line 486
    .line 487
    const/4 v5, 0x1

    .line 488
    invoke-virtual {v1, v5, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    const/4 v5, 0x2

    .line 493
    invoke-virtual {v1, v5, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 494
    .line 495
    .line 496
    move-result v8

    .line 497
    if-eqz v4, :cond_19

    .line 498
    .line 499
    if-eqz v6, :cond_19

    .line 500
    .line 501
    if-nez v8, :cond_18

    .line 502
    .line 503
    goto :goto_c

    .line 504
    :cond_18
    new-instance v2, LQ9/n;

    .line 505
    .line 506
    invoke-direct {v2, v4, v6, v8}, LQ9/n;-><init>(III)V

    .line 507
    .line 508
    .line 509
    goto :goto_d

    .line 510
    :cond_19
    :goto_c
    const/4 v2, 0x0

    .line 511
    :goto_d
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 512
    .line 513
    .line 514
    :goto_e
    if-eqz v2, :cond_1a

    .line 515
    .line 516
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    :cond_1a
    move/from16 v8, p1

    .line 520
    .line 521
    move-object/from16 v4, p3

    .line 522
    .line 523
    move-object/from16 v6, v17

    .line 524
    .line 525
    move-object/from16 v2, v20

    .line 526
    .line 527
    move-object/from16 v5, v21

    .line 528
    .line 529
    goto :goto_b

    .line 530
    :cond_1b
    move-object/from16 v20, v2

    .line 531
    .line 532
    move-object/from16 v21, v5

    .line 533
    .line 534
    invoke-virtual/range {v21 .. v21}, Landroid/content/res/TypedArray;->recycle()V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v12, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    move-object v5, v0

    .line 541
    :goto_f
    check-cast v5, Ljava/util/List;

    .line 542
    .line 543
    const/4 v0, 0x0

    .line 544
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 548
    .line 549
    .line 550
    :goto_10
    move-object v6, v5

    .line 551
    goto :goto_11

    .line 552
    :cond_1c
    move/from16 v19, v0

    .line 553
    .line 554
    move-object/from16 v20, v2

    .line 555
    .line 556
    move v0, v5

    .line 557
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 558
    .line 559
    goto :goto_10

    .line 560
    :goto_11
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 561
    .line 562
    .line 563
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    check-cast v0, Ljava/lang/Boolean;

    .line 568
    .line 569
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 570
    .line 571
    .line 572
    move-result v0

    .line 573
    const v1, -0x1da2e648

    .line 574
    .line 575
    .line 576
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 577
    .line 578
    .line 579
    const/16 v1, 0x100

    .line 580
    .line 581
    if-ne v13, v1, :cond_1d

    .line 582
    .line 583
    const/4 v2, 0x1

    .line 584
    goto :goto_12

    .line 585
    :cond_1d
    const/4 v2, 0x0

    .line 586
    :goto_12
    invoke-virtual {v12, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    or-int/2addr v1, v2

    .line 591
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    move-result v2

    .line 595
    or-int/2addr v1, v2

    .line 596
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    if-nez v1, :cond_1e

    .line 601
    .line 602
    if-ne v2, v11, :cond_1f

    .line 603
    .line 604
    :cond_1e
    new-instance v2, LO9/j;

    .line 605
    .line 606
    invoke-direct {v2, v3, v15, v9}, LO9/j;-><init>(ZLQ9/b;Lz0/t0;)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 610
    .line 611
    .line 612
    :cond_1f
    check-cast v2, Loi/a;

    .line 613
    .line 614
    const/4 v1, 0x0

    .line 615
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 616
    .line 617
    .line 618
    const v1, -0x1da2a879

    .line 619
    .line 620
    .line 621
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v1

    .line 628
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v4

    .line 632
    if-nez v1, :cond_20

    .line 633
    .line 634
    if-ne v4, v11, :cond_21

    .line 635
    .line 636
    :cond_20
    new-instance v4, LCk/h0;

    .line 637
    .line 638
    const/4 v1, 0x1

    .line 639
    invoke-direct {v4, v9, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    :cond_21
    move-object v10, v4

    .line 646
    check-cast v10, Loi/a;

    .line 647
    .line 648
    const/4 v1, 0x0

    .line 649
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 650
    .line 651
    .line 652
    const v1, -0x1da297ba

    .line 653
    .line 654
    .line 655
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v12, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 659
    .line 660
    .line 661
    move-result v1

    .line 662
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v4

    .line 666
    if-nez v1, :cond_22

    .line 667
    .line 668
    if-ne v4, v11, :cond_23

    .line 669
    .line 670
    :cond_22
    new-instance v4, LQ9/f;

    .line 671
    .line 672
    const/4 v1, 0x0

    .line 673
    invoke-direct {v4, v7, v1}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 674
    .line 675
    .line 676
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    :cond_23
    move-object v11, v4

    .line 680
    check-cast v11, Loi/a;

    .line 681
    .line 682
    const/4 v1, 0x0

    .line 683
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 684
    .line 685
    .line 686
    shl-int/lit8 v1, v19, 0x6

    .line 687
    .line 688
    and-int/lit16 v13, v1, 0x1c00

    .line 689
    .line 690
    move/from16 v8, p1

    .line 691
    .line 692
    move v7, v0

    .line 693
    move-object v9, v2

    .line 694
    move-object/from16 v5, v20

    .line 695
    .line 696
    invoke-static/range {v5 .. v13}, LQ9/m;->c(Ljava/lang/Integer;Ljava/util/List;ZZLoi/a;Loi/a;Loi/a;Lz0/n;I)V

    .line 697
    .line 698
    .line 699
    :goto_13
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 700
    .line 701
    .line 702
    move-result-object v6

    .line 703
    if-eqz v6, :cond_24

    .line 704
    .line 705
    new-instance v0, LQ9/g;

    .line 706
    .line 707
    move/from16 v1, p0

    .line 708
    .line 709
    move/from16 v2, p1

    .line 710
    .line 711
    move-object/from16 v4, p3

    .line 712
    .line 713
    move/from16 v5, p5

    .line 714
    .line 715
    invoke-direct/range {v0 .. v5}, LQ9/g;-><init>(ZZZLoi/a;I)V

    .line 716
    .line 717
    .line 718
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 719
    .line 720
    :cond_24
    return-void
.end method

.method public static final c(Ljava/lang/Integer;Ljava/util/List;ZZLoi/a;Loi/a;Loi/a;Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move/from16 v8, p8

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    const v3, -0x32ad4ff0

    .line 11
    .line 12
    .line 13
    move-object/from16 v5, p7

    .line 14
    .line 15
    invoke-interface {v5, v3}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v12

    .line 19
    and-int/lit8 v3, v8, 0x6

    .line 20
    .line 21
    const/4 v5, 0x2

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v3, v5

    .line 33
    :goto_0
    or-int/2addr v3, v8

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v3, v8

    .line 36
    :goto_1
    and-int/lit8 v6, v8, 0x30

    .line 37
    .line 38
    if-nez v6, :cond_3

    .line 39
    .line 40
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    const/16 v6, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v6, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v3, v6

    .line 52
    :cond_3
    and-int/lit16 v6, v8, 0x180

    .line 53
    .line 54
    if-nez v6, :cond_5

    .line 55
    .line 56
    move/from16 v6, p2

    .line 57
    .line 58
    invoke-virtual {v12, v6}, Lz0/q;->c(Z)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_4

    .line 63
    .line 64
    const/16 v7, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v7, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v3, v7

    .line 70
    goto :goto_4

    .line 71
    :cond_5
    move/from16 v6, p2

    .line 72
    .line 73
    :goto_4
    and-int/lit16 v7, v8, 0xc00

    .line 74
    .line 75
    if-nez v7, :cond_7

    .line 76
    .line 77
    invoke-virtual {v12, v4}, Lz0/q;->c(Z)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_6

    .line 82
    .line 83
    const/16 v7, 0x800

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_6
    const/16 v7, 0x400

    .line 87
    .line 88
    :goto_5
    or-int/2addr v3, v7

    .line 89
    :cond_7
    and-int/lit16 v7, v8, 0x6000

    .line 90
    .line 91
    if-nez v7, :cond_9

    .line 92
    .line 93
    move-object/from16 v7, p4

    .line 94
    .line 95
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_8

    .line 100
    .line 101
    const/16 v9, 0x4000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_8
    const/16 v9, 0x2000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v3, v9

    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move-object/from16 v7, p4

    .line 109
    .line 110
    :goto_7
    const/high16 v9, 0x30000

    .line 111
    .line 112
    and-int/2addr v9, v8

    .line 113
    move-object/from16 v15, p5

    .line 114
    .line 115
    if-nez v9, :cond_b

    .line 116
    .line 117
    invoke-virtual {v12, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    if-eqz v9, :cond_a

    .line 122
    .line 123
    const/high16 v9, 0x20000

    .line 124
    .line 125
    goto :goto_8

    .line 126
    :cond_a
    const/high16 v9, 0x10000

    .line 127
    .line 128
    :goto_8
    or-int/2addr v3, v9

    .line 129
    :cond_b
    const/high16 v9, 0x180000

    .line 130
    .line 131
    and-int/2addr v9, v8

    .line 132
    if-nez v9, :cond_d

    .line 133
    .line 134
    move-object/from16 v9, p6

    .line 135
    .line 136
    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v10

    .line 140
    if-eqz v10, :cond_c

    .line 141
    .line 142
    const/high16 v10, 0x100000

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_c
    const/high16 v10, 0x80000

    .line 146
    .line 147
    :goto_9
    or-int/2addr v3, v10

    .line 148
    goto :goto_a

    .line 149
    :cond_d
    move-object/from16 v9, p6

    .line 150
    .line 151
    :goto_a
    const v10, 0x92493

    .line 152
    .line 153
    .line 154
    and-int/2addr v10, v3

    .line 155
    const v11, 0x92492

    .line 156
    .line 157
    .line 158
    if-ne v10, v11, :cond_f

    .line 159
    .line 160
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-nez v10, :cond_e

    .line 165
    .line 166
    goto :goto_b

    .line 167
    :cond_e
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_13

    .line 171
    .line 172
    :cond_f
    :goto_b
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 173
    .line 174
    sget-object v11, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 175
    .line 176
    const v11, -0x430a1d3b

    .line 177
    .line 178
    .line 179
    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 180
    .line 181
    .line 182
    invoke-static {v12}, LRb/I;->a(Lz0/n;)Z

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    const/high16 v13, 0x3f800000    # 1.0f

    .line 187
    .line 188
    const/4 v14, 0x0

    .line 189
    if-nez v11, :cond_10

    .line 190
    .line 191
    invoke-static {v10, v13}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    goto :goto_c

    .line 199
    :cond_10
    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 200
    .line 201
    invoke-virtual {v12, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    check-cast v11, Landroid/content/res/Resources;

    .line 206
    .line 207
    invoke-virtual {v11}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 208
    .line 209
    .line 210
    move-result-object v11

    .line 211
    iget v11, v11, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 212
    .line 213
    int-to-float v11, v11

    .line 214
    sget-object v13, LRb/n;->c:Lz0/E1;

    .line 215
    .line 216
    invoke-virtual {v12, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v16

    .line 220
    move-object/from16 v0, v16

    .line 221
    .line 222
    check-cast v0, Lbc/l;

    .line 223
    .line 224
    iget v0, v0, Lbc/l;->q:F

    .line 225
    .line 226
    invoke-virtual {v12, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    check-cast v13, Lbc/l;

    .line 231
    .line 232
    iget v13, v13, Lbc/l;->c:F

    .line 233
    .line 234
    int-to-float v5, v5

    .line 235
    mul-float/2addr v13, v5

    .line 236
    sub-float/2addr v11, v13

    .line 237
    invoke-static {v0, v11}, Ljava/lang/Math;->min(FF)F

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    invoke-static {v10, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    :goto_c
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 249
    .line 250
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v11

    .line 254
    check-cast v11, Lbc/a;

    .line 255
    .line 256
    iget-wide v14, v11, Lbc/a;->p:J

    .line 257
    .line 258
    const v11, 0x57233a2f

    .line 259
    .line 260
    .line 261
    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 262
    .line 263
    .line 264
    invoke-static {v12}, LRb/I;->a(Lz0/n;)Z

    .line 265
    .line 266
    .line 267
    move-result v11

    .line 268
    if-eqz v11, :cond_11

    .line 269
    .line 270
    sget-object v11, LRb/n;->f:Lz0/E1;

    .line 271
    .line 272
    invoke-virtual {v12, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    check-cast v11, Lbc/f;

    .line 277
    .line 278
    iget-object v11, v11, Lbc/f;->a:La0/g;

    .line 279
    .line 280
    :goto_d
    const/4 v13, 0x0

    .line 281
    goto :goto_e

    .line 282
    :cond_11
    sget-object v11, LV0/a0;->a:LV0/a0$a;

    .line 283
    .line 284
    goto :goto_d

    .line 285
    :goto_e
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 286
    .line 287
    .line 288
    invoke-static {v5, v14, v15, v11}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v18

    .line 292
    sget-object v5, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 293
    .line 294
    invoke-static {v12}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    iget-object v5, v5, LS/w1;->l:LS/k1;

    .line 299
    .line 300
    invoke-static {v5, v12}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    invoke-virtual {v5}, LS/m0;->a()F

    .line 305
    .line 306
    .line 307
    move-result v22

    .line 308
    const/16 v20, 0x0

    .line 309
    .line 310
    const/16 v21, 0x0

    .line 311
    .line 312
    const/16 v19, 0x0

    .line 313
    .line 314
    const/16 v23, 0x7

    .line 315
    .line 316
    invoke-static/range {v18 .. v23}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    sget-object v11, LS/e;->c:LS/e$l;

    .line 321
    .line 322
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 323
    .line 324
    const/4 v13, 0x0

    .line 325
    invoke-static {v11, v14, v12, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 326
    .line 327
    .line 328
    move-result-object v11

    .line 329
    iget-wide v14, v12, Lz0/q;->T:J

    .line 330
    .line 331
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 332
    .line 333
    .line 334
    move-result v14

    .line 335
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 336
    .line 337
    .line 338
    move-result-object v15

    .line 339
    invoke-static {v5, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 344
    .line 345
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 349
    .line 350
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 351
    .line 352
    .line 353
    iget-boolean v4, v12, Lz0/q;->S:Z

    .line 354
    .line 355
    if-eqz v4, :cond_12

    .line 356
    .line 357
    invoke-virtual {v12, v13}, Lz0/q;->H(Loi/a;)V

    .line 358
    .line 359
    .line 360
    goto :goto_f

    .line 361
    :cond_12
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 362
    .line 363
    .line 364
    :goto_f
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 365
    .line 366
    invoke-static {v11, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 367
    .line 368
    .line 369
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 370
    .line 371
    invoke-static {v15, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 379
    .line 380
    invoke-static {v12, v4, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 381
    .line 382
    .line 383
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 384
    .line 385
    invoke-static {v12, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 386
    .line 387
    .line 388
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 389
    .line 390
    invoke-static {v5, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 391
    .line 392
    .line 393
    sget-object v4, LSb/v;->a:LSb/v;

    .line 394
    .line 395
    const/16 v5, 0x36

    .line 396
    .line 397
    invoke-virtual {v4, v12, v5}, LSb/v;->b(Lz0/n;I)V

    .line 398
    .line 399
    .line 400
    const v4, 0x2458925

    .line 401
    .line 402
    .line 403
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 404
    .line 405
    .line 406
    move-object v4, v2

    .line 407
    check-cast v4, Ljava/util/Collection;

    .line 408
    .line 409
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 410
    .line 411
    .line 412
    move-result v4

    .line 413
    if-nez v4, :cond_13

    .line 414
    .line 415
    const v4, 0x7f140bef

    .line 416
    .line 417
    .line 418
    const/4 v5, 0x5

    .line 419
    const/4 v11, 0x6

    .line 420
    invoke-static {v4, v5, v12, v11}, LQ9/m;->a(IILz0/n;I)V

    .line 421
    .line 422
    .line 423
    :cond_13
    const/4 v13, 0x0

    .line 424
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 425
    .line 426
    .line 427
    const/high16 v4, 0x3f800000    # 1.0f

    .line 428
    .line 429
    float-to-double v14, v4

    .line 430
    const-wide/16 v16, 0x0

    .line 431
    .line 432
    cmpl-double v5, v14, v16

    .line 433
    .line 434
    if-lez v5, :cond_14

    .line 435
    .line 436
    goto :goto_10

    .line 437
    :cond_14
    const-string v5, "invalid weight; must be greater than zero"

    .line 438
    .line 439
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    :goto_10
    new-instance v9, LS/x0;

    .line 443
    .line 444
    const/4 v5, 0x1

    .line 445
    invoke-direct {v9, v4, v5}, LS/x0;-><init>(FZ)V

    .line 446
    .line 447
    .line 448
    new-instance v11, LQ9/l;

    .line 449
    .line 450
    invoke-direct {v11, v2, v1}, LQ9/l;-><init>(Ljava/util/List;Ljava/lang/Integer;)V

    .line 451
    .line 452
    .line 453
    const v14, 0x41816bdc

    .line 454
    .line 455
    .line 456
    invoke-static {v14, v5, v11, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 457
    .line 458
    .line 459
    move-result-object v11

    .line 460
    const/4 v14, 0x6

    .line 461
    move-object/from16 v16, v10

    .line 462
    .line 463
    const/4 v10, 0x0

    .line 464
    move v15, v13

    .line 465
    const/16 v13, 0xc00

    .line 466
    .line 467
    invoke-static/range {v9 .. v14}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 468
    .line 469
    .line 470
    const v9, 0x24827b4

    .line 471
    .line 472
    .line 473
    invoke-virtual {v12, v9}, Lz0/q;->P(I)V

    .line 474
    .line 475
    .line 476
    if-eqz p3, :cond_15

    .line 477
    .line 478
    sget v18, LQ9/c;->e:F

    .line 479
    .line 480
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 481
    .line 482
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v10

    .line 486
    check-cast v10, Lbc/l;

    .line 487
    .line 488
    iget v10, v10, Lbc/l;->b:F

    .line 489
    .line 490
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v9

    .line 494
    check-cast v9, Lbc/l;

    .line 495
    .line 496
    iget v9, v9, Lbc/l;->b:F

    .line 497
    .line 498
    const/16 v21, 0x8

    .line 499
    .line 500
    const/16 v20, 0x0

    .line 501
    .line 502
    move/from16 v19, v9

    .line 503
    .line 504
    move/from16 v17, v10

    .line 505
    .line 506
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 507
    .line 508
    .line 509
    move-result-object v9

    .line 510
    sget-object v10, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->Companion:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;

    .line 511
    .line 512
    invoke-virtual {v10}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;->getMusic()Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 513
    .line 514
    .line 515
    move-result-object v10

    .line 516
    and-int/lit16 v11, v3, 0x380

    .line 517
    .line 518
    shr-int/lit8 v13, v3, 0x3

    .line 519
    .line 520
    and-int/lit16 v14, v13, 0x1c00

    .line 521
    .line 522
    or-int/2addr v11, v14

    .line 523
    const v14, 0xe000

    .line 524
    .line 525
    .line 526
    and-int/2addr v13, v14

    .line 527
    or-int/2addr v11, v13

    .line 528
    move-object/from16 v13, v16

    .line 529
    .line 530
    const/16 v16, 0x0

    .line 531
    .line 532
    move-object v14, v12

    .line 533
    move-object v12, v7

    .line 534
    move v7, v15

    .line 535
    move v15, v11

    .line 536
    move v11, v6

    .line 537
    move-object v6, v13

    .line 538
    move-object/from16 v13, p5

    .line 539
    .line 540
    invoke-static/range {v9 .. v16}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 541
    .line 542
    .line 543
    move-object v12, v14

    .line 544
    goto :goto_11

    .line 545
    :cond_15
    move v7, v15

    .line 546
    move-object/from16 v6, v16

    .line 547
    .line 548
    :goto_11
    invoke-virtual {v12, v7}, Lz0/q;->Y(Z)V

    .line 549
    .line 550
    .line 551
    invoke-static {v6, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 552
    .line 553
    .line 554
    move-result-object v4

    .line 555
    sget v6, LQ9/c;->f:F

    .line 556
    .line 557
    invoke-static {v12}, LRb/I;->a(Lz0/n;)Z

    .line 558
    .line 559
    .line 560
    move-result v7

    .line 561
    if-eqz v7, :cond_16

    .line 562
    .line 563
    sget v7, LQ9/c;->i:F

    .line 564
    .line 565
    goto :goto_12

    .line 566
    :cond_16
    sget v7, LQ9/c;->g:F

    .line 567
    .line 568
    :goto_12
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 569
    .line 570
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v10

    .line 574
    check-cast v10, Lbc/l;

    .line 575
    .line 576
    iget v10, v10, Lbc/l;->b:F

    .line 577
    .line 578
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v9

    .line 582
    check-cast v9, Lbc/l;

    .line 583
    .line 584
    iget v9, v9, Lbc/l;->b:F

    .line 585
    .line 586
    invoke-static {v4, v10, v6, v9, v7}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 587
    .line 588
    .line 589
    move-result-object v11

    .line 590
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v4

    .line 594
    check-cast v4, Lbc/a;

    .line 595
    .line 596
    iget-wide v13, v4, Lbc/a;->l:J

    .line 597
    .line 598
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    check-cast v0, Lbc/a;

    .line 603
    .line 604
    iget-wide v6, v0, Lbc/a;->J:J

    .line 605
    .line 606
    const v0, 0x3f4ccccd    # 0.8f

    .line 607
    .line 608
    .line 609
    invoke-static {v6, v7, v0}, LV0/y;->b(JF)J

    .line 610
    .line 611
    .line 612
    move-result-wide v15

    .line 613
    const v0, 0x7f140399

    .line 614
    .line 615
    .line 616
    invoke-static {v12, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v9

    .line 620
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 621
    .line 622
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    check-cast v0, Lbc/g;

    .line 627
    .line 628
    iget-object v0, v0, Lbc/g;->o:Lg8/a;

    .line 629
    .line 630
    shr-int/lit8 v3, v3, 0xf

    .line 631
    .line 632
    and-int/lit8 v20, v3, 0x70

    .line 633
    .line 634
    move-object/from16 v19, v12

    .line 635
    .line 636
    const/4 v12, 0x0

    .line 637
    const/16 v18, 0x0

    .line 638
    .line 639
    const/16 v21, 0x88

    .line 640
    .line 641
    move-object/from16 v10, p6

    .line 642
    .line 643
    move-object/from16 v17, v0

    .line 644
    .line 645
    invoke-static/range {v9 .. v21}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 646
    .line 647
    .line 648
    move-object/from16 v12, v19

    .line 649
    .line 650
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 651
    .line 652
    .line 653
    :goto_13
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 654
    .line 655
    .line 656
    move-result-object v9

    .line 657
    if-eqz v9, :cond_17

    .line 658
    .line 659
    new-instance v0, LQ9/h;

    .line 660
    .line 661
    move/from16 v3, p2

    .line 662
    .line 663
    move/from16 v4, p3

    .line 664
    .line 665
    move-object/from16 v5, p4

    .line 666
    .line 667
    move-object/from16 v6, p5

    .line 668
    .line 669
    move-object/from16 v7, p6

    .line 670
    .line 671
    invoke-direct/range {v0 .. v8}, LQ9/h;-><init>(Ljava/lang/Integer;Ljava/util/List;ZZLoi/a;Loi/a;Loi/a;I)V

    .line 672
    .line 673
    .line 674
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 675
    .line 676
    :cond_17
    return-void
.end method
