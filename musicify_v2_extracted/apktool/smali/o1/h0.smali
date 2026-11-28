.class public final Lo1/h0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/G<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LF/O;->a()LF/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lo1/h0;->a:LF/G;

    .line 6
    .line 7
    return-void
.end method

.method public static final a(LO0/i$c;II)V
    .locals 2

    .line 1
    instance-of v0, p0, Lo1/m;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lo1/m;

    .line 7
    .line 8
    iget v1, v0, Lo1/m;->L:I

    .line 9
    .line 10
    and-int/2addr v1, p1

    .line 11
    invoke-static {p0, v1, p2}, Lo1/h0;->b(LO0/i$c;II)V

    .line 12
    .line 13
    .line 14
    iget p0, v0, Lo1/m;->L:I

    .line 15
    .line 16
    not-int p0, p0

    .line 17
    and-int/2addr p0, p1

    .line 18
    iget-object p1, v0, Lo1/m;->M:LO0/i$c;

    .line 19
    .line 20
    :goto_0
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {p1, p0, p2}, Lo1/h0;->a(LO0/i$c;II)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p1, LO0/i$c;->f:LO0/i$c;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    iget v0, p0, LO0/i$c;->c:I

    .line 30
    .line 31
    and-int/2addr p1, v0

    .line 32
    invoke-static {p0, p1, p2}, Lo1/h0;->b(LO0/i$c;II)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static final b(LO0/i$c;II)V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LO0/i$c;->g2()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    and-int/lit8 v2, p1, 0x2

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    instance-of v2, p0, Lo1/B;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    move-object v2, p0

    .line 22
    check-cast v2, Lo1/B;

    .line 23
    .line 24
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lo1/E;->P()V

    .line 29
    .line 30
    .line 31
    if-ne p2, v0, :cond_1

    .line 32
    .line 33
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lo1/d0;->K1()V

    .line 38
    .line 39
    .line 40
    :cond_1
    and-int/lit16 v2, p1, 0x80

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    if-eq p2, v0, :cond_2

    .line 45
    .line 46
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Lo1/E;->P()V

    .line 51
    .line 52
    .line 53
    :cond_2
    const/high16 v2, 0x400000

    .line 54
    .line 55
    and-int/2addr v2, p1

    .line 56
    const/4 v3, 0x0

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    if-eq p2, v0, :cond_3

    .line 60
    .line 61
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-object v4, Lo1/E;->u0:Lo1/E$c;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Lo1/E;->f0(Z)V

    .line 68
    .line 69
    .line 70
    :cond_3
    and-int/lit16 v2, p1, 0x100

    .line 71
    .line 72
    if-eqz v2, :cond_7

    .line 73
    .line 74
    instance-of v2, p0, Lo1/t;

    .line 75
    .line 76
    if-eqz v2, :cond_7

    .line 77
    .line 78
    if-eq p2, v1, :cond_5

    .line 79
    .line 80
    if-eq p2, v0, :cond_4

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget v4, v2, Lo1/E;->s0:I

    .line 88
    .line 89
    add-int/lit8 v4, v4, -0x1

    .line 90
    .line 91
    invoke-virtual {v2, v4}, Lo1/E;->l0(I)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget v4, v2, Lo1/E;->s0:I

    .line 100
    .line 101
    add-int/2addr v4, v1

    .line 102
    invoke-virtual {v2, v4}, Lo1/E;->l0(I)V

    .line 103
    .line 104
    .line 105
    :goto_0
    if-eq p2, v0, :cond_7

    .line 106
    .line 107
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    iget v0, p2, Lo1/E;->s0:I

    .line 112
    .line 113
    if-eqz v0, :cond_7

    .line 114
    .line 115
    invoke-virtual {p2}, Lo1/E;->C()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_7

    .line 120
    .line 121
    invoke-virtual {p2}, Lo1/E;->D()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_7

    .line 126
    .line 127
    iget-boolean v0, p2, Lo1/E;->r0:Z

    .line 128
    .line 129
    if-eqz v0, :cond_6

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    invoke-static {p2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Landroidx/compose/ui/platform/a;

    .line 137
    .line 138
    invoke-virtual {v0, p2}, Landroidx/compose/ui/platform/a;->J(Lo1/E;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    :goto_1
    and-int/lit8 p2, p1, 0x4

    .line 142
    .line 143
    if-eqz p2, :cond_8

    .line 144
    .line 145
    instance-of p2, p0, Lo1/r;

    .line 146
    .line 147
    if-eqz p2, :cond_8

    .line 148
    .line 149
    move-object p2, p0

    .line 150
    check-cast p2, Lo1/r;

    .line 151
    .line 152
    invoke-static {p2}, Lo1/s;->a(Lo1/r;)V

    .line 153
    .line 154
    .line 155
    :cond_8
    and-int/lit8 p2, p1, 0x8

    .line 156
    .line 157
    if-eqz p2, :cond_9

    .line 158
    .line 159
    instance-of p2, p0, Lo1/G0;

    .line 160
    .line 161
    if-eqz p2, :cond_9

    .line 162
    .line 163
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    iput-boolean v1, p2, Lo1/E;->U:Z

    .line 168
    .line 169
    :cond_9
    and-int/lit8 p2, p1, 0x40

    .line 170
    .line 171
    if-eqz p2, :cond_a

    .line 172
    .line 173
    instance-of p2, p0, Lo1/B0;

    .line 174
    .line 175
    if-eqz p2, :cond_a

    .line 176
    .line 177
    move-object p2, p0

    .line 178
    check-cast p2, Lo1/B0;

    .line 179
    .line 180
    invoke-static {p2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    iget-object p2, p2, Lo1/E;->j0:Lo1/J;

    .line 185
    .line 186
    iget-object v0, p2, Lo1/J;->p:Lo1/T;

    .line 187
    .line 188
    iput-boolean v1, v0, Lo1/T;->T:Z

    .line 189
    .line 190
    iget-object p2, p2, Lo1/J;->q:Lo1/O;

    .line 191
    .line 192
    if-eqz p2, :cond_a

    .line 193
    .line 194
    iput-boolean v1, p2, Lo1/O;->Z:Z

    .line 195
    .line 196
    :cond_a
    and-int/lit16 p2, p1, 0x800

    .line 197
    .line 198
    if-eqz p2, :cond_17

    .line 199
    .line 200
    instance-of p2, p0, LT0/z;

    .line 201
    .line 202
    if-eqz p2, :cond_17

    .line 203
    .line 204
    move-object p2, p0

    .line 205
    check-cast p2, LT0/z;

    .line 206
    .line 207
    sget-object v0, Lo1/f;->a:Lo1/f;

    .line 208
    .line 209
    const/4 v2, 0x0

    .line 210
    sput-object v2, Lo1/f;->b:Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-interface {p2, v0}, LT0/z;->x1(LT0/v;)V

    .line 213
    .line 214
    .line 215
    sget-object v0, Lo1/f;->b:Ljava/lang/Boolean;

    .line 216
    .line 217
    if-eqz v0, :cond_17

    .line 218
    .line 219
    invoke-interface {p2}, Lo1/j;->g()LO0/i$c;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 224
    .line 225
    if-nez v0, :cond_b

    .line 226
    .line 227
    const-string v0, "visitChildren called on an unattached node"

    .line 228
    .line 229
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    :cond_b
    new-instance v0, LB0/c;

    .line 233
    .line 234
    const/16 v4, 0x10

    .line 235
    .line 236
    new-array v5, v4, [LO0/i$c;

    .line 237
    .line 238
    invoke-direct {v0, v3, v5}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    invoke-interface {p2}, Lo1/j;->g()LO0/i$c;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 246
    .line 247
    if-nez v5, :cond_c

    .line 248
    .line 249
    invoke-interface {p2}, Lo1/j;->g()LO0/i$c;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-static {v0, p2}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_c
    invoke-virtual {v0, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    :cond_d
    :goto_2
    iget p2, v0, LB0/c;->c:I

    .line 261
    .line 262
    if-eqz p2, :cond_17

    .line 263
    .line 264
    sub-int/2addr p2, v1

    .line 265
    invoke-virtual {v0, p2}, LB0/c;->t(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    check-cast p2, LO0/i$c;

    .line 270
    .line 271
    iget v5, p2, LO0/i$c;->d:I

    .line 272
    .line 273
    and-int/lit16 v5, v5, 0x400

    .line 274
    .line 275
    if-nez v5, :cond_e

    .line 276
    .line 277
    invoke-static {v0, p2}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_e
    :goto_3
    if-eqz p2, :cond_d

    .line 282
    .line 283
    iget v5, p2, LO0/i$c;->c:I

    .line 284
    .line 285
    and-int/lit16 v5, v5, 0x400

    .line 286
    .line 287
    if-eqz v5, :cond_16

    .line 288
    .line 289
    move-object v5, v2

    .line 290
    :goto_4
    if-eqz p2, :cond_d

    .line 291
    .line 292
    instance-of v6, p2, LT0/J;

    .line 293
    .line 294
    if-eqz v6, :cond_f

    .line 295
    .line 296
    check-cast p2, LT0/J;

    .line 297
    .line 298
    invoke-static {p2}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    invoke-interface {v6}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    invoke-interface {v6, p2}, LT0/r;->g(LT0/J;)V

    .line 307
    .line 308
    .line 309
    goto :goto_7

    .line 310
    :cond_f
    iget v6, p2, LO0/i$c;->c:I

    .line 311
    .line 312
    and-int/lit16 v6, v6, 0x400

    .line 313
    .line 314
    if-eqz v6, :cond_15

    .line 315
    .line 316
    instance-of v6, p2, Lo1/m;

    .line 317
    .line 318
    if-eqz v6, :cond_15

    .line 319
    .line 320
    move-object v6, p2

    .line 321
    check-cast v6, Lo1/m;

    .line 322
    .line 323
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 324
    .line 325
    move v7, v3

    .line 326
    :goto_5
    if-eqz v6, :cond_14

    .line 327
    .line 328
    iget v8, v6, LO0/i$c;->c:I

    .line 329
    .line 330
    and-int/lit16 v8, v8, 0x400

    .line 331
    .line 332
    if-eqz v8, :cond_13

    .line 333
    .line 334
    add-int/2addr v7, v1

    .line 335
    if-ne v7, v1, :cond_10

    .line 336
    .line 337
    move-object p2, v6

    .line 338
    goto :goto_6

    .line 339
    :cond_10
    if-nez v5, :cond_11

    .line 340
    .line 341
    new-instance v5, LB0/c;

    .line 342
    .line 343
    new-array v8, v4, [LO0/i$c;

    .line 344
    .line 345
    invoke-direct {v5, v3, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    :cond_11
    if-eqz p2, :cond_12

    .line 349
    .line 350
    invoke-virtual {v5, p2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    move-object p2, v2

    .line 354
    :cond_12
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    :cond_13
    :goto_6
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_14
    if-ne v7, v1, :cond_15

    .line 361
    .line 362
    goto :goto_4

    .line 363
    :cond_15
    :goto_7
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 364
    .line 365
    .line 366
    move-result-object p2

    .line 367
    goto :goto_4

    .line 368
    :cond_16
    iget-object p2, p2, LO0/i$c;->f:LO0/i$c;

    .line 369
    .line 370
    goto :goto_3

    .line 371
    :cond_17
    and-int/lit16 p1, p1, 0x1000

    .line 372
    .line 373
    if-eqz p1, :cond_18

    .line 374
    .line 375
    instance-of p1, p0, LT0/j;

    .line 376
    .line 377
    if-eqz p1, :cond_18

    .line 378
    .line 379
    check-cast p0, LT0/j;

    .line 380
    .line 381
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-interface {p1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 386
    .line 387
    .line 388
    move-result-object p1

    .line 389
    invoke-interface {p1, p0}, LT0/r;->v(LT0/j;)V

    .line 390
    .line 391
    .line 392
    :cond_18
    :goto_8
    return-void
.end method

.method public static final c(LO0/i$c;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "autoInvalidateUpdatedNode called on unattached node"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p0, v0, v1}, Lo1/h0;->a(LO0/i$c;II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final d(LO0/i$b;)I
    .locals 2

    .line 1
    instance-of v0, p0, Lm1/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    :goto_0
    instance-of v1, p0, LS0/k;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    or-int/lit8 v0, v0, 0x4

    .line 13
    .line 14
    :cond_1
    instance-of v1, p0, Lw1/u;

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x8

    .line 19
    .line 20
    :cond_2
    instance-of v1, p0, Li1/C;

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    or-int/lit8 v0, v0, 0x10

    .line 25
    .line 26
    :cond_3
    instance-of v1, p0, Ln1/d;

    .line 27
    .line 28
    if-nez v1, :cond_4

    .line 29
    .line 30
    instance-of v1, p0, Ln1/g;

    .line 31
    .line 32
    if-eqz v1, :cond_5

    .line 33
    .line 34
    :cond_4
    or-int/lit8 v0, v0, 0x20

    .line 35
    .line 36
    :cond_5
    instance-of v1, p0, LT0/i;

    .line 37
    .line 38
    if-eqz v1, :cond_6

    .line 39
    .line 40
    or-int/lit16 v0, v0, 0x1000

    .line 41
    .line 42
    :cond_6
    instance-of v1, p0, LT0/p;

    .line 43
    .line 44
    if-eqz v1, :cond_7

    .line 45
    .line 46
    or-int/lit16 v0, v0, 0x800

    .line 47
    .line 48
    :cond_7
    instance-of v1, p0, Lm1/m0;

    .line 49
    .line 50
    if-eqz v1, :cond_8

    .line 51
    .line 52
    or-int/lit16 v0, v0, 0x100

    .line 53
    .line 54
    :cond_8
    instance-of v1, p0, Lm1/v0;

    .line 55
    .line 56
    if-eqz v1, :cond_9

    .line 57
    .line 58
    or-int/lit8 v0, v0, 0x40

    .line 59
    .line 60
    :cond_9
    instance-of v1, p0, Lm1/p0;

    .line 61
    .line 62
    if-eqz v1, :cond_a

    .line 63
    .line 64
    const/high16 v1, 0x400000

    .line 65
    .line 66
    or-int/2addr v0, v1

    .line 67
    :cond_a
    instance-of v1, p0, Lm1/q0;

    .line 68
    .line 69
    if-eqz v1, :cond_b

    .line 70
    .line 71
    or-int/lit16 v0, v0, 0x80

    .line 72
    .line 73
    :cond_b
    instance-of p0, p0, Lt1/a;

    .line 74
    .line 75
    if-eqz p0, :cond_c

    .line 76
    .line 77
    const/high16 p0, 0x80000

    .line 78
    .line 79
    or-int/2addr p0, v0

    .line 80
    return p0

    .line 81
    :cond_c
    return v0
.end method

.method public static final e(LO0/i$c;)I
    .locals 4

    .line 1
    iget v0, p0, LO0/i$c;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lo1/h0;->a:LF/G;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LF/N;->a(Ljava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ltz v2, :cond_1

    .line 17
    .line 18
    iget-object p0, v1, LF/N;->c:[I

    .line 19
    .line 20
    aget p0, p0, v2

    .line 21
    .line 22
    return p0

    .line 23
    :cond_1
    instance-of v2, p0, Lo1/B;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v2, 0x1

    .line 30
    :goto_0
    instance-of v3, p0, Lo1/r;

    .line 31
    .line 32
    if-eqz v3, :cond_3

    .line 33
    .line 34
    or-int/lit8 v2, v2, 0x4

    .line 35
    .line 36
    :cond_3
    instance-of v3, p0, Lo1/G0;

    .line 37
    .line 38
    if-eqz v3, :cond_4

    .line 39
    .line 40
    or-int/lit8 v2, v2, 0x8

    .line 41
    .line 42
    :cond_4
    instance-of v3, p0, Lo1/D0;

    .line 43
    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    or-int/lit8 v2, v2, 0x10

    .line 47
    .line 48
    :cond_5
    instance-of v3, p0, Ln1/f;

    .line 49
    .line 50
    if-eqz v3, :cond_6

    .line 51
    .line 52
    or-int/lit8 v2, v2, 0x20

    .line 53
    .line 54
    :cond_6
    instance-of v3, p0, Lo1/B0;

    .line 55
    .line 56
    if-eqz v3, :cond_7

    .line 57
    .line 58
    or-int/lit8 v2, v2, 0x40

    .line 59
    .line 60
    :cond_7
    instance-of v3, p0, Lm1/t0;

    .line 61
    .line 62
    if-eqz v3, :cond_8

    .line 63
    .line 64
    or-int/lit16 v2, v2, 0x80

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_8
    instance-of v3, p0, Lo1/A;

    .line 68
    .line 69
    if-eqz v3, :cond_9

    .line 70
    .line 71
    const v3, 0x400080

    .line 72
    .line 73
    .line 74
    or-int/2addr v2, v3

    .line 75
    :cond_9
    :goto_1
    instance-of v3, p0, Lo1/t;

    .line 76
    .line 77
    if-eqz v3, :cond_a

    .line 78
    .line 79
    or-int/lit16 v2, v2, 0x100

    .line 80
    .line 81
    :cond_a
    instance-of v3, p0, Lm1/d;

    .line 82
    .line 83
    if-eqz v3, :cond_b

    .line 84
    .line 85
    or-int/lit16 v2, v2, 0x200

    .line 86
    .line 87
    :cond_b
    instance-of v3, p0, LT0/J;

    .line 88
    .line 89
    if-eqz v3, :cond_c

    .line 90
    .line 91
    or-int/lit16 v2, v2, 0x400

    .line 92
    .line 93
    :cond_c
    instance-of v3, p0, LT0/z;

    .line 94
    .line 95
    if-eqz v3, :cond_d

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0x800

    .line 98
    .line 99
    :cond_d
    instance-of v3, p0, LT0/j;

    .line 100
    .line 101
    if-eqz v3, :cond_e

    .line 102
    .line 103
    or-int/lit16 v2, v2, 0x1000

    .line 104
    .line 105
    :cond_e
    instance-of v3, p0, Lg1/f;

    .line 106
    .line 107
    if-eqz v3, :cond_f

    .line 108
    .line 109
    or-int/lit16 v2, v2, 0x2000

    .line 110
    .line 111
    :cond_f
    instance-of v3, p0, Lk1/a;

    .line 112
    .line 113
    if-eqz v3, :cond_10

    .line 114
    .line 115
    or-int/lit16 v2, v2, 0x4000

    .line 116
    .line 117
    :cond_10
    instance-of v3, p0, Lo1/h;

    .line 118
    .line 119
    if-eqz v3, :cond_11

    .line 120
    .line 121
    const v3, 0x8000

    .line 122
    .line 123
    .line 124
    or-int/2addr v2, v3

    .line 125
    :cond_11
    instance-of v3, p0, Lg1/h;

    .line 126
    .line 127
    if-eqz v3, :cond_12

    .line 128
    .line 129
    const/high16 v3, 0x20000

    .line 130
    .line 131
    or-int/2addr v2, v3

    .line 132
    :cond_12
    instance-of v3, p0, Lo1/L0;

    .line 133
    .line 134
    if-eqz v3, :cond_13

    .line 135
    .line 136
    const/high16 v3, 0x40000

    .line 137
    .line 138
    or-int/2addr v2, v3

    .line 139
    :cond_13
    instance-of v3, p0, Lt1/a;

    .line 140
    .line 141
    if-eqz v3, :cond_14

    .line 142
    .line 143
    const/high16 v3, 0x80000

    .line 144
    .line 145
    or-int/2addr v2, v3

    .line 146
    :cond_14
    instance-of v3, p0, Lo1/N0;

    .line 147
    .line 148
    if-eqz v3, :cond_15

    .line 149
    .line 150
    const/high16 v3, 0x100000

    .line 151
    .line 152
    or-int/2addr v2, v3

    .line 153
    :cond_15
    instance-of v3, p0, Lf1/d;

    .line 154
    .line 155
    if-eqz v3, :cond_16

    .line 156
    .line 157
    const/high16 v3, 0x200000

    .line 158
    .line 159
    or-int/2addr v2, v3

    .line 160
    :cond_16
    instance-of p0, p0, Lm1/i;

    .line 161
    .line 162
    if-eqz p0, :cond_17

    .line 163
    .line 164
    const/high16 p0, 0x800000

    .line 165
    .line 166
    or-int/2addr v2, p0

    .line 167
    :cond_17
    invoke-virtual {v1, v2, v0}, LF/G;->h(ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    return v2
.end method

.method public static final f(LO0/i$c;)I
    .locals 2

    .line 1
    instance-of v0, p0, Lo1/m;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, Lo1/m;

    .line 6
    .line 7
    iget v0, p0, Lo1/m;->L:I

    .line 8
    .line 9
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 10
    .line 11
    :goto_0
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lo1/h0;->f(LO0/i$c;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    or-int/2addr v0, v1

    .line 18
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return v0

    .line 22
    :cond_1
    invoke-static {p0}, Lo1/h0;->e(LO0/i$c;)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static final g(I)Z
    .locals 4

    .line 1
    and-int/lit16 v0, p0, 0x80

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const/high16 v3, 0x400000

    .line 11
    .line 12
    and-int/2addr p0, v3

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    move v1, v2

    .line 16
    :cond_1
    or-int p0, v0, v1

    .line 17
    .line 18
    return p0
.end method
