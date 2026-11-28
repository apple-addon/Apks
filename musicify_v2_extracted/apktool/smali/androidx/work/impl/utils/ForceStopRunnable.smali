.class public final Landroidx/work/impl/utils/ForceStopRunnable;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;
    }
.end annotation


# static fields
.field public static final e:J

.field public static final synthetic f:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LN5/Z;

.field public final c:Landroidx/work/impl/utils/k;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "ForceStopRunnable"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v1, 0xe42

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Landroidx/work/impl/utils/ForceStopRunnable;->e:J

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LN5/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:LN5/Z;

    .line 11
    .line 12
    iget-object p1, p2, LN5/Z;->g:Landroidx/work/impl/utils/k;

    .line 13
    .line 14
    iput-object p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->c:Landroidx/work/impl/utils/k;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 15

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "last_force_stop_ms"

    .line 3
    .line 4
    iget-object v2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->c:Landroidx/work/impl/utils/k;

    .line 5
    .line 6
    iget-object v3, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:LN5/Z;

    .line 7
    .line 8
    iget-object v4, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 9
    .line 10
    sget v5, LP5/c;->f:I

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {p0}, LP5/a;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    invoke-static {p0, v5}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->d()LU5/n;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    invoke-interface {v7}, LU5/n;->d()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const/4 v8, 0x0

    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v9, v8

    .line 39
    :goto_0
    new-instance v10, Ljava/util/HashSet;

    .line 40
    .line 41
    invoke-direct {v10, v9}, Ljava/util/HashSet;-><init>(I)V

    .line 42
    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    if-nez v9, :cond_2

    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    if-eqz v9, :cond_2

    .line 61
    .line 62
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    check-cast v9, Landroid/app/job/JobInfo;

    .line 67
    .line 68
    invoke-static {v9}, LP5/c;->f(Landroid/app/job/JobInfo;)LU5/r;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    if-eqz v11, :cond_1

    .line 73
    .line 74
    iget-object v9, v11, LU5/r;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v10, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-virtual {v9}, Landroid/app/job/JobInfo;->getId()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    invoke-static {v5, v9}, LP5/c;->c(Landroid/app/job/JobScheduler;I)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_4

    .line 97
    .line 98
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    check-cast v6, Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v10, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-nez v6, :cond_3

    .line 109
    .line 110
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    move v5, v0

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    move v5, v8

    .line 120
    :goto_2
    const-wide/16 v9, -0x1

    .line 121
    .line 122
    if-eqz v5, :cond_6

    .line 123
    .line 124
    invoke-virtual {v4}, Landroidx/room/w;->beginTransaction()V

    .line 125
    .line 126
    .line 127
    :try_start_0
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_5

    .line 140
    .line 141
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    check-cast v11, Ljava/lang/String;

    .line 146
    .line 147
    invoke-interface {v6, v9, v10, v11}, LU5/A;->c(JLjava/lang/String;)I

    .line 148
    .line 149
    .line 150
    goto :goto_3

    .line 151
    :catchall_0
    move-exception p0

    .line 152
    goto :goto_4

    .line 153
    :cond_5
    invoke-virtual {v4}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4}, Landroidx/room/w;->endTransaction()V

    .line 157
    .line 158
    .line 159
    goto :goto_5

    .line 160
    :goto_4
    invoke-virtual {v4}, Landroidx/room/w;->endTransaction()V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_6
    :goto_5
    iget-object v4, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 165
    .line 166
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->f()LU5/w;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    invoke-virtual {v4}, Landroidx/room/w;->beginTransaction()V

    .line 175
    .line 176
    .line 177
    :try_start_1
    invoke-interface {v6}, LU5/A;->w()Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    if-eqz v11, :cond_7

    .line 182
    .line 183
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-nez v12, :cond_7

    .line 188
    .line 189
    move v12, v0

    .line 190
    goto :goto_6

    .line 191
    :catchall_1
    move-exception p0

    .line 192
    goto/16 :goto_d

    .line 193
    .line 194
    :cond_7
    move v12, v8

    .line 195
    :goto_6
    if-eqz v12, :cond_8

    .line 196
    .line 197
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    :goto_7
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    if-eqz v13, :cond_8

    .line 206
    .line 207
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v13

    .line 211
    check-cast v13, LU5/z;

    .line 212
    .line 213
    sget-object v14, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 214
    .line 215
    iget-object v13, v13, LU5/z;->a:Ljava/lang/String;

    .line 216
    .line 217
    invoke-interface {v6, v14, v13}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    const/16 v14, -0x200

    .line 221
    .line 222
    invoke-interface {v6, v13, v14}, LU5/A;->setStopReason(Ljava/lang/String;I)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v6, v9, v10, v13}, LU5/A;->c(JLjava/lang/String;)I

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_8
    invoke-interface {v7}, LU5/w;->b()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4}, Landroidx/room/w;->endTransaction()V

    .line 236
    .line 237
    .line 238
    if-nez v12, :cond_a

    .line 239
    .line 240
    if-eqz v5, :cond_9

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_9
    move v4, v8

    .line 244
    goto :goto_9

    .line 245
    :cond_a
    :goto_8
    move v4, v0

    .line 246
    :goto_9
    iget-object v5, v3, LN5/Z;->g:Landroidx/work/impl/utils/k;

    .line 247
    .line 248
    iget-object v5, v5, Landroidx/work/impl/utils/k;->a:Landroidx/work/impl/WorkDatabase;

    .line 249
    .line 250
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->c()LU5/h;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    const-string v6, "reschedule_needed"

    .line 255
    .line 256
    invoke-interface {v5, v6}, LU5/h;->b(Ljava/lang/String;)Ljava/lang/Long;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    const-wide/16 v9, 0x0

    .line 261
    .line 262
    if-eqz v5, :cond_b

    .line 263
    .line 264
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 265
    .line 266
    .line 267
    move-result-wide v11

    .line 268
    const-wide/16 v13, 0x1

    .line 269
    .line 270
    cmp-long v5, v11, v13

    .line 271
    .line 272
    if-nez v5, :cond_b

    .line 273
    .line 274
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3}, LN5/Z;->i()V

    .line 282
    .line 283
    .line 284
    iget-object p0, v3, LN5/Z;->g:Landroidx/work/impl/utils/k;

    .line 285
    .line 286
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    new-instance v0, LU5/g;

    .line 290
    .line 291
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-direct {v0, v6, v1}, LU5/g;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 296
    .line 297
    .line 298
    iget-object p0, p0, Landroidx/work/impl/utils/k;->a:Landroidx/work/impl/WorkDatabase;

    .line 299
    .line 300
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->c()LU5/h;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-interface {p0, v0}, LU5/h;->a(LU5/g;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :cond_b
    :try_start_2
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 309
    .line 310
    const/16 v6, 0x1f

    .line 311
    .line 312
    if-lt v5, v6, :cond_c

    .line 313
    .line 314
    const/high16 v5, 0x22000000

    .line 315
    .line 316
    goto :goto_a

    .line 317
    :cond_c
    const/high16 v5, 0x20000000

    .line 318
    .line 319
    :goto_a
    new-instance v6, Landroid/content/Intent;

    .line 320
    .line 321
    invoke-direct {v6}, Landroid/content/Intent;-><init>()V

    .line 322
    .line 323
    .line 324
    new-instance v7, Landroid/content/ComponentName;

    .line 325
    .line 326
    const-class v11, Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;

    .line 327
    .line 328
    invoke-direct {v7, p0, v11}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v6, v7}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    const-string v7, "ACTION_FORCE_STOP_RESCHEDULE"

    .line 335
    .line 336
    invoke-virtual {v6, v7}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 337
    .line 338
    .line 339
    const/4 v7, -0x1

    .line 340
    invoke-static {p0, v7, v6, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-eqz v5, :cond_d

    .line 345
    .line 346
    invoke-virtual {v5}, Landroid/app/PendingIntent;->cancel()V

    .line 347
    .line 348
    .line 349
    :cond_d
    const-string v5, "activity"

    .line 350
    .line 351
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    check-cast p0, Landroid/app/ActivityManager;

    .line 356
    .line 357
    const/4 v5, 0x0

    .line 358
    invoke-virtual {p0, v5, v8, v8}, Landroid/app/ActivityManager;->getHistoricalProcessExitReasons(Ljava/lang/String;II)Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    if-eqz p0, :cond_10

    .line 363
    .line 364
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    if-nez v5, :cond_10

    .line 369
    .line 370
    iget-object v5, v2, Landroidx/work/impl/utils/k;->a:Landroidx/work/impl/WorkDatabase;

    .line 371
    .line 372
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->c()LU5/h;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    invoke-interface {v5, v1}, LU5/h;->b(Ljava/lang/String;)Ljava/lang/Long;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    if-eqz v5, :cond_e

    .line 381
    .line 382
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 383
    .line 384
    .line 385
    move-result-wide v9

    .line 386
    :cond_e
    :goto_b
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-ge v8, v5, :cond_10

    .line 391
    .line 392
    invoke-interface {p0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    check-cast v5, Landroid/app/ApplicationExitInfo;

    .line 397
    .line 398
    invoke-virtual {v5}, Landroid/app/ApplicationExitInfo;->getReason()I

    .line 399
    .line 400
    .line 401
    move-result v6

    .line 402
    const/16 v7, 0xa

    .line 403
    .line 404
    if-ne v6, v7, :cond_f

    .line 405
    .line 406
    invoke-virtual {v5}, Landroid/app/ApplicationExitInfo;->getTimestamp()J

    .line 407
    .line 408
    .line 409
    move-result-wide v5
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    .line 410
    cmp-long v5, v5, v9

    .line 411
    .line 412
    if-ltz v5, :cond_f

    .line 413
    .line 414
    goto :goto_c

    .line 415
    :cond_f
    add-int/2addr v8, v0

    .line 416
    goto :goto_b

    .line 417
    :cond_10
    if-eqz v4, :cond_11

    .line 418
    .line 419
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 424
    .line 425
    .line 426
    iget-object p0, v3, LN5/Z;->b:Landroidx/work/a;

    .line 427
    .line 428
    iget-object v0, v3, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 429
    .line 430
    iget-object v1, v3, LN5/Z;->e:Ljava/util/List;

    .line 431
    .line 432
    invoke-static {p0, v0, v1}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 433
    .line 434
    .line 435
    return-void

    .line 436
    :catch_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 437
    .line 438
    .line 439
    move-result-object p0

    .line 440
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 441
    .line 442
    .line 443
    :goto_c
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 444
    .line 445
    .line 446
    move-result-object p0

    .line 447
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v3}, LN5/Z;->i()V

    .line 451
    .line 452
    .line 453
    iget-object p0, v3, LN5/Z;->b:Landroidx/work/a;

    .line 454
    .line 455
    iget-object p0, p0, Landroidx/work/a;->d:LC4/f;

    .line 456
    .line 457
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 458
    .line 459
    .line 460
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 461
    .line 462
    .line 463
    move-result-wide v3

    .line 464
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 465
    .line 466
    .line 467
    new-instance p0, LU5/g;

    .line 468
    .line 469
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    invoke-direct {p0, v1, v0}, LU5/g;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 474
    .line 475
    .line 476
    iget-object v0, v2, Landroidx/work/impl/utils/k;->a:Landroidx/work/impl/WorkDatabase;

    .line 477
    .line 478
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->c()LU5/h;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    invoke-interface {v0, p0}, LU5/h;->a(LU5/g;)V

    .line 483
    .line 484
    .line 485
    :cond_11
    return-void

    .line 486
    :goto_d
    invoke-virtual {v4}, Landroidx/room/w;->endTransaction()V

    .line 487
    .line 488
    .line 489
    throw p0
.end method

.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/ForceStopRunnable;->b:LN5/Z;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LN5/Z;->b:Landroidx/work/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/4 v3, 0x1

    .line 14
    iget-object v4, p0, Landroidx/work/impl/utils/ForceStopRunnable;->a:Landroid/content/Context;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    :try_start_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {v4, v1}, Landroidx/work/impl/utils/l;->a(Landroid/content/Context;Landroidx/work/a;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    :goto_0
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, LN5/Z;->h()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catch_0
    :cond_1
    :goto_1
    :try_start_2
    invoke-static {v4}, LN5/E;->a(Landroid/content/Context;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_3
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    .line 53
    .line 54
    :try_start_4
    invoke-virtual {p0}, Landroidx/work/impl/utils/ForceStopRunnable;->a()V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteAccessPermException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteCantOpenDatabaseException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteDatabaseCorruptException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteDiskIOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteTableLockedException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, LN5/Z;->h()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    goto :goto_3

    .line 63
    :catch_1
    move-exception v1

    .line 64
    :try_start_5
    iget v2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 65
    .line 66
    add-int/2addr v2, v3

    .line 67
    iput v2, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I

    .line 68
    .line 69
    const/4 v5, 0x3

    .line 70
    if-lt v2, v5, :cond_3

    .line 71
    .line 72
    invoke-static {v4}, Lr2/i;->a(Landroid/content/Context;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_2

    .line 77
    .line 78
    const-string p0, "The file system on the device is in a bad state. WorkManager cannot access the app\'s internal data store."

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const-string p0, "WorkManager can\'t be accessed from direct boot, because credential encrypted storage isn\'t accessible.\nDon\'t access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"

    .line 82
    .line 83
    :goto_2
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-direct {v2, p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    iget-object p0, v0, LN5/Z;->b:Landroidx/work/a;

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    throw v2

    .line 101
    :cond_3
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    iget v1, p0, Landroidx/work/impl/utils/ForceStopRunnable;->d:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 109
    .line 110
    int-to-long v1, v1

    .line 111
    const-wide/16 v5, 0x12c

    .line 112
    .line 113
    mul-long/2addr v1, v5

    .line 114
    :try_start_6
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :catch_2
    move-exception p0

    .line 119
    :try_start_7
    const-string v1, "Unexpected SQLite exception during migrations"

    .line 120
    .line 121
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    invoke-direct {v2, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    iget-object p0, v0, LN5/Z;->b:Landroidx/work/a;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 139
    :goto_3
    invoke-virtual {v0}, LN5/Z;->h()V

    .line 140
    .line 141
    .line 142
    throw p0
.end method
