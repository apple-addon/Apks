.class public final synthetic LC9/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LC9/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC9/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, -0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    iget-object v5, p0, LC9/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LC9/k;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, LU0/c;

    .line 14
    .line 15
    check-cast v5, Loi/a;

    .line 16
    .line 17
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast p1, Lz1/c;

    .line 24
    .line 25
    move-object p0, v5

    .line 26
    check-cast p0, Lo0/o;

    .line 27
    .line 28
    iget-object v2, p0, Lo0/o;->g0:Lo0/o$a;

    .line 29
    .line 30
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v4, v2, Lo0/o$a;->b:Lz1/c;

    .line 35
    .line 36
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iput-object p1, v2, Lo0/o$a;->b:Lz1/c;

    .line 44
    .line 45
    iget-object v2, v2, Lo0/o$a;->d:Lo0/e;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    iget-object v4, p0, Lo0/o;->M:Lz1/X;

    .line 50
    .line 51
    iget-object v5, p0, Lo0/o;->Q:LD1/f$a;

    .line 52
    .line 53
    iget v6, p0, Lo0/o;->U:I

    .line 54
    .line 55
    iget-boolean v7, p0, Lo0/o;->V:Z

    .line 56
    .line 57
    iget v9, p0, Lo0/o;->W:I

    .line 58
    .line 59
    iget v10, p0, Lo0/o;->X:I

    .line 60
    .line 61
    iput-object p1, v2, Lo0/e;->a:Lz1/c;

    .line 62
    .line 63
    iget-object p1, v2, Lo0/e;->k:Lz1/X;

    .line 64
    .line 65
    invoke-virtual {v4, p1}, Lz1/X;->c(Lz1/X;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iput-object v4, v2, Lo0/e;->k:Lz1/X;

    .line 70
    .line 71
    if-nez p1, :cond_1

    .line 72
    .line 73
    iget-wide v11, v2, Lo0/e;->q:J

    .line 74
    .line 75
    shl-long/2addr v11, v0

    .line 76
    iput-wide v11, v2, Lo0/e;->q:J

    .line 77
    .line 78
    iput-object v3, v2, Lo0/e;->l:Lz1/t;

    .line 79
    .line 80
    iput-object v3, v2, Lo0/e;->n:Lz1/Q;

    .line 81
    .line 82
    iput v1, v2, Lo0/e;->p:I

    .line 83
    .line 84
    iput v1, v2, Lo0/e;->o:I

    .line 85
    .line 86
    :cond_1
    iput-object v5, v2, Lo0/e;->b:LD1/f$a;

    .line 87
    .line 88
    iput v6, v2, Lo0/e;->c:I

    .line 89
    .line 90
    iput-boolean v7, v2, Lo0/e;->d:Z

    .line 91
    .line 92
    iput v9, v2, Lo0/e;->e:I

    .line 93
    .line 94
    iput v10, v2, Lo0/e;->f:I

    .line 95
    .line 96
    iput-object v8, v2, Lo0/e;->g:Ljava/util/List;

    .line 97
    .line 98
    iget-wide v4, v2, Lo0/e;->q:J

    .line 99
    .line 100
    shl-long/2addr v4, v0

    .line 101
    const-wide/16 v6, 0x2

    .line 102
    .line 103
    or-long/2addr v4, v6

    .line 104
    iput-wide v4, v2, Lo0/e;->q:J

    .line 105
    .line 106
    iput-object v3, v2, Lo0/e;->l:Lz1/t;

    .line 107
    .line 108
    iput-object v3, v2, Lo0/e;->n:Lz1/Q;

    .line 109
    .line 110
    iput v1, v2, Lo0/e;->p:I

    .line 111
    .line 112
    iput v1, v2, Lo0/e;->o:I

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    new-instance v9, Lo0/o$a;

    .line 116
    .line 117
    iget-object v0, p0, Lo0/o;->L:Lz1/c;

    .line 118
    .line 119
    invoke-direct {v9, v0, p1}, Lo0/o$a;-><init>(Lz1/c;Lz1/c;)V

    .line 120
    .line 121
    .line 122
    new-instance v0, Lo0/e;

    .line 123
    .line 124
    iget-object v2, p0, Lo0/o;->M:Lz1/X;

    .line 125
    .line 126
    iget-object v3, p0, Lo0/o;->Q:LD1/f$a;

    .line 127
    .line 128
    iget v4, p0, Lo0/o;->U:I

    .line 129
    .line 130
    iget-boolean v5, p0, Lo0/o;->V:Z

    .line 131
    .line 132
    iget v6, p0, Lo0/o;->W:I

    .line 133
    .line 134
    iget v7, p0, Lo0/o;->X:I

    .line 135
    .line 136
    move-object v1, p1

    .line 137
    invoke-direct/range {v0 .. v8}, Lo0/e;-><init>(Lz1/c;Lz1/X;LD1/f$a;IZIILjava/util/List;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lo0/o;->s2()Lo0/e;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iget-object p1, p1, Lo0/e;->j:LO1/c;

    .line 145
    .line 146
    invoke-virtual {v0, p1}, Lo0/e;->d(LO1/c;)V

    .line 147
    .line 148
    .line 149
    iput-object v0, v9, Lo0/o$a;->d:Lo0/e;

    .line 150
    .line 151
    iput-object v9, p0, Lo0/o;->g0:Lo0/o$a;

    .line 152
    .line 153
    :cond_3
    :goto_0
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Lo1/E;->Q()V

    .line 158
    .line 159
    .line 160
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p1}, Lo1/E;->P()V

    .line 165
    .line 166
    .line 167
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 168
    .line 169
    .line 170
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_1
    check-cast p1, LO1/l;

    .line 174
    .line 175
    iget-wide p0, p1, LO1/l;->a:J

    .line 176
    .line 177
    const-wide v0, 0xffffffffL

    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    and-long/2addr p0, v0

    .line 183
    long-to-int p0, p0

    .line 184
    check-cast v5, Lz0/r0;

    .line 185
    .line 186
    invoke-interface {v5, p0}, Lz0/r0;->f(I)V

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 193
    .line 194
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 195
    .line 196
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    check-cast v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 200
    .line 201
    iget-object p0, v5, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 202
    .line 203
    if-eqz p0, :cond_4

    .line 204
    .line 205
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 206
    .line 207
    .line 208
    :cond_4
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 209
    .line 210
    if-nez p0, :cond_5

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_5
    sget-object v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$a;->a:[I

    .line 214
    .line 215
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    aget v1, v1, p0

    .line 220
    .line 221
    :goto_1
    if-eq v1, v4, :cond_e

    .line 222
    .line 223
    if-eq v1, v0, :cond_7

    .line 224
    .line 225
    const/4 p0, 0x3

    .line 226
    if-eq v1, p0, :cond_7

    .line 227
    .line 228
    const/4 p0, 0x4

    .line 229
    if-eq v1, p0, :cond_6

    .line 230
    .line 231
    goto/16 :goto_5

    .line 232
    .line 233
    :cond_6
    sget-object p0, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 234
    .line 235
    invoke-virtual {v5, v3, p0}, LDa/a;->G1(Ljava/lang/Throwable;LDa/a$a;)V

    .line 236
    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_7
    invoke-virtual {v5}, LDa/a;->C1()V

    .line 240
    .line 241
    .line 242
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 245
    .line 246
    if-eqz p0, :cond_8

    .line 247
    .line 248
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 249
    .line 250
    if-eqz p0, :cond_8

    .line 251
    .line 252
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    goto :goto_2

    .line 257
    :cond_8
    move-object p0, v3

    .line 258
    :goto_2
    if-eqz p0, :cond_9

    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    goto :goto_3

    .line 265
    :cond_9
    move-object p1, v3

    .line 266
    :goto_3
    check-cast p1, Ljava/util/Collection;

    .line 267
    .line 268
    if-eqz p1, :cond_c

    .line 269
    .line 270
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 271
    .line 272
    .line 273
    move-result p1

    .line 274
    if-eqz p1, :cond_a

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_a
    sget-object p1, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 278
    .line 279
    invoke-virtual {v5, p1}, LDa/a;->E1(LDa/a$a;)V

    .line 280
    .line 281
    .line 282
    iget-object p1, v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 283
    .line 284
    if-eqz p1, :cond_b

    .line 285
    .line 286
    invoke-virtual {p1, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->setData(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 287
    .line 288
    .line 289
    :cond_b
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    if-eqz p0, :cond_10

    .line 294
    .line 295
    new-instance p1, Lcom/apple/android/music/common/views/P;

    .line 296
    .line 297
    invoke-direct {p1, v5, v4}, Lcom/apple/android/music/common/views/P;-><init>(Ljava/lang/Object;I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 301
    .line 302
    .line 303
    goto :goto_5

    .line 304
    :cond_c
    :goto_4
    iget-object p0, v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 305
    .line 306
    if-eqz p0, :cond_d

    .line 307
    .line 308
    invoke-virtual {p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->setData(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 309
    .line 310
    .line 311
    :cond_d
    sget-object p0, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 312
    .line 313
    invoke-virtual {v5, p0}, LDa/a;->F1(LDa/a$a;)V

    .line 314
    .line 315
    .line 316
    goto :goto_5

    .line 317
    :cond_e
    iget-object p0, v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 318
    .line 319
    if-eqz p0, :cond_f

    .line 320
    .line 321
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->isLibraryHintsEmpty()Ljava/lang/Boolean;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 326
    .line 327
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    :cond_f
    if-eqz v2, :cond_10

    .line 332
    .line 333
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 334
    .line 335
    invoke-virtual {v5, p0}, LDa/a;->H1(LDa/a$a;)V

    .line 336
    .line 337
    .line 338
    :cond_10
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 339
    .line 340
    return-object p0

    .line 341
    :pswitch_3
    check-cast p1, Landroid/view/View;

    .line 342
    .line 343
    sget-object p0, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 344
    .line 345
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 346
    .line 347
    invoke-virtual {v5}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 348
    .line 349
    .line 350
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 351
    .line 352
    return-object p0

    .line 353
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 354
    .line 355
    new-instance p0, Landroid/os/Handler;

    .line 356
    .line 357
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 362
    .line 363
    .line 364
    new-instance p1, LM5/I;

    .line 365
    .line 366
    check-cast v5, Lcom/apple/android/music/common/actionsheet/M;

    .line 367
    .line 368
    invoke-direct {p1, v5, v4}, LM5/I;-><init>(Ljava/lang/Object;I)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 372
    .line 373
    .line 374
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 375
    .line 376
    return-object p0

    .line 377
    :pswitch_5
    check-cast p1, Lcom/apple/android/music/viewmodel/h;

    .line 378
    .line 379
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 380
    .line 381
    check-cast v5, Lcom/apple/android/music/common/MainActivity;

    .line 382
    .line 383
    invoke-virtual {v5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 384
    .line 385
    .line 386
    move-result-object p0

    .line 387
    invoke-virtual {v5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    new-instance v1, Lx2/W;

    .line 396
    .line 397
    invoke-direct {v1, p0, v0}, Lx2/W;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 398
    .line 399
    .line 400
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 401
    .line 402
    if-ne p1, p0, :cond_11

    .line 403
    .line 404
    invoke-virtual {v5}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 405
    .line 406
    .line 407
    move-result-object p0

    .line 408
    const-string p1, "getResources(...)"

    .line 409
    .line 410
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->p(Landroid/content/res/Resources;)Z

    .line 414
    .line 415
    .line 416
    move-result p0

    .line 417
    xor-int/2addr p0, v4

    .line 418
    invoke-virtual {v1, p0}, Lx2/W;->b(Z)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v5}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->p(Landroid/content/res/Resources;)Z

    .line 429
    .line 430
    .line 431
    move-result p0

    .line 432
    xor-int/2addr p0, v4

    .line 433
    invoke-virtual {v1, p0}, Lx2/W;->a(Z)V

    .line 434
    .line 435
    .line 436
    goto :goto_7

    .line 437
    :cond_11
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->LIGHT:Lcom/apple/android/music/viewmodel/h;

    .line 438
    .line 439
    if-ne p1, p0, :cond_12

    .line 440
    .line 441
    move v0, v4

    .line 442
    goto :goto_6

    .line 443
    :cond_12
    move v0, v2

    .line 444
    :goto_6
    invoke-virtual {v1, v0}, Lx2/W;->b(Z)V

    .line 445
    .line 446
    .line 447
    if-ne p1, p0, :cond_13

    .line 448
    .line 449
    move v2, v4

    .line 450
    :cond_13
    invoke-virtual {v1, v2}, Lx2/W;->a(Z)V

    .line 451
    .line 452
    .line 453
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 454
    .line 455
    return-object p0

    .line 456
    :pswitch_6
    check-cast p1, Lw1/L;

    .line 457
    .line 458
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 459
    .line 460
    const-string p0, "$this$semantics"

    .line 461
    .line 462
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    const p0, 0x7f1407f2

    .line 466
    .line 467
    .line 468
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 469
    .line 470
    invoke-virtual {v5, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object p0

    .line 474
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 475
    .line 476
    .line 477
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 478
    .line 479
    return-object p0

    .line 480
    :pswitch_7
    check-cast p1, Ljava/lang/Float;

    .line 481
    .line 482
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 483
    .line 484
    .line 485
    move-result p0

    .line 486
    check-cast v5, Lb0/J1;

    .line 487
    .line 488
    iget-object p1, v5, Lb0/J1;->a:Lz0/z0;

    .line 489
    .line 490
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    add-float/2addr v0, p0

    .line 495
    iget-object v1, v5, Lb0/J1;->b:Lz0/z0;

    .line 496
    .line 497
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    cmpl-float v2, v0, v2

    .line 502
    .line 503
    if-lez v2, :cond_14

    .line 504
    .line 505
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 506
    .line 507
    .line 508
    move-result p0

    .line 509
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    sub-float/2addr p0, v0

    .line 514
    goto :goto_8

    .line 515
    :cond_14
    const/4 v1, 0x0

    .line 516
    cmpg-float v0, v0, v1

    .line 517
    .line 518
    if-gez v0, :cond_15

    .line 519
    .line 520
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 521
    .line 522
    .line 523
    move-result p0

    .line 524
    neg-float p0, p0

    .line 525
    :cond_15
    :goto_8
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 526
    .line 527
    .line 528
    move-result v0

    .line 529
    add-float/2addr v0, p0

    .line 530
    invoke-virtual {p1, v0}, Lz0/p1;->o(F)V

    .line 531
    .line 532
    .line 533
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 534
    .line 535
    .line 536
    move-result-object p0

    .line 537
    return-object p0

    .line 538
    :pswitch_8
    check-cast p1, Lz0/S;

    .line 539
    .line 540
    new-instance p0, Lb0/y0;

    .line 541
    .line 542
    check-cast v5, Lp0/p0;

    .line 543
    .line 544
    invoke-direct {p0, v5}, Lb0/y0;-><init>(Lp0/p0;)V

    .line 545
    .line 546
    .line 547
    return-object p0

    .line 548
    :pswitch_9
    check-cast p1, LP0/p;

    .line 549
    .line 550
    invoke-interface {p1}, LP0/p;->b()Ljava/lang/Boolean;

    .line 551
    .line 552
    .line 553
    move-result-object p0

    .line 554
    if-eqz p0, :cond_17

    .line 555
    .line 556
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 557
    .line 558
    .line 559
    move-result p0

    .line 560
    if-eqz p0, :cond_16

    .line 561
    .line 562
    sget-object p0, Ly1/a;->On:Ly1/a;

    .line 563
    .line 564
    goto :goto_9

    .line 565
    :cond_16
    sget-object p0, Ly1/a;->Off:Ly1/a;

    .line 566
    .line 567
    :goto_9
    check-cast v5, Lw1/L;

    .line 568
    .line 569
    invoke-static {v5, p0}, Lw1/H;->q(Lw1/L;Ly1/a;)V

    .line 570
    .line 571
    .line 572
    move v2, v4

    .line 573
    :cond_17
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 574
    .line 575
    .line 576
    move-result-object p0

    .line 577
    return-object p0

    .line 578
    :pswitch_a
    check-cast p1, Lw1/L;

    .line 579
    .line 580
    const-string p0, "$this$clearAndSetSemantics"

    .line 581
    .line 582
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    check-cast v5, Ljava/lang/String;

    .line 586
    .line 587
    invoke-static {v5, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 588
    .line 589
    .line 590
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 591
    .line 592
    return-object p0

    .line 593
    :pswitch_b
    check-cast p1, Ljava/lang/Throwable;

    .line 594
    .line 595
    check-cast v5, LI9/d;

    .line 596
    .line 597
    iget-object p0, v5, LI9/d;->a:LNj/G;

    .line 598
    .line 599
    invoke-static {p0}, LNj/H;->g(LNj/G;)Z

    .line 600
    .line 601
    .line 602
    move-result p0

    .line 603
    if-eqz p0, :cond_18

    .line 604
    .line 605
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    iget-object p0, v5, LI9/d;->a:LNj/G;

    .line 609
    .line 610
    const-string p1, "MediaApiPlaylistSessionImpl released."

    .line 611
    .line 612
    invoke-static {p0, p1, v3}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 613
    .line 614
    .line 615
    :cond_18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 616
    .line 617
    return-object p0

    .line 618
    :pswitch_c
    check-cast v5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 619
    .line 620
    check-cast p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;

    .line 621
    .line 622
    invoke-static {v5, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->b(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;)Landroidx/lifecycle/H;

    .line 623
    .line 624
    .line 625
    move-result-object p0

    .line 626
    return-object p0

    .line 627
    :pswitch_d
    check-cast p1, Ljava/lang/String;

    .line 628
    .line 629
    const-string p0, "type"

    .line 630
    .line 631
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 635
    .line 636
    invoke-virtual {v5, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shouldMergeRelationship(Ljava/lang/String;)Z

    .line 637
    .line 638
    .line 639
    move-result p0

    .line 640
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 641
    .line 642
    .line 643
    move-result-object p0

    .line 644
    return-object p0

    .line 645
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
