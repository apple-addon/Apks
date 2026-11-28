.class public final Lv8/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv8/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/k<",
        "Lw8/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/LinkedHashSet;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ljava/util/LinkedHashMap;

.field public d:Lz8/h;

.field public final e:LXh/b;

.field public final f:LOh/d;

.field public g:LAh/b;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public j:Ls8/a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lv8/b;->a:Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lv8/b;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    new-instance v0, LXh/b;

    .line 26
    .line 27
    invoke-direct {v0}, LXh/b;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lv8/b;->e:LXh/b;

    .line 31
    .line 32
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, LWh/a;->a:LOh/o;

    .line 37
    .line 38
    new-instance v1, LOh/d;

    .line 39
    .line 40
    invoke-direct {v1, v0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lv8/b;->f:LOh/d;

    .line 44
    .line 45
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lv8/b;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    const-string v0, "disposable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lv8/b;->g:LAh/b;

    .line 7
    .line 8
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p1, Lw8/c;

    .line 2
    .line 3
    const-string v0, "command"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lw8/c;->a:Lw8/c$a;

    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    sget-object v1, Lv8/b$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    aget v0, v1, v0

    .line 20
    .line 21
    iget-object v1, p0, Lv8/b;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    iget-object v2, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    iget-object v3, p0, Lv8/b;->b:Ljava/util/ArrayList;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    iget-object v5, p0, Lv8/b;->e:LXh/b;

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x1

    .line 32
    packed-switch v0, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    new-instance p0, Lai/n;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :pswitch_0
    invoke-virtual {p0}, Lv8/b;->d()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_1
    check-cast p1, Lw8/b;

    .line 46
    .line 47
    iget-object p1, p1, Lw8/b;->b:LH8/b;

    .line 48
    .line 49
    iget-wide v0, p1, LH8/b;->a:J

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    iget-wide v5, p1, LH8/b;->a:J

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Lz8/h;

    .line 71
    .line 72
    iget-object v3, v1, Lz8/h;->a:LH8/b;

    .line 73
    .line 74
    iget-wide v7, v3, LH8/b;->a:J

    .line 75
    .line 76
    cmp-long v3, v5, v7

    .line 77
    .line 78
    if-nez v3, :cond_0

    .line 79
    .line 80
    invoke-virtual {v1}, Lz8/h;->e()V

    .line 81
    .line 82
    .line 83
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/util/Map$Entry;

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Lz8/f;

    .line 114
    .line 115
    invoke-interface {v1}, Lz8/f;->b()LH8/b;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-wide v7, v1, LH8/b;->a:J

    .line 120
    .line 121
    cmp-long v1, v7, v5

    .line 122
    .line 123
    if-nez v1, :cond_2

    .line 124
    .line 125
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lz8/f;

    .line 136
    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    invoke-interface {v0}, Lz8/f;->cancel()V

    .line 140
    .line 141
    .line 142
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 143
    .line 144
    .line 145
    :cond_4
    :goto_0
    iget-object p1, p0, Lv8/b;->d:Lz8/h;

    .line 146
    .line 147
    if-eqz p1, :cond_5

    .line 148
    .line 149
    iget-object v0, p1, Lz8/h;->a:LH8/b;

    .line 150
    .line 151
    iget-wide v0, v0, LH8/b;->a:J

    .line 152
    .line 153
    cmp-long v0, v0, v5

    .line 154
    .line 155
    if-nez v0, :cond_5

    .line 156
    .line 157
    invoke-virtual {p1}, Lz8/h;->e()V

    .line 158
    .line 159
    .line 160
    iput-object v4, p0, Lv8/b;->d:Lz8/h;

    .line 161
    .line 162
    :cond_5
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_2
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, v7, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->weakCompareAndSet(ZZ)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_8

    .line 174
    .line 175
    invoke-virtual {v5}, LXh/b;->p()Z

    .line 176
    .line 177
    .line 178
    move-result p0

    .line 179
    if-eqz p0, :cond_8

    .line 180
    .line 181
    new-instance p0, LC8/k;

    .line 182
    .line 183
    sget-object p1, LC8/c$a;->DOWNLOADS_RESTARTED:LC8/c$a;

    .line 184
    .line 185
    invoke-direct {p0, p1, v4}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5, p0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :pswitch_3
    invoke-virtual {v1, v6, v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->weakCompareAndSet(ZZ)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_8

    .line 197
    .line 198
    invoke-virtual {v5}, LXh/b;->p()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_6

    .line 203
    .line 204
    new-instance p1, LC8/l;

    .line 205
    .line 206
    sget-object v0, LC8/c$a;->DOWNLOADS_STOPPED:LC8/c$a;

    .line 207
    .line 208
    invoke-direct {p1, v0, v4}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v5, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_6
    invoke-virtual {p0}, Lv8/b;->d()V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :pswitch_4
    check-cast p1, Lw8/f;

    .line 219
    .line 220
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    check-cast p0, Lz8/f;

    .line 228
    .line 229
    if-nez p0, :cond_9

    .line 230
    .line 231
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-eqz p1, :cond_8

    .line 240
    .line 241
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Lz8/h;

    .line 246
    .line 247
    iget-object v0, p1, Lz8/h;->a:LH8/b;

    .line 248
    .line 249
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_7

    .line 258
    .line 259
    iget-object p1, p1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 260
    .line 261
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-eqz v0, :cond_7

    .line 270
    .line 271
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    check-cast v0, Lz8/f;

    .line 276
    .line 277
    invoke-interface {v0}, Lz8/f;->f()V

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_8
    return-void

    .line 282
    :cond_9
    invoke-interface {p0}, Lz8/f;->f()V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :pswitch_5
    check-cast p1, Lw8/e;

    .line 287
    .line 288
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    check-cast p1, Lz8/f;

    .line 296
    .line 297
    if-nez p1, :cond_c

    .line 298
    .line 299
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    :cond_a
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_d

    .line 308
    .line 309
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    check-cast v0, Lz8/h;

    .line 314
    .line 315
    iget-object v1, v0, Lz8/h;->a:LH8/b;

    .line 316
    .line 317
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_a

    .line 326
    .line 327
    iget-object v0, v0, Lz8/h;->b:Ljava/util/ArrayList;

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-eqz v1, :cond_b

    .line 338
    .line 339
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    check-cast v1, Lz8/f;

    .line 344
    .line 345
    invoke-interface {v1}, Lz8/f;->pause()V

    .line 346
    .line 347
    .line 348
    goto :goto_3

    .line 349
    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 350
    .line 351
    .line 352
    invoke-interface {v2, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    goto :goto_2

    .line 356
    :cond_c
    invoke-interface {p1}, Lz8/f;->pause()V

    .line 357
    .line 358
    .line 359
    invoke-interface {v2, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    :cond_d
    invoke-virtual {p0}, Lv8/b;->f()I

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :pswitch_6
    check-cast p1, Lw8/d;

    .line 367
    .line 368
    iget-object p1, p1, Lw8/d;->b:Lz8/h;

    .line 369
    .line 370
    iget-object v0, p1, Lz8/h;->a:LH8/b;

    .line 371
    .line 372
    invoke-virtual {p0, v0}, Lv8/b;->h(LH8/b;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    iget-object v1, p1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 377
    .line 378
    iget-object v2, p1, Lz8/h;->a:LH8/b;

    .line 379
    .line 380
    if-nez v0, :cond_e

    .line 381
    .line 382
    iget-wide v4, v2, LH8/b;->a:J

    .line 383
    .line 384
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0}, Lv8/b;->e()V

    .line 391
    .line 392
    .line 393
    return-void

    .line 394
    :cond_e
    iget-wide p0, v2, LH8/b;->a:J

    .line 395
    .line 396
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    nop

    .line 401
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lz8/f;

    .line 28
    .line 29
    invoke-interface {v2}, Lz8/f;->cancel()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lv8/b;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lz8/h;

    .line 53
    .line 54
    invoke-virtual {v2}, Lz8/h;->e()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lv8/b;->d:Lz8/h;

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {v0}, Lz8/h;->e()V

    .line 66
    .line 67
    .line 68
    :cond_2
    const/4 v0, 0x0

    .line 69
    iput-object v0, p0, Lv8/b;->d:Lz8/h;

    .line 70
    .line 71
    iget-object p0, p0, Lv8/b;->e:LXh/b;

    .line 72
    .line 73
    invoke-virtual {p0}, LXh/b;->p()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    new-instance v1, LC8/j;

    .line 80
    .line 81
    sget-object v2, LC8/c$a;->DOWNLOADS_CANCELED:LC8/c$a;

    .line 82
    .line 83
    invoke-direct {v1, v2, v0}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    return-void
.end method

.method public final e()V
    .locals 10

    .line 1
    iget-object v0, p0, Lv8/b;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_e

    .line 8
    .line 9
    iget-object v0, p0, Lv8/b;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lv8/b;->d:Lz8/h;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-object v2, v2, Lz8/h;->f:Ljava/util/ListIterator;

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v2, v3

    .line 28
    :goto_0
    iget-object v4, p0, Lv8/b;->f:LOh/d;

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lz8/h;

    .line 39
    .line 40
    iput-object v0, p0, Lv8/b;->d:Lz8/h;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    iget-object v1, v0, Lz8/h;->a:LH8/b;

    .line 45
    .line 46
    :cond_1
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const-string v1, "scheduler"

    .line 49
    .line 50
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-object p0, v0, Lz8/h;->h:Lv8/b;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget-object v0, p0, Lv8/b;->d:Lz8/h;

    .line 57
    .line 58
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_1
    iget-object v0, p0, Lv8/b;->d:Lz8/h;

    .line 62
    .line 63
    if-eqz v0, :cond_e

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    iget-object v0, v0, Lz8/h;->f:Ljava/util/ListIterator;

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    :cond_4
    iget-object v0, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 75
    .line 76
    .line 77
    :cond_5
    :goto_2
    iget-object v1, p0, Lv8/b;->d:Lz8/h;

    .line 78
    .line 79
    if-eqz v1, :cond_b

    .line 80
    .line 81
    iget-object v1, v1, Lz8/h;->f:Ljava/util/ListIterator;

    .line 82
    .line 83
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x1

    .line 88
    if-ne v1, v2, :cond_b

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v3, 0x5

    .line 95
    if-ge v1, v3, :cond_b

    .line 96
    .line 97
    iget-object v1, p0, Lv8/b;->d:Lz8/h;

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    if-eqz v1, :cond_6

    .line 101
    .line 102
    iget-object v1, v1, Lz8/h;->f:Ljava/util/ListIterator;

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-ne v5, v2, :cond_6

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    move-object v3, v1

    .line 115
    check-cast v3, Lz8/f;

    .line 116
    .line 117
    :cond_6
    if-eqz v3, :cond_5

    .line 118
    .line 119
    invoke-interface {v3}, Lz8/f;->id()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_8

    .line 128
    .line 129
    invoke-interface {v3}, Lz8/f;->id()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Lz8/f;

    .line 138
    .line 139
    if-eqz v1, :cond_7

    .line 140
    .line 141
    invoke-interface {v1}, Lz8/f;->b()LH8/b;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    :cond_7
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-wide v1, v1, LH8/b;->a:J

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_8
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    iget v1, v1, LH8/b;->l:I

    .line 157
    .line 158
    invoke-interface {v3}, Lz8/f;->d()J

    .line 159
    .line 160
    .line 161
    move-result-wide v1

    .line 162
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    iget v5, v5, LH8/b;->l:I

    .line 167
    .line 168
    invoke-interface {v3}, Lz8/f;->e()J

    .line 169
    .line 170
    .line 171
    move-result-wide v6

    .line 172
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    iget-wide v8, v8, LH8/b;->a:J

    .line 177
    .line 178
    invoke-interface {v3}, Lz8/f;->state()Lz8/f$c;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    iget v9, v9, LH8/b;->k:I

    .line 187
    .line 188
    invoke-interface {v3}, Lz8/f;->h()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    const-wide/16 v8, 0x0

    .line 195
    .line 196
    cmp-long v8, v1, v8

    .line 197
    .line 198
    if-lez v8, :cond_a

    .line 199
    .line 200
    int-to-long v8, v5

    .line 201
    cmp-long v5, v8, v6

    .line 202
    .line 203
    if-nez v5, :cond_a

    .line 204
    .line 205
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    iget-wide v5, v5, LH8/b;->a:J

    .line 210
    .line 211
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    iget v5, v5, LH8/b;->l:I

    .line 216
    .line 217
    int-to-long v5, v5

    .line 218
    cmp-long v1, v1, v5

    .line 219
    .line 220
    if-nez v1, :cond_9

    .line 221
    .line 222
    sget-object v1, Lz8/f$c;->COMPLETED:Lz8/f$c;

    .line 223
    .line 224
    invoke-interface {v3, v1}, Lz8/f;->a(Lz8/f$c;)V

    .line 225
    .line 226
    .line 227
    goto/16 :goto_2

    .line 228
    .line 229
    :cond_9
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    iget-wide v1, v1, LH8/b;->a:J

    .line 234
    .line 235
    invoke-interface {v3}, Lz8/f;->i()LXh/c;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v1, v4}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    iget-object v2, p0, Lv8/b;->d:Lz8/h;

    .line 244
    .line 245
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v2}, Lzh/i;->d(Lzh/k;)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v3}, Lz8/f;->id()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    iget-wide v1, v1, LH8/b;->a:J

    .line 263
    .line 264
    invoke-interface {v3}, Lz8/f;->f()V

    .line 265
    .line 266
    .line 267
    goto/16 :goto_2

    .line 268
    .line 269
    :cond_a
    invoke-interface {v3}, Lz8/f;->i()LXh/c;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {v1, v4}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    iget-object v2, p0, Lv8/b;->d:Lz8/h;

    .line 278
    .line 279
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v2}, Lzh/i;->d(Lzh/k;)V

    .line 283
    .line 284
    .line 285
    invoke-interface {v3}, Lz8/f;->id()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    invoke-interface {v3}, Lz8/f;->b()LH8/b;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    iget-wide v1, v1, LH8/b;->a:J

    .line 297
    .line 298
    invoke-interface {v3}, Lz8/f;->run()V

    .line 299
    .line 300
    .line 301
    goto/16 :goto_2

    .line 302
    .line 303
    :cond_b
    iget-object p0, p0, Lv8/b;->d:Lz8/h;

    .line 304
    .line 305
    if-eqz p0, :cond_c

    .line 306
    .line 307
    iget-object v1, p0, Lz8/h;->a:LH8/b;

    .line 308
    .line 309
    :cond_c
    if-eqz p0, :cond_d

    .line 310
    .line 311
    iget-object p0, p0, Lz8/h;->f:Ljava/util/ListIterator;

    .line 312
    .line 313
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 314
    .line 315
    .line 316
    :cond_d
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 317
    .line 318
    .line 319
    :cond_e
    return-void
.end method

.method public final f()I
    .locals 1

    .line 1
    iget-object v0, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lv8/b;->c:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 7
    .line 8
    .line 9
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return p0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    monitor-exit v0

    .line 14
    throw p0
.end method

.method public final g(LC8/c;)V
    .locals 1

    .line 1
    const-string v0, "downloadEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lv8/b;->e:LXh/b;

    .line 7
    .line 8
    invoke-virtual {p0}, LXh/b;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final h(LH8/b;)Z
    .locals 3

    .line 1
    const-string v0, "queueItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lv8/b;->a:Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p0, p0, Lv8/b;->a:Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    iget-wide v1, p1, LH8/b;->a:J

    .line 12
    .line 13
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit v0

    .line 22
    return p0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    monitor-exit v0

    .line 25
    throw p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "DownloadableConsumer onError() e: "

    .line 11
    .line 12
    invoke-static {v1, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p0, p0, Lv8/b;->j:Ls8/a;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    new-instance p0, Lv8/a;

    .line 21
    .line 22
    const-string v1, "errorMessage"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-void
.end method
