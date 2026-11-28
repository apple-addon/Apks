.class public final Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final toSuspendResult(Lru/rustore/sdk/core/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;

    .line 7
    .line 8
    iget v1, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->X:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->X:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->A:Ljava/lang/Object;

    .line 26
    .line 27
    iget v1, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->X:I

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    if-ne v1, v2, :cond_1

    .line 33
    .line 34
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_9

    .line 38
    .line 39
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0

    .line 47
    :cond_2
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object v1, Lׅ/cp;->B:Lׅ/bp;

    .line 55
    .line 56
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lׅ/cp;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    if-eqz p1, :cond_5

    .line 64
    .line 65
    instance-of v3, p1, Lׅ/b10;

    .line 66
    .line 67
    if-eqz v3, :cond_3

    .line 68
    .line 69
    move-object v3, p1

    .line 70
    check-cast v3, Lׅ/b10;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    move-object v3, v1

    .line 74
    :goto_1
    if-eqz v3, :cond_4

    .line 75
    .line 76
    invoke-virtual {v3}, Lׅ/b10;->X()Ljava/util/concurrent/Executor;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-nez v3, :cond_6

    .line 81
    .line 82
    :cond_4
    new-instance v3, Lׅ/xu;

    .line 83
    .line 84
    invoke-direct {v3, p1}, Lׅ/xu;-><init>(Lׅ/cp;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move-object v3, v1

    .line 89
    :cond_6
    :goto_2
    iput-object v3, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->B:Ljava/util/concurrent/Executor;

    .line 90
    .line 91
    iput v2, v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$1;->X:I

    .line 92
    .line 93
    new-instance p1, Lׅ/jj;

    .line 94
    .line 95
    invoke-static {v0}, Lkotlin/text/CharsKt;->Х(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-direct {p1, v0}, Lׅ/jj;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Lׅ/jj;->у()Lׅ/cv;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-nez v0, :cond_7

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_7
    sget-object v4, Lׅ/jj;->H:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 110
    .line 111
    invoke-virtual {v4, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    instance-of v4, v4, Lׅ/tw0;

    .line 116
    .line 117
    if-nez v4, :cond_8

    .line 118
    .line 119
    invoke-interface {v0}, Lׅ/cv;->dispose()V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lׅ/jj;->Р:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 123
    .line 124
    sget-object v4, Lׅ/pw0;->B:Lׅ/pw0;

    .line 125
    .line 126
    invoke-virtual {v0, p1, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_8
    :goto_3
    if-nez v3, :cond_9

    .line 130
    .line 131
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$1;

    .line 132
    .line 133
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$1;-><init>(Lׅ/jj;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lru/rustore/sdk/core/tasks/Task;->addOnSuccessListener(Lru/rustore/sdk/core/tasks/OnSuccessListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 137
    .line 138
    .line 139
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$2;

    .line 140
    .line 141
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$2;-><init>(Lׅ/jj;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v0}, Lru/rustore/sdk/core/tasks/Task;->addOnFailureListener(Lru/rustore/sdk/core/tasks/OnFailureListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_9
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$3;

    .line 149
    .line 150
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$3;-><init>(Lׅ/jj;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, v3, v0}, Lru/rustore/sdk/core/tasks/Task;->addOnSuccessListener(Ljava/util/concurrent/Executor;Lru/rustore/sdk/core/tasks/OnSuccessListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 154
    .line 155
    .line 156
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$4;

    .line 157
    .line 158
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$4;-><init>(Lׅ/jj;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v3, v0}, Lru/rustore/sdk/core/tasks/Task;->addOnFailureListener(Ljava/util/concurrent/Executor;Lru/rustore/sdk/core/tasks/OnFailureListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 162
    .line 163
    .line 164
    :goto_4
    new-instance v0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$5;

    .line 165
    .line 166
    invoke-direct {v0, p0}, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$5;-><init>(Lru/rustore/sdk/core/tasks/Task;)V

    .line 167
    .line 168
    .line 169
    new-instance p0, Lׅ/gj;

    .line 170
    .line 171
    invoke-direct {p0, v0}, Lׅ/gj;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 172
    .line 173
    .line 174
    sget-object v0, Lׅ/jj;->H:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 175
    .line 176
    :goto_5
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    instance-of v4, v3, Lׅ/g2;

    .line 181
    .line 182
    if-eqz v4, :cond_c

    .line 183
    .line 184
    :cond_a
    invoke-virtual {v0, p1, v3, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    if-eqz v4, :cond_b

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_b
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    if-eq v4, v3, :cond_a

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_c
    instance-of v4, v3, Lׅ/gj;

    .line 199
    .line 200
    if-nez v4, :cond_22

    .line 201
    .line 202
    instance-of v4, v3, Lׅ/xm;

    .line 203
    .line 204
    if-eqz v4, :cond_e

    .line 205
    .line 206
    move-object v0, v3

    .line 207
    check-cast v0, Lׅ/xm;

    .line 208
    .line 209
    sget-object v4, Lׅ/xm;->B:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 210
    .line 211
    const/4 v5, 0x0

    .line 212
    invoke-virtual {v4, v0, v5, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    if-eqz v4, :cond_d

    .line 217
    .line 218
    instance-of v1, v3, Lׅ/kj;

    .line 219
    .line 220
    if-eqz v1, :cond_15

    .line 221
    .line 222
    iget-object v0, v0, Lׅ/xm;->В:Ljava/lang/Throwable;

    .line 223
    .line 224
    invoke-virtual {p1, p0, v0}, Lׅ/jj;->X(Lׅ/gj;Ljava/lang/Throwable;)V

    .line 225
    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_d
    invoke-static {p0, v3}, Lׅ/jj;->K(Lׅ/gj;Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    throw v1

    .line 232
    :cond_e
    instance-of v4, v3, Lׅ/wm;

    .line 233
    .line 234
    if-eqz v4, :cond_13

    .line 235
    .line 236
    move-object v4, v3

    .line 237
    check-cast v4, Lׅ/wm;

    .line 238
    .line 239
    iget-object v5, v4, Lׅ/wm;->B:Lׅ/gj;

    .line 240
    .line 241
    if-nez v5, :cond_12

    .line 242
    .line 243
    iget-object v5, v4, Lׅ/wm;->х:Ljava/lang/Throwable;

    .line 244
    .line 245
    if-eqz v5, :cond_f

    .line 246
    .line 247
    invoke-virtual {p1, p0, v5}, Lׅ/jj;->X(Lׅ/gj;Ljava/lang/Throwable;)V

    .line 248
    .line 249
    .line 250
    goto :goto_6

    .line 251
    :cond_f
    const/16 v5, 0x1d

    .line 252
    .line 253
    invoke-static {v4, p0, v1, v5}, Lׅ/wm;->В(Lׅ/wm;Lׅ/gj;Ljava/util/concurrent/CancellationException;I)Lׅ/wm;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    :cond_10
    invoke-virtual {v0, p1, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    if-eqz v5, :cond_11

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_11
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v5

    .line 268
    if-eq v5, v3, :cond_10

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_12
    invoke-static {p0, v3}, Lׅ/jj;->K(Lׅ/gj;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    throw v1

    .line 275
    :cond_13
    new-instance v4, Lׅ/wm;

    .line 276
    .line 277
    const/16 v5, 0x1c

    .line 278
    .line 279
    invoke-direct {v4, v3, p0, v1, v5}, Lׅ/wm;-><init>(Ljava/lang/Object;Lׅ/gj;Ljava/util/concurrent/CancellationException;I)V

    .line 280
    .line 281
    .line 282
    :cond_14
    invoke-virtual {v0, p1, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    if-eqz v5, :cond_21

    .line 287
    .line 288
    :cond_15
    :goto_6
    invoke-virtual {p1}, Lׅ/jj;->К()Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    sget-object v6, Lׅ/jj;->K:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 293
    .line 294
    :cond_16
    invoke-virtual {v6, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    .line 295
    .line 296
    .line 297
    move-result p0

    .line 298
    shr-int/lit8 v0, p0, 0x1d

    .line 299
    .line 300
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 301
    .line 302
    if-eqz v0, :cond_1d

    .line 303
    .line 304
    const/4 p0, 0x2

    .line 305
    if-ne v0, p0, :cond_1c

    .line 306
    .line 307
    if-eqz v5, :cond_17

    .line 308
    .line 309
    invoke-virtual {p1}, Lׅ/jj;->Н()V

    .line 310
    .line 311
    .line 312
    :cond_17
    sget-object v0, Lׅ/jj;->H:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 313
    .line 314
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    instance-of v3, v0, Lׅ/xm;

    .line 319
    .line 320
    if-nez v3, :cond_1b

    .line 321
    .line 322
    iget v3, p1, Lׅ/wu;->X:I

    .line 323
    .line 324
    if-eq v3, v2, :cond_18

    .line 325
    .line 326
    if-ne v3, p0, :cond_1a

    .line 327
    .line 328
    :cond_18
    iget-object p0, p1, Lׅ/jj;->y:Lkotlin/coroutines/CoroutineContext;

    .line 329
    .line 330
    sget-object v2, Lׅ/ta0;->B:Lׅ/ta0;

    .line 331
    .line 332
    invoke-interface {p0, v2}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    check-cast p0, Lׅ/hh0;

    .line 337
    .line 338
    if-eqz p0, :cond_1a

    .line 339
    .line 340
    invoke-interface {p0}, Lׅ/hh0;->В()Z

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    if-eqz v2, :cond_19

    .line 345
    .line 346
    goto :goto_7

    .line 347
    :cond_19
    check-cast p0, Lׅ/qh0;

    .line 348
    .line 349
    invoke-virtual {p0}, Lׅ/qh0;->К()Ljava/util/concurrent/CancellationException;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    invoke-virtual {p1, v0, p0}, Lׅ/jj;->В(Ljava/lang/Object;Ljava/util/concurrent/CancellationException;)V

    .line 354
    .line 355
    .line 356
    throw p0

    .line 357
    :cond_1a
    :goto_7
    invoke-virtual {p1, v0}, Lׅ/jj;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object p0

    .line 361
    move-object p1, p0

    .line 362
    goto :goto_8

    .line 363
    :cond_1b
    check-cast v0, Lׅ/xm;

    .line 364
    .line 365
    iget-object p0, v0, Lׅ/xm;->В:Ljava/lang/Throwable;

    .line 366
    .line 367
    throw p0

    .line 368
    :cond_1c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 369
    .line 370
    const-string p1, "Already suspended"

    .line 371
    .line 372
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :cond_1d
    const v0, 0x1fffffff

    .line 377
    .line 378
    .line 379
    and-int/2addr v0, p0

    .line 380
    const/high16 v3, 0x20000000

    .line 381
    .line 382
    add-int/2addr v3, v0

    .line 383
    invoke-virtual {v6, p1, p0, v3}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 384
    .line 385
    .line 386
    move-result p0

    .line 387
    if-eqz p0, :cond_16

    .line 388
    .line 389
    sget-object p0, Lׅ/jj;->Р:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 390
    .line 391
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object p0

    .line 395
    check-cast p0, Lׅ/cv;

    .line 396
    .line 397
    if-nez p0, :cond_1e

    .line 398
    .line 399
    invoke-virtual {p1}, Lׅ/jj;->у()Lׅ/cv;

    .line 400
    .line 401
    .line 402
    :cond_1e
    if-eqz v5, :cond_1f

    .line 403
    .line 404
    invoke-virtual {p1}, Lׅ/jj;->Н()V

    .line 405
    .line 406
    .line 407
    :cond_1f
    move-object p1, v1

    .line 408
    :goto_8
    if-ne p1, v1, :cond_20

    .line 409
    .line 410
    return-object v1

    .line 411
    :cond_20
    :goto_9
    check-cast p1, Lkotlin/Result;

    .line 412
    .line 413
    invoke-virtual {p1}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object p0

    .line 417
    return-object p0

    .line 418
    :cond_21
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    if-eq v5, v3, :cond_14

    .line 423
    .line 424
    goto/16 :goto_5

    .line 425
    .line 426
    :cond_22
    invoke-static {p0, v3}, Lׅ/jj;->K(Lׅ/gj;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    throw v1
.end method
