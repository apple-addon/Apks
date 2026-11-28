.class public final Lla/B1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lla/M1;Lmh/w;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v10, p3

    .line 6
    .line 7
    const-string v1, "spotlightCallbacks"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v1, 0x4970d904    # 986512.25f

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p2

    .line 16
    .line 17
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x4

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    move v1, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int/2addr v1, v10

    .line 32
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    const/16 v4, 0x20

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v4, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v1, v4

    .line 44
    and-int/lit8 v4, v1, 0x13

    .line 45
    .line 46
    const/16 v5, 0x12

    .line 47
    .line 48
    if-ne v4, v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_3
    :goto_2
    iget-object v4, v0, Lla/M1;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 63
    .line 64
    if-eqz v4, :cond_4

    .line 65
    .line 66
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/4 v4, 0x0

    .line 72
    :goto_3
    if-eqz v4, :cond_10

    .line 73
    .line 74
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    if-nez v5, :cond_5

    .line 81
    .line 82
    goto/16 :goto_7

    .line 83
    .line 84
    :cond_5
    sget-object v6, Lp1/o0;->l:Lz0/E1;

    .line 85
    .line 86
    invoke-virtual {v8, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    check-cast v6, Ld1/a;

    .line 91
    .line 92
    const v7, -0x2258781a

    .line 93
    .line 94
    .line 95
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 107
    .line 108
    if-nez v7, :cond_6

    .line 109
    .line 110
    if-ne v9, v11, :cond_7

    .line 111
    .line 112
    :cond_6
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_7
    check-cast v9, Ljava/util/List;

    .line 120
    .line 121
    const/4 v12, 0x0

    .line 122
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 123
    .line 124
    .line 125
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 126
    .line 127
    const v4, -0x22583ffb

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    if-ne v4, v11, :cond_8

    .line 138
    .line 139
    invoke-static {v8}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    :cond_8
    move-object v14, v4

    .line 144
    check-cast v14, LQ/k;

    .line 145
    .line 146
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 147
    .line 148
    .line 149
    const v4, -0x2258583e

    .line 150
    .line 151
    .line 152
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    and-int/lit8 v7, v1, 0xe

    .line 160
    .line 161
    if-ne v7, v2, :cond_9

    .line 162
    .line 163
    const/16 v16, 0x1

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_9
    move/from16 v16, v12

    .line 167
    .line 168
    :goto_4
    or-int v4, v4, v16

    .line 169
    .line 170
    invoke-virtual {v8, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v16

    .line 174
    or-int v4, v4, v16

    .line 175
    .line 176
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v15

    .line 180
    if-nez v4, :cond_a

    .line 181
    .line 182
    if-ne v15, v11, :cond_b

    .line 183
    .line 184
    :cond_a
    new-instance v15, Lb0/P1;

    .line 185
    .line 186
    const/4 v4, 0x3

    .line 187
    invoke-direct {v15, v6, v0, v9, v4}, Lb0/P1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v8, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_b
    move-object/from16 v17, v15

    .line 194
    .line 195
    check-cast v17, Loi/a;

    .line 196
    .line 197
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 198
    .line 199
    .line 200
    const v4, -0x225867c4

    .line 201
    .line 202
    .line 203
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 204
    .line 205
    .line 206
    if-ne v7, v2, :cond_c

    .line 207
    .line 208
    const/4 v15, 0x1

    .line 209
    goto :goto_5

    .line 210
    :cond_c
    move v15, v12

    .line 211
    :goto_5
    invoke-virtual {v8, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    or-int/2addr v2, v15

    .line 216
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    if-nez v2, :cond_d

    .line 221
    .line 222
    if-ne v4, v11, :cond_e

    .line 223
    .line 224
    :cond_d
    new-instance v4, LSb/X;

    .line 225
    .line 226
    const/4 v2, 0x3

    .line 227
    invoke-direct {v4, v0, v2, v9}, LSb/X;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v8, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_e
    move-object/from16 v18, v4

    .line 234
    .line 235
    check-cast v18, Loi/a;

    .line 236
    .line 237
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 238
    .line 239
    .line 240
    const/4 v15, 0x0

    .line 241
    const/16 v16, 0x0

    .line 242
    .line 243
    const/16 v19, 0x1bc

    .line 244
    .line 245
    invoke-static/range {v13 .. v19}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    instance-of v4, v5, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 250
    .line 251
    if-eqz v4, :cond_f

    .line 252
    .line 253
    const v1, -0x28adf281

    .line 254
    .line 255
    .line 256
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 257
    .line 258
    .line 259
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 260
    .line 261
    iget-object v1, v0, Lla/M1;->b:Ljava/lang/String;

    .line 262
    .line 263
    invoke-static {v5, v2, v1, v8, v12}, Lla/B1;->b(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Ljava/lang/String;Lz0/n;I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    goto :goto_6

    .line 270
    :cond_f
    const v4, -0x28ac3883

    .line 271
    .line 272
    .line 273
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 274
    .line 275
    .line 276
    shl-int/lit8 v1, v1, 0x3

    .line 277
    .line 278
    and-int/lit16 v9, v1, 0x380

    .line 279
    .line 280
    move-object v1, v5

    .line 281
    iget-object v5, v0, Lla/M1;->c:LRb/A;

    .line 282
    .line 283
    iget-object v6, v0, Lla/M1;->f:LR4/i;

    .line 284
    .line 285
    iget-object v7, v0, Lla/M1;->g:LG5/f;

    .line 286
    .line 287
    iget-object v4, v0, Lla/M1;->b:Ljava/lang/String;

    .line 288
    .line 289
    invoke-static/range {v1 .. v9}, Lla/B1;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Lmh/w;Ljava/lang/String;LRb/A;LR4/i;LG5/f;Lz0/n;I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 293
    .line 294
    .line 295
    :goto_6
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    if-eqz v1, :cond_11

    .line 300
    .line 301
    new-instance v2, LSb/a2;

    .line 302
    .line 303
    const/4 v4, 0x3

    .line 304
    invoke-direct {v2, v10, v4, v0, v3}, LSb/a2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 308
    .line 309
    return-void

    .line 310
    :cond_10
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    if-eqz v1, :cond_11

    .line 315
    .line 316
    new-instance v2, LZ2/k;

    .line 317
    .line 318
    const/4 v4, 0x2

    .line 319
    invoke-direct {v2, v10, v4, v0, v3}, LZ2/k;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 323
    .line 324
    :cond_11
    return-void
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Ljava/lang/String;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p4

    .line 8
    .line 9
    const v2, 0x69eb833

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p3

    .line 13
    .line 14
    invoke-interface {v5, v2}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v12

    .line 18
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v4

    .line 28
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v5

    .line 40
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v5

    .line 52
    and-int/lit16 v5, v2, 0x93

    .line 53
    .line 54
    const/16 v6, 0x92

    .line 55
    .line 56
    if-ne v5, v6, :cond_4

    .line 57
    .line 58
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_3

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 66
    .line 67
    .line 68
    move-object v14, v1

    .line 69
    move v15, v4

    .line 70
    goto/16 :goto_7

    .line 71
    .line 72
    :cond_4
    :goto_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-nez v5, :cond_5

    .line 77
    .line 78
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v2, :cond_b

    .line 83
    .line 84
    new-instance v5, Lla/y1;

    .line 85
    .line 86
    invoke-direct {v5, v1, v0, v3, v4}, Lla/y1;-><init>(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    iput-object v5, v2, Lz0/S0;->d:Loi/p;

    .line 90
    .line 91
    return-void

    .line 92
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    if-nez v6, :cond_6

    .line 97
    .line 98
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-eqz v6, :cond_b

    .line 103
    .line 104
    new-instance v0, LUa/V;

    .line 105
    .line 106
    const/4 v5, 0x1

    .line 107
    move-object/from16 v2, p1

    .line 108
    .line 109
    invoke-direct/range {v0 .. v5}, LUa/V;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 110
    .line 111
    .line 112
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 113
    .line 114
    return-void

    .line 115
    :cond_6
    move-object v14, v1

    .line 116
    move v15, v4

    .line 117
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Concert;->getArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/4 v3, 0x0

    .line 126
    if-eqz v1, :cond_7

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-eqz v4, :cond_7

    .line 133
    .line 134
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    invoke-static {v4}, LF3/m;->c(I)J

    .line 139
    .line 140
    .line 141
    move-result-wide v7

    .line 142
    new-instance v4, LV0/y;

    .line 143
    .line 144
    invoke-direct {v4, v7, v8}, LV0/y;-><init>(J)V

    .line 145
    .line 146
    .line 147
    move-object v7, v4

    .line 148
    goto :goto_4

    .line 149
    :cond_7
    move-object v7, v3

    .line 150
    :goto_4
    invoke-virtual {v5, v6}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-interface {v4}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-static {v4}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    move v8, v2

    .line 163
    invoke-static {v14}, Lcom/google/android/gms/internal/measurement/h0;->f(Lcom/apple/android/music/mediaapi/models/Concert;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-eqz v0, :cond_8

    .line 168
    .line 169
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    goto :goto_5

    .line 174
    :cond_8
    move-object v0, v3

    .line 175
    :goto_5
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 176
    .line 177
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    check-cast v9, Landroid/content/Context;

    .line 182
    .line 183
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v9, v4, v6}, Lcom/apple/android/music/utils/J;->t(Landroid/content/Context;Ljava/util/Date;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    if-eqz v1, :cond_9

    .line 191
    .line 192
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    :cond_9
    move-object v6, v3

    .line 197
    if-eqz v1, :cond_a

    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    goto :goto_6

    .line 204
    :cond_a
    const/high16 v1, 0x3f800000    # 1.0f

    .line 205
    .line 206
    :goto_6
    sget-object v9, La0/h;->a:La0/g;

    .line 207
    .line 208
    invoke-static {v14}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 209
    .line 210
    .line 211
    move-result v11

    .line 212
    shr-int/lit8 v3, v8, 0x3

    .line 213
    .line 214
    and-int/lit8 v13, v3, 0x7e

    .line 215
    .line 216
    const/4 v10, 0x0

    .line 217
    move-object v3, v0

    .line 218
    move v8, v1

    .line 219
    move-object/from16 v0, p1

    .line 220
    .line 221
    move-object/from16 v1, p2

    .line 222
    .line 223
    invoke-static/range {v0 .. v13}, Lk8/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ILz0/n;I)V

    .line 224
    .line 225
    .line 226
    move-object v3, v1

    .line 227
    :goto_7
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    if-eqz v1, :cond_b

    .line 232
    .line 233
    new-instance v2, Lla/z1;

    .line 234
    .line 235
    invoke-direct {v2, v14, v0, v3, v15}, Lla/z1;-><init>(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Ljava/lang/String;I)V

    .line 236
    .line 237
    .line 238
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 239
    .line 240
    :cond_b
    return-void
.end method

.method public static final c(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Lmh/w;Ljava/lang/String;LRb/A;LR4/i;LG5/f;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p3

    .line 4
    .line 5
    move-object/from16 v11, p4

    .line 6
    .line 7
    move-object/from16 v12, p5

    .line 8
    .line 9
    move/from16 v13, p8

    .line 10
    .line 11
    const v1, -0x79670685

    .line 12
    .line 13
    .line 14
    move-object/from16 v2, p7

    .line 15
    .line 16
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    and-int/lit8 v1, v13, 0x6

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v1, 0x2

    .line 33
    :goto_0
    or-int/2addr v1, v13

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v1, v13

    .line 36
    :goto_1
    and-int/lit8 v2, v13, 0x30

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    move-object/from16 v2, p1

    .line 41
    .line 42
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    const/16 v3, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v3, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v1, v3

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move-object/from16 v2, p1

    .line 56
    .line 57
    :goto_3
    and-int/lit16 v3, v13, 0x180

    .line 58
    .line 59
    if-nez v3, :cond_5

    .line 60
    .line 61
    move-object/from16 v3, p2

    .line 62
    .line 63
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    const/16 v4, 0x100

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    const/16 v4, 0x80

    .line 73
    .line 74
    :goto_4
    or-int/2addr v1, v4

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    move-object/from16 v3, p2

    .line 77
    .line 78
    :goto_5
    and-int/lit16 v4, v13, 0xc00

    .line 79
    .line 80
    if-nez v4, :cond_7

    .line 81
    .line 82
    invoke-virtual {v8, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_6

    .line 87
    .line 88
    const/16 v4, 0x800

    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v4, 0x400

    .line 92
    .line 93
    :goto_6
    or-int/2addr v1, v4

    .line 94
    :cond_7
    and-int/lit16 v4, v13, 0x6000

    .line 95
    .line 96
    if-nez v4, :cond_9

    .line 97
    .line 98
    invoke-virtual {v8, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_8

    .line 103
    .line 104
    const/16 v4, 0x4000

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_8
    const/16 v4, 0x2000

    .line 108
    .line 109
    :goto_7
    or-int/2addr v1, v4

    .line 110
    :cond_9
    const/high16 v4, 0x30000

    .line 111
    .line 112
    and-int/2addr v4, v13

    .line 113
    const/high16 v5, 0x20000

    .line 114
    .line 115
    if-nez v4, :cond_b

    .line 116
    .line 117
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_a

    .line 122
    .line 123
    move v4, v5

    .line 124
    goto :goto_8

    .line 125
    :cond_a
    const/high16 v4, 0x10000

    .line 126
    .line 127
    :goto_8
    or-int/2addr v1, v4

    .line 128
    :cond_b
    const/high16 v4, 0x180000

    .line 129
    .line 130
    and-int/2addr v4, v13

    .line 131
    move-object/from16 v7, p6

    .line 132
    .line 133
    if-nez v4, :cond_d

    .line 134
    .line 135
    invoke-virtual {v8, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_c

    .line 140
    .line 141
    const/high16 v4, 0x100000

    .line 142
    .line 143
    goto :goto_9

    .line 144
    :cond_c
    const/high16 v4, 0x80000

    .line 145
    .line 146
    :goto_9
    or-int/2addr v1, v4

    .line 147
    :cond_d
    const v4, 0x92493

    .line 148
    .line 149
    .line 150
    and-int/2addr v4, v1

    .line 151
    const v6, 0x92492

    .line 152
    .line 153
    .line 154
    if-ne v4, v6, :cond_f

    .line 155
    .line 156
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-nez v4, :cond_e

    .line 161
    .line 162
    goto :goto_a

    .line 163
    :cond_e
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 164
    .line 165
    .line 166
    goto :goto_c

    .line 167
    :cond_f
    :goto_a
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 168
    .line 169
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Landroid/content/Context;

    .line 174
    .line 175
    and-int/lit8 v6, v1, 0xe

    .line 176
    .line 177
    invoke-static {v0, v8, v6}, Lla/B1;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)LSb/i5;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {v8}, LRb/I;->a(Lz0/n;)Z

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    invoke-static {v4, v0, v10, v11, v9}, Lla/B1;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;LRb/A;Z)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-static {v4, v0, v11}, Lla/B1;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;LRb/A;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    const v14, 0x6d6ac1f0

    .line 194
    .line 195
    .line 196
    invoke-virtual {v8, v14}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    const/high16 v14, 0x70000

    .line 200
    .line 201
    and-int/2addr v14, v1

    .line 202
    const/4 v15, 0x0

    .line 203
    if-ne v14, v5, :cond_10

    .line 204
    .line 205
    const/4 v5, 0x1

    .line 206
    goto :goto_b

    .line 207
    :cond_10
    move v5, v15

    .line 208
    :goto_b
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v14

    .line 212
    if-nez v5, :cond_11

    .line 213
    .line 214
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 215
    .line 216
    if-ne v14, v5, :cond_12

    .line 217
    .line 218
    :cond_11
    new-instance v14, LSb/j0;

    .line 219
    .line 220
    const/4 v5, 0x7

    .line 221
    invoke-direct {v14, v12, v5}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v8, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    :cond_12
    check-cast v14, Loi/l;

    .line 228
    .line 229
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 230
    .line 231
    .line 232
    and-int/lit8 v5, v1, 0x7e

    .line 233
    .line 234
    shl-int/lit8 v15, v1, 0xc

    .line 235
    .line 236
    const/high16 v16, 0x380000

    .line 237
    .line 238
    and-int v15, v15, v16

    .line 239
    .line 240
    or-int/2addr v5, v15

    .line 241
    const/high16 v15, 0xe000000

    .line 242
    .line 243
    shl-int/lit8 v1, v1, 0x6

    .line 244
    .line 245
    and-int/2addr v1, v15

    .line 246
    or-int/2addr v1, v5

    .line 247
    move-object v5, v9

    .line 248
    move v9, v1

    .line 249
    move-object v1, v2

    .line 250
    move-object v2, v5

    .line 251
    move-object v5, v3

    .line 252
    move-object v3, v4

    .line 253
    move-object v4, v6

    .line 254
    move-object v6, v14

    .line 255
    invoke-static/range {v0 .. v9}, LVb/h;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;Lz0/n;I)V

    .line 256
    .line 257
    .line 258
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    if-eqz v9, :cond_13

    .line 263
    .line 264
    new-instance v0, Lla/A1;

    .line 265
    .line 266
    move-object/from16 v1, p0

    .line 267
    .line 268
    move-object/from16 v2, p1

    .line 269
    .line 270
    move-object/from16 v3, p2

    .line 271
    .line 272
    move-object/from16 v7, p6

    .line 273
    .line 274
    move-object v4, v10

    .line 275
    move-object v5, v11

    .line 276
    move-object v6, v12

    .line 277
    move v8, v13

    .line 278
    invoke-direct/range {v0 .. v8}, Lla/A1;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Lmh/w;Ljava/lang/String;LRb/A;LR4/i;LG5/f;I)V

    .line 279
    .line 280
    .line 281
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 282
    .line 283
    :cond_13
    return-void
.end method

.method public static final d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;LRb/A;Z)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "shelf"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object p3, p3, LRb/A;->b:Ljava/util/Map;

    .line 16
    .line 17
    const-string v0, "<this>"

    .line 18
    .line 19
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "albums"

    .line 23
    .line 24
    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/List;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    const-string v3, "artist-notes"

    .line 34
    .line 35
    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-ne v1, v2, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    check-cast p3, Ljava/util/List;

    .line 47
    .line 48
    if-eqz p3, :cond_1

    .line 49
    .line 50
    const-string v0, "short-editorial-notes"

    .line 51
    .line 52
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-ne p3, v2, :cond_1

    .line 57
    .line 58
    :goto_0
    if-eqz p4, :cond_6

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    sget-object p2, Lka/d;->a:Lai/t;

    .line 62
    .line 63
    invoke-static {p0, p1}, Lka/d$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_2
    instance-of p3, p1, Lcom/apple/android/music/mediaapi/models/UploadedVideo;

    .line 69
    .line 70
    if-eqz p3, :cond_3

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_5

    .line 77
    .line 78
    const-string p1, "curator"

    .line 79
    .line 80
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 85
    .line 86
    if-eqz p0, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-eqz p0, :cond_5

    .line 93
    .line 94
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    if-eqz p0, :cond_5

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_3
    instance-of p3, p1, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 108
    .line 109
    if-eqz p3, :cond_4

    .line 110
    .line 111
    sget-object p2, Lka/d;->a:Lai/t;

    .line 112
    .line 113
    invoke-static {p0, p1}, Lka/d$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_4
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 119
    .line 120
    if-eqz p0, :cond_6

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_5

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 140
    return-object p0

    .line 141
    :cond_6
    return-object p2
.end method

.method public static final e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;LRb/A;)Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, "shelf"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    const-string v0, "<this>"

    .line 12
    .line 13
    iget-object p2, p2, LRb/A;->b:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "albums"

    .line 19
    .line 20
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/util/List;

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    const-string v4, "artist-notes"

    .line 30
    .line 31
    invoke-interface {v2, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ne v2, v3, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_f

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Ljava/util/List;

    .line 53
    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    const-string v0, "short-editorial-notes"

    .line 57
    .line 58
    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-ne p2, v3, :cond_1

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_f

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_f

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-eqz p2, :cond_2

    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAvailableTrackCount()Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-eqz p2, :cond_2

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const v0, 0x7f120031

    .line 104
    .line 105
    .line 106
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p0, v0, p1, p2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_2
    sget-object p2, Lka/d;->a:Lai/t;

    .line 116
    .line 117
    invoke-static {p0, p1}, Lka/d$a;->i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :cond_3
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/UploadedVideo;

    .line 123
    .line 124
    if-eqz p2, :cond_5

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_4

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMilliseconds()Ljava/lang/Long;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    :cond_4
    invoke-static {v1}, Lla/B1;->f(Ljava/lang/Long;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_5
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 142
    .line 143
    if-eqz p2, :cond_7

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    if-eqz p0, :cond_6

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    :cond_6
    invoke-static {v1}, Lla/B1;->f(Ljava/lang/Long;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0

    .line 160
    :cond_7
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 161
    .line 162
    if-eqz p2, :cond_c

    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    if-eqz p2, :cond_a

    .line 169
    .line 170
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    if-eqz p2, :cond_a

    .line 175
    .line 176
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    if-eqz p2, :cond_a

    .line 181
    .line 182
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-nez v0, :cond_8

    .line 187
    .line 188
    move-object v1, p2

    .line 189
    :cond_8
    if-nez v1, :cond_9

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_9
    return-object v1

    .line 193
    :cond_a
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 194
    .line 195
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/RadioStation;->isVideo()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_b

    .line 200
    .line 201
    const p1, 0x7f140ad0

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_b
    const p1, 0x7f14085a

    .line 206
    .line 207
    .line 208
    :goto_1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    const-string p1, "getString(...)"

    .line 213
    .line 214
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    return-object p0

    .line 218
    :cond_c
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 219
    .line 220
    if-nez p0, :cond_e

    .line 221
    .line 222
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 223
    .line 224
    if-eqz p0, :cond_d

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    return-object p0

    .line 232
    :cond_e
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    if-eqz p0, :cond_f

    .line 237
    .line 238
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    if-eqz p0, :cond_f

    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    return-object p0

    .line 249
    :cond_f
    return-object v1
.end method

.method public static final f(Ljava/lang/Long;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x3e8

    .line 13
    .line 14
    int-to-long v2, v2

    .line 15
    div-long/2addr v0, v2

    .line 16
    long-to-int v0, v0

    .line 17
    invoke-static {v0, p0}, LBj/a;->d(ILjava/lang/StringBuilder;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public static final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)LSb/i5;
    .locals 7

    .line 1
    const v0, -0x77aadf3

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 26
    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const v2, 0x12bc8121

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 48
    .line 49
    if-ne v2, v3, :cond_2

    .line 50
    .line 51
    new-instance v2, Lb9/o;

    .line 52
    .line 53
    const/4 v4, 0x3

    .line 54
    invoke-direct {v2, v4}, Lb9/o;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    check-cast v2, Loi/a;

    .line 61
    .line 62
    invoke-interface {p1}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    const/16 v4, 0x30

    .line 66
    .line 67
    invoke-static {v0, v2, p1, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lz0/t0;

    .line 72
    .line 73
    const v2, 0x12bcbec3

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-ne v2, v3, :cond_4

    .line 84
    .line 85
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    invoke-virtual {v2}, LM0/g;->e()Loi/l;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move-object v4, v1

    .line 97
    :goto_1
    invoke-static {v2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    :try_start_0
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    check-cast v6, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    invoke-static {v2, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :catchall_0
    move-exception p0

    .line 123
    invoke-static {v2, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :cond_4
    :goto_2
    check-cast v2, Ljava/lang/Number;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-interface {p1}, Lz0/n;->J()V

    .line 134
    .line 135
    .line 136
    and-int/lit8 p2, p2, 0xe

    .line 137
    .line 138
    or-int/lit16 p2, p2, 0x1b0

    .line 139
    .line 140
    const/4 v4, 0x0

    .line 141
    invoke-static {p0, v2, p1, p2, v4}, Lue/a;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/n;II)LSb/i5;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const v2, 0x12bd11f4

    .line 150
    .line 151
    .line 152
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 153
    .line 154
    .line 155
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    or-int/2addr v2, v4

    .line 164
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    if-nez v2, :cond_5

    .line 169
    .line 170
    if-ne v4, v3, :cond_6

    .line 171
    .line 172
    :cond_5
    new-instance v4, Lla/B1$a;

    .line 173
    .line 174
    invoke-direct {v4, p2, v0, v1}, Lla/B1$a;-><init>(LSb/i5;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :cond_6
    check-cast v4, Loi/p;

    .line 181
    .line 182
    invoke-interface {p1}, Lz0/n;->J()V

    .line 183
    .line 184
    .line 185
    invoke-static {p2, p0, v4, p1}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {p1}, Lz0/n;->J()V

    .line 189
    .line 190
    .line 191
    return-object p2
.end method
