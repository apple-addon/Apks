.class public final Lyi/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/H;


# direct methods
.method public constructor <init>(Lyi/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/G;->a:Lyi/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lyi/n0;->a:Ldj/b;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/G;->a:Lyi/H;

    .line 4
    .line 5
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lyi/n0;->c(LEi/v;)Lyi/j;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lyi/j$d;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/16 v3, 0xa

    .line 17
    .line 18
    iget-object v4, p0, Lyi/H;->g:Lyi/E;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lyi/p;->t()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0}, Lyi/p;->getParameters()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    new-instance v1, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-static {p0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lvi/k;

    .line 62
    .line 63
    invoke-interface {v2}, Lvi/k;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    sget-object p0, Lzi/a$a;->POSITIONAL_CALL:Lzi/a$a;

    .line 75
    .line 76
    sget-object v2, Lzi/a$b;->KOTLIN:Lzi/a$b;

    .line 77
    .line 78
    new-instance v3, Lzi/a;

    .line 79
    .line 80
    invoke-direct {v3, v0, v1, p0, v2}, Lzi/a;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;Lzi/a$a;Lzi/a$b;)V

    .line 81
    .line 82
    .line 83
    return-object v3

    .line 84
    :cond_1
    check-cast v0, Lyi/j$d;

    .line 85
    .line 86
    iget-object v0, v0, Lyi/j$d;->a:Lcj/d$b;

    .line 87
    .line 88
    iget-object v0, v0, Lcj/d$b;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    const-string v1, "desc"

    .line 94
    .line 95
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v4, v0, v2}, Lyi/E;->v(Ljava/lang/String;Z)Lyi/E$b;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget-object v0, v0, Lyi/E$b;->a:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-static {v1, v0}, Lyi/E;->x(Ljava/lang/Class;Ljava/util/ArrayList;)Ljava/lang/reflect/Constructor;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    instance-of v1, v0, Lyi/j$e;

    .line 114
    .line 115
    if-eqz v1, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v1}, LEi/k;->d()LEi/k;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const-string v5, "getContainingDeclaration(...)"

    .line 126
    .line 127
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v3}, Lgj/j;->d(LEi/k;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_3

    .line 135
    .line 136
    instance-of v3, v1, LEi/j;

    .line 137
    .line 138
    if-eqz v3, :cond_3

    .line 139
    .line 140
    check-cast v1, LEi/j;

    .line 141
    .line 142
    invoke-interface {v1}, LEi/j;->a0()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_3

    .line 147
    .line 148
    new-instance v1, Lzi/l$b;

    .line 149
    .line 150
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v0, Lyi/j$e;

    .line 155
    .line 156
    iget-object v0, v0, Lyi/j$e;->a:Lcj/d$b;

    .line 157
    .line 158
    iget-object v0, v0, Lcj/d$b;->b:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    const-string v3, "getValueParameters(...)"

    .line 169
    .line 170
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-direct {v1, v2, v4, v0, p0}, Lzi/l$b;-><init>(LEi/v;Lyi/E;Ljava/lang/String;Ljava/util/List;)V

    .line 174
    .line 175
    .line 176
    return-object v1

    .line 177
    :cond_3
    check-cast v0, Lyi/j$e;

    .line 178
    .line 179
    iget-object v0, v0, Lyi/j$e;->a:Lcj/d$b;

    .line 180
    .line 181
    iget-object v1, v0, Lcj/d$b;->a:Ljava/lang/String;

    .line 182
    .line 183
    iget-object v0, v0, Lcj/d$b;->b:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v4, v1, v0}, Lyi/E;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    goto :goto_1

    .line 190
    :cond_4
    instance-of v1, v0, Lyi/j$c;

    .line 191
    .line 192
    const-string v5, "null cannot be cast to non-null type java.lang.reflect.Member"

    .line 193
    .line 194
    if-eqz v1, :cond_5

    .line 195
    .line 196
    check-cast v0, Lyi/j$c;

    .line 197
    .line 198
    iget-object v0, v0, Lyi/j$c;->a:Ljava/lang/reflect/Method;

    .line 199
    .line 200
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_5
    instance-of v1, v0, Lyi/j$b;

    .line 205
    .line 206
    if-eqz v1, :cond_c

    .line 207
    .line 208
    check-cast v0, Lyi/j$b;

    .line 209
    .line 210
    iget-object v0, v0, Lyi/j$b;->a:Ljava/lang/reflect/Constructor;

    .line 211
    .line 212
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    :goto_1
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    .line 216
    .line 217
    if-eqz v1, :cond_6

    .line 218
    .line 219
    check-cast v0, Ljava/lang/reflect/Constructor;

    .line 220
    .line 221
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-virtual {p0, v0, v1, v2}, Lyi/H;->v(Ljava/lang/reflect/Constructor;LEi/v;Z)Lzi/i;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    goto :goto_3

    .line 230
    :cond_6
    instance-of v1, v0, Ljava/lang/reflect/Method;

    .line 231
    .line 232
    if-eqz v1, :cond_b

    .line 233
    .line 234
    check-cast v0, Ljava/lang/reflect/Method;

    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-nez v1, :cond_8

    .line 245
    .line 246
    invoke-virtual {p0}, Lyi/H;->u()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_7

    .line 251
    .line 252
    new-instance v1, Lzi/i$g$a;

    .line 253
    .line 254
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    iget-object v4, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-static {v4, v3}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    invoke-direct {v1, v0, v3}, Lzi/i$g$a;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :goto_2
    move-object v0, v1

    .line 268
    goto :goto_3

    .line 269
    :cond_7
    new-instance v1, Lzi/i$g$e;

    .line 270
    .line 271
    invoke-direct {v1, v0}, Lzi/i$g$e;-><init>(Ljava/lang/reflect/Method;)V

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_8
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-interface {v1}, LFi/a;->getAnnotations()LFi/g;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    sget-object v3, Lyi/p0;->a:Ldj/c;

    .line 284
    .line 285
    invoke-interface {v1, v3}, LFi/g;->x(Ldj/c;)LFi/b;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    if-eqz v1, :cond_a

    .line 290
    .line 291
    invoke-virtual {p0}, Lyi/H;->u()Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    if-eqz v1, :cond_9

    .line 296
    .line 297
    new-instance v1, Lzi/i$g$b;

    .line 298
    .line 299
    invoke-direct {v1, v0}, Lzi/i$g$b;-><init>(Ljava/lang/reflect/Method;)V

    .line 300
    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_9
    new-instance v1, Lzi/i$g$f;

    .line 304
    .line 305
    invoke-direct {v1, v0}, Lzi/i$g$f;-><init>(Ljava/lang/reflect/Method;)V

    .line 306
    .line 307
    .line 308
    goto :goto_2

    .line 309
    :cond_a
    invoke-virtual {p0, v0, v2}, Lyi/H;->w(Ljava/lang/reflect/Method;Z)Lzi/i$g;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    :goto_3
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    invoke-static {p0, v0, v2}, LFd/d;->d(LEi/v;Lzi/h;Z)Lzi/h;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    return-object p0

    .line 322
    :cond_b
    new-instance v1, Lyi/h0;

    .line 323
    .line 324
    new-instance v2, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    const-string v3, "Could not compute caller for function: "

    .line 327
    .line 328
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string p0, " (member = "

    .line 339
    .line 340
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    const/16 p0, 0x29

    .line 347
    .line 348
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    invoke-direct {v1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw v1

    .line 359
    :cond_c
    instance-of p0, v0, Lyi/j$a;

    .line 360
    .line 361
    if-eqz p0, :cond_e

    .line 362
    .line 363
    check-cast v0, Lyi/j$a;

    .line 364
    .line 365
    invoke-interface {v4}, Lkotlin/jvm/internal/d;->g()Ljava/lang/Class;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    iget-object v10, v0, Lyi/j$a;->a:Ljava/util/List;

    .line 370
    .line 371
    move-object p0, v10

    .line 372
    check-cast p0, Ljava/lang/Iterable;

    .line 373
    .line 374
    new-instance v7, Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-static {p0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 381
    .line 382
    .line 383
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 384
    .line 385
    .line 386
    move-result-object p0

    .line 387
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_d

    .line 392
    .line 393
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Ljava/lang/reflect/Method;

    .line 398
    .line 399
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    goto :goto_4

    .line 407
    :cond_d
    sget-object v8, Lzi/a$a;->POSITIONAL_CALL:Lzi/a$a;

    .line 408
    .line 409
    sget-object v9, Lzi/a$b;->JAVA:Lzi/a$b;

    .line 410
    .line 411
    new-instance v5, Lzi/a;

    .line 412
    .line 413
    invoke-direct/range {v5 .. v10}, Lzi/a;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;Lzi/a$a;Lzi/a$b;Ljava/util/List;)V

    .line 414
    .line 415
    .line 416
    return-object v5

    .line 417
    :cond_e
    new-instance p0, Lai/n;

    .line 418
    .line 419
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 420
    .line 421
    .line 422
    throw p0
.end method
