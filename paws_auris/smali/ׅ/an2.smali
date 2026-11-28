.class public final synthetic Lׅ/an2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/f01;


# instance fields
.field public final synthetic B:Lׅ/vj;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/vj;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/an2;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/an2;->B:Lׅ/vj;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/an2;->В:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lׅ/an2;->B:Lׅ/vj;

    .line 9
    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    check-cast v2, Landroid/os/Bundle;

    .line 13
    .line 14
    const-string v3, "com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"

    .line 15
    .line 16
    invoke-static {v3, v2}, Lׅ/n12;->о(Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object v0, v1, Lׅ/an2;->B:Lׅ/vj;

    .line 24
    .line 25
    move-object/from16 v2, p1

    .line 26
    .line 27
    check-cast v2, Landroid/os/Bundle;

    .line 28
    .line 29
    sget-boolean v3, Lׅ/qn2;->К:Z

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    goto/16 :goto_9

    .line 34
    .line 35
    :cond_0
    iget-object v5, v0, Lׅ/vj;->В:Landroid/content/Context;

    .line 36
    .line 37
    iget-object v6, v0, Lׅ/vj;->Х:Lׅ/xd2;

    .line 38
    .line 39
    iget-object v7, v0, Lׅ/vj;->А:Lׅ/np1;

    .line 40
    .line 41
    iget-object v8, v0, Lׅ/vj;->y:Lׅ/mi2;

    .line 42
    .line 43
    iget-object v9, v0, Lׅ/vj;->X:Lׅ/we2;

    .line 44
    .line 45
    new-instance v4, Lׅ/qn2;

    .line 46
    .line 47
    invoke-direct/range {v4 .. v9}, Lׅ/qn2;-><init>(Landroid/content/Context;Lׅ/xd2;Lׅ/np1;Lׅ/mi2;Lׅ/we2;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v3, 0x1

    .line 57
    const/4 v7, 0x0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    const-string v0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 61
    .line 62
    invoke-virtual {v2, v0, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const-string v0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 68
    .line 69
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    const-string v0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 76
    .line 77
    invoke-virtual {v2, v0, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const/4 v0, 0x0

    .line 86
    :goto_0
    const-string v8, "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"

    .line 87
    .line 88
    invoke-virtual {v2, v8, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    const-string v9, "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"

    .line 93
    .line 94
    invoke-virtual {v2, v9, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    sput-boolean v9, Lׅ/qn2;->К:Z

    .line 99
    .line 100
    if-nez v0, :cond_4

    .line 101
    .line 102
    if-nez v8, :cond_3

    .line 103
    .line 104
    if-eqz v9, :cond_12

    .line 105
    .line 106
    :cond_3
    const/4 v0, 0x0

    .line 107
    :cond_4
    const-string v9, "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"

    .line 108
    .line 109
    const-wide/16 v10, 0x5

    .line 110
    .line 111
    invoke-virtual {v2, v9, v10, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 112
    .line 113
    .line 114
    move-result-wide v9

    .line 115
    new-instance v11, Lׅ/bj2;

    .line 116
    .line 117
    invoke-direct {v11, v5, v9, v10}, Lׅ/bj2;-><init>(Landroid/content/Context;J)V

    .line 118
    .line 119
    .line 120
    iput-object v11, v4, Lׅ/qn2;->x:Lׅ/bj2;

    .line 121
    .line 122
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 127
    .line 128
    const-string v10, ".client_cast_analytics_data"

    .line 129
    .line 130
    invoke-static {v9, v10}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    const-string v11, "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"

    .line 135
    .line 136
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 137
    .line 138
    .line 139
    move-result-wide v11

    .line 140
    const-wide/16 v13, 0x0

    .line 141
    .line 142
    cmp-long v15, v11, v13

    .line 143
    .line 144
    if-nez v15, :cond_5

    .line 145
    .line 146
    const/4 v11, 0x1

    .line 147
    goto :goto_1

    .line 148
    :cond_5
    const/4 v11, 0x2

    .line 149
    :goto_1
    iput v11, v4, Lׅ/qn2;->y:I

    .line 150
    .line 151
    invoke-static {v5}, Lׅ/d42;->B(Landroid/content/Context;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lׅ/d42;->В()Lׅ/d42;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    sget-object v12, Lׅ/qi;->х:Lׅ/qi;

    .line 159
    .line 160
    invoke-virtual {v11, v12}, Lׅ/d42;->А(Lׅ/r00;)Lׅ/l22;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    const-string v12, "proto"

    .line 165
    .line 166
    new-instance v15, Lׅ/v00;

    .line 167
    .line 168
    invoke-direct {v15, v12}, Lׅ/v00;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance v12, Lׅ/sc0;

    .line 172
    .line 173
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    const-string v13, "CAST_SENDER_SDK"

    .line 177
    .line 178
    invoke-virtual {v11, v13, v15, v12}, Lׅ/l22;->В(Ljava/lang/String;Lׅ/v00;Lׅ/m32;)Lׅ/dn;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    iput-object v11, v4, Lׅ/qn2;->X:Lׅ/dn;

    .line 183
    .line 184
    const-string v11, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 185
    .line 186
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    if-eqz v11, :cond_6

    .line 191
    .line 192
    const-string v11, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 193
    .line 194
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 195
    .line 196
    .line 197
    move-result-wide v11

    .line 198
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    iput-object v2, v4, Lׅ/qn2;->х:Ljava/lang/Long;

    .line 203
    .line 204
    :cond_6
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v2, v10, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    if-eqz v0, :cond_7

    .line 213
    .line 214
    const-string v5, "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR"

    .line 215
    .line 216
    const-string v10, "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"

    .line 217
    .line 218
    filled-new-array {v5, v10}, [Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    new-instance v11, Lׅ/ll2;

    .line 227
    .line 228
    invoke-direct {v11, v6, v5, v7}, Lׅ/ll2;-><init>(Lׅ/xd2;[Ljava/lang/String;I)V

    .line 229
    .line 230
    .line 231
    iput-object v11, v10, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 232
    .line 233
    new-array v3, v3, [Lcom/google/android/gms/common/Feature;

    .line 234
    .line 235
    sget-object v5, Lׅ/ch2;->А:Lcom/google/android/gms/common/Feature;

    .line 236
    .line 237
    aput-object v5, v3, v7

    .line 238
    .line 239
    iput-object v3, v10, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 240
    .line 241
    iput-boolean v7, v10, Lׅ/wz1;->B:Z

    .line 242
    .line 243
    const/16 v3, 0x20ea

    .line 244
    .line 245
    iput v3, v10, Lׅ/wz1;->А:I

    .line 246
    .line 247
    invoke-virtual {v10}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    invoke-virtual {v6, v7, v3}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    new-instance v5, Lׅ/rk2;

    .line 256
    .line 257
    invoke-direct {v5, v4, v9, v0, v2}, Lׅ/rk2;-><init>(Lׅ/qn2;Ljava/lang/String;ILandroid/content/SharedPreferences;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v5}, Lׅ/kx0;->B(Lׅ/f01;)V

    .line 261
    .line 262
    .line 263
    :cond_7
    if-eqz v8, :cond_11

    .line 264
    .line 265
    invoke-static {v2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    sget-object v0, Lׅ/oq2;->y:Lׅ/sn0;

    .line 269
    .line 270
    const-class v3, Lׅ/oq2;

    .line 271
    .line 272
    monitor-enter v3

    .line 273
    :try_start_0
    sget-object v0, Lׅ/oq2;->К:Lׅ/oq2;

    .line 274
    .line 275
    if-nez v0, :cond_8

    .line 276
    .line 277
    new-instance v0, Lׅ/oq2;

    .line 278
    .line 279
    invoke-direct {v0, v2, v4, v9}, Lׅ/oq2;-><init>(Landroid/content/SharedPreferences;Lׅ/qn2;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    sput-object v0, Lׅ/oq2;->К:Lׅ/oq2;

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :catchall_0
    move-exception v0

    .line 286
    goto/16 :goto_7

    .line 287
    .line 288
    :cond_8
    :goto_2
    sget-object v0, Lׅ/oq2;->К:Lׅ/oq2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 289
    .line 290
    monitor-exit v3

    .line 291
    const-string v2, "feature_usage_timestamp_"

    .line 292
    .line 293
    const-string v3, "feature_usage_last_report_time"

    .line 294
    .line 295
    iget-object v4, v0, Lׅ/oq2;->А:Ljava/lang/String;

    .line 296
    .line 297
    iget-object v5, v0, Lׅ/oq2;->B:Landroid/content/SharedPreferences;

    .line 298
    .line 299
    const-string v6, "feature_usage_package_name"

    .line 300
    .line 301
    const-string v7, "feature_usage_sdk_version"

    .line 302
    .line 303
    iget-object v8, v0, Lׅ/oq2;->Х:Ljava/util/HashSet;

    .line 304
    .line 305
    const/4 v9, 0x0

    .line 306
    invoke-interface {v5, v7, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    invoke-interface {v5, v6, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v9

    .line 314
    invoke-virtual {v8}, Ljava/util/HashSet;->clear()V

    .line 315
    .line 316
    .line 317
    iget-object v11, v0, Lׅ/oq2;->X:Ljava/util/HashSet;

    .line 318
    .line 319
    invoke-virtual {v11}, Ljava/util/HashSet;->clear()V

    .line 320
    .line 321
    .line 322
    const-wide/16 v12, 0x0

    .line 323
    .line 324
    iput-wide v12, v0, Lׅ/oq2;->x:J

    .line 325
    .line 326
    sget-object v14, Lׅ/oq2;->у:Ljava/lang/String;

    .line 327
    .line 328
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v10

    .line 332
    if-eqz v10, :cond_e

    .line 333
    .line 334
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    if-nez v9, :cond_9

    .line 339
    .line 340
    goto/16 :goto_4

    .line 341
    .line 342
    :cond_9
    invoke-interface {v5, v3, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 343
    .line 344
    .line 345
    move-result-wide v3

    .line 346
    iput-wide v3, v0, Lׅ/oq2;->x:J

    .line 347
    .line 348
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 349
    .line 350
    .line 351
    move-result-wide v3

    .line 352
    new-instance v6, Ljava/util/HashSet;

    .line 353
    .line 354
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-interface {v5}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 362
    .line 363
    .line 364
    move-result-object v7

    .line 365
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 366
    .line 367
    .line 368
    move-result-object v7

    .line 369
    :cond_a
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 370
    .line 371
    .line 372
    move-result v9

    .line 373
    if-eqz v9, :cond_d

    .line 374
    .line 375
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v9

    .line 379
    check-cast v9, Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {v9, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 382
    .line 383
    .line 384
    move-result v10

    .line 385
    if-eqz v10, :cond_a

    .line 386
    .line 387
    const-wide/16 v12, 0x0

    .line 388
    .line 389
    invoke-interface {v5, v9, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 390
    .line 391
    .line 392
    move-result-wide v14

    .line 393
    cmp-long v10, v14, v12

    .line 394
    .line 395
    if-eqz v10, :cond_b

    .line 396
    .line 397
    sub-long v14, v3, v14

    .line 398
    .line 399
    const-wide/32 v16, 0x48190800

    .line 400
    .line 401
    .line 402
    cmp-long v10, v14, v16

    .line 403
    .line 404
    if-lez v10, :cond_b

    .line 405
    .line 406
    invoke-virtual {v6, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    goto :goto_3

    .line 410
    :cond_b
    const-string v10, "feature_usage_timestamp_reported_feature_"

    .line 411
    .line 412
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 413
    .line 414
    .line 415
    move-result v10

    .line 416
    const/16 v14, 0x29

    .line 417
    .line 418
    if-eqz v10, :cond_c

    .line 419
    .line 420
    invoke-virtual {v9, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v9

    .line 424
    invoke-static {v9}, Lׅ/oq2;->B(Ljava/lang/String;)Lׅ/rq2;

    .line 425
    .line 426
    .line 427
    move-result-object v9

    .line 428
    if-eqz v9, :cond_a

    .line 429
    .line 430
    invoke-virtual {v11, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    invoke-virtual {v8, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    goto :goto_3

    .line 437
    :cond_c
    const-string v10, "feature_usage_timestamp_detected_feature_"

    .line 438
    .line 439
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 440
    .line 441
    .line 442
    move-result v10

    .line 443
    if-eqz v10, :cond_a

    .line 444
    .line 445
    invoke-virtual {v9, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v9

    .line 449
    invoke-static {v9}, Lׅ/oq2;->B(Ljava/lang/String;)Lׅ/rq2;

    .line 450
    .line 451
    .line 452
    move-result-object v9

    .line 453
    if-eqz v9, :cond_a

    .line 454
    .line 455
    invoke-virtual {v8, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    goto :goto_3

    .line 459
    :cond_d
    invoke-virtual {v0, v6}, Lׅ/oq2;->А(Ljava/util/HashSet;)V

    .line 460
    .line 461
    .line 462
    iget-object v2, v0, Lׅ/oq2;->х:Lׅ/fd;

    .line 463
    .line 464
    invoke-static {v2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    iget-object v2, v0, Lׅ/oq2;->A:Lׅ/ad2;

    .line 468
    .line 469
    invoke-static {v2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 470
    .line 471
    .line 472
    iget-object v2, v0, Lׅ/oq2;->х:Lׅ/fd;

    .line 473
    .line 474
    iget-object v0, v0, Lׅ/oq2;->A:Lׅ/ad2;

    .line 475
    .line 476
    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 477
    .line 478
    .line 479
    goto :goto_6

    .line 480
    :cond_e
    :goto_4
    new-instance v8, Ljava/util/HashSet;

    .line 481
    .line 482
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 483
    .line 484
    .line 485
    invoke-interface {v5}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 486
    .line 487
    .line 488
    move-result-object v9

    .line 489
    invoke-interface {v9}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 490
    .line 491
    .line 492
    move-result-object v9

    .line 493
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 494
    .line 495
    .line 496
    move-result-object v9

    .line 497
    :cond_f
    :goto_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 498
    .line 499
    .line 500
    move-result v10

    .line 501
    if-eqz v10, :cond_10

    .line 502
    .line 503
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v10

    .line 507
    check-cast v10, Ljava/lang/String;

    .line 508
    .line 509
    invoke-virtual {v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 510
    .line 511
    .line 512
    move-result v11

    .line 513
    if-eqz v11, :cond_f

    .line 514
    .line 515
    invoke-virtual {v8, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    goto :goto_5

    .line 519
    :cond_10
    invoke-virtual {v8, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v8}, Lׅ/oq2;->А(Ljava/util/HashSet;)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    invoke-interface {v0, v7, v14}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    invoke-interface {v0, v6, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 538
    .line 539
    .line 540
    :goto_6
    sget-object v0, Lׅ/rq2;->H:Lׅ/rq2;

    .line 541
    .line 542
    invoke-static {v0}, Lׅ/oq2;->В(Lׅ/rq2;)V

    .line 543
    .line 544
    .line 545
    goto :goto_8

    .line 546
    :goto_7
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 547
    throw v0

    .line 548
    :cond_11
    :goto_8
    sget-boolean v0, Lׅ/qn2;->К:Z

    .line 549
    .line 550
    if-eqz v0, :cond_12

    .line 551
    .line 552
    invoke-static {}, Lׅ/rs2;->o()V

    .line 553
    .line 554
    .line 555
    :cond_12
    :goto_9
    return-void

    .line 556
    nop

    .line 557
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
