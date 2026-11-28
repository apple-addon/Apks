.class public final LSb/l1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZJLoi/a;LO0/i$a;ZLS/T0;LH0/h;Lz0/n;I)V
    .locals 24

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const-string v3, "onClick"

    .line 7
    .line 8
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v3, 0x6a7aefaa

    .line 12
    .line 13
    .line 14
    move-object/from16 v4, p8

    .line 15
    .line 16
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v12

    .line 20
    invoke-virtual {v12, v1}, Lz0/q;->c(Z)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int v3, p9, v3

    .line 30
    .line 31
    move-wide/from16 v5, p1

    .line 32
    .line 33
    invoke-virtual {v12, v5, v6}, Lz0/q;->f(J)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    const/16 v4, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v3, v4

    .line 45
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    const/16 v4, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v4, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v3, v4

    .line 57
    const v4, 0x36c00

    .line 58
    .line 59
    .line 60
    or-int/2addr v3, v4

    .line 61
    move-object/from16 v10, p6

    .line 62
    .line 63
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    const/high16 v4, 0x100000

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    const/high16 v4, 0x80000

    .line 73
    .line 74
    :goto_3
    or-int/2addr v3, v4

    .line 75
    const/high16 v4, 0xc00000

    .line 76
    .line 77
    or-int/2addr v3, v4

    .line 78
    const v4, 0x2492493

    .line 79
    .line 80
    .line 81
    and-int/2addr v4, v3

    .line 82
    const v7, 0x2492492

    .line 83
    .line 84
    .line 85
    if-ne v4, v7, :cond_5

    .line 86
    .line 87
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-nez v4, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    move-object/from16 v5, p4

    .line 98
    .line 99
    move/from16 v6, p5

    .line 100
    .line 101
    goto/16 :goto_e

    .line 102
    .line 103
    :cond_5
    :goto_4
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 104
    .line 105
    .line 106
    and-int/lit8 v4, p9, 0x1

    .line 107
    .line 108
    if-eqz v4, :cond_7

    .line 109
    .line 110
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_6

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_6
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    move-object/from16 v0, p4

    .line 121
    .line 122
    move/from16 v11, p5

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_7
    :goto_5
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 126
    .line 127
    move v11, v0

    .line 128
    move-object v0, v4

    .line 129
    :goto_6
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 130
    .line 131
    .line 132
    const/4 v13, 0x0

    .line 133
    if-eqz v1, :cond_8

    .line 134
    .line 135
    const v4, 0xb24406b

    .line 136
    .line 137
    .line 138
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 139
    .line 140
    .line 141
    sget-object v4, Lw0/C;->a:LS/T0;

    .line 142
    .line 143
    sget-object v4, Ly0/h;->b:Ly0/J;

    .line 144
    .line 145
    invoke-static {v4, v12}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 150
    .line 151
    .line 152
    :goto_7
    move-object v14, v4

    .line 153
    goto :goto_8

    .line 154
    :cond_8
    const v4, 0xb252b76

    .line 155
    .line 156
    .line 157
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 158
    .line 159
    .line 160
    sget-object v4, Lw0/C;->a:LS/T0;

    .line 161
    .line 162
    sget-object v4, Ly0/h;->b:Ly0/J;

    .line 163
    .line 164
    invoke-static {v4, v12}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 169
    .line 170
    .line 171
    goto :goto_7

    .line 172
    :goto_8
    if-eqz v1, :cond_a

    .line 173
    .line 174
    const v4, 0xb26647d

    .line 175
    .line 176
    .line 177
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 181
    .line 182
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    check-cast v4, Lw0/o0;

    .line 187
    .line 188
    iget-object v7, v4, Lw0/o0;->X:Lw0/B;

    .line 189
    .line 190
    if-nez v7, :cond_9

    .line 191
    .line 192
    new-instance v15, Lw0/B;

    .line 193
    .line 194
    sget-object v7, Ly0/u;->a:Ly0/m;

    .line 195
    .line 196
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 197
    .line 198
    .line 199
    move-result-wide v16

    .line 200
    sget-object v7, Ly0/u;->g:Ly0/m;

    .line 201
    .line 202
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 203
    .line 204
    .line 205
    move-result-wide v18

    .line 206
    sget-object v7, Ly0/u;->c:Ly0/m;

    .line 207
    .line 208
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 209
    .line 210
    .line 211
    move-result-wide v7

    .line 212
    const v9, 0x3df5c28f    # 0.12f

    .line 213
    .line 214
    .line 215
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 216
    .line 217
    .line 218
    move-result-wide v20

    .line 219
    sget-object v7, Ly0/u;->d:Ly0/m;

    .line 220
    .line 221
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 222
    .line 223
    .line 224
    move-result-wide v7

    .line 225
    const v9, 0x3ec28f5c    # 0.38f

    .line 226
    .line 227
    .line 228
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 229
    .line 230
    .line 231
    move-result-wide v22

    .line 232
    invoke-direct/range {v15 .. v23}, Lw0/B;-><init>(JJJJ)V

    .line 233
    .line 234
    .line 235
    iput-object v15, v4, Lw0/o0;->X:Lw0/B;

    .line 236
    .line 237
    move-object v4, v15

    .line 238
    goto :goto_9

    .line 239
    :cond_9
    move-object v4, v7

    .line 240
    :goto_9
    const/16 v9, 0xe

    .line 241
    .line 242
    const-wide/16 v7, 0x0

    .line 243
    .line 244
    invoke-static/range {v4 .. v9}, Lw0/B;->b(Lw0/B;JJI)Lw0/B;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    :goto_a
    move-object v6, v4

    .line 252
    goto :goto_b

    .line 253
    :cond_a
    const v4, 0xb27fdc9

    .line 254
    .line 255
    .line 256
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 257
    .line 258
    .line 259
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 260
    .line 261
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    check-cast v4, Lw0/o0;

    .line 266
    .line 267
    invoke-static {v4}, Lw0/C;->d(Lw0/o0;)Lw0/B;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 272
    .line 273
    .line 274
    goto :goto_a

    .line 275
    :goto_b
    if-eqz v1, :cond_b

    .line 276
    .line 277
    const v4, 0xb296f1f

    .line 278
    .line 279
    .line 280
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 281
    .line 282
    .line 283
    sget v16, Ly0/u;->b:F

    .line 284
    .line 285
    sget v17, Ly0/u;->h:F

    .line 286
    .line 287
    sget v18, Ly0/u;->e:F

    .line 288
    .line 289
    sget v19, Ly0/u;->f:F

    .line 290
    .line 291
    int-to-float v4, v13

    .line 292
    new-instance v15, Lw0/F;

    .line 293
    .line 294
    move/from16 v20, v4

    .line 295
    .line 296
    invoke-direct/range {v15 .. v20}, Lw0/F;-><init>(FFFFF)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 300
    .line 301
    .line 302
    :goto_c
    move-object v7, v15

    .line 303
    goto :goto_d

    .line 304
    :cond_b
    const v4, 0xb2a88aa

    .line 305
    .line 306
    .line 307
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 308
    .line 309
    .line 310
    const/16 v4, 0x1f

    .line 311
    .line 312
    const/4 v5, 0x0

    .line 313
    invoke-static {v5, v4}, Lw0/C;->b(FI)Lw0/F;

    .line 314
    .line 315
    .line 316
    move-result-object v15

    .line 317
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    goto :goto_c

    .line 321
    :goto_d
    shr-int/lit8 v4, v3, 0x6

    .line 322
    .line 323
    and-int/lit16 v4, v4, 0x3fe

    .line 324
    .line 325
    shl-int/lit8 v3, v3, 0x3

    .line 326
    .line 327
    const/high16 v5, 0x180000

    .line 328
    .line 329
    or-int/2addr v4, v5

    .line 330
    const/high16 v5, 0x1c00000

    .line 331
    .line 332
    and-int/2addr v3, v5

    .line 333
    or-int/2addr v3, v4

    .line 334
    const/high16 v4, 0x36000000

    .line 335
    .line 336
    or-int v13, v3, v4

    .line 337
    .line 338
    move-object v5, v14

    .line 339
    const/4 v14, 0x0

    .line 340
    const/4 v8, 0x0

    .line 341
    const/4 v10, 0x0

    .line 342
    move-object/from16 v9, p6

    .line 343
    .line 344
    move-object v3, v0

    .line 345
    move v4, v11

    .line 346
    move-object/from16 v11, p7

    .line 347
    .line 348
    invoke-static/range {v2 .. v14}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 349
    .line 350
    .line 351
    move-object v5, v3

    .line 352
    move v6, v4

    .line 353
    :goto_e
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 354
    .line 355
    .line 356
    move-result-object v10

    .line 357
    if-eqz v10, :cond_c

    .line 358
    .line 359
    new-instance v0, LSb/k1;

    .line 360
    .line 361
    move-wide/from16 v2, p1

    .line 362
    .line 363
    move-object/from16 v4, p3

    .line 364
    .line 365
    move-object/from16 v7, p6

    .line 366
    .line 367
    move-object/from16 v8, p7

    .line 368
    .line 369
    move/from16 v9, p9

    .line 370
    .line 371
    invoke-direct/range {v0 .. v9}, LSb/k1;-><init>(ZJLoi/a;LO0/i$a;ZLS/T0;LH0/h;I)V

    .line 372
    .line 373
    .line 374
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 375
    .line 376
    :cond_c
    return-void
.end method
