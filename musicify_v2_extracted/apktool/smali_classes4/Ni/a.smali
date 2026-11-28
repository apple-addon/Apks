.class public abstract LNi/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TAnnotation:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final c:Ljava/util/LinkedHashMap;


# instance fields
.field public final a:LNi/w;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Object;",
            "TTAnnotation;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LNi/b;->values()[LNi/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    array-length v2, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_1

    .line 13
    .line 14
    aget-object v4, v1, v3

    .line 15
    .line 16
    invoke-virtual {v4}, LNi/b;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v0, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    if-nez v6, :cond_0

    .line 25
    .line 26
    invoke-interface {v0, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sput-object v0, LNi/a;->c:Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>(LNi/w;)V
    .locals 1

    .line 1
    const-string v0, "javaTypeEnhancementState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LNi/a;->a:LNi/w;

    .line 10
    .line 11
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LNi/a;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;Z)Ljava/util/ArrayList;
.end method

.method public final b(LNi/x;LFi/g;)LNi/x;
    .locals 11

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LNi/a;->a:LNi/w;

    .line 7
    .line 8
    iget-boolean v1, v0, LNi/w;->c:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_13

    .line 13
    .line 14
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x0

    .line 29
    if-eqz v2, :cond_1e

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v5, 0x0

    .line 36
    iget-boolean v6, v0, LNi/w;->c:Z

    .line 37
    .line 38
    if-eqz v6, :cond_3

    .line 39
    .line 40
    :cond_2
    :goto_1
    move-object v9, v5

    .line 41
    goto :goto_5

    .line 42
    :cond_3
    sget-object v6, LNi/r;->e:Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    invoke-virtual {p0, v2}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    invoke-virtual {v6, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, LNi/q;

    .line 53
    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v2}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    if-eqz v7, :cond_4

    .line 61
    .line 62
    sget-object v8, LNi/r;->c:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_4

    .line 69
    .line 70
    iget-object v8, v0, LNi/w;->b:LNi/w$a;

    .line 71
    .line 72
    invoke-virtual {v8, v7}, LNi/w$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, LNi/F;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    invoke-virtual {p0, v2}, LNi/a;->i(Ljava/lang/Object;)LNi/F;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    if-eqz v7, :cond_5

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    iget-object v7, v0, LNi/w;->a:LNi/z;

    .line 87
    .line 88
    iget-object v7, v7, LNi/z;->a:LNi/F;

    .line 89
    .line 90
    :goto_2
    sget-object v8, LNi/F;->IGNORE:LNi/F;

    .line 91
    .line 92
    if-eq v7, v8, :cond_6

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_6
    move-object v7, v5

    .line 96
    :goto_3
    if-nez v7, :cond_7

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_7
    sget-object v8, LNi/F;->WARN:LNi/F;

    .line 100
    .line 101
    if-ne v7, v8, :cond_8

    .line 102
    .line 103
    move v7, v3

    .line 104
    goto :goto_4

    .line 105
    :cond_8
    move v7, v4

    .line 106
    :goto_4
    iget-object v8, v6, LNi/q;->a:LVi/l;

    .line 107
    .line 108
    invoke-static {v8, v5, v7, v3}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    iget-object v8, v6, LNi/q;->b:Ljava/util/Collection;

    .line 113
    .line 114
    const-string v9, "qualifierApplicabilityTypes"

    .line 115
    .line 116
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v9, LNi/q;

    .line 120
    .line 121
    iget-boolean v6, v6, LNi/q;->c:Z

    .line 122
    .line 123
    invoke-direct {v9, v7, v8, v6}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;Z)V

    .line 124
    .line 125
    .line 126
    :goto_5
    if-eqz v9, :cond_9

    .line 127
    .line 128
    move-object v5, v9

    .line 129
    goto/16 :goto_f

    .line 130
    .line 131
    :cond_9
    iget-object v6, v0, LNi/w;->a:LNi/z;

    .line 132
    .line 133
    iget-boolean v6, v6, LNi/z;->d:Z

    .line 134
    .line 135
    if-eqz v6, :cond_a

    .line 136
    .line 137
    :goto_6
    move-object v6, v5

    .line 138
    goto/16 :goto_9

    .line 139
    .line 140
    :cond_a
    sget-object v6, LNi/C;->f:Ldj/c;

    .line 141
    .line 142
    invoke-virtual {p0, v2, v6}, LNi/a;->c(Ljava/lang/Object;Ldj/c;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    if-nez v6, :cond_b

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_b
    invoke-virtual {p0, v2}, LNi/a;->f(Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    :cond_c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-eqz v8, :cond_d

    .line 162
    .line 163
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-virtual {p0, v8}, LNi/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    if-eqz v9, :cond_c

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :cond_d
    move-object v8, v5

    .line 175
    :goto_7
    if-nez v8, :cond_e

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_e
    invoke-virtual {p0, v6, v3}, LNi/a;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 183
    .line 184
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    :cond_f
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-eqz v9, :cond_10

    .line 196
    .line 197
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    check-cast v9, Ljava/lang/String;

    .line 202
    .line 203
    sget-object v10, LNi/a;->c:Ljava/util/LinkedHashMap;

    .line 204
    .line 205
    invoke-virtual {v10, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    check-cast v9, LNi/b;

    .line 210
    .line 211
    if-eqz v9, :cond_f

    .line 212
    .line 213
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    goto :goto_8

    .line 217
    :cond_10
    new-instance v6, Lkotlin/Pair;

    .line 218
    .line 219
    sget-object v9, LNi/b;->TYPE_USE:LNi/b;

    .line 220
    .line 221
    invoke-interface {v7, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v9

    .line 225
    if-eqz v9, :cond_11

    .line 226
    .line 227
    invoke-static {}, LNi/b;->values()[LNi/b;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    invoke-static {v9}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    sget-object v10, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 236
    .line 237
    invoke-static {v9, v10}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    invoke-static {v9, v7}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    :cond_11
    invoke-direct {v6, v8, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :goto_9
    if-nez v6, :cond_12

    .line 249
    .line 250
    goto/16 :goto_f

    .line 251
    .line 252
    :cond_12
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    check-cast v6, Ljava/util/Set;

    .line 261
    .line 262
    invoke-virtual {p0, v2}, LNi/a;->i(Ljava/lang/Object;)LNi/F;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    if-nez v2, :cond_14

    .line 267
    .line 268
    invoke-virtual {p0, v7}, LNi/a;->i(Ljava/lang/Object;)LNi/F;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    if-eqz v2, :cond_13

    .line 273
    .line 274
    goto :goto_a

    .line 275
    :cond_13
    iget-object v2, v0, LNi/w;->a:LNi/z;

    .line 276
    .line 277
    iget-object v2, v2, LNi/z;->a:LNi/F;

    .line 278
    .line 279
    :cond_14
    :goto_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    sget-object v8, LNi/F;->IGNORE:LNi/F;

    .line 283
    .line 284
    if-ne v2, v8, :cond_15

    .line 285
    .line 286
    goto :goto_f

    .line 287
    :cond_15
    const-string v9, "$this$extractNullability"

    .line 288
    .line 289
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v7, v4}, LNi/a;->h(Ljava/lang/Object;Z)LVi/l;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    if-eqz v9, :cond_16

    .line 297
    .line 298
    goto :goto_e

    .line 299
    :cond_16
    invoke-virtual {p0, v7}, LNi/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    if-nez v9, :cond_18

    .line 304
    .line 305
    :cond_17
    :goto_b
    move-object v9, v5

    .line 306
    goto :goto_e

    .line 307
    :cond_18
    invoke-virtual {p0, v7}, LNi/a;->i(Ljava/lang/Object;)LNi/F;

    .line 308
    .line 309
    .line 310
    move-result-object v7

    .line 311
    if-eqz v7, :cond_19

    .line 312
    .line 313
    goto :goto_c

    .line 314
    :cond_19
    iget-object v7, v0, LNi/w;->a:LNi/z;

    .line 315
    .line 316
    iget-object v7, v7, LNi/z;->a:LNi/F;

    .line 317
    .line 318
    :goto_c
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    if-ne v7, v8, :cond_1a

    .line 322
    .line 323
    goto :goto_b

    .line 324
    :cond_1a
    invoke-virtual {p0, v9, v4}, LNi/a;->h(Ljava/lang/Object;Z)LVi/l;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    if-eqz v8, :cond_17

    .line 329
    .line 330
    sget-object v9, LNi/F;->WARN:LNi/F;

    .line 331
    .line 332
    if-ne v7, v9, :cond_1b

    .line 333
    .line 334
    move v7, v3

    .line 335
    goto :goto_d

    .line 336
    :cond_1b
    move v7, v4

    .line 337
    :goto_d
    invoke-static {v8, v5, v7, v3}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    :goto_e
    if-nez v9, :cond_1c

    .line 342
    .line 343
    goto :goto_f

    .line 344
    :cond_1c
    new-instance v7, LNi/q;

    .line 345
    .line 346
    sget-object v8, LNi/F;->WARN:LNi/F;

    .line 347
    .line 348
    if-ne v2, v8, :cond_1d

    .line 349
    .line 350
    move v4, v3

    .line 351
    :cond_1d
    invoke-static {v9, v5, v4, v3}, LVi/l;->a(LVi/l;LVi/k;ZI)LVi/l;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    check-cast v6, Ljava/util/Collection;

    .line 356
    .line 357
    invoke-direct {v7, v2, v6}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;)V

    .line 358
    .line 359
    .line 360
    move-object v5, v7

    .line 361
    :goto_f
    if-eqz v5, :cond_1

    .line 362
    .line 363
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto/16 :goto_0

    .line 367
    .line 368
    :cond_1e
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 369
    .line 370
    .line 371
    move-result p0

    .line 372
    if-eqz p0, :cond_1f

    .line 373
    .line 374
    goto :goto_13

    .line 375
    :cond_1f
    new-instance p0, Ljava/util/EnumMap;

    .line 376
    .line 377
    const-class p2, LNi/b;

    .line 378
    .line 379
    invoke-direct {p0, p2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    :cond_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    if-eqz v1, :cond_21

    .line 391
    .line 392
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    check-cast v1, LNi/q;

    .line 397
    .line 398
    iget-object v2, v1, LNi/q;->b:Ljava/util/Collection;

    .line 399
    .line 400
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-eqz v5, :cond_20

    .line 409
    .line 410
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    check-cast v5, LNi/b;

    .line 415
    .line 416
    invoke-virtual {p0, v5}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    invoke-virtual {p0, v5, v1}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    goto :goto_10

    .line 423
    :cond_21
    if-eqz p1, :cond_22

    .line 424
    .line 425
    iget-object p2, p1, LNi/x;->a:Ljava/util/EnumMap;

    .line 426
    .line 427
    new-instance v0, Ljava/util/EnumMap;

    .line 428
    .line 429
    invoke-direct {v0, p2}, Ljava/util/EnumMap;-><init>(Ljava/util/EnumMap;)V

    .line 430
    .line 431
    .line 432
    goto :goto_11

    .line 433
    :cond_22
    new-instance v0, Ljava/util/EnumMap;

    .line 434
    .line 435
    invoke-direct {v0, p2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 436
    .line 437
    .line 438
    :goto_11
    invoke-virtual {p0}, Ljava/util/EnumMap;->entrySet()Ljava/util/Set;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 443
    .line 444
    .line 445
    move-result-object p0

    .line 446
    :cond_23
    :goto_12
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 447
    .line 448
    .line 449
    move-result p2

    .line 450
    if-eqz p2, :cond_24

    .line 451
    .line 452
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object p2

    .line 456
    check-cast p2, Ljava/util/Map$Entry;

    .line 457
    .line 458
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    check-cast v1, LNi/b;

    .line 463
    .line 464
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object p2

    .line 468
    check-cast p2, LNi/q;

    .line 469
    .line 470
    if-eqz p2, :cond_23

    .line 471
    .line 472
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move v4, v3

    .line 476
    goto :goto_12

    .line 477
    :cond_24
    if-nez v4, :cond_25

    .line 478
    .line 479
    :goto_13
    return-object p1

    .line 480
    :cond_25
    new-instance p0, LNi/x;

    .line 481
    .line 482
    invoke-direct {p0, v0}, LNi/x;-><init>(Ljava/util/EnumMap;)V

    .line 483
    .line 484
    .line 485
    return-object p0
.end method

.method public final c(Ljava/lang/Object;Ldj/c;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;",
            "Ldj/c;",
            ")TTAnnotation;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LNi/a;->f(Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method public abstract d(Ljava/lang/Object;)Ldj/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;)",
            "Ldj/c;"
        }
    .end annotation
.end method

.method public abstract e(Ljava/lang/Object;)LEi/e;
.end method

.method public abstract f(Ljava/lang/Object;)Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;)",
            "Ljava/lang/Iterable<",
            "TTAnnotation;>;"
        }
    .end annotation
.end method

.method public final g(Ljava/lang/Object;Ldj/c;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;",
            "Ldj/c;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LNi/a;->f(Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Ljava/util/Collection;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method public final h(Ljava/lang/Object;Z)LVi/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;Z)",
            "LVi/l;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_3

    .line 9
    .line 10
    :cond_0
    iget-object v2, p0, LNi/a;->a:LNi/w;

    .line 11
    .line 12
    iget-object v2, v2, LNi/w;->b:LNi/w$a;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, LNi/w$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, LNi/F;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object v3, LNi/F;->IGNORE:LNi/F;

    .line 24
    .line 25
    if-ne v2, v3, :cond_1

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_1
    sget-object v3, LNi/C;->k:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    sget-object p0, LVi/k;->NOT_NULL:LVi/k;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    sget-object v3, LNi/C;->l:Ljava/util/Set;

    .line 41
    .line 42
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    sget-object p0, LVi/k;->NULLABLE:LVi/k;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    sget-object v3, LNi/C;->m:Ljava/util/Set;

    .line 52
    .line 53
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_4

    .line 58
    .line 59
    sget-object p0, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    sget-object v3, LNi/C;->g:Ldj/c;

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_a

    .line 69
    .line 70
    invoke-virtual {p0, p1, v4}, LNi/a;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Ljava/lang/String;

    .line 79
    .line 80
    if-eqz p0, :cond_7

    .line 81
    .line 82
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    sparse-switch p1, :sswitch_data_0

    .line 87
    .line 88
    .line 89
    goto :goto_3

    .line 90
    :sswitch_0
    const-string p1, "ALWAYS"

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_a

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :sswitch_1
    const-string p1, "UNKNOWN"

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-nez p0, :cond_5

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    sget-object p0, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :sswitch_2
    const-string p1, "NEVER"

    .line 112
    .line 113
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_6

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :sswitch_3
    const-string p1, "MAYBE"

    .line 121
    .line 122
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-nez p0, :cond_6

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    sget-object p0, LVi/k;->NULLABLE:LVi/k;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_7
    :goto_0
    sget-object p0, LVi/k;->NOT_NULL:LVi/k;

    .line 133
    .line 134
    :goto_1
    new-instance p1, LVi/l;

    .line 135
    .line 136
    sget-object v0, LNi/F;->WARN:LNi/F;

    .line 137
    .line 138
    if-ne v2, v0, :cond_8

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_8
    if-eqz p2, :cond_9

    .line 142
    .line 143
    :goto_2
    const/4 v4, 0x1

    .line 144
    :cond_9
    invoke-direct {p1, p0, v4}, LVi/l;-><init>(LVi/k;Z)V

    .line 145
    .line 146
    .line 147
    return-object p1

    .line 148
    :cond_a
    :goto_3
    return-object v1

    .line 149
    :sswitch_data_0
    .sparse-switch
        0x45bf448 -> :sswitch_3
        0x46bd26c -> :sswitch_2
        0x19d1382a -> :sswitch_1
        0x7342860f -> :sswitch_0
    .end sparse-switch
.end method

.method public final i(Ljava/lang/Object;)LNi/F;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;)",
            "LNi/F;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LNi/a;->a:LNi/w;

    .line 2
    .line 3
    iget-object v1, v0, LNi/w;->a:LNi/z;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v1, v1, LNi/z;->c:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LNi/F;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_0
    sget-object v1, LNi/C;->q:Ldj/c;

    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, LNi/a;->c(Ljava/lang/Object;Ldj/c;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_9

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p0, p1, v1}, LNi/a;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/String;

    .line 38
    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p1, v0, LNi/w;->a:LNi/z;

    .line 43
    .line 44
    iget-object p1, p1, LNi/z;->b:LNi/F;

    .line 45
    .line 46
    if-nez p1, :cond_8

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const v0, -0x7f610e2e

    .line 53
    .line 54
    .line 55
    if-eq p1, v0, :cond_6

    .line 56
    .line 57
    const v0, -0x6d97ad37

    .line 58
    .line 59
    .line 60
    if-eq p1, v0, :cond_4

    .line 61
    .line 62
    const v0, 0x288a86

    .line 63
    .line 64
    .line 65
    if-eq p1, v0, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const-string p1, "WARN"

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_3

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    sget-object p0, LNi/F;->WARN:LNi/F;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_4
    const-string p1, "STRICT"

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-nez p0, :cond_5

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    sget-object p0, LNi/F;->STRICT:LNi/F;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_6
    const-string p1, "IGNORE"

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_7

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_7
    sget-object p0, LNi/F;->IGNORE:LNi/F;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_8
    return-object p1

    .line 105
    :cond_9
    :goto_0
    const/4 p0, 0x0

    .line 106
    return-object p0
.end method

.method public final j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;)TTAnnotation;"
        }
    .end annotation

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LNi/a;->a:LNi/w;

    .line 7
    .line 8
    iget-object v0, v0, LNi/w;->a:LNi/z;

    .line 9
    .line 10
    iget-boolean v0, v0, LNi/z;->d:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    sget-object v0, LNi/C;->j:Ljava/util/Set;

    .line 17
    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LNi/a;->d(Ljava/lang/Object;)Ldj/c;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, v2}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_8

    .line 29
    .line 30
    sget-object v0, LNi/C;->d:Ldj/c;

    .line 31
    .line 32
    invoke-virtual {p0, p1, v0}, LNi/a;->g(Ljava/lang/Object;Ldj/c;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    sget-object v0, LNi/C;->e:Ldj/c;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, LNi/a;->g(Ljava/lang/Object;Ldj/c;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v0, p0, LNi/a;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LNi/a;->e(Ljava/lang/Object;)LEi/e;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-nez v3, :cond_7

    .line 59
    .line 60
    invoke-virtual {p0, p1}, LNi/a;->f(Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {p0, v3}, LNi/a;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-eqz v3, :cond_3

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    move-object v3, v1

    .line 86
    :goto_0
    if-nez v3, :cond_5

    .line 87
    .line 88
    :goto_1
    return-object v1

    .line 89
    :cond_5
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    if-nez p0, :cond_6

    .line 94
    .line 95
    return-object v3

    .line 96
    :cond_6
    return-object p0

    .line 97
    :cond_7
    return-object v3

    .line 98
    :cond_8
    :goto_2
    return-object p1
.end method
