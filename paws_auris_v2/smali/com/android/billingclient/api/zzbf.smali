.class final Lcom/android/billingclient/api/zzbf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final A:I

.field public final B:Lׅ/uh2;

.field public final А:Lׅ/uh2;

.field public final В:Lcom/android/billingclient/api/BillingClientStateListener;

.field public final synthetic х:Lcom/android/billingclient/api/BillingClientImpl;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingClientStateListener;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    .line 7
    .line 8
    new-instance v0, Lׅ/uh2;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lׅ/uh2;-><init>(Lׅ/iy1;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/android/billingclient/api/zzbf;->B:Lׅ/uh2;

    .line 14
    .line 15
    new-instance v0, Lׅ/uh2;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lׅ/uh2;-><init>(Lׅ/iy1;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/android/billingclient/api/zzbf;->А:Lׅ/uh2;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/android/billingclient/api/zzbf;->В:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 23
    .line 24
    iput p3, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 25
    .line 26
    return-void
.end method

.method public static zza(Lcom/android/billingclient/api/zzbf;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    iget v3, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x3

    .line 12
    if-ne v3, v5, :cond_0

    .line 13
    .line 14
    monitor-exit v2

    .line 15
    return-object v4

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto/16 :goto_14

    .line 18
    .line 19
    :cond_0
    iget v3, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    const/4 v7, 0x0

    .line 23
    if-ne v3, v6, :cond_1

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v3, 0x0

    .line 28
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    new-instance v2, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v8, "accountName"

    .line 41
    .line 42
    invoke-virtual {v2, v8, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v8, v0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v9, v0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v10, v0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 50
    .line 51
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v10

    .line 55
    invoke-static {v2, v8, v9, v10, v11}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-object v2, v4

    .line 60
    :goto_1
    sget-object v8, Lׅ/ho2;->A:Lׅ/ho2;

    .line 61
    .line 62
    iget-object v9, v0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter v9

    .line 65
    :try_start_1
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 66
    .line 67
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    iget-object v0, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 71
    .line 72
    invoke-virtual {v0, v7}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 73
    .line 74
    .line 75
    iget v2, v1, Lcom/android/billingclient/api/zzbf;->A:I

    .line 76
    .line 77
    sget-object v3, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 78
    .line 79
    sget-object v5, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 80
    .line 81
    invoke-virtual {v0, v2, v5, v3}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v5}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 85
    .line 86
    .line 87
    return-object v4

    .line 88
    :cond_3
    iget-object v9, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 89
    .line 90
    iget-object v10, v9, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    const/16 v12, 0x19

    .line 97
    .line 98
    const/4 v13, 0x3

    .line 99
    :goto_2
    if-lt v12, v5, :cond_6

    .line 100
    .line 101
    if-nez v2, :cond_4

    .line 102
    .line 103
    :try_start_2
    const-string v13, "subs"

    .line 104
    .line 105
    move-object v14, v0

    .line 106
    check-cast v14, Lׅ/gf2;

    .line 107
    .line 108
    invoke-virtual {v14}, Lׅ/kc2;->l0()Landroid/os/Parcel;

    .line 109
    .line 110
    .line 111
    move-result-object v15

    .line 112
    invoke-virtual {v15, v12}, Landroid/os/Parcel;->writeInt(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v15, v10}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v15, v13}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v14, v6, v15}, Lׅ/kc2;->m0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    invoke-virtual {v13}, Landroid/os/Parcel;->readInt()I

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    invoke-virtual {v13}, Landroid/os/Parcel;->recycle()V

    .line 130
    .line 131
    .line 132
    move v13, v14

    .line 133
    goto :goto_3

    .line 134
    :catch_0
    move-exception v0

    .line 135
    goto/16 :goto_e

    .line 136
    .line 137
    :cond_4
    const-string v13, "subs"

    .line 138
    .line 139
    move-object v14, v0

    .line 140
    check-cast v14, Lׅ/gf2;

    .line 141
    .line 142
    invoke-virtual {v14, v12, v10, v13, v2}, Lׅ/gf2;->p0(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 143
    .line 144
    .line 145
    move-result v13

    .line 146
    :goto_3
    if-nez v13, :cond_5

    .line 147
    .line 148
    const-string v14, "BillingClient"

    .line 149
    .line 150
    new-instance v15, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v11, "highestLevelSupportedForSubs: "

    .line 156
    .line 157
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    invoke-static {v14, v11}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_5
    add-int/lit8 v12, v12, -0x1

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_6
    const/4 v12, 0x0

    .line 175
    :goto_4
    const/4 v11, 0x5

    .line 176
    if-lt v12, v11, :cond_7

    .line 177
    .line 178
    const/4 v11, 0x1

    .line 179
    goto :goto_5

    .line 180
    :cond_7
    const/4 v11, 0x0

    .line 181
    :goto_5
    iput-boolean v11, v9, Lcom/android/billingclient/api/BillingClientImpl;->K:Z

    .line 182
    .line 183
    if-lt v12, v5, :cond_8

    .line 184
    .line 185
    const/4 v11, 0x1

    .line 186
    goto :goto_6

    .line 187
    :cond_8
    const/4 v11, 0x0

    .line 188
    :goto_6
    iput-boolean v11, v9, Lcom/android/billingclient/api/BillingClientImpl;->К:Z

    .line 189
    .line 190
    if-ge v12, v5, :cond_9

    .line 191
    .line 192
    sget-object v8, Lׅ/ho2;->р:Lׅ/ho2;

    .line 193
    .line 194
    const-string v11, "BillingClient"

    .line 195
    .line 196
    const-string v12, "In-app billing API does not support subscription on this device."

    .line 197
    .line 198
    invoke-static {v11, v12}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_9
    const/16 v11, 0x19

    .line 202
    .line 203
    :goto_7
    if-lt v11, v5, :cond_c

    .line 204
    .line 205
    if-nez v2, :cond_a

    .line 206
    .line 207
    const-string v12, "inapp"

    .line 208
    .line 209
    move-object v13, v0

    .line 210
    check-cast v13, Lׅ/gf2;

    .line 211
    .line 212
    invoke-virtual {v13}, Lׅ/kc2;->l0()Landroid/os/Parcel;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    invoke-virtual {v14, v11}, Landroid/os/Parcel;->writeInt(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v14, v10}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v14, v12}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v13, v6, v14}, Lׅ/kc2;->m0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    invoke-virtual {v12}, Landroid/os/Parcel;->readInt()I

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    invoke-virtual {v12}, Landroid/os/Parcel;->recycle()V

    .line 234
    .line 235
    .line 236
    goto :goto_8

    .line 237
    :cond_a
    const-string v12, "inapp"

    .line 238
    .line 239
    move-object v13, v0

    .line 240
    check-cast v13, Lׅ/gf2;

    .line 241
    .line 242
    invoke-virtual {v13, v11, v10, v12, v2}, Lׅ/gf2;->p0(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 243
    .line 244
    .line 245
    move-result v12

    .line 246
    move v13, v12

    .line 247
    :goto_8
    if-nez v13, :cond_b

    .line 248
    .line 249
    iput v11, v9, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 250
    .line 251
    const-string v0, "BillingClient"

    .line 252
    .line 253
    new-instance v2, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    const-string v10, "mHighestLevelSupportedForInApp: "

    .line 259
    .line 260
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-static {v0, v2}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    goto :goto_9

    .line 274
    :cond_b
    add-int/lit8 v11, v11, -0x1

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_c
    :goto_9
    iget v0, v9, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 278
    .line 279
    invoke-static {v9, v0}, Lcom/android/billingclient/api/BillingClientImpl;->C(Lcom/android/billingclient/api/BillingClientImpl;I)V

    .line 280
    .line 281
    .line 282
    iget v0, v9, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 283
    .line 284
    if-ge v0, v5, :cond_d

    .line 285
    .line 286
    sget-object v8, Lׅ/ho2;->u:Lׅ/ho2;

    .line 287
    .line 288
    const-string v0, "BillingClient"

    .line 289
    .line 290
    const-string v2, "In-app billing API version 3 is not supported on this device."

    .line 291
    .line 292
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    :cond_d
    invoke-static {v9, v13}, Lcom/android/billingclient/api/BillingClientImpl;->С(Lcom/android/billingclient/api/BillingClientImpl;I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 296
    .line 297
    .line 298
    if-eqz v13, :cond_e

    .line 299
    .line 300
    sget-object v0, Lcom/android/billingclient/api/zzcj;->B:Lcom/android/billingclient/api/BillingResult;

    .line 301
    .line 302
    invoke-virtual {v1, v0, v8, v4, v3}, Lcom/android/billingclient/api/zzbf;->B(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Z)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 306
    .line 307
    .line 308
    return-object v4

    .line 309
    :cond_e
    :try_start_3
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/zzbf;->В(Z)Ljava/lang/Long;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    if-eqz v3, :cond_11

    .line 314
    .line 315
    invoke-static {}, Lׅ/fo2;->O()Lׅ/eo2;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    invoke-virtual {v2}, Lׅ/rl2;->А()V

    .line 320
    .line 321
    .line 322
    iget-object v3, v2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 323
    .line 324
    check-cast v3, Lׅ/fo2;

    .line 325
    .line 326
    const/4 v5, 0x6

    .line 327
    invoke-static {v3, v5}, Lׅ/fo2;->О(Lׅ/fo2;I)V

    .line 328
    .line 329
    .line 330
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    iget v5, v1, Lcom/android/billingclient/api/zzbf;->A:I

    .line 335
    .line 336
    if-lez v5, :cond_f

    .line 337
    .line 338
    goto :goto_a

    .line 339
    :cond_f
    const/4 v6, 0x0

    .line 340
    :goto_a
    invoke-virtual {v3, v6}, Lׅ/dp2;->A(Z)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3, v5}, Lׅ/dp2;->х(I)V

    .line 344
    .line 345
    .line 346
    if-eqz v0, :cond_10

    .line 347
    .line 348
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 349
    .line 350
    .line 351
    move-result-wide v5

    .line 352
    invoke-virtual {v3}, Lׅ/rl2;->А()V

    .line 353
    .line 354
    .line 355
    iget-object v0, v3, Lׅ/rl2;->A:Lׅ/tl2;

    .line 356
    .line 357
    check-cast v0, Lׅ/ep2;

    .line 358
    .line 359
    invoke-static {v0, v5, v6}, Lׅ/ep2;->P(Lׅ/ep2;J)V

    .line 360
    .line 361
    .line 362
    goto :goto_b

    .line 363
    :catchall_1
    move-exception v0

    .line 364
    goto :goto_c

    .line 365
    :cond_10
    :goto_b
    iget-object v0, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 366
    .line 367
    invoke-virtual {v2}, Lׅ/rl2;->А()V

    .line 368
    .line 369
    .line 370
    iget-object v5, v2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 371
    .line 372
    check-cast v5, Lׅ/fo2;

    .line 373
    .line 374
    invoke-virtual {v3}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Lׅ/ep2;

    .line 379
    .line 380
    invoke-static {v5, v3}, Lׅ/fo2;->p(Lׅ/fo2;Lׅ/ep2;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    check-cast v2, Lׅ/fo2;

    .line 388
    .line 389
    invoke-virtual {v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->H(Lׅ/fo2;)V

    .line 390
    .line 391
    .line 392
    goto :goto_d

    .line 393
    :cond_11
    invoke-static {}, Lׅ/bp2;->P()Lׅ/ap2;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-virtual {v3, v7}, Lׅ/go2;->х(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2}, Lׅ/rl2;->А()V

    .line 405
    .line 406
    .line 407
    iget-object v5, v2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 408
    .line 409
    check-cast v5, Lׅ/bp2;

    .line 410
    .line 411
    invoke-virtual {v3}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    check-cast v3, Lׅ/io2;

    .line 416
    .line 417
    invoke-static {v5, v3}, Lׅ/bp2;->H(Lׅ/bp2;Lׅ/io2;)V

    .line 418
    .line 419
    .line 420
    if-eqz v0, :cond_12

    .line 421
    .line 422
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 423
    .line 424
    .line 425
    move-result-wide v5

    .line 426
    invoke-virtual {v2}, Lׅ/rl2;->А()V

    .line 427
    .line 428
    .line 429
    iget-object v0, v2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 430
    .line 431
    check-cast v0, Lׅ/bp2;

    .line 432
    .line 433
    invoke-static {v0, v5, v6}, Lׅ/bp2;->Р(Lׅ/bp2;J)V

    .line 434
    .line 435
    .line 436
    :cond_12
    iget-object v0, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 437
    .line 438
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 439
    .line 440
    invoke-virtual {v2}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    check-cast v2, Lׅ/bp2;

    .line 445
    .line 446
    invoke-interface {v0, v2}, Lcom/android/billingclient/api/zzch;->zzj(Lׅ/bp2;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 447
    .line 448
    .line 449
    goto :goto_d

    .line 450
    :goto_c
    const-string v2, "BillingClient"

    .line 451
    .line 452
    const-string v3, "Unable to log."

    .line 453
    .line 454
    invoke-static {v2, v3, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 455
    .line 456
    .line 457
    :goto_d
    sget-object v0, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 458
    .line 459
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 460
    .line 461
    .line 462
    goto :goto_13

    .line 463
    :goto_e
    const-string v2, "BillingClient"

    .line 464
    .line 465
    const-string v5, "Exception while checking if billing is supported; try to reconnect"

    .line 466
    .line 467
    invoke-static {v2, v5, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 468
    .line 469
    .line 470
    instance-of v2, v0, Landroid/os/DeadObjectException;

    .line 471
    .line 472
    if-eqz v2, :cond_13

    .line 473
    .line 474
    sget-object v5, Lׅ/ho2;->H0:Lׅ/ho2;

    .line 475
    .line 476
    goto :goto_f

    .line 477
    :cond_13
    instance-of v5, v0, Landroid/os/RemoteException;

    .line 478
    .line 479
    if-eqz v5, :cond_14

    .line 480
    .line 481
    sget-object v5, Lׅ/ho2;->G0:Lׅ/ho2;

    .line 482
    .line 483
    goto :goto_f

    .line 484
    :cond_14
    instance-of v5, v0, Ljava/lang/SecurityException;

    .line 485
    .line 486
    if-eqz v5, :cond_15

    .line 487
    .line 488
    sget-object v5, Lׅ/ho2;->I0:Lׅ/ho2;

    .line 489
    .line 490
    goto :goto_f

    .line 491
    :cond_15
    sget-object v5, Lׅ/ho2;->F:Lׅ/ho2;

    .line 492
    .line 493
    :goto_f
    sget-object v6, Lׅ/ho2;->F:Lׅ/ho2;

    .line 494
    .line 495
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v6

    .line 499
    if-eqz v6, :cond_16

    .line 500
    .line 501
    invoke-static {v0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    goto :goto_10

    .line 506
    :cond_16
    move-object v0, v4

    .line 507
    :goto_10
    iget-object v6, v1, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 508
    .line 509
    invoke-virtual {v6, v7}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 510
    .line 511
    .line 512
    if-eqz v2, :cond_17

    .line 513
    .line 514
    sget-object v6, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 515
    .line 516
    goto :goto_11

    .line 517
    :cond_17
    sget-object v6, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 518
    .line 519
    :goto_11
    invoke-virtual {v1, v6, v5, v0, v3}, Lcom/android/billingclient/api/zzbf;->B(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Z)V

    .line 520
    .line 521
    .line 522
    if-eqz v2, :cond_18

    .line 523
    .line 524
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 525
    .line 526
    goto :goto_12

    .line 527
    :cond_18
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 528
    .line 529
    :goto_12
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 530
    .line 531
    .line 532
    :goto_13
    return-object v4

    .line 533
    :catchall_2
    move-exception v0

    .line 534
    :try_start_4
    monitor-exit v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 535
    throw v0

    .line 536
    :goto_14
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 537
    throw v0
.end method

.method public static synthetic zzb(Lcom/android/billingclient/api/zzbf;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 8
    .line 9
    iget v2, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 10
    .line 11
    sget-object v3, Lׅ/ho2;->g:Lׅ/ho2;

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final B(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Z)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lׅ/go2;->х(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getDebugMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 20
    .line 21
    check-cast v1, Lׅ/io2;

    .line 22
    .line 23
    invoke-static {v1, p1}, Lׅ/io2;->Р(Lׅ/io2;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2}, Lׅ/go2;->A(Lׅ/ho2;)V

    .line 27
    .line 28
    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 32
    .line 33
    .line 34
    iget-object p1, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 35
    .line 36
    check-cast p1, Lׅ/io2;

    .line 37
    .line 38
    invoke-static {p1, p3}, Lׅ/io2;->H(Lׅ/io2;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0, p4}, Lcom/android/billingclient/api/zzbf;->В(Z)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    iget-object p2, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 46
    .line 47
    if-eqz p4, :cond_3

    .line 48
    .line 49
    :try_start_1
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    iget p4, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 54
    .line 55
    if-lez p4, :cond_1

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v1, 0x0

    .line 60
    :goto_0
    invoke-virtual {p3, v1}, Lׅ/dp2;->A(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p3, p4}, Lׅ/dp2;->х(I)V

    .line 64
    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    invoke-virtual {p3}, Lׅ/rl2;->А()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p3, Lׅ/rl2;->A:Lׅ/tl2;

    .line 76
    .line 77
    check-cast p1, Lׅ/ep2;

    .line 78
    .line 79
    invoke-static {p1, v1, v2}, Lׅ/ep2;->P(Lׅ/ep2;J)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    :goto_1
    invoke-static {}, Lׅ/do2;->o()Lׅ/bo2;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1, v0}, Lׅ/bo2;->A(Lׅ/go2;)V

    .line 90
    .line 91
    .line 92
    const/4 p4, 0x6

    .line 93
    invoke-virtual {p1, p4}, Lׅ/bo2;->Х(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p3}, Lׅ/bo2;->х(Lׅ/dp2;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lׅ/do2;

    .line 104
    .line 105
    invoke-virtual {p2, p1}, Lcom/android/billingclient/api/BillingClientImpl;->Н(Lׅ/do2;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_3
    invoke-static {}, Lׅ/bp2;->P()Lׅ/ap2;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    invoke-virtual {p3}, Lׅ/rl2;->А()V

    .line 114
    .line 115
    .line 116
    iget-object p4, p3, Lׅ/rl2;->A:Lׅ/tl2;

    .line 117
    .line 118
    check-cast p4, Lׅ/bp2;

    .line 119
    .line 120
    invoke-virtual {v0}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lׅ/io2;

    .line 125
    .line 126
    invoke-static {p4, v0}, Lׅ/bp2;->H(Lׅ/bp2;Lׅ/io2;)V

    .line 127
    .line 128
    .line 129
    if-eqz p1, :cond_4

    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 132
    .line 133
    .line 134
    move-result-wide v0

    .line 135
    invoke-virtual {p3}, Lׅ/rl2;->А()V

    .line 136
    .line 137
    .line 138
    iget-object p1, p3, Lׅ/rl2;->A:Lׅ/tl2;

    .line 139
    .line 140
    check-cast p1, Lׅ/bp2;

    .line 141
    .line 142
    invoke-static {p1, v0, v1}, Lׅ/bp2;->Р(Lׅ/bp2;J)V

    .line 143
    .line 144
    .line 145
    :cond_4
    iget-object p1, p2, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 146
    .line 147
    invoke-virtual {p3}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    check-cast p2, Lׅ/bp2;

    .line 152
    .line 153
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/zzch;->zzj(Lׅ/bp2;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :goto_2
    const-string p2, "BillingClient"

    .line 158
    .line 159
    const-string p3, "Unable to log."

    .line 160
    .line 161
    invoke-static {p2, p3, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 5

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service died."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/android/billingclient/api/BillingClientImpl;->c(Lcom/android/billingclient/api/BillingClientImpl;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 18
    .line 19
    invoke-static {}, Lׅ/do2;->o()Lׅ/bo2;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x6

    .line 24
    invoke-virtual {v1, v2}, Lׅ/bo2;->Х(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lׅ/ho2;->a1:Lׅ/ho2;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lׅ/go2;->A(Lׅ/ho2;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lׅ/bo2;->A(Lׅ/go2;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget v3, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 44
    .line 45
    if-lez v3, :cond_0

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v4, 0x0

    .line 50
    :goto_0
    invoke-virtual {v2, v4}, Lׅ/dp2;->A(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Lׅ/dp2;->х(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lׅ/bo2;->х(Lׅ/dp2;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lׅ/do2;

    .line 64
    .line 65
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/zzch;->zza(Lׅ/do2;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 72
    .line 73
    invoke-static {}, Lׅ/jo2;->H()Lׅ/jo2;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/zzch;->zzi(Lׅ/jo2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :goto_1
    const-string v1, "BillingClient"

    .line 82
    .line 83
    const-string v2, "Unable to log."

    .line 84
    .line 85
    invoke-static {v1, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 89
    .line 90
    iget-object v1, v0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 91
    .line 92
    monitor-enter v1

    .line 93
    :try_start_1
    iget v2, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 94
    .line 95
    const/4 v3, 0x3

    .line 96
    if-eq v2, v3, :cond_3

    .line 97
    .line 98
    iget v2, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 99
    .line 100
    if-nez v2, :cond_2

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_2
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/android/billingclient/api/BillingClientImpl;->О()V

    .line 107
    .line 108
    .line 109
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 110
    :try_start_2
    iget-object p1, p0, Lcom/android/billingclient/api/zzbf;->В:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 111
    .line 112
    invoke-interface {p1}, Lcom/android/billingclient/api/BillingClientStateListener;->onBillingServiceDisconnected()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 113
    .line 114
    .line 115
    goto :goto_4

    .line 116
    :catchall_1
    move-exception p1

    .line 117
    const-string v0, "BillingClient"

    .line 118
    .line 119
    const-string v1, "Exception while calling onBillingServiceDisconnected."

    .line 120
    .line 121
    invoke-static {v0, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catchall_2
    move-exception p1

    .line 126
    goto :goto_5

    .line 127
    :cond_3
    :goto_3
    :try_start_3
    monitor-exit v1

    .line 128
    :goto_4
    return-void

    .line 129
    :goto_5
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 130
    throw p1
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 8

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service connected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget v0, p1, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    monitor-exit v1

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    move-object p1, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    sget v0, Lׅ/kf2;->A:I

    .line 24
    .line 25
    const-string v0, "com.android.vending.billing.IInAppBillingService"

    .line 26
    .line 27
    if-nez p2, :cond_1

    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    instance-of v3, v2, Lׅ/of2;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    move-object p2, v2

    .line 40
    check-cast p2, Lׅ/of2;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance v2, Lׅ/gf2;

    .line 44
    .line 45
    const/4 v3, 0x2

    .line 46
    invoke-direct {v2, p2, v0, v3}, Lׅ/kc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    move-object p2, v2

    .line 50
    :goto_0
    iput-object p2, p1, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 51
    .line 52
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    new-instance v2, Lcom/android/billingclient/api/zzbd;

    .line 54
    .line 55
    invoke-direct {v2, p0}, Lcom/android/billingclient/api/zzbd;-><init>(Lcom/android/billingclient/api/zzbf;)V

    .line 56
    .line 57
    .line 58
    new-instance v5, Lcom/android/billingclient/api/zzbe;

    .line 59
    .line 60
    invoke-direct {v5, p0}, Lcom/android/billingclient/api/zzbe;-><init>(Lcom/android/billingclient/api/zzbf;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    const-wide/16 v3, 0x7530

    .line 72
    .line 73
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    iget p2, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 86
    .line 87
    invoke-virtual {p1, p2, v0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/zzbf;->А(Lcom/android/billingclient/api/BillingResult;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    return-void

    .line 94
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    throw p1
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 5

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service disconnected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/android/billingclient/api/BillingClientImpl;->c(Lcom/android/billingclient/api/BillingClientImpl;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 18
    .line 19
    invoke-static {}, Lׅ/do2;->o()Lׅ/bo2;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x6

    .line 24
    invoke-virtual {v1, v2}, Lׅ/bo2;->Х(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lׅ/ho2;->Z0:Lׅ/ho2;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lׅ/go2;->A(Lׅ/ho2;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lׅ/bo2;->A(Lׅ/go2;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget v3, p0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 44
    .line 45
    if-lez v3, :cond_0

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v4, 0x0

    .line 50
    :goto_0
    invoke-virtual {v2, v4}, Lׅ/dp2;->A(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Lׅ/dp2;->х(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lׅ/bo2;->х(Lׅ/dp2;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lׅ/do2;

    .line 64
    .line 65
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/zzch;->zza(Lׅ/do2;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 72
    .line 73
    invoke-static {}, Lׅ/cp2;->H()Lׅ/cp2;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/zzch;->zzk(Lׅ/cp2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :goto_1
    const-string v1, "BillingClient"

    .line 82
    .line 83
    const-string v2, "Unable to log."

    .line 84
    .line 85
    invoke-static {v1, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->А:Lׅ/uh2;

    .line 89
    .line 90
    const-wide/16 v1, 0x0

    .line 91
    .line 92
    iput-wide v1, v0, Lׅ/uh2;->А:J

    .line 93
    .line 94
    iput-boolean p1, v0, Lׅ/uh2;->B:Z

    .line 95
    .line 96
    invoke-virtual {v0}, Lׅ/uh2;->В()V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 100
    .line 101
    iget-object v1, v0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 102
    .line 103
    monitor-enter v1

    .line 104
    :try_start_1
    iget v2, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 105
    .line 106
    const/4 v3, 0x3

    .line 107
    if-ne v2, v3, :cond_2

    .line 108
    .line 109
    monitor-exit v1

    .line 110
    goto :goto_3

    .line 111
    :catchall_1
    move-exception p1

    .line 112
    goto :goto_4

    .line 113
    :cond_2
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 114
    .line 115
    .line 116
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 117
    :try_start_2
    iget-object p1, p0, Lcom/android/billingclient/api/zzbf;->В:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 118
    .line 119
    invoke-interface {p1}, Lcom/android/billingclient/api/BillingClientStateListener;->onBillingServiceDisconnected()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 120
    .line 121
    .line 122
    :goto_3
    return-void

    .line 123
    :catchall_2
    move-exception p1

    .line 124
    const-string v0, "BillingClient"

    .line 125
    .line 126
    const-string v1, "Exception while calling onBillingServiceDisconnected."

    .line 127
    .line 128
    invoke-static {v0, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :goto_4
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 133
    throw p1
.end method

.method public final zzc()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iget-object v2, p0, Lcom/android/billingclient/api/zzbf;->B:Lׅ/uh2;

    .line 4
    .line 5
    iput-wide v0, v2, Lׅ/uh2;->А:J

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, v2, Lׅ/uh2;->B:Z

    .line 9
    .line 10
    invoke-virtual {v2}, Lׅ/uh2;->В()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final А(Lcom/android/billingclient/api/BillingResult;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->х:Lcom/android/billingclient/api/BillingClientImpl;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v0, v0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/zzbf;->В:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/android/billingclient/api/BillingClientStateListener;->onBillingSetupFinished(Lcom/android/billingclient/api/BillingResult;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_1
    move-exception p1

    .line 23
    const-string v0, "BillingClient"

    .line 24
    .line 25
    const-string v1, "Exception while calling onBillingSetupFinished."

    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :goto_0
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    throw p1
.end method

.method public final В(Z)Ljava/lang/Long;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "This stopwatch is already stopped."

    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/android/billingclient/api/zzbf;->B:Lׅ/uh2;

    .line 7
    .line 8
    iget-boolean v2, p1, Lׅ/uh2;->B:Z

    .line 9
    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    iget-object v2, p1, Lׅ/uh2;->В:Lׅ/iy1;

    .line 13
    .line 14
    invoke-virtual {v2}, Lׅ/iy1;->К()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    iget-boolean v4, p1, Lׅ/uh2;->B:Z

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iput-boolean v0, p1, Lׅ/uh2;->B:Z

    .line 23
    .line 24
    iget-wide v0, p1, Lׅ/uh2;->А:J

    .line 25
    .line 26
    iget-wide v4, p1, Lׅ/uh2;->A:J

    .line 27
    .line 28
    sub-long/2addr v2, v4

    .line 29
    add-long/2addr v2, v0

    .line 30
    iput-wide v2, p1, Lׅ/uh2;->А:J

    .line 31
    .line 32
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 35
    .line 36
    invoke-virtual {p1, v2, v3, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_1
    iget-object p1, p0, Lcom/android/billingclient/api/zzbf;->А:Lׅ/uh2;

    .line 52
    .line 53
    iget-boolean v2, p1, Lׅ/uh2;->B:Z

    .line 54
    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v2, p1, Lׅ/uh2;->В:Lׅ/iy1;

    .line 58
    .line 59
    invoke-virtual {v2}, Lׅ/iy1;->К()J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    iget-boolean v4, p1, Lׅ/uh2;->B:Z

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    iput-boolean v0, p1, Lׅ/uh2;->B:Z

    .line 68
    .line 69
    iget-wide v0, p1, Lׅ/uh2;->А:J

    .line 70
    .line 71
    iget-wide v4, p1, Lׅ/uh2;->A:J

    .line 72
    .line 73
    sub-long/2addr v2, v4

    .line 74
    add-long/2addr v2, v0

    .line 75
    iput-wide v2, p1, Lׅ/uh2;->А:J

    .line 76
    .line 77
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 78
    .line 79
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 80
    .line 81
    invoke-virtual {p1, v2, v3, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v0

    .line 85
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1

    .line 96
    :cond_3
    const/4 p1, 0x0

    .line 97
    return-object p1
.end method
