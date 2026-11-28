.class public final LSb/N4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLjava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v0, p5

    .line 10
    .line 11
    move/from16 v4, p7

    .line 12
    .line 13
    const-string v6, "title"

    .line 14
    .line 15
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v6, "onValueChange"

    .line 19
    .line 20
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v6, 0x2574c7b0

    .line 24
    .line 25
    .line 26
    move-object/from16 v7, p6

    .line 27
    .line 28
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v13

    .line 32
    and-int/lit8 v6, v4, 0x6

    .line 33
    .line 34
    if-nez v6, :cond_1

    .line 35
    .line 36
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_0

    .line 41
    .line 42
    const/4 v6, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v6, 0x2

    .line 45
    :goto_0
    or-int/2addr v6, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v6, v4

    .line 48
    :goto_1
    and-int/lit8 v7, v4, 0x30

    .line 49
    .line 50
    const/16 v8, 0x20

    .line 51
    .line 52
    if-nez v7, :cond_3

    .line 53
    .line 54
    invoke-virtual {v13, v2}, Lz0/q;->c(Z)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_2

    .line 59
    .line 60
    move v7, v8

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v7, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v6, v7

    .line 65
    :cond_3
    and-int/lit16 v7, v4, 0x180

    .line 66
    .line 67
    if-nez v7, :cond_5

    .line 68
    .line 69
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    const/16 v7, 0x100

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    const/16 v7, 0x80

    .line 79
    .line 80
    :goto_3
    or-int/2addr v6, v7

    .line 81
    :cond_5
    and-int/lit16 v7, v4, 0xc00

    .line 82
    .line 83
    if-nez v7, :cond_7

    .line 84
    .line 85
    move-object/from16 v7, p3

    .line 86
    .line 87
    invoke-virtual {v13, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-eqz v9, :cond_6

    .line 92
    .line 93
    const/16 v9, 0x800

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_6
    const/16 v9, 0x400

    .line 97
    .line 98
    :goto_4
    or-int/2addr v6, v9

    .line 99
    goto :goto_5

    .line 100
    :cond_7
    move-object/from16 v7, p3

    .line 101
    .line 102
    :goto_5
    and-int/lit16 v9, v4, 0x6000

    .line 103
    .line 104
    if-nez v9, :cond_9

    .line 105
    .line 106
    invoke-virtual {v13, v5}, Lz0/q;->c(Z)Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_8

    .line 111
    .line 112
    const/16 v9, 0x4000

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_8
    const/16 v9, 0x2000

    .line 116
    .line 117
    :goto_6
    or-int/2addr v6, v9

    .line 118
    :cond_9
    const/high16 v9, 0x30000

    .line 119
    .line 120
    and-int/2addr v9, v4

    .line 121
    const/high16 v10, 0x20000

    .line 122
    .line 123
    if-nez v9, :cond_b

    .line 124
    .line 125
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_a

    .line 130
    .line 131
    move v9, v10

    .line 132
    goto :goto_7

    .line 133
    :cond_a
    const/high16 v9, 0x10000

    .line 134
    .line 135
    :goto_7
    or-int/2addr v6, v9

    .line 136
    :cond_b
    const v9, 0x12493

    .line 137
    .line 138
    .line 139
    and-int/2addr v9, v6

    .line 140
    const v11, 0x12492

    .line 141
    .line 142
    .line 143
    if-ne v9, v11, :cond_d

    .line 144
    .line 145
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    if-nez v9, :cond_c

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_c
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_d

    .line 156
    .line 157
    :cond_d
    :goto_8
    const/4 v9, 0x0

    .line 158
    if-eqz v2, :cond_e

    .line 159
    .line 160
    const v11, 0x22e065f6

    .line 161
    .line 162
    .line 163
    const v12, 0x7f14038e

    .line 164
    .line 165
    .line 166
    :goto_9
    invoke-static {v13, v11, v12, v13, v9}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    goto :goto_a

    .line 171
    :cond_e
    const v11, 0x22e1ca95

    .line 172
    .line 173
    .line 174
    const v12, 0x7f14038d

    .line 175
    .line 176
    .line 177
    goto :goto_9

    .line 178
    :goto_a
    const v12, -0x7abeabeb

    .line 179
    .line 180
    .line 181
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 193
    .line 194
    if-nez v12, :cond_f

    .line 195
    .line 196
    if-ne v14, v15, :cond_10

    .line 197
    .line 198
    :cond_f
    new-instance v14, LSb/J4;

    .line 199
    .line 200
    const/4 v12, 0x0

    .line 201
    invoke-direct {v14, v11, v12}, LSb/J4;-><init>(Ljava/lang/Object;I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v13, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_10
    check-cast v14, Loi/l;

    .line 208
    .line 209
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 210
    .line 211
    .line 212
    invoke-static {v1, v9, v14}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    const v12, -0x7abe9dd1

    .line 217
    .line 218
    .line 219
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 220
    .line 221
    .line 222
    const/high16 v12, 0x70000

    .line 223
    .line 224
    and-int/2addr v12, v6

    .line 225
    const/4 v14, 0x1

    .line 226
    if-ne v12, v10, :cond_11

    .line 227
    .line 228
    move v10, v14

    .line 229
    goto :goto_b

    .line 230
    :cond_11
    move v10, v9

    .line 231
    :goto_b
    and-int/lit8 v12, v6, 0x70

    .line 232
    .line 233
    if-ne v12, v8, :cond_12

    .line 234
    .line 235
    move v8, v14

    .line 236
    goto :goto_c

    .line 237
    :cond_12
    move v8, v9

    .line 238
    :goto_c
    or-int/2addr v8, v10

    .line 239
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v10

    .line 243
    if-nez v8, :cond_13

    .line 244
    .line 245
    if-ne v10, v15, :cond_14

    .line 246
    .line 247
    :cond_13
    new-instance v10, LSb/K4;

    .line 248
    .line 249
    invoke-direct {v10, v0, v2}, LSb/K4;-><init>(Loi/l;Z)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_14
    check-cast v10, Loi/a;

    .line 256
    .line 257
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 258
    .line 259
    .line 260
    new-instance v8, LSb/M4;

    .line 261
    .line 262
    invoke-direct {v8, v0, v2, v5}, LSb/M4;-><init>(Loi/l;ZZ)V

    .line 263
    .line 264
    .line 265
    const v9, -0x5011d2b3

    .line 266
    .line 267
    .line 268
    invoke-static {v9, v14, v8, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 269
    .line 270
    .line 271
    move-result-object v12

    .line 272
    shr-int/lit8 v6, v6, 0x3

    .line 273
    .line 274
    and-int/lit8 v8, v6, 0x70

    .line 275
    .line 276
    const/high16 v9, 0x30000000

    .line 277
    .line 278
    or-int/2addr v8, v9

    .line 279
    and-int/lit16 v9, v6, 0x380

    .line 280
    .line 281
    or-int/2addr v8, v9

    .line 282
    and-int/lit16 v6, v6, 0x1c00

    .line 283
    .line 284
    or-int v14, v8, v6

    .line 285
    .line 286
    const/4 v9, 0x0

    .line 287
    move-object v3, v11

    .line 288
    const/4 v11, 0x0

    .line 289
    const/4 v7, 0x0

    .line 290
    const/4 v8, 0x0

    .line 291
    const/16 v15, 0x170

    .line 292
    .line 293
    move-object/from16 v4, p2

    .line 294
    .line 295
    move v6, v5

    .line 296
    move-object/from16 v5, p3

    .line 297
    .line 298
    invoke-static/range {v3 .. v15}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 299
    .line 300
    .line 301
    :goto_d
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 302
    .line 303
    .line 304
    move-result-object v8

    .line 305
    if-eqz v8, :cond_15

    .line 306
    .line 307
    new-instance v0, LSb/L4;

    .line 308
    .line 309
    move-object/from16 v3, p2

    .line 310
    .line 311
    move-object/from16 v4, p3

    .line 312
    .line 313
    move/from16 v5, p4

    .line 314
    .line 315
    move-object/from16 v6, p5

    .line 316
    .line 317
    move/from16 v7, p7

    .line 318
    .line 319
    invoke-direct/range {v0 .. v7}, LSb/L4;-><init>(LO0/i;ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 320
    .line 321
    .line 322
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 323
    .line 324
    :cond_15
    return-void
.end method
