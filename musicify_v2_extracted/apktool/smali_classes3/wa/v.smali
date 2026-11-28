.class public final Lwa/v;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V
    .locals 27

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    const v3, 0x7459b6bf

    .line 7
    .line 8
    .line 9
    move-object/from16 v4, p3

    .line 10
    .line 11
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    or-int/lit8 v4, v0, 0x6

    .line 16
    .line 17
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    const/16 v5, 0x20

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v5, 0x10

    .line 27
    .line 28
    :goto_0
    or-int/2addr v4, v5

    .line 29
    and-int/lit8 v4, v4, 0x13

    .line 30
    .line 31
    const/16 v5, 0x12

    .line 32
    .line 33
    if-ne v4, v5, :cond_2

    .line 34
    .line 35
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 43
    .line 44
    .line 45
    move-object/from16 v2, p1

    .line 46
    .line 47
    move-object/from16 v22, v3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    :goto_1
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 51
    .line 52
    sget v6, Lwa/w;->c:F

    .line 53
    .line 54
    const/16 v10, 0x8

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    move v7, v6

    .line 58
    move v8, v6

    .line 59
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    move-object/from16 v26, v5

    .line 64
    .line 65
    sget v5, Lz1/c;->e:I

    .line 66
    .line 67
    invoke-static {v1, v3}, Lcom/apple/android/music/replayinapp/q;->c(Ljava/lang/String;Lz0/n;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const/4 v6, 0x0

    .line 72
    invoke-static {v5, v6, v2}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 77
    .line 78
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lbc/g;

    .line 83
    .line 84
    iget-object v5, v5, Lbc/g;->i:Lg8/a;

    .line 85
    .line 86
    invoke-virtual {v5, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 87
    .line 88
    .line 89
    move-result-object v21

    .line 90
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 91
    .line 92
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lbc/a;

    .line 97
    .line 98
    iget-wide v5, v5, Lbc/a;->z:J

    .line 99
    .line 100
    const v7, 0x3f333333    # 0.7f

    .line 101
    .line 102
    .line 103
    invoke-static {v5, v6, v7}, LV0/y;->b(JF)J

    .line 104
    .line 105
    .line 106
    move-result-wide v6

    .line 107
    const/16 v20, 0x0

    .line 108
    .line 109
    const/16 v23, 0x0

    .line 110
    .line 111
    const-wide/16 v8, 0x0

    .line 112
    .line 113
    const-wide/16 v10, 0x0

    .line 114
    .line 115
    const/4 v12, 0x0

    .line 116
    const-wide/16 v13, 0x0

    .line 117
    .line 118
    const/4 v15, 0x0

    .line 119
    const/16 v16, 0x0

    .line 120
    .line 121
    const/16 v17, 0x0

    .line 122
    .line 123
    const/16 v18, 0x0

    .line 124
    .line 125
    const/16 v19, 0x0

    .line 126
    .line 127
    const/16 v24, 0x0

    .line 128
    .line 129
    const v25, 0x3fff8

    .line 130
    .line 131
    .line 132
    move-object/from16 v22, v3

    .line 133
    .line 134
    move-object v5, v4

    .line 135
    move-object v4, v2

    .line 136
    invoke-static/range {v4 .. v25}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 137
    .line 138
    .line 139
    move-object/from16 v2, v26

    .line 140
    .line 141
    :goto_2
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    if-eqz v3, :cond_3

    .line 146
    .line 147
    new-instance v4, LSb/a2;

    .line 148
    .line 149
    const/4 v5, 0x4

    .line 150
    invoke-direct {v4, v0, v5, v2, v1}, LSb/a2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 154
    .line 155
    :cond_3
    return-void
.end method

.method public static final b(LO0/i;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lcom/apple/android/music/mediaapi/models/MusicSummaries;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    const v0, 0x13c51902

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v8

    .line 14
    move-object/from16 v1, p0

    .line 15
    .line 16
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v4, 0x2

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v4

    .line 26
    :goto_0
    or-int v0, p4, v0

    .line 27
    .line 28
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    const/16 v5, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v5, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v5

    .line 40
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const/16 v6, 0x100

    .line 45
    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    move v5, v6

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v5

    .line 53
    and-int/lit16 v5, v0, 0x93

    .line 54
    .line 55
    const/16 v7, 0x92

    .line 56
    .line 57
    if-ne v5, v7, :cond_4

    .line 58
    .line 59
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_10

    .line 70
    .line 71
    :cond_4
    :goto_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const/4 v7, 0x0

    .line 76
    if-eqz v5, :cond_5

    .line 77
    .line 78
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    move-object/from16 v20, v5

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    move-object/from16 v20, v7

    .line 86
    .line 87
    :goto_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 92
    .line 93
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    const/4 v15, 0x0

    .line 102
    if-eqz v5, :cond_8

    .line 103
    .line 104
    const v5, -0x5ce783e1

    .line 105
    .line 106
    .line 107
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    if-eqz v5, :cond_6

    .line 115
    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayCount()Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    goto :goto_5

    .line 121
    :cond_6
    move-object v5, v7

    .line 122
    :goto_5
    if-nez v5, :cond_7

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_7
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    const v9, 0x7f12001f

    .line 138
    .line 139
    .line 140
    invoke-static {v9, v5, v7, v8}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    :goto_6
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 145
    .line 146
    .line 147
    :goto_7
    move-object/from16 v21, v7

    .line 148
    .line 149
    goto :goto_a

    .line 150
    :cond_8
    const v5, -0x5ce4d08e

    .line 151
    .line 152
    .line 153
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    if-eqz v5, :cond_9

    .line 161
    .line 162
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    goto :goto_8

    .line 167
    :cond_9
    move-object v5, v7

    .line 168
    :goto_8
    if-nez v5, :cond_a

    .line 169
    .line 170
    goto :goto_9

    .line 171
    :cond_a
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    const v9, 0x7f120013

    .line 184
    .line 185
    .line 186
    invoke-static {v9, v5, v7, v8}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    :goto_9
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 191
    .line 192
    .line 193
    goto :goto_7

    .line 194
    :goto_a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v22

    .line 202
    sget v11, Lwa/w;->d:F

    .line 203
    .line 204
    const/4 v12, 0x0

    .line 205
    const/4 v13, 0x0

    .line 206
    const/4 v10, 0x0

    .line 207
    const/16 v14, 0xd

    .line 208
    .line 209
    move-object v9, v1

    .line 210
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v23

    .line 214
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    const/4 v5, 0x1

    .line 223
    if-eqz v1, :cond_b

    .line 224
    .line 225
    move/from16 v24, v5

    .line 226
    .line 227
    goto :goto_b

    .line 228
    :cond_b
    move/from16 v24, v15

    .line 229
    .line 230
    :goto_b
    const v1, 0x1e09597d

    .line 231
    .line 232
    .line 233
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 234
    .line 235
    .line 236
    and-int/lit16 v0, v0, 0x380

    .line 237
    .line 238
    if-ne v0, v6, :cond_c

    .line 239
    .line 240
    move v0, v5

    .line 241
    goto :goto_c

    .line 242
    :cond_c
    move v0, v15

    .line 243
    :goto_c
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    or-int/2addr v0, v1

    .line 248
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    if-nez v0, :cond_d

    .line 253
    .line 254
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 255
    .line 256
    if-ne v1, v0, :cond_e

    .line 257
    .line 258
    :cond_d
    new-instance v1, LBa/u;

    .line 259
    .line 260
    const/4 v0, 0x4

    .line 261
    invoke-direct {v1, v3, v0, v2}, LBa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_e
    move-object/from16 v27, v1

    .line 268
    .line 269
    check-cast v27, Loi/a;

    .line 270
    .line 271
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 272
    .line 273
    .line 274
    const/16 v25, 0x0

    .line 275
    .line 276
    const/16 v26, 0x0

    .line 277
    .line 278
    const/16 v28, 0xe

    .line 279
    .line 280
    invoke-static/range {v23 .. v28}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 285
    .line 286
    sget-object v6, LS/e;->a:LS/e$k;

    .line 287
    .line 288
    const/16 v7, 0x30

    .line 289
    .line 290
    invoke-static {v6, v1, v8, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    iget-wide v6, v8, Lz0/q;->T:J

    .line 295
    .line 296
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 309
    .line 310
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 314
    .line 315
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 316
    .line 317
    .line 318
    iget-boolean v10, v8, Lz0/q;->S:Z

    .line 319
    .line 320
    if-eqz v10, :cond_f

    .line 321
    .line 322
    invoke-virtual {v8, v9}, Lz0/q;->H(Loi/a;)V

    .line 323
    .line 324
    .line 325
    goto :goto_d

    .line 326
    :cond_f
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 327
    .line 328
    .line 329
    :goto_d
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 330
    .line 331
    invoke-static {v1, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 332
    .line 333
    .line 334
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 335
    .line 336
    invoke-static {v7, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 337
    .line 338
    .line 339
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 344
    .line 345
    invoke-static {v8, v1, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 346
    .line 347
    .line 348
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 349
    .line 350
    invoke-static {v8, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 351
    .line 352
    .line 353
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 354
    .line 355
    invoke-static {v0, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    const v0, -0x93c2996

    .line 359
    .line 360
    .line 361
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 373
    .line 374
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_10

    .line 383
    .line 384
    sget-object v0, La0/h;->a:La0/g;

    .line 385
    .line 386
    goto :goto_e

    .line 387
    :cond_10
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 388
    .line 389
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, Lbc/f;

    .line 394
    .line 395
    iget-object v0, v0, Lbc/f;->f:La0/g;

    .line 396
    .line 397
    :goto_e
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    invoke-static {v1}, LF3/m;->c(I)J

    .line 413
    .line 414
    .line 415
    move-result-wide v6

    .line 416
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 417
    .line 418
    sget v10, Lwa/w;->c:F

    .line 419
    .line 420
    const/4 v12, 0x0

    .line 421
    const/4 v13, 0x0

    .line 422
    const/4 v11, 0x0

    .line 423
    const/16 v14, 0xe

    .line 424
    .line 425
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    sget v11, Lwa/w;->e:F

    .line 430
    .line 431
    invoke-static {v1, v11}, LS/f1;->k(LO0/i;F)LO0/i;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 436
    .line 437
    .line 438
    move-result-object v11

    .line 439
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v11

    .line 443
    sget-object v12, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 444
    .line 445
    invoke-virtual {v12}, Lj7/a;->a()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v12

    .line 449
    move v13, v5

    .line 450
    move-object v5, v11

    .line 451
    new-instance v11, LV0/y;

    .line 452
    .line 453
    invoke-direct {v11, v6, v7}, LV0/y;-><init>(J)V

    .line 454
    .line 455
    .line 456
    move v6, v15

    .line 457
    const/4 v15, 0x0

    .line 458
    const v17, 0x30c06

    .line 459
    .line 460
    .line 461
    move v7, v6

    .line 462
    const/4 v6, 0x0

    .line 463
    move v14, v7

    .line 464
    const/high16 v7, 0x3f800000    # 1.0f

    .line 465
    .line 466
    move-object/from16 v16, v9

    .line 467
    .line 468
    const/4 v9, 0x0

    .line 469
    move/from16 v18, v10

    .line 470
    .line 471
    move-object v10, v12

    .line 472
    const/4 v12, 0x0

    .line 473
    move/from16 v19, v13

    .line 474
    .line 475
    const/4 v13, 0x0

    .line 476
    move/from16 v23, v14

    .line 477
    .line 478
    const/4 v14, 0x0

    .line 479
    move/from16 v24, v18

    .line 480
    .line 481
    const/16 v18, 0x0

    .line 482
    .line 483
    move/from16 v25, v19

    .line 484
    .line 485
    const/16 v19, 0xf04

    .line 486
    .line 487
    move-object v2, v8

    .line 488
    move-object v8, v0

    .line 489
    move v0, v4

    .line 490
    move-object v4, v1

    .line 491
    move-object/from16 v1, v16

    .line 492
    .line 493
    move-object/from16 v16, v2

    .line 494
    .line 495
    move/from16 v2, v24

    .line 496
    .line 497
    invoke-static/range {v4 .. v19}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 498
    .line 499
    .line 500
    move-object/from16 v8, v16

    .line 501
    .line 502
    const v4, -0x93bcb11

    .line 503
    .line 504
    .line 505
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 506
    .line 507
    .line 508
    if-eqz v20, :cond_12

    .line 509
    .line 510
    if-eqz v22, :cond_12

    .line 511
    .line 512
    if-eqz v21, :cond_12

    .line 513
    .line 514
    const/4 v4, 0x0

    .line 515
    invoke-static {v1, v2, v4, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    const/high16 v1, 0x3f800000    # 1.0f

    .line 520
    .line 521
    float-to-double v4, v1

    .line 522
    const-wide/16 v6, 0x0

    .line 523
    .line 524
    cmpl-double v2, v4, v6

    .line 525
    .line 526
    if-lez v2, :cond_11

    .line 527
    .line 528
    goto :goto_f

    .line 529
    :cond_11
    const-string v2, "invalid weight; must be greater than zero"

    .line 530
    .line 531
    invoke-static {v2}, LT/a;->a(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    :goto_f
    new-instance v2, LS/x0;

    .line 535
    .line 536
    const/4 v13, 0x1

    .line 537
    invoke-direct {v2, v1, v13}, LS/x0;-><init>(FZ)V

    .line 538
    .line 539
    .line 540
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v5

    .line 548
    const/4 v9, 0x0

    .line 549
    move-object/from16 v7, v21

    .line 550
    .line 551
    move-object/from16 v6, v22

    .line 552
    .line 553
    invoke-static/range {v4 .. v9}, Lwa/v;->e(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 554
    .line 555
    .line 556
    :cond_12
    const/4 v14, 0x0

    .line 557
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 558
    .line 559
    .line 560
    const/4 v13, 0x1

    .line 561
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 562
    .line 563
    .line 564
    :goto_10
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 565
    .line 566
    .line 567
    move-result-object v6

    .line 568
    if-eqz v6, :cond_13

    .line 569
    .line 570
    new-instance v0, LUa/V;

    .line 571
    .line 572
    const/4 v5, 0x2

    .line 573
    move-object/from16 v1, p0

    .line 574
    .line 575
    move-object/from16 v2, p1

    .line 576
    .line 577
    move/from16 v4, p4

    .line 578
    .line 579
    invoke-direct/range {v0 .. v5}, LUa/V;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 580
    .line 581
    .line 582
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 583
    .line 584
    :cond_13
    return-void
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lcom/apple/android/music/mediaapi/models/MusicSummaries;ILjava/util/List;Ljava/util/List;Loi/l;Loi/a;Lz0/n;I)V
    .locals 17

    .line 1
    const v0, 0x48106d9a

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p9

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    move-object/from16 v9, p0

    .line 11
    .line 12
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int v0, p10, v0

    .line 22
    .line 23
    move-object/from16 v8, p1

    .line 24
    .line 25
    invoke-virtual {v5, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v1, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v1

    .line 37
    move-object/from16 v10, p2

    .line 38
    .line 39
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 v1, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v1, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v1

    .line 51
    move-object/from16 v13, p3

    .line 52
    .line 53
    invoke-virtual {v5, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const/16 v1, 0x800

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v1, 0x400

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v1

    .line 65
    move/from16 v11, p4

    .line 66
    .line 67
    invoke-virtual {v5, v11}, Lz0/q;->e(I)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    const/16 v1, 0x4000

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const/16 v1, 0x2000

    .line 77
    .line 78
    :goto_4
    or-int/2addr v0, v1

    .line 79
    move-object/from16 v12, p5

    .line 80
    .line 81
    invoke-virtual {v5, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    const/high16 v1, 0x20000

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_5
    const/high16 v1, 0x10000

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v1

    .line 93
    move-object/from16 v14, p6

    .line 94
    .line 95
    invoke-virtual {v5, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    const/high16 v1, 0x100000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    const/high16 v1, 0x80000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v0, v1

    .line 107
    move-object/from16 v15, p7

    .line 108
    .line 109
    invoke-virtual {v5, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_7

    .line 114
    .line 115
    const/high16 v1, 0x800000

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    const/high16 v1, 0x400000

    .line 119
    .line 120
    :goto_7
    or-int/2addr v0, v1

    .line 121
    move-object/from16 v1, p8

    .line 122
    .line 123
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_8

    .line 128
    .line 129
    const/high16 v2, 0x4000000

    .line 130
    .line 131
    goto :goto_8

    .line 132
    :cond_8
    const/high16 v2, 0x2000000

    .line 133
    .line 134
    :goto_8
    or-int/2addr v0, v2

    .line 135
    const v2, 0x2492493

    .line 136
    .line 137
    .line 138
    and-int/2addr v0, v2

    .line 139
    const v2, 0x2492492

    .line 140
    .line 141
    .line 142
    if-ne v0, v2, :cond_a

    .line 143
    .line 144
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_9

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_a

    .line 155
    .line 156
    :cond_a
    :goto_9
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 157
    .line 158
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Lbc/l;

    .line 165
    .line 166
    iget v2, v2, Lbc/l;->k:F

    .line 167
    .line 168
    const/4 v3, 0x0

    .line 169
    invoke-static {v0, v2, v3}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const v2, 0x5a418d23

    .line 174
    .line 175
    .line 176
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 184
    .line 185
    if-ne v2, v4, :cond_b

    .line 186
    .line 187
    new-instance v2, LI/a1;

    .line 188
    .line 189
    const/16 v4, 0x8

    .line 190
    .line 191
    invoke-direct {v2, v4}, LI/a1;-><init>(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_b
    check-cast v2, Loi/l;

    .line 198
    .line 199
    invoke-virtual {v5, v3}, Lz0/q;->Y(Z)V

    .line 200
    .line 201
    .line 202
    invoke-static {v0, v3, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 207
    .line 208
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    check-cast v2, Lbc/a;

    .line 213
    .line 214
    iget-wide v2, v2, Lbc/a;->y:J

    .line 215
    .line 216
    const/16 v7, 0xe

    .line 217
    .line 218
    move-wide v1, v2

    .line 219
    const-wide/16 v3, 0x0

    .line 220
    .line 221
    const/4 v6, 0x0

    .line 222
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 227
    .line 228
    invoke-virtual {v5, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    check-cast v1, Lbc/f;

    .line 233
    .line 234
    iget-object v2, v1, Lbc/f;->i:La0/g;

    .line 235
    .line 236
    new-instance v6, Lwa/t;

    .line 237
    .line 238
    move-object v7, v14

    .line 239
    move-object v14, v8

    .line 240
    move-object v8, v12

    .line 241
    move-object v12, v7

    .line 242
    move v7, v11

    .line 243
    move-object v11, v15

    .line 244
    move-object/from16 v15, p8

    .line 245
    .line 246
    invoke-direct/range {v6 .. v15}, Lwa/t;-><init>(ILjava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Ljava/lang/String;Loi/a;)V

    .line 247
    .line 248
    .line 249
    const v1, 0x224412e8

    .line 250
    .line 251
    .line 252
    const/4 v4, 0x1

    .line 253
    invoke-static {v1, v4, v6, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    const/4 v4, 0x0

    .line 258
    move-object v7, v5

    .line 259
    const/4 v5, 0x0

    .line 260
    const/high16 v8, 0x30000

    .line 261
    .line 262
    const/16 v9, 0x18

    .line 263
    .line 264
    move-object v1, v0

    .line 265
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 266
    .line 267
    .line 268
    move-object v5, v7

    .line 269
    :goto_a
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    if-eqz v0, :cond_c

    .line 274
    .line 275
    new-instance v6, Lwa/q;

    .line 276
    .line 277
    move-object/from16 v7, p0

    .line 278
    .line 279
    move-object/from16 v8, p1

    .line 280
    .line 281
    move-object/from16 v9, p2

    .line 282
    .line 283
    move-object/from16 v10, p3

    .line 284
    .line 285
    move/from16 v11, p4

    .line 286
    .line 287
    move-object/from16 v12, p5

    .line 288
    .line 289
    move-object/from16 v13, p6

    .line 290
    .line 291
    move-object/from16 v14, p7

    .line 292
    .line 293
    move-object/from16 v15, p8

    .line 294
    .line 295
    move/from16 v16, p10

    .line 296
    .line 297
    invoke-direct/range {v6 .. v16}, Lwa/q;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lcom/apple/android/music/mediaapi/models/MusicSummaries;ILjava/util/List;Ljava/util/List;Loi/l;Loi/a;I)V

    .line 298
    .line 299
    .line 300
    iput-object v6, v0, Lz0/S0;->d:Loi/p;

    .line 301
    .line 302
    :cond_c
    return-void
.end method

.method public static final d(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move-object/from16 v10, p6

    .line 8
    .line 9
    move-object/from16 v11, p7

    .line 10
    .line 11
    const-string v0, "comparisonOrder"

    .line 12
    .line 13
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "entities"

    .line 17
    .line 18
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onEntityClicked"

    .line 22
    .line 23
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "onShareButtonClicked"

    .line 27
    .line 28
    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const v0, 0x4f5a7c40

    .line 32
    .line 33
    .line 34
    move-object/from16 v2, p8

    .line 35
    .line 36
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    const/4 v0, 0x4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v0, 0x2

    .line 49
    :goto_0
    or-int v0, p9, v0

    .line 50
    .line 51
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    const/16 v2, 0x20

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/16 v2, 0x10

    .line 61
    .line 62
    :goto_1
    or-int/2addr v0, v2

    .line 63
    invoke-virtual {v5, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    const/16 v2, 0x100

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const/16 v2, 0x80

    .line 73
    .line 74
    :goto_2
    or-int/2addr v0, v2

    .line 75
    move/from16 v13, p3

    .line 76
    .line 77
    invoke-virtual {v5, v13}, Lz0/q;->e(I)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    const/16 v2, 0x800

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    const/16 v2, 0x400

    .line 87
    .line 88
    :goto_3
    or-int/2addr v0, v2

    .line 89
    move-object/from16 v14, p4

    .line 90
    .line 91
    invoke-virtual {v5, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    const/16 v2, 0x4000

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_4
    const/16 v2, 0x2000

    .line 101
    .line 102
    :goto_4
    or-int/2addr v0, v2

    .line 103
    move-object/from16 v15, p5

    .line 104
    .line 105
    invoke-virtual {v5, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_5

    .line 110
    .line 111
    const/high16 v2, 0x20000

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_5
    const/high16 v2, 0x10000

    .line 115
    .line 116
    :goto_5
    or-int/2addr v0, v2

    .line 117
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    const/high16 v2, 0x100000

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_6
    const/high16 v2, 0x80000

    .line 127
    .line 128
    :goto_6
    or-int/2addr v0, v2

    .line 129
    invoke-virtual {v5, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_7

    .line 134
    .line 135
    const/high16 v2, 0x800000

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_7
    const/high16 v2, 0x400000

    .line 139
    .line 140
    :goto_7
    or-int/2addr v0, v2

    .line 141
    const v2, 0x492493

    .line 142
    .line 143
    .line 144
    and-int/2addr v2, v0

    .line 145
    const v3, 0x492492

    .line 146
    .line 147
    .line 148
    if-ne v2, v3, :cond_9

    .line 149
    .line 150
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_8

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_8
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_d

    .line 161
    .line 162
    :cond_9
    :goto_8
    const v2, 0x37d47420

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-nez v2, :cond_a

    .line 177
    .line 178
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 179
    .line 180
    if-ne v3, v2, :cond_b

    .line 181
    .line 182
    :cond_a
    new-instance v3, LAa/f;

    .line 183
    .line 184
    const/16 v2, 0x11

    .line 185
    .line 186
    invoke-direct {v3, v8, v2}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_b
    check-cast v3, Loi/a;

    .line 193
    .line 194
    const/4 v2, 0x0

    .line 195
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    const/4 v4, 0x6

    .line 199
    invoke-static {v3, v2, v5, v4}, LX/X;->b(Loi/a;ILz0/n;I)LX/d;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    sget-object v4, LW8/e;->a:LW8/e;

    .line 204
    .line 205
    move v6, v2

    .line 206
    sget-object v2, LW8/c;->d:LW8/c;

    .line 207
    .line 208
    move-object v7, v3

    .line 209
    sget-object v3, LW8/d;->Swiping:LW8/d;

    .line 210
    .line 211
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    const/4 v4, 0x0

    .line 215
    move/from16 v16, v6

    .line 216
    .line 217
    const/16 v6, 0xc36

    .line 218
    .line 219
    move-object/from16 v17, v7

    .line 220
    .line 221
    const/4 v7, 0x4

    .line 222
    move/from16 v12, v16

    .line 223
    .line 224
    move-object/from16 v8, v17

    .line 225
    .line 226
    invoke-static/range {v2 .. v7}, LW8/e;->b(LW8/c;LW8/d;ZLz0/n;II)F

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    new-instance v4, Lwa/u;

    .line 231
    .line 232
    invoke-direct {v4, v3}, Lwa/u;-><init>(F)V

    .line 233
    .line 234
    .line 235
    const/16 v3, 0x36

    .line 236
    .line 237
    invoke-static {v2, v5, v3}, LW8/e;->c(LW8/c;Lz0/n;I)I

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-ltz v2, :cond_c

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_c
    new-instance v3, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    const-string v6, "pages should be greater than or equal to 0. You have used "

    .line 247
    .line 248
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const/16 v6, 0x2e

    .line 255
    .line 256
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-static {v3}, LR/d;->a(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    :goto_9
    new-instance v3, LX/O;

    .line 267
    .line 268
    invoke-direct {v3, v2}, LX/O;-><init>(I)V

    .line 269
    .line 270
    .line 271
    const/16 v2, 0x1c

    .line 272
    .line 273
    invoke-static {v8, v3, v5, v12, v2}, LEg/b;->c(LX/d;LX/O;Lz0/n;II)LO/v1;

    .line 274
    .line 275
    .line 276
    move-result-object v16

    .line 277
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 278
    .line 279
    sget-object v3, LS/e;->c:LS/e$l;

    .line 280
    .line 281
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 282
    .line 283
    invoke-static {v3, v6, v5, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    iget-wide v6, v5, Lz0/q;->T:J

    .line 288
    .line 289
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-static {v2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v12

    .line 301
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 302
    .line 303
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    move/from16 v18, v0

    .line 307
    .line 308
    sget-object v0, Lo1/g$a;->b:Lo1/E$a;

    .line 309
    .line 310
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 311
    .line 312
    .line 313
    iget-boolean v1, v5, Lz0/q;->S:Z

    .line 314
    .line 315
    if-eqz v1, :cond_d

    .line 316
    .line 317
    invoke-virtual {v5, v0}, Lz0/q;->H(Loi/a;)V

    .line 318
    .line 319
    .line 320
    goto :goto_a

    .line 321
    :cond_d
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 322
    .line 323
    .line 324
    :goto_a
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 325
    .line 326
    invoke-static {v3, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 327
    .line 328
    .line 329
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 330
    .line 331
    invoke-static {v7, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 332
    .line 333
    .line 334
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 339
    .line 340
    invoke-static {v5, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 341
    .line 342
    .line 343
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 344
    .line 345
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 346
    .line 347
    .line 348
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 349
    .line 350
    invoke-static {v12, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 351
    .line 352
    .line 353
    const v0, -0x1d176f6    # -5.7999305E37f

    .line 354
    .line 355
    .line 356
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 357
    .line 358
    .line 359
    if-eqz p0, :cond_e

    .line 360
    .line 361
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 362
    .line 363
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Lbc/l;

    .line 368
    .line 369
    iget v0, v0, Lbc/l;->b:F

    .line 370
    .line 371
    const/4 v1, 0x0

    .line 372
    const/4 v3, 0x2

    .line 373
    invoke-static {v2, v0, v1, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    shl-int/lit8 v1, v18, 0x3

    .line 378
    .line 379
    and-int/lit8 v1, v1, 0x70

    .line 380
    .line 381
    or-int/lit16 v6, v1, 0x6000

    .line 382
    .line 383
    const/4 v3, 0x0

    .line 384
    move-object v1, v4

    .line 385
    const/4 v4, 0x0

    .line 386
    const/4 v2, 0x0

    .line 387
    const/16 v7, 0x2c

    .line 388
    .line 389
    move-object v12, v1

    .line 390
    move-object/from16 v1, p0

    .line 391
    .line 392
    invoke-static/range {v0 .. v7}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 393
    .line 394
    .line 395
    :goto_b
    move-object v15, v5

    .line 396
    const/4 v6, 0x0

    .line 397
    goto :goto_c

    .line 398
    :cond_e
    move-object v12, v4

    .line 399
    goto :goto_b

    .line 400
    :goto_c
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 401
    .line 402
    .line 403
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 404
    .line 405
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    check-cast v1, Lbc/l;

    .line 410
    .line 411
    iget v1, v1, Lbc/l;->e:F

    .line 412
    .line 413
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    check-cast v0, Lbc/l;

    .line 418
    .line 419
    iget v0, v0, Lbc/l;->b:F

    .line 420
    .line 421
    const/4 v3, 0x2

    .line 422
    invoke-static {v0, v3}, LS/O0;->a(FI)LS/T0;

    .line 423
    .line 424
    .line 425
    move-result-object v17

    .line 426
    new-instance v0, Lcom/apple/android/music/replayinapp/c;

    .line 427
    .line 428
    move-object/from16 v5, p5

    .line 429
    .line 430
    move-object v2, v9

    .line 431
    move-object v6, v10

    .line 432
    move-object v7, v11

    .line 433
    move v3, v13

    .line 434
    move-object v4, v14

    .line 435
    move v9, v1

    .line 436
    move-object/from16 v1, p1

    .line 437
    .line 438
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/replayinapp/c;-><init>(Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;)V

    .line 439
    .line 440
    .line 441
    const v1, -0x52d9ac17

    .line 442
    .line 443
    .line 444
    const/4 v2, 0x1

    .line 445
    invoke-static {v1, v2, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 446
    .line 447
    .line 448
    move-result-object v14

    .line 449
    const/4 v13, 0x0

    .line 450
    move-object v7, v8

    .line 451
    move-object/from16 v8, v16

    .line 452
    .line 453
    const/16 v16, 0x0

    .line 454
    .line 455
    move v0, v2

    .line 456
    const/4 v2, 0x0

    .line 457
    const/4 v5, 0x0

    .line 458
    move-object v1, v7

    .line 459
    const/4 v7, 0x0

    .line 460
    move v6, v9

    .line 461
    const/4 v9, 0x0

    .line 462
    const/4 v10, 0x0

    .line 463
    const/4 v11, 0x0

    .line 464
    move-object v4, v12

    .line 465
    const/4 v12, 0x0

    .line 466
    move-object/from16 v3, v17

    .line 467
    .line 468
    const/16 v17, 0x3f52

    .line 469
    .line 470
    invoke-static/range {v1 .. v17}, LX/A;->a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V

    .line 471
    .line 472
    .line 473
    move-object v5, v15

    .line 474
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 475
    .line 476
    .line 477
    :goto_d
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 478
    .line 479
    .line 480
    move-result-object v10

    .line 481
    if-eqz v10, :cond_f

    .line 482
    .line 483
    new-instance v0, Lla/A1;

    .line 484
    .line 485
    move-object/from16 v1, p0

    .line 486
    .line 487
    move-object/from16 v2, p1

    .line 488
    .line 489
    move-object/from16 v3, p2

    .line 490
    .line 491
    move/from16 v4, p3

    .line 492
    .line 493
    move-object/from16 v5, p4

    .line 494
    .line 495
    move-object/from16 v6, p5

    .line 496
    .line 497
    move-object/from16 v7, p6

    .line 498
    .line 499
    move-object/from16 v8, p7

    .line 500
    .line 501
    move/from16 v9, p9

    .line 502
    .line 503
    invoke-direct/range {v0 .. v9}, Lla/A1;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;I)V

    .line 504
    .line 505
    .line 506
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 507
    .line 508
    :cond_f
    return-void
.end method

.method public static final e(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const v0, -0x455907a4

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p4

    .line 7
    .line 8
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v27, 0x2

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move/from16 v2, v27

    .line 23
    .line 24
    :goto_0
    or-int v2, p5, v2

    .line 25
    .line 26
    move-object/from16 v3, p1

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v2, v4

    .line 40
    move-object/from16 v4, p2

    .line 41
    .line 42
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    const/16 v5, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v5, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v2, v5

    .line 54
    move-object/from16 v5, p3

    .line 55
    .line 56
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_3

    .line 61
    .line 62
    const/16 v6, 0x800

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v6, 0x400

    .line 66
    .line 67
    :goto_3
    or-int/2addr v2, v6

    .line 68
    and-int/lit16 v6, v2, 0x493

    .line 69
    .line 70
    const/16 v7, 0x492

    .line 71
    .line 72
    if-ne v6, v7, :cond_5

    .line 73
    .line 74
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-nez v6, :cond_4

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    move-object v2, v0

    .line 85
    goto/16 :goto_7

    .line 86
    .line 87
    :cond_5
    :goto_4
    sget-object v6, Lp1/o0;->h:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, LO1/c;

    .line 94
    .line 95
    invoke-interface {v6}, LO1/c;->y1()F

    .line 96
    .line 97
    .line 98
    move-result v28

    .line 99
    sget-object v6, LS/e;->c:LS/e$l;

    .line 100
    .line 101
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 102
    .line 103
    const/4 v8, 0x0

    .line 104
    invoke-static {v6, v7, v0, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    iget-wide v7, v0, Lz0/q;->T:J

    .line 109
    .line 110
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 123
    .line 124
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 128
    .line 129
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 130
    .line 131
    .line 132
    iget-boolean v11, v0, Lz0/q;->S:Z

    .line 133
    .line 134
    if-eqz v11, :cond_6

    .line 135
    .line 136
    invoke-virtual {v0, v10}, Lz0/q;->H(Loi/a;)V

    .line 137
    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_6
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 141
    .line 142
    .line 143
    :goto_5
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 144
    .line 145
    invoke-static {v6, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 149
    .line 150
    invoke-static {v8, v6, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 158
    .line 159
    invoke-static {v0, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 160
    .line 161
    .line 162
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 163
    .line 164
    invoke-static {v0, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 165
    .line 166
    .line 167
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 168
    .line 169
    invoke-static {v9, v6, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 173
    .line 174
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    check-cast v7, Lbc/g;

    .line 179
    .line 180
    iget-object v7, v7, Lbc/g;->C:Lg8/a;

    .line 181
    .line 182
    invoke-virtual {v7, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 183
    .line 184
    .line 185
    move-result-object v22

    .line 186
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 187
    .line 188
    invoke-virtual {v0, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    check-cast v8, Lbc/a;

    .line 193
    .line 194
    iget-wide v8, v8, Lbc/a;->A:J

    .line 195
    .line 196
    shr-int/lit8 v10, v2, 0x3

    .line 197
    .line 198
    and-int/lit8 v24, v10, 0xe

    .line 199
    .line 200
    const/16 v20, 0x0

    .line 201
    .line 202
    const/16 v21, 0x0

    .line 203
    .line 204
    const/4 v3, 0x0

    .line 205
    move-object v10, v6

    .line 206
    move-object v11, v7

    .line 207
    const-wide/16 v6, 0x0

    .line 208
    .line 209
    move-wide v4, v8

    .line 210
    const/4 v8, 0x0

    .line 211
    const/4 v9, 0x0

    .line 212
    move-object v12, v10

    .line 213
    const/4 v10, 0x0

    .line 214
    move-object v14, v11

    .line 215
    move-object v13, v12

    .line 216
    const-wide/16 v11, 0x0

    .line 217
    .line 218
    move-object v15, v13

    .line 219
    const/4 v13, 0x0

    .line 220
    move-object/from16 v16, v14

    .line 221
    .line 222
    const/4 v14, 0x0

    .line 223
    move-object/from16 v17, v15

    .line 224
    .line 225
    move-object/from16 v18, v16

    .line 226
    .line 227
    const-wide/16 v15, 0x0

    .line 228
    .line 229
    move-object/from16 v19, v17

    .line 230
    .line 231
    const/16 v17, 0x2

    .line 232
    .line 233
    move-object/from16 v23, v18

    .line 234
    .line 235
    const/16 v18, 0x0

    .line 236
    .line 237
    move-object/from16 v25, v19

    .line 238
    .line 239
    const/16 v19, 0x1

    .line 240
    .line 241
    move-object/from16 v26, v25

    .line 242
    .line 243
    const/16 v25, 0x6180

    .line 244
    .line 245
    move-object/from16 v29, v26

    .line 246
    .line 247
    const v26, 0x1affa

    .line 248
    .line 249
    .line 250
    move/from16 p4, v2

    .line 251
    .line 252
    move-object/from16 v1, v23

    .line 253
    .line 254
    move-object/from16 v2, p1

    .line 255
    .line 256
    move-object/from16 v23, v0

    .line 257
    .line 258
    move-object/from16 v0, v29

    .line 259
    .line 260
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 261
    .line 262
    .line 263
    move-object/from16 v2, v23

    .line 264
    .line 265
    sget v3, Lwa/w;->a:F

    .line 266
    .line 267
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 268
    .line 269
    cmpl-float v3, v28, v3

    .line 270
    .line 271
    const/4 v4, 0x1

    .line 272
    if-lez v3, :cond_7

    .line 273
    .line 274
    move/from16 v19, v4

    .line 275
    .line 276
    goto :goto_6

    .line 277
    :cond_7
    move/from16 v19, v27

    .line 278
    .line 279
    :goto_6
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    check-cast v3, Lbc/g;

    .line 284
    .line 285
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 286
    .line 287
    invoke-virtual {v3, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 288
    .line 289
    .line 290
    move-result-object v22

    .line 291
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    check-cast v3, Lbc/a;

    .line 296
    .line 297
    iget-wide v5, v3, Lbc/a;->z:J

    .line 298
    .line 299
    shr-int/lit8 v3, p4, 0x6

    .line 300
    .line 301
    and-int/lit8 v24, v3, 0xe

    .line 302
    .line 303
    const/16 v20, 0x0

    .line 304
    .line 305
    const/16 v21, 0x0

    .line 306
    .line 307
    const/4 v3, 0x0

    .line 308
    move v8, v4

    .line 309
    move-wide v4, v5

    .line 310
    const-wide/16 v6, 0x0

    .line 311
    .line 312
    move v9, v8

    .line 313
    const/4 v8, 0x0

    .line 314
    move v10, v9

    .line 315
    const/4 v9, 0x0

    .line 316
    move v11, v10

    .line 317
    const/4 v10, 0x0

    .line 318
    move v13, v11

    .line 319
    const-wide/16 v11, 0x0

    .line 320
    .line 321
    move v14, v13

    .line 322
    const/4 v13, 0x0

    .line 323
    move v15, v14

    .line 324
    const/4 v14, 0x0

    .line 325
    move/from16 v17, v15

    .line 326
    .line 327
    const-wide/16 v15, 0x0

    .line 328
    .line 329
    move/from16 v18, v17

    .line 330
    .line 331
    const/16 v17, 0x2

    .line 332
    .line 333
    move/from16 v23, v18

    .line 334
    .line 335
    const/16 v18, 0x0

    .line 336
    .line 337
    const/16 v25, 0x180

    .line 338
    .line 339
    const v26, 0x1affa

    .line 340
    .line 341
    .line 342
    move-object/from16 v23, v2

    .line 343
    .line 344
    move-object/from16 v2, p2

    .line 345
    .line 346
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v2, v23

    .line 350
    .line 351
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    check-cast v0, Lbc/g;

    .line 356
    .line 357
    iget-object v0, v0, Lbc/g;->w:Lg8/a;

    .line 358
    .line 359
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 360
    .line 361
    .line 362
    move-result-object v22

    .line 363
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Lbc/a;

    .line 368
    .line 369
    iget-wide v4, v0, Lbc/a;->A:J

    .line 370
    .line 371
    shr-int/lit8 v0, p4, 0x9

    .line 372
    .line 373
    and-int/lit8 v24, v0, 0xe

    .line 374
    .line 375
    const/16 v20, 0x0

    .line 376
    .line 377
    const/16 v21, 0x0

    .line 378
    .line 379
    const/4 v3, 0x0

    .line 380
    const-wide/16 v6, 0x0

    .line 381
    .line 382
    const/4 v8, 0x0

    .line 383
    const/4 v9, 0x0

    .line 384
    const/4 v10, 0x0

    .line 385
    const-wide/16 v11, 0x0

    .line 386
    .line 387
    const/4 v13, 0x0

    .line 388
    const/4 v14, 0x0

    .line 389
    const-wide/16 v15, 0x0

    .line 390
    .line 391
    const/16 v17, 0x2

    .line 392
    .line 393
    const/16 v18, 0x0

    .line 394
    .line 395
    const/16 v19, 0x1

    .line 396
    .line 397
    const/16 v25, 0x6180

    .line 398
    .line 399
    const v26, 0x1affa

    .line 400
    .line 401
    .line 402
    move-object/from16 v23, v2

    .line 403
    .line 404
    move-object/from16 v2, p3

    .line 405
    .line 406
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 407
    .line 408
    .line 409
    move-object/from16 v2, v23

    .line 410
    .line 411
    const/4 v10, 0x1

    .line 412
    invoke-virtual {v2, v10}, Lz0/q;->Y(Z)V

    .line 413
    .line 414
    .line 415
    :goto_7
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    if-eqz v6, :cond_8

    .line 420
    .line 421
    new-instance v0, Lb9/v;

    .line 422
    .line 423
    move-object/from16 v1, p0

    .line 424
    .line 425
    move-object/from16 v2, p1

    .line 426
    .line 427
    move-object/from16 v3, p2

    .line 428
    .line 429
    move-object/from16 v4, p3

    .line 430
    .line 431
    move/from16 v5, p5

    .line 432
    .line 433
    invoke-direct/range {v0 .. v5}, Lb9/v;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 434
    .line 435
    .line 436
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 437
    .line 438
    :cond_8
    return-void
.end method

.method public static final f(Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 8
    .line 9
    const v4, 0x7c923f0a

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p2

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    const/16 v4, 0x20

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v4, 0x10

    .line 28
    .line 29
    :goto_0
    or-int/2addr v4, v2

    .line 30
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    const/16 v6, 0x100

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    move v5, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v5, 0x80

    .line 41
    .line 42
    :goto_1
    or-int/2addr v4, v5

    .line 43
    and-int/lit16 v5, v4, 0x93

    .line 44
    .line 45
    const/16 v7, 0x92

    .line 46
    .line 47
    if-ne v5, v7, :cond_3

    .line 48
    .line 49
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_10

    .line 60
    .line 61
    :cond_3
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const/4 v7, 0x0

    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    move-object v10, v5

    .line 73
    goto :goto_3

    .line 74
    :cond_4
    move-object v10, v7

    .line 75
    :goto_3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 80
    .line 81
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const/4 v11, 0x0

    .line 90
    if-eqz v5, :cond_7

    .line 91
    .line 92
    const v5, 0x46148e37

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-eqz v5, :cond_5

    .line 103
    .line 104
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayCount()Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    goto :goto_4

    .line 109
    :cond_5
    move-object v5, v7

    .line 110
    :goto_4
    if-nez v5, :cond_6

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    const v8, 0x7f12001f

    .line 126
    .line 127
    .line 128
    invoke-static {v8, v5, v7, v9}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    :goto_5
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 133
    .line 134
    .line 135
    :goto_6
    move-object v12, v7

    .line 136
    goto :goto_9

    .line 137
    :cond_7
    const v5, 0x4617418a

    .line 138
    .line 139
    .line 140
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-eqz v5, :cond_8

    .line 148
    .line 149
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    goto :goto_7

    .line 154
    :cond_8
    move-object v5, v7

    .line 155
    :goto_7
    if-nez v5, :cond_9

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_9
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    const v8, 0x7f120013

    .line 171
    .line 172
    .line 173
    invoke-static {v8, v5, v7, v9}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    :goto_8
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 178
    .line 179
    .line 180
    goto :goto_6

    .line 181
    :goto_9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    const/4 v14, 0x1

    .line 198
    if-eqz v5, :cond_a

    .line 199
    .line 200
    move v5, v14

    .line 201
    goto :goto_a

    .line 202
    :cond_a
    move v5, v11

    .line 203
    :goto_a
    const v7, -0x2f49647b

    .line 204
    .line 205
    .line 206
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 207
    .line 208
    .line 209
    and-int/lit16 v4, v4, 0x380

    .line 210
    .line 211
    if-ne v4, v6, :cond_b

    .line 212
    .line 213
    move v4, v14

    .line 214
    goto :goto_b

    .line 215
    :cond_b
    move v4, v11

    .line 216
    :goto_b
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    or-int/2addr v4, v6

    .line 221
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    if-nez v4, :cond_c

    .line 226
    .line 227
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 228
    .line 229
    if-ne v6, v4, :cond_d

    .line 230
    .line 231
    :cond_c
    new-instance v6, LV/t;

    .line 232
    .line 233
    const/4 v4, 0x5

    .line 234
    invoke-direct {v6, v1, v4, v0}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_d
    move-object v7, v6

    .line 241
    check-cast v7, Loi/a;

    .line 242
    .line 243
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 244
    .line 245
    .line 246
    move v4, v5

    .line 247
    const/4 v5, 0x0

    .line 248
    const/4 v6, 0x0

    .line 249
    const/16 v8, 0xe

    .line 250
    .line 251
    invoke-static/range {v3 .. v8}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 256
    .line 257
    sget-object v6, LS/e;->a:LS/e$k;

    .line 258
    .line 259
    const/16 v7, 0x30

    .line 260
    .line 261
    invoke-static {v6, v5, v9, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    iget-wide v6, v9, Lz0/q;->T:J

    .line 266
    .line 267
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    invoke-static {v4, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 280
    .line 281
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 285
    .line 286
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 287
    .line 288
    .line 289
    iget-boolean v15, v9, Lz0/q;->S:Z

    .line 290
    .line 291
    if-eqz v15, :cond_e

    .line 292
    .line 293
    invoke-virtual {v9, v8}, Lz0/q;->H(Loi/a;)V

    .line 294
    .line 295
    .line 296
    goto :goto_c

    .line 297
    :cond_e
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 298
    .line 299
    .line 300
    :goto_c
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 301
    .line 302
    invoke-static {v5, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 303
    .line 304
    .line 305
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 306
    .line 307
    invoke-static {v7, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 315
    .line 316
    invoke-static {v9, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 317
    .line 318
    .line 319
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 320
    .line 321
    invoke-static {v9, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 322
    .line 323
    .line 324
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 325
    .line 326
    invoke-static {v4, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 327
    .line 328
    .line 329
    const v4, -0x7f61b5c9

    .line 330
    .line 331
    .line 332
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 333
    .line 334
    .line 335
    if-eqz v10, :cond_10

    .line 336
    .line 337
    if-eqz v13, :cond_10

    .line 338
    .line 339
    if-eqz v12, :cond_10

    .line 340
    .line 341
    sget v4, Lwa/w;->c:F

    .line 342
    .line 343
    const/4 v5, 0x0

    .line 344
    const/4 v6, 0x2

    .line 345
    invoke-static {v3, v4, v5, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    const/high16 v5, 0x3f800000    # 1.0f

    .line 350
    .line 351
    float-to-double v6, v5

    .line 352
    const-wide/16 v15, 0x0

    .line 353
    .line 354
    cmpl-double v6, v6, v15

    .line 355
    .line 356
    if-lez v6, :cond_f

    .line 357
    .line 358
    goto :goto_d

    .line 359
    :cond_f
    const-string v6, "invalid weight; must be greater than zero"

    .line 360
    .line 361
    invoke-static {v6}, LT/a;->a(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    :goto_d
    new-instance v6, LS/x0;

    .line 365
    .line 366
    invoke-direct {v6, v5, v14}, LS/x0;-><init>(FZ)V

    .line 367
    .line 368
    .line 369
    invoke-interface {v4, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    invoke-virtual {v10}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    const/4 v10, 0x0

    .line 378
    move-object v8, v12

    .line 379
    move-object v7, v13

    .line 380
    invoke-static/range {v5 .. v10}, Lwa/v;->e(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 381
    .line 382
    .line 383
    :cond_10
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 384
    .line 385
    .line 386
    const v4, -0x7f61832e

    .line 387
    .line 388
    .line 389
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 401
    .line 402
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    if-eqz v4, :cond_11

    .line 411
    .line 412
    sget-object v4, La0/h;->a:La0/g;

    .line 413
    .line 414
    :goto_e
    move-object v10, v4

    .line 415
    goto :goto_f

    .line 416
    :cond_11
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 417
    .line 418
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v4

    .line 422
    check-cast v4, Lbc/f;

    .line 423
    .line 424
    iget-object v4, v4, Lbc/f;->f:La0/g;

    .line 425
    .line 426
    goto :goto_e

    .line 427
    :goto_f
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v4

    .line 438
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 439
    .line 440
    .line 441
    move-result v4

    .line 442
    invoke-static {v4}, LF3/m;->c(I)J

    .line 443
    .line 444
    .line 445
    move-result-wide v11

    .line 446
    sget v6, Lwa/w;->c:F

    .line 447
    .line 448
    const/4 v5, 0x0

    .line 449
    const/4 v7, 0x0

    .line 450
    const/4 v4, 0x0

    .line 451
    const/16 v8, 0xb

    .line 452
    .line 453
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    sget v4, Lwa/w;->e:F

    .line 458
    .line 459
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    sget-object v3, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 472
    .line 473
    invoke-virtual {v3}, Lj7/a;->a()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    new-instance v4, LV0/y;

    .line 478
    .line 479
    invoke-direct {v4, v11, v12}, LV0/y;-><init>(J)V

    .line 480
    .line 481
    .line 482
    const/16 v16, 0x0

    .line 483
    .line 484
    const v18, 0x30c06

    .line 485
    .line 486
    .line 487
    const/4 v7, 0x0

    .line 488
    const/high16 v8, 0x3f800000    # 1.0f

    .line 489
    .line 490
    move-object/from16 v17, v9

    .line 491
    .line 492
    move-object v9, v10

    .line 493
    const/4 v10, 0x0

    .line 494
    const/4 v13, 0x0

    .line 495
    move v11, v14

    .line 496
    const/4 v14, 0x0

    .line 497
    const/4 v15, 0x0

    .line 498
    const/16 v19, 0x0

    .line 499
    .line 500
    const/16 v20, 0xf04

    .line 501
    .line 502
    move v12, v11

    .line 503
    move-object v11, v3

    .line 504
    move v3, v12

    .line 505
    move-object v12, v4

    .line 506
    invoke-static/range {v5 .. v20}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 507
    .line 508
    .line 509
    move-object/from16 v9, v17

    .line 510
    .line 511
    invoke-virtual {v9, v3}, Lz0/q;->Y(Z)V

    .line 512
    .line 513
    .line 514
    :goto_10
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    if-eqz v3, :cond_12

    .line 519
    .line 520
    new-instance v4, Lcb/k1;

    .line 521
    .line 522
    const/4 v5, 0x3

    .line 523
    invoke-direct {v4, v2, v5, v0, v1}, Lcb/k1;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 527
    .line 528
    :cond_12
    return-void
.end method
