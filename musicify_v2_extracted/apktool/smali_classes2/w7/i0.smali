.class public final Lw7/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lw7/i0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static final a(LO0/i;Ln7/a$a;ZLoi/a;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    const-string v0, "modifier"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "onClickCamera"

    .line 15
    .line 16
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, 0x57c2a883

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p4

    .line 23
    .line 24
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int v0, p5, v0

    .line 38
    .line 39
    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_1

    .line 44
    .line 45
    const/16 v5, 0x20

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/16 v5, 0x10

    .line 49
    .line 50
    :goto_1
    or-int/2addr v0, v5

    .line 51
    invoke-virtual {v10, v3}, Lz0/q;->c(Z)Z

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
    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/16 v13, 0x800

    .line 68
    .line 69
    if-eqz v5, :cond_3

    .line 70
    .line 71
    move v5, v13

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
    const/16 v6, 0x492

    .line 79
    .line 80
    if-ne v5, v6, :cond_5

    .line 81
    .line 82
    invoke-virtual {v10}, Lz0/q;->j()Z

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
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_9

    .line 93
    .line 94
    :cond_5
    :goto_4
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 95
    .line 96
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Landroid/content/Context;

    .line 101
    .line 102
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 103
    .line 104
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 105
    .line 106
    const/4 v15, 0x0

    .line 107
    invoke-static {v6, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    iget-wide v7, v10, Lz0/q;->T:J

    .line 112
    .line 113
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-static {v14, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 126
    .line 127
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 131
    .line 132
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 133
    .line 134
    .line 135
    iget-boolean v12, v10, Lz0/q;->S:Z

    .line 136
    .line 137
    if-eqz v12, :cond_6

    .line 138
    .line 139
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_6
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 144
    .line 145
    .line 146
    :goto_5
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 147
    .line 148
    invoke-static {v6, v11, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 149
    .line 150
    .line 151
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 152
    .line 153
    invoke-static {v8, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 161
    .line 162
    invoke-static {v10, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 163
    .line 164
    .line 165
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 166
    .line 167
    invoke-static {v10, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 168
    .line 169
    .line 170
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 171
    .line 172
    invoke-static {v9, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 173
    .line 174
    .line 175
    sget-object v6, LS/q;->a:LS/q;

    .line 176
    .line 177
    const v7, -0x57eca38a

    .line 178
    .line 179
    .line 180
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 181
    .line 182
    .line 183
    iget-object v7, v2, Ln7/a$a;->i:Ljava/util/List;

    .line 184
    .line 185
    const/4 v8, 0x1

    .line 186
    if-nez v7, :cond_7

    .line 187
    .line 188
    :goto_6
    move v0, v15

    .line 189
    goto/16 :goto_8

    .line 190
    .line 191
    :cond_7
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-le v9, v8, :cond_8

    .line 196
    .line 197
    const v5, -0x1c625c16

    .line 198
    .line 199
    .line 200
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 201
    .line 202
    .line 203
    and-int/lit8 v0, v0, 0xe

    .line 204
    .line 205
    invoke-static {v0, v1, v7, v10}, Lw7/Z;->b(ILO0/i;Ljava/util/List;Lz0/n;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v10, v15}, Lz0/q;->Y(Z)V

    .line 209
    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_8
    const v9, -0x1c6069aa

    .line 213
    .line 214
    .line 215
    invoke-virtual {v10, v9}, Lz0/q;->P(I)V

    .line 216
    .line 217
    .line 218
    const/16 v9, 0xb4

    .line 219
    .line 220
    int-to-float v9, v9

    .line 221
    invoke-static {v1, v9}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    new-instance v11, Li6/g$a;

    .line 226
    .line 227
    invoke-direct {v11, v5}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v7, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    iput-object v5, v11, Li6/g$a;->c:Ljava/lang/Object;

    .line 235
    .line 236
    invoke-virtual {v11}, Li6/g$a;->a()Li6/g;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    move-object v7, v9

    .line 241
    const/4 v9, 0x0

    .line 242
    const/16 v11, 0x30

    .line 243
    .line 244
    move-object v12, v6

    .line 245
    const/4 v6, 0x0

    .line 246
    move/from16 v16, v8

    .line 247
    .line 248
    const/4 v8, 0x0

    .line 249
    move-object/from16 v17, v12

    .line 250
    .line 251
    const/16 v12, 0xff8

    .line 252
    .line 253
    move-object/from16 v15, v17

    .line 254
    .line 255
    invoke-static/range {v5 .. v12}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 256
    .line 257
    .line 258
    if-nez v3, :cond_c

    .line 259
    .line 260
    iget-boolean v5, v2, Ln7/a$a;->j:Z

    .line 261
    .line 262
    if-eqz v5, :cond_c

    .line 263
    .line 264
    sget-object v5, La0/h;->a:La0/g;

    .line 265
    .line 266
    invoke-static {v14, v5}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    const/16 v6, 0x40

    .line 271
    .line 272
    int-to-float v6, v6

    .line 273
    invoke-static {v5, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 278
    .line 279
    invoke-virtual {v10, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    check-cast v6, Lbc/a;

    .line 284
    .line 285
    iget-wide v6, v6, Lbc/a;->l:J

    .line 286
    .line 287
    const v8, 0x3e4ccccd    # 0.2f

    .line 288
    .line 289
    .line 290
    invoke-static {v6, v7, v8}, LV0/y;->b(JF)J

    .line 291
    .line 292
    .line 293
    move-result-wide v6

    .line 294
    sget-object v8, LV0/a0;->a:LV0/a0$a;

    .line 295
    .line 296
    invoke-static {v5, v6, v7, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 301
    .line 302
    invoke-virtual {v15, v5, v6}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    const v5, 0x51aa9e4d    # 9.1600036E10f

    .line 307
    .line 308
    .line 309
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 310
    .line 311
    .line 312
    and-int/lit16 v0, v0, 0x1c00

    .line 313
    .line 314
    if-ne v0, v13, :cond_9

    .line 315
    .line 316
    const/4 v8, 0x1

    .line 317
    goto :goto_7

    .line 318
    :cond_9
    const/4 v8, 0x0

    .line 319
    :goto_7
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-nez v8, :cond_a

    .line 324
    .line 325
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 326
    .line 327
    if-ne v0, v5, :cond_b

    .line 328
    .line 329
    :cond_a
    new-instance v0, Lw0/t2;

    .line 330
    .line 331
    const/4 v5, 0x1

    .line 332
    invoke-direct {v0, v5, v4}, Lw0/t2;-><init>(ILoi/a;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    :cond_b
    move-object v5, v0

    .line 339
    check-cast v5, Loi/a;

    .line 340
    .line 341
    const/4 v0, 0x0

    .line 342
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 343
    .line 344
    .line 345
    move-object v11, v10

    .line 346
    sget-object v10, Lw7/d;->a:LH0/h;

    .line 347
    .line 348
    const/4 v8, 0x0

    .line 349
    const/4 v9, 0x0

    .line 350
    const/4 v7, 0x0

    .line 351
    const/high16 v12, 0x180000

    .line 352
    .line 353
    const/16 v13, 0x3c

    .line 354
    .line 355
    invoke-static/range {v5 .. v13}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 356
    .line 357
    .line 358
    move-object v10, v11

    .line 359
    :cond_c
    const/4 v0, 0x0

    .line 360
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 361
    .line 362
    .line 363
    :goto_8
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 364
    .line 365
    .line 366
    const/4 v0, 0x1

    .line 367
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 368
    .line 369
    .line 370
    :goto_9
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 371
    .line 372
    .line 373
    move-result-object v6

    .line 374
    if-eqz v6, :cond_d

    .line 375
    .line 376
    new-instance v0, Lw7/h0;

    .line 377
    .line 378
    move/from16 v5, p5

    .line 379
    .line 380
    invoke-direct/range {v0 .. v5}, Lw7/h0;-><init>(LO0/i;Ln7/a$a;ZLoi/a;I)V

    .line 381
    .line 382
    .line 383
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 384
    .line 385
    :cond_d
    return-void
.end method
