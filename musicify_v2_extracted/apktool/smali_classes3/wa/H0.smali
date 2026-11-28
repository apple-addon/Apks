.class public final Lwa/H0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x73015c15

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v1, 0x6

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    const/4 v5, 0x4

    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    move v3, v5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v4

    .line 29
    :goto_0
    or-int/2addr v3, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v1

    .line 32
    :goto_1
    and-int/lit8 v3, v3, 0x3

    .line 33
    .line 34
    if-ne v3, v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    :goto_2
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget-wide v6, v2, Lz0/q;->T:J

    .line 56
    .line 57
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-static {v0, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 70
    .line 71
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 75
    .line 76
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 77
    .line 78
    .line 79
    iget-boolean v10, v2, Lz0/q;->S:Z

    .line 80
    .line 81
    if-eqz v10, :cond_4

    .line 82
    .line 83
    invoke-virtual {v2, v9}, Lz0/q;->H(Loi/a;)V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 88
    .line 89
    .line 90
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 91
    .line 92
    invoke-static {v3, v9, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 96
    .line 97
    invoke-static {v7, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 105
    .line 106
    invoke-static {v2, v3, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 107
    .line 108
    .line 109
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 110
    .line 111
    invoke-static {v2, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 112
    .line 113
    .line 114
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 115
    .line 116
    invoke-static {v8, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 125
    .line 126
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    check-cast v8, Lbc/a;

    .line 131
    .line 132
    iget-wide v8, v8, Lbc/a;->a:J

    .line 133
    .line 134
    const/high16 v10, 0x3f000000    # 0.5f

    .line 135
    .line 136
    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    .line 137
    .line 138
    .line 139
    move-result-wide v8

    .line 140
    new-instance v11, LV0/y;

    .line 141
    .line 142
    invoke-direct {v11, v8, v9}, LV0/y;-><init>(J)V

    .line 143
    .line 144
    .line 145
    new-instance v8, Lkotlin/Pair;

    .line 146
    .line 147
    invoke-direct {v8, v6, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const v6, 0x3e4ccccd    # 0.2f

    .line 151
    .line 152
    .line 153
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    check-cast v11, Lbc/a;

    .line 162
    .line 163
    iget-wide v11, v11, Lbc/a;->a:J

    .line 164
    .line 165
    const v13, 0x3dcccccd    # 0.1f

    .line 166
    .line 167
    .line 168
    invoke-static {v11, v12, v13}, LV0/y;->b(JF)J

    .line 169
    .line 170
    .line 171
    move-result-wide v11

    .line 172
    new-instance v13, LV0/y;

    .line 173
    .line 174
    invoke-direct {v13, v11, v12}, LV0/y;-><init>(J)V

    .line 175
    .line 176
    .line 177
    new-instance v11, Lkotlin/Pair;

    .line 178
    .line 179
    invoke-direct {v11, v9, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    const v9, 0x3e99999a    # 0.3f

    .line 183
    .line 184
    .line 185
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    sget-wide v12, LV0/y;->h:J

    .line 190
    .line 191
    new-instance v14, LV0/y;

    .line 192
    .line 193
    invoke-direct {v14, v12, v13}, LV0/y;-><init>(J)V

    .line 194
    .line 195
    .line 196
    new-instance v15, Lkotlin/Pair;

    .line 197
    .line 198
    invoke-direct {v15, v9, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    const/high16 v9, 0x3f800000    # 1.0f

    .line 202
    .line 203
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    move/from16 p1, v3

    .line 208
    .line 209
    new-instance v3, LV0/y;

    .line 210
    .line 211
    invoke-direct {v3, v12, v13}, LV0/y;-><init>(J)V

    .line 212
    .line 213
    .line 214
    new-instance v10, Lkotlin/Pair;

    .line 215
    .line 216
    invoke-direct {v10, v14, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    filled-new-array {v8, v11, v15, v10}, [Lkotlin/Pair;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 224
    .line 225
    invoke-static {v8, v9}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    move-object/from16 v16, v3

    .line 234
    .line 235
    check-cast v16, [Lkotlin/Pair;

    .line 236
    .line 237
    const-wide/16 v17, 0x0

    .line 238
    .line 239
    const-wide/16 v19, 0x0

    .line 240
    .line 241
    const/16 v21, 0xe

    .line 242
    .line 243
    invoke-static/range {v16 .. v21}, LV0/v$a;->d([Lkotlin/Pair;JJI)LV0/S;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    const/4 v11, 0x0

    .line 248
    const/4 v14, 0x6

    .line 249
    invoke-static {v10, v3, v11, v14}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-static {v3, v2, v4}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 254
    .line 255
    .line 256
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    new-instance v10, LV0/y;

    .line 261
    .line 262
    invoke-direct {v10, v12, v13}, LV0/y;-><init>(J)V

    .line 263
    .line 264
    .line 265
    new-instance v15, Lkotlin/Pair;

    .line 266
    .line 267
    invoke-direct {v15, v3, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    const v3, 0x3f19999a    # 0.6f

    .line 271
    .line 272
    .line 273
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    new-instance v10, LV0/y;

    .line 278
    .line 279
    invoke-direct {v10, v12, v13}, LV0/y;-><init>(J)V

    .line 280
    .line 281
    .line 282
    new-instance v12, Lkotlin/Pair;

    .line 283
    .line 284
    invoke-direct {v12, v3, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    const v3, 0x3f4ccccd    # 0.8f

    .line 288
    .line 289
    .line 290
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    check-cast v10, Lbc/a;

    .line 299
    .line 300
    iget-wide v4, v10, Lbc/a;->a:J

    .line 301
    .line 302
    invoke-static {v4, v5, v6}, LV0/y;->b(JF)J

    .line 303
    .line 304
    .line 305
    move-result-wide v4

    .line 306
    new-instance v6, LV0/y;

    .line 307
    .line 308
    invoke-direct {v6, v4, v5}, LV0/y;-><init>(J)V

    .line 309
    .line 310
    .line 311
    new-instance v4, Lkotlin/Pair;

    .line 312
    .line 313
    invoke-direct {v4, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    check-cast v5, Lbc/a;

    .line 325
    .line 326
    iget-wide v5, v5, Lbc/a;->a:J

    .line 327
    .line 328
    const/high16 v7, 0x3f000000    # 0.5f

    .line 329
    .line 330
    invoke-static {v5, v6, v7}, LV0/y;->b(JF)J

    .line 331
    .line 332
    .line 333
    move-result-wide v5

    .line 334
    new-instance v7, LV0/y;

    .line 335
    .line 336
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 337
    .line 338
    .line 339
    new-instance v5, Lkotlin/Pair;

    .line 340
    .line 341
    invoke-direct {v5, v3, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    filled-new-array {v15, v12, v4, v5}, [Lkotlin/Pair;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-static {v8, v9}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    const/4 v13, 0x4

    .line 353
    invoke-static {v3, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    check-cast v3, [Lkotlin/Pair;

    .line 358
    .line 359
    const/16 v5, 0xe

    .line 360
    .line 361
    move/from16 v6, p1

    .line 362
    .line 363
    invoke-static {v3, v6, v6, v5}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-static {v4, v3, v11, v14}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    const/4 v4, 0x0

    .line 372
    invoke-static {v3, v2, v4}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 373
    .line 374
    .line 375
    const/4 v3, 0x1

    .line 376
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    .line 377
    .line 378
    .line 379
    :goto_4
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    if-eqz v2, :cond_5

    .line 384
    .line 385
    new-instance v3, Lwa/G0;

    .line 386
    .line 387
    invoke-direct {v3, v0, v1}, Lwa/G0;-><init>(LO0/i;I)V

    .line 388
    .line 389
    .line 390
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 391
    .line 392
    :cond_5
    return-void
.end method
