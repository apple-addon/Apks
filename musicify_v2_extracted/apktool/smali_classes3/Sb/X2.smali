.class public final LSb/X2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 33

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "title"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x6578dcb5

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p3

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    or-int/lit8 v3, p4, 0x6

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    const/16 v4, 0x20

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v4, 0x10

    .line 31
    .line 32
    :goto_0
    or-int/2addr v3, v4

    .line 33
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    const/16 v4, 0x100

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x80

    .line 43
    .line 44
    :goto_1
    or-int/2addr v3, v4

    .line 45
    and-int/lit16 v4, v3, 0x93

    .line 46
    .line 47
    const/16 v5, 0x92

    .line 48
    .line 49
    if-ne v4, v5, :cond_3

    .line 50
    .line 51
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    move-object v0, v1

    .line 62
    move-object v1, v2

    .line 63
    move-object/from16 v2, p0

    .line 64
    .line 65
    goto/16 :goto_6

    .line 66
    .line 67
    :cond_3
    :goto_2
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const v4, 0x7f0700e6

    .line 70
    .line 71
    .line 72
    invoke-static {v2, v4}, LE1/M;->f(Lz0/n;I)F

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    invoke-static {v2, v4}, LE1/M;->f(Lz0/n;I)F

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-static {v2, v4}, LE1/M;->f(Lz0/n;I)F

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    const/4 v10, 0x2

    .line 85
    const/4 v7, 0x0

    .line 86
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    move-object/from16 v25, v5

    .line 91
    .line 92
    const/high16 v5, 0x3f800000    # 1.0f

    .line 93
    .line 94
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    sget-object v5, LS/e;->c:LS/e$l;

    .line 99
    .line 100
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 101
    .line 102
    const/4 v7, 0x0

    .line 103
    invoke-static {v5, v6, v2, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    iget-wide v8, v2, Lz0/q;->T:J

    .line 108
    .line 109
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-static {v4, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 122
    .line 123
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 127
    .line 128
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 129
    .line 130
    .line 131
    iget-boolean v10, v2, Lz0/q;->S:Z

    .line 132
    .line 133
    if-eqz v10, :cond_4

    .line 134
    .line 135
    invoke-virtual {v2, v9}, Lz0/q;->H(Loi/a;)V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_4
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 140
    .line 141
    .line 142
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 143
    .line 144
    invoke-static {v5, v9, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 148
    .line 149
    invoke-static {v8, v5, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 157
    .line 158
    invoke-static {v2, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 159
    .line 160
    .line 161
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 162
    .line 163
    invoke-static {v2, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 164
    .line 165
    .line 166
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 167
    .line 168
    invoke-static {v4, v5, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 169
    .line 170
    .line 171
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 172
    .line 173
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    check-cast v5, Lbc/g;

    .line 178
    .line 179
    iget-object v5, v5, Lbc/g;->t:Lg8/a;

    .line 180
    .line 181
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 182
    .line 183
    .line 184
    move-result-object v20

    .line 185
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 186
    .line 187
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Lbc/a;

    .line 192
    .line 193
    iget-wide v8, v6, Lbc/a;->A:J

    .line 194
    .line 195
    shr-int/lit8 v3, v3, 0x3

    .line 196
    .line 197
    and-int/lit8 v22, v3, 0xe

    .line 198
    .line 199
    const/16 v18, 0x0

    .line 200
    .line 201
    const/16 v19, 0x0

    .line 202
    .line 203
    const/4 v1, 0x0

    .line 204
    move-object v3, v4

    .line 205
    move-object v6, v5

    .line 206
    const-wide/16 v4, 0x0

    .line 207
    .line 208
    move-object v10, v6

    .line 209
    const/4 v6, 0x0

    .line 210
    move v11, v7

    .line 211
    const/4 v7, 0x0

    .line 212
    move-object/from16 v21, v2

    .line 213
    .line 214
    move-wide/from16 v31, v8

    .line 215
    .line 216
    move-object v9, v3

    .line 217
    move-wide/from16 v2, v31

    .line 218
    .line 219
    const/4 v8, 0x0

    .line 220
    move-object v12, v9

    .line 221
    move-object v13, v10

    .line 222
    const-wide/16 v9, 0x0

    .line 223
    .line 224
    move v14, v11

    .line 225
    const/4 v11, 0x0

    .line 226
    move-object v15, v12

    .line 227
    const/4 v12, 0x0

    .line 228
    move-object/from16 v17, v13

    .line 229
    .line 230
    move/from16 v16, v14

    .line 231
    .line 232
    const-wide/16 v13, 0x0

    .line 233
    .line 234
    move-object/from16 v23, v15

    .line 235
    .line 236
    const/4 v15, 0x0

    .line 237
    move/from16 v24, v16

    .line 238
    .line 239
    const/16 v16, 0x0

    .line 240
    .line 241
    move-object/from16 v26, v17

    .line 242
    .line 243
    const/16 v17, 0x0

    .line 244
    .line 245
    move-object/from16 v27, v23

    .line 246
    .line 247
    const/16 v23, 0x0

    .line 248
    .line 249
    move/from16 v28, v24

    .line 250
    .line 251
    const v24, 0x1fffa

    .line 252
    .line 253
    .line 254
    move-object/from16 v30, v26

    .line 255
    .line 256
    move-object/from16 v29, v27

    .line 257
    .line 258
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 259
    .line 260
    .line 261
    move-object/from16 v0, v21

    .line 262
    .line 263
    const v1, 0x1a38062d

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 267
    .line 268
    .line 269
    if-nez p2, :cond_5

    .line 270
    .line 271
    move-object v1, v0

    .line 272
    move-object/from16 v0, p2

    .line 273
    .line 274
    :goto_4
    const/4 v11, 0x0

    .line 275
    goto :goto_5

    .line 276
    :cond_5
    move-object/from16 v12, v29

    .line 277
    .line 278
    invoke-virtual {v0, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    check-cast v1, Lbc/g;

    .line 283
    .line 284
    iget-object v1, v1, Lbc/g;->t:Lg8/a;

    .line 285
    .line 286
    invoke-virtual {v1, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 287
    .line 288
    .line 289
    move-result-object v20

    .line 290
    move-object/from16 v13, v30

    .line 291
    .line 292
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    check-cast v1, Lbc/a;

    .line 297
    .line 298
    iget-wide v2, v1, Lbc/a;->A:J

    .line 299
    .line 300
    const/16 v19, 0x0

    .line 301
    .line 302
    const/16 v22, 0x0

    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    const-wide/16 v4, 0x0

    .line 306
    .line 307
    const/4 v6, 0x0

    .line 308
    const/4 v7, 0x0

    .line 309
    const/4 v8, 0x0

    .line 310
    const-wide/16 v9, 0x0

    .line 311
    .line 312
    const/4 v11, 0x0

    .line 313
    const/4 v12, 0x0

    .line 314
    const-wide/16 v13, 0x0

    .line 315
    .line 316
    const/4 v15, 0x0

    .line 317
    const/16 v16, 0x0

    .line 318
    .line 319
    const/16 v17, 0x0

    .line 320
    .line 321
    const/16 v18, 0x0

    .line 322
    .line 323
    const/16 v23, 0x0

    .line 324
    .line 325
    const v24, 0x1fffa

    .line 326
    .line 327
    .line 328
    move-object/from16 v21, v0

    .line 329
    .line 330
    move-object/from16 v0, p2

    .line 331
    .line 332
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 333
    .line 334
    .line 335
    move-object/from16 v1, v21

    .line 336
    .line 337
    goto :goto_4

    .line 338
    :goto_5
    invoke-virtual {v1, v11}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    const/4 v2, 0x1

    .line 342
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 343
    .line 344
    .line 345
    move-object/from16 v2, v25

    .line 346
    .line 347
    :goto_6
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    if-eqz v1, :cond_6

    .line 352
    .line 353
    new-instance v3, LSb/W2;

    .line 354
    .line 355
    move-object/from16 v4, p1

    .line 356
    .line 357
    move/from16 v5, p4

    .line 358
    .line 359
    invoke-direct {v3, v2, v4, v0, v5}, LSb/W2;-><init>(LO0/i$a;Ljava/lang/String;Ljava/lang/String;I)V

    .line 360
    .line 361
    .line 362
    iput-object v3, v1, Lz0/S0;->d:Loi/p;

    .line 363
    .line 364
    :cond_6
    return-void
.end method
