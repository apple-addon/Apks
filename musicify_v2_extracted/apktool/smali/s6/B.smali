.class public final synthetic Ls6/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ls6/D;


# direct methods
.method public synthetic constructor <init>(Ls6/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/B;->a:Ls6/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 15

    .line 1
    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Ls6/B;->a:Ls6/D;

    .line 3
    .line 4
    iget-object p0, v2, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v3

    .line 9
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/b;->b:I

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v4, 0x3

    .line 13
    if-ne v0, v4, :cond_0

    .line 14
    .line 15
    monitor-exit v3

    .line 16
    return-object v8

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    move-object p0, v0

    .line 19
    goto/16 :goto_11

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lcom/android/billingclient/api/b;->b:I

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    move v6, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v6, v5

    .line 29
    :goto_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    const-string v0, "accountName"

    .line 37
    .line 38
    invoke-static {v0, v8}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v3, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v7, p0, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 45
    .line 46
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v9

    .line 50
    invoke-static {v0, v3, v9, v10}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move-object v0, v8

    .line 55
    :goto_1
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 56
    .line 57
    iget-object v7, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter v7

    .line 60
    :try_start_1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 61
    .line 62
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    if-nez p0, :cond_3

    .line 64
    .line 65
    iget-object p0, v2, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 66
    .line 67
    invoke-virtual {p0, v5}, Lcom/android/billingclient/api/b;->E(I)V

    .line 68
    .line 69
    .line 70
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 71
    .line 72
    sget-object v1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 73
    .line 74
    invoke-virtual {p0, v1, v0}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v1}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 78
    .line 79
    .line 80
    return-object v8

    .line 81
    :cond_3
    iget-object v7, v2, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 82
    .line 83
    iget-object v7, v7, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    :try_start_2
    const-string v9, "inapp"

    .line 90
    .line 91
    const/16 v10, 0x19

    .line 92
    .line 93
    invoke-interface {p0, v10, v7, v9}, Lcom/google/android/gms/internal/play_billing/f;->K0(ILjava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 97
    if-nez v9, :cond_6

    .line 98
    .line 99
    iget-object v3, v2, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 100
    .line 101
    iget-object v0, v3, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 102
    .line 103
    const-class v0, Ls6/W;

    .line 104
    .line 105
    monitor-enter v0

    .line 106
    monitor-exit v0

    .line 107
    const-class v0, Ls6/W;

    .line 108
    .line 109
    monitor-enter v0

    .line 110
    monitor-exit v0

    .line 111
    const-class v0, Ls6/W;

    .line 112
    .line 113
    monitor-enter v0

    .line 114
    monitor-exit v0

    .line 115
    const-class v0, Ls6/W;

    .line 116
    .line 117
    monitor-enter v0

    .line 118
    monitor-exit v0

    .line 119
    const-wide/16 v9, 0x64

    .line 120
    .line 121
    move-object v0, v8

    .line 122
    :goto_2
    int-to-long v11, v5

    .line 123
    const-wide/16 v13, 0x3

    .line 124
    .line 125
    cmp-long v4, v11, v13

    .line 126
    .line 127
    if-gtz v4, :cond_5

    .line 128
    .line 129
    :try_start_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v7, Landroid/os/Bundle;

    .line 134
    .line 135
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v11, "callingPackage"

    .line 139
    .line 140
    iget-object v12, v3, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 141
    .line 142
    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    invoke-virtual {v7, v11, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object v11, v3, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 150
    .line 151
    iget-object v12, v3, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 152
    .line 153
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 154
    .line 155
    .line 156
    move-result-wide v12

    .line 157
    invoke-static {v7, v11, v12, v13}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 158
    .line 159
    .line 160
    iget-object v11, v3, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 161
    .line 162
    if-eqz v11, :cond_4

    .line 163
    .line 164
    const-string v11, "enablePendingPurchases"

    .line 165
    .line 166
    invoke-virtual {v7, v11, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :catch_0
    move-exception v0

    .line 171
    goto :goto_4

    .line 172
    :catch_1
    move-exception v0

    .line 173
    move-object p0, v0

    .line 174
    goto :goto_5

    .line 175
    :cond_4
    :goto_3
    iget-object v11, v3, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 176
    .line 177
    invoke-virtual {v11}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    new-instance v12, Ls6/E;

    .line 182
    .line 183
    invoke-direct {v12, v3, v2, v0, v5}, Ls6/E;-><init>(Lcom/android/billingclient/api/b;Ls6/D;Ljava/lang/Boolean;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p0, v11, v7, v12}, Lcom/google/android/gms/internal/play_billing/f;->G0(Ljava/lang/String;Landroid/os/Bundle;Ls6/E;)V
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 187
    .line 188
    .line 189
    goto/16 :goto_10

    .line 190
    .line 191
    :goto_4
    if-eqz v4, :cond_5

    .line 192
    .line 193
    const-string v4, "BillingClient"

    .line 194
    .line 195
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :try_start_4
    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_2

    .line 199
    .line 200
    .line 201
    long-to-double v9, v9

    .line 202
    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    .line 203
    .line 204
    mul-double/2addr v9, v11

    .line 205
    const-wide/32 v11, 0xea60

    .line 206
    .line 207
    .line 208
    long-to-double v11, v11

    .line 209
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->min(DD)D

    .line 210
    .line 211
    .line 212
    move-result-wide v9

    .line 213
    double-to-long v9, v9

    .line 214
    add-int/2addr v5, v1

    .line 215
    goto :goto_2

    .line 216
    :catch_2
    move-exception v0

    .line 217
    move-object p0, v0

    .line 218
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, p0, v6, v5}, Ls6/D;->e(Ljava/lang/Exception;ZI)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_10

    .line 229
    .line 230
    :goto_5
    invoke-virtual {v2, p0, v6, v5}, Ls6/D;->e(Ljava/lang/Exception;ZI)V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_10

    .line 234
    .line 235
    :cond_5
    invoke-virtual {v2, v0, v6, v5}, Ls6/D;->e(Ljava/lang/Exception;ZI)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_10

    .line 239
    .line 240
    :cond_6
    const/16 v9, 0x1d

    .line 241
    .line 242
    move v11, v4

    .line 243
    move v10, v9

    .line 244
    :goto_6
    if-lt v10, v4, :cond_9

    .line 245
    .line 246
    :try_start_5
    const-string v11, "BillingClient"

    .line 247
    .line 248
    const-string v12, "trying subs apiVersion: "

    .line 249
    .line 250
    invoke-static {v10, v12}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v12

    .line 254
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    if-nez v0, :cond_7

    .line 258
    .line 259
    const-string v11, "subs"

    .line 260
    .line 261
    invoke-interface {p0, v10, v7, v11}, Lcom/google/android/gms/internal/play_billing/f;->K0(ILjava/lang/String;Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    goto :goto_7

    .line 266
    :catch_3
    move-exception v0

    .line 267
    move-object p0, v0

    .line 268
    goto/16 :goto_f

    .line 269
    .line 270
    :cond_7
    const-string v11, "subs"

    .line 271
    .line 272
    invoke-interface {p0, v10, v0, v7, v11}, Lcom/google/android/gms/internal/play_billing/f;->k0(ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)I

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    :goto_7
    if-nez v11, :cond_8

    .line 277
    .line 278
    const-string v12, "BillingClient"

    .line 279
    .line 280
    const-string v13, "highestLevelSupportedForSubs: "

    .line 281
    .line 282
    invoke-static {v10, v13}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v13

    .line 286
    invoke-static {v12, v13}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_8
    add-int/lit8 v10, v10, -0x1

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_9
    move v10, v5

    .line 294
    :goto_8
    iget-object v12, v2, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 295
    .line 296
    const/4 v13, 0x5

    .line 297
    if-lt v10, v13, :cond_a

    .line 298
    .line 299
    move v14, v1

    .line 300
    goto :goto_9

    .line 301
    :cond_a
    move v14, v5

    .line 302
    :goto_9
    iput-boolean v14, v12, Lcom/android/billingclient/api/b;->l:Z

    .line 303
    .line 304
    if-lt v10, v4, :cond_b

    .line 305
    .line 306
    goto :goto_a

    .line 307
    :cond_b
    move v1, v5

    .line 308
    :goto_a
    iput-boolean v1, v12, Lcom/android/billingclient/api/b;->k:Z

    .line 309
    .line 310
    if-ge v10, v4, :cond_c

    .line 311
    .line 312
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzi:Lcom/google/android/gms/internal/play_billing/A2;

    .line 313
    .line 314
    const-string v1, "BillingClient"

    .line 315
    .line 316
    const-string v10, "In-app billing API does not support subscription on this device."

    .line 317
    .line 318
    invoke-static {v1, v10}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_c
    :goto_b
    if-lt v9, v4, :cond_f

    .line 322
    .line 323
    const-string v1, "BillingClient"

    .line 324
    .line 325
    const-string v10, "trying inapp apiVersion: "

    .line 326
    .line 327
    invoke-static {v9, v10}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    invoke-static {v1, v10}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    if-nez v0, :cond_d

    .line 335
    .line 336
    const-string v1, "inapp"

    .line 337
    .line 338
    invoke-interface {p0, v9, v7, v1}, Lcom/google/android/gms/internal/play_billing/f;->K0(ILjava/lang/String;Ljava/lang/String;)I

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    :goto_c
    move v11, v1

    .line 343
    goto :goto_d

    .line 344
    :cond_d
    const-string v1, "inapp"

    .line 345
    .line 346
    invoke-interface {p0, v9, v0, v7, v1}, Lcom/google/android/gms/internal/play_billing/f;->k0(ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    goto :goto_c

    .line 351
    :goto_d
    if-nez v11, :cond_e

    .line 352
    .line 353
    iput v9, v12, Lcom/android/billingclient/api/b;->m:I

    .line 354
    .line 355
    const-string p0, "BillingClient"

    .line 356
    .line 357
    new-instance v0, Ljava/lang/StringBuilder;

    .line 358
    .line 359
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 360
    .line 361
    .line 362
    const-string v1, "mHighestLevelSupportedForInApp: "

    .line 363
    .line 364
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-static {p0, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    goto :goto_e

    .line 378
    :cond_e
    add-int/lit8 v9, v9, -0x1

    .line 379
    .line 380
    goto :goto_b

    .line 381
    :cond_f
    :goto_e
    iget p0, v12, Lcom/android/billingclient/api/b;->m:I

    .line 382
    .line 383
    invoke-static {v12, p0}, Lcom/android/billingclient/api/b;->p(Lcom/android/billingclient/api/b;I)V

    .line 384
    .line 385
    .line 386
    iget p0, v12, Lcom/android/billingclient/api/b;->m:I

    .line 387
    .line 388
    if-ge p0, v4, :cond_10

    .line 389
    .line 390
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzJ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 391
    .line 392
    const-string p0, "BillingClient"

    .line 393
    .line 394
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 395
    .line 396
    invoke-static {p0, v13}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 397
    .line 398
    .line 399
    :cond_10
    move-object v4, v3

    .line 400
    invoke-static {v12, v11}, Lcom/android/billingclient/api/b;->q(Lcom/android/billingclient/api/b;I)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 401
    .line 402
    .line 403
    if-nez v11, :cond_11

    .line 404
    .line 405
    invoke-virtual {v2, v5, v6}, Ls6/D;->c(IZ)V

    .line 406
    .line 407
    .line 408
    sget-object p0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 409
    .line 410
    invoke-virtual {v2, p0}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 411
    .line 412
    .line 413
    return-object v8

    .line 414
    :cond_11
    sget-object v3, Lcom/android/billingclient/api/i;->b:Lcom/android/billingclient/api/d;

    .line 415
    .line 416
    const/4 v5, 0x0

    .line 417
    const/4 v7, 0x0

    .line 418
    invoke-virtual/range {v2 .. v7}, Ls6/D;->b(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;ZI)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v2, v3}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 422
    .line 423
    .line 424
    return-object v8

    .line 425
    :goto_f
    invoke-virtual {v2, p0, v6}, Ls6/D;->f(Ljava/lang/Exception;Z)V

    .line 426
    .line 427
    .line 428
    goto :goto_10

    .line 429
    :catch_4
    move-exception v0

    .line 430
    move-object p0, v0

    .line 431
    invoke-virtual {v2, p0, v6}, Ls6/D;->f(Ljava/lang/Exception;Z)V

    .line 432
    .line 433
    .line 434
    :goto_10
    return-object v8

    .line 435
    :catchall_1
    move-exception v0

    .line 436
    move-object p0, v0

    .line 437
    :try_start_6
    monitor-exit v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 438
    throw p0

    .line 439
    :goto_11
    :try_start_7
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 440
    throw p0
.end method
