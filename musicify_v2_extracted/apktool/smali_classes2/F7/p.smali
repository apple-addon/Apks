.class public final synthetic LF7/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LF7/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/p;->b:Ljava/lang/Object;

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
    .locals 15

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LF7/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LF7/p;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 13
    .line 14
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    sget-object p0, Lw0/C3;->a:Lz0/T;

    .line 21
    .line 22
    check-cast v2, Lw0/x1;

    .line 23
    .line 24
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lw0/A3;

    .line 29
    .line 30
    if-nez p0, :cond_1

    .line 31
    .line 32
    iget-object p0, v2, Lw0/x1;->W:Lv0/a;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2, p0}, Lo1/m;->s2(Lo1/j;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iput-object v1, v2, Lw0/x1;->W:Lv0/a;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p0, v2, Lw0/x1;->W:Lv0/a;

    .line 43
    .line 44
    if-nez p0, :cond_2

    .line 45
    .line 46
    new-instance v7, Lw0/w1;

    .line 47
    .line 48
    invoke-direct {v7, v2}, Lw0/w1;-><init>(Lw0/x1;)V

    .line 49
    .line 50
    .line 51
    new-instance v8, LO4/z;

    .line 52
    .line 53
    const/4 p0, 0x7

    .line 54
    invoke-direct {v8, v2, p0}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lv0/g;->a:LI/R0;

    .line 58
    .line 59
    new-instance v3, Lv0/a;

    .line 60
    .line 61
    iget-object v4, v2, Lw0/x1;->Q:LQ/k;

    .line 62
    .line 63
    iget-boolean v5, v2, Lw0/x1;->T:Z

    .line 64
    .line 65
    iget v6, v2, Lw0/x1;->U:F

    .line 66
    .line 67
    invoke-direct/range {v3 .. v8}, Lv0/h;-><init>(LQ/k;ZFLV0/C;Loi/a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v3}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 71
    .line 72
    .line 73
    iput-object v3, v2, Lw0/x1;->W:Lv0/a;

    .line 74
    .line 75
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_1
    check-cast v2, Lla/v0;

    .line 79
    .line 80
    iget-object p0, v2, Lla/v0;->j:Loi/a;

    .line 81
    .line 82
    if-eqz p0, :cond_3

    .line 83
    .line 84
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_2
    check-cast v2, Ldb/g;

    .line 91
    .line 92
    iget-object p0, v2, Ldb/g;->a:Ljava/lang/String;

    .line 93
    .line 94
    const-string v0, "Error toggling follow for "

    .line 95
    .line 96
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 102
    .line 103
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 108
    .line 109
    if-eqz p0, :cond_4

    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_4

    .line 116
    .line 117
    const v2, 0x7f0a0834

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v2}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    move-object p0, v1

    .line 126
    :goto_1
    instance-of v2, p0, Landroidx/navigation/fragment/NavHostFragment;

    .line 127
    .line 128
    if-eqz v2, :cond_5

    .line 129
    .line 130
    move-object v2, p0

    .line 131
    check-cast v2, Landroidx/navigation/fragment/NavHostFragment;

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_5
    move-object v2, v1

    .line 135
    :goto_2
    if-eqz v2, :cond_6

    .line 136
    .line 137
    invoke-virtual {v2}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    goto :goto_3

    .line 142
    :cond_6
    move-object v2, v1

    .line 143
    :goto_3
    sget-object v3, LM9/p;->a:LM9/p;

    .line 144
    .line 145
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    sget-object v3, LM9/p;->b:Ljava/util/Set;

    .line 149
    .line 150
    check-cast v3, Ljava/lang/Iterable;

    .line 151
    .line 152
    if-eqz v2, :cond_7

    .line 153
    .line 154
    iget-object v4, v2, LO4/w;->b:LR4/m;

    .line 155
    .line 156
    invoke-virtual {v4}, LR4/m;->f()LO4/G;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    if-eqz v4, :cond_7

    .line 161
    .line 162
    iget-object v4, v4, LO4/G;->b:LR4/o;

    .line 163
    .line 164
    iget v4, v4, LR4/o;->e:I

    .line 165
    .line 166
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    goto :goto_4

    .line 171
    :cond_7
    move-object v4, v1

    .line 172
    :goto_4
    invoke-static {v3, v4}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-nez v3, :cond_8

    .line 177
    .line 178
    if-eqz v2, :cond_b

    .line 179
    .line 180
    const p0, 0x7f0a0088

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, p0, v1, v1, v1}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 184
    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_8
    if-eqz p0, :cond_9

    .line 188
    .line 189
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    if-eqz p0, :cond_9

    .line 194
    .line 195
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_9
    move-object p0, v1

    .line 199
    :goto_5
    instance-of v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 200
    .line 201
    if-eqz v2, :cond_a

    .line 202
    .line 203
    move-object v1, p0

    .line 204
    check-cast v1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 205
    .line 206
    :cond_a
    if-eqz v1, :cond_b

    .line 207
    .line 208
    new-instance p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$j;

    .line 209
    .line 210
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$j;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 211
    .line 212
    .line 213
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 214
    .line 215
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$k;

    .line 216
    .line 217
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$k;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment$j;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 225
    .line 226
    const-class v3, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 227
    .line 228
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$l;

    .line 233
    .line 234
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$l;-><init>(Lai/k;)V

    .line 235
    .line 236
    .line 237
    new-instance v4, Lcom/apple/android/music/common/fragment/MusicContentFragment$m;

    .line 238
    .line 239
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$m;-><init>(Lai/k;)V

    .line 240
    .line 241
    .line 242
    new-instance v5, Lcom/apple/android/music/common/fragment/MusicContentFragment$n;

    .line 243
    .line 244
    invoke-direct {v5, v1, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$n;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Lai/k;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v1, v2, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 256
    .line 257
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(I)V

    .line 258
    .line 259
    .line 260
    :cond_b
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    .line 262
    return-object p0

    .line 263
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 264
    .line 265
    sget-object p0, Lcom/apple/android/music/utils/O;->a:Lcom/apple/android/music/utils/O;

    .line 266
    .line 267
    invoke-static {p0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 268
    .line 269
    .line 270
    check-cast v2, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 271
    .line 272
    invoke-virtual {v2}, Lcom/apple/android/music/account/DialogConnectorViewModel;->cancelAction()V

    .line 273
    .line 274
    .line 275
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object p0

    .line 278
    :pswitch_5
    check-cast v2, LO4/E;

    .line 279
    .line 280
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 284
    .line 285
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 286
    .line 287
    .line 288
    iget-object v1, v2, LO4/E;->g:Lai/t;

    .line 289
    .line 290
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    check-cast v1, Ljava/lang/Boolean;

    .line 295
    .line 296
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    if-nez v1, :cond_c

    .line 301
    .line 302
    goto/16 :goto_9

    .line 303
    .line 304
    :cond_c
    iget-object v1, v2, LO4/E;->a:Ljava/lang/String;

    .line 305
    .line 306
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    const-string v4, "parse(...)"

    .line 314
    .line 315
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    if-eqz v5, :cond_12

    .line 331
    .line 332
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    check-cast v5, Ljava/lang/String;

    .line 337
    .line 338
    new-instance v6, Ljava/lang/StringBuilder;

    .line 339
    .line 340
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3, v5}, Landroid/net/Uri;->getQueryParameters(Ljava/lang/String;)Ljava/util/List;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 348
    .line 349
    .line 350
    move-result v8

    .line 351
    if-gt v8, v0, :cond_11

    .line 352
    .line 353
    invoke-static {v7}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    check-cast v7, Ljava/lang/String;

    .line 358
    .line 359
    if-nez v7, :cond_d

    .line 360
    .line 361
    iput-boolean v0, v2, LO4/E;->i:Z

    .line 362
    .line 363
    move-object v7, v5

    .line 364
    :cond_d
    sget-object v8, LO4/E;->r:LGj/n;

    .line 365
    .line 366
    invoke-virtual {v8, v7}, LGj/n;->b(Ljava/lang/String;)LGj/k;

    .line 367
    .line 368
    .line 369
    move-result-object v8

    .line 370
    new-instance v9, LO4/E$a;

    .line 371
    .line 372
    invoke-direct {v9}, LO4/E$a;-><init>()V

    .line 373
    .line 374
    .line 375
    const/4 v10, 0x0

    .line 376
    :goto_8
    const-string v11, "quote(...)"

    .line 377
    .line 378
    const-string v12, "substring(...)"

    .line 379
    .line 380
    if-eqz v8, :cond_f

    .line 381
    .line 382
    iget-object v13, v8, LGj/k;->c:LGj/k$b;

    .line 383
    .line 384
    invoke-virtual {v13, v0}, LGj/k$b;->e(I)LGj/h;

    .line 385
    .line 386
    .line 387
    move-result-object v13

    .line 388
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    iget-object v13, v13, LGj/h;->a:Ljava/lang/String;

    .line 392
    .line 393
    iget-object v14, v9, LO4/E$a;->b:Ljava/util/ArrayList;

    .line 394
    .line 395
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    invoke-virtual {v8}, LGj/k;->a()Lui/f;

    .line 399
    .line 400
    .line 401
    move-result-object v13

    .line 402
    iget v13, v13, Lui/d;->a:I

    .line 403
    .line 404
    if-le v13, v10, :cond_e

    .line 405
    .line 406
    invoke-virtual {v8}, LGj/k;->a()Lui/f;

    .line 407
    .line 408
    .line 409
    move-result-object v13

    .line 410
    iget v13, v13, Lui/d;->a:I

    .line 411
    .line 412
    invoke-virtual {v7, v10, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v10

    .line 416
    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-static {v10}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v10

    .line 423
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    :cond_e
    const-string v10, "([\\s\\S]+?)?"

    .line 430
    .line 431
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v8}, LGj/k;->a()Lui/f;

    .line 435
    .line 436
    .line 437
    move-result-object v10

    .line 438
    iget v10, v10, Lui/d;->b:I

    .line 439
    .line 440
    add-int/2addr v10, v0

    .line 441
    invoke-virtual {v8}, LGj/k;->next()LGj/k;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    goto :goto_8

    .line 446
    :cond_f
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 447
    .line 448
    .line 449
    move-result v8

    .line 450
    if-ge v10, v8, :cond_10

    .line 451
    .line 452
    invoke-virtual {v7, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v7

    .line 456
    invoke-static {v7, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    invoke-static {v7}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    :cond_10
    const-string v7, "$"

    .line 470
    .line 471
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    const-string v7, "toString(...)"

    .line 479
    .line 480
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-static {v6}, LO4/E;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v6

    .line 487
    iput-object v6, v9, LO4/E$a;->a:Ljava/lang/String;

    .line 488
    .line 489
    invoke-interface {p0, v5, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    goto/16 :goto_7

    .line 493
    .line 494
    :cond_11
    const-string p0, "Query parameter "

    .line 495
    .line 496
    const-string v0, " must only be present once in "

    .line 497
    .line 498
    const-string v2, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."

    .line 499
    .line 500
    invoke-static {p0, v5, v0, v1, v2}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object p0

    .line 504
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 505
    .line 506
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object p0

    .line 510
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    throw v0

    .line 514
    :cond_12
    :goto_9
    return-object p0

    .line 515
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 516
    .line 517
    invoke-static {v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->h(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;

    .line 518
    .line 519
    .line 520
    move-result-object p0

    .line 521
    return-object p0

    .line 522
    nop

    .line 523
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
