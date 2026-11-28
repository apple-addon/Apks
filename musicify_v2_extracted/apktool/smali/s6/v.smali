.class public final synthetic Ls6/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Ls6/j;

.field public final synthetic c:Lcom/android/billingclient/api/f;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/j;Lcom/android/billingclient/api/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/v;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/v;->b:Ls6/j;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/v;->c:Lcom/android/billingclient/api/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, v0, Ls6/v;->a:Lcom/android/billingclient/api/b;

    .line 8
    .line 9
    iget-object v5, v0, Ls6/v;->b:Ls6/j;

    .line 10
    .line 11
    iget-object v0, v0, Ls6/v;->c:Lcom/android/billingclient/api/f;

    .line 12
    .line 13
    sget-wide v6, LGj/a;->c:J

    .line 14
    .line 15
    invoke-virtual {v4, v6, v7}, Lcom/android/billingclient/api/b;->I(J)Z

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x7

    .line 21
    if-nez v6, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 24
    .line 25
    sget-object v1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 26
    .line 27
    invoke-virtual {v4, v8, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Ls6/o;

    .line 31
    .line 32
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 33
    .line 34
    sget-object v2, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 35
    .line 36
    invoke-direct {v0, v2, v2}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v5, v1, v0}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 40
    .line 41
    .line 42
    return-object v7

    .line 43
    :cond_0
    iget-boolean v6, v4, Lcom/android/billingclient/api/b;->u:Z

    .line 44
    .line 45
    if-nez v6, :cond_1

    .line 46
    .line 47
    const-string v0, "BillingClient"

    .line 48
    .line 49
    sget v1, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 50
    .line 51
    const/4 v1, 0x5

    .line 52
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 53
    .line 54
    .line 55
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzt:Lcom/google/android/gms/internal/play_billing/A2;

    .line 56
    .line 57
    sget-object v1, Lcom/android/billingclient/api/i;->s:Lcom/android/billingclient/api/d;

    .line 58
    .line 59
    invoke-virtual {v4, v8, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Ls6/o;

    .line 63
    .line 64
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 65
    .line 66
    sget-object v2, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 67
    .line 68
    invoke-direct {v0, v2, v2}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v5, v1, v0}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 72
    .line 73
    .line 74
    return-object v7

    .line 75
    :cond_1
    new-instance v6, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v8, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-object v9, v0, Lcom/android/billingclient/api/f;->a:Lcom/google/android/gms/internal/play_billing/D;

    .line 86
    .line 87
    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    check-cast v9, Lcom/android/billingclient/api/f$b;

    .line 92
    .line 93
    iget-object v13, v9, Lcom/android/billingclient/api/f$b;->b:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v0, v0, Lcom/android/billingclient/api/f;->a:Lcom/google/android/gms/internal/play_billing/D;

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    move v10, v2

    .line 102
    :goto_0
    if-ge v10, v9, :cond_10

    .line 103
    .line 104
    add-int/lit8 v11, v10, 0x14

    .line 105
    .line 106
    if-le v11, v9, :cond_2

    .line 107
    .line 108
    move v12, v9

    .line 109
    goto :goto_1

    .line 110
    :cond_2
    move v12, v11

    .line 111
    :goto_1
    new-instance v14, Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-interface {v0, v10, v12}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    invoke-direct {v14, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 118
    .line 119
    .line 120
    new-instance v10, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    move v15, v2

    .line 130
    :goto_2
    if-ge v15, v12, :cond_3

    .line 131
    .line 132
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v16

    .line 136
    move-object/from16 v1, v16

    .line 137
    .line 138
    check-cast v1, Lcom/android/billingclient/api/f$b;

    .line 139
    .line 140
    iget-object v1, v1, Lcom/android/billingclient/api/f$b;->a:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    add-int/2addr v15, v3

    .line 146
    const/16 v1, 0x14

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_3
    new-instance v1, Landroid/os/Bundle;

    .line 150
    .line 151
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v12, "ITEM_ID_LIST"

    .line 155
    .line 156
    invoke-virtual {v1, v12, v10}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 157
    .line 158
    .line 159
    iget-object v10, v4, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 160
    .line 161
    const-string v12, "playBillingLibraryVersion"

    .line 162
    .line 163
    invoke-virtual {v1, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :try_start_0
    iget-object v10, v4, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 167
    .line 168
    monitor-enter v10
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 169
    move-object v12, v10

    .line 170
    :try_start_1
    iget-object v10, v4, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 171
    .line 172
    monitor-exit v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 173
    if-nez v10, :cond_4

    .line 174
    .line 175
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 176
    .line 177
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 178
    .line 179
    invoke-virtual {v4, v0, v1, v7}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    goto/16 :goto_b

    .line 184
    .line 185
    :catch_0
    move-exception v0

    .line 186
    goto/16 :goto_9

    .line 187
    .line 188
    :catch_1
    move-exception v0

    .line 189
    goto/16 :goto_a

    .line 190
    .line 191
    :cond_4
    iget-boolean v12, v4, Lcom/android/billingclient/api/b;->w:Z

    .line 192
    .line 193
    if-eqz v12, :cond_5

    .line 194
    .line 195
    iget-object v12, v4, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 196
    .line 197
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    :cond_5
    invoke-virtual {v4}, Lcom/android/billingclient/api/b;->m()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v4}, Lcom/android/billingclient/api/b;->m()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4}, Lcom/android/billingclient/api/b;->m()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v4}, Lcom/android/billingclient/api/b;->m()V

    .line 210
    .line 211
    .line 212
    new-instance v12, LN5/b0;

    .line 213
    .line 214
    const/16 v15, 0xa

    .line 215
    .line 216
    invoke-direct {v12, v15}, LN5/b0;-><init>(I)V

    .line 217
    .line 218
    .line 219
    iget-boolean v15, v4, Lcom/android/billingclient/api/b;->x:Z

    .line 220
    .line 221
    if-eq v3, v15, :cond_6

    .line 222
    .line 223
    const/16 v15, 0x11

    .line 224
    .line 225
    :goto_3
    move/from16 v16, v3

    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_6
    const/16 v15, 0x14

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :goto_4
    iget-object v3, v4, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 232
    .line 233
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    iget-object v2, v4, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 238
    .line 239
    iget-object v7, v4, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 240
    .line 241
    move-object/from16 v17, v0

    .line 242
    .line 243
    move-object/from16 v18, v1

    .line 244
    .line 245
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 246
    .line 247
    .line 248
    move-result-wide v0

    .line 249
    invoke-static {v2, v14, v12, v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->d(Ljava/lang/String;Ljava/util/ArrayList;LN5/b0;J)Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    move v1, v15

    .line 254
    move-object v15, v0

    .line 255
    move v0, v11

    .line 256
    move v11, v1

    .line 257
    move-object v12, v3

    .line 258
    move-object v1, v14

    .line 259
    move-object/from16 v14, v18

    .line 260
    .line 261
    invoke-interface/range {v10 .. v15}, Lcom/google/android/gms/internal/play_billing/f;->x3(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 262
    .line 263
    .line 264
    move-result-object v2
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 265
    if-nez v2, :cond_7

    .line 266
    .line 267
    sget-object v0, Lcom/android/billingclient/api/i;->B:Lcom/android/billingclient/api/d;

    .line 268
    .line 269
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzR:Lcom/google/android/gms/internal/play_billing/A2;

    .line 270
    .line 271
    const/4 v2, 0x0

    .line 272
    invoke-virtual {v4, v0, v1, v2}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    goto/16 :goto_b

    .line 277
    .line 278
    :cond_7
    const-string v3, "DETAILS_LIST"

    .line 279
    .line 280
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    const/4 v7, 0x6

    .line 285
    if-nez v3, :cond_9

    .line 286
    .line 287
    const-string v0, "BillingClient"

    .line 288
    .line 289
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    const-string v1, "BillingClient"

    .line 294
    .line 295
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    if-eqz v0, :cond_8

    .line 300
    .line 301
    invoke-static {v0, v1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    const-string v2, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 306
    .line 307
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 308
    .line 309
    invoke-static {v0, v2}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    const/4 v10, 0x0

    .line 313
    invoke-virtual {v4, v1, v3, v10}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    goto/16 :goto_b

    .line 318
    .line 319
    :cond_8
    const/4 v10, 0x0

    .line 320
    invoke-static {v7, v1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzS:Lcom/google/android/gms/internal/play_billing/A2;

    .line 325
    .line 326
    invoke-virtual {v4, v0, v1, v10}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    goto/16 :goto_b

    .line 331
    .line 332
    :cond_9
    const/4 v10, 0x0

    .line 333
    const-string v3, "DETAILS_LIST"

    .line 334
    .line 335
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    if-nez v3, :cond_a

    .line 340
    .line 341
    sget-object v0, Lcom/android/billingclient/api/i;->B:Lcom/android/billingclient/api/d;

    .line 342
    .line 343
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzT:Lcom/google/android/gms/internal/play_billing/A2;

    .line 344
    .line 345
    invoke-virtual {v4, v0, v1, v10}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    goto/16 :goto_b

    .line 350
    .line 351
    :cond_a
    new-instance v10, Ljava/util/ArrayList;

    .line 352
    .line 353
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 354
    .line 355
    .line 356
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 357
    .line 358
    .line 359
    move-result v11

    .line 360
    const/4 v12, 0x0

    .line 361
    :goto_5
    if-ge v12, v11, :cond_b

    .line 362
    .line 363
    invoke-interface {v3, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v14

    .line 367
    check-cast v14, Ljava/lang/String;

    .line 368
    .line 369
    :try_start_3
    new-instance v15, Lcom/android/billingclient/api/e;

    .line 370
    .line 371
    invoke-direct {v15, v14}, Lcom/android/billingclient/api/e;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 372
    .line 373
    .line 374
    invoke-virtual {v15}, Lcom/android/billingclient/api/e;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v14

    .line 378
    const-string v7, "Got product details: "

    .line 379
    .line 380
    invoke-virtual {v7, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v7

    .line 384
    const-string v14, "BillingClient"

    .line 385
    .line 386
    invoke-static {v14, v7}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    add-int/lit8 v12, v12, 0x1

    .line 393
    .line 394
    const/4 v7, 0x6

    .line 395
    goto :goto_5

    .line 396
    :catch_2
    move-exception v0

    .line 397
    const-string v1, "Error trying to decode SkuDetails."

    .line 398
    .line 399
    const/4 v2, 0x6

    .line 400
    invoke-static {v2, v1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzU:Lcom/google/android/gms/internal/play_billing/A2;

    .line 405
    .line 406
    invoke-virtual {v4, v1, v2, v0}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    goto/16 :goto_b

    .line 411
    .line 412
    :cond_b
    const-string v3, "UNFETCHED_PRODUCT_LIST"

    .line 413
    .line 414
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    new-instance v3, Ljava/util/ArrayList;

    .line 419
    .line 420
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 421
    .line 422
    .line 423
    :try_start_4
    new-instance v3, Ljava/util/ArrayList;

    .line 424
    .line 425
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 426
    .line 427
    .line 428
    if-eqz v2, :cond_c

    .line 429
    .line 430
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    if-eqz v2, :cond_f

    .line 439
    .line 440
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    check-cast v2, Ljava/lang/String;

    .line 445
    .line 446
    new-instance v7, Ls6/q;

    .line 447
    .line 448
    invoke-direct {v7, v2}, Ls6/q;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    const-string v2, "BillingClient"

    .line 452
    .line 453
    invoke-virtual {v7}, Ls6/q;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v11

    .line 457
    const-string v12, "Got unfetchedProduct: "

    .line 458
    .line 459
    invoke-virtual {v12, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v11

    .line 463
    invoke-static {v2, v11}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    goto :goto_6

    .line 470
    :catch_3
    move-exception v0

    .line 471
    goto :goto_8

    .line 472
    :cond_c
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    if-eqz v2, :cond_f

    .line 481
    .line 482
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    check-cast v2, Lcom/android/billingclient/api/f$b;

    .line 487
    .line 488
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 489
    .line 490
    .line 491
    move-result-object v7

    .line 492
    :cond_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 493
    .line 494
    .line 495
    move-result v11

    .line 496
    if-eqz v11, :cond_e

    .line 497
    .line 498
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v11

    .line 502
    check-cast v11, Lcom/android/billingclient/api/e;

    .line 503
    .line 504
    iget-object v12, v2, Lcom/android/billingclient/api/f$b;->a:Ljava/lang/String;

    .line 505
    .line 506
    iget-object v14, v11, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    .line 507
    .line 508
    invoke-virtual {v12, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v12

    .line 512
    if-eqz v12, :cond_d

    .line 513
    .line 514
    iget-object v12, v2, Lcom/android/billingclient/api/f$b;->b:Ljava/lang/String;

    .line 515
    .line 516
    iget-object v11, v11, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 517
    .line 518
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v11

    .line 522
    if-eqz v11, :cond_d

    .line 523
    .line 524
    goto :goto_7

    .line 525
    :cond_e
    new-instance v7, Lorg/json/JSONObject;

    .line 526
    .line 527
    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 528
    .line 529
    .line 530
    const-string v11, "productId"

    .line 531
    .line 532
    iget-object v12, v2, Lcom/android/billingclient/api/f$b;->a:Ljava/lang/String;

    .line 533
    .line 534
    invoke-virtual {v7, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 535
    .line 536
    .line 537
    move-result-object v7

    .line 538
    const-string v11, "type"

    .line 539
    .line 540
    iget-object v2, v2, Lcom/android/billingclient/api/f$b;->b:Ljava/lang/String;

    .line 541
    .line 542
    invoke-virtual {v7, v11, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    const-string v7, "statusCode"

    .line 547
    .line 548
    const/4 v11, 0x0

    .line 549
    invoke-virtual {v2, v7, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    new-instance v7, Ls6/q;

    .line 554
    .line 555
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v2

    .line 559
    invoke-direct {v7, v2}, Ls6/q;-><init>(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 563
    .line 564
    .line 565
    goto :goto_7

    .line 566
    :cond_f
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 567
    .line 568
    .line 569
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 570
    .line 571
    .line 572
    move v10, v0

    .line 573
    move/from16 v3, v16

    .line 574
    .line 575
    move-object/from16 v0, v17

    .line 576
    .line 577
    const/16 v1, 0x14

    .line 578
    .line 579
    const/4 v2, 0x0

    .line 580
    const/4 v7, 0x0

    .line 581
    goto/16 :goto_0

    .line 582
    .line 583
    :goto_8
    const-string v1, "Error trying to decode SkuDetails."

    .line 584
    .line 585
    const/4 v2, 0x6

    .line 586
    invoke-static {v2, v1}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzU:Lcom/google/android/gms/internal/play_billing/A2;

    .line 591
    .line 592
    invoke-virtual {v4, v1, v2, v0}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    goto :goto_b

    .line 597
    :catchall_0
    move-exception v0

    .line 598
    :try_start_5
    monitor-exit v12
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 599
    :try_start_6
    throw v0
    :try_end_6
    .catch Landroid/os/DeadObjectException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 600
    :goto_9
    sget-object v1, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 601
    .line 602
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzQ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 603
    .line 604
    invoke-virtual {v4, v1, v2, v0}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    goto :goto_b

    .line 609
    :goto_a
    sget-object v1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 610
    .line 611
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzQ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 612
    .line 613
    invoke-virtual {v4, v1, v2, v0}, Lcom/android/billingclient/api/b;->j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    goto :goto_b

    .line 618
    :cond_10
    const-string v0, ""

    .line 619
    .line 620
    new-instance v1, Ls6/G;

    .line 621
    .line 622
    const/4 v11, 0x0

    .line 623
    invoke-direct {v1, v11, v0, v6, v8}, Ls6/G;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 624
    .line 625
    .line 626
    move-object v0, v1

    .line 627
    :goto_b
    iget v1, v0, Ls6/G;->c:I

    .line 628
    .line 629
    iget-object v2, v0, Ls6/G;->d:Ljava/lang/String;

    .line 630
    .line 631
    invoke-static {v1, v2}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    new-instance v2, Ls6/o;

    .line 636
    .line 637
    iget-object v3, v0, Ls6/G;->a:Ljava/util/ArrayList;

    .line 638
    .line 639
    iget-object v0, v0, Ls6/G;->b:Ljava/util/ArrayList;

    .line 640
    .line 641
    invoke-direct {v2, v3, v0}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 642
    .line 643
    .line 644
    invoke-interface {v5, v1, v2}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 645
    .line 646
    .line 647
    const/4 v2, 0x0

    .line 648
    return-object v2
.end method
