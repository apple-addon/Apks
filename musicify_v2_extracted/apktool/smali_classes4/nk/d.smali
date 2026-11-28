.class public final Lnk/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lnk/k;

.field public final b:Ljk/a;

.field public final c:Lnk/e;

.field public final d:Ljk/p;

.field public e:Lnk/m$a;

.field public f:Lnk/m;

.field public g:I

.field public h:I

.field public i:I

.field public j:Ljk/G;


# direct methods
.method public constructor <init>(Lnk/k;Ljk/a;Lnk/e;Ljk/p;)V
    .locals 1

    .line 1
    const-string v0, "connectionPool"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "call"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventListener"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lnk/d;->a:Lnk/k;

    .line 20
    .line 21
    iput-object p2, p0, Lnk/d;->b:Ljk/a;

    .line 22
    .line 23
    iput-object p3, p0, Lnk/d;->c:Lnk/e;

    .line 24
    .line 25
    iput-object p4, p0, Lnk/d;->d:Ljk/p;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(IIIZZ)Lnk/g;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    :cond_0
    :goto_0
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 3
    .line 4
    iget-boolean v1, v1, Lnk/e;->H:Z

    .line 5
    .line 6
    if-nez v1, :cond_25

    .line 7
    .line 8
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 9
    .line 10
    iget-object v1, v1, Lnk/e;->j:Lnk/g;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_6

    .line 14
    .line 15
    monitor-enter v1

    .line 16
    :try_start_0
    iget-boolean v3, v1, Lnk/g;->j:Z

    .line 17
    .line 18
    if-nez v3, :cond_2

    .line 19
    .line 20
    iget-object v3, v1, Lnk/g;->b:Ljk/G;

    .line 21
    .line 22
    iget-object v3, v3, Ljk/G;->a:Ljk/a;

    .line 23
    .line 24
    iget-object v3, v3, Ljk/a;->i:Ljk/u;

    .line 25
    .line 26
    invoke-virtual {p0, v3}, Lnk/d;->b(Ljk/u;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v3, v2

    .line 34
    goto :goto_2

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p0, v0

    .line 37
    goto :goto_4

    .line 38
    :cond_2
    :goto_1
    iget-object v3, p0, Lnk/d;->c:Lnk/e;

    .line 39
    .line 40
    invoke-virtual {v3}, Lnk/e;->i()Ljava/net/Socket;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :goto_2
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    monitor-exit v1

    .line 47
    iget-object v4, p0, Lnk/d;->c:Lnk/e;

    .line 48
    .line 49
    iget-object v4, v4, Lnk/e;->j:Lnk/g;

    .line 50
    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    if-nez v3, :cond_3

    .line 54
    .line 55
    :goto_3
    move/from16 v2, p5

    .line 56
    .line 57
    goto/16 :goto_11

    .line 58
    .line 59
    :cond_3
    const-string p0, "Check failed."

    .line 60
    .line 61
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_4
    if-eqz v3, :cond_5

    .line 68
    .line 69
    invoke-static {v3}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    iget-object v3, p0, Lnk/d;->d:Ljk/p;

    .line 73
    .line 74
    iget-object v4, p0, Lnk/d;->c:Lnk/e;

    .line 75
    .line 76
    invoke-virtual {v3, v4, v1}, Ljk/p;->connectionReleased(Ljk/e;Ljk/j;)V

    .line 77
    .line 78
    .line 79
    goto :goto_5

    .line 80
    :goto_4
    monitor-exit v1

    .line 81
    throw p0

    .line 82
    :cond_6
    :goto_5
    const/4 v1, 0x0

    .line 83
    iput v1, p0, Lnk/d;->g:I

    .line 84
    .line 85
    iput v1, p0, Lnk/d;->h:I

    .line 86
    .line 87
    iput v1, p0, Lnk/d;->i:I

    .line 88
    .line 89
    iget-object v3, p0, Lnk/d;->a:Lnk/k;

    .line 90
    .line 91
    iget-object v4, p0, Lnk/d;->b:Ljk/a;

    .line 92
    .line 93
    iget-object v5, p0, Lnk/d;->c:Lnk/e;

    .line 94
    .line 95
    invoke-virtual {v3, v4, v5, v2, v1}, Lnk/k;->a(Ljk/a;Lnk/e;Ljava/util/ArrayList;Z)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_7

    .line 100
    .line 101
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 102
    .line 103
    iget-object v1, v1, Lnk/e;->j:Lnk/g;

    .line 104
    .line 105
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, Lnk/d;->d:Ljk/p;

    .line 109
    .line 110
    iget-object v3, p0, Lnk/d;->c:Lnk/e;

    .line 111
    .line 112
    invoke-virtual {v2, v3, v1}, Ljk/p;->connectionAcquired(Ljk/e;Ljk/j;)V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    iget-object v3, p0, Lnk/d;->j:Ljk/G;

    .line 117
    .line 118
    if-eqz v3, :cond_8

    .line 119
    .line 120
    iput-object v2, p0, Lnk/d;->j:Ljk/G;

    .line 121
    .line 122
    :goto_6
    move-object v4, v2

    .line 123
    goto/16 :goto_10

    .line 124
    .line 125
    :cond_8
    iget-object v3, p0, Lnk/d;->e:Lnk/m$a;

    .line 126
    .line 127
    if-eqz v3, :cond_a

    .line 128
    .line 129
    invoke-virtual {v3}, Lnk/m$a;->a()Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_a

    .line 134
    .line 135
    iget-object v1, p0, Lnk/d;->e:Lnk/m$a;

    .line 136
    .line 137
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Lnk/m$a;->a()Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-eqz v3, :cond_9

    .line 145
    .line 146
    iget v3, v1, Lnk/m$a;->b:I

    .line 147
    .line 148
    add-int/lit8 v4, v3, 0x1

    .line 149
    .line 150
    iput v4, v1, Lnk/m$a;->b:I

    .line 151
    .line 152
    iget-object v1, v1, Lnk/m$a;->a:Ljava/util/ArrayList;

    .line 153
    .line 154
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    move-object v3, v1

    .line 159
    check-cast v3, Ljk/G;

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_9
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 163
    .line 164
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 165
    .line 166
    .line 167
    throw p0

    .line 168
    :cond_a
    iget-object v3, p0, Lnk/d;->f:Lnk/m;

    .line 169
    .line 170
    if-nez v3, :cond_b

    .line 171
    .line 172
    new-instance v3, Lnk/m;

    .line 173
    .line 174
    iget-object v4, p0, Lnk/d;->b:Ljk/a;

    .line 175
    .line 176
    iget-object v5, p0, Lnk/d;->c:Lnk/e;

    .line 177
    .line 178
    iget-object v6, v5, Lnk/e;->a:Ljk/y;

    .line 179
    .line 180
    iget-object v6, v6, Ljk/y;->e0:LV0/m0;

    .line 181
    .line 182
    iget-object v7, p0, Lnk/d;->d:Ljk/p;

    .line 183
    .line 184
    invoke-direct {v3, v4, v6, v5, v7}, Lnk/m;-><init>(Ljk/a;LV0/m0;Ljk/e;Ljk/p;)V

    .line 185
    .line 186
    .line 187
    iput-object v3, p0, Lnk/d;->f:Lnk/m;

    .line 188
    .line 189
    :cond_b
    invoke-virtual {v3}, Lnk/m;->a()Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-eqz v4, :cond_24

    .line 194
    .line 195
    new-instance v4, Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 198
    .line 199
    .line 200
    :cond_c
    iget v5, v3, Lnk/m;->f:I

    .line 201
    .line 202
    iget-object v6, v3, Lnk/m;->e:Ljava/util/List;

    .line 203
    .line 204
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-ge v5, v6, :cond_1a

    .line 209
    .line 210
    iget v5, v3, Lnk/m;->f:I

    .line 211
    .line 212
    iget-object v6, v3, Lnk/m;->e:Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-ge v5, v6, :cond_d

    .line 219
    .line 220
    move v5, v0

    .line 221
    goto :goto_7

    .line 222
    :cond_d
    move v5, v1

    .line 223
    :goto_7
    iget-object v6, v3, Lnk/m;->a:Ljk/a;

    .line 224
    .line 225
    const-string v7, "No route to "

    .line 226
    .line 227
    if-eqz v5, :cond_19

    .line 228
    .line 229
    iget-object v5, v3, Lnk/m;->e:Ljava/util/List;

    .line 230
    .line 231
    iget v8, v3, Lnk/m;->f:I

    .line 232
    .line 233
    add-int/lit8 v9, v8, 0x1

    .line 234
    .line 235
    iput v9, v3, Lnk/m;->f:I

    .line 236
    .line 237
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    check-cast v5, Ljava/net/Proxy;

    .line 242
    .line 243
    new-instance v8, Ljava/util/ArrayList;

    .line 244
    .line 245
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 246
    .line 247
    .line 248
    iput-object v8, v3, Lnk/m;->g:Ljava/lang/Object;

    .line 249
    .line 250
    invoke-virtual {v5}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    sget-object v10, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 255
    .line 256
    if-eq v9, v10, :cond_11

    .line 257
    .line 258
    invoke-virtual {v5}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    sget-object v10, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 263
    .line 264
    if-ne v9, v10, :cond_e

    .line 265
    .line 266
    goto :goto_9

    .line 267
    :cond_e
    invoke-virtual {v5}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    instance-of v10, v9, Ljava/net/InetSocketAddress;

    .line 272
    .line 273
    if-eqz v10, :cond_10

    .line 274
    .line 275
    const-string v10, "proxyAddress"

    .line 276
    .line 277
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    check-cast v9, Ljava/net/InetSocketAddress;

    .line 281
    .line 282
    const-string v10, "<this>"

    .line 283
    .line 284
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v9}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    if-nez v10, :cond_f

    .line 292
    .line 293
    invoke-virtual {v9}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    const-string v11, "hostName"

    .line 298
    .line 299
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    goto :goto_8

    .line 303
    :cond_f
    invoke-virtual {v10}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    const-string v11, "address.hostAddress"

    .line 308
    .line 309
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    :goto_8
    invoke-virtual {v9}, Ljava/net/InetSocketAddress;->getPort()I

    .line 313
    .line 314
    .line 315
    move-result v9

    .line 316
    goto :goto_a

    .line 317
    :cond_10
    new-instance p0, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    const-string v0, "Proxy.address() is not an InetSocketAddress: "

    .line 320
    .line 321
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 336
    .line 337
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    throw v0

    .line 345
    :cond_11
    :goto_9
    iget-object v9, v6, Ljk/a;->i:Ljk/u;

    .line 346
    .line 347
    iget-object v10, v9, Ljk/u;->d:Ljava/lang/String;

    .line 348
    .line 349
    iget v9, v9, Ljk/u;->e:I

    .line 350
    .line 351
    :goto_a
    if-gt v0, v9, :cond_18

    .line 352
    .line 353
    const/high16 v11, 0x10000

    .line 354
    .line 355
    if-ge v9, v11, :cond_18

    .line 356
    .line 357
    invoke-virtual {v5}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    sget-object v11, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    .line 362
    .line 363
    if-ne v7, v11, :cond_12

    .line 364
    .line 365
    invoke-static {v10, v9}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    goto :goto_d

    .line 373
    :cond_12
    sget-object v7, Lkk/b;->a:[B

    .line 374
    .line 375
    const-string v7, "<this>"

    .line 376
    .line 377
    invoke-static {v10, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    sget-object v7, Lkk/b;->f:LGj/n;

    .line 381
    .line 382
    invoke-virtual {v7, v10}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 383
    .line 384
    .line 385
    move-result v7

    .line 386
    if-eqz v7, :cond_13

    .line 387
    .line 388
    invoke-static {v10}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 389
    .line 390
    .line 391
    move-result-object v6

    .line 392
    invoke-static {v6}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 393
    .line 394
    .line 395
    move-result-object v6

    .line 396
    goto :goto_b

    .line 397
    :cond_13
    iget-object v7, v3, Lnk/m;->d:Ljk/p;

    .line 398
    .line 399
    iget-object v11, v3, Lnk/m;->c:Ljk/e;

    .line 400
    .line 401
    invoke-virtual {v7, v11, v10}, Ljk/p;->dnsStart(Ljk/e;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    iget-object v12, v6, Ljk/a;->a:Ljk/o;

    .line 405
    .line 406
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    :try_start_1
    invoke-static {v10}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 410
    .line 411
    .line 412
    move-result-object v12

    .line 413
    const-string v13, "getAllByName(hostname)"

    .line 414
    .line 415
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-static {v12}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 419
    .line 420
    .line 421
    move-result-object v12
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    .line 422
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 423
    .line 424
    .line 425
    move-result v13

    .line 426
    if-nez v13, :cond_17

    .line 427
    .line 428
    invoke-virtual {v7, v11, v10, v12}, Ljk/p;->dnsEnd(Ljk/e;Ljava/lang/String;Ljava/util/List;)V

    .line 429
    .line 430
    .line 431
    move-object v6, v12

    .line 432
    :goto_b
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    :goto_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 437
    .line 438
    .line 439
    move-result v7

    .line 440
    if-eqz v7, :cond_14

    .line 441
    .line 442
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v7

    .line 446
    check-cast v7, Ljava/net/InetAddress;

    .line 447
    .line 448
    new-instance v10, Ljava/net/InetSocketAddress;

    .line 449
    .line 450
    invoke-direct {v10, v7, v9}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    goto :goto_c

    .line 457
    :cond_14
    :goto_d
    iget-object v6, v3, Lnk/m;->g:Ljava/lang/Object;

    .line 458
    .line 459
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 460
    .line 461
    .line 462
    move-result-object v6

    .line 463
    :goto_e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 464
    .line 465
    .line 466
    move-result v7

    .line 467
    if-eqz v7, :cond_16

    .line 468
    .line 469
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v7

    .line 473
    check-cast v7, Ljava/net/InetSocketAddress;

    .line 474
    .line 475
    new-instance v8, Ljk/G;

    .line 476
    .line 477
    iget-object v9, v3, Lnk/m;->a:Ljk/a;

    .line 478
    .line 479
    invoke-direct {v8, v9, v5, v7}, Ljk/G;-><init>(Ljk/a;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V

    .line 480
    .line 481
    .line 482
    iget-object v7, v3, Lnk/m;->b:LV0/m0;

    .line 483
    .line 484
    monitor-enter v7

    .line 485
    :try_start_2
    iget-object v9, v7, LV0/m0;->a:Ljava/lang/Object;

    .line 486
    .line 487
    check-cast v9, Ljava/util/LinkedHashSet;

    .line 488
    .line 489
    invoke-interface {v9, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 493
    monitor-exit v7

    .line 494
    if-eqz v9, :cond_15

    .line 495
    .line 496
    iget-object v7, v3, Lnk/m;->h:Ljava/util/ArrayList;

    .line 497
    .line 498
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    goto :goto_e

    .line 502
    :cond_15
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    goto :goto_e

    .line 506
    :catchall_1
    move-exception v0

    .line 507
    move-object p0, v0

    .line 508
    :try_start_3
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 509
    throw p0

    .line 510
    :cond_16
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 511
    .line 512
    .line 513
    move-result v5

    .line 514
    if-nez v5, :cond_c

    .line 515
    .line 516
    goto :goto_f

    .line 517
    :cond_17
    new-instance p0, Ljava/net/UnknownHostException;

    .line 518
    .line 519
    new-instance v0, Ljava/lang/StringBuilder;

    .line 520
    .line 521
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 522
    .line 523
    .line 524
    iget-object v1, v6, Ljk/a;->a:Ljk/o;

    .line 525
    .line 526
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    const-string v1, " returned no addresses for "

    .line 530
    .line 531
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    invoke-direct {p0, v0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    throw p0

    .line 545
    :catch_0
    move-exception v0

    .line 546
    move-object p0, v0

    .line 547
    new-instance v0, Ljava/net/UnknownHostException;

    .line 548
    .line 549
    const-string v1, "Broken system behaviour for dns lookup of "

    .line 550
    .line 551
    invoke-virtual {v1, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    invoke-direct {v0, v1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 559
    .line 560
    .line 561
    throw v0

    .line 562
    :cond_18
    new-instance p0, Ljava/net/SocketException;

    .line 563
    .line 564
    new-instance v0, Ljava/lang/StringBuilder;

    .line 565
    .line 566
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    const/16 v1, 0x3a

    .line 573
    .line 574
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    const-string v1, "; port is out of range"

    .line 581
    .line 582
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    invoke-direct {p0, v0}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    throw p0

    .line 593
    :cond_19
    new-instance p0, Ljava/net/SocketException;

    .line 594
    .line 595
    new-instance v0, Ljava/lang/StringBuilder;

    .line 596
    .line 597
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    iget-object v1, v6, Ljk/a;->i:Ljk/u;

    .line 601
    .line 602
    iget-object v1, v1, Ljk/u;->d:Ljava/lang/String;

    .line 603
    .line 604
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    const-string v1, "; exhausted proxy configurations: "

    .line 608
    .line 609
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    iget-object v1, v3, Lnk/m;->e:Ljava/util/List;

    .line 613
    .line 614
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    invoke-direct {p0, v0}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    throw p0

    .line 625
    :cond_1a
    :goto_f
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 626
    .line 627
    .line 628
    move-result v5

    .line 629
    if-eqz v5, :cond_1b

    .line 630
    .line 631
    iget-object v5, v3, Lnk/m;->h:Ljava/util/ArrayList;

    .line 632
    .line 633
    invoke-static {v5, v4}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 634
    .line 635
    .line 636
    iget-object v3, v3, Lnk/m;->h:Ljava/util/ArrayList;

    .line 637
    .line 638
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 639
    .line 640
    .line 641
    :cond_1b
    new-instance v3, Lnk/m$a;

    .line 642
    .line 643
    invoke-direct {v3, v4}, Lnk/m$a;-><init>(Ljava/util/ArrayList;)V

    .line 644
    .line 645
    .line 646
    iput-object v3, p0, Lnk/d;->e:Lnk/m$a;

    .line 647
    .line 648
    iget-object v5, p0, Lnk/d;->c:Lnk/e;

    .line 649
    .line 650
    iget-boolean v5, v5, Lnk/e;->H:Z

    .line 651
    .line 652
    if-nez v5, :cond_23

    .line 653
    .line 654
    iget-object v5, p0, Lnk/d;->a:Lnk/k;

    .line 655
    .line 656
    iget-object v6, p0, Lnk/d;->b:Ljk/a;

    .line 657
    .line 658
    iget-object v7, p0, Lnk/d;->c:Lnk/e;

    .line 659
    .line 660
    invoke-virtual {v5, v6, v7, v4, v1}, Lnk/k;->a(Ljk/a;Lnk/e;Ljava/util/ArrayList;Z)Z

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    if-eqz v1, :cond_1c

    .line 665
    .line 666
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 667
    .line 668
    iget-object v1, v1, Lnk/e;->j:Lnk/g;

    .line 669
    .line 670
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    iget-object v2, p0, Lnk/d;->d:Ljk/p;

    .line 674
    .line 675
    iget-object v3, p0, Lnk/d;->c:Lnk/e;

    .line 676
    .line 677
    invoke-virtual {v2, v3, v1}, Ljk/p;->connectionAcquired(Ljk/e;Ljk/j;)V

    .line 678
    .line 679
    .line 680
    goto/16 :goto_3

    .line 681
    .line 682
    :cond_1c
    invoke-virtual {v3}, Lnk/m$a;->a()Z

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    if-eqz v1, :cond_22

    .line 687
    .line 688
    iget v1, v3, Lnk/m$a;->b:I

    .line 689
    .line 690
    add-int/lit8 v5, v1, 0x1

    .line 691
    .line 692
    iput v5, v3, Lnk/m$a;->b:I

    .line 693
    .line 694
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    move-object v3, v1

    .line 699
    check-cast v3, Ljk/G;

    .line 700
    .line 701
    :goto_10
    new-instance v5, Lnk/g;

    .line 702
    .line 703
    iget-object v1, p0, Lnk/d;->a:Lnk/k;

    .line 704
    .line 705
    invoke-direct {v5, v1, v3}, Lnk/g;-><init>(Lnk/k;Ljk/G;)V

    .line 706
    .line 707
    .line 708
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 709
    .line 710
    iput-object v5, v1, Lnk/e;->M:Lnk/g;

    .line 711
    .line 712
    :try_start_4
    iget-object v10, p0, Lnk/d;->c:Lnk/e;

    .line 713
    .line 714
    iget-object v11, p0, Lnk/d;->d:Ljk/p;

    .line 715
    .line 716
    move v6, p1

    .line 717
    move/from16 v7, p2

    .line 718
    .line 719
    move/from16 v8, p3

    .line 720
    .line 721
    move/from16 v9, p4

    .line 722
    .line 723
    invoke-virtual/range {v5 .. v11}, Lnk/g;->c(IIIZLjk/e;Ljk/p;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 724
    .line 725
    .line 726
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 727
    .line 728
    iput-object v2, v1, Lnk/e;->M:Lnk/g;

    .line 729
    .line 730
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 731
    .line 732
    iget-object v1, v1, Lnk/e;->a:Ljk/y;

    .line 733
    .line 734
    iget-object v1, v1, Ljk/y;->e0:LV0/m0;

    .line 735
    .line 736
    iget-object v2, v5, Lnk/g;->b:Ljk/G;

    .line 737
    .line 738
    monitor-enter v1

    .line 739
    :try_start_5
    const-string v6, "route"

    .line 740
    .line 741
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    iget-object v6, v1, LV0/m0;->a:Ljava/lang/Object;

    .line 745
    .line 746
    check-cast v6, Ljava/util/LinkedHashSet;

    .line 747
    .line 748
    invoke-interface {v6, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 749
    .line 750
    .line 751
    monitor-exit v1

    .line 752
    iget-object v1, p0, Lnk/d;->a:Lnk/k;

    .line 753
    .line 754
    iget-object v2, p0, Lnk/d;->b:Ljk/a;

    .line 755
    .line 756
    iget-object v6, p0, Lnk/d;->c:Lnk/e;

    .line 757
    .line 758
    invoke-virtual {v1, v2, v6, v4, v0}, Lnk/k;->a(Ljk/a;Lnk/e;Ljava/util/ArrayList;Z)Z

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    if-eqz v1, :cond_1d

    .line 763
    .line 764
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 765
    .line 766
    iget-object v1, v1, Lnk/e;->j:Lnk/g;

    .line 767
    .line 768
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 769
    .line 770
    .line 771
    iput-object v3, p0, Lnk/d;->j:Ljk/G;

    .line 772
    .line 773
    iget-object v2, v5, Lnk/g;->d:Ljava/net/Socket;

    .line 774
    .line 775
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 776
    .line 777
    .line 778
    invoke-static {v2}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 779
    .line 780
    .line 781
    iget-object v2, p0, Lnk/d;->d:Ljk/p;

    .line 782
    .line 783
    iget-object v3, p0, Lnk/d;->c:Lnk/e;

    .line 784
    .line 785
    invoke-virtual {v2, v3, v1}, Ljk/p;->connectionAcquired(Ljk/e;Ljk/j;)V

    .line 786
    .line 787
    .line 788
    goto/16 :goto_3

    .line 789
    .line 790
    :cond_1d
    monitor-enter v5

    .line 791
    :try_start_6
    iget-object v1, p0, Lnk/d;->a:Lnk/k;

    .line 792
    .line 793
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 794
    .line 795
    .line 796
    sget-object v2, Lkk/b;->a:[B

    .line 797
    .line 798
    iget-object v2, v1, Lnk/k;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 799
    .line 800
    invoke-virtual {v2, v5}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    iget-object v2, v1, Lnk/k;->c:Lmk/c;

    .line 804
    .line 805
    iget-object v1, v1, Lnk/k;->d:Lnk/j;

    .line 806
    .line 807
    invoke-static {v2, v1}, Lmk/c;->d(Lmk/c;Lmk/a;)V

    .line 808
    .line 809
    .line 810
    iget-object v1, p0, Lnk/d;->c:Lnk/e;

    .line 811
    .line 812
    invoke-virtual {v1, v5}, Lnk/e;->a(Lnk/g;)V

    .line 813
    .line 814
    .line 815
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 816
    .line 817
    monitor-exit v5

    .line 818
    iget-object v1, p0, Lnk/d;->d:Ljk/p;

    .line 819
    .line 820
    iget-object v2, p0, Lnk/d;->c:Lnk/e;

    .line 821
    .line 822
    invoke-virtual {v1, v2, v5}, Ljk/p;->connectionAcquired(Ljk/e;Ljk/j;)V

    .line 823
    .line 824
    .line 825
    move/from16 v2, p5

    .line 826
    .line 827
    move-object v1, v5

    .line 828
    :goto_11
    invoke-virtual {v1, v2}, Lnk/g;->i(Z)Z

    .line 829
    .line 830
    .line 831
    move-result v3

    .line 832
    if-eqz v3, :cond_1e

    .line 833
    .line 834
    return-object v1

    .line 835
    :cond_1e
    invoke-virtual {v1}, Lnk/g;->k()V

    .line 836
    .line 837
    .line 838
    iget-object v1, p0, Lnk/d;->j:Ljk/G;

    .line 839
    .line 840
    if-nez v1, :cond_0

    .line 841
    .line 842
    iget-object v1, p0, Lnk/d;->e:Lnk/m$a;

    .line 843
    .line 844
    if-eqz v1, :cond_1f

    .line 845
    .line 846
    invoke-virtual {v1}, Lnk/m$a;->a()Z

    .line 847
    .line 848
    .line 849
    move-result v1

    .line 850
    goto :goto_12

    .line 851
    :cond_1f
    move v1, v0

    .line 852
    :goto_12
    if-nez v1, :cond_0

    .line 853
    .line 854
    iget-object v1, p0, Lnk/d;->f:Lnk/m;

    .line 855
    .line 856
    if-eqz v1, :cond_20

    .line 857
    .line 858
    invoke-virtual {v1}, Lnk/m;->a()Z

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    goto :goto_13

    .line 863
    :cond_20
    move v1, v0

    .line 864
    :goto_13
    if-eqz v1, :cond_21

    .line 865
    .line 866
    goto/16 :goto_0

    .line 867
    .line 868
    :cond_21
    new-instance p0, Ljava/io/IOException;

    .line 869
    .line 870
    const-string v0, "exhausted all routes"

    .line 871
    .line 872
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    throw p0

    .line 876
    :catchall_2
    move-exception v0

    .line 877
    move-object p0, v0

    .line 878
    monitor-exit v5

    .line 879
    throw p0

    .line 880
    :catchall_3
    move-exception v0

    .line 881
    move-object p0, v0

    .line 882
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 883
    throw p0

    .line 884
    :catchall_4
    move-exception v0

    .line 885
    iget-object p0, p0, Lnk/d;->c:Lnk/e;

    .line 886
    .line 887
    iput-object v2, p0, Lnk/e;->M:Lnk/g;

    .line 888
    .line 889
    throw v0

    .line 890
    :cond_22
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 891
    .line 892
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 893
    .line 894
    .line 895
    throw p0

    .line 896
    :cond_23
    new-instance p0, Ljava/io/IOException;

    .line 897
    .line 898
    const-string v0, "Canceled"

    .line 899
    .line 900
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    throw p0

    .line 904
    :cond_24
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 905
    .line 906
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 907
    .line 908
    .line 909
    throw p0

    .line 910
    :cond_25
    new-instance p0, Ljava/io/IOException;

    .line 911
    .line 912
    const-string v0, "Canceled"

    .line 913
    .line 914
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    throw p0
.end method

.method public final b(Ljk/u;)Z
    .locals 2

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lnk/d;->b:Ljk/a;

    .line 7
    .line 8
    iget-object p0, p0, Ljk/a;->i:Ljk/u;

    .line 9
    .line 10
    iget v0, p0, Ljk/u;->e:I

    .line 11
    .line 12
    iget v1, p1, Ljk/u;->e:I

    .line 13
    .line 14
    if-ne v1, v0, :cond_0

    .line 15
    .line 16
    iget-object p1, p1, Ljk/u;->d:Ljava/lang/String;

    .line 17
    .line 18
    iget-object p0, p0, Ljk/u;->d:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public final c(Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lnk/d;->j:Ljk/G;

    .line 8
    .line 9
    instance-of v0, p1, Lqk/w;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lqk/w;

    .line 15
    .line 16
    iget-object v0, v0, Lqk/w;->a:Lqk/b;

    .line 17
    .line 18
    sget-object v1, Lqk/b;->REFUSED_STREAM:Lqk/b;

    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    iget p1, p0, Lnk/d;->g:I

    .line 23
    .line 24
    add-int/lit8 p1, p1, 0x1

    .line 25
    .line 26
    iput p1, p0, Lnk/d;->g:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    instance-of p1, p1, Lqk/a;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget p1, p0, Lnk/d;->h:I

    .line 34
    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 36
    .line 37
    iput p1, p0, Lnk/d;->h:I

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget p1, p0, Lnk/d;->i:I

    .line 41
    .line 42
    add-int/lit8 p1, p1, 0x1

    .line 43
    .line 44
    iput p1, p0, Lnk/d;->i:I

    .line 45
    .line 46
    return-void
.end method
