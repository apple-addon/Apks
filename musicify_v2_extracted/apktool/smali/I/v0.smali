.class public final LI/v0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FFFLI/l;Loi/p;Lgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v2, LI/i1;->a:LI/T0;

    .line 2
    .line 3
    new-instance v3, Ljava/lang/Float;

    .line 4
    .line 5
    invoke-direct {v3, p0}, Ljava/lang/Float;-><init>(F)V

    .line 6
    .line 7
    .line 8
    new-instance v4, Ljava/lang/Float;

    .line 9
    .line 10
    invoke-direct {v4, p1}, Ljava/lang/Float;-><init>(F)V

    .line 11
    .line 12
    .line 13
    new-instance p0, Ljava/lang/Float;

    .line 14
    .line 15
    invoke-direct {p0, p2}, Ljava/lang/Float;-><init>(F)V

    .line 16
    .line 17
    .line 18
    iget-object p1, v2, LI/T0;->a:Loi/l;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, LI/s;

    .line 25
    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    invoke-interface {p1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, LI/s;

    .line 33
    .line 34
    invoke-virtual {p0}, LI/s;->c()LI/s;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :cond_0
    move-object v5, p0

    .line 39
    new-instance p1, LI/w0;

    .line 40
    .line 41
    move-object v0, p1

    .line 42
    move-object v1, p3

    .line 43
    invoke-direct/range {v0 .. v5}, LI/w0;-><init>(LI/l;LI/S0;Ljava/lang/Object;Ljava/lang/Object;LI/s;)V

    .line 44
    .line 45
    .line 46
    new-instance p0, LI/n;

    .line 47
    .line 48
    const/16 p2, 0x38

    .line 49
    .line 50
    invoke-direct {p0, v2, v3, v5, p2}, LI/n;-><init>(LI/S0;Ljava/lang/Object;LI/s;I)V

    .line 51
    .line 52
    .line 53
    move-object p2, p4

    .line 54
    new-instance p4, LI/o0;

    .line 55
    .line 56
    const/4 p3, 0x0

    .line 57
    invoke-direct {p4, p3, p2}, LI/o0;-><init>(ILoi/p;)V

    .line 58
    .line 59
    .line 60
    const-wide/high16 p2, -0x8000000000000000L

    .line 61
    .line 62
    invoke-static/range {p0 .. p5}, LI/v0;->b(LI/n;LI/h;JLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 67
    .line 68
    if-ne p0, p1, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    :goto_0
    if-ne p0, p1, :cond_2

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method

.method public static final b(LI/n;LI/h;JLoi/l;Lgi/c;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v3, p1

    .line 2
    .line 3
    move-object/from16 v0, p5

    .line 4
    .line 5
    instance-of v1, v0, LI/u0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, LI/u0;

    .line 11
    .line 12
    iget v2, v1, LI/u0;->f:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v2, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v4

    .line 21
    iput v2, v1, LI/u0;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v8, v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v1, LI/u0;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v8, LI/u0;->e:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v1, v8, LI/u0;->f:I

    .line 36
    .line 37
    const/4 v10, 0x2

    .line 38
    const/4 v11, 0x1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    if-eq v1, v11, :cond_2

    .line 42
    .line 43
    if-ne v1, v10, :cond_1

    .line 44
    .line 45
    iget-object v1, v8, LI/u0;->d:Lkotlin/jvm/internal/F;

    .line 46
    .line 47
    iget-object v2, v8, LI/u0;->c:Loi/l;

    .line 48
    .line 49
    iget-object v3, v8, LI/u0;->b:LI/h;

    .line 50
    .line 51
    iget-object v4, v8, LI/u0;->a:LI/n;

    .line 52
    .line 53
    :goto_2
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto/16 :goto_8

    .line 57
    .line 58
    :catch_0
    move-exception v0

    .line 59
    goto/16 :goto_b

    .line 60
    .line 61
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0

    .line 69
    :cond_2
    iget-object v1, v8, LI/u0;->d:Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    iget-object v2, v8, LI/u0;->c:Loi/l;

    .line 72
    .line 73
    iget-object v3, v8, LI/u0;->b:LI/h;

    .line 74
    .line 75
    iget-object v4, v8, LI/u0;->a:LI/n;

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const-wide/16 v0, 0x0

    .line 82
    .line 83
    invoke-interface {v3, v0, v1}, LI/h;->f(J)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v13

    .line 87
    invoke-interface {v3, v0, v1}, LI/h;->b(J)LI/s;

    .line 88
    .line 89
    .line 90
    move-result-object v15

    .line 91
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 92
    .line 93
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 94
    .line 95
    .line 96
    const-wide/high16 v4, -0x8000000000000000L

    .line 97
    .line 98
    cmp-long v0, p2, v4

    .line 99
    .line 100
    if-nez v0, :cond_6

    .line 101
    .line 102
    :try_start_1
    invoke-interface {v8}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, LI/v0;->h(Lei/e;)F

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    new-instance v0, LI/p0;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3

    .line 111
    .line 112
    move-object/from16 v5, p0

    .line 113
    .line 114
    move-object/from16 v7, p4

    .line 115
    .line 116
    move-object v2, v13

    .line 117
    move-object v4, v15

    .line 118
    :try_start_2
    invoke-direct/range {v0 .. v7}, LI/p0;-><init>(Lkotlin/jvm/internal/F;Ljava/lang/Object;LI/h;LI/s;LI/n;FLoi/l;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2

    .line 119
    .line 120
    .line 121
    move-object v7, v1

    .line 122
    :try_start_3
    iput-object v5, v8, LI/u0;->a:LI/n;

    .line 123
    .line 124
    iput-object v3, v8, LI/u0;->b:LI/h;

    .line 125
    .line 126
    move-object/from16 v6, p4

    .line 127
    .line 128
    iput-object v6, v8, LI/u0;->c:Loi/l;

    .line 129
    .line 130
    iput-object v7, v8, LI/u0;->d:Lkotlin/jvm/internal/F;

    .line 131
    .line 132
    iput v11, v8, LI/u0;->f:I

    .line 133
    .line 134
    invoke-interface {v3}, LI/h;->a()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_4

    .line 139
    .line 140
    invoke-static {v0, v8}, LI/L;->a(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    goto :goto_3

    .line 145
    :cond_4
    new-instance v1, LI/t0;

    .line 146
    .line 147
    const/4 v2, 0x0

    .line 148
    invoke-direct {v1, v0, v2}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v8}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {v0}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-interface {v0, v1, v8}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v0
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    .line 163
    :goto_3
    if-ne v0, v9, :cond_5

    .line 164
    .line 165
    goto/16 :goto_a

    .line 166
    .line 167
    :cond_5
    move-object v4, v5

    .line 168
    move-object v2, v6

    .line 169
    goto :goto_7

    .line 170
    :goto_4
    move-object v4, v5

    .line 171
    :goto_5
    move-object v1, v7

    .line 172
    goto/16 :goto_b

    .line 173
    .line 174
    :catch_1
    move-exception v0

    .line 175
    goto :goto_4

    .line 176
    :catch_2
    move-exception v0

    .line 177
    :goto_6
    move-object v7, v1

    .line 178
    move-object v4, v5

    .line 179
    goto/16 :goto_b

    .line 180
    .line 181
    :catch_3
    move-exception v0

    .line 182
    move-object/from16 v5, p0

    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_6
    move-object/from16 v5, p0

    .line 186
    .line 187
    move-object/from16 v6, p4

    .line 188
    .line 189
    move-object v7, v1

    .line 190
    :try_start_4
    new-instance v12, LI/k;

    .line 191
    .line 192
    invoke-interface {v3}, LI/h;->e()LI/S0;

    .line 193
    .line 194
    .line 195
    move-result-object v14

    .line 196
    invoke-interface {v3}, LI/h;->g()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v18

    .line 200
    new-instance v0, LI/q0;

    .line 201
    .line 202
    const/4 v1, 0x0

    .line 203
    invoke-direct {v0, v5, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 204
    .line 205
    .line 206
    move-wide/from16 v19, p2

    .line 207
    .line 208
    move-wide/from16 v16, p2

    .line 209
    .line 210
    move-object/from16 v21, v0

    .line 211
    .line 212
    invoke-direct/range {v12 .. v21}, LI/k;-><init>(Ljava/lang/Object;LI/S0;LI/s;JLjava/lang/Object;JLoi/a;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v8}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {v0}, LI/v0;->h(Lei/e;)F

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    move-wide/from16 v1, p2

    .line 224
    .line 225
    move-object v4, v3

    .line 226
    move v3, v0

    .line 227
    move-object v0, v12

    .line 228
    invoke-static/range {v0 .. v6}, LI/v0;->g(LI/k;JFLI/h;LI/n;Loi/l;)V

    .line 229
    .line 230
    .line 231
    move-object v12, v0

    .line 232
    iput-object v12, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_5

    .line 233
    .line 234
    move-object/from16 v4, p0

    .line 235
    .line 236
    move-object/from16 v3, p1

    .line 237
    .line 238
    move-object/from16 v2, p4

    .line 239
    .line 240
    :goto_7
    move-object v1, v7

    .line 241
    :cond_7
    :goto_8
    :try_start_5
    iget-object v0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 242
    .line 243
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    check-cast v0, LI/k;

    .line 247
    .line 248
    iget-object v0, v0, LI/k;->i:Lz0/C0;

    .line 249
    .line 250
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    check-cast v0, Ljava/lang/Boolean;

    .line 255
    .line 256
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-eqz v0, :cond_9

    .line 261
    .line 262
    invoke-interface {v8}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-static {v0}, LI/v0;->h(Lei/e;)F

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    new-instance v5, LI/r0;
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_0

    .line 271
    .line 272
    move/from16 p2, v0

    .line 273
    .line 274
    move-object/from16 p1, v1

    .line 275
    .line 276
    move-object/from16 p5, v2

    .line 277
    .line 278
    move-object/from16 p3, v3

    .line 279
    .line 280
    move-object/from16 p4, v4

    .line 281
    .line 282
    move-object/from16 p0, v5

    .line 283
    .line 284
    :try_start_6
    invoke-direct/range {p0 .. p5}, LI/r0;-><init>(Lkotlin/jvm/internal/F;FLI/h;LI/n;Loi/l;)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_4

    .line 285
    .line 286
    .line 287
    move-object/from16 v0, p0

    .line 288
    .line 289
    move-object/from16 v1, p1

    .line 290
    .line 291
    move-object/from16 v3, p3

    .line 292
    .line 293
    move-object/from16 v4, p4

    .line 294
    .line 295
    move-object/from16 v2, p5

    .line 296
    .line 297
    :try_start_7
    iput-object v4, v8, LI/u0;->a:LI/n;

    .line 298
    .line 299
    iput-object v3, v8, LI/u0;->b:LI/h;

    .line 300
    .line 301
    iput-object v2, v8, LI/u0;->c:Loi/l;

    .line 302
    .line 303
    iput-object v1, v8, LI/u0;->d:Lkotlin/jvm/internal/F;

    .line 304
    .line 305
    iput v10, v8, LI/u0;->f:I

    .line 306
    .line 307
    invoke-interface {v3}, LI/h;->a()Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_8

    .line 312
    .line 313
    invoke-static {v0, v8}, LI/L;->a(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    goto :goto_9

    .line 318
    :cond_8
    new-instance v5, LI/t0;

    .line 319
    .line 320
    const/4 v6, 0x0

    .line 321
    invoke-direct {v5, v0, v6}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 322
    .line 323
    .line 324
    invoke-interface {v8}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-static {v0}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-interface {v0, v5, v8}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_0

    .line 336
    :goto_9
    if-ne v0, v9, :cond_7

    .line 337
    .line 338
    :goto_a
    return-object v9

    .line 339
    :catch_4
    move-exception v0

    .line 340
    move-object/from16 v1, p1

    .line 341
    .line 342
    move-object/from16 v4, p4

    .line 343
    .line 344
    goto :goto_b

    .line 345
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 346
    .line 347
    return-object v0

    .line 348
    :catch_5
    move-exception v0

    .line 349
    move-object/from16 v4, p0

    .line 350
    .line 351
    goto/16 :goto_5

    .line 352
    .line 353
    :goto_b
    iget-object v2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v2, LI/k;

    .line 356
    .line 357
    if-eqz v2, :cond_a

    .line 358
    .line 359
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 360
    .line 361
    iget-object v2, v2, LI/k;->i:Lz0/C0;

    .line 362
    .line 363
    invoke-virtual {v2, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    :cond_a
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast v1, LI/k;

    .line 369
    .line 370
    if-eqz v1, :cond_b

    .line 371
    .line 372
    iget-wide v1, v1, LI/k;->g:J

    .line 373
    .line 374
    iget-wide v5, v4, LI/n;->d:J

    .line 375
    .line 376
    cmp-long v1, v1, v5

    .line 377
    .line 378
    if-nez v1, :cond_b

    .line 379
    .line 380
    const/4 v1, 0x0

    .line 381
    iput-boolean v1, v4, LI/n;->f:Z

    .line 382
    .line 383
    :cond_b
    throw v0
.end method

.method public static synthetic c(FFLI/l;Loi/p;Lgi/i;I)Ljava/lang/Object;
    .locals 6

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x7

    .line 6
    const/4 p5, 0x0

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, v0, p5, p2}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_0
    move-object v3, p2

    .line 13
    const/4 v2, 0x0

    .line 14
    move v0, p0

    .line 15
    move v1, p1

    .line 16
    move-object v4, p3

    .line 17
    move-object v5, p4

    .line 18
    invoke-static/range {v0 .. v5}, LI/v0;->a(FFFLI/l;Loi/p;Lgi/i;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final d(LI/n;LI/y;ZLoi/l;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LI/n;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI/n;->c:LI/s;

    .line 8
    .line 9
    new-instance v3, LI/x;

    .line 10
    .line 11
    iget-object v2, p0, LI/n;->a:LI/S0;

    .line 12
    .line 13
    invoke-direct {v3, p1, v2, v0, v1}, LI/x;-><init>(LI/y;LI/S0;Ljava/lang/Object;LI/s;)V

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-wide p1, p0, LI/n;->d:J

    .line 19
    .line 20
    :goto_0
    move-object v2, p0

    .line 21
    move-wide v4, p1

    .line 22
    move-object v6, p3

    .line 23
    move-object v7, p4

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const-wide/high16 p1, -0x8000000000000000L

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :goto_1
    invoke-static/range {v2 .. v7}, LI/v0;->b(LI/n;LI/h;JLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method

.method public static final e(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LI/n;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    iget-object v6, p0, LI/n;->c:LI/s;

    .line 8
    .line 9
    new-instance v1, LI/w0;

    .line 10
    .line 11
    iget-object v3, p0, LI/n;->a:LI/S0;

    .line 12
    .line 13
    move-object v5, p1

    .line 14
    move-object v2, p2

    .line 15
    invoke-direct/range {v1 .. v6}, LI/w0;-><init>(LI/l;LI/S0;Ljava/lang/Object;Ljava/lang/Object;LI/s;)V

    .line 16
    .line 17
    .line 18
    move-object p1, v1

    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    iget-wide p2, p0, LI/n;->d:J

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-wide/high16 p2, -0x8000000000000000L

    .line 25
    .line 26
    :goto_0
    invoke-static/range {p0 .. p5}, LI/v0;->b(LI/n;LI/h;JLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    if-ne p0, p1, :cond_1

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method

.method public static synthetic f(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;I)Ljava/lang/Object;
    .locals 6

    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-static {p2, p2, v0, v1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_0
    move-object v2, p2

    .line 13
    and-int/lit8 p2, p6, 0x4

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    :cond_1
    move v3, p3

    .line 19
    and-int/lit8 p2, p6, 0x8

    .line 20
    .line 21
    if-eqz p2, :cond_2

    .line 22
    .line 23
    new-instance p4, LFj/o;

    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    invoke-direct {p4, p2}, LFj/o;-><init>(I)V

    .line 27
    .line 28
    .line 29
    :cond_2
    move-object v0, p0

    .line 30
    move-object v1, p1

    .line 31
    move-object v4, p4

    .line 32
    move-object v5, p5

    .line 33
    invoke-static/range {v0 .. v5}, LI/v0;->e(LI/n;Ljava/lang/Float;LI/l;ZLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static final g(LI/k;JFLI/h;LI/n;Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "V:",
            "LI/s;",
            ">(",
            "LI/k<",
            "TT;TV;>;JF",
            "LI/h<",
            "TT;TV;>;",
            "LI/n<",
            "TT;TV;>;",
            "Loi/l<",
            "-",
            "LI/k<",
            "TT;TV;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p3, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-interface {p4}, LI/h;->d()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-wide v0, p0, LI/k;->c:J

    .line 12
    .line 13
    sub-long v0, p1, v0

    .line 14
    .line 15
    long-to-float v0, v0

    .line 16
    div-float/2addr v0, p3

    .line 17
    float-to-long v0, v0

    .line 18
    :goto_0
    iput-wide p1, p0, LI/k;->g:J

    .line 19
    .line 20
    invoke-interface {p4, v0, v1}, LI/h;->f(J)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, LI/k;->e:Lz0/C0;

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p4, v0, v1}, LI/h;->b(J)LI/s;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, LI/k;->f:LI/s;

    .line 34
    .line 35
    invoke-interface {p4, v0, v1}, LI/h;->c(J)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-wide p1, p0, LI/k;->g:J

    .line 42
    .line 43
    iput-wide p1, p0, LI/k;->h:J

    .line 44
    .line 45
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 46
    .line 47
    iget-object p2, p0, LI/k;->i:Lz0/C0;

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-static {p0, p5}, LI/v0;->i(LI/k;LI/n;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p6, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static final h(Lei/e;)F
    .locals 1

    .line 1
    sget-object v0, LO0/k$a;->a:LO0/k$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO0/k;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, LO0/k;->m()F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    :goto_0
    const/4 v0, 0x0

    .line 19
    cmpl-float v0, p0, v0

    .line 20
    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    return p0

    .line 24
    :cond_1
    const-string v0, "negative scale factor"

    .line 25
    .line 26
    invoke-static {v0}, LI/g0;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return p0
.end method

.method public static final i(LI/k;LI/n;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "V:",
            "LI/s;",
            ">(",
            "LI/k<",
            "TT;TV;>;",
            "LI/n<",
            "TT;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI/k;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, LI/n;->b:Lz0/C0;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LI/n;->c:LI/s;

    .line 13
    .line 14
    iget-object v1, p0, LI/k;->f:LI/s;

    .line 15
    .line 16
    invoke-virtual {v0}, LI/s;->b()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v3}, LI/s;->a(I)F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v0, v4, v3}, LI/s;->e(FI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-wide v0, p0, LI/k;->h:J

    .line 34
    .line 35
    iput-wide v0, p1, LI/n;->e:J

    .line 36
    .line 37
    iget-wide v0, p0, LI/k;->g:J

    .line 38
    .line 39
    iput-wide v0, p1, LI/n;->d:J

    .line 40
    .line 41
    iget-object p0, p0, LI/k;->i:Lz0/C0;

    .line 42
    .line 43
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    iput-boolean p0, p1, LI/n;->f:Z

    .line 54
    .line 55
    return-void
.end method
