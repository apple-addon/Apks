.class public final LSb/M2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/graphics/drawable/Drawable;FLjava/lang/String;Loi/a;Lz0/n;I)V
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "F",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const-string v0, "appDrawable"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onClicked"

    .line 13
    .line 14
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x494c9

    .line 18
    .line 19
    .line 20
    move-object/from16 v3, p4

    .line 21
    .line 22
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int v0, p5, v0

    .line 36
    .line 37
    invoke-virtual {v9, v2}, Lz0/q;->d(F)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const/16 v3, 0x20

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_1
    or-int/2addr v0, v3

    .line 49
    move-object/from16 v3, p2

    .line 50
    .line 51
    invoke-virtual {v9, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    const/16 v5, 0x100

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v5, 0x80

    .line 61
    .line 62
    :goto_2
    or-int/2addr v0, v5

    .line 63
    invoke-virtual {v9, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/16 v6, 0x800

    .line 68
    .line 69
    if-eqz v5, :cond_3

    .line 70
    .line 71
    move v5, v6

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/16 v5, 0x400

    .line 74
    .line 75
    :goto_3
    or-int/2addr v0, v5

    .line 76
    and-int/lit16 v5, v0, 0x493

    .line 77
    .line 78
    const/16 v7, 0x492

    .line 79
    .line 80
    if-ne v5, v7, :cond_5

    .line 81
    .line 82
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-nez v5, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_7

    .line 93
    .line 94
    :cond_5
    :goto_4
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 95
    .line 96
    invoke-static {v10, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    const v5, 0x433d2c9b

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 104
    .line 105
    .line 106
    and-int/lit16 v5, v0, 0x1c00

    .line 107
    .line 108
    const/4 v7, 0x1

    .line 109
    const/4 v8, 0x0

    .line 110
    if-ne v5, v6, :cond_6

    .line 111
    .line 112
    move v5, v7

    .line 113
    goto :goto_5

    .line 114
    :cond_6
    move v5, v8

    .line 115
    :goto_5
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    if-nez v5, :cond_7

    .line 120
    .line 121
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    if-ne v6, v5, :cond_8

    .line 124
    .line 125
    :cond_7
    new-instance v6, LCk/e0;

    .line 126
    .line 127
    const/4 v5, 0x3

    .line 128
    invoke-direct {v6, v4, v5}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_8
    move-object v15, v6

    .line 135
    check-cast v15, Loi/a;

    .line 136
    .line 137
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 138
    .line 139
    .line 140
    const/4 v13, 0x0

    .line 141
    const/4 v14, 0x0

    .line 142
    const/4 v12, 0x0

    .line 143
    const/16 v16, 0xf

    .line 144
    .line 145
    invoke-static/range {v11 .. v16}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 150
    .line 151
    sget-object v11, LS/e;->c:LS/e$l;

    .line 152
    .line 153
    const/16 v12, 0x30

    .line 154
    .line 155
    invoke-static {v11, v6, v9, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    iget-wide v11, v9, Lz0/q;->T:J

    .line 160
    .line 161
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    invoke-static {v5, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 174
    .line 175
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 179
    .line 180
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 181
    .line 182
    .line 183
    iget-boolean v14, v9, Lz0/q;->S:Z

    .line 184
    .line 185
    if-eqz v14, :cond_9

    .line 186
    .line 187
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 188
    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_9
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 192
    .line 193
    .line 194
    :goto_6
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 195
    .line 196
    invoke-static {v6, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 200
    .line 201
    invoke-static {v12, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 209
    .line 210
    invoke-static {v9, v6, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 211
    .line 212
    .line 213
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 214
    .line 215
    invoke-static {v9, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 216
    .line 217
    .line 218
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 219
    .line 220
    invoke-static {v5, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 221
    .line 222
    .line 223
    sget v12, LSb/r3;->a:F

    .line 224
    .line 225
    sget v14, LSb/r3;->b:F

    .line 226
    .line 227
    const/4 v11, 0x0

    .line 228
    const/4 v13, 0x0

    .line 229
    const/4 v15, 0x5

    .line 230
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    const/4 v6, 0x7

    .line 235
    invoke-static {v1, v8, v8, v6}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    move v8, v7

    .line 240
    move-object v7, v5

    .line 241
    new-instance v5, LV0/g;

    .line 242
    .line 243
    invoke-direct {v5, v6}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 244
    .line 245
    .line 246
    const/4 v6, 0x0

    .line 247
    move v10, v8

    .line 248
    const/4 v8, 0x0

    .line 249
    move v11, v10

    .line 250
    const/16 v10, 0x1b0

    .line 251
    .line 252
    move v12, v11

    .line 253
    const/16 v11, 0xf8

    .line 254
    .line 255
    invoke-static/range {v5 .. v11}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 256
    .line 257
    .line 258
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 259
    .line 260
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    check-cast v5, Lbc/g;

    .line 265
    .line 266
    iget-object v5, v5, Lbc/g;->B:Lg8/a;

    .line 267
    .line 268
    invoke-virtual {v5, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 269
    .line 270
    .line 271
    move-result-object v25

    .line 272
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 273
    .line 274
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    check-cast v5, Lbc/a;

    .line 279
    .line 280
    iget-wide v7, v5, Lbc/a;->z:J

    .line 281
    .line 282
    new-instance v5, LK1/h;

    .line 283
    .line 284
    const/4 v6, 0x3

    .line 285
    invoke-direct {v5, v6}, LK1/h;-><init>(I)V

    .line 286
    .line 287
    .line 288
    shr-int/lit8 v0, v0, 0x6

    .line 289
    .line 290
    and-int/lit8 v27, v0, 0xe

    .line 291
    .line 292
    const/16 v23, 0x2

    .line 293
    .line 294
    const/16 v24, 0x0

    .line 295
    .line 296
    const/4 v6, 0x0

    .line 297
    move-object/from16 v26, v9

    .line 298
    .line 299
    const-wide/16 v9, 0x0

    .line 300
    .line 301
    const/4 v11, 0x0

    .line 302
    move v0, v12

    .line 303
    const/4 v12, 0x0

    .line 304
    const/4 v13, 0x0

    .line 305
    const-wide/16 v14, 0x0

    .line 306
    .line 307
    const/16 v16, 0x0

    .line 308
    .line 309
    const-wide/16 v18, 0x0

    .line 310
    .line 311
    const/16 v20, 0x0

    .line 312
    .line 313
    const/16 v21, 0x0

    .line 314
    .line 315
    const/16 v22, 0x0

    .line 316
    .line 317
    const/high16 v28, 0x30000

    .line 318
    .line 319
    const v29, 0x17bfa

    .line 320
    .line 321
    .line 322
    move-object/from16 v17, v5

    .line 323
    .line 324
    move-object v5, v3

    .line 325
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 326
    .line 327
    .line 328
    move-object/from16 v9, v26

    .line 329
    .line 330
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 331
    .line 332
    .line 333
    :goto_7
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    if-eqz v6, :cond_a

    .line 338
    .line 339
    new-instance v0, LSb/L2;

    .line 340
    .line 341
    move-object/from16 v3, p2

    .line 342
    .line 343
    move/from16 v5, p5

    .line 344
    .line 345
    invoke-direct/range {v0 .. v5}, LSb/L2;-><init>(Landroid/graphics/drawable/Drawable;FLjava/lang/String;Loi/a;I)V

    .line 346
    .line 347
    .line 348
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 349
    .line 350
    :cond_a
    return-void
.end method
