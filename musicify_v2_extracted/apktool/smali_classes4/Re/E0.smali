.class public final LRe/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/E0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSuccess(Ljava/lang/Object;)V
    .locals 14

    .line 1
    iget-object p0, p0, LRe/E0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lce/b;

    .line 4
    .line 5
    check-cast p1, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-boolean v0, Lcom/google/android/gms/internal/cast/v1;->k:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_a

    .line 15
    .line 16
    :cond_0
    iget-object v2, p0, Lce/b;->a:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v3, p0, Lce/b;->f:Lge/B;

    .line 19
    .line 20
    iget-object v4, p0, Lce/b;->c:Lce/j;

    .line 21
    .line 22
    iget-object v5, p0, Lce/b;->k:Lcom/google/android/gms/internal/cast/d0;

    .line 23
    .line 24
    iget-object v6, p0, Lce/b;->g:Lcom/google/android/gms/internal/cast/F;

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/gms/internal/cast/v1;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/cast/v1;-><init>(Landroid/content/Context;Lge/B;Lce/j;Lcom/google/android/gms/internal/cast/d0;Lcom/google/android/gms/internal/cast/F;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    const/4 v0, 0x1

    .line 38
    const/4 v4, 0x0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    const-string p0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 42
    .line 43
    invoke-virtual {p1, p0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string p0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_2

    .line 55
    .line 56
    const-string p0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 57
    .line 58
    invoke-virtual {p1, p0, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    move p0, v0

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    move p0, v4

    .line 67
    :goto_0
    const-string v5, "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"

    .line 68
    .line 69
    invoke-virtual {p1, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    const-string v6, "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"

    .line 74
    .line 75
    invoke-virtual {p1, v6, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    sput-boolean v6, Lcom/google/android/gms/internal/cast/v1;->k:Z

    .line 80
    .line 81
    if-nez p0, :cond_4

    .line 82
    .line 83
    if-nez v5, :cond_3

    .line 84
    .line 85
    if-eqz v6, :cond_13

    .line 86
    .line 87
    :cond_3
    move p0, v4

    .line 88
    :cond_4
    const-string v6, "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"

    .line 89
    .line 90
    const-wide/16 v7, 0x5

    .line 91
    .line 92
    invoke-virtual {p1, v6, v7, v8}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 93
    .line 94
    .line 95
    move-result-wide v6

    .line 96
    new-instance v8, Lcom/google/android/gms/internal/cast/i0;

    .line 97
    .line 98
    invoke-direct {v8, v2, v6, v7}, Lcom/google/android/gms/internal/cast/i0;-><init>(Landroid/content/Context;J)V

    .line 99
    .line 100
    .line 101
    iput-object v8, v1, Lcom/google/android/gms/internal/cast/v1;->h:Lcom/google/android/gms/internal/cast/i0;

    .line 102
    .line 103
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 108
    .line 109
    const-string v7, ".client_cast_analytics_data"

    .line 110
    .line 111
    invoke-static {v6, v7}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const-string v8, "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"

    .line 116
    .line 117
    invoke-virtual {p1, v8}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v8

    .line 121
    const-wide/16 v10, 0x0

    .line 122
    .line 123
    cmp-long v8, v8, v10

    .line 124
    .line 125
    if-nez v8, :cond_5

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_5
    const/4 v0, 0x2

    .line 129
    :goto_1
    iput v0, v1, Lcom/google/android/gms/internal/cast/v1;->i:I

    .line 130
    .line 131
    invoke-static {v2}, LHd/y;->b(Landroid/content/Context;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    sget-object v8, LFd/a;->e:LFd/a;

    .line 139
    .line 140
    invoke-virtual {v0, v8}, LHd/y;->c(LFd/a;)LHd/v;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const-string v8, "proto"

    .line 145
    .line 146
    const-string v9, "CAST_SENDER_SDK"

    .line 147
    .line 148
    new-instance v12, LEd/c;

    .line 149
    .line 150
    invoke-direct {v12, v8}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v8, Lcom/google/android/gms/internal/cast/r2;->b:Lcom/google/android/gms/internal/cast/r2;

    .line 154
    .line 155
    invoke-virtual {v0, v9, v12, v8}, LHd/v;->a(Ljava/lang/String;LEd/c;LEd/g;)LHd/x;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    iput-object v0, v1, Lcom/google/android/gms/internal/cast/v1;->g:LEd/h;

    .line 160
    .line 161
    const-string v0, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_6

    .line 168
    .line 169
    const-string v0, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v8

    .line 175
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iput-object p1, v1, Lcom/google/android/gms/internal/cast/v1;->e:Ljava/lang/Long;

    .line 180
    .line 181
    :cond_6
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1, v7, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-eqz p0, :cond_7

    .line 190
    .line 191
    const-string v0, "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR"

    .line 192
    .line 193
    const-string v2, "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"

    .line 194
    .line 195
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    new-instance v7, LEg/a;

    .line 204
    .line 205
    invoke-direct {v7, v0, v3}, LEg/a;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    iput-object v7, v2, Lle/p$a;->a:Lle/n;

    .line 209
    .line 210
    sget-object v0, Lbe/A;->c:Lje/d;

    .line 211
    .line 212
    filled-new-array {v0}, [Lje/d;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    iput-object v0, v2, Lle/p$a;->c:[Lje/d;

    .line 217
    .line 218
    iput-boolean v4, v2, Lle/p$a;->b:Z

    .line 219
    .line 220
    const/16 v0, 0x20ea

    .line 221
    .line 222
    iput v0, v2, Lle/p$a;->d:I

    .line 223
    .line 224
    invoke-virtual {v2}, Lle/p$a;->a()Lle/P;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v3, v4, v0}, Lke/f;->d(ILle/P;)LVe/F;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    new-instance v2, Lcom/google/android/gms/internal/cast/j1;

    .line 233
    .line 234
    invoke-direct {v2, v1, v6, p0, p1}, Lcom/google/android/gms/internal/cast/j1;-><init>(Lcom/google/android/gms/internal/cast/v1;Ljava/lang/String;ILandroid/content/SharedPreferences;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v2}, LVe/F;->f(LVe/g;)LVe/F;

    .line 238
    .line 239
    .line 240
    :cond_7
    if-eqz v5, :cond_11

    .line 241
    .line 242
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    sget-object p0, Lcom/google/android/gms/internal/cast/t3;->i:Lge/b;

    .line 246
    .line 247
    const-class p0, Lcom/google/android/gms/internal/cast/t3;

    .line 248
    .line 249
    monitor-enter p0

    .line 250
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/cast/t3;->k:Lcom/google/android/gms/internal/cast/t3;

    .line 251
    .line 252
    if-nez v0, :cond_8

    .line 253
    .line 254
    new-instance v0, Lcom/google/android/gms/internal/cast/t3;

    .line 255
    .line 256
    invoke-direct {v0, p1, v1, v6}, Lcom/google/android/gms/internal/cast/t3;-><init>(Landroid/content/SharedPreferences;Lcom/google/android/gms/internal/cast/v1;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    sput-object v0, Lcom/google/android/gms/internal/cast/t3;->k:Lcom/google/android/gms/internal/cast/t3;

    .line 260
    .line 261
    goto :goto_2

    .line 262
    :catchall_0
    move-exception v0

    .line 263
    move-object p1, v0

    .line 264
    goto/16 :goto_7

    .line 265
    .line 266
    :cond_8
    :goto_2
    sget-object p1, Lcom/google/android/gms/internal/cast/t3;->k:Lcom/google/android/gms/internal/cast/t3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 267
    .line 268
    monitor-exit p0

    .line 269
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/t3;->f:Ljava/util/HashSet;

    .line 270
    .line 271
    iget-object v0, p1, Lcom/google/android/gms/internal/cast/t3;->b:Landroid/content/SharedPreferences;

    .line 272
    .line 273
    const-string v1, "feature_usage_sdk_version"

    .line 274
    .line 275
    const/4 v2, 0x0

    .line 276
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    const-string v4, "feature_usage_package_name"

    .line 281
    .line 282
    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {p0}, Ljava/util/HashSet;->clear()V

    .line 287
    .line 288
    .line 289
    iget-object v5, p1, Lcom/google/android/gms/internal/cast/t3;->g:Ljava/util/HashSet;

    .line 290
    .line 291
    invoke-virtual {v5}, Ljava/util/HashSet;->clear()V

    .line 292
    .line 293
    .line 294
    iput-wide v10, p1, Lcom/google/android/gms/internal/cast/t3;->h:J

    .line 295
    .line 296
    sget-object v6, Lcom/google/android/gms/internal/cast/t3;->j:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    const-string v7, "feature_usage_timestamp_"

    .line 303
    .line 304
    const-string v8, "feature_usage_last_report_time"

    .line 305
    .line 306
    iget-object v9, p1, Lcom/google/android/gms/internal/cast/t3;->c:Ljava/lang/String;

    .line 307
    .line 308
    if-eqz v3, :cond_e

    .line 309
    .line 310
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-nez v2, :cond_9

    .line 315
    .line 316
    goto/16 :goto_4

    .line 317
    .line 318
    :cond_9
    invoke-interface {v0, v8, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 319
    .line 320
    .line 321
    move-result-wide v1

    .line 322
    iput-wide v1, p1, Lcom/google/android/gms/internal/cast/t3;->h:J

    .line 323
    .line 324
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 325
    .line 326
    .line 327
    move-result-wide v1

    .line 328
    new-instance v3, Ljava/util/HashSet;

    .line 329
    .line 330
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    :cond_a
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    if-eqz v6, :cond_d

    .line 350
    .line 351
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    check-cast v6, Ljava/lang/String;

    .line 356
    .line 357
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 358
    .line 359
    .line 360
    move-result v8

    .line 361
    if-eqz v8, :cond_a

    .line 362
    .line 363
    invoke-interface {v0, v6, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 364
    .line 365
    .line 366
    move-result-wide v8

    .line 367
    cmp-long v12, v8, v10

    .line 368
    .line 369
    if-eqz v12, :cond_b

    .line 370
    .line 371
    sub-long v8, v1, v8

    .line 372
    .line 373
    const-wide/32 v12, 0x48190800

    .line 374
    .line 375
    .line 376
    cmp-long v8, v8, v12

    .line 377
    .line 378
    if-lez v8, :cond_b

    .line 379
    .line 380
    invoke-virtual {v3, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    goto :goto_3

    .line 384
    :cond_b
    const-string v8, "feature_usage_timestamp_reported_feature_"

    .line 385
    .line 386
    invoke-virtual {v6, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 387
    .line 388
    .line 389
    move-result v8

    .line 390
    const/16 v9, 0x29

    .line 391
    .line 392
    if-eqz v8, :cond_c

    .line 393
    .line 394
    invoke-virtual {v6, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v6

    .line 398
    invoke-static {v6}, Lcom/google/android/gms/internal/cast/t3;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/cast/N2;

    .line 399
    .line 400
    .line 401
    move-result-object v6

    .line 402
    if-eqz v6, :cond_a

    .line 403
    .line 404
    invoke-virtual {v5, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    invoke-virtual {p0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    goto :goto_3

    .line 411
    :cond_c
    const-string v8, "feature_usage_timestamp_detected_feature_"

    .line 412
    .line 413
    invoke-virtual {v6, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 414
    .line 415
    .line 416
    move-result v8

    .line 417
    if-eqz v8, :cond_a

    .line 418
    .line 419
    invoke-virtual {v6, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v6

    .line 423
    invoke-static {v6}, Lcom/google/android/gms/internal/cast/t3;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/cast/N2;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    if-eqz v6, :cond_a

    .line 428
    .line 429
    invoke-virtual {p0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    goto :goto_3

    .line 433
    :cond_d
    invoke-virtual {p1, v3}, Lcom/google/android/gms/internal/cast/t3;->b(Ljava/util/HashSet;)V

    .line 434
    .line 435
    .line 436
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/t3;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 437
    .line 438
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/t3;->d:Lcom/google/android/gms/internal/cast/W2;

    .line 442
    .line 443
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    iget-object p0, p1, Lcom/google/android/gms/internal/cast/t3;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 447
    .line 448
    iget-object p1, p1, Lcom/google/android/gms/internal/cast/t3;->d:Lcom/google/android/gms/internal/cast/W2;

    .line 449
    .line 450
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 451
    .line 452
    .line 453
    goto :goto_6

    .line 454
    :cond_e
    :goto_4
    new-instance p0, Ljava/util/HashSet;

    .line 455
    .line 456
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 457
    .line 458
    .line 459
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    :cond_f
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 472
    .line 473
    .line 474
    move-result v3

    .line 475
    if-eqz v3, :cond_10

    .line 476
    .line 477
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    check-cast v3, Ljava/lang/String;

    .line 482
    .line 483
    invoke-virtual {v3, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    if-eqz v5, :cond_f

    .line 488
    .line 489
    invoke-virtual {p0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    goto :goto_5

    .line 493
    :cond_10
    invoke-virtual {p0, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/cast/t3;->b(Ljava/util/HashSet;)V

    .line 497
    .line 498
    .line 499
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 500
    .line 501
    .line 502
    move-result-object p0

    .line 503
    invoke-interface {p0, v1, v6}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 504
    .line 505
    .line 506
    move-result-object p0

    .line 507
    invoke-interface {p0, v4, v9}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 508
    .line 509
    .line 510
    move-result-object p0

    .line 511
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 512
    .line 513
    .line 514
    :goto_6
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzf:Lcom/google/android/gms/internal/cast/N2;

    .line 515
    .line 516
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 517
    .line 518
    .line 519
    goto :goto_8

    .line 520
    :goto_7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 521
    throw p1

    .line 522
    :cond_11
    :goto_8
    sget-boolean p0, Lcom/google/android/gms/internal/cast/v1;->k:Z

    .line 523
    .line 524
    if-eqz p0, :cond_13

    .line 525
    .line 526
    const-class p0, Lcom/google/android/gms/internal/cast/M4;

    .line 527
    .line 528
    monitor-enter p0

    .line 529
    :try_start_2
    sget-object p1, Lcom/google/android/gms/internal/cast/M4;->a:Lcom/google/android/gms/internal/cast/M4;

    .line 530
    .line 531
    if-nez p1, :cond_12

    .line 532
    .line 533
    new-instance p1, Lcom/google/android/gms/internal/cast/M4;

    .line 534
    .line 535
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 536
    .line 537
    .line 538
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 539
    .line 540
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 541
    .line 542
    .line 543
    sput-object p1, Lcom/google/android/gms/internal/cast/M4;->a:Lcom/google/android/gms/internal/cast/M4;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 544
    .line 545
    monitor-exit p0

    .line 546
    return-void

    .line 547
    :catchall_1
    move-exception v0

    .line 548
    move-object p1, v0

    .line 549
    goto :goto_9

    .line 550
    :cond_12
    monitor-exit p0

    .line 551
    return-void

    .line 552
    :goto_9
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 553
    throw p1

    .line 554
    :cond_13
    :goto_a
    return-void
.end method
