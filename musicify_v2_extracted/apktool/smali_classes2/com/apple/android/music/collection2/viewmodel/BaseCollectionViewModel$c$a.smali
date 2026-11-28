.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 p2, 0x0

    .line 2
    check-cast p1, LP9/d;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getLibraryStateMachine$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LF7/x;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string p0, "event"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p1, LP9/d;->b:Ljava/lang/Object;

    .line 19
    .line 20
    instance-of v0, p0, LE9/b;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    check-cast p0, LE9/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p0, v6

    .line 29
    :goto_0
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto/16 :goto_b

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, LE9/b;->a:Ljava/lang/String;

    .line 34
    .line 35
    iget-wide v3, p0, LE9/b;->b:J

    .line 36
    .line 37
    iget-object v1, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 38
    .line 39
    invoke-interface {v1, v0}, LF7/q;->isCurrentCollection(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_4

    .line 44
    .line 45
    invoke-interface {v1, v3, v4}, LF7/q;->isCurrentCollection(J)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    if-eqz v0, :cond_3

    .line 53
    .line 54
    new-instance v1, LF7/I$b;

    .line 55
    .line 56
    invoke-direct {v1, v0}, LF7/I$b;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move-object v1, v6

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    :goto_1
    sget-object v1, LF7/I$a;->a:LF7/I$a;

    .line 63
    .line 64
    :goto_2
    if-nez v1, :cond_5

    .line 65
    .line 66
    goto/16 :goto_b

    .line 67
    .line 68
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    iget p1, p1, LP9/d;->a:I

    .line 72
    .line 73
    const/16 v0, 0x1b

    .line 74
    .line 75
    const/4 v7, 0x3

    .line 76
    if-eq p1, v0, :cond_2f

    .line 77
    .line 78
    const/16 v0, 0x1d

    .line 79
    .line 80
    if-eq p1, v0, :cond_23

    .line 81
    .line 82
    const/16 v0, 0x29

    .line 83
    .line 84
    if-eq p1, v0, :cond_1f

    .line 85
    .line 86
    const/16 v0, 0x4c

    .line 87
    .line 88
    if-eq p1, v0, :cond_1c

    .line 89
    .line 90
    const/16 v0, 0x51

    .line 91
    .line 92
    if-eq p1, v0, :cond_1a

    .line 93
    .line 94
    const/16 v0, 0x2b

    .line 95
    .line 96
    if-eq p1, v0, :cond_19

    .line 97
    .line 98
    const/16 v0, 0x2c

    .line 99
    .line 100
    if-eq p1, v0, :cond_c

    .line 101
    .line 102
    packed-switch p1, :pswitch_data_0

    .line 103
    .line 104
    .line 105
    goto/16 :goto_b

    .line 106
    .line 107
    :pswitch_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    sget-object p0, LD7/d$d;->a:LD7/d$d;

    .line 111
    .line 112
    sget-object p1, LF7/I$a;->a:LF7/I$a;

    .line 113
    .line 114
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    iget-object p2, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 119
    .line 120
    if-eqz p1, :cond_6

    .line 121
    .line 122
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    invoke-virtual {v2, p0}, LF7/x;->g(LD7/d;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2}, LF7/x;->e()V

    .line 128
    .line 129
    .line 130
    invoke-interface {p2}, LF7/q;->reloadData()V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_b

    .line 134
    .line 135
    :cond_6
    instance-of p0, v1, LF7/I$b;

    .line 136
    .line 137
    if-eqz p0, :cond_8

    .line 138
    .line 139
    check-cast v1, LF7/I$b;

    .line 140
    .line 141
    iget-object p0, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 142
    .line 143
    invoke-interface {p2, p0}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-nez p1, :cond_7

    .line 148
    .line 149
    goto/16 :goto_b

    .line 150
    .line 151
    :cond_7
    invoke-virtual {v2, p0}, LF7/x;->d(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2}, LF7/x;->e()V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_b

    .line 158
    .line 159
    :cond_8
    new-instance p0, Lai/n;

    .line 160
    .line 161
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :pswitch_1
    sget-object p0, LF7/I$a;->a:LF7/I$a;

    .line 166
    .line 167
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    if-eqz p0, :cond_36

    .line 172
    .line 173
    sget-object p0, LB7/g$a;->a:LB7/g$a;

    .line 174
    .line 175
    invoke-virtual {v2, p0}, LF7/x;->h(LB7/g;)V

    .line 176
    .line 177
    .line 178
    sget-object p0, LE7/s;->a:LE7/s;

    .line 179
    .line 180
    iget-object p1, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 181
    .line 182
    invoke-interface {p1}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    sget-object p2, Lt8/d;->COMPLETE:Lt8/d;

    .line 187
    .line 188
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    invoke-static {p1, p2}, LE7/s;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2}, LF7/x;->e()V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_b

    .line 198
    .line 199
    :pswitch_2
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    sget-object p0, LD7/d$c;->a:LD7/d$c;

    .line 203
    .line 204
    sget-object p1, LF7/I$a;->a:LF7/I$a;

    .line 205
    .line 206
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    iget-object p2, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 211
    .line 212
    if-eqz p1, :cond_9

    .line 213
    .line 214
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    invoke-virtual {v2, p0}, LF7/x;->g(LD7/d;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2}, LF7/x;->e()V

    .line 220
    .line 221
    .line 222
    invoke-interface {p2}, LF7/q;->reloadData()V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_b

    .line 226
    .line 227
    :cond_9
    instance-of p0, v1, LF7/I$b;

    .line 228
    .line 229
    if-eqz p0, :cond_b

    .line 230
    .line 231
    check-cast v1, LF7/I$b;

    .line 232
    .line 233
    iget-object p0, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 234
    .line 235
    invoke-interface {p2, p0}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    if-nez p1, :cond_a

    .line 240
    .line 241
    goto/16 :goto_b

    .line 242
    .line 243
    :cond_a
    invoke-virtual {v2, p0}, LF7/x;->d(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2}, LF7/x;->e()V

    .line 247
    .line 248
    .line 249
    goto/16 :goto_b

    .line 250
    .line 251
    :cond_b
    new-instance p0, Lai/n;

    .line 252
    .line 253
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 254
    .line 255
    .line 256
    throw p0

    .line 257
    :cond_c
    instance-of p1, p0, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 258
    .line 259
    if-eqz p1, :cond_d

    .line 260
    .line 261
    check-cast p0, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_d
    move-object p0, v6

    .line 265
    :goto_3
    if-eqz p0, :cond_36

    .line 266
    .line 267
    iget-object p1, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 268
    .line 269
    invoke-interface {p1}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    sget-object v3, LF7/I$a;->a:LF7/I$a;

    .line 274
    .line 275
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_e

    .line 280
    .line 281
    sget-object p0, LB7/g$d;->a:LB7/g$d;

    .line 282
    .line 283
    invoke-virtual {v2, p0}, LF7/x;->h(LB7/g;)V

    .line 284
    .line 285
    .line 286
    sget-object p0, LD7/d$c;->a:LD7/d$c;

    .line 287
    .line 288
    invoke-virtual {v2, p0}, LF7/x;->g(LD7/d;)V

    .line 289
    .line 290
    .line 291
    sget-object p0, LE7/s;->a:LE7/s;

    .line 292
    .line 293
    sget-object p2, Lt8/d;->CANCEL:Lt8/d;

    .line 294
    .line 295
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    invoke-static {v0, p2}, LE7/s;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 299
    .line 300
    .line 301
    invoke-static {v0, p2}, LE7/s;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v2}, LF7/x;->k()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2}, LF7/x;->e()V

    .line 308
    .line 309
    .line 310
    invoke-interface {p1}, LF7/q;->onContainerOfflineRemoved()V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_b

    .line 314
    .line 315
    :cond_e
    instance-of v3, v1, LF7/I$b;

    .line 316
    .line 317
    if-eqz v3, :cond_f

    .line 318
    .line 319
    move-object v6, v1

    .line 320
    check-cast v6, LF7/I$b;

    .line 321
    .line 322
    :cond_f
    if-eqz v6, :cond_36

    .line 323
    .line 324
    iget-object v1, v6, LF7/I$b;->a:Ljava/lang/String;

    .line 325
    .line 326
    if-nez v1, :cond_10

    .line 327
    .line 328
    goto/16 :goto_b

    .line 329
    .line 330
    :cond_10
    invoke-interface {p1, v1}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    if-nez v3, :cond_11

    .line 335
    .line 336
    goto/16 :goto_b

    .line 337
    .line 338
    :cond_11
    check-cast v3, Ljava/lang/Iterable;

    .line 339
    .line 340
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    :cond_12
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-eqz v4, :cond_17

    .line 349
    .line 350
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    check-cast v4, Ljava/lang/Number;

    .line 355
    .line 356
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 357
    .line 358
    .line 359
    move-result v4

    .line 360
    invoke-interface {p1, v4}, LF7/q;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    if-eqz v4, :cond_12

    .line 365
    .line 366
    sget-object v5, LE7/s;->a:LE7/s;

    .line 367
    .line 368
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    if-eqz v5, :cond_13

    .line 376
    .line 377
    invoke-virtual {v5, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 378
    .line 379
    .line 380
    :cond_13
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    const/4 v5, 0x1

    .line 385
    if-eqz v4, :cond_14

    .line 386
    .line 387
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 388
    .line 389
    .line 390
    :cond_14
    if-eqz v0, :cond_15

    .line 391
    .line 392
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    if-eqz v4, :cond_15

    .line 397
    .line 398
    invoke-virtual {v4, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 399
    .line 400
    .line 401
    :cond_15
    if-eqz v0, :cond_12

    .line 402
    .line 403
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    if-eqz v4, :cond_12

    .line 408
    .line 409
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    if-eqz v6, :cond_16

    .line 414
    .line 415
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 416
    .line 417
    .line 418
    move-result v6

    .line 419
    if-ne v6, v5, :cond_16

    .line 420
    .line 421
    goto :goto_5

    .line 422
    :cond_16
    move v5, p2

    .line 423
    :goto_5
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 424
    .line 425
    .line 426
    goto :goto_4

    .line 427
    :cond_17
    iget-object p2, v2, LF7/x;->i:LQj/l0;

    .line 428
    .line 429
    iget-object p2, p2, LQj/l0;->a:LQj/j0;

    .line 430
    .line 431
    invoke-interface {p2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object p2

    .line 435
    check-cast p2, LB7/i;

    .line 436
    .line 437
    iget-object p2, p2, LB7/i;->a:LB7/g;

    .line 438
    .line 439
    sget-object v0, LB7/g$a;->a:LB7/g$a;

    .line 440
    .line 441
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result p2

    .line 445
    if-eqz p2, :cond_18

    .line 446
    .line 447
    sget-object p2, LB7/g$d;->a:LB7/g$d;

    .line 448
    .line 449
    invoke-virtual {v2, p2}, LF7/x;->h(LB7/g;)V

    .line 450
    .line 451
    .line 452
    :cond_18
    invoke-virtual {v2, v1}, LF7/x;->d(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v2}, LF7/x;->e()V

    .line 456
    .line 457
    .line 458
    invoke-interface {p1, p0}, LF7/q;->onTracksOfflineRemoved(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 459
    .line 460
    .line 461
    goto/16 :goto_b

    .line 462
    .line 463
    :cond_19
    sget-object p0, LF7/I$a;->a:LF7/I$a;

    .line 464
    .line 465
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result p0

    .line 469
    if-eqz p0, :cond_36

    .line 470
    .line 471
    sget-object p0, LD7/d$c;->a:LD7/d$c;

    .line 472
    .line 473
    invoke-virtual {v2, p0}, LF7/x;->a(LD7/d;)Z

    .line 474
    .line 475
    .line 476
    goto/16 :goto_b

    .line 477
    .line 478
    :cond_1a
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    sget-object p0, LF7/I$a;->a:LF7/I$a;

    .line 482
    .line 483
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result p0

    .line 487
    if-nez p0, :cond_1b

    .line 488
    .line 489
    goto/16 :goto_b

    .line 490
    .line 491
    :cond_1b
    iget-object p0, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 492
    .line 493
    invoke-interface {p0}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 494
    .line 495
    .line 496
    move-result-object p0

    .line 497
    iput-boolean p2, v2, LF7/x;->l:Z

    .line 498
    .line 499
    sget-object p1, LB7/g$d;->a:LB7/g$d;

    .line 500
    .line 501
    invoke-virtual {v2, p1}, LF7/x;->h(LB7/g;)V

    .line 502
    .line 503
    .line 504
    sget-object p1, LE7/s;->a:LE7/s;

    .line 505
    .line 506
    sget-object p2, Lt8/d;->ERROR:Lt8/d;

    .line 507
    .line 508
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 509
    .line 510
    .line 511
    invoke-static {p0, p2}, LE7/s;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 512
    .line 513
    .line 514
    invoke-static {p0, p2}, LE7/s;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2}, LF7/x;->k()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v2}, LF7/x;->c()V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v2}, LF7/x;->j()V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v2}, LF7/x;->e()V

    .line 527
    .line 528
    .line 529
    goto/16 :goto_b

    .line 530
    .line 531
    :cond_1c
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    sget-object p0, LF7/I$a;->a:LF7/I$a;

    .line 535
    .line 536
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result p0

    .line 540
    if-eqz p0, :cond_1d

    .line 541
    .line 542
    iget-object p0, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 543
    .line 544
    invoke-interface {p0}, LF7/q;->reloadData()V

    .line 545
    .line 546
    .line 547
    goto/16 :goto_b

    .line 548
    .line 549
    :cond_1d
    instance-of p0, v1, LF7/I$b;

    .line 550
    .line 551
    if-eqz p0, :cond_1e

    .line 552
    .line 553
    check-cast v1, LF7/I$b;

    .line 554
    .line 555
    iget-object p0, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 556
    .line 557
    invoke-virtual {v2, p0}, LF7/x;->d(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v2}, LF7/x;->e()V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_b

    .line 564
    .line 565
    :cond_1e
    new-instance p0, Lai/n;

    .line 566
    .line 567
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 568
    .line 569
    .line 570
    throw p0

    .line 571
    :cond_1f
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    sget-object p0, LD7/d$a;->a:LD7/d$a;

    .line 575
    .line 576
    new-instance p1, LF7/v;

    .line 577
    .line 578
    invoke-direct {p1, v2, p2}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 582
    .line 583
    .line 584
    sget-object p2, LF7/I$a;->a:LF7/I$a;

    .line 585
    .line 586
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result p2

    .line 590
    iget-object v0, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 591
    .line 592
    if-eqz p2, :cond_20

    .line 593
    .line 594
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    invoke-virtual {v2, p0}, LF7/x;->g(LD7/d;)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v2}, LF7/x;->e()V

    .line 601
    .line 602
    .line 603
    invoke-interface {v0}, LF7/q;->reloadData()V

    .line 604
    .line 605
    .line 606
    goto/16 :goto_b

    .line 607
    .line 608
    :cond_20
    instance-of p0, v1, LF7/I$b;

    .line 609
    .line 610
    if-eqz p0, :cond_22

    .line 611
    .line 612
    check-cast v1, LF7/I$b;

    .line 613
    .line 614
    iget-object p0, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 615
    .line 616
    invoke-interface {v0, p0}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 617
    .line 618
    .line 619
    move-result-object p1

    .line 620
    if-nez p1, :cond_21

    .line 621
    .line 622
    goto/16 :goto_b

    .line 623
    .line 624
    :cond_21
    invoke-virtual {v2, p0}, LF7/x;->d(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v2}, LF7/x;->e()V

    .line 628
    .line 629
    .line 630
    goto/16 :goto_b

    .line 631
    .line 632
    :cond_22
    new-instance p0, Lai/n;

    .line 633
    .line 634
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 635
    .line 636
    .line 637
    throw p0

    .line 638
    :cond_23
    instance-of p1, p0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 639
    .line 640
    if-eqz p1, :cond_24

    .line 641
    .line 642
    check-cast p0, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 643
    .line 644
    goto :goto_6

    .line 645
    :cond_24
    move-object p0, v6

    .line 646
    :goto_6
    if-eqz p0, :cond_36

    .line 647
    .line 648
    sget-object p1, LF7/I$a;->a:LF7/I$a;

    .line 649
    .line 650
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result p1

    .line 654
    iget-object v0, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 655
    .line 656
    if-eqz p1, :cond_26

    .line 657
    .line 658
    iget-object p1, v2, LF7/x;->h:LQj/y0;

    .line 659
    .line 660
    :cond_25
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object p2

    .line 664
    move-object v3, p2

    .line 665
    check-cast v3, LB7/i;

    .line 666
    .line 667
    const/4 v8, 0x0

    .line 668
    const/4 v9, 0x0

    .line 669
    const/4 v4, 0x0

    .line 670
    const/4 v5, 0x0

    .line 671
    const/4 v6, 0x0

    .line 672
    const/4 v7, 0x0

    .line 673
    const/16 v10, 0x1f

    .line 674
    .line 675
    invoke-static/range {v3 .. v10}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 676
    .line 677
    .line 678
    move-result-object v1

    .line 679
    invoke-virtual {p1, p2, v1}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result p2

    .line 683
    if-eqz p2, :cond_25

    .line 684
    .line 685
    sget-object p1, LD7/d$d;->a:LD7/d$d;

    .line 686
    .line 687
    invoke-virtual {v2, p1}, LF7/x;->g(LD7/d;)V

    .line 688
    .line 689
    .line 690
    invoke-interface {v0, p0}, LF7/q;->onContainerRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 691
    .line 692
    .line 693
    goto/16 :goto_b

    .line 694
    .line 695
    :cond_26
    instance-of p1, v1, LF7/I$b;

    .line 696
    .line 697
    if-eqz p1, :cond_27

    .line 698
    .line 699
    check-cast v1, LF7/I$b;

    .line 700
    .line 701
    goto :goto_7

    .line 702
    :cond_27
    move-object v1, v6

    .line 703
    :goto_7
    if-eqz v1, :cond_36

    .line 704
    .line 705
    iget-object p1, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 706
    .line 707
    if-nez p1, :cond_28

    .line 708
    .line 709
    goto/16 :goto_b

    .line 710
    .line 711
    :cond_28
    invoke-interface {v0, p1}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    if-nez v1, :cond_29

    .line 716
    .line 717
    goto/16 :goto_b

    .line 718
    .line 719
    :cond_29
    check-cast v1, Ljava/lang/Iterable;

    .line 720
    .line 721
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 722
    .line 723
    .line 724
    move-result-object v1

    .line 725
    :cond_2a
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 726
    .line 727
    .line 728
    move-result v3

    .line 729
    if-eqz v3, :cond_2e

    .line 730
    .line 731
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v3

    .line 735
    check-cast v3, Ljava/lang/Number;

    .line 736
    .line 737
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 738
    .line 739
    .line 740
    move-result v3

    .line 741
    invoke-interface {v0, v3}, LF7/q;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 742
    .line 743
    .line 744
    move-result-object v3

    .line 745
    if-eqz v3, :cond_2a

    .line 746
    .line 747
    sget-object v4, LE7/s;->a:LE7/s;

    .line 748
    .line 749
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 750
    .line 751
    .line 752
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 753
    .line 754
    .line 755
    move-result-object v4

    .line 756
    if-eqz v4, :cond_2b

    .line 757
    .line 758
    invoke-virtual {v4, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 759
    .line 760
    .line 761
    :cond_2b
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 762
    .line 763
    .line 764
    move-result-object v4

    .line 765
    if-eqz v4, :cond_2c

    .line 766
    .line 767
    invoke-virtual {v4, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 768
    .line 769
    .line 770
    :cond_2c
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 771
    .line 772
    .line 773
    move-result-object v4

    .line 774
    if-eqz v4, :cond_2d

    .line 775
    .line 776
    invoke-virtual {v4, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 777
    .line 778
    .line 779
    :cond_2d
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 780
    .line 781
    .line 782
    move-result-object v3

    .line 783
    if-eqz v3, :cond_2a

    .line 784
    .line 785
    const-wide/16 v4, 0x0

    .line 786
    .line 787
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 788
    .line 789
    .line 790
    goto :goto_8

    .line 791
    :cond_2e
    iget-object p2, v2, LF7/x;->d:LE7/r;

    .line 792
    .line 793
    invoke-virtual {p2}, LE7/r;->a()LNj/J0;

    .line 794
    .line 795
    .line 796
    move-result-object p2

    .line 797
    invoke-virtual {v2, p1}, LF7/x;->d(Ljava/lang/String;)V

    .line 798
    .line 799
    .line 800
    invoke-virtual {v2}, LF7/x;->e()V

    .line 801
    .line 802
    .line 803
    new-instance p1, LF7/C;

    .line 804
    .line 805
    invoke-direct {p1, p2, v2, p0, v6}, LF7/C;-><init>(LNj/J0;LF7/x;Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V

    .line 806
    .line 807
    .line 808
    iget-object p0, v2, LF7/x;->a:Lu3/a;

    .line 809
    .line 810
    invoke-static {p0, v6, v6, p1, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 811
    .line 812
    .line 813
    goto :goto_b

    .line 814
    :cond_2f
    instance-of p1, p0, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 815
    .line 816
    if-eqz p1, :cond_30

    .line 817
    .line 818
    check-cast p0, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 819
    .line 820
    move-object v4, p0

    .line 821
    goto :goto_9

    .line 822
    :cond_30
    move-object v4, v6

    .line 823
    :goto_9
    if-eqz v4, :cond_36

    .line 824
    .line 825
    sget-object p0, LF7/I$a;->a:LF7/I$a;

    .line 826
    .line 827
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 828
    .line 829
    .line 830
    move-result p0

    .line 831
    if-eqz p0, :cond_32

    .line 832
    .line 833
    sget-object p0, LB7/g$d;->a:LB7/g$d;

    .line 834
    .line 835
    invoke-virtual {v2, p0}, LF7/x;->h(LB7/g;)V

    .line 836
    .line 837
    .line 838
    sget-object p0, LD7/d$a;->a:LD7/d$a;

    .line 839
    .line 840
    invoke-virtual {v2, p0}, LF7/x;->g(LD7/d;)V

    .line 841
    .line 842
    .line 843
    iget-object p0, v2, LF7/x;->h:LQj/y0;

    .line 844
    .line 845
    :cond_31
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object p1

    .line 849
    move-object v3, p1

    .line 850
    check-cast v3, LB7/i;

    .line 851
    .line 852
    const/4 v8, 0x0

    .line 853
    const/4 v9, 0x1

    .line 854
    const/4 v4, 0x0

    .line 855
    const/4 v5, 0x0

    .line 856
    const/4 v6, 0x0

    .line 857
    const/4 v7, 0x0

    .line 858
    const/16 v10, 0x1f

    .line 859
    .line 860
    invoke-static/range {v3 .. v10}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 861
    .line 862
    .line 863
    move-result-object p2

    .line 864
    invoke-virtual {p0, p1, p2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result p1

    .line 868
    if-eqz p1, :cond_31

    .line 869
    .line 870
    invoke-virtual {v2}, LF7/x;->e()V

    .line 871
    .line 872
    .line 873
    iget-object p0, v2, LF7/x;->d:LE7/r;

    .line 874
    .line 875
    invoke-virtual {p0}, LE7/r;->a()LNj/J0;

    .line 876
    .line 877
    .line 878
    goto :goto_b

    .line 879
    :cond_32
    instance-of p0, v1, LF7/I$b;

    .line 880
    .line 881
    if-eqz p0, :cond_33

    .line 882
    .line 883
    check-cast v1, LF7/I$b;

    .line 884
    .line 885
    goto :goto_a

    .line 886
    :cond_33
    move-object v1, v6

    .line 887
    :goto_a
    if-eqz v1, :cond_36

    .line 888
    .line 889
    iget-object v3, v1, LF7/I$b;->a:Ljava/lang/String;

    .line 890
    .line 891
    if-nez v3, :cond_34

    .line 892
    .line 893
    goto :goto_b

    .line 894
    :cond_34
    iget-object p0, v2, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 895
    .line 896
    invoke-interface {p0, v3}, LF7/q;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 897
    .line 898
    .line 899
    move-result-object v1

    .line 900
    if-nez v1, :cond_35

    .line 901
    .line 902
    goto :goto_b

    .line 903
    :cond_35
    new-instance v0, LF7/B;

    .line 904
    .line 905
    const/4 v5, 0x0

    .line 906
    invoke-direct/range {v0 .. v5}, LF7/B;-><init>(Ljava/util/Set;LF7/x;Ljava/lang/String;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V

    .line 907
    .line 908
    .line 909
    iget-object p0, v2, LF7/x;->a:Lu3/a;

    .line 910
    .line 911
    invoke-static {p0, v6, v6, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 912
    .line 913
    .line 914
    :cond_36
    :goto_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 915
    .line 916
    return-object p0

    .line 917
    :pswitch_data_0
    .packed-switch 0x25
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
