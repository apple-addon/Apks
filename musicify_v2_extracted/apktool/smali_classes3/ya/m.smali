.class public final synthetic Lya/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lya/t;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/common/t0;

.field public final synthetic d:Ljava/util/Map;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/util/Map;Ljava/lang/String;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/m;->a:Lya/t;

    .line 5
    .line 6
    iput-object p2, p0, Lya/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lya/m;->c:Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lya/m;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, Lya/m;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput p6, p0, Lya/m;->f:I

    .line 15
    .line 16
    iput-boolean p7, p0, Lya/m;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lcom/airbnb/epoxy/X;

    .line 6
    .line 7
    const-string v2, "$this$accumulator"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v6, v0, Lya/m;->a:Lya/t;

    .line 13
    .line 14
    iget-boolean v2, v6, Lya/t;->k:Z

    .line 15
    .line 16
    iget-object v5, v0, Lya/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    const-string v3, "viewCtrl"

    .line 19
    .line 20
    iget-object v7, v0, Lya/m;->c:Lcom/apple/android/music/common/t0;

    .line 21
    .line 22
    iget-object v8, v0, Lya/m;->d:Ljava/util/Map;

    .line 23
    .line 24
    iget-object v9, v0, Lya/m;->e:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, LVa/r;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-direct/range {v3 .. v9}, LVa/r;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v1}, LVa/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_0
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    iget-object v4, v6, Lya/k;->c:Lq8/W2;

    .line 54
    .line 55
    iget v10, v0, Lya/m;->f:I

    .line 56
    .line 57
    const/16 v11, 0x9

    .line 58
    .line 59
    const/4 v13, 0x0

    .line 60
    const/4 v14, 0x1

    .line 61
    if-ne v2, v11, :cond_6

    .line 62
    .line 63
    iget-object v0, v6, Lya/k;->a:LXa/b;

    .line 64
    .line 65
    invoke-virtual {v0, v5, v8}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v2, Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    invoke-direct {v2}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-eqz v3, :cond_1

    .line 79
    .line 80
    filled-new-array {v3}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    invoke-static {v5, v13, v14, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    new-instance v8, Lcom/apple/android/music/S0;

    .line 92
    .line 93
    invoke-direct {v8}, Lcom/apple/android/music/S0;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v5}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    invoke-virtual {v8, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 108
    .line 109
    .line 110
    iput-object v11, v8, Lcom/apple/android/music/S0;->M:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 121
    .line 122
    .line 123
    iput-object v11, v8, Lcom/apple/android/music/S0;->b0:Ljava/lang/Integer;

    .line 124
    .line 125
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 126
    .line 127
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 128
    .line 129
    .line 130
    iput-object v11, v8, Lcom/apple/android/music/S0;->T:Lcom/apple/android/music/i0;

    .line 131
    .line 132
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 133
    .line 134
    .line 135
    iput-object v2, v8, Lcom/apple/android/music/S0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 136
    .line 137
    invoke-virtual {v5, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v4, v2}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 150
    .line 151
    .line 152
    iput-object v2, v8, Lcom/apple/android/music/S0;->Q:Ljava/lang/Integer;

    .line 153
    .line 154
    invoke-static {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 159
    .line 160
    .line 161
    iput-object v2, v8, Lcom/apple/android/music/S0;->H:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-eqz v2, :cond_2

    .line 168
    .line 169
    move v2, v14

    .line 170
    goto :goto_0

    .line 171
    :cond_2
    const/4 v2, 0x0

    .line 172
    :goto_0
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 173
    .line 174
    .line 175
    iput-boolean v2, v8, Lcom/apple/android/music/S0;->L:Z

    .line 176
    .line 177
    invoke-virtual {v6, v3}, Lya/t;->c(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 182
    .line 183
    .line 184
    iput-object v2, v8, Lcom/apple/android/music/S0;->U:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v6, v3}, Lya/t;->c(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    iget-object v4, v6, Lya/t;->j:Landroid/content/Context;

    .line 191
    .line 192
    if-eqz v2, :cond_5

    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-nez v2, :cond_3

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_3
    iget-object v2, v6, Lya/k;->g:Ljava/lang/String;

    .line 202
    .line 203
    const-string v11, "MORE_TO_HEAR"

    .line 204
    .line 205
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eqz v2, :cond_4

    .line 210
    .line 211
    const/4 v12, 0x0

    .line 212
    goto :goto_2

    .line 213
    :cond_4
    invoke-static {v4, v3}, Lq8/H7;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    goto :goto_2

    .line 218
    :cond_5
    :goto_1
    const/16 v12, 0x8

    .line 219
    .line 220
    :goto_2
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 225
    .line 226
    .line 227
    iput-object v2, v8, Lcom/apple/android/music/S0;->V:Ljava/lang/Integer;

    .line 228
    .line 229
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 234
    .line 235
    .line 236
    iput-object v2, v8, Lcom/apple/android/music/S0;->W:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 243
    .line 244
    .line 245
    iput-boolean v2, v8, Lcom/apple/android/music/S0;->c0:Z

    .line 246
    .line 247
    invoke-static {v3}, Lq8/H7;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 252
    .line 253
    .line 254
    iput-object v2, v8, Lcom/apple/android/music/S0;->X:Ljava/lang/String;

    .line 255
    .line 256
    invoke-static {v3}, Lq8/H7;->L(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 265
    .line 266
    .line 267
    iput-object v2, v8, Lcom/apple/android/music/S0;->Y:Ljava/lang/Integer;

    .line 268
    .line 269
    invoke-static {v3}, Lq8/W2;->B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    const v11, 0x7f140ad1

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v11, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 285
    .line 286
    .line 287
    iput-object v2, v8, Lcom/apple/android/music/S0;->Z:Ljava/lang/String;

    .line 288
    .line 289
    invoke-static {v3}, Lq8/H7;->K(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 298
    .line 299
    .line 300
    iput-object v2, v8, Lcom/apple/android/music/S0;->a0:Ljava/lang/Integer;

    .line 301
    .line 302
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 303
    .line 304
    .line 305
    iput-object v0, v8, Lcom/apple/android/music/S0;->d0:Ljava/util/List;

    .line 306
    .line 307
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 308
    .line 309
    .line 310
    iput v10, v8, Lcom/apple/android/music/S0;->x:I

    .line 311
    .line 312
    new-instance v0, Lya/n;

    .line 313
    .line 314
    invoke-direct {v0, v7, v5, v9, v6}, Lya/n;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lya/t;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 318
    .line 319
    .line 320
    iput-object v0, v8, Lcom/apple/android/music/S0;->k:Lya/n;

    .line 321
    .line 322
    new-instance v0, Lya/o;

    .line 323
    .line 324
    invoke-direct {v0, v6, v5}, Lya/o;-><init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 328
    .line 329
    .line 330
    iput-object v0, v8, Lcom/apple/android/music/S0;->l:Lya/o;

    .line 331
    .line 332
    invoke-interface {v1, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 333
    .line 334
    .line 335
    move v0, v14

    .line 336
    goto/16 :goto_9

    .line 337
    .line 338
    :cond_6
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-ne v2, v14, :cond_f

    .line 343
    .line 344
    sget-object v2, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 345
    .line 346
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    invoke-static {v5}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    iget-boolean v3, v6, Lya/t;->l:Z

    .line 354
    .line 355
    const-string v4, ""

    .line 356
    .line 357
    if-eqz v3, :cond_7

    .line 358
    .line 359
    sget-object v3, Lka/d;->a:Lai/t;

    .line 360
    .line 361
    invoke-static {v5}, Lka/d$a;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    goto :goto_3

    .line 366
    :cond_7
    sget-object v3, Lka/d;->a:Lai/t;

    .line 367
    .line 368
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    if-eqz v3, :cond_8

    .line 373
    .line 374
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    if-nez v3, :cond_9

    .line 379
    .line 380
    :cond_8
    move-object v3, v4

    .line 381
    :cond_9
    :goto_3
    new-instance v8, Lcom/apple/android/music/T0;

    .line 382
    .line 383
    invoke-direct {v8}, Lcom/apple/android/music/T0;-><init>()V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v6, v5}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v11

    .line 390
    invoke-virtual {v8, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v11

    .line 397
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 398
    .line 399
    .line 400
    iput-object v11, v8, Lcom/apple/android/music/T0;->y:Ljava/lang/String;

    .line 401
    .line 402
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 403
    .line 404
    .line 405
    move-result v11

    .line 406
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 407
    .line 408
    .line 409
    iput-boolean v11, v8, Lcom/apple/android/music/T0;->Y:Z

    .line 410
    .line 411
    invoke-static {v5}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 412
    .line 413
    .line 414
    move-result v11

    .line 415
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 416
    .line 417
    .line 418
    iput-boolean v11, v8, Lcom/apple/android/music/T0;->Z:Z

    .line 419
    .line 420
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 421
    .line 422
    .line 423
    iput-object v3, v8, Lcom/apple/android/music/T0;->L:Ljava/lang/String;

    .line 424
    .line 425
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 430
    .line 431
    .line 432
    iput-object v3, v8, Lcom/apple/android/music/T0;->l:Ljava/lang/String;

    .line 433
    .line 434
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 439
    .line 440
    .line 441
    iput-object v3, v8, Lcom/apple/android/music/T0;->x:Ljava/lang/String;

    .line 442
    .line 443
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 448
    .line 449
    .line 450
    iput v3, v8, Lcom/apple/android/music/T0;->M:I

    .line 451
    .line 452
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    if-eqz v3, :cond_a

    .line 457
    .line 458
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 459
    .line 460
    .line 461
    move-result-wide v16

    .line 462
    move-wide/from16 v12, v16

    .line 463
    .line 464
    goto :goto_4

    .line 465
    :cond_a
    const-wide/16 v12, 0x0

    .line 466
    .line 467
    :goto_4
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 468
    .line 469
    .line 470
    iput-wide v12, v8, Lcom/apple/android/music/T0;->U:J

    .line 471
    .line 472
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 473
    .line 474
    .line 475
    iput v2, v8, Lcom/apple/android/music/T0;->T:I

    .line 476
    .line 477
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 478
    .line 479
    .line 480
    move-result v2

    .line 481
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 482
    .line 483
    .line 484
    iput v2, v8, Lcom/apple/android/music/T0;->Q:F

    .line 485
    .line 486
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 491
    .line 492
    .line 493
    iput-object v2, v8, Lcom/apple/android/music/T0;->H:Ljava/lang/Integer;

    .line 494
    .line 495
    iget-object v2, v6, Lya/t;->n:Ljava/util/LinkedHashSet;

    .line 496
    .line 497
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    invoke-static {v2, v3}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    if-eqz v2, :cond_b

    .line 506
    .line 507
    :goto_5
    move v12, v14

    .line 508
    goto :goto_6

    .line 509
    :cond_b
    iget-object v2, v6, Lya/t;->m:LJ9/a;

    .line 510
    .line 511
    if-eqz v2, :cond_c

    .line 512
    .line 513
    invoke-interface {v2, v5}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 514
    .line 515
    .line 516
    move-result v2

    .line 517
    if-ne v2, v14, :cond_c

    .line 518
    .line 519
    goto :goto_5

    .line 520
    :cond_c
    const/4 v12, 0x0

    .line 521
    :goto_6
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 526
    .line 527
    .line 528
    iput-object v2, v8, Lcom/apple/android/music/T0;->X:Ljava/lang/Boolean;

    .line 529
    .line 530
    iget-boolean v0, v0, Lya/m;->g:Z

    .line 531
    .line 532
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 537
    .line 538
    .line 539
    iput-object v0, v8, Lcom/apple/android/music/T0;->W:Ljava/lang/Boolean;

    .line 540
    .line 541
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    if-eqz v0, :cond_e

    .line 546
    .line 547
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    if-eqz v0, :cond_e

    .line 552
    .line 553
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 554
    .line 555
    .line 556
    move-result-wide v2

    .line 557
    const/16 v0, 0x3e8

    .line 558
    .line 559
    int-to-long v10, v0

    .line 560
    div-long/2addr v2, v10

    .line 561
    const/16 v0, 0xe10

    .line 562
    .line 563
    int-to-long v10, v0

    .line 564
    div-long v12, v2, v10

    .line 565
    .line 566
    rem-long v10, v2, v10

    .line 567
    .line 568
    const/16 v0, 0x3c

    .line 569
    .line 570
    const-wide/16 v16, 0x0

    .line 571
    .line 572
    int-to-long v14, v0

    .line 573
    div-long/2addr v10, v14

    .line 574
    rem-long/2addr v2, v14

    .line 575
    cmp-long v0, v12, v16

    .line 576
    .line 577
    if-lez v0, :cond_d

    .line 578
    .line 579
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 588
    .line 589
    .line 590
    move-result-object v2

    .line 591
    filled-new-array {v0, v4, v2}, [Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    const/4 v2, 0x3

    .line 596
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    const-string v2, "%d:%2d:%02d"

    .line 601
    .line 602
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v4

    .line 606
    goto :goto_7

    .line 607
    :cond_d
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 612
    .line 613
    .line 614
    move-result-object v2

    .line 615
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    const/4 v2, 0x2

    .line 620
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    const-string v2, "%d:%02d"

    .line 625
    .line 626
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v4

    .line 630
    :cond_e
    :goto_7
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 631
    .line 632
    .line 633
    iput-object v4, v8, Lcom/apple/android/music/T0;->V:Ljava/lang/String;

    .line 634
    .line 635
    iget-object v0, v6, Lya/k;->f:Lcom/apple/android/music/player/a;

    .line 636
    .line 637
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/a;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 642
    .line 643
    .line 644
    iput-boolean v0, v8, Lcom/apple/android/music/T0;->a0:Z

    .line 645
    .line 646
    new-instance v0, Lya/r;

    .line 647
    .line 648
    invoke-direct {v0, v7, v5, v9, v6}, Lya/r;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lya/t;)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 652
    .line 653
    .line 654
    iput-object v0, v8, Lcom/apple/android/music/T0;->k:Lya/r;

    .line 655
    .line 656
    invoke-interface {v1, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 657
    .line 658
    .line 659
    :goto_8
    const/4 v0, 0x1

    .line 660
    goto/16 :goto_9

    .line 661
    .line 662
    :cond_f
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    const/16 v2, 0x25

    .line 667
    .line 668
    if-ne v0, v2, :cond_10

    .line 669
    .line 670
    new-instance v0, Lcom/apple/android/music/C1;

    .line 671
    .line 672
    invoke-direct {v0}, Lcom/apple/android/music/C1;-><init>()V

    .line 673
    .line 674
    .line 675
    invoke-virtual {v6, v5}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v2

    .line 679
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 680
    .line 681
    .line 682
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v2

    .line 686
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 687
    .line 688
    .line 689
    iput-object v2, v0, Lcom/apple/android/music/C1;->x:Ljava/lang/String;

    .line 690
    .line 691
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 692
    .line 693
    .line 694
    move-result v2

    .line 695
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 696
    .line 697
    .line 698
    move-result-object v2

    .line 699
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 700
    .line 701
    .line 702
    iput-object v2, v0, Lcom/apple/android/music/C1;->Q:Ljava/lang/Integer;

    .line 703
    .line 704
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v2

    .line 708
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 709
    .line 710
    .line 711
    iput-object v2, v0, Lcom/apple/android/music/C1;->l:Ljava/lang/String;

    .line 712
    .line 713
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 714
    .line 715
    .line 716
    move-result v2

    .line 717
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 718
    .line 719
    .line 720
    iput v2, v0, Lcom/apple/android/music/C1;->T:F

    .line 721
    .line 722
    invoke-virtual {v5, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 723
    .line 724
    .line 725
    move-result-object v2

    .line 726
    invoke-virtual {v4, v2}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 727
    .line 728
    .line 729
    move-result v2

    .line 730
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 731
    .line 732
    .line 733
    move-result-object v2

    .line 734
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 735
    .line 736
    .line 737
    iput-object v2, v0, Lcom/apple/android/music/C1;->y:Ljava/lang/Integer;

    .line 738
    .line 739
    invoke-static {v5}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 740
    .line 741
    .line 742
    move-result-object v2

    .line 743
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 744
    .line 745
    .line 746
    iput-object v2, v0, Lcom/apple/android/music/C1;->H:Lcom/apple/android/music/i0;

    .line 747
    .line 748
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 753
    .line 754
    .line 755
    iput-object v2, v0, Lcom/apple/android/music/C1;->L:Ljava/lang/String;

    .line 756
    .line 757
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v2

    .line 761
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 762
    .line 763
    .line 764
    iput-object v2, v0, Lcom/apple/android/music/C1;->M:Ljava/lang/String;

    .line 765
    .line 766
    new-instance v2, Lya/s;

    .line 767
    .line 768
    invoke-direct {v2, v6, v7, v5}, Lya/s;-><init>(Lya/t;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 769
    .line 770
    .line 771
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 772
    .line 773
    .line 774
    iput-object v2, v0, Lcom/apple/android/music/C1;->k:Lcom/airbnb/epoxy/b0;

    .line 775
    .line 776
    invoke-interface {v1, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 777
    .line 778
    .line 779
    goto :goto_8

    .line 780
    :cond_10
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    new-instance v3, LVa/r;

    .line 784
    .line 785
    const/4 v4, 0x1

    .line 786
    invoke-direct/range {v3 .. v9}, LVa/r;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v3, v1}, LVa/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v0

    .line 793
    check-cast v0, Ljava/lang/Boolean;

    .line 794
    .line 795
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    :goto_9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    return-object v0
.end method
