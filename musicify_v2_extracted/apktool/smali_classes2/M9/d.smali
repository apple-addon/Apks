.class public final LM9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO4/w$b;


# instance fields
.field public final a:Landroidx/fragment/app/t;

.field public final b:LS4/a;

.field public final c:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LH2/c;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/apple/android/music/common/views/j0;

.field public e:Landroid/animation/ObjectAnimator;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;LS4/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM9/d;->a:Landroidx/fragment/app/t;

    .line 5
    .line 6
    iput-object p2, p0, LM9/d;->b:LS4/a;

    .line 7
    .line 8
    iget-object p1, p2, LS4/a;->b:LH2/c;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    iput-object p2, p0, LM9/d;->c:Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(LO4/w;LO4/G;Landroid/os/Bundle;)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "controller"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "destination"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    instance-of v2, p2, LO4/j;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v2, p0, LM9/d;->c:Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, LH2/c;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v4, v3

    .line 31
    :goto_0
    if-eqz v2, :cond_2

    .line 32
    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1, p0}, LO4/w;->h(LO4/w$b;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object p1, p0, LM9/d;->a:Landroidx/fragment/app/t;

    .line 40
    .line 41
    iget-object v2, p2, LO4/G;->d:Ljava/lang/CharSequence;

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    move-object p3, v3

    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    const-string v5, "\\{(.+?)\\}"

    .line 49
    .line 50
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v5, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    new-instance v6, Ljava/lang/StringBuffer;

    .line 59
    .line 60
    invoke-direct {v6}, Ljava/lang/StringBuffer;-><init>()V

    .line 61
    .line 62
    .line 63
    if-eqz p3, :cond_4

    .line 64
    .line 65
    invoke-static {p3}, Lk5/b;->e(Landroid/os/Bundle;)Lci/c;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    sget-object v7, Lbi/y;->a:Lbi/y;

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-eqz v8, :cond_8

    .line 77
    .line 78
    invoke-virtual {v5, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    if-eqz v8, :cond_7

    .line 83
    .line 84
    invoke-interface {v7, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_7

    .line 89
    .line 90
    const-string v9, ""

    .line 91
    .line 92
    invoke-virtual {v5, v6, v9}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, LO4/G;->g()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    check-cast v9, LO4/r;

    .line 104
    .line 105
    if-eqz v9, :cond_5

    .line 106
    .line 107
    iget-object v9, v9, LO4/r;->a:LO4/N;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    move-object v9, v3

    .line 111
    :goto_2
    sget-object v10, LO4/N;->c:LO4/N$a;

    .line 112
    .line 113
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    if-eqz v11, :cond_6

    .line 118
    .line 119
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v10, v8, p3}, LO4/N$a;->a(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    check-cast v8, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    invoke-virtual {p1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    goto :goto_3

    .line 137
    :cond_6
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v9, v8, p3}, LO4/N;->a(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    :goto_3
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    const-string p1, "Could not find \""

    .line 161
    .line 162
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string p1, "\" in "

    .line 169
    .line 170
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string p1, " to fill label \""

    .line 177
    .line 178
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const/16 p1, 0x22

    .line 185
    .line 186
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p1

    .line 203
    :cond_8
    invoke-virtual {v5, v6}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    :goto_4
    if-eqz p3, :cond_a

    .line 211
    .line 212
    new-instance v2, LM9/a;

    .line 213
    .line 214
    invoke-direct {v2, p1}, LM9/a;-><init>(Le/i;)V

    .line 215
    .line 216
    .line 217
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 218
    .line 219
    const-class v5, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 220
    .line 221
    invoke-virtual {v2, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    new-instance v5, LM9/b;

    .line 226
    .line 227
    invoke-direct {v5, p1}, LM9/b;-><init>(Le/i;)V

    .line 228
    .line 229
    .line 230
    new-instance v5, LM9/c;

    .line 231
    .line 232
    invoke-direct {v5, p1}, LM9/c;-><init>(Le/i;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 240
    .line 241
    .line 242
    move-result-object v6

    .line 243
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    const-string v8, "factory"

    .line 248
    .line 249
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    new-instance v8, Lu3/d;

    .line 253
    .line 254
    invoke-direct {v8, v5, v6, v7}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    if-eqz v5, :cond_9

    .line 262
    .line 263
    const-string v6, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 264
    .line 265
    invoke-virtual {v6, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    invoke-virtual {v8, v5, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    check-cast v2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 274
    .line 275
    invoke-virtual {v2}, Lcom/apple/android/music/common/MainActivityViewModel;->getActionBarTitle()Landroidx/lifecycle/MutableLiveData;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p3

    .line 283
    invoke-static {v2, p3}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 288
    .line 289
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 290
    .line 291
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    throw p0

    .line 295
    :cond_a
    :goto_5
    iget-object p3, p0, LM9/d;->b:LS4/a;

    .line 296
    .line 297
    sget v2, LO4/G;->f:I

    .line 298
    .line 299
    invoke-static {p2}, LO4/G$a;->b(LO4/G;)LFj/i;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    invoke-interface {v2}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    :cond_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_d

    .line 312
    .line 313
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    check-cast v5, LO4/G;

    .line 318
    .line 319
    iget-object v6, v5, LO4/G;->b:LR4/o;

    .line 320
    .line 321
    iget v6, v6, LR4/o;->e:I

    .line 322
    .line 323
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    iget-object v7, p3, LS4/a;->a:Ljava/util/HashSet;

    .line 328
    .line 329
    invoke-virtual {v7, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    if-ne v6, v1, :cond_b

    .line 334
    .line 335
    instance-of v6, v5, LO4/H;

    .line 336
    .line 337
    if-eqz v6, :cond_c

    .line 338
    .line 339
    iget-object v6, p2, LO4/G;->b:LR4/o;

    .line 340
    .line 341
    iget v6, v6, LR4/o;->e:I

    .line 342
    .line 343
    sget v7, LO4/H;->h:I

    .line 344
    .line 345
    check-cast v5, LO4/H;

    .line 346
    .line 347
    invoke-static {v5}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    iget-object v5, v5, LO4/G;->b:LR4/o;

    .line 352
    .line 353
    iget v5, v5, LR4/o;->e:I

    .line 354
    .line 355
    if-ne v6, v5, :cond_b

    .line 356
    .line 357
    :cond_c
    move p2, v1

    .line 358
    goto :goto_6

    .line 359
    :cond_d
    move p2, v0

    .line 360
    :goto_6
    if-nez v4, :cond_e

    .line 361
    .line 362
    if-eqz p2, :cond_e

    .line 363
    .line 364
    invoke-virtual {p0, v3, v0}, LM9/d;->b(Lm/b;I)V

    .line 365
    .line 366
    .line 367
    return-void

    .line 368
    :cond_e
    if-eqz v4, :cond_f

    .line 369
    .line 370
    if-eqz p2, :cond_f

    .line 371
    .line 372
    move p2, v1

    .line 373
    goto :goto_7

    .line 374
    :cond_f
    move p2, v0

    .line 375
    :goto_7
    iget-object p3, p0, LM9/d;->d:Lcom/apple/android/music/common/views/j0;

    .line 376
    .line 377
    if-eqz p3, :cond_10

    .line 378
    .line 379
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 380
    .line 381
    new-instance v2, Lkotlin/Pair;

    .line 382
    .line 383
    invoke-direct {v2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    goto :goto_8

    .line 387
    :cond_10
    new-instance p3, Lcom/apple/android/music/common/views/j0;

    .line 388
    .line 389
    invoke-direct {p3, p1}, Lcom/apple/android/music/common/views/j0;-><init>(Landroid/content/Context;)V

    .line 390
    .line 391
    .line 392
    iput-object p3, p0, LM9/d;->d:Lcom/apple/android/music/common/views/j0;

    .line 393
    .line 394
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 395
    .line 396
    new-instance v2, Lkotlin/Pair;

    .line 397
    .line 398
    invoke-direct {v2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    :goto_8
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object p1

    .line 405
    check-cast p1, Lm/b;

    .line 406
    .line 407
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object p3

    .line 411
    check-cast p3, Ljava/lang/Boolean;

    .line 412
    .line 413
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 414
    .line 415
    .line 416
    move-result p3

    .line 417
    if-eqz p2, :cond_11

    .line 418
    .line 419
    const v2, 0x7f140774

    .line 420
    .line 421
    .line 422
    goto :goto_9

    .line 423
    :cond_11
    const v2, 0x7f140773

    .line 424
    .line 425
    .line 426
    :goto_9
    invoke-virtual {p0, p1, v2}, LM9/d;->b(Lm/b;I)V

    .line 427
    .line 428
    .line 429
    if-eqz p2, :cond_12

    .line 430
    .line 431
    const/4 p2, 0x0

    .line 432
    goto :goto_a

    .line 433
    :cond_12
    const/high16 p2, 0x3f800000    # 1.0f

    .line 434
    .line 435
    :goto_a
    if-eqz p3, :cond_14

    .line 436
    .line 437
    iget p3, p1, Lm/b;->i:F

    .line 438
    .line 439
    iget-object v2, p0, LM9/d;->e:Landroid/animation/ObjectAnimator;

    .line 440
    .line 441
    if-eqz v2, :cond_13

    .line 442
    .line 443
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 444
    .line 445
    .line 446
    :cond_13
    const-string v2, "progress"

    .line 447
    .line 448
    const/4 v3, 0x2

    .line 449
    new-array v3, v3, [F

    .line 450
    .line 451
    aput p3, v3, v0

    .line 452
    .line 453
    aput p2, v3, v1

    .line 454
    .line 455
    invoke-static {p1, v2, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 456
    .line 457
    .line 458
    move-result-object p1

    .line 459
    iput-object p1, p0, LM9/d;->e:Landroid/animation/ObjectAnimator;

    .line 460
    .line 461
    const-string p0, "null cannot be cast to non-null type android.animation.ObjectAnimator"

    .line 462
    .line 463
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 467
    .line 468
    .line 469
    return-void

    .line 470
    :cond_14
    invoke-virtual {p1, p2}, Lm/b;->setProgress(F)V

    .line 471
    .line 472
    .line 473
    return-void
.end method

.method public final b(Lm/b;I)V
    .locals 4

    .line 1
    iget-object p0, p0, LM9/d;->a:Landroidx/fragment/app/t;

    .line 2
    .line 3
    instance-of v0, p0, Lk/d;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, Lk/d;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v1

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v0, v1

    .line 20
    :goto_1
    const-string v2, "Activity "

    .line 21
    .line 22
    if-eqz v0, :cond_6

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    const/4 v3, 0x0

    .line 29
    :goto_2
    invoke-virtual {v0, v3}, Lk/a;->m(Z)V

    .line 30
    .line 31
    .line 32
    if-eqz p0, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lk/h;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v1, Lk/h$b;

    .line 44
    .line 45
    invoke-direct {v1, v0}, Lk/h$b;-><init>(Lk/h;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    if-eqz v1, :cond_5

    .line 49
    .line 50
    iget-object p0, v1, Lk/h$b;->a:Lk/h;

    .line 51
    .line 52
    invoke-virtual {p0}, Lk/h;->G()V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lk/h;->L:Lk/a;

    .line 56
    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lk/a;->s(Lm/b;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p2}, Lk/a;->q(I)V

    .line 63
    .line 64
    .line 65
    :cond_4
    return-void

    .line 66
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p0, " does not have an DrawerToggleDelegate set"

    .line 75
    .line 76
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p0, " does not have an ActionBar set via setSupportActionBar()"

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1
.end method
