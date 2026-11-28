.class public final Lk8/c2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v7, p6

    .line 2
    .line 3
    move-object/from16 v8, p7

    .line 4
    .line 5
    const-string v0, "onCardClicked"

    .line 6
    .line 7
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "onSetListPlayed"

    .line 11
    .line 12
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v0, 0x22b7b0b2

    .line 16
    .line 17
    .line 18
    move-object/from16 v1, p8

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v13

    .line 24
    or-int/lit8 v0, p9, 0x6

    .line 25
    .line 26
    move-object/from16 v1, p1

    .line 27
    .line 28
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const/16 v2, 0x20

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 v2, 0x10

    .line 38
    .line 39
    :goto_0
    or-int/2addr v0, v2

    .line 40
    move-object/from16 v2, p2

    .line 41
    .line 42
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    const/16 v3, 0x100

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/16 v3, 0x80

    .line 52
    .line 53
    :goto_1
    or-int/2addr v0, v3

    .line 54
    move/from16 v3, p3

    .line 55
    .line 56
    invoke-virtual {v13, v3}, Lz0/q;->e(I)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    const/16 v4, 0x800

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v4, 0x400

    .line 66
    .line 67
    :goto_2
    or-int/2addr v0, v4

    .line 68
    move-object/from16 v5, p4

    .line 69
    .line 70
    invoke-virtual {v13, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_3

    .line 75
    .line 76
    const/16 v4, 0x4000

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const/16 v4, 0x2000

    .line 80
    .line 81
    :goto_3
    or-int/2addr v0, v4

    .line 82
    move-object/from16 v6, p5

    .line 83
    .line 84
    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    const/high16 v4, 0x20000

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    const/high16 v4, 0x10000

    .line 94
    .line 95
    :goto_4
    or-int/2addr v0, v4

    .line 96
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    const/high16 v9, 0x100000

    .line 101
    .line 102
    if-eqz v4, :cond_5

    .line 103
    .line 104
    move v4, v9

    .line 105
    goto :goto_5

    .line 106
    :cond_5
    const/high16 v4, 0x80000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v0, v4

    .line 109
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_6

    .line 114
    .line 115
    const/high16 v4, 0x800000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_6
    const/high16 v4, 0x400000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v0, v4

    .line 121
    const v4, 0x492493

    .line 122
    .line 123
    .line 124
    and-int/2addr v4, v0

    .line 125
    const v10, 0x492492

    .line 126
    .line 127
    .line 128
    if-ne v4, v10, :cond_8

    .line 129
    .line 130
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_7

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_7
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 138
    .line 139
    .line 140
    move-object/from16 v1, p0

    .line 141
    .line 142
    goto/16 :goto_9

    .line 143
    .line 144
    :cond_8
    :goto_7
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 145
    .line 146
    const v4, -0x2ca6e847

    .line 147
    .line 148
    .line 149
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 150
    .line 151
    .line 152
    const/high16 v4, 0x380000

    .line 153
    .line 154
    and-int/2addr v0, v4

    .line 155
    const/4 v4, 0x0

    .line 156
    const/4 v10, 0x1

    .line 157
    if-ne v0, v9, :cond_9

    .line 158
    .line 159
    move v0, v10

    .line 160
    goto :goto_8

    .line 161
    :cond_9
    move v0, v4

    .line 162
    :goto_8
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    if-nez v0, :cond_a

    .line 167
    .line 168
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 169
    .line 170
    if-ne v9, v0, :cond_b

    .line 171
    .line 172
    :cond_a
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/controls/f;

    .line 173
    .line 174
    const/4 v0, 0x1

    .line 175
    invoke-direct {v9, v0, v7}, Lcom/apple/mediaservices/amsuikit/pageview/controls/f;-><init>(ILoi/a;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v13, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_b
    move-object/from16 v18, v9

    .line 182
    .line 183
    check-cast v18, Loi/a;

    .line 184
    .line 185
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 186
    .line 187
    .line 188
    const/16 v16, 0x0

    .line 189
    .line 190
    const/16 v17, 0x0

    .line 191
    .line 192
    const/4 v15, 0x0

    .line 193
    const/16 v19, 0xf

    .line 194
    .line 195
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    move-object/from16 v17, v14

    .line 200
    .line 201
    const-string v4, "concert_set_list_card"

    .line 202
    .line 203
    invoke-static {v0, v4, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v16

    .line 207
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 208
    .line 209
    invoke-virtual {v13, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Lbc/f;

    .line 214
    .line 215
    iget-object v0, v0, Lbc/f;->j:La0/g;

    .line 216
    .line 217
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 218
    .line 219
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    check-cast v9, Lbc/a;

    .line 224
    .line 225
    iget-wide v11, v9, Lbc/a;->a0:J

    .line 226
    .line 227
    const/16 v15, 0xe

    .line 228
    .line 229
    move v14, v10

    .line 230
    move-wide v9, v11

    .line 231
    const-wide/16 v11, 0x0

    .line 232
    .line 233
    move/from16 v18, v14

    .line 234
    .line 235
    const/4 v14, 0x0

    .line 236
    move/from16 v7, v18

    .line 237
    .line 238
    invoke-static/range {v9 .. v15}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 239
    .line 240
    .line 241
    move-result-object v10

    .line 242
    const v9, 0x7f070610

    .line 243
    .line 244
    .line 245
    invoke-static {v13, v9}, LE1/M;->f(Lz0/n;I)F

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    check-cast v4, Lbc/a;

    .line 254
    .line 255
    iget-wide v11, v4, Lbc/a;->P:J

    .line 256
    .line 257
    invoke-static {v11, v12, v9}, LBd/c;->b(JF)LK/M;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    move-object v9, v0

    .line 262
    new-instance v0, Lk8/b2;

    .line 263
    .line 264
    move-object v4, v8

    .line 265
    invoke-direct/range {v0 .. v6}, Lk8/b2;-><init>(Ljava/lang/String;LV0/y;ILoi/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    const v1, -0x35e8b25c    # -2478953.0f

    .line 269
    .line 270
    .line 271
    invoke-static {v1, v7, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    move-object/from16 v8, v16

    .line 276
    .line 277
    const/16 v16, 0x8

    .line 278
    .line 279
    const/4 v11, 0x0

    .line 280
    const/high16 v15, 0x30000

    .line 281
    .line 282
    move-object v14, v13

    .line 283
    move-object v13, v0

    .line 284
    invoke-static/range {v8 .. v16}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 285
    .line 286
    .line 287
    move-object v13, v14

    .line 288
    move-object/from16 v1, v17

    .line 289
    .line 290
    :goto_9
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    if-eqz v10, :cond_c

    .line 295
    .line 296
    new-instance v0, Lk8/a2;

    .line 297
    .line 298
    move-object/from16 v2, p1

    .line 299
    .line 300
    move-object/from16 v3, p2

    .line 301
    .line 302
    move/from16 v4, p3

    .line 303
    .line 304
    move-object/from16 v5, p4

    .line 305
    .line 306
    move-object/from16 v6, p5

    .line 307
    .line 308
    move-object/from16 v7, p6

    .line 309
    .line 310
    move-object/from16 v8, p7

    .line 311
    .line 312
    move/from16 v9, p9

    .line 313
    .line 314
    invoke-direct/range {v0 .. v9}, Lk8/a2;-><init>(LO0/i;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;Loi/a;Loi/a;I)V

    .line 315
    .line 316
    .line 317
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 318
    .line 319
    :cond_c
    return-void
.end method
