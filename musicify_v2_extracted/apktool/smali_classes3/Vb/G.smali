.class public final LVb/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;ZLoi/a;Lz0/n;I)V
    .locals 33

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const-string v0, "onLinkClicked"

    .line 6
    .line 7
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x3a803544

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p4

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v9

    .line 19
    or-int/lit8 v0, p5, 0x6

    .line 20
    .line 21
    move-object/from16 v2, p1

    .line 22
    .line 23
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    const/16 v1, 0x20

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 v1, 0x10

    .line 33
    .line 34
    :goto_0
    or-int/2addr v0, v1

    .line 35
    invoke-virtual {v9, v3}, Lz0/q;->c(Z)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    const/16 v1, 0x100

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v1, 0x80

    .line 45
    .line 46
    :goto_1
    or-int/2addr v0, v1

    .line 47
    invoke-virtual {v9, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/16 v5, 0x800

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    move v1, v5

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v1, 0x400

    .line 58
    .line 59
    :goto_2
    or-int/2addr v0, v1

    .line 60
    and-int/lit16 v1, v0, 0x493

    .line 61
    .line 62
    const/16 v6, 0x492

    .line 63
    .line 64
    if-ne v1, v6, :cond_4

    .line 65
    .line 66
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 74
    .line 75
    .line 76
    move-object/from16 v1, p0

    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_4
    :goto_3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 81
    .line 82
    const/high16 v6, 0x3f800000    # 1.0f

    .line 83
    .line 84
    invoke-static {v1, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    sget v7, LVb/H;->a:F

    .line 89
    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v10, 0x2

    .line 92
    invoke-static {v6, v7, v8, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    const v6, 0x2a1b5216

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 100
    .line 101
    .line 102
    and-int/lit16 v6, v0, 0x1c00

    .line 103
    .line 104
    const/4 v7, 0x1

    .line 105
    const/4 v8, 0x0

    .line 106
    if-ne v6, v5, :cond_5

    .line 107
    .line 108
    move v5, v7

    .line 109
    goto :goto_4

    .line 110
    :cond_5
    move v5, v8

    .line 111
    :goto_4
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    if-nez v5, :cond_6

    .line 116
    .line 117
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-ne v6, v5, :cond_7

    .line 120
    .line 121
    :cond_6
    new-instance v6, LF5/j;

    .line 122
    .line 123
    const/4 v5, 0x2

    .line 124
    invoke-direct {v6, v4, v5}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_7
    move-object v15, v6

    .line 131
    check-cast v15, Loi/a;

    .line 132
    .line 133
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 134
    .line 135
    .line 136
    const/4 v13, 0x0

    .line 137
    const/4 v14, 0x0

    .line 138
    const/4 v12, 0x0

    .line 139
    const/16 v16, 0xf

    .line 140
    .line 141
    invoke-static/range {v11 .. v16}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    sget-object v6, LS/e;->c:LS/e$l;

    .line 146
    .line 147
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 148
    .line 149
    invoke-static {v6, v10, v9, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    iget-wide v10, v9, Lz0/q;->T:J

    .line 154
    .line 155
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    invoke-static {v5, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 168
    .line 169
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 173
    .line 174
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 175
    .line 176
    .line 177
    iget-boolean v13, v9, Lz0/q;->S:Z

    .line 178
    .line 179
    if-eqz v13, :cond_8

    .line 180
    .line 181
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 182
    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_8
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 186
    .line 187
    .line 188
    :goto_5
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 189
    .line 190
    invoke-static {v6, v12, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 194
    .line 195
    invoke-static {v11, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 203
    .line 204
    invoke-static {v9, v6, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 205
    .line 206
    .line 207
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 208
    .line 209
    invoke-static {v9, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 210
    .line 211
    .line 212
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 213
    .line 214
    invoke-static {v5, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    const v5, 0x7ead6dbd

    .line 218
    .line 219
    .line 220
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 221
    .line 222
    .line 223
    if-eqz v3, :cond_9

    .line 224
    .line 225
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 226
    .line 227
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    check-cast v5, Lbc/a;

    .line 232
    .line 233
    iget-wide v5, v5, Lbc/a;->I:J

    .line 234
    .line 235
    const v10, 0x7f0701f0

    .line 236
    .line 237
    .line 238
    invoke-static {v9, v10}, LE1/M;->f(Lz0/n;I)F

    .line 239
    .line 240
    .line 241
    move-result v10

    .line 242
    const/4 v11, 0x1

    .line 243
    move v12, v8

    .line 244
    move-wide/from16 v31, v5

    .line 245
    .line 246
    move v6, v7

    .line 247
    move-wide/from16 v7, v31

    .line 248
    .line 249
    const/4 v5, 0x0

    .line 250
    move v13, v6

    .line 251
    move v6, v10

    .line 252
    const/4 v10, 0x0

    .line 253
    invoke-static/range {v5 .. v11}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 254
    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_9
    move v13, v7

    .line 258
    move v12, v8

    .line 259
    :goto_6
    invoke-virtual {v9, v12}, Lz0/q;->Y(Z)V

    .line 260
    .line 261
    .line 262
    sget v12, LVb/H;->b:F

    .line 263
    .line 264
    move v6, v13

    .line 265
    sget v13, LVb/H;->c:F

    .line 266
    .line 267
    const/4 v15, 0x1

    .line 268
    const/4 v11, 0x0

    .line 269
    move v14, v12

    .line 270
    move-object v10, v1

    .line 271
    move v1, v6

    .line 272
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 273
    .line 274
    .line 275
    move-result-object v6

    .line 276
    move-object/from16 v30, v10

    .line 277
    .line 278
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 279
    .line 280
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    check-cast v5, Lbc/g;

    .line 285
    .line 286
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 287
    .line 288
    invoke-virtual {v5, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 289
    .line 290
    .line 291
    move-result-object v25

    .line 292
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 293
    .line 294
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    check-cast v5, Lbc/a;

    .line 299
    .line 300
    iget-wide v7, v5, Lbc/a;->z:J

    .line 301
    .line 302
    shr-int/lit8 v0, v0, 0x3

    .line 303
    .line 304
    and-int/lit8 v27, v0, 0xe

    .line 305
    .line 306
    const/16 v23, 0x0

    .line 307
    .line 308
    const/16 v24, 0x0

    .line 309
    .line 310
    move-object/from16 v26, v9

    .line 311
    .line 312
    const-wide/16 v9, 0x0

    .line 313
    .line 314
    const/4 v11, 0x0

    .line 315
    const/4 v12, 0x0

    .line 316
    const/4 v13, 0x0

    .line 317
    const-wide/16 v14, 0x0

    .line 318
    .line 319
    const/16 v16, 0x0

    .line 320
    .line 321
    const/16 v17, 0x0

    .line 322
    .line 323
    const-wide/16 v18, 0x0

    .line 324
    .line 325
    const/16 v20, 0x0

    .line 326
    .line 327
    const/16 v21, 0x0

    .line 328
    .line 329
    const/16 v22, 0x0

    .line 330
    .line 331
    const/16 v28, 0x0

    .line 332
    .line 333
    const v29, 0x1fff8

    .line 334
    .line 335
    .line 336
    move-object v5, v2

    .line 337
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 338
    .line 339
    .line 340
    move-object/from16 v9, v26

    .line 341
    .line 342
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 343
    .line 344
    .line 345
    move-object/from16 v1, v30

    .line 346
    .line 347
    :goto_7
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    if-eqz v6, :cond_a

    .line 352
    .line 353
    new-instance v0, LVb/F;

    .line 354
    .line 355
    move-object/from16 v2, p1

    .line 356
    .line 357
    move/from16 v5, p5

    .line 358
    .line 359
    invoke-direct/range {v0 .. v5}, LVb/F;-><init>(LO0/i$a;Ljava/lang/String;ZLoi/a;I)V

    .line 360
    .line 361
    .line 362
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 363
    .line 364
    :cond_a
    return-void
.end method
