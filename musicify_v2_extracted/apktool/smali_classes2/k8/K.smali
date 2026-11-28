.class public final Lk8/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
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
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LN8/q;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic h:Lcom/apple/android/music/concerts/l;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;LN8/q;Loi/l;Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/concerts/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "LN8/q;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/concerts/l;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/K;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/K;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/K;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/K;->d:LN8/q;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/K;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/K;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/K;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/K;->h:Lcom/apple/android/music/concerts/l;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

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
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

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
    const-string v3, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 43
    .line 44
    const v2, 0x7f1407d1

    .line 45
    .line 46
    .line 47
    iget-object v3, v0, Lk8/K;->a:Ljava/util/List;

    .line 48
    .line 49
    iget-object v4, v0, Lk8/K;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    iget-object v5, v0, Lk8/K;->f:Loi/l;

    .line 52
    .line 53
    iget-object v6, v0, Lk8/K;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    if-eqz v3, :cond_9

    .line 56
    .line 57
    if-eqz v6, :cond_9

    .line 58
    .line 59
    const v7, -0x3cc503c2

    .line 60
    .line 61
    .line 62
    invoke-interface {v12, v7}, Lz0/n;->P(I)V

    .line 63
    .line 64
    .line 65
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 66
    .line 67
    invoke-interface {v12, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Lbc/a;

    .line 72
    .line 73
    iget-wide v7, v7, Lbc/a;->a0:J

    .line 74
    .line 75
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 76
    .line 77
    invoke-interface {v12, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    check-cast v9, Lbc/g;

    .line 82
    .line 83
    iget-object v9, v9, Lbc/g;->n:Lg8/a;

    .line 84
    .line 85
    const v10, 0x7f140591

    .line 86
    .line 87
    .line 88
    invoke-static {v12, v10}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    move-wide v13, v7

    .line 93
    invoke-static {v12, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const v2, 0x2f96d6c7

    .line 98
    .line 99
    .line 100
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v12, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    iget-object v15, v0, Lk8/K;->c:Lz0/t0;

    .line 108
    .line 109
    invoke-interface {v12, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    or-int/2addr v2, v8

    .line 114
    iget-object v8, v0, Lk8/K;->d:LN8/q;

    .line 115
    .line 116
    invoke-interface {v12, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    or-int/2addr v2, v11

    .line 121
    iget-object v11, v0, Lk8/K;->e:Loi/l;

    .line 122
    .line 123
    invoke-interface {v12, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v16

    .line 127
    or-int v2, v2, v16

    .line 128
    .line 129
    move/from16 p1, v2

    .line 130
    .line 131
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-nez p1, :cond_2

    .line 136
    .line 137
    if-ne v2, v1, :cond_3

    .line 138
    .line 139
    :cond_2
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/s0;

    .line 140
    .line 141
    invoke-direct {v2, v3, v15, v8, v11}, Lcom/apple/android/music/collection/mediaapi/fragment/s0;-><init>(Ljava/util/List;Lz0/t0;LN8/q;Loi/l;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v12, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_3
    check-cast v2, Loi/a;

    .line 148
    .line 149
    invoke-interface {v12}, Lz0/n;->J()V

    .line 150
    .line 151
    .line 152
    const v3, 0x2f97acc4

    .line 153
    .line 154
    .line 155
    invoke-interface {v12, v3}, Lz0/n;->P(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v12, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    or-int/2addr v3, v11

    .line 167
    invoke-interface {v12, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    or-int/2addr v3, v11

    .line 172
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    if-nez v3, :cond_4

    .line 177
    .line 178
    if-ne v11, v1, :cond_5

    .line 179
    .line 180
    :cond_4
    new-instance v11, Lk8/H;

    .line 181
    .line 182
    invoke-direct {v11, v5, v4, v6}, Lk8/H;-><init>(Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v12, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_5
    check-cast v11, Loi/a;

    .line 189
    .line 190
    invoke-interface {v12}, Lz0/n;->J()V

    .line 191
    .line 192
    .line 193
    move-wide v3, v13

    .line 194
    const/high16 v13, 0x1b0000

    .line 195
    .line 196
    const/4 v14, 0x1

    .line 197
    move-object v6, v10

    .line 198
    move-object v10, v2

    .line 199
    const/4 v2, 0x0

    .line 200
    move-object/from16 v21, v8

    .line 201
    .line 202
    const v8, 0x7f08041b

    .line 203
    .line 204
    .line 205
    move-object v5, v9

    .line 206
    const v9, 0x7f0803b6

    .line 207
    .line 208
    .line 209
    move-object/from16 v0, v21

    .line 210
    .line 211
    invoke-static/range {v2 .. v14}, LSb/a6;->b(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;Lz0/n;II)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    check-cast v2, Ljava/lang/Boolean;

    .line 219
    .line 220
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_8

    .line 225
    .line 226
    const v2, 0x2f97d9b8

    .line 227
    .line 228
    .line 229
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v12, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    invoke-interface {v12, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    or-int/2addr v2, v3

    .line 241
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    if-nez v2, :cond_6

    .line 246
    .line 247
    if-ne v3, v1, :cond_7

    .line 248
    .line 249
    :cond_6
    new-instance v3, LXa/a;

    .line 250
    .line 251
    const/4 v1, 0x2

    .line 252
    invoke-direct {v3, v15, v1, v0}, LXa/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    invoke-interface {v12, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_7
    move-object v2, v3

    .line 259
    check-cast v2, Loi/a;

    .line 260
    .line 261
    invoke-interface {v12}, Lz0/n;->J()V

    .line 262
    .line 263
    .line 264
    const/4 v1, 0x2

    .line 265
    const/4 v3, 0x1

    .line 266
    const/4 v4, 0x6

    .line 267
    invoke-static {v3, v12, v4, v1}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    new-instance v16, Lk8/J;

    .line 272
    .line 273
    move-object/from16 v1, p0

    .line 274
    .line 275
    iget-object v5, v1, Lk8/K;->c:Lz0/t0;

    .line 276
    .line 277
    iget-object v6, v1, Lk8/K;->a:Ljava/util/List;

    .line 278
    .line 279
    iget-object v7, v1, Lk8/K;->h:Lcom/apple/android/music/concerts/l;

    .line 280
    .line 281
    iget-object v1, v1, Lk8/K;->e:Loi/l;

    .line 282
    .line 283
    move-object/from16 v21, v0

    .line 284
    .line 285
    move-object/from16 v19, v1

    .line 286
    .line 287
    move-object/from16 v20, v5

    .line 288
    .line 289
    move-object/from16 v17, v6

    .line 290
    .line 291
    move-object/from16 v18, v7

    .line 292
    .line 293
    invoke-direct/range {v16 .. v21}, Lk8/J;-><init>(Ljava/util/List;Lcom/apple/android/music/concerts/l;Loi/l;Lz0/t0;LN8/q;)V

    .line 294
    .line 295
    .line 296
    move-object/from16 v0, v16

    .line 297
    .line 298
    const v1, -0x2112b195

    .line 299
    .line 300
    .line 301
    invoke-static {v1, v3, v0, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 302
    .line 303
    .line 304
    move-result-object v18

    .line 305
    const/16 v21, 0xc00

    .line 306
    .line 307
    const/16 v22, 0x1ffa

    .line 308
    .line 309
    const/4 v3, 0x0

    .line 310
    const/4 v5, 0x0

    .line 311
    const/4 v6, 0x0

    .line 312
    const/4 v7, 0x0

    .line 313
    const-wide/16 v8, 0x0

    .line 314
    .line 315
    const-wide/16 v10, 0x0

    .line 316
    .line 317
    move-object/from16 v19, v12

    .line 318
    .line 319
    const/4 v12, 0x0

    .line 320
    const-wide/16 v13, 0x0

    .line 321
    .line 322
    const/4 v15, 0x0

    .line 323
    const/16 v16, 0x0

    .line 324
    .line 325
    const/16 v17, 0x0

    .line 326
    .line 327
    const/16 v20, 0x0

    .line 328
    .line 329
    invoke-static/range {v2 .. v22}, Lw0/N2;->a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V

    .line 330
    .line 331
    .line 332
    move-object/from16 v12, v19

    .line 333
    .line 334
    :cond_8
    invoke-interface {v12}, Lz0/n;->J()V

    .line 335
    .line 336
    .line 337
    goto :goto_1

    .line 338
    :cond_9
    if-eqz v6, :cond_c

    .line 339
    .line 340
    const v0, -0x3c7b73be

    .line 341
    .line 342
    .line 343
    invoke-interface {v12, v0}, Lz0/n;->P(I)V

    .line 344
    .line 345
    .line 346
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 347
    .line 348
    invoke-interface {v12, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    check-cast v0, Lbc/a;

    .line 353
    .line 354
    iget-wide v7, v0, Lbc/a;->a0:J

    .line 355
    .line 356
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 357
    .line 358
    invoke-interface {v12, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Lbc/g;

    .line 363
    .line 364
    iget-object v0, v0, Lbc/g;->n:Lg8/a;

    .line 365
    .line 366
    invoke-static {v12, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    const v3, 0x2f992543

    .line 371
    .line 372
    .line 373
    invoke-interface {v12, v3}, Lz0/n;->P(I)V

    .line 374
    .line 375
    .line 376
    invoke-interface {v12, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    invoke-interface {v12, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v9

    .line 384
    or-int/2addr v3, v9

    .line 385
    invoke-interface {v12, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v9

    .line 389
    or-int/2addr v3, v9

    .line 390
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v9

    .line 394
    if-nez v3, :cond_a

    .line 395
    .line 396
    if-ne v9, v1, :cond_b

    .line 397
    .line 398
    :cond_a
    new-instance v9, Lcom/apple/android/music/library3/librarypin/c;

    .line 399
    .line 400
    invoke-direct {v9, v5, v4, v6}, Lcom/apple/android/music/library3/librarypin/c;-><init>(Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 401
    .line 402
    .line 403
    invoke-interface {v12, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    :cond_b
    check-cast v9, Loi/a;

    .line 407
    .line 408
    invoke-interface {v12}, Lz0/n;->J()V

    .line 409
    .line 410
    .line 411
    move-wide v3, v7

    .line 412
    const v7, 0x7f0803b2

    .line 413
    .line 414
    .line 415
    const/16 v10, 0x6000

    .line 416
    .line 417
    move-object v6, v2

    .line 418
    const/4 v2, 0x0

    .line 419
    move-object v5, v0

    .line 420
    move-object v8, v9

    .line 421
    move-object v9, v12

    .line 422
    invoke-static/range {v2 .. v10}, LSb/a6;->a(LO0/i$a;JLg8/a;Ljava/lang/String;ILoi/a;Lz0/n;I)V

    .line 423
    .line 424
    .line 425
    invoke-interface {v12}, Lz0/n;->J()V

    .line 426
    .line 427
    .line 428
    goto :goto_1

    .line 429
    :cond_c
    const v0, -0x3c71a461

    .line 430
    .line 431
    .line 432
    invoke-interface {v12, v0}, Lz0/n;->P(I)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v12}, Lz0/n;->J()V

    .line 436
    .line 437
    .line 438
    :goto_1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 439
    .line 440
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 441
    .line 442
    invoke-interface {v12, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    check-cast v1, Lbc/l;

    .line 447
    .line 448
    iget v1, v1, Lbc/l;->h:F

    .line 449
    .line 450
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    invoke-static {v0, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 455
    .line 456
    .line 457
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 458
    .line 459
    return-object v0
.end method
