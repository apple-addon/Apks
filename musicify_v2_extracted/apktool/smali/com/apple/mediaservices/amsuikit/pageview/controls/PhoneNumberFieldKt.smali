.class public final Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a_\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "",
        "phoneNumber",
        "LO0/i;",
        "modifier",
        "",
        "enabled",
        "placeholder",
        "isError",
        "Lb0/S0;",
        "keyboardActions",
        "Lkotlin/Function1;",
        "",
        "onValueChange",
        "PhoneNumberField",
        "(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V",
        "PhoneNumberFieldPreview",
        "(Lz0/n;I)V",
        "",
        "MAX_PHONE_NUMBER_LENGTH",
        "I",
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


# static fields
.field private static final MAX_PHONE_NUMBER_LENGTH:I = 0xf


# direct methods
.method public static final PhoneNumberField(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LO0/i;",
            "Z",
            "Ljava/lang/String;",
            "Z",
            "Lb0/S0;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    move/from16 v2, p8

    .line 6
    .line 7
    const-string v3, "phoneNumber"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "onValueChange"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v3, 0x3410a22c

    .line 18
    .line 19
    .line 20
    move-object/from16 v4, p7

    .line 21
    .line 22
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v15

    .line 26
    and-int/lit8 v3, p9, 0x1

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    or-int/lit8 v3, v2, 0x6

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    and-int/lit8 v3, v2, 0x6

    .line 34
    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v3, 0x2

    .line 46
    :goto_0
    or-int/2addr v3, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v3, v2

    .line 49
    :goto_1
    and-int/lit8 v5, p9, 0x2

    .line 50
    .line 51
    if-eqz v5, :cond_4

    .line 52
    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 54
    .line 55
    :cond_3
    move-object/from16 v6, p1

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    and-int/lit8 v6, v2, 0x30

    .line 59
    .line 60
    if-nez v6, :cond_3

    .line 61
    .line 62
    move-object/from16 v6, p1

    .line 63
    .line 64
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    if-eqz v7, :cond_5

    .line 69
    .line 70
    const/16 v7, 0x20

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    const/16 v7, 0x10

    .line 74
    .line 75
    :goto_2
    or-int/2addr v3, v7

    .line 76
    :goto_3
    and-int/lit8 v7, p9, 0x4

    .line 77
    .line 78
    if-eqz v7, :cond_7

    .line 79
    .line 80
    or-int/lit16 v3, v3, 0x180

    .line 81
    .line 82
    :cond_6
    move/from16 v8, p2

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_7
    and-int/lit16 v8, v2, 0x180

    .line 86
    .line 87
    if-nez v8, :cond_6

    .line 88
    .line 89
    move/from16 v8, p2

    .line 90
    .line 91
    invoke-virtual {v15, v8}, Lz0/q;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    if-eqz v9, :cond_8

    .line 96
    .line 97
    const/16 v9, 0x100

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_8
    const/16 v9, 0x80

    .line 101
    .line 102
    :goto_4
    or-int/2addr v3, v9

    .line 103
    :goto_5
    and-int/lit8 v9, p9, 0x8

    .line 104
    .line 105
    if-eqz v9, :cond_a

    .line 106
    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 108
    .line 109
    :cond_9
    move-object/from16 v10, p3

    .line 110
    .line 111
    goto :goto_7

    .line 112
    :cond_a
    and-int/lit16 v10, v2, 0xc00

    .line 113
    .line 114
    if-nez v10, :cond_9

    .line 115
    .line 116
    move-object/from16 v10, p3

    .line 117
    .line 118
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v11

    .line 122
    if-eqz v11, :cond_b

    .line 123
    .line 124
    const/16 v11, 0x800

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_b
    const/16 v11, 0x400

    .line 128
    .line 129
    :goto_6
    or-int/2addr v3, v11

    .line 130
    :goto_7
    and-int/lit8 v11, p9, 0x10

    .line 131
    .line 132
    if-eqz v11, :cond_d

    .line 133
    .line 134
    or-int/lit16 v3, v3, 0x6000

    .line 135
    .line 136
    :cond_c
    move/from16 v12, p4

    .line 137
    .line 138
    goto :goto_9

    .line 139
    :cond_d
    and-int/lit16 v12, v2, 0x6000

    .line 140
    .line 141
    if-nez v12, :cond_c

    .line 142
    .line 143
    move/from16 v12, p4

    .line 144
    .line 145
    invoke-virtual {v15, v12}, Lz0/q;->c(Z)Z

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    if-eqz v13, :cond_e

    .line 150
    .line 151
    const/16 v13, 0x4000

    .line 152
    .line 153
    goto :goto_8

    .line 154
    :cond_e
    const/16 v13, 0x2000

    .line 155
    .line 156
    :goto_8
    or-int/2addr v3, v13

    .line 157
    :goto_9
    and-int/lit8 v13, p9, 0x20

    .line 158
    .line 159
    const/high16 v14, 0x30000

    .line 160
    .line 161
    if-eqz v13, :cond_10

    .line 162
    .line 163
    or-int/2addr v3, v14

    .line 164
    :cond_f
    move-object/from16 v14, p5

    .line 165
    .line 166
    goto :goto_b

    .line 167
    :cond_10
    and-int/2addr v14, v2

    .line 168
    if-nez v14, :cond_f

    .line 169
    .line 170
    move-object/from16 v14, p5

    .line 171
    .line 172
    invoke-virtual {v15, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v16

    .line 176
    if-eqz v16, :cond_11

    .line 177
    .line 178
    const/high16 v16, 0x20000

    .line 179
    .line 180
    goto :goto_a

    .line 181
    :cond_11
    const/high16 v16, 0x10000

    .line 182
    .line 183
    :goto_a
    or-int v3, v3, v16

    .line 184
    .line 185
    :goto_b
    and-int/lit8 v16, p9, 0x40

    .line 186
    .line 187
    const/high16 v17, 0x180000

    .line 188
    .line 189
    if-eqz v16, :cond_12

    .line 190
    .line 191
    or-int v3, v3, v17

    .line 192
    .line 193
    goto :goto_d

    .line 194
    :cond_12
    and-int v16, v2, v17

    .line 195
    .line 196
    if-nez v16, :cond_14

    .line 197
    .line 198
    invoke-virtual {v15, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v16

    .line 202
    if-eqz v16, :cond_13

    .line 203
    .line 204
    const/high16 v16, 0x100000

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_13
    const/high16 v16, 0x80000

    .line 208
    .line 209
    :goto_c
    or-int v3, v3, v16

    .line 210
    .line 211
    :cond_14
    :goto_d
    const v16, 0x92493

    .line 212
    .line 213
    .line 214
    and-int v4, v3, v16

    .line 215
    .line 216
    const v0, 0x92492

    .line 217
    .line 218
    .line 219
    if-ne v4, v0, :cond_16

    .line 220
    .line 221
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_15

    .line 226
    .line 227
    goto :goto_e

    .line 228
    :cond_15
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 229
    .line 230
    .line 231
    move-object v2, v6

    .line 232
    move v3, v8

    .line 233
    move-object v4, v10

    .line 234
    move v5, v12

    .line 235
    move-object v6, v14

    .line 236
    goto/16 :goto_14

    .line 237
    .line 238
    :cond_16
    :goto_e
    if-eqz v5, :cond_17

    .line 239
    .line 240
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 241
    .line 242
    goto :goto_f

    .line 243
    :cond_17
    move-object v0, v6

    .line 244
    :goto_f
    const/4 v4, 0x1

    .line 245
    if-eqz v7, :cond_18

    .line 246
    .line 247
    move v8, v4

    .line 248
    :cond_18
    const/4 v5, 0x0

    .line 249
    if-eqz v9, :cond_19

    .line 250
    .line 251
    move-object v6, v5

    .line 252
    goto :goto_10

    .line 253
    :cond_19
    move-object v6, v10

    .line 254
    :goto_10
    const/4 v7, 0x0

    .line 255
    if-eqz v11, :cond_1a

    .line 256
    .line 257
    move v12, v7

    .line 258
    :cond_1a
    if-eqz v13, :cond_1b

    .line 259
    .line 260
    sget-object v9, Lb0/S0;->f:Lb0/S0;

    .line 261
    .line 262
    goto :goto_11

    .line 263
    :cond_1b
    move-object v9, v14

    .line 264
    :goto_11
    const v10, 0x7270f5c7

    .line 265
    .line 266
    .line 267
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 268
    .line 269
    .line 270
    if-nez v6, :cond_1c

    .line 271
    .line 272
    goto :goto_12

    .line 273
    :cond_1c
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1;

    .line 274
    .line 275
    invoke-direct {v5, v6}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    const v10, -0x3f5e7711

    .line 279
    .line 280
    .line 281
    invoke-static {v10, v4, v5, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    :goto_12
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 286
    .line 287
    .line 288
    const/high16 v10, 0x3f800000    # 1.0f

    .line 289
    .line 290
    invoke-static {v0, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    move v11, v3

    .line 295
    move v3, v8

    .line 296
    new-instance v8, Lb0/T0;

    .line 297
    .line 298
    const/16 v13, 0x7b

    .line 299
    .line 300
    const/4 v14, 0x4

    .line 301
    invoke-direct {v8, v7, v14, v7, v13}, Lb0/T0;-><init>(IIII)V

    .line 302
    .line 303
    .line 304
    invoke-static {v15, v7}, Lcom/apple/mediaservices/amsuikit/pageview/controls/AppleTextFieldColorsKt;->appleTextFieldColors(Lz0/n;I)Lw0/u5;

    .line 305
    .line 306
    .line 307
    move-result-object v14

    .line 308
    sget-object v13, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 309
    .line 310
    const/4 v4, 0x6

    .line 311
    invoke-virtual {v13, v15, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getBody()Lz1/X;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    const v13, 0x4c5de2

    .line 320
    .line 321
    .line 322
    invoke-virtual {v15, v13}, Lz0/q;->P(I)V

    .line 323
    .line 324
    .line 325
    const/high16 p2, 0x380000

    .line 326
    .line 327
    and-int v13, v11, p2

    .line 328
    .line 329
    const/high16 v7, 0x100000

    .line 330
    .line 331
    if-ne v13, v7, :cond_1d

    .line 332
    .line 333
    const/4 v7, 0x1

    .line 334
    goto :goto_13

    .line 335
    :cond_1d
    const/4 v7, 0x0

    .line 336
    :goto_13
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v13

    .line 340
    if-nez v7, :cond_1e

    .line 341
    .line 342
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 343
    .line 344
    if-ne v13, v7, :cond_1f

    .line 345
    .line 346
    :cond_1e
    new-instance v13, LK/n1;

    .line 347
    .line 348
    const/4 v7, 0x6

    .line 349
    invoke-direct {v13, v1, v7}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v15, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_1f
    check-cast v13, Loi/l;

    .line 356
    .line 357
    const/4 v7, 0x0

    .line 358
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 359
    .line 360
    .line 361
    and-int/lit8 v7, v11, 0xe

    .line 362
    .line 363
    move-object/from16 v16, v0

    .line 364
    .line 365
    shl-int/lit8 v0, v11, 0x3

    .line 366
    .line 367
    and-int/lit16 v1, v0, 0x1c00

    .line 368
    .line 369
    or-int/2addr v1, v7

    .line 370
    shr-int/lit8 v7, v11, 0x3

    .line 371
    .line 372
    and-int/lit16 v7, v7, 0x1c00

    .line 373
    .line 374
    const/high16 v11, 0xc30000

    .line 375
    .line 376
    or-int/2addr v7, v11

    .line 377
    and-int v0, v0, p2

    .line 378
    .line 379
    or-int v17, v7, v0

    .line 380
    .line 381
    move-object v0, v6

    .line 382
    move v6, v12

    .line 383
    const/4 v12, 0x0

    .line 384
    move-object/from16 v7, v16

    .line 385
    .line 386
    move/from16 v16, v1

    .line 387
    .line 388
    move-object v1, v13

    .line 389
    const/4 v13, 0x0

    .line 390
    move-object v11, v7

    .line 391
    const/4 v7, 0x0

    .line 392
    move-object v2, v10

    .line 393
    const/4 v10, 0x1

    .line 394
    move-object/from16 v18, v11

    .line 395
    .line 396
    const/4 v11, 0x0

    .line 397
    move-object/from16 v19, v18

    .line 398
    .line 399
    const v18, 0x3c5f50

    .line 400
    .line 401
    .line 402
    move-object/from16 v20, v0

    .line 403
    .line 404
    move-object/from16 v0, p0

    .line 405
    .line 406
    invoke-static/range {v0 .. v18}, Lw0/I5;->a(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Loi/p;ZLA/c;Lb0/T0;Lb0/S0;ZIILV0/f0;Lw0/u5;Lz0/n;III)V

    .line 407
    .line 408
    .line 409
    move v5, v6

    .line 410
    move-object v6, v9

    .line 411
    move-object/from16 v2, v19

    .line 412
    .line 413
    move-object/from16 v4, v20

    .line 414
    .line 415
    :goto_14
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 416
    .line 417
    .line 418
    move-result-object v10

    .line 419
    if-eqz v10, :cond_20

    .line 420
    .line 421
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;

    .line 422
    .line 423
    move-object/from16 v1, p0

    .line 424
    .line 425
    move-object/from16 v7, p6

    .line 426
    .line 427
    move/from16 v8, p8

    .line 428
    .line 429
    move/from16 v9, p9

    .line 430
    .line 431
    invoke-direct/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;-><init>(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;II)V

    .line 432
    .line 433
    .line 434
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 435
    .line 436
    :cond_20
    return-void
.end method

.method private static final PhoneNumberField$lambda$3$lambda$2(Loi/l;Ljava/lang/String;)Lkotlin/Unit;
    .locals 5

    .line 1
    const-string v0, "newValue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/16 v1, 0xf

    .line 43
    .line 44
    if-gt v0, v1, :cond_2

    .line 45
    .line 46
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method

.method private static final PhoneNumberField$lambda$4(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;IILz0/n;I)Lkotlin/Unit;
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
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object/from16 v6, p5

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
    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method private static final PhoneNumberFieldPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x5ce6060c

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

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
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt;->getLambda$-1016958544$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/c;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/c;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final PhoneNumberFieldPreview$lambda$5(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberFieldPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField$lambda$4(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Loi/l;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField$lambda$3$lambda$2(Loi/l;Ljava/lang/String;)Lkotlin/Unit;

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
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberFieldPreview$lambda$5(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
