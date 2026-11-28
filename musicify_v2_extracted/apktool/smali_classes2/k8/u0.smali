.class public final Lk8/u0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;ZLoi/a;LO0/i;Lz0/n;II)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    const-string v2, "label"

    .line 9
    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "onClick"

    .line 14
    .line 15
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v2, -0x49742ce2    # -4.1671E-6f

    .line 19
    .line 20
    .line 21
    move-object/from16 v4, p4

    .line 22
    .line 23
    invoke-interface {v4, v2}, Lz0/n;->i(I)Lz0/q;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    and-int/lit8 v4, v5, 0x6

    .line 28
    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v4, 0x2

    .line 40
    :goto_0
    or-int/2addr v4, v5

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v4, v5

    .line 43
    :goto_1
    and-int/lit8 v6, v5, 0x30

    .line 44
    .line 45
    if-nez v6, :cond_3

    .line 46
    .line 47
    move/from16 v6, p1

    .line 48
    .line 49
    invoke-virtual {v2, v6}, Lz0/q;->c(Z)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    const/16 v7, 0x20

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v7, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v4, v7

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    move/from16 v6, p1

    .line 63
    .line 64
    :goto_3
    and-int/lit16 v7, v5, 0x180

    .line 65
    .line 66
    if-nez v7, :cond_5

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_4

    .line 73
    .line 74
    const/16 v7, 0x100

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v7, 0x80

    .line 78
    .line 79
    :goto_4
    or-int/2addr v4, v7

    .line 80
    :cond_5
    and-int/lit8 v7, p6, 0x8

    .line 81
    .line 82
    if-eqz v7, :cond_7

    .line 83
    .line 84
    or-int/lit16 v4, v4, 0xc00

    .line 85
    .line 86
    :cond_6
    move-object/from16 v9, p3

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :cond_7
    and-int/lit16 v9, v5, 0xc00

    .line 90
    .line 91
    if-nez v9, :cond_6

    .line 92
    .line 93
    move-object/from16 v9, p3

    .line 94
    .line 95
    invoke-virtual {v2, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_8

    .line 100
    .line 101
    const/16 v10, 0x800

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_8
    const/16 v10, 0x400

    .line 105
    .line 106
    :goto_5
    or-int/2addr v4, v10

    .line 107
    :goto_6
    and-int/lit16 v10, v4, 0x493

    .line 108
    .line 109
    const/16 v11, 0x492

    .line 110
    .line 111
    if-ne v10, v11, :cond_a

    .line 112
    .line 113
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-nez v10, :cond_9

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_9
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 121
    .line 122
    .line 123
    move-object/from16 v16, v2

    .line 124
    .line 125
    move-object v4, v9

    .line 126
    goto/16 :goto_9

    .line 127
    .line 128
    :cond_a
    :goto_7
    if-eqz v7, :cond_b

    .line 129
    .line 130
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 131
    .line 132
    move-object v9, v7

    .line 133
    :cond_b
    sget v7, Lw0/G1;->a:F

    .line 134
    .line 135
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 136
    .line 137
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    check-cast v10, Lbc/a;

    .line 142
    .line 143
    iget-wide v10, v10, Lbc/a;->J:J

    .line 144
    .line 145
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    check-cast v12, Lbc/a;

    .line 150
    .line 151
    iget-wide v12, v12, Lbc/a;->J:J

    .line 152
    .line 153
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    check-cast v14, Lbc/a;

    .line 158
    .line 159
    iget-wide v14, v14, Lbc/a;->y:J

    .line 160
    .line 161
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v16

    .line 165
    move-object/from16 v8, v16

    .line 166
    .line 167
    check-cast v8, Lbc/a;

    .line 168
    .line 169
    iget-wide v0, v8, Lbc/a;->z:J

    .line 170
    .line 171
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Lbc/a;

    .line 176
    .line 177
    iget-wide v7, v7, Lbc/a;->l:J

    .line 178
    .line 179
    const/16 v19, 0x97c

    .line 180
    .line 181
    move-wide/from16 v16, v10

    .line 182
    .line 183
    const-wide/16 v10, 0x0

    .line 184
    .line 185
    move-wide/from16 v20, v14

    .line 186
    .line 187
    move-wide v14, v7

    .line 188
    move-wide/from16 v6, v20

    .line 189
    .line 190
    move-object/from16 v18, v2

    .line 191
    .line 192
    move-wide/from16 v20, v0

    .line 193
    .line 194
    move-object v1, v9

    .line 195
    move-wide/from16 v8, v20

    .line 196
    .line 197
    const/16 v0, 0x100

    .line 198
    .line 199
    invoke-static/range {v6 .. v19}, Lw0/G1;->a(JJJJJJLz0/n;I)Lw0/V3;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    sget-object v6, LRb/n;->f:Lz0/E1;

    .line 204
    .line 205
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    check-cast v6, Lbc/f;

    .line 210
    .line 211
    iget-object v12, v6, Lbc/f;->k:La0/g;

    .line 212
    .line 213
    const-string v6, "concert_hub_filter_bottom_sheet_chip"

    .line 214
    .line 215
    invoke-static {v1, v6, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    const v6, -0x72f8c075

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2, v6}, Lz0/q;->P(I)V

    .line 223
    .line 224
    .line 225
    and-int/lit16 v6, v4, 0x380

    .line 226
    .line 227
    const/4 v7, 0x0

    .line 228
    const/4 v8, 0x1

    .line 229
    if-ne v6, v0, :cond_c

    .line 230
    .line 231
    move v0, v8

    .line 232
    goto :goto_8

    .line 233
    :cond_c
    move v0, v7

    .line 234
    :goto_8
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    if-nez v0, :cond_d

    .line 239
    .line 240
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 241
    .line 242
    if-ne v6, v0, :cond_e

    .line 243
    .line 244
    :cond_d
    new-instance v6, LF7/b;

    .line 245
    .line 246
    const/4 v0, 0x6

    .line 247
    invoke-direct {v6, v3, v0}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_e
    check-cast v6, Loi/a;

    .line 254
    .line 255
    invoke-virtual {v2, v7}, Lz0/q;->Y(Z)V

    .line 256
    .line 257
    .line 258
    new-instance v0, Lk8/u0$a;

    .line 259
    .line 260
    move-object/from16 v7, p0

    .line 261
    .line 262
    invoke-direct {v0, v7}, Lk8/u0$a;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    const v10, 0x1f2c6111

    .line 266
    .line 267
    .line 268
    invoke-static {v10, v8, v0, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    shr-int/lit8 v0, v4, 0x3

    .line 273
    .line 274
    and-int/lit8 v0, v0, 0xe

    .line 275
    .line 276
    or-int/lit16 v0, v0, 0x180

    .line 277
    .line 278
    const/4 v14, 0x0

    .line 279
    const/4 v15, 0x0

    .line 280
    const/4 v10, 0x0

    .line 281
    const/4 v11, 0x0

    .line 282
    const/16 v18, 0xe70

    .line 283
    .line 284
    move/from16 v17, v0

    .line 285
    .line 286
    move-object/from16 v16, v2

    .line 287
    .line 288
    move-object v7, v6

    .line 289
    move/from16 v6, p1

    .line 290
    .line 291
    invoke-static/range {v6 .. v18}, Lw0/l0;->b(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;Lz0/n;II)V

    .line 292
    .line 293
    .line 294
    move-object v4, v1

    .line 295
    :goto_9
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 296
    .line 297
    .line 298
    move-result-object v7

    .line 299
    if-eqz v7, :cond_f

    .line 300
    .line 301
    new-instance v0, Lk8/t0;

    .line 302
    .line 303
    move-object/from16 v1, p0

    .line 304
    .line 305
    move/from16 v2, p1

    .line 306
    .line 307
    move/from16 v6, p6

    .line 308
    .line 309
    invoke-direct/range {v0 .. v6}, Lk8/t0;-><init>(Ljava/lang/String;ZLoi/a;LO0/i;II)V

    .line 310
    .line 311
    .line 312
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 313
    .line 314
    :cond_f
    return-void
.end method
