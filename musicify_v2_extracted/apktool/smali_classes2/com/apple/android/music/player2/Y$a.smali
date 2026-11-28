.class public final Lcom/apple/android/music/player2/Y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/Y;->a(Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LU1/x;

.field public final synthetic c:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:J

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:J

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic x:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic y:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLU1/x;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/player2/Y$a;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/player2/Y$a;->b:LU1/x;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/player2/Y$a;->c:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/player2/Y$a;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-wide p6, p0, Lcom/apple/android/music/player2/Y$a;->e:J

    .line 13
    .line 14
    iput-object p8, p0, Lcom/apple/android/music/player2/Y$a;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-wide p9, p0, Lcom/apple/android/music/player2/Y$a;->g:J

    .line 17
    .line 18
    iput-object p11, p0, Lcom/apple/android/music/player2/Y$a;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p12, p0, Lcom/apple/android/music/player2/Y$a;->j:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p13, p0, Lcom/apple/android/music/player2/Y$a;->k:Loi/a;

    .line 23
    .line 24
    iput-object p14, p0, Lcom/apple/android/music/player2/Y$a;->l:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p15, p0, Lcom/apple/android/music/player2/Y$a;->x:Loi/a;

    .line 27
    .line 28
    move-object/from16 p1, p16

    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/player2/Y$a;->y:Lz0/t0;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, LH/U;

    .line 6
    .line 7
    move-object/from16 v15, p2

    .line 8
    .line 9
    check-cast v15, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v1, p3

    .line 12
    .line 13
    check-cast v1, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v1, "$this$AnimatedVisibility"

    .line 19
    .line 20
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x3

    .line 27
    invoke-static {v3, v4}, LH/p0;->e(LI/E;I)LH/N0;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-static {v3, v4}, LH/p0;->f(LI/E;I)LH/P0;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-interface {v2, v1, v5, v4}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 40
    .line 41
    iget-wide v6, v0, Lcom/apple/android/music/player2/Y$a;->a:J

    .line 42
    .line 43
    invoke-static {v4, v6, v7, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    const/high16 v5, 0x3f800000    # 1.0f

    .line 48
    .line 49
    invoke-static {v4, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-static {v4, v15, v6}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {v1, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const v5, -0x7721566b

    .line 62
    .line 63
    .line 64
    invoke-interface {v15, v5}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 72
    .line 73
    if-ne v5, v7, :cond_0

    .line 74
    .line 75
    new-instance v5, Lz0/B0;

    .line 76
    .line 77
    const-wide/16 v8, 0x0

    .line 78
    .line 79
    invoke-direct {v5, v8, v9}, Lz0/B0;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v15, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    check-cast v5, Lz0/s0;

    .line 86
    .line 87
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    if-ne v5, v7, :cond_1

    .line 92
    .line 93
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    sget-object v8, Lz0/v0;->a:Lz0/v0;

    .line 96
    .line 97
    new-instance v9, Lz0/C0;

    .line 98
    .line 99
    invoke-direct {v9, v5, v8}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v15, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    move-object v5, v9

    .line 106
    :cond_1
    check-cast v5, Lz0/t0;

    .line 107
    .line 108
    sget-object v8, Lp1/o0;->h:Lz0/E1;

    .line 109
    .line 110
    invoke-interface {v15, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    check-cast v8, LO1/c;

    .line 115
    .line 116
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    if-ne v9, v7, :cond_2

    .line 121
    .line 122
    new-instance v9, LU1/F;

    .line 123
    .line 124
    invoke-direct {v9, v8}, LU1/F;-><init>(LO1/c;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v15, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_2
    check-cast v9, LU1/F;

    .line 131
    .line 132
    invoke-interface {v15, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    iget-object v10, v0, Lcom/apple/android/music/player2/Y$a;->b:LU1/x;

    .line 137
    .line 138
    invoke-interface {v15, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v11

    .line 142
    or-int/2addr v8, v11

    .line 143
    const/16 v11, 0x101

    .line 144
    .line 145
    invoke-interface {v15, v11}, Lz0/n;->e(I)Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    or-int/2addr v8, v11

    .line 150
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    if-nez v8, :cond_3

    .line 155
    .line 156
    if-ne v11, v7, :cond_4

    .line 157
    .line 158
    :cond_3
    new-instance v11, Lcom/apple/android/music/player2/T;

    .line 159
    .line 160
    invoke-direct {v11, v5, v9, v10}, Lcom/apple/android/music/player2/T;-><init>(Lz0/t0;LU1/F;LU1/x;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v15, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_4
    check-cast v11, Lm1/a0;

    .line 167
    .line 168
    instance-of v8, v10, LU1/C;

    .line 169
    .line 170
    if-eqz v8, :cond_5

    .line 171
    .line 172
    check-cast v10, LU1/C;

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_5
    move-object v10, v3

    .line 176
    :goto_0
    iput-object v10, v9, LU1/F;->a:LU1/C;

    .line 177
    .line 178
    if-eqz v10, :cond_6

    .line 179
    .line 180
    invoke-interface {v10}, LU1/C;->a()V

    .line 181
    .line 182
    .line 183
    :cond_6
    iget v8, v9, LU1/F;->i:F

    .line 184
    .line 185
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    iget-object v10, v0, Lcom/apple/android/music/player2/Y$a;->c:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 190
    .line 191
    move-object v14, v3

    .line 192
    iget-object v3, v0, Lcom/apple/android/music/player2/Y$a;->d:Ljava/lang/String;

    .line 193
    .line 194
    iget-wide v12, v0, Lcom/apple/android/music/player2/Y$a;->e:J

    .line 195
    .line 196
    move-object/from16 p3, v14

    .line 197
    .line 198
    iget-object v14, v0, Lcom/apple/android/music/player2/Y$a;->f:Ljava/lang/String;

    .line 199
    .line 200
    move-object/from16 v16, v7

    .line 201
    .line 202
    iget-wide v6, v0, Lcom/apple/android/music/player2/Y$a;->g:J

    .line 203
    .line 204
    move-object/from16 v17, v2

    .line 205
    .line 206
    iget-object v2, v0, Lcom/apple/android/music/player2/Y$a;->h:Ljava/lang/String;

    .line 207
    .line 208
    move-object/from16 v18, v10

    .line 209
    .line 210
    iget-object v10, v0, Lcom/apple/android/music/player2/Y$a;->j:Ljava/lang/String;

    .line 211
    .line 212
    move-object/from16 v19, v11

    .line 213
    .line 214
    iget-object v11, v0, Lcom/apple/android/music/player2/Y$a;->k:Loi/a;

    .line 215
    .line 216
    move-wide/from16 v20, v12

    .line 217
    .line 218
    iget-object v12, v0, Lcom/apple/android/music/player2/Y$a;->l:Ljava/lang/String;

    .line 219
    .line 220
    iget-object v13, v0, Lcom/apple/android/music/player2/Y$a;->x:Loi/a;

    .line 221
    .line 222
    iget-object v0, v0, Lcom/apple/android/music/player2/Y$a;->y:Lz0/t0;

    .line 223
    .line 224
    if-nez v8, :cond_d

    .line 225
    .line 226
    const v5, -0x770bb568

    .line 227
    .line 228
    .line 229
    invoke-interface {v15, v5}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    iget v5, v9, LU1/F;->i:F

    .line 233
    .line 234
    invoke-static {v4, v5, v5}, LF3/m;->I(LO0/i;FF)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 239
    .line 240
    const/4 v8, 0x0

    .line 241
    invoke-static {v5, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-interface {v15}, Lz0/n;->K()I

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    move-object/from16 p0, v0

    .line 250
    .line 251
    invoke-interface {v15}, Lz0/n;->q()Lz0/J0;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    sget-object v22, Lo1/g;->I:Lo1/g$a;

    .line 260
    .line 261
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    move-object/from16 v22, v2

    .line 265
    .line 266
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 267
    .line 268
    invoke-interface {v15}, Lz0/n;->k()Lz0/c;

    .line 269
    .line 270
    .line 271
    move-result-object v23

    .line 272
    if-eqz v23, :cond_c

    .line 273
    .line 274
    invoke-interface {v15}, Lz0/n;->G()V

    .line 275
    .line 276
    .line 277
    invoke-interface {v15}, Lz0/n;->g()Z

    .line 278
    .line 279
    .line 280
    move-result v23

    .line 281
    if-eqz v23, :cond_7

    .line 282
    .line 283
    invoke-interface {v15, v2}, Lz0/n;->H(Loi/a;)V

    .line 284
    .line 285
    .line 286
    goto :goto_1

    .line 287
    :cond_7
    invoke-interface {v15}, Lz0/n;->r()V

    .line 288
    .line 289
    .line 290
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 291
    .line 292
    invoke-static {v5, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 296
    .line 297
    invoke-static {v0, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 298
    .line 299
    .line 300
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 301
    .line 302
    invoke-interface {v15}, Lz0/n;->g()Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    if-nez v2, :cond_8

    .line 307
    .line 308
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-nez v2, :cond_9

    .line 321
    .line 322
    :cond_8
    invoke-static {v8, v15, v8, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 323
    .line 324
    .line 325
    :cond_9
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 326
    .line 327
    invoke-static {v1, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v15, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    if-nez v0, :cond_a

    .line 339
    .line 340
    move-object/from16 v0, v16

    .line 341
    .line 342
    if-ne v1, v0, :cond_b

    .line 343
    .line 344
    :cond_a
    new-instance v1, Lcom/apple/android/music/player2/U;

    .line 345
    .line 346
    invoke-direct {v1, v9}, Lcom/apple/android/music/player2/U;-><init>(LU1/F;)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v15, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    :cond_b
    check-cast v1, Loi/l;

    .line 353
    .line 354
    const/4 v8, 0x0

    .line 355
    invoke-static {v4, v8, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    move-object v1, v0

    .line 360
    new-instance v0, Lcom/apple/android/music/player2/V;

    .line 361
    .line 362
    move-object/from16 v25, v1

    .line 363
    .line 364
    move-wide v7, v6

    .line 365
    move-object v6, v14

    .line 366
    move-object/from16 v2, v17

    .line 367
    .line 368
    move-object/from16 v1, v18

    .line 369
    .line 370
    move-object/from16 v24, v19

    .line 371
    .line 372
    move-wide/from16 v4, v20

    .line 373
    .line 374
    move-object/from16 v9, v22

    .line 375
    .line 376
    move-object/from16 v14, p0

    .line 377
    .line 378
    invoke-direct/range {v0 .. v14}, Lcom/apple/android/music/player2/V;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;LH/U;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V

    .line 379
    .line 380
    .line 381
    const v1, 0x436e65b9

    .line 382
    .line 383
    .line 384
    const/4 v2, 0x1

    .line 385
    invoke-static {v1, v2, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v1, v24

    .line 390
    .line 391
    move-object/from16 v2, v25

    .line 392
    .line 393
    const/16 v3, 0x30

    .line 394
    .line 395
    invoke-static {v2, v0, v1, v15, v3}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 396
    .line 397
    .line 398
    invoke-interface {v15}, Lz0/n;->u()V

    .line 399
    .line 400
    .line 401
    invoke-interface {v15}, Lz0/n;->J()V

    .line 402
    .line 403
    .line 404
    move-object v2, v15

    .line 405
    goto/16 :goto_2

    .line 406
    .line 407
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 408
    .line 409
    .line 410
    throw p3

    .line 411
    :cond_d
    move-object/from16 v1, v16

    .line 412
    .line 413
    move-object/from16 v16, v0

    .line 414
    .line 415
    move-object v0, v1

    .line 416
    move-object/from16 v22, v2

    .line 417
    .line 418
    move-object v8, v10

    .line 419
    move-object/from16 v1, v19

    .line 420
    .line 421
    move-wide/from16 v29, v6

    .line 422
    .line 423
    move-object v6, v3

    .line 424
    move-object v7, v14

    .line 425
    const/16 v3, 0x30

    .line 426
    .line 427
    move-object v14, v13

    .line 428
    move-object v13, v12

    .line 429
    move-object v12, v11

    .line 430
    move-wide/from16 v10, v29

    .line 431
    .line 432
    const v2, -0x77052be4

    .line 433
    .line 434
    .line 435
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 436
    .line 437
    .line 438
    invoke-interface {v15, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v2

    .line 442
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    if-nez v2, :cond_e

    .line 447
    .line 448
    if-ne v3, v0, :cond_f

    .line 449
    .line 450
    :cond_e
    new-instance v3, Lcom/apple/android/music/player2/W;

    .line 451
    .line 452
    invoke-direct {v3, v9}, Lcom/apple/android/music/player2/W;-><init>(LU1/F;)V

    .line 453
    .line 454
    .line 455
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_f
    check-cast v3, Loi/l;

    .line 459
    .line 460
    const/4 v0, 0x0

    .line 461
    invoke-static {v4, v0, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    move-object v2, v0

    .line 466
    new-instance v0, Lcom/apple/android/music/player2/X;

    .line 467
    .line 468
    move-wide v3, v10

    .line 469
    move-object v11, v8

    .line 470
    move-wide v8, v3

    .line 471
    move-object/from16 v27, v1

    .line 472
    .line 473
    move-object/from16 v28, v2

    .line 474
    .line 475
    move-object v1, v5

    .line 476
    move-object v4, v6

    .line 477
    move-object/from16 v26, v15

    .line 478
    .line 479
    move-object/from16 v15, v16

    .line 480
    .line 481
    move-object/from16 v3, v17

    .line 482
    .line 483
    move-object/from16 v2, v18

    .line 484
    .line 485
    move-wide/from16 v5, v20

    .line 486
    .line 487
    move-object/from16 v10, v22

    .line 488
    .line 489
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/player2/X;-><init>(Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;LH/U;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V

    .line 490
    .line 491
    .line 492
    const v1, -0xc5e6444

    .line 493
    .line 494
    .line 495
    move-object/from16 v2, v26

    .line 496
    .line 497
    const/4 v3, 0x1

    .line 498
    invoke-static {v1, v3, v0, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    move-object/from16 v1, v27

    .line 503
    .line 504
    move-object/from16 v4, v28

    .line 505
    .line 506
    const/16 v3, 0x30

    .line 507
    .line 508
    invoke-static {v4, v0, v1, v2, v3}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 509
    .line 510
    .line 511
    invoke-interface {v2}, Lz0/n;->J()V

    .line 512
    .line 513
    .line 514
    :goto_2
    invoke-interface {v2}, Lz0/n;->J()V

    .line 515
    .line 516
    .line 517
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 518
    .line 519
    return-object v0
.end method
