.class public final LUb/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JLV0/f0;Loi/a;LH0/h;Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v9, p4

    .line 8
    .line 9
    move-object/from16 v0, p5

    .line 10
    .line 11
    move/from16 v11, p7

    .line 12
    .line 13
    const v5, 0x51ee6909

    .line 14
    .line 15
    .line 16
    move-object/from16 v6, p6

    .line 17
    .line 18
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v12

    .line 22
    and-int/lit8 v5, v11, 0x6

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    const/4 v5, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v5, 0x2

    .line 35
    :goto_0
    or-int/2addr v5, v11

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v5, v11

    .line 38
    :goto_1
    and-int/lit8 v6, v11, 0x30

    .line 39
    .line 40
    const/16 v13, 0x20

    .line 41
    .line 42
    if-nez v6, :cond_3

    .line 43
    .line 44
    invoke-virtual {v12, v2, v3}, Lz0/q;->f(J)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    move v6, v13

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v6, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v5, v6

    .line 55
    :cond_3
    and-int/lit16 v6, v11, 0x180

    .line 56
    .line 57
    if-nez v6, :cond_5

    .line 58
    .line 59
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_4

    .line 64
    .line 65
    const/16 v6, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v6, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v5, v6

    .line 71
    :cond_5
    and-int/lit16 v6, v11, 0xc00

    .line 72
    .line 73
    if-nez v6, :cond_7

    .line 74
    .line 75
    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_6

    .line 80
    .line 81
    const/16 v6, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v6, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v5, v6

    .line 87
    :cond_7
    and-int/lit16 v6, v11, 0x6000

    .line 88
    .line 89
    if-nez v6, :cond_9

    .line 90
    .line 91
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_8

    .line 96
    .line 97
    const/16 v6, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v6, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v5, v6

    .line 103
    :cond_9
    move v14, v5

    .line 104
    and-int/lit16 v5, v14, 0x2493

    .line 105
    .line 106
    const/16 v6, 0x2492

    .line 107
    .line 108
    if-ne v5, v6, :cond_b

    .line 109
    .line 110
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_a

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_a
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_a

    .line 121
    .line 122
    :cond_b
    :goto_6
    invoke-static {v1, v4}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v15

    .line 126
    sget-object v16, LO0/i$a;->a:LO0/i$a;

    .line 127
    .line 128
    if-eqz v9, :cond_c

    .line 129
    .line 130
    const/4 v7, 0x0

    .line 131
    const/4 v8, 0x0

    .line 132
    const/4 v6, 0x0

    .line 133
    const/16 v10, 0xf

    .line 134
    .line 135
    move-object/from16 v5, v16

    .line 136
    .line 137
    invoke-static/range {v5 .. v10}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object v16

    .line 141
    move-object/from16 v6, v16

    .line 142
    .line 143
    goto :goto_7

    .line 144
    :cond_c
    move-object/from16 v5, v16

    .line 145
    .line 146
    move-object v6, v5

    .line 147
    :goto_7
    invoke-interface {v15, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    const/16 v21, 0x0

    .line 152
    .line 153
    const/16 v22, 0x0

    .line 154
    .line 155
    const/16 v17, 0x0

    .line 156
    .line 157
    const/16 v18, 0x0

    .line 158
    .line 159
    const/16 v19, 0x0

    .line 160
    .line 161
    const/16 v20, 0x0

    .line 162
    .line 163
    const v23, 0x6ffff

    .line 164
    .line 165
    .line 166
    invoke-static/range {v16 .. v23}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    const v7, -0x5da26daa

    .line 171
    .line 172
    .line 173
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 174
    .line 175
    .line 176
    and-int/lit8 v7, v14, 0x70

    .line 177
    .line 178
    const/4 v8, 0x1

    .line 179
    const/4 v9, 0x0

    .line 180
    if-ne v7, v13, :cond_d

    .line 181
    .line 182
    move v7, v8

    .line 183
    goto :goto_8

    .line 184
    :cond_d
    move v7, v9

    .line 185
    :goto_8
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    if-nez v7, :cond_e

    .line 190
    .line 191
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 192
    .line 193
    if-ne v10, v7, :cond_f

    .line 194
    .line 195
    :cond_e
    new-instance v10, LUb/s;

    .line 196
    .line 197
    invoke-direct {v10, v2, v3}, LUb/s;-><init>(J)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v12, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_f
    check-cast v10, Loi/l;

    .line 204
    .line 205
    invoke-virtual {v12, v9}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    invoke-static {v6, v10}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 213
    .line 214
    invoke-static {v7, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    iget-wide v9, v12, Lz0/q;->T:J

    .line 219
    .line 220
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 221
    .line 222
    .line 223
    move-result v9

    .line 224
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 225
    .line 226
    .line 227
    move-result-object v10

    .line 228
    invoke-static {v6, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 233
    .line 234
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 238
    .line 239
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 240
    .line 241
    .line 242
    iget-boolean v15, v12, Lz0/q;->S:Z

    .line 243
    .line 244
    if-eqz v15, :cond_10

    .line 245
    .line 246
    invoke-virtual {v12, v13}, Lz0/q;->H(Loi/a;)V

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_10
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 251
    .line 252
    .line 253
    :goto_9
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 254
    .line 255
    invoke-static {v7, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 256
    .line 257
    .line 258
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 259
    .line 260
    invoke-static {v10, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 261
    .line 262
    .line 263
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 264
    .line 265
    .line 266
    move-result-object v7

    .line 267
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 268
    .line 269
    invoke-static {v12, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 270
    .line 271
    .line 272
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 273
    .line 274
    invoke-static {v12, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 275
    .line 276
    .line 277
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 278
    .line 279
    invoke-static {v6, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    const/16 v21, 0x0

    .line 283
    .line 284
    const/16 v22, 0x0

    .line 285
    .line 286
    const/16 v17, 0x0

    .line 287
    .line 288
    const/16 v18, 0x0

    .line 289
    .line 290
    const/16 v19, 0x0

    .line 291
    .line 292
    const/16 v20, 0x0

    .line 293
    .line 294
    const v23, 0x5ffff

    .line 295
    .line 296
    .line 297
    move-object/from16 v16, v5

    .line 298
    .line 299
    invoke-static/range {v16 .. v23}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    shr-int/lit8 v6, v14, 0x9

    .line 304
    .line 305
    and-int/lit8 v6, v6, 0x70

    .line 306
    .line 307
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    invoke-virtual {v0, v5, v12, v6}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 315
    .line 316
    .line 317
    :goto_a
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    if-eqz v8, :cond_11

    .line 322
    .line 323
    new-instance v0, LUb/t;

    .line 324
    .line 325
    move-object/from16 v5, p4

    .line 326
    .line 327
    move-object/from16 v6, p5

    .line 328
    .line 329
    move v7, v11

    .line 330
    invoke-direct/range {v0 .. v7}, LUb/t;-><init>(LO0/i;JLV0/f0;Loi/a;LH0/h;I)V

    .line 331
    .line 332
    .line 333
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 334
    .line 335
    :cond_11
    return-void
.end method
