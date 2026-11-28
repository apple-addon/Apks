.class public final Lcom/apple/android/music/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/k<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/H;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    const-string p0, "d"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const-string v0, "updateLibraryEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/H;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    sget-object v1, Lja/J;->a:Lja/J;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    sget-object v3, Lja/J;->j:LO2/e$a;

    .line 45
    .line 46
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->s()V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v2, "onUpdateLibraryEvent: "

    .line 67
    .line 68
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const-string v2, "AppleMusicApplication"

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    invoke-static {v2, v1, v3}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    move-object p1, v0

    .line 93
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    invoke-static {v1}, Lja/Y;->x(Z)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget-object v2, p1, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 110
    .line 111
    iget-object v4, p1, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 112
    .line 113
    if-eqz v1, :cond_1

    .line 114
    .line 115
    iget-object v1, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 116
    .line 117
    new-instance v5, LF6/j;

    .line 118
    .line 119
    iget-object v6, v4, LE5/b;->a:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    const-string v7, "j"

    .line 128
    .line 129
    invoke-direct {v5, v6, v7, p1}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 130
    .line 131
    .line 132
    iput-object v1, v5, LF6/j;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 133
    .line 134
    sget-object v1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 135
    .line 136
    sget-object v6, LWh/a;->a:LOh/o;

    .line 137
    .line 138
    new-instance v6, LOh/d;

    .line 139
    .line 140
    invoke-direct {v6, v1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, v6}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    new-instance v6, LG6/i;

    .line 148
    .line 149
    invoke-direct {v6, v5, v2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 150
    .line 151
    .line 152
    new-instance v7, LMh/f;

    .line 153
    .line 154
    invoke-direct {v7, v1, v6}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 155
    .line 156
    .line 157
    new-instance v1, LG6/h;

    .line 158
    .line 159
    invoke-direct {v1, v5, v2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 160
    .line 161
    .line 162
    new-instance v6, LMh/d;

    .line 163
    .line 164
    invoke-direct {v6, v7, v1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 165
    .line 166
    .line 167
    new-instance v1, LG6/j;

    .line 168
    .line 169
    invoke-direct {v1, v5, v2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 170
    .line 171
    .line 172
    new-instance v5, LMh/g;

    .line 173
    .line 174
    invoke-direct {v5, v6, v1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_1
    new-instance v1, LA6/b;

    .line 179
    .line 180
    new-instance v5, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    const-string v6, "getAddToPlaylistBehavior error, state = "

    .line 183
    .line 184
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-object v6, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 188
    .line 189
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-direct {v1, v5}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    :goto_0
    new-instance v1, LJ3/w;

    .line 204
    .line 205
    const/4 v6, 0x2

    .line 206
    invoke-direct {v1, v6}, LJ3/w;-><init>(I)V

    .line 207
    .line 208
    .line 209
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    invoke-virtual {v5, v1, v6}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    iget-object v5, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 218
    .line 219
    invoke-virtual {v5, v1}, LAh/a;->c(LAh/b;)Z

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_2

    .line 227
    .line 228
    iget-object v1, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 229
    .line 230
    sget v6, LF6/i;->g:I

    .line 231
    .line 232
    const-string v6, "library"

    .line 233
    .line 234
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    const-string v6, "operationManager"

    .line 238
    .line 239
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    const-string v6, "idGenerator"

    .line 243
    .line 244
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    new-instance v6, LF6/i;

    .line 248
    .line 249
    iget-object v4, v4, LE5/b;->a:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    invoke-direct {v6, v1, p1, v4}, LF6/i;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;I)V

    .line 258
    .line 259
    .line 260
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 261
    .line 262
    sget-object v1, LWh/a;->a:LOh/o;

    .line 263
    .line 264
    new-instance v1, LOh/d;

    .line 265
    .line 266
    invoke-direct {v1, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v6, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    new-instance v1, LG6/i;

    .line 274
    .line 275
    invoke-direct {v1, v6, v2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 276
    .line 277
    .line 278
    new-instance v4, LMh/f;

    .line 279
    .line 280
    invoke-direct {v4, p1, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 281
    .line 282
    .line 283
    new-instance p1, LG6/h;

    .line 284
    .line 285
    invoke-direct {p1, v6, v2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 286
    .line 287
    .line 288
    new-instance v1, LMh/d;

    .line 289
    .line 290
    invoke-direct {v1, v4, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 291
    .line 292
    .line 293
    new-instance p1, LG6/j;

    .line 294
    .line 295
    invoke-direct {p1, v6, v2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 296
    .line 297
    .line 298
    new-instance v2, LMh/g;

    .line 299
    .line 300
    invoke-direct {v2, v1, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 301
    .line 302
    .line 303
    goto :goto_1

    .line 304
    :cond_2
    new-instance v1, LA6/b;

    .line 305
    .line 306
    new-instance v2, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    const-string v4, "getAddToFavoritesBehavior error, state = "

    .line 309
    .line 310
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 314
    .line 315
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-direct {v1, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-static {v1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    :goto_1
    new-instance p1, LB3/b;

    .line 330
    .line 331
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {v2, p1, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-virtual {v5, p1}, LAh/a;->c(LAh/b;)Z

    .line 343
    .line 344
    .line 345
    :cond_3
    iget-boolean p1, p0, Lcom/apple/android/music/AppleMusicApplication;->a:Z

    .line 346
    .line 347
    if-eqz p1, :cond_4

    .line 348
    .line 349
    if-eqz v0, :cond_4

    .line 350
    .line 351
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 352
    .line 353
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 354
    .line 355
    .line 356
    move-result p1

    .line 357
    if-eqz p1, :cond_4

    .line 358
    .line 359
    invoke-static {}, LA/b;->g()Z

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    if-eqz p1, :cond_4

    .line 364
    .line 365
    iput-boolean v3, p0, Lcom/apple/android/music/AppleMusicApplication;->a:Z

    .line 366
    .line 367
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    sget-object p1, LWh/a;->c:LOh/f;

    .line 376
    .line 377
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 378
    .line 379
    .line 380
    move-result-object p0

    .line 381
    new-instance v0, LJ3/C;

    .line 382
    .line 383
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 384
    .line 385
    .line 386
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 387
    .line 388
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 389
    .line 390
    .line 391
    new-instance p0, Lcom/apple/android/music/s;

    .line 392
    .line 393
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-virtual {v0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    new-instance v0, LG4/f;

    .line 409
    .line 410
    invoke-direct {v0, p0}, LG4/f;-><init>(Lcom/apple/android/music/s;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {p1, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 414
    .line 415
    .line 416
    :cond_4
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    return-void
.end method
