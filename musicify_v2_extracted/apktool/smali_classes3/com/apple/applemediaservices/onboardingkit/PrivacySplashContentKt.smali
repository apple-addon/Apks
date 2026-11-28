.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0003\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LO0/i;",
        "modifier",
        "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
        "privacyBundle",
        "",
        "PrivacySplashContent",
        "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V",
        "InnerContent",
        "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V",
        "PreviewSplash",
        "(Lz0/n;I)V",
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
.method private static final InnerContent(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V
    .locals 65

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v2, -0x5b9cb5c1

    .line 4
    .line 5
    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v8

    .line 12
    and-int/lit8 v2, p2, 0x6

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    or-int v2, p2, v2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v2, p2

    .line 30
    .line 31
    :goto_1
    and-int/lit8 v2, v2, 0x3

    .line 32
    .line 33
    if-ne v2, v3, :cond_3

    .line 34
    .line 35
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_c

    .line 46
    .line 47
    :cond_3
    :goto_2
    sget-object v2, LO0/c$a;->k:LO0/e$b;

    .line 48
    .line 49
    sget-object v3, LS/e;->e:LS/e$c;

    .line 50
    .line 51
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 52
    .line 53
    const/16 v4, 0x36

    .line 54
    .line 55
    invoke-static {v3, v2, v8, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-wide v3, v8, Lz0/q;->T:J

    .line 60
    .line 61
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v12, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 79
    .line 80
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 81
    .line 82
    .line 83
    iget-boolean v6, v8, Lz0/q;->S:Z

    .line 84
    .line 85
    if-eqz v6, :cond_4

    .line 86
    .line 87
    invoke-virtual {v8, v13}, Lz0/q;->H(Loi/a;)V

    .line 88
    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 92
    .line 93
    .line 94
    :goto_3
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 95
    .line 96
    invoke-static {v2, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 100
    .line 101
    invoke-static {v4, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 109
    .line 110
    invoke-static {v8, v3, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 111
    .line 112
    .line 113
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 114
    .line 115
    invoke-static {v8, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 116
    .line 117
    .line 118
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 119
    .line 120
    invoke-static {v5, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    sget-object v5, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 124
    .line 125
    const/4 v6, 0x6

    .line 126
    invoke-virtual {v5, v8, v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {v7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getAccentColor-0d7_KjU()J

    .line 131
    .line 132
    .line 133
    move-result-wide v9

    .line 134
    const/16 v7, 0x38

    .line 135
    .line 136
    int-to-float v7, v7

    .line 137
    invoke-static {v12, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    move-object/from16 v16, v5

    .line 142
    .line 143
    move-object v5, v7

    .line 144
    sget-object v7, Lm1/k$a;->c:Lm1/k$a$c;

    .line 145
    .line 146
    move-object/from16 v17, v4

    .line 147
    .line 148
    move-wide/from16 v63, v9

    .line 149
    .line 150
    move-object v9, v3

    .line 151
    move-wide/from16 v3, v63

    .line 152
    .line 153
    const/4 v10, 0x4

    .line 154
    move/from16 v18, v6

    .line 155
    .line 156
    const/4 v6, 0x0

    .line 157
    move-object/from16 v19, v9

    .line 158
    .line 159
    const/16 v9, 0xc30

    .line 160
    .line 161
    move-object/from16 v11, v16

    .line 162
    .line 163
    move-object/from16 v29, v17

    .line 164
    .line 165
    move-object/from16 v28, v19

    .line 166
    .line 167
    move-object/from16 v16, v13

    .line 168
    .line 169
    move/from16 v13, v18

    .line 170
    .line 171
    invoke-static/range {v3 .. v10}, Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;->PrivacyIcon-euL9pac(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V

    .line 172
    .line 173
    .line 174
    const/4 v3, 0x1

    .line 175
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 176
    .line 177
    .line 178
    const/16 v4, 0x14

    .line 179
    .line 180
    int-to-float v4, v4

    .line 181
    invoke-static {v12, v4}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    invoke-static {v4, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getSplash_title()I

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    invoke-static {v8, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    const/high16 v5, 0x3f800000    # 1.0f

    .line 197
    .line 198
    move v6, v3

    .line 199
    move-object v3, v4

    .line 200
    invoke-static {v12, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-virtual {v11, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    invoke-virtual {v7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getHeaderStyle()Lz1/X;

    .line 209
    .line 210
    .line 211
    move-result-object v30

    .line 212
    const/16 v43, 0x0

    .line 213
    .line 214
    const/16 v44, 0x0

    .line 215
    .line 216
    const-wide/16 v31, 0x0

    .line 217
    .line 218
    const-wide/16 v33, 0x0

    .line 219
    .line 220
    const/16 v35, 0x0

    .line 221
    .line 222
    const/16 v36, 0x0

    .line 223
    .line 224
    const-wide/16 v37, 0x0

    .line 225
    .line 226
    const/16 v39, 0x0

    .line 227
    .line 228
    const/16 v40, 0x0

    .line 229
    .line 230
    const-wide/16 v41, 0x0

    .line 231
    .line 232
    sget v45, LK1/e;->c:I

    .line 233
    .line 234
    const v46, 0xdfffff

    .line 235
    .line 236
    .line 237
    invoke-static/range {v30 .. v46}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 238
    .line 239
    .line 240
    move-result-object v23

    .line 241
    invoke-virtual {v11, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    invoke-virtual {v7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getTextColor-0d7_KjU()J

    .line 246
    .line 247
    .line 248
    move-result-wide v9

    .line 249
    move-object v7, v15

    .line 250
    new-instance v15, LK1/h;

    .line 251
    .line 252
    move-object/from16 v17, v7

    .line 253
    .line 254
    const/4 v7, 0x5

    .line 255
    invoke-direct {v15, v7}, LK1/h;-><init>(I)V

    .line 256
    .line 257
    .line 258
    const/16 v22, 0x0

    .line 259
    .line 260
    const/16 v25, 0x30

    .line 261
    .line 262
    move/from16 v18, v7

    .line 263
    .line 264
    move-object/from16 v24, v8

    .line 265
    .line 266
    const-wide/16 v7, 0x0

    .line 267
    .line 268
    move/from16 v19, v5

    .line 269
    .line 270
    move-wide/from16 v63, v9

    .line 271
    .line 272
    move v10, v6

    .line 273
    move-wide/from16 v5, v63

    .line 274
    .line 275
    const/4 v9, 0x0

    .line 276
    move/from16 v20, v10

    .line 277
    .line 278
    const/4 v10, 0x0

    .line 279
    move-object/from16 v21, v11

    .line 280
    .line 281
    const/4 v11, 0x0

    .line 282
    move-object/from16 v26, v12

    .line 283
    .line 284
    move/from16 v27, v13

    .line 285
    .line 286
    const-wide/16 v12, 0x0

    .line 287
    .line 288
    move-object/from16 v30, v14

    .line 289
    .line 290
    const/4 v14, 0x0

    .line 291
    move-object/from16 v31, v16

    .line 292
    .line 293
    move-object/from16 v32, v17

    .line 294
    .line 295
    const-wide/16 v16, 0x0

    .line 296
    .line 297
    move/from16 v33, v18

    .line 298
    .line 299
    const/16 v18, 0x0

    .line 300
    .line 301
    move/from16 v34, v19

    .line 302
    .line 303
    const/16 v19, 0x0

    .line 304
    .line 305
    move/from16 v35, v20

    .line 306
    .line 307
    const/16 v20, 0x0

    .line 308
    .line 309
    move-object/from16 v36, v21

    .line 310
    .line 311
    const/16 v21, 0x0

    .line 312
    .line 313
    move-object/from16 v37, v26

    .line 314
    .line 315
    const/16 v26, 0x0

    .line 316
    .line 317
    move/from16 v38, v27

    .line 318
    .line 319
    const v27, 0x1fbf8

    .line 320
    .line 321
    .line 322
    move-object/from16 v62, v32

    .line 323
    .line 324
    move/from16 v1, v34

    .line 325
    .line 326
    move-object/from16 v0, v37

    .line 327
    .line 328
    move-object/from16 v32, v31

    .line 329
    .line 330
    move-object/from16 v31, v30

    .line 331
    .line 332
    move-object/from16 v30, v2

    .line 333
    .line 334
    move-object/from16 v2, v36

    .line 335
    .line 336
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 337
    .line 338
    .line 339
    move-object/from16 v8, v24

    .line 340
    .line 341
    invoke-virtual/range {p0 .. p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getSplash_summary()I

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    invoke-static {v8, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    const/4 v13, 0x6

    .line 354
    invoke-virtual {v2, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getBodyStyle()Lz1/X;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    const/16 v58, 0x0

    .line 363
    .line 364
    const/16 v59, 0x0

    .line 365
    .line 366
    const-wide/16 v46, 0x0

    .line 367
    .line 368
    const-wide/16 v48, 0x0

    .line 369
    .line 370
    const/16 v50, 0x0

    .line 371
    .line 372
    const/16 v51, 0x0

    .line 373
    .line 374
    const-wide/16 v52, 0x0

    .line 375
    .line 376
    const/16 v54, 0x0

    .line 377
    .line 378
    const/16 v55, 0x0

    .line 379
    .line 380
    const-wide/16 v56, 0x0

    .line 381
    .line 382
    const v61, 0xdfffff

    .line 383
    .line 384
    .line 385
    move/from16 v60, v45

    .line 386
    .line 387
    move-object/from16 v45, v1

    .line 388
    .line 389
    invoke-static/range {v45 .. v61}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 390
    .line 391
    .line 392
    move-result-object v23

    .line 393
    const/4 v13, 0x6

    .line 394
    invoke-virtual {v2, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    invoke-virtual {v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getTextColor-0d7_KjU()J

    .line 399
    .line 400
    .line 401
    move-result-wide v5

    .line 402
    new-instance v15, LK1/h;

    .line 403
    .line 404
    const/4 v1, 0x5

    .line 405
    invoke-direct {v15, v1}, LK1/h;-><init>(I)V

    .line 406
    .line 407
    .line 408
    const/16 v22, 0x0

    .line 409
    .line 410
    const/16 v25, 0x30

    .line 411
    .line 412
    move-object/from16 v24, v8

    .line 413
    .line 414
    const-wide/16 v7, 0x0

    .line 415
    .line 416
    const/4 v9, 0x0

    .line 417
    const/4 v10, 0x0

    .line 418
    const/4 v11, 0x0

    .line 419
    const-wide/16 v12, 0x0

    .line 420
    .line 421
    const/4 v14, 0x0

    .line 422
    const-wide/16 v16, 0x0

    .line 423
    .line 424
    const/16 v18, 0x0

    .line 425
    .line 426
    const/16 v19, 0x0

    .line 427
    .line 428
    const/16 v20, 0x0

    .line 429
    .line 430
    const/16 v21, 0x0

    .line 431
    .line 432
    const/16 v26, 0x0

    .line 433
    .line 434
    const v27, 0x1fbf8

    .line 435
    .line 436
    .line 437
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 438
    .line 439
    .line 440
    move-object/from16 v8, v24

    .line 441
    .line 442
    const/16 v1, 0xc

    .line 443
    .line 444
    int-to-float v1, v1

    .line 445
    invoke-static {v0, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    invoke-static {v3, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 450
    .line 451
    .line 452
    const v3, 0x18ba460c

    .line 453
    .line 454
    .line 455
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 456
    .line 457
    .line 458
    const/4 v13, 0x6

    .line 459
    invoke-virtual {v2, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-virtual {v2}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getFootnotePrimary()Lz1/X;

    .line 464
    .line 465
    .line 466
    move-result-object v39

    .line 467
    const v2, 0x18ba4830

    .line 468
    .line 469
    .line 470
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 471
    .line 472
    .line 473
    invoke-virtual/range {v39 .. v39}, Lz1/X;->b()J

    .line 474
    .line 475
    .line 476
    move-result-wide v2

    .line 477
    const-wide/16 v33, 0x10

    .line 478
    .line 479
    cmp-long v2, v2, v33

    .line 480
    .line 481
    if-nez v2, :cond_5

    .line 482
    .line 483
    sget-object v2, Lw0/w0;->a:Lz0/T;

    .line 484
    .line 485
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, LV0/y;

    .line 490
    .line 491
    iget-wide v2, v2, LV0/y;->a:J

    .line 492
    .line 493
    const/16 v53, 0x0

    .line 494
    .line 495
    const/16 v54, 0x0

    .line 496
    .line 497
    const-wide/16 v42, 0x0

    .line 498
    .line 499
    const/16 v44, 0x0

    .line 500
    .line 501
    const/16 v45, 0x0

    .line 502
    .line 503
    const-wide/16 v46, 0x0

    .line 504
    .line 505
    const/16 v48, 0x0

    .line 506
    .line 507
    const/16 v49, 0x0

    .line 508
    .line 509
    const-wide/16 v50, 0x0

    .line 510
    .line 511
    const/16 v52, 0x0

    .line 512
    .line 513
    const v55, 0xfffffe

    .line 514
    .line 515
    .line 516
    move-wide/from16 v40, v2

    .line 517
    .line 518
    invoke-static/range {v39 .. v55}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 519
    .line 520
    .line 521
    move-result-object v39

    .line 522
    :cond_5
    move-object/from16 v23, v39

    .line 523
    .line 524
    const/4 v2, 0x0

    .line 525
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 529
    .line 530
    .line 531
    const/16 v3, 0x12

    .line 532
    .line 533
    int-to-float v3, v3

    .line 534
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 539
    .line 540
    const/4 v13, 0x6

    .line 541
    invoke-static {v3, v4, v8, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    iget-wide v4, v8, Lz0/q;->T:J

    .line 546
    .line 547
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 548
    .line 549
    .line 550
    move-result v4

    .line 551
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 552
    .line 553
    .line 554
    move-result-object v5

    .line 555
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 556
    .line 557
    .line 558
    move-result-object v6

    .line 559
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 560
    .line 561
    .line 562
    iget-boolean v7, v8, Lz0/q;->S:Z

    .line 563
    .line 564
    if-eqz v7, :cond_6

    .line 565
    .line 566
    move-object/from16 v7, v32

    .line 567
    .line 568
    invoke-virtual {v8, v7}, Lz0/q;->H(Loi/a;)V

    .line 569
    .line 570
    .line 571
    :goto_4
    move-object/from16 v7, v31

    .line 572
    .line 573
    goto :goto_5

    .line 574
    :cond_6
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 575
    .line 576
    .line 577
    goto :goto_4

    .line 578
    :goto_5
    invoke-static {v3, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 579
    .line 580
    .line 581
    move-object/from16 v3, v30

    .line 582
    .line 583
    invoke-static {v5, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 584
    .line 585
    .line 586
    move-object/from16 v9, v28

    .line 587
    .line 588
    move-object/from16 v7, v62

    .line 589
    .line 590
    invoke-static {v4, v8, v7, v8, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 591
    .line 592
    .line 593
    move-object/from16 v3, v29

    .line 594
    .line 595
    invoke-static {v6, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 596
    .line 597
    .line 598
    const v3, 0x701fc1ed

    .line 599
    .line 600
    .line 601
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 602
    .line 603
    .line 604
    invoke-virtual/range {p0 .. p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getBullet()I

    .line 605
    .line 606
    .line 607
    move-result v3

    .line 608
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 609
    .line 610
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    check-cast v4, Landroid/content/res/Resources;

    .line 615
    .line 616
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    array-length v4, v3

    .line 621
    move v5, v2

    .line 622
    :goto_6
    const/16 v6, 0x8

    .line 623
    .line 624
    if-ge v5, v4, :cond_8

    .line 625
    .line 626
    aget-object v28, v3, v5

    .line 627
    .line 628
    sget-object v7, LS/e;->a:LS/e$k;

    .line 629
    .line 630
    sget-object v9, LO0/c$a;->j:LO0/e$b;

    .line 631
    .line 632
    invoke-static {v7, v9, v8, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 633
    .line 634
    .line 635
    move-result-object v7

    .line 636
    iget-wide v9, v8, Lz0/q;->T:J

    .line 637
    .line 638
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 639
    .line 640
    .line 641
    move-result v9

    .line 642
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 643
    .line 644
    .line 645
    move-result-object v10

    .line 646
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 647
    .line 648
    .line 649
    move-result-object v11

    .line 650
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 651
    .line 652
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 653
    .line 654
    .line 655
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 656
    .line 657
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 658
    .line 659
    .line 660
    iget-boolean v13, v8, Lz0/q;->S:Z

    .line 661
    .line 662
    if-eqz v13, :cond_7

    .line 663
    .line 664
    invoke-virtual {v8, v12}, Lz0/q;->H(Loi/a;)V

    .line 665
    .line 666
    .line 667
    goto :goto_7

    .line 668
    :cond_7
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 669
    .line 670
    .line 671
    :goto_7
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 672
    .line 673
    invoke-static {v7, v12, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 674
    .line 675
    .line 676
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 677
    .line 678
    invoke-static {v10, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 679
    .line 680
    .line 681
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 682
    .line 683
    .line 684
    move-result-object v7

    .line 685
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 686
    .line 687
    invoke-static {v8, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 688
    .line 689
    .line 690
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 691
    .line 692
    invoke-static {v8, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 693
    .line 694
    .line 695
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 696
    .line 697
    invoke-static {v11, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 698
    .line 699
    .line 700
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getSystemGray()J

    .line 701
    .line 702
    .line 703
    move-result-wide v9

    .line 704
    const/4 v7, 0x4

    .line 705
    int-to-float v13, v7

    .line 706
    int-to-float v15, v6

    .line 707
    const/4 v14, 0x0

    .line 708
    const/16 v16, 0x0

    .line 709
    .line 710
    const/16 v17, 0xa

    .line 711
    .line 712
    move-object v12, v0

    .line 713
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    move-object/from16 v37, v12

    .line 718
    .line 719
    const/16 v22, 0x0

    .line 720
    .line 721
    const/16 v25, 0x1b0

    .line 722
    .line 723
    move-object v6, v3

    .line 724
    const-string v3, "\u2022"

    .line 725
    .line 726
    move v11, v7

    .line 727
    move-object/from16 v24, v8

    .line 728
    .line 729
    const-wide/16 v7, 0x0

    .line 730
    .line 731
    move v12, v5

    .line 732
    move-wide/from16 v63, v9

    .line 733
    .line 734
    move-object v10, v6

    .line 735
    move-wide/from16 v5, v63

    .line 736
    .line 737
    const/4 v9, 0x0

    .line 738
    move-object v13, v10

    .line 739
    const/4 v10, 0x0

    .line 740
    move v14, v11

    .line 741
    const/4 v11, 0x0

    .line 742
    move/from16 v16, v12

    .line 743
    .line 744
    move-object v15, v13

    .line 745
    const-wide/16 v12, 0x0

    .line 746
    .line 747
    move/from16 v17, v14

    .line 748
    .line 749
    const/4 v14, 0x0

    .line 750
    move-object/from16 v18, v15

    .line 751
    .line 752
    const/4 v15, 0x0

    .line 753
    move/from16 v20, v16

    .line 754
    .line 755
    move/from16 v19, v17

    .line 756
    .line 757
    const-wide/16 v16, 0x0

    .line 758
    .line 759
    move-object/from16 v21, v18

    .line 760
    .line 761
    const/16 v18, 0x0

    .line 762
    .line 763
    move/from16 v26, v19

    .line 764
    .line 765
    const/16 v19, 0x0

    .line 766
    .line 767
    move/from16 v27, v20

    .line 768
    .line 769
    const/16 v20, 0x0

    .line 770
    .line 771
    move-object/from16 v29, v21

    .line 772
    .line 773
    const/16 v21, 0x0

    .line 774
    .line 775
    move/from16 v30, v26

    .line 776
    .line 777
    const/16 v26, 0x0

    .line 778
    .line 779
    move/from16 v31, v27

    .line 780
    .line 781
    const v27, 0x1fff8

    .line 782
    .line 783
    .line 784
    move/from16 v32, v31

    .line 785
    .line 786
    move/from16 v31, v4

    .line 787
    .line 788
    move-object v4, v0

    .line 789
    move-object/from16 v0, v37

    .line 790
    .line 791
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 792
    .line 793
    .line 794
    move-object/from16 v8, v24

    .line 795
    .line 796
    sget-object v3, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 797
    .line 798
    const/4 v13, 0x6

    .line 799
    invoke-virtual {v3, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 800
    .line 801
    .line 802
    move-result-object v3

    .line 803
    invoke-virtual {v3}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getTextColor-0d7_KjU()J

    .line 804
    .line 805
    .line 806
    move-result-wide v5

    .line 807
    const/16 v25, 0x0

    .line 808
    .line 809
    const/4 v4, 0x0

    .line 810
    const-wide/16 v7, 0x0

    .line 811
    .line 812
    const-wide/16 v12, 0x0

    .line 813
    .line 814
    const v27, 0x1fffa

    .line 815
    .line 816
    .line 817
    move-object/from16 v3, v28

    .line 818
    .line 819
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 820
    .line 821
    .line 822
    move-object/from16 v8, v24

    .line 823
    .line 824
    const/4 v10, 0x1

    .line 825
    invoke-virtual {v8, v10}, Lz0/q;->Y(Z)V

    .line 826
    .line 827
    .line 828
    add-int/lit8 v5, v32, 0x1

    .line 829
    .line 830
    move-object/from16 v3, v29

    .line 831
    .line 832
    move/from16 v4, v31

    .line 833
    .line 834
    goto/16 :goto_6

    .line 835
    .line 836
    :cond_8
    const/4 v10, 0x1

    .line 837
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v8, v10}, Lz0/q;->Y(Z)V

    .line 841
    .line 842
    .line 843
    const/4 v3, 0x0

    .line 844
    invoke-static {v0, v3, v1, v10}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 845
    .line 846
    .line 847
    move-result-object v1

    .line 848
    invoke-static {v1, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 849
    .line 850
    .line 851
    const v1, 0x18bade6c

    .line 852
    .line 853
    .line 854
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 855
    .line 856
    .line 857
    sget-object v1, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 858
    .line 859
    const/4 v13, 0x6

    .line 860
    invoke-virtual {v1, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 861
    .line 862
    .line 863
    move-result-object v1

    .line 864
    invoke-virtual {v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->getBodyStyle()Lz1/X;

    .line 865
    .line 866
    .line 867
    move-result-object v14

    .line 868
    const v1, 0x18bae090

    .line 869
    .line 870
    .line 871
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v14}, Lz1/X;->b()J

    .line 875
    .line 876
    .line 877
    move-result-wide v3

    .line 878
    cmp-long v1, v3, v33

    .line 879
    .line 880
    if-nez v1, :cond_9

    .line 881
    .line 882
    sget-object v1, Lw0/w0;->a:Lz0/T;

    .line 883
    .line 884
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 885
    .line 886
    .line 887
    move-result-object v1

    .line 888
    check-cast v1, LV0/y;

    .line 889
    .line 890
    iget-wide v3, v1, LV0/y;->a:J

    .line 891
    .line 892
    const/16 v28, 0x0

    .line 893
    .line 894
    const/16 v29, 0x0

    .line 895
    .line 896
    const-wide/16 v17, 0x0

    .line 897
    .line 898
    const/16 v19, 0x0

    .line 899
    .line 900
    const/16 v20, 0x0

    .line 901
    .line 902
    const-wide/16 v21, 0x0

    .line 903
    .line 904
    const/16 v23, 0x0

    .line 905
    .line 906
    const/16 v24, 0x0

    .line 907
    .line 908
    const-wide/16 v25, 0x0

    .line 909
    .line 910
    const/16 v27, 0x0

    .line 911
    .line 912
    const v30, 0xfffffe

    .line 913
    .line 914
    .line 915
    move-wide v15, v3

    .line 916
    invoke-static/range {v14 .. v30}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 917
    .line 918
    .line 919
    move-result-object v14

    .line 920
    :cond_9
    move-object/from16 v20, v14

    .line 921
    .line 922
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 926
    .line 927
    .line 928
    const v1, 0x18bb0c17

    .line 929
    .line 930
    .line 931
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 932
    .line 933
    .line 934
    new-instance v1, Lz1/c$b;

    .line 935
    .line 936
    invoke-direct {v1}, Lz1/c$b;-><init>()V

    .line 937
    .line 938
    .line 939
    invoke-virtual/range {p0 .. p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->getFooter_text()I

    .line 940
    .line 941
    .line 942
    move-result v3

    .line 943
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 944
    .line 945
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v4

    .line 949
    check-cast v4, Landroid/content/res/Resources;

    .line 950
    .line 951
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v3

    .line 955
    array-length v4, v3

    .line 956
    move v5, v2

    .line 957
    :goto_8
    if-ge v5, v4, :cond_a

    .line 958
    .line 959
    aget-object v7, v3, v5

    .line 960
    .line 961
    invoke-virtual {v1, v7}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 962
    .line 963
    .line 964
    add-int/lit8 v5, v5, 0x1

    .line 965
    .line 966
    goto :goto_8

    .line 967
    :cond_a
    invoke-virtual {v1}, Lz1/c$b;->i()Lz1/c;

    .line 968
    .line 969
    .line 970
    move-result-object v3

    .line 971
    const v4, 0x18bb2259

    .line 972
    .line 973
    .line 974
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 975
    .line 976
    .line 977
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 978
    .line 979
    invoke-static {v3}, Lcom/apple/applemediaservices/onboardingkit/util/LinkParserKt;->findLinkLocationsInText(Ljava/lang/String;)LFj/i;

    .line 980
    .line 981
    .line 982
    move-result-object v3

    .line 983
    invoke-interface {v3}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 984
    .line 985
    .line 986
    move-result-object v3

    .line 987
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 988
    .line 989
    .line 990
    move-result v4

    .line 991
    if-eqz v4, :cond_d

    .line 992
    .line 993
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 994
    .line 995
    .line 996
    move-result-object v4

    .line 997
    check-cast v4, LGj/j;

    .line 998
    .line 999
    new-instance v39, Lz1/L;

    .line 1000
    .line 1001
    sget-object v5, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 1002
    .line 1003
    const/4 v13, 0x6

    .line 1004
    invoke-virtual {v5, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v5

    .line 1008
    invoke-virtual {v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getAccentColor-0d7_KjU()J

    .line 1009
    .line 1010
    .line 1011
    move-result-wide v40

    .line 1012
    const/16 v56, 0x0

    .line 1013
    .line 1014
    const/16 v57, 0x0

    .line 1015
    .line 1016
    const-wide/16 v42, 0x0

    .line 1017
    .line 1018
    const/16 v44, 0x0

    .line 1019
    .line 1020
    const/16 v45, 0x0

    .line 1021
    .line 1022
    const/16 v46, 0x0

    .line 1023
    .line 1024
    const/16 v47, 0x0

    .line 1025
    .line 1026
    const/16 v48, 0x0

    .line 1027
    .line 1028
    const-wide/16 v49, 0x0

    .line 1029
    .line 1030
    const/16 v51, 0x0

    .line 1031
    .line 1032
    const/16 v52, 0x0

    .line 1033
    .line 1034
    const/16 v53, 0x0

    .line 1035
    .line 1036
    const-wide/16 v54, 0x0

    .line 1037
    .line 1038
    const v58, 0xfffe

    .line 1039
    .line 1040
    .line 1041
    invoke-direct/range {v39 .. v58}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 1042
    .line 1043
    .line 1044
    move-object/from16 v5, v39

    .line 1045
    .line 1046
    invoke-interface {v4}, LGj/j;->a()Lui/f;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v7

    .line 1050
    iget v7, v7, Lui/d;->a:I

    .line 1051
    .line 1052
    invoke-interface {v4}, LGj/j;->a()Lui/f;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v9

    .line 1056
    iget v9, v9, Lui/d;->b:I

    .line 1057
    .line 1058
    add-int/2addr v9, v10

    .line 1059
    invoke-virtual {v1, v5, v7, v9}, Lz1/c$b;->a(Lz1/L;II)V

    .line 1060
    .line 1061
    .line 1062
    invoke-interface {v4}, LGj/j;->getValue()Ljava/lang/String;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v5

    .line 1066
    const-string v7, "https://"

    .line 1067
    .line 1068
    invoke-static {v5, v7, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1069
    .line 1070
    .line 1071
    move-result v5

    .line 1072
    if-nez v5, :cond_c

    .line 1073
    .line 1074
    invoke-interface {v4}, LGj/j;->getValue()Ljava/lang/String;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v5

    .line 1078
    const-string v9, "http://"

    .line 1079
    .line 1080
    invoke-static {v5, v9, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1081
    .line 1082
    .line 1083
    move-result v5

    .line 1084
    if-eqz v5, :cond_b

    .line 1085
    .line 1086
    goto :goto_a

    .line 1087
    :cond_b
    invoke-interface {v4}, LGj/j;->getValue()Ljava/lang/String;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v5

    .line 1091
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v5

    .line 1095
    goto :goto_b

    .line 1096
    :cond_c
    :goto_a
    invoke-interface {v4}, LGj/j;->getValue()Ljava/lang/String;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v5

    .line 1100
    :goto_b
    new-instance v7, Lz1/o$b;

    .line 1101
    .line 1102
    const/4 v9, 0x0

    .line 1103
    const/4 v13, 0x6

    .line 1104
    invoke-direct {v7, v5, v9, v13}, Lz1/o$b;-><init>(Ljava/lang/String;Lz1/S;I)V

    .line 1105
    .line 1106
    .line 1107
    invoke-interface {v4}, LGj/j;->a()Lui/f;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v5

    .line 1111
    iget v5, v5, Lui/d;->a:I

    .line 1112
    .line 1113
    invoke-interface {v4}, LGj/j;->a()Lui/f;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v4

    .line 1117
    iget v4, v4, Lui/d;->b:I

    .line 1118
    .line 1119
    add-int/2addr v4, v10

    .line 1120
    iget-object v9, v1, Lz1/c$b;->c:Ljava/util/ArrayList;

    .line 1121
    .line 1122
    new-instance v11, Lz1/c$b$a;

    .line 1123
    .line 1124
    invoke-direct {v11, v7, v5, v4, v6}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1128
    .line 1129
    .line 1130
    goto/16 :goto_9

    .line 1131
    .line 1132
    :cond_d
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 1133
    .line 1134
    .line 1135
    invoke-virtual {v1}, Lz1/c$b;->i()Lz1/c;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v3

    .line 1139
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 1140
    .line 1141
    .line 1142
    sget-object v1, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 1143
    .line 1144
    const/4 v13, 0x6

    .line 1145
    invoke-virtual {v1, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v2

    .line 1149
    invoke-virtual {v2}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getTextColor-0d7_KjU()J

    .line 1150
    .line 1151
    .line 1152
    move-result-wide v5

    .line 1153
    const/16 v19, 0x0

    .line 1154
    .line 1155
    const/16 v22, 0x0

    .line 1156
    .line 1157
    const/4 v4, 0x0

    .line 1158
    move-object/from16 v24, v8

    .line 1159
    .line 1160
    const-wide/16 v7, 0x0

    .line 1161
    .line 1162
    const-wide/16 v9, 0x0

    .line 1163
    .line 1164
    const/4 v11, 0x0

    .line 1165
    const-wide/16 v12, 0x0

    .line 1166
    .line 1167
    const/4 v14, 0x0

    .line 1168
    const/4 v15, 0x0

    .line 1169
    const/16 v16, 0x0

    .line 1170
    .line 1171
    const/16 v17, 0x0

    .line 1172
    .line 1173
    const/16 v18, 0x0

    .line 1174
    .line 1175
    const/16 v23, 0x0

    .line 1176
    .line 1177
    move-object/from16 v21, v24

    .line 1178
    .line 1179
    const v24, 0x3fffa

    .line 1180
    .line 1181
    .line 1182
    invoke-static/range {v3 .. v24}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 1183
    .line 1184
    .line 1185
    move-object/from16 v8, v21

    .line 1186
    .line 1187
    const/4 v13, 0x6

    .line 1188
    invoke-virtual {v1, v8, v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v1

    .line 1192
    invoke-virtual {v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getInlineBottomPadding-D9Ej5fM()F

    .line 1193
    .line 1194
    .line 1195
    move-result v1

    .line 1196
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v0

    .line 1200
    invoke-static {v0, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1201
    .line 1202
    .line 1203
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v0

    .line 1207
    if-eqz v0, :cond_e

    .line 1208
    .line 1209
    new-instance v1, Lcom/apple/applemediaservices/onboardingkit/j;

    .line 1210
    .line 1211
    move-object/from16 v2, p0

    .line 1212
    .line 1213
    move/from16 v3, p2

    .line 1214
    .line 1215
    invoke-direct {v1, v2, v3}, Lcom/apple/applemediaservices/onboardingkit/j;-><init>(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;I)V

    .line 1216
    .line 1217
    .line 1218
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1219
    .line 1220
    :cond_e
    return-void
.end method

.method private static final InnerContent$lambda$8(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->InnerContent(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final PreviewSplash(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x7cb2bceb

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
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashContentKt;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashContentKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashContentKt;->getLambda$-486180428$onboardingkit_ui_tvRelease()Loi/p;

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
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/k;

    .line 42
    .line 43
    invoke-direct {v0, p1}, Lcom/apple/applemediaservices/onboardingkit/k;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method private static final PreviewSplash$lambda$9(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->PreviewSplash(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final PrivacySplashContent(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V
    .locals 7

    .line 1
    const-string v0, "privacyBundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x23e71e6d

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    and-int/lit8 v0, p4, 0x1

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    or-int/lit8 v1, p3, 0x6

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    and-int/lit8 v1, p3, 0x6

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x2

    .line 33
    :goto_0
    or-int/2addr v1, p3

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move v1, p3

    .line 36
    :goto_1
    and-int/lit8 v2, p4, 0x2

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    or-int/lit8 v1, v1, 0x30

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v2, p3, 0x30

    .line 44
    .line 45
    if-nez v2, :cond_5

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    const/16 v2, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v2, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v2

    .line 59
    :cond_5
    :goto_3
    and-int/lit8 v2, v1, 0x13

    .line 60
    .line 61
    const/16 v3, 0x12

    .line 62
    .line 63
    if-ne v2, v3, :cond_7

    .line 64
    .line 65
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_6

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_6
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    goto :goto_6

    .line 76
    :cond_7
    :goto_4
    if-eqz v0, :cond_8

    .line 77
    .line 78
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 79
    .line 80
    :cond_8
    sget-object v0, LO0/c$a;->n:LO0/e$a;

    .line 81
    .line 82
    sget-object v2, LS/e;->c:LS/e$l;

    .line 83
    .line 84
    const/16 v3, 0x30

    .line 85
    .line 86
    invoke-static {v2, v0, p2, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-wide v2, p2, Lz0/q;->T:J

    .line 91
    .line 92
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {p0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 105
    .line 106
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 110
    .line 111
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 112
    .line 113
    .line 114
    iget-boolean v6, p2, Lz0/q;->S:Z

    .line 115
    .line 116
    if-eqz v6, :cond_9

    .line 117
    .line 118
    invoke-virtual {p2, v5}, Lz0/q;->H(Loi/a;)V

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_9
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 123
    .line 124
    .line 125
    :goto_5
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 126
    .line 127
    invoke-static {v0, v5, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 131
    .line 132
    invoke-static {v3, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 140
    .line 141
    invoke-static {p2, v0, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 142
    .line 143
    .line 144
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 145
    .line 146
    invoke-static {p2, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 147
    .line 148
    .line 149
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {v4, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    shr-int/lit8 v0, v1, 0x3

    .line 155
    .line 156
    and-int/lit8 v0, v0, 0xe

    .line 157
    .line 158
    invoke-static {p1, p2, v0}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->InnerContent(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V

    .line 159
    .line 160
    .line 161
    const/4 v0, 0x1

    .line 162
    invoke-virtual {p2, v0}, Lz0/q;->Y(Z)V

    .line 163
    .line 164
    .line 165
    :goto_6
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    if-eqz p2, :cond_a

    .line 170
    .line 171
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/l;

    .line 172
    .line 173
    invoke-direct {v0, p0, p1, p3, p4}, Lcom/apple/applemediaservices/onboardingkit/l;-><init>(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;II)V

    .line 174
    .line 175
    .line 176
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 177
    .line 178
    :cond_a
    return-void
.end method

.method private static final PrivacySplashContent$lambda$1(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->PrivacySplashContent(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->InnerContent$lambda$8(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->PrivacySplashContent$lambda$1(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;IILz0/n;I)Lkotlin/Unit;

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
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->PreviewSplash$lambda$9(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
