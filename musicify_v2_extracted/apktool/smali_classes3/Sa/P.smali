.class public final synthetic LSa/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSa/P;->a:I

    iput-object p1, p0, LSa/P;->b:Ljava/lang/Object;

    iput-object p3, p0, LSa/P;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LSa/P;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSa/P;->c:Ljava/lang/Object;

    iput-object p2, p0, LSa/P;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LSa/P;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LSa/P;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LSa/P;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LV0/M;

    .line 12
    .line 13
    const-string p0, "$this$graphicsLayer"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v2, Loi/a;

    .line 19
    .line 20
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 31
    .line 32
    .line 33
    check-cast v1, Loi/a;

    .line 34
    .line 35
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 52
    .line 53
    check-cast v2, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 54
    .line 55
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 56
    .line 57
    invoke-static {v2, v1, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->i(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)J

    .line 58
    .line 59
    .line 60
    move-result-wide p0

    .line 61
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 67
    .line 68
    check-cast v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;

    .line 69
    .line 70
    iget-boolean p0, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->y:Z

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    if-nez p0, :cond_9

    .line 74
    .line 75
    const/4 p0, 0x1

    .line 76
    iput-boolean p0, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->y:Z

    .line 77
    .line 78
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_0

    .line 83
    .line 84
    const-string v5, "pageParams"

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    goto :goto_0

    .line 91
    :cond_0
    move-object v4, v3

    .line 92
    :goto_0
    instance-of v5, v4, Ljava/util/Map;

    .line 93
    .line 94
    if-eqz v5, :cond_1

    .line 95
    .line 96
    check-cast v4, Ljava/util/Map;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object v4, v3

    .line 100
    :goto_1
    if-eqz v4, :cond_2

    .line 101
    .line 102
    const-string v5, "url"

    .line 103
    .line 104
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Ljava/lang/String;

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    move-object v4, v3

    .line 112
    :goto_2
    if-eqz v4, :cond_3

    .line 113
    .line 114
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    iget-object v5, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->c:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v4, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    iget-object v5, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->d:Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    goto :goto_3

    .line 131
    :cond_3
    move v4, v0

    .line 132
    :goto_3
    if-nez v4, :cond_5

    .line 133
    .line 134
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-eqz v4, :cond_4

    .line 139
    .line 140
    const-string v5, "key_preselectfamilyplan"

    .line 141
    .line 142
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-ne v4, p0, :cond_4

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_4
    move p0, v0

    .line 150
    :goto_4
    if-eqz p0, :cond_9

    .line 151
    .line 152
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    if-eqz p0, :cond_8

    .line 157
    .line 158
    check-cast p0, Ljava/lang/Iterable;

    .line 159
    .line 160
    new-instance v4, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    :cond_6
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_7

    .line 174
    .line 175
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    move-object v6, v5

    .line 180
    check-cast v6, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 181
    .line 182
    invoke-interface {v6}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v6, :cond_6

    .line 187
    .line 188
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_7
    invoke-static {v0, v4}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    check-cast p0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 197
    .line 198
    if-eqz p0, :cond_8

    .line 199
    .line 200
    invoke-interface {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    goto :goto_6

    .line 205
    :cond_8
    move-object p0, v3

    .line 206
    :goto_6
    if-eqz p0, :cond_9

    .line 207
    .line 208
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-static {p0, v5}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->o1(Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    invoke-virtual {v4, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 221
    .line 222
    .line 223
    :cond_9
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    if-eqz v4, :cond_b

    .line 236
    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    if-eqz v5, :cond_a

    .line 250
    .line 251
    invoke-interface {v5}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    goto :goto_7

    .line 256
    :cond_a
    move-object v5, v3

    .line 257
    :goto_7
    invoke-static {v5, v4}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->o1(Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    if-nez v4, :cond_c

    .line 262
    .line 263
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    goto :goto_8

    .line 272
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    invoke-static {v5, v4}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->o1(Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    :cond_c
    :goto_8
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    if-eqz p0, :cond_d

    .line 296
    .line 297
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->q1(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 309
    .line 310
    .line 311
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    move-object v4, p0

    .line 316
    check-cast v4, Ljava/util/Collection;

    .line 317
    .line 318
    if-eqz v4, :cond_15

    .line 319
    .line 320
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    if-eqz v4, :cond_e

    .line 325
    .line 326
    goto :goto_c

    .line 327
    :cond_e
    new-instance v4, Ljava/util/ArrayList;

    .line 328
    .line 329
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 330
    .line 331
    .line 332
    move-object v5, p0

    .line 333
    check-cast v5, Ljava/lang/Iterable;

    .line 334
    .line 335
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    :cond_f
    :goto_9
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 340
    .line 341
    .line 342
    move-result v7

    .line 343
    if-eqz v7, :cond_10

    .line 344
    .line 345
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v7

    .line 349
    move-object v8, v7

    .line 350
    check-cast v8, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 351
    .line 352
    invoke-interface {v8}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 353
    .line 354
    .line 355
    move-result v9

    .line 356
    if-nez v9, :cond_f

    .line 357
    .line 358
    invoke-interface {v8}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    if-nez v8, :cond_f

    .line 363
    .line 364
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :cond_10
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    :cond_11
    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 373
    .line 374
    .line 375
    move-result v7

    .line 376
    if-eqz v7, :cond_12

    .line 377
    .line 378
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v7

    .line 382
    move-object v8, v7

    .line 383
    check-cast v8, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 384
    .line 385
    invoke-interface {v8}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 386
    .line 387
    .line 388
    move-result v8

    .line 389
    if-eqz v8, :cond_11

    .line 390
    .line 391
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    goto :goto_a

    .line 395
    :cond_12
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    :cond_13
    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 400
    .line 401
    .line 402
    move-result v6

    .line 403
    if-eqz v6, :cond_14

    .line 404
    .line 405
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    move-object v7, v6

    .line 410
    check-cast v7, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 411
    .line 412
    invoke-interface {v7}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 413
    .line 414
    .line 415
    move-result v7

    .line 416
    if-eqz v7, :cond_13

    .line 417
    .line 418
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-object p0, v4

    .line 429
    :cond_15
    :goto_c
    check-cast v1, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 430
    .line 431
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    new-instance v1, Ljava/util/ArrayList;

    .line 439
    .line 440
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 441
    .line 442
    .line 443
    move-object v4, p0

    .line 444
    check-cast v4, Ljava/util/Collection;

    .line 445
    .line 446
    if-eqz v4, :cond_17

    .line 447
    .line 448
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 449
    .line 450
    .line 451
    move-result v4

    .line 452
    if-eqz v4, :cond_16

    .line 453
    .line 454
    goto :goto_e

    .line 455
    :cond_16
    check-cast p0, Ljava/lang/Iterable;

    .line 456
    .line 457
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 458
    .line 459
    .line 460
    move-result-object p0

    .line 461
    :goto_d
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_17

    .line 466
    .line 467
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v4

    .line 471
    check-cast v4, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 472
    .line 473
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    goto :goto_d

    .line 481
    :cond_17
    :goto_e
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->e:Ljava/util/ArrayList;

    .line 482
    .line 483
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 484
    .line 485
    invoke-static {v2, v3}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 486
    .line 487
    .line 488
    iget-object p0, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 489
    .line 490
    if-eqz p0, :cond_18

    .line 491
    .line 492
    new-instance v1, Lcom/apple/android/music/commerce/fragments/s;

    .line 493
    .line 494
    invoke-direct {v1, v2, v0, p1}, Lcom/apple/android/music/commerce/fragments/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 498
    .line 499
    .line 500
    :cond_18
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 501
    .line 502
    .line 503
    move-result-object p0

    .line 504
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getContinuePurchaseAfterAuth()Z

    .line 505
    .line 506
    .line 507
    move-result p0

    .line 508
    if-eqz p0, :cond_19

    .line 509
    .line 510
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 511
    .line 512
    .line 513
    move-result-object p0

    .line 514
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2, p1}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->p1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 518
    .line 519
    .line 520
    :cond_19
    invoke-virtual {v2, v0, v0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 521
    .line 522
    .line 523
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 524
    .line 525
    return-object p0

    .line 526
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 527
    .line 528
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 529
    .line 530
    .line 531
    move-result p0

    .line 532
    check-cast v1, Loi/p;

    .line 533
    .line 534
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 535
    .line 536
    invoke-static {v1, v2, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->a(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;Z)Lkotlin/Unit;

    .line 537
    .line 538
    .line 539
    move-result-object p0

    .line 540
    return-object p0

    .line 541
    :pswitch_3
    check-cast p1, LX0/g;

    .line 542
    .line 543
    const-string p0, "$this$colorBlob"

    .line 544
    .line 545
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    check-cast v2, Lkotlin/Pair;

    .line 549
    .line 550
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object p0

    .line 554
    check-cast p0, Ljava/lang/Number;

    .line 555
    .line 556
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 557
    .line 558
    .line 559
    move-result p0

    .line 560
    const v0, -0x4199999a    # -0.225f

    .line 561
    .line 562
    .line 563
    mul-float/2addr p0, v0

    .line 564
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    check-cast v0, Ljava/lang/Number;

    .line 569
    .line 570
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 571
    .line 572
    .line 573
    move-result v0

    .line 574
    const v3, -0x414ccccd    # -0.35f

    .line 575
    .line 576
    .line 577
    mul-float/2addr v0, v3

    .line 578
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    check-cast v2, Ljava/lang/Number;

    .line 583
    .line 584
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 585
    .line 586
    .line 587
    move-result v2

    .line 588
    check-cast v1, LTa/f;

    .line 589
    .line 590
    iget-object v3, v1, LTa/f;->c:LTa/b;

    .line 591
    .line 592
    invoke-virtual {v3}, LTa/b;->b()Lkotlin/Pair;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    check-cast v3, Ljava/lang/Number;

    .line 601
    .line 602
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 603
    .line 604
    .line 605
    move-result v3

    .line 606
    neg-float v3, v3

    .line 607
    mul-float/2addr v2, v3

    .line 608
    add-float/2addr v2, v0

    .line 609
    invoke-interface {p1, p0, v2}, LX0/g;->a(FF)V

    .line 610
    .line 611
    .line 612
    iget-object p0, v1, LTa/f;->b:LTa/b;

    .line 613
    .line 614
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v0

    .line 622
    check-cast v0, Ljava/lang/Number;

    .line 623
    .line 624
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    const v1, 0x3ee66666    # 0.45f

    .line 629
    .line 630
    .line 631
    mul-float/2addr v0, v1

    .line 632
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 633
    .line 634
    .line 635
    move-result-object p0

    .line 636
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object p0

    .line 640
    check-cast p0, Ljava/lang/Number;

    .line 641
    .line 642
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 643
    .line 644
    .line 645
    move-result p0

    .line 646
    const v1, 0x3e19999a    # 0.15f

    .line 647
    .line 648
    .line 649
    mul-float/2addr p0, v1

    .line 650
    invoke-interface {p1}, LX0/g;->t()J

    .line 651
    .line 652
    .line 653
    move-result-wide v1

    .line 654
    invoke-interface {p1, v0, p0, v1, v2}, LX0/g;->b(FFJ)V

    .line 655
    .line 656
    .line 657
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 658
    .line 659
    return-object p0

    .line 660
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 661
    .line 662
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 663
    .line 664
    .line 665
    move-result p0

    .line 666
    check-cast v2, LS9/e;

    .line 667
    .line 668
    check-cast v1, Loi/p;

    .line 669
    .line 670
    invoke-static {v2, v1, p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->c(LS9/e;Loi/p;Z)Lkotlin/Unit;

    .line 671
    .line 672
    .line 673
    move-result-object p0

    .line 674
    return-object p0

    .line 675
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
