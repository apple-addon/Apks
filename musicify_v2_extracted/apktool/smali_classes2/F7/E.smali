.class public final LF7/E;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lkotlin/Pair<",
        "+",
        "Lt8/b;",
        "+",
        "Lt8/d;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$2"
    f = "CollectionLibraryStateMachine.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:LF7/x;


# direct methods
.method public constructor <init>(LF7/x;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF7/x;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF7/E;->b:LF7/x;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LF7/E;

    .line 2
    .line 3
    iget-object p0, p0, LF7/E;->b:LF7/x;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LF7/E;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LF7/E;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LF7/E;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF7/E;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF7/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LF7/E;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lkotlin/Pair;

    .line 11
    .line 12
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lt8/b;

    .line 17
    .line 18
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lt8/d;

    .line 23
    .line 24
    iget-object v0, v0, LF7/E;->b:LF7/x;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    sget-object v2, LF7/x$a;->a:[I

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    aget v1, v2, v1

    .line 43
    .line 44
    packed-switch v1, :pswitch_data_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_12

    .line 48
    .line 49
    :pswitch_0
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iget-boolean v2, v0, LF7/x;->g:Z

    .line 54
    .line 55
    if-eq v1, v2, :cond_21

    .line 56
    .line 57
    iput-boolean v1, v0, LF7/x;->g:Z

    .line 58
    .line 59
    iget-object v0, v0, LF7/x;->e:LF7/K;

    .line 60
    .line 61
    new-instance v2, LF7/t;

    .line 62
    .line 63
    invoke-direct {v2, v1}, LF7/t;-><init>(Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3, v2}, LF7/K;->a(Ljava/util/Collection;Loi/p;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_12

    .line 70
    .line 71
    :pswitch_1
    iput-boolean v4, v0, LF7/x;->l:Z

    .line 72
    .line 73
    invoke-virtual {v0}, LF7/x;->j()V

    .line 74
    .line 75
    .line 76
    sget-object v1, LD7/d$b;->a:LD7/d$b;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, LF7/x;->g(LD7/d;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 82
    .line 83
    invoke-interface {v0}, LF7/q;->reloadData()V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_12

    .line 87
    .line 88
    :pswitch_2
    iget-boolean v1, v0, LF7/x;->l:Z

    .line 89
    .line 90
    if-eqz v1, :cond_0

    .line 91
    .line 92
    sget-object v1, Lt8/d;->COMPLETE:Lt8/d;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, LF7/x;->b(Lt8/d;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    invoke-virtual {v0}, LF7/x;->j()V

    .line 99
    .line 100
    .line 101
    :goto_0
    iget-object v0, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 102
    .line 103
    invoke-interface {v0}, LF7/q;->onContainerDownloadsSettled()V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_12

    .line 107
    .line 108
    :cond_1
    iget-boolean v5, v2, Lt8/b;->a:Z

    .line 109
    .line 110
    const-string v6, "getId(...)"

    .line 111
    .line 112
    if-eqz v5, :cond_2

    .line 113
    .line 114
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v5}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    if-eqz v5, :cond_2

    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v7

    .line 131
    iget-object v5, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 132
    .line 133
    invoke-interface {v5, v7, v8}, LF7/q;->isCurrentCollection(J)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    const/4 v7, 0x1

    .line 138
    if-ne v5, v7, :cond_2

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_2
    iget-object v5, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 142
    .line 143
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-interface {v5, v7}, LF7/q;->isCurrentCollection(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_3

    .line 152
    .line 153
    :goto_1
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, LF7/x;->b(Lt8/d;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_12

    .line 163
    .line 164
    :cond_3
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    iget-object v7, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 175
    .line 176
    invoke-interface {v7, v5}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    move-object v8, v5

    .line 181
    check-cast v8, Ljava/util/Collection;

    .line 182
    .line 183
    if-eqz v8, :cond_20

    .line 184
    .line 185
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-eqz v8, :cond_4

    .line 190
    .line 191
    goto/16 :goto_11

    .line 192
    .line 193
    :cond_4
    check-cast v5, Ljava/lang/Iterable;

    .line 194
    .line 195
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 200
    .line 201
    .line 202
    move-result v8

    .line 203
    if-eqz v8, :cond_8

    .line 204
    .line 205
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    check-cast v8, Ljava/lang/Number;

    .line 210
    .line 211
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    invoke-interface {v7, v8}, LF7/q;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    if-nez v8, :cond_5

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_5
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    sget-object v9, LE7/s;->a:LE7/s;

    .line 232
    .line 233
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    if-nez v9, :cond_7

    .line 241
    .line 242
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    new-instance v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 247
    .line 248
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 249
    .line 250
    .line 251
    move-result-object v11

    .line 252
    if-eqz v11, :cond_6

    .line 253
    .line 254
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 255
    .line 256
    .line 257
    move-result-wide v11

    .line 258
    goto :goto_3

    .line 259
    :cond_6
    const-wide/16 v11, 0x0

    .line 260
    .line 261
    :goto_3
    invoke-direct {v10, v11, v12}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v10, v9}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->setAvailable(Z)V

    .line 265
    .line 266
    .line 267
    move-object v9, v10

    .line 268
    :cond_7
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 269
    .line 270
    .line 271
    const-string v9, "newState"

    .line 272
    .line 273
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    invoke-static {v8, v1, v4}, LE7/s;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;Z)V

    .line 283
    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_8
    sget-object v4, LF7/x$a;->a:[I

    .line 287
    .line 288
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    aget v1, v4, v1

    .line 293
    .line 294
    iget-object v4, v0, LF7/x;->c:LE7/g;

    .line 295
    .line 296
    iget-object v5, v0, LF7/x;->e:LF7/K;

    .line 297
    .line 298
    packed-switch v1, :pswitch_data_1

    .line 299
    .line 300
    .line 301
    goto/16 :goto_10

    .line 302
    .line 303
    :pswitch_3
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    iget-object v8, v0, LF7/x;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 311
    .line 312
    invoke-virtual {v8, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    check-cast v8, LNj/r0;

    .line 317
    .line 318
    if-eqz v8, :cond_9

    .line 319
    .line 320
    invoke-interface {v8, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 321
    .line 322
    .line 323
    :cond_9
    iget-object v8, v0, LF7/x;->e:LF7/K;

    .line 324
    .line 325
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 326
    .line 327
    .line 328
    :cond_a
    iget-object v3, v8, LF7/K;->a:LQj/y0;

    .line 329
    .line 330
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v9

    .line 334
    move-object v10, v9

    .line 335
    check-cast v10, LJj/a;

    .line 336
    .line 337
    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    move-object v12, v11

    .line 342
    check-cast v12, LD7/u$a;

    .line 343
    .line 344
    if-nez v12, :cond_b

    .line 345
    .line 346
    goto :goto_4

    .line 347
    :cond_b
    const/16 v17, 0x0

    .line 348
    .line 349
    const/16 v18, 0x0

    .line 350
    .line 351
    const/4 v13, 0x0

    .line 352
    const/4 v14, 0x0

    .line 353
    const/4 v15, 0x0

    .line 354
    const/16 v16, 0x0

    .line 355
    .line 356
    const/16 v19, 0x3d

    .line 357
    .line 358
    invoke-static/range {v12 .. v19}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v12

    .line 366
    if-eqz v12, :cond_c

    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_c
    invoke-interface {v10, v1, v11}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 370
    .line 371
    .line 372
    move-result-object v10

    .line 373
    :goto_4
    invoke-virtual {v3, v9, v10}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    if-eqz v3, :cond_a

    .line 378
    .line 379
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {v7, v3}, LF7/q;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    if-eqz v1, :cond_e

    .line 391
    .line 392
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 393
    .line 394
    .line 395
    invoke-static {v1}, LE7/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LD7/o;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    if-nez v1, :cond_d

    .line 400
    .line 401
    goto :goto_6

    .line 402
    :cond_d
    :goto_5
    move-object v7, v1

    .line 403
    goto :goto_7

    .line 404
    :cond_e
    :goto_6
    sget-object v1, LD7/o;->a:LD7/o$b;

    .line 405
    .line 406
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    sget-object v1, LD7/o$b;->b:LD7/o$a;

    .line 410
    .line 411
    goto :goto_5

    .line 412
    :goto_7
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    .line 414
    .line 415
    :goto_8
    iget-object v1, v5, LF7/K;->a:LQj/y0;

    .line 416
    .line 417
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    move-object v4, v2

    .line 422
    check-cast v4, LJj/a;

    .line 423
    .line 424
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v6

    .line 428
    check-cast v6, LD7/u$a;

    .line 429
    .line 430
    if-nez v6, :cond_f

    .line 431
    .line 432
    move-object v9, v7

    .line 433
    goto :goto_9

    .line 434
    :cond_f
    const/4 v10, 0x0

    .line 435
    const/16 v13, 0x3e

    .line 436
    .line 437
    const/4 v8, 0x0

    .line 438
    const/4 v9, 0x0

    .line 439
    const/4 v11, 0x0

    .line 440
    const/4 v12, 0x0

    .line 441
    invoke-static/range {v6 .. v13}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    move-object v9, v7

    .line 446
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v6

    .line 450
    if-eqz v6, :cond_10

    .line 451
    .line 452
    goto :goto_9

    .line 453
    :cond_10
    invoke-interface {v4, v3, v8}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    :goto_9
    invoke-virtual {v1, v2, v4}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    if-eqz v1, :cond_11

    .line 462
    .line 463
    goto/16 :goto_10

    .line 464
    .line 465
    :cond_11
    move-object v7, v9

    .line 466
    goto :goto_8

    .line 467
    :pswitch_4
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    iget-object v8, v0, LF7/x;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 475
    .line 476
    invoke-virtual {v8, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v8

    .line 480
    check-cast v8, LNj/r0;

    .line 481
    .line 482
    if-eqz v8, :cond_12

    .line 483
    .line 484
    invoke-interface {v8, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 485
    .line 486
    .line 487
    :cond_12
    iget-object v3, v0, LF7/x;->e:LF7/K;

    .line 488
    .line 489
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 490
    .line 491
    .line 492
    :cond_13
    iget-object v8, v3, LF7/K;->a:LQj/y0;

    .line 493
    .line 494
    invoke-virtual {v8}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v9

    .line 498
    move-object v10, v9

    .line 499
    check-cast v10, LJj/a;

    .line 500
    .line 501
    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v11

    .line 505
    move-object v12, v11

    .line 506
    check-cast v12, LD7/u$a;

    .line 507
    .line 508
    if-nez v12, :cond_14

    .line 509
    .line 510
    goto :goto_a

    .line 511
    :cond_14
    const/16 v17, 0x0

    .line 512
    .line 513
    const/16 v18, 0x0

    .line 514
    .line 515
    const/4 v13, 0x0

    .line 516
    const/4 v14, 0x0

    .line 517
    const/4 v15, 0x0

    .line 518
    const/16 v16, 0x0

    .line 519
    .line 520
    const/16 v19, 0x3d

    .line 521
    .line 522
    invoke-static/range {v12 .. v19}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 523
    .line 524
    .line 525
    move-result-object v11

    .line 526
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v12

    .line 530
    if-eqz v12, :cond_15

    .line 531
    .line 532
    goto :goto_a

    .line 533
    :cond_15
    invoke-interface {v10, v1, v11}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 534
    .line 535
    .line 536
    move-result-object v10

    .line 537
    :goto_a
    invoke-virtual {v8, v9, v10}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    move-result v8

    .line 541
    if-eqz v8, :cond_13

    .line 542
    .line 543
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v8

    .line 547
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-interface {v7, v8}, LF7/q;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    if-eqz v1, :cond_17

    .line 555
    .line 556
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 557
    .line 558
    .line 559
    invoke-static {v1}, LE7/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LD7/o;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    if-nez v1, :cond_16

    .line 564
    .line 565
    goto :goto_c

    .line 566
    :cond_16
    :goto_b
    move-object v10, v1

    .line 567
    goto :goto_d

    .line 568
    :cond_17
    :goto_c
    sget-object v1, LD7/o;->a:LD7/o$b;

    .line 569
    .line 570
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 571
    .line 572
    .line 573
    sget-object v1, LD7/o$b;->f:LD7/o$a;

    .line 574
    .line 575
    goto :goto_b

    .line 576
    :goto_d
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 577
    .line 578
    .line 579
    :cond_18
    iget-object v1, v5, LF7/K;->a:LQj/y0;

    .line 580
    .line 581
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v2

    .line 585
    move-object v3, v2

    .line 586
    check-cast v3, LJj/a;

    .line 587
    .line 588
    invoke-interface {v3, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v4

    .line 592
    move-object v9, v4

    .line 593
    check-cast v9, LD7/u$a;

    .line 594
    .line 595
    if-nez v9, :cond_19

    .line 596
    .line 597
    goto :goto_e

    .line 598
    :cond_19
    const/4 v13, 0x0

    .line 599
    const/16 v16, 0x3e

    .line 600
    .line 601
    const/4 v11, 0x0

    .line 602
    const/4 v12, 0x0

    .line 603
    const/4 v14, 0x0

    .line 604
    const/4 v15, 0x0

    .line 605
    invoke-static/range {v9 .. v16}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v6

    .line 613
    if-eqz v6, :cond_1a

    .line 614
    .line 615
    goto :goto_e

    .line 616
    :cond_1a
    invoke-interface {v3, v8, v4}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    :goto_e
    invoke-virtual {v1, v2, v3}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v1

    .line 624
    if-eqz v1, :cond_18

    .line 625
    .line 626
    goto :goto_10

    .line 627
    :pswitch_5
    iget-boolean v1, v2, Lt8/b;->a:Z

    .line 628
    .line 629
    if-nez v1, :cond_1f

    .line 630
    .line 631
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-interface {v7, v1}, LF7/q;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    if-eqz v1, :cond_1b

    .line 640
    .line 641
    invoke-virtual {v0, v1}, LF7/x;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 642
    .line 643
    .line 644
    :cond_1b
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 652
    .line 653
    .line 654
    :cond_1c
    iget-object v2, v5, LF7/K;->a:LQj/y0;

    .line 655
    .line 656
    invoke-virtual {v2}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    move-object v4, v3

    .line 661
    check-cast v4, LJj/a;

    .line 662
    .line 663
    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v6

    .line 667
    move-object v7, v6

    .line 668
    check-cast v7, LD7/u$a;

    .line 669
    .line 670
    if-nez v7, :cond_1d

    .line 671
    .line 672
    goto :goto_f

    .line 673
    :cond_1d
    const/4 v6, 0x0

    .line 674
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 675
    .line 676
    .line 677
    move-result-object v9

    .line 678
    const/4 v11, 0x0

    .line 679
    const/16 v14, 0x3d

    .line 680
    .line 681
    const/4 v8, 0x0

    .line 682
    const/4 v10, 0x0

    .line 683
    const/4 v12, 0x0

    .line 684
    const/4 v13, 0x0

    .line 685
    invoke-static/range {v7 .. v14}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 686
    .line 687
    .line 688
    move-result-object v6

    .line 689
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v7

    .line 693
    if-eqz v7, :cond_1e

    .line 694
    .line 695
    goto :goto_f

    .line 696
    :cond_1e
    invoke-interface {v4, v1, v6}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 697
    .line 698
    .line 699
    move-result-object v4

    .line 700
    :goto_f
    invoke-virtual {v2, v3, v4}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v2

    .line 704
    if-eqz v2, :cond_1c

    .line 705
    .line 706
    :cond_1f
    :goto_10
    invoke-virtual {v0}, LF7/x;->e()V

    .line 707
    .line 708
    .line 709
    goto :goto_12

    .line 710
    :cond_20
    :goto_11
    invoke-virtual {v2}, Lt8/b;->getId()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    :cond_21
    :goto_12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 717
    .line 718
    return-object v0

    .line 719
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    :pswitch_data_1
    .packed-switch 0x8
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method
