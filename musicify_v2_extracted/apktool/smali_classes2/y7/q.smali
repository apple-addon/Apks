.class public final Ly7/q;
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
.field public final synthetic a:LU4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LU4/e<",
            "LD7/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LWb/s;

.field public final synthetic c:LSb/z5;

.field public final synthetic d:LSb/B5;

.field public final synthetic e:Z

.field public final synthetic f:LD7/q;

.field public final synthetic g:LD7/r;

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LD7/n;",
            "LD7/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LD7/n;",
            "LD7/g;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lz0/t0;


# direct methods
.method public constructor <init>(LU4/e;LWb/s;LSb/z5;LSb/B5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/q;->a:LU4/e;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/q;->b:LWb/s;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/q;->c:LSb/z5;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/q;->d:LSb/B5;

    .line 11
    .line 12
    iput-boolean p5, p0, Ly7/q;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Ly7/q;->f:LD7/q;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/q;->g:LD7/r;

    .line 17
    .line 18
    iput-object p8, p0, Ly7/q;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Ly7/q;->j:Loi/p;

    .line 21
    .line 22
    iput-object p10, p0, Ly7/q;->k:Loi/p;

    .line 23
    .line 24
    iput-object p11, p0, Ly7/q;->l:Lz0/t0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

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
    move-result v10

    .line 15
    move-object/from16 v6, p3

    .line 16
    .line 17
    check-cast v6, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v2, p4

    .line 20
    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const-string v3, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v3, v2, 0x6

    .line 33
    .line 34
    const/4 v4, 0x2

    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move v3, v4

    .line 46
    :goto_0
    or-int/2addr v3, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v3, v2

    .line 49
    :goto_1
    and-int/lit8 v2, v2, 0x30

    .line 50
    .line 51
    if-nez v2, :cond_3

    .line 52
    .line 53
    invoke-interface {v6, v10}, Lz0/n;->e(I)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    const/16 v2, 0x20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v2, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v3, v2

    .line 65
    :cond_3
    and-int/lit16 v2, v3, 0x93

    .line 66
    .line 67
    const/16 v5, 0x92

    .line 68
    .line 69
    if-ne v2, v5, :cond_5

    .line 70
    .line 71
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-interface {v6}, Lz0/n;->I()V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_a

    .line 82
    .line 83
    :cond_5
    :goto_3
    iget-object v2, v0, Ly7/q;->a:LU4/e;

    .line 84
    .line 85
    iget-object v5, v2, LU4/e;->c:LU4/e$a;

    .line 86
    .line 87
    iget-object v7, v5, Landroidx/paging/Y;->j:LQj/y0;

    .line 88
    .line 89
    :cond_6
    invoke-virtual {v7}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    move-object v9, v8

    .line 94
    check-cast v9, Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {v7, v8, v9}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_6

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    iput-boolean v7, v5, Landroidx/paging/Y;->h:Z

    .line 109
    .line 110
    iput v10, v5, Landroidx/paging/Y;->i:I

    .line 111
    .line 112
    sget-object v8, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v8, :cond_7

    .line 115
    .line 116
    const-string v8, "Paging"

    .line 117
    .line 118
    invoke-static {v8, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_7

    .line 123
    .line 124
    new-instance v4, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string v8, "Accessing item index["

    .line 127
    .line 128
    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const/16 v8, 0x5d

    .line 135
    .line 136
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    const-string v8, "message"

    .line 144
    .line 145
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_7
    iget-object v4, v5, Landroidx/paging/Y;->b:Landroidx/paging/F$b;

    .line 149
    .line 150
    if-eqz v4, :cond_8

    .line 151
    .line 152
    iget-object v8, v5, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 153
    .line 154
    invoke-virtual {v8, v10}, Landroidx/paging/S;->a(I)Landroidx/paging/o0$a;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    invoke-virtual {v4, v8}, Landroidx/paging/F$b;->a(Landroidx/paging/o0;)V

    .line 159
    .line 160
    .line 161
    :cond_8
    iget-object v4, v5, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 162
    .line 163
    if-ltz v10, :cond_1e

    .line 164
    .line 165
    invoke-virtual {v4}, Landroidx/paging/S;->getSize()I

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-ge v10, v8, :cond_1f

    .line 170
    .line 171
    iget v8, v4, Landroidx/paging/S;->c:I

    .line 172
    .line 173
    sub-int v8, v10, v8

    .line 174
    .line 175
    if-ltz v8, :cond_a

    .line 176
    .line 177
    iget v9, v4, Landroidx/paging/S;->b:I

    .line 178
    .line 179
    if-lt v8, v9, :cond_9

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_9
    invoke-virtual {v4, v8}, Landroidx/paging/S;->getItem(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    :cond_a
    :goto_4
    iget-object v5, v5, Landroidx/paging/Y;->j:LQj/y0;

    .line 186
    .line 187
    :cond_b
    invoke-virtual {v5}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    move-object v8, v4

    .line 192
    check-cast v8, Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {v5, v4, v8}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-eqz v4, :cond_b

    .line 204
    .line 205
    iget-object v2, v2, LU4/e;->d:Lz0/C0;

    .line 206
    .line 207
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    check-cast v2, LT4/B;

    .line 212
    .line 213
    invoke-virtual {v2, v10}, LT4/B;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, LD7/p;

    .line 218
    .line 219
    instance-of v4, v2, LD7/p$b;

    .line 220
    .line 221
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 222
    .line 223
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 224
    .line 225
    if-eqz v4, :cond_11

    .line 226
    .line 227
    const v4, -0x5e59ed07

    .line 228
    .line 229
    .line 230
    invoke-interface {v6, v4}, Lz0/n;->P(I)V

    .line 231
    .line 232
    .line 233
    move-object v4, v2

    .line 234
    check-cast v4, LD7/p$b;

    .line 235
    .line 236
    iget-object v9, v4, LD7/p$b;->a:LD7/h;

    .line 237
    .line 238
    iget-object v9, v9, LD7/h;->c:LD7/n;

    .line 239
    .line 240
    iget-object v9, v9, LD7/n;->a:Ljava/lang/String;

    .line 241
    .line 242
    const v11, -0x559fadd6

    .line 243
    .line 244
    .line 245
    invoke-interface {v6, v11}, Lz0/n;->P(I)V

    .line 246
    .line 247
    .line 248
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v9

    .line 252
    iget-object v11, v0, Ly7/q;->l:Lz0/t0;

    .line 253
    .line 254
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    if-nez v9, :cond_c

    .line 259
    .line 260
    if-ne v12, v5, :cond_d

    .line 261
    .line 262
    :cond_c
    new-instance v5, Lb9/h;

    .line 263
    .line 264
    check-cast v2, LD7/p$b;

    .line 265
    .line 266
    const/4 v9, 0x2

    .line 267
    invoke-direct {v5, v11, v9, v2}, Lb9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-static {v5}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 271
    .line 272
    .line 273
    move-result-object v12

    .line 274
    invoke-interface {v6, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    :cond_d
    check-cast v12, Lz0/D1;

    .line 278
    .line 279
    invoke-interface {v6}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    iget-object v2, v0, Ly7/q;->a:LU4/e;

    .line 283
    .line 284
    iget-object v2, v2, LU4/e;->d:Lz0/C0;

    .line 285
    .line 286
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    check-cast v2, LT4/B;

    .line 291
    .line 292
    invoke-virtual {v2}, LT4/B;->d()I

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    sub-int/2addr v2, v7

    .line 297
    if-ne v10, v2, :cond_e

    .line 298
    .line 299
    goto :goto_5

    .line 300
    :cond_e
    const/4 v7, 0x0

    .line 301
    :goto_5
    iget-object v2, v4, LD7/p$b;->a:LD7/h;

    .line 302
    .line 303
    iget-boolean v2, v2, LD7/h;->f:Z

    .line 304
    .line 305
    if-eqz v7, :cond_f

    .line 306
    .line 307
    sget-object v2, LSb/A5$a;->a:LSb/A5$a;

    .line 308
    .line 309
    :goto_6
    move v9, v3

    .line 310
    goto :goto_7

    .line 311
    :cond_f
    if-eqz v2, :cond_10

    .line 312
    .line 313
    sget-object v2, LSb/A5$c;->a:LSb/A5$c;

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_10
    sget-object v2, LSb/A5$b;->a:LSb/A5$b;

    .line 317
    .line 318
    goto :goto_6

    .line 319
    :goto_7
    invoke-static {v1, v8}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    iget-object v4, v4, LD7/p$b;->a:LD7/h;

    .line 324
    .line 325
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    move-object v5, v1

    .line 330
    check-cast v5, LD7/u;

    .line 331
    .line 332
    iget-object v7, v0, Ly7/q;->b:LWb/s;

    .line 333
    .line 334
    iget-object v8, v0, Ly7/q;->c:LSb/z5;

    .line 335
    .line 336
    move v11, v9

    .line 337
    iget-object v9, v0, Ly7/q;->d:LSb/B5;

    .line 338
    .line 339
    move v12, v11

    .line 340
    iget-boolean v11, v0, Ly7/q;->e:Z

    .line 341
    .line 342
    move v13, v12

    .line 343
    iget-object v12, v0, Ly7/q;->f:LD7/q;

    .line 344
    .line 345
    move v14, v13

    .line 346
    iget-object v13, v0, Ly7/q;->g:LD7/r;

    .line 347
    .line 348
    move v15, v14

    .line 349
    iget-object v14, v0, Ly7/q;->h:Loi/l;

    .line 350
    .line 351
    move/from16 v16, v15

    .line 352
    .line 353
    iget-object v15, v0, Ly7/q;->j:Loi/p;

    .line 354
    .line 355
    iget-object v0, v0, Ly7/q;->k:Loi/p;

    .line 356
    .line 357
    shl-int/lit8 v1, v16, 0x12

    .line 358
    .line 359
    const/high16 v16, 0x1c00000

    .line 360
    .line 361
    and-int v18, v1, v16

    .line 362
    .line 363
    move-object/from16 v16, v0

    .line 364
    .line 365
    move-object/from16 v17, v6

    .line 366
    .line 367
    move-object v6, v2

    .line 368
    invoke-static/range {v3 .. v18}, Ly7/m;->a(LO0/i;LD7/h;LD7/u;LSb/A5;LWb/s;LSb/z5;LSb/B5;IZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/n;I)V

    .line 369
    .line 370
    .line 371
    move-object/from16 v6, v17

    .line 372
    .line 373
    invoke-interface {v6}, Lz0/n;->J()V

    .line 374
    .line 375
    .line 376
    goto/16 :goto_a

    .line 377
    .line 378
    :cond_11
    instance-of v3, v2, LD7/p$a;

    .line 379
    .line 380
    const/high16 v4, 0x3f800000    # 1.0f

    .line 381
    .line 382
    if-eqz v3, :cond_15

    .line 383
    .line 384
    const v3, -0x5e411076

    .line 385
    .line 386
    .line 387
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 388
    .line 389
    .line 390
    const v3, -0x559eff16

    .line 391
    .line 392
    .line 393
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 394
    .line 395
    .line 396
    move-object v3, v2

    .line 397
    check-cast v3, LD7/p$a;

    .line 398
    .line 399
    iget-boolean v7, v3, LD7/p$a;->c:Z

    .line 400
    .line 401
    if-eqz v7, :cond_12

    .line 402
    .line 403
    invoke-static {v8, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    sget v7, Ly7/G;->b:F

    .line 408
    .line 409
    invoke-static {v4, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v4

    .line 413
    invoke-static {v1, v4}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    invoke-static {v4, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 418
    .line 419
    .line 420
    :cond_12
    invoke-interface {v6}, Lz0/n;->J()V

    .line 421
    .line 422
    .line 423
    invoke-static {v1, v8}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    iget v3, v3, LD7/p$a;->a:I

    .line 428
    .line 429
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v3

    .line 433
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    const v4, 0x7f140467

    .line 438
    .line 439
    .line 440
    invoke-static {v4, v3, v6}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    iget-object v4, v0, Ly7/q;->c:LSb/z5;

    .line 445
    .line 446
    const v7, -0x559ebef7    # -2.0006578E-13f

    .line 447
    .line 448
    .line 449
    invoke-interface {v6, v7}, Lz0/n;->P(I)V

    .line 450
    .line 451
    .line 452
    iget-object v7, v0, Ly7/q;->h:Loi/l;

    .line 453
    .line 454
    invoke-interface {v6, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v7

    .line 458
    invoke-interface {v6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v8

    .line 462
    or-int/2addr v7, v8

    .line 463
    iget-object v0, v0, Ly7/q;->h:Loi/l;

    .line 464
    .line 465
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v8

    .line 469
    if-nez v7, :cond_13

    .line 470
    .line 471
    if-ne v8, v5, :cond_14

    .line 472
    .line 473
    :cond_13
    new-instance v8, Lcom/apple/android/music/common/fragment/e;

    .line 474
    .line 475
    check-cast v2, LD7/p$a;

    .line 476
    .line 477
    const/4 v5, 0x2

    .line 478
    invoke-direct {v8, v0, v2, v5}, Lcom/apple/android/music/common/fragment/e;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 479
    .line 480
    .line 481
    invoke-interface {v6, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    :cond_14
    move-object v5, v8

    .line 485
    check-cast v5, Loi/a;

    .line 486
    .line 487
    invoke-interface {v6}, Lz0/n;->J()V

    .line 488
    .line 489
    .line 490
    const/4 v7, 0x0

    .line 491
    move-object v2, v1

    .line 492
    invoke-static/range {v2 .. v7}, LSb/R0;->a(LO0/i;Ljava/lang/String;LSb/z5;Loi/a;Lz0/n;I)V

    .line 493
    .line 494
    .line 495
    invoke-interface {v6}, Lz0/n;->J()V

    .line 496
    .line 497
    .line 498
    goto/16 :goto_a

    .line 499
    .line 500
    :cond_15
    instance-of v3, v2, LD7/p$c;

    .line 501
    .line 502
    if-eqz v3, :cond_1c

    .line 503
    .line 504
    const v3, -0x5e358797

    .line 505
    .line 506
    .line 507
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 508
    .line 509
    .line 510
    const v3, -0x559ea056

    .line 511
    .line 512
    .line 513
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 514
    .line 515
    .line 516
    move-object v3, v2

    .line 517
    check-cast v3, LD7/p$c;

    .line 518
    .line 519
    iget-boolean v7, v3, LD7/p$c;->c:Z

    .line 520
    .line 521
    if-eqz v7, :cond_16

    .line 522
    .line 523
    invoke-static {v8, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 524
    .line 525
    .line 526
    move-result-object v4

    .line 527
    sget v7, Ly7/b;->a:F

    .line 528
    .line 529
    invoke-static {v4, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    invoke-static {v1, v4}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-static {v4, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 538
    .line 539
    .line 540
    :cond_16
    invoke-interface {v6}, Lz0/n;->J()V

    .line 541
    .line 542
    .line 543
    invoke-static {v1, v8}, LU/d;->b(LU/d;LO0/i;)LO0/i;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    iget-object v3, v3, LD7/p$c;->a:LD7/a;

    .line 548
    .line 549
    iget-object v4, v3, LD7/a;->b:Ljava/lang/String;

    .line 550
    .line 551
    iget-object v7, v3, LD7/a;->c:Ljava/lang/String;

    .line 552
    .line 553
    iget-object v8, v3, LD7/a;->e:Ljava/util/List;

    .line 554
    .line 555
    invoke-static {v8}, Lbi/v;->B0(Ljava/util/List;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v8

    .line 559
    check-cast v8, Ljava/lang/String;

    .line 560
    .line 561
    const/4 v9, 0x0

    .line 562
    if-eqz v8, :cond_17

    .line 563
    .line 564
    iget-object v10, v3, LD7/a;->d:Ljava/lang/String;

    .line 565
    .line 566
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v10

    .line 570
    if-nez v10, :cond_17

    .line 571
    .line 572
    iget-object v3, v3, LD7/a;->c:Ljava/lang/String;

    .line 573
    .line 574
    invoke-virtual {v8, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    if-nez v3, :cond_17

    .line 579
    .line 580
    goto :goto_8

    .line 581
    :cond_17
    move-object v8, v9

    .line 582
    :goto_8
    const v3, 0x151678c5

    .line 583
    .line 584
    .line 585
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 586
    .line 587
    .line 588
    if-eqz v7, :cond_18

    .line 589
    .line 590
    if-eqz v8, :cond_18

    .line 591
    .line 592
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    const v7, 0x7f1402ff

    .line 597
    .line 598
    .line 599
    invoke-static {v7, v3, v6}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v7

    .line 603
    goto :goto_9

    .line 604
    :cond_18
    if-nez v7, :cond_19

    .line 605
    .line 606
    move-object v7, v8

    .line 607
    :cond_19
    :goto_9
    invoke-interface {v6}, Lz0/n;->J()V

    .line 608
    .line 609
    .line 610
    iget-object v3, v0, Ly7/q;->c:LSb/z5;

    .line 611
    .line 612
    const v8, -0x559e5017

    .line 613
    .line 614
    .line 615
    invoke-interface {v6, v8}, Lz0/n;->P(I)V

    .line 616
    .line 617
    .line 618
    iget-object v8, v0, Ly7/q;->h:Loi/l;

    .line 619
    .line 620
    invoke-interface {v6, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v8

    .line 624
    invoke-interface {v6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v9

    .line 628
    or-int/2addr v8, v9

    .line 629
    iget-object v0, v0, Ly7/q;->h:Loi/l;

    .line 630
    .line 631
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v9

    .line 635
    if-nez v8, :cond_1a

    .line 636
    .line 637
    if-ne v9, v5, :cond_1b

    .line 638
    .line 639
    :cond_1a
    new-instance v9, Lb9/i;

    .line 640
    .line 641
    check-cast v2, LD7/p$c;

    .line 642
    .line 643
    const/4 v5, 0x6

    .line 644
    invoke-direct {v9, v0, v5, v2}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    invoke-interface {v6, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    :cond_1b
    check-cast v9, Loi/a;

    .line 651
    .line 652
    invoke-interface {v6}, Lz0/n;->J()V

    .line 653
    .line 654
    .line 655
    const/16 v8, 0x30

    .line 656
    .line 657
    move-object v2, v1

    .line 658
    move-object v5, v7

    .line 659
    move-object v7, v6

    .line 660
    move-object v6, v9

    .line 661
    invoke-static/range {v2 .. v8}, LSb/g6;->a(LO0/i;LSb/z5;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 662
    .line 663
    .line 664
    move-object v6, v7

    .line 665
    invoke-interface {v6}, Lz0/n;->J()V

    .line 666
    .line 667
    .line 668
    goto :goto_a

    .line 669
    :cond_1c
    if-nez v2, :cond_1d

    .line 670
    .line 671
    const v0, -0x5e26ae37

    .line 672
    .line 673
    .line 674
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 675
    .line 676
    .line 677
    invoke-interface {v6}, Lz0/n;->J()V

    .line 678
    .line 679
    .line 680
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 681
    .line 682
    return-object v0

    .line 683
    :cond_1d
    const v0, -0x559fd0f4

    .line 684
    .line 685
    .line 686
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 687
    .line 688
    .line 689
    invoke-interface {v6}, Lz0/n;->J()V

    .line 690
    .line 691
    .line 692
    new-instance v0, Lai/n;

    .line 693
    .line 694
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 695
    .line 696
    .line 697
    throw v0

    .line 698
    :cond_1e
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    :cond_1f
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 702
    .line 703
    const-string v1, "Index: "

    .line 704
    .line 705
    const-string v2, ", Size: "

    .line 706
    .line 707
    invoke-static {v10, v1, v2}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    invoke-virtual {v4}, Landroidx/paging/S;->getSize()I

    .line 712
    .line 713
    .line 714
    move-result v2

    .line 715
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 716
    .line 717
    .line 718
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v1

    .line 722
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    throw v0
.end method
