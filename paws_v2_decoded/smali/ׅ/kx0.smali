.class public final Lׅ/kx0;
.super Lׅ/gx0;
.source "_"


# instance fields
.field public j:Landroid/app/Notification$Builder;

.field public k:Landroid/widget/RemoteViews;

.field public l:Landroid/widget/RemoteViews;


# virtual methods
.method public final H(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x()Landroid/app/Notification;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final К(Lׅ/m22;ZZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 6
    .line 7
    const v3, 0x7f020165

    .line 8
    .line 9
    .line 10
    iget-object v4, v0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 11
    .line 12
    const/4 v5, 0x1

    .line 13
    const/4 v6, 0x0

    .line 14
    if-nez v2, :cond_4

    .line 15
    .line 16
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v7, 0x1a

    .line 19
    .line 20
    if-lt v2, v7, :cond_0

    .line 21
    .line 22
    new-instance v7, Landroid/app/Notification$Builder;

    .line 23
    .line 24
    iget-object v7, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 25
    .line 26
    invoke-static {v7}, Lׅ/fx0;->B(Lcom/maxmpz/audioplayer/player/PlayerService;)Landroid/app/Notification$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v7, Landroid/app/Notification$Builder;

    .line 32
    .line 33
    iget-object v8, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 34
    .line 35
    invoke-direct {v7, v8}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iput-object v7, v0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 39
    .line 40
    sget-object v8, Lׅ/p20;->d1:Lׅ/mt1;

    .line 41
    .line 42
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 43
    .line 44
    const/high16 v9, 0x2000000

    .line 45
    .line 46
    const/16 v10, 0x1f

    .line 47
    .line 48
    const/high16 v11, 0x8000000

    .line 49
    .line 50
    const/high16 v12, 0x24000000

    .line 51
    .line 52
    const-class v13, Lcom/maxmpz/audioplayer/MainActivity;

    .line 53
    .line 54
    if-eqz v8, :cond_2

    .line 55
    .line 56
    iget-object v8, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 57
    .line 58
    new-instance v14, Landroid/content/Intent;

    .line 59
    .line 60
    iget-object v15, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 61
    .line 62
    invoke-direct {v14, v15, v13}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v14, v12}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    move-result-object v12

    .line 69
    const-string v13, "com.maxmpz.audioplayer.ACTION_SHOW_CURRENT"

    .line 70
    .line 71
    invoke-virtual {v12, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    if-lt v2, v10, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/4 v9, 0x0

    .line 79
    :goto_1
    or-int v2, v9, v11

    .line 80
    .line 81
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-static {v8, v6, v12, v2, v9}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    goto :goto_3

    .line 90
    :cond_2
    iget-object v8, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 91
    .line 92
    new-instance v14, Landroid/content/Intent;

    .line 93
    .line 94
    iget-object v15, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 95
    .line 96
    invoke-direct {v14, v15, v13}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v14, v12}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    if-lt v2, v10, :cond_3

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    const/4 v9, 0x0

    .line 107
    :goto_2
    or-int v2, v9, v11

    .line 108
    .line 109
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    invoke-static {v8, v6, v12, v2, v9}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    :goto_3
    invoke-virtual {v7, v5}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {v8, v6}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    const-string v9, "transport"

    .line 126
    .line 127
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v8, v5}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    sget-object v9, Lׅ/p20;->f1:Lׅ/pt1;

    .line 136
    .line 137
    iget v9, v9, Lׅ/zf0;->А:I

    .line 138
    .line 139
    invoke-virtual {v8, v9}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    invoke-virtual {v8, v2}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    new-instance v8, Landroid/app/Notification$DecoratedCustomViewStyle;

    .line 148
    .line 149
    invoke-direct {v8}, Landroid/app/Notification$DecoratedCustomViewStyle;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v7, v3}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 156
    .line 157
    .line 158
    iput-object v7, v0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 159
    .line 160
    move-object v2, v7

    .line 161
    :cond_4
    new-instance v7, Landroid/widget/RemoteViews;

    .line 162
    .line 163
    const v8, 0x7f04016f

    .line 164
    .line 165
    .line 166
    iget-object v9, v0, Lׅ/gx0;->A:Ljava/lang/String;

    .line 167
    .line 168
    invoke-direct {v7, v9, v8}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    iput-object v7, v0, Lׅ/kx0;->k:Landroid/widget/RemoteViews;

    .line 172
    .line 173
    new-instance v7, Landroid/widget/RemoteViews;

    .line 174
    .line 175
    const v8, 0x7f040170

    .line 176
    .line 177
    .line 178
    invoke-direct {v7, v9, v8}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    iput-object v7, v0, Lׅ/kx0;->l:Landroid/widget/RemoteViews;

    .line 182
    .line 183
    iget-object v7, v0, Lׅ/kx0;->k:Landroid/widget/RemoteViews;

    .line 184
    .line 185
    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setCustomContentView(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 186
    .line 187
    .line 188
    sget-boolean v7, Lׅ/p31;->y:Z

    .line 189
    .line 190
    if-nez v7, :cond_5

    .line 191
    .line 192
    iget-object v7, v0, Lׅ/kx0;->l:Landroid/widget/RemoteViews;

    .line 193
    .line 194
    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setCustomBigContentView(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 195
    .line 196
    .line 197
    :cond_5
    iget-object v2, v0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 198
    .line 199
    const/4 v7, 0x0

    .line 200
    if-nez v2, :cond_6

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_6
    if-eqz p2, :cond_7

    .line 204
    .line 205
    const v3, 0x7f020166

    .line 206
    .line 207
    .line 208
    :cond_7
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 209
    .line 210
    .line 211
    iget-object v3, v0, Lׅ/kx0;->k:Landroid/widget/RemoteViews;

    .line 212
    .line 213
    const v8, 0x7f020167

    .line 214
    .line 215
    .line 216
    const v9, 0x7f020168

    .line 217
    .line 218
    .line 219
    const v10, 0x7f0d0301

    .line 220
    .line 221
    .line 222
    if-eqz v3, :cond_9

    .line 223
    .line 224
    if-eqz p2, :cond_8

    .line 225
    .line 226
    const v11, 0x7f020168

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_8
    const v11, 0x7f020167

    .line 231
    .line 232
    .line 233
    :goto_4
    invoke-virtual {v3, v10, v11}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 234
    .line 235
    .line 236
    :cond_9
    iget-object v3, v0, Lׅ/kx0;->l:Landroid/widget/RemoteViews;

    .line 237
    .line 238
    if-eqz v3, :cond_b

    .line 239
    .line 240
    if-eqz p2, :cond_a

    .line 241
    .line 242
    const v8, 0x7f020168

    .line 243
    .line 244
    .line 245
    :cond_a
    invoke-virtual {v3, v10, v8}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 246
    .line 247
    .line 248
    :cond_b
    if-eqz p2, :cond_c

    .line 249
    .line 250
    invoke-virtual {v0}, Lׅ/gx0;->y()Landroid/app/PendingIntent;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2, v6}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 258
    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_c
    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v5}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 265
    .line 266
    .line 267
    :goto_5
    invoke-static {}, Lׅ/pl2;->с()Z

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    iget-object v3, v0, Lׅ/kx0;->k:Landroid/widget/RemoteViews;

    .line 272
    .line 273
    if-nez v3, :cond_d

    .line 274
    .line 275
    goto/16 :goto_7

    .line 276
    .line 277
    :cond_d
    iget-object v8, v0, Lׅ/kx0;->l:Landroid/widget/RemoteViews;

    .line 278
    .line 279
    if-nez v8, :cond_e

    .line 280
    .line 281
    goto/16 :goto_7

    .line 282
    .line 283
    :cond_e
    invoke-virtual {v0, v3, v2}, Lׅ/kx0;->С(Landroid/widget/RemoteViews;Z)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0, v8, v2}, Lׅ/kx0;->С(Landroid/widget/RemoteViews;Z)V

    .line 287
    .line 288
    .line 289
    iget-object v4, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 290
    .line 291
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    sget-object v9, Lׅ/a20;->a:Lׅ/mt1;

    .line 296
    .line 297
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 298
    .line 299
    iget-object v10, v0, Lׅ/gx0;->d:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v1, v10, v9}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v9

    .line 305
    sget-object v10, Lׅ/a20;->о:Lׅ/mt1;

    .line 306
    .line 307
    iget-boolean v10, v10, Lׅ/hh;->А:Z

    .line 308
    .line 309
    iget-object v11, v0, Lׅ/gx0;->a:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v1, v11, v10}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    iget-object v11, v0, Lׅ/gx0;->b:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v1, v11, v6}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v11

    .line 321
    iget-object v12, v0, Lׅ/gx0;->H:Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    iget-wide v13, v1, Lׅ/m22;->Х:J

    .line 330
    .line 331
    const-wide/16 v15, 0x3e8

    .line 332
    .line 333
    cmp-long v17, v13, v15

    .line 334
    .line 335
    if-nez v17, :cond_f

    .line 336
    .line 337
    sget-object v13, Lׅ/a20;->b:Lׅ/mt1;

    .line 338
    .line 339
    iget-boolean v13, v13, Lׅ/hh;->А:Z

    .line 340
    .line 341
    if-nez v13, :cond_10

    .line 342
    .line 343
    :cond_f
    const-string v13, " - "

    .line 344
    .line 345
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    :cond_10
    if-eqz v2, :cond_11

    .line 352
    .line 353
    const v2, 0x7f0a0275

    .line 354
    .line 355
    .line 356
    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    const v13, 0x7f0a0276

    .line 361
    .line 362
    .line 363
    invoke-virtual {v4, v13}, Landroid/content/res/Resources;->getColor(I)I

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    goto :goto_6

    .line 368
    :cond_11
    const v2, 0x7f0a0279

    .line 369
    .line 370
    .line 371
    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    const v13, 0x7f0a027a

    .line 376
    .line 377
    .line 378
    invoke-virtual {v4, v13}, Landroid/content/res/Resources;->getColor(I)I

    .line 379
    .line 380
    .line 381
    move-result v4

    .line 382
    :goto_6
    iget v13, v1, Lׅ/m22;->y:I

    .line 383
    .line 384
    iget v14, v1, Lׅ/m22;->x:I

    .line 385
    .line 386
    if-ltz v13, :cond_12

    .line 387
    .line 388
    if-lez v14, :cond_12

    .line 389
    .line 390
    add-int/2addr v13, v5

    .line 391
    new-instance v5, Ljava/lang/StringBuilder;

    .line 392
    .line 393
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    const-string v7, "/"

    .line 400
    .line 401
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v7

    .line 411
    :cond_12
    const v5, 0x1020016

    .line 412
    .line 413
    .line 414
    invoke-virtual {v3, v5, v9}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 415
    .line 416
    .line 417
    const v13, 0x7f0d001e

    .line 418
    .line 419
    .line 420
    invoke-virtual {v3, v13, v12}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v3, v5, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v3, v13, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 427
    .line 428
    .line 429
    const v12, 0x7f0d0512

    .line 430
    .line 431
    .line 432
    const/16 v14, 0x8

    .line 433
    .line 434
    invoke-virtual {v3, v12, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v8, v5, v9}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v8, v13, v10}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 441
    .line 442
    .line 443
    const v3, 0x7f0d02f5

    .line 444
    .line 445
    .line 446
    invoke-virtual {v8, v3, v11}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v8, v5, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v8, v13, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v8, v3, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v8, v12, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 459
    .line 460
    .line 461
    iget-object v2, v0, Lׅ/kx0;->j:Landroid/app/Notification$Builder;

    .line 462
    .line 463
    if-eqz v2, :cond_13

    .line 464
    .line 465
    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 466
    .line 467
    .line 468
    :cond_13
    :goto_7
    if-nez p3, :cond_14

    .line 469
    .line 470
    invoke-virtual {v0, v1, v6}, Lׅ/gx0;->Н(Lׅ/m22;Z)V

    .line 471
    .line 472
    .line 473
    :cond_14
    return-void
.end method

.method public final С(Landroid/widget/RemoteViews;Z)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v3}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 14
    .line 15
    new-instance v5, Landroid/content/Intent;

    .line 16
    .line 17
    const-string v6, "com.maxmpz.audioplayer.API_COMMAND"

    .line 18
    .line 19
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v7, "application/x.command+next"

    .line 23
    .line 24
    invoke-virtual {v5, v7}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const-string v7, "cmd"

    .line 29
    .line 30
    const/4 v8, 0x4

    .line 31
    invoke-virtual {v5, v7, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const-string v9, "fromNotification"

    .line 40
    .line 41
    const/4 v10, 0x1

    .line 42
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    const-string v11, "src"

    .line 47
    .line 48
    const-string v12, "NotificationHelperViaCustomBuilder"

    .line 49
    .line 50
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    const/16 v14, 0x1f

    .line 57
    .line 58
    if-lt v13, v14, :cond_0

    .line 59
    .line 60
    const/high16 v15, 0x2000000

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const/4 v15, 0x0

    .line 64
    :goto_0
    invoke-static {v4, v10, v5, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    const v15, 0x7f0d0302

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v15, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 72
    .line 73
    .line 74
    new-instance v5, Landroid/content/Intent;

    .line 75
    .line 76
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v15, "application/x.command+previous"

    .line 80
    .line 81
    invoke-virtual {v5, v15}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    const/4 v15, 0x5

    .line 86
    invoke-virtual {v5, v7, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-lt v13, v14, :cond_1

    .line 103
    .line 104
    const/high16 v15, 0x2000000

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    const/4 v15, 0x0

    .line 108
    :goto_1
    const/4 v8, 0x2

    .line 109
    invoke-static {v4, v8, v5, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    const v8, 0x7f0d0300

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v8, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 117
    .line 118
    .line 119
    new-instance v5, Landroid/content/Intent;

    .line 120
    .line 121
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const-string v15, "application/x.command+toggle_play_pause"

    .line 125
    .line 126
    invoke-virtual {v5, v15}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v5, v7, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v15, "keepService"

    .line 135
    .line 136
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    if-lt v13, v14, :cond_2

    .line 153
    .line 154
    const/high16 v15, 0x2000000

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_2
    const/4 v15, 0x0

    .line 158
    :goto_2
    const/4 v8, 0x3

    .line 159
    invoke-static {v4, v8, v5, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    const v8, 0x7f0d0301

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v8, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 167
    .line 168
    .line 169
    new-instance v5, Landroid/content/Intent;

    .line 170
    .line 171
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v6, "application/x.command+toggle_stop"

    .line 175
    .line 176
    invoke-virtual {v5, v6}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    const/16 v6, 0x64

    .line 181
    .line 182
    invoke-virtual {v5, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v3, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v3, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    if-lt v13, v14, :cond_3

    .line 199
    .line 200
    const/high16 v14, 0x2000000

    .line 201
    .line 202
    :goto_3
    const/4 v5, 0x4

    .line 203
    goto :goto_4

    .line 204
    :cond_3
    const/4 v14, 0x0

    .line 205
    goto :goto_3

    .line 206
    :goto_4
    invoke-static {v4, v5, v3, v14}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    const v4, 0x7f0d0303

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v4, v3}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 214
    .line 215
    .line 216
    if-eqz p2, :cond_4

    .line 217
    .line 218
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 219
    .line 220
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    const v3, 0x7f0a0275

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    const-string v3, "setColorFilter"

    .line 232
    .line 233
    const v5, 0x7f0d0302

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v5, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 237
    .line 238
    .line 239
    const v5, 0x7f0d0300

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v5, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v8, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v4, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 249
    .line 250
    .line 251
    :cond_4
    return-void
.end method

.method public final о(Lׅ/ah;Z)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lׅ/ah;->Х()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/ah;->A()Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, v1

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    move-object v0, v1

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    :try_start_0
    iget v0, p0, Lׅ/gx0;->X:I

    .line 19
    .line 20
    invoke-virtual {p0, p1, v0}, Lׅ/gx0;->Р(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 28
    :try_start_1
    iget v2, p0, Lׅ/gx0;->x:I

    .line 29
    .line 30
    invoke-virtual {p0, p1, v2}, Lׅ/gx0;->Р(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 35
    .line 36
    .line 37
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    goto :goto_2

    .line 39
    :catch_0
    move-exception v2

    .line 40
    goto :goto_1

    .line 41
    :catch_1
    move-exception v2

    .line 42
    move-object v0, v1

    .line 43
    :goto_1
    const-string v3, "NotificationHelperViaCustomBuilder"

    .line 44
    .line 45
    const-string v4, ""

    .line 46
    .line 47
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    :goto_2
    const/4 v2, 0x0

    .line 51
    iput v2, p0, Lׅ/gx0;->y:I

    .line 52
    .line 53
    iget-object v2, p0, Lׅ/kx0;->k:Landroid/widget/RemoteViews;

    .line 54
    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_2
    iget-object v3, p0, Lׅ/kx0;->l:Landroid/widget/RemoteViews;

    .line 59
    .line 60
    if-nez v3, :cond_3

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const v4, 0x7f0d02fe

    .line 64
    .line 65
    .line 66
    const v5, 0x7f0d0262

    .line 67
    .line 68
    .line 69
    if-eqz p1, :cond_7

    .line 70
    .line 71
    if-eqz p2, :cond_5

    .line 72
    .line 73
    invoke-virtual {v3, v5, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 74
    .line 75
    .line 76
    iget p1, p0, Lׅ/gx0;->y:I

    .line 77
    .line 78
    const p2, 0x7f0d02fd

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, p2, p1}, Landroid/widget/RemoteViews;->setDisplayedChild(II)V

    .line 82
    .line 83
    .line 84
    iget p1, p0, Lׅ/gx0;->y:I

    .line 85
    .line 86
    if-nez p1, :cond_4

    .line 87
    .line 88
    const v4, 0x7f0d0262

    .line 89
    .line 90
    .line 91
    :cond_4
    invoke-virtual {v2, v4, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 92
    .line 93
    .line 94
    iget p1, p0, Lׅ/gx0;->y:I

    .line 95
    .line 96
    invoke-virtual {v2, p2, p1}, Landroid/widget/RemoteViews;->setDisplayedChild(II)V

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    invoke-virtual {v3, v5, v1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 101
    .line 102
    .line 103
    iget p1, p0, Lׅ/gx0;->y:I

    .line 104
    .line 105
    if-nez p1, :cond_6

    .line 106
    .line 107
    const v4, 0x7f0d0262

    .line 108
    .line 109
    .line 110
    :cond_6
    invoke-virtual {v2, v4, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_7
    const p1, 0x7f0200e2

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3, v5, p1}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 118
    .line 119
    .line 120
    iget p2, p0, Lׅ/gx0;->y:I

    .line 121
    .line 122
    if-nez p2, :cond_8

    .line 123
    .line 124
    const v4, 0x7f0d0262

    .line 125
    .line 126
    .line 127
    :cond_8
    invoke-virtual {v2, v4, p1}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 128
    .line 129
    .line 130
    :goto_3
    return-void
.end method

.method public final р(Z)V
    .locals 0

    .line 1
    return-void
.end method
