.class public final Lu7/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LSb/z5;Loi/a;Lz0/n;I)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    const-string v2, "onClick"

    .line 10
    .line 11
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v2, 0x5a9ee75e

    .line 15
    .line 16
    .line 17
    move-object/from16 v3, p3

    .line 18
    .line 19
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v13

    .line 23
    and-int/lit8 v2, v8, 0x6

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const/4 v2, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v2, v3

    .line 37
    :goto_0
    or-int/2addr v2, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v2, v8

    .line 40
    :goto_1
    and-int/lit8 v4, v8, 0x30

    .line 41
    .line 42
    if-nez v4, :cond_3

    .line 43
    .line 44
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    const/16 v4, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v4, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v2, v4

    .line 56
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 57
    .line 58
    if-nez v4, :cond_5

    .line 59
    .line 60
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_4

    .line 65
    .line 66
    const/16 v4, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v4, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v2, v4

    .line 72
    :cond_5
    and-int/lit16 v2, v2, 0x93

    .line 73
    .line 74
    const/16 v4, 0x92

    .line 75
    .line 76
    if-ne v2, v4, :cond_7

    .line 77
    .line 78
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_6

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_6
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_7

    .line 89
    .line 90
    :cond_7
    :goto_4
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 91
    .line 92
    .line 93
    and-int/lit8 v2, v8, 0x1

    .line 94
    .line 95
    if-eqz v2, :cond_9

    .line 96
    .line 97
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_8

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_8
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 105
    .line 106
    .line 107
    :cond_9
    :goto_5
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 108
    .line 109
    .line 110
    const/high16 v2, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-static {v0, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    sget-object v5, LSb/J5;->Regular:LSb/J5;

    .line 117
    .line 118
    invoke-virtual {v1, v5}, LSb/z5;->a(LSb/J5;)J

    .line 119
    .line 120
    .line 121
    move-result-wide v9

    .line 122
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 123
    .line 124
    invoke-static {v4, v9, v10, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    sget-object v5, LS/e;->c:LS/e$l;

    .line 129
    .line 130
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 131
    .line 132
    const/4 v9, 0x0

    .line 133
    invoke-static {v5, v7, v13, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    iget-wide v9, v13, Lz0/q;->T:J

    .line 138
    .line 139
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v4, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 152
    .line 153
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 157
    .line 158
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 159
    .line 160
    .line 161
    iget-boolean v11, v13, Lz0/q;->S:Z

    .line 162
    .line 163
    if-eqz v11, :cond_a

    .line 164
    .line 165
    invoke-virtual {v13, v10}, Lz0/q;->H(Loi/a;)V

    .line 166
    .line 167
    .line 168
    goto :goto_6

    .line 169
    :cond_a
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 170
    .line 171
    .line 172
    :goto_6
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 173
    .line 174
    invoke-static {v5, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 175
    .line 176
    .line 177
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 178
    .line 179
    invoke-static {v9, v5, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 187
    .line 188
    invoke-static {v13, v5, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 189
    .line 190
    .line 191
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 192
    .line 193
    invoke-static {v13, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 194
    .line 195
    .line 196
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 197
    .line 198
    invoke-static {v4, v5, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 199
    .line 200
    .line 201
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 202
    .line 203
    invoke-static {v4, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 208
    .line 209
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    check-cast v9, Lbc/l;

    .line 214
    .line 215
    iget v9, v9, Lbc/l;->b:F

    .line 216
    .line 217
    const/4 v10, 0x0

    .line 218
    invoke-static {v5, v9, v10, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v9

    .line 222
    const/4 v3, 0x1

    .line 223
    int-to-float v10, v3

    .line 224
    const/4 v15, 0x0

    .line 225
    iget-wide v11, v1, LSb/z5;->i:J

    .line 226
    .line 227
    const/16 v14, 0x30

    .line 228
    .line 229
    invoke-static/range {v9 .. v15}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 230
    .line 231
    .line 232
    const v5, 0x7f1409e2

    .line 233
    .line 234
    .line 235
    invoke-static {v13, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 240
    .line 241
    invoke-virtual {v13, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    check-cast v5, Lbc/g;

    .line 246
    .line 247
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 248
    .line 249
    invoke-virtual {v5, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 250
    .line 251
    .line 252
    move-result-object v29

    .line 253
    iget-object v10, v1, LSb/z5;->a:Lbc/s;

    .line 254
    .line 255
    invoke-static {v4, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    const/4 v4, 0x0

    .line 260
    const/4 v5, 0x0

    .line 261
    move v11, v3

    .line 262
    const/4 v3, 0x0

    .line 263
    move-object v12, v7

    .line 264
    const/16 v7, 0xf

    .line 265
    .line 266
    invoke-static/range {v2 .. v7}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-virtual {v13, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    check-cast v3, Lbc/l;

    .line 275
    .line 276
    iget v3, v3, Lbc/l;->b:F

    .line 277
    .line 278
    const/16 v4, 0xc

    .line 279
    .line 280
    int-to-float v4, v4

    .line 281
    invoke-static {v2, v3, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    const/16 v28, 0x0

    .line 286
    .line 287
    const/16 v31, 0x0

    .line 288
    .line 289
    iget-wide v3, v10, Lbc/s;->a:J

    .line 290
    .line 291
    move-object/from16 v30, v13

    .line 292
    .line 293
    const-wide/16 v13, 0x0

    .line 294
    .line 295
    const/4 v15, 0x0

    .line 296
    const/16 v16, 0x0

    .line 297
    .line 298
    const/16 v17, 0x0

    .line 299
    .line 300
    const-wide/16 v18, 0x0

    .line 301
    .line 302
    const/16 v20, 0x0

    .line 303
    .line 304
    const/16 v21, 0x0

    .line 305
    .line 306
    const-wide/16 v22, 0x0

    .line 307
    .line 308
    const/16 v24, 0x0

    .line 309
    .line 310
    const/16 v25, 0x0

    .line 311
    .line 312
    const/16 v26, 0x0

    .line 313
    .line 314
    const/16 v27, 0x0

    .line 315
    .line 316
    const/16 v32, 0x0

    .line 317
    .line 318
    const v33, 0x1fff8

    .line 319
    .line 320
    .line 321
    move-object v10, v2

    .line 322
    move v2, v11

    .line 323
    move-wide v11, v3

    .line 324
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v13, v30

    .line 328
    .line 329
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 330
    .line 331
    .line 332
    :goto_7
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    if-eqz v2, :cond_b

    .line 337
    .line 338
    new-instance v3, Lu7/f;

    .line 339
    .line 340
    invoke-direct {v3, v0, v1, v6, v8}, Lu7/f;-><init>(LO0/i;LSb/z5;Loi/a;I)V

    .line 341
    .line 342
    .line 343
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 344
    .line 345
    :cond_b
    return-void
.end method
