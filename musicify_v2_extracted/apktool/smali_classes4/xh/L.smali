.class public final Lxh/L;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;


# direct methods
.method public constructor <init>(LH0/h;LH0/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/L;->a:LH0/h;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/L;->b:LH0/h;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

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
    and-int/lit8 v2, v2, 0xb

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v3, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const v4, -0x1cd0f17e

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v4}, Lz0/n;->z(I)V

    .line 44
    .line 45
    .line 46
    sget-object v4, LS/e;->c:LS/e$l;

    .line 47
    .line 48
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    invoke-static {v4, v5, v1, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const v5, -0x4ee9b9da

    .line 56
    .line 57
    .line 58
    invoke-interface {v1, v5}, Lz0/n;->z(I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Lz0/n;->K()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 70
    .line 71
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 75
    .line 76
    new-instance v10, Lm1/K;

    .line 77
    .line 78
    invoke-direct {v10, v3}, Lm1/K;-><init>(LO0/i;)V

    .line 79
    .line 80
    .line 81
    new-instance v3, LH0/h;

    .line 82
    .line 83
    const v11, -0x1e7bef81

    .line 84
    .line 85
    .line 86
    const/4 v12, 0x1

    .line 87
    invoke-direct {v3, v11, v10, v12}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    if-eqz v10, :cond_c

    .line 95
    .line 96
    invoke-interface {v1}, Lz0/n;->G()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 100
    .line 101
    .line 102
    move-result v10

    .line 103
    if-eqz v10, :cond_2

    .line 104
    .line 105
    invoke-interface {v1, v9}, Lz0/n;->H(Loi/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 110
    .line 111
    .line 112
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 113
    .line 114
    invoke-static {v4, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 118
    .line 119
    invoke-static {v8, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 123
    .line 124
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 125
    .line 126
    .line 127
    move-result v14

    .line 128
    if-nez v14, :cond_3

    .line 129
    .line 130
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    if-nez v14, :cond_4

    .line 143
    .line 144
    :cond_3
    invoke-static {v7, v1, v7, v8}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 145
    .line 146
    .line 147
    :cond_4
    new-instance v7, Lz0/j1;

    .line 148
    .line 149
    invoke-direct {v7, v1}, Lz0/j1;-><init>(Lz0/n;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    invoke-virtual {v3, v7, v1, v14}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    const v3, 0x7ab4aae9

    .line 160
    .line 161
    .line 162
    invoke-interface {v1, v3}, Lz0/n;->z(I)V

    .line 163
    .line 164
    .line 165
    sget-object v7, LS/B;->a:LS/B;

    .line 166
    .line 167
    const v14, -0xcd459e3

    .line 168
    .line 169
    .line 170
    invoke-interface {v1, v14}, Lz0/n;->z(I)V

    .line 171
    .line 172
    .line 173
    iget-object v14, v0, Lxh/L;->a:LH0/h;

    .line 174
    .line 175
    sget-object v15, LO0/c$a;->n:LO0/e$a;

    .line 176
    .line 177
    invoke-virtual {v7, v2, v15}, LS/B;->b(LO0/i;LO0/e$a;)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    const v15, 0x2bb5b5d7

    .line 182
    .line 183
    .line 184
    invoke-interface {v1, v15}, Lz0/n;->z(I)V

    .line 185
    .line 186
    .line 187
    sget-object v15, LO0/c$a;->a:LO0/e;

    .line 188
    .line 189
    sget-object v16, LS/l;->a:LF/K;

    .line 190
    .line 191
    invoke-virtual {v15, v15}, LO0/e;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v16

    .line 195
    if-eqz v16, :cond_5

    .line 196
    .line 197
    const v15, 0xe903737

    .line 198
    .line 199
    .line 200
    invoke-interface {v1, v15}, Lz0/n;->P(I)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v1}, Lz0/n;->J()V

    .line 204
    .line 205
    .line 206
    sget-object v15, LS/l;->c:LS/o;

    .line 207
    .line 208
    const/16 p1, 0x0

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_5
    const/16 p1, 0x0

    .line 212
    .line 213
    const v13, 0xe90f175

    .line 214
    .line 215
    .line 216
    invoke-interface {v1, v13}, Lz0/n;->P(I)V

    .line 217
    .line 218
    .line 219
    invoke-interface {v1, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v13

    .line 223
    invoke-interface {v1, v6}, Lz0/n;->c(Z)Z

    .line 224
    .line 225
    .line 226
    move-result v16

    .line 227
    or-int v13, v13, v16

    .line 228
    .line 229
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    if-nez v13, :cond_6

    .line 234
    .line 235
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 236
    .line 237
    if-ne v3, v13, :cond_7

    .line 238
    .line 239
    :cond_6
    new-instance v3, LS/o;

    .line 240
    .line 241
    invoke-direct {v3, v15, v6}, LS/o;-><init>(LO0/c;Z)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_7
    move-object v15, v3

    .line 248
    check-cast v15, LS/o;

    .line 249
    .line 250
    invoke-interface {v1}, Lz0/n;->J()V

    .line 251
    .line 252
    .line 253
    :goto_2
    invoke-interface {v1, v5}, Lz0/n;->z(I)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v1}, Lz0/n;->K()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    new-instance v13, Lm1/K;

    .line 265
    .line 266
    invoke-direct {v13, v2}, Lm1/K;-><init>(LO0/i;)V

    .line 267
    .line 268
    .line 269
    new-instance v2, LH0/h;

    .line 270
    .line 271
    invoke-direct {v2, v11, v13, v12}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    if-eqz v11, :cond_b

    .line 279
    .line 280
    invoke-interface {v1}, Lz0/n;->G()V

    .line 281
    .line 282
    .line 283
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    if-eqz v11, :cond_8

    .line 288
    .line 289
    invoke-interface {v1, v9}, Lz0/n;->H(Loi/a;)V

    .line 290
    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_8
    invoke-interface {v1}, Lz0/n;->r()V

    .line 294
    .line 295
    .line 296
    :goto_3
    invoke-static {v15, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 297
    .line 298
    .line 299
    invoke-static {v5, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 300
    .line 301
    .line 302
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    if-nez v4, :cond_9

    .line 307
    .line 308
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    if-nez v4, :cond_a

    .line 321
    .line 322
    :cond_9
    invoke-static {v3, v1, v3, v8}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 323
    .line 324
    .line 325
    :cond_a
    new-instance v3, Lz0/j1;

    .line 326
    .line 327
    invoke-direct {v3, v1}, Lz0/j1;-><init>(Lz0/n;)V

    .line 328
    .line 329
    .line 330
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-virtual {v2, v3, v1, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    const v2, 0x7ab4aae9

    .line 338
    .line 339
    .line 340
    invoke-interface {v1, v2}, Lz0/n;->z(I)V

    .line 341
    .line 342
    .line 343
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {v14, v1, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    invoke-interface {v1}, Lz0/n;->N()V

    .line 351
    .line 352
    .line 353
    invoke-interface {v1}, Lz0/n;->u()V

    .line 354
    .line 355
    .line 356
    invoke-interface {v1}, Lz0/n;->N()V

    .line 357
    .line 358
    .line 359
    invoke-interface {v1}, Lz0/n;->N()V

    .line 360
    .line 361
    .line 362
    invoke-interface {v1}, Lz0/n;->N()V

    .line 363
    .line 364
    .line 365
    const/4 v2, 0x6

    .line 366
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    iget-object v0, v0, Lxh/L;->b:LH0/h;

    .line 371
    .line 372
    invoke-virtual {v0, v7, v1, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    invoke-interface {v1}, Lz0/n;->N()V

    .line 376
    .line 377
    .line 378
    invoke-interface {v1}, Lz0/n;->u()V

    .line 379
    .line 380
    .line 381
    invoke-interface {v1}, Lz0/n;->N()V

    .line 382
    .line 383
    .line 384
    invoke-interface {v1}, Lz0/n;->N()V

    .line 385
    .line 386
    .line 387
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 388
    .line 389
    return-object v0

    .line 390
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 391
    .line 392
    .line 393
    throw p1

    .line 394
    :cond_c
    const/16 p1, 0x0

    .line 395
    .line 396
    invoke-static {}, LNj/K;->g()V

    .line 397
    .line 398
    .line 399
    throw p1
.end method
