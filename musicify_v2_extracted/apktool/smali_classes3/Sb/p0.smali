.class public final LSb/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LU/d;LSb/S0;ILO0/i;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p6

    .line 10
    .line 11
    const-string v0, "<this>"

    .line 12
    .line 13
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "dragDropState"

    .line 17
    .line 18
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x5480803d

    .line 22
    .line 23
    .line 24
    move-object/from16 v4, p5

    .line 25
    .line 26
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    and-int/lit8 v4, v6, 0x6

    .line 31
    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    const/4 v4, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v4, 0x2

    .line 43
    :goto_0
    or-int/2addr v4, v6

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v4, v6

    .line 46
    :goto_1
    and-int/lit8 v7, v6, 0x30

    .line 47
    .line 48
    if-nez v7, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_2

    .line 55
    .line 56
    const/16 v7, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v7, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v4, v7

    .line 62
    :cond_3
    and-int/lit16 v7, v6, 0x180

    .line 63
    .line 64
    if-nez v7, :cond_5

    .line 65
    .line 66
    invoke-virtual {v0, v3}, Lz0/q;->e(I)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    const/16 v7, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 v7, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v4, v7

    .line 78
    :cond_5
    or-int/lit16 v4, v4, 0xc00

    .line 79
    .line 80
    and-int/lit16 v7, v6, 0x6000

    .line 81
    .line 82
    if-nez v7, :cond_7

    .line 83
    .line 84
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_6

    .line 89
    .line 90
    const/16 v7, 0x4000

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/16 v7, 0x2000

    .line 94
    .line 95
    :goto_4
    or-int/2addr v4, v7

    .line 96
    :cond_7
    and-int/lit16 v7, v4, 0x2493

    .line 97
    .line 98
    const/16 v8, 0x2492

    .line 99
    .line 100
    if-ne v7, v8, :cond_9

    .line 101
    .line 102
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-nez v7, :cond_8

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_8
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 110
    .line 111
    .line 112
    move-object/from16 v4, p3

    .line 113
    .line 114
    goto/16 :goto_b

    .line 115
    .line 116
    :cond_9
    :goto_5
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 117
    .line 118
    invoke-virtual {v2}, LSb/S0;->a()Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    const/4 v9, 0x1

    .line 123
    const/4 v10, 0x0

    .line 124
    if-nez v8, :cond_a

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-ne v3, v8, :cond_b

    .line 132
    .line 133
    move v8, v9

    .line 134
    goto :goto_7

    .line 135
    :cond_b
    :goto_6
    move v8, v10

    .line 136
    :goto_7
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-eqz v8, :cond_e

    .line 139
    .line 140
    const v12, -0x158e20ef

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-static {v7}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    const v13, 0x415e8cf5

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v14

    .line 164
    if-nez v13, :cond_c

    .line 165
    .line 166
    if-ne v14, v11, :cond_d

    .line 167
    .line 168
    :cond_c
    new-instance v14, LSb/j0;

    .line 169
    .line 170
    const/4 v11, 0x0

    .line 171
    invoke-direct {v14, v2, v11}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_d
    check-cast v14, Loi/l;

    .line 178
    .line 179
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 180
    .line 181
    .line 182
    invoke-static {v12, v14}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 183
    .line 184
    .line 185
    move-result-object v11

    .line 186
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 187
    .line 188
    .line 189
    goto :goto_9

    .line 190
    :cond_e
    iget-object v12, v2, LSb/S0;->j:Lz0/C0;

    .line 191
    .line 192
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    check-cast v12, Ljava/lang/Integer;

    .line 197
    .line 198
    if-nez v12, :cond_f

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_f
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    if-ne v3, v12, :cond_12

    .line 206
    .line 207
    const v12, -0x158a7e35    # -7.419994E25f

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 211
    .line 212
    .line 213
    invoke-static {v7}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 214
    .line 215
    .line 216
    move-result-object v12

    .line 217
    const v13, 0x415eaafb

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v14

    .line 231
    if-nez v13, :cond_10

    .line 232
    .line 233
    if-ne v14, v11, :cond_11

    .line 234
    .line 235
    :cond_10
    new-instance v14, LSb/k0;

    .line 236
    .line 237
    const/4 v11, 0x0

    .line 238
    invoke-direct {v14, v2, v11}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_11
    check-cast v14, Loi/l;

    .line 245
    .line 246
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 247
    .line 248
    .line 249
    invoke-static {v12, v14}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 254
    .line 255
    .line 256
    goto :goto_9

    .line 257
    :cond_12
    :goto_8
    const v11, -0x1587aaea

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    invoke-static {v1, v7}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    :goto_9
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 271
    .line 272
    invoke-static {v12, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 273
    .line 274
    .line 275
    move-result-object v10

    .line 276
    iget-wide v12, v0, Lz0/q;->T:J

    .line 277
    .line 278
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 283
    .line 284
    .line 285
    move-result-object v13

    .line 286
    invoke-static {v11, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v11

    .line 290
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 291
    .line 292
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 296
    .line 297
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 298
    .line 299
    .line 300
    iget-boolean v15, v0, Lz0/q;->S:Z

    .line 301
    .line 302
    if-eqz v15, :cond_13

    .line 303
    .line 304
    invoke-virtual {v0, v14}, Lz0/q;->H(Loi/a;)V

    .line 305
    .line 306
    .line 307
    goto :goto_a

    .line 308
    :cond_13
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 309
    .line 310
    .line 311
    :goto_a
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 312
    .line 313
    invoke-static {v10, v14, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 314
    .line 315
    .line 316
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 317
    .line 318
    invoke-static {v13, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 326
    .line 327
    invoke-static {v0, v10, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 328
    .line 329
    .line 330
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 331
    .line 332
    invoke-static {v0, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 333
    .line 334
    .line 335
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 336
    .line 337
    invoke-static {v11, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    shr-int/lit8 v4, v4, 0x9

    .line 345
    .line 346
    and-int/lit8 v4, v4, 0x70

    .line 347
    .line 348
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    invoke-virtual {v5, v8, v0, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 356
    .line 357
    .line 358
    move-object v4, v7

    .line 359
    :goto_b
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    if-eqz v7, :cond_14

    .line 364
    .line 365
    new-instance v0, LSb/l0;

    .line 366
    .line 367
    invoke-direct/range {v0 .. v6}, LSb/l0;-><init>(LU/d;LSb/S0;ILO0/i;LH0/h;I)V

    .line 368
    .line 369
    .line 370
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 371
    .line 372
    :cond_14
    return-void
.end method
