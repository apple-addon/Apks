.class public final Lׅ/ad2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, Lׅ/ad2;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, Lׅ/ad2;->B:I

    iput-object p2, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/yc2;Lׅ/a4;)V
    .locals 0

    const/4 p1, 0x2

    iput p1, p0, Lׅ/ad2;->B:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget v0, p0, Lׅ/ad2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "feature_usage_timestamp_reported_feature_"

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lׅ/oq2;

    .line 11
    .line 12
    iget-object v2, v1, Lׅ/oq2;->B:Landroid/content/SharedPreferences;

    .line 13
    .line 14
    iget-object v3, v1, Lׅ/oq2;->Х:Ljava/util/HashSet;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/util/HashSet;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    iget-object v4, v1, Lׅ/oq2;->X:Ljava/util/HashSet;

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eq v5, v6, :cond_1

    .line 32
    .line 33
    const-wide/32 v5, 0x5265c00

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-wide/32 v5, 0xa4cb800

    .line 38
    .line 39
    .line 40
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v7

    .line 44
    iget-wide v9, v1, Lׅ/oq2;->x:J

    .line 45
    .line 46
    const-wide/16 v11, 0x0

    .line 47
    .line 48
    cmp-long v13, v9, v11

    .line 49
    .line 50
    if-eqz v13, :cond_2

    .line 51
    .line 52
    sub-long v9, v7, v9

    .line 53
    .line 54
    cmp-long v13, v9, v5

    .line 55
    .line 56
    if-ltz v13, :cond_6

    .line 57
    .line 58
    :cond_2
    sget-object v5, Lׅ/oq2;->y:Lׅ/sn0;

    .line 59
    .line 60
    const-string v6, "Upload the feature usage report."

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    new-array v9, v9, [Ljava/lang/Object;

    .line 64
    .line 65
    invoke-virtual {v5, v6, v9}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lׅ/yq2;->K()Lׅ/xq2;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    sget-object v6, Lׅ/oq2;->у:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v5}, Lׅ/vv2;->А()V

    .line 75
    .line 76
    .line 77
    iget-object v9, v5, Lׅ/vv2;->A:Lׅ/wv2;

    .line 78
    .line 79
    check-cast v9, Lׅ/yq2;

    .line 80
    .line 81
    invoke-static {v9, v6}, Lׅ/yq2;->H(Lׅ/yq2;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v6, v1, Lׅ/oq2;->А:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v5}, Lׅ/vv2;->А()V

    .line 87
    .line 88
    .line 89
    iget-object v9, v5, Lׅ/vv2;->A:Lׅ/wv2;

    .line 90
    .line 91
    check-cast v9, Lׅ/yq2;

    .line 92
    .line 93
    invoke-static {v9, v6}, Lׅ/yq2;->Н(Lׅ/yq2;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5}, Lׅ/vv2;->В()Lׅ/wv2;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Lׅ/yq2;

    .line 101
    .line 102
    new-instance v6, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lׅ/uq2;->K()Lׅ/tq2;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-virtual {v9}, Lׅ/vv2;->А()V

    .line 115
    .line 116
    .line 117
    iget-object v10, v9, Lׅ/vv2;->A:Lׅ/wv2;

    .line 118
    .line 119
    check-cast v10, Lׅ/uq2;

    .line 120
    .line 121
    invoke-static {v10, v6}, Lׅ/uq2;->Н(Lׅ/uq2;Ljava/util/ArrayList;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9}, Lׅ/vv2;->А()V

    .line 125
    .line 126
    .line 127
    iget-object v6, v9, Lׅ/vv2;->A:Lׅ/wv2;

    .line 128
    .line 129
    check-cast v6, Lׅ/uq2;

    .line 130
    .line 131
    invoke-static {v6, v5}, Lׅ/uq2;->H(Lׅ/uq2;Lׅ/yq2;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v9}, Lׅ/vv2;->В()Lׅ/wv2;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    check-cast v5, Lׅ/uq2;

    .line 139
    .line 140
    invoke-static {}, Lׅ/ir2;->Н()Lׅ/hr2;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v6}, Lׅ/vv2;->А()V

    .line 145
    .line 146
    .line 147
    iget-object v9, v6, Lׅ/vv2;->A:Lׅ/wv2;

    .line 148
    .line 149
    check-cast v9, Lׅ/ir2;

    .line 150
    .line 151
    invoke-static {v9, v5}, Lׅ/ir2;->P(Lׅ/ir2;Lׅ/uq2;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6}, Lׅ/vv2;->В()Lׅ/wv2;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Lׅ/ir2;

    .line 159
    .line 160
    iget-object v6, v1, Lׅ/oq2;->В:Lׅ/qn2;

    .line 161
    .line 162
    const/16 v9, 0xf3

    .line 163
    .line 164
    invoke-virtual {v6, v5, v9}, Lׅ/qn2;->В(Lׅ/ir2;I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_5

    .line 176
    .line 177
    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    .line 178
    .line 179
    .line 180
    invoke-interface {v4, v3}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-eqz v4, :cond_5

    .line 192
    .line 193
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    check-cast v4, Lׅ/rq2;

    .line 198
    .line 199
    iget v4, v4, Lׅ/rq2;->B:I

    .line 200
    .line 201
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-static {v0, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-interface {v2, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-eqz v9, :cond_4

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_4
    const-string v6, "feature_usage_timestamp_detected_feature_"

    .line 217
    .line 218
    invoke-static {v6, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    :goto_2
    invoke-static {v0, v4}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-static {v6, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    if-nez v9, :cond_3

    .line 231
    .line 232
    invoke-interface {v2, v6, v11, v12}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 233
    .line 234
    .line 235
    move-result-wide v9

    .line 236
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 237
    .line 238
    .line 239
    cmp-long v6, v9, v11

    .line 240
    .line 241
    if-eqz v6, :cond_3

    .line 242
    .line 243
    invoke-interface {v5, v4, v9, v10}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 244
    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_5
    iput-wide v7, v1, Lׅ/oq2;->x:J

    .line 248
    .line 249
    const-string v0, "feature_usage_last_report_time"

    .line 250
    .line 251
    invoke-interface {v5, v0, v7, v8}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 256
    .line 257
    .line 258
    :cond_6
    :goto_3
    return-void

    .line 259
    :pswitch_0
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, Lׅ/wt2;

    .line 262
    .line 263
    const/4 v1, 0x0

    .line 264
    invoke-virtual {v0, v1}, Lׅ/wt2;->x(Z)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :pswitch_1
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v0, Lׅ/zp2;

    .line 271
    .line 272
    iget-object v1, v0, Lׅ/zp2;->X:Lׅ/dq2;

    .line 273
    .line 274
    if-eqz v1, :cond_7

    .line 275
    .line 276
    iget-object v2, v0, Lׅ/zp2;->А:Lׅ/jq2;

    .line 277
    .line 278
    iget-object v3, v0, Lׅ/zp2;->В:Lׅ/qn2;

    .line 279
    .line 280
    invoke-virtual {v2, v1}, Lׅ/jq2;->B(Lׅ/dq2;)Lׅ/hr2;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Lׅ/vv2;->В()Lׅ/wv2;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    check-cast v1, Lׅ/ir2;

    .line 289
    .line 290
    const/16 v2, 0xdf

    .line 291
    .line 292
    invoke-virtual {v3, v1, v2}, Lׅ/qn2;->В(Lׅ/ir2;I)V

    .line 293
    .line 294
    .line 295
    :cond_7
    invoke-virtual {v0}, Lׅ/zp2;->х()V

    .line 296
    .line 297
    .line 298
    return-void

    .line 299
    :pswitch_2
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v0, Lׅ/gl2;

    .line 302
    .line 303
    iget-object v0, v0, Lׅ/gl2;->y:Ljava/util/List;

    .line 304
    .line 305
    if-eqz v0, :cond_8

    .line 306
    .line 307
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 308
    .line 309
    .line 310
    :cond_8
    const/4 v0, 0x0

    .line 311
    throw v0

    .line 312
    :pswitch_3
    const-string v0, "Timed out (timeout delayed by "

    .line 313
    .line 314
    iget-object v1, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v1, Lׅ/tk2;

    .line 317
    .line 318
    if-nez v1, :cond_9

    .line 319
    .line 320
    goto/16 :goto_8

    .line 321
    .line 322
    :cond_9
    iget-object v2, v1, Lׅ/tk2;->Р:Lׅ/mk2;

    .line 323
    .line 324
    if-eqz v2, :cond_11

    .line 325
    .line 326
    const/4 v3, 0x0

    .line 327
    iput-object v3, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 328
    .line 329
    invoke-interface {v2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    if-eqz v4, :cond_d

    .line 334
    .line 335
    iget-object v0, v1, Lׅ/ek2;->B:Ljava/lang/Object;

    .line 336
    .line 337
    if-nez v0, :cond_c

    .line 338
    .line 339
    invoke-interface {v2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-eqz v0, :cond_a

    .line 344
    .line 345
    invoke-static {v2}, Lׅ/tk2;->X(Lׅ/mk2;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    sget-object v2, Lׅ/ek2;->H:Lׅ/u12;

    .line 350
    .line 351
    invoke-virtual {v2, v1, v3, v0}, Lׅ/u12;->O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_11

    .line 356
    .line 357
    invoke-static {v1}, Lׅ/tk2;->y(Lׅ/tk2;)V

    .line 358
    .line 359
    .line 360
    goto/16 :goto_8

    .line 361
    .line 362
    :cond_a
    new-instance v0, Lׅ/vj2;

    .line 363
    .line 364
    invoke-direct {v0, v1, v2}, Lׅ/vj2;-><init>(Lׅ/tk2;Lׅ/mk2;)V

    .line 365
    .line 366
    .line 367
    sget-object v4, Lׅ/ek2;->H:Lׅ/u12;

    .line 368
    .line 369
    invoke-virtual {v4, v1, v3, v0}, Lׅ/u12;->O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    if-eqz v3, :cond_b

    .line 374
    .line 375
    :try_start_0
    sget-object v3, Lׅ/ik2;->B:Lׅ/ik2;

    .line 376
    .line 377
    invoke-interface {v2, v0, v3}, Lׅ/mk2;->В(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 378
    .line 379
    .line 380
    goto/16 :goto_8

    .line 381
    .line 382
    :catchall_0
    move-exception v2

    .line 383
    :try_start_1
    new-instance v3, Lׅ/xj2;

    .line 384
    .line 385
    invoke-direct {v3, v2}, Lׅ/xj2;-><init>(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Error; {:try_start_1 .. :try_end_1} :catch_0

    .line 386
    .line 387
    .line 388
    goto :goto_4

    .line 389
    :catch_0
    sget-object v3, Lׅ/xj2;->B:Lׅ/xj2;

    .line 390
    .line 391
    :goto_4
    sget-object v2, Lׅ/ek2;->H:Lׅ/u12;

    .line 392
    .line 393
    invoke-virtual {v2, v1, v0, v3}, Lׅ/u12;->O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    goto/16 :goto_8

    .line 397
    .line 398
    :cond_b
    iget-object v0, v1, Lׅ/ek2;->B:Ljava/lang/Object;

    .line 399
    .line 400
    :cond_c
    instance-of v1, v0, Lׅ/uj2;

    .line 401
    .line 402
    if-eqz v1, :cond_11

    .line 403
    .line 404
    check-cast v0, Lׅ/uj2;

    .line 405
    .line 406
    iget-boolean v0, v0, Lׅ/uj2;->В:Z

    .line 407
    .line 408
    invoke-interface {v2, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 409
    .line 410
    .line 411
    goto/16 :goto_8

    .line 412
    .line 413
    :cond_d
    const/4 v4, 0x1

    .line 414
    :try_start_2
    iget-object v5, v1, Lׅ/tk2;->P:Ljava/util/concurrent/ScheduledFuture;

    .line 415
    .line 416
    iput-object v3, v1, Lׅ/tk2;->P:Ljava/util/concurrent/ScheduledFuture;

    .line 417
    .line 418
    const-string v6, "Timed out"
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 419
    .line 420
    if-eqz v5, :cond_e

    .line 421
    .line 422
    :try_start_3
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 423
    .line 424
    invoke-interface {v5, v7}, Ljava/util/concurrent/Delayed;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    .line 425
    .line 426
    .line 427
    move-result-wide v7

    .line 428
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    .line 429
    .line 430
    .line 431
    move-result-wide v7

    .line 432
    const-wide/16 v9, 0xa

    .line 433
    .line 434
    cmp-long v5, v7, v9

    .line 435
    .line 436
    if-lez v5, :cond_e

    .line 437
    .line 438
    new-instance v5, Ljava/lang/StringBuilder;

    .line 439
    .line 440
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v5, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    const-string v0, " ms after scheduled time)"

    .line 447
    .line 448
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    goto :goto_5

    .line 456
    :catchall_1
    move-exception v0

    .line 457
    goto :goto_6

    .line 458
    :cond_e
    :goto_5
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    new-instance v5, Ljava/lang/StringBuilder;

    .line 463
    .line 464
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    const-string v7, ": "

    .line 471
    .line 472
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 482
    :try_start_4
    new-instance v5, Lׅ/sk2;

    .line 483
    .line 484
    invoke-direct {v5, v0}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    new-instance v0, Lׅ/xj2;

    .line 488
    .line 489
    invoke-direct {v0, v5}, Lׅ/xj2;-><init>(Ljava/lang/Throwable;)V

    .line 490
    .line 491
    .line 492
    sget-object v5, Lׅ/ek2;->H:Lׅ/u12;

    .line 493
    .line 494
    invoke-virtual {v5, v1, v3, v0}, Lׅ/u12;->O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    if-eqz v0, :cond_f

    .line 499
    .line 500
    invoke-static {v1}, Lׅ/tk2;->y(Lׅ/tk2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 501
    .line 502
    .line 503
    :cond_f
    invoke-interface {v2, v4}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 504
    .line 505
    .line 506
    goto :goto_8

    .line 507
    :catchall_2
    move-exception v0

    .line 508
    goto :goto_7

    .line 509
    :goto_6
    :try_start_5
    new-instance v5, Lׅ/sk2;

    .line 510
    .line 511
    invoke-direct {v5, v6}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    new-instance v6, Lׅ/xj2;

    .line 515
    .line 516
    invoke-direct {v6, v5}, Lׅ/xj2;-><init>(Ljava/lang/Throwable;)V

    .line 517
    .line 518
    .line 519
    sget-object v5, Lׅ/ek2;->H:Lׅ/u12;

    .line 520
    .line 521
    invoke-virtual {v5, v1, v3, v6}, Lׅ/u12;->O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v3

    .line 525
    if-eqz v3, :cond_10

    .line 526
    .line 527
    invoke-static {v1}, Lׅ/tk2;->y(Lׅ/tk2;)V

    .line 528
    .line 529
    .line 530
    :cond_10
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 531
    :goto_7
    invoke-interface {v2, v4}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 532
    .line 533
    .line 534
    throw v0

    .line 535
    :cond_11
    :goto_8
    return-void

    .line 536
    :pswitch_4
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v0, Lׅ/xz1;

    .line 539
    .line 540
    sget-object v1, Lׅ/bj2;->A:Lׅ/sn0;

    .line 541
    .line 542
    const-string v2, "get checkbox consent timed out"

    .line 543
    .line 544
    const/4 v3, 0x0

    .line 545
    new-array v3, v3, [Ljava/lang/Object;

    .line 546
    .line 547
    invoke-virtual {v1, v2, v3}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 551
    .line 552
    invoke-virtual {v0, v1}, Lׅ/xz1;->A(Ljava/lang/Boolean;)V

    .line 553
    .line 554
    .line 555
    return-void

    .line 556
    :pswitch_5
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 557
    .line 558
    check-cast v0, Lׅ/zg2;

    .line 559
    .line 560
    sget-object v1, Lׅ/zg2;->y:Ljava/lang/Object;

    .line 561
    .line 562
    monitor-enter v1

    .line 563
    :try_start_6
    invoke-virtual {v0}, Lׅ/zg2;->A()Z

    .line 564
    .line 565
    .line 566
    move-result v2

    .line 567
    if-nez v2, :cond_12

    .line 568
    .line 569
    monitor-exit v1

    .line 570
    goto :goto_9

    .line 571
    :catchall_3
    move-exception v0

    .line 572
    goto :goto_a

    .line 573
    :cond_12
    const/16 v2, 0xf

    .line 574
    .line 575
    invoke-virtual {v0, v2}, Lׅ/zg2;->Х(I)Z

    .line 576
    .line 577
    .line 578
    monitor-exit v1

    .line 579
    :goto_9
    return-void

    .line 580
    :goto_a
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 581
    throw v0

    .line 582
    :pswitch_6
    const/4 v0, 0x0

    .line 583
    throw v0

    .line 584
    :pswitch_7
    new-instance v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 585
    .line 586
    const/4 v1, 0x4

    .line 587
    invoke-direct {v0, v1}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 588
    .line 589
    .line 590
    iget-object v1, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 591
    .line 592
    check-cast v1, Lׅ/md2;

    .line 593
    .line 594
    iget-object v1, v1, Lׅ/md2;->К:Lׅ/s52;

    .line 595
    .line 596
    invoke-virtual {v1, v0}, Lׅ/s52;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 597
    .line 598
    .line 599
    return-void

    .line 600
    :pswitch_8
    iget-object v0, p0, Lׅ/ad2;->A:Ljava/lang/Object;

    .line 601
    .line 602
    check-cast v0, Lׅ/ip1;

    .line 603
    .line 604
    iget-object v0, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 605
    .line 606
    check-cast v0, Lׅ/bd2;

    .line 607
    .line 608
    iget-object v1, v0, Lׅ/bd2;->х:Lׅ/y5;

    .line 609
    .line 610
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    const-string v2, " disconnecting because it was signed out."

    .line 619
    .line 620
    iget-object v0, v0, Lׅ/bd2;->х:Lׅ/y5;

    .line 621
    .line 622
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    check-cast v0, Lׅ/ed;

    .line 627
    .line 628
    invoke-virtual {v0, v1}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    return-void

    .line 632
    nop

    .line 633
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
