.class public final LRe/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/w1;


# static fields
.field public static volatile j0:LRe/R0;


# instance fields
.field public final H:Lse/a;

.field public final L:LRe/F2;

.field public final M:LRe/I1;

.field public final Q:LRe/w;

.field public final T:LRe/w2;

.field public final U:Ljava/lang/String;

.field public V:LRe/e0;

.field public W:LRe/K2;

.field public X:LRe/A;

.field public Y:LRe/b0;

.field public Z:LRe/z2;

.field public final a:Landroid/content/Context;

.field public a0:Z

.field public final b:Ljava/lang/String;

.field public b0:Ljava/lang/Boolean;

.field public final c:Ljava/lang/String;

.field public c0:J

.field public final d:Ljava/lang/String;

.field public volatile d0:Ljava/lang/Boolean;

.field public final e:Z

.field public volatile e0:Z

.field public final f:LRe/e;

.field public f0:I

.field public final g:LRe/j;

.field public g0:I

.field public final h:LRe/x0;

.field public final h0:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final i0:J

.field public final j:LRe/m0;

.field public final k:LRe/O0;

.field public final l:LRe/B3;

.field public final x:LRe/o4;

.field public final y:LRe/f0;


# direct methods
.method public constructor <init>(LRe/G1;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LRe/R0;->a0:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, LRe/R0;->h0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    iget-object v1, p1, LRe/G1;->a:Landroid/content/Context;

    .line 15
    .line 16
    new-instance v2, LRe/e;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v2, p0, LRe/R0;->f:LRe/e;

    .line 22
    .line 23
    sput-object v2, Lcom/google/android/gms/internal/measurement/h0;->a:LRe/e;

    .line 24
    .line 25
    iput-object v1, p0, LRe/R0;->a:Landroid/content/Context;

    .line 26
    .line 27
    iget-object v2, p1, LRe/G1;->b:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v2, p0, LRe/R0;->b:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p1, LRe/G1;->c:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v2, p0, LRe/R0;->c:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p1, LRe/G1;->d:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v2, p0, LRe/R0;->d:Ljava/lang/String;

    .line 38
    .line 39
    iget-boolean v2, p1, LRe/G1;->h:Z

    .line 40
    .line 41
    iput-boolean v2, p0, LRe/R0;->e:Z

    .line 42
    .line 43
    iget-object v2, p1, LRe/G1;->e:Ljava/lang/Boolean;

    .line 44
    .line 45
    iput-object v2, p0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 46
    .line 47
    iget-object v2, p1, LRe/G1;->j:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v2, p0, LRe/R0;->U:Ljava/lang/String;

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    iput-boolean v2, p0, LRe/R0;->e0:Z

    .line 53
    .line 54
    sget-object v3, Lcom/google/android/gms/internal/measurement/C2;->h:Lcom/google/android/gms/internal/measurement/r2;

    .line 55
    .line 56
    if-nez v3, :cond_7

    .line 57
    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_0
    sget-object v3, Lcom/google/android/gms/internal/measurement/C2;->g:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter v3

    .line 65
    :try_start_0
    sget-object v4, Lcom/google/android/gms/internal/measurement/C2;->h:Lcom/google/android/gms/internal/measurement/r2;

    .line 66
    .line 67
    if-nez v4, :cond_6

    .line 68
    .line 69
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 70
    :try_start_1
    sget-object v4, Lcom/google/android/gms/internal/measurement/C2;->h:Lcom/google/android/gms/internal/measurement/r2;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-nez v5, :cond_1

    .line 77
    .line 78
    move-object v5, v1

    .line 79
    :cond_1
    if-eqz v4, :cond_2

    .line 80
    .line 81
    iget-object v6, v4, Lcom/google/android/gms/internal/measurement/r2;->a:Landroid/content/Context;

    .line 82
    .line 83
    if-eq v6, v5, :cond_5

    .line 84
    .line 85
    :cond_2
    if-eqz v4, :cond_4

    .line 86
    .line 87
    invoke-static {}, Lcom/google/android/gms/internal/measurement/q2;->c()V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/google/android/gms/internal/measurement/N2;->a()V

    .line 91
    .line 92
    .line 93
    const-class v4, Lcom/google/android/gms/internal/measurement/x2;

    .line 94
    .line 95
    monitor-enter v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    :try_start_2
    sget-object v6, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 97
    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    iget-object v7, v6, Lcom/google/android/gms/internal/measurement/x2;->a:Landroid/content/Context;

    .line 101
    .line 102
    if-eqz v7, :cond_3

    .line 103
    .line 104
    iget-object v8, v6, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    .line 105
    .line 106
    if-eqz v8, :cond_3

    .line 107
    .line 108
    iget-boolean v6, v6, Lcom/google/android/gms/internal/measurement/x2;->c:Z

    .line 109
    .line 110
    if-eqz v6, :cond_3

    .line 111
    .line 112
    invoke-virtual {v7}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    sget-object v7, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 117
    .line 118
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    .line 119
    .line 120
    invoke-virtual {v6, v7}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :catchall_0
    move-exception p0

    .line 125
    goto :goto_1

    .line 126
    :cond_3
    :goto_0
    const/4 v6, 0x0

    .line 127
    sput-object v6, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 128
    .line 129
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 130
    goto :goto_2

    .line 131
    :goto_1
    :try_start_4
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 132
    :try_start_5
    throw p0

    .line 133
    :catchall_1
    move-exception p0

    .line 134
    goto :goto_3

    .line 135
    :cond_4
    :goto_2
    new-instance v4, Lcom/google/android/gms/internal/measurement/E2;

    .line 136
    .line 137
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 138
    .line 139
    .line 140
    iput-object v5, v4, Lcom/google/android/gms/internal/measurement/E2;->a:Landroid/content/Context;

    .line 141
    .line 142
    invoke-static {v4}, LTf/s;->a(LTf/r;)LTf/r;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    new-instance v6, Lcom/google/android/gms/internal/measurement/r2;

    .line 147
    .line 148
    invoke-direct {v6, v5, v4}, Lcom/google/android/gms/internal/measurement/r2;-><init>(Landroid/content/Context;LTf/r;)V

    .line 149
    .line 150
    .line 151
    sput-object v6, Lcom/google/android/gms/internal/measurement/C2;->h:Lcom/google/android/gms/internal/measurement/r2;

    .line 152
    .line 153
    sget-object v4, Lcom/google/android/gms/internal/measurement/C2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 154
    .line 155
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 156
    .line 157
    .line 158
    :cond_5
    monitor-exit v3

    .line 159
    goto :goto_4

    .line 160
    :goto_3
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 161
    :try_start_6
    throw p0

    .line 162
    :catchall_2
    move-exception p0

    .line 163
    goto :goto_5

    .line 164
    :cond_6
    :goto_4
    monitor-exit v3

    .line 165
    goto :goto_6

    .line 166
    :goto_5
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 167
    throw p0

    .line 168
    :cond_7
    :goto_6
    sget-object v3, Lse/a;->a:Lse/a;

    .line 169
    .line 170
    iput-object v3, p0, LRe/R0;->H:Lse/a;

    .line 171
    .line 172
    iget-object v3, p1, LRe/G1;->i:Ljava/lang/Long;

    .line 173
    .line 174
    if-eqz v3, :cond_8

    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 177
    .line 178
    .line 179
    move-result-wide v3

    .line 180
    goto :goto_7

    .line 181
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 182
    .line 183
    .line 184
    move-result-wide v3

    .line 185
    :goto_7
    iput-wide v3, p0, LRe/R0;->i0:J

    .line 186
    .line 187
    new-instance v3, LRe/j;

    .line 188
    .line 189
    invoke-direct {v3, p0}, LRe/u1;-><init>(LRe/R0;)V

    .line 190
    .line 191
    .line 192
    new-instance v4, Lcom/apple/android/music/library3/Q0;

    .line 193
    .line 194
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 195
    .line 196
    .line 197
    iput-object v4, v3, LRe/j;->d:LRe/l;

    .line 198
    .line 199
    iput-object v3, p0, LRe/R0;->g:LRe/j;

    .line 200
    .line 201
    new-instance v3, LRe/x0;

    .line 202
    .line 203
    invoke-direct {v3, p0}, LRe/x0;-><init>(LRe/R0;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3}, LRe/x1;->i()V

    .line 207
    .line 208
    .line 209
    iput-object v3, p0, LRe/R0;->h:LRe/x0;

    .line 210
    .line 211
    new-instance v3, LRe/m0;

    .line 212
    .line 213
    invoke-direct {v3, p0}, LRe/m0;-><init>(LRe/R0;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v3}, LRe/x1;->i()V

    .line 217
    .line 218
    .line 219
    iput-object v3, p0, LRe/R0;->j:LRe/m0;

    .line 220
    .line 221
    new-instance v4, LRe/o4;

    .line 222
    .line 223
    invoke-direct {v4, p0}, LRe/o4;-><init>(LRe/R0;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4}, LRe/x1;->i()V

    .line 227
    .line 228
    .line 229
    iput-object v4, p0, LRe/R0;->x:LRe/o4;

    .line 230
    .line 231
    new-instance v4, LEe/g;

    .line 232
    .line 233
    invoke-direct {v4, p0}, LEe/g;-><init>(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    new-instance v5, LRe/f0;

    .line 237
    .line 238
    invoke-direct {v5, v4}, LRe/f0;-><init>(LEe/g;)V

    .line 239
    .line 240
    .line 241
    iput-object v5, p0, LRe/R0;->y:LRe/f0;

    .line 242
    .line 243
    new-instance v4, LRe/w;

    .line 244
    .line 245
    invoke-direct {v4, p0}, LRe/w;-><init>(LRe/R0;)V

    .line 246
    .line 247
    .line 248
    iput-object v4, p0, LRe/R0;->Q:LRe/w;

    .line 249
    .line 250
    new-instance v4, LRe/F2;

    .line 251
    .line 252
    invoke-direct {v4, p0}, LRe/F2;-><init>(LRe/R0;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v4}, LRe/j0;->o()V

    .line 256
    .line 257
    .line 258
    iput-object v4, p0, LRe/R0;->L:LRe/F2;

    .line 259
    .line 260
    new-instance v4, LRe/I1;

    .line 261
    .line 262
    invoke-direct {v4, p0}, LRe/I1;-><init>(LRe/R0;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4}, LRe/j0;->o()V

    .line 266
    .line 267
    .line 268
    iput-object v4, p0, LRe/R0;->M:LRe/I1;

    .line 269
    .line 270
    new-instance v5, LRe/B3;

    .line 271
    .line 272
    invoke-direct {v5, p0}, LRe/B3;-><init>(LRe/R0;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5}, LRe/j0;->o()V

    .line 276
    .line 277
    .line 278
    iput-object v5, p0, LRe/R0;->l:LRe/B3;

    .line 279
    .line 280
    new-instance v5, LRe/w2;

    .line 281
    .line 282
    invoke-direct {v5, p0}, LRe/x1;-><init>(LRe/R0;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v5}, LRe/x1;->i()V

    .line 286
    .line 287
    .line 288
    iput-object v5, p0, LRe/R0;->T:LRe/w2;

    .line 289
    .line 290
    new-instance v5, LRe/O0;

    .line 291
    .line 292
    invoke-direct {v5, p0}, LRe/O0;-><init>(LRe/R0;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v5}, LRe/x1;->i()V

    .line 296
    .line 297
    .line 298
    iput-object v5, p0, LRe/R0;->k:LRe/O0;

    .line 299
    .line 300
    iget-object v6, p1, LRe/G1;->g:Lcom/google/android/gms/internal/measurement/x0;

    .line 301
    .line 302
    if-eqz v6, :cond_9

    .line 303
    .line 304
    iget-wide v6, v6, Lcom/google/android/gms/internal/measurement/x0;->b:J

    .line 305
    .line 306
    const-wide/16 v8, 0x0

    .line 307
    .line 308
    cmp-long v6, v6, v8

    .line 309
    .line 310
    if-eqz v6, :cond_9

    .line 311
    .line 312
    move v0, v2

    .line 313
    :cond_9
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    instance-of v1, v1, Landroid/app/Application;

    .line 318
    .line 319
    if-eqz v1, :cond_b

    .line 320
    .line 321
    invoke-static {v4}, LRe/R0;->e(LRe/j0;)V

    .line 322
    .line 323
    .line 324
    iget-object v1, v4, LRe/u1;->a:LRe/R0;

    .line 325
    .line 326
    iget-object v2, v1, LRe/R0;->a:Landroid/content/Context;

    .line 327
    .line 328
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    instance-of v2, v2, Landroid/app/Application;

    .line 333
    .line 334
    if-eqz v2, :cond_c

    .line 335
    .line 336
    iget-object v1, v1, LRe/R0;->a:Landroid/content/Context;

    .line 337
    .line 338
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    check-cast v1, Landroid/app/Application;

    .line 343
    .line 344
    iget-object v2, v4, LRe/I1;->c:LRe/r2;

    .line 345
    .line 346
    if-nez v2, :cond_a

    .line 347
    .line 348
    new-instance v2, LRe/r2;

    .line 349
    .line 350
    invoke-direct {v2, v4}, LRe/r2;-><init>(LRe/I1;)V

    .line 351
    .line 352
    .line 353
    iput-object v2, v4, LRe/I1;->c:LRe/r2;

    .line 354
    .line 355
    :cond_a
    if-nez v0, :cond_c

    .line 356
    .line 357
    iget-object v0, v4, LRe/I1;->c:LRe/r2;

    .line 358
    .line 359
    invoke-virtual {v1, v0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 360
    .line 361
    .line 362
    iget-object v0, v4, LRe/I1;->c:LRe/r2;

    .line 363
    .line 364
    invoke-virtual {v1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    const-string v1, "Registered activity lifecycle callback"

    .line 372
    .line 373
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 374
    .line 375
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_b
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 380
    .line 381
    .line 382
    iget-object v0, v3, LRe/m0;->j:LRe/o0;

    .line 383
    .line 384
    const-string v1, "Application context is not an Application"

    .line 385
    .line 386
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    :cond_c
    :goto_8
    new-instance v0, LRe/T0;

    .line 390
    .line 391
    const/4 v1, 0x0

    .line 392
    invoke-direct {v0, p0, p1, v1}, LRe/T0;-><init>(LRe/w1;Ljava/lang/Object;I)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v5, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 396
    .line 397
    .line 398
    return-void
.end method

.method public static c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;
    .locals 12

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/x0;->e:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/x0;->f:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/measurement/x0;

    .line 12
    .line 13
    iget-wide v2, p1, Lcom/google/android/gms/internal/measurement/x0;->a:J

    .line 14
    .line 15
    iget-wide v4, p1, Lcom/google/android/gms/internal/measurement/x0;->b:J

    .line 16
    .line 17
    iget-boolean v6, p1, Lcom/google/android/gms/internal/measurement/x0;->c:Z

    .line 18
    .line 19
    iget-object v7, p1, Lcom/google/android/gms/internal/measurement/x0;->d:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, p1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v11, 0x0

    .line 26
    invoke-direct/range {v1 .. v11}, Lcom/google/android/gms/internal/measurement/x0;-><init>(JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    move-object p1, v1

    .line 30
    :cond_1
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LRe/R0;->j0:LRe/R0;

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    const-class v1, LRe/R0;

    .line 45
    .line 46
    monitor-enter v1

    .line 47
    :try_start_0
    sget-object v0, LRe/R0;->j0:LRe/R0;

    .line 48
    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    new-instance v0, LRe/G1;

    .line 52
    .line 53
    invoke-direct {v0, p0, p1, p2}, LRe/G1;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, LRe/R0;

    .line 57
    .line 58
    invoke-direct {p0, v0}, LRe/R0;-><init>(LRe/G1;)V

    .line 59
    .line 60
    .line 61
    sput-object p0, LRe/R0;->j0:LRe/R0;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    move-object p0, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    :goto_0
    monitor-exit v1

    .line 68
    goto :goto_2

    .line 69
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    throw p0

    .line 71
    :cond_3
    if-eqz p1, :cond_4

    .line 72
    .line 73
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    const-string p2, "dataCollectionDefaultEnabled"

    .line 78
    .line 79
    invoke-virtual {p0, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_4

    .line 84
    .line 85
    sget-object p0, LRe/R0;->j0:LRe/R0;

    .line 86
    .line 87
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, LRe/R0;->j0:LRe/R0;

    .line 91
    .line 92
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/x0;->g:Landroid/os/Bundle;

    .line 93
    .line 94
    const-string p2, "dataCollectionDefaultEnabled"

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 105
    .line 106
    :cond_4
    :goto_2
    sget-object p0, LRe/R0;->j0:LRe/R0;

    .line 107
    .line 108
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    sget-object p0, LRe/R0;->j0:LRe/R0;

    .line 112
    .line 113
    return-object p0
.end method

.method public static d(LRe/O;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v0, "Component not created"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p0
.end method

.method public static e(LRe/j0;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p0, LRe/j0;->b:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "Component not initialized: "

    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "Component not created"

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method

.method public static g(LRe/u1;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v0, "Component not created"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p0
.end method

.method public static h(LRe/x1;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p0, LRe/x1;->b:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "Component not initialized: "

    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "Component not created"

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method


# virtual methods
.method public final a()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lse/a;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()LRe/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->f:LRe/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/R0;->m()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final j()LRe/m0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 2
    .line 3
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final k()LRe/O0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->k:LRe/O0;

    .line 2
    .line 3
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final l()Z
    .locals 6

    .line 1
    iget-boolean v0, p0, LRe/R0;->a0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, LRe/R0;->k:LRe/O0;

    .line 6
    .line 7
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LRe/R0;->b0:Ljava/lang/Boolean;

    .line 14
    .line 15
    iget-object v1, p0, LRe/R0;->H:Lse/a;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-wide v2, p0, LRe/R0;->c0:J

    .line 20
    .line 21
    const-wide/16 v4, 0x0

    .line 22
    .line 23
    cmp-long v2, v2, v4

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_5

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    iget-wide v4, p0, LRe/R0;->c0:J

    .line 41
    .line 42
    sub-long/2addr v2, v4

    .line 43
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    const-wide/16 v4, 0x3e8

    .line 48
    .line 49
    cmp-long v0, v2, v4

    .line 50
    .line 51
    if-lez v0, :cond_5

    .line 52
    .line 53
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    iput-wide v0, p0, LRe/R0;->c0:J

    .line 61
    .line 62
    iget-object v0, p0, LRe/R0;->x:LRe/o4;

    .line 63
    .line 64
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "android.permission.INTERNET"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LRe/o4;->l0(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x1

    .line 74
    const/4 v3, 0x0

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    const-string v1, "android.permission.ACCESS_NETWORK_STATE"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, LRe/o4;->l0(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_2

    .line 84
    .line 85
    iget-object v1, p0, LRe/R0;->a:Landroid/content/Context;

    .line 86
    .line 87
    invoke-static {v1}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v4}, Lue/b;->c()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_1

    .line 96
    .line 97
    iget-object v4, p0, LRe/R0;->g:LRe/j;

    .line 98
    .line 99
    invoke-virtual {v4}, LRe/j;->u()Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-nez v4, :cond_1

    .line 104
    .line 105
    invoke-static {v1}, LRe/o4;->R(Landroid/content/Context;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_2

    .line 110
    .line 111
    invoke-static {v1}, LRe/o4;->e0(Landroid/content/Context;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_2

    .line 116
    .line 117
    :cond_1
    move v1, v2

    .line 118
    goto :goto_0

    .line 119
    :cond_2
    move v1, v3

    .line 120
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    iput-object v4, p0, LRe/R0;->b0:Ljava/lang/Boolean;

    .line 125
    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, LRe/R0;->o()LRe/b0;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v1}, LRe/b0;->q()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p0}, LRe/R0;->o()LRe/b0;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v4}, LRe/j0;->n()V

    .line 141
    .line 142
    .line 143
    iget-object v4, v4, LRe/b0;->H:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v0, v1, v4}, LRe/o4;->U(Ljava/lang/String;Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-nez v0, :cond_4

    .line 150
    .line 151
    invoke-virtual {p0}, LRe/R0;->o()LRe/b0;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, LRe/j0;->n()V

    .line 156
    .line 157
    .line 158
    iget-object v0, v0, LRe/b0;->H:Ljava/lang/String;

    .line 159
    .line 160
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_3

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_3
    move v2, v3

    .line 168
    :cond_4
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iput-object v0, p0, LRe/R0;->b0:Ljava/lang/Boolean;

    .line 173
    .line 174
    :cond_5
    iget-object p0, p0, LRe/R0;->b0:Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 177
    .line 178
    .line 179
    move-result p0

    .line 180
    return p0

    .line 181
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 182
    .line 183
    const-string v0, "AppMeasurement is not initialized"

    .line 184
    .line 185
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw p0
.end method

.method public final m()I
    .locals 4

    .line 1
    iget-object v0, p0, LRe/R0;->k:LRe/O0;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LRe/R0;->g:LRe/j;

    .line 10
    .line 11
    const-string v1, "firebase_analytics_collection_deactivated"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    iget-object v0, p0, LRe/R0;->k:LRe/O0;

    .line 28
    .line 29
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 33
    .line 34
    .line 35
    iget-boolean v0, p0, LRe/R0;->e0:Z

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    const/16 p0, 0x8

    .line 40
    .line 41
    return p0

    .line 42
    :cond_1
    iget-object v0, p0, LRe/R0;->h:LRe/x0;

    .line 43
    .line 44
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v3, "measurement_enabled"

    .line 55
    .line 56
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0, v3, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v0, 0x0

    .line 76
    :goto_0
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    const/4 p0, 0x3

    .line 86
    return p0

    .line 87
    :cond_4
    iget-object v0, p0, LRe/R0;->g:LRe/j;

    .line 88
    .line 89
    const-string v1, "firebase_analytics_collection_enabled"

    .line 90
    .line 91
    invoke-virtual {v0, v1}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_5

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    const/4 p0, 0x4

    .line 105
    return p0

    .line 106
    :cond_6
    iget-object v0, p0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 107
    .line 108
    if-eqz v0, :cond_8

    .line 109
    .line 110
    iget-object p0, p0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_7

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_7
    const/4 p0, 0x7

    .line 120
    return p0

    .line 121
    :cond_8
    :goto_1
    const/4 p0, 0x0

    .line 122
    return p0
.end method

.method public final n()LRe/A;
    .locals 1

    .line 1
    iget-object v0, p0, LRe/R0;->X:LRe/A;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->X:LRe/A;

    .line 7
    .line 8
    return-object p0
.end method

.method public final o()LRe/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LRe/R0;->Y:LRe/b0;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->Y:LRe/b0;

    .line 7
    .line 8
    return-object p0
.end method

.method public final p()LRe/e0;
    .locals 1

    .line 1
    iget-object v0, p0, LRe/R0;->V:LRe/e0;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->V:LRe/e0;

    .line 7
    .line 8
    return-object p0
.end method

.method public final q()LRe/f0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->y:LRe/f0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r()LRe/z2;
    .locals 1

    .line 1
    iget-object v0, p0, LRe/R0;->Z:LRe/z2;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->d(LRe/O;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->Z:LRe/z2;

    .line 7
    .line 8
    return-object p0
.end method

.method public final s()LRe/K2;
    .locals 1

    .line 1
    iget-object v0, p0, LRe/R0;->W:LRe/K2;

    .line 2
    .line 3
    invoke-static {v0}, LRe/R0;->e(LRe/j0;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->W:LRe/K2;

    .line 7
    .line 8
    return-object p0
.end method

.method public final t()V
    .locals 0

    .line 1
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 2
    .line 3
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
