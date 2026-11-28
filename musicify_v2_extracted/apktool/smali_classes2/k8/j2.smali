.class public final Lk8/j2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;Loi/l;Lz0/n;I)V
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/DataProvider;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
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
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    const-string v0, "tickets"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "onTicketClicked"

    .line 15
    .line 16
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "onVendorFootnoteClicked"

    .line 20
    .line 21
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x20a775d7

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p4

    .line 28
    .line 29
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v14

    .line 33
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x2

    .line 42
    :goto_0
    or-int v0, p5, v0

    .line 43
    .line 44
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_1

    .line 49
    .line 50
    const/16 v5, 0x20

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/16 v5, 0x10

    .line 54
    .line 55
    :goto_1
    or-int/2addr v0, v5

    .line 56
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    const/16 v6, 0x100

    .line 61
    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    move v5, v6

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/16 v5, 0x80

    .line 67
    .line 68
    :goto_2
    or-int/2addr v0, v5

    .line 69
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    const/16 v7, 0x800

    .line 74
    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    move v5, v7

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const/16 v5, 0x400

    .line 80
    .line 81
    :goto_3
    or-int/2addr v0, v5

    .line 82
    and-int/lit16 v5, v0, 0x493

    .line 83
    .line 84
    const/16 v8, 0x492

    .line 85
    .line 86
    if-ne v5, v8, :cond_5

    .line 87
    .line 88
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-nez v5, :cond_4

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    move-object v0, v3

    .line 99
    goto/16 :goto_a

    .line 100
    .line 101
    :cond_5
    :goto_4
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 102
    .line 103
    const-string v8, "ticket_modal_bottom_sheet"

    .line 104
    .line 105
    invoke-static {v5, v8, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    sget-object v9, LS/e;->c:LS/e$l;

    .line 110
    .line 111
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 112
    .line 113
    const/4 v11, 0x0

    .line 114
    invoke-static {v9, v10, v14, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-wide v12, v14, Lz0/q;->T:J

    .line 119
    .line 120
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    invoke-static {v8, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 133
    .line 134
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 138
    .line 139
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 140
    .line 141
    .line 142
    iget-boolean v15, v14, Lz0/q;->S:Z

    .line 143
    .line 144
    if-eqz v15, :cond_6

    .line 145
    .line 146
    invoke-virtual {v14, v13}, Lz0/q;->H(Loi/a;)V

    .line 147
    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_6
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 151
    .line 152
    .line 153
    :goto_5
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 154
    .line 155
    invoke-static {v9, v13, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 159
    .line 160
    invoke-static {v12, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 168
    .line 169
    invoke-static {v14, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 170
    .line 171
    .line 172
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 173
    .line 174
    invoke-static {v14, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 175
    .line 176
    .line 177
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 178
    .line 179
    invoke-static {v8, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    sget-object v8, LO0/c$a;->n:LO0/e$a;

    .line 183
    .line 184
    move v9, v6

    .line 185
    new-instance v6, LS/e0;

    .line 186
    .line 187
    invoke-direct {v6, v8}, LS/e0;-><init>(LO0/e$a;)V

    .line 188
    .line 189
    .line 190
    const v10, 0x7f140591

    .line 191
    .line 192
    .line 193
    invoke-static {v14, v10}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    sget-object v12, LRb/n;->e:Lz0/E1;

    .line 198
    .line 199
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    check-cast v12, Lbc/g;

    .line 204
    .line 205
    iget-object v12, v12, Lbc/g;->n:Lg8/a;

    .line 206
    .line 207
    invoke-virtual {v12, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 208
    .line 209
    .line 210
    move-result-object v25

    .line 211
    const/16 v24, 0x0

    .line 212
    .line 213
    const/16 v27, 0x0

    .line 214
    .line 215
    move v12, v7

    .line 216
    move-object v13, v8

    .line 217
    const-wide/16 v7, 0x0

    .line 218
    .line 219
    move-object/from16 v16, v5

    .line 220
    .line 221
    move v15, v9

    .line 222
    move-object v5, v10

    .line 223
    const-wide/16 v9, 0x0

    .line 224
    .line 225
    move/from16 v17, v11

    .line 226
    .line 227
    const/4 v11, 0x0

    .line 228
    move/from16 v18, v12

    .line 229
    .line 230
    const/4 v12, 0x0

    .line 231
    move-object/from16 v19, v13

    .line 232
    .line 233
    const/4 v13, 0x0

    .line 234
    move-object/from16 v26, v14

    .line 235
    .line 236
    move/from16 v20, v15

    .line 237
    .line 238
    const-wide/16 v14, 0x0

    .line 239
    .line 240
    move-object/from16 v21, v16

    .line 241
    .line 242
    const/16 v16, 0x0

    .line 243
    .line 244
    move/from16 v22, v17

    .line 245
    .line 246
    const/16 v17, 0x0

    .line 247
    .line 248
    move/from16 v23, v18

    .line 249
    .line 250
    move-object/from16 v28, v19

    .line 251
    .line 252
    const-wide/16 v18, 0x0

    .line 253
    .line 254
    move/from16 v29, v20

    .line 255
    .line 256
    const/16 v20, 0x0

    .line 257
    .line 258
    move-object/from16 v30, v21

    .line 259
    .line 260
    const/16 v21, 0x0

    .line 261
    .line 262
    move/from16 v31, v22

    .line 263
    .line 264
    const/16 v22, 0x0

    .line 265
    .line 266
    move/from16 v32, v23

    .line 267
    .line 268
    const/16 v23, 0x0

    .line 269
    .line 270
    move-object/from16 v33, v28

    .line 271
    .line 272
    const/16 v28, 0x0

    .line 273
    .line 274
    move/from16 v34, v29

    .line 275
    .line 276
    const v29, 0x1fffc

    .line 277
    .line 278
    .line 279
    move-object/from16 v3, v30

    .line 280
    .line 281
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v14, v26

    .line 285
    .line 286
    const-string v5, "ticket_modal_ticket_list"

    .line 287
    .line 288
    invoke-static {v3, v5, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    const/4 v3, 0x3

    .line 293
    const/4 v6, 0x0

    .line 294
    invoke-static {v6, v14, v3}, LU/O;->a(ILz0/n;I)LU/L;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    sget v6, Lk8/k2;->c:F

    .line 299
    .line 300
    sget v7, Lk8/k2;->a:F

    .line 301
    .line 302
    sget v8, Lk8/k2;->b:F

    .line 303
    .line 304
    new-instance v9, LS/T0;

    .line 305
    .line 306
    invoke-direct {v9, v6, v7, v6, v8}, LS/T0;-><init>(FFFF)V

    .line 307
    .line 308
    .line 309
    sget v6, Lk8/k2;->d:F

    .line 310
    .line 311
    invoke-static {v6}, LS/e;->g(F)LS/e$j;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    const v6, 0x6188c408

    .line 316
    .line 317
    .line 318
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    and-int/lit16 v7, v0, 0x380

    .line 326
    .line 327
    const/4 v11, 0x1

    .line 328
    const/16 v15, 0x100

    .line 329
    .line 330
    if-ne v7, v15, :cond_7

    .line 331
    .line 332
    move v7, v11

    .line 333
    goto :goto_6

    .line 334
    :cond_7
    const/4 v7, 0x0

    .line 335
    :goto_6
    or-int/2addr v6, v7

    .line 336
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v7

    .line 340
    or-int/2addr v6, v7

    .line 341
    and-int/lit16 v0, v0, 0x1c00

    .line 342
    .line 343
    const/16 v12, 0x800

    .line 344
    .line 345
    if-ne v0, v12, :cond_8

    .line 346
    .line 347
    move v0, v11

    .line 348
    goto :goto_7

    .line 349
    :cond_8
    const/4 v0, 0x0

    .line 350
    :goto_7
    or-int/2addr v0, v6

    .line 351
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    if-nez v0, :cond_a

    .line 356
    .line 357
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 358
    .line 359
    if-ne v6, v0, :cond_9

    .line 360
    .line 361
    goto :goto_8

    .line 362
    :cond_9
    move-object/from16 v0, p2

    .line 363
    .line 364
    goto :goto_9

    .line 365
    :cond_a
    :goto_8
    new-instance v6, Lk8/h2;

    .line 366
    .line 367
    move-object/from16 v0, p2

    .line 368
    .line 369
    invoke-direct {v6, v1, v0, v2, v4}, Lk8/h2;-><init>(Ljava/util/List;Loi/l;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v14, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :goto_9
    move-object v13, v6

    .line 376
    check-cast v13, Loi/l;

    .line 377
    .line 378
    const/4 v6, 0x0

    .line 379
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 380
    .line 381
    .line 382
    move v6, v11

    .line 383
    const/4 v11, 0x0

    .line 384
    const/4 v12, 0x0

    .line 385
    const/4 v10, 0x0

    .line 386
    const v15, 0x36000

    .line 387
    .line 388
    .line 389
    const/16 v16, 0x1c8

    .line 390
    .line 391
    move v7, v6

    .line 392
    move-object v6, v3

    .line 393
    move v3, v7

    .line 394
    move-object v7, v9

    .line 395
    move-object/from16 v9, v33

    .line 396
    .line 397
    invoke-static/range {v5 .. v16}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 401
    .line 402
    .line 403
    :goto_a
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    if-eqz v7, :cond_b

    .line 408
    .line 409
    new-instance v0, Lk8/i2;

    .line 410
    .line 411
    const/4 v6, 0x0

    .line 412
    move-object/from16 v3, p2

    .line 413
    .line 414
    move/from16 v5, p5

    .line 415
    .line 416
    invoke-direct/range {v0 .. v6}, Lk8/i2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V

    .line 417
    .line 418
    .line 419
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 420
    .line 421
    :cond_b
    return-void
.end method
