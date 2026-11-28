.class public final LSb/v2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;FLO0/i$a;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    const-string v4, "initials"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v4, -0x7b0b5b7

    .line 15
    .line 16
    .line 17
    move-object/from16 v5, p4

    .line 18
    .line 19
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v15

    .line 23
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, 0x2

    .line 32
    :goto_0
    or-int/2addr v4, v3

    .line 33
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    const/16 v6, 0x20

    .line 38
    .line 39
    if-eqz v5, :cond_1

    .line 40
    .line 41
    move v5, v6

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v5, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v4, v5

    .line 46
    and-int/lit16 v5, v3, 0x180

    .line 47
    .line 48
    if-nez v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v15, v0}, Lz0/q;->d(F)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    const/16 v5, 0x100

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v5, 0x80

    .line 60
    .line 61
    :goto_2
    or-int/2addr v4, v5

    .line 62
    :cond_3
    or-int/lit16 v4, v4, 0xc00

    .line 63
    .line 64
    and-int/lit16 v5, v4, 0x493

    .line 65
    .line 66
    const/16 v7, 0x492

    .line 67
    .line 68
    if-ne v5, v7, :cond_5

    .line 69
    .line 70
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-nez v5, :cond_4

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 78
    .line 79
    .line 80
    move-object/from16 v20, p3

    .line 81
    .line 82
    move v4, v0

    .line 83
    goto/16 :goto_a

    .line 84
    .line 85
    :cond_5
    :goto_3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 86
    .line 87
    sget-object v7, La0/h;->a:La0/g;

    .line 88
    .line 89
    invoke-static {v5, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    invoke-static {v7, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-interface {v7, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 102
    .line 103
    const/4 v9, 0x0

    .line 104
    invoke-static {v8, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    iget-wide v10, v15, Lz0/q;->T:J

    .line 109
    .line 110
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    invoke-static {v7, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 123
    .line 124
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 128
    .line 129
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 130
    .line 131
    .line 132
    iget-boolean v13, v15, Lz0/q;->S:Z

    .line 133
    .line 134
    if-eqz v13, :cond_6

    .line 135
    .line 136
    invoke-virtual {v15, v12}, Lz0/q;->H(Loi/a;)V

    .line 137
    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_6
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 141
    .line 142
    .line 143
    :goto_4
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 144
    .line 145
    invoke-static {v8, v12, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 149
    .line 150
    invoke-static {v11, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 158
    .line 159
    invoke-static {v15, v8, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 160
    .line 161
    .line 162
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 163
    .line 164
    invoke-static {v15, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 165
    .line 166
    .line 167
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 168
    .line 169
    invoke-static {v7, v8, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    const v7, -0x7184368e

    .line 173
    .line 174
    .line 175
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    and-int/lit8 v7, v4, 0x70

    .line 179
    .line 180
    const/4 v8, 0x1

    .line 181
    if-ne v7, v6, :cond_7

    .line 182
    .line 183
    move v6, v8

    .line 184
    goto :goto_5

    .line 185
    :cond_7
    move v6, v9

    .line 186
    :goto_5
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 191
    .line 192
    if-nez v6, :cond_8

    .line 193
    .line 194
    if-ne v7, v10, :cond_9

    .line 195
    .line 196
    :cond_8
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 197
    .line 198
    invoke-static {v6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    check-cast v7, Lz0/t0;

    .line 206
    .line 207
    invoke-virtual {v15, v9}, Lz0/q;->Y(Z)V

    .line 208
    .line 209
    .line 210
    if-eqz v2, :cond_b

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    if-nez v6, :cond_a

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_a
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, Ljava/lang/Boolean;

    .line 224
    .line 225
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    if-eqz v6, :cond_c

    .line 230
    .line 231
    :cond_b
    :goto_6
    move-object/from16 v20, v5

    .line 232
    .line 233
    move v0, v9

    .line 234
    goto :goto_8

    .line 235
    :cond_c
    const v6, 0x4101189d

    .line 236
    .line 237
    .line 238
    invoke-virtual {v15, v6}, Lz0/q;->P(I)V

    .line 239
    .line 240
    .line 241
    const/high16 v6, 0x3f800000    # 1.0f

    .line 242
    .line 243
    invoke-static {v5, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    sget-object v11, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 248
    .line 249
    invoke-virtual {v11}, Lj7/a;->a()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    sget-object v12, Lm1/k$a;->a:Lm1/k$a$a;

    .line 254
    .line 255
    const v13, -0x7183f324

    .line 256
    .line 257
    .line 258
    invoke-virtual {v15, v13}, Lz0/q;->P(I)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v14

    .line 269
    if-nez v13, :cond_d

    .line 270
    .line 271
    if-ne v14, v10, :cond_e

    .line 272
    .line 273
    :cond_d
    new-instance v14, LBa/W;

    .line 274
    .line 275
    const/4 v10, 0x1

    .line 276
    invoke-direct {v14, v7, v10}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v15, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    check-cast v14, Loi/l;

    .line 283
    .line 284
    invoke-virtual {v15, v9}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    shl-int/lit8 v4, v4, 0x3

    .line 288
    .line 289
    and-int/lit16 v4, v4, 0x380

    .line 290
    .line 291
    const v7, 0x30036

    .line 292
    .line 293
    .line 294
    or-int v16, v4, v7

    .line 295
    .line 296
    move-object v7, v12

    .line 297
    const/4 v12, 0x0

    .line 298
    const/4 v13, 0x0

    .line 299
    const/high16 v3, 0x3f800000    # 1.0f

    .line 300
    .line 301
    move-object v2, v6

    .line 302
    const/4 v6, 0x0

    .line 303
    move v4, v8

    .line 304
    const/4 v8, 0x0

    .line 305
    move v10, v9

    .line 306
    const/4 v9, 0x0

    .line 307
    move/from16 v17, v10

    .line 308
    .line 309
    const/4 v10, 0x0

    .line 310
    move-object/from16 v18, v5

    .line 311
    .line 312
    move-object v5, v11

    .line 313
    const/4 v11, 0x0

    .line 314
    move/from16 v19, v17

    .line 315
    .line 316
    const/16 v17, 0x0

    .line 317
    .line 318
    move-object/from16 v20, v18

    .line 319
    .line 320
    const/16 v18, 0xfd0

    .line 321
    .line 322
    move-object/from16 v4, p1

    .line 323
    .line 324
    move/from16 v0, v19

    .line 325
    .line 326
    invoke-static/range {v2 .. v18}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 330
    .line 331
    .line 332
    move/from16 v4, p2

    .line 333
    .line 334
    :goto_7
    const/4 v0, 0x1

    .line 335
    goto :goto_9

    .line 336
    :goto_8
    const v2, 0x40ff29f2

    .line 337
    .line 338
    .line 339
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 340
    .line 341
    .line 342
    and-int/lit8 v2, v4, 0xe

    .line 343
    .line 344
    shr-int/lit8 v3, v4, 0x3

    .line 345
    .line 346
    and-int/lit8 v3, v3, 0x70

    .line 347
    .line 348
    or-int/2addr v2, v3

    .line 349
    const/4 v3, 0x0

    .line 350
    move/from16 v4, p2

    .line 351
    .line 352
    invoke-static {v1, v4, v3, v15, v2}, LSb/N1;->b(Ljava/lang/String;FLO0/i$a;Lz0/n;I)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 356
    .line 357
    .line 358
    goto :goto_7

    .line 359
    :goto_9
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    :goto_a
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    if-eqz v6, :cond_f

    .line 367
    .line 368
    new-instance v0, LSb/u2;

    .line 369
    .line 370
    move-object/from16 v2, p1

    .line 371
    .line 372
    move/from16 v5, p5

    .line 373
    .line 374
    move v3, v4

    .line 375
    move-object/from16 v4, v20

    .line 376
    .line 377
    invoke-direct/range {v0 .. v5}, LSb/u2;-><init>(Ljava/lang/String;Ljava/lang/String;FLO0/i$a;I)V

    .line 378
    .line 379
    .line 380
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 381
    .line 382
    :cond_f
    return-void
.end method
