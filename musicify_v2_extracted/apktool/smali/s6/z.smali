.class public final Ls6/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ls6/m;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/android/billingclient/api/b;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/b;Ls6/m;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls6/z;->a:Ls6/m;

    .line 5
    .line 6
    iput-object p3, p0, Ls6/z;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Ls6/z;->c:Lcom/android/billingclient/api/b;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-object v2, v1, Ls6/z;->c:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    sget-wide v3, LGj/a;->c:J

    .line 7
    .line 8
    invoke-virtual {v2, v3, v4}, Lcom/android/billingclient/api/b;->I(J)Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x0

    .line 13
    const/16 v5, 0x9

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 18
    .line 19
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 20
    .line 21
    invoke-virtual {v2, v5, v3, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, v1, Ls6/z;->a:Ls6/m;

    .line 25
    .line 26
    sget-object v1, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 27
    .line 28
    sget-object v1, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 29
    .line 30
    invoke-interface {v0, v3, v1}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    return-object v4

    .line 34
    :cond_0
    iget-object v9, v1, Ls6/z;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v12, 0x5

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const-string v0, "BillingClient"

    .line 44
    .line 45
    sget v3, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 46
    .line 47
    invoke-static {v0, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 48
    .line 49
    .line 50
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzX:Lcom/google/android/gms/internal/play_billing/A2;

    .line 51
    .line 52
    sget-object v3, Lcom/android/billingclient/api/i;->e:Lcom/android/billingclient/api/d;

    .line 53
    .line 54
    invoke-virtual {v2, v5, v3, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v1, Ls6/z;->a:Ls6/m;

    .line 58
    .line 59
    sget-object v1, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 60
    .line 61
    sget-object v1, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 62
    .line 63
    invoke-interface {v0, v3, v1}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    return-object v4

    .line 67
    :cond_1
    const-string v3, "Querying owned items, item type: "

    .line 68
    .line 69
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const-string v7, "BillingClient"

    .line 74
    .line 75
    invoke-virtual {v3, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance v3, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-boolean v6, v2, Lcom/android/billingclient/api/b;->p:Z

    .line 88
    .line 89
    iget-object v7, v2, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 90
    .line 91
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    iget-object v7, v2, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 95
    .line 96
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    iget-object v7, v2, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 100
    .line 101
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v7

    .line 105
    new-instance v11, Landroid/os/Bundle;

    .line 106
    .line 107
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 108
    .line 109
    .line 110
    iget-object v10, v2, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v11, v10, v7, v8}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 113
    .line 114
    .line 115
    if-eqz v6, :cond_2

    .line 116
    .line 117
    const-string v6, "enablePendingPurchases"

    .line 118
    .line 119
    invoke-virtual {v11, v6, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 120
    .line 121
    .line 122
    :cond_2
    move-object v10, v4

    .line 123
    :goto_0
    :try_start_0
    iget-object v6, v2, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 124
    .line 125
    monitor-enter v6
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    move-object v7, v6

    .line 127
    :try_start_1
    iget-object v6, v2, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 128
    .line 129
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 130
    if-nez v6, :cond_3

    .line 131
    .line 132
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 133
    .line 134
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 135
    .line 136
    invoke-virtual {v2, v0, v3, v4}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    :goto_1
    move-object/from16 v18, v4

    .line 141
    .line 142
    goto/16 :goto_d

    .line 143
    .line 144
    :catch_0
    move-exception v0

    .line 145
    move-object/from16 v18, v4

    .line 146
    .line 147
    goto/16 :goto_b

    .line 148
    .line 149
    :catch_1
    move-exception v0

    .line 150
    move-object/from16 v18, v4

    .line 151
    .line 152
    goto/16 :goto_c

    .line 153
    .line 154
    :cond_3
    iget-boolean v7, v2, Lcom/android/billingclient/api/b;->p:Z

    .line 155
    .line 156
    if-nez v7, :cond_4

    .line 157
    .line 158
    iget-object v7, v2, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 159
    .line 160
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-interface {v6, v7, v9, v10}, Lcom/google/android/gms/internal/play_billing/f;->e2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    goto :goto_3

    .line 169
    :cond_4
    iget-boolean v7, v2, Lcom/android/billingclient/api/b;->B:Z

    .line 170
    .line 171
    if-eqz v7, :cond_5

    .line 172
    .line 173
    const/16 v7, 0x1a

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_5
    iget-boolean v7, v2, Lcom/android/billingclient/api/b;->A:Z

    .line 177
    .line 178
    if-eqz v7, :cond_6

    .line 179
    .line 180
    const/16 v7, 0x18

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    iget-boolean v7, v2, Lcom/android/billingclient/api/b;->w:Z

    .line 184
    .line 185
    if-eqz v7, :cond_7

    .line 186
    .line 187
    const/16 v7, 0x13

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_7
    move v7, v5

    .line 191
    :goto_2
    iget-object v8, v2, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 192
    .line 193
    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    invoke-interface/range {v6 .. v11}, Lcom/google/android/gms/internal/play_billing/f;->w1(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 198
    .line 199
    .line 200
    move-result-object v6
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 201
    :goto_3
    sget-object v7, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 202
    .line 203
    const-string v8, "BillingClient"

    .line 204
    .line 205
    if-nez v6, :cond_8

    .line 206
    .line 207
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 208
    .line 209
    .line 210
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzab:Lcom/google/android/gms/internal/play_billing/A2;

    .line 211
    .line 212
    :goto_4
    move-object v13, v7

    .line 213
    goto/16 :goto_6

    .line 214
    .line 215
    :cond_8
    invoke-static {v8, v6}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    invoke-static {v8, v6}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    invoke-static {}, Lcom/android/billingclient/api/d;->a()Lcom/android/billingclient/api/d$a;

    .line 224
    .line 225
    .line 226
    move-result-object v14

    .line 227
    iput v10, v14, Lcom/android/billingclient/api/d$a;->a:I

    .line 228
    .line 229
    iput-object v13, v14, Lcom/android/billingclient/api/d$a;->c:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {v14}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 232
    .line 233
    .line 234
    move-result-object v13

    .line 235
    if-eqz v10, :cond_9

    .line 236
    .line 237
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 238
    .line 239
    .line 240
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_9
    const-string v10, "INAPP_PURCHASE_ITEM_LIST"

    .line 244
    .line 245
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 246
    .line 247
    .line 248
    move-result v10

    .line 249
    if-eqz v10, :cond_e

    .line 250
    .line 251
    const-string v10, "INAPP_PURCHASE_DATA_LIST"

    .line 252
    .line 253
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    if-eqz v10, :cond_e

    .line 258
    .line 259
    const-string v10, "INAPP_DATA_SIGNATURE_LIST"

    .line 260
    .line 261
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 262
    .line 263
    .line 264
    move-result v10

    .line 265
    if-nez v10, :cond_a

    .line 266
    .line 267
    goto :goto_5

    .line 268
    :cond_a
    const-string v10, "INAPP_PURCHASE_ITEM_LIST"

    .line 269
    .line 270
    invoke-virtual {v6, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    const-string v13, "INAPP_PURCHASE_DATA_LIST"

    .line 275
    .line 276
    invoke-virtual {v6, v13}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 277
    .line 278
    .line 279
    move-result-object v13

    .line 280
    const-string v14, "INAPP_DATA_SIGNATURE_LIST"

    .line 281
    .line 282
    invoke-virtual {v6, v14}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 283
    .line 284
    .line 285
    move-result-object v14

    .line 286
    if-nez v10, :cond_b

    .line 287
    .line 288
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 289
    .line 290
    .line 291
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzad:Lcom/google/android/gms/internal/play_billing/A2;

    .line 292
    .line 293
    goto :goto_4

    .line 294
    :cond_b
    if-nez v13, :cond_c

    .line 295
    .line 296
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 297
    .line 298
    .line 299
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzae:Lcom/google/android/gms/internal/play_billing/A2;

    .line 300
    .line 301
    goto :goto_4

    .line 302
    :cond_c
    if-nez v14, :cond_d

    .line 303
    .line 304
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 305
    .line 306
    .line 307
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzaf:Lcom/google/android/gms/internal/play_billing/A2;

    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_d
    sget-object v13, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 311
    .line 312
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 313
    .line 314
    goto :goto_6

    .line 315
    :cond_e
    :goto_5
    invoke-static {v8, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 316
    .line 317
    .line 318
    sget-object v8, Lcom/google/android/gms/internal/play_billing/A2;->zzac:Lcom/google/android/gms/internal/play_billing/A2;

    .line 319
    .line 320
    goto :goto_4

    .line 321
    :goto_6
    sget-object v10, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 322
    .line 323
    if-eq v13, v10, :cond_f

    .line 324
    .line 325
    invoke-virtual {v2, v13, v8, v4}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    goto/16 :goto_1

    .line 330
    .line 331
    :cond_f
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 332
    .line 333
    invoke-virtual {v6, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    const-string v10, "INAPP_PURCHASE_DATA_LIST"

    .line 338
    .line 339
    invoke-virtual {v6, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    const-string v13, "INAPP_DATA_SIGNATURE_LIST"

    .line 344
    .line 345
    invoke-virtual {v6, v13}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 346
    .line 347
    .line 348
    move-result-object v13

    .line 349
    const/4 v14, 0x0

    .line 350
    move/from16 v16, v0

    .line 351
    .line 352
    move v15, v14

    .line 353
    :goto_7
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-ge v14, v0, :cond_11

    .line 358
    .line 359
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    check-cast v0, Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v17

    .line 369
    move-object/from16 v18, v4

    .line 370
    .line 371
    move-object/from16 v4, v17

    .line 372
    .line 373
    check-cast v4, Ljava/lang/String;

    .line 374
    .line 375
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v17

    .line 379
    check-cast v17, Ljava/lang/String;

    .line 380
    .line 381
    invoke-static/range {v17 .. v17}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    const-string v12, "Sku is owned: "

    .line 386
    .line 387
    move-object/from16 v19, v8

    .line 388
    .line 389
    const-string v8, "BillingClient"

    .line 390
    .line 391
    invoke-virtual {v12, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    invoke-static {v8, v5}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    :try_start_3
    new-instance v5, Ls6/k;

    .line 399
    .line 400
    invoke-direct {v5, v0, v4}, Ls6/k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    iget-object v0, v2, Lcom/android/billingclient/api/b;->E:Lcom/google/android/gms/internal/play_billing/H;

    .line 404
    .line 405
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 406
    .line 407
    .line 408
    invoke-virtual {v5}, Ls6/k;->a()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    if-eqz v0, :cond_10

    .line 417
    .line 418
    const-string v0, "BillingClient"

    .line 419
    .line 420
    const/4 v4, 0x5

    .line 421
    invoke-static {v0, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 422
    .line 423
    .line 424
    move/from16 v15, v16

    .line 425
    .line 426
    goto :goto_8

    .line 427
    :cond_10
    const/4 v4, 0x5

    .line 428
    :goto_8
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    add-int/lit8 v14, v14, 0x1

    .line 432
    .line 433
    move v12, v4

    .line 434
    move-object/from16 v4, v18

    .line 435
    .line 436
    move-object/from16 v8, v19

    .line 437
    .line 438
    const/16 v5, 0x9

    .line 439
    .line 440
    goto :goto_7

    .line 441
    :catch_2
    move-exception v0

    .line 442
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 443
    .line 444
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzY:Lcom/google/android/gms/internal/play_billing/A2;

    .line 445
    .line 446
    invoke-virtual {v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    goto :goto_d

    .line 451
    :cond_11
    move-object/from16 v18, v4

    .line 452
    .line 453
    move v4, v12

    .line 454
    if-eqz v15, :cond_12

    .line 455
    .line 456
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzz:Lcom/google/android/gms/internal/play_billing/A2;

    .line 457
    .line 458
    const/16 v5, 0x9

    .line 459
    .line 460
    invoke-virtual {v2, v5, v7, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 461
    .line 462
    .line 463
    goto :goto_9

    .line 464
    :cond_12
    const/16 v5, 0x9

    .line 465
    .line 466
    :goto_9
    const-string v0, "INAPP_CONTINUATION_TOKEN"

    .line 467
    .line 468
    invoke-virtual {v6, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v10

    .line 472
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    const-string v6, "Continuation token: "

    .line 477
    .line 478
    const-string v7, "BillingClient"

    .line 479
    .line 480
    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {v7, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 488
    .line 489
    .line 490
    move-result v0

    .line 491
    if-eqz v0, :cond_13

    .line 492
    .line 493
    new-instance v0, LN5/w;

    .line 494
    .line 495
    sget-object v2, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 496
    .line 497
    invoke-direct {v0, v2, v3}, LN5/w;-><init>(Lcom/android/billingclient/api/d;Ljava/util/ArrayList;)V

    .line 498
    .line 499
    .line 500
    goto :goto_d

    .line 501
    :cond_13
    move v12, v4

    .line 502
    move/from16 v0, v16

    .line 503
    .line 504
    move-object/from16 v4, v18

    .line 505
    .line 506
    goto/16 :goto_0

    .line 507
    .line 508
    :catchall_0
    move-exception v0

    .line 509
    move-object/from16 v18, v4

    .line 510
    .line 511
    :goto_a
    :try_start_4
    monitor-exit v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 512
    :try_start_5
    throw v0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 513
    :catch_3
    move-exception v0

    .line 514
    goto :goto_b

    .line 515
    :catch_4
    move-exception v0

    .line 516
    goto :goto_c

    .line 517
    :catchall_1
    move-exception v0

    .line 518
    goto :goto_a

    .line 519
    :goto_b
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 520
    .line 521
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzZ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 522
    .line 523
    invoke-virtual {v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    goto :goto_d

    .line 528
    :goto_c
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 529
    .line 530
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzZ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 531
    .line 532
    invoke-virtual {v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    :goto_d
    iget-object v2, v0, LN5/w;->a:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v2, Ljava/util/ArrayList;

    .line 539
    .line 540
    if-eqz v2, :cond_14

    .line 541
    .line 542
    iget-object v1, v1, Ls6/z;->a:Ls6/m;

    .line 543
    .line 544
    iget-object v0, v0, LN5/w;->b:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast v0, Lcom/android/billingclient/api/d;

    .line 547
    .line 548
    invoke-interface {v1, v0, v2}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 549
    .line 550
    .line 551
    goto :goto_e

    .line 552
    :cond_14
    iget-object v1, v1, Ls6/z;->a:Ls6/m;

    .line 553
    .line 554
    iget-object v0, v0, LN5/w;->b:Ljava/lang/Object;

    .line 555
    .line 556
    check-cast v0, Lcom/android/billingclient/api/d;

    .line 557
    .line 558
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 559
    .line 560
    sget-object v2, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 561
    .line 562
    invoke-interface {v1, v0, v2}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 563
    .line 564
    .line 565
    :goto_e
    return-object v18
.end method
