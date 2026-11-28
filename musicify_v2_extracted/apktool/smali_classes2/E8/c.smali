.class public final LE8/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lee/a;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lee/r;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LE8/c;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE8/c;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/String;)LE8/c;
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-le v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, LRe/y1;->e(C)LRe/A1;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget-object p0, LRe/A1;->zza:LRe/A1;

    .line 26
    .line 27
    :goto_1
    new-instance v0, LE8/c;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LE8/c;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, LC8/h;

    .line 2
    .line 3
    const-string v0, "event"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LE8/c;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LE8/e;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, LC8/h;->a:LC8/h$a;

    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, LC8/h;->a:LC8/h$a;

    .line 21
    .line 22
    sget-object v1, LE8/e$a;->a:[I

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    aget v0, v1, v0

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    const/4 v2, 0x0

    .line 32
    packed-switch v0, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    iget-object p0, p1, LC8/h;->a:LC8/h$a;

    .line 36
    .line 37
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    iget-object p0, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 42
    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object p0, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 49
    .line 50
    if-eqz p0, :cond_b

    .line 51
    .line 52
    sget-object p1, LD8/f;->a:LD8/f;

    .line 53
    .line 54
    new-instance v0, LD8/b;

    .line 55
    .line 56
    invoke-direct {v0, p0, v2}, LD8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, LD8/f;->b(LD8/b;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_1
    iget-object p0, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    if-eqz p0, :cond_b

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_2
    iget-object p1, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 88
    .line 89
    if-eqz p1, :cond_b

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, LE8/e;->l:LXh/b;

    .line 98
    .line 99
    invoke-virtual {v0}, LXh/b;->p()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_b

    .line 104
    .line 105
    iget-object p0, p0, LE8/e;->l:LXh/b;

    .line 106
    .line 107
    new-instance v0, LC8/e;

    .line 108
    .line 109
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 110
    .line 111
    invoke-static {p1}, LG/b;->h(Lcom/apple/android/music/model/BasePlaybackItem;)LH8/b;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    sget-object v1, LC8/c$a;->DOWNLOAD_PAUSED:LC8/c$a;

    .line 116
    .line 117
    invoke-direct {v0, v1, p1}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :pswitch_3
    iget-object p1, p0, LE8/e;->H:LAh/b;

    .line 125
    .line 126
    if-nez p1, :cond_b

    .line 127
    .line 128
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, LO7/g;->g()V

    .line 133
    .line 134
    .line 135
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iget-object p1, p1, LO7/g;->e:LXh/b;

    .line 140
    .line 141
    iget-object v0, p0, LE8/e;->h:LOh/d;

    .line 142
    .line 143
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1, p0}, Lzh/i;->d(Lzh/k;)V

    .line 148
    .line 149
    .line 150
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-virtual {p0}, LO7/g;->e()V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :pswitch_4
    iget-object p1, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 159
    .line 160
    if-eqz p1, :cond_b

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 166
    .line 167
    .line 168
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 169
    .line 170
    new-instance v0, Lt8/b;

    .line 171
    .line 172
    invoke-direct {v0, p1}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0}, Lt8/b;->getId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    sget-object v1, Lt8/d;->COMPLETE:Lt8/d;

    .line 179
    .line 180
    invoke-virtual {p0, v0, v1}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 181
    .line 182
    .line 183
    iget-object p0, p0, Ls8/g;->i:LXh/b;

    .line 184
    .line 185
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 186
    .line 187
    invoke-direct {v0, p1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :pswitch_5
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 195
    .line 196
    iget-object p0, p0, Ls8/g;->i:LXh/b;

    .line 197
    .line 198
    new-instance p1, Lcom/apple/android/mediaservices/utils/b;

    .line 199
    .line 200
    invoke-direct {p1}, Lcom/apple/android/mediaservices/utils/b;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :pswitch_6
    iget-object p1, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 208
    .line 209
    if-eqz p1, :cond_b

    .line 210
    .line 211
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 215
    .line 216
    .line 217
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 218
    .line 219
    new-instance v0, Lt8/b;

    .line 220
    .line 221
    invoke-direct {v0, p1}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 222
    .line 223
    .line 224
    sget-object v1, Lt8/d;->START:Lt8/d;

    .line 225
    .line 226
    invoke-virtual {p0, v0, v1}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 227
    .line 228
    .line 229
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 230
    .line 231
    new-instance v0, Lt8/b;

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 238
    .line 239
    .line 240
    move-result-wide v2

    .line 241
    invoke-direct {v0, v1, v2, v3}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    monitor-enter p0

    .line 248
    :try_start_0
    iget-object p1, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 249
    .line 250
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Ljava/lang/Long;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    .line 256
    monitor-exit p0

    .line 257
    return-void

    .line 258
    :catchall_0
    move-exception p1

    .line 259
    monitor-exit p0

    .line 260
    throw p1

    .line 261
    :pswitch_7
    iput v1, p0, LE8/e;->L:I

    .line 262
    .line 263
    iget-object p1, p0, LE8/e;->b:Ls8/g;

    .line 264
    .line 265
    invoke-virtual {p1}, Ls8/g;->a()V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p0}, LE8/e;->e()V

    .line 269
    .line 270
    .line 271
    new-instance p1, Lw8/a;

    .line 272
    .line 273
    sget-object v0, Lw8/c$a;->CANCELALL:Lw8/c$a;

    .line 274
    .line 275
    invoke-direct {p1, v0}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 276
    .line 277
    .line 278
    iget-object p0, p0, LE8/e;->k:LXh/b;

    .line 279
    .line 280
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :pswitch_8
    iget-object p1, p1, LC8/h;->b:Ljava/util/List;

    .line 285
    .line 286
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_3

    .line 295
    .line 296
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    check-cast v0, LH8/b;

    .line 301
    .line 302
    iget-object v3, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 303
    .line 304
    monitor-enter v3

    .line 305
    :try_start_1
    iget-object v4, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 306
    .line 307
    iget-wide v5, v0, LH8/b;->a:J

    .line 308
    .line 309
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    invoke-interface {v4, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    check-cast v4, LAh/b;

    .line 318
    .line 319
    if-eqz v4, :cond_1

    .line 320
    .line 321
    invoke-interface {v4}, LAh/b;->e()Z

    .line 322
    .line 323
    .line 324
    goto :goto_1

    .line 325
    :catchall_1
    move-exception p0

    .line 326
    goto :goto_2

    .line 327
    :cond_1
    :goto_1
    if-eqz v4, :cond_2

    .line 328
    .line 329
    invoke-interface {v4}, LAh/b;->dispose()V

    .line 330
    .line 331
    .line 332
    :cond_2
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 333
    .line 334
    monitor-exit v3

    .line 335
    new-instance v3, Lw8/b;

    .line 336
    .line 337
    sget-object v4, Lw8/c$a;->CANCEL:Lw8/c$a;

    .line 338
    .line 339
    invoke-direct {v3, v4}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 340
    .line 341
    .line 342
    iput-object v0, v3, Lw8/b;->b:LH8/b;

    .line 343
    .line 344
    iget-object v4, p0, LE8/e;->k:LXh/b;

    .line 345
    .line 346
    invoke-virtual {v4, v3}, LXh/b;->c(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    iget-object v3, p0, LE8/e;->b:Ls8/g;

    .line 350
    .line 351
    new-instance v4, Lt8/b;

    .line 352
    .line 353
    invoke-direct {v4, v0}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v3, v4}, Ls8/g;->c(Lt8/b;)V

    .line 357
    .line 358
    .line 359
    goto :goto_0

    .line 360
    :goto_2
    monitor-exit v3

    .line 361
    throw p0

    .line 362
    :cond_3
    iget-object p1, p0, LE8/e;->f:LG8/x;

    .line 363
    .line 364
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    if-eqz v0, :cond_4

    .line 369
    .line 370
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    const-string v0, "SELECT * FROM  downloadable_item "

    .line 375
    .line 376
    invoke-virtual {p1, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    :cond_4
    if-eqz v2, :cond_5

    .line 381
    .line 382
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    :cond_5
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 387
    .line 388
    invoke-virtual {p0, v1}, Ls8/g;->h(I)V

    .line 389
    .line 390
    .line 391
    return-void

    .line 392
    :pswitch_9
    invoke-virtual {p0}, LE8/e;->d()V

    .line 393
    .line 394
    .line 395
    return-void

    .line 396
    :pswitch_a
    iget p1, p0, LE8/e;->L:I

    .line 397
    .line 398
    if-lez p1, :cond_6

    .line 399
    .line 400
    iget-object v0, p0, LE8/e;->d:Ls8/a;

    .line 401
    .line 402
    new-instance v2, LB8/a;

    .line 403
    .line 404
    sget-object v3, LB8/a$a;->SERVER_ERROR_ITEMS:LB8/a$a;

    .line 405
    .line 406
    invoke-direct {v2, v3, p1}, LB8/a;-><init>(LB8/a$a;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v2}, Ls8/a;->b(LB8/a;)V

    .line 410
    .line 411
    .line 412
    iput v1, p0, LE8/e;->L:I

    .line 413
    .line 414
    :cond_6
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 415
    .line 416
    invoke-virtual {p0}, Ls8/g;->d()V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :pswitch_b
    iget v0, p1, LC8/h;->d:I

    .line 421
    .line 422
    if-lez v0, :cond_7

    .line 423
    .line 424
    iget-object v0, p0, LE8/e;->M:LHh/i;

    .line 425
    .line 426
    if-eqz v0, :cond_7

    .line 427
    .line 428
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 429
    .line 430
    .line 431
    :cond_7
    iget-object v0, p0, LE8/e;->b:Ls8/g;

    .line 432
    .line 433
    iget p1, p1, LC8/h;->d:I

    .line 434
    .line 435
    if-gtz p1, :cond_8

    .line 436
    .line 437
    invoke-virtual {v0}, Ls8/g;->d()V

    .line 438
    .line 439
    .line 440
    goto :goto_3

    .line 441
    :cond_8
    monitor-enter v0

    .line 442
    :try_start_2
    iget v1, v0, Ls8/g;->m:I

    .line 443
    .line 444
    add-int/2addr v1, p1

    .line 445
    iput v1, v0, Ls8/g;->m:I

    .line 446
    .line 447
    iget-object p1, v0, Ls8/g;->c:LIh/e$b;

    .line 448
    .line 449
    new-instance v1, Lw2/b;

    .line 450
    .line 451
    sget-object v3, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 452
    .line 453
    invoke-direct {v1, v2, v3}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    invoke-interface {p1, v1}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 460
    :goto_3
    invoke-virtual {p0}, LE8/e;->d()V

    .line 461
    .line 462
    .line 463
    return-void

    .line 464
    :catchall_2
    move-exception p0

    .line 465
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 466
    throw p0

    .line 467
    :pswitch_c
    iget-object v0, p1, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 468
    .line 469
    iget-object p1, p1, LC8/h;->b:Ljava/util/List;

    .line 470
    .line 471
    move-object v2, p1

    .line 472
    check-cast v2, Ljava/util/Collection;

    .line 473
    .line 474
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    if-nez v2, :cond_b

    .line 479
    .line 480
    iget-object v2, p0, LE8/e;->M:LHh/i;

    .line 481
    .line 482
    if-eqz v2, :cond_9

    .line 483
    .line 484
    invoke-static {v2}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 485
    .line 486
    .line 487
    :cond_9
    if-nez v0, :cond_a

    .line 488
    .line 489
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 490
    .line 491
    new-instance v0, Lt8/b;

    .line 492
    .line 493
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 498
    .line 499
    invoke-direct {v0, v2}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 500
    .line 501
    .line 502
    new-instance v2, Lt8/b;

    .line 503
    .line 504
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object p1

    .line 508
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 509
    .line 510
    invoke-direct {v2, p1}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {p0, v0, v2}, Ls8/g;->e(Lt8/b;Lt8/b;)V

    .line 514
    .line 515
    .line 516
    return-void

    .line 517
    :cond_a
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 518
    .line 519
    new-instance v2, Lt8/b;

    .line 520
    .line 521
    invoke-direct {v2, v0}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 522
    .line 523
    .line 524
    new-instance v0, Lt8/b;

    .line 525
    .line 526
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object p1

    .line 530
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 531
    .line 532
    invoke-direct {v0, p1}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {p0, v2, v0}, Ls8/g;->e(Lt8/b;Lt8/b;)V

    .line 536
    .line 537
    .line 538
    :cond_b
    :pswitch_d
    return-void

    .line 539
    :pswitch_e
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 540
    .line 541
    invoke-virtual {v0}, Lv8/b;->f()I

    .line 542
    .line 543
    .line 544
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 545
    .line 546
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 547
    .line 548
    .line 549
    invoke-virtual {p0}, LE8/e;->e()V

    .line 550
    .line 551
    .line 552
    iget-object v0, p0, LE8/e;->b:Ls8/g;

    .line 553
    .line 554
    iget v1, p1, LC8/h;->d:I

    .line 555
    .line 556
    invoke-virtual {v0, v1}, Ls8/g;->h(I)V

    .line 557
    .line 558
    .line 559
    iget p1, p1, LC8/h;->d:I

    .line 560
    .line 561
    if-lez p1, :cond_c

    .line 562
    .line 563
    invoke-virtual {p0}, LE8/e;->d()V

    .line 564
    .line 565
    .line 566
    return-void

    .line 567
    :cond_c
    iget-object p1, p0, LE8/e;->b:Ls8/g;

    .line 568
    .line 569
    invoke-static {p1}, Lzh/i;->h(Ljava/lang/Object;)LKh/n;

    .line 570
    .line 571
    .line 572
    move-result-object p1

    .line 573
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 574
    .line 575
    sget-object v1, LWh/a;->b:LOh/b;

    .line 576
    .line 577
    const-string v2, "unit is null"

    .line 578
    .line 579
    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    const-string v0, "scheduler is null"

    .line 583
    .line 584
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    new-instance v0, LKh/d;

    .line 588
    .line 589
    invoke-direct {v0, p1, v1}, LKh/d;-><init>(LKh/n;LOh/b;)V

    .line 590
    .line 591
    .line 592
    sget-object p1, LE8/f;->a:LE8/f;

    .line 593
    .line 594
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 595
    .line 596
    invoke-virtual {v0, p1, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    iput-object p1, p0, LE8/e;->M:LHh/i;

    .line 601
    .line 602
    return-void

    .line 603
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_d
    .end packed-switch
.end method

.method public b(Landroid/graphics/Bitmap;)V
    .locals 8

    .line 1
    sget-object v0, Lee/r;->v:Lge/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    int-to-float v2, v1

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/high16 v4, 0x41100000    # 9.0f

    .line 17
    .line 18
    mul-float/2addr v4, v2

    .line 19
    const/high16 v5, 0x41800000    # 16.0f

    .line 20
    .line 21
    div-float/2addr v4, v5

    .line 22
    const/high16 v5, 0x3f000000    # 0.5f

    .line 23
    .line 24
    add-float/2addr v4, v5

    .line 25
    float-to-int v4, v4

    .line 26
    sub-int v5, v4, v3

    .line 27
    .line 28
    int-to-float v5, v5

    .line 29
    const/high16 v6, 0x40000000    # 2.0f

    .line 30
    .line 31
    div-float/2addr v5, v6

    .line 32
    int-to-float v3, v3

    .line 33
    add-float/2addr v3, v5

    .line 34
    new-instance v6, Landroid/graphics/RectF;

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    invoke-direct {v6, v7, v5, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 47
    .line 48
    :cond_1
    invoke-static {v1, v4, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Landroid/graphics/Canvas;

    .line 53
    .line 54
    invoke-direct {v2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, p1, v0, v6, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    move-object v0, v1

    .line 61
    :goto_0
    iget-object p0, p0, LE8/c;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lee/r;

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-virtual {p0, v0, p1}, Lee/r;->c(Landroid/graphics/Bitmap;I)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
