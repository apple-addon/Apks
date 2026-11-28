.class public final Lnj/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnj/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lnj/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lnj/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lnj/r;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object p0, Lyi/n0;->a:Ldj/b;

    .line 11
    .line 12
    check-cast v2, Lyi/a0;

    .line 13
    .line 14
    invoke-virtual {v2}, Lyi/a0;->x()LEi/U;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lyi/n0;->b(LEi/U;)Lyi/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    instance-of v3, p0, Lyi/l$c;

    .line 23
    .line 24
    if-eqz v3, :cond_a

    .line 25
    .line 26
    check-cast p0, Lyi/l$c;

    .line 27
    .line 28
    sget-object v3, Lcj/h;->a:Lej/f;

    .line 29
    .line 30
    iget-object v3, p0, Lyi/l$c;->b:LYi/m;

    .line 31
    .line 32
    iget-object v4, p0, Lyi/l$c;->d:Laj/c;

    .line 33
    .line 34
    iget-object v5, p0, Lyi/l$c;->e:Laj/g;

    .line 35
    .line 36
    invoke-static {v3, v4, v5, v0}, Lcj/h;->b(LYi/m;Laj/c;Laj/g;Z)Lcj/d$a;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_d

    .line 41
    .line 42
    iget-object p0, p0, Lyi/l$c;->a:LEi/U;

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    if-eqz p0, :cond_9

    .line 46
    .line 47
    invoke-interface {p0}, LEi/b;->getKind()LEi/b$a;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    sget-object v7, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 52
    .line 53
    if-ne v6, v7, :cond_1

    .line 54
    .line 55
    :cond_0
    move v0, v5

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    if-eqz v6, :cond_8

    .line 62
    .line 63
    invoke-static {v6}, Lgj/h;->l(LEi/k;)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_3

    .line 68
    .line 69
    invoke-interface {v6}, LEi/k;->d()LEi/k;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    sget-object v8, LEi/f;->CLASS:LEi/f;

    .line 74
    .line 75
    invoke-static {v7, v8}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_2

    .line 80
    .line 81
    sget-object v8, LEi/f;->ENUM_CLASS:LEi/f;

    .line 82
    .line 83
    invoke-static {v7, v8}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_3

    .line 88
    .line 89
    :cond_2
    check-cast v6, LEi/e;

    .line 90
    .line 91
    sget-object v7, LBi/d;->a:Ljava/util/LinkedHashSet;

    .line 92
    .line 93
    invoke-static {v6}, LBi/e;->i(LEi/e;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_3

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-static {v6}, Lgj/h;->l(LEi/k;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_0

    .line 109
    .line 110
    invoke-interface {p0}, LEi/U;->v0()LHi/A;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    if-eqz v6, :cond_4

    .line 115
    .line 116
    invoke-interface {v6}, LFi/a;->getAnnotations()LFi/g;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    sget-object v7, LNi/A;->a:Ldj/c;

    .line 121
    .line 122
    invoke-interface {v6, v7}, LFi/g;->c0(Ldj/c;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_4

    .line 127
    .line 128
    move v6, v0

    .line 129
    goto :goto_0

    .line 130
    :cond_4
    invoke-interface {p0}, LFi/a;->getAnnotations()LFi/g;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    sget-object v7, LNi/A;->a:Ldj/c;

    .line 135
    .line 136
    invoke-interface {v6, v7}, LFi/g;->c0(Ldj/c;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    :goto_0
    if-eqz v6, :cond_0

    .line 141
    .line 142
    :goto_1
    iget-object v2, v2, Lyi/a0;->g:Lyi/E;

    .line 143
    .line 144
    if-nez v0, :cond_7

    .line 145
    .line 146
    invoke-static {v3}, Lcj/h;->d(LYi/m;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_5
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    instance-of v0, p0, LEi/e;

    .line 158
    .line 159
    if-eqz v0, :cond_6

    .line 160
    .line 161
    check-cast p0, LEi/e;

    .line 162
    .line 163
    invoke-static {p0}, Lyi/p0;->k(LEi/e;)Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    goto :goto_3

    .line 168
    :cond_6
    invoke-interface {v2}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    :goto_2
    invoke-interface {v2}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    :goto_3
    if-eqz p0, :cond_d

    .line 182
    .line 183
    :try_start_0
    iget-object v0, v4, Lcj/d$a;->a:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 186
    .line 187
    .line 188
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 189
    goto :goto_4

    .line 190
    :cond_8
    invoke-static {v0}, LNi/k;->a(I)V

    .line 191
    .line 192
    .line 193
    throw v1

    .line 194
    :cond_9
    invoke-static {v5}, LNi/k;->a(I)V

    .line 195
    .line 196
    .line 197
    throw v1

    .line 198
    :cond_a
    instance-of v0, p0, Lyi/l$a;

    .line 199
    .line 200
    if-eqz v0, :cond_b

    .line 201
    .line 202
    check-cast p0, Lyi/l$a;

    .line 203
    .line 204
    iget-object v1, p0, Lyi/l$a;->a:Ljava/lang/reflect/Field;

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_b
    instance-of v0, p0, Lyi/l$b;

    .line 208
    .line 209
    if-eqz v0, :cond_c

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_c
    instance-of p0, p0, Lyi/l$d;

    .line 213
    .line 214
    if-eqz p0, :cond_e

    .line 215
    .line 216
    :catch_0
    :cond_d
    :goto_4
    return-object v1

    .line 217
    :cond_e
    new-instance p0, Lai/n;

    .line 218
    .line 219
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 220
    .line 221
    .line 222
    throw p0

    .line 223
    :pswitch_0
    move-object v3, v2

    .line 224
    check-cast v3, Lsj/j;

    .line 225
    .line 226
    iget-object p0, v3, Lsj/j;->l:LEi/f;

    .line 227
    .line 228
    invoke-virtual {p0}, LEi/f;->a()Z

    .line 229
    .line 230
    .line 231
    move-result p0

    .line 232
    if-eqz p0, :cond_17

    .line 233
    .line 234
    sget-object v8, LEi/b0;->a:LEi/b0$a;

    .line 235
    .line 236
    new-instance v2, Lgj/g$a;

    .line 237
    .line 238
    sget-object v5, LFi/g$a;->a:LFi/g$a$a;

    .line 239
    .line 240
    sget-object v7, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 241
    .line 242
    const/4 v4, 0x0

    .line 243
    const/4 v6, 0x1

    .line 244
    invoke-direct/range {v2 .. v8}, LHi/o;-><init>(LEi/e;LEi/j;LFi/g;ZLEi/b$a;LEi/b0;)V

    .line 245
    .line 246
    .line 247
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 248
    .line 249
    sget v0, Lgj/h;->a:I

    .line 250
    .line 251
    sget-object v0, LEi/f;->ENUM_CLASS:LEi/f;

    .line 252
    .line 253
    iget-object v4, v3, Lsj/j;->l:LEi/f;

    .line 254
    .line 255
    if-eq v4, v0, :cond_15

    .line 256
    .line 257
    invoke-virtual {v4}, LEi/f;->a()Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_f

    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_f
    invoke-static {v3}, Lgj/h;->q(LEi/k;)Z

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    if-eqz v0, :cond_11

    .line 269
    .line 270
    sget-object v0, LEi/q;->a:LEi/q$d;

    .line 271
    .line 272
    if-eqz v0, :cond_10

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_10
    const/16 p0, 0x33

    .line 276
    .line 277
    invoke-static {p0}, Lgj/h;->a(I)V

    .line 278
    .line 279
    .line 280
    throw v1

    .line 281
    :cond_11
    invoke-static {v3}, Lgj/h;->k(LEi/k;)Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_13

    .line 286
    .line 287
    sget-object v0, LEi/q;->l:LEi/q$h;

    .line 288
    .line 289
    if-eqz v0, :cond_12

    .line 290
    .line 291
    goto :goto_6

    .line 292
    :cond_12
    const/16 p0, 0x34

    .line 293
    .line 294
    invoke-static {p0}, Lgj/h;->a(I)V

    .line 295
    .line 296
    .line 297
    throw v1

    .line 298
    :cond_13
    sget-object v0, LEi/q;->e:LEi/q$h;

    .line 299
    .line 300
    if-eqz v0, :cond_14

    .line 301
    .line 302
    goto :goto_6

    .line 303
    :cond_14
    const/16 p0, 0x35

    .line 304
    .line 305
    invoke-static {p0}, Lgj/h;->a(I)V

    .line 306
    .line 307
    .line 308
    throw v1

    .line 309
    :cond_15
    :goto_5
    sget-object v0, LEi/q;->a:LEi/q$d;

    .line 310
    .line 311
    if-eqz v0, :cond_16

    .line 312
    .line 313
    :goto_6
    invoke-virtual {v2, p0, v0}, LHi/o;->Y0(Ljava/util/List;LEi/r;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3}, LHi/d;->m()Luj/H;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    invoke-virtual {v2, p0}, LHi/D;->V0(Luj/H;)V

    .line 321
    .line 322
    .line 323
    move-object v1, v2

    .line 324
    goto :goto_8

    .line 325
    :cond_16
    const/16 p0, 0x31

    .line 326
    .line 327
    invoke-static {p0}, Lgj/h;->a(I)V

    .line 328
    .line 329
    .line 330
    throw v1

    .line 331
    :cond_17
    iget-object p0, v3, Lsj/j;->e:LYi/b;

    .line 332
    .line 333
    iget-object p0, p0, LYi/b;->M:Ljava/util/List;

    .line 334
    .line 335
    const-string v2, "getConstructorList(...)"

    .line 336
    .line 337
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    check-cast p0, Ljava/lang/Iterable;

    .line 341
    .line 342
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    :cond_18
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_19

    .line 351
    .line 352
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    move-object v4, v2

    .line 357
    check-cast v4, LYi/c;

    .line 358
    .line 359
    sget-object v5, Laj/b;->n:Laj/b$a;

    .line 360
    .line 361
    iget v4, v4, LYi/c;->d:I

    .line 362
    .line 363
    invoke-virtual {v5, v4}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 368
    .line 369
    .line 370
    move-result v4

    .line 371
    if-nez v4, :cond_18

    .line 372
    .line 373
    goto :goto_7

    .line 374
    :cond_19
    move-object v2, v1

    .line 375
    :goto_7
    check-cast v2, LYi/c;

    .line 376
    .line 377
    if-eqz v2, :cond_1a

    .line 378
    .line 379
    iget-object p0, v3, Lsj/j;->x:Lqj/n;

    .line 380
    .line 381
    iget-object p0, p0, Lqj/n;->i:Lqj/E;

    .line 382
    .line 383
    invoke-virtual {p0, v2, v0}, Lqj/E;->d(LYi/c;Z)Lsj/c;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    :cond_1a
    :goto_8
    return-object v1

    .line 388
    :pswitch_1
    check-cast v2, Lnj/s;

    .line 389
    .line 390
    iget-object p0, v2, Lnj/s;->b:Lnj/l;

    .line 391
    .line 392
    const/4 v0, 0x3

    .line 393
    invoke-static {p0, v1, v0}, Lnj/o$a;->a(Lnj/o;Lnj/d;I)Ljava/util/Collection;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    invoke-virtual {v2, p0}, Lnj/s;->i(Ljava/util/Collection;)Ljava/util/Collection;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    return-object p0

    .line 402
    nop

    .line 403
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
