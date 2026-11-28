.class public final synthetic Lru/rustore/sdk/pay/internal/nr;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ur;)V
    .locals 6

    .line 1
    const-string v4, "proceedSuccessProductPurchase"

    .line 2
    .line 3
    const-string v5, "proceedSuccessProductPurchase(Lkotlin/Pair;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/ur;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lkotlin/Pair;

    .line 4
    .line 5
    const-string v1, "p0"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v2, v1, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lru/rustore/sdk/pay/internal/ur;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lru/rustore/sdk/pay/internal/sa;

    .line 24
    .line 25
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v5, v0

    .line 30
    check-cast v5, Lru/rustore/sdk/pay/internal/rd;

    .line 31
    .line 32
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/sa;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 33
    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 37
    .line 38
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lru/rustore/sdk/pay/internal/qb;

    .line 43
    .line 44
    :cond_0
    move-object v7, v0

    .line 45
    iget-object v0, v5, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 46
    .line 47
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 48
    .line 49
    if-nez v4, :cond_1

    .line 50
    .line 51
    new-instance v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v4, "Invalid purchase info type for subscription update: "

    .line 62
    .line 63
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x2

    .line 69
    invoke-direct {v3, v0, v4, v5, v4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/ur;->j:Lru/rustore/sdk/pay/internal/r9;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 78
    .line 79
    invoke-static {v0, v3}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v3}, Lru/rustore/sdk/pay/internal/ur;->a(Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    goto/16 :goto_4

    .line 86
    .line 87
    :cond_1
    new-instance v4, Lru/rustore/sdk/pay/internal/kr$a;

    .line 88
    .line 89
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 90
    .line 91
    new-instance v3, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_3

    .line 105
    .line 106
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    move-object v8, v6

    .line 111
    check-cast v8, Lru/rustore/sdk/pay/internal/qb;

    .line 112
    .line 113
    instance-of v8, v8, Lru/rustore/sdk/pay/internal/qb$i;

    .line 114
    .line 115
    if-nez v8, :cond_2

    .line 116
    .line 117
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_3
    new-instance v6, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/4 v10, 0x0

    .line 135
    const/4 v8, 0x0

    .line 136
    :goto_1
    if-ge v8, v0, :cond_4

    .line 137
    .line 138
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    add-int/lit8 v8, v8, 0x1

    .line 143
    .line 144
    check-cast v9, Lru/rustore/sdk/pay/internal/qb;

    .line 145
    .line 146
    new-instance v11, Lru/rustore/sdk/pay/internal/ct;

    .line 147
    .line 148
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v12

    .line 152
    invoke-direct {v11, v9, v12, v10}, Lru/rustore/sdk/pay/internal/ct;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_4
    iget-object v0, v5, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 160
    .line 161
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    iget-object v0, v5, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 170
    .line 171
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-direct/range {v4 .. v9}, Lru/rustore/sdk/pay/internal/kr$a;-><init>(Lru/rustore/sdk/pay/internal/rd;Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 183
    .line 184
    invoke-virtual {v0, v4}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/ur;->h:Lru/rustore/sdk/pay/internal/fr;

    .line 188
    .line 189
    iget-object v3, v5, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 190
    .line 191
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    iget-object v4, v5, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 196
    .line 197
    iget-object v7, v5, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    const-string v8, "analyticsProductType"

    .line 203
    .line 204
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const-string v9, "invoiceId"

    .line 208
    .line 209
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    const-string v11, "purchaseId"

    .line 213
    .line 214
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v12, Lkotlin/collections/builders/MapBuilder;

    .line 218
    .line 219
    invoke-direct {v12}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 220
    .line 221
    .line 222
    iget-object v13, v0, Lru/rustore/sdk/pay/internal/fr;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 223
    .line 224
    invoke-virtual {v13}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 225
    .line 226
    .line 227
    move-result-object v13

    .line 228
    invoke-virtual {v12, v13}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 229
    .line 230
    .line 231
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 232
    .line 233
    const-string v13, "rustore_payment"

    .line 234
    .line 235
    invoke-static {v12, v13, v3, v4, v9}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v7}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-virtual {v12, v11, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v12}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fr;->b:Lru/rustore/sdk/pay/internal/v;

    .line 250
    .line 251
    const-string v4, "PaySheetLoaded"

    .line 252
    .line 253
    invoke-virtual {v0, v4, v3}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 254
    .line 255
    .line 256
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/ur;->h:Lru/rustore/sdk/pay/internal/fr;

    .line 257
    .line 258
    iget-object v2, v5, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 259
    .line 260
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    iget-object v3, v5, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 265
    .line 266
    iget-object v4, v5, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 267
    .line 268
    new-instance v5, Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 271
    .line 272
    .line 273
    move-result v7

    .line 274
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 278
    .line 279
    .line 280
    move-result v7

    .line 281
    const/4 v12, 0x0

    .line 282
    :goto_2
    if-ge v12, v7, :cond_5

    .line 283
    .line 284
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v14

    .line 288
    add-int/lit8 v12, v12, 0x1

    .line 289
    .line 290
    check-cast v14, Lru/rustore/sdk/pay/internal/ct;

    .line 291
    .line 292
    iget-object v14, v14, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 293
    .line 294
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    goto :goto_2

    .line 298
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 299
    .line 300
    .line 301
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    invoke-static {v4, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 311
    .line 312
    .line 313
    move-result-object v15

    .line 314
    sget-object v19, Lru/rustore/sdk/pay/internal/er;->a:Lru/rustore/sdk/pay/internal/er;

    .line 315
    .line 316
    const/16 v18, 0x0

    .line 317
    .line 318
    const/16 v20, 0x1f

    .line 319
    .line 320
    const/16 v16, 0x0

    .line 321
    .line 322
    const/16 v17, 0x0

    .line 323
    .line 324
    invoke-static/range {v15 .. v20}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    new-instance v14, Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 334
    .line 335
    .line 336
    move-result v7

    .line 337
    :cond_6
    :goto_3
    if-ge v10, v7, :cond_7

    .line 338
    .line 339
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    add-int/lit8 v10, v10, 0x1

    .line 344
    .line 345
    instance-of v12, v8, Lru/rustore/sdk/pay/internal/qb$h;

    .line 346
    .line 347
    if-eqz v12, :cond_6

    .line 348
    .line 349
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_3

    .line 353
    :cond_7
    sget-object v18, Lru/rustore/sdk/pay/internal/dr;->a:Lru/rustore/sdk/pay/internal/dr;

    .line 354
    .line 355
    const/16 v17, 0x0

    .line 356
    .line 357
    const/16 v19, 0x1f

    .line 358
    .line 359
    const/4 v15, 0x0

    .line 360
    const/16 v16, 0x0

    .line 361
    .line 362
    invoke-static/range {v14 .. v19}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    new-instance v7, Lkotlin/collections/builders/MapBuilder;

    .line 367
    .line 368
    invoke-direct {v7}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 369
    .line 370
    .line 371
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/fr;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 372
    .line 373
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    invoke-virtual {v7, v8}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 378
    .line 379
    .line 380
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 381
    .line 382
    invoke-static {v7, v13, v2, v3, v9}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-virtual {v7, v11, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    const-string v2, "paymentMethods"

    .line 393
    .line 394
    invoke-virtual {v7, v2, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    if-nez v2, :cond_8

    .line 402
    .line 403
    const-string v2, "sbp_saved_bank_names"

    .line 404
    .line 405
    invoke-virtual {v7, v2, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    :cond_8
    invoke-virtual {v7}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fr;->b:Lru/rustore/sdk/pay/internal/v;

    .line 413
    .line 414
    const-string v3, "PaySheetPaymentAvailableMethods"

    .line 415
    .line 416
    invoke-virtual {v0, v3, v2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 417
    .line 418
    .line 419
    :goto_4
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 420
    .line 421
    return-object v0
.end method
