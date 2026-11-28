.class public final Ly7/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic L:LH0/h;

.field public final synthetic M:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU/E;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic a:LU/L;

.field public final synthetic b:LS/T0;

.field public final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final synthetic d:LU4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LU4/e<",
            "LD7/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:LWb/s;

.field public final synthetic g:LSb/z5;

.field public final synthetic h:Z

.field public final synthetic j:LD7/q;

.field public final synthetic k:LD7/r;

.field public final synthetic l:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic x:Loi/p;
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

.field public final synthetic y:Loi/p;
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


# direct methods
.method public constructor <init>(LU/L;LS/T0;Ljava/util/List;LU4/e;Lz0/t0;LWb/s;LSb/z5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Loi/p;LH0/h;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/t;->a:LU/L;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/t;->b:LS/T0;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/t;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/t;->d:LU4/e;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/t;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Ly7/t;->f:LWb/s;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/t;->g:LSb/z5;

    .line 17
    .line 18
    iput-boolean p8, p0, Ly7/t;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Ly7/t;->j:LD7/q;

    .line 21
    .line 22
    iput-object p10, p0, Ly7/t;->k:LD7/r;

    .line 23
    .line 24
    iput-object p11, p0, Ly7/t;->l:Loi/l;

    .line 25
    .line 26
    iput-object p12, p0, Ly7/t;->x:Loi/p;

    .line 27
    .line 28
    iput-object p13, p0, Ly7/t;->y:Loi/p;

    .line 29
    .line 30
    iput-object p14, p0, Ly7/t;->H:Loi/p;

    .line 31
    .line 32
    iput-object p15, p0, Ly7/t;->L:LH0/h;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Ly7/t;->M:Loi/l;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/v;

    .line 6
    .line 7
    move-object/from16 v11, p2

    .line 8
    .line 9
    check-cast v11, Lz0/n;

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
    const-string v3, "$this$BoxWithConstraints"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    invoke-interface {v11, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    const/4 v3, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v3, v4

    .line 38
    :goto_0
    or-int/2addr v2, v3

    .line 39
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 40
    .line 41
    const/16 v3, 0x12

    .line 42
    .line 43
    if-ne v2, v3, :cond_3

    .line 44
    .line 45
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v11}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_3
    :goto_1
    invoke-interface {v1}, LS/v;->d()F

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const v2, -0x98bbced

    .line 62
    .line 63
    .line 64
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    const v2, -0x5f4e11ef

    .line 68
    .line 69
    .line 70
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    invoke-static {v11}, LRb/I;->a(Lz0/n;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const/4 v3, 0x1

    .line 78
    const/4 v5, 0x0

    .line 79
    if-eqz v2, :cond_4

    .line 80
    .line 81
    invoke-static {v11}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_4

    .line 86
    .line 87
    move v2, v3

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    move v2, v5

    .line 90
    :goto_2
    invoke-interface {v11}, Lz0/n;->J()V

    .line 91
    .line 92
    .line 93
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    if-eqz v2, :cond_9

    .line 96
    .line 97
    const v2, -0x5f4e0c0f

    .line 98
    .line 99
    .line 100
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 101
    .line 102
    .line 103
    const v2, 0x259dfa36

    .line 104
    .line 105
    .line 106
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 107
    .line 108
    .line 109
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 110
    .line 111
    invoke-interface {v11, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    check-cast v7, Lbc/g;

    .line 116
    .line 117
    iget-object v7, v7, Lbc/g;->q:Lg8/a;

    .line 118
    .line 119
    invoke-virtual {v7, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    invoke-interface {v11, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Lbc/g;

    .line 128
    .line 129
    iget-object v2, v2, Lbc/g;->q:Lg8/a;

    .line 130
    .line 131
    invoke-virtual {v2, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    sget-object v2, LW8/e;->a:LW8/e;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    invoke-static {v11}, LW8/e;->a(Lz0/n;)LW8/a;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    sget-object v7, LW8/a;->CLASS_5:LW8/a;

    .line 145
    .line 146
    invoke-virtual {v2, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-ltz v2, :cond_5

    .line 151
    .line 152
    move v5, v3

    .line 153
    :cond_5
    const v2, 0x147d5467

    .line 154
    .line 155
    .line 156
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 157
    .line 158
    .line 159
    invoke-static {v11}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-eqz v2, :cond_6

    .line 164
    .line 165
    move v15, v4

    .line 166
    goto :goto_3

    .line 167
    :cond_6
    move v15, v3

    .line 168
    :goto_3
    invoke-interface {v11}, Lz0/n;->J()V

    .line 169
    .line 170
    .line 171
    const v2, -0x7770c567

    .line 172
    .line 173
    .line 174
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v11, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    invoke-interface {v11, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    or-int/2addr v2, v3

    .line 186
    invoke-interface {v11, v5}, Lz0/n;->c(Z)Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    or-int/2addr v2, v3

    .line 191
    invoke-interface {v11, v1}, Lz0/n;->d(F)Z

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    or-int/2addr v2, v3

    .line 196
    invoke-interface {v11, v15}, Lz0/n;->e(I)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    or-int/2addr v2, v3

    .line 201
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    if-nez v2, :cond_7

    .line 206
    .line 207
    if-ne v3, v6, :cond_8

    .line 208
    .line 209
    :cond_7
    new-instance v12, LSb/B5$c;

    .line 210
    .line 211
    move/from16 v16, v15

    .line 212
    .line 213
    move/from16 v18, v1

    .line 214
    .line 215
    move/from16 v17, v5

    .line 216
    .line 217
    invoke-direct/range {v12 .. v18}, LSb/B5$c;-><init>(Lz1/X;Lz1/X;IIZF)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    move-object v3, v12

    .line 224
    :cond_8
    check-cast v3, LSb/B5$c;

    .line 225
    .line 226
    invoke-interface {v11}, Lz0/n;->J()V

    .line 227
    .line 228
    .line 229
    invoke-interface {v11}, Lz0/n;->J()V

    .line 230
    .line 231
    .line 232
    :goto_4
    invoke-interface {v11}, Lz0/n;->J()V

    .line 233
    .line 234
    .line 235
    goto :goto_5

    .line 236
    :cond_9
    const v1, -0x5f4e0994

    .line 237
    .line 238
    .line 239
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 240
    .line 241
    .line 242
    const/4 v1, 0x6

    .line 243
    invoke-static {v11, v1}, LSb/B5$b;->a(Lz0/n;I)LSb/B5$a;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    goto :goto_4

    .line 248
    :goto_5
    invoke-interface {v11}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 252
    .line 253
    const-string v2, "com.apple.android.music:id/recycler_view"

    .line 254
    .line 255
    invoke-static {v1, v2, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    const/high16 v2, 0x3f800000    # 1.0f

    .line 260
    .line 261
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    const v1, 0xf07b4dc

    .line 266
    .line 267
    .line 268
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 269
    .line 270
    .line 271
    iget-object v13, v0, Ly7/t;->c:Ljava/util/List;

    .line 272
    .line 273
    invoke-interface {v11, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    iget-object v4, v0, Ly7/t;->d:LU4/e;

    .line 278
    .line 279
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    or-int/2addr v1, v4

    .line 284
    iget-object v4, v0, Ly7/t;->e:Lz0/t0;

    .line 285
    .line 286
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    or-int/2addr v1, v4

    .line 291
    iget-object v4, v0, Ly7/t;->f:LWb/s;

    .line 292
    .line 293
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v4

    .line 297
    or-int/2addr v1, v4

    .line 298
    iget-object v4, v0, Ly7/t;->g:LSb/z5;

    .line 299
    .line 300
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    or-int/2addr v1, v4

    .line 305
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    or-int/2addr v1, v4

    .line 310
    iget-boolean v4, v0, Ly7/t;->h:Z

    .line 311
    .line 312
    invoke-interface {v11, v4}, Lz0/n;->c(Z)Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    or-int/2addr v1, v4

    .line 317
    iget-object v4, v0, Ly7/t;->j:LD7/q;

    .line 318
    .line 319
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    or-int/2addr v1, v5

    .line 324
    iget-object v5, v0, Ly7/t;->k:LD7/r;

    .line 325
    .line 326
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v7

    .line 330
    or-int/2addr v1, v7

    .line 331
    iget-object v7, v0, Ly7/t;->l:Loi/l;

    .line 332
    .line 333
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v7

    .line 337
    or-int/2addr v1, v7

    .line 338
    iget-object v7, v0, Ly7/t;->x:Loi/p;

    .line 339
    .line 340
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    or-int/2addr v1, v7

    .line 345
    iget-object v7, v0, Ly7/t;->y:Loi/p;

    .line 346
    .line 347
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    or-int/2addr v1, v7

    .line 352
    iget-object v7, v0, Ly7/t;->H:Loi/p;

    .line 353
    .line 354
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    or-int/2addr v1, v7

    .line 359
    iget-object v7, v0, Ly7/t;->L:LH0/h;

    .line 360
    .line 361
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v7

    .line 365
    or-int/2addr v1, v7

    .line 366
    iget-object v7, v0, Ly7/t;->M:Loi/l;

    .line 367
    .line 368
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v7

    .line 372
    or-int/2addr v1, v7

    .line 373
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    if-nez v1, :cond_a

    .line 378
    .line 379
    if-ne v7, v6, :cond_b

    .line 380
    .line 381
    :cond_a
    new-instance v12, Ly7/p;

    .line 382
    .line 383
    iget-object v1, v0, Ly7/t;->l:Loi/l;

    .line 384
    .line 385
    iget-object v6, v0, Ly7/t;->x:Loi/p;

    .line 386
    .line 387
    iget-object v14, v0, Ly7/t;->d:LU4/e;

    .line 388
    .line 389
    iget-object v15, v0, Ly7/t;->H:Loi/p;

    .line 390
    .line 391
    iget-object v7, v0, Ly7/t;->L:LH0/h;

    .line 392
    .line 393
    iget-object v8, v0, Ly7/t;->M:Loi/l;

    .line 394
    .line 395
    iget-object v9, v0, Ly7/t;->f:LWb/s;

    .line 396
    .line 397
    iget-object v10, v0, Ly7/t;->g:LSb/z5;

    .line 398
    .line 399
    move-object/from16 v24, v1

    .line 400
    .line 401
    iget-boolean v1, v0, Ly7/t;->h:Z

    .line 402
    .line 403
    move/from16 v21, v1

    .line 404
    .line 405
    iget-object v1, v0, Ly7/t;->y:Loi/p;

    .line 406
    .line 407
    move-object/from16 v26, v1

    .line 408
    .line 409
    iget-object v1, v0, Ly7/t;->e:Lz0/t0;

    .line 410
    .line 411
    move-object/from16 v27, v1

    .line 412
    .line 413
    move-object/from16 v20, v3

    .line 414
    .line 415
    move-object/from16 v22, v4

    .line 416
    .line 417
    move-object/from16 v23, v5

    .line 418
    .line 419
    move-object/from16 v25, v6

    .line 420
    .line 421
    move-object/from16 v16, v7

    .line 422
    .line 423
    move-object/from16 v17, v8

    .line 424
    .line 425
    move-object/from16 v18, v9

    .line 426
    .line 427
    move-object/from16 v19, v10

    .line 428
    .line 429
    invoke-direct/range {v12 .. v27}, Ly7/p;-><init>(Ljava/util/List;LU4/e;Loi/p;LH0/h;Loi/l;LWb/s;LSb/z5;LSb/B5;ZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/t0;)V

    .line 430
    .line 431
    .line 432
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    move-object v7, v12

    .line 436
    :cond_b
    move-object v10, v7

    .line 437
    check-cast v10, Loi/l;

    .line 438
    .line 439
    invoke-interface {v11}, Lz0/n;->J()V

    .line 440
    .line 441
    .line 442
    iget-object v3, v0, Ly7/t;->a:LU/L;

    .line 443
    .line 444
    iget-object v4, v0, Ly7/t;->b:LS/T0;

    .line 445
    .line 446
    const/4 v12, 0x0

    .line 447
    const/16 v13, 0x1f8

    .line 448
    .line 449
    const/4 v5, 0x0

    .line 450
    const/4 v6, 0x0

    .line 451
    const/4 v7, 0x0

    .line 452
    const/4 v8, 0x0

    .line 453
    const/4 v9, 0x0

    .line 454
    invoke-static/range {v2 .. v13}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 455
    .line 456
    .line 457
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 458
    .line 459
    return-object v0
.end method
