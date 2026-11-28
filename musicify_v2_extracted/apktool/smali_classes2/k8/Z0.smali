.class public final Lk8/Z0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V
    .locals 30

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    const-string v2, "query"

    .line 4
    .line 5
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v2, 0x7b138aae

    .line 9
    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v8

    .line 17
    or-int/lit8 v2, p0, 0x6

    .line 18
    .line 19
    and-int/lit8 v3, p0, 0x30

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/16 v3, 0x20

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 v3, 0x10

    .line 33
    .line 34
    :goto_0
    or-int/2addr v2, v3

    .line 35
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 36
    .line 37
    const/16 v3, 0x12

    .line 38
    .line 39
    if-ne v2, v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 49
    .line 50
    .line 51
    :goto_1
    move-object/from16 v0, p1

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_3
    :goto_2
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 56
    .line 57
    const/high16 v3, 0x3f800000    # 1.0f

    .line 58
    .line 59
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    sget v4, Lk8/a1;->b:F

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x2

    .line 67
    invoke-static {v3, v4, v5, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string v4, "concert_hub_location_empty_results"

    .line 72
    .line 73
    invoke-static {v3, v4, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    sget-object v4, LO0/c$a;->n:LO0/e$a;

    .line 78
    .line 79
    sget-object v5, LS/e;->e:LS/e$c;

    .line 80
    .line 81
    const/16 v6, 0x36

    .line 82
    .line 83
    invoke-static {v5, v4, v8, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    iget-wide v9, v8, Lz0/q;->T:J

    .line 88
    .line 89
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-static {v3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 102
    .line 103
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 107
    .line 108
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 109
    .line 110
    .line 111
    iget-boolean v10, v8, Lz0/q;->S:Z

    .line 112
    .line 113
    if-eqz v10, :cond_4

    .line 114
    .line 115
    invoke-virtual {v8, v9}, Lz0/q;->H(Loi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 120
    .line 121
    .line 122
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 123
    .line 124
    invoke-static {v4, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 128
    .line 129
    invoke-static {v7, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 137
    .line 138
    invoke-static {v8, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 139
    .line 140
    .line 141
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 142
    .line 143
    invoke-static {v8, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 144
    .line 145
    .line 146
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 147
    .line 148
    invoke-static {v3, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 149
    .line 150
    .line 151
    const v3, 0x7f0807f9

    .line 152
    .line 153
    .line 154
    invoke-static {v3, v8, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    sget-object v15, LRb/n;->d:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v8, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Lbc/a;

    .line 165
    .line 166
    iget-wide v6, v4, Lbc/a;->A:J

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    const/4 v5, 0x0

    .line 170
    const/16 v9, 0x30

    .line 171
    .line 172
    const/4 v10, 0x4

    .line 173
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 174
    .line 175
    .line 176
    sget v11, Lk8/a1;->a:F

    .line 177
    .line 178
    const/4 v12, 0x0

    .line 179
    const/4 v13, 0x0

    .line 180
    const/4 v10, 0x0

    .line 181
    const/16 v14, 0xd

    .line 182
    .line 183
    move-object v9, v2

    .line 184
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    const v3, 0x7f1408f1

    .line 189
    .line 190
    .line 191
    invoke-static {v8, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-virtual {v8, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Lbc/a;

    .line 200
    .line 201
    iget-wide v5, v5, Lbc/a;->z:J

    .line 202
    .line 203
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 204
    .line 205
    invoke-virtual {v8, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    check-cast v9, Lbc/g;

    .line 210
    .line 211
    iget-object v9, v9, Lbc/g;->i:Lg8/a;

    .line 212
    .line 213
    invoke-virtual {v9, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 214
    .line 215
    .line 216
    move-result-object v23

    .line 217
    const/16 v22, 0x0

    .line 218
    .line 219
    const/16 v25, 0x30

    .line 220
    .line 221
    move-object v9, v7

    .line 222
    move-object/from16 v24, v8

    .line 223
    .line 224
    const-wide/16 v7, 0x0

    .line 225
    .line 226
    move-object v10, v9

    .line 227
    const/4 v9, 0x0

    .line 228
    move-object v11, v10

    .line 229
    const/4 v10, 0x0

    .line 230
    move-object v12, v11

    .line 231
    const/4 v11, 0x0

    .line 232
    move-object v14, v12

    .line 233
    const-wide/16 v12, 0x0

    .line 234
    .line 235
    move-object/from16 v16, v14

    .line 236
    .line 237
    const/4 v14, 0x0

    .line 238
    move-object/from16 v17, v15

    .line 239
    .line 240
    const/4 v15, 0x0

    .line 241
    move-object/from16 v19, v16

    .line 242
    .line 243
    move-object/from16 v18, v17

    .line 244
    .line 245
    const-wide/16 v16, 0x0

    .line 246
    .line 247
    move-object/from16 v20, v18

    .line 248
    .line 249
    const/16 v18, 0x0

    .line 250
    .line 251
    move-object/from16 v21, v19

    .line 252
    .line 253
    const/16 v19, 0x0

    .line 254
    .line 255
    move-object/from16 v26, v20

    .line 256
    .line 257
    const/16 v20, 0x0

    .line 258
    .line 259
    move-object/from16 v27, v21

    .line 260
    .line 261
    const/16 v21, 0x0

    .line 262
    .line 263
    move-object/from16 v28, v26

    .line 264
    .line 265
    const/16 v26, 0x0

    .line 266
    .line 267
    move-object/from16 v29, v27

    .line 268
    .line 269
    const v27, 0x1fff8

    .line 270
    .line 271
    .line 272
    move-object/from16 p1, v2

    .line 273
    .line 274
    move-object/from16 v2, v28

    .line 275
    .line 276
    move-object/from16 v0, v29

    .line 277
    .line 278
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 279
    .line 280
    .line 281
    move-object/from16 v8, v24

    .line 282
    .line 283
    const v3, 0x7f140795

    .line 284
    .line 285
    .line 286
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    invoke-static {v3, v4, v8}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    check-cast v2, Lbc/a;

    .line 299
    .line 300
    iget-wide v5, v2, Lbc/a;->A:J

    .line 301
    .line 302
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    check-cast v0, Lbc/g;

    .line 307
    .line 308
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 309
    .line 310
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 311
    .line 312
    .line 313
    move-result-object v23

    .line 314
    new-instance v15, LK1/h;

    .line 315
    .line 316
    const/4 v0, 0x3

    .line 317
    invoke-direct {v15, v0}, LK1/h;-><init>(I)V

    .line 318
    .line 319
    .line 320
    const/16 v22, 0x0

    .line 321
    .line 322
    const/16 v25, 0x0

    .line 323
    .line 324
    const/4 v4, 0x0

    .line 325
    move-object/from16 v24, v8

    .line 326
    .line 327
    const-wide/16 v7, 0x0

    .line 328
    .line 329
    const/4 v9, 0x0

    .line 330
    const/4 v10, 0x0

    .line 331
    const/4 v11, 0x0

    .line 332
    const-wide/16 v12, 0x0

    .line 333
    .line 334
    const/4 v14, 0x0

    .line 335
    const-wide/16 v16, 0x0

    .line 336
    .line 337
    const/16 v18, 0x0

    .line 338
    .line 339
    const/16 v19, 0x0

    .line 340
    .line 341
    const/16 v20, 0x0

    .line 342
    .line 343
    const/16 v21, 0x0

    .line 344
    .line 345
    const/16 v26, 0x0

    .line 346
    .line 347
    const v27, 0x1fbfa

    .line 348
    .line 349
    .line 350
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 351
    .line 352
    .line 353
    move-object/from16 v8, v24

    .line 354
    .line 355
    const/4 v0, 0x1

    .line 356
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_1

    .line 360
    .line 361
    :goto_4
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    if-eqz v2, :cond_5

    .line 366
    .line 367
    new-instance v3, Lcom/apple/android/music/collection2/fragment/g;

    .line 368
    .line 369
    const/4 v4, 0x1

    .line 370
    move/from16 v5, p0

    .line 371
    .line 372
    invoke-direct {v3, v5, v4, v0, v1}, Lcom/apple/android/music/collection2/fragment/g;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 376
    .line 377
    :cond_5
    return-void
.end method
