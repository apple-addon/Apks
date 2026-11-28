.class public final Landroidx/mediarouter/app/q$h$g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q$h$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/q$h$g;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q$h$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/q$h$g$a;->a:Landroidx/mediarouter/app/q$h$g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$g$a;->a:Landroidx/mediarouter/app/q$h$g;

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/q$h$g;->u(LN4/m$g;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    xor-int/lit8 v0, p1, 0x1

    .line 10
    .line 11
    iget-object v1, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 12
    .line 13
    invoke-virtual {v1}, LN4/m$g;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    iget-object v3, p0, Landroidx/mediarouter/app/q$h$g;->H:Landroidx/mediarouter/app/q$h;

    .line 19
    .line 20
    const-string v4, "route must not be null"

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const-string v6, "There is no currently selected dynamic group route."

    .line 24
    .line 25
    if-nez p1, :cond_8

    .line 26
    .line 27
    iget-object v7, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 28
    .line 29
    iget-object v8, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 30
    .line 31
    iget-object v7, v7, Landroidx/mediarouter/app/q;->f:LN4/m;

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    if-eqz v8, :cond_7

    .line 37
    .line 38
    invoke-static {}, LN4/m;->b()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-object v7, v4, LN4/a;->d:LN4/m$g;

    .line 46
    .line 47
    invoke-virtual {v7}, LN4/m$g;->a()LN4/m$d;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    if-nez v7, :cond_0

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_0
    invoke-virtual {v7, v8}, LN4/m$d;->o(LN4/m$g;)Z

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    if-nez v9, :cond_1

    .line 60
    .line 61
    invoke-virtual {v8}, LN4/m$g;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_1
    iget-object v9, v7, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    invoke-interface {v9, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-eqz v9, :cond_2

    .line 77
    .line 78
    invoke-virtual {v8}, LN4/m$g;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_2
    invoke-virtual {v7}, LN4/m$g;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_4

    .line 88
    .line 89
    iget-object v4, v4, LN4/a;->e:LN4/i$e;

    .line 90
    .line 91
    instance-of v5, v4, LN4/i$b;

    .line 92
    .line 93
    if-eqz v5, :cond_3

    .line 94
    .line 95
    check-cast v4, LN4/i$b;

    .line 96
    .line 97
    iget-object v5, v8, LN4/m$g;->b:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v4, v5}, LN4/i$b;->m(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_0

    .line 103
    .line 104
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0

    .line 110
    :cond_4
    invoke-virtual {v7}, LN4/m$d;->n()Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_6

    .line 115
    .line 116
    invoke-virtual {v4, v7}, LN4/a;->f(LN4/m$d;)LN4/a$g;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    if-nez v4, :cond_5

    .line 121
    .line 122
    invoke-virtual {v7}, LN4/m$g;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    goto/16 :goto_0

    .line 126
    .line 127
    :cond_5
    throw v5

    .line 128
    :cond_6
    invoke-virtual {v7}, LN4/m$g;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    goto/16 :goto_0

    .line 132
    .line 133
    :cond_7
    new-instance p0, Ljava/lang/NullPointerException;

    .line 134
    .line 135
    invoke-direct {p0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_8
    iget-object v7, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 140
    .line 141
    iget-object v8, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 142
    .line 143
    iget-object v7, v7, Landroidx/mediarouter/app/q;->f:LN4/m;

    .line 144
    .line 145
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    if-eqz v8, :cond_1c

    .line 149
    .line 150
    invoke-static {}, LN4/m;->b()V

    .line 151
    .line 152
    .line 153
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    iget-object v7, v4, LN4/a;->d:LN4/m$g;

    .line 158
    .line 159
    invoke-virtual {v7}, LN4/m$g;->a()LN4/m$d;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    if-nez v7, :cond_9

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_9
    iget-object v9, v7, LN4/m$d;->x:LF/a;

    .line 167
    .line 168
    iget-object v10, v8, LN4/m$g;->c:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v9, v10}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    check-cast v9, LN4/i$b$a;

    .line 175
    .line 176
    if-eqz v9, :cond_10

    .line 177
    .line 178
    iget-boolean v9, v9, LN4/i$b$a;->c:Z

    .line 179
    .line 180
    if-eqz v9, :cond_10

    .line 181
    .line 182
    iget-object v9, v7, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    invoke-interface {v9, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v9

    .line 192
    if-nez v9, :cond_a

    .line 193
    .line 194
    invoke-virtual {v8}, LN4/m$g;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_a
    iget-object v9, v7, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-gt v9, v2, :cond_b

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_b
    invoke-virtual {v7}, LN4/m$g;->g()Z

    .line 212
    .line 213
    .line 214
    move-result v9

    .line 215
    if-eqz v9, :cond_d

    .line 216
    .line 217
    iget-object v4, v4, LN4/a;->e:LN4/i$e;

    .line 218
    .line 219
    instance-of v5, v4, LN4/i$b;

    .line 220
    .line 221
    if-eqz v5, :cond_c

    .line 222
    .line 223
    check-cast v4, LN4/i$b;

    .line 224
    .line 225
    iget-object v5, v8, LN4/m$g;->b:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v4, v5}, LN4/i$b;->n(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 232
    .line 233
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p0

    .line 237
    :cond_d
    invoke-virtual {v7}, LN4/m$d;->n()Z

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_f

    .line 242
    .line 243
    invoke-virtual {v4, v7}, LN4/a;->f(LN4/m$d;)LN4/a$g;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    if-nez v4, :cond_e

    .line 248
    .line 249
    invoke-virtual {v7}, LN4/m$g;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    goto :goto_0

    .line 253
    :cond_e
    throw v5

    .line 254
    :cond_f
    invoke-virtual {v7}, LN4/m$g;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    goto :goto_0

    .line 258
    :cond_10
    invoke-virtual {v8}, LN4/m$g;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    :goto_0
    xor-int/lit8 v4, v1, 0x1

    .line 262
    .line 263
    invoke-virtual {p0, v0, v4}, Landroidx/mediarouter/app/q$h$g;->v(ZZ)V

    .line 264
    .line 265
    .line 266
    if-eqz v1, :cond_12

    .line 267
    .line 268
    iget-object v1, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 269
    .line 270
    iget-object v1, v1, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 271
    .line 272
    iget-object v1, v1, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 273
    .line 274
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    iget-object v4, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 279
    .line 280
    iget-object v4, v4, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    :cond_11
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    if-eqz v5, :cond_12

    .line 295
    .line 296
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    check-cast v5, LN4/m$g;

    .line 301
    .line 302
    invoke-interface {v1, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    if-eq v6, v0, :cond_11

    .line 307
    .line 308
    iget-object v6, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 309
    .line 310
    iget-object v6, v6, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 311
    .line 312
    iget-object v5, v5, LN4/m$g;->c:Ljava/lang/String;

    .line 313
    .line 314
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    check-cast v5, Landroidx/mediarouter/app/q$f;

    .line 319
    .line 320
    instance-of v6, v5, Landroidx/mediarouter/app/q$h$g;

    .line 321
    .line 322
    if-eqz v6, :cond_11

    .line 323
    .line 324
    check-cast v5, Landroidx/mediarouter/app/q$h$g;

    .line 325
    .line 326
    invoke-virtual {v5, v0, v2}, Landroidx/mediarouter/app/q$h$g;->v(ZZ)V

    .line 327
    .line 328
    .line 329
    goto :goto_1

    .line 330
    :cond_12
    iget-object p0, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 331
    .line 332
    iget-object v1, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 333
    .line 334
    iget-object v4, v1, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 335
    .line 336
    iget-object v4, v4, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 337
    .line 338
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 343
    .line 344
    .line 345
    move-result v5

    .line 346
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    .line 347
    .line 348
    .line 349
    move-result v5

    .line 350
    invoke-virtual {p0}, LN4/m$g;->e()Z

    .line 351
    .line 352
    .line 353
    move-result v6

    .line 354
    const/4 v7, -0x1

    .line 355
    if-eqz v6, :cond_15

    .line 356
    .line 357
    iget-object p0, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 358
    .line 359
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    :cond_13
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 368
    .line 369
    .line 370
    move-result v6

    .line 371
    if-eqz v6, :cond_17

    .line 372
    .line 373
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    check-cast v6, LN4/m$g;

    .line 378
    .line 379
    invoke-interface {v4, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v6

    .line 383
    if-eq v6, v0, :cond_13

    .line 384
    .line 385
    if-nez p1, :cond_14

    .line 386
    .line 387
    move v6, v2

    .line 388
    goto :goto_3

    .line 389
    :cond_14
    move v6, v7

    .line 390
    :goto_3
    add-int/2addr v5, v6

    .line 391
    goto :goto_2

    .line 392
    :cond_15
    if-nez p1, :cond_16

    .line 393
    .line 394
    move v7, v2

    .line 395
    :cond_16
    add-int/2addr v5, v7

    .line 396
    :cond_17
    iget-object p0, v3, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 397
    .line 398
    iget-boolean p1, p0, Landroidx/mediarouter/app/q;->u0:Z

    .line 399
    .line 400
    const/4 v0, 0x0

    .line 401
    if-eqz p1, :cond_18

    .line 402
    .line 403
    iget-object p0, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 404
    .line 405
    iget-object p0, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 406
    .line 407
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 408
    .line 409
    .line 410
    move-result-object p0

    .line 411
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 412
    .line 413
    .line 414
    move-result p0

    .line 415
    if-le p0, v2, :cond_18

    .line 416
    .line 417
    move p0, v2

    .line 418
    goto :goto_4

    .line 419
    :cond_18
    move p0, v0

    .line 420
    :goto_4
    iget-boolean p1, v1, Landroidx/mediarouter/app/q;->u0:Z

    .line 421
    .line 422
    if-eqz p1, :cond_19

    .line 423
    .line 424
    const/4 p1, 0x2

    .line 425
    if-lt v5, p1, :cond_19

    .line 426
    .line 427
    goto :goto_5

    .line 428
    :cond_19
    move v2, v0

    .line 429
    :goto_5
    if-eq p0, v2, :cond_1b

    .line 430
    .line 431
    iget-object p0, v1, Landroidx/mediarouter/app/q;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 432
    .line 433
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->J(I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 434
    .line 435
    .line 436
    move-result-object p0

    .line 437
    instance-of p1, p0, Landroidx/mediarouter/app/q$h$d;

    .line 438
    .line 439
    if-eqz p1, :cond_1b

    .line 440
    .line 441
    check-cast p0, Landroidx/mediarouter/app/q$h$d;

    .line 442
    .line 443
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 444
    .line 445
    if-eqz v2, :cond_1a

    .line 446
    .line 447
    iget v0, p0, Landroidx/mediarouter/app/q$h$d;->z:I

    .line 448
    .line 449
    :cond_1a
    invoke-virtual {v3, p1, v0}, Landroidx/mediarouter/app/q$h;->w(Landroid/view/View;I)V

    .line 450
    .line 451
    .line 452
    :cond_1b
    return-void

    .line 453
    :cond_1c
    new-instance p0, Ljava/lang/NullPointerException;

    .line 454
    .line 455
    invoke-direct {p0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    throw p0
.end method
