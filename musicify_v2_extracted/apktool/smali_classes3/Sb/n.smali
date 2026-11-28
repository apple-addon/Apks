.class public final synthetic LSb/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSb/n;->a:I

    iput-object p3, p0, LSb/n;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LSb/n;->a:I

    iput-object p1, p0, LSb/n;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LSb/n;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LSb/n;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lz0/U0;

    .line 11
    .line 12
    move-object/from16 v1, p1

    .line 13
    .line 14
    check-cast v1, Ljava/util/Set;

    .line 15
    .line 16
    move-object/from16 v2, p2

    .line 17
    .line 18
    check-cast v2, LM0/g;

    .line 19
    .line 20
    iget-object v2, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v2

    .line 23
    :try_start_0
    iget-object v3, v0, Lz0/U0;->v:LQj/y0;

    .line 24
    .line 25
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lz0/U0$d;

    .line 30
    .line 31
    sget-object v4, Lz0/U0$d;->Idle:Lz0/U0$d;

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ltz v3, :cond_7

    .line 38
    .line 39
    iget-object v3, v0, Lz0/U0;->i:LF/L;

    .line 40
    .line 41
    instance-of v4, v1, LB0/e;

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    check-cast v1, LB0/e;

    .line 47
    .line 48
    iget-object v1, v1, LB0/e;->a:LF/X;

    .line 49
    .line 50
    iget-object v4, v1, LF/X;->b:[Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v1, v1, LF/X;->a:[J

    .line 53
    .line 54
    array-length v6, v1

    .line 55
    add-int/lit8 v6, v6, -0x2

    .line 56
    .line 57
    if-ltz v6, :cond_6

    .line 58
    .line 59
    const/4 v7, 0x0

    .line 60
    move v8, v7

    .line 61
    :goto_0
    aget-wide v9, v1, v8

    .line 62
    .line 63
    not-long v11, v9

    .line 64
    const/4 v13, 0x7

    .line 65
    shl-long/2addr v11, v13

    .line 66
    and-long/2addr v11, v9

    .line 67
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    and-long/2addr v11, v13

    .line 73
    cmp-long v11, v11, v13

    .line 74
    .line 75
    if-eqz v11, :cond_3

    .line 76
    .line 77
    sub-int v11, v8, v6

    .line 78
    .line 79
    not-int v11, v11

    .line 80
    ushr-int/lit8 v11, v11, 0x1f

    .line 81
    .line 82
    const/16 v12, 0x8

    .line 83
    .line 84
    rsub-int/lit8 v11, v11, 0x8

    .line 85
    .line 86
    move v13, v7

    .line 87
    :goto_1
    if-ge v13, v11, :cond_2

    .line 88
    .line 89
    const-wide/16 v14, 0xff

    .line 90
    .line 91
    and-long/2addr v14, v9

    .line 92
    const-wide/16 v16, 0x80

    .line 93
    .line 94
    cmp-long v14, v14, v16

    .line 95
    .line 96
    if-gez v14, :cond_1

    .line 97
    .line 98
    shl-int/lit8 v14, v8, 0x3

    .line 99
    .line 100
    add-int/2addr v14, v13

    .line 101
    aget-object v14, v4, v14

    .line 102
    .line 103
    instance-of v15, v14, LM0/x;

    .line 104
    .line 105
    if-eqz v15, :cond_0

    .line 106
    .line 107
    move-object v15, v14

    .line 108
    check-cast v15, LM0/x;

    .line 109
    .line 110
    invoke-virtual {v15, v5}, LM0/x;->h(I)Z

    .line 111
    .line 112
    .line 113
    move-result v15

    .line 114
    if-nez v15, :cond_0

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    goto :goto_5

    .line 119
    :cond_0
    invoke-virtual {v3, v14}, LF/L;->d(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_1
    :goto_2
    shr-long/2addr v9, v12

    .line 123
    add-int/lit8 v13, v13, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    if-ne v11, v12, :cond_6

    .line 127
    .line 128
    :cond_3
    if-eq v8, v6, :cond_6

    .line 129
    .line 130
    add-int/lit8 v8, v8, 0x1

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_4
    check-cast v1, Ljava/lang/Iterable;

    .line 134
    .line 135
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    if-eqz v4, :cond_6

    .line 144
    .line 145
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    instance-of v6, v4, LM0/x;

    .line 150
    .line 151
    if-eqz v6, :cond_5

    .line 152
    .line 153
    move-object v6, v4

    .line 154
    check-cast v6, LM0/x;

    .line 155
    .line 156
    invoke-virtual {v6, v5}, LM0/x;->h(I)Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-nez v6, :cond_5

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_5
    invoke-virtual {v3, v4}, LF/L;->d(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_6
    invoke-virtual {v0}, Lz0/U0;->B()LNj/j;

    .line 168
    .line 169
    .line 170
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 171
    goto :goto_4

    .line 172
    :cond_7
    const/4 v0, 0x0

    .line 173
    :goto_4
    monitor-exit v2

    .line 174
    if-eqz v0, :cond_8

    .line 175
    .line 176
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    check-cast v0, LNj/l;

    .line 179
    .line 180
    invoke-virtual {v0, v1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 184
    .line 185
    return-object v0

    .line 186
    :goto_5
    monitor-exit v2

    .line 187
    throw v0

    .line 188
    :pswitch_0
    move-object/from16 v1, p1

    .line 189
    .line 190
    check-cast v1, Lz0/n;

    .line 191
    .line 192
    move-object/from16 v2, p2

    .line 193
    .line 194
    check-cast v2, Ljava/lang/Integer;

    .line 195
    .line 196
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    and-int/lit8 v3, v2, 0x3

    .line 201
    .line 202
    const/4 v4, 0x2

    .line 203
    const/4 v5, 0x1

    .line 204
    const/4 v6, 0x0

    .line 205
    if-eq v3, v4, :cond_9

    .line 206
    .line 207
    move v3, v5

    .line 208
    goto :goto_6

    .line 209
    :cond_9
    move v3, v6

    .line 210
    :goto_6
    and-int/2addr v2, v5

    .line 211
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_e

    .line 216
    .line 217
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 218
    .line 219
    sget v3, Lq0/c0;->a:F

    .line 220
    .line 221
    invoke-static {v2, v3, v3}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 226
    .line 227
    invoke-static {v3, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-interface {v1}, Lz0/n;->K()I

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 244
    .line 245
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 249
    .line 250
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    if-eqz v8, :cond_d

    .line 255
    .line 256
    invoke-interface {v1}, Lz0/n;->G()V

    .line 257
    .line 258
    .line 259
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 260
    .line 261
    .line 262
    move-result v8

    .line 263
    if-eqz v8, :cond_a

    .line 264
    .line 265
    invoke-interface {v1, v7}, Lz0/n;->H(Loi/a;)V

    .line 266
    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_a
    invoke-interface {v1}, Lz0/n;->r()V

    .line 270
    .line 271
    .line 272
    :goto_7
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 273
    .line 274
    invoke-static {v3, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 278
    .line 279
    invoke-static {v5, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 283
    .line 284
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    if-nez v5, :cond_b

    .line 289
    .line 290
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-nez v5, :cond_c

    .line 303
    .line 304
    :cond_b
    invoke-static {v4, v1, v4, v3}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 305
    .line 306
    .line 307
    :cond_c
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 308
    .line 309
    invoke-static {v2, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 310
    .line 311
    .line 312
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    iget-object v0, v0, LSb/n;->b:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v0, LH0/h;

    .line 319
    .line 320
    invoke-virtual {v0, v1, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    invoke-interface {v1}, Lz0/n;->u()V

    .line 324
    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_d
    invoke-static {}, LNj/K;->g()V

    .line 328
    .line 329
    .line 330
    const/4 v0, 0x0

    .line 331
    throw v0

    .line 332
    :cond_e
    invoke-interface {v1}, Lz0/n;->I()V

    .line 333
    .line 334
    .line 335
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 336
    .line 337
    return-object v0

    .line 338
    :pswitch_1
    move-object/from16 v1, p1

    .line 339
    .line 340
    check-cast v1, Lz0/n;

    .line 341
    .line 342
    move-object/from16 v2, p2

    .line 343
    .line 344
    check-cast v2, Ljava/lang/Integer;

    .line 345
    .line 346
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    const/4 v2, 0x1

    .line 350
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    iget-object v0, v0, LSb/n;->b:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast v0, Lmc/s;

    .line 357
    .line 358
    invoke-virtual {v0, v1, v2}, Lmc/s;->e1(Lz0/n;I)V

    .line 359
    .line 360
    .line 361
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 362
    .line 363
    return-object v0

    .line 364
    :pswitch_2
    move-object/from16 v1, p1

    .line 365
    .line 366
    check-cast v1, LK9/a;

    .line 367
    .line 368
    move-object/from16 v2, p2

    .line 369
    .line 370
    check-cast v2, Ljava/lang/String;

    .line 371
    .line 372
    iget-object v0, v0, LSb/n;->b:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 375
    .line 376
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK9/a;Ljava/lang/String;)Lkotlin/Unit;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    return-object v0

    .line 381
    :pswitch_3
    move-object/from16 v1, p1

    .line 382
    .line 383
    check-cast v1, Lz0/n;

    .line 384
    .line 385
    move-object/from16 v2, p2

    .line 386
    .line 387
    check-cast v2, Ljava/lang/Integer;

    .line 388
    .line 389
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 390
    .line 391
    .line 392
    const/16 v2, 0x37

    .line 393
    .line 394
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    iget-object v0, v0, LSb/n;->b:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast v0, LSb/v;

    .line 401
    .line 402
    invoke-virtual {v0, v1, v2}, LSb/v;->b(Lz0/n;I)V

    .line 403
    .line 404
    .line 405
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 406
    .line 407
    return-object v0

    .line 408
    nop

    .line 409
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
