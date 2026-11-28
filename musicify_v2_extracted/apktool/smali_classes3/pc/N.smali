.class public final Lpc/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lmc/a;

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lmc/a;FFLjava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/t0;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/N;->a:Lmc/a;

    .line 5
    .line 6
    iput p2, p0, Lpc/N;->b:F

    .line 7
    .line 8
    iput p3, p0, Lpc/N;->c:F

    .line 9
    .line 10
    iput-object p4, p0, Lpc/N;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lpc/N;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lpc/N;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lpc/N;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lpc/N;->h:Landroid/content/Context;

    .line 19
    .line 20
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
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v5, p2

    .line 8
    .line 9
    check-cast v5, Lz0/n;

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
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v2, 0x2e85128e

    .line 24
    .line 25
    .line 26
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    sget-object v2, LX2/j;->a:Lz0/E1;

    .line 30
    .line 31
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, LO1/h;

    .line 36
    .line 37
    iget-wide v2, v2, LO1/h;->a:J

    .line 38
    .line 39
    invoke-static {v2, v3}, LO1/h;->c(J)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    sget v3, Loc/b;->i:F

    .line 44
    .line 45
    invoke-static {v2, v3}, LO1/f;->a(FF)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    sget-object v9, LX2/s$a;->a:LX2/s$a;

    .line 50
    .line 51
    const/4 v12, 0x0

    .line 52
    iget v13, v0, Lpc/N;->b:F

    .line 53
    .line 54
    const/4 v14, 0x1

    .line 55
    iget-object v15, v0, Lpc/N;->a:Lmc/a;

    .line 56
    .line 57
    if-ltz v2, :cond_3

    .line 58
    .line 59
    instance-of v2, v15, Lmc/o;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    move-object v2, v15

    .line 65
    check-cast v2, Lmc/o;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    move-object v2, v3

    .line 69
    :goto_0
    if-eqz v2, :cond_1

    .line 70
    .line 71
    iget-object v3, v2, Lmc/o;->h:Ljava/lang/Integer;

    .line 72
    .line 73
    :cond_1
    if-nez v3, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    add-int/2addr v2, v14

    .line 81
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    sget v3, Loc/b;->q:F

    .line 86
    .line 87
    mul-float/2addr v3, v13

    .line 88
    sget-object v4, Loc/c;->c:Ll3/f;

    .line 89
    .line 90
    sget-object v6, LX2/j;->e:Lz0/E1;

    .line 91
    .line 92
    invoke-interface {v5, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    check-cast v6, Lf3/a;

    .line 97
    .line 98
    iget-object v6, v6, Lf3/a;->t:Lm3/a;

    .line 99
    .line 100
    invoke-static {v4, v6, v5, v12}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v9, v3}, Lg3/B;->f(LX2/s;F)LX2/s;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-static {v3}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    move-object v6, v5

    .line 113
    const/4 v5, 0x0

    .line 114
    const/4 v7, 0x0

    .line 115
    const/16 v8, 0x8

    .line 116
    .line 117
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 118
    .line 119
    .line 120
    move-object v5, v6

    .line 121
    sget v2, Loc/b;->m:F

    .line 122
    .line 123
    invoke-static {v9, v2}, Lg3/B;->f(LX2/s;F)LX2/s;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2, v5, v12}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 128
    .line 129
    .line 130
    :cond_3
    :goto_1
    invoke-interface {v5}, Lz0/n;->J()V

    .line 131
    .line 132
    .line 133
    sget v8, Loc/b;->m:F

    .line 134
    .line 135
    move-object v6, v9

    .line 136
    const/4 v9, 0x0

    .line 137
    const/4 v11, 0x5

    .line 138
    const/4 v7, 0x0

    .line 139
    move v10, v8

    .line 140
    invoke-static/range {v6 .. v11}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    move-object v9, v6

    .line 145
    new-instance v3, Lpc/K;

    .line 146
    .line 147
    iget v4, v0, Lpc/N;->c:F

    .line 148
    .line 149
    invoke-direct {v3, v4, v15}, Lpc/K;-><init>(FLmc/a;)V

    .line 150
    .line 151
    .line 152
    const v4, 0x4fd75a61

    .line 153
    .line 154
    .line 155
    invoke-static {v4, v14, v3, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    const/4 v3, 0x0

    .line 160
    const/16 v6, 0x180

    .line 161
    .line 162
    const/4 v7, 0x2

    .line 163
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 164
    .line 165
    .line 166
    invoke-static {v9}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 167
    .line 168
    .line 169
    move-result-object v16

    .line 170
    sget v17, Loc/b;->l:F

    .line 171
    .line 172
    sget v19, Loc/b;->o:F

    .line 173
    .line 174
    const/16 v20, 0x0

    .line 175
    .line 176
    const/16 v21, 0xa

    .line 177
    .line 178
    const/16 v18, 0x0

    .line 179
    .line 180
    invoke-static/range {v16 .. v21}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-interface {v1, v2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    new-instance v1, Lpc/L;

    .line 189
    .line 190
    iget-object v3, v0, Lpc/N;->d:Ljava/lang/String;

    .line 191
    .line 192
    iget-object v4, v0, Lpc/N;->e:Ljava/lang/String;

    .line 193
    .line 194
    invoke-direct {v1, v3, v15, v4, v13}, Lpc/L;-><init>(Ljava/lang/String;Lmc/a;Ljava/lang/String;F)V

    .line 195
    .line 196
    .line 197
    const v3, -0x750dcb7

    .line 198
    .line 199
    .line 200
    invoke-static {v3, v14, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    const/16 v7, 0xc00

    .line 205
    .line 206
    const/4 v8, 0x4

    .line 207
    const/4 v3, 0x1

    .line 208
    const/4 v4, 0x0

    .line 209
    move-object v6, v5

    .line 210
    move-object v5, v1

    .line 211
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 212
    .line 213
    .line 214
    move-object v5, v6

    .line 215
    iget-object v1, v0, Lpc/N;->f:Lz0/t0;

    .line 216
    .line 217
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    check-cast v1, Ljava/lang/Boolean;

    .line 222
    .line 223
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_4

    .line 228
    .line 229
    invoke-interface {v15}, Lmc/a;->isActive()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_4

    .line 234
    .line 235
    move v12, v14

    .line 236
    :cond_4
    iget-object v1, v0, Lpc/N;->g:Lz0/t0;

    .line 237
    .line 238
    if-eqz v12, :cond_6

    .line 239
    .line 240
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    check-cast v2, Lmc/O$d;

    .line 245
    .line 246
    iget-boolean v2, v2, Lmc/O$d;->i:Z

    .line 247
    .line 248
    if-eqz v2, :cond_5

    .line 249
    .line 250
    const v2, 0x7f080354

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_5
    const v2, 0x7f080356

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_6
    const v2, 0x7f080355

    .line 259
    .line 260
    .line 261
    :goto_2
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 262
    .line 263
    if-nez v12, :cond_a

    .line 264
    .line 265
    instance-of v4, v15, Lmc/E;

    .line 266
    .line 267
    if-eqz v4, :cond_7

    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_7
    const v4, -0x5da3c67f

    .line 271
    .line 272
    .line 273
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 274
    .line 275
    .line 276
    const v4, 0x2e871f7a

    .line 277
    .line 278
    .line 279
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v5, v15}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    if-nez v4, :cond_8

    .line 291
    .line 292
    if-ne v6, v3, :cond_9

    .line 293
    .line 294
    :cond_8
    new-instance v6, LSa/r;

    .line 295
    .line 296
    const/16 v3, 0x8

    .line 297
    .line 298
    invoke-direct {v6, v15, v3}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v5, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    :cond_9
    check-cast v6, Loi/a;

    .line 305
    .line 306
    invoke-interface {v5}, Lz0/n;->J()V

    .line 307
    .line 308
    .line 309
    invoke-static {v6, v5}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-interface {v5}, Lz0/n;->J()V

    .line 314
    .line 315
    .line 316
    goto :goto_4

    .line 317
    :cond_a
    :goto_3
    const v4, -0x5da82cca

    .line 318
    .line 319
    .line 320
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 321
    .line 322
    .line 323
    const v4, 0x2e86fb25

    .line 324
    .line 325
    .line 326
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    if-ne v4, v3, :cond_b

    .line 334
    .line 335
    new-instance v4, LSa/U;

    .line 336
    .line 337
    const/4 v3, 0x3

    .line 338
    invoke-direct {v4, v3}, LSa/U;-><init>(I)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v5, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    :cond_b
    check-cast v4, Loi/a;

    .line 345
    .line 346
    invoke-interface {v5}, Lz0/n;->J()V

    .line 347
    .line 348
    .line 349
    invoke-static {v4, v5}, LE1/s;->c(Loi/a;Lz0/n;)LY2/e;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    invoke-interface {v5}, Lz0/n;->J()V

    .line 354
    .line 355
    .line 356
    :goto_4
    invoke-static {v9, v3}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-static {v3, v10}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    sget v4, Loc/b;->p:F

    .line 365
    .line 366
    invoke-static {v3, v4}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    new-instance v4, Lpc/M;

    .line 371
    .line 372
    iget-object v0, v0, Lpc/N;->h:Landroid/content/Context;

    .line 373
    .line 374
    invoke-direct {v4, v2, v0, v12, v1}, Lpc/M;-><init>(ILandroid/content/Context;ZLz0/t0;)V

    .line 375
    .line 376
    .line 377
    const v0, 0x5a41844f

    .line 378
    .line 379
    .line 380
    invoke-static {v0, v14, v4, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    move-object v2, v3

    .line 385
    const/4 v3, 0x0

    .line 386
    const/16 v6, 0x180

    .line 387
    .line 388
    const/4 v7, 0x2

    .line 389
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 390
    .line 391
    .line 392
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 393
    .line 394
    return-object v0
.end method
