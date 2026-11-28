.class public final synthetic LRe/N1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public synthetic b:Ljava/lang/Object;

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LRe/N1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/m;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LRe/N1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/N1;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/N1;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 3
    iput p2, p0, LRe/N1;->a:I

    iput-object p3, p0, LRe/N1;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/N1;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LRe/N1;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzx:Lcom/google/android/gms/internal/play_billing/A2;

    .line 8
    .line 9
    sget-object v1, Lcom/android/billingclient/api/i;->k:Lcom/android/billingclient/api/d;

    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    iget-object v3, p0, LRe/N1;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v3, Lcom/android/billingclient/api/b;

    .line 16
    .line 17
    invoke-virtual {v3, v2, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 21
    .line 22
    sget-object v0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 23
    .line 24
    iget-object p0, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ls6/m;

    .line 27
    .line 28
    invoke-interface {p0, v1, v0}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    iget-object v1, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, LT5/b;

    .line 35
    .line 36
    iget-object v1, v1, LT5/b;->a:LN5/Z;

    .line 37
    .line 38
    iget-object v1, v1, LN5/Z;->f:LN5/p;

    .line 39
    .line 40
    iget-object v2, p0, LRe/N1;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    iget-object v3, v1, LN5/p;->k:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter v3

    .line 47
    :try_start_0
    invoke-virtual {v1, v2}, LN5/p;->c(Ljava/lang/String;)LN5/j0;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    iget-object v0, v1, LN5/j0;->a:LU5/z;

    .line 54
    .line 55
    monitor-exit v3

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    move-object p0, v0

    .line 59
    goto :goto_2

    .line 60
    :cond_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    :goto_0
    if-eqz v0, :cond_1

    .line 62
    .line 63
    sget-object v1, LM5/e;->j:LM5/e;

    .line 64
    .line 65
    iget-object v2, v0, LU5/z;->j:LM5/e;

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_1

    .line 72
    .line 73
    iget-object v1, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, LT5/b;

    .line 76
    .line 77
    iget-object v1, v1, LT5/b;->c:Ljava/lang/Object;

    .line 78
    .line 79
    monitor-enter v1

    .line 80
    :try_start_1
    iget-object v2, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v2, LT5/b;

    .line 83
    .line 84
    iget-object v2, v2, LT5/b;->f:Ljava/util/HashMap;

    .line 85
    .line 86
    invoke-static {v0}, LGj/f;->j(LU5/z;)LU5/r;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v2, LT5/b;

    .line 96
    .line 97
    iget-object v3, v2, LT5/b;->h:LQ5/i;

    .line 98
    .line 99
    iget-object v2, v2, LT5/b;->b:LV5/b;

    .line 100
    .line 101
    invoke-interface {v2}, LV5/b;->a()LNj/C;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    iget-object v4, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v4, LT5/b;

    .line 108
    .line 109
    invoke-static {v3, v0, v2, v4}, LQ5/k;->a(LQ5/i;LU5/z;LNj/C;LQ5/g;)LNj/J0;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget-object p0, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p0, LT5/b;

    .line 116
    .line 117
    iget-object p0, p0, LT5/b;->g:Ljava/util/HashMap;

    .line 118
    .line 119
    invoke-static {v0}, LGj/f;->j(LU5/z;)LU5/r;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p0, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    monitor-exit v1

    .line 127
    goto :goto_1

    .line 128
    :catchall_1
    move-exception v0

    .line 129
    move-object p0, v0

    .line 130
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    throw p0

    .line 132
    :cond_1
    :goto_1
    return-void

    .line 133
    :goto_2
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    throw p0

    .line 135
    :pswitch_1
    iget-object v0, p0, LRe/N1;->b:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, LRe/k4;

    .line 138
    .line 139
    iget-object p0, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p0, LRe/K2;

    .line 142
    .line 143
    iget-object v1, p0, LRe/K2;->d:LRe/U;

    .line 144
    .line 145
    if-nez v1, :cond_2

    .line 146
    .line 147
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-string v0, "Failed to send consent settings to service"

    .line 152
    .line 153
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 154
    .line 155
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_2
    :try_start_3
    invoke-interface {v1, v0}, LRe/U;->r3(LRe/k4;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    .line 163
    .line 164
    .line 165
    goto :goto_3

    .line 166
    :catch_0
    move-exception v0

    .line 167
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const-string v1, "Failed to send consent settings to the service"

    .line 172
    .line 173
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 174
    .line 175
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    :goto_3
    return-void

    .line 179
    :pswitch_2
    iget-object v1, p0, LRe/N1;->c:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v1, Landroid/os/Bundle;

    .line 182
    .line 183
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    iget-object p0, p0, LRe/N1;->b:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast p0, LRe/I1;

    .line 190
    .line 191
    if-eqz v2, :cond_3

    .line 192
    .line 193
    move-object v2, v1

    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :cond_3
    new-instance v2, Landroid/os/Bundle;

    .line 197
    .line 198
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    iget-object v3, v3, LRe/x0;->b0:LRe/z0;

    .line 203
    .line 204
    invoke-virtual {v3}, LRe/z0;->a()Landroid/os/Bundle;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-direct {v2, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    :cond_4
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    iget-object v5, p0, LRe/I1;->Y:LG5/m;

    .line 224
    .line 225
    iget-object v6, p0, LRe/u1;->a:LRe/R0;

    .line 226
    .line 227
    if-eqz v4, :cond_9

    .line 228
    .line 229
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    check-cast v4, Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    if-eqz v11, :cond_6

    .line 240
    .line 241
    instance-of v7, v11, Ljava/lang/String;

    .line 242
    .line 243
    if-nez v7, :cond_6

    .line 244
    .line 245
    instance-of v7, v11, Ljava/lang/Long;

    .line 246
    .line 247
    if-nez v7, :cond_6

    .line 248
    .line 249
    instance-of v7, v11, Ljava/lang/Double;

    .line 250
    .line 251
    if-nez v7, :cond_6

    .line 252
    .line 253
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 254
    .line 255
    .line 256
    invoke-static {v11}, LRe/o4;->T(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    if-eqz v6, :cond_5

    .line 261
    .line 262
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 263
    .line 264
    .line 265
    const/16 v7, 0x1b

    .line 266
    .line 267
    const/4 v8, 0x0

    .line 268
    const/4 v6, 0x0

    .line 269
    const/4 v9, 0x0

    .line 270
    const/4 v10, 0x0

    .line 271
    invoke-static/range {v5 .. v10}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 272
    .line 273
    .line 274
    :cond_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    const-string v6, "Invalid default event parameter type. Name, value"

    .line 279
    .line 280
    iget-object v5, v5, LRe/m0;->l:LRe/o0;

    .line 281
    .line 282
    invoke-virtual {v5, v6, v4, v11}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_6
    invoke-static {v4}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-eqz v5, :cond_7

    .line 291
    .line 292
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    const-string v6, "Invalid default event parameter name. Name"

    .line 297
    .line 298
    iget-object v5, v5, LRe/m0;->l:LRe/o0;

    .line 299
    .line 300
    invoke-virtual {v5, v4, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_7
    if-nez v11, :cond_8

    .line 305
    .line 306
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_8
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    iget-object v6, v6, LRe/R0;->g:LRe/j;

    .line 315
    .line 316
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 317
    .line 318
    .line 319
    const/16 v6, 0x1f4

    .line 320
    .line 321
    const-string v7, "param"

    .line 322
    .line 323
    invoke-virtual {v5, v6, v11, v7, v4}, LRe/o4;->P(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Z

    .line 324
    .line 325
    .line 326
    move-result v5

    .line 327
    if-eqz v5, :cond_4

    .line 328
    .line 329
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    invoke-virtual {v5, v2, v4, v11}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    goto :goto_4

    .line 337
    :cond_9
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 338
    .line 339
    .line 340
    iget-object v3, v6, LRe/R0;->g:LRe/j;

    .line 341
    .line 342
    invoke-virtual {v3}, LRe/u1;->e()LRe/o4;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    const v4, 0xc02a560

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3, v4}, LRe/o4;->Z(I)Z

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    if-eqz v3, :cond_a

    .line 354
    .line 355
    const/16 v3, 0x64

    .line 356
    .line 357
    goto :goto_5

    .line 358
    :cond_a
    const/16 v3, 0x19

    .line 359
    .line 360
    :goto_5
    invoke-virtual {v2}, Landroid/os/BaseBundle;->size()I

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    if-gt v4, v3, :cond_b

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :cond_b
    new-instance v4, Ljava/util/TreeSet;

    .line 368
    .line 369
    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 370
    .line 371
    .line 372
    move-result-object v6

    .line 373
    invoke-direct {v4, v6}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v4}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    const/4 v6, 0x0

    .line 381
    :cond_c
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 382
    .line 383
    .line 384
    move-result v7

    .line 385
    if-eqz v7, :cond_d

    .line 386
    .line 387
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v7

    .line 391
    check-cast v7, Ljava/lang/String;

    .line 392
    .line 393
    add-int/lit8 v6, v6, 0x1

    .line 394
    .line 395
    if-le v6, v3, :cond_c

    .line 396
    .line 397
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    goto :goto_6

    .line 401
    :cond_d
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 402
    .line 403
    .line 404
    const/16 v7, 0x1a

    .line 405
    .line 406
    const/4 v8, 0x0

    .line 407
    const/4 v6, 0x0

    .line 408
    const/4 v9, 0x0

    .line 409
    const/4 v10, 0x0

    .line 410
    invoke-static/range {v5 .. v10}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    const-string v4, "Too many default event parameters set. Discarding beyond event parameter limit"

    .line 418
    .line 419
    iget-object v3, v3, LRe/m0;->l:LRe/o0;

    .line 420
    .line 421
    invoke-virtual {v3, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    :goto_7
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    iget-object v3, v3, LRe/x0;->b0:LRe/z0;

    .line 429
    .line 430
    invoke-virtual {v3, v2}, LRe/z0;->b(Landroid/os/Bundle;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 438
    .line 439
    if-eqz v1, :cond_e

    .line 440
    .line 441
    iget-object v1, p0, LRe/R0;->g:LRe/j;

    .line 442
    .line 443
    sget-object v3, LRe/I;->d1:LRe/S;

    .line 444
    .line 445
    invoke-virtual {v1, v0, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    if-eqz v0, :cond_f

    .line 450
    .line 451
    :cond_e
    invoke-virtual {p0}, LRe/R0;->s()LRe/K2;

    .line 452
    .line 453
    .line 454
    move-result-object p0

    .line 455
    invoke-virtual {p0, v2}, LRe/K2;->r(Landroid/os/Bundle;)V

    .line 456
    .line 457
    .line 458
    :cond_f
    return-void

    .line 459
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
