.class public final Lfj/q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfj/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lfj/q$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LEi/m<",
        "Lkotlin/Unit;",
        "Ljava/lang/StringBuilder;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lfj/q;


# direct methods
.method public constructor <init>(Lfj/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfj/q$a;->a:Lfj/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LEi/v;Ljava/lang/StringBuilder;)V
    .locals 9

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 7
    .line 8
    invoke-virtual {p0}, Lfj/q;->r()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lfj/q;->d:Lfj/w;

    .line 13
    .line 14
    const-string v2, "getTypeParameters(...)"

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-nez v0, :cond_c

    .line 18
    .line 19
    iget-object v0, v1, Lfj/w;->g:Lfj/v;

    .line 20
    .line 21
    sget-object v4, Lfj/w;->Y:[Lvi/l;

    .line 22
    .line 23
    const/4 v5, 0x5

    .line 24
    aget-object v5, v4, v5

    .line 25
    .line 26
    invoke-virtual {v0, v1, v5}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_b

    .line 37
    .line 38
    invoke-interface {p1}, LEi/a;->w0()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v5, "getContextReceiverParameters(...)"

    .line 43
    .line 44
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p2, v0}, Lfj/q;->C(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p0, p2, p1, v0}, Lfj/q;->y(Ljava/lang/StringBuilder;LFi/a;LFi/d;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, LEi/A;->getVisibility()LEi/r;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v5, "getVisibility(...)"

    .line 59
    .line 60
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0, p2}, Lfj/q;->i0(LEi/r;Ljava/lang/StringBuilder;)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1, p2}, Lfj/q;->N(LEi/b;Ljava/lang/StringBuilder;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, v1, Lfj/w;->T:Lfj/v;

    .line 70
    .line 71
    const/16 v5, 0x2c

    .line 72
    .line 73
    aget-object v6, v4, v5

    .line 74
    .line 75
    invoke-virtual {v0, v1, v6}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lfj/q;->L(LEi/A;Ljava/lang/StringBuilder;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    invoke-virtual {p0, p1, p2}, Lfj/q;->T(LEi/b;Ljava/lang/StringBuilder;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, v1, Lfj/w;->T:Lfj/v;

    .line 94
    .line 95
    aget-object v4, v4, v5

    .line 96
    .line 97
    invoke-virtual {v0, v1, v4}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    const-string v4, "suspend"

    .line 108
    .line 109
    if-eqz v0, :cond_9

    .line 110
    .line 111
    invoke-interface {p1}, LEi/v;->isOperator()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    const/16 v5, 0x27

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    const-string v7, "getOverriddenDescriptors(...)"

    .line 119
    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    invoke-interface {p1}, LEi/b;->k()Ljava/util/Collection;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    check-cast v0, Ljava/lang/Iterable;

    .line 130
    .line 131
    move-object v8, v0

    .line 132
    check-cast v8, Ljava/util/Collection;

    .line 133
    .line 134
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    if-eqz v8, :cond_3

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    check-cast v8, LEi/v;

    .line 156
    .line 157
    invoke-interface {v8}, LEi/v;->isOperator()Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-eqz v8, :cond_2

    .line 162
    .line 163
    iget-object v0, v1, Lfj/w;->O:Lfj/v;

    .line 164
    .line 165
    sget-object v8, Lfj/w;->Y:[Lvi/l;

    .line 166
    .line 167
    aget-object v8, v8, v5

    .line 168
    .line 169
    invoke-virtual {v0, v1, v8}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    :cond_3
    :goto_0
    move v0, v3

    .line 182
    goto :goto_1

    .line 183
    :cond_4
    move v0, v6

    .line 184
    :goto_1
    invoke-interface {p1}, LEi/v;->isInfix()Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-eqz v8, :cond_8

    .line 189
    .line 190
    invoke-interface {p1}, LEi/b;->k()Ljava/util/Collection;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v8, Ljava/lang/Iterable;

    .line 198
    .line 199
    move-object v7, v8

    .line 200
    check-cast v7, Ljava/util/Collection;

    .line 201
    .line 202
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 203
    .line 204
    .line 205
    move-result v7

    .line 206
    if-eqz v7, :cond_5

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_5
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    :cond_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-eqz v8, :cond_7

    .line 218
    .line 219
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    check-cast v8, LEi/v;

    .line 224
    .line 225
    invoke-interface {v8}, LEi/v;->isInfix()Z

    .line 226
    .line 227
    .line 228
    move-result v8

    .line 229
    if-eqz v8, :cond_6

    .line 230
    .line 231
    iget-object v7, v1, Lfj/w;->O:Lfj/v;

    .line 232
    .line 233
    sget-object v8, Lfj/w;->Y:[Lvi/l;

    .line 234
    .line 235
    aget-object v5, v8, v5

    .line 236
    .line 237
    invoke-virtual {v7, v1, v5}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    check-cast v5, Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_8

    .line 248
    .line 249
    :cond_7
    :goto_2
    move v6, v3

    .line 250
    :cond_8
    invoke-interface {p1}, LEi/v;->D()Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    const-string v7, "tailrec"

    .line 255
    .line 256
    invoke-virtual {p0, p2, v5, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {p1}, LEi/v;->isSuspend()Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    invoke-virtual {p0, p2, v5, v4}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-interface {p1}, LEi/v;->isInline()Z

    .line 267
    .line 268
    .line 269
    move-result v4

    .line 270
    const-string v5, "inline"

    .line 271
    .line 272
    invoke-virtual {p0, p2, v4, v5}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 273
    .line 274
    .line 275
    const-string v4, "infix"

    .line 276
    .line 277
    invoke-virtual {p0, p2, v6, v4}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 278
    .line 279
    .line 280
    const-string v4, "operator"

    .line 281
    .line 282
    invoke-virtual {p0, p2, v0, v4}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_9
    invoke-interface {p1}, LEi/v;->isSuspend()Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    invoke-virtual {p0, p2, v0, v4}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 291
    .line 292
    .line 293
    :goto_3
    invoke-virtual {p0, p1, p2}, Lfj/q;->K(LEi/b;Ljava/lang/StringBuilder;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0}, Lfj/q;->u()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_b

    .line 301
    .line 302
    invoke-interface {p1}, LEi/v;->B0()Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-eqz v0, :cond_a

    .line 307
    .line 308
    const-string v0, "/*isHiddenToOvercomeSignatureClash*/ "

    .line 309
    .line 310
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    :cond_a
    invoke-interface {p1}, LEi/v;->E0()Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_b

    .line 318
    .line 319
    const-string v0, "/*isHiddenForResolutionEverywhereBesideSupercalls*/ "

    .line 320
    .line 321
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    :cond_b
    const-string v0, "fun"

    .line 325
    .line 326
    invoke-virtual {p0, v0}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    const-string v0, " "

    .line 334
    .line 335
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-interface {p1}, LEi/a;->getTypeParameters()Ljava/util/List;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0, v0, p2, v3}, Lfj/q;->d0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, p1, p2}, Lfj/q;->V(LEi/b;Ljava/lang/StringBuilder;)V

    .line 349
    .line 350
    .line 351
    :cond_c
    invoke-virtual {p0, p1, p2, v3}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 352
    .line 353
    .line 354
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    const-string v3, "getValueParameters(...)"

    .line 359
    .line 360
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    check-cast v0, Ljava/util/Collection;

    .line 364
    .line 365
    invoke-interface {p1}, LEi/a;->e0()Z

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    invoke-virtual {p0, v0, v3, p2}, Lfj/q;->h0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {p0, p1, p2}, Lfj/q;->W(LEi/b;Ljava/lang/StringBuilder;)V

    .line 373
    .line 374
    .line 375
    invoke-interface {p1}, LEi/a;->getReturnType()Luj/z;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    iget-object v3, v1, Lfj/w;->l:Lfj/v;

    .line 380
    .line 381
    sget-object v4, Lfj/w;->Y:[Lvi/l;

    .line 382
    .line 383
    const/16 v5, 0xa

    .line 384
    .line 385
    aget-object v5, v4, v5

    .line 386
    .line 387
    invoke-virtual {v3, v1, v5}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    check-cast v3, Ljava/lang/Boolean;

    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    if-nez v3, :cond_f

    .line 398
    .line 399
    const/16 v3, 0x9

    .line 400
    .line 401
    aget-object v3, v4, v3

    .line 402
    .line 403
    iget-object v4, v1, Lfj/w;->k:Lfj/v;

    .line 404
    .line 405
    invoke-virtual {v4, v1, v3}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    check-cast v1, Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-nez v1, :cond_d

    .line 416
    .line 417
    if-eqz v0, :cond_d

    .line 418
    .line 419
    sget-object v1, LBi/m;->e:Ldj/f;

    .line 420
    .line 421
    sget-object v1, LBi/s$a;->d:Ldj/d;

    .line 422
    .line 423
    invoke-static {v0, v1}, LBi/m;->E(Luj/z;Ldj/d;)Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    if-nez v1, :cond_f

    .line 428
    .line 429
    :cond_d
    const-string v1, ": "

    .line 430
    .line 431
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    if-nez v0, :cond_e

    .line 435
    .line 436
    const-string v0, "[NULL]"

    .line 437
    .line 438
    goto :goto_4

    .line 439
    :cond_e
    invoke-virtual {p0, v0}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    :goto_4
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    :cond_f
    invoke-interface {p1}, LEi/a;->getTypeParameters()Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {p0, p2, p1}, Lfj/q;->j0(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 454
    .line 455
    .line 456
    return-void
.end method

.method public final b(LHi/J;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v1, p2

    .line 2
    check-cast v1, Ljava/lang/StringBuilder;

    .line 3
    .line 4
    const-string p2, "builder"

    .line 5
    .line 6
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    sget-object v0, LEi/f;->ENUM_ENTRY:LEi/f;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x1

    .line 22
    if-ne p2, v0, :cond_0

    .line 23
    .line 24
    move p2, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move p2, v2

    .line 27
    :goto_0
    invoke-virtual {p0}, Lfj/q;->r()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v4, 0x0

    .line 32
    const-string v5, "companion object"

    .line 33
    .line 34
    const-string v6, "getVisibility(...)"

    .line 35
    .line 36
    if-nez v0, :cond_c

    .line 37
    .line 38
    invoke-interface {p1}, LEi/e;->Y()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v7, "getContextReceivers(...)"

    .line 43
    .line 44
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1, v0}, Lfj/q;->C(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v1, p1, v4}, Lfj/q;->y(Ljava/lang/StringBuilder;LFi/a;LFi/d;)V

    .line 51
    .line 52
    .line 53
    if-nez p2, :cond_1

    .line 54
    .line 55
    invoke-interface {p1}, LEi/e;->getVisibility()LEi/r;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0, v1}, Lfj/q;->i0(LEi/r;Ljava/lang/StringBuilder;)Z

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sget-object v7, LEi/f;->INTERFACE:LEi/f;

    .line 70
    .line 71
    if-ne v0, v7, :cond_2

    .line 72
    .line 73
    invoke-interface {p1}, LEi/e;->p()LEi/B;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sget-object v7, LEi/B;->ABSTRACT:LEi/B;

    .line 78
    .line 79
    if-eq v0, v7, :cond_4

    .line 80
    .line 81
    :cond_2
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, LEi/f;->a()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    invoke-interface {p1}, LEi/e;->p()LEi/B;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sget-object v7, LEi/B;->FINAL:LEi/B;

    .line 96
    .line 97
    if-eq v0, v7, :cond_4

    .line 98
    .line 99
    :cond_3
    invoke-interface {p1}, LEi/e;->p()LEi/B;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v7, "getModality(...)"

    .line 104
    .line 105
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1}, Lfj/q;->v(LEi/A;)LEi/B;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-virtual {p0, v0, v1, v7}, Lfj/q;->M(LEi/B;Ljava/lang/StringBuilder;LEi/B;)V

    .line 113
    .line 114
    .line 115
    :cond_4
    invoke-virtual {p0, p1, v1}, Lfj/q;->L(LEi/A;Ljava/lang/StringBuilder;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lfj/q;->q()Ljava/util/Set;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    sget-object v7, Lfj/r;->INNER:Lfj/r;

    .line 123
    .line 124
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-interface {p1}, LEi/i;->A()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_5

    .line 135
    .line 136
    move v0, v3

    .line 137
    goto :goto_1

    .line 138
    :cond_5
    move v0, v2

    .line 139
    :goto_1
    const-string v7, "inner"

    .line 140
    .line 141
    invoke-virtual {p0, v1, v0, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Lfj/q;->q()Ljava/util/Set;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    sget-object v7, Lfj/r;->DATA:Lfj/r;

    .line 149
    .line 150
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_6

    .line 155
    .line 156
    invoke-interface {p1}, LEi/e;->G0()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_6

    .line 161
    .line 162
    move v0, v3

    .line 163
    goto :goto_2

    .line 164
    :cond_6
    move v0, v2

    .line 165
    :goto_2
    const-string v7, "data"

    .line 166
    .line 167
    invoke-virtual {p0, v1, v0, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lfj/q;->q()Ljava/util/Set;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    sget-object v7, Lfj/r;->INLINE:Lfj/r;

    .line 175
    .line 176
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_7

    .line 181
    .line 182
    invoke-interface {p1}, LEi/e;->isInline()Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_7

    .line 187
    .line 188
    move v0, v3

    .line 189
    goto :goto_3

    .line 190
    :cond_7
    move v0, v2

    .line 191
    :goto_3
    const-string v7, "inline"

    .line 192
    .line 193
    invoke-virtual {p0, v1, v0, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Lfj/q;->q()Ljava/util/Set;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    sget-object v7, Lfj/r;->VALUE:Lfj/r;

    .line 201
    .line 202
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_8

    .line 207
    .line 208
    invoke-interface {p1}, LEi/e;->q()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_8

    .line 213
    .line 214
    move v0, v3

    .line 215
    goto :goto_4

    .line 216
    :cond_8
    move v0, v2

    .line 217
    :goto_4
    const-string v7, "value"

    .line 218
    .line 219
    invoke-virtual {p0, v1, v0, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Lfj/q;->q()Ljava/util/Set;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    sget-object v7, Lfj/r;->FUN:Lfj/r;

    .line 227
    .line 228
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_9

    .line 233
    .line 234
    invoke-interface {p1}, LEi/e;->c0()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_9

    .line 239
    .line 240
    move v0, v3

    .line 241
    goto :goto_5

    .line 242
    :cond_9
    move v0, v2

    .line 243
    :goto_5
    const-string v7, "fun"

    .line 244
    .line 245
    invoke-virtual {p0, v1, v0, v7}, Lfj/q;->O(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 246
    .line 247
    .line 248
    instance-of v0, p1, LEi/f0;

    .line 249
    .line 250
    if-eqz v0, :cond_a

    .line 251
    .line 252
    const-string v0, "typealias"

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_a
    invoke-interface {p1}, LEi/e;->Z()Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_b

    .line 260
    .line 261
    move-object v0, v5

    .line 262
    goto :goto_6

    .line 263
    :cond_b
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    sget-object v7, Lfj/n$a$a;->a:[I

    .line 268
    .line 269
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    aget v0, v7, v0

    .line 274
    .line 275
    packed-switch v0, :pswitch_data_0

    .line 276
    .line 277
    .line 278
    new-instance p0, Lai/n;

    .line 279
    .line 280
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 281
    .line 282
    .line 283
    throw p0

    .line 284
    :pswitch_0
    const-string v0, "enum entry"

    .line 285
    .line 286
    goto :goto_6

    .line 287
    :pswitch_1
    const-string v0, "annotation class"

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :pswitch_2
    const-string v0, "object"

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :pswitch_3
    const-string v0, "enum class"

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :pswitch_4
    const-string v0, "interface"

    .line 297
    .line 298
    goto :goto_6

    .line 299
    :pswitch_5
    const-string v0, "class"

    .line 300
    .line 301
    :goto_6
    invoke-virtual {p0, v0}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    :cond_c
    invoke-static {p1}, Lgj/h;->l(LEi/k;)Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    iget-object v7, p0, Lfj/q;->d:Lfj/w;

    .line 313
    .line 314
    if-nez v0, :cond_e

    .line 315
    .line 316
    invoke-virtual {p0}, Lfj/q;->r()Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-nez v0, :cond_d

    .line 321
    .line 322
    invoke-static {v1}, Lfj/q;->X(Ljava/lang/StringBuilder;)V

    .line 323
    .line 324
    .line 325
    :cond_d
    invoke-virtual {p0, p1, v1, v3}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 326
    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_e
    iget-object v0, v7, Lfj/w;->G:Lfj/v;

    .line 330
    .line 331
    sget-object v8, Lfj/w;->Y:[Lvi/l;

    .line 332
    .line 333
    const/16 v9, 0x1f

    .line 334
    .line 335
    aget-object v8, v8, v9

    .line 336
    .line 337
    invoke-virtual {v0, v7, v8}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    check-cast v0, Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    const-string v8, "getName(...)"

    .line 348
    .line 349
    if-eqz v0, :cond_10

    .line 350
    .line 351
    invoke-virtual {p0}, Lfj/q;->r()Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_f

    .line 356
    .line 357
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    :cond_f
    invoke-static {v1}, Lfj/q;->X(Ljava/lang/StringBuilder;)V

    .line 361
    .line 362
    .line 363
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    if-eqz v0, :cond_10

    .line 368
    .line 369
    const-string v5, "of "

    .line 370
    .line 371
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-interface {v0}, LEi/k;->getName()Ldj/f;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {p0, v0, v2}, Lfj/q;->P(Ldj/f;Z)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    :cond_10
    invoke-virtual {p0}, Lfj/q;->u()Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-nez v0, :cond_11

    .line 393
    .line 394
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    sget-object v5, Ldj/h;->b:Ldj/f;

    .line 399
    .line 400
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-nez v0, :cond_13

    .line 405
    .line 406
    :cond_11
    invoke-virtual {p0}, Lfj/q;->r()Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-nez v0, :cond_12

    .line 411
    .line 412
    invoke-static {v1}, Lfj/q;->X(Ljava/lang/StringBuilder;)V

    .line 413
    .line 414
    .line 415
    :cond_12
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {p0, v0, v3}, Lfj/q;->P(Ldj/f;Z)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    :cond_13
    :goto_7
    if-eqz p2, :cond_14

    .line 430
    .line 431
    goto/16 :goto_9

    .line 432
    .line 433
    :cond_14
    invoke-interface {p1}, LEi/e;->n()Ljava/util/List;

    .line 434
    .line 435
    .line 436
    move-result-object p2

    .line 437
    const-string v0, "getDeclaredTypeParameters(...)"

    .line 438
    .line 439
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {p0, p2, v1, v2}, Lfj/q;->d0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {p0, p1, v1}, Lfj/q;->A(LEi/i;Ljava/lang/StringBuilder;)V

    .line 446
    .line 447
    .line 448
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    invoke-virtual {v0}, LEi/f;->a()Z

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    if-nez v0, :cond_15

    .line 457
    .line 458
    iget-object v0, v7, Lfj/w;->i:Lfj/v;

    .line 459
    .line 460
    sget-object v2, Lfj/w;->Y:[Lvi/l;

    .line 461
    .line 462
    const/4 v5, 0x7

    .line 463
    aget-object v2, v2, v5

    .line 464
    .line 465
    invoke-virtual {v0, v7, v2}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    check-cast v0, Ljava/lang/Boolean;

    .line 470
    .line 471
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 472
    .line 473
    .line 474
    move-result v0

    .line 475
    if-eqz v0, :cond_15

    .line 476
    .line 477
    invoke-interface {p1}, LEi/e;->F()LEi/d;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    if-eqz v0, :cond_15

    .line 482
    .line 483
    const-string v2, " "

    .line 484
    .line 485
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {p0, v1, v0, v4}, Lfj/q;->y(Ljava/lang/StringBuilder;LFi/a;LFi/d;)V

    .line 489
    .line 490
    .line 491
    invoke-interface {v0}, LEi/A;->getVisibility()LEi/r;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {p0, v2, v1}, Lfj/q;->i0(LEi/r;Ljava/lang/StringBuilder;)Z

    .line 499
    .line 500
    .line 501
    const-string v2, "constructor"

    .line 502
    .line 503
    invoke-virtual {p0, v2}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    const-string v4, "getValueParameters(...)"

    .line 515
    .line 516
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    check-cast v2, Ljava/util/Collection;

    .line 520
    .line 521
    invoke-interface {v0}, LEi/a;->e0()Z

    .line 522
    .line 523
    .line 524
    move-result v0

    .line 525
    invoke-virtual {p0, v2, v0, v1}, Lfj/q;->h0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    .line 526
    .line 527
    .line 528
    :cond_15
    iget-object v0, v7, Lfj/w;->x:Lfj/v;

    .line 529
    .line 530
    sget-object v2, Lfj/w;->Y:[Lvi/l;

    .line 531
    .line 532
    const/16 v4, 0x16

    .line 533
    .line 534
    aget-object v2, v2, v4

    .line 535
    .line 536
    invoke-virtual {v0, v7, v2}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    check-cast v0, Ljava/lang/Boolean;

    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 543
    .line 544
    .line 545
    move-result v0

    .line 546
    if-eqz v0, :cond_16

    .line 547
    .line 548
    goto :goto_8

    .line 549
    :cond_16
    invoke-interface {p1}, LEi/e;->m()Luj/H;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    invoke-static {v0}, LBi/m;->F(Luj/z;)Z

    .line 554
    .line 555
    .line 556
    move-result v0

    .line 557
    if-eqz v0, :cond_17

    .line 558
    .line 559
    goto :goto_8

    .line 560
    :cond_17
    invoke-interface {p1}, LEi/h;->i()Luj/Y;

    .line 561
    .line 562
    .line 563
    move-result-object p1

    .line 564
    invoke-interface {p1}, Luj/Y;->b()Ljava/util/Collection;

    .line 565
    .line 566
    .line 567
    move-result-object p1

    .line 568
    const-string v0, "getSupertypes(...)"

    .line 569
    .line 570
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    if-nez v0, :cond_19

    .line 578
    .line 579
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    if-ne v0, v3, :cond_18

    .line 584
    .line 585
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    check-cast v0, Luj/z;

    .line 594
    .line 595
    invoke-static {v0}, LBi/m;->y(Luj/z;)Z

    .line 596
    .line 597
    .line 598
    move-result v0

    .line 599
    if-eqz v0, :cond_18

    .line 600
    .line 601
    goto :goto_8

    .line 602
    :cond_18
    invoke-static {v1}, Lfj/q;->X(Ljava/lang/StringBuilder;)V

    .line 603
    .line 604
    .line 605
    const-string v0, ": "

    .line 606
    .line 607
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    move-object v0, p1

    .line 611
    check-cast v0, Ljava/lang/Iterable;

    .line 612
    .line 613
    new-instance v5, LBi/l;

    .line 614
    .line 615
    const/4 p1, 0x2

    .line 616
    invoke-direct {v5, p0, p1}, LBi/l;-><init>(Ljava/lang/Object;I)V

    .line 617
    .line 618
    .line 619
    const/4 v3, 0x0

    .line 620
    const/4 v4, 0x0

    .line 621
    const-string v2, ", "

    .line 622
    .line 623
    const/16 v6, 0x3c

    .line 624
    .line 625
    invoke-static/range {v0 .. v6}, Lbi/v;->h0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 626
    .line 627
    .line 628
    :cond_19
    :goto_8
    invoke-virtual {p0, v1, p2}, Lfj/q;->j0(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 629
    .line 630
    .line 631
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 632
    .line 633
    return-object p0

    .line 634
    nop

    .line 635
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(LHi/N;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, p1, p2, v0}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public final d(LHi/P;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v0, "package-fragment"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, LHi/P;->e:Ldj/c;

    .line 23
    .line 24
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lfj/q;->H(Ldj/d;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-lez v1, :cond_0

    .line 35
    .line 36
    const-string v1, " "

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lfj/q;->d:Lfj/w;

    .line 45
    .line 46
    invoke-virtual {v0}, Lfj/w;->n()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const-string v0, " in "

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, LHi/P;->d()LEi/D;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-virtual {p0, p1, p2, v0}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 63
    .line 64
    .line 65
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method

.method public final e(LEi/T;Ljava/lang/StringBuilder;Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lfj/q$a;->a:Lfj/q;

    .line 2
    .line 3
    iget-object v1, v0, Lfj/q;->d:Lfj/w;

    .line 4
    .line 5
    iget-object v2, v1, Lfj/w;->H:Lfj/v;

    .line 6
    .line 7
    sget-object v3, Lfj/w;->Y:[Lvi/l;

    .line 8
    .line 9
    const/16 v4, 0x20

    .line 10
    .line 11
    aget-object v3, v3, v4

    .line 12
    .line 13
    invoke-virtual {v2, v1, v3}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lfj/B;

    .line 18
    .line 19
    sget-object v2, Lfj/q$a$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    aget v1, v2, v1

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    if-eq v1, v2, :cond_2

    .line 29
    .line 30
    const/4 p3, 0x2

    .line 31
    if-eq v1, p3, :cond_1

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    if-ne v1, p0, :cond_0

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance p0, Lai/n;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    invoke-virtual {p0, p1, p2}, Lfj/q$a;->a(LEi/v;Ljava/lang/StringBuilder;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-virtual {v0, p1, p2}, Lfj/q;->L(LEi/A;Ljava/lang/StringBuilder;)V

    .line 48
    .line 49
    .line 50
    const-string p0, " for "

    .line 51
    .line 52
    invoke-virtual {p3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-interface {p1}, LEi/T;->V()LEi/U;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string p1, "getCorrespondingProperty(...)"

    .line 64
    .line 65
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, p0, p2}, Lfj/q;->n(Lfj/q;LEi/U;Ljava/lang/StringBuilder;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final f(LHi/H;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v0, "package"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, LHi/H;->d:Ldj/c;

    .line 23
    .line 24
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lfj/q;->H(Ldj/d;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-lez v1, :cond_0

    .line 35
    .line 36
    const-string v1, " "

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lfj/q;->d:Lfj/w;

    .line 45
    .line 46
    invoke-virtual {v0}, Lfj/w;->n()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const-string v0, " in context of "

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    iget-object p1, p1, LHi/H;->c:LHi/N;

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2, v0}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 61
    .line 62
    .line 63
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method

.method public final g(LHi/n;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, p1, p2, v0}, Lfj/q;->b0(LEi/g0;Ljava/lang/StringBuilder;Z)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public final h(LHi/f;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string p0, "builder"

    .line 4
    .line 5
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LHi/s;->getName()Ldj/f;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public final i(LHi/T;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "descriptor"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "builder"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 14
    .line 15
    invoke-static {p0, p1, p2}, Lfj/q;->n(Lfj/q;LEi/U;Ljava/lang/StringBuilder;)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method public final j(LHi/U;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "getter"

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, v0}, Lfj/q$a;->e(LEi/T;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public final bridge synthetic k(LEi/v;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lfj/q$a;->a(LEi/v;Ljava/lang/StringBuilder;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method public final l(LHi/j;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, p2, p1, v0}, Lfj/q;->y(Ljava/lang/StringBuilder;LFi/a;LFi/d;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "getVisibility(...)"

    .line 18
    .line 19
    iget-object v1, p1, LHi/j;->f:LEi/p;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, p2}, Lfj/q;->i0(LEi/r;Ljava/lang/StringBuilder;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Lfj/q;->L(LEi/A;Ljava/lang/StringBuilder;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "typealias"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, " "

    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-virtual {p0, p1, p2, v0}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, LHi/j;->n()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {p0, v0, p2, v1}, Lfj/q;->d0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1, p2}, Lfj/q;->A(LEi/i;Ljava/lang/StringBuilder;)V

    .line 57
    .line 58
    .line 59
    const-string v0, " = "

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    check-cast p1, Lsj/w;

    .line 65
    .line 66
    invoke-virtual {p1}, Lsj/w;->s0()Luj/H;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p0, p1}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method

.method public final m(LHi/e0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, p1, v0, p2, v0}, Lfj/q;->g0(LEi/n0;ZLjava/lang/StringBuilder;Z)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public final n(LHi/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfj/q$a;->a:Lfj/q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, p2, p1, v0}, Lfj/q;->y(Ljava/lang/StringBuilder;LFi/a;LFi/d;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lfj/q;->d:Lfj/w;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    sget-object v1, Lfj/w;->Y:[Lvi/l;

    .line 23
    .line 24
    const/16 v2, 0xd

    .line 25
    .line 26
    aget-object v2, v1, v2

    .line 27
    .line 28
    iget-object v3, v0, Lfj/w;->o:Lfj/v;

    .line 29
    .line 30
    invoke-virtual {v3, v0, v2}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x1

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    invoke-virtual {p1}, LHi/o;->b0()LEi/e;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, LEi/e;->p()LEi/B;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    sget-object v5, LEi/B;->SEALED:LEi/B;

    .line 53
    .line 54
    if-eq v2, v5, :cond_1

    .line 55
    .line 56
    :cond_0
    invoke-virtual {p1}, LHi/D;->getVisibility()LEi/r;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v5, "getVisibility(...)"

    .line 61
    .line 62
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v2, p2}, Lfj/q;->i0(LEi/r;Ljava/lang/StringBuilder;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    move v2, v4

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move v2, v3

    .line 74
    :goto_0
    invoke-virtual {p0, p1, p2}, Lfj/q;->K(LEi/b;Ljava/lang/StringBuilder;)V

    .line 75
    .line 76
    .line 77
    const/16 v5, 0x28

    .line 78
    .line 79
    aget-object v5, v1, v5

    .line 80
    .line 81
    iget-object v6, v0, Lfj/w;->P:Lfj/v;

    .line 82
    .line 83
    invoke-virtual {v6, v0, v5}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    check-cast v5, Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    iget-boolean v6, p1, LHi/o;->g0:Z

    .line 94
    .line 95
    if-nez v5, :cond_3

    .line 96
    .line 97
    if-eqz v6, :cond_3

    .line 98
    .line 99
    if-eqz v2, :cond_2

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move v2, v3

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    :goto_1
    move v2, v4

    .line 105
    :goto_2
    if-eqz v2, :cond_4

    .line 106
    .line 107
    const-string v5, "constructor"

    .line 108
    .line 109
    invoke-virtual {p0, v5}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    :cond_4
    invoke-virtual {p1}, LHi/o;->X0()LEi/e;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v7, "getContainingDeclaration(...)"

    .line 121
    .line 122
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v7, v0, Lfj/w;->A:Lfj/v;

    .line 126
    .line 127
    const/16 v8, 0x19

    .line 128
    .line 129
    aget-object v9, v1, v8

    .line 130
    .line 131
    invoke-virtual {v7, v0, v9}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    check-cast v7, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_6

    .line 142
    .line 143
    if-eqz v2, :cond_5

    .line 144
    .line 145
    const-string v2, " "

    .line 146
    .line 147
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    :cond_5
    invoke-virtual {p0, v5, p2, v4}, Lfj/q;->Q(LEi/k;Ljava/lang/StringBuilder;Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, LHi/D;->getTypeParameters()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {p0, v2, p2, v3}, Lfj/q;->d0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    .line 158
    .line 159
    .line 160
    :cond_6
    invoke-virtual {p1}, LHi/D;->g()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    const-string v3, "getValueParameters(...)"

    .line 165
    .line 166
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    check-cast v2, Ljava/util/Collection;

    .line 170
    .line 171
    invoke-interface {p1}, LEi/a;->e0()Z

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    invoke-virtual {p0, v2, v4, p2}, Lfj/q;->h0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    .line 176
    .line 177
    .line 178
    const/16 v2, 0xf

    .line 179
    .line 180
    aget-object v1, v1, v2

    .line 181
    .line 182
    iget-object v2, v0, Lfj/w;->q:Lfj/v;

    .line 183
    .line 184
    invoke-virtual {v2, v0, v1}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    check-cast v1, Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_9

    .line 195
    .line 196
    if-nez v6, :cond_9

    .line 197
    .line 198
    invoke-interface {v5}, LEi/e;->F()LEi/d;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_9

    .line 203
    .line 204
    invoke-interface {v1}, LEi/a;->g()Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    check-cast v1, Ljava/lang/Iterable;

    .line 212
    .line 213
    new-instance v2, Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-eqz v3, :cond_8

    .line 227
    .line 228
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    move-object v4, v3

    .line 233
    check-cast v4, LEi/n0;

    .line 234
    .line 235
    invoke-interface {v4}, LEi/n0;->z0()Z

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    if-nez v5, :cond_7

    .line 240
    .line 241
    invoke-interface {v4}, LEi/n0;->t0()Luj/z;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    if-nez v4, :cond_7

    .line 246
    .line 247
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_9

    .line 256
    .line 257
    const-string v1, " : "

    .line 258
    .line 259
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string v1, "this"

    .line 263
    .line 264
    invoke-virtual {p0, v1}, Lfj/q;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    sget-object v6, Lfj/p;->a:Lfj/p;

    .line 272
    .line 273
    const-string v5, ")"

    .line 274
    .line 275
    const/16 v7, 0x18

    .line 276
    .line 277
    const-string v3, ", "

    .line 278
    .line 279
    const-string v4, "("

    .line 280
    .line 281
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    :cond_9
    iget-object v1, v0, Lfj/w;->A:Lfj/v;

    .line 289
    .line 290
    sget-object v2, Lfj/w;->Y:[Lvi/l;

    .line 291
    .line 292
    aget-object v2, v2, v8

    .line 293
    .line 294
    invoke-virtual {v1, v0, v2}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    check-cast v0, Ljava/lang/Boolean;

    .line 299
    .line 300
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    if-eqz v0, :cond_a

    .line 305
    .line 306
    invoke-virtual {p1}, LHi/D;->getTypeParameters()Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    invoke-virtual {p0, p2, p1}, Lfj/q;->j0(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 311
    .line 312
    .line 313
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 314
    .line 315
    return-object p0
.end method

.method public final o(LHi/V;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "setter"

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, v0}, Lfj/q$a;->e(LEi/T;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method
