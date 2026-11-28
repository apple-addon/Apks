.class public final LSb/g6;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LSb/z5;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 19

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
    move-object/from16 v0, p4

    .line 8
    .line 9
    const v3, 0x51930b3c

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p5

    .line 13
    .line 14
    invoke-interface {v5, v3}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v12

    .line 18
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v9, 0x2

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v3, v9

    .line 28
    :goto_0
    or-int v3, p6, v3

    .line 29
    .line 30
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    const/16 v5, 0x100

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v5, 0x80

    .line 40
    .line 41
    :goto_1
    or-int/2addr v3, v5

    .line 42
    move-object/from16 v14, p2

    .line 43
    .line 44
    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    const/16 v5, 0x800

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v5, 0x400

    .line 54
    .line 55
    :goto_2
    or-int/2addr v3, v5

    .line 56
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_3

    .line 61
    .line 62
    const/16 v5, 0x4000

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v5, 0x2000

    .line 66
    .line 67
    :goto_3
    or-int/2addr v3, v5

    .line 68
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    const/high16 v5, 0x20000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/high16 v5, 0x10000

    .line 78
    .line 79
    :goto_4
    or-int v10, v3, v5

    .line 80
    .line 81
    const v3, 0x12493

    .line 82
    .line 83
    .line 84
    and-int/2addr v3, v10

    .line 85
    const v5, 0x12492

    .line 86
    .line 87
    .line 88
    if-ne v3, v5, :cond_6

    .line 89
    .line 90
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_5

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_9

    .line 101
    .line 102
    :cond_6
    :goto_5
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 103
    .line 104
    .line 105
    and-int/lit8 v3, p6, 0x1

    .line 106
    .line 107
    if-eqz v3, :cond_8

    .line 108
    .line 109
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_7

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_7
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 117
    .line 118
    .line 119
    :cond_8
    :goto_6
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 120
    .line 121
    .line 122
    new-instance v13, LSb/X5;

    .line 123
    .line 124
    iget-object v3, v2, LSb/z5;->a:Lbc/s;

    .line 125
    .line 126
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 127
    .line 128
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    check-cast v6, Lbc/g;

    .line 133
    .line 134
    iget-object v6, v6, Lbc/g;->s:Lg8/a;

    .line 135
    .line 136
    invoke-virtual {v6, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 137
    .line 138
    .line 139
    move-result-object v17

    .line 140
    const v18, 0x7fffffff

    .line 141
    .line 142
    .line 143
    iget-wide v6, v3, Lbc/s;->a:J

    .line 144
    .line 145
    move-wide v15, v6

    .line 146
    invoke-direct/range {v13 .. v18}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 147
    .line 148
    .line 149
    const v3, -0x42b9a12

    .line 150
    .line 151
    .line 152
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 153
    .line 154
    .line 155
    if-nez v4, :cond_9

    .line 156
    .line 157
    const/4 v3, 0x0

    .line 158
    goto :goto_7

    .line 159
    :cond_9
    new-instance v3, LSb/X5;

    .line 160
    .line 161
    iget-object v6, v2, LSb/z5;->b:Lbc/s;

    .line 162
    .line 163
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    check-cast v5, Lbc/g;

    .line 168
    .line 169
    iget-object v5, v5, Lbc/g;->w:Lg8/a;

    .line 170
    .line 171
    invoke-virtual {v5, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    const v8, 0x7fffffff

    .line 176
    .line 177
    .line 178
    iget-wide v5, v6, Lbc/s;->a:J

    .line 179
    .line 180
    invoke-direct/range {v3 .. v8}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 181
    .line 182
    .line 183
    :goto_7
    const/4 v4, 0x0

    .line 184
    invoke-virtual {v12, v4}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    iget-object v5, v2, LSb/z5;->d:Lbc/s;

    .line 188
    .line 189
    const/high16 v6, 0x3f800000    # 1.0f

    .line 190
    .line 191
    invoke-static {v1, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    sget v8, Ly7/G;->a:F

    .line 196
    .line 197
    const/4 v11, 0x0

    .line 198
    invoke-static {v7, v8, v11, v9}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    shr-int/lit8 v8, v10, 0x3

    .line 203
    .line 204
    and-int/lit8 v8, v8, 0x70

    .line 205
    .line 206
    shr-int/lit8 v10, v10, 0x9

    .line 207
    .line 208
    and-int/lit16 v10, v10, 0x380

    .line 209
    .line 210
    or-int/2addr v8, v10

    .line 211
    invoke-static {v7, v2, v0, v12, v8}, Ly7/E;->e(LO0/i;LSb/z5;Loi/a;Lz0/n;I)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 216
    .line 217
    invoke-virtual {v12, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    check-cast v8, Lbc/l;

    .line 222
    .line 223
    iget v8, v8, Lbc/l;->b:F

    .line 224
    .line 225
    invoke-static {v7, v8, v11, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 230
    .line 231
    invoke-static {v8, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    iget-wide v8, v12, Lz0/q;->T:J

    .line 236
    .line 237
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 238
    .line 239
    .line 240
    move-result v8

    .line 241
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 242
    .line 243
    .line 244
    move-result-object v9

    .line 245
    invoke-static {v7, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 250
    .line 251
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 255
    .line 256
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 257
    .line 258
    .line 259
    iget-boolean v14, v12, Lz0/q;->S:Z

    .line 260
    .line 261
    if-eqz v14, :cond_a

    .line 262
    .line 263
    invoke-virtual {v12, v10}, Lz0/q;->H(Loi/a;)V

    .line 264
    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_a
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 268
    .line 269
    .line 270
    :goto_8
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 271
    .line 272
    invoke-static {v4, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 273
    .line 274
    .line 275
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 276
    .line 277
    invoke-static {v9, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 285
    .line 286
    invoke-static {v12, v4, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 287
    .line 288
    .line 289
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 290
    .line 291
    invoke-static {v12, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 292
    .line 293
    .line 294
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 295
    .line 296
    invoke-static {v7, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 297
    .line 298
    .line 299
    sget-object v4, LS/q;->a:LS/q;

    .line 300
    .line 301
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 302
    .line 303
    invoke-static {v7, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    sget-object v7, LO0/c$a;->d:LO0/e;

    .line 308
    .line 309
    invoke-virtual {v4, v6, v7}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-static {v12}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    sget v7, Ly7/G;->e:F

    .line 318
    .line 319
    if-eqz v6, :cond_b

    .line 320
    .line 321
    sget v6, Ly7/G;->f:F

    .line 322
    .line 323
    add-float/2addr v7, v6

    .line 324
    :cond_b
    const/4 v15, 0x1

    .line 325
    invoke-static {v4, v11, v7, v15}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    const/4 v6, 0x0

    .line 330
    const/4 v11, 0x1

    .line 331
    move-object v7, v6

    .line 332
    const/4 v6, 0x0

    .line 333
    iget-wide v8, v5, Lbc/s;->a:J

    .line 334
    .line 335
    move-object v5, v7

    .line 336
    move-wide v7, v8

    .line 337
    move-object v9, v13

    .line 338
    const v13, 0x180180

    .line 339
    .line 340
    .line 341
    const/4 v14, 0x2

    .line 342
    move-object v10, v3

    .line 343
    invoke-static/range {v4 .. v14}, LSb/W5;->b(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZLz0/n;II)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 347
    .line 348
    .line 349
    :goto_9
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 350
    .line 351
    .line 352
    move-result-object v7

    .line 353
    if-eqz v7, :cond_c

    .line 354
    .line 355
    new-instance v0, LBa/v;

    .line 356
    .line 357
    move-object/from16 v3, p2

    .line 358
    .line 359
    move-object/from16 v4, p3

    .line 360
    .line 361
    move-object/from16 v5, p4

    .line 362
    .line 363
    move/from16 v6, p6

    .line 364
    .line 365
    invoke-direct/range {v0 .. v6}, LBa/v;-><init>(LO0/i;LSb/z5;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V

    .line 366
    .line 367
    .line 368
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 369
    .line 370
    :cond_c
    return-void
.end method
