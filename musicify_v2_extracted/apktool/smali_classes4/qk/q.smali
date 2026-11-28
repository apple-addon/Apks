.class public final Lqk/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqk/q$a;,
        Lqk/q$b;
    }
.end annotation


# static fields
.field public static final d:Ljava/util/logging/Logger;


# instance fields
.field public final a:Lwk/C;

.field public final b:Lqk/q$b;

.field public final c:Lqk/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lqk/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getLogger(Http2::class.java.name)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lqk/q;->d:Ljava/util/logging/Logger;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lwk/C;)V
    .locals 1

    .line 1
    const-string v0, "source"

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
    iput-object p1, p0, Lqk/q;->a:Lwk/C;

    .line 10
    .line 11
    new-instance v0, Lqk/q$b;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lqk/q$b;-><init>(Lwk/C;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lqk/q;->b:Lqk/q$b;

    .line 17
    .line 18
    new-instance p1, Lqk/d$a;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lqk/d$a;-><init>(Lqk/q$b;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lqk/q;->c:Lqk/d$a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(ZLqk/f$c;)Z
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/16 v3, 0x8

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    iget-object v5, v0, Lqk/q;->a:Lwk/C;

    .line 9
    .line 10
    const-wide/16 v6, 0x9

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v5, v6, v7}, Lwk/C;->p(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    invoke-static {v5}, Lkk/b;->t(Lwk/C;)I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/16 v7, 0x4000

    .line 20
    .line 21
    if-gt v6, v7, :cond_37

    .line 22
    .line 23
    invoke-virtual {v5}, Lwk/C;->c()B

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    and-int/lit16 v9, v9, 0xff

    .line 28
    .line 29
    invoke-virtual {v5}, Lwk/C;->c()B

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    and-int/lit16 v11, v10, 0xff

    .line 34
    .line 35
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 36
    .line 37
    .line 38
    move-result v12

    .line 39
    const v13, 0x7fffffff

    .line 40
    .line 41
    .line 42
    and-int v14, v12, v13

    .line 43
    .line 44
    sget-object v15, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 45
    .line 46
    move/from16 v16, v13

    .line 47
    .line 48
    sget-object v13, Lqk/q;->d:Ljava/util/logging/Logger;

    .line 49
    .line 50
    invoke-virtual {v13, v15}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    if-eqz v15, :cond_0

    .line 55
    .line 56
    sget-object v15, Lqk/e;->a:Lqk/e;

    .line 57
    .line 58
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-static {v4, v14, v6, v9, v11}, Lqk/e;->a(ZIIII)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v15

    .line 65
    invoke-virtual {v13, v15}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    const/4 v13, 0x4

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    if-ne v9, v13, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 75
    .line 76
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v2, "Expected a SETTINGS frame but was "

    .line 79
    .line 80
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sget-object v2, Lqk/e;->a:Lqk/e;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v2, Lqk/e;->c:[Ljava/lang/String;

    .line 89
    .line 90
    array-length v3, v2

    .line 91
    if-ge v9, v3, :cond_2

    .line 92
    .line 93
    aget-object v2, v2, v9

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v3, "0x%02x"

    .line 105
    .line 106
    invoke-static {v3, v2}, Lkk/b;->i(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v0

    .line 121
    :cond_3
    :goto_1
    const/4 v15, 0x3

    .line 122
    const/16 v17, 0x0

    .line 123
    .line 124
    const-wide/16 v7, 0x0

    .line 125
    .line 126
    const/16 v19, 0x6

    .line 127
    .line 128
    const/4 v2, 0x5

    .line 129
    packed-switch v9, :pswitch_data_0

    .line 130
    .line 131
    .line 132
    int-to-long v0, v6

    .line 133
    invoke-virtual {v5, v0, v1}, Lwk/C;->r(J)V

    .line 134
    .line 135
    .line 136
    return v4

    .line 137
    :pswitch_0
    if-ne v6, v13, :cond_7

    .line 138
    .line 139
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    int-to-long v2, v0

    .line 144
    const-wide/32 v5, 0x7fffffff

    .line 145
    .line 146
    .line 147
    and-long/2addr v2, v5

    .line 148
    cmp-long v0, v2, v7

    .line 149
    .line 150
    if-eqz v0, :cond_6

    .line 151
    .line 152
    if-nez v14, :cond_4

    .line 153
    .line 154
    iget-object v1, v1, Lqk/f$c;->b:Lqk/f;

    .line 155
    .line 156
    monitor-enter v1

    .line 157
    :try_start_1
    iget-wide v5, v1, Lqk/f;->W:J

    .line 158
    .line 159
    add-long/2addr v5, v2

    .line 160
    iput-wide v5, v1, Lqk/f;->W:J

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 163
    .line 164
    .line 165
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    .line 167
    monitor-exit v1

    .line 168
    return v4

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    monitor-exit v1

    .line 171
    throw v0

    .line 172
    :cond_4
    iget-object v1, v1, Lqk/f$c;->b:Lqk/f;

    .line 173
    .line 174
    invoke-virtual {v1, v14}, Lqk/f;->c(I)Lqk/r;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-eqz v1, :cond_29

    .line 179
    .line 180
    monitor-enter v1

    .line 181
    :try_start_2
    iget-wide v5, v1, Lqk/r;->f:J

    .line 182
    .line 183
    add-long/2addr v5, v2

    .line 184
    iput-wide v5, v1, Lqk/r;->f:J

    .line 185
    .line 186
    if-lez v0, :cond_5

    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 189
    .line 190
    .line 191
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 192
    .line 193
    monitor-exit v1

    .line 194
    return v4

    .line 195
    :catchall_1
    move-exception v0

    .line 196
    monitor-exit v1

    .line 197
    throw v0

    .line 198
    :cond_6
    new-instance v0, Ljava/io/IOException;

    .line 199
    .line 200
    const-string v1, "windowSizeIncrement was 0"

    .line 201
    .line 202
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw v0

    .line 206
    :cond_7
    new-instance v0, Ljava/io/IOException;

    .line 207
    .line 208
    const-string v1, "TYPE_WINDOW_UPDATE length !=4: "

    .line 209
    .line 210
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v0

    .line 218
    :pswitch_1
    if-lt v6, v3, :cond_e

    .line 219
    .line 220
    if-nez v14, :cond_d

    .line 221
    .line 222
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    sub-int/2addr v6, v3

    .line 231
    sget-object v3, Lqk/b;->Companion:Lqk/b$a;

    .line 232
    .line 233
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-static {}, Lqk/b;->values()[Lqk/b;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    array-length v7, v3

    .line 241
    const/4 v8, 0x0

    .line 242
    :goto_2
    if-ge v8, v7, :cond_9

    .line 243
    .line 244
    aget-object v9, v3, v8

    .line 245
    .line 246
    invoke-virtual {v9}, Lqk/b;->a()I

    .line 247
    .line 248
    .line 249
    move-result v10

    .line 250
    if-ne v10, v2, :cond_8

    .line 251
    .line 252
    move-object/from16 v17, v9

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_8
    add-int/2addr v8, v4

    .line 256
    goto :goto_2

    .line 257
    :cond_9
    :goto_3
    if-eqz v17, :cond_c

    .line 258
    .line 259
    sget-object v2, Lwk/i;->d:Lwk/i;

    .line 260
    .line 261
    if-lez v6, :cond_a

    .line 262
    .line 263
    int-to-long v2, v6

    .line 264
    invoke-virtual {v5, v2, v3}, Lwk/C;->h(J)Lwk/i;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    :cond_a
    const-string v3, "debugData"

    .line 269
    .line 270
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v2}, Lwk/i;->n()I

    .line 274
    .line 275
    .line 276
    iget-object v2, v1, Lqk/f$c;->b:Lqk/f;

    .line 277
    .line 278
    monitor-enter v2

    .line 279
    :try_start_3
    iget-object v3, v2, Lqk/f;->b:Ljava/util/LinkedHashMap;

    .line 280
    .line 281
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    const/4 v5, 0x0

    .line 286
    new-array v6, v5, [Lqk/r;

    .line 287
    .line 288
    invoke-interface {v3, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    iput-boolean v4, v2, Lqk/f;->f:Z

    .line 293
    .line 294
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 295
    .line 296
    monitor-exit v2

    .line 297
    check-cast v3, [Lqk/r;

    .line 298
    .line 299
    array-length v2, v3

    .line 300
    const/4 v8, 0x0

    .line 301
    :goto_4
    if-ge v8, v2, :cond_29

    .line 302
    .line 303
    aget-object v5, v3, v8

    .line 304
    .line 305
    iget v6, v5, Lqk/r;->a:I

    .line 306
    .line 307
    if-le v6, v0, :cond_b

    .line 308
    .line 309
    invoke-virtual {v5}, Lqk/r;->g()Z

    .line 310
    .line 311
    .line 312
    move-result v6

    .line 313
    if-eqz v6, :cond_b

    .line 314
    .line 315
    sget-object v6, Lqk/b;->REFUSED_STREAM:Lqk/b;

    .line 316
    .line 317
    invoke-virtual {v5, v6}, Lqk/r;->j(Lqk/b;)V

    .line 318
    .line 319
    .line 320
    iget-object v6, v1, Lqk/f$c;->b:Lqk/f;

    .line 321
    .line 322
    iget v5, v5, Lqk/r;->a:I

    .line 323
    .line 324
    invoke-virtual {v6, v5}, Lqk/f;->h(I)Lqk/r;

    .line 325
    .line 326
    .line 327
    :cond_b
    add-int/2addr v8, v4

    .line 328
    goto :goto_4

    .line 329
    :catchall_2
    move-exception v0

    .line 330
    monitor-exit v2

    .line 331
    throw v0

    .line 332
    :cond_c
    new-instance v0, Ljava/io/IOException;

    .line 333
    .line 334
    const-string v1, "TYPE_GOAWAY unexpected error code: "

    .line 335
    .line 336
    invoke-static {v2, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw v0

    .line 344
    :cond_d
    new-instance v0, Ljava/io/IOException;

    .line 345
    .line 346
    const-string v1, "TYPE_GOAWAY streamId != 0"

    .line 347
    .line 348
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    throw v0

    .line 352
    :cond_e
    new-instance v0, Ljava/io/IOException;

    .line 353
    .line 354
    const-string v1, "TYPE_GOAWAY length < 8: "

    .line 355
    .line 356
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw v0

    .line 364
    :pswitch_2
    if-ne v6, v3, :cond_14

    .line 365
    .line 366
    if-nez v14, :cond_13

    .line 367
    .line 368
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    and-int/lit8 v3, v10, 0x1

    .line 377
    .line 378
    if-eqz v3, :cond_12

    .line 379
    .line 380
    iget-object v1, v1, Lqk/f$c;->b:Lqk/f;

    .line 381
    .line 382
    monitor-enter v1

    .line 383
    const-wide/16 v2, 0x1

    .line 384
    .line 385
    if-eq v0, v4, :cond_11

    .line 386
    .line 387
    const/4 v5, 0x2

    .line 388
    if-eq v0, v5, :cond_10

    .line 389
    .line 390
    if-eq v0, v15, :cond_f

    .line 391
    .line 392
    :goto_5
    :try_start_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 393
    .line 394
    goto :goto_6

    .line 395
    :catchall_3
    move-exception v0

    .line 396
    goto :goto_7

    .line 397
    :cond_f
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 398
    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_10
    iget-wide v5, v1, Lqk/f;->H:J

    .line 402
    .line 403
    add-long/2addr v5, v2

    .line 404
    iput-wide v5, v1, Lqk/f;->H:J

    .line 405
    .line 406
    goto :goto_6

    .line 407
    :cond_11
    iget-wide v5, v1, Lqk/f;->x:J

    .line 408
    .line 409
    add-long/2addr v5, v2

    .line 410
    iput-wide v5, v1, Lqk/f;->x:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 411
    .line 412
    :goto_6
    monitor-exit v1

    .line 413
    return v4

    .line 414
    :goto_7
    monitor-exit v1

    .line 415
    throw v0

    .line 416
    :cond_12
    iget-object v3, v1, Lqk/f$c;->b:Lqk/f;

    .line 417
    .line 418
    iget-object v3, v3, Lqk/f;->h:Lmk/c;

    .line 419
    .line 420
    new-instance v5, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 423
    .line 424
    .line 425
    iget-object v6, v1, Lqk/f$c;->b:Lqk/f;

    .line 426
    .line 427
    iget-object v6, v6, Lqk/f;->c:Ljava/lang/String;

    .line 428
    .line 429
    const-string v9, " ping"

    .line 430
    .line 431
    invoke-static {v5, v6, v9}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v5

    .line 435
    iget-object v1, v1, Lqk/f$c;->b:Lqk/f;

    .line 436
    .line 437
    new-instance v6, Lqk/i;

    .line 438
    .line 439
    invoke-direct {v6, v5, v1, v0, v2}, Lqk/i;-><init>(Ljava/lang/String;Lqk/f;II)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v3, v6, v7, v8}, Lmk/c;->c(Lmk/a;J)V

    .line 443
    .line 444
    .line 445
    return v4

    .line 446
    :cond_13
    new-instance v0, Ljava/io/IOException;

    .line 447
    .line 448
    const-string v1, "TYPE_PING streamId != 0"

    .line 449
    .line 450
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    throw v0

    .line 454
    :cond_14
    new-instance v0, Ljava/io/IOException;

    .line 455
    .line 456
    const-string v1, "TYPE_PING length != 8: "

    .line 457
    .line 458
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    throw v0

    .line 466
    :pswitch_3
    if-eqz v14, :cond_16

    .line 467
    .line 468
    and-int/lit8 v2, v10, 0x8

    .line 469
    .line 470
    if-eqz v2, :cond_15

    .line 471
    .line 472
    invoke-virtual {v5}, Lwk/C;->c()B

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    and-int/lit16 v8, v2, 0xff

    .line 477
    .line 478
    goto :goto_8

    .line 479
    :cond_15
    const/4 v8, 0x0

    .line 480
    :goto_8
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 481
    .line 482
    .line 483
    move-result v2

    .line 484
    and-int v2, v2, v16

    .line 485
    .line 486
    sub-int/2addr v6, v13

    .line 487
    invoke-static {v6, v11, v8}, Lqk/q$a;->a(III)I

    .line 488
    .line 489
    .line 490
    move-result v3

    .line 491
    invoke-virtual {v0, v3, v8, v11, v14}, Lqk/q;->b(IIII)Ljava/util/List;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {v1, v2, v0}, Lqk/f$c;->c(ILjava/util/List;)V

    .line 496
    .line 497
    .line 498
    return v4

    .line 499
    :cond_16
    new-instance v0, Ljava/io/IOException;

    .line 500
    .line 501
    const-string v1, "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"

    .line 502
    .line 503
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    throw v0

    .line 507
    :pswitch_4
    if-nez v14, :cond_25

    .line 508
    .line 509
    and-int/lit8 v0, v10, 0x1

    .line 510
    .line 511
    if-eqz v0, :cond_18

    .line 512
    .line 513
    if-nez v6, :cond_17

    .line 514
    .line 515
    goto/16 :goto_d

    .line 516
    .line 517
    :cond_17
    new-instance v0, Ljava/io/IOException;

    .line 518
    .line 519
    const-string v1, "FRAME_SIZE_ERROR ack frame should be empty!"

    .line 520
    .line 521
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    throw v0

    .line 525
    :cond_18
    rem-int/lit8 v0, v6, 0x6

    .line 526
    .line 527
    if-nez v0, :cond_24

    .line 528
    .line 529
    new-instance v0, Lqk/v;

    .line 530
    .line 531
    invoke-direct {v0}, Lqk/v;-><init>()V

    .line 532
    .line 533
    .line 534
    const/4 v3, 0x0

    .line 535
    invoke-static {v3, v6}, Lui/j;->n(II)Lui/f;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    move/from16 v6, v19

    .line 540
    .line 541
    invoke-static {v6, v3}, Lui/j;->m(ILui/f;)Lui/d;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    iget v6, v3, Lui/d;->a:I

    .line 546
    .line 547
    iget v9, v3, Lui/d;->b:I

    .line 548
    .line 549
    iget v3, v3, Lui/d;->c:I

    .line 550
    .line 551
    if-lez v3, :cond_19

    .line 552
    .line 553
    if-le v6, v9, :cond_1a

    .line 554
    .line 555
    :cond_19
    if-gez v3, :cond_23

    .line 556
    .line 557
    if-gt v9, v6, :cond_23

    .line 558
    .line 559
    :cond_1a
    :goto_9
    invoke-virtual {v5}, Lwk/C;->l()S

    .line 560
    .line 561
    .line 562
    move-result v10

    .line 563
    sget-object v11, Lkk/b;->a:[B

    .line 564
    .line 565
    const v11, 0xffff

    .line 566
    .line 567
    .line 568
    and-int/2addr v10, v11

    .line 569
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 570
    .line 571
    .line 572
    move-result v11

    .line 573
    const/4 v12, 0x2

    .line 574
    if-eq v10, v12, :cond_20

    .line 575
    .line 576
    if-eq v10, v15, :cond_1f

    .line 577
    .line 578
    if-eq v10, v13, :cond_1d

    .line 579
    .line 580
    if-eq v10, v2, :cond_1b

    .line 581
    .line 582
    const/16 v14, 0x4000

    .line 583
    .line 584
    goto :goto_a

    .line 585
    :cond_1b
    const/16 v14, 0x4000

    .line 586
    .line 587
    if-lt v11, v14, :cond_1c

    .line 588
    .line 589
    const v12, 0xffffff

    .line 590
    .line 591
    .line 592
    if-gt v11, v12, :cond_1c

    .line 593
    .line 594
    goto :goto_a

    .line 595
    :cond_1c
    new-instance v0, Ljava/io/IOException;

    .line 596
    .line 597
    const-string v1, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "

    .line 598
    .line 599
    invoke-static {v11, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    throw v0

    .line 607
    :cond_1d
    const/16 v14, 0x4000

    .line 608
    .line 609
    if-ltz v11, :cond_1e

    .line 610
    .line 611
    const/4 v10, 0x7

    .line 612
    goto :goto_a

    .line 613
    :cond_1e
    new-instance v0, Ljava/io/IOException;

    .line 614
    .line 615
    const-string v1, "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"

    .line 616
    .line 617
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    throw v0

    .line 621
    :cond_1f
    const/16 v14, 0x4000

    .line 622
    .line 623
    move v10, v13

    .line 624
    goto :goto_a

    .line 625
    :cond_20
    const/16 v14, 0x4000

    .line 626
    .line 627
    if-eqz v11, :cond_22

    .line 628
    .line 629
    if-ne v11, v4, :cond_21

    .line 630
    .line 631
    goto :goto_a

    .line 632
    :cond_21
    new-instance v0, Ljava/io/IOException;

    .line 633
    .line 634
    const-string v1, "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"

    .line 635
    .line 636
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    throw v0

    .line 640
    :cond_22
    :goto_a
    invoke-virtual {v0, v10, v11}, Lqk/v;->c(II)V

    .line 641
    .line 642
    .line 643
    if-eq v6, v9, :cond_23

    .line 644
    .line 645
    add-int/2addr v6, v3

    .line 646
    goto :goto_9

    .line 647
    :cond_23
    iget-object v2, v1, Lqk/f$c;->b:Lqk/f;

    .line 648
    .line 649
    iget-object v3, v2, Lqk/f;->h:Lmk/c;

    .line 650
    .line 651
    new-instance v5, Ljava/lang/StringBuilder;

    .line 652
    .line 653
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 654
    .line 655
    .line 656
    iget-object v2, v2, Lqk/f;->c:Ljava/lang/String;

    .line 657
    .line 658
    const-string v6, " applyAndAckSettings"

    .line 659
    .line 660
    invoke-static {v5, v2, v6}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v2

    .line 664
    new-instance v5, Lqk/j;

    .line 665
    .line 666
    invoke-direct {v5, v2, v1, v0}, Lqk/j;-><init>(Ljava/lang/String;Lqk/f$c;Lqk/v;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v3, v5, v7, v8}, Lmk/c;->c(Lmk/a;J)V

    .line 670
    .line 671
    .line 672
    return v4

    .line 673
    :cond_24
    new-instance v0, Ljava/io/IOException;

    .line 674
    .line 675
    const-string v1, "TYPE_SETTINGS length % 6 != 0: "

    .line 676
    .line 677
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    throw v0

    .line 685
    :cond_25
    new-instance v0, Ljava/io/IOException;

    .line 686
    .line 687
    const-string v1, "TYPE_SETTINGS streamId != 0"

    .line 688
    .line 689
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    throw v0

    .line 693
    :pswitch_5
    if-ne v6, v13, :cond_2c

    .line 694
    .line 695
    if-eqz v14, :cond_2b

    .line 696
    .line 697
    invoke-virtual {v5}, Lwk/C;->i()I

    .line 698
    .line 699
    .line 700
    move-result v0

    .line 701
    sget-object v2, Lqk/b;->Companion:Lqk/b$a;

    .line 702
    .line 703
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 704
    .line 705
    .line 706
    invoke-static {}, Lqk/b;->values()[Lqk/b;

    .line 707
    .line 708
    .line 709
    move-result-object v2

    .line 710
    array-length v3, v2

    .line 711
    const/4 v5, 0x0

    .line 712
    :goto_b
    if-ge v5, v3, :cond_27

    .line 713
    .line 714
    aget-object v6, v2, v5

    .line 715
    .line 716
    invoke-virtual {v6}, Lqk/b;->a()I

    .line 717
    .line 718
    .line 719
    move-result v9

    .line 720
    if-ne v9, v0, :cond_26

    .line 721
    .line 722
    goto :goto_c

    .line 723
    :cond_26
    add-int/2addr v5, v4

    .line 724
    goto :goto_b

    .line 725
    :cond_27
    move-object/from16 v6, v17

    .line 726
    .line 727
    :goto_c
    if-eqz v6, :cond_2a

    .line 728
    .line 729
    iget-object v0, v1, Lqk/f$c;->b:Lqk/f;

    .line 730
    .line 731
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 732
    .line 733
    .line 734
    if-eqz v14, :cond_28

    .line 735
    .line 736
    and-int/lit8 v1, v12, 0x1

    .line 737
    .line 738
    if-nez v1, :cond_28

    .line 739
    .line 740
    new-instance v1, Ljava/lang/StringBuilder;

    .line 741
    .line 742
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 743
    .line 744
    .line 745
    iget-object v2, v0, Lqk/f;->c:Ljava/lang/String;

    .line 746
    .line 747
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 748
    .line 749
    .line 750
    const/16 v2, 0x5b

    .line 751
    .line 752
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 753
    .line 754
    .line 755
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    const-string v2, "] onReset"

    .line 759
    .line 760
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    new-instance v2, Lqk/n;

    .line 768
    .line 769
    invoke-direct {v2, v1, v0, v14, v6}, Lqk/n;-><init>(Ljava/lang/String;Lqk/f;ILqk/b;)V

    .line 770
    .line 771
    .line 772
    iget-object v0, v0, Lqk/f;->j:Lmk/c;

    .line 773
    .line 774
    invoke-virtual {v0, v2, v7, v8}, Lmk/c;->c(Lmk/a;J)V

    .line 775
    .line 776
    .line 777
    return v4

    .line 778
    :cond_28
    invoke-virtual {v0, v14}, Lqk/f;->h(I)Lqk/r;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    if-eqz v0, :cond_29

    .line 783
    .line 784
    invoke-virtual {v0, v6}, Lqk/r;->j(Lqk/b;)V

    .line 785
    .line 786
    .line 787
    :cond_29
    :goto_d
    return v4

    .line 788
    :cond_2a
    new-instance v1, Ljava/io/IOException;

    .line 789
    .line 790
    const-string v2, "TYPE_RST_STREAM unexpected error code: "

    .line 791
    .line 792
    invoke-static {v0, v2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 797
    .line 798
    .line 799
    throw v1

    .line 800
    :cond_2b
    new-instance v0, Ljava/io/IOException;

    .line 801
    .line 802
    const-string v1, "TYPE_RST_STREAM streamId == 0"

    .line 803
    .line 804
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    throw v0

    .line 808
    :cond_2c
    new-instance v0, Ljava/io/IOException;

    .line 809
    .line 810
    const-string v1, "TYPE_RST_STREAM length: "

    .line 811
    .line 812
    const-string v2, " != 4"

    .line 813
    .line 814
    invoke-static {v6, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v1

    .line 818
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    throw v0

    .line 822
    :pswitch_6
    if-ne v6, v2, :cond_2e

    .line 823
    .line 824
    if-eqz v14, :cond_2d

    .line 825
    .line 826
    invoke-virtual {v0, v1, v14}, Lqk/q;->c(Lqk/f$c;I)V

    .line 827
    .line 828
    .line 829
    return v4

    .line 830
    :cond_2d
    new-instance v0, Ljava/io/IOException;

    .line 831
    .line 832
    const-string v1, "TYPE_PRIORITY streamId == 0"

    .line 833
    .line 834
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    throw v0

    .line 838
    :cond_2e
    new-instance v0, Ljava/io/IOException;

    .line 839
    .line 840
    const-string v1, "TYPE_PRIORITY length: "

    .line 841
    .line 842
    const-string v2, " != 5"

    .line 843
    .line 844
    invoke-static {v6, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v1

    .line 848
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    throw v0

    .line 852
    :pswitch_7
    if-eqz v14, :cond_32

    .line 853
    .line 854
    and-int/lit8 v2, v10, 0x1

    .line 855
    .line 856
    if-eqz v2, :cond_2f

    .line 857
    .line 858
    move v2, v4

    .line 859
    goto :goto_e

    .line 860
    :cond_2f
    const/4 v2, 0x0

    .line 861
    :goto_e
    and-int/2addr v3, v10

    .line 862
    if-eqz v3, :cond_30

    .line 863
    .line 864
    invoke-virtual {v5}, Lwk/C;->c()B

    .line 865
    .line 866
    .line 867
    move-result v3

    .line 868
    and-int/lit16 v8, v3, 0xff

    .line 869
    .line 870
    goto :goto_f

    .line 871
    :cond_30
    const/4 v8, 0x0

    .line 872
    :goto_f
    and-int/lit8 v3, v10, 0x20

    .line 873
    .line 874
    if-eqz v3, :cond_31

    .line 875
    .line 876
    invoke-virtual {v0, v1, v14}, Lqk/q;->c(Lqk/f$c;I)V

    .line 877
    .line 878
    .line 879
    add-int/lit8 v6, v6, -0x5

    .line 880
    .line 881
    :cond_31
    invoke-static {v6, v11, v8}, Lqk/q$a;->a(III)I

    .line 882
    .line 883
    .line 884
    move-result v3

    .line 885
    invoke-virtual {v0, v3, v8, v11, v14}, Lqk/q;->b(IIII)Ljava/util/List;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    invoke-virtual {v1, v14, v0, v2}, Lqk/f$c;->b(ILjava/util/List;Z)V

    .line 890
    .line 891
    .line 892
    return v4

    .line 893
    :cond_32
    new-instance v0, Ljava/io/IOException;

    .line 894
    .line 895
    const-string v1, "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"

    .line 896
    .line 897
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    throw v0

    .line 901
    :pswitch_8
    if-eqz v14, :cond_36

    .line 902
    .line 903
    and-int/lit8 v0, v10, 0x1

    .line 904
    .line 905
    if-eqz v0, :cond_33

    .line 906
    .line 907
    move v0, v4

    .line 908
    goto :goto_10

    .line 909
    :cond_33
    const/4 v0, 0x0

    .line 910
    :goto_10
    and-int/lit8 v2, v10, 0x20

    .line 911
    .line 912
    if-nez v2, :cond_35

    .line 913
    .line 914
    and-int/lit8 v2, v10, 0x8

    .line 915
    .line 916
    if-eqz v2, :cond_34

    .line 917
    .line 918
    invoke-virtual {v5}, Lwk/C;->c()B

    .line 919
    .line 920
    .line 921
    move-result v2

    .line 922
    and-int/lit16 v8, v2, 0xff

    .line 923
    .line 924
    goto :goto_11

    .line 925
    :cond_34
    const/4 v8, 0x0

    .line 926
    :goto_11
    invoke-static {v6, v11, v8}, Lqk/q$a;->a(III)I

    .line 927
    .line 928
    .line 929
    move-result v2

    .line 930
    invoke-virtual {v1, v0, v14, v5, v2}, Lqk/f$c;->a(ZILwk/C;I)V

    .line 931
    .line 932
    .line 933
    int-to-long v0, v8

    .line 934
    invoke-virtual {v5, v0, v1}, Lwk/C;->r(J)V

    .line 935
    .line 936
    .line 937
    return v4

    .line 938
    :cond_35
    new-instance v0, Ljava/io/IOException;

    .line 939
    .line 940
    const-string v1, "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"

    .line 941
    .line 942
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 943
    .line 944
    .line 945
    throw v0

    .line 946
    :cond_36
    new-instance v0, Ljava/io/IOException;

    .line 947
    .line 948
    const-string v1, "PROTOCOL_ERROR: TYPE_DATA streamId == 0"

    .line 949
    .line 950
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 951
    .line 952
    .line 953
    throw v0

    .line 954
    :cond_37
    new-instance v0, Ljava/io/IOException;

    .line 955
    .line 956
    const-string v1, "FRAME_SIZE_ERROR: "

    .line 957
    .line 958
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    throw v0

    .line 966
    :catch_0
    const/16 v18, 0x0

    .line 967
    .line 968
    return v18

    .line 969
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(IIII)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII)",
            "Ljava/util/List<",
            "Lqk/c;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    const/16 v2, 0x80

    .line 6
    .line 7
    iget-object v3, p0, Lqk/q;->b:Lqk/q$b;

    .line 8
    .line 9
    iput p1, v3, Lqk/q$b;->e:I

    .line 10
    .line 11
    iput p1, v3, Lqk/q$b;->b:I

    .line 12
    .line 13
    iput p2, v3, Lqk/q$b;->f:I

    .line 14
    .line 15
    iput p3, v3, Lqk/q$b;->c:I

    .line 16
    .line 17
    iput p4, v3, Lqk/q$b;->d:I

    .line 18
    .line 19
    :cond_0
    :goto_0
    iget-object p1, p0, Lqk/q;->c:Lqk/d$a;

    .line 20
    .line 21
    iget-object p2, p1, Lqk/d$a;->c:Lwk/C;

    .line 22
    .line 23
    invoke-virtual {p2}, Lwk/C;->a()Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    iget-object p4, p1, Lqk/d$a;->b:Ljava/util/ArrayList;

    .line 28
    .line 29
    if-nez p3, :cond_c

    .line 30
    .line 31
    invoke-virtual {p2}, Lwk/C;->c()B

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    sget-object p3, Lkk/b;->a:[B

    .line 36
    .line 37
    and-int/lit16 p3, p2, 0xff

    .line 38
    .line 39
    if-eq p3, v2, :cond_b

    .line 40
    .line 41
    and-int/lit16 v3, p2, 0x80

    .line 42
    .line 43
    if-ne v3, v2, :cond_3

    .line 44
    .line 45
    const/16 p2, 0x7f

    .line 46
    .line 47
    invoke-virtual {p1, p3, p2}, Lqk/d$a;->e(II)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    add-int/lit8 p3, p2, -0x1

    .line 52
    .line 53
    if-ltz p3, :cond_1

    .line 54
    .line 55
    sget-object v3, Lqk/d;->a:[Lqk/c;

    .line 56
    .line 57
    array-length v4, v3

    .line 58
    add-int/lit8 v4, v4, -0x1

    .line 59
    .line 60
    if-gt p3, v4, :cond_1

    .line 61
    .line 62
    aget-object p1, v3, p3

    .line 63
    .line 64
    invoke-virtual {p4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sget-object v3, Lqk/d;->a:[Lqk/c;

    .line 69
    .line 70
    array-length v3, v3

    .line 71
    sub-int/2addr p3, v3

    .line 72
    iget v3, p1, Lqk/d$a;->e:I

    .line 73
    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    add-int/2addr v3, p3

    .line 77
    if-ltz v3, :cond_2

    .line 78
    .line 79
    iget-object p1, p1, Lqk/d$a;->d:[Lqk/c;

    .line 80
    .line 81
    array-length p3, p1

    .line 82
    if-ge v3, p3, :cond_2

    .line 83
    .line 84
    aget-object p1, p1, v3

    .line 85
    .line 86
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 94
    .line 95
    const-string p1, "Header index too large "

    .line 96
    .line 97
    invoke-static {p2, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0

    .line 105
    :cond_3
    if-ne p3, v1, :cond_4

    .line 106
    .line 107
    sget-object p2, Lqk/d;->a:[Lqk/c;

    .line 108
    .line 109
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-static {p2}, Lqk/d;->a(Lwk/i;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    new-instance p4, Lqk/c;

    .line 121
    .line 122
    invoke-direct {p4, p2, p3}, Lqk/c;-><init>(Lwk/i;Lwk/i;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p4}, Lqk/d$a;->c(Lqk/c;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    and-int/lit8 v3, p2, 0x40

    .line 130
    .line 131
    if-ne v3, v1, :cond_5

    .line 132
    .line 133
    const/16 p2, 0x3f

    .line 134
    .line 135
    invoke-virtual {p1, p3, p2}, Lqk/d$a;->e(II)I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    add-int/lit8 p2, p2, -0x1

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Lqk/d$a;->b(I)Lwk/i;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    new-instance p4, Lqk/c;

    .line 150
    .line 151
    invoke-direct {p4, p2, p3}, Lqk/c;-><init>(Lwk/i;Lwk/i;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p4}, Lqk/d$a;->c(Lqk/c;)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_5
    and-int/2addr p2, v0

    .line 160
    if-ne p2, v0, :cond_8

    .line 161
    .line 162
    const/16 p2, 0x1f

    .line 163
    .line 164
    invoke-virtual {p1, p3, p2}, Lqk/d$a;->e(II)I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    iput p2, p1, Lqk/d$a;->a:I

    .line 169
    .line 170
    if-ltz p2, :cond_7

    .line 171
    .line 172
    const/16 p3, 0x1000

    .line 173
    .line 174
    if-gt p2, p3, :cond_7

    .line 175
    .line 176
    iget p3, p1, Lqk/d$a;->g:I

    .line 177
    .line 178
    if-ge p2, p3, :cond_0

    .line 179
    .line 180
    if-nez p2, :cond_6

    .line 181
    .line 182
    iget-object p2, p1, Lqk/d$a;->d:[Lqk/c;

    .line 183
    .line 184
    const/4 p3, 0x0

    .line 185
    invoke-static {p2, p3}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 186
    .line 187
    .line 188
    iget-object p2, p1, Lqk/d$a;->d:[Lqk/c;

    .line 189
    .line 190
    array-length p2, p2

    .line 191
    add-int/lit8 p2, p2, -0x1

    .line 192
    .line 193
    iput p2, p1, Lqk/d$a;->e:I

    .line 194
    .line 195
    const/4 p2, 0x0

    .line 196
    iput p2, p1, Lqk/d$a;->f:I

    .line 197
    .line 198
    iput p2, p1, Lqk/d$a;->g:I

    .line 199
    .line 200
    goto/16 :goto_0

    .line 201
    .line 202
    :cond_6
    sub-int/2addr p3, p2

    .line 203
    invoke-virtual {p1, p3}, Lqk/d$a;->a(I)I

    .line 204
    .line 205
    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_7
    new-instance p0, Ljava/io/IOException;

    .line 209
    .line 210
    new-instance p2, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    const-string p3, "Invalid dynamic table size update "

    .line 213
    .line 214
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    iget p1, p1, Lqk/d$a;->a:I

    .line 218
    .line 219
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p0

    .line 230
    :cond_8
    const/16 p2, 0x10

    .line 231
    .line 232
    if-eq p3, p2, :cond_a

    .line 233
    .line 234
    if-nez p3, :cond_9

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_9
    const/16 p2, 0xf

    .line 238
    .line 239
    invoke-virtual {p1, p3, p2}, Lqk/d$a;->e(II)I

    .line 240
    .line 241
    .line 242
    move-result p2

    .line 243
    add-int/lit8 p2, p2, -0x1

    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lqk/d$a;->b(I)Lwk/i;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    new-instance p3, Lqk/c;

    .line 254
    .line 255
    invoke-direct {p3, p2, p1}, Lqk/c;-><init>(Lwk/i;Lwk/i;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    goto/16 :goto_0

    .line 262
    .line 263
    :cond_a
    :goto_1
    sget-object p2, Lqk/d;->a:[Lqk/c;

    .line 264
    .line 265
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    invoke-static {p2}, Lqk/d;->a(Lwk/i;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1}, Lqk/d$a;->d()Lwk/i;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    new-instance p3, Lqk/c;

    .line 277
    .line 278
    invoke-direct {p3, p2, p1}, Lqk/c;-><init>(Lwk/i;Lwk/i;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    goto/16 :goto_0

    .line 285
    .line 286
    :cond_b
    new-instance p0, Ljava/io/IOException;

    .line 287
    .line 288
    const-string p1, "index == 0"

    .line 289
    .line 290
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p0

    .line 294
    :cond_c
    invoke-static {p4}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    invoke-virtual {p4}, Ljava/util/ArrayList;->clear()V

    .line 299
    .line 300
    .line 301
    return-object p0
.end method

.method public final c(Lqk/f$c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqk/q;->a:Lwk/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/C;->i()I

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lwk/C;->c()B

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkk/b;->a:[B

    .line 10
    .line 11
    return-void
.end method

.method public final close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqk/q;->a:Lwk/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/C;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
