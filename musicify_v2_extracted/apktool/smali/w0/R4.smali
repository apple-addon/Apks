.class public final Lw0/R4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw0/N4;

.field public final synthetic b:Lw0/N4;

.field public final synthetic c:Lw0/F1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw0/F1<",
            "Lw0/N4;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lw0/N4;Lw0/N4;Lw0/F1;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/N4;",
            "Lw0/N4;",
            "Lw0/F1<",
            "Lw0/N4;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/R4;->a:Lw0/N4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/R4;->b:Lw0/N4;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/R4;->c:Lw0/F1;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/R4;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Loi/p;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    and-int/lit8 v4, v3, 0x6

    .line 20
    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    invoke-interface {v2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, 0x2

    .line 32
    :goto_0
    or-int/2addr v3, v4

    .line 33
    :cond_1
    and-int/lit8 v4, v3, 0x13

    .line 34
    .line 35
    const/16 v5, 0x12

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    if-eq v4, v5, :cond_2

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v4, v6

    .line 43
    :goto_1
    and-int/lit8 v5, v3, 0x1

    .line 44
    .line 45
    invoke-interface {v2, v5, v4}, Lz0/n;->s(IZ)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_13

    .line 50
    .line 51
    iget-object v4, v0, Lw0/R4;->b:Lw0/N4;

    .line 52
    .line 53
    iget-object v5, v0, Lw0/R4;->a:Lw0/N4;

    .line 54
    .line 55
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    sget-object v4, Ly0/A;->FastEffects:Ly0/A;

    .line 60
    .line 61
    invoke-static {v4, v2}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    iget-object v7, v0, Lw0/R4;->c:Lw0/F1;

    .line 70
    .line 71
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    or-int/2addr v4, v8

    .line 76
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 81
    .line 82
    if-nez v4, :cond_3

    .line 83
    .line 84
    if-ne v8, v13, :cond_4

    .line 85
    .line 86
    :cond_3
    new-instance v8, Lc9/b;

    .line 87
    .line 88
    const/4 v4, 0x4

    .line 89
    invoke-direct {v8, v5, v4, v7}, Lc9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    move-object v11, v8

    .line 96
    check-cast v11, Loi/a;

    .line 97
    .line 98
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    const/high16 v14, 0x3f800000    # 1.0f

    .line 103
    .line 104
    if-ne v4, v13, :cond_6

    .line 105
    .line 106
    if-nez v9, :cond_5

    .line 107
    .line 108
    move v4, v14

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    const/4 v4, 0x0

    .line 111
    :goto_2
    invoke-static {v4}, LI/e;->a(F)LI/c;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-interface {v2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    move-object v8, v4

    .line 119
    check-cast v8, LI/c;

    .line 120
    .line 121
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-interface {v2, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    invoke-interface {v2, v9}, Lz0/n;->c(Z)Z

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    or-int/2addr v7, v12

    .line 134
    invoke-interface {v2, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    or-int/2addr v7, v12

    .line 139
    invoke-interface {v2, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v12

    .line 143
    or-int/2addr v7, v12

    .line 144
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    if-nez v7, :cond_7

    .line 149
    .line 150
    if-ne v12, v13, :cond_8

    .line 151
    .line 152
    :cond_7
    new-instance v7, Lw0/U4;

    .line 153
    .line 154
    const/4 v12, 0x0

    .line 155
    invoke-direct/range {v7 .. v12}, Lw0/U4;-><init>(LI/c;ZLI/E;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    move-object v12, v7

    .line 162
    :cond_8
    check-cast v12, Loi/p;

    .line 163
    .line 164
    invoke-static {v4, v12, v2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    iget-object v4, v8, LI/c;->c:LI/n;

    .line 168
    .line 169
    sget-object v7, Ly0/A;->FastSpatial:Ly0/A;

    .line 170
    .line 171
    invoke-static {v7, v2}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    if-ne v8, v13, :cond_a

    .line 180
    .line 181
    if-nez v9, :cond_9

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_9
    const v14, 0x3f4ccccd    # 0.8f

    .line 185
    .line 186
    .line 187
    :goto_3
    invoke-static {v14}, LI/e;->a(F)LI/c;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_a
    check-cast v8, LI/c;

    .line 195
    .line 196
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    invoke-interface {v2, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v11

    .line 204
    invoke-interface {v2, v9}, Lz0/n;->c(Z)Z

    .line 205
    .line 206
    .line 207
    move-result v12

    .line 208
    or-int/2addr v11, v12

    .line 209
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    or-int/2addr v11, v12

    .line 214
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v12

    .line 218
    const/4 v14, 0x0

    .line 219
    if-nez v11, :cond_b

    .line 220
    .line 221
    if-ne v12, v13, :cond_c

    .line 222
    .line 223
    :cond_b
    new-instance v12, Lw0/V4;

    .line 224
    .line 225
    invoke-direct {v12, v8, v9, v7, v14}, Lw0/V4;-><init>(LI/c;ZLI/E;Lkotlin/coroutines/Continuation;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v2, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :cond_c
    check-cast v12, Loi/p;

    .line 232
    .line 233
    invoke-static {v10, v12, v2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 234
    .line 235
    .line 236
    iget-object v7, v8, LI/c;->c:LI/n;

    .line 237
    .line 238
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 239
    .line 240
    iget-object v8, v7, LI/n;->b:Lz0/C0;

    .line 241
    .line 242
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    check-cast v8, Ljava/lang/Number;

    .line 247
    .line 248
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 249
    .line 250
    .line 251
    move-result v16

    .line 252
    iget-object v7, v7, LI/n;->b:Lz0/C0;

    .line 253
    .line 254
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    check-cast v7, Ljava/lang/Number;

    .line 259
    .line 260
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 261
    .line 262
    .line 263
    move-result v17

    .line 264
    iget-object v4, v4, LI/n;->b:Lz0/C0;

    .line 265
    .line 266
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    check-cast v4, Ljava/lang/Number;

    .line 271
    .line 272
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 273
    .line 274
    .line 275
    move-result v18

    .line 276
    const/16 v20, 0x0

    .line 277
    .line 278
    const v21, 0x1fff8

    .line 279
    .line 280
    .line 281
    const/16 v19, 0x0

    .line 282
    .line 283
    invoke-static/range {v15 .. v21}, LV0/L;->b(LO0/i;FFFFLV0/f0;I)LO0/i;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-interface {v2, v9}, Lz0/n;->c(Z)Z

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v8

    .line 295
    or-int/2addr v7, v8

    .line 296
    iget-object v0, v0, Lw0/R4;->d:Ljava/lang/String;

    .line 297
    .line 298
    invoke-interface {v2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    or-int/2addr v7, v8

    .line 303
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    if-nez v7, :cond_d

    .line 308
    .line 309
    if-ne v8, v13, :cond_e

    .line 310
    .line 311
    :cond_d
    new-instance v8, Lw0/Q4;

    .line 312
    .line 313
    invoke-direct {v8, v9, v0, v5}, Lw0/Q4;-><init>(ZLjava/lang/String;Lw0/N4;)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    :cond_e
    check-cast v8, Loi/l;

    .line 320
    .line 321
    invoke-static {v4, v6, v8}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 326
    .line 327
    invoke-static {v4, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-interface {v2}, Lz0/n;->K()I

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    invoke-interface {v2}, Lz0/n;->q()Lz0/J0;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    invoke-static {v0, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 344
    .line 345
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 349
    .line 350
    invoke-interface {v2}, Lz0/n;->k()Lz0/c;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    if-eqz v8, :cond_12

    .line 355
    .line 356
    invoke-interface {v2}, Lz0/n;->G()V

    .line 357
    .line 358
    .line 359
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 360
    .line 361
    .line 362
    move-result v8

    .line 363
    if-eqz v8, :cond_f

    .line 364
    .line 365
    invoke-interface {v2, v7}, Lz0/n;->H(Loi/a;)V

    .line 366
    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_f
    invoke-interface {v2}, Lz0/n;->r()V

    .line 370
    .line 371
    .line 372
    :goto_4
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 373
    .line 374
    invoke-static {v4, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 375
    .line 376
    .line 377
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 378
    .line 379
    invoke-static {v6, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 380
    .line 381
    .line 382
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 383
    .line 384
    invoke-interface {v2}, Lz0/n;->g()Z

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    if-nez v6, :cond_10

    .line 389
    .line 390
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v6

    .line 394
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v6

    .line 402
    if-nez v6, :cond_11

    .line 403
    .line 404
    :cond_10
    invoke-static {v5, v2, v5, v4}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 405
    .line 406
    .line 407
    :cond_11
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 408
    .line 409
    invoke-static {v0, v4, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 410
    .line 411
    .line 412
    and-int/lit8 v0, v3, 0xe

    .line 413
    .line 414
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    invoke-interface {v1, v2, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    invoke-interface {v2}, Lz0/n;->u()V

    .line 422
    .line 423
    .line 424
    goto :goto_5

    .line 425
    :cond_12
    invoke-static {}, LNj/K;->g()V

    .line 426
    .line 427
    .line 428
    throw v14

    .line 429
    :cond_13
    invoke-interface {v2}, Lz0/n;->I()V

    .line 430
    .line 431
    .line 432
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 433
    .line 434
    return-object v0
.end method
