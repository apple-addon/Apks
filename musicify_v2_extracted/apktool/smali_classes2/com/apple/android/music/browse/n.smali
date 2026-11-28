.class public final Lcom/apple/android/music/browse/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LS/u1;

.field public final synthetic c:Lcom/apple/android/music/model/Link;


# direct methods
.method public constructor <init>(Ljava/util/List;LS/u1;Lcom/apple/android/music/model/Link;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/n;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/browse/n;->b:LS/u1;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/browse/n;->c:Lcom/apple/android/music/model/Link;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v8, p3

    .line 16
    .line 17
    check-cast v8, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v3, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v1

    .line 48
    :cond_1
    and-int/lit16 v1, v3, 0x91

    .line 49
    .line 50
    const/16 v3, 0x90

    .line 51
    .line 52
    if-ne v1, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_3
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/browse/n;->a:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lcom/apple/android/music/model/Link;

    .line 73
    .line 74
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 75
    .line 76
    const/high16 v11, 0x3f800000    # 1.0f

    .line 77
    .line 78
    invoke-static {v2, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    sget v4, Lcom/apple/android/music/ui/modal/H;->b:F

    .line 83
    .line 84
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    const v3, -0x2b366bf1

    .line 89
    .line 90
    .line 91
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 92
    .line 93
    .line 94
    iget-object v3, v0, Lcom/apple/android/music/browse/n;->b:LS/u1;

    .line 95
    .line 96
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    invoke-interface {v8, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    or-int/2addr v4, v5

    .line 105
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    if-nez v4, :cond_4

    .line 110
    .line 111
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 112
    .line 113
    if-ne v5, v4, :cond_5

    .line 114
    .line 115
    :cond_4
    new-instance v5, Lb9/N;

    .line 116
    .line 117
    const/4 v4, 0x1

    .line 118
    invoke-direct {v5, v3, v4, v1}, Lb9/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_5
    move-object/from16 v16, v5

    .line 125
    .line 126
    check-cast v16, Loi/a;

    .line 127
    .line 128
    invoke-interface {v8}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    const/4 v14, 0x0

    .line 132
    const/16 v17, 0xf

    .line 133
    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v15, 0x0

    .line 136
    invoke-static/range {v12 .. v17}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    sget-object v4, LS/e;->a:LS/e$k;

    .line 141
    .line 142
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 143
    .line 144
    const/16 v6, 0x36

    .line 145
    .line 146
    invoke-static {v4, v5, v8, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-interface {v8}, Lz0/n;->m()J

    .line 151
    .line 152
    .line 153
    move-result-wide v9

    .line 154
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    invoke-static {v3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 167
    .line 168
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 172
    .line 173
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    if-eqz v10, :cond_9

    .line 178
    .line 179
    invoke-interface {v8}, Lz0/n;->G()V

    .line 180
    .line 181
    .line 182
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    if-eqz v10, :cond_6

    .line 187
    .line 188
    invoke-interface {v8, v9}, Lz0/n;->H(Loi/a;)V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_6
    invoke-interface {v8}, Lz0/n;->r()V

    .line 193
    .line 194
    .line 195
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 196
    .line 197
    invoke-static {v4, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 198
    .line 199
    .line 200
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 201
    .line 202
    invoke-static {v7, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 210
    .line 211
    invoke-static {v8, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 212
    .line 213
    .line 214
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 215
    .line 216
    invoke-static {v8, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 217
    .line 218
    .line 219
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 220
    .line 221
    invoke-static {v3, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 225
    .line 226
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    check-cast v3, LO1/c;

    .line 231
    .line 232
    invoke-interface {v3}, LO1/c;->y1()F

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    iget-object v0, v0, Lcom/apple/android/music/browse/n;->c:Lcom/apple/android/music/model/Link;

    .line 241
    .line 242
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    sget v1, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 255
    .line 256
    mul-float/2addr v1, v3

    .line 257
    invoke-static {v2, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 262
    .line 263
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    check-cast v1, Lbc/l;

    .line 268
    .line 269
    iget v15, v1, Lbc/l;->g:F

    .line 270
    .line 271
    const/4 v13, 0x0

    .line 272
    const/16 v17, 0xb

    .line 273
    .line 274
    const/4 v14, 0x0

    .line 275
    const/16 v16, 0x0

    .line 276
    .line 277
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    const v1, 0x7f0804c9

    .line 282
    .line 283
    .line 284
    invoke-static {v1, v8, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    const v1, 0x21c4644f

    .line 289
    .line 290
    .line 291
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 292
    .line 293
    .line 294
    if-eqz v0, :cond_7

    .line 295
    .line 296
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 297
    .line 298
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Lbc/a;

    .line 303
    .line 304
    iget-wide v0, v0, Lbc/a;->z:J

    .line 305
    .line 306
    :goto_3
    move-wide v6, v0

    .line 307
    goto :goto_4

    .line 308
    :cond_7
    sget-wide v0, LV0/y;->h:J

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :goto_4
    invoke-interface {v8}, Lz0/n;->J()V

    .line 312
    .line 313
    .line 314
    const/4 v9, 0x0

    .line 315
    const/4 v10, 0x0

    .line 316
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 317
    .line 318
    .line 319
    move-object v3, v4

    .line 320
    float-to-double v0, v11

    .line 321
    const-wide/16 v4, 0x0

    .line 322
    .line 323
    cmpl-double v0, v0, v4

    .line 324
    .line 325
    if-lez v0, :cond_8

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_8
    const-string v0, "invalid weight; must be greater than zero"

    .line 329
    .line 330
    invoke-static {v0}, LT/a;->a(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :goto_5
    new-instance v4, LS/x0;

    .line 334
    .line 335
    const/4 v0, 0x0

    .line 336
    invoke-direct {v4, v11, v0}, LS/x0;-><init>(FZ)V

    .line 337
    .line 338
    .line 339
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 343
    .line 344
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Lbc/g;

    .line 349
    .line 350
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 351
    .line 352
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 353
    .line 354
    .line 355
    move-result-object v23

    .line 356
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 357
    .line 358
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Lbc/a;

    .line 363
    .line 364
    iget-wide v5, v0, Lbc/a;->z:J

    .line 365
    .line 366
    const/16 v26, 0x0

    .line 367
    .line 368
    const v27, 0x1fff8

    .line 369
    .line 370
    .line 371
    move-object/from16 v24, v8

    .line 372
    .line 373
    const-wide/16 v7, 0x0

    .line 374
    .line 375
    const/4 v9, 0x0

    .line 376
    const/4 v10, 0x0

    .line 377
    const/4 v11, 0x0

    .line 378
    const-wide/16 v12, 0x0

    .line 379
    .line 380
    const/4 v14, 0x0

    .line 381
    const/4 v15, 0x0

    .line 382
    const-wide/16 v16, 0x0

    .line 383
    .line 384
    const/16 v18, 0x0

    .line 385
    .line 386
    const/16 v19, 0x0

    .line 387
    .line 388
    const/16 v20, 0x0

    .line 389
    .line 390
    const/16 v21, 0x0

    .line 391
    .line 392
    const/16 v22, 0x0

    .line 393
    .line 394
    const/16 v25, 0x0

    .line 395
    .line 396
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 397
    .line 398
    .line 399
    move-object/from16 v8, v24

    .line 400
    .line 401
    invoke-interface {v8}, Lz0/n;->u()V

    .line 402
    .line 403
    .line 404
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 405
    .line 406
    return-object v0

    .line 407
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 408
    .line 409
    .line 410
    const/4 v0, 0x0

    .line 411
    throw v0
.end method
