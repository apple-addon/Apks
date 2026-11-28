.class public final LN4/v$d;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LN4/v$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN4/v$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/v$d;->a:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move-object/from16 v2, p0

    .line 5
    .line 6
    iget-object v2, v2, LN4/v$d;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, LN4/v$a;

    .line 13
    .line 14
    if-eqz v2, :cond_14

    .line 15
    .line 16
    iget v3, v0, Landroid/os/Message;->what:I

    .line 17
    .line 18
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 19
    .line 20
    iget v5, v0, Landroid/os/Message;->arg2:I

    .line 21
    .line 22
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/os/Message;->peekData()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v7, v2, LN4/v$a;->h:Landroid/util/SparseArray;

    .line 29
    .line 30
    iget-object v8, v2, LN4/v$a;->i:LN4/v;

    .line 31
    .line 32
    const/4 v9, 0x0

    .line 33
    iget-object v10, v8, LN4/v;->l:Ljava/util/ArrayList;

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    packed-switch v3, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :pswitch_0
    iget-object v0, v8, LN4/v;->H:LN4/v$a;

    .line 42
    .line 43
    if-ne v0, v2, :cond_12

    .line 44
    .line 45
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, LN4/v$b;

    .line 60
    .line 61
    invoke-interface {v2}, LN4/v$b;->b()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-ne v3, v5, :cond_0

    .line 66
    .line 67
    move-object v9, v2

    .line 68
    :cond_1
    iget-object v0, v8, LN4/v;->M:LC2/b;

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    instance-of v2, v9, LN4/i$e;

    .line 73
    .line 74
    if-eqz v2, :cond_2

    .line 75
    .line 76
    move-object v2, v9

    .line 77
    check-cast v2, LN4/i$e;

    .line 78
    .line 79
    iget-object v0, v0, LC2/b;->b:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, LN4/w;

    .line 82
    .line 83
    iget-object v0, v0, LN4/w;->b:LN4/a;

    .line 84
    .line 85
    iget-object v3, v0, LN4/a;->e:LN4/i$e;

    .line 86
    .line 87
    if-ne v3, v2, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0}, LN4/a;->c()LN4/m$g;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const/4 v3, 0x2

    .line 94
    invoke-virtual {v0, v2, v3, v1}, LN4/a;->l(LN4/m$g;IZ)V

    .line 95
    .line 96
    .line 97
    :cond_2
    if-eqz v9, :cond_12

    .line 98
    .line 99
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    invoke-interface {v9}, LN4/v$b;->c()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v8}, LN4/v;->l()V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_6

    .line 109
    .line 110
    :pswitch_1
    if-eqz v6, :cond_3

    .line 111
    .line 112
    instance-of v0, v6, Landroid/os/Bundle;

    .line 113
    .line 114
    if-eqz v0, :cond_12

    .line 115
    .line 116
    :cond_3
    check-cast v6, Landroid/os/Bundle;

    .line 117
    .line 118
    iget v0, v2, LN4/v$a;->f:I

    .line 119
    .line 120
    if-eqz v0, :cond_12

    .line 121
    .line 122
    const-string v0, "groupRoute"

    .line 123
    .line 124
    invoke-virtual {v6, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Landroid/os/Bundle;

    .line 129
    .line 130
    if-eqz v0, :cond_4

    .line 131
    .line 132
    new-instance v3, LN4/g;

    .line 133
    .line 134
    invoke-direct {v3, v0}, LN4/g;-><init>(Landroid/os/Bundle;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    move-object v3, v9

    .line 139
    :goto_0
    const-string v0, "dynamicRoutes"

    .line 140
    .line 141
    invoke-virtual {v6, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v4, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-eqz v6, :cond_7

    .line 159
    .line 160
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    check-cast v6, Landroid/os/Bundle;

    .line 165
    .line 166
    if-nez v6, :cond_5

    .line 167
    .line 168
    move-object v13, v9

    .line 169
    goto :goto_3

    .line 170
    :cond_5
    const-string v7, "mrDescriptor"

    .line 171
    .line 172
    invoke-virtual {v6, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    if-eqz v7, :cond_6

    .line 177
    .line 178
    new-instance v12, LN4/g;

    .line 179
    .line 180
    invoke-direct {v12, v7}, LN4/g;-><init>(Landroid/os/Bundle;)V

    .line 181
    .line 182
    .line 183
    move-object v14, v12

    .line 184
    goto :goto_2

    .line 185
    :cond_6
    move-object v14, v9

    .line 186
    :goto_2
    const-string v7, "selectionState"

    .line 187
    .line 188
    invoke-virtual {v6, v7, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 189
    .line 190
    .line 191
    move-result v15

    .line 192
    const-string v7, "isUnselectable"

    .line 193
    .line 194
    invoke-virtual {v6, v7, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 195
    .line 196
    .line 197
    move-result v16

    .line 198
    const-string v7, "isGroupable"

    .line 199
    .line 200
    invoke-virtual {v6, v7, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 201
    .line 202
    .line 203
    move-result v17

    .line 204
    const-string v7, "isTransferable"

    .line 205
    .line 206
    invoke-virtual {v6, v7, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 207
    .line 208
    .line 209
    move-result v18

    .line 210
    new-instance v13, LN4/i$b$a;

    .line 211
    .line 212
    invoke-direct/range {v13 .. v18}, LN4/i$b$a;-><init>(LN4/g;IZZZ)V

    .line 213
    .line 214
    .line 215
    :goto_3
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_7
    iget-object v0, v8, LN4/v;->H:LN4/v$a;

    .line 220
    .line 221
    if-ne v0, v2, :cond_14

    .line 222
    .line 223
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_9

    .line 232
    .line 233
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    check-cast v1, LN4/v$b;

    .line 238
    .line 239
    invoke-interface {v1}, LN4/v$b;->b()I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-ne v2, v5, :cond_8

    .line 244
    .line 245
    move-object v9, v1

    .line 246
    :cond_9
    instance-of v0, v9, LN4/v$e;

    .line 247
    .line 248
    if-eqz v0, :cond_14

    .line 249
    .line 250
    check-cast v9, LN4/v$e;

    .line 251
    .line 252
    invoke-virtual {v9, v3, v4}, LN4/i$b;->l(LN4/g;Ljava/util/ArrayList;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :pswitch_2
    instance-of v0, v6, Landroid/os/Bundle;

    .line 257
    .line 258
    if-eqz v0, :cond_12

    .line 259
    .line 260
    check-cast v6, Landroid/os/Bundle;

    .line 261
    .line 262
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, LN4/m$c;

    .line 267
    .line 268
    if-eqz v6, :cond_a

    .line 269
    .line 270
    const-string v1, "routeId"

    .line 271
    .line 272
    invoke-virtual {v6, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_a

    .line 277
    .line 278
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v6}, LN4/m$c;->b(Landroid/os/Bundle;)V

    .line 282
    .line 283
    .line 284
    goto/16 :goto_6

    .line 285
    .line 286
    :cond_a
    invoke-virtual {v0, v6}, LN4/m$c;->a(Landroid/os/Bundle;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_6

    .line 290
    .line 291
    :pswitch_3
    if-eqz v6, :cond_b

    .line 292
    .line 293
    instance-of v0, v6, Landroid/os/Bundle;

    .line 294
    .line 295
    if-eqz v0, :cond_12

    .line 296
    .line 297
    :cond_b
    check-cast v6, Landroid/os/Bundle;

    .line 298
    .line 299
    iget v0, v2, LN4/v$a;->f:I

    .line 300
    .line 301
    if-eqz v0, :cond_12

    .line 302
    .line 303
    invoke-static {v6}, LN4/k;->a(Landroid/os/Bundle;)LN4/k;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    iget-object v1, v8, LN4/v;->H:LN4/v$a;

    .line 308
    .line 309
    if-ne v1, v2, :cond_14

    .line 310
    .line 311
    invoke-virtual {v8, v0}, LN4/i;->f(LN4/k;)V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :pswitch_4
    if-eqz v6, :cond_c

    .line 316
    .line 317
    instance-of v1, v6, Landroid/os/Bundle;

    .line 318
    .line 319
    if-eqz v1, :cond_12

    .line 320
    .line 321
    :cond_c
    if-nez v0, :cond_d

    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_d
    const-string v1, "error"

    .line 325
    .line 326
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    :goto_4
    check-cast v6, Landroid/os/Bundle;

    .line 330
    .line 331
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    check-cast v0, LN4/m$c;

    .line 336
    .line 337
    if-eqz v0, :cond_12

    .line 338
    .line 339
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v6}, LN4/m$c;->a(Landroid/os/Bundle;)V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :pswitch_5
    if-eqz v6, :cond_e

    .line 347
    .line 348
    instance-of v0, v6, Landroid/os/Bundle;

    .line 349
    .line 350
    if-eqz v0, :cond_12

    .line 351
    .line 352
    :cond_e
    check-cast v6, Landroid/os/Bundle;

    .line 353
    .line 354
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    check-cast v0, LN4/m$c;

    .line 359
    .line 360
    if-eqz v0, :cond_12

    .line 361
    .line 362
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0, v6}, LN4/m$c;->b(Landroid/os/Bundle;)V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :pswitch_6
    if-eqz v6, :cond_f

    .line 370
    .line 371
    instance-of v0, v6, Landroid/os/Bundle;

    .line 372
    .line 373
    if-eqz v0, :cond_12

    .line 374
    .line 375
    :cond_f
    check-cast v6, Landroid/os/Bundle;

    .line 376
    .line 377
    iget v0, v2, LN4/v$a;->f:I

    .line 378
    .line 379
    if-nez v0, :cond_12

    .line 380
    .line 381
    iget v0, v2, LN4/v$a;->g:I

    .line 382
    .line 383
    if-ne v4, v0, :cond_12

    .line 384
    .line 385
    if-lt v5, v1, :cond_12

    .line 386
    .line 387
    iput v11, v2, LN4/v$a;->g:I

    .line 388
    .line 389
    iput v5, v2, LN4/v$a;->f:I

    .line 390
    .line 391
    invoke-static {v6}, LN4/k;->a(Landroid/os/Bundle;)LN4/k;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    iget-object v3, v8, LN4/v;->H:LN4/v$a;

    .line 396
    .line 397
    if-ne v3, v2, :cond_10

    .line 398
    .line 399
    invoke-virtual {v8, v0}, LN4/i;->f(LN4/k;)V

    .line 400
    .line 401
    .line 402
    :cond_10
    iget-object v0, v8, LN4/v;->H:LN4/v$a;

    .line 403
    .line 404
    if-ne v0, v2, :cond_14

    .line 405
    .line 406
    iput-boolean v1, v8, LN4/v;->L:Z

    .line 407
    .line 408
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    :goto_5
    if-ge v11, v0, :cond_11

    .line 413
    .line 414
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    check-cast v2, LN4/v$b;

    .line 419
    .line 420
    iget-object v3, v8, LN4/v;->H:LN4/v$a;

    .line 421
    .line 422
    invoke-interface {v2, v3}, LN4/v$b;->a(LN4/v$a;)V

    .line 423
    .line 424
    .line 425
    add-int/2addr v11, v1

    .line 426
    goto :goto_5

    .line 427
    :cond_11
    iget-object v0, v8, LN4/i;->e:LN4/h;

    .line 428
    .line 429
    if-eqz v0, :cond_14

    .line 430
    .line 431
    iget-object v2, v8, LN4/v;->H:LN4/v$a;

    .line 432
    .line 433
    iget v4, v2, LN4/v$a;->d:I

    .line 434
    .line 435
    add-int/2addr v1, v4

    .line 436
    iput v1, v2, LN4/v$a;->d:I

    .line 437
    .line 438
    const/4 v5, 0x0

    .line 439
    const/4 v7, 0x0

    .line 440
    const/16 v3, 0xa

    .line 441
    .line 442
    iget-object v6, v0, LN4/h;->a:Landroid/os/Bundle;

    .line 443
    .line 444
    invoke-virtual/range {v2 .. v7}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 445
    .line 446
    .line 447
    return-void

    .line 448
    :cond_12
    :goto_6
    sget v0, LN4/v;->Q:I

    .line 449
    .line 450
    return-void

    .line 451
    :pswitch_7
    iget v0, v2, LN4/v$a;->g:I

    .line 452
    .line 453
    if-ne v4, v0, :cond_13

    .line 454
    .line 455
    iput v11, v2, LN4/v$a;->g:I

    .line 456
    .line 457
    iget-object v0, v8, LN4/v;->H:LN4/v$a;

    .line 458
    .line 459
    if-ne v0, v2, :cond_13

    .line 460
    .line 461
    invoke-virtual {v8}, LN4/v;->k()V

    .line 462
    .line 463
    .line 464
    :cond_13
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    check-cast v0, LN4/m$c;

    .line 469
    .line 470
    if-eqz v0, :cond_14

    .line 471
    .line 472
    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0, v9}, LN4/m$c;->a(Landroid/os/Bundle;)V

    .line 476
    .line 477
    .line 478
    :cond_14
    :pswitch_8
    return-void

    .line 479
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_8
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
