.class public final La9/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const-string v0, "title"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x2ddd1960

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p5

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v14

    .line 19
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x2

    .line 24
    const/4 v3, 0x4

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    move v0, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v2

    .line 30
    :goto_0
    or-int v0, p6, v0

    .line 31
    .line 32
    or-int/lit8 v5, v0, 0x30

    .line 33
    .line 34
    and-int/lit8 v6, p7, 0x4

    .line 35
    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    or-int/lit16 v0, v0, 0x1b0

    .line 39
    .line 40
    move v5, v0

    .line 41
    move/from16 v0, p2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    move/from16 v0, p2

    .line 45
    .line 46
    invoke-virtual {v14, v0}, Lz0/q;->c(Z)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    const/16 v7, 0x100

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/16 v7, 0x80

    .line 56
    .line 57
    :goto_1
    or-int/2addr v5, v7

    .line 58
    :goto_2
    invoke-virtual {v14, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    const/16 v8, 0x800

    .line 63
    .line 64
    if-eqz v7, :cond_3

    .line 65
    .line 66
    move v7, v8

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    const/16 v7, 0x400

    .line 69
    .line 70
    :goto_3
    or-int/2addr v5, v7

    .line 71
    or-int/lit16 v5, v5, 0x6000

    .line 72
    .line 73
    const v7, 0x12493

    .line 74
    .line 75
    .line 76
    and-int/2addr v7, v5

    .line 77
    const v9, 0x12492

    .line 78
    .line 79
    .line 80
    if-ne v7, v9, :cond_5

    .line 81
    .line 82
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-nez v7, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    move-object/from16 v2, p1

    .line 93
    .line 94
    move v3, v0

    .line 95
    goto/16 :goto_a

    .line 96
    .line 97
    :cond_5
    :goto_4
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 98
    .line 99
    const/4 v9, 0x0

    .line 100
    if-eqz v6, :cond_6

    .line 101
    .line 102
    move v0, v9

    .line 103
    :cond_6
    const/high16 v6, 0x3f800000    # 1.0f

    .line 104
    .line 105
    invoke-static {v7, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    sget-object v10, LO0/c$a;->a:LO0/e;

    .line 110
    .line 111
    invoke-static {v10, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    iget-wide v11, v14, Lz0/q;->T:J

    .line 116
    .line 117
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    invoke-static {v6, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 130
    .line 131
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 135
    .line 136
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 137
    .line 138
    .line 139
    iget-boolean v15, v14, Lz0/q;->S:Z

    .line 140
    .line 141
    if-eqz v15, :cond_7

    .line 142
    .line 143
    invoke-virtual {v14, v13}, Lz0/q;->H(Loi/a;)V

    .line 144
    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_7
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 148
    .line 149
    .line 150
    :goto_5
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 151
    .line 152
    invoke-static {v10, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 156
    .line 157
    invoke-static {v12, v10, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 165
    .line 166
    invoke-static {v14, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 167
    .line 168
    .line 169
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 170
    .line 171
    invoke-static {v14, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 172
    .line 173
    .line 174
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 175
    .line 176
    invoke-static {v6, v10, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v14}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    const/4 v10, 0x6

    .line 184
    const/4 v11, 0x0

    .line 185
    invoke-static {v7, v6, v11, v10}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    sget-object v12, LSb/v;->a:LSb/v;

    .line 190
    .line 191
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    const/16 v12, 0x186

    .line 195
    .line 196
    invoke-static {v9, v11, v14, v12, v2}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    sget-object v12, LRb/n;->c:Lz0/E1;

    .line 201
    .line 202
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    check-cast v12, Lbc/l;

    .line 207
    .line 208
    iget v12, v12, Lbc/l;->b:F

    .line 209
    .line 210
    invoke-static {v12, v2}, LS/O0;->a(FI)LS/T0;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-static {v11, v2, v14}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    const v11, 0x35e3adc5

    .line 219
    .line 220
    .line 221
    invoke-virtual {v14, v11}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    and-int/lit8 v11, v5, 0xe

    .line 225
    .line 226
    const/4 v12, 0x1

    .line 227
    if-ne v11, v3, :cond_8

    .line 228
    .line 229
    move v3, v12

    .line 230
    goto :goto_6

    .line 231
    :cond_8
    move v3, v9

    .line 232
    :goto_6
    and-int/lit16 v5, v5, 0x1c00

    .line 233
    .line 234
    if-ne v5, v8, :cond_9

    .line 235
    .line 236
    move v5, v12

    .line 237
    goto :goto_7

    .line 238
    :cond_9
    move v5, v9

    .line 239
    :goto_7
    or-int/2addr v3, v5

    .line 240
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    if-nez v3, :cond_b

    .line 245
    .line 246
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 247
    .line 248
    if-ne v5, v3, :cond_a

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_a
    move-object/from16 v8, p4

    .line 252
    .line 253
    goto :goto_9

    .line 254
    :cond_b
    :goto_8
    new-instance v5, La9/j;

    .line 255
    .line 256
    const/4 v3, 0x0

    .line 257
    move-object/from16 v8, p4

    .line 258
    .line 259
    invoke-direct {v5, v1, v8, v4, v3}, La9/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    :goto_9
    move-object v13, v5

    .line 266
    check-cast v13, Loi/l;

    .line 267
    .line 268
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 269
    .line 270
    .line 271
    const/4 v11, 0x0

    .line 272
    move v3, v12

    .line 273
    const/4 v12, 0x0

    .line 274
    move-object v5, v6

    .line 275
    const/4 v6, 0x0

    .line 276
    const/4 v8, 0x0

    .line 277
    move v15, v9

    .line 278
    const/4 v9, 0x0

    .line 279
    move-object/from16 v16, v5

    .line 280
    .line 281
    move-object v5, v10

    .line 282
    const/4 v10, 0x0

    .line 283
    move/from16 v17, v15

    .line 284
    .line 285
    const/4 v15, 0x0

    .line 286
    move-object/from16 v18, v16

    .line 287
    .line 288
    const/16 v16, 0x1fa

    .line 289
    .line 290
    move-object/from16 p1, v7

    .line 291
    .line 292
    move-object v7, v2

    .line 293
    move-object/from16 v2, p1

    .line 294
    .line 295
    move/from16 p1, v0

    .line 296
    .line 297
    move v0, v3

    .line 298
    move/from16 v3, v17

    .line 299
    .line 300
    move-object/from16 v19, v18

    .line 301
    .line 302
    invoke-static/range {v5 .. v16}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 303
    .line 304
    .line 305
    const v5, 0x35e400a4

    .line 306
    .line 307
    .line 308
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 309
    .line 310
    .line 311
    if-eqz p1, :cond_c

    .line 312
    .line 313
    const/4 v5, 0x0

    .line 314
    invoke-static {v5, v14, v3, v0}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 315
    .line 316
    .line 317
    :cond_c
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    sget-object v3, LRb/n;->b:Lz0/E1;

    .line 321
    .line 322
    move-object/from16 v5, v19

    .line 323
    .line 324
    invoke-virtual {v3, v5}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    sget-object v5, La9/b;->a:LH0/h;

    .line 329
    .line 330
    const/16 v6, 0x38

    .line 331
    .line 332
    invoke-static {v3, v5, v14, v6}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 336
    .line 337
    .line 338
    move/from16 v3, p1

    .line 339
    .line 340
    :goto_a
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    if-eqz v8, :cond_d

    .line 345
    .line 346
    new-instance v0, La9/k;

    .line 347
    .line 348
    move-object/from16 v5, p4

    .line 349
    .line 350
    move/from16 v6, p6

    .line 351
    .line 352
    move/from16 v7, p7

    .line 353
    .line 354
    invoke-direct/range {v0 .. v7}, La9/k;-><init>(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;II)V

    .line 355
    .line 356
    .line 357
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 358
    .line 359
    :cond_d
    return-void
.end method
