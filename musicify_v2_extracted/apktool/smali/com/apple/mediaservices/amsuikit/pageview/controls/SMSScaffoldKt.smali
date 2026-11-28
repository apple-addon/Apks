.class public final Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001ac\u0010\r\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "LO0/i;",
        "modifier",
        "continueButtonModifier",
        "onContinue",
        "",
        "isLoading",
        "continueEnabled",
        "Lkotlin/Function1;",
        "LS/A;",
        "content",
        "SMSScaffold",
        "(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final SMSScaffold(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "LO0/i;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZ",
            "Loi/q<",
            "-",
            "LS/A;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p4

    .line 6
    .line 7
    move-object/from16 v7, p6

    .line 8
    .line 9
    move/from16 v8, p8

    .line 10
    .line 11
    const-string v0, "onDismissRequest"

    .line 12
    .line 13
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onContinue"

    .line 17
    .line 18
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "content"

    .line 22
    .line 23
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const v0, -0x6a7a2cf4

    .line 27
    .line 28
    .line 29
    move-object/from16 v2, p7

    .line 30
    .line 31
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 32
    .line 33
    .line 34
    move-result-object v12

    .line 35
    and-int/lit8 v0, p9, 0x1

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    or-int/lit8 v0, v8, 0x6

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    and-int/lit8 v0, v8, 0x6

    .line 43
    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v0, 0x4

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v0, 0x2

    .line 55
    :goto_0
    or-int/2addr v0, v8

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move v0, v8

    .line 58
    :goto_1
    and-int/lit8 v6, p9, 0x2

    .line 59
    .line 60
    if-eqz v6, :cond_4

    .line 61
    .line 62
    or-int/lit8 v0, v0, 0x30

    .line 63
    .line 64
    :cond_3
    move-object/from16 v9, p1

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    and-int/lit8 v9, v8, 0x30

    .line 68
    .line 69
    if-nez v9, :cond_3

    .line 70
    .line 71
    move-object/from16 v9, p1

    .line 72
    .line 73
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_5

    .line 78
    .line 79
    const/16 v10, 0x20

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    const/16 v10, 0x10

    .line 83
    .line 84
    :goto_2
    or-int/2addr v0, v10

    .line 85
    :goto_3
    and-int/lit8 v10, p9, 0x4

    .line 86
    .line 87
    if-eqz v10, :cond_7

    .line 88
    .line 89
    or-int/lit16 v0, v0, 0x180

    .line 90
    .line 91
    :cond_6
    move-object/from16 v11, p2

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_7
    and-int/lit16 v11, v8, 0x180

    .line 95
    .line 96
    if-nez v11, :cond_6

    .line 97
    .line 98
    move-object/from16 v11, p2

    .line 99
    .line 100
    invoke-virtual {v12, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    if-eqz v13, :cond_8

    .line 105
    .line 106
    const/16 v13, 0x100

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_8
    const/16 v13, 0x80

    .line 110
    .line 111
    :goto_4
    or-int/2addr v0, v13

    .line 112
    :goto_5
    and-int/lit8 v13, p9, 0x8

    .line 113
    .line 114
    if-eqz v13, :cond_9

    .line 115
    .line 116
    or-int/lit16 v0, v0, 0xc00

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_9
    and-int/lit16 v13, v8, 0xc00

    .line 120
    .line 121
    if-nez v13, :cond_b

    .line 122
    .line 123
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v13

    .line 127
    if-eqz v13, :cond_a

    .line 128
    .line 129
    const/16 v13, 0x800

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_a
    const/16 v13, 0x400

    .line 133
    .line 134
    :goto_6
    or-int/2addr v0, v13

    .line 135
    :cond_b
    :goto_7
    and-int/lit8 v13, p9, 0x10

    .line 136
    .line 137
    if-eqz v13, :cond_c

    .line 138
    .line 139
    or-int/lit16 v0, v0, 0x6000

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_c
    and-int/lit16 v13, v8, 0x6000

    .line 143
    .line 144
    if-nez v13, :cond_e

    .line 145
    .line 146
    invoke-virtual {v12, v5}, Lz0/q;->c(Z)Z

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-eqz v13, :cond_d

    .line 151
    .line 152
    const/16 v13, 0x4000

    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_d
    const/16 v13, 0x2000

    .line 156
    .line 157
    :goto_8
    or-int/2addr v0, v13

    .line 158
    :cond_e
    :goto_9
    and-int/lit8 v13, p9, 0x20

    .line 159
    .line 160
    const/high16 v14, 0x30000

    .line 161
    .line 162
    if-eqz v13, :cond_10

    .line 163
    .line 164
    or-int/2addr v0, v14

    .line 165
    :cond_f
    move/from16 v13, p5

    .line 166
    .line 167
    goto :goto_b

    .line 168
    :cond_10
    and-int v13, v8, v14

    .line 169
    .line 170
    if-nez v13, :cond_f

    .line 171
    .line 172
    move/from16 v13, p5

    .line 173
    .line 174
    invoke-virtual {v12, v13}, Lz0/q;->c(Z)Z

    .line 175
    .line 176
    .line 177
    move-result v14

    .line 178
    if-eqz v14, :cond_11

    .line 179
    .line 180
    const/high16 v14, 0x20000

    .line 181
    .line 182
    goto :goto_a

    .line 183
    :cond_11
    const/high16 v14, 0x10000

    .line 184
    .line 185
    :goto_a
    or-int/2addr v0, v14

    .line 186
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 187
    .line 188
    const/high16 v16, 0x180000

    .line 189
    .line 190
    if-eqz v14, :cond_12

    .line 191
    .line 192
    or-int v0, v0, v16

    .line 193
    .line 194
    goto :goto_d

    .line 195
    :cond_12
    and-int v14, v8, v16

    .line 196
    .line 197
    if-nez v14, :cond_14

    .line 198
    .line 199
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v14

    .line 203
    if-eqz v14, :cond_13

    .line 204
    .line 205
    const/high16 v14, 0x100000

    .line 206
    .line 207
    goto :goto_c

    .line 208
    :cond_13
    const/high16 v14, 0x80000

    .line 209
    .line 210
    :goto_c
    or-int/2addr v0, v14

    .line 211
    :cond_14
    :goto_d
    const v14, 0x92493

    .line 212
    .line 213
    .line 214
    and-int/2addr v14, v0

    .line 215
    const v15, 0x92492

    .line 216
    .line 217
    .line 218
    if-ne v14, v15, :cond_16

    .line 219
    .line 220
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 221
    .line 222
    .line 223
    move-result v14

    .line 224
    if-nez v14, :cond_15

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_15
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 228
    .line 229
    .line 230
    move-object v2, v9

    .line 231
    move-object v3, v11

    .line 232
    goto/16 :goto_16

    .line 233
    .line 234
    :cond_16
    :goto_e
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 235
    .line 236
    if-eqz v6, :cond_17

    .line 237
    .line 238
    move-object v6, v15

    .line 239
    goto :goto_f

    .line 240
    :cond_17
    move-object v6, v9

    .line 241
    :goto_f
    if-eqz v10, :cond_18

    .line 242
    .line 243
    move-object v11, v15

    .line 244
    :cond_18
    sget-object v9, LO0/c$a;->n:LO0/e$a;

    .line 245
    .line 246
    const/high16 v10, 0x3f800000    # 1.0f

    .line 247
    .line 248
    invoke-static {v15, v10}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    sget-object v10, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 253
    .line 254
    const/4 v3, 0x6

    .line 255
    invoke-virtual {v10, v12, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    move/from16 p2, v3

    .line 264
    .line 265
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 266
    .line 267
    .line 268
    move-result-wide v3

    .line 269
    sget-object v10, LV0/a0;->a:LV0/a0$a;

    .line 270
    .line 271
    invoke-static {v14, v3, v4, v10}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    invoke-interface {v3, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    sget-object v4, LS/e;->c:LS/e$l;

    .line 280
    .line 281
    const/16 v10, 0x30

    .line 282
    .line 283
    invoke-static {v4, v9, v12, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    move-object v14, v3

    .line 288
    iget-wide v2, v12, Lz0/q;->T:J

    .line 289
    .line 290
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-static {v14, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v14

    .line 302
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 303
    .line 304
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 308
    .line 309
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 310
    .line 311
    .line 312
    move/from16 v18, v2

    .line 313
    .line 314
    iget-boolean v2, v12, Lz0/q;->S:Z

    .line 315
    .line 316
    if-eqz v2, :cond_19

    .line 317
    .line 318
    invoke-virtual {v12, v10}, Lz0/q;->H(Loi/a;)V

    .line 319
    .line 320
    .line 321
    goto :goto_10

    .line 322
    :cond_19
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 323
    .line 324
    .line 325
    :goto_10
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 326
    .line 327
    invoke-static {v9, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 328
    .line 329
    .line 330
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 331
    .line 332
    invoke-static {v3, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 333
    .line 334
    .line 335
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    move-object/from16 v18, v9

    .line 340
    .line 341
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 342
    .line 343
    invoke-static {v12, v3, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 344
    .line 345
    .line 346
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 347
    .line 348
    invoke-static {v12, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v19, v9

    .line 352
    .line 353
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 354
    .line 355
    invoke-static {v14, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    sget-object v14, LS/B;->a:LS/B;

    .line 359
    .line 360
    move-object/from16 v20, v9

    .line 361
    .line 362
    const v9, 0x4c5de2

    .line 363
    .line 364
    .line 365
    invoke-virtual {v12, v9}, Lz0/q;->P(I)V

    .line 366
    .line 367
    .line 368
    and-int/lit8 v9, v0, 0xe

    .line 369
    .line 370
    move-object/from16 v21, v10

    .line 371
    .line 372
    const/4 v13, 0x4

    .line 373
    if-ne v9, v13, :cond_1a

    .line 374
    .line 375
    const/4 v9, 0x1

    .line 376
    goto :goto_11

    .line 377
    :cond_1a
    const/4 v9, 0x0

    .line 378
    :goto_11
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v13

    .line 382
    move/from16 v17, v9

    .line 383
    .line 384
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 385
    .line 386
    if-nez v17, :cond_1b

    .line 387
    .line 388
    if-ne v13, v9, :cond_1c

    .line 389
    .line 390
    :cond_1b
    new-instance v13, Lcom/apple/mediaservices/amsuikit/pageview/controls/f;

    .line 391
    .line 392
    const/4 v10, 0x0

    .line 393
    invoke-direct {v13, v10, v1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/f;-><init>(ILoi/a;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    :cond_1c
    check-cast v13, Loi/a;

    .line 400
    .line 401
    const/4 v10, 0x0

    .line 402
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v17, v14

    .line 406
    .line 407
    const/4 v14, 0x1

    .line 408
    move-object/from16 v23, v9

    .line 409
    .line 410
    move/from16 v22, v10

    .line 411
    .line 412
    const-wide/16 v9, 0x0

    .line 413
    .line 414
    move-object/from16 v24, v11

    .line 415
    .line 416
    move-object v11, v13

    .line 417
    const/4 v13, 0x0

    .line 418
    move-object/from16 v30, v17

    .line 419
    .line 420
    move-object/from16 v27, v18

    .line 421
    .line 422
    move-object/from16 v28, v19

    .line 423
    .line 424
    move-object/from16 v29, v20

    .line 425
    .line 426
    move-object/from16 v26, v21

    .line 427
    .line 428
    move/from16 v1, v22

    .line 429
    .line 430
    move-object/from16 v31, v23

    .line 431
    .line 432
    move-object/from16 v25, v24

    .line 433
    .line 434
    invoke-static/range {v9 .. v14}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBar-3J-VO9M(JLoi/a;Lz0/n;II)V

    .line 435
    .line 436
    .line 437
    const/16 v9, 0x14

    .line 438
    .line 439
    int-to-float v9, v9

    .line 440
    const/4 v10, 0x0

    .line 441
    const/4 v11, 0x2

    .line 442
    invoke-static {v15, v9, v10, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v9

    .line 446
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 447
    .line 448
    invoke-static {v4, v10, v12, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 449
    .line 450
    .line 451
    move-result-object v4

    .line 452
    iget-wide v10, v12, Lz0/q;->T:J

    .line 453
    .line 454
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 455
    .line 456
    .line 457
    move-result v10

    .line 458
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 459
    .line 460
    .line 461
    move-result-object v11

    .line 462
    invoke-static {v9, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 463
    .line 464
    .line 465
    move-result-object v9

    .line 466
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 467
    .line 468
    .line 469
    iget-boolean v13, v12, Lz0/q;->S:Z

    .line 470
    .line 471
    if-eqz v13, :cond_1d

    .line 472
    .line 473
    move-object/from16 v13, v26

    .line 474
    .line 475
    invoke-virtual {v12, v13}, Lz0/q;->H(Loi/a;)V

    .line 476
    .line 477
    .line 478
    goto :goto_12

    .line 479
    :cond_1d
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 480
    .line 481
    .line 482
    :goto_12
    invoke-static {v4, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 483
    .line 484
    .line 485
    move-object/from16 v2, v27

    .line 486
    .line 487
    invoke-static {v11, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 488
    .line 489
    .line 490
    move-object/from16 v2, v28

    .line 491
    .line 492
    invoke-static {v10, v12, v2, v12, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 493
    .line 494
    .line 495
    move-object/from16 v2, v29

    .line 496
    .line 497
    invoke-static {v9, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 498
    .line 499
    .line 500
    shr-int/lit8 v2, v0, 0xf

    .line 501
    .line 502
    and-int/lit8 v2, v2, 0x70

    .line 503
    .line 504
    or-int v2, p2, v2

    .line 505
    .line 506
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    move-object/from16 v3, v30

    .line 511
    .line 512
    invoke-interface {v7, v3, v12, v2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    const/4 v2, 0x1

    .line 516
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 517
    .line 518
    .line 519
    const/high16 v4, 0x3f800000    # 1.0f

    .line 520
    .line 521
    invoke-virtual {v3, v4, v2}, LS/B;->a(FZ)LO0/i;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    invoke-static {v3, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 526
    .line 527
    .line 528
    sget v3, Lcom/apple/applemediaservices/amsuikit/R$string;->continue_button_text:I

    .line 529
    .line 530
    invoke-static {v12, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v9

    .line 534
    move-object/from16 v3, v25

    .line 535
    .line 536
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 537
    .line 538
    .line 539
    move-result-object v10

    .line 540
    sget-object v4, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->Companion:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;

    .line 541
    .line 542
    const/4 v11, 0x0

    .line 543
    const/4 v13, 0x2

    .line 544
    invoke-static {v4, v5, v11, v13, v11}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 545
    .line 546
    .line 547
    move-result-object v14

    .line 548
    const v4, 0x4c5de2

    .line 549
    .line 550
    .line 551
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 552
    .line 553
    .line 554
    and-int/lit16 v4, v0, 0x1c00

    .line 555
    .line 556
    const/16 v11, 0x800

    .line 557
    .line 558
    if-ne v4, v11, :cond_1e

    .line 559
    .line 560
    move v4, v2

    .line 561
    goto :goto_13

    .line 562
    :cond_1e
    move v4, v1

    .line 563
    :goto_13
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v11

    .line 567
    if-nez v4, :cond_20

    .line 568
    .line 569
    move-object/from16 v4, v31

    .line 570
    .line 571
    if-ne v11, v4, :cond_1f

    .line 572
    .line 573
    goto :goto_14

    .line 574
    :cond_1f
    move-object/from16 v13, p3

    .line 575
    .line 576
    goto :goto_15

    .line 577
    :cond_20
    :goto_14
    new-instance v11, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;

    .line 578
    .line 579
    const/4 v4, 0x0

    .line 580
    move-object/from16 v13, p3

    .line 581
    .line 582
    invoke-direct {v11, v4, v13}, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;-><init>(ILoi/a;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    :goto_15
    check-cast v11, Loi/a;

    .line 589
    .line 590
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 591
    .line 592
    .line 593
    shr-int/lit8 v0, v0, 0x6

    .line 594
    .line 595
    and-int/lit16 v0, v0, 0x1c00

    .line 596
    .line 597
    move-object v1, v15

    .line 598
    move-object v15, v11

    .line 599
    const/4 v11, 0x0

    .line 600
    const/4 v13, 0x0

    .line 601
    const/16 v18, 0x14

    .line 602
    .line 603
    move/from16 v17, v0

    .line 604
    .line 605
    move-object/from16 v16, v12

    .line 606
    .line 607
    move/from16 v12, p5

    .line 608
    .line 609
    invoke-static/range {v9 .. v18}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 610
    .line 611
    .line 612
    move-object/from16 v12, v16

    .line 613
    .line 614
    const/16 v0, 0x19

    .line 615
    .line 616
    int-to-float v0, v0

    .line 617
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    invoke-static {v0, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 625
    .line 626
    .line 627
    move-object v2, v6

    .line 628
    :goto_16
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 629
    .line 630
    .line 631
    move-result-object v10

    .line 632
    if-eqz v10, :cond_21

    .line 633
    .line 634
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;

    .line 635
    .line 636
    move-object/from16 v1, p0

    .line 637
    .line 638
    move-object/from16 v4, p3

    .line 639
    .line 640
    move/from16 v6, p5

    .line 641
    .line 642
    move/from16 v9, p9

    .line 643
    .line 644
    invoke-direct/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;-><init>(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;II)V

    .line 645
    .line 646
    .line 647
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 648
    .line 649
    :cond_21
    return-void
.end method

.method private static final SMSScaffold$lambda$5$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final SMSScaffold$lambda$5$lambda$4$lambda$3(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final SMSScaffold$lambda$6(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 11

    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 13
    .line 14
    move-object/from16 v7, p6

    .line 15
    .line 16
    move/from16 v10, p8

    .line 17
    .line 18
    move-object/from16 v8, p9

    .line 19
    .line 20
    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold$lambda$5$lambda$4$lambda$3(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold$lambda$5$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold$lambda$6(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
