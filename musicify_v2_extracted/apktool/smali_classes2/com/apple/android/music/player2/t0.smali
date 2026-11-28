.class public final Lcom/apple/android/music/player2/t0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;JJLz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "title"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x4a6bf416

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p6

    .line 14
    .line 15
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    :goto_0
    or-int v0, p7, v0

    .line 29
    .line 30
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v0, v3

    .line 42
    move-wide/from16 v3, p2

    .line 43
    .line 44
    invoke-virtual {v7, v3, v4}, Lz0/q;->f(J)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    const/16 v5, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v5, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v5

    .line 56
    move-wide/from16 v5, p4

    .line 57
    .line 58
    invoke-virtual {v7, v5, v6}, Lz0/q;->f(J)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_3

    .line 63
    .line 64
    const/16 v8, 0x800

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v8, 0x400

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v8

    .line 70
    and-int/lit16 v8, v0, 0x493

    .line 71
    .line 72
    const/16 v9, 0x492

    .line 73
    .line 74
    if-ne v8, v9, :cond_5

    .line 75
    .line 76
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-nez v8, :cond_4

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_9

    .line 87
    .line 88
    :cond_5
    :goto_4
    sget-object v8, LO0/c$a;->k:LO0/e$b;

    .line 89
    .line 90
    sget-object v9, LS/e;->a:LS/e$k;

    .line 91
    .line 92
    const/16 v10, 0x30

    .line 93
    .line 94
    invoke-static {v9, v8, v7, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    iget-wide v9, v7, Lz0/q;->T:J

    .line 99
    .line 100
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 113
    .line 114
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 118
    .line 119
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 120
    .line 121
    .line 122
    iget-boolean v13, v7, Lz0/q;->S:Z

    .line 123
    .line 124
    if-eqz v13, :cond_6

    .line 125
    .line 126
    invoke-virtual {v7, v12}, Lz0/q;->H(Loi/a;)V

    .line 127
    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_6
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 131
    .line 132
    .line 133
    :goto_5
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 134
    .line 135
    invoke-static {v8, v12, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 139
    .line 140
    invoke-static {v10, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 148
    .line 149
    invoke-static {v7, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 150
    .line 151
    .line 152
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 153
    .line 154
    invoke-static {v7, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 155
    .line 156
    .line 157
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 158
    .line 159
    invoke-static {v11, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    const v8, 0x7f050011

    .line 163
    .line 164
    .line 165
    invoke-static {v7, v8}, LE1/M;->e(Lz0/n;I)Z

    .line 166
    .line 167
    .line 168
    move-result v27

    .line 169
    const/4 v8, 0x0

    .line 170
    if-eqz v27, :cond_7

    .line 171
    .line 172
    const v9, 0x636b1614

    .line 173
    .line 174
    .line 175
    invoke-virtual {v7, v9}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 179
    .line 180
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    check-cast v9, Lbc/g;

    .line 185
    .line 186
    iget-object v9, v9, Lbc/g;->d:Lg8/a;

    .line 187
    .line 188
    invoke-virtual {v9, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 189
    .line 190
    .line 191
    move-result-object v9

    .line 192
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 193
    .line 194
    .line 195
    :goto_6
    move-object/from16 v22, v9

    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_7
    const v9, 0x636c8254

    .line 199
    .line 200
    .line 201
    invoke-virtual {v7, v9}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 205
    .line 206
    invoke-virtual {v7, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    check-cast v9, Lbc/g;

    .line 211
    .line 212
    iget-object v9, v9, Lbc/g;->f:Lg8/a;

    .line 213
    .line 214
    invoke-virtual {v9, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 219
    .line 220
    .line 221
    goto :goto_6

    .line 222
    :goto_7
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 223
    .line 224
    invoke-virtual {v7, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    check-cast v8, Lbc/a;

    .line 229
    .line 230
    iget-wide v8, v8, Lbc/a;->z:J

    .line 231
    .line 232
    const/high16 v10, 0x3f800000    # 1.0f

    .line 233
    .line 234
    float-to-double v11, v10

    .line 235
    const-wide/16 v13, 0x0

    .line 236
    .line 237
    cmpl-double v11, v11, v13

    .line 238
    .line 239
    if-lez v11, :cond_8

    .line 240
    .line 241
    goto :goto_8

    .line 242
    :cond_8
    const-string v11, "invalid weight; must be greater than zero"

    .line 243
    .line 244
    invoke-static {v11}, LT/a;->a(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :goto_8
    new-instance v3, LS/x0;

    .line 248
    .line 249
    const/4 v4, 0x1

    .line 250
    invoke-direct {v3, v10, v4}, LS/x0;-><init>(FZ)V

    .line 251
    .line 252
    .line 253
    shr-int/lit8 v0, v0, 0x3

    .line 254
    .line 255
    and-int/lit8 v24, v0, 0xe

    .line 256
    .line 257
    const/16 v20, 0x0

    .line 258
    .line 259
    const/16 v21, 0x0

    .line 260
    .line 261
    move-object/from16 v23, v7

    .line 262
    .line 263
    const-wide/16 v6, 0x0

    .line 264
    .line 265
    move-wide/from16 v29, v8

    .line 266
    .line 267
    move v9, v4

    .line 268
    move-wide/from16 v4, v29

    .line 269
    .line 270
    const/4 v8, 0x0

    .line 271
    move v10, v9

    .line 272
    const/4 v9, 0x0

    .line 273
    move v11, v10

    .line 274
    const/4 v10, 0x0

    .line 275
    move v13, v11

    .line 276
    const-wide/16 v11, 0x0

    .line 277
    .line 278
    move v14, v13

    .line 279
    const/4 v13, 0x0

    .line 280
    move v15, v14

    .line 281
    const/4 v14, 0x0

    .line 282
    move/from16 v17, v15

    .line 283
    .line 284
    const-wide/16 v15, 0x0

    .line 285
    .line 286
    move/from16 v18, v17

    .line 287
    .line 288
    const/16 v17, 0x0

    .line 289
    .line 290
    move/from16 v19, v18

    .line 291
    .line 292
    const/16 v18, 0x0

    .line 293
    .line 294
    move/from16 v25, v19

    .line 295
    .line 296
    const/16 v19, 0x0

    .line 297
    .line 298
    move/from16 v26, v25

    .line 299
    .line 300
    const/16 v25, 0x0

    .line 301
    .line 302
    move/from16 v28, v26

    .line 303
    .line 304
    const v26, 0x1fff8

    .line 305
    .line 306
    .line 307
    move/from16 v1, v28

    .line 308
    .line 309
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 310
    .line 311
    .line 312
    and-int/lit16 v8, v0, 0x3f0

    .line 313
    .line 314
    move-wide/from16 v3, p2

    .line 315
    .line 316
    move-wide/from16 v5, p4

    .line 317
    .line 318
    move-object/from16 v7, v23

    .line 319
    .line 320
    move/from16 v2, v27

    .line 321
    .line 322
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/player2/n0;->a(ZJJLz0/n;I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 326
    .line 327
    .line 328
    :goto_9
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    if-eqz v8, :cond_9

    .line 333
    .line 334
    new-instance v0, Lcom/apple/android/music/player2/s0;

    .line 335
    .line 336
    move-object/from16 v1, p0

    .line 337
    .line 338
    move-object/from16 v2, p1

    .line 339
    .line 340
    move-wide/from16 v3, p2

    .line 341
    .line 342
    move-wide/from16 v5, p4

    .line 343
    .line 344
    move/from16 v7, p7

    .line 345
    .line 346
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player2/s0;-><init>(LO0/i;Ljava/lang/String;JJI)V

    .line 347
    .line 348
    .line 349
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 350
    .line 351
    :cond_9
    return-void
.end method
