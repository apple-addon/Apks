.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final d:Lz0/C0;

.field public final e:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->d:Lz0/C0;

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->e:Lz0/C0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final s1(Lz0/n;I)V
    .locals 46

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const v1, 0xfb01b84

    .line 6
    .line 7
    .line 8
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    const v2, -0x5b91de22

    .line 14
    .line 15
    .line 16
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 17
    .line 18
    .line 19
    and-int/lit8 v2, p2, 0xe

    .line 20
    .line 21
    const/4 v11, 0x6

    .line 22
    xor-int/lit8 v12, v2, 0x6

    .line 23
    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x4

    .line 26
    if-le v12, v14, :cond_0

    .line 27
    .line 28
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    :cond_0
    and-int/lit8 v2, p2, 0x6

    .line 35
    .line 36
    if-ne v2, v14, :cond_2

    .line 37
    .line 38
    :cond_1
    const/4 v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move v2, v13

    .line 41
    :goto_0
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    if-nez v2, :cond_3

    .line 49
    .line 50
    if-ne v3, v4, :cond_4

    .line 51
    .line 52
    :cond_3
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$b;

    .line 53
    .line 54
    invoke-direct {v3, v0, v5}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_4
    check-cast v3, Loi/p;

    .line 61
    .line 62
    invoke-interface {v8}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v3, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->d:Lz0/C0;

    .line 69
    .line 70
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;

    .line 75
    .line 76
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 77
    .line 78
    const/high16 v3, 0x3f800000    # 1.0f

    .line 79
    .line 80
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 85
    .line 86
    invoke-static {v7, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-interface {v8}, Lz0/n;->m()J

    .line 91
    .line 92
    .line 93
    move-result-wide v9

    .line 94
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    invoke-static {v6, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 107
    .line 108
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    move/from16 v16, v12

    .line 112
    .line 113
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 114
    .line 115
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 116
    .line 117
    .line 118
    move-result-object v17

    .line 119
    if-eqz v17, :cond_17

    .line 120
    .line 121
    invoke-interface {v8}, Lz0/n;->G()V

    .line 122
    .line 123
    .line 124
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 125
    .line 126
    .line 127
    move-result v17

    .line 128
    if-eqz v17, :cond_5

    .line 129
    .line 130
    invoke-interface {v8, v12}, Lz0/n;->H(Loi/a;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    invoke-interface {v8}, Lz0/n;->r()V

    .line 135
    .line 136
    .line 137
    :goto_1
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 138
    .line 139
    invoke-static {v7, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 143
    .line 144
    invoke-static {v10, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 152
    .line 153
    invoke-static {v8, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 154
    .line 155
    .line 156
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 157
    .line 158
    invoke-static {v8, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 159
    .line 160
    .line 161
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 162
    .line 163
    invoke-static {v6, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v8}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    const v5, 0x12eecacc

    .line 171
    .line 172
    .line 173
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 174
    .line 175
    .line 176
    if-eqz v1, :cond_15

    .line 177
    .line 178
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    move-object/from16 v20, v2

    .line 183
    .line 184
    const/4 v2, 0x0

    .line 185
    invoke-static {v5, v6, v2, v11}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    sget-object v21, LSb/v;->a:LSb/v;

    .line 190
    .line 191
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    const/16 v3, 0x186

    .line 195
    .line 196
    const/4 v11, 0x2

    .line 197
    invoke-static {v13, v2, v8, v3, v11}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-static {v5, v3}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    const v5, 0x7f0703c3

    .line 206
    .line 207
    .line 208
    invoke-static {v8, v5}, LE1/M;->f(Lz0/n;I)F

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    invoke-static {v3, v5, v2, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 217
    .line 218
    sget-object v11, LS/e;->e:LS/e$c;

    .line 219
    .line 220
    const/16 v2, 0x36

    .line 221
    .line 222
    invoke-static {v11, v5, v8, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-interface {v8}, Lz0/n;->m()J

    .line 227
    .line 228
    .line 229
    move-result-wide v24

    .line 230
    invoke-static/range {v24 .. v25}, Ljava/lang/Long;->hashCode(J)I

    .line 231
    .line 232
    .line 233
    move-result v5

    .line 234
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    invoke-static {v3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 243
    .line 244
    .line 245
    move-result-object v24

    .line 246
    if-eqz v24, :cond_14

    .line 247
    .line 248
    invoke-interface {v8}, Lz0/n;->G()V

    .line 249
    .line 250
    .line 251
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 252
    .line 253
    .line 254
    move-result v24

    .line 255
    if-eqz v24, :cond_6

    .line 256
    .line 257
    invoke-interface {v8, v12}, Lz0/n;->H(Loi/a;)V

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_6
    invoke-interface {v8}, Lz0/n;->r()V

    .line 262
    .line 263
    .line 264
    :goto_2
    invoke-static {v2, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 265
    .line 266
    .line 267
    invoke-static {v11, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 268
    .line 269
    .line 270
    invoke-static {v5, v8, v10, v8, v9}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 271
    .line 272
    .line 273
    invoke-static {v3, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 274
    .line 275
    .line 276
    const v2, 0x7f080492

    .line 277
    .line 278
    .line 279
    const/4 v11, 0x6

    .line 280
    invoke-static {v2, v8, v11}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    move-object v3, v6

    .line 285
    const/4 v6, 0x0

    .line 286
    move-object v5, v7

    .line 287
    const/4 v7, 0x0

    .line 288
    move-object/from16 v22, v1

    .line 289
    .line 290
    move-object v1, v2

    .line 291
    const/4 v2, 0x0

    .line 292
    move-object/from16 v24, v3

    .line 293
    .line 294
    const/4 v3, 0x0

    .line 295
    move-object/from16 v25, v4

    .line 296
    .line 297
    const/4 v4, 0x0

    .line 298
    move-object/from16 v26, v5

    .line 299
    .line 300
    const/4 v5, 0x0

    .line 301
    move-object/from16 v27, v9

    .line 302
    .line 303
    const/16 v9, 0x38

    .line 304
    .line 305
    move-object/from16 v28, v10

    .line 306
    .line 307
    const/16 v10, 0x7c

    .line 308
    .line 309
    move-object/from16 v19, v12

    .line 310
    .line 311
    move-object/from16 v12, v20

    .line 312
    .line 313
    move-object/from16 v11, v22

    .line 314
    .line 315
    move-object/from16 v33, v24

    .line 316
    .line 317
    move-object/from16 v29, v25

    .line 318
    .line 319
    move-object/from16 v30, v26

    .line 320
    .line 321
    move-object/from16 v32, v27

    .line 322
    .line 323
    move-object/from16 v31, v28

    .line 324
    .line 325
    const/4 v13, 0x0

    .line 326
    move-object/from16 v20, v14

    .line 327
    .line 328
    const/high16 v14, 0x3f800000    # 1.0f

    .line 329
    .line 330
    invoke-static/range {v1 .. v10}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 331
    .line 332
    .line 333
    invoke-static {v12, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    const v2, 0x7f0701cf

    .line 338
    .line 339
    .line 340
    invoke-static {v8, v2}, LE1/M;->f(Lz0/n;I)F

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    const/4 v3, 0x1

    .line 345
    invoke-static {v1, v13, v2, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    iget-object v1, v11, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;->c:Ljava/lang/String;

    .line 350
    .line 351
    if-eqz v1, :cond_7

    .line 352
    .line 353
    iget-object v4, v11, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;->d:Ljava/lang/String;

    .line 354
    .line 355
    if-eqz v4, :cond_7

    .line 356
    .line 357
    iget-object v5, v11, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;->b:Ljava/lang/String;

    .line 358
    .line 359
    if-eqz v5, :cond_7

    .line 360
    .line 361
    const v6, 0x7f140b1f

    .line 362
    .line 363
    .line 364
    filled-new-array {v1, v4, v5}, [Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v0, v6, v1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    goto :goto_3

    .line 376
    :cond_7
    const v1, 0x7f140b20

    .line 377
    .line 378
    .line 379
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    :goto_3
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 387
    .line 388
    invoke-interface {v8, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    check-cast v4, Lbc/g;

    .line 393
    .line 394
    iget-object v4, v4, Lbc/g;->h:Lg8/a;

    .line 395
    .line 396
    invoke-virtual {v4, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 401
    .line 402
    invoke-interface {v8, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    check-cast v5, Lbc/a;

    .line 407
    .line 408
    iget-wide v5, v5, Lbc/a;->z:J

    .line 409
    .line 410
    new-instance v13, LK1/h;

    .line 411
    .line 412
    const/4 v7, 0x3

    .line 413
    invoke-direct {v13, v7}, LK1/h;-><init>(I)V

    .line 414
    .line 415
    .line 416
    move-object/from16 v7, v20

    .line 417
    .line 418
    const/16 v20, 0x0

    .line 419
    .line 420
    const/16 v23, 0x0

    .line 421
    .line 422
    move/from16 v18, v3

    .line 423
    .line 424
    move-object/from16 v21, v4

    .line 425
    .line 426
    move-wide v3, v5

    .line 427
    const/4 v9, 0x0

    .line 428
    const-wide/16 v5, 0x0

    .line 429
    .line 430
    move-object v10, v7

    .line 431
    const/4 v7, 0x0

    .line 432
    const/4 v8, 0x0

    .line 433
    move/from16 v24, v9

    .line 434
    .line 435
    const/4 v9, 0x0

    .line 436
    move-object/from16 v26, v10

    .line 437
    .line 438
    move-object/from16 v25, v11

    .line 439
    .line 440
    const-wide/16 v10, 0x0

    .line 441
    .line 442
    move-object/from16 v27, v12

    .line 443
    .line 444
    const/4 v12, 0x0

    .line 445
    move/from16 v28, v14

    .line 446
    .line 447
    move-object/from16 v34, v15

    .line 448
    .line 449
    const-wide/16 v14, 0x0

    .line 450
    .line 451
    move/from16 v35, v16

    .line 452
    .line 453
    const/16 v16, 0x0

    .line 454
    .line 455
    const/16 v36, 0x4

    .line 456
    .line 457
    const/16 v17, 0x0

    .line 458
    .line 459
    move/from16 v37, v18

    .line 460
    .line 461
    const/16 v18, 0x0

    .line 462
    .line 463
    move-object/from16 v38, v19

    .line 464
    .line 465
    const/16 v19, 0x0

    .line 466
    .line 467
    move/from16 v39, v24

    .line 468
    .line 469
    const/16 v24, 0x0

    .line 470
    .line 471
    move-object/from16 v40, v25

    .line 472
    .line 473
    const v25, 0x1fbf8

    .line 474
    .line 475
    .line 476
    move-object/from16 v22, p1

    .line 477
    .line 478
    move-object/from16 v44, v26

    .line 479
    .line 480
    move-object/from16 v0, v27

    .line 481
    .line 482
    move-object/from16 v45, v34

    .line 483
    .line 484
    move/from16 v41, v35

    .line 485
    .line 486
    move-object/from16 v43, v38

    .line 487
    .line 488
    move-object/from16 v42, v40

    .line 489
    .line 490
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 491
    .line 492
    .line 493
    move-object/from16 v8, v22

    .line 494
    .line 495
    const/high16 v14, 0x3f800000    # 1.0f

    .line 496
    .line 497
    invoke-static {v0, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    sget-object v1, LS/e;->g:LS/e$h;

    .line 502
    .line 503
    sget-object v2, LO0/c$a;->j:LO0/e$b;

    .line 504
    .line 505
    const/4 v11, 0x6

    .line 506
    invoke-static {v1, v2, v8, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    invoke-interface {v8}, Lz0/n;->m()J

    .line 511
    .line 512
    .line 513
    move-result-wide v2

    .line 514
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 515
    .line 516
    .line 517
    move-result v2

    .line 518
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 527
    .line 528
    .line 529
    move-result-object v4

    .line 530
    if-eqz v4, :cond_13

    .line 531
    .line 532
    invoke-interface {v8}, Lz0/n;->G()V

    .line 533
    .line 534
    .line 535
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    if-eqz v4, :cond_8

    .line 540
    .line 541
    move-object/from16 v4, v43

    .line 542
    .line 543
    invoke-interface {v8, v4}, Lz0/n;->H(Loi/a;)V

    .line 544
    .line 545
    .line 546
    :goto_4
    move-object/from16 v7, v44

    .line 547
    .line 548
    goto :goto_5

    .line 549
    :cond_8
    invoke-interface {v8}, Lz0/n;->r()V

    .line 550
    .line 551
    .line 552
    goto :goto_4

    .line 553
    :goto_5
    invoke-static {v1, v7, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 554
    .line 555
    .line 556
    move-object/from16 v5, v30

    .line 557
    .line 558
    invoke-static {v3, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 559
    .line 560
    .line 561
    move-object/from16 v1, v31

    .line 562
    .line 563
    move-object/from16 v3, v32

    .line 564
    .line 565
    invoke-static {v2, v8, v1, v8, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 566
    .line 567
    .line 568
    move-object/from16 v1, v45

    .line 569
    .line 570
    invoke-static {v0, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 571
    .line 572
    .line 573
    const v0, 0x7f14027a

    .line 574
    .line 575
    .line 576
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    const v1, -0x576ef980

    .line 581
    .line 582
    .line 583
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 584
    .line 585
    .line 586
    move/from16 v1, v41

    .line 587
    .line 588
    const/4 v2, 0x4

    .line 589
    move-object/from16 v3, p0

    .line 590
    .line 591
    if-le v1, v2, :cond_9

    .line 592
    .line 593
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v4

    .line 597
    if-nez v4, :cond_a

    .line 598
    .line 599
    :cond_9
    and-int/lit8 v4, p2, 0x6

    .line 600
    .line 601
    if-ne v4, v2, :cond_b

    .line 602
    .line 603
    :cond_a
    const/4 v13, 0x1

    .line 604
    :goto_6
    move-object/from16 v11, v42

    .line 605
    .line 606
    goto :goto_7

    .line 607
    :cond_b
    const/4 v13, 0x0

    .line 608
    goto :goto_6

    .line 609
    :goto_7
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    or-int/2addr v4, v13

    .line 614
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    if-nez v4, :cond_c

    .line 619
    .line 620
    move-object/from16 v4, v29

    .line 621
    .line 622
    if-ne v5, v4, :cond_d

    .line 623
    .line 624
    goto :goto_8

    .line 625
    :cond_c
    move-object/from16 v4, v29

    .line 626
    .line 627
    :goto_8
    new-instance v5, Lb9/M;

    .line 628
    .line 629
    const/4 v6, 0x0

    .line 630
    invoke-direct {v5, v3, v6, v11}, Lb9/M;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 631
    .line 632
    .line 633
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 634
    .line 635
    .line 636
    :cond_d
    check-cast v5, Loi/a;

    .line 637
    .line 638
    invoke-interface {v8}, Lz0/n;->J()V

    .line 639
    .line 640
    .line 641
    const/4 v9, 0x0

    .line 642
    invoke-static {v0, v5, v8, v9}, Lb9/P;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 643
    .line 644
    .line 645
    const v0, 0x7f140279

    .line 646
    .line 647
    .line 648
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    const v5, -0x576edba1

    .line 653
    .line 654
    .line 655
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 656
    .line 657
    .line 658
    if-le v1, v2, :cond_e

    .line 659
    .line 660
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    if-nez v1, :cond_f

    .line 665
    .line 666
    :cond_e
    const/16 v22, 0x6

    .line 667
    .line 668
    and-int/lit8 v1, p2, 0x6

    .line 669
    .line 670
    if-ne v1, v2, :cond_10

    .line 671
    .line 672
    :cond_f
    const/4 v13, 0x1

    .line 673
    goto :goto_9

    .line 674
    :cond_10
    move v13, v9

    .line 675
    :goto_9
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    or-int/2addr v1, v13

    .line 680
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v2

    .line 684
    if-nez v1, :cond_11

    .line 685
    .line 686
    if-ne v2, v4, :cond_12

    .line 687
    .line 688
    :cond_11
    new-instance v2, Lb9/N;

    .line 689
    .line 690
    const/4 v1, 0x0

    .line 691
    invoke-direct {v2, v3, v1, v11}, Lb9/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 692
    .line 693
    .line 694
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    :cond_12
    check-cast v2, Loi/a;

    .line 698
    .line 699
    invoke-interface {v8}, Lz0/n;->J()V

    .line 700
    .line 701
    .line 702
    invoke-static {v0, v2, v8, v9}, Lb9/P;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 703
    .line 704
    .line 705
    invoke-interface {v8}, Lz0/n;->u()V

    .line 706
    .line 707
    .line 708
    invoke-interface {v8}, Lz0/n;->u()V

    .line 709
    .line 710
    .line 711
    :goto_a
    const/4 v0, 0x0

    .line 712
    goto :goto_b

    .line 713
    :cond_13
    invoke-static {}, LNj/K;->g()V

    .line 714
    .line 715
    .line 716
    const/4 v0, 0x0

    .line 717
    throw v0

    .line 718
    :cond_14
    const/4 v0, 0x0

    .line 719
    invoke-static {}, LNj/K;->g()V

    .line 720
    .line 721
    .line 722
    throw v0

    .line 723
    :cond_15
    move-object v3, v0

    .line 724
    move-object/from16 v33, v6

    .line 725
    .line 726
    move v9, v13

    .line 727
    goto :goto_a

    .line 728
    :goto_b
    invoke-interface {v8}, Lz0/n;->J()V

    .line 729
    .line 730
    .line 731
    const v1, 0x12efb1ef

    .line 732
    .line 733
    .line 734
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 735
    .line 736
    .line 737
    iget-object v1, v3, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->e:Lz0/C0;

    .line 738
    .line 739
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    check-cast v1, Ljava/lang/Boolean;

    .line 744
    .line 745
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    if-eqz v1, :cond_16

    .line 750
    .line 751
    const/4 v3, 0x1

    .line 752
    invoke-static {v0, v8, v9, v3}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 753
    .line 754
    .line 755
    :cond_16
    invoke-interface {v8}, Lz0/n;->J()V

    .line 756
    .line 757
    .line 758
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 759
    .line 760
    move-object/from16 v3, v33

    .line 761
    .line 762
    invoke-virtual {v0, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    sget-object v1, Lb9/E;->a:LH0/h;

    .line 767
    .line 768
    const/16 v2, 0x38

    .line 769
    .line 770
    invoke-static {v0, v1, v8, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 771
    .line 772
    .line 773
    invoke-interface {v8}, Lz0/n;->u()V

    .line 774
    .line 775
    .line 776
    invoke-interface {v8}, Lz0/n;->J()V

    .line 777
    .line 778
    .line 779
    return-void

    .line 780
    :cond_17
    move-object v0, v5

    .line 781
    invoke-static {}, LNj/K;->g()V

    .line 782
    .line 783
    .line 784
    throw v0
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final x1(Ljava/lang/String;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "getViewLifecycleOwner(...)"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-direct {v1, p2, p0, p1, v2}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;-><init>(ZLcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x3

    .line 40
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final y1(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->e:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
