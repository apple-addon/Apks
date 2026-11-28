.class public final LVi/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public final a(LPi/a;LEi/a;ZLQi/i;LNi/b;LVi/c0;ZLoi/l;)Luj/z;
    .locals 6

    .line 1
    new-instance v0, LVi/a0;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v1, p2

    .line 5
    move v2, p3

    .line 6
    move-object v3, p4

    .line 7
    move-object v4, p5

    .line 8
    invoke-direct/range {v0 .. v5}, LVi/a0;-><init>(LEi/l;ZLQi/i;LNi/b;Z)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p8, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Luj/z;

    .line 16
    .line 17
    invoke-interface {p1}, LEi/b;->k()Ljava/util/Collection;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string p3, "getOverriddenDescriptors(...)"

    .line 22
    .line 23
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p1, Ljava/lang/Iterable;

    .line 27
    .line 28
    new-instance p3, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/16 p4, 0xa

    .line 31
    .line 32
    invoke-static {p1, p4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, LEi/b;

    .line 54
    .line 55
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p8, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Luj/z;

    .line 63
    .line 64
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    move-object p4, p6

    .line 69
    move p5, p7

    .line 70
    move-object p1, v0

    .line 71
    invoke-virtual/range {p0 .. p5}, LVi/Y;->b(LVi/a0;Luj/z;Ljava/util/List;LVi/c0;Z)Luj/z;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method

.method public final b(LVi/a0;Luj/z;Ljava/util/List;LVi/c0;Z)Luj/z;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVi/a0;",
            "Luj/z;",
            "Ljava/util/List<",
            "+",
            "Luj/z;",
            ">;",
            "LVi/c0;",
            "Z)",
            "Luj/z;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    check-cast v4, Ljava/lang/Iterable;

    .line 8
    .line 9
    const-string v5, "<this>"

    .line 10
    .line 11
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual/range {p1 .. p2}, LVi/d;->d(Lxj/f;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    new-instance v6, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v7, 0xa

    .line 21
    .line 22
    invoke-static {v4, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    if-eqz v8, :cond_0

    .line 38
    .line 39
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    check-cast v8, Lxj/f;

    .line 44
    .line 45
    invoke-virtual {v0, v8}, LVi/d;->d(Lxj/f;)Ljava/util/ArrayList;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v7, v0, LVi/a0;->c:LQi/i;

    .line 54
    .line 55
    iget-boolean v8, v0, LVi/a0;->b:Z

    .line 56
    .line 57
    if-eqz v8, :cond_3

    .line 58
    .line 59
    instance-of v9, v4, Ljava/util/Collection;

    .line 60
    .line 61
    if-eqz v9, :cond_1

    .line 62
    .line 63
    move-object v9, v4

    .line 64
    check-cast v9, Ljava/util/Collection;

    .line 65
    .line 66
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    if-eqz v9, :cond_1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    if-eqz v9, :cond_3

    .line 82
    .line 83
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    check-cast v9, Lxj/f;

    .line 88
    .line 89
    const-string v10, "other"

    .line 90
    .line 91
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v10, v7, LQi/i;->a:LQi/c;

    .line 95
    .line 96
    check-cast v9, Luj/z;

    .line 97
    .line 98
    iget-object v10, v10, LQi/c;->u:Lvj/o;

    .line 99
    .line 100
    invoke-virtual {v10, v1, v9}, Lvj/o;->c(Luj/z;Luj/z;)Z

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    if-nez v9, :cond_2

    .line 105
    .line 106
    const/4 v4, 0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_3
    :goto_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    :goto_2
    new-array v9, v4, [LVi/h;

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    :goto_3
    if-ge v10, v4, :cond_51

    .line 116
    .line 117
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    check-cast v11, LVi/d$a;

    .line 122
    .line 123
    iget-object v12, v11, LVi/d$a;->a:Lxj/f;

    .line 124
    .line 125
    sget-object v13, Lvj/r;->a:Lvj/r;

    .line 126
    .line 127
    iget-object v15, v0, LVi/a0;->a:LEi/l;

    .line 128
    .line 129
    iget-object v2, v11, LVi/d$a;->c:Lxj/l;

    .line 130
    .line 131
    if-nez v12, :cond_6

    .line 132
    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    instance-of v12, v2, LEi/g0;

    .line 136
    .line 137
    if-eqz v12, :cond_4

    .line 138
    .line 139
    move-object v12, v2

    .line 140
    check-cast v12, LEi/g0;

    .line 141
    .line 142
    invoke-interface {v12}, LEi/g0;->B()Luj/p0;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    const-string v3, "getVariance(...)"

    .line 147
    .line 148
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v12}, Lxj/n;->a(Luj/p0;)Lxj/q;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    goto :goto_4

    .line 156
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string v1, "ClassicTypeSystemContext couldn\'t handle: "

    .line 159
    .line 160
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v1, ", "

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 176
    .line 177
    invoke-static {v2, v1, v0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v1

    .line 191
    :cond_5
    const/4 v3, 0x0

    .line 192
    :goto_4
    sget-object v12, Lxj/q;->IN:Lxj/q;

    .line 193
    .line 194
    if-ne v3, v12, :cond_6

    .line 195
    .line 196
    sget-object v2, LVi/h;->e:LVi/h;

    .line 197
    .line 198
    move/from16 v18, v4

    .line 199
    .line 200
    move-object/from16 v20, v5

    .line 201
    .line 202
    move-object/from16 v22, v6

    .line 203
    .line 204
    move-object/from16 v24, v7

    .line 205
    .line 206
    move/from16 v23, v8

    .line 207
    .line 208
    const/4 v8, 0x0

    .line 209
    goto/16 :goto_26

    .line 210
    .line 211
    :cond_6
    if-nez v2, :cond_7

    .line 212
    .line 213
    const/4 v3, 0x1

    .line 214
    goto :goto_5

    .line 215
    :cond_7
    const/4 v3, 0x0

    .line 216
    :goto_5
    sget-object v12, Lbi/x;->a:Lbi/x;

    .line 217
    .line 218
    iget-object v14, v11, LVi/d$a;->a:Lxj/f;

    .line 219
    .line 220
    if-eqz v14, :cond_8

    .line 221
    .line 222
    move-object/from16 v17, v14

    .line 223
    .line 224
    check-cast v17, Luj/z;

    .line 225
    .line 226
    invoke-virtual/range {v17 .. v17}, Luj/z;->getAnnotations()LFi/g;

    .line 227
    .line 228
    .line 229
    move-result-object v17

    .line 230
    move-object/from16 v1, v17

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_8
    move-object v1, v12

    .line 234
    :goto_6
    if-eqz v14, :cond_9

    .line 235
    .line 236
    invoke-virtual {v13, v14}, Lvj/r;->p0(Lxj/f;)Luj/Y;

    .line 237
    .line 238
    .line 239
    move-result-object v14

    .line 240
    if-eqz v14, :cond_9

    .line 241
    .line 242
    invoke-static {v14}, Lvj/b$a;->q(Lxj/k;)LEi/g0;

    .line 243
    .line 244
    .line 245
    move-result-object v14

    .line 246
    :goto_7
    move/from16 v17, v3

    .line 247
    .line 248
    goto :goto_8

    .line 249
    :cond_9
    const/4 v14, 0x0

    .line 250
    goto :goto_7

    .line 251
    :goto_8
    sget-object v3, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 252
    .line 253
    move/from16 v18, v4

    .line 254
    .line 255
    iget-object v4, v0, LVi/a0;->d:LNi/b;

    .line 256
    .line 257
    if-ne v4, v3, :cond_a

    .line 258
    .line 259
    const/4 v3, 0x1

    .line 260
    goto :goto_9

    .line 261
    :cond_a
    const/4 v3, 0x0

    .line 262
    :goto_9
    if-nez v17, :cond_b

    .line 263
    .line 264
    move/from16 v19, v3

    .line 265
    .line 266
    goto :goto_a

    .line 267
    :cond_b
    move/from16 v19, v3

    .line 268
    .line 269
    if-nez v3, :cond_c

    .line 270
    .line 271
    iget-object v3, v7, LQi/i;->a:LQi/c;

    .line 272
    .line 273
    iget-object v3, v3, LQi/c;->t:LQi/d;

    .line 274
    .line 275
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    :cond_c
    if-eqz v15, :cond_d

    .line 279
    .line 280
    invoke-interface {v15}, LFi/a;->getAnnotations()LFi/g;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    if-eqz v3, :cond_d

    .line 285
    .line 286
    move-object v12, v3

    .line 287
    :cond_d
    invoke-static {v12, v1}, Lbi/v;->s0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    :goto_a
    invoke-virtual {v0}, LVi/a0;->e()LNi/c;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    move-object/from16 v20, v1

    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    :goto_b
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    .line 307
    .line 308
    move-result v21

    .line 309
    if-eqz v21, :cond_11

    .line 310
    .line 311
    move-object/from16 v21, v4

    .line 312
    .line 313
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    invoke-virtual {v3, v4}, LNi/c;->d(Ljava/lang/Object;)Ldj/c;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    sget-object v22, LNi/C;->n:Ljava/util/Set;

    .line 322
    .line 323
    move-object/from16 v23, v3

    .line 324
    .line 325
    move-object/from16 v3, v22

    .line 326
    .line 327
    check-cast v3, Ljava/lang/Iterable;

    .line 328
    .line 329
    invoke-static {v3, v4}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    if-eqz v3, :cond_e

    .line 334
    .line 335
    sget-object v3, LVi/i;->READ_ONLY:LVi/i;

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :cond_e
    sget-object v3, LNi/C;->o:Ljava/util/Set;

    .line 339
    .line 340
    check-cast v3, Ljava/lang/Iterable;

    .line 341
    .line 342
    invoke-static {v3, v4}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    if-eqz v3, :cond_10

    .line 347
    .line 348
    sget-object v3, LVi/i;->MUTABLE:LVi/i;

    .line 349
    .line 350
    :goto_c
    if-eqz v1, :cond_f

    .line 351
    .line 352
    if-eq v1, v3, :cond_f

    .line 353
    .line 354
    const/4 v1, 0x0

    .line 355
    goto :goto_d

    .line 356
    :cond_f
    move-object v1, v3

    .line 357
    :cond_10
    move-object/from16 v4, v21

    .line 358
    .line 359
    move-object/from16 v3, v23

    .line 360
    .line 361
    goto :goto_b

    .line 362
    :cond_11
    move-object/from16 v21, v4

    .line 363
    .line 364
    :goto_d
    invoke-virtual {v0}, LVi/a0;->e()LNi/c;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    new-instance v4, LVi/a;

    .line 369
    .line 370
    invoke-direct {v4, v0, v11}, LVi/a;-><init>(LVi/a0;LVi/d$a;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    invoke-interface/range {v20 .. v20}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    move-object/from16 v20, v5

    .line 381
    .line 382
    const/4 v5, 0x0

    .line 383
    :goto_e
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 384
    .line 385
    .line 386
    move-result v22

    .line 387
    if-eqz v22, :cond_1d

    .line 388
    .line 389
    move-object/from16 v22, v6

    .line 390
    .line 391
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v6

    .line 395
    invoke-virtual {v4, v6}, LVi/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v23

    .line 399
    check-cast v23, Ljava/lang/Boolean;

    .line 400
    .line 401
    move-object/from16 v24, v7

    .line 402
    .line 403
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Boolean;->booleanValue()Z

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    invoke-virtual {v3, v6, v7}, LNi/a;->h(Ljava/lang/Object;Z)LVi/l;

    .line 408
    .line 409
    .line 410
    move-result-object v7

    .line 411
    if-eqz v7, :cond_12

    .line 412
    .line 413
    move-object/from16 p3, v3

    .line 414
    .line 415
    move/from16 v23, v8

    .line 416
    .line 417
    :goto_f
    const/4 v8, 0x0

    .line 418
    goto :goto_14

    .line 419
    :cond_12
    invoke-virtual {v3, v6}, LNi/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v7

    .line 423
    if-nez v7, :cond_14

    .line 424
    .line 425
    move/from16 v23, v8

    .line 426
    .line 427
    :cond_13
    move-object/from16 p3, v3

    .line 428
    .line 429
    const/4 v8, 0x0

    .line 430
    goto :goto_13

    .line 431
    :cond_14
    invoke-virtual {v3, v6}, LNi/a;->i(Ljava/lang/Object;)LNi/F;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    if-eqz v6, :cond_15

    .line 436
    .line 437
    goto :goto_10

    .line 438
    :cond_15
    iget-object v6, v3, LNi/a;->a:LNi/w;

    .line 439
    .line 440
    iget-object v6, v6, LNi/w;->a:LNi/z;

    .line 441
    .line 442
    iget-object v6, v6, LNi/z;->a:LNi/F;

    .line 443
    .line 444
    :goto_10
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    move/from16 v23, v8

    .line 448
    .line 449
    sget-object v8, LNi/F;->IGNORE:LNi/F;

    .line 450
    .line 451
    if-ne v6, v8, :cond_16

    .line 452
    .line 453
    move-object/from16 p3, v3

    .line 454
    .line 455
    const/4 v7, 0x0

    .line 456
    goto :goto_f

    .line 457
    :cond_16
    invoke-virtual {v4, v7}, LVi/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v8

    .line 461
    check-cast v8, Ljava/lang/Boolean;

    .line 462
    .line 463
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 464
    .line 465
    .line 466
    move-result v8

    .line 467
    invoke-virtual {v3, v7, v8}, LNi/a;->h(Ljava/lang/Object;Z)LVi/l;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    if-eqz v7, :cond_13

    .line 472
    .line 473
    sget-object v8, LNi/F;->WARN:LNi/F;

    .line 474
    .line 475
    if-ne v6, v8, :cond_17

    .line 476
    .line 477
    const/4 v6, 0x1

    .line 478
    :goto_11
    move-object/from16 p3, v3

    .line 479
    .line 480
    const/4 v3, 0x1

    .line 481
    const/4 v8, 0x0

    .line 482
    goto :goto_12

    .line 483
    :cond_17
    const/4 v6, 0x0

    .line 484
    goto :goto_11

    .line 485
    :goto_12
    invoke-static {v7, v8, v6, v3}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 486
    .line 487
    .line 488
    move-result-object v7

    .line 489
    goto :goto_14

    .line 490
    :goto_13
    move-object v7, v8

    .line 491
    :goto_14
    if-nez v5, :cond_18

    .line 492
    .line 493
    goto :goto_15

    .line 494
    :cond_18
    if-eqz v7, :cond_1c

    .line 495
    .line 496
    invoke-virtual {v7, v5}, LVi/l;->equals(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    if-eqz v3, :cond_19

    .line 501
    .line 502
    goto :goto_16

    .line 503
    :cond_19
    iget-boolean v3, v5, LVi/l;->b:Z

    .line 504
    .line 505
    iget-boolean v6, v7, LVi/l;->b:Z

    .line 506
    .line 507
    if-eqz v6, :cond_1a

    .line 508
    .line 509
    if-nez v3, :cond_1a

    .line 510
    .line 511
    goto :goto_16

    .line 512
    :cond_1a
    if-nez v6, :cond_1b

    .line 513
    .line 514
    if-eqz v3, :cond_1b

    .line 515
    .line 516
    :goto_15
    move-object v5, v7

    .line 517
    goto :goto_16

    .line 518
    :cond_1b
    move-object v5, v8

    .line 519
    goto :goto_17

    .line 520
    :cond_1c
    :goto_16
    move-object/from16 v3, p3

    .line 521
    .line 522
    move-object/from16 v6, v22

    .line 523
    .line 524
    move/from16 v8, v23

    .line 525
    .line 526
    move-object/from16 v7, v24

    .line 527
    .line 528
    goto/16 :goto_e

    .line 529
    .line 530
    :cond_1d
    move-object/from16 v22, v6

    .line 531
    .line 532
    move-object/from16 v24, v7

    .line 533
    .line 534
    move/from16 v23, v8

    .line 535
    .line 536
    const/4 v8, 0x0

    .line 537
    :goto_17
    if-eqz v5, :cond_1f

    .line 538
    .line 539
    new-instance v2, LVi/h;

    .line 540
    .line 541
    sget-object v3, LVi/k;->NOT_NULL:LVi/k;

    .line 542
    .line 543
    iget-object v4, v5, LVi/l;->a:LVi/k;

    .line 544
    .line 545
    if-ne v4, v3, :cond_1e

    .line 546
    .line 547
    if-eqz v14, :cond_1e

    .line 548
    .line 549
    const/4 v3, 0x1

    .line 550
    goto :goto_18

    .line 551
    :cond_1e
    const/4 v3, 0x0

    .line 552
    :goto_18
    iget-boolean v5, v5, LVi/l;->b:Z

    .line 553
    .line 554
    invoke-direct {v2, v4, v1, v3, v5}, LVi/h;-><init>(LVi/k;LVi/i;ZZ)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_26

    .line 558
    .line 559
    :cond_1f
    if-nez v17, :cond_21

    .line 560
    .line 561
    if-eqz v19, :cond_20

    .line 562
    .line 563
    goto :goto_19

    .line 564
    :cond_20
    sget-object v4, LNi/b;->TYPE_USE:LNi/b;

    .line 565
    .line 566
    goto :goto_1a

    .line 567
    :cond_21
    :goto_19
    move-object/from16 v4, v21

    .line 568
    .line 569
    :goto_1a
    iget-object v3, v11, LVi/d$a;->b:LNi/x;

    .line 570
    .line 571
    if-eqz v3, :cond_22

    .line 572
    .line 573
    iget-object v3, v3, LNi/x;->a:Ljava/util/EnumMap;

    .line 574
    .line 575
    invoke-virtual {v3, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v3

    .line 579
    check-cast v3, LNi/q;

    .line 580
    .line 581
    goto :goto_1b

    .line 582
    :cond_22
    move-object v3, v8

    .line 583
    :goto_1b
    if-eqz v14, :cond_23

    .line 584
    .line 585
    invoke-virtual {v0, v14}, LVi/d;->b(Lxj/l;)LVi/l;

    .line 586
    .line 587
    .line 588
    move-result-object v4

    .line 589
    goto :goto_1c

    .line 590
    :cond_23
    move-object v4, v8

    .line 591
    :goto_1c
    const/4 v5, 0x2

    .line 592
    if-eqz v4, :cond_24

    .line 593
    .line 594
    sget-object v6, LVi/k;->NOT_NULL:LVi/k;

    .line 595
    .line 596
    const/4 v7, 0x0

    .line 597
    invoke-static {v4, v6, v7, v5}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 598
    .line 599
    .line 600
    move-result-object v6

    .line 601
    goto :goto_1d

    .line 602
    :cond_24
    if-eqz v3, :cond_25

    .line 603
    .line 604
    iget-object v6, v3, LNi/q;->a:LVi/l;

    .line 605
    .line 606
    goto :goto_1d

    .line 607
    :cond_25
    move-object v6, v8

    .line 608
    :goto_1d
    if-eqz v4, :cond_26

    .line 609
    .line 610
    iget-object v4, v4, LVi/l;->a:LVi/k;

    .line 611
    .line 612
    goto :goto_1e

    .line 613
    :cond_26
    move-object v4, v8

    .line 614
    :goto_1e
    sget-object v7, LVi/k;->NOT_NULL:LVi/k;

    .line 615
    .line 616
    if-eq v4, v7, :cond_28

    .line 617
    .line 618
    if-eqz v14, :cond_27

    .line 619
    .line 620
    if-eqz v3, :cond_27

    .line 621
    .line 622
    iget-boolean v3, v3, LNi/q;->c:Z

    .line 623
    .line 624
    const/4 v4, 0x1

    .line 625
    if-ne v3, v4, :cond_27

    .line 626
    .line 627
    goto :goto_1f

    .line 628
    :cond_27
    const/4 v3, 0x0

    .line 629
    goto :goto_20

    .line 630
    :cond_28
    :goto_1f
    const/4 v3, 0x1

    .line 631
    :goto_20
    if-eqz v2, :cond_29

    .line 632
    .line 633
    invoke-virtual {v0, v2}, LVi/d;->b(Lxj/l;)LVi/l;

    .line 634
    .line 635
    .line 636
    move-result-object v2

    .line 637
    if-eqz v2, :cond_29

    .line 638
    .line 639
    sget-object v4, LVi/k;->NULLABLE:LVi/k;

    .line 640
    .line 641
    iget-object v7, v2, LVi/l;->a:LVi/k;

    .line 642
    .line 643
    if-ne v7, v4, :cond_2a

    .line 644
    .line 645
    sget-object v4, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 646
    .line 647
    const/4 v7, 0x0

    .line 648
    invoke-static {v2, v4, v7, v5}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    goto :goto_21

    .line 653
    :cond_29
    move-object v2, v8

    .line 654
    :cond_2a
    :goto_21
    if-nez v2, :cond_2b

    .line 655
    .line 656
    goto :goto_23

    .line 657
    :cond_2b
    if-nez v6, :cond_2c

    .line 658
    .line 659
    goto :goto_22

    .line 660
    :cond_2c
    iget-boolean v4, v6, LVi/l;->b:Z

    .line 661
    .line 662
    iget-boolean v5, v2, LVi/l;->b:Z

    .line 663
    .line 664
    if-eqz v5, :cond_2d

    .line 665
    .line 666
    if-nez v4, :cond_2d

    .line 667
    .line 668
    goto :goto_23

    .line 669
    :cond_2d
    if-nez v5, :cond_2e

    .line 670
    .line 671
    if-eqz v4, :cond_2e

    .line 672
    .line 673
    goto :goto_22

    .line 674
    :cond_2e
    iget-object v4, v2, LVi/l;->a:LVi/k;

    .line 675
    .line 676
    iget-object v5, v6, LVi/l;->a:LVi/k;

    .line 677
    .line 678
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 679
    .line 680
    .line 681
    move-result v7

    .line 682
    if-gez v7, :cond_2f

    .line 683
    .line 684
    goto :goto_23

    .line 685
    :cond_2f
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    if-lez v4, :cond_30

    .line 690
    .line 691
    :goto_22
    move-object v6, v2

    .line 692
    :cond_30
    :goto_23
    new-instance v2, LVi/h;

    .line 693
    .line 694
    if-eqz v6, :cond_31

    .line 695
    .line 696
    iget-object v4, v6, LVi/l;->a:LVi/k;

    .line 697
    .line 698
    goto :goto_24

    .line 699
    :cond_31
    move-object v4, v8

    .line 700
    :goto_24
    if-eqz v6, :cond_32

    .line 701
    .line 702
    iget-boolean v5, v6, LVi/l;->b:Z

    .line 703
    .line 704
    const/4 v6, 0x1

    .line 705
    if-ne v5, v6, :cond_32

    .line 706
    .line 707
    const/4 v5, 0x1

    .line 708
    goto :goto_25

    .line 709
    :cond_32
    const/4 v5, 0x0

    .line 710
    :goto_25
    invoke-direct {v2, v4, v1, v3, v5}, LVi/h;-><init>(LVi/k;LVi/i;ZZ)V

    .line 711
    .line 712
    .line 713
    :goto_26
    new-instance v1, Ljava/util/ArrayList;

    .line 714
    .line 715
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 716
    .line 717
    .line 718
    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 719
    .line 720
    .line 721
    move-result-object v3

    .line 722
    :cond_33
    :goto_27
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 723
    .line 724
    .line 725
    move-result v4

    .line 726
    if-eqz v4, :cond_3c

    .line 727
    .line 728
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v4

    .line 732
    check-cast v4, Ljava/util/List;

    .line 733
    .line 734
    invoke-static {v10, v4}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v4

    .line 738
    check-cast v4, LVi/d$a;

    .line 739
    .line 740
    if-eqz v4, :cond_3b

    .line 741
    .line 742
    iget-object v4, v4, LVi/d$a;->a:Lxj/f;

    .line 743
    .line 744
    if-eqz v4, :cond_3b

    .line 745
    .line 746
    invoke-static {v4}, LVi/d;->c(Lxj/f;)LVi/k;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    if-nez v5, :cond_35

    .line 751
    .line 752
    move-object v6, v4

    .line 753
    check-cast v6, Luj/z;

    .line 754
    .line 755
    invoke-static {v6}, LP0/o;->j(Luj/z;)Luj/z;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    if-eqz v6, :cond_34

    .line 760
    .line 761
    invoke-static {v6}, LVi/d;->c(Lxj/f;)LVi/k;

    .line 762
    .line 763
    .line 764
    move-result-object v6

    .line 765
    goto :goto_28

    .line 766
    :cond_34
    move-object v6, v8

    .line 767
    goto :goto_28

    .line 768
    :cond_35
    move-object v6, v5

    .line 769
    :goto_28
    sget-object v7, LDi/c;->a:Ljava/lang/String;

    .line 770
    .line 771
    invoke-virtual {v13, v4}, Lvj/r;->s(Lxj/f;)Luj/H;

    .line 772
    .line 773
    .line 774
    move-result-object v7

    .line 775
    invoke-virtual {v0, v7}, LVi/a0;->f(Luj/H;)Ldj/d;

    .line 776
    .line 777
    .line 778
    move-result-object v7

    .line 779
    sget-object v11, LDi/c;->k:Ljava/util/HashMap;

    .line 780
    .line 781
    invoke-virtual {v11, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 782
    .line 783
    .line 784
    move-result v7

    .line 785
    if-eqz v7, :cond_36

    .line 786
    .line 787
    sget-object v7, LVi/i;->READ_ONLY:LVi/i;

    .line 788
    .line 789
    goto :goto_29

    .line 790
    :cond_36
    invoke-virtual {v13, v4}, Lvj/r;->U(Lxj/f;)Luj/H;

    .line 791
    .line 792
    .line 793
    move-result-object v7

    .line 794
    invoke-virtual {v0, v7}, LVi/a0;->f(Luj/H;)Ldj/d;

    .line 795
    .line 796
    .line 797
    move-result-object v7

    .line 798
    sget-object v11, LDi/c;->j:Ljava/util/HashMap;

    .line 799
    .line 800
    invoke-virtual {v11, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    move-result v7

    .line 804
    if-eqz v7, :cond_37

    .line 805
    .line 806
    sget-object v7, LVi/i;->MUTABLE:LVi/i;

    .line 807
    .line 808
    goto :goto_29

    .line 809
    :cond_37
    move-object v7, v8

    .line 810
    :goto_29
    invoke-virtual {v13, v4}, Lvj/r;->Q(Lxj/f;)Z

    .line 811
    .line 812
    .line 813
    move-result v11

    .line 814
    if-nez v11, :cond_39

    .line 815
    .line 816
    check-cast v4, Luj/z;

    .line 817
    .line 818
    invoke-virtual {v4}, Luj/z;->K0()Luj/o0;

    .line 819
    .line 820
    .line 821
    move-result-object v4

    .line 822
    instance-of v4, v4, LVi/j;

    .line 823
    .line 824
    if-eqz v4, :cond_38

    .line 825
    .line 826
    goto :goto_2a

    .line 827
    :cond_38
    const/4 v4, 0x0

    .line 828
    goto :goto_2b

    .line 829
    :cond_39
    :goto_2a
    const/4 v4, 0x1

    .line 830
    :goto_2b
    new-instance v11, LVi/h;

    .line 831
    .line 832
    if-eq v6, v5, :cond_3a

    .line 833
    .line 834
    const/4 v5, 0x1

    .line 835
    goto :goto_2c

    .line 836
    :cond_3a
    const/4 v5, 0x0

    .line 837
    :goto_2c
    invoke-direct {v11, v6, v7, v4, v5}, LVi/h;-><init>(LVi/k;LVi/i;ZZ)V

    .line 838
    .line 839
    .line 840
    goto :goto_2d

    .line 841
    :cond_3b
    move-object v11, v8

    .line 842
    :goto_2d
    if-eqz v11, :cond_33

    .line 843
    .line 844
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 845
    .line 846
    .line 847
    goto :goto_27

    .line 848
    :cond_3c
    if-nez v10, :cond_3d

    .line 849
    .line 850
    if-eqz v23, :cond_3d

    .line 851
    .line 852
    const/4 v3, 0x1

    .line 853
    goto :goto_2e

    .line 854
    :cond_3d
    const/4 v3, 0x0

    .line 855
    :goto_2e
    if-nez v10, :cond_3e

    .line 856
    .line 857
    instance-of v4, v15, LEi/n0;

    .line 858
    .line 859
    if-eqz v4, :cond_3e

    .line 860
    .line 861
    check-cast v15, LEi/n0;

    .line 862
    .line 863
    invoke-interface {v15}, LEi/n0;->t0()Luj/z;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    if-eqz v4, :cond_3e

    .line 868
    .line 869
    const/4 v4, 0x1

    .line 870
    goto :goto_2f

    .line 871
    :cond_3e
    const/4 v4, 0x0

    .line 872
    :goto_2f
    new-instance v5, Ljava/util/ArrayList;

    .line 873
    .line 874
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 878
    .line 879
    .line 880
    move-result-object v6

    .line 881
    :cond_3f
    :goto_30
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 882
    .line 883
    .line 884
    move-result v7

    .line 885
    if-eqz v7, :cond_41

    .line 886
    .line 887
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v7

    .line 891
    check-cast v7, LVi/h;

    .line 892
    .line 893
    iget-boolean v11, v7, LVi/h;->d:Z

    .line 894
    .line 895
    if-eqz v11, :cond_40

    .line 896
    .line 897
    move-object v7, v8

    .line 898
    goto :goto_31

    .line 899
    :cond_40
    iget-object v7, v7, LVi/h;->a:LVi/k;

    .line 900
    .line 901
    :goto_31
    if-eqz v7, :cond_3f

    .line 902
    .line 903
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 904
    .line 905
    .line 906
    goto :goto_30

    .line 907
    :cond_41
    invoke-static {v5}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 908
    .line 909
    .line 910
    move-result-object v5

    .line 911
    iget-boolean v6, v2, LVi/h;->d:Z

    .line 912
    .line 913
    iget-object v7, v2, LVi/h;->a:LVi/k;

    .line 914
    .line 915
    if-eqz v6, :cond_42

    .line 916
    .line 917
    move-object v6, v8

    .line 918
    goto :goto_32

    .line 919
    :cond_42
    move-object v6, v7

    .line 920
    :goto_32
    sget-object v11, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 921
    .line 922
    if-ne v6, v11, :cond_43

    .line 923
    .line 924
    goto :goto_33

    .line 925
    :cond_43
    sget-object v11, LVi/k;->NOT_NULL:LVi/k;

    .line 926
    .line 927
    sget-object v12, LVi/k;->NULLABLE:LVi/k;

    .line 928
    .line 929
    invoke-static {v5, v11, v12, v6, v3}, Lcom/apple/android/music/library3/librarypin/j;->h(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    .line 930
    .line 931
    .line 932
    move-result-object v5

    .line 933
    move-object v11, v5

    .line 934
    check-cast v11, LVi/k;

    .line 935
    .line 936
    :goto_33
    if-nez v11, :cond_47

    .line 937
    .line 938
    new-instance v5, Ljava/util/ArrayList;

    .line 939
    .line 940
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 941
    .line 942
    .line 943
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 944
    .line 945
    .line 946
    move-result-object v6

    .line 947
    :cond_44
    :goto_34
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 948
    .line 949
    .line 950
    move-result v12

    .line 951
    if-eqz v12, :cond_45

    .line 952
    .line 953
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 954
    .line 955
    .line 956
    move-result-object v12

    .line 957
    check-cast v12, LVi/h;

    .line 958
    .line 959
    iget-object v12, v12, LVi/h;->a:LVi/k;

    .line 960
    .line 961
    if-eqz v12, :cond_44

    .line 962
    .line 963
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 964
    .line 965
    .line 966
    goto :goto_34

    .line 967
    :cond_45
    invoke-static {v5}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 968
    .line 969
    .line 970
    move-result-object v5

    .line 971
    sget-object v6, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 972
    .line 973
    if-ne v7, v6, :cond_46

    .line 974
    .line 975
    goto :goto_35

    .line 976
    :cond_46
    sget-object v6, LVi/k;->NOT_NULL:LVi/k;

    .line 977
    .line 978
    sget-object v12, LVi/k;->NULLABLE:LVi/k;

    .line 979
    .line 980
    invoke-static {v5, v6, v12, v7, v3}, Lcom/apple/android/music/library3/librarypin/j;->h(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    .line 981
    .line 982
    .line 983
    move-result-object v5

    .line 984
    move-object v6, v5

    .line 985
    check-cast v6, LVi/k;

    .line 986
    .line 987
    goto :goto_35

    .line 988
    :cond_47
    move-object v6, v11

    .line 989
    :goto_35
    new-instance v5, Ljava/util/ArrayList;

    .line 990
    .line 991
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 995
    .line 996
    .line 997
    move-result-object v7

    .line 998
    :cond_48
    :goto_36
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 999
    .line 1000
    .line 1001
    move-result v12

    .line 1002
    if-eqz v12, :cond_49

    .line 1003
    .line 1004
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v12

    .line 1008
    check-cast v12, LVi/h;

    .line 1009
    .line 1010
    iget-object v12, v12, LVi/h;->b:LVi/i;

    .line 1011
    .line 1012
    if-eqz v12, :cond_48

    .line 1013
    .line 1014
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1015
    .line 1016
    .line 1017
    goto :goto_36

    .line 1018
    :cond_49
    invoke-static {v5}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v5

    .line 1022
    sget-object v7, LVi/i;->MUTABLE:LVi/i;

    .line 1023
    .line 1024
    sget-object v12, LVi/i;->READ_ONLY:LVi/i;

    .line 1025
    .line 1026
    iget-object v13, v2, LVi/h;->b:LVi/i;

    .line 1027
    .line 1028
    invoke-static {v5, v7, v12, v13, v3}, Lcom/apple/android/music/library3/librarypin/j;->h(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v3

    .line 1032
    check-cast v3, LVi/i;

    .line 1033
    .line 1034
    if-eqz v6, :cond_4b

    .line 1035
    .line 1036
    if-nez p5, :cond_4b

    .line 1037
    .line 1038
    if-eqz v4, :cond_4a

    .line 1039
    .line 1040
    sget-object v4, LVi/k;->NULLABLE:LVi/k;

    .line 1041
    .line 1042
    if-ne v6, v4, :cond_4a

    .line 1043
    .line 1044
    goto :goto_37

    .line 1045
    :cond_4a
    move-object v14, v6

    .line 1046
    goto :goto_38

    .line 1047
    :cond_4b
    :goto_37
    move-object v14, v8

    .line 1048
    :goto_38
    sget-object v4, LVi/k;->NOT_NULL:LVi/k;

    .line 1049
    .line 1050
    if-ne v14, v4, :cond_4f

    .line 1051
    .line 1052
    iget-boolean v2, v2, LVi/h;->c:Z

    .line 1053
    .line 1054
    if-nez v2, :cond_4e

    .line 1055
    .line 1056
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1057
    .line 1058
    .line 1059
    move-result v2

    .line 1060
    if-eqz v2, :cond_4c

    .line 1061
    .line 1062
    goto :goto_39

    .line 1063
    :cond_4c
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v1

    .line 1067
    :cond_4d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1068
    .line 1069
    .line 1070
    move-result v2

    .line 1071
    if-eqz v2, :cond_4f

    .line 1072
    .line 1073
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v2

    .line 1077
    check-cast v2, LVi/h;

    .line 1078
    .line 1079
    iget-boolean v2, v2, LVi/h;->c:Z

    .line 1080
    .line 1081
    if-eqz v2, :cond_4d

    .line 1082
    .line 1083
    :cond_4e
    const/4 v1, 0x1

    .line 1084
    goto :goto_3a

    .line 1085
    :cond_4f
    :goto_39
    const/4 v1, 0x0

    .line 1086
    :goto_3a
    if-eqz v14, :cond_50

    .line 1087
    .line 1088
    if-eq v11, v6, :cond_50

    .line 1089
    .line 1090
    const/4 v2, 0x1

    .line 1091
    goto :goto_3b

    .line 1092
    :cond_50
    const/4 v2, 0x0

    .line 1093
    :goto_3b
    new-instance v4, LVi/h;

    .line 1094
    .line 1095
    invoke-direct {v4, v14, v3, v1, v2}, LVi/h;-><init>(LVi/k;LVi/i;ZZ)V

    .line 1096
    .line 1097
    .line 1098
    aput-object v4, v9, v10

    .line 1099
    .line 1100
    const/16 v16, 0x1

    .line 1101
    .line 1102
    add-int/lit8 v10, v10, 0x1

    .line 1103
    .line 1104
    move-object/from16 v1, p2

    .line 1105
    .line 1106
    move/from16 v4, v18

    .line 1107
    .line 1108
    move-object/from16 v5, v20

    .line 1109
    .line 1110
    move-object/from16 v6, v22

    .line 1111
    .line 1112
    move/from16 v8, v23

    .line 1113
    .line 1114
    move-object/from16 v7, v24

    .line 1115
    .line 1116
    goto/16 :goto_3

    .line 1117
    .line 1118
    :cond_51
    new-instance v1, LVi/b;

    .line 1119
    .line 1120
    move-object/from16 v2, p4

    .line 1121
    .line 1122
    const/4 v7, 0x0

    .line 1123
    invoke-direct {v1, v2, v7, v9}, LVi/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1124
    .line 1125
    .line 1126
    invoke-virtual/range {p2 .. p2}, Luj/z;->K0()Luj/o0;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v2

    .line 1130
    iget-boolean v0, v0, LVi/a0;->e:Z

    .line 1131
    .line 1132
    invoke-static {v2, v1, v7, v0}, LVi/g;->b(Luj/o0;LVi/b;IZ)LVi/g$a;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v0

    .line 1136
    iget-object v0, v0, LVi/g$a;->a:Luj/o0;

    .line 1137
    .line 1138
    return-object v0
.end method

.method public final c(LQi/i;Ljava/util/Collection;)Ljava/util/ArrayList;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "c"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p2

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Iterable;

    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v3, 0xa

    .line 15
    .line 16
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2f

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, LEi/b;

    .line 38
    .line 39
    instance-of v5, v4, LPi/a;

    .line 40
    .line 41
    if-nez v5, :cond_0

    .line 42
    .line 43
    :goto_1
    move v8, v3

    .line 44
    goto/16 :goto_21

    .line 45
    .line 46
    :cond_0
    invoke-interface {v4}, LEi/b;->getKind()LEi/b$a;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    sget-object v6, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 51
    .line 52
    const/4 v7, 0x1

    .line 53
    if-ne v5, v6, :cond_1

    .line 54
    .line 55
    invoke-interface {v4}, LEi/b;->a()LEi/b;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v5}, LEi/b;->k()Ljava/util/Collection;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-ne v5, v7, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-static {v4}, LBj/a;->h(LEi/k;)LEi/h;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    if-nez v5, :cond_2

    .line 75
    .line 76
    invoke-interface {v4}, LFi/a;->getAnnotations()LFi/g;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    goto :goto_6

    .line 81
    :cond_2
    instance-of v8, v5, LRi/n;

    .line 82
    .line 83
    if-eqz v8, :cond_3

    .line 84
    .line 85
    check-cast v5, LRi/n;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    const/4 v5, 0x0

    .line 89
    :goto_2
    if-eqz v5, :cond_4

    .line 90
    .line 91
    iget-object v5, v5, LRi/n;->l:Lai/t;

    .line 92
    .line 93
    invoke-virtual {v5}, Lai/t;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Ljava/util/List;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    const/4 v5, 0x0

    .line 101
    :goto_3
    move-object v8, v5

    .line 102
    check-cast v8, Ljava/util/Collection;

    .line 103
    .line 104
    if-eqz v8, :cond_8

    .line 105
    .line 106
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_5

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_5
    check-cast v5, Ljava/lang/Iterable;

    .line 114
    .line 115
    new-instance v8, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-static {v5, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    if-eqz v9, :cond_6

    .line 133
    .line 134
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    check-cast v9, LUi/a;

    .line 139
    .line 140
    new-instance v10, LRi/i;

    .line 141
    .line 142
    invoke-direct {v10, v0, v9, v7}, LRi/i;-><init>(LQi/i;LUi/a;Z)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    invoke-interface {v4}, LFi/a;->getAnnotations()LFi/g;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-static {v5, v8}, Lbi/v;->s0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-eqz v8, :cond_7

    .line 162
    .line 163
    sget-object v5, LFi/g$a;->a:LFi/g$a$a;

    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_7
    new-instance v8, LFi/h;

    .line 167
    .line 168
    invoke-direct {v8, v5}, LFi/h;-><init>(Ljava/util/List;)V

    .line 169
    .line 170
    .line 171
    move-object v5, v8

    .line 172
    goto :goto_6

    .line 173
    :cond_8
    :goto_5
    invoke-interface {v4}, LFi/a;->getAnnotations()LFi/g;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    :goto_6
    invoke-static {v0, v5}, LD1/c;->g(LQi/i;LFi/g;)LQi/i;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    instance-of v5, v4, LPi/f;

    .line 182
    .line 183
    if-eqz v5, :cond_9

    .line 184
    .line 185
    move-object v5, v4

    .line 186
    check-cast v5, LHi/T;

    .line 187
    .line 188
    iget-object v5, v5, LHi/T;->Y:LHi/U;

    .line 189
    .line 190
    if-eqz v5, :cond_9

    .line 191
    .line 192
    iget-boolean v8, v5, LHi/S;->e:Z

    .line 193
    .line 194
    if-nez v8, :cond_9

    .line 195
    .line 196
    move-object v10, v5

    .line 197
    goto :goto_7

    .line 198
    :cond_9
    move-object v10, v4

    .line 199
    :goto_7
    invoke-interface {v4}, LEi/a;->O()LEi/X;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-eqz v5, :cond_d

    .line 204
    .line 205
    instance-of v5, v10, LEi/v;

    .line 206
    .line 207
    if-eqz v5, :cond_a

    .line 208
    .line 209
    move-object v5, v10

    .line 210
    check-cast v5, LEi/v;

    .line 211
    .line 212
    goto :goto_8

    .line 213
    :cond_a
    const/4 v5, 0x0

    .line 214
    :goto_8
    if-eqz v5, :cond_b

    .line 215
    .line 216
    sget-object v8, LPi/e;->i0:LPi/e$a;

    .line 217
    .line 218
    invoke-interface {v5, v8}, LEi/a;->g0(LEi/a$a;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    check-cast v5, LEi/n0;

    .line 223
    .line 224
    move-object v15, v5

    .line 225
    goto :goto_9

    .line 226
    :cond_b
    const/4 v15, 0x0

    .line 227
    :goto_9
    sget-object v21, LVi/T;->a:LVi/T;

    .line 228
    .line 229
    move-object v14, v4

    .line 230
    check-cast v14, LPi/a;

    .line 231
    .line 232
    if-eqz v15, :cond_c

    .line 233
    .line 234
    invoke-interface {v15}, LFi/a;->getAnnotations()LFi/g;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-static {v12, v5}, LD1/c;->g(LQi/i;LFi/g;)LQi/i;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    move-object/from16 v17, v5

    .line 243
    .line 244
    goto :goto_a

    .line 245
    :cond_c
    move-object/from16 v17, v12

    .line 246
    .line 247
    :goto_a
    sget-object v18, LNi/b;->VALUE_PARAMETER:LNi/b;

    .line 248
    .line 249
    const/16 v16, 0x0

    .line 250
    .line 251
    const/16 v19, 0x0

    .line 252
    .line 253
    const/16 v20, 0x0

    .line 254
    .line 255
    move-object/from16 v13, p0

    .line 256
    .line 257
    invoke-virtual/range {v13 .. v21}, LVi/Y;->a(LPi/a;LEi/a;ZLQi/i;LNi/b;LVi/c0;ZLoi/l;)Luj/z;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    goto :goto_b

    .line 262
    :cond_d
    const/4 v5, 0x0

    .line 263
    :goto_b
    instance-of v8, v4, LPi/e;

    .line 264
    .line 265
    if-eqz v8, :cond_e

    .line 266
    .line 267
    move-object v8, v4

    .line 268
    check-cast v8, LPi/e;

    .line 269
    .line 270
    goto :goto_c

    .line 271
    :cond_e
    const/4 v8, 0x0

    .line 272
    :goto_c
    const/4 v9, 0x0

    .line 273
    if-eqz v8, :cond_12

    .line 274
    .line 275
    invoke-virtual {v8}, LHi/t;->d()LEi/k;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    const-string v13, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 280
    .line 281
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    check-cast v11, LEi/e;

    .line 285
    .line 286
    const/4 v13, 0x3

    .line 287
    invoke-static {v8, v13}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    invoke-static {v11, v8}, Lcom/apple/android/music/library3/librarypin/p;->p(LEi/e;Ljava/lang/String;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    if-eqz v8, :cond_12

    .line 296
    .line 297
    sget-object v11, LVi/Q;->d:Ljava/util/LinkedHashMap;

    .line 298
    .line 299
    invoke-virtual {v11, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    check-cast v8, LVi/S;

    .line 304
    .line 305
    if-eqz v8, :cond_12

    .line 306
    .line 307
    iget-object v11, v8, LVi/S;->c:Ljava/lang/String;

    .line 308
    .line 309
    if-eqz v11, :cond_10

    .line 310
    .line 311
    const-string v13, "2."

    .line 312
    .line 313
    invoke-static {v11, v13, v9}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 314
    .line 315
    .line 316
    move-result v13

    .line 317
    if-ne v13, v7, :cond_f

    .line 318
    .line 319
    goto :goto_d

    .line 320
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 321
    .line 322
    const-string v1, "Check failed."

    .line 323
    .line 324
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    throw v0

    .line 328
    :cond_10
    :goto_d
    if-nez v11, :cond_11

    .line 329
    .line 330
    goto :goto_e

    .line 331
    :cond_11
    iget-object v8, v8, LVi/S;->d:LVi/S;

    .line 332
    .line 333
    goto :goto_e

    .line 334
    :cond_12
    const/4 v8, 0x0

    .line 335
    :goto_e
    if-eqz v8, :cond_13

    .line 336
    .line 337
    iget-object v11, v8, LVi/S;->b:Ljava/util/List;

    .line 338
    .line 339
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 340
    .line 341
    .line 342
    move-object v11, v4

    .line 343
    check-cast v11, LPi/e;

    .line 344
    .line 345
    invoke-virtual {v11}, LHi/D;->g()Ljava/util/List;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 350
    .line 351
    .line 352
    :cond_13
    iget-object v11, v0, LQi/i;->a:LQi/c;

    .line 353
    .line 354
    const-string v13, "javaTypeEnhancementState"

    .line 355
    .line 356
    iget-object v11, v11, LQi/c;->v:LNi/w;

    .line 357
    .line 358
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    sget-object v13, LNi/u;->a:Ldj/c;

    .line 362
    .line 363
    iget-object v11, v11, LNi/w;->b:LNi/w$a;

    .line 364
    .line 365
    invoke-virtual {v11, v13}, LNi/w$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v11

    .line 369
    sget-object v13, LNi/F;->STRICT:LNi/F;

    .line 370
    .line 371
    if-ne v11, v13, :cond_14

    .line 372
    .line 373
    instance-of v11, v4, LEi/v;

    .line 374
    .line 375
    if-eqz v11, :cond_15

    .line 376
    .line 377
    sget-object v11, LPi/e;->j0:LPi/e$b;

    .line 378
    .line 379
    invoke-interface {v4, v11}, LEi/a;->g0(LEi/a$a;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v11

    .line 383
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 384
    .line 385
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v11

    .line 389
    if-eqz v11, :cond_15

    .line 390
    .line 391
    move/from16 v20, v7

    .line 392
    .line 393
    goto :goto_f

    .line 394
    :cond_14
    iget-object v11, v12, LQi/i;->a:LQi/c;

    .line 395
    .line 396
    iget-object v11, v11, LQi/c;->t:LQi/d;

    .line 397
    .line 398
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 399
    .line 400
    .line 401
    :cond_15
    move/from16 v20, v9

    .line 402
    .line 403
    :goto_f
    invoke-interface {v10}, LEi/a;->g()Ljava/util/List;

    .line 404
    .line 405
    .line 406
    move-result-object v11

    .line 407
    const-string v13, "getValueParameters(...)"

    .line 408
    .line 409
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    check-cast v11, Ljava/lang/Iterable;

    .line 413
    .line 414
    new-instance v14, Ljava/util/ArrayList;

    .line 415
    .line 416
    invoke-static {v11, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 417
    .line 418
    .line 419
    move-result v15

    .line 420
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 421
    .line 422
    .line 423
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    :goto_10
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 428
    .line 429
    .line 430
    move-result v15

    .line 431
    if-eqz v15, :cond_18

    .line 432
    .line 433
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v15

    .line 437
    check-cast v15, LEi/n0;

    .line 438
    .line 439
    if-eqz v8, :cond_16

    .line 440
    .line 441
    iget-object v9, v8, LVi/S;->b:Ljava/util/List;

    .line 442
    .line 443
    if-eqz v9, :cond_16

    .line 444
    .line 445
    invoke-interface {v15}, LEi/n0;->getIndex()I

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    invoke-static {v3, v9}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    check-cast v3, LVi/c0;

    .line 454
    .line 455
    move-object/from16 v19, v3

    .line 456
    .line 457
    goto :goto_11

    .line 458
    :cond_16
    const/16 v19, 0x0

    .line 459
    .line 460
    :goto_11
    new-instance v3, LVi/U;

    .line 461
    .line 462
    const/4 v9, 0x0

    .line 463
    invoke-direct {v3, v15, v9}, LVi/U;-><init>(Ljava/lang/Object;I)V

    .line 464
    .line 465
    .line 466
    move-object v9, v14

    .line 467
    move-object v14, v4

    .line 468
    check-cast v14, LPi/a;

    .line 469
    .line 470
    if-eqz v15, :cond_17

    .line 471
    .line 472
    invoke-interface {v15}, LFi/a;->getAnnotations()LFi/g;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    invoke-static {v12, v6}, LD1/c;->g(LQi/i;LFi/g;)LQi/i;

    .line 477
    .line 478
    .line 479
    move-result-object v6

    .line 480
    move-object/from16 v17, v6

    .line 481
    .line 482
    goto :goto_12

    .line 483
    :cond_17
    move-object/from16 v17, v12

    .line 484
    .line 485
    :goto_12
    sget-object v18, LNi/b;->VALUE_PARAMETER:LNi/b;

    .line 486
    .line 487
    const/16 v16, 0x0

    .line 488
    .line 489
    move-object/from16 v21, v3

    .line 490
    .line 491
    move-object v6, v9

    .line 492
    move-object v3, v13

    .line 493
    move-object/from16 v13, p0

    .line 494
    .line 495
    invoke-virtual/range {v13 .. v21}, LVi/Y;->a(LPi/a;LEi/a;ZLQi/i;LNi/b;LVi/c0;ZLoi/l;)Luj/z;

    .line 496
    .line 497
    .line 498
    move-result-object v9

    .line 499
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-object v13, v3

    .line 503
    move-object v14, v6

    .line 504
    const/16 v3, 0xa

    .line 505
    .line 506
    const/4 v9, 0x0

    .line 507
    goto :goto_10

    .line 508
    :cond_18
    move-object v3, v13

    .line 509
    move-object v6, v14

    .line 510
    instance-of v9, v4, LEi/U;

    .line 511
    .line 512
    if-eqz v9, :cond_19

    .line 513
    .line 514
    move-object v9, v4

    .line 515
    check-cast v9, LEi/U;

    .line 516
    .line 517
    goto :goto_13

    .line 518
    :cond_19
    const/4 v9, 0x0

    .line 519
    :goto_13
    if-eqz v9, :cond_1a

    .line 520
    .line 521
    invoke-static {v9}, LN5/b0;->g(LEi/U;)Z

    .line 522
    .line 523
    .line 524
    move-result v9

    .line 525
    if-ne v9, v7, :cond_1a

    .line 526
    .line 527
    sget-object v9, LNi/b;->FIELD:LNi/b;

    .line 528
    .line 529
    :goto_14
    move-object v13, v9

    .line 530
    goto :goto_15

    .line 531
    :cond_1a
    sget-object v9, LNi/b;->METHOD_RETURN_TYPE:LNi/b;

    .line 532
    .line 533
    goto :goto_14

    .line 534
    :goto_15
    if-eqz v8, :cond_1b

    .line 535
    .line 536
    iget-object v8, v8, LVi/S;->a:LVi/c0;

    .line 537
    .line 538
    move-object v14, v8

    .line 539
    goto :goto_16

    .line 540
    :cond_1b
    const/4 v14, 0x0

    .line 541
    :goto_16
    sget-object v16, LVi/V;->a:LVi/V;

    .line 542
    .line 543
    move-object v9, v4

    .line 544
    check-cast v9, LPi/a;

    .line 545
    .line 546
    const/4 v11, 0x1

    .line 547
    const/4 v15, 0x0

    .line 548
    const/16 v17, 0x0

    .line 549
    .line 550
    move-object/from16 v8, p0

    .line 551
    .line 552
    invoke-virtual/range {v8 .. v16}, LVi/Y;->a(LPi/a;LEi/a;ZLQi/i;LNi/b;LVi/c0;ZLoi/l;)Luj/z;

    .line 553
    .line 554
    .line 555
    move-result-object v10

    .line 556
    invoke-interface {v4}, LEi/a;->getReturnType()Luj/z;

    .line 557
    .line 558
    .line 559
    move-result-object v8

    .line 560
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    sget-object v11, LVi/X;->a:LVi/X;

    .line 564
    .line 565
    const/4 v12, 0x0

    .line 566
    invoke-static {v8, v11, v12}, Luj/m0;->c(Luj/z;Loi/l;LDj/e;)Z

    .line 567
    .line 568
    .line 569
    move-result v8

    .line 570
    const-string v13, "getType(...)"

    .line 571
    .line 572
    if-nez v8, :cond_21

    .line 573
    .line 574
    invoke-interface {v4}, LEi/a;->O()LEi/X;

    .line 575
    .line 576
    .line 577
    move-result-object v8

    .line 578
    if-eqz v8, :cond_1c

    .line 579
    .line 580
    invoke-interface {v8}, LEi/m0;->getType()Luj/z;

    .line 581
    .line 582
    .line 583
    move-result-object v8

    .line 584
    if-eqz v8, :cond_1c

    .line 585
    .line 586
    invoke-static {v8, v11, v12}, Luj/m0;->c(Luj/z;Loi/l;LDj/e;)Z

    .line 587
    .line 588
    .line 589
    move-result v8

    .line 590
    goto :goto_17

    .line 591
    :cond_1c
    move/from16 v8, v17

    .line 592
    .line 593
    :goto_17
    if-nez v8, :cond_21

    .line 594
    .line 595
    invoke-interface {v4}, LEi/a;->g()Ljava/util/List;

    .line 596
    .line 597
    .line 598
    move-result-object v8

    .line 599
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    check-cast v8, Ljava/lang/Iterable;

    .line 603
    .line 604
    instance-of v3, v8, Ljava/util/Collection;

    .line 605
    .line 606
    if-eqz v3, :cond_1e

    .line 607
    .line 608
    move-object v3, v8

    .line 609
    check-cast v3, Ljava/util/Collection;

    .line 610
    .line 611
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 612
    .line 613
    .line 614
    move-result v3

    .line 615
    if-eqz v3, :cond_1e

    .line 616
    .line 617
    :cond_1d
    move/from16 v3, v17

    .line 618
    .line 619
    goto :goto_18

    .line 620
    :cond_1e
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 621
    .line 622
    .line 623
    move-result-object v3

    .line 624
    :cond_1f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 625
    .line 626
    .line 627
    move-result v8

    .line 628
    if-eqz v8, :cond_1d

    .line 629
    .line 630
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v8

    .line 634
    check-cast v8, LEi/n0;

    .line 635
    .line 636
    invoke-interface {v8}, LEi/m0;->getType()Luj/z;

    .line 637
    .line 638
    .line 639
    move-result-object v8

    .line 640
    invoke-static {v8, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 641
    .line 642
    .line 643
    const/4 v12, 0x0

    .line 644
    invoke-static {v8, v11, v12}, Luj/m0;->c(Luj/z;Loi/l;LDj/e;)Z

    .line 645
    .line 646
    .line 647
    move-result v8

    .line 648
    if-eqz v8, :cond_1f

    .line 649
    .line 650
    move v3, v7

    .line 651
    :goto_18
    if-eqz v3, :cond_20

    .line 652
    .line 653
    goto :goto_19

    .line 654
    :cond_20
    move/from16 v3, v17

    .line 655
    .line 656
    goto :goto_1a

    .line 657
    :cond_21
    :goto_19
    move v3, v7

    .line 658
    :goto_1a
    if-eqz v3, :cond_22

    .line 659
    .line 660
    sget-object v3, Ljj/c;->a:Ljj/c$a;

    .line 661
    .line 662
    new-instance v8, LNi/j;

    .line 663
    .line 664
    invoke-direct {v8, v9}, LNi/j;-><init>(LPi/a;)V

    .line 665
    .line 666
    .line 667
    new-instance v12, Lkotlin/Pair;

    .line 668
    .line 669
    invoke-direct {v12, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 670
    .line 671
    .line 672
    goto :goto_1b

    .line 673
    :cond_22
    const/4 v12, 0x0

    .line 674
    :goto_1b
    if-nez v5, :cond_28

    .line 675
    .line 676
    if-nez v10, :cond_28

    .line 677
    .line 678
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 679
    .line 680
    .line 681
    move-result v3

    .line 682
    if-eqz v3, :cond_24

    .line 683
    .line 684
    :cond_23
    move/from16 v7, v17

    .line 685
    .line 686
    goto :goto_1d

    .line 687
    :cond_24
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 688
    .line 689
    .line 690
    move-result-object v3

    .line 691
    :cond_25
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 692
    .line 693
    .line 694
    move-result v8

    .line 695
    if-eqz v8, :cond_23

    .line 696
    .line 697
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v8

    .line 701
    check-cast v8, Luj/z;

    .line 702
    .line 703
    if-eqz v8, :cond_26

    .line 704
    .line 705
    move v9, v7

    .line 706
    goto :goto_1c

    .line 707
    :cond_26
    move/from16 v9, v17

    .line 708
    .line 709
    :goto_1c
    if-eqz v9, :cond_25

    .line 710
    .line 711
    :goto_1d
    if-nez v7, :cond_28

    .line 712
    .line 713
    if-eqz v12, :cond_27

    .line 714
    .line 715
    goto :goto_1e

    .line 716
    :cond_27
    const/16 v8, 0xa

    .line 717
    .line 718
    goto :goto_21

    .line 719
    :cond_28
    :goto_1e
    move-object v3, v4

    .line 720
    check-cast v3, LPi/a;

    .line 721
    .line 722
    if-nez v5, :cond_2a

    .line 723
    .line 724
    invoke-interface {v4}, LEi/a;->O()LEi/X;

    .line 725
    .line 726
    .line 727
    move-result-object v5

    .line 728
    if-eqz v5, :cond_29

    .line 729
    .line 730
    invoke-interface {v5}, LEi/m0;->getType()Luj/z;

    .line 731
    .line 732
    .line 733
    move-result-object v5

    .line 734
    goto :goto_1f

    .line 735
    :cond_29
    const/4 v5, 0x0

    .line 736
    :cond_2a
    :goto_1f
    new-instance v7, Ljava/util/ArrayList;

    .line 737
    .line 738
    const/16 v8, 0xa

    .line 739
    .line 740
    invoke-static {v6, v8}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 741
    .line 742
    .line 743
    move-result v9

    .line 744
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 745
    .line 746
    .line 747
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 748
    .line 749
    .line 750
    move-result-object v6

    .line 751
    move/from16 v9, v17

    .line 752
    .line 753
    :goto_20
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 754
    .line 755
    .line 756
    move-result v11

    .line 757
    if-eqz v11, :cond_2d

    .line 758
    .line 759
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v11

    .line 763
    add-int/lit8 v14, v9, 0x1

    .line 764
    .line 765
    if-ltz v9, :cond_2c

    .line 766
    .line 767
    check-cast v11, Luj/z;

    .line 768
    .line 769
    if-nez v11, :cond_2b

    .line 770
    .line 771
    invoke-interface {v4}, LEi/a;->g()Ljava/util/List;

    .line 772
    .line 773
    .line 774
    move-result-object v11

    .line 775
    invoke-interface {v11, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v9

    .line 779
    check-cast v9, LEi/n0;

    .line 780
    .line 781
    invoke-interface {v9}, LEi/m0;->getType()Luj/z;

    .line 782
    .line 783
    .line 784
    move-result-object v11

    .line 785
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    :cond_2b
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    move v9, v14

    .line 792
    goto :goto_20

    .line 793
    :cond_2c
    invoke-static {}, Lbi/o;->z()V

    .line 794
    .line 795
    .line 796
    const/16 v22, 0x0

    .line 797
    .line 798
    throw v22

    .line 799
    :cond_2d
    if-nez v10, :cond_2e

    .line 800
    .line 801
    invoke-interface {v4}, LEi/a;->getReturnType()Luj/z;

    .line 802
    .line 803
    .line 804
    move-result-object v10

    .line 805
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 806
    .line 807
    .line 808
    :cond_2e
    invoke-interface {v3, v5, v7, v10, v12}, LPi/a;->u0(Luj/z;Ljava/util/ArrayList;Luj/z;Lkotlin/Pair;)LPi/a;

    .line 809
    .line 810
    .line 811
    move-result-object v4

    .line 812
    :goto_21
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move v3, v8

    .line 816
    goto/16 :goto_0

    .line 817
    .line 818
    :cond_2f
    return-object v2
.end method
