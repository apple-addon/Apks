.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0002\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\r\u00b2\u0006\u000c\u0010\u000c\u001a\u00020\u000b8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
        "privacyBundle",
        "LO0/i;",
        "modifier",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "PrivacyLink",
        "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V",
        "PrivacyLinkPreview",
        "(Lz0/n;I)V",
        "",
        "animatedAlpha",
        "onboardingkit-ui_tvRelease"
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
.method public static final PrivacyLink(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V
    .locals 47
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
            "LO0/i;",
            "Loi/a<",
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
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    const-string v0, "privacyBundle"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onClick"

    .line 13
    .line 14
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x3f2d70d7

    .line 18
    .line 19
    .line 20
    move-object/from16 v2, p3

    .line 21
    .line 22
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v10

    .line 26
    and-int/lit8 v0, p5, 0x1

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    or-int/lit8 v0, v4, 0x6

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    and-int/lit8 v0, v4, 0x6

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v0, 0x2

    .line 46
    :goto_0
    or-int/2addr v0, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v0, v4

    .line 49
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 50
    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    or-int/lit8 v0, v0, 0x30

    .line 54
    .line 55
    :cond_3
    move-object/from16 v5, p1

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    and-int/lit8 v5, v4, 0x30

    .line 59
    .line 60
    if-nez v5, :cond_3

    .line 61
    .line 62
    move-object/from16 v5, p1

    .line 63
    .line 64
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_5

    .line 69
    .line 70
    const/16 v6, 0x20

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    const/16 v6, 0x10

    .line 74
    .line 75
    :goto_2
    or-int/2addr v0, v6

    .line 76
    :goto_3
    and-int/lit8 v6, p5, 0x4

    .line 77
    .line 78
    const/16 v11, 0x100

    .line 79
    .line 80
    if-eqz v6, :cond_6

    .line 81
    .line 82
    or-int/lit16 v0, v0, 0x180

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_6
    and-int/lit16 v6, v4, 0x180

    .line 86
    .line 87
    if-nez v6, :cond_8

    .line 88
    .line 89
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_7

    .line 94
    .line 95
    move v6, v11

    .line 96
    goto :goto_4

    .line 97
    :cond_7
    const/16 v6, 0x80

    .line 98
    .line 99
    :goto_4
    or-int/2addr v0, v6

    .line 100
    :cond_8
    :goto_5
    and-int/lit16 v6, v0, 0x93

    .line 101
    .line 102
    const/16 v7, 0x92

    .line 103
    .line 104
    if-ne v6, v7, :cond_a

    .line 105
    .line 106
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-nez v6, :cond_9

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_9
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 114
    .line 115
    .line 116
    move-object v2, v5

    .line 117
    goto/16 :goto_b

    .line 118
    .line 119
    :cond_a
    :goto_6
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 120
    .line 121
    if-eqz v2, :cond_b

    .line 122
    .line 123
    move-object v2, v12

    .line 124
    goto :goto_7

    .line 125
    :cond_b
    move-object v2, v5

    .line 126
    :goto_7
    const v5, 0x6e3c21fe

    .line 127
    .line 128
    .line 129
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-ne v5, v13, :cond_c

    .line 139
    .line 140
    invoke-static {v10}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    :cond_c
    move-object v15, v5

    .line 145
    check-cast v15, LQ/k;

    .line 146
    .line 147
    const/4 v14, 0x0

    .line 148
    invoke-virtual {v10, v14}, Lz0/q;->Y(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    if-ne v5, v13, :cond_d

    .line 156
    .line 157
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_d
    check-cast v5, Lz0/t0;

    .line 167
    .line 168
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    if-ne v6, v13, :cond_e

    .line 173
    .line 174
    new-instance v6, LQ/n;

    .line 175
    .line 176
    const/4 v7, 0x0

    .line 177
    invoke-direct {v6, v15, v5, v7}, LQ/n;-><init>(LQ/k;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_e
    check-cast v6, Loi/p;

    .line 184
    .line 185
    invoke-static {v15, v6, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    check-cast v5, Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_f

    .line 199
    .line 200
    const/high16 v5, 0x3f000000    # 0.5f

    .line 201
    .line 202
    goto :goto_8

    .line 203
    :cond_f
    const/high16 v5, 0x3f800000    # 1.0f

    .line 204
    .line 205
    :goto_8
    const/4 v6, 0x0

    .line 206
    const-string v7, "alpha"

    .line 207
    .line 208
    const/16 v9, 0xc00

    .line 209
    .line 210
    move-object/from16 v26, v10

    .line 211
    .line 212
    const/16 v10, 0x16

    .line 213
    .line 214
    move-object/from16 v8, v26

    .line 215
    .line 216
    invoke-static/range {v5 .. v10}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    move-object v10, v8

    .line 221
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 222
    .line 223
    invoke-static {v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLink$lambda$1(Lz0/D1;)F

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    invoke-static {v12, v5}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    const v7, 0x4c5de2

    .line 232
    .line 233
    .line 234
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 235
    .line 236
    .line 237
    and-int/lit16 v0, v0, 0x380

    .line 238
    .line 239
    const/4 v7, 0x1

    .line 240
    if-ne v0, v11, :cond_10

    .line 241
    .line 242
    move v0, v7

    .line 243
    goto :goto_9

    .line 244
    :cond_10
    move v0, v14

    .line 245
    :goto_9
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    if-nez v0, :cond_11

    .line 250
    .line 251
    if-ne v8, v13, :cond_12

    .line 252
    .line 253
    :cond_11
    new-instance v8, Lcb/i1;

    .line 254
    .line 255
    const/4 v0, 0x1

    .line 256
    invoke-direct {v8, v0, v3}, Lcb/i1;-><init>(ILoi/a;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v10, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_12
    move-object/from16 v19, v8

    .line 263
    .line 264
    check-cast v19, Loi/a;

    .line 265
    .line 266
    invoke-virtual {v10, v14}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    const/16 v17, 0x0

    .line 270
    .line 271
    const/16 v18, 0x0

    .line 272
    .line 273
    const/16 v16, 0x0

    .line 274
    .line 275
    const/16 v20, 0x1c

    .line 276
    .line 277
    move-object v14, v5

    .line 278
    invoke-static/range {v14 .. v20}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    sget-object v5, LS/e;->c:LS/e$l;

    .line 287
    .line 288
    const/16 v8, 0x30

    .line 289
    .line 290
    invoke-static {v5, v6, v10, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    iget-wide v8, v10, Lz0/q;->T:J

    .line 295
    .line 296
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 309
    .line 310
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 314
    .line 315
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 316
    .line 317
    .line 318
    iget-boolean v11, v10, Lz0/q;->S:Z

    .line 319
    .line 320
    if-eqz v11, :cond_13

    .line 321
    .line 322
    invoke-virtual {v10, v9}, Lz0/q;->H(Loi/a;)V

    .line 323
    .line 324
    .line 325
    goto :goto_a

    .line 326
    :cond_13
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 327
    .line 328
    .line 329
    :goto_a
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 330
    .line 331
    invoke-static {v5, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 332
    .line 333
    .line 334
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 335
    .line 336
    invoke-static {v8, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 337
    .line 338
    .line 339
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 344
    .line 345
    invoke-static {v10, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 346
    .line 347
    .line 348
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 349
    .line 350
    invoke-static {v10, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 351
    .line 352
    .line 353
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 354
    .line 355
    invoke-static {v0, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    sget-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 359
    .line 360
    const/4 v13, 0x6

    .line 361
    invoke-virtual {v0, v10, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 362
    .line 363
    .line 364
    move-result-object v5

    .line 365
    invoke-virtual {v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getAccentColor-0d7_KjU()J

    .line 366
    .line 367
    .line 368
    move-result-wide v5

    .line 369
    const/16 v8, 0x24

    .line 370
    .line 371
    int-to-float v8, v8

    .line 372
    invoke-static {v12, v8}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    move v9, v7

    .line 377
    move-object v7, v8

    .line 378
    const/4 v8, 0x0

    .line 379
    move v11, v9

    .line 380
    const/4 v9, 0x0

    .line 381
    move v12, v11

    .line 382
    const/16 v11, 0x30

    .line 383
    .line 384
    move v14, v12

    .line 385
    const/16 v12, 0xc

    .line 386
    .line 387
    invoke-static/range {v5 .. v12}, Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;->PrivacyIcon-euL9pac(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v1}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getButton_caption()I

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    invoke-static {v10, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v5

    .line 398
    invoke-virtual {v0, v10, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 399
    .line 400
    .line 401
    move-result-object v6

    .line 402
    invoke-virtual {v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getLinkTextStyle()Lz1/X;

    .line 403
    .line 404
    .line 405
    move-result-object v15

    .line 406
    const/16 v28, 0x0

    .line 407
    .line 408
    const/16 v29, 0x0

    .line 409
    .line 410
    const-wide/16 v16, 0x0

    .line 411
    .line 412
    const-wide/16 v18, 0x0

    .line 413
    .line 414
    const/16 v20, 0x0

    .line 415
    .line 416
    const/16 v21, 0x0

    .line 417
    .line 418
    const-wide/16 v22, 0x0

    .line 419
    .line 420
    const/16 v24, 0x0

    .line 421
    .line 422
    const/16 v25, 0x5

    .line 423
    .line 424
    const-wide/16 v26, 0x0

    .line 425
    .line 426
    sget v45, LK1/e;->c:I

    .line 427
    .line 428
    const v31, 0xdf7fff

    .line 429
    .line 430
    .line 431
    move/from16 v30, v45

    .line 432
    .line 433
    invoke-static/range {v15 .. v31}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 434
    .line 435
    .line 436
    move-result-object v25

    .line 437
    invoke-virtual {v0, v10, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    invoke-virtual {v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getSystemGray-0d7_KjU()J

    .line 442
    .line 443
    .line 444
    move-result-wide v7

    .line 445
    const/16 v27, 0x0

    .line 446
    .line 447
    const/4 v6, 0x0

    .line 448
    move-object/from16 v26, v10

    .line 449
    .line 450
    const-wide/16 v9, 0x0

    .line 451
    .line 452
    const/4 v11, 0x0

    .line 453
    const/4 v12, 0x0

    .line 454
    move v15, v13

    .line 455
    const/4 v13, 0x0

    .line 456
    move/from16 v16, v14

    .line 457
    .line 458
    move/from16 v17, v15

    .line 459
    .line 460
    const-wide/16 v14, 0x0

    .line 461
    .line 462
    move/from16 v18, v16

    .line 463
    .line 464
    const/16 v16, 0x0

    .line 465
    .line 466
    move/from16 v19, v17

    .line 467
    .line 468
    const/16 v17, 0x0

    .line 469
    .line 470
    move/from16 v20, v18

    .line 471
    .line 472
    move/from16 v21, v19

    .line 473
    .line 474
    const-wide/16 v18, 0x0

    .line 475
    .line 476
    move/from16 v22, v20

    .line 477
    .line 478
    const/16 v20, 0x0

    .line 479
    .line 480
    move/from16 v23, v21

    .line 481
    .line 482
    const/16 v21, 0x0

    .line 483
    .line 484
    move/from16 v28, v22

    .line 485
    .line 486
    const/16 v22, 0x0

    .line 487
    .line 488
    move/from16 v29, v23

    .line 489
    .line 490
    const/16 v23, 0x0

    .line 491
    .line 492
    move/from16 v30, v28

    .line 493
    .line 494
    const/16 v28, 0x0

    .line 495
    .line 496
    move/from16 v31, v29

    .line 497
    .line 498
    const v29, 0x1fffa

    .line 499
    .line 500
    .line 501
    move/from16 v1, v31

    .line 502
    .line 503
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 504
    .line 505
    .line 506
    move-object/from16 v10, v26

    .line 507
    .line 508
    invoke-virtual/range {p0 .. p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getButton_title()I

    .line 509
    .line 510
    .line 511
    move-result v5

    .line 512
    invoke-static {v10, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v5

    .line 516
    invoke-virtual {v0, v10, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    invoke-virtual {v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getLinkTextStyle()Lz1/X;

    .line 521
    .line 522
    .line 523
    move-result-object v30

    .line 524
    const/16 v43, 0x0

    .line 525
    .line 526
    const/16 v44, 0x0

    .line 527
    .line 528
    const-wide/16 v31, 0x0

    .line 529
    .line 530
    const-wide/16 v33, 0x0

    .line 531
    .line 532
    const/16 v35, 0x0

    .line 533
    .line 534
    const/16 v36, 0x0

    .line 535
    .line 536
    const-wide/16 v37, 0x0

    .line 537
    .line 538
    const/16 v39, 0x0

    .line 539
    .line 540
    const/16 v40, 0x3

    .line 541
    .line 542
    const-wide/16 v41, 0x0

    .line 543
    .line 544
    const v46, 0xdf7fff

    .line 545
    .line 546
    .line 547
    invoke-static/range {v30 .. v46}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 548
    .line 549
    .line 550
    move-result-object v25

    .line 551
    invoke-virtual {v0, v10, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-virtual {v0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getAccentColor-0d7_KjU()J

    .line 556
    .line 557
    .line 558
    move-result-wide v7

    .line 559
    const/16 v24, 0x0

    .line 560
    .line 561
    const/16 v27, 0x0

    .line 562
    .line 563
    const/4 v6, 0x0

    .line 564
    move-object/from16 v26, v10

    .line 565
    .line 566
    const-wide/16 v9, 0x0

    .line 567
    .line 568
    const/4 v11, 0x0

    .line 569
    const/4 v12, 0x0

    .line 570
    const/4 v13, 0x0

    .line 571
    const-wide/16 v14, 0x0

    .line 572
    .line 573
    const/16 v16, 0x0

    .line 574
    .line 575
    const/16 v17, 0x0

    .line 576
    .line 577
    const-wide/16 v18, 0x0

    .line 578
    .line 579
    const/16 v20, 0x0

    .line 580
    .line 581
    const/16 v21, 0x0

    .line 582
    .line 583
    const/16 v22, 0x0

    .line 584
    .line 585
    const/16 v23, 0x0

    .line 586
    .line 587
    const/16 v28, 0x0

    .line 588
    .line 589
    const v29, 0x1fffa

    .line 590
    .line 591
    .line 592
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 593
    .line 594
    .line 595
    move-object/from16 v10, v26

    .line 596
    .line 597
    const/4 v14, 0x1

    .line 598
    invoke-virtual {v10, v14}, Lz0/q;->Y(Z)V

    .line 599
    .line 600
    .line 601
    :goto_b
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 602
    .line 603
    .line 604
    move-result-object v6

    .line 605
    if-eqz v6, :cond_14

    .line 606
    .line 607
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/d;

    .line 608
    .line 609
    move-object/from16 v1, p0

    .line 610
    .line 611
    move/from16 v5, p5

    .line 612
    .line 613
    invoke-direct/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/d;-><init>(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;II)V

    .line 614
    .line 615
    .line 616
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 617
    .line 618
    :cond_14
    return-void
.end method

.method private static final PrivacyLink$lambda$1(Lz0/D1;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final PrivacyLink$lambda$3$lambda$2(Loi/a;)Lkotlin/Unit;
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

.method private static final PrivacyLink$lambda$5(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLink(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final PrivacyLinkPreview(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x566089c4

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkKt;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkKt;->getLambda$454759181$onboardingkit_ui_tvRelease()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/16 v5, 0x180

    .line 30
    .line 31
    const/4 v6, 0x3

    .line 32
    invoke-static/range {v1 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->PreviewOnboardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V

    .line 33
    .line 34
    .line 35
    :goto_1
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/e;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {v0, p1, v1}, Lcom/apple/applemediaservices/onboardingkit/e;-><init>(II)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method private static final PrivacyLinkPreview$lambda$6(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLinkPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLink$lambda$3$lambda$2(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLink$lambda$5(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLinkPreview$lambda$6(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
