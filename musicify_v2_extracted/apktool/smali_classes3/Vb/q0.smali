.class public final LVb/q0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x213fe6ed

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    or-int/2addr v0, p2

    .line 19
    and-int/lit8 v0, v0, 0x3

    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 35
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-wide v3, LV0/y;->h:J

    .line 40
    .line 41
    new-instance v5, LV0/y;

    .line 42
    .line 43
    invoke-direct {v5, v3, v4}, LV0/y;-><init>(J)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Lkotlin/Pair;

    .line 47
    .line 48
    invoke-direct {v3, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/high16 v2, 0x3f800000    # 1.0f

    .line 52
    .line 53
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 58
    .line 59
    invoke-virtual {p1, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lbc/a;

    .line 64
    .line 65
    iget-wide v5, v5, Lbc/a;->a:J

    .line 66
    .line 67
    const v7, 0x3ecccccd    # 0.4f

    .line 68
    .line 69
    .line 70
    invoke-static {v5, v6, v7}, LV0/y;->b(JF)J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    new-instance v7, LV0/y;

    .line 75
    .line 76
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 77
    .line 78
    .line 79
    new-instance v5, Lkotlin/Pair;

    .line 80
    .line 81
    invoke-direct {v5, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    filled-new-array {v3, v5}, [Lkotlin/Pair;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    sget v4, LVb/r0;->d:F

    .line 89
    .line 90
    invoke-static {p0, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {v4, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, [Lkotlin/Pair;

    .line 103
    .line 104
    const/16 v3, 0xe

    .line 105
    .line 106
    invoke-static {v1, v0, v0, v3}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v1, 0x6

    .line 111
    const/4 v3, 0x0

    .line 112
    invoke-static {v2, v0, v3, v1}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const/4 v1, 0x0

    .line 117
    invoke-static {v0, p1, v1}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 118
    .line 119
    .line 120
    :goto_2
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_3

    .line 125
    .line 126
    new-instance v0, LF7/w;

    .line 127
    .line 128
    const/4 v1, 0x2

    .line 129
    invoke-direct {v0, p2, v1, p0}, LF7/w;-><init>(IILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 133
    .line 134
    :cond_3
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Ljava/lang/String;LV0/y;Lj7/a;ILz0/n;I)V
    .locals 41

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x358d176b

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p11

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v14

    .line 16
    move-object/from16 v3, p0

    .line 17
    .line 18
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    const/4 v4, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v4, 0x2

    .line 27
    :goto_0
    or-int v4, p12, v4

    .line 28
    .line 29
    invoke-virtual {v14, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/16 v6, 0x10

    .line 34
    .line 35
    const/16 v7, 0x20

    .line 36
    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    move v5, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v5, v6

    .line 42
    :goto_1
    or-int/2addr v4, v5

    .line 43
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    const/16 v5, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v5, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v4, v5

    .line 55
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    const/16 v5, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v5, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v4, v5

    .line 67
    move-object/from16 v10, p4

    .line 68
    .line 69
    invoke-virtual {v14, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    const/16 v5, 0x4000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/16 v5, 0x2000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v4, v5

    .line 81
    move-object/from16 v11, p5

    .line 82
    .line 83
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    const/high16 v5, 0x20000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v5, 0x10000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v4, v5

    .line 95
    const/high16 v5, 0x180000

    .line 96
    .line 97
    or-int/2addr v4, v5

    .line 98
    move-object/from16 v12, p6

    .line 99
    .line 100
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_6

    .line 105
    .line 106
    const/high16 v5, 0x800000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_6
    const/high16 v5, 0x400000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v4, v5

    .line 112
    move-object/from16 v13, p7

    .line 113
    .line 114
    invoke-virtual {v14, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_7

    .line 119
    .line 120
    const/high16 v5, 0x4000000

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_7
    const/high16 v5, 0x2000000

    .line 124
    .line 125
    :goto_7
    or-int/2addr v4, v5

    .line 126
    move-object/from16 v15, p8

    .line 127
    .line 128
    invoke-virtual {v14, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_8

    .line 133
    .line 134
    const/high16 v5, 0x20000000

    .line 135
    .line 136
    goto :goto_8

    .line 137
    :cond_8
    const/high16 v5, 0x10000000

    .line 138
    .line 139
    :goto_8
    or-int v25, v4, v5

    .line 140
    .line 141
    move/from16 v4, p10

    .line 142
    .line 143
    invoke-virtual {v14, v4}, Lz0/q;->e(I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_9

    .line 148
    .line 149
    move v6, v7

    .line 150
    :cond_9
    const/4 v5, 0x6

    .line 151
    or-int/2addr v5, v6

    .line 152
    const v6, 0x12492493

    .line 153
    .line 154
    .line 155
    and-int v6, v25, v6

    .line 156
    .line 157
    const v7, 0x12492492

    .line 158
    .line 159
    .line 160
    if-ne v6, v7, :cond_b

    .line 161
    .line 162
    and-int/lit8 v5, v5, 0x13

    .line 163
    .line 164
    const/16 v6, 0x12

    .line 165
    .line 166
    if-ne v5, v6, :cond_b

    .line 167
    .line 168
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-nez v5, :cond_a

    .line 173
    .line 174
    goto :goto_9

    .line 175
    :cond_a
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    move-object/from16 v10, p9

    .line 179
    .line 180
    goto/16 :goto_10

    .line 181
    .line 182
    :cond_b
    :goto_9
    sget-object v26, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 183
    .line 184
    sget v5, LVb/r0;->a:F

    .line 185
    .line 186
    const/4 v6, 0x0

    .line 187
    const/4 v7, 0x0

    .line 188
    const/4 v4, 0x0

    .line 189
    const/16 v8, 0xd

    .line 190
    .line 191
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    sget-object v3, LS/e;->c:LS/e$l;

    .line 196
    .line 197
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 198
    .line 199
    const/4 v6, 0x0

    .line 200
    invoke-static {v3, v5, v14, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    iget-wide v7, v14, Lz0/q;->T:J

    .line 205
    .line 206
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-static {v4, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 219
    .line 220
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 224
    .line 225
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 226
    .line 227
    .line 228
    iget-boolean v9, v14, Lz0/q;->S:Z

    .line 229
    .line 230
    if-eqz v9, :cond_c

    .line 231
    .line 232
    invoke-virtual {v14, v8}, Lz0/q;->H(Loi/a;)V

    .line 233
    .line 234
    .line 235
    goto :goto_a

    .line 236
    :cond_c
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 237
    .line 238
    .line 239
    :goto_a
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 240
    .line 241
    invoke-static {v3, v8, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 245
    .line 246
    invoke-static {v7, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 254
    .line 255
    invoke-static {v14, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 256
    .line 257
    .line 258
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 259
    .line 260
    invoke-static {v14, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 261
    .line 262
    .line 263
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 264
    .line 265
    invoke-static {v4, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 266
    .line 267
    .line 268
    const v3, -0x30708967

    .line 269
    .line 270
    .line 271
    invoke-virtual {v14, v3}, Lz0/q;->P(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 279
    .line 280
    if-ne v3, v4, :cond_d

    .line 281
    .line 282
    new-instance v3, Lz0/A0;

    .line 283
    .line 284
    invoke-direct {v3, v6}, Lz0/A0;-><init>(I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v14, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :cond_d
    check-cast v3, Lz0/r0;

    .line 291
    .line 292
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 293
    .line 294
    .line 295
    const v5, -0x307080ef

    .line 296
    .line 297
    .line 298
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 299
    .line 300
    .line 301
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 302
    .line 303
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    check-cast v5, LO1/c;

    .line 308
    .line 309
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 310
    .line 311
    invoke-virtual {v14, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    check-cast v8, Lbc/g;

    .line 316
    .line 317
    iget-object v8, v8, Lbc/g;->h:Lg8/a;

    .line 318
    .line 319
    invoke-virtual {v8, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    iget-object v8, v8, Lz1/X;->b:Lz1/y;

    .line 324
    .line 325
    iget-wide v8, v8, Lz1/y;->c:J

    .line 326
    .line 327
    invoke-interface {v5, v8, v9}, LO1/c;->K(J)F

    .line 328
    .line 329
    .line 330
    move-result v5

    .line 331
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 332
    .line 333
    .line 334
    if-nez v2, :cond_e

    .line 335
    .line 336
    const/16 v27, 0x2

    .line 337
    .line 338
    goto :goto_b

    .line 339
    :cond_e
    const/16 v27, 0x1

    .line 340
    .line 341
    :goto_b
    const v9, -0x307067bd

    .line 342
    .line 343
    .line 344
    invoke-virtual {v14, v9}, Lz0/q;->P(I)V

    .line 345
    .line 346
    .line 347
    sget-object v16, LO0/i$a;->a:LO0/i$a;

    .line 348
    .line 349
    if-eqz v0, :cond_f

    .line 350
    .line 351
    sget v20, LVb/r0;->b:F

    .line 352
    .line 353
    const/16 v18, 0x0

    .line 354
    .line 355
    const/16 v19, 0x0

    .line 356
    .line 357
    const/16 v17, 0x0

    .line 358
    .line 359
    const/16 v21, 0x7

    .line 360
    .line 361
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 362
    .line 363
    .line 364
    move-result-object v9

    .line 365
    move-object/from16 v28, v16

    .line 366
    .line 367
    invoke-virtual {v14, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v16

    .line 371
    move-object/from16 v6, v16

    .line 372
    .line 373
    check-cast v6, Lbc/g;

    .line 374
    .line 375
    iget-object v6, v6, Lbc/g;->C:Lg8/a;

    .line 376
    .line 377
    invoke-virtual {v6, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 378
    .line 379
    .line 380
    move-result-object v20

    .line 381
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 382
    .line 383
    invoke-virtual {v14, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    check-cast v6, Lbc/a;

    .line 388
    .line 389
    move-object/from16 v16, v9

    .line 390
    .line 391
    iget-wide v8, v6, Lbc/a;->A:J

    .line 392
    .line 393
    shr-int/lit8 v6, v25, 0x3

    .line 394
    .line 395
    and-int/lit8 v6, v6, 0xe

    .line 396
    .line 397
    or-int/lit8 v22, v6, 0x30

    .line 398
    .line 399
    const/16 v18, 0x0

    .line 400
    .line 401
    const/16 v19, 0x0

    .line 402
    .line 403
    move-object v6, v4

    .line 404
    move/from16 v17, v5

    .line 405
    .line 406
    const-wide/16 v4, 0x0

    .line 407
    .line 408
    move-object/from16 v21, v6

    .line 409
    .line 410
    const/4 v6, 0x0

    .line 411
    move-object/from16 v23, v7

    .line 412
    .line 413
    const/4 v7, 0x0

    .line 414
    move-wide/from16 v39, v8

    .line 415
    .line 416
    move-object v9, v3

    .line 417
    move-wide/from16 v2, v39

    .line 418
    .line 419
    const/4 v8, 0x0

    .line 420
    move-object/from16 v24, v9

    .line 421
    .line 422
    const-wide/16 v9, 0x0

    .line 423
    .line 424
    const/4 v11, 0x0

    .line 425
    const/4 v12, 0x0

    .line 426
    move-object/from16 v29, v21

    .line 427
    .line 428
    move-object/from16 v21, v14

    .line 429
    .line 430
    const-wide/16 v13, 0x0

    .line 431
    .line 432
    const/4 v15, 0x2

    .line 433
    move-object/from16 v1, v16

    .line 434
    .line 435
    const/16 v16, 0x0

    .line 436
    .line 437
    move/from16 v30, v17

    .line 438
    .line 439
    const/16 v17, 0x1

    .line 440
    .line 441
    move-object/from16 v31, v23

    .line 442
    .line 443
    const/16 v23, 0x6180

    .line 444
    .line 445
    move-object/from16 v32, v24

    .line 446
    .line 447
    const v24, 0x1aff8

    .line 448
    .line 449
    .line 450
    move-object/from16 v33, v29

    .line 451
    .line 452
    move/from16 v36, v30

    .line 453
    .line 454
    move-object/from16 v35, v31

    .line 455
    .line 456
    move-object/from16 v34, v32

    .line 457
    .line 458
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 459
    .line 460
    .line 461
    move-object/from16 v14, v21

    .line 462
    .line 463
    const/4 v0, 0x0

    .line 464
    goto :goto_c

    .line 465
    :cond_f
    move-object/from16 v34, v3

    .line 466
    .line 467
    move-object/from16 v33, v4

    .line 468
    .line 469
    move/from16 v36, v5

    .line 470
    .line 471
    move-object/from16 v35, v7

    .line 472
    .line 473
    move-object/from16 v28, v16

    .line 474
    .line 475
    move v0, v6

    .line 476
    :goto_c
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 477
    .line 478
    .line 479
    if-eqz p2, :cond_11

    .line 480
    .line 481
    const v1, 0x226b418f

    .line 482
    .line 483
    .line 484
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 485
    .line 486
    .line 487
    move-object/from16 v1, v35

    .line 488
    .line 489
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    check-cast v2, Lbc/g;

    .line 494
    .line 495
    iget-object v2, v2, Lbc/g;->h:Lg8/a;

    .line 496
    .line 497
    invoke-virtual {v2, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 498
    .line 499
    .line 500
    move-result-object v20

    .line 501
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 502
    .line 503
    invoke-virtual {v14, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    check-cast v2, Lbc/a;

    .line 508
    .line 509
    iget-wide v2, v2, Lbc/a;->z:J

    .line 510
    .line 511
    const v4, -0x307007c9

    .line 512
    .line 513
    .line 514
    invoke-virtual {v14, v4}, Lz0/q;->P(I)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    move-object/from16 v6, v33

    .line 522
    .line 523
    if-ne v4, v6, :cond_10

    .line 524
    .line 525
    new-instance v4, LAa/a;

    .line 526
    .line 527
    const/4 v5, 0x3

    .line 528
    move-object/from16 v6, v34

    .line 529
    .line 530
    invoke-direct {v4, v6, v5}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v14, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    goto :goto_d

    .line 537
    :cond_10
    move-object/from16 v6, v34

    .line 538
    .line 539
    :goto_d
    move-object/from16 v19, v4

    .line 540
    .line 541
    check-cast v19, Loi/l;

    .line 542
    .line 543
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 544
    .line 545
    .line 546
    shr-int/lit8 v4, v25, 0x6

    .line 547
    .line 548
    and-int/lit8 v22, v4, 0xe

    .line 549
    .line 550
    const/16 v16, 0x0

    .line 551
    .line 552
    const/16 v18, 0x0

    .line 553
    .line 554
    move-object/from16 v35, v1

    .line 555
    .line 556
    const/4 v1, 0x0

    .line 557
    const-wide/16 v4, 0x0

    .line 558
    .line 559
    move-object/from16 v34, v6

    .line 560
    .line 561
    const/4 v6, 0x0

    .line 562
    const/4 v7, 0x0

    .line 563
    const/4 v8, 0x0

    .line 564
    const-wide/16 v9, 0x0

    .line 565
    .line 566
    const/4 v11, 0x0

    .line 567
    const/4 v12, 0x0

    .line 568
    move-object/from16 v21, v14

    .line 569
    .line 570
    const-wide/16 v13, 0x0

    .line 571
    .line 572
    const/4 v15, 0x0

    .line 573
    const/high16 v23, 0x180000

    .line 574
    .line 575
    const v24, 0xbffa

    .line 576
    .line 577
    .line 578
    move-object/from16 v0, p2

    .line 579
    .line 580
    move/from16 v17, v27

    .line 581
    .line 582
    move-object/from16 v37, v35

    .line 583
    .line 584
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 585
    .line 586
    .line 587
    move/from16 v8, v17

    .line 588
    .line 589
    move-object/from16 v14, v21

    .line 590
    .line 591
    const/4 v0, 0x0

    .line 592
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 593
    .line 594
    .line 595
    move-object/from16 v2, v28

    .line 596
    .line 597
    move/from16 v1, v36

    .line 598
    .line 599
    goto :goto_e

    .line 600
    :cond_11
    move/from16 v8, v27

    .line 601
    .line 602
    move-object/from16 v37, v35

    .line 603
    .line 604
    const v1, 0x2270f0be

    .line 605
    .line 606
    .line 607
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 608
    .line 609
    .line 610
    move-object/from16 v2, v28

    .line 611
    .line 612
    move/from16 v1, v36

    .line 613
    .line 614
    invoke-static {v2, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 615
    .line 616
    .line 617
    move-result-object v3

    .line 618
    invoke-static {v3, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 622
    .line 623
    .line 624
    :goto_e
    if-eqz p3, :cond_12

    .line 625
    .line 626
    const v1, 0x2272ae9c

    .line 627
    .line 628
    .line 629
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 630
    .line 631
    .line 632
    move-object/from16 v1, v37

    .line 633
    .line 634
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    check-cast v1, Lbc/g;

    .line 639
    .line 640
    iget-object v1, v1, Lbc/g;->h:Lg8/a;

    .line 641
    .line 642
    invoke-virtual {v1, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 643
    .line 644
    .line 645
    move-result-object v20

    .line 646
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 647
    .line 648
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    check-cast v1, Lbc/a;

    .line 653
    .line 654
    iget-wide v3, v1, Lbc/a;->A:J

    .line 655
    .line 656
    shr-int/lit8 v1, v25, 0x9

    .line 657
    .line 658
    and-int/lit8 v22, v1, 0xe

    .line 659
    .line 660
    const/16 v18, 0x0

    .line 661
    .line 662
    const/16 v19, 0x0

    .line 663
    .line 664
    const/4 v1, 0x0

    .line 665
    move-object/from16 v28, v2

    .line 666
    .line 667
    move-wide v2, v3

    .line 668
    const-wide/16 v4, 0x0

    .line 669
    .line 670
    const/4 v6, 0x0

    .line 671
    const/4 v7, 0x0

    .line 672
    const/4 v8, 0x0

    .line 673
    const-wide/16 v9, 0x0

    .line 674
    .line 675
    const/4 v11, 0x0

    .line 676
    const/4 v12, 0x0

    .line 677
    move-object/from16 v21, v14

    .line 678
    .line 679
    const-wide/16 v13, 0x0

    .line 680
    .line 681
    const/4 v15, 0x2

    .line 682
    const/16 v16, 0x0

    .line 683
    .line 684
    const/16 v17, 0x1

    .line 685
    .line 686
    const/16 v23, 0x6180

    .line 687
    .line 688
    const v24, 0x1affa

    .line 689
    .line 690
    .line 691
    move-object/from16 v0, p3

    .line 692
    .line 693
    move-object/from16 v38, v28

    .line 694
    .line 695
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 696
    .line 697
    .line 698
    move-object/from16 v14, v21

    .line 699
    .line 700
    const/4 v0, 0x0

    .line 701
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 702
    .line 703
    .line 704
    move-object/from16 v15, v38

    .line 705
    .line 706
    goto :goto_f

    .line 707
    :cond_12
    move-object/from16 v38, v2

    .line 708
    .line 709
    invoke-interface/range {v34 .. v34}, Lz0/r0;->p()I

    .line 710
    .line 711
    .line 712
    move-result v2

    .line 713
    if-ge v2, v8, :cond_13

    .line 714
    .line 715
    const v2, 0x2277c83e

    .line 716
    .line 717
    .line 718
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 719
    .line 720
    .line 721
    move-object/from16 v15, v38

    .line 722
    .line 723
    invoke-static {v15, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 724
    .line 725
    .line 726
    move-result-object v1

    .line 727
    invoke-static {v1, v14}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 731
    .line 732
    .line 733
    goto :goto_f

    .line 734
    :cond_13
    move-object/from16 v15, v38

    .line 735
    .line 736
    const v1, 0x2278e58a

    .line 737
    .line 738
    .line 739
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 743
    .line 744
    .line 745
    :goto_f
    sget v17, LVb/r0;->c:F

    .line 746
    .line 747
    const/16 v18, 0x0

    .line 748
    .line 749
    const/16 v19, 0x0

    .line 750
    .line 751
    const/16 v16, 0x0

    .line 752
    .line 753
    const/16 v20, 0xd

    .line 754
    .line 755
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 760
    .line 761
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    check-cast v1, Lbc/f;

    .line 766
    .line 767
    iget-object v1, v1, Lbc/f;->i:La0/g;

    .line 768
    .line 769
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 770
    .line 771
    .line 772
    move-result-object v4

    .line 773
    sget-wide v6, LV0/y;->h:J

    .line 774
    .line 775
    new-instance v15, LVb/p0;

    .line 776
    .line 777
    move-object/from16 v20, p4

    .line 778
    .line 779
    move-object/from16 v17, p5

    .line 780
    .line 781
    move-object/from16 v18, p6

    .line 782
    .line 783
    move-object/from16 v21, p7

    .line 784
    .line 785
    move-object/from16 v22, p8

    .line 786
    .line 787
    move/from16 v19, p10

    .line 788
    .line 789
    move-object/from16 v16, v26

    .line 790
    .line 791
    invoke-direct/range {v15 .. v22}, LVb/p0;-><init>(Lj7/a;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;LV0/y;)V

    .line 792
    .line 793
    .line 794
    move-object/from16 v0, v16

    .line 795
    .line 796
    const v1, -0x75fe775a

    .line 797
    .line 798
    .line 799
    const/4 v2, 0x1

    .line 800
    invoke-static {v1, v2, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 801
    .line 802
    .line 803
    move-result-object v13

    .line 804
    const/4 v11, 0x0

    .line 805
    const/4 v12, 0x0

    .line 806
    const/4 v5, 0x0

    .line 807
    const-wide/16 v8, 0x0

    .line 808
    .line 809
    const/4 v10, 0x0

    .line 810
    const v15, 0xc00180

    .line 811
    .line 812
    .line 813
    const/16 v16, 0x7a

    .line 814
    .line 815
    invoke-static/range {v4 .. v16}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 816
    .line 817
    .line 818
    invoke-virtual {v14, v2}, Lz0/q;->Y(Z)V

    .line 819
    .line 820
    .line 821
    move-object v10, v0

    .line 822
    :goto_10
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 823
    .line 824
    .line 825
    move-result-object v13

    .line 826
    if-eqz v13, :cond_14

    .line 827
    .line 828
    new-instance v0, LVb/o0;

    .line 829
    .line 830
    move-object/from16 v1, p0

    .line 831
    .line 832
    move-object/from16 v2, p1

    .line 833
    .line 834
    move-object/from16 v3, p2

    .line 835
    .line 836
    move-object/from16 v4, p3

    .line 837
    .line 838
    move-object/from16 v5, p4

    .line 839
    .line 840
    move-object/from16 v6, p5

    .line 841
    .line 842
    move-object/from16 v7, p6

    .line 843
    .line 844
    move-object/from16 v8, p7

    .line 845
    .line 846
    move-object/from16 v9, p8

    .line 847
    .line 848
    move/from16 v11, p10

    .line 849
    .line 850
    move/from16 v12, p12

    .line 851
    .line 852
    invoke-direct/range {v0 .. v12}, LVb/o0;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Ljava/lang/String;LV0/y;Lj7/a;II)V

    .line 853
    .line 854
    .line 855
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 856
    .line 857
    :cond_14
    return-void
.end method
