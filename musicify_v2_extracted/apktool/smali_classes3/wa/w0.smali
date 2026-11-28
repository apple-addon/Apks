.class public final Lwa/w0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V
    .locals 29

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    const v4, -0x268cfda1

    .line 8
    .line 9
    .line 10
    move-object/from16 v5, p4

    .line 11
    .line 12
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v5, 0x2

    .line 25
    :goto_0
    or-int v5, p0, v5

    .line 26
    .line 27
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    const/16 v6, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v6, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v5, v6

    .line 39
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v6, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v6, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v5, v6

    .line 51
    and-int/lit16 v6, v5, 0x93

    .line 52
    .line 53
    const/16 v7, 0x92

    .line 54
    .line 55
    if-ne v6, v7, :cond_4

    .line 56
    .line 57
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v2, v3

    .line 68
    move-object v3, v4

    .line 69
    goto/16 :goto_7

    .line 70
    .line 71
    :cond_4
    :goto_3
    const/high16 v6, 0x3f800000    # 1.0f

    .line 72
    .line 73
    invoke-static {v1, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    sget-object v7, LS/e;->c:LS/e$l;

    .line 78
    .line 79
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 80
    .line 81
    const/4 v9, 0x0

    .line 82
    invoke-static {v7, v8, v4, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    iget-wide v10, v4, Lz0/q;->T:J

    .line 87
    .line 88
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    invoke-static {v6, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 101
    .line 102
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 106
    .line 107
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 108
    .line 109
    .line 110
    iget-boolean v12, v4, Lz0/q;->S:Z

    .line 111
    .line 112
    if-eqz v12, :cond_5

    .line 113
    .line 114
    invoke-virtual {v4, v11}, Lz0/q;->H(Loi/a;)V

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_5
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 119
    .line 120
    .line 121
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 122
    .line 123
    invoke-static {v7, v11, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 127
    .line 128
    invoke-static {v10, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 136
    .line 137
    invoke-static {v4, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 138
    .line 139
    .line 140
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 141
    .line 142
    invoke-static {v4, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 143
    .line 144
    .line 145
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 146
    .line 147
    invoke-static {v6, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 148
    .line 149
    .line 150
    const v6, -0x462b57a4

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 154
    .line 155
    .line 156
    if-eqz v2, :cond_6

    .line 157
    .line 158
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v4, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    check-cast v6, Lbc/g;

    .line 165
    .line 166
    iget-object v6, v6, Lbc/g;->b:Lg8/a;

    .line 167
    .line 168
    invoke-virtual {v6, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 169
    .line 170
    .line 171
    move-result-object v22

    .line 172
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 173
    .line 174
    invoke-virtual {v4, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    check-cast v6, Lbc/a;

    .line 179
    .line 180
    iget-wide v6, v6, Lbc/a;->z:J

    .line 181
    .line 182
    shr-int/lit8 v8, v5, 0x3

    .line 183
    .line 184
    and-int/lit8 v24, v8, 0xe

    .line 185
    .line 186
    const/16 v20, 0x0

    .line 187
    .line 188
    const/16 v21, 0x0

    .line 189
    .line 190
    const/4 v3, 0x0

    .line 191
    move-object/from16 v23, v4

    .line 192
    .line 193
    move v8, v5

    .line 194
    move-wide v4, v6

    .line 195
    const-wide/16 v6, 0x0

    .line 196
    .line 197
    move v10, v8

    .line 198
    const/4 v8, 0x0

    .line 199
    move v11, v9

    .line 200
    const/4 v9, 0x0

    .line 201
    move v12, v10

    .line 202
    const/4 v10, 0x0

    .line 203
    move v14, v11

    .line 204
    move v13, v12

    .line 205
    const-wide/16 v11, 0x0

    .line 206
    .line 207
    move v15, v13

    .line 208
    const/4 v13, 0x0

    .line 209
    move/from16 v16, v14

    .line 210
    .line 211
    const/4 v14, 0x0

    .line 212
    move/from16 v17, v15

    .line 213
    .line 214
    move/from16 v18, v16

    .line 215
    .line 216
    const-wide/16 v15, 0x0

    .line 217
    .line 218
    move/from16 v19, v17

    .line 219
    .line 220
    const/16 v17, 0x0

    .line 221
    .line 222
    move/from16 v25, v18

    .line 223
    .line 224
    const/16 v18, 0x0

    .line 225
    .line 226
    move/from16 v26, v19

    .line 227
    .line 228
    const/16 v19, 0x0

    .line 229
    .line 230
    move/from16 v27, v25

    .line 231
    .line 232
    const/16 v25, 0x0

    .line 233
    .line 234
    move/from16 v28, v26

    .line 235
    .line 236
    const v26, 0x1fffa

    .line 237
    .line 238
    .line 239
    move/from16 v0, v27

    .line 240
    .line 241
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 242
    .line 243
    .line 244
    move-object/from16 v2, v23

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_6
    move-object v2, v4

    .line 248
    move/from16 v28, v5

    .line 249
    .line 250
    move v0, v9

    .line 251
    :goto_5
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    const v3, -0x462b3879

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    if-eqz p3, :cond_7

    .line 261
    .line 262
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 263
    .line 264
    sget v6, Lwa/x0;->a:F

    .line 265
    .line 266
    const/4 v7, 0x0

    .line 267
    const/4 v8, 0x0

    .line 268
    const/4 v5, 0x0

    .line 269
    const/16 v9, 0xd

    .line 270
    .line 271
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 276
    .line 277
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    check-cast v4, Lbc/g;

    .line 282
    .line 283
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 284
    .line 285
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 286
    .line 287
    .line 288
    move-result-object v22

    .line 289
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 290
    .line 291
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    check-cast v4, Lbc/a;

    .line 296
    .line 297
    iget-wide v4, v4, Lbc/a;->A:J

    .line 298
    .line 299
    shr-int/lit8 v6, v28, 0x6

    .line 300
    .line 301
    and-int/lit8 v6, v6, 0xe

    .line 302
    .line 303
    or-int/lit8 v24, v6, 0x30

    .line 304
    .line 305
    const/16 v20, 0x0

    .line 306
    .line 307
    const/16 v21, 0x0

    .line 308
    .line 309
    const-wide/16 v6, 0x0

    .line 310
    .line 311
    const/4 v8, 0x0

    .line 312
    const/4 v9, 0x0

    .line 313
    const/4 v10, 0x0

    .line 314
    const-wide/16 v11, 0x0

    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    const/4 v14, 0x0

    .line 318
    const-wide/16 v15, 0x0

    .line 319
    .line 320
    const/16 v17, 0x0

    .line 321
    .line 322
    const/16 v18, 0x0

    .line 323
    .line 324
    const/16 v19, 0x0

    .line 325
    .line 326
    const/16 v25, 0x0

    .line 327
    .line 328
    const v26, 0x1fff8

    .line 329
    .line 330
    .line 331
    move-object/from16 v23, v2

    .line 332
    .line 333
    move-object/from16 v2, p3

    .line 334
    .line 335
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 336
    .line 337
    .line 338
    move-object/from16 v3, v23

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_7
    move-object v3, v2

    .line 342
    move-object/from16 v2, p3

    .line 343
    .line 344
    :goto_6
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 345
    .line 346
    .line 347
    const/4 v0, 0x1

    .line 348
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 349
    .line 350
    .line 351
    :goto_7
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    if-eqz v0, :cond_8

    .line 356
    .line 357
    new-instance v3, Lwa/v0;

    .line 358
    .line 359
    move/from16 v4, p0

    .line 360
    .line 361
    move-object/from16 v5, p2

    .line 362
    .line 363
    invoke-direct {v3, v4, v1, v5, v2}, Lwa/v0;-><init>(ILO0/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    iput-object v3, v0, Lz0/S0;->d:Loi/p;

    .line 367
    .line 368
    :cond_8
    return-void
.end method
