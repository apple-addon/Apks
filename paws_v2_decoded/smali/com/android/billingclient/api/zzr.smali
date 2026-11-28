.class final Lcom/android/billingclient/api/zzr;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final B:Z

.field public final synthetic А:Lcom/android/billingclient/api/zzs;

.field public В:Z


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/zzs;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/zzr;->А:Lcom/android/billingclient/api/zzs;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/android/billingclient/api/zzr;->B:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v8, v0, Lcom/android/billingclient/api/zzr;->А:Lcom/android/billingclient/api/zzs;

    .line 4
    .line 5
    iget-object v9, v8, Lcom/android/billingclient/api/zzs;->B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

    .line 6
    .line 7
    iget-object v10, v8, Lcom/android/billingclient/api/zzs;->A:Lcom/android/billingclient/api/zzch;

    .line 8
    .line 9
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const v3, -0x58756162

    .line 18
    .line 19
    .line 20
    sget-object v4, Lׅ/ko2;->x:Lׅ/ko2;

    .line 21
    .line 22
    sget-object v5, Lׅ/ko2;->X:Lׅ/ko2;

    .line 23
    .line 24
    sget-object v6, Lׅ/ko2;->y:Lׅ/ko2;

    .line 25
    .line 26
    if-eq v2, v3, :cond_2

    .line 27
    .line 28
    const v3, -0x141f9074

    .line 29
    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    const v3, 0x14937179

    .line 34
    .line 35
    .line 36
    if-eq v2, v3, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v2, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    move-object v1, v6

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const-string v2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    move-object v1, v4

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const-string v2, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    move-object v1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    :goto_0
    sget-object v1, Lׅ/ko2;->A:Lׅ/ko2;

    .line 70
    .line 71
    :goto_1
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    const/4 v3, 0x2

    .line 76
    if-nez v2, :cond_4

    .line 77
    .line 78
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_5

    .line 83
    .line 84
    :cond_4
    const/4 v2, 0x2

    .line 85
    goto :goto_2

    .line 86
    :cond_5
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_6

    .line 91
    .line 92
    const/16 v2, 0x20

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    const/4 v2, 0x1

    .line 96
    :goto_2
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    const/4 v11, 0x0

    .line 101
    const-string v12, "BillingBroadcastManager"

    .line 102
    .line 103
    if-nez v7, :cond_7

    .line 104
    .line 105
    const-string v3, "Bundle is null."

    .line 106
    .line 107
    invoke-static {v12, v3}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget-object v3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 111
    .line 112
    sget-object v4, Lׅ/ho2;->О:Lׅ/ho2;

    .line 113
    .line 114
    invoke-static {v4, v2, v3, v11, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v10, v1}, Lcom/android/billingclient/api/zzch;->zza(Lׅ/do2;)V

    .line 119
    .line 120
    .line 121
    if-eqz v9, :cond_14

    .line 122
    .line 123
    invoke-interface {v9, v3, v11}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_7
    const/4 v13, 0x0

    .line 128
    if-ne v2, v3, :cond_b

    .line 129
    .line 130
    sget v3, Lׅ/zi2;->В:I

    .line 131
    .line 132
    invoke-static {}, Lcom/android/billingclient/api/BillingResult;->newBuilder()Lcom/android/billingclient/api/BillingResult$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    invoke-static {v12, v14}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    invoke-virtual {v3, v14}, Lcom/android/billingclient/api/BillingResult$Builder;->setResponseCode(I)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 145
    .line 146
    .line 147
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 148
    .line 149
    .line 150
    move-result-object v14

    .line 151
    if-nez v14, :cond_8

    .line 152
    .line 153
    const-string v14, "Unexpected null bundle received!"

    .line 154
    .line 155
    invoke-static {v12, v14}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :goto_3
    const/4 v14, 0x0

    .line 159
    goto :goto_4

    .line 160
    :cond_8
    const-string v15, "SUB_RESPONSE_CODE"

    .line 161
    .line 162
    invoke-virtual {v14, v15}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    if-nez v14, :cond_9

    .line 167
    .line 168
    const-string v14, "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK"

    .line 169
    .line 170
    invoke-static {v12, v14}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_9
    instance-of v15, v14, Ljava/lang/Integer;

    .line 175
    .line 176
    if-eqz v15, :cond_a

    .line 177
    .line 178
    check-cast v14, Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    goto :goto_4

    .line 185
    :cond_a
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    invoke-virtual {v14}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    const-string v15, "Unexpected type for bundle sub response code: "

    .line 194
    .line 195
    invoke-virtual {v15, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    invoke-static {v12, v14}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :goto_4
    invoke-virtual {v3, v14}, Lcom/android/billingclient/api/BillingResult$Builder;->setOnPurchasesUpdatedSubResponseCode(I)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 204
    .line 205
    .line 206
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 207
    .line 208
    .line 209
    move-result-object v14

    .line 210
    invoke-static {v12, v14}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    invoke-virtual {v3, v14}, Lcom/android/billingclient/api/BillingResult$Builder;->setDebugMessage(Ljava/lang/String;)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingResult$Builder;->build()Lcom/android/billingclient/api/BillingResult;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    goto :goto_5

    .line 222
    :cond_b
    move-object/from16 v3, p2

    .line 223
    .line 224
    invoke-static {v12, v3}, Lׅ/zi2;->х(Ljava/lang/String;Landroid/content/Intent;)Lcom/android/billingclient/api/BillingResult;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    :goto_5
    const-string v14, "billingClientTransactionId"

    .line 229
    .line 230
    move-object/from16 p1, v11

    .line 231
    .line 232
    move-object v15, v12

    .line 233
    const-wide/16 v11, 0x0

    .line 234
    .line 235
    invoke-virtual {v7, v14, v11, v12}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 236
    .line 237
    .line 238
    move-result-wide v11

    .line 239
    const-string v14, "wasServiceAutoReconnected"

    .line 240
    .line 241
    invoke-virtual {v7, v14, v13}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 242
    .line 243
    .line 244
    move-result v14

    .line 245
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-nez v5, :cond_c

    .line 250
    .line 251
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    if-eqz v4, :cond_d

    .line 256
    .line 257
    :cond_c
    move-object v4, v3

    .line 258
    move v3, v2

    .line 259
    move-object v2, v4

    .line 260
    move-object/from16 v8, p1

    .line 261
    .line 262
    move-object v4, v1

    .line 263
    move-object v1, v7

    .line 264
    move-wide v5, v11

    .line 265
    move v7, v14

    .line 266
    goto/16 :goto_7

    .line 267
    .line 268
    :cond_d
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_14

    .line 273
    .line 274
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    if-eqz v4, :cond_e

    .line 279
    .line 280
    move-object v4, v3

    .line 281
    move v3, v2

    .line 282
    move-object v2, v4

    .line 283
    move-object v4, v1

    .line 284
    move-object v1, v7

    .line 285
    move-wide v5, v11

    .line 286
    move v7, v14

    .line 287
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/zzr;->В(Landroid/os/Bundle;Lcom/android/billingclient/api/BillingResult;ILׅ/ko2;JZ)V

    .line 288
    .line 289
    .line 290
    sget-object v0, Lׅ/mi2;->A:Lׅ/gi2;

    .line 291
    .line 292
    sget-object v0, Lׅ/aj2;->y:Lׅ/aj2;

    .line 293
    .line 294
    invoke-interface {v9, v2, v0}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :cond_e
    move-object v4, v1

    .line 299
    move v3, v2

    .line 300
    move-object v1, v7

    .line 301
    move-wide v5, v11

    .line 302
    move v7, v14

    .line 303
    iget-object v0, v8, Lcom/android/billingclient/api/zzs;->А:Lcom/android/billingclient/api/UserChoiceBillingListener;

    .line 304
    .line 305
    if-eqz v0, :cond_13

    .line 306
    .line 307
    const-string v2, "ALTERNATIVE_BILLING_USER_CHOICE_DATA"

    .line 308
    .line 309
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    if-eqz v1, :cond_12

    .line 314
    .line 315
    if-eqz v0, :cond_f

    .line 316
    .line 317
    :try_start_0
    new-instance v2, Lcom/android/billingclient/api/UserChoiceDetails;

    .line 318
    .line 319
    invoke-direct {v2, v1}, Lcom/android/billingclient/api/UserChoiceDetails;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-interface {v0, v2}, Lcom/android/billingclient/api/UserChoiceBillingListener;->userSelectedAlternativeBilling(Lcom/android/billingclient/api/UserChoiceDetails;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 323
    .line 324
    .line 325
    invoke-static {v3, v4}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-interface {v10, v0, v5, v6, v7}, Lcom/android/billingclient/api/zzch;->zzh(Lׅ/fo2;JZ)V

    .line 330
    .line 331
    .line 332
    return-void

    .line 333
    :cond_f
    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    .line 334
    .line 335
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    const-string v2, "products"

    .line 339
    .line 340
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    new-instance v2, Ljava/util/ArrayList;

    .line 345
    .line 346
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 347
    .line 348
    .line 349
    if-eqz v0, :cond_11

    .line 350
    .line 351
    :goto_6
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 352
    .line 353
    .line 354
    move-result v8

    .line 355
    if-ge v13, v8, :cond_11

    .line 356
    .line 357
    invoke-virtual {v0, v13}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 358
    .line 359
    .line 360
    move-result-object v8

    .line 361
    if-eqz v8, :cond_10

    .line 362
    .line 363
    new-instance v11, Lcom/android/billingclient/api/zzc;

    .line 364
    .line 365
    invoke-direct {v11, v8}, Lcom/android/billingclient/api/zzc;-><init>(Lorg/json/JSONObject;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 369
    .line 370
    .line 371
    :cond_10
    add-int/lit8 v13, v13, 0x1

    .line 372
    .line 373
    goto :goto_6

    .line 374
    :cond_11
    throw p1

    .line 375
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    const-string v2, "Error when parsing invalid user choice data: ["

    .line 378
    .line 379
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    const-string v1, "]"

    .line 386
    .line 387
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-static {v15, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 398
    .line 399
    sget-object v1, Lׅ/ho2;->c:Lׅ/ho2;

    .line 400
    .line 401
    move-object/from16 v8, p1

    .line 402
    .line 403
    invoke-static {v1, v3, v0, v8, v4}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-interface {v10, v1, v5, v6, v7}, Lcom/android/billingclient/api/zzch;->zzd(Lׅ/do2;JZ)V

    .line 408
    .line 409
    .line 410
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 411
    .line 412
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 413
    .line 414
    invoke-interface {v9, v0, v1}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :cond_12
    move-object/from16 v8, p1

    .line 419
    .line 420
    const-string v0, "Couldn\'t find alternative billing user choice data in bundle."

    .line 421
    .line 422
    invoke-static {v15, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 426
    .line 427
    sget-object v1, Lׅ/ho2;->С:Lׅ/ho2;

    .line 428
    .line 429
    invoke-static {v1, v3, v0, v8, v4}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v10, v1, v5, v6, v7}, Lcom/android/billingclient/api/zzch;->zzd(Lׅ/do2;JZ)V

    .line 434
    .line 435
    .line 436
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 437
    .line 438
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 439
    .line 440
    invoke-interface {v9, v0, v1}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 441
    .line 442
    .line 443
    return-void

    .line 444
    :cond_13
    move-object/from16 v8, p1

    .line 445
    .line 446
    const-string v0, "AlternativeBillingListener and UserChoiceBillingListener is null."

    .line 447
    .line 448
    invoke-static {v15, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 452
    .line 453
    sget-object v1, Lׅ/ho2;->t0:Lׅ/ho2;

    .line 454
    .line 455
    invoke-static {v1, v3, v0, v8, v4}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-interface {v10, v1, v5, v6, v7}, Lcom/android/billingclient/api/zzch;->zzd(Lׅ/do2;JZ)V

    .line 460
    .line 461
    .line 462
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 463
    .line 464
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 465
    .line 466
    invoke-interface {v9, v0, v1}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 467
    .line 468
    .line 469
    :cond_14
    return-void

    .line 470
    :goto_7
    const-string v0, "INAPP_PURCHASE_DATA_LIST"

    .line 471
    .line 472
    invoke-virtual {v1, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    const-string v11, "INAPP_DATA_SIGNATURE_LIST"

    .line 477
    .line 478
    invoke-virtual {v1, v11}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 479
    .line 480
    .line 481
    move-result-object v11

    .line 482
    new-instance v12, Ljava/util/ArrayList;

    .line 483
    .line 484
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 485
    .line 486
    .line 487
    const-string v14, "BillingHelper"

    .line 488
    .line 489
    if-eqz v0, :cond_18

    .line 490
    .line 491
    if-nez v11, :cond_15

    .line 492
    .line 493
    goto :goto_a

    .line 494
    :cond_15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 495
    .line 496
    .line 497
    move-result v8

    .line 498
    new-instance v15, Ljava/lang/StringBuilder;

    .line 499
    .line 500
    const-string v13, "Found purchase list of "

    .line 501
    .line 502
    invoke-direct {v15, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    const-string v8, " items"

    .line 509
    .line 510
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v8

    .line 517
    invoke-static {v14, v8}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    const/4 v13, 0x0

    .line 521
    :goto_8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 522
    .line 523
    .line 524
    move-result v8

    .line 525
    if-ge v13, v8, :cond_17

    .line 526
    .line 527
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 528
    .line 529
    .line 530
    move-result v8

    .line 531
    if-ge v13, v8, :cond_17

    .line 532
    .line 533
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v8

    .line 537
    check-cast v8, Ljava/lang/String;

    .line 538
    .line 539
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v14

    .line 543
    check-cast v14, Ljava/lang/String;

    .line 544
    .line 545
    invoke-static {v8, v14}, Lׅ/zi2;->у(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/Purchase;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    if-eqz v8, :cond_16

    .line 550
    .line 551
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    :cond_16
    add-int/lit8 v13, v13, 0x1

    .line 555
    .line 556
    goto :goto_8

    .line 557
    :cond_17
    :goto_9
    move-object v11, v12

    .line 558
    goto :goto_b

    .line 559
    :cond_18
    :goto_a
    const-string v0, "INAPP_PURCHASE_DATA"

    .line 560
    .line 561
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    const-string v11, "INAPP_DATA_SIGNATURE"

    .line 566
    .line 567
    invoke-virtual {v1, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v11

    .line 571
    invoke-static {v0, v11}, Lׅ/zi2;->у(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/Purchase;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    if-nez v0, :cond_19

    .line 576
    .line 577
    const-string v0, "Couldn\'t find single purchase data as well."

    .line 578
    .line 579
    invoke-static {v14, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    move-object v11, v8

    .line 583
    goto :goto_b

    .line 584
    :cond_19
    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    goto :goto_9

    .line 588
    :goto_b
    invoke-virtual {v2}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    if-nez v0, :cond_1a

    .line 593
    .line 594
    invoke-static {v3, v4}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-interface {v10, v0, v5, v6, v7}, Lcom/android/billingclient/api/zzch;->zzh(Lׅ/fo2;JZ)V

    .line 599
    .line 600
    .line 601
    goto :goto_c

    .line 602
    :cond_1a
    move-object/from16 v0, p0

    .line 603
    .line 604
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/zzr;->В(Landroid/os/Bundle;Lcom/android/billingclient/api/BillingResult;ILׅ/ko2;JZ)V

    .line 605
    .line 606
    .line 607
    :goto_c
    invoke-interface {v9, v2, v11}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 608
    .line 609
    .line 610
    return-void
.end method

.method public final declared-synchronized zza(Landroid/content/Context;Landroid/content/IntentFilter;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/zzr;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-lt v0, v1, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/android/billingclient/api/zzr;->B:Z

    .line 16
    .line 17
    if-eq v2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x2

    .line 22
    :goto_0
    invoke-virtual {p1, p0, p2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :goto_1
    iput-boolean v2, p0, Lcom/android/billingclient/api/zzr;->В:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw p1
.end method

.method public final declared-synchronized zzb(Landroid/content/Context;Landroid/content/IntentFilter;Ljava/lang/String;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p3, p0, Lcom/android/billingclient/api/zzr;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const-string v3, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 11
    .line 12
    const/16 v0, 0x21

    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    if-lt p3, v0, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/android/billingclient/api/zzr;->B:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    .line 19
    if-eq v6, p3, :cond_1

    .line 20
    .line 21
    const/4 p3, 0x4

    .line 22
    const/4 v5, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p3, 0x2

    .line 25
    const/4 v5, 0x2

    .line 26
    :goto_0
    const/4 v4, 0x0

    .line 27
    move-object v1, p0

    .line 28
    move-object v0, p1

    .line 29
    move-object v2, p2

    .line 30
    :try_start_2
    invoke-virtual/range {v0 .. v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :goto_1
    move-object p1, v0

    .line 36
    goto :goto_3

    .line 37
    :catchall_1
    move-exception v0

    .line 38
    move-object v1, p0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v1, p0

    .line 41
    move-object v0, p1

    .line 42
    move-object v2, p2

    .line 43
    const/4 p1, 0x0

    .line 44
    invoke-virtual {v0, p0, v2, v3, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    :goto_2
    iput-boolean v6, v1, Lcom/android/billingclient/api/zzr;->В:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    throw p1
.end method

.method public final declared-synchronized zzc(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/zzr;->В:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/android/billingclient/api/zzr;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    const-string p1, "BillingBroadcastManager"

    .line 17
    .line 18
    const-string v0, "Receiver is not registered."

    .line 19
    .line 20
    invoke-static {p1, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 26
    throw p1
.end method

.method public final В(Landroid/os/Bundle;Lcom/android/billingclient/api/BillingResult;ILׅ/ko2;JZ)V
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "FAILURE_LOGGING_PAYLOAD"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/android/billingclient/api/zzr;->А:Lcom/android/billingclient/api/zzs;

    .line 10
    .line 11
    iget-object p2, p2, Lcom/android/billingclient/api/zzs;->A:Lcom/android/billingclient/api/zzch;

    .line 12
    .line 13
    const-string p3, "FAILURE_LOGGING_PAYLOAD"

    .line 14
    .line 15
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget p3, Lׅ/il2;->В:I

    .line 20
    .line 21
    const-class p3, Lׅ/il2;

    .line 22
    .line 23
    monitor-enter p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    :try_start_1
    sget p4, Lׅ/il2;->В:I

    .line 25
    .line 26
    sget-object p4, Lׅ/wm2;->А:Lׅ/wm2;

    .line 27
    .line 28
    invoke-static {}, Lׅ/pl2;->R()Lׅ/il2;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    sget v0, Lׅ/il2;->В:I

    .line 33
    .line 34
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    :try_start_2
    invoke-static {p1, p4}, Lׅ/do2;->H([BLׅ/il2;)Lׅ/do2;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p2, p1, p5, p6, p7}, Lcom/android/billingclient/api/zzch;->zzd(Lׅ/do2;JZ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :try_start_3
    monitor-exit p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :try_start_4
    throw p1

    .line 46
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/zzr;->А:Lcom/android/billingclient/api/zzs;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/android/billingclient/api/zzs;->A:Lcom/android/billingclient/api/zzch;

    .line 49
    .line 50
    sget-object v0, Lׅ/ho2;->f:Lׅ/ho2;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-static {v0, p3, p2, v1, p4}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-interface {p1, p2, p5, p6, p7}, Lcom/android/billingclient/api/zzch;->zzd(Lׅ/do2;JZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_1
    const-string p1, "BillingBroadcastManager"

    .line 62
    .line 63
    const-string p2, "Failed parsing Api failure."

    .line 64
    .line 65
    invoke-static {p1, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
