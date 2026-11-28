.class public final LK9/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK9/j$a;
    }
.end annotation


# instance fields
.field public final a:LEe/f;

.field public final b:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "LK9/j$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(LEe/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK9/j;->a:LEe/f;

    .line 5
    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    new-instance p1, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LK9/j;->d:Ljava/util/HashMap;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LK9/j;->d:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b()LK9/i;
    .locals 14

    .line 1
    new-instance v0, LK9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK9/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "<get-entries>(...)"

    .line 14
    .line 15
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v2, Ljava/lang/Iterable;

    .line 19
    .line 20
    new-instance v3, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v5, -0x1

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    move-object v6, v4

    .line 41
    check-cast v6, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, LK9/j$a;

    .line 48
    .line 49
    iget v6, v6, LK9/j$a;->c:I

    .line 50
    .line 51
    if-eq v6, v5, :cond_0

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v2, 0xa

    .line 58
    .line 59
    invoke-static {v3, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static {v2}, Lbi/G;->n(I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/16 v4, 0x10

    .line 68
    .line 69
    if-ge v2, v4, :cond_2

    .line 70
    .line 71
    move v2, v4

    .line 72
    :cond_2
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_3

    .line 86
    .line 87
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Ljava/util/Map$Entry;

    .line 92
    .line 93
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, LK9/j$a;

    .line 102
    .line 103
    iget v3, v3, LK9/j$a;->c:I

    .line 104
    .line 105
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    new-instance v7, Lkotlin/Pair;

    .line 110
    .line 111
    invoke-direct {v7, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-interface {v4, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    iget-object v2, p0, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 133
    .line 134
    .line 135
    invoke-interface {v4}, Ljava/util/Map;->size()I

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    const-string v3, "<get-values>(...)"

    .line 143
    .line 144
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    check-cast v2, Ljava/lang/Iterable;

    .line 148
    .line 149
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_a

    .line 158
    .line 159
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_4

    .line 177
    .line 178
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    check-cast v6, Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v4, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    check-cast v7, Ljava/lang/Integer;

    .line 189
    .line 190
    if-eqz v7, :cond_5

    .line 191
    .line 192
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    goto :goto_3

    .line 197
    :cond_5
    move v7, v5

    .line 198
    :goto_3
    const-string v8, "id"

    .line 199
    .line 200
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iget-object v8, v0, LK9/c;->a:Ljava/io/Serializable;

    .line 204
    .line 205
    check-cast v8, Ljava/util/ArrayList;

    .line 206
    .line 207
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    if-nez v9, :cond_8

    .line 215
    .line 216
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 217
    .line 218
    .line 219
    move-result v9

    .line 220
    if-lt v7, v9, :cond_6

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_6
    if-ltz v7, :cond_7

    .line 224
    .line 225
    invoke-virtual {v8, v7, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_7
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_8
    :goto_4
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    :goto_5
    iget-object v7, v0, LK9/c;->b:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v7, Ljava/util/ArrayList;

    .line 239
    .line 240
    sget-wide v8, LE5/c;->b:J

    .line 241
    .line 242
    const-wide/16 v10, 0x1

    .line 243
    .line 244
    add-long v12, v8, v10

    .line 245
    .line 246
    sput-wide v12, LE5/c;->b:J

    .line 247
    .line 248
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 249
    .line 250
    .line 251
    move-result-object v8

    .line 252
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    iget-object v7, v0, LK9/c;->c:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v7, Ljava/util/LinkedHashMap;

    .line 258
    .line 259
    invoke-virtual {v7, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    check-cast v8, Ljava/lang/Long;

    .line 264
    .line 265
    if-eqz v8, :cond_9

    .line 266
    .line 267
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 268
    .line 269
    .line 270
    move-result-wide v8

    .line 271
    add-long/2addr v8, v10

    .line 272
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    goto :goto_6

    .line 277
    :cond_9
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    :goto_6
    invoke-interface {v7, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    goto :goto_2

    .line 285
    :cond_a
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 286
    .line 287
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 288
    .line 289
    .line 290
    new-instance v3, Ljava/util/HashMap;

    .line 291
    .line 292
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    :cond_b
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    if-eqz v4, :cond_d

    .line 308
    .line 309
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    check-cast v4, Ljava/util/Map$Entry;

    .line 314
    .line 315
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    check-cast v5, Ljava/lang/String;

    .line 320
    .line 321
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    check-cast v4, LK9/j$a;

    .line 326
    .line 327
    iget-object v6, v4, LK9/j$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 328
    .line 329
    if-eqz v6, :cond_c

    .line 330
    .line 331
    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    :cond_c
    iget-wide v6, v4, LK9/j$a;->b:J

    .line 335
    .line 336
    const-wide/16 v8, 0x0

    .line 337
    .line 338
    cmp-long v4, v6, v8

    .line 339
    .line 340
    if-lez v4, :cond_b

    .line 341
    .line 342
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-virtual {v3, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    goto :goto_7

    .line 350
    :cond_d
    new-instance v1, LK9/i;

    .line 351
    .line 352
    iget-object p0, p0, LK9/j;->d:Ljava/util/HashMap;

    .line 353
    .line 354
    invoke-static {p0}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 355
    .line 356
    .line 357
    move-result-object p0

    .line 358
    new-instance v2, Ljava/util/ArrayList;

    .line 359
    .line 360
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 361
    .line 362
    .line 363
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 364
    .line 365
    .line 366
    iput-object v0, v1, LK9/i;->a:Ljava/lang/Object;

    .line 367
    .line 368
    iput-object v3, v1, LK9/i;->b:Ljava/util/Map;

    .line 369
    .line 370
    iput-object p0, v1, LK9/i;->c:Ljava/util/Map;

    .line 371
    .line 372
    new-instance p0, Ljava/util/ArrayList;

    .line 373
    .line 374
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 375
    .line 376
    .line 377
    new-instance p0, Ljava/util/ArrayList;

    .line 378
    .line 379
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 380
    .line 381
    .line 382
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 383
    .line 384
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 385
    .line 386
    .line 387
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 388
    .line 389
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 390
    .line 391
    .line 392
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 393
    .line 394
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 395
    .line 396
    .line 397
    return-object v1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;JLcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    check-cast v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, LK9/j$a;

    .line 29
    .line 30
    if-eqz p2, :cond_4

    .line 31
    .line 32
    if-nez p5, :cond_1

    .line 33
    .line 34
    iget-object p5, p2, LK9/j$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    :cond_1
    move-object v1, p5

    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    cmp-long p5, p3, v2

    .line 40
    .line 41
    if-lez p5, :cond_2

    .line 42
    .line 43
    :goto_0
    move-wide v2, p3

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-wide p3, p2, LK9/j$a;->b:J

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    const/4 p3, -0x1

    .line 49
    if-eq p6, p3, :cond_3

    .line 50
    .line 51
    :goto_2
    move v4, p6

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    iget p6, p2, LK9/j$a;->c:I

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_3
    iget p2, p2, LK9/j$a;->d:I

    .line 57
    .line 58
    add-int/lit8 v5, p2, 0x1

    .line 59
    .line 60
    new-instance v0, LK9/j$a;

    .line 61
    .line 62
    invoke-direct/range {v0 .. v5}, LK9/j$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;JII)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    new-instance v1, LK9/j$a;

    .line 70
    .line 71
    const/4 v6, 0x1

    .line 72
    move-wide v3, p3

    .line 73
    move-object v2, p5

    .line 74
    move v5, p6

    .line 75
    invoke-direct/range {v1 .. v6}, LK9/j$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;JII)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final d(LK9/h;Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK9/h;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "playlistEditSessionData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, LK9/h;->a()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_4

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v2, v0

    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, p1, LK9/h;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    move-object v3, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object v3, v0

    .line 38
    :goto_1
    iget-object v0, p1, LK9/h;->d:Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Long;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    :goto_2
    move-wide v4, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    const-wide/16 v0, 0x0

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :goto_3
    iget-object v0, p1, LK9/h;->c:Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, LK9/g;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    iget-object v0, v0, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    :goto_4
    move-object v6, v0

    .line 70
    goto :goto_5

    .line 71
    :cond_3
    const/4 v0, 0x0

    .line 72
    goto :goto_4

    .line 73
    :goto_5
    const/4 v7, -0x1

    .line 74
    move-object v1, p0

    .line 75
    invoke-virtual/range {v1 .. v7}, LK9/j;->c(Ljava/lang/String;Ljava/lang/String;JLcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 76
    .line 77
    .line 78
    move-object p0, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    move-object v1, p0

    .line 81
    iget-object p0, v1, LK9/j;->d:Ljava/util/HashMap;

    .line 82
    .line 83
    iget-object p1, p1, LK9/h;->f:Ljava/util/Map;

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/util/ArrayList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/16 v1, 0xe

    .line 11
    .line 12
    iget-object v2, p0, LK9/j;->a:LEe/f;

    .line 13
    .line 14
    if-eqz p2, :cond_4

    .line 15
    .line 16
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_1

    .line 28
    .line 29
    if-eqz v2, :cond_5

    .line 30
    .line 31
    const-string p0, "remove, cannot find the id specified in the list"

    .line 32
    .line 33
    invoke-static {v2, p0, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object p0, p0, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, LK9/j$a;

    .line 44
    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    if-eqz v2, :cond_5

    .line 48
    .line 49
    new-instance p0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string p2, "remove, item not found for id "

    .line 52
    .line 53
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {v2, p0, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget v0, p2, LK9/j$a;->d:I

    .line 68
    .line 69
    add-int/lit8 v6, v0, -0x1

    .line 70
    .line 71
    if-gtz v6, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    new-instance v1, LK9/j$a;

    .line 78
    .line 79
    iget-wide v3, p2, LK9/j$a;->b:J

    .line 80
    .line 81
    iget v5, p2, LK9/j$a;->c:I

    .line 82
    .line 83
    iget-object v2, p2, LK9/j$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    invoke-direct/range {v1 .. v6}, LK9/j$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;JII)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    :goto_0
    if-eqz v2, :cond_5

    .line 93
    .line 94
    const-string p0, "remove , list of songs is null or empty"

    .line 95
    .line 96
    invoke-static {v2, p0, v0, v1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 97
    .line 98
    .line 99
    :cond_5
    return-void
.end method
