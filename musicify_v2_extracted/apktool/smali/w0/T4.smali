.class public final Lw0/T4;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/T4$a;
    }
.end annotation


# direct methods
.method public static final a(Lw0/N4;LO0/i;Lz0/n;I)V
    .locals 12

    .line 1
    sget-object v0, Lw0/u0;->a:LH0/h;

    .line 2
    .line 3
    const v1, -0x3a448173    # -5999.819f

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    and-int/lit8 v1, p3, 0x6

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x2

    .line 23
    :goto_0
    or-int/2addr v1, p3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, p3

    .line 26
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 27
    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x20

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v2, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v1, v2

    .line 42
    :cond_3
    and-int/lit16 v2, p3, 0x180

    .line 43
    .line 44
    if-nez v2, :cond_5

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    const/16 v0, 0x100

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    const/16 v0, 0x80

    .line 56
    .line 57
    :goto_3
    or-int/2addr v1, v0

    .line 58
    :cond_5
    and-int/lit16 v0, v1, 0x93

    .line 59
    .line 60
    const/16 v2, 0x92

    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    const/4 v4, 0x0

    .line 64
    if-eq v0, v2, :cond_6

    .line 65
    .line 66
    move v0, v3

    .line 67
    goto :goto_4

    .line 68
    :cond_6
    move v0, v4

    .line 69
    :goto_4
    and-int/2addr v1, v3

    .line 70
    invoke-virtual {p2, v1, v0}, Lz0/q;->s(IZ)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_11

    .line 75
    .line 76
    const v0, 0x7f140694

    .line 77
    .line 78
    .line 79
    invoke-static {p2, v0}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 88
    .line 89
    if-ne v1, v2, :cond_7

    .line 90
    .line 91
    new-instance v1, Lw0/F1;

    .line 92
    .line 93
    invoke-direct {v1}, Lw0/F1;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_7
    check-cast v1, Lw0/F1;

    .line 100
    .line 101
    iget-object v2, v1, Lw0/F1;->a:Ljava/lang/Object;

    .line 102
    .line 103
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    iget-object v5, v1, Lw0/F1;->b:Ljava/util/ArrayList;

    .line 108
    .line 109
    if-nez v2, :cond_b

    .line 110
    .line 111
    const v2, 0x44d63ff1

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v2}, Lz0/q;->P(I)V

    .line 115
    .line 116
    .line 117
    iput-object p0, v1, Lw0/F1;->a:Ljava/lang/Object;

    .line 118
    .line 119
    new-instance v2, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    move v7, v4

    .line 133
    :goto_5
    if-ge v7, v6, :cond_8

    .line 134
    .line 135
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    check-cast v8, Lw0/E1;

    .line 140
    .line 141
    iget-object v8, v8, Lw0/E1;->a:Lw0/N4;

    .line 142
    .line 143
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    add-int/lit8 v7, v7, 0x1

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_8
    invoke-static {v2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-nez v6, :cond_9

    .line 158
    .line 159
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    :cond_9
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 163
    .line 164
    .line 165
    invoke-static {v2}, LQ1/a;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    move v7, v4

    .line 174
    :goto_6
    if-ge v7, v6, :cond_a

    .line 175
    .line 176
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    check-cast v8, Lw0/N4;

    .line 181
    .line 182
    new-instance v9, Lw0/E1;

    .line 183
    .line 184
    new-instance v10, Lw0/R4;

    .line 185
    .line 186
    invoke-direct {v10, v8, p0, v1, v0}, Lw0/R4;-><init>(Lw0/N4;Lw0/N4;Lw0/F1;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const v11, -0x745f45a5

    .line 190
    .line 191
    .line 192
    invoke-static {v11, v3, v10, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    invoke-direct {v9, v8, v10}, Lw0/E1;-><init>(Lw0/N4;LH0/h;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    add-int/lit8 v7, v7, 0x1

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_a
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    goto :goto_7

    .line 209
    :cond_b
    const v0, 0x56104d55

    .line 210
    .line 211
    .line 212
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 216
    .line 217
    .line 218
    :goto_7
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 219
    .line 220
    invoke-static {v0, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-interface {p2}, Lz0/n;->K()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-static {p1, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 237
    .line 238
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 242
    .line 243
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 244
    .line 245
    .line 246
    iget-boolean v9, p2, Lz0/q;->S:Z

    .line 247
    .line 248
    if-eqz v9, :cond_c

    .line 249
    .line 250
    invoke-virtual {p2, v8}, Lz0/q;->H(Loi/a;)V

    .line 251
    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_c
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 255
    .line 256
    .line 257
    :goto_8
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 258
    .line 259
    invoke-static {v0, v8, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 263
    .line 264
    invoke-static {v6, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 265
    .line 266
    .line 267
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 268
    .line 269
    iget-boolean v6, p2, Lz0/q;->S:Z

    .line 270
    .line 271
    if-nez v6, :cond_d

    .line 272
    .line 273
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v6

    .line 285
    if-nez v6, :cond_e

    .line 286
    .line 287
    :cond_d
    invoke-static {v2, p2, v2, v0}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 288
    .line 289
    .line 290
    :cond_e
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 291
    .line 292
    invoke-static {v7, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p2}, Lz0/q;->w()Lz0/S0;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    if-eqz v0, :cond_10

    .line 300
    .line 301
    invoke-virtual {p2, v0}, Lz0/q;->o(Lz0/Q0;)V

    .line 302
    .line 303
    .line 304
    iput-object v0, v1, Lw0/F1;->c:Lz0/Q0;

    .line 305
    .line 306
    const v0, -0x708b5fa1

    .line 307
    .line 308
    .line 309
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    move v1, v4

    .line 317
    :goto_9
    if-ge v1, v0, :cond_f

    .line 318
    .line 319
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    check-cast v2, Lw0/E1;

    .line 324
    .line 325
    iget-object v6, v2, Lw0/E1;->a:Lw0/N4;

    .line 326
    .line 327
    const v7, 0x4efa0ca5

    .line 328
    .line 329
    .line 330
    invoke-virtual {p2, v7, v6}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    new-instance v7, LX6/g;

    .line 334
    .line 335
    invoke-direct {v7, v6}, LX6/g;-><init>(Lw0/N4;)V

    .line 336
    .line 337
    .line 338
    const v6, -0x70e0f892

    .line 339
    .line 340
    .line 341
    invoke-static {v6, v3, v7, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    const/4 v7, 0x6

    .line 346
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    iget-object v2, v2, Lw0/E1;->b:LH0/h;

    .line 351
    .line 352
    invoke-virtual {v2, v6, p2, v7}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 356
    .line 357
    .line 358
    add-int/lit8 v1, v1, 0x1

    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_f
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 365
    .line 366
    .line 367
    goto :goto_a

    .line 368
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 369
    .line 370
    const-string p1, "no recompose scope found"

    .line 371
    .line 372
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :cond_11
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 377
    .line 378
    .line 379
    :goto_a
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    if-eqz p2, :cond_12

    .line 384
    .line 385
    new-instance v0, LTa/V;

    .line 386
    .line 387
    invoke-direct {v0, p0, p1, p3}, LTa/V;-><init>(Lw0/N4;LO0/i;I)V

    .line 388
    .line 389
    .line 390
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 391
    .line 392
    :cond_12
    return-void
.end method

.method public static final b(Lw0/W4;LO0/i;LH0/h;Lz0/n;II)V
    .locals 8

    .line 1
    const v0, -0x4032f612

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p4

    .line 24
    :goto_1
    and-int/lit8 v1, p5, 0x2

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    or-int/lit8 v0, v0, 0x30

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    and-int/lit8 v2, p4, 0x30

    .line 32
    .line 33
    if-nez v2, :cond_4

    .line 34
    .line 35
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    const/16 v2, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v2, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v0, v2

    .line 47
    :cond_4
    :goto_3
    or-int/lit16 v0, v0, 0x180

    .line 48
    .line 49
    and-int/lit16 v2, v0, 0x93

    .line 50
    .line 51
    const/16 v3, 0x92

    .line 52
    .line 53
    if-eq v2, v3, :cond_5

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    goto :goto_4

    .line 57
    :cond_5
    const/4 v2, 0x0

    .line 58
    :goto_4
    and-int/lit8 v3, v0, 0x1

    .line 59
    .line 60
    invoke-virtual {p3, v3, v2}, Lz0/q;->s(IZ)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_9

    .line 65
    .line 66
    if-eqz v1, :cond_6

    .line 67
    .line 68
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 69
    .line 70
    :cond_6
    sget-object p2, Lw0/u0;->a:LH0/h;

    .line 71
    .line 72
    iget-object v1, p0, Lw0/W4;->b:Lz0/C0;

    .line 73
    .line 74
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Lw0/N4;

    .line 79
    .line 80
    sget-object v2, Lp1/o0;->a:Lz0/E1;

    .line 81
    .line 82
    invoke-virtual {p3, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lp1/g;

    .line 87
    .line 88
    invoke-virtual {p3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-virtual {p3, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    or-int/2addr v3, v4

    .line 97
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-nez v3, :cond_7

    .line 102
    .line 103
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-ne v4, v3, :cond_8

    .line 106
    .line 107
    :cond_7
    new-instance v4, Lw0/S4;

    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    invoke-direct {v4, v1, v2, v3}, Lw0/S4;-><init>(Lw0/N4;Lp1/g;Lkotlin/coroutines/Continuation;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_8
    check-cast v4, Loi/p;

    .line 117
    .line 118
    invoke-static {v1, v4, p3}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lw0/W4;->b:Lz0/C0;

    .line 122
    .line 123
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Lw0/N4;

    .line 128
    .line 129
    and-int/lit16 v0, v0, 0x3f0

    .line 130
    .line 131
    invoke-static {v1, p1, p3, v0}, Lw0/T4;->a(Lw0/N4;LO0/i;Lz0/n;I)V

    .line 132
    .line 133
    .line 134
    :goto_5
    move-object v4, p1

    .line 135
    move-object v5, p2

    .line 136
    goto :goto_6

    .line 137
    :cond_9
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 138
    .line 139
    .line 140
    goto :goto_5

    .line 141
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_a

    .line 146
    .line 147
    new-instance v2, Lw0/P4;

    .line 148
    .line 149
    move-object v3, p0

    .line 150
    move v6, p4

    .line 151
    move v7, p5

    .line 152
    invoke-direct/range {v2 .. v7}, Lw0/P4;-><init>(Lw0/W4;LO0/i;LH0/h;II)V

    .line 153
    .line 154
    .line 155
    iput-object v2, p1, Lz0/S0;->d:Loi/p;

    .line 156
    .line 157
    :cond_a
    return-void
.end method
