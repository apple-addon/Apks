.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aI\u0010\t\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "topBar",
        "Lw0/n4;",
        "sheetState",
        "Lkotlin/Function1;",
        "LS/A;",
        "content",
        "PrivacyModalBottomSheet",
        "(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V",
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
.method public static final PrivacyModalBottomSheet(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lw0/n4;",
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
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p5

    .line 8
    .line 9
    const-string v0, "onDismissRequest"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "topBar"

    .line 15
    .line 16
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "content"

    .line 20
    .line 21
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x4144bc91

    .line 25
    .line 26
    .line 27
    move-object/from16 v3, p4

    .line 28
    .line 29
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    and-int/lit8 v3, p6, 0x1

    .line 34
    .line 35
    const/4 v6, 0x2

    .line 36
    const/4 v7, 0x4

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    or-int/lit8 v3, v5, 0x6

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    and-int/lit8 v3, v5, 0x6

    .line 43
    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    move v3, v7

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move v3, v6

    .line 55
    :goto_0
    or-int/2addr v3, v5

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move v3, v5

    .line 58
    :goto_1
    and-int/lit8 v8, p6, 0x2

    .line 59
    .line 60
    if-eqz v8, :cond_3

    .line 61
    .line 62
    or-int/lit8 v3, v3, 0x30

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    and-int/lit8 v8, v5, 0x30

    .line 66
    .line 67
    if-nez v8, :cond_5

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_4

    .line 74
    .line 75
    const/16 v8, 0x20

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/16 v8, 0x10

    .line 79
    .line 80
    :goto_2
    or-int/2addr v3, v8

    .line 81
    :cond_5
    :goto_3
    and-int/lit16 v8, v5, 0x180

    .line 82
    .line 83
    if-nez v8, :cond_8

    .line 84
    .line 85
    and-int/lit8 v8, p6, 0x4

    .line 86
    .line 87
    if-nez v8, :cond_6

    .line 88
    .line 89
    move-object/from16 v8, p2

    .line 90
    .line 91
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    if-eqz v9, :cond_7

    .line 96
    .line 97
    const/16 v9, 0x100

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_6
    move-object/from16 v8, p2

    .line 101
    .line 102
    :cond_7
    const/16 v9, 0x80

    .line 103
    .line 104
    :goto_4
    or-int/2addr v3, v9

    .line 105
    goto :goto_5

    .line 106
    :cond_8
    move-object/from16 v8, p2

    .line 107
    .line 108
    :goto_5
    and-int/lit8 v9, p6, 0x8

    .line 109
    .line 110
    if-eqz v9, :cond_9

    .line 111
    .line 112
    or-int/lit16 v3, v3, 0xc00

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_9
    and-int/lit16 v9, v5, 0xc00

    .line 116
    .line 117
    if-nez v9, :cond_b

    .line 118
    .line 119
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    if-eqz v9, :cond_a

    .line 124
    .line 125
    const/16 v9, 0x800

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_a
    const/16 v9, 0x400

    .line 129
    .line 130
    :goto_6
    or-int/2addr v3, v9

    .line 131
    :cond_b
    :goto_7
    and-int/lit16 v9, v3, 0x493

    .line 132
    .line 133
    const/16 v10, 0x492

    .line 134
    .line 135
    if-ne v9, v10, :cond_d

    .line 136
    .line 137
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    if-nez v9, :cond_c

    .line 142
    .line 143
    goto :goto_9

    .line 144
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 145
    .line 146
    .line 147
    :goto_8
    move-object v3, v8

    .line 148
    goto/16 :goto_f

    .line 149
    .line 150
    :cond_d
    :goto_9
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 151
    .line 152
    .line 153
    and-int/lit8 v9, v5, 0x1

    .line 154
    .line 155
    const/4 v10, 0x6

    .line 156
    const/4 v11, 0x1

    .line 157
    if-eqz v9, :cond_f

    .line 158
    .line 159
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    if-eqz v9, :cond_e

    .line 164
    .line 165
    goto :goto_b

    .line 166
    :cond_e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 167
    .line 168
    .line 169
    and-int/lit8 v9, p6, 0x4

    .line 170
    .line 171
    if-eqz v9, :cond_10

    .line 172
    .line 173
    :goto_a
    and-int/lit16 v3, v3, -0x381

    .line 174
    .line 175
    goto :goto_c

    .line 176
    :cond_f
    :goto_b
    and-int/lit8 v9, p6, 0x4

    .line 177
    .line 178
    if-eqz v9, :cond_10

    .line 179
    .line 180
    invoke-static {v11, v0, v10, v6}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    goto :goto_a

    .line 185
    :cond_10
    :goto_c
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 186
    .line 187
    .line 188
    sget-object v9, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 189
    .line 190
    invoke-virtual {v9, v0, v10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 191
    .line 192
    .line 193
    move-result-object v12

    .line 194
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getTabletMode()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    sget-object v13, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$NotTablet;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$NotTablet;

    .line 199
    .line 200
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v13

    .line 204
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 205
    .line 206
    const/4 v15, 0x0

    .line 207
    if-eqz v13, :cond_11

    .line 208
    .line 209
    const v6, 0x5dfa634a

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v9, v0, v10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-virtual {v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getWindowInsets()LS/t1;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    invoke-static {v14, v6}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    goto :goto_d

    .line 231
    :cond_11
    instance-of v13, v12, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;

    .line 232
    .line 233
    if-eqz v13, :cond_16

    .line 234
    .line 235
    const v13, 0x5dfd33ad

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 239
    .line 240
    .line 241
    sget-object v13, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 242
    .line 243
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v13

    .line 247
    check-cast v13, Landroid/content/res/Configuration;

    .line 248
    .line 249
    iget v13, v13, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 250
    .line 251
    int-to-float v13, v13

    .line 252
    check-cast v12, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;

    .line 253
    .line 254
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 255
    .line 256
    .line 257
    move-result-object v16

    .line 258
    invoke-virtual/range {v16 .. v16}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMaxHeight-D9Ej5fM()F

    .line 259
    .line 260
    .line 261
    move-result v16

    .line 262
    sub-float v13, v13, v16

    .line 263
    .line 264
    int-to-float v6, v6

    .line 265
    div-float/2addr v13, v6

    .line 266
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    invoke-virtual {v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMinVerticalPadding-D9Ej5fM()F

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    invoke-static {v13, v6}, Ljava/lang/Math;->max(FF)F

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    invoke-virtual {v9, v0, v10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    invoke-virtual {v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getWindowInsets()LS/t1;

    .line 283
    .line 284
    .line 285
    move-result-object v13

    .line 286
    invoke-static {v14, v13}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v13

    .line 290
    const/4 v14, 0x0

    .line 291
    invoke-static {v13, v14, v6, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    invoke-virtual {v13}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMaxHeight-D9Ej5fM()F

    .line 300
    .line 301
    .line 302
    move-result v13

    .line 303
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 304
    .line 305
    .line 306
    move-result-object v14

    .line 307
    invoke-virtual {v14}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMinHeight-D9Ej5fM()F

    .line 308
    .line 309
    .line 310
    move-result v14

    .line 311
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 312
    .line 313
    .line 314
    move-result-object v16

    .line 315
    invoke-virtual/range {v16 .. v16}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMaxWidth-D9Ej5fM()F

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;->getDialogSize()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 320
    .line 321
    .line 322
    move-result-object v12

    .line 323
    invoke-virtual {v12}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;->getMinWidth-D9Ej5fM()F

    .line 324
    .line 325
    .line 326
    move-result v12

    .line 327
    invoke-static {v6, v12, v14, v11, v13}, LS/f1;->q(LO0/i;FFFF)LO0/i;

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 332
    .line 333
    .line 334
    :goto_d
    invoke-virtual {v9, v0, v10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    invoke-virtual {v11}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getSecondarySystemBackground-0d7_KjU()J

    .line 339
    .line 340
    .line 341
    move-result-wide v12

    .line 342
    invoke-virtual {v9, v0, v10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 343
    .line 344
    .line 345
    move-result-object v9

    .line 346
    invoke-virtual {v9}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getDialogShape()LV0/f0;

    .line 347
    .line 348
    .line 349
    move-result-object v11

    .line 350
    const v9, 0x4c5de2

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v9}, Lz0/q;->P(I)V

    .line 354
    .line 355
    .line 356
    and-int/lit8 v9, v3, 0xe

    .line 357
    .line 358
    if-ne v9, v7, :cond_12

    .line 359
    .line 360
    const/4 v7, 0x1

    .line 361
    goto :goto_e

    .line 362
    :cond_12
    move v7, v15

    .line 363
    :goto_e
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v9

    .line 367
    if-nez v7, :cond_13

    .line 368
    .line 369
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 370
    .line 371
    if-ne v9, v7, :cond_14

    .line 372
    .line 373
    :cond_13
    new-instance v9, LG5/d;

    .line 374
    .line 375
    const/4 v7, 0x5

    .line 376
    invoke-direct {v9, v1, v7}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    :cond_14
    check-cast v9, Loi/a;

    .line 383
    .line 384
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 385
    .line 386
    .line 387
    sget-object v7, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyModalBottomSheetKt;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyModalBottomSheetKt;

    .line 388
    .line 389
    invoke-virtual {v7}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyModalBottomSheetKt;->getLambda$-875541306$onboardingkit_ui_tvRelease()Loi/p;

    .line 390
    .line 391
    .line 392
    move-result-object v19

    .line 393
    new-instance v7, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt$PrivacyModalBottomSheet$2;

    .line 394
    .line 395
    invoke-direct {v7, v2, v4}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt$PrivacyModalBottomSheet$2;-><init>(Loi/p;Loi/q;)V

    .line 396
    .line 397
    .line 398
    const v10, 0xf680973

    .line 399
    .line 400
    .line 401
    const/4 v14, 0x1

    .line 402
    invoke-static {v10, v14, v7, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 403
    .line 404
    .line 405
    move-result-object v22

    .line 406
    and-int/lit16 v3, v3, 0x380

    .line 407
    .line 408
    const/16 v20, 0x0

    .line 409
    .line 410
    const/16 v21, 0x0

    .line 411
    .line 412
    move-object v7, v6

    .line 413
    move-object v6, v9

    .line 414
    const/4 v9, 0x0

    .line 415
    const/4 v10, 0x0

    .line 416
    const-wide/16 v14, 0x0

    .line 417
    .line 418
    const/16 v16, 0x0

    .line 419
    .line 420
    const-wide/16 v17, 0x0

    .line 421
    .line 422
    const/16 v25, 0xc06

    .line 423
    .line 424
    const/16 v26, 0x1b98

    .line 425
    .line 426
    move-object/from16 v23, v0

    .line 427
    .line 428
    move/from16 v24, v3

    .line 429
    .line 430
    invoke-static/range {v6 .. v26}, Lw0/N2;->a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V

    .line 431
    .line 432
    .line 433
    goto/16 :goto_8

    .line 434
    .line 435
    :goto_f
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 436
    .line 437
    .line 438
    move-result-object v7

    .line 439
    if-eqz v7, :cond_15

    .line 440
    .line 441
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/i;

    .line 442
    .line 443
    move/from16 v6, p6

    .line 444
    .line 445
    invoke-direct/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/i;-><init>(Loi/a;Loi/p;Lw0/n4;Loi/q;II)V

    .line 446
    .line 447
    .line 448
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 449
    .line 450
    :cond_15
    return-void

    .line 451
    :cond_16
    const v1, 0x30808d9

    .line 452
    .line 453
    .line 454
    invoke-static {v1, v0, v15}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    throw v0
.end method

.method private static final PrivacyModalBottomSheet$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;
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

.method private static final PrivacyModalBottomSheet$lambda$2(Loi/a;Loi/p;Lw0/n4;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->PrivacyModalBottomSheet(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->PrivacyModalBottomSheet$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/a;Loi/p;Lw0/n4;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->PrivacyModalBottomSheet$lambda$2(Loi/a;Loi/p;Lw0/n4;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
