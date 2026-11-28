.class public abstract Lcom/google/android/gms/internal/play_billing/c;
.super Lcom/google/android/gms/internal/play_billing/i;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_10

    .line 4
    .line 5
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/j;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/i;->A(Landroid/os/Parcel;)V

    .line 14
    .line 15
    .line 16
    move-object v1, p0

    .line 17
    check-cast v1, Ls6/E;

    .line 18
    .line 19
    const/4 p0, 0x5

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const-string p1, "BillingClient"

    .line 23
    .line 24
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 25
    .line 26
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 27
    .line 28
    .line 29
    iget-object v2, v1, Ls6/E;->f:Ls6/D;

    .line 30
    .line 31
    iget-object p0, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 32
    .line 33
    iget v7, v1, Ls6/E;->h:I

    .line 34
    .line 35
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 36
    .line 37
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzbr:Lcom/google/android/gms/internal/play_billing/A2;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-virtual/range {v1 .. v7}, Ls6/E;->j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    return v0

    .line 48
    :cond_0
    const-string p2, "RESPONSE_CODE"

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_1

    .line 55
    .line 56
    const-string p1, "BillingClient"

    .line 57
    .line 58
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 59
    .line 60
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 61
    .line 62
    .line 63
    iget-object v2, v1, Ls6/E;->f:Ls6/D;

    .line 64
    .line 65
    iget-object p0, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 66
    .line 67
    iget v7, v1, Ls6/E;->h:I

    .line 68
    .line 69
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 70
    .line 71
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzby:Lcom/google/android/gms/internal/play_billing/A2;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    const/4 v6, 0x0

    .line 78
    invoke-virtual/range {v1 .. v7}, Ls6/E;->j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    return v0

    .line 82
    :cond_1
    const-string p2, "RESPONSE_CODE"

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_2

    .line 89
    .line 90
    iget-object v2, v1, Ls6/E;->f:Ls6/D;

    .line 91
    .line 92
    const-string p0, "RESPONSE_CODE"

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    const-string p2, "DEBUG_MESSAGE"

    .line 99
    .line 100
    const-string p3, ""

    .line 101
    .line 102
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-static {p0, p2}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iget-object p0, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 111
    .line 112
    const-string p2, "RESPONSE_CODE"

    .line 113
    .line 114
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzbz:Lcom/google/android/gms/internal/play_billing/A2;

    .line 115
    .line 116
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    const-string p1, "Response code from Phonesky: "

    .line 125
    .line 126
    invoke-static {p0, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    iget v7, v1, Ls6/E;->h:I

    .line 131
    .line 132
    invoke-virtual/range {v1 .. v7}, Ls6/E;->j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    return v0

    .line 136
    :cond_2
    const-string p2, "BILLING_API_VERSION_KEY"

    .line 137
    .line 138
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    if-nez p2, :cond_3

    .line 143
    .line 144
    const-string p1, "BillingClient"

    .line 145
    .line 146
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 147
    .line 148
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 149
    .line 150
    .line 151
    iget-object v2, v1, Ls6/E;->f:Ls6/D;

    .line 152
    .line 153
    iget-object p0, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 154
    .line 155
    iget v7, v1, Ls6/E;->h:I

    .line 156
    .line 157
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 158
    .line 159
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzbx:Lcom/google/android/gms/internal/play_billing/A2;

    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    const/4 v6, 0x0

    .line 166
    invoke-virtual/range {v1 .. v7}, Ls6/E;->j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    return v0

    .line 170
    :cond_3
    const-string p2, "BILLING_API_VERSION_KEY"

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    iget-object v2, v1, Ls6/E;->i:Lcom/android/billingclient/api/b;

    .line 177
    .line 178
    invoke-static {v2, p2}, Lcom/android/billingclient/api/b;->p(Lcom/android/billingclient/api/b;I)V

    .line 179
    .line 180
    .line 181
    if-lt p2, p0, :cond_4

    .line 182
    .line 183
    move v3, v0

    .line 184
    goto :goto_0

    .line 185
    :cond_4
    move v3, p3

    .line 186
    :goto_0
    iput-boolean v3, v2, Lcom/android/billingclient/api/b;->l:Z

    .line 187
    .line 188
    const/4 v3, 0x3

    .line 189
    if-lt p2, v3, :cond_5

    .line 190
    .line 191
    move p2, v0

    .line 192
    goto :goto_1

    .line 193
    :cond_5
    move p2, p3

    .line 194
    :goto_1
    iput-boolean p2, v2, Lcom/android/billingclient/api/b;->k:Z

    .line 195
    .line 196
    const-string p2, "EXPERIMENT_VALUES_KEY"

    .line 197
    .line 198
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    if-eqz p2, :cond_6

    .line 203
    .line 204
    :try_start_0
    const-string v2, "DELEGATION_API_ENABLED_KEY"

    .line 205
    .line 206
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    sput-boolean v2, LGj/a;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :catchall_0
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    const-string v4, "Error reading EnableDelegationApi experiment flag: "

    .line 218
    .line 219
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    const-string v2, "BillingClient"

    .line 223
    .line 224
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    :goto_2
    :try_start_1
    const-string v2, "AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"

    .line 228
    .line 229
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 230
    .line 231
    .line 232
    goto :goto_3

    .line 233
    :catchall_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    const-string v4, "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: "

    .line 238
    .line 239
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    const-string v2, "BillingClient"

    .line 243
    .line 244
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :goto_3
    :try_start_2
    const-string v2, "AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"

    .line 248
    .line 249
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 250
    .line 251
    .line 252
    move-result-wide v4

    .line 253
    sput-wide v4, LGj/a;->c:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :catchall_2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    const-string v4, "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: "

    .line 261
    .line 262
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    const-string v2, "BillingClient"

    .line 266
    .line 267
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :goto_4
    :try_start_3
    const-string v2, "AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"

    .line 271
    .line 272
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    sput v2, LGj/a;->d:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :catchall_3
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    const-string v4, "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: "

    .line 284
    .line 285
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    const-string v2, "BillingClient"

    .line 289
    .line 290
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    :goto_5
    :try_start_4
    const-string v2, "ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK"

    .line 294
    .line 295
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    sput-boolean v2, LGj/a;->e:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 300
    .line 301
    goto :goto_6

    .line 302
    :catchall_4
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p2

    .line 306
    const-string v2, "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: "

    .line 307
    .line 308
    invoke-virtual {v2, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    const-string p2, "BillingClient"

    .line 312
    .line 313
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_6
    :goto_6
    const-string p2, "ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY"

    .line 317
    .line 318
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    if-nez p1, :cond_7

    .line 323
    .line 324
    goto :goto_a

    .line 325
    :cond_7
    const/4 p2, 0x4

    .line 326
    new-array p2, p2, [Ljava/lang/Object;

    .line 327
    .line 328
    invoke-static {}, Ls6/Y;->values()[Ls6/Y;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    array-length v4, v2

    .line 333
    move v5, p3

    .line 334
    move v6, v5

    .line 335
    :goto_7
    if-ge v5, v4, :cond_a

    .line 336
    .line 337
    aget-object v7, v2, v5

    .line 338
    .line 339
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    invoke-virtual {p1, v8, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    if-eqz v8, :cond_9

    .line 348
    .line 349
    array-length v8, p2

    .line 350
    add-int/lit8 v9, v6, 0x1

    .line 351
    .line 352
    invoke-static {v8, v9}, LEg/b;->h(II)I

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    if-gt v10, v8, :cond_8

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_8
    invoke-static {p2, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object p2

    .line 363
    :goto_8
    aput-object v7, p2, v6

    .line 364
    .line 365
    move v6, v9

    .line 366
    :cond_9
    add-int/2addr v5, v0

    .line 367
    goto :goto_7

    .line 368
    :cond_a
    iget-object p1, v1, Ls6/E;->i:Lcom/android/billingclient/api/b;

    .line 369
    .line 370
    if-eqz v6, :cond_c

    .line 371
    .line 372
    if-eq v6, v0, :cond_b

    .line 373
    .line 374
    invoke-static {v6, p2}, Lcom/google/android/gms/internal/play_billing/H;->y(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/H;

    .line 375
    .line 376
    .line 377
    move-result-object p2

    .line 378
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->size()I

    .line 379
    .line 380
    .line 381
    goto :goto_9

    .line 382
    :cond_b
    aget-object p2, p2, p3

    .line 383
    .line 384
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    new-instance v2, Lcom/google/android/gms/internal/play_billing/Q;

    .line 388
    .line 389
    invoke-direct {v2, p2}, Lcom/google/android/gms/internal/play_billing/Q;-><init>(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    move-object p2, v2

    .line 393
    goto :goto_9

    .line 394
    :cond_c
    sget-object p2, Lcom/google/android/gms/internal/play_billing/P;->k:Lcom/google/android/gms/internal/play_billing/P;

    .line 395
    .line 396
    :goto_9
    iput-object p2, p1, Lcom/android/billingclient/api/b;->E:Lcom/google/android/gms/internal/play_billing/H;

    .line 397
    .line 398
    iget-object p2, p1, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 399
    .line 400
    if-eqz p2, :cond_d

    .line 401
    .line 402
    iget-object p2, p1, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 403
    .line 404
    iget-object p1, p1, Lcom/android/billingclient/api/b;->E:Lcom/google/android/gms/internal/play_billing/H;

    .line 405
    .line 406
    iput-object p1, p2, Ls6/a0;->g:Lcom/google/android/gms/internal/play_billing/H;

    .line 407
    .line 408
    :cond_d
    :goto_a
    iget-object p1, v1, Ls6/E;->i:Lcom/android/billingclient/api/b;

    .line 409
    .line 410
    iget p2, p1, Lcom/android/billingclient/api/b;->m:I

    .line 411
    .line 412
    if-ge p2, v3, :cond_e

    .line 413
    .line 414
    const-string p1, "BillingClient"

    .line 415
    .line 416
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 417
    .line 418
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 419
    .line 420
    .line 421
    iget-object v2, v1, Ls6/E;->f:Ls6/D;

    .line 422
    .line 423
    iget-object p0, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 424
    .line 425
    iget v7, v1, Ls6/E;->h:I

    .line 426
    .line 427
    sget-object v3, Lcom/android/billingclient/api/i;->b:Lcom/android/billingclient/api/d;

    .line 428
    .line 429
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzJ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 430
    .line 431
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    const/4 v6, 0x0

    .line 436
    invoke-virtual/range {v1 .. v7}, Ls6/E;->j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V

    .line 437
    .line 438
    .line 439
    goto :goto_b

    .line 440
    :cond_e
    iget-object p0, v1, Ls6/E;->f:Ls6/D;

    .line 441
    .line 442
    iget-object p2, v1, Ls6/E;->g:Ljava/lang/Boolean;

    .line 443
    .line 444
    iget v1, v1, Ls6/E;->h:I

    .line 445
    .line 446
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 447
    .line 448
    .line 449
    move-result p2

    .line 450
    invoke-static {p1, p3}, Lcom/android/billingclient/api/b;->q(Lcom/android/billingclient/api/b;I)V

    .line 451
    .line 452
    .line 453
    iget-object v2, p1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 454
    .line 455
    monitor-enter v2

    .line 456
    :try_start_5
    iget p1, p1, Lcom/android/billingclient/api/b;->b:I

    .line 457
    .line 458
    if-ne p1, v3, :cond_f

    .line 459
    .line 460
    monitor-exit v2

    .line 461
    goto :goto_b

    .line 462
    :catchall_5
    move-exception v0

    .line 463
    move-object p0, v0

    .line 464
    goto :goto_c

    .line 465
    :cond_f
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 466
    invoke-virtual {p0, v1, p2}, Ls6/D;->c(IZ)V

    .line 467
    .line 468
    .line 469
    sget-object p1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 470
    .line 471
    invoke-virtual {p0, p1}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 472
    .line 473
    .line 474
    :goto_b
    return v0

    .line 475
    :goto_c
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 476
    throw p0

    .line 477
    :cond_10
    return p3
.end method
