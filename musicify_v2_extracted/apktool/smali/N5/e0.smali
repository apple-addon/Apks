.class public final synthetic LN5/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LN5/e0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/e0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LN5/e0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LN5/e0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget v2, v0, LN5/e0;->a:I

    .line 5
    .line 6
    packed-switch v2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object v2, v0, LN5/e0;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lw0/n4;

    .line 12
    .line 13
    iget-object v3, v2, Lw0/n4;->d:Lx0/v;

    .line 14
    .line 15
    iget-object v3, v3, Lx0/v;->g:Lz0/C0;

    .line 16
    .line 17
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lw0/o4;

    .line 22
    .line 23
    sget-object v4, Lw0/L2$a;->a:[I

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    aget v3, v4, v3

    .line 30
    .line 31
    if-eq v3, v1, :cond_1

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    const/4 v4, 0x3

    .line 35
    const/4 v5, 0x0

    .line 36
    iget-object v0, v0, LN5/e0;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, LNj/G;

    .line 39
    .line 40
    if-eq v3, v1, :cond_0

    .line 41
    .line 42
    new-instance v1, Lw0/I2;

    .line 43
    .line 44
    invoke-direct {v1, v2, v5}, Lw0/I2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v5, v5, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance v1, Lw0/H2;

    .line 52
    .line 53
    invoke-direct {v1, v2, v5}, Lw0/H2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v5, v5, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v0, v0, LN5/e0;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Loi/a;

    .line 63
    .line 64
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object v0

    .line 72
    :pswitch_0
    iget-object v2, v0, LN5/e0;->d:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, LM5/B;

    .line 75
    .line 76
    iget-object v3, v0, LN5/e0;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v3, LN5/Z;

    .line 79
    .line 80
    iget-object v0, v0, LN5/e0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ljava/lang/String;

    .line 83
    .line 84
    iget-object v4, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 85
    .line 86
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v4, v0}, LU5/A;->q(Ljava/lang/String;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-gt v6, v1, :cond_e

    .line 99
    .line 100
    invoke-static {v5}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    check-cast v5, LU5/z$b;

    .line 105
    .line 106
    if-nez v5, :cond_2

    .line 107
    .line 108
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    new-instance v2, LN5/C;

    .line 113
    .line 114
    sget-object v4, LM5/j;->KEEP:LM5/j;

    .line 115
    .line 116
    invoke-direct {v2, v3, v0, v4, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v2}, Landroidx/work/impl/utils/d;->a(LN5/C;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    goto/16 :goto_5

    .line 127
    .line 128
    :cond_2
    iget-object v6, v5, LU5/z$b;->a:Ljava/lang/String;

    .line 129
    .line 130
    invoke-interface {v4, v6}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    if-eqz v7, :cond_d

    .line 135
    .line 136
    invoke-virtual {v7}, LU5/z;->c()Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-eqz v7, :cond_c

    .line 141
    .line 142
    iget-object v7, v5, LU5/z$b;->b:LM5/C$b;

    .line 143
    .line 144
    sget-object v8, LM5/C$b;->CANCELLED:LM5/C$b;

    .line 145
    .line 146
    if-ne v7, v8, :cond_3

    .line 147
    .line 148
    invoke-interface {v4, v6}, LU5/A;->a(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    new-instance v2, LN5/C;

    .line 156
    .line 157
    sget-object v4, LM5/j;->KEEP:LM5/j;

    .line 158
    .line 159
    invoke-direct {v2, v3, v0, v4, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v2}, Landroidx/work/impl/utils/d;->a(LN5/C;)V

    .line 163
    .line 164
    .line 165
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    .line 169
    goto/16 :goto_5

    .line 170
    .line 171
    :cond_3
    iget-object v4, v2, LM5/E;->b:LU5/z;

    .line 172
    .line 173
    iget-object v5, v5, LU5/z$b;->a:Ljava/lang/String;

    .line 174
    .line 175
    const-wide/16 v14, 0x0

    .line 176
    .line 177
    const/16 v16, 0x0

    .line 178
    .line 179
    const/4 v6, 0x0

    .line 180
    const/4 v7, 0x0

    .line 181
    const/4 v8, 0x0

    .line 182
    const/4 v9, 0x0

    .line 183
    const-wide/16 v10, 0x0

    .line 184
    .line 185
    const/4 v12, 0x0

    .line 186
    const/4 v13, 0x0

    .line 187
    const v17, 0x1fffffe

    .line 188
    .line 189
    .line 190
    invoke-static/range {v4 .. v17}, LU5/z;->b(LU5/z;Ljava/lang/String;LM5/C$b;Ljava/lang/String;Landroidx/work/b;IJIIJII)LU5/z;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v4, "getProcessor(...)"

    .line 195
    .line 196
    iget-object v5, v3, LN5/Z;->f:LN5/p;

    .line 197
    .line 198
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    const-string v4, "getWorkDatabase(...)"

    .line 202
    .line 203
    iget-object v6, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 204
    .line 205
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    const-string v4, "<get-configuration>(...)"

    .line 209
    .line 210
    iget-object v7, v3, LN5/Z;->b:Landroidx/work/a;

    .line 211
    .line 212
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    const-string v4, "getSchedulers(...)"

    .line 216
    .line 217
    iget-object v3, v3, LN5/Z;->e:Ljava/util/List;

    .line 218
    .line 219
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v6}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    iget-object v8, v0, LU5/z;->a:Ljava/lang/String;

    .line 227
    .line 228
    invoke-interface {v4, v8}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    if-eqz v4, :cond_b

    .line 233
    .line 234
    iget-object v9, v4, LU5/z;->b:LM5/C$b;

    .line 235
    .line 236
    invoke-virtual {v9}, LM5/C$b;->a()Z

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    if-eqz v9, :cond_4

    .line 241
    .line 242
    sget-object v0, LM5/D$a;->NOT_APPLIED:LM5/D$a;

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_4
    invoke-virtual {v4}, LU5/z;->c()Z

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    invoke-virtual {v0}, LU5/z;->c()Z

    .line 250
    .line 251
    .line 252
    move-result v10

    .line 253
    xor-int/2addr v9, v10

    .line 254
    if-nez v9, :cond_8

    .line 255
    .line 256
    iget-object v9, v5, LN5/p;->k:Ljava/lang/Object;

    .line 257
    .line 258
    monitor-enter v9

    .line 259
    :try_start_0
    invoke-virtual {v5, v8}, LN5/p;->c(Ljava/lang/String;)LN5/j0;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    if-eqz v5, :cond_5

    .line 264
    .line 265
    :goto_1
    move/from16 v25, v1

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_5
    const/4 v1, 0x0

    .line 269
    goto :goto_1

    .line 270
    :goto_2
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 271
    if-nez v25, :cond_6

    .line 272
    .line 273
    move-object v1, v3

    .line 274
    check-cast v1, Ljava/lang/Iterable;

    .line 275
    .line 276
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    if-eqz v5, :cond_6

    .line 285
    .line 286
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    check-cast v5, LN5/r;

    .line 291
    .line 292
    invoke-interface {v5, v8}, LN5/r;->a(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_6
    new-instance v18, LN5/f0;

    .line 297
    .line 298
    iget-object v1, v2, LM5/E;->c:Ljava/util/Set;

    .line 299
    .line 300
    move-object/from16 v21, v0

    .line 301
    .line 302
    move-object/from16 v24, v1

    .line 303
    .line 304
    move-object/from16 v22, v3

    .line 305
    .line 306
    move-object/from16 v20, v4

    .line 307
    .line 308
    move-object/from16 v19, v6

    .line 309
    .line 310
    move-object/from16 v23, v8

    .line 311
    .line 312
    invoke-direct/range {v18 .. v25}, LN5/f0;-><init>(Landroidx/work/impl/WorkDatabase;LU5/z;LU5/z;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V

    .line 313
    .line 314
    .line 315
    move-object/from16 v2, v18

    .line 316
    .line 317
    move-object/from16 v0, v19

    .line 318
    .line 319
    move-object/from16 v1, v22

    .line 320
    .line 321
    invoke-virtual {v0, v2}, Landroidx/room/w;->runInTransaction(Ljava/lang/Runnable;)V

    .line 322
    .line 323
    .line 324
    if-nez v25, :cond_7

    .line 325
    .line 326
    invoke-static {v7, v0, v1}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 327
    .line 328
    .line 329
    :cond_7
    sget-object v0, LM5/D$a;->NOT_APPLIED:LM5/D$a;

    .line 330
    .line 331
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 332
    .line 333
    :goto_5
    return-object v0

    .line 334
    :catchall_0
    move-exception v0

    .line 335
    :try_start_1
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 336
    throw v0

    .line 337
    :cond_8
    move-object/from16 v21, v0

    .line 338
    .line 339
    move-object/from16 v20, v4

    .line 340
    .line 341
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 342
    .line 343
    new-instance v1, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    const-string v2, "Can\'t update "

    .line 346
    .line 347
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual/range {v20 .. v20}, LU5/z;->c()Z

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    const-string v3, "OneTime"

    .line 355
    .line 356
    const-string v4, "Periodic"

    .line 357
    .line 358
    if-eqz v2, :cond_9

    .line 359
    .line 360
    move-object v2, v4

    .line 361
    goto :goto_6

    .line 362
    :cond_9
    move-object v2, v3

    .line 363
    :goto_6
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    const-string v2, " Worker to "

    .line 367
    .line 368
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual/range {v21 .. v21}, LU5/z;->c()Z

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    if-eqz v2, :cond_a

    .line 376
    .line 377
    move-object v3, v4

    .line 378
    :cond_a
    const-string v2, " Worker. Update operation must preserve worker\'s type."

    .line 379
    .line 380
    invoke-static {v1, v3, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_b
    move-object v0, v8

    .line 389
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 390
    .line 391
    const-string v2, "Worker with "

    .line 392
    .line 393
    const-string v3, " doesn\'t exist"

    .line 394
    .line 395
    invoke-static {v2, v0, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    throw v1

    .line 403
    :cond_c
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 404
    .line 405
    const-string v1, "Can\'t update OneTimeWorker to Periodic Worker. Update operation must preserve worker\'s type."

    .line 406
    .line 407
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    throw v0

    .line 411
    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 412
    .line 413
    const-string v2, "WorkSpec with "

    .line 414
    .line 415
    const-string v3, ", that matches a name \""

    .line 416
    .line 417
    const-string v4, "\", wasn\'t found"

    .line 418
    .line 419
    invoke-static {v2, v6, v3, v0, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    throw v1

    .line 427
    :cond_e
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 428
    .line 429
    const-string v1, "Can\'t apply UPDATE policy to the chains of work."

    .line 430
    .line 431
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    throw v0

    .line 435
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
