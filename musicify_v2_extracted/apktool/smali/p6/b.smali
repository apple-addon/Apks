.class public final Lp6/b;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P::",
        "Lp6/c;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$s;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/f;

.field public b:Lui/f;

.field public c:Lui/d;

.field public d:I

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Lcom/google/android/gms/internal/cast/B0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/cast/B0;"
        }
    .end annotation
.end field

.field public final g:Lp6/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lcom/airbnb/epoxy/f;Ljava/util/List;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 2
    iput-object p1, p0, Lp6/b;->a:Lcom/airbnb/epoxy/f;

    .line 3
    sget-object p1, Lui/f;->d:Lui/f;

    .line 4
    iput-object p1, p0, Lp6/b;->b:Lui/f;

    .line 5
    iput-object p1, p0, Lp6/b;->c:Lui/d;

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Lp6/b;->d:I

    .line 7
    check-cast p2, Ljava/lang/Iterable;

    const/16 p1, 0xa

    .line 8
    invoke-static {p2, p1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result p1

    invoke-static {p1}, Lbi/G;->n(I)I

    move-result p1

    const/16 v0, 0x10

    if-ge p1, v0, :cond_0

    move p1, v0

    .line 9
    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0, p1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 10
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    .line 11
    move-object v1, p2

    check-cast v1, Lp6/a;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 14
    :cond_1
    iput-object v0, p0, Lp6/b;->e:Ljava/util/LinkedHashMap;

    .line 15
    new-instance p1, Lcom/google/android/gms/internal/cast/B0;

    invoke-direct {p1}, Lcom/google/android/gms/internal/cast/B0;-><init>()V

    iput-object p1, p0, Lp6/b;->f:Lcom/google/android/gms/internal/cast/B0;

    .line 16
    new-instance p1, Lp6/d;

    iget-object p2, p0, Lp6/b;->a:Lcom/airbnb/epoxy/f;

    invoke-direct {p1, p2}, Lp6/d;-><init>(Lcom/airbnb/epoxy/f;)V

    iput-object p1, p0, Lp6/b;->g:Lp6/d;

    .line 17
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "maxItemsToPreload must be greater than 0. Was 0"

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 12

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/16 v0, 0x4b

    .line 16
    .line 17
    if-le p2, v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-le p2, v0, :cond_2

    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 p3, 0x0

    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    move p2, p3

    .line 40
    :goto_0
    iput p2, p0, Lp6/b;->d:I

    .line 41
    .line 42
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string p2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"

    .line 47
    .line 48
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const/4 v0, -0x1

    .line 62
    if-eq p2, v0, :cond_19

    .line 63
    .line 64
    iget v1, p0, Lp6/b;->d:I

    .line 65
    .line 66
    if-lt p2, v1, :cond_4

    .line 67
    .line 68
    goto/16 :goto_c

    .line 69
    .line 70
    :cond_4
    if-eq p1, v0, :cond_19

    .line 71
    .line 72
    if-lt p1, v1, :cond_5

    .line 73
    .line 74
    goto/16 :goto_c

    .line 75
    .line 76
    :cond_5
    new-instance v1, Lui/f;

    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    invoke-direct {v1, p2, p1, v2}, Lui/d;-><init>(III)V

    .line 80
    .line 81
    .line 82
    iget-object v3, p0, Lp6/b;->b:Lui/f;

    .line 83
    .line 84
    invoke-virtual {v1, v3}, Lui/f;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_6

    .line 89
    .line 90
    :goto_1
    return-void

    .line 91
    :cond_6
    iget-object v3, p0, Lp6/b;->b:Lui/f;

    .line 92
    .line 93
    iget v4, v3, Lui/d;->a:I

    .line 94
    .line 95
    if-gt p2, v4, :cond_8

    .line 96
    .line 97
    iget v4, v1, Lui/d;->b:I

    .line 98
    .line 99
    iget v3, v3, Lui/d;->b:I

    .line 100
    .line 101
    if-le v4, v3, :cond_7

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_7
    move v3, p3

    .line 105
    goto :goto_3

    .line 106
    :cond_8
    :goto_2
    move v3, v2

    .line 107
    :goto_3
    if-eqz v3, :cond_9

    .line 108
    .line 109
    add-int/2addr p1, v2

    .line 110
    goto :goto_4

    .line 111
    :cond_9
    add-int/lit8 p1, p2, -0x1

    .line 112
    .line 113
    :goto_4
    if-eqz v3, :cond_a

    .line 114
    .line 115
    move p2, v0

    .line 116
    goto :goto_5

    .line 117
    :cond_a
    move p2, v2

    .line 118
    :goto_5
    add-int/2addr p2, p1

    .line 119
    iget v4, p0, Lp6/b;->d:I

    .line 120
    .line 121
    sub-int/2addr v4, v2

    .line 122
    invoke-static {p1, p3}, Ljava/lang/Math;->max(II)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    invoke-static {v4, p1}, Ljava/lang/Math;->min(II)I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    iget v4, p0, Lp6/b;->d:I

    .line 131
    .line 132
    sub-int/2addr v4, v2

    .line 133
    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    invoke-static {v4, p2}, Ljava/lang/Math;->min(II)I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    if-eqz v3, :cond_b

    .line 142
    .line 143
    move v0, v2

    .line 144
    :cond_b
    new-instance p3, Lui/d;

    .line 145
    .line 146
    invoke-direct {p3, p1, p2, v0}, Lui/d;-><init>(III)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lp6/b;->c:Lui/d;

    .line 150
    .line 151
    invoke-static {p3, p1}, Lbi/v;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    :cond_c
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    if-eqz p2, :cond_18

    .line 164
    .line 165
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Ljava/lang/Number;

    .line 170
    .line 171
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    iget-object v0, p0, Lp6/b;->a:Lcom/airbnb/epoxy/f;

    .line 176
    .line 177
    const-string v2, "<this>"

    .line 178
    .line 179
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, p2}, Lcom/airbnb/epoxy/f;->y(I)Lcom/airbnb/epoxy/w;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const/4 v3, 0x0

    .line 187
    if-eqz v0, :cond_d

    .line 188
    .line 189
    goto :goto_7

    .line 190
    :cond_d
    move-object v0, v3

    .line 191
    :goto_7
    if-nez v0, :cond_e

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_e
    iget-object v4, p0, Lp6/b;->e:Ljava/util/LinkedHashMap;

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    instance-of v5, v4, Lp6/a;

    .line 205
    .line 206
    if-eqz v5, :cond_f

    .line 207
    .line 208
    check-cast v4, Lp6/a;

    .line 209
    .line 210
    goto :goto_8

    .line 211
    :cond_f
    move-object v4, v3

    .line 212
    :goto_8
    if-nez v4, :cond_10

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_10
    iget-object v5, p0, Lp6/b;->g:Lp6/d;

    .line 216
    .line 217
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v5, v4, v0, p2}, Lp6/d;->a(Lp6/a;Lcom/airbnb/epoxy/w;I)Lp6/d$a;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    iget-object v6, v5, Lp6/d;->b:Ljava/util/LinkedHashMap;

    .line 225
    .line 226
    invoke-virtual {v6, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    if-nez v7, :cond_15

    .line 231
    .line 232
    iget-object v7, v5, Lp6/d;->a:Lcom/airbnb/epoxy/f;

    .line 233
    .line 234
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7}, Lcom/airbnb/epoxy/f;->w()Lcom/airbnb/epoxy/h;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    const-string v7, "adapter.boundViewHoldersInternal()"

    .line 242
    .line 243
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    new-instance v7, Lcom/airbnb/epoxy/h$a;

    .line 247
    .line 248
    invoke-direct {v7, v2}, Lcom/airbnb/epoxy/h$a;-><init>(Lcom/airbnb/epoxy/h;)V

    .line 249
    .line 250
    .line 251
    :cond_11
    invoke-virtual {v7}, Lcom/airbnb/epoxy/h$a;->hasNext()Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_12

    .line 256
    .line 257
    invoke-virtual {v7}, Lcom/airbnb/epoxy/h$a;->next()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    move-object v8, v2

    .line 262
    check-cast v8, Lcom/airbnb/epoxy/J;

    .line 263
    .line 264
    invoke-virtual {v8}, Lcom/airbnb/epoxy/J;->s()V

    .line 265
    .line 266
    .line 267
    iget-object v9, v8, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 268
    .line 269
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    if-ne v10, v11, :cond_11

    .line 278
    .line 279
    sget-object v10, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 280
    .line 281
    iget-object v10, v8, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 282
    .line 283
    invoke-virtual {v10}, Landroid/view/View;->isAttachedToWindow()Z

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    if-eqz v11, :cond_11

    .line 288
    .line 289
    invoke-virtual {v10}, Landroid/view/View;->isLaidOut()Z

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    if-eqz v10, :cond_11

    .line 294
    .line 295
    invoke-virtual {v8}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    invoke-virtual {v5, v4, v9, v8}, Lp6/d;->a(Lp6/a;Lcom/airbnb/epoxy/w;I)Lp6/d$a;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    invoke-virtual {v8, p2}, Lp6/d$a;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v8

    .line 307
    if-eqz v8, :cond_11

    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_12
    move-object v2, v3

    .line 311
    :goto_9
    check-cast v2, Lcom/airbnb/epoxy/J;

    .line 312
    .line 313
    if-eqz v2, :cond_14

    .line 314
    .line 315
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 316
    .line 317
    if-nez v0, :cond_13

    .line 318
    .line 319
    goto :goto_a

    .line 320
    :cond_13
    invoke-virtual {v2}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    const-string p1, "objectToBind()"

    .line 325
    .line 326
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    throw v3

    .line 330
    :cond_14
    :goto_a
    invoke-interface {v6, p2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-object v7, v3

    .line 334
    :cond_15
    instance-of p2, v7, Ljava/util/List;

    .line 335
    .line 336
    if-eqz p2, :cond_16

    .line 337
    .line 338
    move-object v3, v7

    .line 339
    check-cast v3, Ljava/util/List;

    .line 340
    .line 341
    :cond_16
    if-nez v3, :cond_17

    .line 342
    .line 343
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 344
    .line 345
    :cond_17
    check-cast v3, Ljava/lang/Iterable;

    .line 346
    .line 347
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 348
    .line 349
    .line 350
    move-result-object p2

    .line 351
    :goto_b
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_c

    .line 356
    .line 357
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    check-cast v0, Lp6/e;

    .line 362
    .line 363
    iget-object v0, p0, Lp6/b;->f:Lcom/google/android/gms/internal/cast/B0;

    .line 364
    .line 365
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/B0;->a:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v0, Ljava/util/ArrayDeque;

    .line 368
    .line 369
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    check-cast v2, Lp6/c;

    .line 374
    .line 375
    invoke-virtual {v0, v2}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    invoke-interface {v2}, Lp6/c;->clear()V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v4}, Lp6/a;->a()V

    .line 382
    .line 383
    .line 384
    goto :goto_b

    .line 385
    :cond_18
    iput-object v1, p0, Lp6/b;->b:Lui/f;

    .line 386
    .line 387
    iput-object p3, p0, Lp6/b;->c:Lui/d;

    .line 388
    .line 389
    return-void

    .line 390
    :cond_19
    :goto_c
    sget-object p1, Lui/f;->d:Lui/f;

    .line 391
    .line 392
    iput-object p1, p0, Lp6/b;->b:Lui/f;

    .line 393
    .line 394
    iput-object p1, p0, Lp6/b;->c:Lui/d;

    .line 395
    .line 396
    return-void
.end method
