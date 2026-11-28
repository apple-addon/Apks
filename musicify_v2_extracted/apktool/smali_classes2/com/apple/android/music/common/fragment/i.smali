.class public final synthetic Lcom/apple/android/music/common/fragment/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic b:Landroid/view/Menu;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Landroid/view/Menu;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/i;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/i;->b:Landroid/view/Menu;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/i;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/common/fragment/i;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x3

    .line 6
    move-object/from16 v4, p1

    .line 7
    .line 8
    check-cast v4, Ljava/util/List;

    .line 9
    .line 10
    iget-object v5, v0, Lcom/apple/android/music/common/fragment/i;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 11
    .line 12
    invoke-virtual {v5}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6}, Lcom/apple/android/music/common/NavTabsViewModel;->getPreviousTopLevelNavDestinations()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    iget-object v8, v0, Lcom/apple/android/music/common/fragment/i;->b:Landroid/view/Menu;

    .line 25
    .line 26
    if-eqz v8, :cond_0

    .line 27
    .line 28
    invoke-interface {v8}, Landroid/view/Menu;->size()I

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object v9, v4

    .line 35
    check-cast v9, Ljava/lang/Iterable;

    .line 36
    .line 37
    new-instance v13, LI/W0;

    .line 38
    .line 39
    invoke-direct {v13, v3}, LI/W0;-><init>(I)V

    .line 40
    .line 41
    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    const/4 v10, 0x0

    .line 45
    const/16 v14, 0x1f

    .line 46
    .line 47
    invoke-static/range {v9 .. v14}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    move-object v10, v6

    .line 53
    check-cast v10, Ljava/lang/Iterable;

    .line 54
    .line 55
    new-instance v14, LSa/E;

    .line 56
    .line 57
    invoke-direct {v14, v2}, LSa/E;-><init>(I)V

    .line 58
    .line 59
    .line 60
    const/4 v12, 0x0

    .line 61
    const/4 v13, 0x0

    .line 62
    const/4 v11, 0x0

    .line 63
    const/16 v15, 0x1f

    .line 64
    .line 65
    invoke-static/range {v10 .. v15}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    :cond_1
    if-nez v7, :cond_2

    .line 69
    .line 70
    move-object v10, v4

    .line 71
    check-cast v10, Ljava/util/Collection;

    .line 72
    .line 73
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_3

    .line 78
    .line 79
    :cond_2
    if-eqz v8, :cond_3

    .line 80
    .line 81
    invoke-interface {v8}, Landroid/view/Menu;->size()I

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-nez v8, :cond_35

    .line 86
    .line 87
    :cond_3
    const/4 v8, 0x0

    .line 88
    const/4 v10, 0x0

    .line 89
    if-eqz v6, :cond_b

    .line 90
    .line 91
    if-nez v7, :cond_b

    .line 92
    .line 93
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v6}, Landroidx/fragment/app/G;->H()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-lez v6, :cond_5

    .line 102
    .line 103
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    iget-object v7, v7, Landroidx/fragment/app/G;->d:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    check-cast v7, Landroidx/fragment/app/G$k;

    .line 118
    .line 119
    invoke-interface {v7}, Landroidx/fragment/app/G$k;->getId()I

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-ltz v7, :cond_4

    .line 124
    .line 125
    invoke-virtual {v6, v7, v1}, Landroidx/fragment/app/G;->V(II)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_5

    .line 130
    .line 131
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-virtual {v6}, Landroidx/fragment/app/G;->H()I

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_4
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 143
    .line 144
    const-string v1, "Bad id: "

    .line 145
    .line 146
    invoke-static {v7, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v0

    .line 154
    :cond_5
    :goto_0
    invoke-static {}, Lcom/apple/android/music/common/z;->a()Lhi/a;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    new-instance v7, Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    :cond_6
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-eqz v11, :cond_7

    .line 172
    .line 173
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    check-cast v11, Lcom/apple/android/music/common/z;

    .line 178
    .line 179
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    invoke-virtual {v11}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v11

    .line 187
    invoke-virtual {v12, v11}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 188
    .line 189
    .line 190
    move-result-object v11

    .line 191
    if-eqz v11, :cond_6

    .line 192
    .line 193
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_7
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-nez v6, :cond_9

    .line 202
    .line 203
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    new-instance v11, Landroidx/fragment/app/a;

    .line 211
    .line 212
    invoke-direct {v11, v6}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-eqz v7, :cond_8

    .line 224
    .line 225
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    check-cast v7, Landroidx/fragment/app/o;

    .line 230
    .line 231
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v11, v7}, Landroidx/fragment/app/a;->m(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 235
    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_8
    invoke-virtual {v11, v8}, Landroidx/fragment/app/a;->h(Z)I

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    invoke-virtual {v6}, Landroidx/fragment/app/G;->B()V

    .line 246
    .line 247
    .line 248
    :cond_9
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    instance-of v7, v6, Lcom/apple/android/music/common/MainActivity;

    .line 253
    .line 254
    if-eqz v7, :cond_a

    .line 255
    .line 256
    check-cast v6, Lcom/apple/android/music/common/MainActivity;

    .line 257
    .line 258
    goto :goto_3

    .line 259
    :cond_a
    move-object v6, v10

    .line 260
    :goto_3
    if-eqz v6, :cond_b

    .line 261
    .line 262
    invoke-virtual {v6}, Lcom/apple/android/music/common/MainActivity;->l1()V

    .line 263
    .line 264
    .line 265
    :cond_b
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    const v7, 0x7f050020

    .line 270
    .line 271
    .line 272
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    instance-of v11, v7, Lcom/apple/android/music/common/MainActivity;

    .line 281
    .line 282
    if-eqz v11, :cond_c

    .line 283
    .line 284
    check-cast v7, Lcom/apple/android/music/common/MainActivity;

    .line 285
    .line 286
    goto :goto_4

    .line 287
    :cond_c
    move-object v7, v10

    .line 288
    :goto_4
    new-instance v11, Ljava/util/LinkedHashMap;

    .line 289
    .line 290
    invoke-direct {v11}, Ljava/util/LinkedHashMap;-><init>()V

    .line 291
    .line 292
    .line 293
    const-string v12, "binding"

    .line 294
    .line 295
    if-nez v6, :cond_11

    .line 296
    .line 297
    new-instance v13, Lkotlin/Pair;

    .line 298
    .line 299
    iget-object v14, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 300
    .line 301
    if-eqz v14, :cond_10

    .line 302
    .line 303
    iget-object v14, v14, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 304
    .line 305
    if-eqz v14, :cond_d

    .line 306
    .line 307
    invoke-virtual {v14}, Luf/j;->getMenu()Landroid/view/Menu;

    .line 308
    .line 309
    .line 310
    move-result-object v14

    .line 311
    goto :goto_5

    .line 312
    :cond_d
    move-object v14, v10

    .line 313
    :goto_5
    iget-object v15, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 314
    .line 315
    if-eqz v15, :cond_f

    .line 316
    .line 317
    iget-object v15, v15, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 318
    .line 319
    if-eqz v15, :cond_e

    .line 320
    .line 321
    invoke-virtual {v15}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getMaxItemCount()I

    .line 322
    .line 323
    .line 324
    move-result v15

    .line 325
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v15

    .line 329
    goto :goto_6

    .line 330
    :cond_e
    move-object v15, v10

    .line 331
    :goto_6
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_f
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v10

    .line 339
    :cond_10
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw v10

    .line 343
    :cond_11
    new-instance v13, Lkotlin/Pair;

    .line 344
    .line 345
    if-eqz v7, :cond_12

    .line 346
    .line 347
    invoke-virtual {v7}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 348
    .line 349
    .line 350
    move-result-object v14

    .line 351
    if-eqz v14, :cond_12

    .line 352
    .line 353
    invoke-virtual {v14}, Lcom/google/android/material/navigation/NavigationView;->getMenu()Landroid/view/Menu;

    .line 354
    .line 355
    .line 356
    move-result-object v14

    .line 357
    goto :goto_7

    .line 358
    :cond_12
    move-object v14, v10

    .line 359
    :goto_7
    const v15, 0x7fffffff

    .line 360
    .line 361
    .line 362
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 363
    .line 364
    .line 365
    move-result-object v15

    .line 366
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :goto_8
    invoke-virtual {v13}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v14

    .line 373
    check-cast v14, Landroid/view/Menu;

    .line 374
    .line 375
    invoke-virtual {v13}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v13

    .line 379
    check-cast v13, Ljava/lang/Integer;

    .line 380
    .line 381
    if-eqz v14, :cond_1c

    .line 382
    .line 383
    if-eqz v13, :cond_1c

    .line 384
    .line 385
    invoke-interface {v14}, Landroid/view/Menu;->clear()V

    .line 386
    .line 387
    .line 388
    if-eqz v7, :cond_15

    .line 389
    .line 390
    invoke-virtual {v7}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 391
    .line 392
    .line 393
    move-result-object v15

    .line 394
    if-eqz v15, :cond_15

    .line 395
    .line 396
    invoke-virtual {v15}, Lcom/google/android/material/navigation/NavigationView;->getHeaderCount()I

    .line 397
    .line 398
    .line 399
    move-result v3

    .line 400
    move-object/from16 p1, v10

    .line 401
    .line 402
    move v10, v8

    .line 403
    :goto_9
    if-ge v10, v3, :cond_14

    .line 404
    .line 405
    move/from16 v16, v1

    .line 406
    .line 407
    iget-object v1, v15, Lcom/google/android/material/navigation/NavigationView;->j:Lrf/l;

    .line 408
    .line 409
    iget-object v2, v1, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 410
    .line 411
    invoke-virtual {v2, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    iget-object v8, v1, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 416
    .line 417
    invoke-virtual {v8, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 418
    .line 419
    .line 420
    iget-object v2, v1, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 421
    .line 422
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    if-lez v2, :cond_13

    .line 427
    .line 428
    move/from16 v18, v3

    .line 429
    .line 430
    goto :goto_a

    .line 431
    :cond_13
    iget-object v2, v1, Lrf/l;->a:Lcom/google/android/material/internal/NavigationMenuView;

    .line 432
    .line 433
    iget v1, v1, Lrf/l;->b0:I

    .line 434
    .line 435
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 436
    .line 437
    .line 438
    move-result v8

    .line 439
    move/from16 v18, v3

    .line 440
    .line 441
    const/4 v3, 0x0

    .line 442
    invoke-virtual {v2, v3, v1, v3, v8}, Landroid/view/View;->setPadding(IIII)V

    .line 443
    .line 444
    .line 445
    :goto_a
    add-int/lit8 v10, v10, 0x1

    .line 446
    .line 447
    move/from16 v1, v16

    .line 448
    .line 449
    move/from16 v3, v18

    .line 450
    .line 451
    const/4 v2, 0x2

    .line 452
    const/4 v8, 0x0

    .line 453
    goto :goto_9

    .line 454
    :cond_14
    move/from16 v16, v1

    .line 455
    .line 456
    goto :goto_b

    .line 457
    :cond_15
    move/from16 v16, v1

    .line 458
    .line 459
    move-object/from16 p1, v10

    .line 460
    .line 461
    :goto_b
    new-instance v1, Lcom/apple/android/music/common/fragment/d;

    .line 462
    .line 463
    invoke-direct {v1, v5, v11}, Lcom/apple/android/music/common/fragment/d;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/util/LinkedHashMap;)V

    .line 464
    .line 465
    .line 466
    new-instance v2, LS/V;

    .line 467
    .line 468
    const/4 v3, 0x2

    .line 469
    invoke-direct {v2, v7, v3, v5}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 470
    .line 471
    .line 472
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    const/4 v7, 0x0

    .line 477
    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 478
    .line 479
    .line 480
    move-result v8

    .line 481
    const v9, 0x7f0a081f

    .line 482
    .line 483
    .line 484
    if-eqz v8, :cond_1b

    .line 485
    .line 486
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v8

    .line 490
    add-int/lit8 v10, v7, 0x1

    .line 491
    .line 492
    if-ltz v7, :cond_1a

    .line 493
    .line 494
    check-cast v8, Lcom/apple/android/music/common/y;

    .line 495
    .line 496
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 497
    .line 498
    .line 499
    move-result v15

    .line 500
    if-ge v7, v15, :cond_18

    .line 501
    .line 502
    iget-object v7, v8, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 503
    .line 504
    if-eqz v7, :cond_16

    .line 505
    .line 506
    invoke-virtual {v7}, Lcom/apple/android/music/common/z;->n()I

    .line 507
    .line 508
    .line 509
    move-result v7

    .line 510
    goto :goto_d

    .line 511
    :cond_16
    const/4 v7, 0x0

    .line 512
    :goto_d
    iget-object v15, v8, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 513
    .line 514
    if-eqz v15, :cond_17

    .line 515
    .line 516
    invoke-virtual {v15}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v15

    .line 520
    :goto_e
    move-object/from16 v18, v3

    .line 521
    .line 522
    const/4 v3, 0x0

    .line 523
    goto :goto_f

    .line 524
    :cond_17
    const-string v15, "null"

    .line 525
    .line 526
    goto :goto_e

    .line 527
    :goto_f
    invoke-interface {v14, v9, v7, v3, v15}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 528
    .line 529
    .line 530
    move-result-object v7

    .line 531
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v1, v7, v8}, Lcom/apple/android/music/common/fragment/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    goto :goto_10

    .line 538
    :cond_18
    move-object/from16 v18, v3

    .line 539
    .line 540
    iget-object v3, v8, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 541
    .line 542
    if-eqz v3, :cond_19

    .line 543
    .line 544
    invoke-virtual {v3}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    :cond_19
    :goto_10
    move v7, v10

    .line 548
    move-object/from16 v3, v18

    .line 549
    .line 550
    goto :goto_c

    .line 551
    :cond_1a
    invoke-static {}, Lbi/o;->z()V

    .line 552
    .line 553
    .line 554
    throw p1

    .line 555
    :cond_1b
    move/from16 v1, v16

    .line 556
    .line 557
    invoke-interface {v14, v9, v1, v1}, Landroid/view/Menu;->setGroupCheckable(IZZ)V

    .line 558
    .line 559
    .line 560
    if-eqz v6, :cond_1c

    .line 561
    .line 562
    move-object/from16 v1, p1

    .line 563
    .line 564
    invoke-virtual {v2, v1}, LS/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    :cond_1c
    new-instance v1, LO4/w;

    .line 568
    .line 569
    invoke-virtual {v5}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    const-string v3, "requireContext(...)"

    .line 574
    .line 575
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    invoke-direct {v1, v2}, LO4/w;-><init>(Landroid/content/Context;)V

    .line 579
    .line 580
    .line 581
    iget-object v2, v1, LO4/w;->b:LR4/m;

    .line 582
    .line 583
    iget-object v2, v2, LR4/m;->s:LO4/T;

    .line 584
    .line 585
    new-instance v6, Landroidx/navigation/fragment/FragmentNavigator;

    .line 586
    .line 587
    invoke-virtual {v5}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 588
    .line 589
    .line 590
    move-result-object v7

    .line 591
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 595
    .line 596
    .line 597
    move-result-object v3

    .line 598
    const-string v8, "getChildFragmentManager(...)"

    .line 599
    .line 600
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    const v9, 0x7f0a0a9d

    .line 604
    .line 605
    .line 606
    invoke-direct {v6, v7, v3, v9}, Landroidx/navigation/fragment/FragmentNavigator;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;I)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v2, v6}, LO4/T;->a(LO4/S;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v1}, LO4/w;->c()LO4/K;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    const v2, 0x7f110007

    .line 617
    .line 618
    .line 619
    invoke-virtual {v1, v2}, LO4/K;->b(I)LO4/H;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    invoke-virtual {v5}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    invoke-virtual {v2}, Lcom/apple/android/music/common/NavTabsViewModel;->getLastSeenBottomTabIdentifier()Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v2

    .line 631
    if-eqz v2, :cond_1d

    .line 632
    .line 633
    invoke-static {v2}, Lcom/apple/android/music/common/z;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/z;

    .line 634
    .line 635
    .line 636
    move-result-object v2

    .line 637
    goto :goto_11

    .line 638
    :cond_1d
    const/4 v2, 0x0

    .line 639
    :goto_11
    if-eqz v2, :cond_1e

    .line 640
    .line 641
    invoke-virtual {v2}, Lcom/apple/android/music/common/z;->o()Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v2

    .line 645
    goto :goto_12

    .line 646
    :cond_1e
    const/4 v2, 0x0

    .line 647
    :goto_12
    sget-object v3, Lcom/apple/android/music/common/NavTabsViewModel;->Companion:Lcom/apple/android/music/common/NavTabsViewModel$b;

    .line 648
    .line 649
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 650
    .line 651
    .line 652
    invoke-static {}, Lcom/apple/android/music/common/NavTabsViewModel;->access$getDEFAULT_START_TAB$cp()Lcom/apple/android/music/common/z;

    .line 653
    .line 654
    .line 655
    move-result-object v3

    .line 656
    invoke-virtual {v3}, Lcom/apple/android/music/common/z;->o()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    invoke-interface {v11, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 661
    .line 662
    .line 663
    move-result v6

    .line 664
    if-eqz v6, :cond_1f

    .line 665
    .line 666
    invoke-virtual {v11, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    check-cast v2, Lcom/apple/android/music/common/y;

    .line 671
    .line 672
    goto :goto_13

    .line 673
    :cond_1f
    invoke-interface {v11, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 674
    .line 675
    .line 676
    move-result v2

    .line 677
    if-eqz v2, :cond_20

    .line 678
    .line 679
    invoke-virtual {v11, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    check-cast v2, Lcom/apple/android/music/common/y;

    .line 684
    .line 685
    goto :goto_13

    .line 686
    :cond_20
    invoke-virtual {v11}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    check-cast v2, Ljava/lang/Iterable;

    .line 691
    .line 692
    invoke-static {v2}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    check-cast v2, Lcom/apple/android/music/common/y;

    .line 697
    .line 698
    :goto_13
    if-eqz v2, :cond_21

    .line 699
    .line 700
    iget-object v2, v2, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 701
    .line 702
    goto :goto_14

    .line 703
    :cond_21
    const/4 v2, 0x0

    .line 704
    :goto_14
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 705
    .line 706
    .line 707
    move-result-object v3

    .line 708
    if-eqz v2, :cond_22

    .line 709
    .line 710
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    move-result-object v6

    .line 714
    goto :goto_15

    .line 715
    :cond_22
    const/4 v6, 0x0

    .line 716
    :goto_15
    invoke-virtual {v3, v6}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 717
    .line 718
    .line 719
    move-result-object v3

    .line 720
    iget-object v6, v0, Lcom/apple/android/music/common/fragment/i;->c:Landroid/os/Bundle;

    .line 721
    .line 722
    if-eqz v6, :cond_23

    .line 723
    .line 724
    goto :goto_16

    .line 725
    :cond_23
    if-nez v3, :cond_24

    .line 726
    .line 727
    if-eqz v2, :cond_24

    .line 728
    .line 729
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 730
    .line 731
    .line 732
    move-result-object v3

    .line 733
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    invoke-virtual {v5, v2, v1, v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->m1(Lcom/apple/android/music/common/z;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    new-instance v2, LJ4/Z0;

    .line 741
    .line 742
    const/4 v3, 0x3

    .line 743
    invoke-direct {v2, v5, v3}, LJ4/Z0;-><init>(Ljava/lang/Object;I)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v1, v2}, Landroidx/fragment/app/S;->f(Ljava/lang/Runnable;)V

    .line 747
    .line 748
    .line 749
    const/4 v3, 0x0

    .line 750
    invoke-virtual {v1, v3}, Landroidx/fragment/app/a;->h(Z)I

    .line 751
    .line 752
    .line 753
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 754
    .line 755
    .line 756
    move-result-object v1

    .line 757
    invoke-virtual {v1}, Landroidx/fragment/app/G;->B()V

    .line 758
    .line 759
    .line 760
    :cond_24
    :goto_16
    invoke-virtual {v5}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    invoke-virtual {v1, v4}, Lcom/apple/android/music/common/NavTabsViewModel;->setPreviousTopLevelNavDestinations(Ljava/util/List;)V

    .line 765
    .line 766
    .line 767
    iget-boolean v0, v0, Lcom/apple/android/music/common/fragment/i;->d:Z

    .line 768
    .line 769
    if-nez v0, :cond_2f

    .line 770
    .line 771
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    const v1, 0x7f05001f

    .line 776
    .line 777
    .line 778
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 779
    .line 780
    .line 781
    move-result v0

    .line 782
    iget-object v1, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->f:Ljava/util/ArrayList;

    .line 783
    .line 784
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 785
    .line 786
    .line 787
    move-result-object v1

    .line 788
    :goto_17
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    if-eqz v2, :cond_34

    .line 793
    .line 794
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    check-cast v2, Ljava/lang/String;

    .line 799
    .line 800
    new-instance v3, Ljava/util/ArrayList;

    .line 801
    .line 802
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 803
    .line 804
    .line 805
    iget-object v4, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 806
    .line 807
    if-eqz v4, :cond_2e

    .line 808
    .line 809
    iget-object v4, v4, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 810
    .line 811
    if-eqz v4, :cond_25

    .line 812
    .line 813
    const/4 v6, 0x1

    .line 814
    invoke-virtual {v4, v3, v2, v6}, Landroid/view/View;->findViewsWithText(Ljava/util/ArrayList;Ljava/lang/CharSequence;I)V

    .line 815
    .line 816
    .line 817
    :cond_25
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 818
    .line 819
    .line 820
    move-result-object v2

    .line 821
    const-string v3, "iterator(...)"

    .line 822
    .line 823
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    :goto_18
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 827
    .line 828
    .line 829
    move-result v3

    .line 830
    if-eqz v3, :cond_2d

    .line 831
    .line 832
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    const-string v4, "next(...)"

    .line 837
    .line 838
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    check-cast v3, Landroid/view/View;

    .line 842
    .line 843
    instance-of v4, v3, Landroid/widget/TextView;

    .line 844
    .line 845
    if-eqz v4, :cond_2c

    .line 846
    .line 847
    check-cast v3, Landroid/widget/TextView;

    .line 848
    .line 849
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 850
    .line 851
    .line 852
    move-result v2

    .line 853
    const v4, 0x7f0a082d

    .line 854
    .line 855
    .line 856
    if-ne v4, v2, :cond_26

    .line 857
    .line 858
    new-instance v2, Lkotlin/Pair;

    .line 859
    .line 860
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 861
    .line 862
    const v6, 0x7f0a082c

    .line 863
    .line 864
    .line 865
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 866
    .line 867
    .line 868
    move-result-object v6

    .line 869
    invoke-direct {v2, v4, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 870
    .line 871
    .line 872
    goto :goto_19

    .line 873
    :cond_26
    new-instance v2, Lkotlin/Pair;

    .line 874
    .line 875
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 876
    .line 877
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 878
    .line 879
    .line 880
    move-result-object v4

    .line 881
    invoke-direct {v2, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 882
    .line 883
    .line 884
    :goto_19
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 885
    .line 886
    .line 887
    move-result-object v4

    .line 888
    check-cast v4, Ljava/lang/Boolean;

    .line 889
    .line 890
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 891
    .line 892
    .line 893
    move-result v4

    .line 894
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v2

    .line 898
    check-cast v2, Ljava/lang/Number;

    .line 899
    .line 900
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 901
    .line 902
    .line 903
    move-result v2

    .line 904
    new-instance v17, Lg8/a;

    .line 905
    .line 906
    const v6, 0x7f09001f

    .line 907
    .line 908
    .line 909
    const v7, 0x7f09000f

    .line 910
    .line 911
    .line 912
    if-nez v4, :cond_27

    .line 913
    .line 914
    move/from16 v20, v7

    .line 915
    .line 916
    goto :goto_1a

    .line 917
    :cond_27
    move/from16 v20, v6

    .line 918
    .line 919
    :goto_1a
    invoke-virtual {v3}, Landroid/widget/TextView;->getTextSize()F

    .line 920
    .line 921
    .line 922
    move-result v8

    .line 923
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 924
    .line 925
    .line 926
    move-result-object v9

    .line 927
    invoke-static {v8, v9}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 928
    .line 929
    .line 930
    move-result v8

    .line 931
    const-wide v9, 0x100000000L

    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    invoke-static {v9, v10, v8}, LO1/q;->p(JF)J

    .line 937
    .line 938
    .line 939
    move-result-wide v18

    .line 940
    const-wide/16 v22, 0x0

    .line 941
    .line 942
    const/16 v21, 0x1c

    .line 943
    .line 944
    invoke-direct/range {v17 .. v23}, Lg8/a;-><init>(JIIJ)V

    .line 945
    .line 946
    .line 947
    move-object/from16 v8, v17

    .line 948
    .line 949
    const/16 v16, 0x1

    .line 950
    .line 951
    xor-int/lit8 v11, v0, 0x1

    .line 952
    .line 953
    const/4 v13, 0x0

    .line 954
    const/4 v14, 0x2

    .line 955
    invoke-static {v3, v13, v8, v11, v14}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 956
    .line 957
    .line 958
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 959
    .line 960
    .line 961
    move-result-object v3

    .line 962
    instance-of v8, v3, Landroid/view/ViewGroup;

    .line 963
    .line 964
    if-eqz v8, :cond_28

    .line 965
    .line 966
    check-cast v3, Landroid/view/ViewGroup;

    .line 967
    .line 968
    goto :goto_1b

    .line 969
    :cond_28
    const/4 v3, 0x0

    .line 970
    :goto_1b
    if-eqz v3, :cond_29

    .line 971
    .line 972
    invoke-virtual {v3, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 973
    .line 974
    .line 975
    move-result-object v2

    .line 976
    goto :goto_1c

    .line 977
    :cond_29
    const/4 v2, 0x0

    .line 978
    :goto_1c
    instance-of v3, v2, Landroid/widget/TextView;

    .line 979
    .line 980
    if-eqz v3, :cond_2b

    .line 981
    .line 982
    new-instance v17, Lg8/a;

    .line 983
    .line 984
    if-eqz v4, :cond_2a

    .line 985
    .line 986
    move/from16 v20, v7

    .line 987
    .line 988
    goto :goto_1d

    .line 989
    :cond_2a
    move/from16 v20, v6

    .line 990
    .line 991
    :goto_1d
    check-cast v2, Landroid/widget/TextView;

    .line 992
    .line 993
    invoke-virtual {v2}, Landroid/widget/TextView;->getTextSize()F

    .line 994
    .line 995
    .line 996
    move-result v3

    .line 997
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 998
    .line 999
    .line 1000
    move-result-object v4

    .line 1001
    invoke-static {v3, v4}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 1002
    .line 1003
    .line 1004
    move-result v3

    .line 1005
    invoke-static {v9, v10, v3}, LO1/q;->p(JF)J

    .line 1006
    .line 1007
    .line 1008
    move-result-wide v18

    .line 1009
    const-wide/16 v22, 0x0

    .line 1010
    .line 1011
    const/16 v21, 0x1c

    .line 1012
    .line 1013
    invoke-direct/range {v17 .. v23}, Lg8/a;-><init>(JIIJ)V

    .line 1014
    .line 1015
    .line 1016
    move-object/from16 v3, v17

    .line 1017
    .line 1018
    const/4 v13, 0x0

    .line 1019
    const/4 v14, 0x2

    .line 1020
    invoke-static {v2, v13, v3, v11, v14}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 1021
    .line 1022
    .line 1023
    goto/16 :goto_17

    .line 1024
    .line 1025
    :cond_2b
    const/4 v13, 0x0

    .line 1026
    const/4 v14, 0x2

    .line 1027
    goto/16 :goto_17

    .line 1028
    .line 1029
    :cond_2c
    const/16 v16, 0x1

    .line 1030
    .line 1031
    goto/16 :goto_18

    .line 1032
    .line 1033
    :cond_2d
    const/16 v16, 0x1

    .line 1034
    .line 1035
    goto/16 :goto_17

    .line 1036
    .line 1037
    :cond_2e
    const/4 v13, 0x0

    .line 1038
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1039
    .line 1040
    .line 1041
    throw v13

    .line 1042
    :cond_2f
    const/4 v13, 0x0

    .line 1043
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v0

    .line 1047
    instance-of v1, v0, Lcom/apple/android/music/common/MainActivity;

    .line 1048
    .line 1049
    if-eqz v1, :cond_30

    .line 1050
    .line 1051
    move-object v1, v0

    .line 1052
    check-cast v1, Lcom/apple/android/music/common/MainActivity;

    .line 1053
    .line 1054
    goto :goto_1e

    .line 1055
    :cond_30
    move-object v1, v13

    .line 1056
    :goto_1e
    if-eqz v1, :cond_32

    .line 1057
    .line 1058
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v0

    .line 1062
    if-eqz v0, :cond_32

    .line 1063
    .line 1064
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 1065
    .line 1066
    .line 1067
    move-result v1

    .line 1068
    if-eqz v1, :cond_32

    .line 1069
    .line 1070
    const/4 v3, 0x0

    .line 1071
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v0

    .line 1075
    instance-of v1, v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 1076
    .line 1077
    if-eqz v1, :cond_32

    .line 1078
    .line 1079
    iget-object v1, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->e:Lcom/apple/android/music/common/fragment/p;

    .line 1080
    .line 1081
    if-nez v1, :cond_32

    .line 1082
    .line 1083
    new-instance v1, Lcom/apple/android/music/common/fragment/p;

    .line 1084
    .line 1085
    move-object v2, v0

    .line 1086
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 1087
    .line 1088
    invoke-direct {v1, v2}, Lcom/apple/android/music/common/fragment/p;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 1089
    .line 1090
    .line 1091
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 1092
    .line 1093
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    if-eqz v0, :cond_31

    .line 1098
    .line 1099
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 1100
    .line 1101
    .line 1102
    :cond_31
    iput-object v1, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->e:Lcom/apple/android/music/common/fragment/p;

    .line 1103
    .line 1104
    :cond_32
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v0

    .line 1108
    instance-of v1, v0, Lcom/apple/android/music/common/MainActivity;

    .line 1109
    .line 1110
    if-eqz v1, :cond_33

    .line 1111
    .line 1112
    move-object v10, v0

    .line 1113
    check-cast v10, Lcom/apple/android/music/common/MainActivity;

    .line 1114
    .line 1115
    goto :goto_1f

    .line 1116
    :cond_33
    move-object v10, v13

    .line 1117
    :goto_1f
    if-eqz v10, :cond_34

    .line 1118
    .line 1119
    invoke-virtual {v10}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v0

    .line 1123
    if-eqz v0, :cond_34

    .line 1124
    .line 1125
    const/4 v3, 0x3

    .line 1126
    invoke-virtual {v0, v3}, Landroidx/drawerlayout/widget/DrawerLayout;->setDrawerLockMode(I)V

    .line 1127
    .line 1128
    .line 1129
    :cond_34
    iget-object v0, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment$i;

    .line 1130
    .line 1131
    if-eqz v0, :cond_35

    .line 1132
    .line 1133
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$i;->c()V

    .line 1134
    .line 1135
    .line 1136
    :cond_35
    iget-object v0, v5, Lcom/apple/android/music/common/fragment/MusicContentFragment;->j:LNj/s;

    .line 1137
    .line 1138
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1139
    .line 1140
    invoke-virtual {v0, v1}, LNj/x0;->m0(Ljava/lang/Object;)Z

    .line 1141
    .line 1142
    .line 1143
    return-object v1
.end method
