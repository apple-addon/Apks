.class public final Lcom/apple/android/music/ui/modal/p1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILoi/a;Loi/l;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    move-object/from16 v0, p6

    .line 10
    .line 11
    const-string v3, "onDismissRequest"

    .line 12
    .line 13
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "onConfirm"

    .line 17
    .line 18
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v3, -0x626bfd22

    .line 22
    .line 23
    .line 24
    move-object/from16 v6, p7

    .line 25
    .line 26
    invoke-interface {v6, v3}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v11

    .line 30
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int v3, p8, v3

    .line 40
    .line 41
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    const/16 v6, 0x20

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/16 v6, 0x10

    .line 51
    .line 52
    :goto_1
    or-int/2addr v3, v6

    .line 53
    move-object/from16 v14, p2

    .line 54
    .line 55
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    const/16 v7, 0x100

    .line 60
    .line 61
    if-eqz v6, :cond_2

    .line 62
    .line 63
    move v6, v7

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v6, 0x80

    .line 66
    .line 67
    :goto_2
    or-int/2addr v3, v6

    .line 68
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_3

    .line 73
    .line 74
    const/16 v6, 0x800

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    const/16 v6, 0x400

    .line 78
    .line 79
    :goto_3
    or-int/2addr v3, v6

    .line 80
    const v6, 0x1b6000

    .line 81
    .line 82
    .line 83
    or-int/2addr v3, v6

    .line 84
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_4

    .line 89
    .line 90
    const/high16 v6, 0x800000

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    const/high16 v6, 0x400000

    .line 94
    .line 95
    :goto_4
    or-int/2addr v3, v6

    .line 96
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    const/high16 v6, 0x4000000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_5
    const/high16 v6, 0x2000000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v3, v6

    .line 108
    const v6, 0x2492493

    .line 109
    .line 110
    .line 111
    and-int/2addr v6, v3

    .line 112
    const v8, 0x2492492

    .line 113
    .line 114
    .line 115
    if-ne v6, v8, :cond_7

    .line 116
    .line 117
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_6

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 125
    .line 126
    .line 127
    move/from16 v5, p4

    .line 128
    .line 129
    goto/16 :goto_8

    .line 130
    .line 131
    :cond_7
    :goto_6
    const v6, -0x43a5d696

    .line 132
    .line 133
    .line 134
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    and-int/lit16 v6, v3, 0x380

    .line 138
    .line 139
    const/4 v8, 0x0

    .line 140
    const/4 v15, 0x1

    .line 141
    if-ne v6, v7, :cond_8

    .line 142
    .line 143
    move v6, v15

    .line 144
    goto :goto_7

    .line 145
    :cond_8
    move v6, v8

    .line 146
    :goto_7
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    if-nez v6, :cond_9

    .line 151
    .line 152
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 153
    .line 154
    if-ne v7, v6, :cond_a

    .line 155
    .line 156
    :cond_9
    invoke-static {v14}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_a
    check-cast v7, Lz0/t0;

    .line 164
    .line 165
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 166
    .line 167
    .line 168
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 169
    .line 170
    const v8, 0x3f666666    # 0.9f

    .line 171
    .line 172
    .line 173
    invoke-static {v6, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    sget-object v8, LRb/n;->f:Lz0/E1;

    .line 178
    .line 179
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    check-cast v9, Lbc/f;

    .line 184
    .line 185
    iget-object v9, v9, Lbc/f;->j:La0/g;

    .line 186
    .line 187
    invoke-static {v6, v9}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    sget-wide v9, LV0/y;->h:J

    .line 192
    .line 193
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    check-cast v8, Lbc/f;

    .line 198
    .line 199
    iget-object v8, v8, Lbc/f;->j:La0/g;

    .line 200
    .line 201
    invoke-static {v6, v9, v10, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    new-instance v8, Lcom/apple/android/music/ui/modal/l1;

    .line 206
    .line 207
    const/4 v9, 0x0

    .line 208
    invoke-direct {v8, v0, v9, v7}, Lcom/apple/android/music/ui/modal/l1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    const v9, 0x6b7b1f06

    .line 212
    .line 213
    .line 214
    invoke-static {v9, v15, v8, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    new-instance v9, Lcom/apple/android/music/social/fragments/f;

    .line 219
    .line 220
    const/4 v10, 0x1

    .line 221
    invoke-direct {v9, v10, v5}, Lcom/apple/android/music/social/fragments/f;-><init>(ILoi/a;)V

    .line 222
    .line 223
    .line 224
    const v10, -0x39b21b3c

    .line 225
    .line 226
    .line 227
    invoke-static {v10, v15, v9, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    new-instance v10, Lcom/apple/android/music/ui/modal/x;

    .line 232
    .line 233
    const/4 v12, 0x1

    .line 234
    invoke-direct {v10, v1, v12}, Lcom/apple/android/music/ui/modal/x;-><init>(Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    const v12, -0xc48b85d

    .line 238
    .line 239
    .line 240
    invoke-static {v12, v15, v10, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    new-instance v12, Lcom/apple/android/music/ui/modal/o1;

    .line 245
    .line 246
    invoke-direct {v12, v2, v4, v7}, Lcom/apple/android/music/ui/modal/o1;-><init>(Ljava/lang/String;Ljava/lang/String;Lz0/t0;)V

    .line 247
    .line 248
    .line 249
    const v7, 0x2120aa82

    .line 250
    .line 251
    .line 252
    invoke-static {v7, v15, v12, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    shr-int/lit8 v3, v3, 0x15

    .line 257
    .line 258
    and-int/lit8 v3, v3, 0xe

    .line 259
    .line 260
    const v12, 0x36c30

    .line 261
    .line 262
    .line 263
    or-int/2addr v12, v3

    .line 264
    const/4 v13, 0x0

    .line 265
    move-object/from16 v16, v7

    .line 266
    .line 267
    move-object v7, v6

    .line 268
    move-object v6, v8

    .line 269
    move-object v8, v9

    .line 270
    move-object v9, v10

    .line 271
    move-object/from16 v10, v16

    .line 272
    .line 273
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 274
    .line 275
    .line 276
    move v5, v15

    .line 277
    :goto_8
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    if-eqz v9, :cond_b

    .line 282
    .line 283
    new-instance v0, Lcom/apple/android/music/ui/modal/j1;

    .line 284
    .line 285
    move-object/from16 v6, p5

    .line 286
    .line 287
    move-object/from16 v7, p6

    .line 288
    .line 289
    move/from16 v8, p8

    .line 290
    .line 291
    move-object v3, v14

    .line 292
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/j1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILoi/a;Loi/l;I)V

    .line 293
    .line 294
    .line 295
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 296
    .line 297
    :cond_b
    return-void
.end method
