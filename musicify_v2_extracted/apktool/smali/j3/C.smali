.class public final Lj3/C;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lj3/G;Landroid/content/Context;Lj3/j;Lj3/F;LN5/Y;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    instance-of v1, v0, Lj3/v;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Lj3/v;

    .line 15
    .line 16
    iget v4, v1, Lj3/v;->k:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v4, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v4, v6

    .line 25
    iput v4, v1, Lj3/v;->k:I

    .line 26
    .line 27
    :goto_0
    move-object v9, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v1, Lj3/v;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v0, v9, Lj3/v;->j:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v1, v9, Lj3/v;->k:I

    .line 40
    .line 41
    const/4 v11, 0x2

    .line 42
    const/4 v12, 0x0

    .line 43
    const/4 v13, 0x1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    if-eq v1, v13, :cond_2

    .line 47
    .line 48
    if-ne v1, v11, :cond_1

    .line 49
    .line 50
    iget-object v1, v9, Lj3/v;->d:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Lz0/w;

    .line 53
    .line 54
    iget-object v2, v9, Lj3/v;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Lz0/U0;

    .line 57
    .line 58
    iget-object v3, v9, Lj3/v;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, LNj/r0;

    .line 61
    .line 62
    iget-object v4, v9, Lj3/v;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v4, Lj3/h;

    .line 65
    .line 66
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto/16 :goto_9

    .line 73
    .line 74
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    iget-object v1, v9, Lj3/v;->h:Lz0/A;

    .line 83
    .line 84
    iget-object v2, v9, Lj3/v;->g:Lz0/U0;

    .line 85
    .line 86
    iget-object v3, v9, Lj3/v;->f:LNj/J0;

    .line 87
    .line 88
    iget-object v4, v9, Lj3/v;->e:Lj3/h;

    .line 89
    .line 90
    iget-object v5, v9, Lj3/v;->d:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v5, Lj3/F;

    .line 93
    .line 94
    iget-object v6, v9, Lj3/v;->c:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v6, Lj3/j;

    .line 97
    .line 98
    iget-object v7, v9, Lj3/v;->b:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v7, Landroid/content/Context;

    .line 101
    .line 102
    iget-object v8, v9, Lj3/v;->a:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v8, Lj3/G;

    .line 105
    .line 106
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    .line 109
    move-object v14, v4

    .line 110
    move-object v4, v2

    .line 111
    move-object v2, v6

    .line 112
    move-object v6, v3

    .line 113
    move-object v3, v7

    .line 114
    move-object v7, v5

    .line 115
    move-object v5, v8

    .line 116
    goto/16 :goto_2

    .line 117
    .line 118
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    new-instance v14, Lj3/h;

    .line 122
    .line 123
    invoke-direct {v14, v5}, Lj3/h;-><init>(Lj3/G;)V

    .line 124
    .line 125
    .line 126
    new-instance v0, Lj3/B;

    .line 127
    .line 128
    invoke-direct {v0, v11, v12}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 129
    .line 130
    .line 131
    const/4 v15, 0x3

    .line 132
    invoke-static {v5, v12, v12, v0, v15}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    invoke-virtual {v2}, Lj3/j;->a()LZ2/a1;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 143
    .line 144
    .line 145
    move-result-object v16

    .line 146
    new-instance v0, Lj3/u;

    .line 147
    .line 148
    invoke-direct {v0, v5, v2, v3}, Lj3/u;-><init>(Lj3/G;Lj3/j;Landroid/content/Context;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual/range {p4 .. p4}, LN5/Y;->invoke()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, LNj/r0;

    .line 156
    .line 157
    invoke-interface {v5}, LNj/G;->getCoroutineContext()Lei/e;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    sget-object v6, LNj/r0$a;->a:LNj/r0$a;

    .line 162
    .line 163
    invoke-interface {v4, v6}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    check-cast v4, LNj/r0;

    .line 168
    .line 169
    if-eqz v4, :cond_4

    .line 170
    .line 171
    new-instance v6, LD0/g;

    .line 172
    .line 173
    const/4 v13, 0x6

    .line 174
    invoke-direct {v6, v1, v13}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v4, v6}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 178
    .line 179
    .line 180
    :cond_4
    invoke-interface {v5}, LNj/G;->getCoroutineContext()Lei/e;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-interface {v4, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-interface {v1, v0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    new-instance v1, Lz0/U0;

    .line 193
    .line 194
    invoke-direct {v1, v0}, Lz0/U0;-><init>(Lei/e;)V

    .line 195
    .line 196
    .line 197
    new-instance v0, LX2/b;

    .line 198
    .line 199
    invoke-direct {v0, v8}, LX2/b;-><init>(LX2/p;)V

    .line 200
    .line 201
    .line 202
    new-instance v4, Lz0/A;

    .line 203
    .line 204
    invoke-direct {v4, v1, v0}, Lz0/A;-><init>(Lz0/x;Lp/b;)V

    .line 205
    .line 206
    .line 207
    :try_start_2
    new-instance v0, Lj3/w;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 208
    .line 209
    const/4 v6, 0x0

    .line 210
    move-object/from16 v18, v4

    .line 211
    .line 212
    move-object v4, v1

    .line 213
    move-object/from16 v1, v18

    .line 214
    .line 215
    :try_start_3
    invoke-direct/range {v0 .. v6}, Lj3/w;-><init>(Lz0/A;Lj3/j;Landroid/content/Context;Lz0/U0;Lj3/G;Lkotlin/coroutines/Continuation;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 216
    .line 217
    .line 218
    move-object v13, v1

    .line 219
    move-object v1, v4

    .line 220
    :try_start_4
    invoke-static {v5, v14, v12, v0, v11}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 221
    .line 222
    .line 223
    new-instance v0, Lj3/x;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 224
    .line 225
    move-object v5, v8

    .line 226
    const/4 v8, 0x0

    .line 227
    move-object/from16 v6, p0

    .line 228
    .line 229
    move-object/from16 v4, p1

    .line 230
    .line 231
    move-object/from16 v2, p2

    .line 232
    .line 233
    move-object/from16 v17, v7

    .line 234
    .line 235
    move-object/from16 v3, v16

    .line 236
    .line 237
    move-object/from16 v7, p3

    .line 238
    .line 239
    :try_start_5
    invoke-direct/range {v0 .. v8}, Lj3/x;-><init>(Lz0/U0;Lj3/j;LQj/y0;Landroid/content/Context;LX2/p;Lj3/G;Lj3/F;Lkotlin/coroutines/Continuation;)V

    .line 240
    .line 241
    .line 242
    move-object v5, v4

    .line 243
    move-object v4, v0

    .line 244
    move-object v0, v3

    .line 245
    move-object v3, v5

    .line 246
    move-object v5, v6

    .line 247
    invoke-static {v5, v12, v12, v4, v15}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 248
    .line 249
    .line 250
    new-instance v4, Lj3/y;

    .line 251
    .line 252
    invoke-direct {v4, v11, v12}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 253
    .line 254
    .line 255
    iput-object v5, v9, Lj3/v;->a:Ljava/lang/Object;

    .line 256
    .line 257
    iput-object v3, v9, Lj3/v;->b:Ljava/lang/Object;

    .line 258
    .line 259
    iput-object v2, v9, Lj3/v;->c:Ljava/lang/Object;

    .line 260
    .line 261
    move-object/from16 v7, p3

    .line 262
    .line 263
    iput-object v7, v9, Lj3/v;->d:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v14, v9, Lj3/v;->e:Lj3/h;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 266
    .line 267
    move-object/from16 v6, v17

    .line 268
    .line 269
    :try_start_6
    iput-object v6, v9, Lj3/v;->f:LNj/J0;

    .line 270
    .line 271
    iput-object v1, v9, Lj3/v;->g:Lz0/U0;

    .line 272
    .line 273
    iput-object v13, v9, Lj3/v;->h:Lz0/A;

    .line 274
    .line 275
    const/4 v8, 0x1

    .line 276
    iput v8, v9, Lj3/v;->k:I

    .line 277
    .line 278
    invoke-static {v0, v4, v9}, Lcom/apple/android/music/library3/Q0;->w(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 282
    if-ne v0, v10, :cond_5

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_5
    move-object v4, v1

    .line 286
    move-object v1, v13

    .line 287
    :goto_2
    :try_start_7
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/v;

    .line 288
    .line 289
    invoke-direct {v0, v5, v7, v2, v14}, Lcom/apple/android/music/social/fragments/onboarding/v;-><init>(Lj3/G;Lj3/F;Lj3/j;Lj3/h;)V

    .line 290
    .line 291
    .line 292
    iput-object v14, v9, Lj3/v;->a:Ljava/lang/Object;

    .line 293
    .line 294
    iput-object v6, v9, Lj3/v;->b:Ljava/lang/Object;

    .line 295
    .line 296
    iput-object v4, v9, Lj3/v;->c:Ljava/lang/Object;

    .line 297
    .line 298
    iput-object v1, v9, Lj3/v;->d:Ljava/lang/Object;

    .line 299
    .line 300
    iput-object v12, v9, Lj3/v;->e:Lj3/h;

    .line 301
    .line 302
    iput-object v12, v9, Lj3/v;->f:LNj/J0;

    .line 303
    .line 304
    iput-object v12, v9, Lj3/v;->g:Lz0/U0;

    .line 305
    .line 306
    iput-object v12, v9, Lj3/v;->h:Lz0/A;

    .line 307
    .line 308
    iput v11, v9, Lj3/v;->k:I

    .line 309
    .line 310
    invoke-virtual {v2, v3, v0, v9}, Lj3/j;->g(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/v;Lgi/c;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 314
    if-ne v0, v10, :cond_6

    .line 315
    .line 316
    :goto_3
    return-object v10

    .line 317
    :cond_6
    move-object v2, v4

    .line 318
    move-object v3, v6

    .line 319
    move-object v4, v14

    .line 320
    :goto_4
    invoke-interface {v1}, Lz0/w;->dispose()V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v4}, Lj3/h;->d()V

    .line 324
    .line 325
    .line 326
    invoke-interface {v3, v12}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v2}, Lz0/U0;->z()V

    .line 330
    .line 331
    .line 332
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 333
    .line 334
    return-object v0

    .line 335
    :goto_5
    move-object v2, v4

    .line 336
    move-object v3, v6

    .line 337
    :goto_6
    move-object v4, v14

    .line 338
    goto :goto_9

    .line 339
    :catchall_1
    move-exception v0

    .line 340
    goto :goto_5

    .line 341
    :catchall_2
    move-exception v0

    .line 342
    :goto_7
    move-object v2, v1

    .line 343
    move-object v3, v6

    .line 344
    move-object v1, v13

    .line 345
    goto :goto_6

    .line 346
    :catchall_3
    move-exception v0

    .line 347
    move-object/from16 v6, v17

    .line 348
    .line 349
    goto :goto_7

    .line 350
    :catchall_4
    move-exception v0

    .line 351
    :goto_8
    move-object v6, v7

    .line 352
    goto :goto_7

    .line 353
    :catchall_5
    move-exception v0

    .line 354
    move-object v13, v1

    .line 355
    move-object v1, v4

    .line 356
    goto :goto_8

    .line 357
    :catchall_6
    move-exception v0

    .line 358
    move-object v13, v4

    .line 359
    goto :goto_8

    .line 360
    :goto_9
    invoke-interface {v1}, Lz0/w;->dispose()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v4}, Lj3/h;->d()V

    .line 364
    .line 365
    .line 366
    invoke-interface {v3, v12}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v2}, Lz0/U0;->z()V

    .line 370
    .line 371
    .line 372
    throw v0
.end method
