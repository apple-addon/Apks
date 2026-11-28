.class public final Lg8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz1/L;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lz1/L;->c:LD1/p;

    .line 2
    .line 3
    sget-object v1, LD1/p;->b:LD1/p;

    .line 4
    .line 5
    sget-object v1, LD1/p;->f:LD1/p;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    iget-object p0, p0, Lz1/L;->d:LD1/n;

    .line 14
    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    :cond_0
    move p0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget p0, p0, LD1/n;->a:I

    .line 20
    .line 21
    if-ne p0, v2, :cond_0

    .line 22
    .line 23
    move p0, v2

    .line 24
    :goto_0
    if-eqz v0, :cond_2

    .line 25
    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    return p0

    .line 30
    :cond_2
    if-eqz v0, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    if-eqz p0, :cond_4

    .line 34
    .line 35
    const/4 p0, 0x2

    .line 36
    return p0

    .line 37
    :cond_4
    return v1
.end method

.method public static final b(Ljava/lang/String;Lg8/a;Lz0/n;)Lz1/c;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const-string v4, "html"

    .line 9
    .line 10
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v4, -0xc3adc41

    .line 14
    .line 15
    .line 16
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 17
    .line 18
    .line 19
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 20
    .line 21
    invoke-interface {v2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Landroid/content/Context;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v5, v2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 29
    .line 30
    .line 31
    const v6, -0x25a0357

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    or-int/2addr v6, v7

    .line 46
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    or-int/2addr v6, v7

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-interface {v2, v7}, Lz0/n;->c(Z)Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    or-int/2addr v6, v8

    .line 57
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    if-nez v6, :cond_0

    .line 62
    .line 63
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 64
    .line 65
    if-ne v8, v6, :cond_e

    .line 66
    .line 67
    :cond_0
    sget v6, Lz1/c;->e:I

    .line 68
    .line 69
    const/4 v6, 0x6

    .line 70
    invoke-static {v0, v5, v6}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v5, LO/u;

    .line 75
    .line 76
    const/4 v6, 0x5

    .line 77
    invoke-direct {v5, v6}, LO/u;-><init>(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v5}, Lz1/c;->a(Loi/l;)Lz1/c;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object v5, v0, Lz1/c;->c:Ljava/util/ArrayList;

    .line 85
    .line 86
    if-nez v5, :cond_1

    .line 87
    .line 88
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 89
    .line 90
    :cond_1
    check-cast v5, Ljava/lang/Iterable;

    .line 91
    .line 92
    new-instance v6, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    :cond_2
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_3

    .line 106
    .line 107
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    move-object v9, v8

    .line 112
    check-cast v9, Lz1/c$d;

    .line 113
    .line 114
    iget-object v9, v9, Lz1/c$d;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v9, Lz1/L;

    .line 117
    .line 118
    invoke-static {v9}, Lg8/c;->a(Lz1/L;)I

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_2

    .line 123
    .line 124
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_4

    .line 133
    .line 134
    :goto_1
    move-object v8, v0

    .line 135
    goto/16 :goto_8

    .line 136
    .line 137
    :cond_4
    new-instance v5, Lg8/e;

    .line 138
    .line 139
    invoke-direct {v5, v1, v4}, Lg8/e;-><init>(Lg8/a;Landroid/content/Context;)V

    .line 140
    .line 141
    .line 142
    new-instance v1, Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-eqz v8, :cond_5

    .line 156
    .line 157
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    check-cast v8, Lz1/c$d;

    .line 162
    .line 163
    iget v9, v8, Lz1/c$d;->b:I

    .line 164
    .line 165
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    iget v8, v8, Lz1/c$d;->c:I

    .line 170
    .line 171
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    filled-new-array {v9, v8}, [Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    check-cast v8, Ljava/lang/Iterable;

    .line 184
    .line 185
    invoke-static {v8, v1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_5
    invoke-static {v1}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    check-cast v1, Ljava/lang/Iterable;

    .line 194
    .line 195
    invoke-static {v1}, Lbi/v;->D0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    new-instance v4, Lz1/c$b;

    .line 200
    .line 201
    invoke-direct {v4, v0}, Lz1/c$b;-><init>(Lz1/c;)V

    .line 202
    .line 203
    .line 204
    check-cast v1, Ljava/lang/Iterable;

    .line 205
    .line 206
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    if-nez v1, :cond_6

    .line 215
    .line 216
    goto/16 :goto_7

    .line 217
    .line 218
    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v9

    .line 231
    if-eqz v9, :cond_d

    .line 232
    .line 233
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    move-object v10, v9

    .line 238
    check-cast v10, Ljava/lang/Number;

    .line 239
    .line 240
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 241
    .line 242
    .line 243
    move-result v10

    .line 244
    check-cast v8, Ljava/lang/Number;

    .line 245
    .line 246
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 247
    .line 248
    .line 249
    move-result v8

    .line 250
    new-instance v11, Ljava/util/ArrayList;

    .line 251
    .line 252
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object v12

    .line 259
    :cond_7
    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result v13

    .line 263
    if-eqz v13, :cond_8

    .line 264
    .line 265
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    move-object v14, v13

    .line 270
    check-cast v14, Lz1/c$d;

    .line 271
    .line 272
    iget v15, v14, Lz1/c$d;->b:I

    .line 273
    .line 274
    if-gt v15, v8, :cond_7

    .line 275
    .line 276
    iget v14, v14, Lz1/c$d;->c:I

    .line 277
    .line 278
    if-gt v10, v14, :cond_7

    .line 279
    .line 280
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    goto :goto_4

    .line 284
    :cond_8
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 285
    .line 286
    .line 287
    move-result-object v11

    .line 288
    move v12, v7

    .line 289
    :goto_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v13

    .line 293
    if-eqz v13, :cond_9

    .line 294
    .line 295
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    check-cast v13, Lz1/c$d;

    .line 300
    .line 301
    iget-object v13, v13, Lz1/c$d;->a:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v13, Lz1/L;

    .line 304
    .line 305
    invoke-static {v13}, Lg8/c;->a(Lz1/L;)I

    .line 306
    .line 307
    .line 308
    move-result v13

    .line 309
    or-int/2addr v12, v13

    .line 310
    goto :goto_5

    .line 311
    :cond_9
    if-eqz v12, :cond_c

    .line 312
    .line 313
    new-instance v13, Lz1/L;

    .line 314
    .line 315
    and-int/lit8 v11, v12, 0x1

    .line 316
    .line 317
    if-eqz v11, :cond_a

    .line 318
    .line 319
    iget-object v11, v5, Lg8/e;->b:Lai/t;

    .line 320
    .line 321
    invoke-virtual {v11}, Lai/t;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    check-cast v11, Landroid/graphics/Typeface;

    .line 326
    .line 327
    goto :goto_6

    .line 328
    :cond_a
    iget-object v11, v5, Lg8/e;->a:Landroid/graphics/Typeface;

    .line 329
    .line 330
    :goto_6
    and-int/2addr v12, v3

    .line 331
    if-eqz v12, :cond_b

    .line 332
    .line 333
    invoke-static {v11, v3}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 334
    .line 335
    .line 336
    move-result-object v11

    .line 337
    const-string v12, "create(...)"

    .line 338
    .line 339
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :cond_b
    invoke-static {v11}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 343
    .line 344
    .line 345
    move-result-object v21

    .line 346
    const/16 v31, 0x0

    .line 347
    .line 348
    const v32, 0xffdf

    .line 349
    .line 350
    .line 351
    const-wide/16 v14, 0x0

    .line 352
    .line 353
    const-wide/16 v16, 0x0

    .line 354
    .line 355
    const/16 v18, 0x0

    .line 356
    .line 357
    const/16 v19, 0x0

    .line 358
    .line 359
    const/16 v20, 0x0

    .line 360
    .line 361
    const/16 v22, 0x0

    .line 362
    .line 363
    const-wide/16 v23, 0x0

    .line 364
    .line 365
    const/16 v25, 0x0

    .line 366
    .line 367
    const/16 v26, 0x0

    .line 368
    .line 369
    const/16 v27, 0x0

    .line 370
    .line 371
    const-wide/16 v28, 0x0

    .line 372
    .line 373
    const/16 v30, 0x0

    .line 374
    .line 375
    invoke-direct/range {v13 .. v32}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v4, v13, v8, v10}, Lz1/c$b;->a(Lz1/L;II)V

    .line 379
    .line 380
    .line 381
    :cond_c
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 382
    .line 383
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-object v8, v9

    .line 387
    goto/16 :goto_3

    .line 388
    .line 389
    :cond_d
    :goto_7
    invoke-virtual {v4}, Lz1/c$b;->i()Lz1/c;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    goto/16 :goto_1

    .line 394
    .line 395
    :goto_8
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    :cond_e
    check-cast v8, Lz1/c;

    .line 399
    .line 400
    invoke-interface {v2}, Lz0/n;->J()V

    .line 401
    .line 402
    .line 403
    invoke-interface {v2}, Lz0/n;->J()V

    .line 404
    .line 405
    .line 406
    return-object v8
.end method
