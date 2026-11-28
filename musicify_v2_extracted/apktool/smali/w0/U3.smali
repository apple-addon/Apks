.class public final Lw0/U3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lb0/T0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x7

    .line 5
    const/16 v3, 0x79

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v1, v3}, Lb0/T0;-><init>(IIII)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final a(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;ICLb0/T0;LV0/f0;Lw0/u5;LS/T0;Lz0/n;I)V
    .locals 34

    .line 1
    const v0, 0x4629a2ee

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p12

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object/from16 v2, p0

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int v1, p13, v1

    .line 22
    .line 23
    const v3, 0x36c325b0

    .line 24
    .line 25
    .line 26
    or-int/2addr v1, v3

    .line 27
    move-object/from16 v10, p8

    .line 28
    .line 29
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    const/high16 v3, 0x100000

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/high16 v3, 0x80000

    .line 39
    .line 40
    :goto_1
    const v4, 0x16c32db6

    .line 41
    .line 42
    .line 43
    or-int/2addr v3, v4

    .line 44
    const v4, 0x12492493

    .line 45
    .line 46
    .line 47
    and-int v5, v1, v4

    .line 48
    .line 49
    const v6, 0x12492492

    .line 50
    .line 51
    .line 52
    const/4 v15, 0x1

    .line 53
    const/4 v7, 0x0

    .line 54
    if-ne v5, v6, :cond_2

    .line 55
    .line 56
    and-int/2addr v3, v4

    .line 57
    if-ne v3, v6, :cond_2

    .line 58
    .line 59
    move v3, v7

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move v3, v15

    .line 62
    :goto_2
    and-int/2addr v1, v15

    .line 63
    invoke-virtual {v0, v1, v3}, Lz0/q;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_7

    .line 68
    .line 69
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 70
    .line 71
    .line 72
    and-int/lit8 v1, p13, 0x1

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 84
    .line 85
    .line 86
    move-object/from16 v1, p1

    .line 87
    .line 88
    move/from16 v5, p2

    .line 89
    .line 90
    move-object/from16 v3, p3

    .line 91
    .line 92
    move-object/from16 v4, p4

    .line 93
    .line 94
    move/from16 v12, p6

    .line 95
    .line 96
    move/from16 v13, p7

    .line 97
    .line 98
    move-object/from16 v14, p9

    .line 99
    .line 100
    move-object/from16 v8, p10

    .line 101
    .line 102
    move-object/from16 v9, p11

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_4
    :goto_3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 106
    .line 107
    sget-object v3, Lw0/S5;->a:Lz0/T;

    .line 108
    .line 109
    invoke-virtual {v0, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Lz1/X;

    .line 114
    .line 115
    new-instance v4, Lw0/J5$b;

    .line 116
    .line 117
    invoke-direct {v4, v7}, Lw0/J5$b;-><init>(I)V

    .line 118
    .line 119
    .line 120
    sget-object v5, Lw0/B5;->a:Lw0/B5;

    .line 121
    .line 122
    sget-object v6, Ly0/t;->d:Ly0/J;

    .line 123
    .line 124
    invoke-static {v6, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-static {v0}, Lw0/B5;->c(Lz0/n;)Lw0/u5;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    invoke-static {v5}, Lw0/B5;->e(Lw0/B5;)LS/T0;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    const/16 v9, 0x2022

    .line 137
    .line 138
    move-object v14, v6

    .line 139
    move v13, v9

    .line 140
    move v12, v15

    .line 141
    move-object v9, v5

    .line 142
    move v5, v12

    .line 143
    :goto_4
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 144
    .line 145
    .line 146
    const v6, -0x18a074f3

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 157
    .line 158
    if-ne v6, v11, :cond_5

    .line 159
    .line 160
    invoke-static {v0}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    :cond_5
    check-cast v6, LQ/k;

    .line 165
    .line 166
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 167
    .line 168
    .line 169
    const v11, 0x624d7ce8

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v11}, Lz0/q;->P(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3}, Lz1/X;->b()J

    .line 176
    .line 177
    .line 178
    move-result-wide v16

    .line 179
    const-wide/16 v18, 0x10

    .line 180
    .line 181
    cmp-long v11, v16, v18

    .line 182
    .line 183
    if-eqz v11, :cond_6

    .line 184
    .line 185
    :goto_5
    move-wide/from16 v19, v16

    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_6
    invoke-static {v6, v0, v7}, LG4/L;->c(LQ/k;Lz0/n;I)Lz0/t0;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v11

    .line 196
    check-cast v11, Ljava/lang/Boolean;

    .line 197
    .line 198
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    invoke-virtual {v8, v5, v7, v11}, Lw0/u5;->d(ZZZ)J

    .line 203
    .line 204
    .line 205
    move-result-wide v16

    .line 206
    goto :goto_5

    .line 207
    :goto_6
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 208
    .line 209
    .line 210
    new-instance v18, Lz1/X;

    .line 211
    .line 212
    const/16 v30, 0x0

    .line 213
    .line 214
    const-wide/16 v31, 0x0

    .line 215
    .line 216
    const-wide/16 v21, 0x0

    .line 217
    .line 218
    const/16 v23, 0x0

    .line 219
    .line 220
    const/16 v24, 0x0

    .line 221
    .line 222
    const/16 v25, 0x0

    .line 223
    .line 224
    const/16 v26, 0x0

    .line 225
    .line 226
    const-wide/16 v27, 0x0

    .line 227
    .line 228
    const/16 v29, 0x0

    .line 229
    .line 230
    const v33, 0xfffffe

    .line 231
    .line 232
    .line 233
    invoke-direct/range {v18 .. v33}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v7, v18

    .line 237
    .line 238
    invoke-virtual {v3, v7}, Lz1/X;->d(Lz1/X;)Lz1/X;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    sget-object v11, Lp0/B0;->a:Lz0/T;

    .line 243
    .line 244
    iget-object v15, v8, Lw0/u5;->k:Lp0/A0;

    .line 245
    .line 246
    invoke-virtual {v11, v15}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 247
    .line 248
    .line 249
    move-result-object v15

    .line 250
    move-object v2, v1

    .line 251
    new-instance v1, Lw0/T3;

    .line 252
    .line 253
    move-object/from16 v16, v3

    .line 254
    .line 255
    move-object v3, v8

    .line 256
    move-object v11, v10

    .line 257
    move-object/from16 v8, p5

    .line 258
    .line 259
    move-object v10, v7

    .line 260
    move-object v7, v4

    .line 261
    move-object/from16 v4, p0

    .line 262
    .line 263
    invoke-direct/range {v1 .. v14}, Lw0/T3;-><init>(LO0/i$a;Lw0/u5;Lk0/e;ZLQ/k;Lw0/J5$b;LH0/h;LS/T0;Lz1/X;Lb0/T0;ICLV0/f0;)V

    .line 264
    .line 265
    .line 266
    const v4, -0x7b8e59d2

    .line 267
    .line 268
    .line 269
    const/4 v6, 0x1

    .line 270
    invoke-static {v4, v6, v1, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    const/16 v4, 0x38

    .line 275
    .line 276
    invoke-static {v15, v1, v0, v4}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 277
    .line 278
    .line 279
    move v4, v13

    .line 280
    move-object v13, v9

    .line 281
    move v9, v4

    .line 282
    move v4, v5

    .line 283
    move-object v6, v7

    .line 284
    move v8, v12

    .line 285
    move-object v11, v14

    .line 286
    move-object/from16 v5, v16

    .line 287
    .line 288
    move-object v12, v3

    .line 289
    move-object v3, v2

    .line 290
    goto :goto_7

    .line 291
    :cond_7
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 292
    .line 293
    .line 294
    move-object/from16 v3, p1

    .line 295
    .line 296
    move/from16 v4, p2

    .line 297
    .line 298
    move-object/from16 v5, p3

    .line 299
    .line 300
    move-object/from16 v6, p4

    .line 301
    .line 302
    move/from16 v8, p6

    .line 303
    .line 304
    move/from16 v9, p7

    .line 305
    .line 306
    move-object/from16 v11, p9

    .line 307
    .line 308
    move-object/from16 v12, p10

    .line 309
    .line 310
    move-object/from16 v13, p11

    .line 311
    .line 312
    :goto_7
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    if-eqz v0, :cond_8

    .line 317
    .line 318
    new-instance v1, Lw0/R3;

    .line 319
    .line 320
    move-object/from16 v2, p0

    .line 321
    .line 322
    move-object/from16 v7, p5

    .line 323
    .line 324
    move-object/from16 v10, p8

    .line 325
    .line 326
    move/from16 v14, p13

    .line 327
    .line 328
    invoke-direct/range {v1 .. v14}, Lw0/R3;-><init>(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;ICLb0/T0;LV0/f0;Lw0/u5;LS/T0;I)V

    .line 329
    .line 330
    .line 331
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 332
    .line 333
    :cond_8
    return-void
.end method
