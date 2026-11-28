.class public final Lׅ/jq0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ul0;

.field public final synthetic B:I

.field public final synthetic K:Lׅ/ul0;

.field public final synthetic X:Ljava/lang/String;

.field public final synthetic x:Landroid/os/Bundle;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Landroid/os/Bundle;Landroid/support/v4/os/ResultReceiver;I)V
    .locals 0

    .line 1
    iput p6, p0, Lׅ/jq0;->B:I

    iput-object p1, p0, Lׅ/jq0;->K:Lׅ/ul0;

    iput-object p2, p0, Lׅ/jq0;->A:Lׅ/ul0;

    iput-object p3, p0, Lׅ/jq0;->X:Ljava/lang/String;

    iput-object p4, p0, Lׅ/jq0;->x:Landroid/os/Bundle;

    iput-object p5, p0, Lׅ/jq0;->y:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/jq0;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/jq0;->K:Lׅ/ul0;

    iput-object p2, p0, Lׅ/jq0;->A:Lׅ/ul0;

    iput-object p3, p0, Lׅ/jq0;->X:Ljava/lang/String;

    iput-object p4, p0, Lׅ/jq0;->y:Ljava/lang/Object;

    iput-object p5, p0, Lׅ/jq0;->x:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget v0, p0, Lׅ/jq0;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lׅ/jq0;->x:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v4, p0, Lׅ/jq0;->y:Ljava/lang/Object;

    .line 8
    .line 9
    const-string v5, "MBServiceCompat"

    .line 10
    .line 11
    iget-object v6, p0, Lׅ/jq0;->K:Lׅ/ul0;

    .line 12
    .line 13
    iget-object v7, p0, Lׅ/jq0;->A:Lׅ/ul0;

    .line 14
    .line 15
    iget-object v8, p0, Lׅ/jq0;->X:Ljava/lang/String;

    .line 16
    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object v0, v7, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Landroid/os/Messenger;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v7, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v7, Lׅ/kq0;

    .line 31
    .line 32
    iget-object v7, v7, Lׅ/kq0;->y:Lׅ/h9;

    .line 33
    .line 34
    invoke-virtual {v7, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lׅ/xp0;

    .line 39
    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v1, "addSubscription for callback that isn\'t registered id="

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_0
    iget-object v5, v0, Lׅ/xp0;->X:Ljava/util/HashMap;

    .line 62
    .line 63
    iget-object v6, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v6, Lׅ/kq0;

    .line 66
    .line 67
    check-cast v4, Landroid/os/IBinder;

    .line 68
    .line 69
    invoke-virtual {v5, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    check-cast v7, Ljava/util/List;

    .line 74
    .line 75
    if-nez v7, :cond_1

    .line 76
    .line 77
    new-instance v7, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    :cond_1
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    :cond_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    if-eqz v10, :cond_6

    .line 91
    .line 92
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    check-cast v10, Lׅ/p21;

    .line 97
    .line 98
    iget-object v11, v10, Lׅ/p21;->В:Ljava/lang/Object;

    .line 99
    .line 100
    if-ne v4, v11, :cond_2

    .line 101
    .line 102
    iget-object v10, v10, Lׅ/p21;->B:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v10, Landroid/os/Bundle;

    .line 105
    .line 106
    if-ne v3, v10, :cond_3

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    const-string v11, "android.media.browse.extra.PAGE_SIZE"

    .line 110
    .line 111
    const-string v12, "android.media.browse.extra.PAGE"

    .line 112
    .line 113
    if-nez v3, :cond_4

    .line 114
    .line 115
    invoke-virtual {v10, v12, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 116
    .line 117
    .line 118
    move-result v12

    .line 119
    if-ne v12, v1, :cond_2

    .line 120
    .line 121
    invoke-virtual {v10, v11, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    if-ne v10, v1, :cond_2

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_4
    if-nez v10, :cond_5

    .line 129
    .line 130
    invoke-virtual {v3, v12, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    if-ne v10, v1, :cond_2

    .line 135
    .line 136
    invoke-virtual {v3, v11, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 137
    .line 138
    .line 139
    move-result v10

    .line 140
    if-ne v10, v1, :cond_2

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    invoke-virtual {v3, v12, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 144
    .line 145
    .line 146
    move-result v13

    .line 147
    invoke-virtual {v10, v12, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    if-ne v13, v12, :cond_2

    .line 152
    .line 153
    invoke-virtual {v3, v11, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    invoke-virtual {v10, v11, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    if-ne v12, v10, :cond_2

    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_6
    new-instance v1, Lׅ/p21;

    .line 165
    .line 166
    invoke-direct {v1, v4, v3}, Lׅ/p21;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v7, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v8, v0, v3}, Lׅ/kq0;->A(Ljava/lang/String;Lׅ/xp0;Landroid/os/Bundle;)V

    .line 176
    .line 177
    .line 178
    iput-object v2, v6, Lׅ/kq0;->K:Lׅ/xp0;

    .line 179
    .line 180
    :goto_0
    return-void

    .line 181
    :pswitch_0
    iget-object v0, v7, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v0, Landroid/os/Messenger;

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-object v7, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v7, Lׅ/kq0;

    .line 192
    .line 193
    iget-object v7, v7, Lׅ/kq0;->y:Lׅ/h9;

    .line 194
    .line 195
    invoke-virtual {v7, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, Lׅ/xp0;

    .line 200
    .line 201
    if-nez v0, :cond_7

    .line 202
    .line 203
    new-instance v0, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    const-string v1, "sendCustomAction for callback that isn\'t registered action="

    .line 206
    .line 207
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string v1, ", extras="

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_7
    iget-object v3, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v3, Lׅ/kq0;

    .line 232
    .line 233
    check-cast v4, Landroid/support/v4/os/ResultReceiver;

    .line 234
    .line 235
    iput-object v0, v3, Lׅ/kq0;->K:Lׅ/xp0;

    .line 236
    .line 237
    invoke-virtual {v4, v1, v2}, Landroid/support/v4/os/ResultReceiver;->B(ILandroid/os/Bundle;)V

    .line 238
    .line 239
    .line 240
    iput-object v2, v3, Lׅ/kq0;->K:Lׅ/xp0;

    .line 241
    .line 242
    :goto_1
    return-void

    .line 243
    :pswitch_1
    iget-object v0, v7, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v0, Landroid/os/Messenger;

    .line 246
    .line 247
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    iget-object v1, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v1, Lׅ/kq0;

    .line 254
    .line 255
    iget-object v1, v1, Lׅ/kq0;->y:Lׅ/h9;

    .line 256
    .line 257
    invoke-virtual {v1, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, Lׅ/xp0;

    .line 262
    .line 263
    if-nez v0, :cond_8

    .line 264
    .line 265
    new-instance v0, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    const-string v1, "search for callback that isn\'t registered query="

    .line 268
    .line 269
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-static {v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    goto/16 :goto_6

    .line 283
    .line 284
    :cond_8
    iget-object v1, v6, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v1, Lׅ/kq0;

    .line 287
    .line 288
    check-cast v4, Landroid/support/v4/os/ResultReceiver;

    .line 289
    .line 290
    new-instance v5, Lׅ/yp0;

    .line 291
    .line 292
    const/4 v6, 0x2

    .line 293
    invoke-direct {v5, v8, v6, v4}, Lׅ/yp0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    iput-object v0, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 297
    .line 298
    move-object v0, v1

    .line 299
    check-cast v0, Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 300
    .line 301
    :try_start_0
    iget-object v4, v0, Lׅ/kq0;->B:Lׅ/p01;

    .line 302
    .line 303
    invoke-virtual {v4}, Lׅ/p01;->Н()Lׅ/ms0;

    .line 304
    .line 305
    .line 306
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 307
    goto :goto_2

    .line 308
    :catchall_0
    move-exception v4

    .line 309
    const-string v7, "BrowserService"

    .line 310
    .line 311
    const-string v9, ""

    .line 312
    .line 313
    invoke-static {v7, v9, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 314
    .line 315
    .line 316
    move-object v4, v2

    .line 317
    :goto_2
    sget v7, Lcom/maxmpz/audioplayer/data/external/BrowserService;->e:I

    .line 318
    .line 319
    const/4 v7, 0x1

    .line 320
    if-eqz v4, :cond_a

    .line 321
    .line 322
    iget-object v4, v4, Lׅ/ms0;->В:Lׅ/os0;

    .line 323
    .line 324
    iget-object v4, v4, Lׅ/os0;->В:Ljava/lang/String;

    .line 325
    .line 326
    if-eqz v4, :cond_a

    .line 327
    .line 328
    const-string v9, "gearhead"

    .line 329
    .line 330
    invoke-virtual {v4, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    if-eqz v9, :cond_9

    .line 335
    .line 336
    goto :goto_3

    .line 337
    :cond_9
    const-string v6, "googlequicksearch"

    .line 338
    .line 339
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    if-eqz v4, :cond_a

    .line 344
    .line 345
    const/4 v6, 0x3

    .line 346
    goto :goto_3

    .line 347
    :cond_a
    const/4 v6, 0x1

    .line 348
    :goto_3
    iget-object v4, v0, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 349
    .line 350
    if-eqz v3, :cond_b

    .line 351
    .line 352
    invoke-virtual {v3}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 353
    .line 354
    .line 355
    move-result v7

    .line 356
    if-nez v7, :cond_b

    .line 357
    .line 358
    const-string v7, "query"

    .line 359
    .line 360
    invoke-virtual {v3, v7}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 361
    .line 362
    .line 363
    move-result v7

    .line 364
    if-eqz v7, :cond_b

    .line 365
    .line 366
    goto :goto_4

    .line 367
    :cond_b
    move-object v3, v8

    .line 368
    :goto_4
    invoke-static {v0, v4, v3}, Lׅ/pl2;->X(Landroid/content/Context;Lׅ/bf1;Ljava/lang/Object;)Lׅ/ye1;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    if-nez v3, :cond_c

    .line 373
    .line 374
    new-instance v0, Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v5, v0}, Lׅ/fq0;->A(Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    goto :goto_5

    .line 383
    :cond_c
    invoke-virtual {v5}, Lׅ/fq0;->В()V

    .line 384
    .line 385
    .line 386
    new-instance v4, Lׅ/yh;

    .line 387
    .line 388
    invoke-direct {v4, v0, v3, v6, v5}, Lׅ/yh;-><init>(Lcom/maxmpz/audioplayer/data/external/BrowserService;Lׅ/ye1;ILׅ/yp0;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 392
    .line 393
    .line 394
    :goto_5
    iput-object v2, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 395
    .line 396
    invoke-virtual {v5}, Lׅ/fq0;->B()Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-eqz v0, :cond_d

    .line 401
    .line 402
    :goto_6
    return-void

    .line 403
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 404
    .line 405
    const-string v1, "onSearch must call detach() or sendResult() before returning for query="

    .line 406
    .line 407
    invoke-static {v1, v8}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    throw v0

    .line 415
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
