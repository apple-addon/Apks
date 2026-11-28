.class public final LHi/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LHi/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LHi/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget v0, v0, LHi/g;->a:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lyi/y;

    .line 11
    .line 12
    invoke-virtual {v1}, Lyi/y;->B()LEi/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LEi/e;->j0()Lnj/l;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v2, "getStaticScope(...)"

    .line 21
    .line 22
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lyi/E$c;->INHERITED:Lyi/E$c;

    .line 26
    .line 27
    invoke-virtual {v1, v0, v2}, Lyi/E;->r(Lnj/l;Lyi/E$c;)Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :pswitch_0
    move-object v3, v1

    .line 33
    check-cast v3, LHi/j;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-object v0, v3

    .line 39
    check-cast v0, Lsj/w;

    .line 40
    .line 41
    invoke-virtual {v0}, Lsj/w;->r()LEi/e;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sget-object v9, Lbi/x;->a:Lbi/x;

    .line 46
    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_0
    invoke-interface {v1}, LEi/e;->f()Ljava/util/Collection;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v2, "getConstructors(...)"

    .line 56
    .line 57
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v1, Ljava/lang/Iterable;

    .line 61
    .line 62
    new-instance v10, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    :goto_0
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_b

    .line 76
    .line 77
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    move-object v12, v1

    .line 82
    check-cast v12, LEi/d;

    .line 83
    .line 84
    sget-object v1, LHi/b0;->k0:LHi/b0$a;

    .line 85
    .line 86
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    iget-object v2, v3, LHi/j;->e:Ltj/c;

    .line 93
    .line 94
    const-string v1, "storageManager"

    .line 95
    .line 96
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Lsj/w;->r()LEi/e;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-nez v1, :cond_1

    .line 104
    .line 105
    const/4 v14, 0x0

    .line 106
    goto :goto_1

    .line 107
    :cond_1
    invoke-virtual {v0}, Lsj/w;->H()Luj/H;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1}, Luj/k0;->d(Luj/z;)Luj/k0;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    move-object v14, v1

    .line 116
    :goto_1
    if-nez v14, :cond_2

    .line 117
    .line 118
    :goto_2
    move-object/from16 v24, v0

    .line 119
    .line 120
    const/4 v13, 0x0

    .line 121
    goto/16 :goto_7

    .line 122
    .line 123
    :cond_2
    invoke-interface {v12, v14}, LEi/d;->b(Luj/k0;)LEi/d;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-nez v4, :cond_3

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_3
    new-instance v15, LHi/b0;

    .line 131
    .line 132
    invoke-interface {v12}, LFi/a;->getAnnotations()LFi/g;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-interface {v12}, LEi/b;->getKind()LEi/b$a;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    const-string v1, "getKind(...)"

    .line 141
    .line 142
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, LHi/t;->h()LEi/b0;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    const-string v1, "getSource(...)"

    .line 150
    .line 151
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const/4 v5, 0x0

    .line 155
    move-object v1, v15

    .line 156
    invoke-direct/range {v1 .. v8}, LHi/b0;-><init>(Ltj/l;LEi/f0;LEi/d;LHi/Z;LFi/g;LEi/b$a;LEi/b0;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v12}, LEi/a;->g()Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    if-eqz v15, :cond_a

    .line 164
    .line 165
    const/16 v18, 0x0

    .line 166
    .line 167
    const/16 v19, 0x0

    .line 168
    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    move-object/from16 v16, v14

    .line 172
    .line 173
    move-object v14, v1

    .line 174
    invoke-static/range {v14 .. v19}, LHi/D;->P0(LEi/v;Ljava/util/List;Luj/k0;ZZ[Z)Ljava/util/ArrayList;

    .line 175
    .line 176
    .line 177
    move-result-object v20

    .line 178
    move-object v15, v14

    .line 179
    move-object/from16 v1, v16

    .line 180
    .line 181
    if-nez v20, :cond_4

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_4
    invoke-interface {v4}, LEi/a;->getReturnType()Luj/z;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v2}, Luj/z;->K0()Luj/o0;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-static {v2}, LL0/a;->r(Luj/z;)Luj/H;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v0}, Lsj/w;->m()Luj/H;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-static {v2, v4}, Luj/L;->c(Luj/H;Luj/H;)Luj/H;

    .line 201
    .line 202
    .line 203
    move-result-object v21

    .line 204
    invoke-interface {v12}, LEi/a;->L()LEi/X;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 209
    .line 210
    if-eqz v2, :cond_5

    .line 211
    .line 212
    invoke-interface {v2}, LEi/m0;->getType()Luj/z;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    sget-object v5, Luj/p0;->INVARIANT:Luj/p0;

    .line 217
    .line 218
    invoke-virtual {v1, v2, v5}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-static {v15, v2, v4}, Lgj/g;->h(LEi/a;Luj/z;LFi/g;)LHi/W;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    move-object/from16 v16, v2

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_5
    const/16 v16, 0x0

    .line 230
    .line 231
    :goto_3
    invoke-virtual {v0}, Lsj/w;->r()LEi/e;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    if-eqz v2, :cond_8

    .line 236
    .line 237
    invoke-interface {v12}, LEi/a;->w0()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    const-string v6, "getContextReceiverParameters(...)"

    .line 242
    .line 243
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    check-cast v5, Ljava/lang/Iterable;

    .line 247
    .line 248
    new-instance v6, Ljava/util/ArrayList;

    .line 249
    .line 250
    const/16 v7, 0xa

    .line 251
    .line 252
    invoke-static {v5, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 253
    .line 254
    .line 255
    move-result v7

    .line 256
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    const/4 v7, 0x0

    .line 264
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 265
    .line 266
    .line 267
    move-result v8

    .line 268
    if-eqz v8, :cond_7

    .line 269
    .line 270
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    add-int/lit8 v12, v7, 0x1

    .line 275
    .line 276
    if-ltz v7, :cond_6

    .line 277
    .line 278
    check-cast v8, LEi/X;

    .line 279
    .line 280
    invoke-interface {v8}, LEi/m0;->getType()Luj/z;

    .line 281
    .line 282
    .line 283
    move-result-object v14

    .line 284
    const/16 p0, 0x0

    .line 285
    .line 286
    sget-object v13, Luj/p0;->INVARIANT:Luj/p0;

    .line 287
    .line 288
    invoke-virtual {v1, v14, v13}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 289
    .line 290
    .line 291
    move-result-object v13

    .line 292
    invoke-interface {v8}, LEi/X;->getValue()Loj/f;

    .line 293
    .line 294
    .line 295
    move-result-object v8

    .line 296
    const-string v14, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"

    .line 297
    .line 298
    invoke-static {v8, v14}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    check-cast v8, Loj/e;

    .line 302
    .line 303
    invoke-interface {v8}, Loj/e;->a()Ldj/f;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    new-instance v14, LHi/W;

    .line 308
    .line 309
    move-object/from16 v24, v0

    .line 310
    .line 311
    new-instance v0, Loj/a;

    .line 312
    .line 313
    invoke-direct {v0, v2, v13, v8}, Loj/a;-><init>(LEi/e;Luj/z;Ldj/f;)V

    .line 314
    .line 315
    .line 316
    sget-object v8, Ldj/g;->a:LGj/n;

    .line 317
    .line 318
    new-instance v8, Ljava/lang/StringBuilder;

    .line 319
    .line 320
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 321
    .line 322
    .line 323
    sget-object v13, Ldj/g;->b:Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    const/16 v13, 0x5f

    .line 329
    .line 330
    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    invoke-static {v7}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    invoke-direct {v14, v2, v0, v4, v7}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;Ldj/f;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move v7, v12

    .line 351
    move-object/from16 v0, v24

    .line 352
    .line 353
    goto :goto_4

    .line 354
    :cond_6
    const/16 p0, 0x0

    .line 355
    .line 356
    invoke-static {}, Lbi/o;->z()V

    .line 357
    .line 358
    .line 359
    throw p0

    .line 360
    :cond_7
    move-object/from16 v18, v6

    .line 361
    .line 362
    :goto_5
    move-object/from16 v24, v0

    .line 363
    .line 364
    goto :goto_6

    .line 365
    :cond_8
    move-object/from16 v18, v9

    .line 366
    .line 367
    goto :goto_5

    .line 368
    :goto_6
    invoke-virtual {v3}, LHi/j;->n()Ljava/util/List;

    .line 369
    .line 370
    .line 371
    move-result-object v19

    .line 372
    sget-object v22, LEi/B;->FINAL:LEi/B;

    .line 373
    .line 374
    const/16 v17, 0x0

    .line 375
    .line 376
    iget-object v0, v3, LHi/j;->f:LEi/p;

    .line 377
    .line 378
    move-object/from16 v23, v0

    .line 379
    .line 380
    invoke-virtual/range {v15 .. v23}, LHi/D;->Q0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)V

    .line 381
    .line 382
    .line 383
    move-object v13, v15

    .line 384
    :goto_7
    if-eqz v13, :cond_9

    .line 385
    .line 386
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    :cond_9
    move-object/from16 v0, v24

    .line 390
    .line 391
    goto/16 :goto_0

    .line 392
    .line 393
    :cond_a
    const/16 p0, 0x0

    .line 394
    .line 395
    const/16 v0, 0x1c

    .line 396
    .line 397
    invoke-static {v0}, LHi/D;->I0(I)V

    .line 398
    .line 399
    .line 400
    throw p0

    .line 401
    :cond_b
    move-object v9, v10

    .line 402
    :goto_8
    return-object v9

    .line 403
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
