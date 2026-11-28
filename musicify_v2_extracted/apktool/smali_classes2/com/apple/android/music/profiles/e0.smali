.class public final Lcom/apple/android/music/profiles/e0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Lcom/apple/android/music/profiles/d0;Lz1/c;Loi/a;Lz0/n;I)V
    .locals 40

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v13, p3

    .line 6
    .line 7
    const-string v0, "headerData"

    .line 8
    .line 9
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onEditorialNotesClick"

    .line 13
    .line 14
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x41d1165

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p4

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v14

    .line 26
    or-int/lit8 v0, p5, 0x6

    .line 27
    .line 28
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_0
    or-int/2addr v0, v1

    .line 40
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    const/16 v1, 0x100

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v1, 0x80

    .line 50
    .line 51
    :goto_1
    or-int/2addr v0, v1

    .line 52
    invoke-virtual {v14, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    const/16 v1, 0x800

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v1, 0x400

    .line 62
    .line 63
    :goto_2
    or-int/2addr v0, v1

    .line 64
    and-int/lit16 v1, v0, 0x493

    .line 65
    .line 66
    const/16 v4, 0x492

    .line 67
    .line 68
    if-ne v1, v4, :cond_4

    .line 69
    .line 70
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_3

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    move-object/from16 v1, p0

    .line 81
    .line 82
    goto/16 :goto_7

    .line 83
    .line 84
    :cond_4
    :goto_3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 85
    .line 86
    sget v4, Lcom/apple/android/music/profiles/f0;->a:F

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x1

    .line 90
    invoke-static {v1, v5, v4, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    sget-object v7, LS/e;->c:LS/e$l;

    .line 95
    .line 96
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 97
    .line 98
    const/4 v9, 0x0

    .line 99
    invoke-static {v7, v8, v14, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    iget-wide v10, v14, Lz0/q;->T:J

    .line 104
    .line 105
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    invoke-static {v4, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 118
    .line 119
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 123
    .line 124
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 125
    .line 126
    .line 127
    iget-boolean v12, v14, Lz0/q;->S:Z

    .line 128
    .line 129
    if-eqz v12, :cond_5

    .line 130
    .line 131
    invoke-virtual {v14, v11}, Lz0/q;->H(Loi/a;)V

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_5
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 136
    .line 137
    .line 138
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 139
    .line 140
    invoke-static {v7, v11, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 144
    .line 145
    invoke-static {v10, v7, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 153
    .line 154
    invoke-static {v14, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 155
    .line 156
    .line 157
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 158
    .line 159
    invoke-static {v14, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 160
    .line 161
    .line 162
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 163
    .line 164
    invoke-static {v4, v7, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    const v4, -0x18c735e0

    .line 168
    .line 169
    .line 170
    invoke-virtual {v14, v4}, Lz0/q;->P(I)V

    .line 171
    .line 172
    .line 173
    const/4 v4, 0x2

    .line 174
    iget-object v7, v2, Lcom/apple/android/music/profiles/d0;->b:Ljava/lang/String;

    .line 175
    .line 176
    if-nez v7, :cond_6

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_6
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 180
    .line 181
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    check-cast v8, Lbc/g;

    .line 186
    .line 187
    iget-object v8, v8, Lbc/g;->b:Lg8/a;

    .line 188
    .line 189
    invoke-virtual {v8, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 190
    .line 191
    .line 192
    move-result-object v34

    .line 193
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 194
    .line 195
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    check-cast v8, Lbc/a;

    .line 200
    .line 201
    iget-wide v10, v8, Lbc/a;->z:J

    .line 202
    .line 203
    const/high16 v8, 0x3f800000    # 1.0f

    .line 204
    .line 205
    invoke-static {v1, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    sget-object v12, LRb/n;->c:Lz0/E1;

    .line 210
    .line 211
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    check-cast v12, Lbc/l;

    .line 216
    .line 217
    iget v12, v12, Lbc/l;->b:F

    .line 218
    .line 219
    invoke-static {v8, v12, v5, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v15

    .line 223
    const/16 v33, 0x0

    .line 224
    .line 225
    const/16 v36, 0x0

    .line 226
    .line 227
    const-wide/16 v18, 0x0

    .line 228
    .line 229
    const/16 v20, 0x0

    .line 230
    .line 231
    const/16 v21, 0x0

    .line 232
    .line 233
    const/16 v22, 0x0

    .line 234
    .line 235
    const-wide/16 v23, 0x0

    .line 236
    .line 237
    const/16 v25, 0x0

    .line 238
    .line 239
    const/16 v26, 0x0

    .line 240
    .line 241
    const-wide/16 v27, 0x0

    .line 242
    .line 243
    const/16 v29, 0x0

    .line 244
    .line 245
    const/16 v30, 0x0

    .line 246
    .line 247
    const/16 v31, 0x0

    .line 248
    .line 249
    const/16 v32, 0x0

    .line 250
    .line 251
    const/16 v37, 0x0

    .line 252
    .line 253
    const v38, 0x1fff8

    .line 254
    .line 255
    .line 256
    move-wide/from16 v16, v10

    .line 257
    .line 258
    move-object/from16 v35, v14

    .line 259
    .line 260
    move-object v14, v7

    .line 261
    invoke-static/range {v14 .. v38}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 262
    .line 263
    .line 264
    move-object/from16 v14, v35

    .line 265
    .line 266
    :goto_5
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    const v7, -0x18c6ff42

    .line 270
    .line 271
    .line 272
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 273
    .line 274
    .line 275
    if-nez v3, :cond_7

    .line 276
    .line 277
    move v0, v9

    .line 278
    goto :goto_6

    .line 279
    :cond_7
    sget v7, Lcom/apple/android/music/profiles/f0;->b:F

    .line 280
    .line 281
    invoke-static {v1, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v7

    .line 285
    invoke-static {v7, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 286
    .line 287
    .line 288
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 289
    .line 290
    invoke-virtual {v14, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    check-cast v7, Lbc/l;

    .line 295
    .line 296
    iget v7, v7, Lbc/l;->b:F

    .line 297
    .line 298
    invoke-static {v1, v7, v5, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 303
    .line 304
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    check-cast v5, Lbc/a;

    .line 309
    .line 310
    iget-wide v7, v5, Lbc/a;->z:J

    .line 311
    .line 312
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 313
    .line 314
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    check-cast v5, Lbc/g;

    .line 319
    .line 320
    iget-object v5, v5, Lbc/g;->q:Lg8/a;

    .line 321
    .line 322
    invoke-virtual {v5, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 323
    .line 324
    .line 325
    move-result-object v12

    .line 326
    shl-int/lit8 v0, v0, 0xc

    .line 327
    .line 328
    const/high16 v5, 0x1c00000

    .line 329
    .line 330
    and-int v15, v0, v5

    .line 331
    .line 332
    move v0, v9

    .line 333
    const-wide/16 v9, 0x0

    .line 334
    .line 335
    const/4 v11, 0x0

    .line 336
    move/from16 v16, v6

    .line 337
    .line 338
    move-wide v5, v7

    .line 339
    const-wide/16 v7, 0x0

    .line 340
    .line 341
    move/from16 v17, v16

    .line 342
    .line 343
    const/16 v16, 0x38

    .line 344
    .line 345
    move-object/from16 v39, v4

    .line 346
    .line 347
    move-object v4, v3

    .line 348
    move-object/from16 v3, v39

    .line 349
    .line 350
    invoke-static/range {v3 .. v16}, LSb/W0;->a(LO0/i;Lz1/c;JJJILz1/X;Loi/a;Lz0/n;II)V

    .line 351
    .line 352
    .line 353
    :goto_6
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 354
    .line 355
    .line 356
    const/4 v0, 0x1

    .line 357
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    :goto_7
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    if-eqz v7, :cond_8

    .line 365
    .line 366
    new-instance v0, LX6/f;

    .line 367
    .line 368
    const/4 v6, 0x1

    .line 369
    move-object/from16 v3, p2

    .line 370
    .line 371
    move-object/from16 v4, p3

    .line 372
    .line 373
    move/from16 v5, p5

    .line 374
    .line 375
    invoke-direct/range {v0 .. v6}, LX6/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 376
    .line 377
    .line 378
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 379
    .line 380
    :cond_8
    return-void
.end method

.method public static final b(Lcom/apple/android/music/profiles/d0;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v3, "headerData"

    .line 4
    .line 5
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v3, 0x3e89f3d3

    .line 9
    .line 10
    .line 11
    move-object/from16 v4, p1

    .line 12
    .line 13
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x2

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    const/4 v4, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v4, v5

    .line 27
    :goto_0
    or-int v4, p2, v4

    .line 28
    .line 29
    and-int/lit8 v4, v4, 0x3

    .line 30
    .line 31
    if-ne v4, v5, :cond_2

    .line 32
    .line 33
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    move-object v4, v3

    .line 44
    goto/16 :goto_9

    .line 45
    .line 46
    :cond_2
    :goto_1
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    const/high16 v5, 0x3f800000    # 1.0f

    .line 49
    .line 50
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    sget-object v7, LS/e;->c:LS/e$l;

    .line 55
    .line 56
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    invoke-static {v7, v8, v3, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    iget-wide v10, v3, Lz0/q;->T:J

    .line 64
    .line 65
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    invoke-static {v6, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 78
    .line 79
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 83
    .line 84
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 85
    .line 86
    .line 87
    iget-boolean v12, v3, Lz0/q;->S:Z

    .line 88
    .line 89
    if-eqz v12, :cond_3

    .line 90
    .line 91
    invoke-virtual {v3, v11}, Lz0/q;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 96
    .line 97
    .line 98
    :goto_2
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v7, v12, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v10, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v3, v8, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v3, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {v6, v13, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    sget-object v14, LRb/I;->a:Ljava/util/List;

    .line 132
    .line 133
    sget-object v14, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 134
    .line 135
    invoke-virtual {v3, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    check-cast v14, Landroid/content/res/Resources;

    .line 140
    .line 141
    const v15, 0x7f0701b0

    .line 142
    .line 143
    .line 144
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getFloat(I)F

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    invoke-static {v6, v14, v9}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    sget-object v14, LO0/c$a;->a:LO0/e;

    .line 153
    .line 154
    invoke-static {v14, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    move-object/from16 v17, v10

    .line 159
    .line 160
    iget-wide v9, v3, Lz0/q;->T:J

    .line 161
    .line 162
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    invoke-static {v6, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 175
    .line 176
    .line 177
    iget-boolean v2, v3, Lz0/q;->S:Z

    .line 178
    .line 179
    if-eqz v2, :cond_4

    .line 180
    .line 181
    invoke-virtual {v3, v11}, Lz0/q;->H(Loi/a;)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_4
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 186
    .line 187
    .line 188
    :goto_3
    invoke-static {v15, v12, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v10, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    move-object/from16 v2, v17

    .line 195
    .line 196
    invoke-static {v9, v3, v2, v3, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v6, v13, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    sget-object v2, LS/q;->a:LS/q;

    .line 203
    .line 204
    iget-object v6, v0, Lcom/apple/android/music/profiles/d0;->e:Ljava/lang/String;

    .line 205
    .line 206
    if-eqz v6, :cond_5

    .line 207
    .line 208
    :try_start_0
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    invoke-static {v6}, LF3/m;->c(I)J

    .line 213
    .line 214
    .line 215
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 216
    goto :goto_4

    .line 217
    :catch_0
    sget-wide v6, LV0/y;->d:J

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_5
    sget-wide v6, LV0/y;->d:J

    .line 221
    .line 222
    :goto_4
    sget-object v9, Lm1/k$a;->a:Lm1/k$a$a;

    .line 223
    .line 224
    iget-object v8, v0, Lcom/apple/android/music/profiles/d0;->d:Ljava/lang/String;

    .line 225
    .line 226
    if-eqz v8, :cond_6

    .line 227
    .line 228
    const v8, 0x6b1f82bd

    .line 229
    .line 230
    .line 231
    invoke-virtual {v3, v8}, Lz0/q;->P(I)V

    .line 232
    .line 233
    .line 234
    invoke-static {v4, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    sget-wide v10, Lcom/apple/android/music/profiles/f0;->g:J

    .line 239
    .line 240
    sget-object v12, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 241
    .line 242
    const-string v12, "$this$drawTopGradient"

    .line 243
    .line 244
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    new-instance v12, LQj/o;

    .line 248
    .line 249
    const/4 v13, 0x1

    .line 250
    invoke-direct {v12, v10, v11, v13}, LQj/o;-><init>(JI)V

    .line 251
    .line 252
    .line 253
    invoke-static {v8, v12}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    sget-object v10, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 258
    .line 259
    invoke-virtual {v3, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    check-cast v10, Landroid/content/res/Resources;

    .line 264
    .line 265
    const v11, 0x7f0701b0

    .line 266
    .line 267
    .line 268
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getFloat(I)F

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    move v7, v5

    .line 277
    move v5, v10

    .line 278
    new-instance v10, Landroid/graphics/drawable/ColorDrawable;

    .line 279
    .line 280
    invoke-direct {v10, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 281
    .line 282
    .line 283
    sget-object v6, Lcom/apple/android/music/common/coil/a;->JPG:Lcom/apple/android/music/common/coil/a;

    .line 284
    .line 285
    invoke-virtual {v6}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    const/4 v11, 0x0

    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    const v18, 0x36000

    .line 293
    .line 294
    .line 295
    move-object v12, v4

    .line 296
    move-object v4, v8

    .line 297
    move-object v8, v6

    .line 298
    iget-object v6, v0, Lcom/apple/android/music/profiles/d0;->d:Ljava/lang/String;

    .line 299
    .line 300
    move v13, v7

    .line 301
    const/4 v7, 0x0

    .line 302
    move v15, v11

    .line 303
    const/4 v11, 0x0

    .line 304
    move-object/from16 v17, v12

    .line 305
    .line 306
    const/4 v12, 0x0

    .line 307
    move/from16 v19, v13

    .line 308
    .line 309
    const/4 v13, 0x0

    .line 310
    move-object/from16 v20, v14

    .line 311
    .line 312
    const/4 v14, 0x0

    .line 313
    move/from16 v21, v15

    .line 314
    .line 315
    const/4 v15, 0x0

    .line 316
    move/from16 v22, v19

    .line 317
    .line 318
    const/16 v19, 0x0

    .line 319
    .line 320
    move-object/from16 v23, v20

    .line 321
    .line 322
    const/16 v20, 0x1f88

    .line 323
    .line 324
    move-object/from16 v1, v17

    .line 325
    .line 326
    move-object/from16 v17, v3

    .line 327
    .line 328
    move-object v3, v1

    .line 329
    move/from16 v1, v21

    .line 330
    .line 331
    move-object/from16 v24, v23

    .line 332
    .line 333
    invoke-static/range {v4 .. v20}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 334
    .line 335
    .line 336
    move-object/from16 v4, v17

    .line 337
    .line 338
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_6
    move-object v1, v4

    .line 343
    move-object v4, v3

    .line 344
    move-object v3, v1

    .line 345
    move-object/from16 v24, v14

    .line 346
    .line 347
    const/4 v1, 0x0

    .line 348
    const v5, 0x6b295695

    .line 349
    .line 350
    .line 351
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 352
    .line 353
    .line 354
    const/high16 v13, 0x3f800000    # 1.0f

    .line 355
    .line 356
    invoke-static {v3, v13}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    sget-object v8, LV0/a0;->a:LV0/a0$a;

    .line 361
    .line 362
    invoke-static {v5, v6, v7, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    invoke-static {v5, v4, v1}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 370
    .line 371
    .line 372
    :goto_5
    const v5, -0x7027cba3

    .line 373
    .line 374
    .line 375
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 376
    .line 377
    .line 378
    iget-object v6, v0, Lcom/apple/android/music/profiles/d0;->g:Ljava/lang/String;

    .line 379
    .line 380
    if-nez v6, :cond_7

    .line 381
    .line 382
    const/4 v13, 0x1

    .line 383
    goto/16 :goto_8

    .line 384
    .line 385
    :cond_7
    sget-object v5, LO0/c$a;->g:LO0/e;

    .line 386
    .line 387
    invoke-virtual {v2, v3, v5}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    sget v11, Lcom/apple/android/music/profiles/f0;->c:F

    .line 392
    .line 393
    const/4 v12, 0x0

    .line 394
    const/4 v13, 0x0

    .line 395
    const/4 v15, 0x6

    .line 396
    move v14, v11

    .line 397
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    sget v5, Lcom/apple/android/music/profiles/f0;->d:F

    .line 402
    .line 403
    invoke-static {v2, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    sget v11, Lcom/apple/android/music/profiles/f0;->e:F

    .line 408
    .line 409
    sget-object v12, La0/h;->a:La0/g;

    .line 410
    .line 411
    sget-wide v7, LV0/y;->b:J

    .line 412
    .line 413
    const v5, 0x3e99999a    # 0.3f

    .line 414
    .line 415
    .line 416
    invoke-static {v7, v8, v5}, LV0/y;->b(JF)J

    .line 417
    .line 418
    .line 419
    move-result-wide v14

    .line 420
    invoke-static {v7, v8, v5}, LV0/y;->b(JF)J

    .line 421
    .line 422
    .line 423
    move-result-wide v16

    .line 424
    int-to-float v5, v1

    .line 425
    invoke-static {v11, v5}, LO1/f;->a(FF)I

    .line 426
    .line 427
    .line 428
    move-result v5

    .line 429
    if-gtz v5, :cond_8

    .line 430
    .line 431
    goto :goto_6

    .line 432
    :cond_8
    new-instance v10, LS0/v;

    .line 433
    .line 434
    const/4 v13, 0x0

    .line 435
    invoke-direct/range {v10 .. v17}, LS0/v;-><init>(FLV0/f0;ZJJ)V

    .line 436
    .line 437
    .line 438
    invoke-interface {v2, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    :goto_6
    invoke-static {v2, v12}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    const v5, 0x7f0701bf

    .line 447
    .line 448
    .line 449
    invoke-static {v4, v5}, LE1/M;->f(Lz0/n;I)F

    .line 450
    .line 451
    .line 452
    move-result v5

    .line 453
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 454
    .line 455
    invoke-virtual {v4, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    check-cast v7, Lbc/a;

    .line 460
    .line 461
    iget-wide v7, v7, Lbc/a;->P:J

    .line 462
    .line 463
    invoke-static {v5, v7, v8, v2, v12}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    move-object/from16 v5, v24

    .line 468
    .line 469
    invoke-static {v5, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    iget-wide v7, v4, Lz0/q;->T:J

    .line 474
    .line 475
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 476
    .line 477
    .line 478
    move-result v7

    .line 479
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 480
    .line 481
    .line 482
    move-result-object v8

    .line 483
    invoke-static {v2, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 488
    .line 489
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 490
    .line 491
    .line 492
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 493
    .line 494
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 495
    .line 496
    .line 497
    iget-boolean v11, v4, Lz0/q;->S:Z

    .line 498
    .line 499
    if-eqz v11, :cond_9

    .line 500
    .line 501
    invoke-virtual {v4, v10}, Lz0/q;->H(Loi/a;)V

    .line 502
    .line 503
    .line 504
    goto :goto_7

    .line 505
    :cond_9
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 506
    .line 507
    .line 508
    :goto_7
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 509
    .line 510
    invoke-static {v5, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 511
    .line 512
    .line 513
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 514
    .line 515
    invoke-static {v8, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 516
    .line 517
    .line 518
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 523
    .line 524
    invoke-static {v4, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 525
    .line 526
    .line 527
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 528
    .line 529
    invoke-static {v4, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 530
    .line 531
    .line 532
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 533
    .line 534
    invoke-static {v2, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 535
    .line 536
    .line 537
    const/high16 v13, 0x3f800000    # 1.0f

    .line 538
    .line 539
    invoke-static {v3, v13}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 540
    .line 541
    .line 542
    move-result-object v2

    .line 543
    sget-wide v7, LV0/y;->c:J

    .line 544
    .line 545
    invoke-static {v7, v8}, LF3/m;->L(J)I

    .line 546
    .line 547
    .line 548
    move-result v3

    .line 549
    new-instance v10, Landroid/graphics/drawable/ColorDrawable;

    .line 550
    .line 551
    invoke-direct {v10, v3}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 552
    .line 553
    .line 554
    sget-object v3, Lcom/apple/android/music/common/coil/a;->JPG:Lcom/apple/android/music/common/coil/a;

    .line 555
    .line 556
    invoke-virtual {v3}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v8

    .line 560
    const/16 v16, 0x0

    .line 561
    .line 562
    const v18, 0x36036

    .line 563
    .line 564
    .line 565
    const/high16 v5, 0x3f800000    # 1.0f

    .line 566
    .line 567
    const/4 v7, 0x0

    .line 568
    const/4 v11, 0x0

    .line 569
    const/4 v12, 0x0

    .line 570
    const/4 v13, 0x0

    .line 571
    const/4 v14, 0x0

    .line 572
    const/4 v15, 0x0

    .line 573
    const/16 v19, 0x0

    .line 574
    .line 575
    const/16 v20, 0x1f88

    .line 576
    .line 577
    move-object/from16 v17, v4

    .line 578
    .line 579
    move-object v4, v2

    .line 580
    invoke-static/range {v4 .. v20}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 581
    .line 582
    .line 583
    move-object/from16 v4, v17

    .line 584
    .line 585
    const/4 v13, 0x1

    .line 586
    invoke-virtual {v4, v13}, Lz0/q;->Y(Z)V

    .line 587
    .line 588
    .line 589
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 590
    .line 591
    :goto_8
    invoke-static {v4, v1, v13, v13}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 592
    .line 593
    .line 594
    :goto_9
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    if-eqz v1, :cond_a

    .line 599
    .line 600
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/Z0;

    .line 601
    .line 602
    move/from16 v3, p2

    .line 603
    .line 604
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/Z0;-><init>(Lcom/apple/android/music/profiles/d0;I)V

    .line 605
    .line 606
    .line 607
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 608
    .line 609
    :cond_a
    return-void
.end method
