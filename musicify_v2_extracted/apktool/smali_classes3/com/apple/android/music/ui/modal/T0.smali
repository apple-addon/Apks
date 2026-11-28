.class public final Lcom/apple/android/music/ui/modal/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LT0/A;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lp1/a1;


# direct methods
.method public constructor <init>(Loi/a;Lz0/t0;Loi/l;LT0/A;Ljava/lang/String;LI/c;Lp1/a1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "LT0/A;",
            "Ljava/lang/String;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Lp1/a1;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/T0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/T0;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/T0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/T0;->d:LT0/A;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/T0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/ui/modal/T0;->f:LI/c;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/ui/modal/T0;->g:Lp1/a1;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v8, p2

    .line 8
    .line 9
    check-cast v8, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$AppleAlertDialog"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v2, v3

    .line 38
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 39
    .line 40
    const/16 v3, 0x12

    .line 41
    .line 42
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :cond_3
    :goto_1
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 57
    .line 58
    sget-object v3, LO0/c$a;->n:LO0/e$a;

    .line 59
    .line 60
    invoke-interface {v1, v2, v3}, LS/A;->b(LO0/i;LO0/e$a;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    sget v11, Lcom/apple/android/music/ui/modal/X0;->f:F

    .line 65
    .line 66
    sget v13, Lcom/apple/android/music/ui/modal/X0;->e:F

    .line 67
    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v14, 0x5

    .line 70
    const/4 v10, 0x0

    .line 71
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v8}, Lz0/n;->m()J

    .line 83
    .line 84
    .line 85
    move-result-wide v6

    .line 86
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 99
    .line 100
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 104
    .line 105
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    if-eqz v10, :cond_d

    .line 110
    .line 111
    invoke-interface {v8}, Lz0/n;->G()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_4

    .line 119
    .line 120
    invoke-interface {v8, v9}, Lz0/n;->H(Loi/a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    invoke-interface {v8}, Lz0/n;->r()V

    .line 125
    .line 126
    .line 127
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 128
    .line 129
    invoke-static {v4, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 133
    .line 134
    invoke-static {v7, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 142
    .line 143
    invoke-static {v8, v4, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 144
    .line 145
    .line 146
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 147
    .line 148
    invoke-static {v8, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 149
    .line 150
    .line 151
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 152
    .line 153
    invoke-static {v3, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/T0;->b:Lz0/t0;

    .line 157
    .line 158
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    check-cast v4, Ljava/lang/String;

    .line 163
    .line 164
    const v6, 0x46a2f003

    .line 165
    .line 166
    .line 167
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    iget-object v7, v0, Lcom/apple/android/music/ui/modal/T0;->c:Loi/l;

    .line 175
    .line 176
    invoke-interface {v8, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    or-int/2addr v6, v9

    .line 181
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 186
    .line 187
    if-nez v6, :cond_5

    .line 188
    .line 189
    if-ne v9, v10, :cond_6

    .line 190
    .line 191
    :cond_5
    new-instance v9, LQ5/c;

    .line 192
    .line 193
    const/4 v6, 0x4

    .line 194
    invoke-direct {v9, v7, v6, v3}, LQ5/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_6
    check-cast v9, Loi/l;

    .line 201
    .line 202
    invoke-interface {v8}, Lz0/n;->J()V

    .line 203
    .line 204
    .line 205
    const/4 v6, 0x1

    .line 206
    int-to-float v6, v6

    .line 207
    invoke-static {v2, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    const/4 v7, 0x0

    .line 212
    invoke-static {v6, v7}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    iget-object v7, v0, Lcom/apple/android/music/ui/modal/T0;->d:LT0/A;

    .line 217
    .line 218
    invoke-static {v6, v7}, LT0/D;->a(LO0/i;LT0/A;)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    const-string v11, "pin_input"

    .line 223
    .line 224
    invoke-static {v6, v11, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    const v11, 0x46a339c7

    .line 229
    .line 230
    .line 231
    invoke-interface {v8, v11}, Lz0/n;->P(I)V

    .line 232
    .line 233
    .line 234
    iget-object v11, v0, Lcom/apple/android/music/ui/modal/T0;->e:Ljava/lang/String;

    .line 235
    .line 236
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v12

    .line 240
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    if-nez v12, :cond_7

    .line 245
    .line 246
    if-ne v13, v10, :cond_8

    .line 247
    .line 248
    :cond_7
    new-instance v13, LBa/W;

    .line 249
    .line 250
    const/16 v12, 0x8

    .line 251
    .line 252
    invoke-direct {v13, v11, v12}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 253
    .line 254
    .line 255
    invoke-interface {v8, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_8
    check-cast v13, Loi/l;

    .line 259
    .line 260
    invoke-interface {v8}, Lz0/n;->J()V

    .line 261
    .line 262
    .line 263
    invoke-static {v6, v5, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    move-object v11, v7

    .line 268
    new-instance v7, Lb0/T0;

    .line 269
    .line 270
    const/4 v12, 0x3

    .line 271
    const/16 v13, 0x79

    .line 272
    .line 273
    invoke-direct {v7, v5, v12, v5, v13}, Lb0/T0;-><init>(IIII)V

    .line 274
    .line 275
    .line 276
    const/16 v19, 0x0

    .line 277
    .line 278
    const v20, 0xffb8

    .line 279
    .line 280
    .line 281
    move v12, v5

    .line 282
    const/4 v5, 0x0

    .line 283
    move-object v13, v2

    .line 284
    move-object v2, v4

    .line 285
    move-object v4, v6

    .line 286
    const/4 v6, 0x0

    .line 287
    move-object/from16 v17, v8

    .line 288
    .line 289
    const/4 v8, 0x0

    .line 290
    move-object v14, v3

    .line 291
    move-object v3, v9

    .line 292
    const/4 v9, 0x0

    .line 293
    move-object v15, v10

    .line 294
    const/4 v10, 0x0

    .line 295
    move-object/from16 v16, v11

    .line 296
    .line 297
    const/4 v11, 0x0

    .line 298
    move/from16 v18, v12

    .line 299
    .line 300
    const/4 v12, 0x0

    .line 301
    move-object/from16 v21, v13

    .line 302
    .line 303
    const/4 v13, 0x0

    .line 304
    move-object/from16 v22, v14

    .line 305
    .line 306
    const/4 v14, 0x0

    .line 307
    move-object/from16 v23, v15

    .line 308
    .line 309
    const/4 v15, 0x0

    .line 310
    move-object/from16 v24, v16

    .line 311
    .line 312
    const/16 v16, 0x0

    .line 313
    .line 314
    move/from16 v25, v18

    .line 315
    .line 316
    const/16 v18, 0x0

    .line 317
    .line 318
    move-object/from16 p1, v1

    .line 319
    .line 320
    move-object/from16 v1, v23

    .line 321
    .line 322
    move-object/from16 v26, v24

    .line 323
    .line 324
    invoke-static/range {v2 .. v20}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v8, v17

    .line 328
    .line 329
    invoke-interface/range {v22 .. v22}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, Ljava/lang/String;

    .line 334
    .line 335
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    const v3, 0x46a3b799

    .line 340
    .line 341
    .line 342
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 343
    .line 344
    .line 345
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/T0;->f:LI/c;

    .line 346
    .line 347
    invoke-interface {v8, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    if-nez v4, :cond_9

    .line 356
    .line 357
    if-ne v5, v1, :cond_a

    .line 358
    .line 359
    :cond_9
    new-instance v5, LBa/X;

    .line 360
    .line 361
    const/16 v4, 0x8

    .line 362
    .line 363
    invoke-direct {v5, v3, v4}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 364
    .line 365
    .line 366
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :cond_a
    check-cast v5, Loi/l;

    .line 370
    .line 371
    invoke-interface {v8}, Lz0/n;->J()V

    .line 372
    .line 373
    .line 374
    move-object/from16 v13, v21

    .line 375
    .line 376
    invoke-static {v13, v5}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 377
    .line 378
    .line 379
    move-result-object v14

    .line 380
    const v3, 0x46a3cd49

    .line 381
    .line 382
    .line 383
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 384
    .line 385
    .line 386
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/T0;->g:Lp1/a1;

    .line 387
    .line 388
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    if-nez v4, :cond_b

    .line 397
    .line 398
    if-ne v5, v1, :cond_c

    .line 399
    .line 400
    :cond_b
    new-instance v5, LCk/E;

    .line 401
    .line 402
    const/4 v1, 0x4

    .line 403
    move-object/from16 v11, v26

    .line 404
    .line 405
    invoke-direct {v5, v11, v1, v3}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    :cond_c
    move-object/from16 v18, v5

    .line 412
    .line 413
    check-cast v18, Loi/a;

    .line 414
    .line 415
    invoke-interface {v8}, Lz0/n;->J()V

    .line 416
    .line 417
    .line 418
    const/16 v16, 0x0

    .line 419
    .line 420
    const/16 v19, 0xf

    .line 421
    .line 422
    const/4 v15, 0x0

    .line 423
    const/16 v17, 0x0

    .line 424
    .line 425
    invoke-static/range {v14 .. v19}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    const/4 v12, 0x0

    .line 430
    invoke-static {v1, v8, v2, v12}, Lcom/apple/android/music/ui/modal/X0;->b(LO0/i;Lz0/n;II)V

    .line 431
    .line 432
    .line 433
    invoke-interface {v8}, Lz0/n;->u()V

    .line 434
    .line 435
    .line 436
    sget-object v1, LO0/c$a;->o:LO0/e$a;

    .line 437
    .line 438
    move-object/from16 v2, p1

    .line 439
    .line 440
    invoke-interface {v2, v13, v1}, LS/A;->b(LO0/i;LO0/e$a;)LO0/i;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    const v1, 0x7f140295

    .line 445
    .line 446
    .line 447
    invoke-static {v8, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    const/4 v9, 0x0

    .line 452
    const/16 v10, 0x18

    .line 453
    .line 454
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/T0;->a:Loi/a;

    .line 455
    .line 456
    const-wide/16 v5, 0x0

    .line 457
    .line 458
    const/4 v7, 0x0

    .line 459
    invoke-static/range {v2 .. v10}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 460
    .line 461
    .line 462
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 463
    .line 464
    return-object v0

    .line 465
    :cond_d
    invoke-static {}, LNj/K;->g()V

    .line 466
    .line 467
    .line 468
    const/4 v0, 0x0

    .line 469
    throw v0
.end method
