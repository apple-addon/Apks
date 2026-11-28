.class public final Lwa/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    const-string v0, "onClicked"

    .line 10
    .line 11
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v0, 0x7971ff27

    .line 15
    .line 16
    .line 17
    move-object/from16 v1, p6

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    or-int/lit8 v1, p7, 0x6

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const/16 v7, 0x20

    .line 30
    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    move v5, v7

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/16 v5, 0x10

    .line 36
    .line 37
    :goto_0
    or-int/2addr v1, v5

    .line 38
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    const/16 v5, 0x100

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v5, 0x80

    .line 48
    .line 49
    :goto_1
    or-int/2addr v1, v5

    .line 50
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    const/16 v8, 0x800

    .line 55
    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    move v5, v8

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v5, 0x400

    .line 61
    .line 62
    :goto_2
    or-int/2addr v1, v5

    .line 63
    move-object/from16 v5, p4

    .line 64
    .line 65
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_3

    .line 70
    .line 71
    const/16 v9, 0x4000

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v9, 0x2000

    .line 75
    .line 76
    :goto_3
    or-int/2addr v1, v9

    .line 77
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    const/high16 v10, 0x20000

    .line 82
    .line 83
    if-eqz v9, :cond_4

    .line 84
    .line 85
    move v9, v10

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    const/high16 v9, 0x10000

    .line 88
    .line 89
    :goto_4
    or-int/2addr v1, v9

    .line 90
    const v9, 0x12493

    .line 91
    .line 92
    .line 93
    and-int/2addr v9, v1

    .line 94
    const v11, 0x12492

    .line 95
    .line 96
    .line 97
    if-ne v9, v11, :cond_6

    .line 98
    .line 99
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-nez v9, :cond_5

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_5
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    move-object/from16 v1, p0

    .line 110
    .line 111
    move-object v7, v0

    .line 112
    goto/16 :goto_a

    .line 113
    .line 114
    :cond_6
    :goto_5
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    sget v11, Lwa/i;->a:F

    .line 117
    .line 118
    sget v12, Lwa/i;->c:F

    .line 119
    .line 120
    sget-object v13, LRb/n;->c:Lz0/E1;

    .line 121
    .line 122
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v14

    .line 126
    check-cast v14, Lbc/l;

    .line 127
    .line 128
    iget v14, v14, Lbc/l;->b:F

    .line 129
    .line 130
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    check-cast v15, Lbc/l;

    .line 135
    .line 136
    iget v15, v15, Lbc/l;->b:F

    .line 137
    .line 138
    invoke-static {v9, v14, v11, v15, v12}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v16

    .line 142
    const v11, -0x6147e361

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 146
    .line 147
    .line 148
    const/high16 v11, 0x70000

    .line 149
    .line 150
    and-int/2addr v11, v1

    .line 151
    const/4 v14, 0x0

    .line 152
    if-ne v11, v10, :cond_7

    .line 153
    .line 154
    const/4 v10, 0x1

    .line 155
    goto :goto_6

    .line 156
    :cond_7
    move v10, v14

    .line 157
    :goto_6
    and-int/lit16 v11, v1, 0x1c00

    .line 158
    .line 159
    if-ne v11, v8, :cond_8

    .line 160
    .line 161
    const/4 v8, 0x1

    .line 162
    goto :goto_7

    .line 163
    :cond_8
    move v8, v14

    .line 164
    :goto_7
    or-int/2addr v8, v10

    .line 165
    and-int/lit8 v10, v1, 0x70

    .line 166
    .line 167
    if-ne v10, v7, :cond_9

    .line 168
    .line 169
    const/4 v7, 0x1

    .line 170
    goto :goto_8

    .line 171
    :cond_9
    move v7, v14

    .line 172
    :goto_8
    or-int/2addr v7, v8

    .line 173
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v8

    .line 177
    if-nez v7, :cond_a

    .line 178
    .line 179
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 180
    .line 181
    if-ne v8, v7, :cond_b

    .line 182
    .line 183
    :cond_a
    new-instance v8, Loa/q;

    .line 184
    .line 185
    const/4 v7, 0x1

    .line 186
    invoke-direct {v8, v6, v4, v2, v7}, Loa/q;-><init>(Loi/p;Ljava/io/Serializable;Ljava/io/Serializable;I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_b
    move-object/from16 v20, v8

    .line 193
    .line 194
    check-cast v20, Loi/a;

    .line 195
    .line 196
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 197
    .line 198
    .line 199
    const/16 v18, 0x0

    .line 200
    .line 201
    const/16 v19, 0x0

    .line 202
    .line 203
    const/16 v17, 0x0

    .line 204
    .line 205
    const/16 v21, 0xf

    .line 206
    .line 207
    invoke-static/range {v16 .. v21}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 212
    .line 213
    invoke-static {v8, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    iget-wide v10, v0, Lz0/q;->T:J

    .line 218
    .line 219
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    invoke-static {v7, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 232
    .line 233
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 237
    .line 238
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 239
    .line 240
    .line 241
    iget-boolean v12, v0, Lz0/q;->S:Z

    .line 242
    .line 243
    if-eqz v12, :cond_c

    .line 244
    .line 245
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 246
    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_c
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 250
    .line 251
    .line 252
    :goto_9
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 253
    .line 254
    invoke-static {v8, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 258
    .line 259
    invoke-static {v11, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 267
    .line 268
    invoke-static {v0, v8, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 269
    .line 270
    .line 271
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 272
    .line 273
    invoke-static {v0, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 274
    .line 275
    .line 276
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 277
    .line 278
    invoke-static {v7, v8, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    sget-object v7, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 282
    .line 283
    invoke-virtual {v7}, Lj7/a;->a()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    check-cast v8, Lbc/l;

    .line 292
    .line 293
    iget v10, v8, Lbc/l;->i:F

    .line 294
    .line 295
    sget-object v8, LRb/n;->f:Lz0/E1;

    .line 296
    .line 297
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    check-cast v8, Lbc/f;

    .line 302
    .line 303
    iget-object v11, v8, Lbc/f;->i:La0/g;

    .line 304
    .line 305
    shr-int/lit8 v1, v1, 0x9

    .line 306
    .line 307
    and-int/lit8 v20, v1, 0x70

    .line 308
    .line 309
    const/16 v17, 0x0

    .line 310
    .line 311
    const/16 v18, 0x0

    .line 312
    .line 313
    move-object v13, v7

    .line 314
    const/4 v7, 0x0

    .line 315
    move-object v1, v9

    .line 316
    const/4 v9, 0x0

    .line 317
    const/4 v12, 0x0

    .line 318
    move v8, v14

    .line 319
    const/4 v14, 0x0

    .line 320
    const/4 v15, 0x0

    .line 321
    const/16 v16, 0x0

    .line 322
    .line 323
    const/16 v21, 0x0

    .line 324
    .line 325
    const/16 v22, 0xfa5

    .line 326
    .line 327
    move/from16 v19, v8

    .line 328
    .line 329
    move-object v8, v5

    .line 330
    move/from16 v5, v19

    .line 331
    .line 332
    move-object/from16 v19, v0

    .line 333
    .line 334
    const/4 v0, 0x1

    .line 335
    invoke-static/range {v7 .. v22}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 336
    .line 337
    .line 338
    move-object/from16 v7, v19

    .line 339
    .line 340
    new-instance v8, Lwa/g;

    .line 341
    .line 342
    invoke-direct {v8, v2, v3, v6, v4}, Lwa/g;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/p;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    const v9, -0x766c6c1

    .line 346
    .line 347
    .line 348
    invoke-static {v9, v0, v8, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    const/16 v9, 0x36

    .line 353
    .line 354
    invoke-static {v0, v8, v7, v9, v5}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    :goto_a
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 361
    .line 362
    .line 363
    move-result-object v8

    .line 364
    if-eqz v8, :cond_d

    .line 365
    .line 366
    new-instance v0, Lwa/e;

    .line 367
    .line 368
    move-object/from16 v5, p4

    .line 369
    .line 370
    move/from16 v7, p7

    .line 371
    .line 372
    invoke-direct/range {v0 .. v7}, Lwa/e;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;I)V

    .line 373
    .line 374
    .line 375
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 376
    .line 377
    :cond_d
    return-void
.end method
