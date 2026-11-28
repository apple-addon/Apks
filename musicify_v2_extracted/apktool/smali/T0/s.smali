.class public final LT0/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT0/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/s$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/compose/ui/platform/a;

.field public final b:Landroidx/compose/ui/platform/a;

.field public final c:LT0/J;

.field public final d:LT0/m;

.field public final e:LT0/t;

.field public f:LF/F;

.field public final g:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "LT0/n;",
            ">;"
        }
    .end annotation
.end field

.field public h:LT0/J;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;Landroidx/compose/ui/platform/a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT0/s;->a:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    iput-object p2, p0, LT0/s;->b:Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    new-instance p1, LT0/J;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    const/4 v1, 0x0

    .line 12
    const/16 v2, 0xe

    .line 13
    .line 14
    invoke-direct {p1, v0, v1, v2}, LT0/J;-><init>(ILoi/p;I)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LT0/s;->c:LT0/J;

    .line 18
    .line 19
    new-instance p1, LT0/m;

    .line 20
    .line 21
    invoke-direct {p1, p0, p2}, LT0/m;-><init>(LT0/s;Landroidx/compose/ui/platform/a;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LT0/s;->d:LT0/m;

    .line 25
    .line 26
    new-instance p1, LT0/t;

    .line 27
    .line 28
    invoke-direct {p1, p0}, LT0/t;-><init>(LT0/s;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LT0/s;->e:LT0/t;

    .line 32
    .line 33
    new-instance p1, LF/H;

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    invoke-direct {p1, p2}, LF/H;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LT0/s;->g:LF/H;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a()LT0/t;
    .locals 0

    .line 1
    iget-object p0, p0, LT0/s;->e:LT0/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(ILU0/d;Loi/l;)Ljava/lang/Boolean;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LU0/d;",
            "Loi/l<",
            "-",
            "LT0/J;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, LT0/s;->c:LT0/J;

    .line 10
    .line 11
    invoke-static {v4}, LT0/L;->a(LT0/J;)LT0/J;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-object v6, v0, LT0/s;->b:Landroidx/compose/ui/platform/a;

    .line 16
    .line 17
    const/4 v7, 0x1

    .line 18
    const/16 v8, 0x8

    .line 19
    .line 20
    const/4 v9, 0x7

    .line 21
    const/4 v10, 0x4

    .line 22
    const/4 v11, 0x3

    .line 23
    const/4 v12, 0x6

    .line 24
    const/4 v13, 0x5

    .line 25
    const/4 v14, 0x2

    .line 26
    const/16 v16, 0x0

    .line 27
    .line 28
    if-eqz v5, :cond_26

    .line 29
    .line 30
    invoke-interface {v6}, Lo1/q0;->getLayoutDirection()LO1/n;

    .line 31
    .line 32
    .line 33
    move-result-object v17

    .line 34
    invoke-virtual {v5}, LT0/J;->t2()LT0/y;

    .line 35
    .line 36
    .line 37
    move-result-object v15

    .line 38
    if-ne v1, v7, :cond_0

    .line 39
    .line 40
    iget-object v15, v15, LT0/y;->b:LT0/A;

    .line 41
    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_0
    if-ne v1, v14, :cond_1

    .line 45
    .line 46
    iget-object v15, v15, LT0/y;->c:LT0/A;

    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_1
    if-ne v1, v13, :cond_2

    .line 51
    .line 52
    iget-object v15, v15, LT0/y;->d:LT0/A;

    .line 53
    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :cond_2
    if-ne v1, v12, :cond_3

    .line 57
    .line 58
    iget-object v15, v15, LT0/y;->e:LT0/A;

    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_3
    if-ne v1, v11, :cond_8

    .line 63
    .line 64
    sget-object v18, LT0/L$a;->a:[I

    .line 65
    .line 66
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result v17

    .line 70
    aget v12, v18, v17

    .line 71
    .line 72
    if-eq v12, v7, :cond_5

    .line 73
    .line 74
    if-ne v12, v14, :cond_4

    .line 75
    .line 76
    iget-object v12, v15, LT0/y;->i:LT0/A;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    new-instance v0, Lai/n;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_5
    iget-object v12, v15, LT0/y;->h:LT0/A;

    .line 86
    .line 87
    :goto_0
    sget-object v13, LT0/A;->b:LT0/A;

    .line 88
    .line 89
    if-ne v12, v13, :cond_6

    .line 90
    .line 91
    move-object/from16 v12, v16

    .line 92
    .line 93
    :cond_6
    if-nez v12, :cond_7

    .line 94
    .line 95
    iget-object v15, v15, LT0/y;->f:LT0/A;

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_7
    move-object v15, v12

    .line 99
    goto :goto_4

    .line 100
    :cond_8
    if-ne v1, v10, :cond_c

    .line 101
    .line 102
    sget-object v12, LT0/L$a;->a:[I

    .line 103
    .line 104
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    aget v12, v12, v13

    .line 109
    .line 110
    if-eq v12, v7, :cond_a

    .line 111
    .line 112
    if-ne v12, v14, :cond_9

    .line 113
    .line 114
    iget-object v12, v15, LT0/y;->h:LT0/A;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_9
    new-instance v0, Lai/n;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw v0

    .line 123
    :cond_a
    iget-object v12, v15, LT0/y;->i:LT0/A;

    .line 124
    .line 125
    :goto_1
    sget-object v13, LT0/A;->b:LT0/A;

    .line 126
    .line 127
    if-ne v12, v13, :cond_b

    .line 128
    .line 129
    move-object/from16 v12, v16

    .line 130
    .line 131
    :cond_b
    if-nez v12, :cond_7

    .line 132
    .line 133
    iget-object v15, v15, LT0/y;->g:LT0/A;

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_c
    if-ne v1, v9, :cond_d

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_d
    if-ne v1, v8, :cond_25

    .line 140
    .line 141
    :goto_2
    new-instance v12, LT0/b;

    .line 142
    .line 143
    invoke-direct {v12, v1}, LT0/b;-><init>(I)V

    .line 144
    .line 145
    .line 146
    invoke-static {v5}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    invoke-interface {v13}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-interface {v13}, LT0/r;->f()LT0/J;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    if-ne v1, v9, :cond_e

    .line 159
    .line 160
    iget-object v15, v15, LT0/y;->j:Lkotlin/jvm/internal/n;

    .line 161
    .line 162
    invoke-interface {v15, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_e
    iget-object v15, v15, LT0/y;->k:Lkotlin/jvm/internal/n;

    .line 167
    .line 168
    invoke-interface {v15, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    :goto_3
    iget-boolean v12, v12, LT0/b;->b:Z

    .line 172
    .line 173
    if-eqz v12, :cond_f

    .line 174
    .line 175
    sget-object v15, LT0/A;->c:LT0/A;

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_f
    invoke-interface {v13}, LT0/r;->f()LT0/J;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    if-eq v8, v12, :cond_10

    .line 183
    .line 184
    sget-object v15, LT0/A;->d:LT0/A;

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_10
    sget-object v15, LT0/A;->b:LT0/A;

    .line 188
    .line 189
    :goto_4
    sget-object v8, LT0/A;->c:LT0/A;

    .line 190
    .line 191
    invoke-static {v15, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v12

    .line 195
    if-eqz v12, :cond_11

    .line 196
    .line 197
    goto/16 :goto_11

    .line 198
    .line 199
    :cond_11
    sget-object v12, LT0/A;->d:LT0/A;

    .line 200
    .line 201
    invoke-static {v15, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    if-eqz v12, :cond_12

    .line 206
    .line 207
    invoke-static {v4}, LT0/L;->a(LT0/J;)LT0/J;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    if-eqz v0, :cond_32

    .line 212
    .line 213
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Ljava/lang/Boolean;

    .line 218
    .line 219
    return-object v0

    .line 220
    :cond_12
    sget-object v12, LT0/A;->b:LT0/A;

    .line 221
    .line 222
    invoke-static {v15, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    if-nez v13, :cond_27

    .line 227
    .line 228
    const-string v0, "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"

    .line 229
    .line 230
    if-eq v15, v12, :cond_24

    .line 231
    .line 232
    if-eq v15, v8, :cond_23

    .line 233
    .line 234
    iget-object v0, v15, LT0/A;->a:LB0/c;

    .line 235
    .line 236
    iget v1, v0, LB0/c;->c:I

    .line 237
    .line 238
    if-nez v1, :cond_13

    .line 239
    .line 240
    const-string v0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 241
    .line 242
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 243
    .line 244
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    const/4 v15, 0x0

    .line 248
    goto/16 :goto_c

    .line 249
    .line 250
    :cond_13
    iget-object v0, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 251
    .line 252
    const/4 v2, 0x0

    .line 253
    const/4 v4, 0x0

    .line 254
    :goto_5
    if-ge v2, v1, :cond_22

    .line 255
    .line 256
    aget-object v5, v0, v2

    .line 257
    .line 258
    check-cast v5, LT0/E;

    .line 259
    .line 260
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    iget-boolean v6, v6, LO0/i$c;->H:Z

    .line 265
    .line 266
    if-nez v6, :cond_14

    .line 267
    .line 268
    const-string v6, "visitChildren called on an unattached node"

    .line 269
    .line 270
    invoke-static {v6}, Ll1/a;->b(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    :cond_14
    new-instance v6, LB0/c;

    .line 274
    .line 275
    const/16 v8, 0x10

    .line 276
    .line 277
    new-array v9, v8, [LO0/i$c;

    .line 278
    .line 279
    const/4 v8, 0x0

    .line 280
    invoke-direct {v6, v8, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 288
    .line 289
    if-nez v8, :cond_15

    .line 290
    .line 291
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    invoke-static {v6, v5}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 296
    .line 297
    .line 298
    goto :goto_6

    .line 299
    :cond_15
    invoke-virtual {v6, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_16
    :goto_6
    iget v5, v6, LB0/c;->c:I

    .line 303
    .line 304
    if-eqz v5, :cond_21

    .line 305
    .line 306
    add-int/lit8 v5, v5, -0x1

    .line 307
    .line 308
    invoke-virtual {v6, v5}, LB0/c;->t(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    check-cast v5, LO0/i$c;

    .line 313
    .line 314
    iget v8, v5, LO0/i$c;->d:I

    .line 315
    .line 316
    and-int/lit16 v8, v8, 0x400

    .line 317
    .line 318
    if-nez v8, :cond_17

    .line 319
    .line 320
    invoke-static {v6, v5}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 321
    .line 322
    .line 323
    goto :goto_6

    .line 324
    :cond_17
    :goto_7
    if-eqz v5, :cond_16

    .line 325
    .line 326
    iget v8, v5, LO0/i$c;->c:I

    .line 327
    .line 328
    and-int/lit16 v8, v8, 0x400

    .line 329
    .line 330
    if-eqz v8, :cond_20

    .line 331
    .line 332
    move-object/from16 v8, v16

    .line 333
    .line 334
    :goto_8
    if-eqz v5, :cond_16

    .line 335
    .line 336
    instance-of v9, v5, LT0/J;

    .line 337
    .line 338
    if-eqz v9, :cond_18

    .line 339
    .line 340
    check-cast v5, LT0/J;

    .line 341
    .line 342
    invoke-interface {v3, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    check-cast v5, Ljava/lang/Boolean;

    .line 347
    .line 348
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 349
    .line 350
    .line 351
    move-result v5

    .line 352
    if-eqz v5, :cond_1f

    .line 353
    .line 354
    move v4, v7

    .line 355
    goto :goto_b

    .line 356
    :cond_18
    iget v9, v5, LO0/i$c;->c:I

    .line 357
    .line 358
    and-int/lit16 v9, v9, 0x400

    .line 359
    .line 360
    if-eqz v9, :cond_1f

    .line 361
    .line 362
    instance-of v9, v5, Lo1/m;

    .line 363
    .line 364
    if-eqz v9, :cond_1f

    .line 365
    .line 366
    move-object v9, v5

    .line 367
    check-cast v9, Lo1/m;

    .line 368
    .line 369
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 370
    .line 371
    move-object v10, v9

    .line 372
    move-object v9, v8

    .line 373
    const/4 v8, 0x0

    .line 374
    :goto_9
    if-eqz v10, :cond_1d

    .line 375
    .line 376
    iget v11, v10, LO0/i$c;->c:I

    .line 377
    .line 378
    and-int/lit16 v11, v11, 0x400

    .line 379
    .line 380
    if-eqz v11, :cond_1c

    .line 381
    .line 382
    add-int/lit8 v8, v8, 0x1

    .line 383
    .line 384
    if-ne v8, v7, :cond_19

    .line 385
    .line 386
    move-object v5, v10

    .line 387
    goto :goto_a

    .line 388
    :cond_19
    if-nez v9, :cond_1a

    .line 389
    .line 390
    new-instance v9, LB0/c;

    .line 391
    .line 392
    const/16 v11, 0x10

    .line 393
    .line 394
    new-array v12, v11, [LO0/i$c;

    .line 395
    .line 396
    const/4 v11, 0x0

    .line 397
    invoke-direct {v9, v11, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    :cond_1a
    if-eqz v5, :cond_1b

    .line 401
    .line 402
    invoke-virtual {v9, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v5, v16

    .line 406
    .line 407
    :cond_1b
    invoke-virtual {v9, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    :cond_1c
    :goto_a
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_1d
    if-ne v8, v7, :cond_1e

    .line 414
    .line 415
    move-object v8, v9

    .line 416
    goto :goto_8

    .line 417
    :cond_1e
    move-object v8, v9

    .line 418
    :cond_1f
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    goto :goto_8

    .line 423
    :cond_20
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 424
    .line 425
    goto :goto_7

    .line 426
    :cond_21
    :goto_b
    add-int/lit8 v2, v2, 0x1

    .line 427
    .line 428
    goto/16 :goto_5

    .line 429
    .line 430
    :cond_22
    move v15, v4

    .line 431
    :goto_c
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    return-object v0

    .line 436
    :cond_23
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 437
    .line 438
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v1

    .line 442
    :cond_24
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 443
    .line 444
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw v1

    .line 448
    :cond_25
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 449
    .line 450
    const-string v1, "invalid FocusDirection"

    .line 451
    .line 452
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    throw v0

    .line 456
    :cond_26
    move-object/from16 v5, v16

    .line 457
    .line 458
    :cond_27
    invoke-interface {v6}, Lo1/q0;->getLayoutDirection()LO1/n;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    new-instance v8, LT0/s$b;

    .line 463
    .line 464
    invoke-direct {v8, v5, v0, v3}, LT0/s$b;-><init>(LT0/J;LT0/s;Loi/l;)V

    .line 465
    .line 466
    .line 467
    if-ne v1, v7, :cond_28

    .line 468
    .line 469
    goto :goto_d

    .line 470
    :cond_28
    if-ne v1, v14, :cond_2b

    .line 471
    .line 472
    :goto_d
    if-ne v1, v7, :cond_29

    .line 473
    .line 474
    invoke-static {v4, v8}, LT0/N;->b(LT0/J;LT0/s$b;)Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    goto :goto_e

    .line 479
    :cond_29
    if-ne v1, v14, :cond_2a

    .line 480
    .line 481
    invoke-static {v4, v8}, LT0/N;->a(LT0/J;LT0/s$b;)Z

    .line 482
    .line 483
    .line 484
    move-result v0

    .line 485
    :goto_e
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    return-object v0

    .line 490
    :cond_2a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 491
    .line 492
    const-string v1, "This function should only be used for 1-D focus search"

    .line 493
    .line 494
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    throw v0

    .line 498
    :cond_2b
    if-ne v1, v11, :cond_2c

    .line 499
    .line 500
    goto :goto_f

    .line 501
    :cond_2c
    if-ne v1, v10, :cond_2d

    .line 502
    .line 503
    goto :goto_f

    .line 504
    :cond_2d
    const/4 v0, 0x5

    .line 505
    if-ne v1, v0, :cond_2e

    .line 506
    .line 507
    goto :goto_f

    .line 508
    :cond_2e
    const/4 v0, 0x6

    .line 509
    if-ne v1, v0, :cond_2f

    .line 510
    .line 511
    :goto_f
    invoke-static {v1, v8, v4, v2}, LT0/Q;->k(ILT0/s$b;LT0/J;LU0/d;)Ljava/lang/Boolean;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    return-object v0

    .line 516
    :cond_2f
    if-ne v1, v9, :cond_33

    .line 517
    .line 518
    sget-object v0, LT0/L$a;->a:[I

    .line 519
    .line 520
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 521
    .line 522
    .line 523
    move-result v1

    .line 524
    aget v0, v0, v1

    .line 525
    .line 526
    if-eq v0, v7, :cond_31

    .line 527
    .line 528
    if-ne v0, v14, :cond_30

    .line 529
    .line 530
    move v10, v11

    .line 531
    goto :goto_10

    .line 532
    :cond_30
    new-instance v0, Lai/n;

    .line 533
    .line 534
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 535
    .line 536
    .line 537
    throw v0

    .line 538
    :cond_31
    :goto_10
    invoke-static {v4}, LT0/L;->a(LT0/J;)LT0/J;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    if-eqz v0, :cond_32

    .line 543
    .line 544
    invoke-static {v10, v8, v0, v2}, LT0/Q;->k(ILT0/s$b;LT0/J;LU0/d;)Ljava/lang/Boolean;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    return-object v0

    .line 549
    :cond_32
    :goto_11
    return-object v16

    .line 550
    :cond_33
    const/16 v0, 0x8

    .line 551
    .line 552
    if-ne v1, v0, :cond_43

    .line 553
    .line 554
    invoke-static {v4}, LT0/L;->a(LT0/J;)LT0/J;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    if-eqz v0, :cond_40

    .line 559
    .line 560
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 561
    .line 562
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 563
    .line 564
    if-nez v1, :cond_34

    .line 565
    .line 566
    const-string v1, "visitAncestors called on an unattached node"

    .line 567
    .line 568
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    :cond_34
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 572
    .line 573
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 574
    .line 575
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    :goto_12
    if-eqz v0, :cond_40

    .line 580
    .line 581
    iget-object v2, v0, Lo1/E;->i0:Lo1/b0;

    .line 582
    .line 583
    iget-object v2, v2, Lo1/b0;->f:LO0/i$c;

    .line 584
    .line 585
    iget v2, v2, LO0/i$c;->d:I

    .line 586
    .line 587
    and-int/lit16 v2, v2, 0x400

    .line 588
    .line 589
    if-eqz v2, :cond_3e

    .line 590
    .line 591
    :goto_13
    if-eqz v1, :cond_3e

    .line 592
    .line 593
    iget v2, v1, LO0/i$c;->c:I

    .line 594
    .line 595
    and-int/lit16 v2, v2, 0x400

    .line 596
    .line 597
    if-eqz v2, :cond_3d

    .line 598
    .line 599
    move-object v2, v1

    .line 600
    move-object/from16 v3, v16

    .line 601
    .line 602
    :goto_14
    if-eqz v2, :cond_3d

    .line 603
    .line 604
    instance-of v5, v2, LT0/J;

    .line 605
    .line 606
    if-eqz v5, :cond_36

    .line 607
    .line 608
    check-cast v2, LT0/J;

    .line 609
    .line 610
    invoke-virtual {v2}, LT0/J;->t2()LT0/y;

    .line 611
    .line 612
    .line 613
    move-result-object v5

    .line 614
    iget-boolean v5, v5, LT0/y;->a:Z

    .line 615
    .line 616
    if-eqz v5, :cond_35

    .line 617
    .line 618
    move-object/from16 v16, v2

    .line 619
    .line 620
    goto/16 :goto_1a

    .line 621
    .line 622
    :cond_35
    const/4 v10, 0x0

    .line 623
    const/16 v11, 0x10

    .line 624
    .line 625
    goto :goto_18

    .line 626
    :cond_36
    iget v5, v2, LO0/i$c;->c:I

    .line 627
    .line 628
    and-int/lit16 v5, v5, 0x400

    .line 629
    .line 630
    if-eqz v5, :cond_35

    .line 631
    .line 632
    instance-of v5, v2, Lo1/m;

    .line 633
    .line 634
    if-eqz v5, :cond_35

    .line 635
    .line 636
    move-object v5, v2

    .line 637
    check-cast v5, Lo1/m;

    .line 638
    .line 639
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 640
    .line 641
    const/4 v6, 0x0

    .line 642
    :goto_15
    if-eqz v5, :cond_3b

    .line 643
    .line 644
    iget v9, v5, LO0/i$c;->c:I

    .line 645
    .line 646
    and-int/lit16 v9, v9, 0x400

    .line 647
    .line 648
    if-eqz v9, :cond_37

    .line 649
    .line 650
    add-int/lit8 v6, v6, 0x1

    .line 651
    .line 652
    if-ne v6, v7, :cond_38

    .line 653
    .line 654
    move-object v2, v5

    .line 655
    :cond_37
    const/4 v10, 0x0

    .line 656
    const/16 v11, 0x10

    .line 657
    .line 658
    goto :goto_17

    .line 659
    :cond_38
    if-nez v3, :cond_39

    .line 660
    .line 661
    new-instance v3, LB0/c;

    .line 662
    .line 663
    const/16 v11, 0x10

    .line 664
    .line 665
    new-array v9, v11, [LO0/i$c;

    .line 666
    .line 667
    const/4 v10, 0x0

    .line 668
    invoke-direct {v3, v10, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 669
    .line 670
    .line 671
    goto :goto_16

    .line 672
    :cond_39
    const/4 v10, 0x0

    .line 673
    const/16 v11, 0x10

    .line 674
    .line 675
    :goto_16
    if-eqz v2, :cond_3a

    .line 676
    .line 677
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 678
    .line 679
    .line 680
    move-object/from16 v2, v16

    .line 681
    .line 682
    :cond_3a
    invoke-virtual {v3, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 683
    .line 684
    .line 685
    :goto_17
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 686
    .line 687
    goto :goto_15

    .line 688
    :cond_3b
    const/4 v10, 0x0

    .line 689
    const/16 v11, 0x10

    .line 690
    .line 691
    if-ne v6, v7, :cond_3c

    .line 692
    .line 693
    goto :goto_14

    .line 694
    :cond_3c
    :goto_18
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    goto :goto_14

    .line 699
    :cond_3d
    const/4 v10, 0x0

    .line 700
    const/16 v11, 0x10

    .line 701
    .line 702
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 703
    .line 704
    goto :goto_13

    .line 705
    :cond_3e
    const/4 v10, 0x0

    .line 706
    const/16 v11, 0x10

    .line 707
    .line 708
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    if-eqz v0, :cond_3f

    .line 713
    .line 714
    iget-object v1, v0, Lo1/E;->i0:Lo1/b0;

    .line 715
    .line 716
    if-eqz v1, :cond_3f

    .line 717
    .line 718
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 719
    .line 720
    goto/16 :goto_12

    .line 721
    .line 722
    :cond_3f
    move-object/from16 v1, v16

    .line 723
    .line 724
    goto/16 :goto_12

    .line 725
    .line 726
    :goto_19
    move-object/from16 v0, v16

    .line 727
    .line 728
    goto :goto_1b

    .line 729
    :cond_40
    :goto_1a
    const/4 v10, 0x0

    .line 730
    goto :goto_19

    .line 731
    :goto_1b
    if-eqz v0, :cond_42

    .line 732
    .line 733
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    move-result v1

    .line 737
    if-eqz v1, :cond_41

    .line 738
    .line 739
    goto :goto_1c

    .line 740
    :cond_41
    invoke-virtual {v8, v0}, LT0/s$b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    check-cast v0, Ljava/lang/Boolean;

    .line 745
    .line 746
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 747
    .line 748
    .line 749
    move-result v15

    .line 750
    goto :goto_1d

    .line 751
    :cond_42
    :goto_1c
    move v15, v10

    .line 752
    :goto_1d
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    return-object v0

    .line 757
    :cond_43
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 758
    .line 759
    new-instance v2, Ljava/lang/StringBuilder;

    .line 760
    .line 761
    const-string v3, "Focus search invoked with invalid FocusDirection "

    .line 762
    .line 763
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 764
    .line 765
    .line 766
    invoke-static {v1}, LT0/g;->a(I)Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 771
    .line 772
    .line 773
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v1

    .line 777
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    throw v0
.end method

.method public final c(IZ)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LT0/s;->a:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, v0, LT0/J;->L:Z

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Landroidx/compose/ui/platform/a;->z(I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 22
    .line 23
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 24
    .line 25
    .line 26
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    iput-object v3, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v1}, LT0/P;->getEmbeddedViewFocusRect()LU0/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v4, LT0/s$c;

    .line 39
    .line 40
    invoke-direct {v4, v0, p1}, LT0/s$c;-><init>(Lkotlin/jvm/internal/F;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1, v1, v4}, LT0/s;->b(ILU0/d;Loi/l;)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eq v3, v4, :cond_1

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    const/4 v3, 0x0

    .line 63
    if-eqz v1, :cond_6

    .line 64
    .line 65
    iget-object v4, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 66
    .line 67
    if-nez v4, :cond_2

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    if-ne p1, v2, :cond_4

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    const/4 v0, 0x2

    .line 91
    if-ne p1, v0, :cond_6

    .line 92
    .line 93
    :goto_0
    if-eqz p2, :cond_6

    .line 94
    .line 95
    invoke-virtual {p0, p1, v3, v3}, LT0/s;->r(IZZ)Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_6

    .line 100
    .line 101
    new-instance p2, LT0/u;

    .line 102
    .line 103
    invoke-direct {p2, p1}, LT0/u;-><init>(I)V

    .line 104
    .line 105
    .line 106
    const/4 v0, 0x0

    .line 107
    invoke-virtual {p0, p1, v0, p2}, LT0/s;->b(ILU0/d;Loi/l;)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-eqz p0, :cond_5

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    goto :goto_1

    .line 118
    :cond_5
    move p0, v3

    .line 119
    :goto_1
    if-eqz p0, :cond_6

    .line 120
    .line 121
    :goto_2
    return v2

    .line 122
    :cond_6
    :goto_3
    return v3
.end method

.method public final d(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LT0/s;->c(IZ)Z

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public final e(Landroid/view/KeyEvent;)Z
    .locals 12

    .line 1
    iget-object p1, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    iget-boolean p1, p1, LT0/m;->e:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string p0, "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated."

    .line 9
    .line 10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 17
    .line 18
    invoke-static {p0}, LT0/L;->a(LT0/J;)LT0/J;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 p1, 0x1

    .line 23
    const-string v1, "visitAncestors called on an unattached node"

    .line 24
    .line 25
    const/high16 v2, 0x20000

    .line 26
    .line 27
    const/16 v3, 0x10

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    if-eqz p0, :cond_d

    .line 31
    .line 32
    iget-object v5, p0, LO0/i$c;->a:LO0/i$c;

    .line 33
    .line 34
    iget-boolean v5, v5, LO0/i$c;->H:Z

    .line 35
    .line 36
    if-nez v5, :cond_1

    .line 37
    .line 38
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v5, p0, LO0/i$c;->a:LO0/i$c;

    .line 42
    .line 43
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    if-eqz p0, :cond_c

    .line 48
    .line 49
    iget-object v6, p0, Lo1/E;->i0:Lo1/b0;

    .line 50
    .line 51
    iget-object v6, v6, Lo1/b0;->f:LO0/i$c;

    .line 52
    .line 53
    iget v6, v6, LO0/i$c;->d:I

    .line 54
    .line 55
    and-int/2addr v6, v2

    .line 56
    if-eqz v6, :cond_a

    .line 57
    .line 58
    :goto_1
    if-eqz v5, :cond_a

    .line 59
    .line 60
    iget v6, v5, LO0/i$c;->c:I

    .line 61
    .line 62
    and-int/2addr v6, v2

    .line 63
    if-eqz v6, :cond_9

    .line 64
    .line 65
    move-object v7, v4

    .line 66
    move-object v6, v5

    .line 67
    :goto_2
    if-eqz v6, :cond_9

    .line 68
    .line 69
    instance-of v8, v6, Lg1/h;

    .line 70
    .line 71
    if-eqz v8, :cond_2

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_2
    iget v8, v6, LO0/i$c;->c:I

    .line 75
    .line 76
    and-int/2addr v8, v2

    .line 77
    if-eqz v8, :cond_8

    .line 78
    .line 79
    instance-of v8, v6, Lo1/m;

    .line 80
    .line 81
    if-eqz v8, :cond_8

    .line 82
    .line 83
    move-object v8, v6

    .line 84
    check-cast v8, Lo1/m;

    .line 85
    .line 86
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 87
    .line 88
    move v9, v0

    .line 89
    :goto_3
    if-eqz v8, :cond_7

    .line 90
    .line 91
    iget v10, v8, LO0/i$c;->c:I

    .line 92
    .line 93
    and-int/2addr v10, v2

    .line 94
    if-eqz v10, :cond_6

    .line 95
    .line 96
    add-int/lit8 v9, v9, 0x1

    .line 97
    .line 98
    if-ne v9, p1, :cond_3

    .line 99
    .line 100
    move-object v6, v8

    .line 101
    goto :goto_4

    .line 102
    :cond_3
    if-nez v7, :cond_4

    .line 103
    .line 104
    new-instance v7, LB0/c;

    .line 105
    .line 106
    new-array v10, v3, [LO0/i$c;

    .line 107
    .line 108
    invoke-direct {v7, v0, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    if-eqz v6, :cond_5

    .line 112
    .line 113
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    move-object v6, v4

    .line 117
    :cond_5
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_6
    :goto_4
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    if-ne v9, p1, :cond_8

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_8
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    goto :goto_2

    .line 131
    :cond_9
    iget-object v5, v5, LO0/i$c;->e:LO0/i$c;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_a
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    if-eqz p0, :cond_b

    .line 139
    .line 140
    iget-object v5, p0, Lo1/E;->i0:Lo1/b0;

    .line 141
    .line 142
    if-eqz v5, :cond_b

    .line 143
    .line 144
    iget-object v5, v5, Lo1/b0;->e:Lo1/I0;

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_b
    move-object v5, v4

    .line 148
    goto :goto_0

    .line 149
    :cond_c
    move-object v6, v4

    .line 150
    :goto_5
    check-cast v6, Lg1/h;

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_d
    move-object v6, v4

    .line 154
    :goto_6
    if-eqz v6, :cond_2f

    .line 155
    .line 156
    invoke-interface {v6}, Lo1/j;->g()LO0/i$c;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 161
    .line 162
    if-nez p0, :cond_e

    .line 163
    .line 164
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_e
    invoke-interface {v6}, Lo1/j;->g()LO0/i$c;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 172
    .line 173
    invoke-static {v6}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    move-object v5, v4

    .line 178
    :goto_7
    if-eqz v1, :cond_1a

    .line 179
    .line 180
    iget-object v7, v1, Lo1/E;->i0:Lo1/b0;

    .line 181
    .line 182
    iget-object v7, v7, Lo1/b0;->f:LO0/i$c;

    .line 183
    .line 184
    iget v7, v7, LO0/i$c;->d:I

    .line 185
    .line 186
    and-int/2addr v7, v2

    .line 187
    if-eqz v7, :cond_18

    .line 188
    .line 189
    :goto_8
    if-eqz p0, :cond_18

    .line 190
    .line 191
    iget v7, p0, LO0/i$c;->c:I

    .line 192
    .line 193
    and-int/2addr v7, v2

    .line 194
    if-eqz v7, :cond_17

    .line 195
    .line 196
    move-object v7, p0

    .line 197
    move-object v8, v4

    .line 198
    :goto_9
    if-eqz v7, :cond_17

    .line 199
    .line 200
    instance-of v9, v7, Lg1/h;

    .line 201
    .line 202
    if-eqz v9, :cond_10

    .line 203
    .line 204
    if-nez v5, :cond_f

    .line 205
    .line 206
    new-instance v5, Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 209
    .line 210
    .line 211
    :cond_f
    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    goto :goto_c

    .line 215
    :cond_10
    iget v9, v7, LO0/i$c;->c:I

    .line 216
    .line 217
    and-int/2addr v9, v2

    .line 218
    if-eqz v9, :cond_16

    .line 219
    .line 220
    instance-of v9, v7, Lo1/m;

    .line 221
    .line 222
    if-eqz v9, :cond_16

    .line 223
    .line 224
    move-object v9, v7

    .line 225
    check-cast v9, Lo1/m;

    .line 226
    .line 227
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 228
    .line 229
    move v10, v0

    .line 230
    :goto_a
    if-eqz v9, :cond_15

    .line 231
    .line 232
    iget v11, v9, LO0/i$c;->c:I

    .line 233
    .line 234
    and-int/2addr v11, v2

    .line 235
    if-eqz v11, :cond_14

    .line 236
    .line 237
    add-int/lit8 v10, v10, 0x1

    .line 238
    .line 239
    if-ne v10, p1, :cond_11

    .line 240
    .line 241
    move-object v7, v9

    .line 242
    goto :goto_b

    .line 243
    :cond_11
    if-nez v8, :cond_12

    .line 244
    .line 245
    new-instance v8, LB0/c;

    .line 246
    .line 247
    new-array v11, v3, [LO0/i$c;

    .line 248
    .line 249
    invoke-direct {v8, v0, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    :cond_12
    if-eqz v7, :cond_13

    .line 253
    .line 254
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    move-object v7, v4

    .line 258
    :cond_13
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :cond_14
    :goto_b
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 262
    .line 263
    goto :goto_a

    .line 264
    :cond_15
    if-ne v10, p1, :cond_16

    .line 265
    .line 266
    goto :goto_9

    .line 267
    :cond_16
    :goto_c
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    goto :goto_9

    .line 272
    :cond_17
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 273
    .line 274
    goto :goto_8

    .line 275
    :cond_18
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    if-eqz v1, :cond_19

    .line 280
    .line 281
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 282
    .line 283
    if-eqz p0, :cond_19

    .line 284
    .line 285
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 286
    .line 287
    goto :goto_7

    .line 288
    :cond_19
    move-object p0, v4

    .line 289
    goto :goto_7

    .line 290
    :cond_1a
    if-eqz v5, :cond_1d

    .line 291
    .line 292
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    add-int/lit8 p0, p0, -0x1

    .line 297
    .line 298
    if-ltz p0, :cond_1d

    .line 299
    .line 300
    :goto_d
    add-int/lit8 v1, p0, -0x1

    .line 301
    .line 302
    invoke-interface {v5, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    check-cast p0, Lg1/h;

    .line 307
    .line 308
    invoke-interface {p0}, Lg1/h;->E()Z

    .line 309
    .line 310
    .line 311
    move-result p0

    .line 312
    if-eqz p0, :cond_1b

    .line 313
    .line 314
    goto/16 :goto_16

    .line 315
    .line 316
    :cond_1b
    if-gez v1, :cond_1c

    .line 317
    .line 318
    goto :goto_e

    .line 319
    :cond_1c
    move p0, v1

    .line 320
    goto :goto_d

    .line 321
    :cond_1d
    :goto_e
    invoke-interface {v6}, Lo1/j;->g()LO0/i$c;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    move-object v1, v4

    .line 326
    :goto_f
    if-eqz p0, :cond_25

    .line 327
    .line 328
    instance-of v7, p0, Lg1/h;

    .line 329
    .line 330
    if-eqz v7, :cond_1e

    .line 331
    .line 332
    check-cast p0, Lg1/h;

    .line 333
    .line 334
    invoke-interface {p0}, Lg1/h;->E()Z

    .line 335
    .line 336
    .line 337
    move-result p0

    .line 338
    if-eqz p0, :cond_24

    .line 339
    .line 340
    goto/16 :goto_16

    .line 341
    .line 342
    :cond_1e
    iget v7, p0, LO0/i$c;->c:I

    .line 343
    .line 344
    and-int/2addr v7, v2

    .line 345
    if-eqz v7, :cond_24

    .line 346
    .line 347
    instance-of v7, p0, Lo1/m;

    .line 348
    .line 349
    if-eqz v7, :cond_24

    .line 350
    .line 351
    move-object v7, p0

    .line 352
    check-cast v7, Lo1/m;

    .line 353
    .line 354
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 355
    .line 356
    move v8, v0

    .line 357
    :goto_10
    if-eqz v7, :cond_23

    .line 358
    .line 359
    iget v9, v7, LO0/i$c;->c:I

    .line 360
    .line 361
    and-int/2addr v9, v2

    .line 362
    if-eqz v9, :cond_22

    .line 363
    .line 364
    add-int/lit8 v8, v8, 0x1

    .line 365
    .line 366
    if-ne v8, p1, :cond_1f

    .line 367
    .line 368
    move-object p0, v7

    .line 369
    goto :goto_11

    .line 370
    :cond_1f
    if-nez v1, :cond_20

    .line 371
    .line 372
    new-instance v1, LB0/c;

    .line 373
    .line 374
    new-array v9, v3, [LO0/i$c;

    .line 375
    .line 376
    invoke-direct {v1, v0, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_20
    if-eqz p0, :cond_21

    .line 380
    .line 381
    invoke-virtual {v1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    move-object p0, v4

    .line 385
    :cond_21
    invoke-virtual {v1, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    :cond_22
    :goto_11
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 389
    .line 390
    goto :goto_10

    .line 391
    :cond_23
    if-ne v8, p1, :cond_24

    .line 392
    .line 393
    goto :goto_f

    .line 394
    :cond_24
    invoke-static {v1}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 395
    .line 396
    .line 397
    move-result-object p0

    .line 398
    goto :goto_f

    .line 399
    :cond_25
    invoke-interface {v6}, Lo1/j;->g()LO0/i$c;

    .line 400
    .line 401
    .line 402
    move-result-object p0

    .line 403
    move-object v1, v4

    .line 404
    :goto_12
    if-eqz p0, :cond_2d

    .line 405
    .line 406
    instance-of v6, p0, Lg1/h;

    .line 407
    .line 408
    if-eqz v6, :cond_26

    .line 409
    .line 410
    check-cast p0, Lg1/h;

    .line 411
    .line 412
    invoke-interface {p0}, Lg1/h;->Q1()Z

    .line 413
    .line 414
    .line 415
    move-result p0

    .line 416
    if-eqz p0, :cond_2c

    .line 417
    .line 418
    goto :goto_16

    .line 419
    :cond_26
    iget v6, p0, LO0/i$c;->c:I

    .line 420
    .line 421
    and-int/2addr v6, v2

    .line 422
    if-eqz v6, :cond_2c

    .line 423
    .line 424
    instance-of v6, p0, Lo1/m;

    .line 425
    .line 426
    if-eqz v6, :cond_2c

    .line 427
    .line 428
    move-object v6, p0

    .line 429
    check-cast v6, Lo1/m;

    .line 430
    .line 431
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 432
    .line 433
    move v7, v0

    .line 434
    :goto_13
    if-eqz v6, :cond_2b

    .line 435
    .line 436
    iget v8, v6, LO0/i$c;->c:I

    .line 437
    .line 438
    and-int/2addr v8, v2

    .line 439
    if-eqz v8, :cond_2a

    .line 440
    .line 441
    add-int/lit8 v7, v7, 0x1

    .line 442
    .line 443
    if-ne v7, p1, :cond_27

    .line 444
    .line 445
    move-object p0, v6

    .line 446
    goto :goto_14

    .line 447
    :cond_27
    if-nez v1, :cond_28

    .line 448
    .line 449
    new-instance v1, LB0/c;

    .line 450
    .line 451
    new-array v8, v3, [LO0/i$c;

    .line 452
    .line 453
    invoke-direct {v1, v0, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    :cond_28
    if-eqz p0, :cond_29

    .line 457
    .line 458
    invoke-virtual {v1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    move-object p0, v4

    .line 462
    :cond_29
    invoke-virtual {v1, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :cond_2a
    :goto_14
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 466
    .line 467
    goto :goto_13

    .line 468
    :cond_2b
    if-ne v7, p1, :cond_2c

    .line 469
    .line 470
    goto :goto_12

    .line 471
    :cond_2c
    invoke-static {v1}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 472
    .line 473
    .line 474
    move-result-object p0

    .line 475
    goto :goto_12

    .line 476
    :cond_2d
    if-eqz v5, :cond_2f

    .line 477
    .line 478
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 479
    .line 480
    .line 481
    move-result p0

    .line 482
    move v1, v0

    .line 483
    :goto_15
    if-ge v1, p0, :cond_2f

    .line 484
    .line 485
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, Lg1/h;

    .line 490
    .line 491
    invoke-interface {v2}, Lg1/h;->Q1()Z

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    if-eqz v2, :cond_2e

    .line 496
    .line 497
    :goto_16
    return p1

    .line 498
    :cond_2e
    add-int/lit8 v1, v1, 0x1

    .line 499
    .line 500
    goto :goto_15

    .line 501
    :cond_2f
    return v0
.end method

.method public final f()LT0/J;
    .locals 2

    .line 1
    iget-object p0, p0, LT0/s;->h:LT0/J;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public final g(LT0/J;)V
    .locals 1

    .line 1
    iget-object p0, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    iget-object v0, p0, LT0/m;->c:LF/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LT0/m;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final h(Lk1/b;Lp1/n;)Z
    .locals 11

    .line 1
    iget-object p1, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    iget-boolean p1, p1, LT0/m;->e:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string p0, "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated."

    .line 9
    .line 10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 17
    .line 18
    invoke-static {p0}, LT0/L;->a(LT0/J;)LT0/J;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 p1, 0x1

    .line 23
    const-string v1, "visitAncestors called on an unattached node"

    .line 24
    .line 25
    const/16 v2, 0x10

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz p0, :cond_d

    .line 29
    .line 30
    iget-object v4, p0, LO0/i$c;->a:LO0/i$c;

    .line 31
    .line 32
    iget-boolean v4, v4, LO0/i$c;->H:Z

    .line 33
    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v4, p0, LO0/i$c;->a:LO0/i$c;

    .line 40
    .line 41
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_0
    if-eqz p0, :cond_c

    .line 46
    .line 47
    iget-object v5, p0, Lo1/E;->i0:Lo1/b0;

    .line 48
    .line 49
    iget-object v5, v5, Lo1/b0;->f:LO0/i$c;

    .line 50
    .line 51
    iget v5, v5, LO0/i$c;->d:I

    .line 52
    .line 53
    and-int/lit16 v5, v5, 0x4000

    .line 54
    .line 55
    if-eqz v5, :cond_a

    .line 56
    .line 57
    :goto_1
    if-eqz v4, :cond_a

    .line 58
    .line 59
    iget v5, v4, LO0/i$c;->c:I

    .line 60
    .line 61
    and-int/lit16 v5, v5, 0x4000

    .line 62
    .line 63
    if-eqz v5, :cond_9

    .line 64
    .line 65
    move-object v6, v3

    .line 66
    move-object v5, v4

    .line 67
    :goto_2
    if-eqz v5, :cond_9

    .line 68
    .line 69
    instance-of v7, v5, Lk1/a;

    .line 70
    .line 71
    if-eqz v7, :cond_2

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_2
    iget v7, v5, LO0/i$c;->c:I

    .line 75
    .line 76
    and-int/lit16 v7, v7, 0x4000

    .line 77
    .line 78
    if-eqz v7, :cond_8

    .line 79
    .line 80
    instance-of v7, v5, Lo1/m;

    .line 81
    .line 82
    if-eqz v7, :cond_8

    .line 83
    .line 84
    move-object v7, v5

    .line 85
    check-cast v7, Lo1/m;

    .line 86
    .line 87
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 88
    .line 89
    move v8, v0

    .line 90
    :goto_3
    if-eqz v7, :cond_7

    .line 91
    .line 92
    iget v9, v7, LO0/i$c;->c:I

    .line 93
    .line 94
    and-int/lit16 v9, v9, 0x4000

    .line 95
    .line 96
    if-eqz v9, :cond_6

    .line 97
    .line 98
    add-int/lit8 v8, v8, 0x1

    .line 99
    .line 100
    if-ne v8, p1, :cond_3

    .line 101
    .line 102
    move-object v5, v7

    .line 103
    goto :goto_4

    .line 104
    :cond_3
    if-nez v6, :cond_4

    .line 105
    .line 106
    new-instance v6, LB0/c;

    .line 107
    .line 108
    new-array v9, v2, [LO0/i$c;

    .line 109
    .line 110
    invoke-direct {v6, v0, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v5, :cond_5

    .line 114
    .line 115
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    move-object v5, v3

    .line 119
    :cond_5
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_6
    :goto_4
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_7
    if-ne v8, p1, :cond_8

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_8
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    goto :goto_2

    .line 133
    :cond_9
    iget-object v4, v4, LO0/i$c;->e:LO0/i$c;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_a
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-eqz p0, :cond_b

    .line 141
    .line 142
    iget-object v4, p0, Lo1/E;->i0:Lo1/b0;

    .line 143
    .line 144
    if-eqz v4, :cond_b

    .line 145
    .line 146
    iget-object v4, v4, Lo1/b0;->e:Lo1/I0;

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_b
    move-object v4, v3

    .line 150
    goto :goto_0

    .line 151
    :cond_c
    move-object v5, v3

    .line 152
    :goto_5
    check-cast v5, Lk1/a;

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_d
    move-object v5, v3

    .line 156
    :goto_6
    if-eqz v5, :cond_2e

    .line 157
    .line 158
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 163
    .line 164
    if-nez p0, :cond_e

    .line 165
    .line 166
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_e
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 174
    .line 175
    invoke-static {v5}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    move-object v4, v3

    .line 180
    :goto_7
    if-eqz v1, :cond_1a

    .line 181
    .line 182
    iget-object v6, v1, Lo1/E;->i0:Lo1/b0;

    .line 183
    .line 184
    iget-object v6, v6, Lo1/b0;->f:LO0/i$c;

    .line 185
    .line 186
    iget v6, v6, LO0/i$c;->d:I

    .line 187
    .line 188
    and-int/lit16 v6, v6, 0x4000

    .line 189
    .line 190
    if-eqz v6, :cond_18

    .line 191
    .line 192
    :goto_8
    if-eqz p0, :cond_18

    .line 193
    .line 194
    iget v6, p0, LO0/i$c;->c:I

    .line 195
    .line 196
    and-int/lit16 v6, v6, 0x4000

    .line 197
    .line 198
    if-eqz v6, :cond_17

    .line 199
    .line 200
    move-object v6, p0

    .line 201
    move-object v7, v3

    .line 202
    :goto_9
    if-eqz v6, :cond_17

    .line 203
    .line 204
    instance-of v8, v6, Lk1/a;

    .line 205
    .line 206
    if-eqz v8, :cond_10

    .line 207
    .line 208
    if-nez v4, :cond_f

    .line 209
    .line 210
    new-instance v4, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 213
    .line 214
    .line 215
    :cond_f
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    goto :goto_c

    .line 219
    :cond_10
    iget v8, v6, LO0/i$c;->c:I

    .line 220
    .line 221
    and-int/lit16 v8, v8, 0x4000

    .line 222
    .line 223
    if-eqz v8, :cond_16

    .line 224
    .line 225
    instance-of v8, v6, Lo1/m;

    .line 226
    .line 227
    if-eqz v8, :cond_16

    .line 228
    .line 229
    move-object v8, v6

    .line 230
    check-cast v8, Lo1/m;

    .line 231
    .line 232
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 233
    .line 234
    move v9, v0

    .line 235
    :goto_a
    if-eqz v8, :cond_15

    .line 236
    .line 237
    iget v10, v8, LO0/i$c;->c:I

    .line 238
    .line 239
    and-int/lit16 v10, v10, 0x4000

    .line 240
    .line 241
    if-eqz v10, :cond_14

    .line 242
    .line 243
    add-int/lit8 v9, v9, 0x1

    .line 244
    .line 245
    if-ne v9, p1, :cond_11

    .line 246
    .line 247
    move-object v6, v8

    .line 248
    goto :goto_b

    .line 249
    :cond_11
    if-nez v7, :cond_12

    .line 250
    .line 251
    new-instance v7, LB0/c;

    .line 252
    .line 253
    new-array v10, v2, [LO0/i$c;

    .line 254
    .line 255
    invoke-direct {v7, v0, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_12
    if-eqz v6, :cond_13

    .line 259
    .line 260
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    move-object v6, v3

    .line 264
    :cond_13
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_14
    :goto_b
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 268
    .line 269
    goto :goto_a

    .line 270
    :cond_15
    if-ne v9, p1, :cond_16

    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_16
    :goto_c
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    goto :goto_9

    .line 278
    :cond_17
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_18
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    if-eqz v1, :cond_19

    .line 286
    .line 287
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 288
    .line 289
    if-eqz p0, :cond_19

    .line 290
    .line 291
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_19
    move-object p0, v3

    .line 295
    goto :goto_7

    .line 296
    :cond_1a
    if-eqz v4, :cond_1c

    .line 297
    .line 298
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 299
    .line 300
    .line 301
    move-result p0

    .line 302
    add-int/lit8 p0, p0, -0x1

    .line 303
    .line 304
    if-ltz p0, :cond_1c

    .line 305
    .line 306
    :goto_d
    add-int/lit8 v1, p0, -0x1

    .line 307
    .line 308
    invoke-interface {v4, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    check-cast p0, Lk1/a;

    .line 313
    .line 314
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    .line 316
    .line 317
    if-gez v1, :cond_1b

    .line 318
    .line 319
    goto :goto_e

    .line 320
    :cond_1b
    move p0, v1

    .line 321
    goto :goto_d

    .line 322
    :cond_1c
    :goto_e
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    move-object v1, v3

    .line 327
    :goto_f
    if-eqz p0, :cond_24

    .line 328
    .line 329
    instance-of v6, p0, Lk1/a;

    .line 330
    .line 331
    if-eqz v6, :cond_1d

    .line 332
    .line 333
    check-cast p0, Lk1/a;

    .line 334
    .line 335
    goto :goto_12

    .line 336
    :cond_1d
    iget v6, p0, LO0/i$c;->c:I

    .line 337
    .line 338
    and-int/lit16 v6, v6, 0x4000

    .line 339
    .line 340
    if-eqz v6, :cond_23

    .line 341
    .line 342
    instance-of v6, p0, Lo1/m;

    .line 343
    .line 344
    if-eqz v6, :cond_23

    .line 345
    .line 346
    move-object v6, p0

    .line 347
    check-cast v6, Lo1/m;

    .line 348
    .line 349
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 350
    .line 351
    move v7, v0

    .line 352
    :goto_10
    if-eqz v6, :cond_22

    .line 353
    .line 354
    iget v8, v6, LO0/i$c;->c:I

    .line 355
    .line 356
    and-int/lit16 v8, v8, 0x4000

    .line 357
    .line 358
    if-eqz v8, :cond_21

    .line 359
    .line 360
    add-int/lit8 v7, v7, 0x1

    .line 361
    .line 362
    if-ne v7, p1, :cond_1e

    .line 363
    .line 364
    move-object p0, v6

    .line 365
    goto :goto_11

    .line 366
    :cond_1e
    if-nez v1, :cond_1f

    .line 367
    .line 368
    new-instance v1, LB0/c;

    .line 369
    .line 370
    new-array v8, v2, [LO0/i$c;

    .line 371
    .line 372
    invoke-direct {v1, v0, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_1f
    if-eqz p0, :cond_20

    .line 376
    .line 377
    invoke-virtual {v1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 378
    .line 379
    .line 380
    move-object p0, v3

    .line 381
    :cond_20
    invoke-virtual {v1, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    :cond_21
    :goto_11
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 385
    .line 386
    goto :goto_10

    .line 387
    :cond_22
    if-ne v7, p1, :cond_23

    .line 388
    .line 389
    goto :goto_f

    .line 390
    :cond_23
    :goto_12
    invoke-static {v1}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    goto :goto_f

    .line 395
    :cond_24
    invoke-virtual {p2}, Lp1/n;->invoke()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object p0

    .line 399
    check-cast p0, Ljava/lang/Boolean;

    .line 400
    .line 401
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 402
    .line 403
    .line 404
    move-result p0

    .line 405
    if-eqz p0, :cond_25

    .line 406
    .line 407
    return p1

    .line 408
    :cond_25
    invoke-interface {v5}, Lo1/j;->g()LO0/i$c;

    .line 409
    .line 410
    .line 411
    move-result-object p0

    .line 412
    move-object p2, v3

    .line 413
    :goto_13
    if-eqz p0, :cond_2d

    .line 414
    .line 415
    instance-of v1, p0, Lk1/a;

    .line 416
    .line 417
    if-eqz v1, :cond_26

    .line 418
    .line 419
    check-cast p0, Lk1/a;

    .line 420
    .line 421
    goto :goto_16

    .line 422
    :cond_26
    iget v1, p0, LO0/i$c;->c:I

    .line 423
    .line 424
    and-int/lit16 v1, v1, 0x4000

    .line 425
    .line 426
    if-eqz v1, :cond_2c

    .line 427
    .line 428
    instance-of v1, p0, Lo1/m;

    .line 429
    .line 430
    if-eqz v1, :cond_2c

    .line 431
    .line 432
    move-object v1, p0

    .line 433
    check-cast v1, Lo1/m;

    .line 434
    .line 435
    iget-object v1, v1, Lo1/m;->M:LO0/i$c;

    .line 436
    .line 437
    move v5, v0

    .line 438
    :goto_14
    if-eqz v1, :cond_2b

    .line 439
    .line 440
    iget v6, v1, LO0/i$c;->c:I

    .line 441
    .line 442
    and-int/lit16 v6, v6, 0x4000

    .line 443
    .line 444
    if-eqz v6, :cond_2a

    .line 445
    .line 446
    add-int/lit8 v5, v5, 0x1

    .line 447
    .line 448
    if-ne v5, p1, :cond_27

    .line 449
    .line 450
    move-object p0, v1

    .line 451
    goto :goto_15

    .line 452
    :cond_27
    if-nez p2, :cond_28

    .line 453
    .line 454
    new-instance p2, LB0/c;

    .line 455
    .line 456
    new-array v6, v2, [LO0/i$c;

    .line 457
    .line 458
    invoke-direct {p2, v0, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    :cond_28
    if-eqz p0, :cond_29

    .line 462
    .line 463
    invoke-virtual {p2, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    move-object p0, v3

    .line 467
    :cond_29
    invoke-virtual {p2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    :cond_2a
    :goto_15
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 471
    .line 472
    goto :goto_14

    .line 473
    :cond_2b
    if-ne v5, p1, :cond_2c

    .line 474
    .line 475
    goto :goto_13

    .line 476
    :cond_2c
    :goto_16
    invoke-static {p2}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 477
    .line 478
    .line 479
    move-result-object p0

    .line 480
    goto :goto_13

    .line 481
    :cond_2d
    if-eqz v4, :cond_2e

    .line 482
    .line 483
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 484
    .line 485
    .line 486
    move-result p0

    .line 487
    move p1, v0

    .line 488
    :goto_17
    if-ge p1, p0, :cond_2e

    .line 489
    .line 490
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object p2

    .line 494
    check-cast p2, Lk1/a;

    .line 495
    .line 496
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 497
    .line 498
    .line 499
    add-int/lit8 p1, p1, 0x1

    .line 500
    .line 501
    goto :goto_17

    .line 502
    :cond_2e
    return v0
.end method

.method public final i()V
    .locals 0

    .line 1
    iget-object p0, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    invoke-virtual {p0}, LT0/m;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final j()V
    .locals 13

    .line 1
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/16 v0, 0x10

    .line 6
    .line 7
    const-string v1, "visitAncestors called on an unattached node"

    .line 8
    .line 9
    const/high16 v2, 0x200000

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz p0, :cond_c

    .line 15
    .line 16
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 17
    .line 18
    iget-boolean v6, v6, LO0/i$c;->H:Z

    .line 19
    .line 20
    if-nez v6, :cond_0

    .line 21
    .line 22
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 26
    .line 27
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :goto_0
    if-eqz p0, :cond_b

    .line 32
    .line 33
    iget-object v7, p0, Lo1/E;->i0:Lo1/b0;

    .line 34
    .line 35
    iget-object v7, v7, Lo1/b0;->f:LO0/i$c;

    .line 36
    .line 37
    iget v7, v7, LO0/i$c;->d:I

    .line 38
    .line 39
    and-int/2addr v7, v2

    .line 40
    if-eqz v7, :cond_9

    .line 41
    .line 42
    :goto_1
    if-eqz v6, :cond_9

    .line 43
    .line 44
    iget v7, v6, LO0/i$c;->c:I

    .line 45
    .line 46
    and-int/2addr v7, v2

    .line 47
    if-eqz v7, :cond_8

    .line 48
    .line 49
    move-object v8, v5

    .line 50
    move-object v7, v6

    .line 51
    :goto_2
    if-eqz v7, :cond_8

    .line 52
    .line 53
    instance-of v9, v7, Lf1/d;

    .line 54
    .line 55
    if-eqz v9, :cond_1

    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_1
    iget v9, v7, LO0/i$c;->c:I

    .line 59
    .line 60
    and-int/2addr v9, v2

    .line 61
    if-eqz v9, :cond_7

    .line 62
    .line 63
    instance-of v9, v7, Lo1/m;

    .line 64
    .line 65
    if-eqz v9, :cond_7

    .line 66
    .line 67
    move-object v9, v7

    .line 68
    check-cast v9, Lo1/m;

    .line 69
    .line 70
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 71
    .line 72
    move v10, v3

    .line 73
    :goto_3
    if-eqz v9, :cond_6

    .line 74
    .line 75
    iget v11, v9, LO0/i$c;->c:I

    .line 76
    .line 77
    and-int/2addr v11, v2

    .line 78
    if-eqz v11, :cond_5

    .line 79
    .line 80
    add-int/lit8 v10, v10, 0x1

    .line 81
    .line 82
    if-ne v10, v4, :cond_2

    .line 83
    .line 84
    move-object v7, v9

    .line 85
    goto :goto_4

    .line 86
    :cond_2
    if-nez v8, :cond_3

    .line 87
    .line 88
    new-instance v8, LB0/c;

    .line 89
    .line 90
    new-array v11, v0, [LO0/i$c;

    .line 91
    .line 92
    invoke-direct {v8, v3, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    if-eqz v7, :cond_4

    .line 96
    .line 97
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object v7, v5

    .line 101
    :cond_4
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_5
    :goto_4
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_6
    if-ne v10, v4, :cond_7

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_7
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    goto :goto_2

    .line 115
    :cond_8
    iget-object v6, v6, LO0/i$c;->e:LO0/i$c;

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_9
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_a

    .line 123
    .line 124
    iget-object v6, p0, Lo1/E;->i0:Lo1/b0;

    .line 125
    .line 126
    if-eqz v6, :cond_a

    .line 127
    .line 128
    iget-object v6, v6, Lo1/b0;->e:Lo1/I0;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_a
    move-object v6, v5

    .line 132
    goto :goto_0

    .line 133
    :cond_b
    move-object v7, v5

    .line 134
    :goto_5
    check-cast v7, Lf1/d;

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_c
    move-object v7, v5

    .line 138
    :goto_6
    if-eqz v7, :cond_1a

    .line 139
    .line 140
    invoke-interface {v7}, Lo1/j;->g()LO0/i$c;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 145
    .line 146
    if-nez p0, :cond_d

    .line 147
    .line 148
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :cond_d
    invoke-interface {v7}, Lo1/j;->g()LO0/i$c;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 156
    .line 157
    invoke-static {v7}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    move-object v6, v5

    .line 162
    :goto_7
    if-eqz v1, :cond_19

    .line 163
    .line 164
    iget-object v8, v1, Lo1/E;->i0:Lo1/b0;

    .line 165
    .line 166
    iget-object v8, v8, Lo1/b0;->f:LO0/i$c;

    .line 167
    .line 168
    iget v8, v8, LO0/i$c;->d:I

    .line 169
    .line 170
    and-int/2addr v8, v2

    .line 171
    if-eqz v8, :cond_17

    .line 172
    .line 173
    :goto_8
    if-eqz p0, :cond_17

    .line 174
    .line 175
    iget v8, p0, LO0/i$c;->c:I

    .line 176
    .line 177
    and-int/2addr v8, v2

    .line 178
    if-eqz v8, :cond_16

    .line 179
    .line 180
    move-object v8, p0

    .line 181
    move-object v9, v5

    .line 182
    :goto_9
    if-eqz v8, :cond_16

    .line 183
    .line 184
    instance-of v10, v8, Lf1/d;

    .line 185
    .line 186
    if-eqz v10, :cond_f

    .line 187
    .line 188
    if-nez v6, :cond_e

    .line 189
    .line 190
    new-instance v6, Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 193
    .line 194
    .line 195
    :cond_e
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_c

    .line 199
    :cond_f
    iget v10, v8, LO0/i$c;->c:I

    .line 200
    .line 201
    and-int/2addr v10, v2

    .line 202
    if-eqz v10, :cond_15

    .line 203
    .line 204
    instance-of v10, v8, Lo1/m;

    .line 205
    .line 206
    if-eqz v10, :cond_15

    .line 207
    .line 208
    move-object v10, v8

    .line 209
    check-cast v10, Lo1/m;

    .line 210
    .line 211
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 212
    .line 213
    move v11, v3

    .line 214
    :goto_a
    if-eqz v10, :cond_14

    .line 215
    .line 216
    iget v12, v10, LO0/i$c;->c:I

    .line 217
    .line 218
    and-int/2addr v12, v2

    .line 219
    if-eqz v12, :cond_13

    .line 220
    .line 221
    add-int/lit8 v11, v11, 0x1

    .line 222
    .line 223
    if-ne v11, v4, :cond_10

    .line 224
    .line 225
    move-object v8, v10

    .line 226
    goto :goto_b

    .line 227
    :cond_10
    if-nez v9, :cond_11

    .line 228
    .line 229
    new-instance v9, LB0/c;

    .line 230
    .line 231
    new-array v12, v0, [LO0/i$c;

    .line 232
    .line 233
    invoke-direct {v9, v3, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :cond_11
    if-eqz v8, :cond_12

    .line 237
    .line 238
    invoke-virtual {v9, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    move-object v8, v5

    .line 242
    :cond_12
    invoke-virtual {v9, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_13
    :goto_b
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_14
    if-ne v11, v4, :cond_15

    .line 249
    .line 250
    goto :goto_9

    .line 251
    :cond_15
    :goto_c
    invoke-static {v9}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    goto :goto_9

    .line 256
    :cond_16
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 257
    .line 258
    goto :goto_8

    .line 259
    :cond_17
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    if-eqz v1, :cond_18

    .line 264
    .line 265
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 266
    .line 267
    if-eqz p0, :cond_18

    .line 268
    .line 269
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_18
    move-object p0, v5

    .line 273
    goto :goto_7

    .line 274
    :cond_19
    invoke-interface {v7}, Lf1/d;->C1()V

    .line 275
    .line 276
    .line 277
    if-eqz v6, :cond_1a

    .line 278
    .line 279
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 280
    .line 281
    .line 282
    move-result p0

    .line 283
    :goto_d
    if-ge v3, p0, :cond_1a

    .line 284
    .line 285
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, Lf1/d;

    .line 290
    .line 291
    invoke-interface {v0}, Lf1/d;->C1()V

    .line 292
    .line 293
    .line 294
    add-int/lit8 v3, v3, 0x1

    .line 295
    .line 296
    goto :goto_d

    .line 297
    :cond_1a
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final l()Z
    .locals 11

    .line 1
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 2
    .line 3
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 11
    .line 12
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, "visitSubtreeIf called on an unattached node"

    .line 17
    .line 18
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    new-instance v0, LB0/c;

    .line 22
    .line 23
    const/16 v2, 0x10

    .line 24
    .line 25
    new-array v3, v2, [LO0/i$c;

    .line 26
    .line 27
    invoke-direct {v0, v1, v3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 31
    .line 32
    iget-object v3, p0, LO0/i$c;->f:LO0/i$c;

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v0, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget p0, v0, LB0/c;->c:I

    .line 44
    .line 45
    if-eqz p0, :cond_d

    .line 46
    .line 47
    add-int/lit8 p0, p0, -0x1

    .line 48
    .line 49
    invoke-virtual {v0, p0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LO0/i$c;

    .line 54
    .line 55
    iget v3, p0, LO0/i$c;->d:I

    .line 56
    .line 57
    and-int/lit16 v3, v3, 0x400

    .line 58
    .line 59
    if-eqz v3, :cond_c

    .line 60
    .line 61
    move-object v3, p0

    .line 62
    :goto_1
    if-eqz v3, :cond_c

    .line 63
    .line 64
    iget-boolean v4, v3, LO0/i$c;->H:Z

    .line 65
    .line 66
    if-eqz v4, :cond_c

    .line 67
    .line 68
    iget v4, v3, LO0/i$c;->c:I

    .line 69
    .line 70
    and-int/lit16 v4, v4, 0x400

    .line 71
    .line 72
    if-eqz v4, :cond_b

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    move-object v5, v3

    .line 76
    move-object v6, v4

    .line 77
    :goto_2
    if-eqz v5, :cond_b

    .line 78
    .line 79
    instance-of v7, v5, LT0/J;

    .line 80
    .line 81
    const/4 v8, 0x1

    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    check-cast v5, LT0/J;

    .line 85
    .line 86
    iget-boolean v7, v5, LO0/i$c;->H:Z

    .line 87
    .line 88
    if-nez v7, :cond_3

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_3
    invoke-virtual {v5}, LT0/J;->t2()LT0/y;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    iget-boolean v9, v5, LO0/i$c;->H:Z

    .line 96
    .line 97
    if-eqz v9, :cond_a

    .line 98
    .line 99
    iget-boolean v5, v5, LT0/J;->L:Z

    .line 100
    .line 101
    if-nez v5, :cond_a

    .line 102
    .line 103
    iget-boolean v5, v7, LT0/y;->a:Z

    .line 104
    .line 105
    if-eqz v5, :cond_a

    .line 106
    .line 107
    return v8

    .line 108
    :cond_4
    iget v7, v5, LO0/i$c;->c:I

    .line 109
    .line 110
    and-int/lit16 v7, v7, 0x400

    .line 111
    .line 112
    if-eqz v7, :cond_a

    .line 113
    .line 114
    instance-of v7, v5, Lo1/m;

    .line 115
    .line 116
    if-eqz v7, :cond_a

    .line 117
    .line 118
    move-object v7, v5

    .line 119
    check-cast v7, Lo1/m;

    .line 120
    .line 121
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 122
    .line 123
    move v9, v1

    .line 124
    :goto_3
    if-eqz v7, :cond_9

    .line 125
    .line 126
    iget v10, v7, LO0/i$c;->c:I

    .line 127
    .line 128
    and-int/lit16 v10, v10, 0x400

    .line 129
    .line 130
    if-eqz v10, :cond_8

    .line 131
    .line 132
    add-int/lit8 v9, v9, 0x1

    .line 133
    .line 134
    if-ne v9, v8, :cond_5

    .line 135
    .line 136
    move-object v5, v7

    .line 137
    goto :goto_4

    .line 138
    :cond_5
    if-nez v6, :cond_6

    .line 139
    .line 140
    new-instance v6, LB0/c;

    .line 141
    .line 142
    new-array v10, v2, [LO0/i$c;

    .line 143
    .line 144
    invoke-direct {v6, v1, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_6
    if-eqz v5, :cond_7

    .line 148
    .line 149
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    move-object v5, v4

    .line 153
    :cond_7
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_8
    :goto_4
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_9
    if-ne v9, v8, :cond_a

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_a
    :goto_5
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    goto :goto_2

    .line 167
    :cond_b
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_c
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_d
    :goto_6
    return v1
.end method

.method public final m(Landroid/view/KeyEvent;Loi/a;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LT0/s;->c:LT0/J;

    .line 3
    .line 4
    const-string v2, "FocusOwnerImpl:dispatchKeyEvent"

    .line 5
    .line 6
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object v2, p0, LT0/s;->d:LT0/m;

    .line 10
    .line 11
    iget-boolean v2, v2, LT0/m;->e:Z

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const-string p0, "FocusRelatedWarning: Dispatching key event while focus system is invalidated."

    .line 17
    .line 18
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 24
    .line 25
    .line 26
    return v3

    .line 27
    :cond_0
    :try_start_1
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    invoke-static {p1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v6, 0x2

    .line 36
    if-ne v2, v6, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, LT0/s;->f:LF/F;

    .line 39
    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    new-instance v2, LF/F;

    .line 43
    .line 44
    const/4 v6, 0x3

    .line 45
    invoke-direct {v2, v6}, LF/F;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, LT0/s;->f:LF/F;

    .line 49
    .line 50
    :cond_1
    invoke-virtual {v2, v4, v5}, LF/F;->d(J)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    if-ne v2, v0, :cond_4

    .line 55
    .line 56
    iget-object v2, p0, LT0/s;->f:LF/F;

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-virtual {v2, v4, v5}, LF/s;->a(J)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ne v2, v0, :cond_3

    .line 65
    .line 66
    iget-object p0, p0, LT0/s;->f:LF/F;

    .line 67
    .line 68
    if-eqz p0, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0, v4, v5}, LF/F;->e(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 75
    .line 76
    .line 77
    return v3

    .line 78
    :cond_4
    :goto_0
    :try_start_2
    invoke-static {v1}, LT0/L;->a(LT0/J;)LT0/J;

    .line 79
    .line 80
    .line 81
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    const-string v2, "visitAncestors called on an unattached node"

    .line 83
    .line 84
    const/16 v4, 0x10

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    if-eqz p0, :cond_a

    .line 88
    .line 89
    :try_start_3
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 90
    .line 91
    iget-boolean v6, v6, LO0/i$c;->H:Z

    .line 92
    .line 93
    if-nez v6, :cond_5

    .line 94
    .line 95
    const-string v6, "visitLocalDescendants called on an unattached node"

    .line 96
    .line 97
    invoke-static {v6}, Ll1/a;->b(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 101
    .line 102
    iget v7, v6, LO0/i$c;->d:I

    .line 103
    .line 104
    and-int/lit16 v7, v7, 0x2400

    .line 105
    .line 106
    if-eqz v7, :cond_8

    .line 107
    .line 108
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 109
    .line 110
    move-object v7, v5

    .line 111
    :goto_1
    if-eqz v6, :cond_9

    .line 112
    .line 113
    iget v8, v6, LO0/i$c;->c:I

    .line 114
    .line 115
    and-int/lit16 v9, v8, 0x2400

    .line 116
    .line 117
    if-eqz v9, :cond_7

    .line 118
    .line 119
    and-int/lit16 v8, v8, 0x400

    .line 120
    .line 121
    if-eqz v8, :cond_6

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_6
    move-object v7, v6

    .line 125
    :cond_7
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_8
    move-object v7, v5

    .line 129
    :cond_9
    :goto_2
    if-nez v7, :cond_25

    .line 130
    .line 131
    :cond_a
    if-eqz p0, :cond_17

    .line 132
    .line 133
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 134
    .line 135
    iget-boolean v6, v6, LO0/i$c;->H:Z

    .line 136
    .line 137
    if-nez v6, :cond_b

    .line 138
    .line 139
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_b
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 143
    .line 144
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    :goto_3
    if-eqz p0, :cond_16

    .line 149
    .line 150
    iget-object v7, p0, Lo1/E;->i0:Lo1/b0;

    .line 151
    .line 152
    iget-object v7, v7, Lo1/b0;->f:LO0/i$c;

    .line 153
    .line 154
    iget v7, v7, LO0/i$c;->d:I

    .line 155
    .line 156
    and-int/lit16 v7, v7, 0x2000

    .line 157
    .line 158
    if-eqz v7, :cond_14

    .line 159
    .line 160
    :goto_4
    if-eqz v6, :cond_14

    .line 161
    .line 162
    iget v7, v6, LO0/i$c;->c:I

    .line 163
    .line 164
    and-int/lit16 v7, v7, 0x2000

    .line 165
    .line 166
    if-eqz v7, :cond_13

    .line 167
    .line 168
    move-object v8, v5

    .line 169
    move-object v7, v6

    .line 170
    :goto_5
    if-eqz v7, :cond_13

    .line 171
    .line 172
    instance-of v9, v7, Lg1/f;

    .line 173
    .line 174
    if-eqz v9, :cond_c

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_c
    iget v9, v7, LO0/i$c;->c:I

    .line 178
    .line 179
    and-int/lit16 v9, v9, 0x2000

    .line 180
    .line 181
    if-eqz v9, :cond_12

    .line 182
    .line 183
    instance-of v9, v7, Lo1/m;

    .line 184
    .line 185
    if-eqz v9, :cond_12

    .line 186
    .line 187
    move-object v9, v7

    .line 188
    check-cast v9, Lo1/m;

    .line 189
    .line 190
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 191
    .line 192
    move v10, v3

    .line 193
    :goto_6
    if-eqz v9, :cond_11

    .line 194
    .line 195
    iget v11, v9, LO0/i$c;->c:I

    .line 196
    .line 197
    and-int/lit16 v11, v11, 0x2000

    .line 198
    .line 199
    if-eqz v11, :cond_10

    .line 200
    .line 201
    add-int/2addr v10, v0

    .line 202
    if-ne v10, v0, :cond_d

    .line 203
    .line 204
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    move-object v7, v9

    .line 207
    goto :goto_7

    .line 208
    :cond_d
    if-nez v8, :cond_e

    .line 209
    .line 210
    new-instance v8, LB0/c;

    .line 211
    .line 212
    new-array v11, v4, [LO0/i$c;

    .line 213
    .line 214
    invoke-direct {v8, v3, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_e
    if-eqz v7, :cond_f

    .line 218
    .line 219
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    move-object v7, v5

    .line 223
    :cond_f
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_10
    :goto_7
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 227
    .line 228
    goto :goto_6

    .line 229
    :cond_11
    if-ne v10, v0, :cond_12

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_12
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    goto :goto_5

    .line 237
    :cond_13
    iget-object v6, v6, LO0/i$c;->e:LO0/i$c;

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_14
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-eqz p0, :cond_15

    .line 245
    .line 246
    iget-object v6, p0, Lo1/E;->i0:Lo1/b0;

    .line 247
    .line 248
    if-eqz v6, :cond_15

    .line 249
    .line 250
    iget-object v6, v6, Lo1/b0;->e:Lo1/I0;

    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_15
    move-object v6, v5

    .line 254
    goto :goto_3

    .line 255
    :cond_16
    move-object v7, v5

    .line 256
    :goto_8
    check-cast v7, Lg1/f;

    .line 257
    .line 258
    if-eqz v7, :cond_17

    .line 259
    .line 260
    invoke-interface {v7}, Lo1/j;->g()LO0/i$c;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    goto/16 :goto_f

    .line 265
    .line 266
    :cond_17
    iget-object p0, v1, LO0/i$c;->a:LO0/i$c;

    .line 267
    .line 268
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 269
    .line 270
    if-nez p0, :cond_18

    .line 271
    .line 272
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_18
    iget-object p0, v1, LO0/i$c;->a:LO0/i$c;

    .line 276
    .line 277
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 278
    .line 279
    invoke-static {v1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    :goto_9
    if-eqz v1, :cond_23

    .line 284
    .line 285
    iget-object v6, v1, Lo1/E;->i0:Lo1/b0;

    .line 286
    .line 287
    iget-object v6, v6, Lo1/b0;->f:LO0/i$c;

    .line 288
    .line 289
    iget v6, v6, LO0/i$c;->d:I

    .line 290
    .line 291
    and-int/lit16 v6, v6, 0x2000

    .line 292
    .line 293
    if-eqz v6, :cond_21

    .line 294
    .line 295
    :goto_a
    if-eqz p0, :cond_21

    .line 296
    .line 297
    iget v6, p0, LO0/i$c;->c:I

    .line 298
    .line 299
    and-int/lit16 v6, v6, 0x2000

    .line 300
    .line 301
    if-eqz v6, :cond_20

    .line 302
    .line 303
    move-object v6, p0

    .line 304
    move-object v7, v5

    .line 305
    :goto_b
    if-eqz v6, :cond_20

    .line 306
    .line 307
    instance-of v8, v6, Lg1/f;

    .line 308
    .line 309
    if-eqz v8, :cond_19

    .line 310
    .line 311
    goto :goto_e

    .line 312
    :cond_19
    iget v8, v6, LO0/i$c;->c:I

    .line 313
    .line 314
    and-int/lit16 v8, v8, 0x2000

    .line 315
    .line 316
    if-eqz v8, :cond_1f

    .line 317
    .line 318
    instance-of v8, v6, Lo1/m;

    .line 319
    .line 320
    if-eqz v8, :cond_1f

    .line 321
    .line 322
    move-object v8, v6

    .line 323
    check-cast v8, Lo1/m;

    .line 324
    .line 325
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 326
    .line 327
    move v9, v3

    .line 328
    :goto_c
    if-eqz v8, :cond_1e

    .line 329
    .line 330
    iget v10, v8, LO0/i$c;->c:I

    .line 331
    .line 332
    and-int/lit16 v10, v10, 0x2000

    .line 333
    .line 334
    if-eqz v10, :cond_1d

    .line 335
    .line 336
    add-int/2addr v9, v0

    .line 337
    if-ne v9, v0, :cond_1a

    .line 338
    .line 339
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 340
    .line 341
    move-object v6, v8

    .line 342
    goto :goto_d

    .line 343
    :cond_1a
    if-nez v7, :cond_1b

    .line 344
    .line 345
    new-instance v7, LB0/c;

    .line 346
    .line 347
    new-array v10, v4, [LO0/i$c;

    .line 348
    .line 349
    invoke-direct {v7, v3, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    :cond_1b
    if-eqz v6, :cond_1c

    .line 353
    .line 354
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    move-object v6, v5

    .line 358
    :cond_1c
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    :cond_1d
    :goto_d
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 362
    .line 363
    goto :goto_c

    .line 364
    :cond_1e
    if-ne v9, v0, :cond_1f

    .line 365
    .line 366
    goto :goto_b

    .line 367
    :cond_1f
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    goto :goto_b

    .line 372
    :cond_20
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_21
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    if-eqz v1, :cond_22

    .line 380
    .line 381
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 382
    .line 383
    if-eqz p0, :cond_22

    .line 384
    .line 385
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 386
    .line 387
    goto :goto_9

    .line 388
    :cond_22
    move-object p0, v5

    .line 389
    goto :goto_9

    .line 390
    :cond_23
    move-object v6, v5

    .line 391
    :goto_e
    check-cast v6, Lg1/f;

    .line 392
    .line 393
    if-eqz v6, :cond_24

    .line 394
    .line 395
    invoke-interface {v6}, Lo1/j;->g()LO0/i$c;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    goto :goto_f

    .line 400
    :cond_24
    move-object v7, v5

    .line 401
    :cond_25
    :goto_f
    if-eqz v7, :cond_4b

    .line 402
    .line 403
    iget-object p0, v7, LO0/i$c;->a:LO0/i$c;

    .line 404
    .line 405
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 406
    .line 407
    if-nez p0, :cond_26

    .line 408
    .line 409
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    :cond_26
    iget-object p0, v7, LO0/i$c;->a:LO0/i$c;

    .line 413
    .line 414
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 415
    .line 416
    invoke-static {v7}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    move-object v2, v5

    .line 421
    :goto_10
    if-eqz v1, :cond_32

    .line 422
    .line 423
    iget-object v6, v1, Lo1/E;->i0:Lo1/b0;

    .line 424
    .line 425
    iget-object v6, v6, Lo1/b0;->f:LO0/i$c;

    .line 426
    .line 427
    iget v6, v6, LO0/i$c;->d:I

    .line 428
    .line 429
    and-int/lit16 v6, v6, 0x2000

    .line 430
    .line 431
    if-eqz v6, :cond_30

    .line 432
    .line 433
    :goto_11
    if-eqz p0, :cond_30

    .line 434
    .line 435
    iget v6, p0, LO0/i$c;->c:I

    .line 436
    .line 437
    and-int/lit16 v6, v6, 0x2000

    .line 438
    .line 439
    if-eqz v6, :cond_2f

    .line 440
    .line 441
    move-object v6, p0

    .line 442
    move-object v8, v5

    .line 443
    :goto_12
    if-eqz v6, :cond_2f

    .line 444
    .line 445
    instance-of v9, v6, Lg1/f;

    .line 446
    .line 447
    if-eqz v9, :cond_28

    .line 448
    .line 449
    if-nez v2, :cond_27

    .line 450
    .line 451
    new-instance v2, Ljava/util/ArrayList;

    .line 452
    .line 453
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 454
    .line 455
    .line 456
    :cond_27
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    goto :goto_15

    .line 460
    :cond_28
    iget v9, v6, LO0/i$c;->c:I

    .line 461
    .line 462
    and-int/lit16 v9, v9, 0x2000

    .line 463
    .line 464
    if-eqz v9, :cond_2e

    .line 465
    .line 466
    instance-of v9, v6, Lo1/m;

    .line 467
    .line 468
    if-eqz v9, :cond_2e

    .line 469
    .line 470
    move-object v9, v6

    .line 471
    check-cast v9, Lo1/m;

    .line 472
    .line 473
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 474
    .line 475
    move v10, v3

    .line 476
    :goto_13
    if-eqz v9, :cond_2d

    .line 477
    .line 478
    iget v11, v9, LO0/i$c;->c:I

    .line 479
    .line 480
    and-int/lit16 v11, v11, 0x2000

    .line 481
    .line 482
    if-eqz v11, :cond_2c

    .line 483
    .line 484
    add-int/2addr v10, v0

    .line 485
    if-ne v10, v0, :cond_29

    .line 486
    .line 487
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 488
    .line 489
    move-object v6, v9

    .line 490
    goto :goto_14

    .line 491
    :cond_29
    if-nez v8, :cond_2a

    .line 492
    .line 493
    new-instance v8, LB0/c;

    .line 494
    .line 495
    new-array v11, v4, [LO0/i$c;

    .line 496
    .line 497
    invoke-direct {v8, v3, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 498
    .line 499
    .line 500
    :cond_2a
    if-eqz v6, :cond_2b

    .line 501
    .line 502
    invoke-virtual {v8, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    move-object v6, v5

    .line 506
    :cond_2b
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    :cond_2c
    :goto_14
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 510
    .line 511
    goto :goto_13

    .line 512
    :cond_2d
    if-ne v10, v0, :cond_2e

    .line 513
    .line 514
    goto :goto_12

    .line 515
    :cond_2e
    :goto_15
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 516
    .line 517
    .line 518
    move-result-object v6

    .line 519
    goto :goto_12

    .line 520
    :cond_2f
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 521
    .line 522
    goto :goto_11

    .line 523
    :cond_30
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    if-eqz v1, :cond_31

    .line 528
    .line 529
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 530
    .line 531
    if-eqz p0, :cond_31

    .line 532
    .line 533
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 534
    .line 535
    goto :goto_10

    .line 536
    :cond_31
    move-object p0, v5

    .line 537
    goto :goto_10

    .line 538
    :cond_32
    if-eqz v2, :cond_36

    .line 539
    .line 540
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 541
    .line 542
    .line 543
    move-result p0

    .line 544
    add-int/lit8 p0, p0, -0x1

    .line 545
    .line 546
    if-ltz p0, :cond_35

    .line 547
    .line 548
    :goto_16
    add-int/lit8 v1, p0, -0x1

    .line 549
    .line 550
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object p0

    .line 554
    check-cast p0, Lg1/f;

    .line 555
    .line 556
    invoke-interface {p0, p1}, Lg1/f;->O0(Landroid/view/KeyEvent;)Z

    .line 557
    .line 558
    .line 559
    move-result p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 560
    if-eqz p0, :cond_33

    .line 561
    .line 562
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 563
    .line 564
    .line 565
    return v0

    .line 566
    :cond_33
    if-gez v1, :cond_34

    .line 567
    .line 568
    goto :goto_17

    .line 569
    :cond_34
    move p0, v1

    .line 570
    goto :goto_16

    .line 571
    :cond_35
    :goto_17
    :try_start_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 572
    .line 573
    :cond_36
    iget-object p0, v7, LO0/i$c;->a:LO0/i$c;

    .line 574
    .line 575
    move-object v1, v5

    .line 576
    :goto_18
    if-eqz p0, :cond_3e

    .line 577
    .line 578
    instance-of v6, p0, Lg1/f;

    .line 579
    .line 580
    if-eqz v6, :cond_37

    .line 581
    .line 582
    check-cast p0, Lg1/f;

    .line 583
    .line 584
    invoke-interface {p0, p1}, Lg1/f;->O0(Landroid/view/KeyEvent;)Z

    .line 585
    .line 586
    .line 587
    move-result p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 588
    if-eqz p0, :cond_3d

    .line 589
    .line 590
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 591
    .line 592
    .line 593
    return v0

    .line 594
    :cond_37
    :try_start_5
    iget v6, p0, LO0/i$c;->c:I

    .line 595
    .line 596
    and-int/lit16 v6, v6, 0x2000

    .line 597
    .line 598
    if-eqz v6, :cond_3d

    .line 599
    .line 600
    instance-of v6, p0, Lo1/m;

    .line 601
    .line 602
    if-eqz v6, :cond_3d

    .line 603
    .line 604
    move-object v6, p0

    .line 605
    check-cast v6, Lo1/m;

    .line 606
    .line 607
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 608
    .line 609
    move v8, v3

    .line 610
    :goto_19
    if-eqz v6, :cond_3c

    .line 611
    .line 612
    iget v9, v6, LO0/i$c;->c:I

    .line 613
    .line 614
    and-int/lit16 v9, v9, 0x2000

    .line 615
    .line 616
    if-eqz v9, :cond_3b

    .line 617
    .line 618
    add-int/2addr v8, v0

    .line 619
    if-ne v8, v0, :cond_38

    .line 620
    .line 621
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 622
    .line 623
    move-object p0, v6

    .line 624
    goto :goto_1a

    .line 625
    :cond_38
    if-nez v1, :cond_39

    .line 626
    .line 627
    new-instance v1, LB0/c;

    .line 628
    .line 629
    new-array v9, v4, [LO0/i$c;

    .line 630
    .line 631
    invoke-direct {v1, v3, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    :cond_39
    if-eqz p0, :cond_3a

    .line 635
    .line 636
    invoke-virtual {v1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    move-object p0, v5

    .line 640
    :cond_3a
    invoke-virtual {v1, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 641
    .line 642
    .line 643
    :cond_3b
    :goto_1a
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 644
    .line 645
    goto :goto_19

    .line 646
    :cond_3c
    if-ne v8, v0, :cond_3d

    .line 647
    .line 648
    goto :goto_18

    .line 649
    :cond_3d
    invoke-static {v1}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 650
    .line 651
    .line 652
    move-result-object p0

    .line 653
    goto :goto_18

    .line 654
    :cond_3e
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object p0

    .line 658
    check-cast p0, Ljava/lang/Boolean;

    .line 659
    .line 660
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 661
    .line 662
    .line 663
    move-result p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 664
    if-eqz p0, :cond_3f

    .line 665
    .line 666
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 667
    .line 668
    .line 669
    return v0

    .line 670
    :cond_3f
    :try_start_6
    iget-object p0, v7, LO0/i$c;->a:LO0/i$c;

    .line 671
    .line 672
    move-object p2, v5

    .line 673
    :goto_1b
    if-eqz p0, :cond_47

    .line 674
    .line 675
    instance-of v1, p0, Lg1/f;

    .line 676
    .line 677
    if-eqz v1, :cond_40

    .line 678
    .line 679
    check-cast p0, Lg1/f;

    .line 680
    .line 681
    invoke-interface {p0, p1}, Lg1/f;->g1(Landroid/view/KeyEvent;)Z

    .line 682
    .line 683
    .line 684
    move-result p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 685
    if-eqz p0, :cond_46

    .line 686
    .line 687
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 688
    .line 689
    .line 690
    return v0

    .line 691
    :cond_40
    :try_start_7
    iget v1, p0, LO0/i$c;->c:I

    .line 692
    .line 693
    and-int/lit16 v1, v1, 0x2000

    .line 694
    .line 695
    if-eqz v1, :cond_46

    .line 696
    .line 697
    instance-of v1, p0, Lo1/m;

    .line 698
    .line 699
    if-eqz v1, :cond_46

    .line 700
    .line 701
    move-object v1, p0

    .line 702
    check-cast v1, Lo1/m;

    .line 703
    .line 704
    iget-object v1, v1, Lo1/m;->M:LO0/i$c;

    .line 705
    .line 706
    move v6, v3

    .line 707
    :goto_1c
    if-eqz v1, :cond_45

    .line 708
    .line 709
    iget v7, v1, LO0/i$c;->c:I

    .line 710
    .line 711
    and-int/lit16 v7, v7, 0x2000

    .line 712
    .line 713
    if-eqz v7, :cond_44

    .line 714
    .line 715
    add-int/2addr v6, v0

    .line 716
    if-ne v6, v0, :cond_41

    .line 717
    .line 718
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 719
    .line 720
    move-object p0, v1

    .line 721
    goto :goto_1d

    .line 722
    :cond_41
    if-nez p2, :cond_42

    .line 723
    .line 724
    new-instance p2, LB0/c;

    .line 725
    .line 726
    new-array v7, v4, [LO0/i$c;

    .line 727
    .line 728
    invoke-direct {p2, v3, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    :cond_42
    if-eqz p0, :cond_43

    .line 732
    .line 733
    invoke-virtual {p2, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 734
    .line 735
    .line 736
    move-object p0, v5

    .line 737
    :cond_43
    invoke-virtual {p2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    :cond_44
    :goto_1d
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 741
    .line 742
    goto :goto_1c

    .line 743
    :cond_45
    if-ne v6, v0, :cond_46

    .line 744
    .line 745
    goto :goto_1b

    .line 746
    :cond_46
    invoke-static {p2}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 747
    .line 748
    .line 749
    move-result-object p0

    .line 750
    goto :goto_1b

    .line 751
    :cond_47
    if-eqz v2, :cond_4a

    .line 752
    .line 753
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 754
    .line 755
    .line 756
    move-result p0

    .line 757
    move p2, v3

    .line 758
    :goto_1e
    if-ge p2, p0, :cond_49

    .line 759
    .line 760
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    check-cast v1, Lg1/f;

    .line 765
    .line 766
    invoke-interface {v1, p1}, Lg1/f;->g1(Landroid/view/KeyEvent;)Z

    .line 767
    .line 768
    .line 769
    move-result v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 770
    if-eqz v1, :cond_48

    .line 771
    .line 772
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 773
    .line 774
    .line 775
    return v0

    .line 776
    :cond_48
    add-int/2addr p2, v0

    .line 777
    goto :goto_1e

    .line 778
    :cond_49
    :try_start_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 779
    .line 780
    :cond_4a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 781
    .line 782
    :cond_4b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 783
    .line 784
    .line 785
    return v3

    .line 786
    :catchall_0
    move-exception p0

    .line 787
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 788
    .line 789
    .line 790
    throw p0
.end method

.method public final n()Z
    .locals 0

    .line 1
    iget-object p0, p0, LT0/s;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->K()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final o()Z
    .locals 11

    .line 1
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 2
    .line 3
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_5

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 11
    .line 12
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, "visitSubtreeIf called on an unattached node"

    .line 17
    .line 18
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    new-instance v0, LB0/c;

    .line 22
    .line 23
    const/16 v2, 0x10

    .line 24
    .line 25
    new-array v3, v2, [LO0/i$c;

    .line 26
    .line 27
    invoke-direct {v0, v1, v3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 31
    .line 32
    iget-object v3, p0, LO0/i$c;->f:LO0/i$c;

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v0, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget p0, v0, LB0/c;->c:I

    .line 44
    .line 45
    if-eqz p0, :cond_c

    .line 46
    .line 47
    add-int/lit8 p0, p0, -0x1

    .line 48
    .line 49
    invoke-virtual {v0, p0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LO0/i$c;

    .line 54
    .line 55
    iget v3, p0, LO0/i$c;->d:I

    .line 56
    .line 57
    and-int/lit16 v3, v3, 0x400

    .line 58
    .line 59
    if-eqz v3, :cond_b

    .line 60
    .line 61
    move-object v3, p0

    .line 62
    :goto_1
    if-eqz v3, :cond_b

    .line 63
    .line 64
    iget-boolean v4, v3, LO0/i$c;->H:Z

    .line 65
    .line 66
    if-eqz v4, :cond_b

    .line 67
    .line 68
    iget v4, v3, LO0/i$c;->c:I

    .line 69
    .line 70
    and-int/lit16 v4, v4, 0x400

    .line 71
    .line 72
    if-eqz v4, :cond_a

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    move-object v5, v3

    .line 76
    move-object v6, v4

    .line 77
    :goto_2
    if-eqz v5, :cond_a

    .line 78
    .line 79
    instance-of v7, v5, LT0/J;

    .line 80
    .line 81
    const/4 v8, 0x1

    .line 82
    if-eqz v7, :cond_3

    .line 83
    .line 84
    check-cast v5, LT0/J;

    .line 85
    .line 86
    iget-boolean v7, v5, LO0/i$c;->H:Z

    .line 87
    .line 88
    if-eqz v7, :cond_9

    .line 89
    .line 90
    invoke-virtual {v5}, LT0/J;->t2()LT0/y;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-boolean v5, v5, LT0/y;->a:Z

    .line 95
    .line 96
    if-eqz v5, :cond_9

    .line 97
    .line 98
    return v8

    .line 99
    :cond_3
    iget v7, v5, LO0/i$c;->c:I

    .line 100
    .line 101
    and-int/lit16 v7, v7, 0x400

    .line 102
    .line 103
    if-eqz v7, :cond_9

    .line 104
    .line 105
    instance-of v7, v5, Lo1/m;

    .line 106
    .line 107
    if-eqz v7, :cond_9

    .line 108
    .line 109
    move-object v7, v5

    .line 110
    check-cast v7, Lo1/m;

    .line 111
    .line 112
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 113
    .line 114
    move v9, v1

    .line 115
    :goto_3
    if-eqz v7, :cond_8

    .line 116
    .line 117
    iget v10, v7, LO0/i$c;->c:I

    .line 118
    .line 119
    and-int/lit16 v10, v10, 0x400

    .line 120
    .line 121
    if-eqz v10, :cond_7

    .line 122
    .line 123
    add-int/lit8 v9, v9, 0x1

    .line 124
    .line 125
    if-ne v9, v8, :cond_4

    .line 126
    .line 127
    move-object v5, v7

    .line 128
    goto :goto_4

    .line 129
    :cond_4
    if-nez v6, :cond_5

    .line 130
    .line 131
    new-instance v6, LB0/c;

    .line 132
    .line 133
    new-array v10, v2, [LO0/i$c;

    .line 134
    .line 135
    invoke-direct {v6, v1, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    if-eqz v5, :cond_6

    .line 139
    .line 140
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    move-object v5, v4

    .line 144
    :cond_6
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_7
    :goto_4
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    if-ne v9, v8, :cond_9

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_9
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    goto :goto_2

    .line 158
    :cond_a
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_b
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_c
    :goto_5
    return v1
.end method

.method public final p(I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, LT0/s;->r(IZZ)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    new-instance v1, LT0/s$d;

    .line 10
    .line 11
    invoke-direct {v1, p1}, LT0/s$d;-><init>(I)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p0, p1, v2, v1}, LT0/s;->b(ILU0/d;Loi/l;)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :cond_1
    if-nez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, LT0/s;->z()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return v0
.end method

.method public final q()LU0/d;
    .locals 0

    .line 1
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 2
    .line 3
    invoke-static {p0}, LT0/L;->a(LT0/J;)LT0/J;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, LT0/L;->b(LT0/J;)LU0/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final r(IZZ)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_2

    .line 3
    .line 4
    iget-object v1, p0, LT0/s;->c:LT0/J;

    .line 5
    .line 6
    invoke-static {v1, p1}, LT0/K;->b(LT0/J;I)LT0/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v1, LT0/s$a;->a:[I

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    aget p1, v1, p1

    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    if-eq p1, v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    if-ne p1, v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, p2}, LT0/s;->y(Z)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p0, Lai/n;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {p0, p2}, LT0/s;->y(Z)Z

    .line 42
    .line 43
    .line 44
    :goto_0
    if-eqz v0, :cond_3

    .line 45
    .line 46
    if-eqz p3, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, LT0/s;->z()V

    .line 49
    .line 50
    .line 51
    :cond_3
    return v0
.end method

.method public final s(LT0/J;)V
    .locals 4

    .line 1
    iget-object v0, p0, LT0/s;->h:LT0/J;

    .line 2
    .line 3
    iput-object p1, p0, LT0/s;->h:LT0/J;

    .line 4
    .line 5
    iget-object p0, p0, LT0/s;->g:LF/H;

    .line 6
    .line 7
    iget-object v1, p0, LF/P;->a:[Ljava/lang/Object;

    .line 8
    .line 9
    iget p0, p0, LF/P;->b:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, p0, :cond_0

    .line 13
    .line 14
    aget-object v3, v1, v2

    .line 15
    .line 16
    check-cast v3, LT0/n;

    .line 17
    .line 18
    invoke-interface {v3, v0, p1}, LT0/n;->a(LT0/I;LT0/J;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    iget-object v0, p0, LT0/s;->c:LT0/J;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LT0/K;->a(LT0/J;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p0, v1}, LT0/s;->s(LT0/J;)V

    .line 19
    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object p0, LT0/H;->Active:LT0/H;

    .line 24
    .line 25
    sget-object v1, LT0/H;->Inactive:LT0/H;

    .line 26
    .line 27
    invoke-virtual {v0, p0, v1}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final u()LF/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF/H<",
            "LT0/n;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LT0/s;->g:LF/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final v(LT0/j;)V
    .locals 1

    .line 1
    iget-object p0, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    iget-object v0, p0, LT0/m;->d:LF/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LT0/m;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final w(Lf1/a;)Z
    .locals 13

    .line 1
    iget-object v0, p0, LT0/s;->d:LT0/m;

    .line 2
    .line 3
    iget-boolean v0, v0, LT0/m;->e:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string p0, "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated."

    .line 9
    .line 10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v0, 0x1

    .line 21
    const/16 v2, 0x10

    .line 22
    .line 23
    const-string v3, "visitAncestors called on an unattached node"

    .line 24
    .line 25
    const/high16 v4, 0x200000

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz p0, :cond_d

    .line 29
    .line 30
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 31
    .line 32
    iget-boolean v6, v6, LO0/i$c;->H:Z

    .line 33
    .line 34
    if-nez v6, :cond_1

    .line 35
    .line 36
    invoke-static {v3}, Ll1/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v6, p0, LO0/i$c;->a:LO0/i$c;

    .line 40
    .line 41
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_0
    if-eqz p0, :cond_c

    .line 46
    .line 47
    iget-object v7, p0, Lo1/E;->i0:Lo1/b0;

    .line 48
    .line 49
    iget-object v7, v7, Lo1/b0;->f:LO0/i$c;

    .line 50
    .line 51
    iget v7, v7, LO0/i$c;->d:I

    .line 52
    .line 53
    and-int/2addr v7, v4

    .line 54
    if-eqz v7, :cond_a

    .line 55
    .line 56
    :goto_1
    if-eqz v6, :cond_a

    .line 57
    .line 58
    iget v7, v6, LO0/i$c;->c:I

    .line 59
    .line 60
    and-int/2addr v7, v4

    .line 61
    if-eqz v7, :cond_9

    .line 62
    .line 63
    move-object v8, v5

    .line 64
    move-object v7, v6

    .line 65
    :goto_2
    if-eqz v7, :cond_9

    .line 66
    .line 67
    instance-of v9, v7, Lf1/d;

    .line 68
    .line 69
    if-eqz v9, :cond_2

    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_2
    iget v9, v7, LO0/i$c;->c:I

    .line 73
    .line 74
    and-int/2addr v9, v4

    .line 75
    if-eqz v9, :cond_8

    .line 76
    .line 77
    instance-of v9, v7, Lo1/m;

    .line 78
    .line 79
    if-eqz v9, :cond_8

    .line 80
    .line 81
    move-object v9, v7

    .line 82
    check-cast v9, Lo1/m;

    .line 83
    .line 84
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 85
    .line 86
    move v10, v1

    .line 87
    :goto_3
    if-eqz v9, :cond_7

    .line 88
    .line 89
    iget v11, v9, LO0/i$c;->c:I

    .line 90
    .line 91
    and-int/2addr v11, v4

    .line 92
    if-eqz v11, :cond_6

    .line 93
    .line 94
    add-int/lit8 v10, v10, 0x1

    .line 95
    .line 96
    if-ne v10, v0, :cond_3

    .line 97
    .line 98
    move-object v7, v9

    .line 99
    goto :goto_4

    .line 100
    :cond_3
    if-nez v8, :cond_4

    .line 101
    .line 102
    new-instance v8, LB0/c;

    .line 103
    .line 104
    new-array v11, v2, [LO0/i$c;

    .line 105
    .line 106
    invoke-direct {v8, v1, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    if-eqz v7, :cond_5

    .line 110
    .line 111
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v7, v5

    .line 115
    :cond_5
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    :goto_4
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_7
    if-ne v10, v0, :cond_8

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_8
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    goto :goto_2

    .line 129
    :cond_9
    iget-object v6, v6, LO0/i$c;->e:LO0/i$c;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_a
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_b

    .line 137
    .line 138
    iget-object v6, p0, Lo1/E;->i0:Lo1/b0;

    .line 139
    .line 140
    if-eqz v6, :cond_b

    .line 141
    .line 142
    iget-object v6, v6, Lo1/b0;->e:Lo1/I0;

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_b
    move-object v6, v5

    .line 146
    goto :goto_0

    .line 147
    :cond_c
    move-object v7, v5

    .line 148
    :goto_5
    check-cast v7, Lf1/d;

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_d
    move-object v7, v5

    .line 152
    :goto_6
    if-eqz v7, :cond_20

    .line 153
    .line 154
    invoke-interface {v7}, Lo1/j;->g()LO0/i$c;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 159
    .line 160
    if-nez p0, :cond_e

    .line 161
    .line 162
    invoke-static {v3}, Ll1/a;->b(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_e
    invoke-interface {v7}, Lo1/j;->g()LO0/i$c;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 170
    .line 171
    invoke-static {v7}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    move-object v6, v5

    .line 176
    :goto_7
    if-eqz v3, :cond_1a

    .line 177
    .line 178
    iget-object v8, v3, Lo1/E;->i0:Lo1/b0;

    .line 179
    .line 180
    iget-object v8, v8, Lo1/b0;->f:LO0/i$c;

    .line 181
    .line 182
    iget v8, v8, LO0/i$c;->d:I

    .line 183
    .line 184
    and-int/2addr v8, v4

    .line 185
    if-eqz v8, :cond_18

    .line 186
    .line 187
    :goto_8
    if-eqz p0, :cond_18

    .line 188
    .line 189
    iget v8, p0, LO0/i$c;->c:I

    .line 190
    .line 191
    and-int/2addr v8, v4

    .line 192
    if-eqz v8, :cond_17

    .line 193
    .line 194
    move-object v8, p0

    .line 195
    move-object v9, v5

    .line 196
    :goto_9
    if-eqz v8, :cond_17

    .line 197
    .line 198
    instance-of v10, v8, Lf1/d;

    .line 199
    .line 200
    if-eqz v10, :cond_10

    .line 201
    .line 202
    if-nez v6, :cond_f

    .line 203
    .line 204
    new-instance v6, Ljava/util/ArrayList;

    .line 205
    .line 206
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 207
    .line 208
    .line 209
    :cond_f
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    goto :goto_c

    .line 213
    :cond_10
    iget v10, v8, LO0/i$c;->c:I

    .line 214
    .line 215
    and-int/2addr v10, v4

    .line 216
    if-eqz v10, :cond_16

    .line 217
    .line 218
    instance-of v10, v8, Lo1/m;

    .line 219
    .line 220
    if-eqz v10, :cond_16

    .line 221
    .line 222
    move-object v10, v8

    .line 223
    check-cast v10, Lo1/m;

    .line 224
    .line 225
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 226
    .line 227
    move v11, v1

    .line 228
    :goto_a
    if-eqz v10, :cond_15

    .line 229
    .line 230
    iget v12, v10, LO0/i$c;->c:I

    .line 231
    .line 232
    and-int/2addr v12, v4

    .line 233
    if-eqz v12, :cond_14

    .line 234
    .line 235
    add-int/lit8 v11, v11, 0x1

    .line 236
    .line 237
    if-ne v11, v0, :cond_11

    .line 238
    .line 239
    move-object v8, v10

    .line 240
    goto :goto_b

    .line 241
    :cond_11
    if-nez v9, :cond_12

    .line 242
    .line 243
    new-instance v9, LB0/c;

    .line 244
    .line 245
    new-array v12, v2, [LO0/i$c;

    .line 246
    .line 247
    invoke-direct {v9, v1, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_12
    if-eqz v8, :cond_13

    .line 251
    .line 252
    invoke-virtual {v9, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    move-object v8, v5

    .line 256
    :cond_13
    invoke-virtual {v9, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_14
    :goto_b
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 260
    .line 261
    goto :goto_a

    .line 262
    :cond_15
    if-ne v11, v0, :cond_16

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_16
    :goto_c
    invoke-static {v9}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    goto :goto_9

    .line 270
    :cond_17
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 271
    .line 272
    goto :goto_8

    .line 273
    :cond_18
    invoke-virtual {v3}, Lo1/E;->H()Lo1/E;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    if-eqz v3, :cond_19

    .line 278
    .line 279
    iget-object p0, v3, Lo1/E;->i0:Lo1/b0;

    .line 280
    .line 281
    if-eqz p0, :cond_19

    .line 282
    .line 283
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 284
    .line 285
    goto :goto_7

    .line 286
    :cond_19
    move-object p0, v5

    .line 287
    goto :goto_7

    .line 288
    :cond_1a
    if-eqz v6, :cond_1c

    .line 289
    .line 290
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 291
    .line 292
    .line 293
    move-result p0

    .line 294
    add-int/lit8 p0, p0, -0x1

    .line 295
    .line 296
    if-ltz p0, :cond_1c

    .line 297
    .line 298
    :goto_d
    add-int/lit8 v2, p0, -0x1

    .line 299
    .line 300
    invoke-interface {v6, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    check-cast p0, Lf1/d;

    .line 305
    .line 306
    sget-object v3, Li1/p;->Initial:Li1/p;

    .line 307
    .line 308
    invoke-interface {p0, p1, v3}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 309
    .line 310
    .line 311
    if-gez v2, :cond_1b

    .line 312
    .line 313
    goto :goto_e

    .line 314
    :cond_1b
    move p0, v2

    .line 315
    goto :goto_d

    .line 316
    :cond_1c
    :goto_e
    sget-object p0, Li1/p;->Initial:Li1/p;

    .line 317
    .line 318
    invoke-interface {v7, p1, p0}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 319
    .line 320
    .line 321
    sget-object p0, Li1/p;->Main:Li1/p;

    .line 322
    .line 323
    invoke-interface {v7, p1, p0}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 324
    .line 325
    .line 326
    if-eqz v6, :cond_1d

    .line 327
    .line 328
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 329
    .line 330
    .line 331
    move-result p0

    .line 332
    move v2, v1

    .line 333
    :goto_f
    if-ge v2, p0, :cond_1d

    .line 334
    .line 335
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    check-cast v3, Lf1/d;

    .line 340
    .line 341
    sget-object v4, Li1/p;->Main:Li1/p;

    .line 342
    .line 343
    invoke-interface {v3, p1, v4}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 344
    .line 345
    .line 346
    add-int/lit8 v2, v2, 0x1

    .line 347
    .line 348
    goto :goto_f

    .line 349
    :cond_1d
    if-eqz v6, :cond_1f

    .line 350
    .line 351
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 352
    .line 353
    .line 354
    move-result p0

    .line 355
    add-int/lit8 p0, p0, -0x1

    .line 356
    .line 357
    if-ltz p0, :cond_1f

    .line 358
    .line 359
    :goto_10
    add-int/lit8 v2, p0, -0x1

    .line 360
    .line 361
    invoke-interface {v6, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object p0

    .line 365
    check-cast p0, Lf1/d;

    .line 366
    .line 367
    sget-object v3, Li1/p;->Final:Li1/p;

    .line 368
    .line 369
    invoke-interface {p0, p1, v3}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 370
    .line 371
    .line 372
    if-gez v2, :cond_1e

    .line 373
    .line 374
    goto :goto_11

    .line 375
    :cond_1e
    move p0, v2

    .line 376
    goto :goto_10

    .line 377
    :cond_1f
    :goto_11
    sget-object p0, Li1/p;->Final:Li1/p;

    .line 378
    .line 379
    invoke-interface {v7, p1, p0}, Lf1/d;->V0(Lf1/a;Li1/p;)V

    .line 380
    .line 381
    .line 382
    :cond_20
    iget-object p0, p1, Lf1/a;->a:Ljava/util/ArrayList;

    .line 383
    .line 384
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 385
    .line 386
    .line 387
    move-result p1

    .line 388
    move v2, v1

    .line 389
    :goto_12
    if-ge v2, p1, :cond_22

    .line 390
    .line 391
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    check-cast v3, Lf1/c;

    .line 396
    .line 397
    iget-boolean v3, v3, Lf1/c;->i:Z

    .line 398
    .line 399
    if-eqz v3, :cond_21

    .line 400
    .line 401
    return v0

    .line 402
    :cond_21
    add-int/lit8 v2, v2, 0x1

    .line 403
    .line 404
    goto :goto_12

    .line 405
    :cond_22
    return v1
.end method

.method public final x(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-virtual {p0, v1, p1, v0}, LT0/s;->r(IZZ)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final y(Z)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, LT0/s;->f()LT0/J;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v1}, LT0/s;->s(LT0/J;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_c

    .line 19
    .line 20
    sget-object p0, LT0/H;->Active:LT0/H;

    .line 21
    .line 22
    sget-object v2, LT0/H;->Inactive:LT0/H;

    .line 23
    .line 24
    invoke-virtual {p1, p0, v2}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p1, LO0/i$c;->a:LO0/i$c;

    .line 28
    .line 29
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 30
    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    const-string p0, "visitAncestors called on an unattached node"

    .line 34
    .line 35
    invoke-static {p0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object p0, p1, LO0/i$c;->a:LO0/i$c;

    .line 39
    .line 40
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 41
    .line 42
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :goto_0
    if-eqz p1, :cond_c

    .line 47
    .line 48
    iget-object v2, p1, Lo1/E;->i0:Lo1/b0;

    .line 49
    .line 50
    iget-object v2, v2, Lo1/b0;->f:LO0/i$c;

    .line 51
    .line 52
    iget v2, v2, LO0/i$c;->d:I

    .line 53
    .line 54
    and-int/lit16 v2, v2, 0x400

    .line 55
    .line 56
    if-eqz v2, :cond_a

    .line 57
    .line 58
    :goto_1
    if-eqz p0, :cond_a

    .line 59
    .line 60
    iget v2, p0, LO0/i$c;->c:I

    .line 61
    .line 62
    and-int/lit16 v2, v2, 0x400

    .line 63
    .line 64
    if-eqz v2, :cond_9

    .line 65
    .line 66
    move-object v2, p0

    .line 67
    move-object v3, v1

    .line 68
    :goto_2
    if-eqz v2, :cond_9

    .line 69
    .line 70
    instance-of v4, v2, LT0/J;

    .line 71
    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    check-cast v2, LT0/J;

    .line 75
    .line 76
    sget-object v4, LT0/H;->ActiveParent:LT0/H;

    .line 77
    .line 78
    sget-object v5, LT0/H;->Inactive:LT0/H;

    .line 79
    .line 80
    invoke-virtual {v2, v4, v5}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 81
    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_2
    iget v4, v2, LO0/i$c;->c:I

    .line 85
    .line 86
    and-int/lit16 v4, v4, 0x400

    .line 87
    .line 88
    if-eqz v4, :cond_8

    .line 89
    .line 90
    instance-of v4, v2, Lo1/m;

    .line 91
    .line 92
    if-eqz v4, :cond_8

    .line 93
    .line 94
    move-object v4, v2

    .line 95
    check-cast v4, Lo1/m;

    .line 96
    .line 97
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    move v6, v5

    .line 101
    :goto_3
    if-eqz v4, :cond_7

    .line 102
    .line 103
    iget v7, v4, LO0/i$c;->c:I

    .line 104
    .line 105
    and-int/lit16 v7, v7, 0x400

    .line 106
    .line 107
    if-eqz v7, :cond_6

    .line 108
    .line 109
    add-int/lit8 v6, v6, 0x1

    .line 110
    .line 111
    if-ne v6, v0, :cond_3

    .line 112
    .line 113
    move-object v2, v4

    .line 114
    goto :goto_4

    .line 115
    :cond_3
    if-nez v3, :cond_4

    .line 116
    .line 117
    new-instance v3, LB0/c;

    .line 118
    .line 119
    const/16 v7, 0x10

    .line 120
    .line 121
    new-array v7, v7, [LO0/i$c;

    .line 122
    .line 123
    invoke-direct {v3, v5, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    if-eqz v2, :cond_5

    .line 127
    .line 128
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    move-object v2, v1

    .line 132
    :cond_5
    invoke-virtual {v3, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    :goto_4
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_7
    if-ne v6, v0, :cond_8

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_8
    :goto_5
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    goto :goto_2

    .line 146
    :cond_9
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_a
    invoke-virtual {p1}, Lo1/E;->H()Lo1/E;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    if-eqz p1, :cond_b

    .line 154
    .line 155
    iget-object p0, p1, Lo1/E;->i0:Lo1/b0;

    .line 156
    .line 157
    if-eqz p0, :cond_b

    .line 158
    .line 159
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_b
    move-object p0, v1

    .line 163
    goto :goto_0

    .line 164
    :cond_c
    :goto_6
    return v0
.end method

.method public final z()V
    .locals 1

    .line 1
    iget-object p0, p0, LT0/s;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->clearFocus()V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void

    .line 35
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->clearFocus()V

    .line 36
    .line 37
    .line 38
    return-void
.end method
