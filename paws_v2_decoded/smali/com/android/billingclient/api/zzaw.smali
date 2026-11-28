.class final Lcom/android/billingclient/api/zzaw;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic B:Ljava/lang/String;

.field public final synthetic А:Lcom/android/billingclient/api/BillingClientImpl;

.field public final synthetic В:Lcom/android/billingclient/api/PurchasesResponseListener;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/PurchasesResponseListener;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/android/billingclient/api/zzaw;->В:Lcom/android/billingclient/api/PurchasesResponseListener;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/android/billingclient/api/zzaw;->B:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/android/billingclient/api/zzaw;->А:Lcom/android/billingclient/api/BillingClientImpl;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/android/billingclient/api/zzaw;->А:Lcom/android/billingclient/api/BillingClientImpl;

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/16 v4, 0x9

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object v0, Lׅ/ho2;->X:Lׅ/ho2;

    .line 15
    .line 16
    sget-object v5, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 17
    .line 18
    invoke-virtual {v2, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v1, Lcom/android/billingclient/api/zzaw;->В:Lcom/android/billingclient/api/PurchasesResponseListener;

    .line 22
    .line 23
    sget-object v2, Lׅ/mi2;->A:Lׅ/gi2;

    .line 24
    .line 25
    sget-object v2, Lׅ/aj2;->y:Lׅ/aj2;

    .line 26
    .line 27
    invoke-interface {v0, v5, v2}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    return-object v3

    .line 31
    :cond_0
    iget-object v9, v1, Lcom/android/billingclient/api/zzaw;->B:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const-string v0, "BillingClient"

    .line 40
    .line 41
    const-string v5, "Please provide a valid product type."

    .line 42
    .line 43
    invoke-static {v0, v5}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lׅ/ho2;->R:Lׅ/ho2;

    .line 47
    .line 48
    sget-object v5, Lcom/android/billingclient/api/zzcj;->х:Lcom/android/billingclient/api/BillingResult;

    .line 49
    .line 50
    invoke-virtual {v2, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v1, Lcom/android/billingclient/api/zzaw;->В:Lcom/android/billingclient/api/PurchasesResponseListener;

    .line 54
    .line 55
    sget-object v2, Lׅ/mi2;->A:Lׅ/gi2;

    .line 56
    .line 57
    sget-object v2, Lׅ/aj2;->y:Lׅ/aj2;

    .line 58
    .line 59
    invoke-interface {v0, v5, v2}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    return-object v3

    .line 63
    :cond_1
    const-string v0, "Querying owned items, item type: "

    .line 64
    .line 65
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const-string v6, "BillingClient"

    .line 70
    .line 71
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v6, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-boolean v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 84
    .line 85
    iget-boolean v6, v2, Lcom/android/billingclient/api/BillingClientImpl;->C:Z

    .line 86
    .line 87
    iget-object v7, v2, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    .line 88
    .line 89
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    iget-boolean v7, v7, Lcom/android/billingclient/api/PendingPurchasesParams;->В:Z

    .line 93
    .line 94
    iget-object v8, v2, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 95
    .line 96
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 97
    .line 98
    .line 99
    move-result-wide v10

    .line 100
    new-instance v8, Landroid/os/Bundle;

    .line 101
    .line 102
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-object v12, v2, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v13, v2, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {v8, v12, v13, v10, v11}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 110
    .line 111
    .line 112
    const/4 v12, 0x1

    .line 113
    if-eqz v5, :cond_2

    .line 114
    .line 115
    const-string v5, "enablePendingPurchases"

    .line 116
    .line 117
    invoke-virtual {v8, v5, v12}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 118
    .line 119
    .line 120
    :cond_2
    if-eqz v6, :cond_3

    .line 121
    .line 122
    if-eqz v7, :cond_3

    .line 123
    .line 124
    const-string v5, "enablePendingPurchaseForSubscriptions"

    .line 125
    .line 126
    invoke-virtual {v8, v5, v12}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    :cond_3
    move-object v10, v3

    .line 130
    :goto_0
    :try_start_0
    iget-object v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 131
    .line 132
    monitor-enter v5
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    :try_start_1
    iget-object v6, v2, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 134
    .line 135
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    if-nez v6, :cond_4

    .line 137
    .line 138
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 139
    .line 140
    sget-object v4, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 141
    .line 142
    const-string v5, "Service has been reset to null"

    .line 143
    .line 144
    invoke-virtual {v2, v0, v4, v5, v3}, Lcom/android/billingclient/api/BillingClientImpl;->h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :goto_1
    move-object/from16 v17, v3

    .line 149
    .line 150
    goto/16 :goto_c

    .line 151
    .line 152
    :catch_0
    move-exception v0

    .line 153
    move-object/from16 v17, v3

    .line 154
    .line 155
    goto/16 :goto_a

    .line 156
    .line 157
    :catch_1
    move-exception v0

    .line 158
    move-object/from16 v17, v3

    .line 159
    .line 160
    goto/16 :goto_b

    .line 161
    .line 162
    :cond_4
    iget-boolean v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 163
    .line 164
    if-nez v5, :cond_5

    .line 165
    .line 166
    iget-object v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 167
    .line 168
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v6, Lׅ/gf2;

    .line 173
    .line 174
    invoke-virtual {v6, v5, v9, v10}, Lׅ/gf2;->u0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    move-object v11, v8

    .line 179
    goto :goto_3

    .line 180
    :cond_5
    iget-boolean v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->d:Z

    .line 181
    .line 182
    if-eqz v5, :cond_6

    .line 183
    .line 184
    const/16 v5, 0x1a

    .line 185
    .line 186
    const/16 v7, 0x1a

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_6
    iget-boolean v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->b:Z

    .line 190
    .line 191
    if-eqz v5, :cond_7

    .line 192
    .line 193
    const/16 v5, 0x18

    .line 194
    .line 195
    const/16 v7, 0x18

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_7
    iget-boolean v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->C:Z

    .line 199
    .line 200
    if-eqz v5, :cond_8

    .line 201
    .line 202
    const/16 v5, 0x13

    .line 203
    .line 204
    const/16 v7, 0x13

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_8
    const/16 v7, 0x9

    .line 208
    .line 209
    :goto_2
    iget-object v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 210
    .line 211
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    check-cast v6, Lׅ/gf2;

    .line 216
    .line 217
    move-object v11, v8

    .line 218
    move-object v8, v5

    .line 219
    invoke-virtual/range {v6 .. v11}, Lׅ/gf2;->v0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 220
    .line 221
    .line 222
    move-result-object v5
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 223
    :goto_3
    sget-object v6, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 224
    .line 225
    const-string v7, "BillingClient"

    .line 226
    .line 227
    if-nez v5, :cond_9

    .line 228
    .line 229
    const-string v8, "getPurchase() got null owned items list"

    .line 230
    .line 231
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    sget-object v7, Lׅ/ho2;->V:Lׅ/ho2;

    .line 235
    .line 236
    :goto_4
    move-object v10, v6

    .line 237
    goto/16 :goto_6

    .line 238
    .line 239
    :cond_9
    invoke-static {v7, v5}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    invoke-static {v7, v5}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v10

    .line 247
    invoke-static {v8, v10}, Lׅ/cz0;->К(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 248
    .line 249
    .line 250
    move-result-object v10

    .line 251
    if-eqz v8, :cond_a

    .line 252
    .line 253
    new-instance v13, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    const-string v14, "getPurchase() failed. Response code: "

    .line 256
    .line 257
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v8

    .line 267
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    sget-object v7, Lׅ/ho2;->f:Lׅ/ho2;

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_a
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 274
    .line 275
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    if-eqz v8, :cond_f

    .line 280
    .line 281
    const-string v8, "INAPP_PURCHASE_DATA_LIST"

    .line 282
    .line 283
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    if-eqz v8, :cond_f

    .line 288
    .line 289
    const-string v8, "INAPP_DATA_SIGNATURE_LIST"

    .line 290
    .line 291
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 292
    .line 293
    .line 294
    move-result v8

    .line 295
    if-nez v8, :cond_b

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_b
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 299
    .line 300
    invoke-virtual {v5, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    const-string v10, "INAPP_PURCHASE_DATA_LIST"

    .line 305
    .line 306
    invoke-virtual {v5, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    const-string v13, "INAPP_DATA_SIGNATURE_LIST"

    .line 311
    .line 312
    invoke-virtual {v5, v13}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 313
    .line 314
    .line 315
    move-result-object v13

    .line 316
    if-nez v8, :cond_c

    .line 317
    .line 318
    const-string v8, "Bundle returned from getPurchase() contains null SKUs list."

    .line 319
    .line 320
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    sget-object v7, Lׅ/ho2;->Y:Lׅ/ho2;

    .line 324
    .line 325
    goto :goto_4

    .line 326
    :cond_c
    if-nez v10, :cond_d

    .line 327
    .line 328
    const-string v8, "Bundle returned from getPurchase() contains null purchases list."

    .line 329
    .line 330
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    sget-object v7, Lׅ/ho2;->Z:Lׅ/ho2;

    .line 334
    .line 335
    goto :goto_4

    .line 336
    :cond_d
    if-nez v13, :cond_e

    .line 337
    .line 338
    const-string v8, "Bundle returned from getPurchase() contains null signatures list."

    .line 339
    .line 340
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    sget-object v7, Lׅ/ho2;->a0:Lׅ/ho2;

    .line 344
    .line 345
    goto :goto_4

    .line 346
    :cond_e
    sget-object v10, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 347
    .line 348
    sget-object v7, Lׅ/ho2;->A:Lׅ/ho2;

    .line 349
    .line 350
    goto :goto_6

    .line 351
    :cond_f
    :goto_5
    const-string v8, "Bundle returned from getPurchase() doesn\'t contain required fields."

    .line 352
    .line 353
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    sget-object v7, Lׅ/ho2;->W:Lׅ/ho2;

    .line 357
    .line 358
    goto :goto_4

    .line 359
    :goto_6
    sget-object v8, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 360
    .line 361
    if-eq v10, v8, :cond_10

    .line 362
    .line 363
    const-string v0, "Purchase bundle invalid"

    .line 364
    .line 365
    invoke-virtual {v2, v10, v7, v0, v3}, Lcom/android/billingclient/api/BillingClientImpl;->h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    goto/16 :goto_1

    .line 370
    .line 371
    :cond_10
    const-string v7, "INAPP_PURCHASE_ITEM_LIST"

    .line 372
    .line 373
    invoke-virtual {v5, v7}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    const-string v8, "INAPP_PURCHASE_DATA_LIST"

    .line 378
    .line 379
    invoke-virtual {v5, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    const-string v10, "INAPP_DATA_SIGNATURE_LIST"

    .line 384
    .line 385
    invoke-virtual {v5, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 386
    .line 387
    .line 388
    move-result-object v10

    .line 389
    const/4 v13, 0x0

    .line 390
    const/4 v14, 0x0

    .line 391
    :goto_7
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 392
    .line 393
    .line 394
    move-result v15

    .line 395
    if-ge v13, v15, :cond_12

    .line 396
    .line 397
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v15

    .line 401
    check-cast v15, Ljava/lang/String;

    .line 402
    .line 403
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v16

    .line 407
    move-object/from16 v17, v3

    .line 408
    .line 409
    move-object/from16 v3, v16

    .line 410
    .line 411
    check-cast v3, Ljava/lang/String;

    .line 412
    .line 413
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v16

    .line 417
    check-cast v16, Ljava/lang/String;

    .line 418
    .line 419
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v12

    .line 423
    const-string v4, "Sku is owned: "

    .line 424
    .line 425
    move-object/from16 v18, v7

    .line 426
    .line 427
    const-string v7, "BillingClient"

    .line 428
    .line 429
    invoke-virtual {v4, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    invoke-static {v7, v4}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    :try_start_3
    new-instance v4, Lcom/android/billingclient/api/Purchase;

    .line 437
    .line 438
    invoke-direct {v4, v15, v3}, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 439
    .line 440
    .line 441
    invoke-virtual {v4}, Lcom/android/billingclient/api/Purchase;->getPurchaseToken()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    if-eqz v3, :cond_11

    .line 450
    .line 451
    const-string v3, "BillingClient"

    .line 452
    .line 453
    const-string v7, "BUG: empty/null token!"

    .line 454
    .line 455
    invoke-static {v3, v7}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    const/4 v14, 0x1

    .line 459
    :cond_11
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    add-int/lit8 v13, v13, 0x1

    .line 463
    .line 464
    move-object/from16 v3, v17

    .line 465
    .line 466
    move-object/from16 v7, v18

    .line 467
    .line 468
    const/16 v4, 0x9

    .line 469
    .line 470
    const/4 v12, 0x1

    .line 471
    goto :goto_7

    .line 472
    :catch_2
    move-exception v0

    .line 473
    sget-object v3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 474
    .line 475
    sget-object v4, Lׅ/ho2;->S:Lׅ/ho2;

    .line 476
    .line 477
    const-string v5, "Got an exception trying to decode the purchase!"

    .line 478
    .line 479
    invoke-virtual {v2, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    goto :goto_c

    .line 484
    :cond_12
    move-object/from16 v17, v3

    .line 485
    .line 486
    if-eqz v14, :cond_13

    .line 487
    .line 488
    sget-object v3, Lׅ/ho2;->i:Lׅ/ho2;

    .line 489
    .line 490
    const/16 v4, 0x9

    .line 491
    .line 492
    invoke-virtual {v2, v4, v6, v3}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 493
    .line 494
    .line 495
    goto :goto_8

    .line 496
    :cond_13
    const/16 v4, 0x9

    .line 497
    .line 498
    :goto_8
    const-string v3, "INAPP_CONTINUATION_TOKEN"

    .line 499
    .line 500
    invoke-virtual {v5, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v10

    .line 504
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    const-string v5, "Continuation token: "

    .line 509
    .line 510
    const-string v6, "BillingClient"

    .line 511
    .line 512
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    invoke-static {v6, v3}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    if-eqz v3, :cond_14

    .line 524
    .line 525
    new-instance v2, Lcom/android/billingclient/api/zzcw;

    .line 526
    .line 527
    sget-object v3, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 528
    .line 529
    invoke-direct {v2, v3, v0}, Lcom/android/billingclient/api/zzcw;-><init>(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 530
    .line 531
    .line 532
    move-object v0, v2

    .line 533
    goto :goto_c

    .line 534
    :cond_14
    move-object v8, v11

    .line 535
    move-object/from16 v3, v17

    .line 536
    .line 537
    const/4 v12, 0x1

    .line 538
    goto/16 :goto_0

    .line 539
    .line 540
    :catchall_0
    move-exception v0

    .line 541
    move-object/from16 v17, v3

    .line 542
    .line 543
    :goto_9
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 544
    :try_start_5
    throw v0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 545
    :catch_3
    move-exception v0

    .line 546
    goto :goto_a

    .line 547
    :catch_4
    move-exception v0

    .line 548
    goto :goto_b

    .line 549
    :catchall_1
    move-exception v0

    .line 550
    goto :goto_9

    .line 551
    :goto_a
    sget-object v3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 552
    .line 553
    sget-object v4, Lׅ/ho2;->T:Lׅ/ho2;

    .line 554
    .line 555
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 556
    .line 557
    invoke-virtual {v2, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    goto :goto_c

    .line 562
    :goto_b
    sget-object v3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 563
    .line 564
    sget-object v4, Lׅ/ho2;->T:Lׅ/ho2;

    .line 565
    .line 566
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 567
    .line 568
    invoke-virtual {v2, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    :goto_c
    invoke-virtual {v0}, Lcom/android/billingclient/api/zzcw;->zzb()Ljava/util/List;

    .line 573
    .line 574
    .line 575
    move-result-object v2

    .line 576
    if-eqz v2, :cond_15

    .line 577
    .line 578
    iget-object v2, v1, Lcom/android/billingclient/api/zzaw;->В:Lcom/android/billingclient/api/PurchasesResponseListener;

    .line 579
    .line 580
    invoke-virtual {v0}, Lcom/android/billingclient/api/zzcw;->zza()Lcom/android/billingclient/api/BillingResult;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    invoke-virtual {v0}, Lcom/android/billingclient/api/zzcw;->zzb()Ljava/util/List;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    invoke-interface {v2, v3, v0}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 589
    .line 590
    .line 591
    goto :goto_d

    .line 592
    :cond_15
    iget-object v2, v1, Lcom/android/billingclient/api/zzaw;->В:Lcom/android/billingclient/api/PurchasesResponseListener;

    .line 593
    .line 594
    invoke-virtual {v0}, Lcom/android/billingclient/api/zzcw;->zza()Lcom/android/billingclient/api/BillingResult;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    sget-object v3, Lׅ/mi2;->A:Lׅ/gi2;

    .line 599
    .line 600
    sget-object v3, Lׅ/aj2;->y:Lׅ/aj2;

    .line 601
    .line 602
    invoke-interface {v2, v0, v3}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 603
    .line 604
    .line 605
    :goto_d
    return-object v17
.end method
