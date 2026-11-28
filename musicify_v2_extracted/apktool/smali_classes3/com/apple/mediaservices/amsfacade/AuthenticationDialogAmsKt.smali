.class public final Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001aG\u0010\n\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0008H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0011\u00b2\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
        "authType",
        "Landroid/os/Bundle;",
        "signInBundle",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "",
        "onComplete",
        "Lkotlin/Function0;",
        "onDismiss",
        "AuthenticationDialogAms",
        "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V",
        "",
        "TAG",
        "Ljava/lang/String;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "pageViewState",
        "app_fuseRelease"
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
.field private static final TAG:Ljava/lang/String; = "AmsAuthDialog"


# direct methods
.method public static final AuthenticationDialogAms(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Landroid/os/Bundle;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const-string v0, "onComplete"

    .line 8
    .line 9
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "onDismiss"

    .line 13
    .line 14
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x121de593

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p4

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    and-int/lit8 v1, p6, 0x1

    .line 27
    .line 28
    const/4 v2, 0x4

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    or-int/lit8 v6, v5, 0x6

    .line 32
    .line 33
    move v7, v6

    .line 34
    move-object/from16 v6, p0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    and-int/lit8 v6, v5, 0x6

    .line 38
    .line 39
    if-nez v6, :cond_2

    .line 40
    .line 41
    move-object/from16 v6, p0

    .line 42
    .line 43
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_1

    .line 48
    .line 49
    move v7, v2

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 v7, 0x2

    .line 52
    :goto_0
    or-int/2addr v7, v5

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move-object/from16 v6, p0

    .line 55
    .line 56
    move v7, v5

    .line 57
    :goto_1
    and-int/lit8 v8, p6, 0x2

    .line 58
    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    or-int/lit8 v7, v7, 0x30

    .line 62
    .line 63
    :cond_3
    move-object/from16 v9, p1

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    and-int/lit8 v9, v5, 0x30

    .line 67
    .line 68
    if-nez v9, :cond_3

    .line 69
    .line 70
    move-object/from16 v9, p1

    .line 71
    .line 72
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-eqz v10, :cond_5

    .line 77
    .line 78
    const/16 v10, 0x20

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    const/16 v10, 0x10

    .line 82
    .line 83
    :goto_2
    or-int/2addr v7, v10

    .line 84
    :goto_3
    and-int/lit8 v10, p6, 0x4

    .line 85
    .line 86
    if-eqz v10, :cond_6

    .line 87
    .line 88
    or-int/lit16 v7, v7, 0x180

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_6
    and-int/lit16 v10, v5, 0x180

    .line 92
    .line 93
    if-nez v10, :cond_8

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_7

    .line 100
    .line 101
    const/16 v10, 0x100

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_7
    const/16 v10, 0x80

    .line 105
    .line 106
    :goto_4
    or-int/2addr v7, v10

    .line 107
    :cond_8
    :goto_5
    and-int/lit8 v10, p6, 0x8

    .line 108
    .line 109
    if-eqz v10, :cond_9

    .line 110
    .line 111
    or-int/lit16 v7, v7, 0xc00

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_9
    and-int/lit16 v10, v5, 0xc00

    .line 115
    .line 116
    if-nez v10, :cond_b

    .line 117
    .line 118
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_a

    .line 123
    .line 124
    const/16 v10, 0x800

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_a
    const/16 v10, 0x400

    .line 128
    .line 129
    :goto_6
    or-int/2addr v7, v10

    .line 130
    :cond_b
    :goto_7
    and-int/lit16 v10, v7, 0x493

    .line 131
    .line 132
    const/16 v13, 0x492

    .line 133
    .line 134
    if-ne v10, v13, :cond_d

    .line 135
    .line 136
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 137
    .line 138
    .line 139
    move-result v10

    .line 140
    if-nez v10, :cond_c

    .line 141
    .line 142
    goto :goto_8

    .line 143
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 144
    .line 145
    .line 146
    move-object v1, v6

    .line 147
    move-object v2, v9

    .line 148
    goto/16 :goto_11

    .line 149
    .line 150
    :cond_d
    :goto_8
    if-eqz v1, :cond_e

    .line 151
    .line 152
    sget-object v1, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->Interactive:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 153
    .line 154
    move-object v15, v1

    .line 155
    goto :goto_9

    .line 156
    :cond_e
    move-object v15, v6

    .line 157
    :goto_9
    if-eqz v8, :cond_f

    .line 158
    .line 159
    const/4 v9, 0x0

    .line 160
    :cond_f
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 161
    .line 162
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    check-cast v6, Landroid/content/Context;

    .line 167
    .line 168
    invoke-static {v0}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    if-eqz v8, :cond_1b

    .line 173
    .line 174
    instance-of v10, v8, Landroidx/lifecycle/q;

    .line 175
    .line 176
    if-eqz v10, :cond_10

    .line 177
    .line 178
    move-object v10, v8

    .line 179
    check-cast v10, Landroidx/lifecycle/q;

    .line 180
    .line 181
    invoke-interface {v10}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    goto :goto_a

    .line 186
    :cond_10
    sget-object v10, Ls3/a$a;->b:Ls3/a$a;

    .line 187
    .line 188
    :goto_a
    sget-object v13, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 189
    .line 190
    const-class v14, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 191
    .line 192
    invoke-virtual {v13, v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 193
    .line 194
    .line 195
    move-result-object v13

    .line 196
    invoke-static {v13, v8, v10, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    move-object v14, v8

    .line 201
    check-cast v14, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 202
    .line 203
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->getPageViewState()LQj/x0;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-static {v8, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    const v10, 0x480b525

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v10

    .line 221
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 222
    .line 223
    if-ne v10, v13, :cond_11

    .line 224
    .line 225
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiKt;->getAmsApi()Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    invoke-virtual {v0, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_11
    check-cast v10, Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 233
    .line 234
    const/4 v1, 0x0

    .line 235
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 236
    .line 237
    .line 238
    const v12, 0x480e15b

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v12

    .line 248
    and-int/lit8 v11, v7, 0xe

    .line 249
    .line 250
    const/4 v1, 0x1

    .line 251
    if-ne v11, v2, :cond_12

    .line 252
    .line 253
    move v2, v1

    .line 254
    goto :goto_b

    .line 255
    :cond_12
    const/4 v2, 0x0

    .line 256
    :goto_b
    or-int/2addr v2, v12

    .line 257
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    or-int/2addr v2, v11

    .line 262
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    or-int/2addr v2, v11

    .line 267
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v11

    .line 271
    if-nez v2, :cond_13

    .line 272
    .line 273
    if-ne v11, v13, :cond_14

    .line 274
    .line 275
    :cond_13
    move-object v2, v13

    .line 276
    goto :goto_c

    .line 277
    :cond_14
    move-object/from16 v17, v9

    .line 278
    .line 279
    move-object v2, v13

    .line 280
    goto :goto_d

    .line 281
    :goto_c
    new-instance v13, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1;

    .line 282
    .line 283
    const/16 v18, 0x0

    .line 284
    .line 285
    move-object/from16 v16, v6

    .line 286
    .line 287
    move-object/from16 v17, v9

    .line 288
    .line 289
    invoke-direct/range {v13 .. v18}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    move-object v11, v13

    .line 296
    :goto_d
    check-cast v11, Loi/p;

    .line 297
    .line 298
    const/4 v6, 0x0

    .line 299
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 300
    .line 301
    .line 302
    invoke-static {v15, v11, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 303
    .line 304
    .line 305
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    const v9, 0x480f288

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0, v9}, Lz0/q;->P(I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v9

    .line 317
    and-int/lit16 v11, v7, 0x380

    .line 318
    .line 319
    const/16 v12, 0x100

    .line 320
    .line 321
    if-ne v11, v12, :cond_15

    .line 322
    .line 323
    move v11, v1

    .line 324
    goto :goto_e

    .line 325
    :cond_15
    const/4 v11, 0x0

    .line 326
    :goto_e
    or-int/2addr v9, v11

    .line 327
    and-int/lit16 v7, v7, 0x1c00

    .line 328
    .line 329
    const/16 v11, 0x800

    .line 330
    .line 331
    if-ne v7, v11, :cond_16

    .line 332
    .line 333
    move v7, v1

    .line 334
    goto :goto_f

    .line 335
    :cond_16
    const/4 v7, 0x0

    .line 336
    :goto_f
    or-int/2addr v7, v9

    .line 337
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    if-nez v7, :cond_17

    .line 342
    .line 343
    if-ne v9, v2, :cond_18

    .line 344
    .line 345
    :cond_17
    new-instance v9, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1;

    .line 346
    .line 347
    const/4 v2, 0x0

    .line 348
    invoke-direct {v9, v14, v3, v4, v2}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/l;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    :cond_18
    check-cast v9, Loi/p;

    .line 355
    .line 356
    const/4 v2, 0x0

    .line 357
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    invoke-static {v6, v9, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v8}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms$lambda$0(Lz0/D1;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    if-nez v2, :cond_19

    .line 368
    .line 369
    goto :goto_10

    .line 370
    :cond_19
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsfacade/AmsApi;->getPageViewWrapper$app_fuseRelease()Loi/q;

    .line 371
    .line 372
    .line 373
    move-result-object v6

    .line 374
    new-instance v7, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;

    .line 375
    .line 376
    invoke-direct {v7, v2, v14, v4}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)V

    .line 377
    .line 378
    .line 379
    const v2, -0x3aa95fd0

    .line 380
    .line 381
    .line 382
    invoke-static {v2, v1, v7, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    const/16 v2, 0x36

    .line 387
    .line 388
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-interface {v6, v1, v0, v2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    :goto_10
    move-object v1, v15

    .line 396
    move-object/from16 v2, v17

    .line 397
    .line 398
    :goto_11
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 399
    .line 400
    .line 401
    move-result-object v7

    .line 402
    if-eqz v7, :cond_1a

    .line 403
    .line 404
    new-instance v0, Lcom/apple/mediaservices/amsfacade/b;

    .line 405
    .line 406
    move/from16 v6, p6

    .line 407
    .line 408
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsfacade/b;-><init>(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;II)V

    .line 409
    .line 410
    .line 411
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 412
    .line 413
    :cond_1a
    return-void

    .line 414
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 415
    .line 416
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 417
    .line 418
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    throw v0
.end method

.method private static final AuthenticationDialogAms$lambda$0(Lz0/D1;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final AuthenticationDialogAms$lambda$5(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms$lambda$5(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
