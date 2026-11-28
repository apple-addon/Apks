.class public final Lk2/p;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/p$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/app/Notification$Builder;

.field public final b:Lk2/m;

.field public final c:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lk2/m;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v0, Lk2/p;->c:Landroid/os/Bundle;

    .line 19
    .line 20
    iput-object v1, v0, Lk2/p;->b:Lk2/m;

    .line 21
    .line 22
    iget-object v2, v1, Lk2/m;->a:Landroid/content/Context;

    .line 23
    .line 24
    iget-object v3, v1, Lk2/m;->t:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v4, Landroid/app/Notification$Builder;

    .line 27
    .line 28
    invoke-direct {v4, v2, v3}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v4, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 32
    .line 33
    iget-object v2, v1, Lk2/m;->w:Landroid/app/Notification;

    .line 34
    .line 35
    iget-wide v5, v2, Landroid/app/Notification;->when:J

    .line 36
    .line 37
    invoke-virtual {v4, v5, v6}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget v5, v2, Landroid/app/Notification;->icon:I

    .line 42
    .line 43
    iget v6, v2, Landroid/app/Notification;->iconLevel:I

    .line 44
    .line 45
    invoke-virtual {v3, v5, v6}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-object v5, v2, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 50
    .line 51
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget-object v5, v2, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-virtual {v3, v5, v6}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v5, v2, Landroid/app/Notification;->vibrate:[J

    .line 63
    .line 64
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iget v5, v2, Landroid/app/Notification;->ledARGB:I

    .line 69
    .line 70
    iget v7, v2, Landroid/app/Notification;->ledOnMS:I

    .line 71
    .line 72
    iget v8, v2, Landroid/app/Notification;->ledOffMS:I

    .line 73
    .line 74
    invoke-virtual {v3, v5, v7, v8}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget v5, v2, Landroid/app/Notification;->flags:I

    .line 79
    .line 80
    const/4 v7, 0x2

    .line 81
    and-int/2addr v5, v7

    .line 82
    const/4 v8, 0x0

    .line 83
    const/4 v9, 0x1

    .line 84
    if-eqz v5, :cond_0

    .line 85
    .line 86
    move v5, v9

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move v5, v8

    .line 89
    :goto_0
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iget v5, v2, Landroid/app/Notification;->flags:I

    .line 94
    .line 95
    and-int/lit8 v5, v5, 0x8

    .line 96
    .line 97
    if-eqz v5, :cond_1

    .line 98
    .line 99
    move v5, v9

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    move v5, v8

    .line 102
    :goto_1
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    iget v5, v2, Landroid/app/Notification;->flags:I

    .line 107
    .line 108
    and-int/lit8 v5, v5, 0x10

    .line 109
    .line 110
    if-eqz v5, :cond_2

    .line 111
    .line 112
    move v5, v9

    .line 113
    goto :goto_2

    .line 114
    :cond_2
    move v5, v8

    .line 115
    :goto_2
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    iget v5, v2, Landroid/app/Notification;->defaults:I

    .line 120
    .line 121
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v5, v1, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 126
    .line 127
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    iget-object v5, v1, Lk2/m;->f:Ljava/lang/CharSequence;

    .line 132
    .line 133
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    iget-object v5, v1, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 142
    .line 143
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    iget-object v5, v2, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 148
    .line 149
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget v5, v2, Landroid/app/Notification;->flags:I

    .line 154
    .line 155
    and-int/lit16 v5, v5, 0x80

    .line 156
    .line 157
    if-eqz v5, :cond_3

    .line 158
    .line 159
    move v5, v9

    .line 160
    goto :goto_3

    .line 161
    :cond_3
    move v5, v8

    .line 162
    :goto_3
    invoke-virtual {v3, v6, v5}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    iget v5, v1, Lk2/m;->i:I

    .line 167
    .line 168
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v3, v8, v8, v8}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 173
    .line 174
    .line 175
    iget-object v3, v1, Lk2/m;->h:Landroidx/core/graphics/drawable/IconCompat;

    .line 176
    .line 177
    if-nez v3, :cond_4

    .line 178
    .line 179
    move-object v3, v6

    .line 180
    goto :goto_4

    .line 181
    :cond_4
    invoke-virtual {v3}, Landroidx/core/graphics/drawable/IconCompat;->i()Landroid/graphics/drawable/Icon;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    :goto_4
    invoke-virtual {v4, v3}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    iget-boolean v4, v1, Lk2/m;->l:Z

    .line 193
    .line 194
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    iget v4, v1, Lk2/m;->j:I

    .line 199
    .line 200
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 201
    .line 202
    .line 203
    iget-object v3, v1, Lk2/m;->m:Lk2/o;

    .line 204
    .line 205
    instance-of v4, v3, Lk2/n;

    .line 206
    .line 207
    if-eqz v4, :cond_8

    .line 208
    .line 209
    check-cast v3, Lk2/n;

    .line 210
    .line 211
    iget-object v4, v3, Lk2/o;->a:Lk2/m;

    .line 212
    .line 213
    iget-object v4, v4, Lk2/m;->a:Landroid/content/Context;

    .line 214
    .line 215
    const v5, 0x7f060061

    .line 216
    .line 217
    .line 218
    invoke-virtual {v4, v5}, Landroid/content/Context;->getColor(I)I

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    new-instance v5, Landroid/text/SpannableStringBuilder;

    .line 223
    .line 224
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    iget-object v10, v3, Lk2/o;->a:Lk2/m;

    .line 228
    .line 229
    iget-object v10, v10, Lk2/m;->a:Landroid/content/Context;

    .line 230
    .line 231
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    const v11, 0x7f140291

    .line 236
    .line 237
    .line 238
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v10

    .line 242
    invoke-virtual {v5, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 243
    .line 244
    .line 245
    new-instance v10, Landroid/text/style/ForegroundColorSpan;

    .line 246
    .line 247
    invoke-direct {v10, v4}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    const/16 v11, 0x12

    .line 255
    .line 256
    invoke-virtual {v5, v10, v8, v4, v11}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 257
    .line 258
    .line 259
    new-instance v4, Lk2/j$a;

    .line 260
    .line 261
    iget-object v10, v3, Lk2/o;->a:Lk2/m;

    .line 262
    .line 263
    iget-object v10, v10, Lk2/m;->a:Landroid/content/Context;

    .line 264
    .line 265
    const v11, 0x7f0804eb

    .line 266
    .line 267
    .line 268
    invoke-static {v10, v11}, Landroidx/core/graphics/drawable/IconCompat;->b(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    new-instance v11, Landroid/os/Bundle;

    .line 273
    .line 274
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 275
    .line 276
    .line 277
    invoke-direct {v4, v10, v5, v6, v11}, Lk2/j$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4}, Lk2/j$a;->a()Lk2/j;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    iget-object v5, v4, Lk2/j;->a:Landroid/os/Bundle;

    .line 285
    .line 286
    const-string v10, "key_action_priority"

    .line 287
    .line 288
    invoke-virtual {v5, v10, v9}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 289
    .line 290
    .line 291
    new-instance v5, Ljava/util/ArrayList;

    .line 292
    .line 293
    const/4 v11, 0x3

    .line 294
    invoke-direct {v5, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    iget-object v3, v3, Lk2/o;->a:Lk2/m;

    .line 301
    .line 302
    iget-object v3, v3, Lk2/m;->b:Ljava/util/ArrayList;

    .line 303
    .line 304
    if-eqz v3, :cond_7

    .line 305
    .line 306
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    :cond_5
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_7

    .line 315
    .line 316
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    check-cast v4, Lk2/j;

    .line 321
    .line 322
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    .line 324
    .line 325
    iget-object v11, v4, Lk2/j;->a:Landroid/os/Bundle;

    .line 326
    .line 327
    invoke-virtual {v11, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 328
    .line 329
    .line 330
    move-result v11

    .line 331
    if-eqz v11, :cond_6

    .line 332
    .line 333
    goto :goto_5

    .line 334
    :cond_6
    if-le v7, v9, :cond_5

    .line 335
    .line 336
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    add-int/lit8 v7, v7, -0x1

    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_7
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    if-eqz v4, :cond_9

    .line 351
    .line 352
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    check-cast v4, Lk2/j;

    .line 357
    .line 358
    invoke-virtual {v0, v4}, Lk2/p;->a(Lk2/j;)V

    .line 359
    .line 360
    .line 361
    goto :goto_6

    .line 362
    :cond_8
    iget-object v3, v1, Lk2/m;->b:Ljava/util/ArrayList;

    .line 363
    .line 364
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 369
    .line 370
    .line 371
    move-result v4

    .line 372
    if-eqz v4, :cond_9

    .line 373
    .line 374
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    check-cast v4, Lk2/j;

    .line 379
    .line 380
    invoke-virtual {v0, v4}, Lk2/p;->a(Lk2/j;)V

    .line 381
    .line 382
    .line 383
    goto :goto_7

    .line 384
    :cond_9
    iget-object v3, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 385
    .line 386
    if-eqz v3, :cond_a

    .line 387
    .line 388
    iget-object v4, v0, Lk2/p;->c:Landroid/os/Bundle;

    .line 389
    .line 390
    invoke-virtual {v4, v3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 391
    .line 392
    .line 393
    :cond_a
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 394
    .line 395
    iget-boolean v4, v1, Lk2/m;->k:Z

    .line 396
    .line 397
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 398
    .line 399
    .line 400
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 401
    .line 402
    iget-boolean v4, v1, Lk2/m;->p:Z

    .line 403
    .line 404
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 405
    .line 406
    .line 407
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 408
    .line 409
    iget-object v4, v1, Lk2/m;->n:Ljava/lang/String;

    .line 410
    .line 411
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 412
    .line 413
    .line 414
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 415
    .line 416
    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 417
    .line 418
    .line 419
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 420
    .line 421
    iget-boolean v4, v1, Lk2/m;->o:Z

    .line 422
    .line 423
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    .line 424
    .line 425
    .line 426
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 427
    .line 428
    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 429
    .line 430
    .line 431
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 432
    .line 433
    iget v4, v1, Lk2/m;->r:I

    .line 434
    .line 435
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 436
    .line 437
    .line 438
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 439
    .line 440
    iget v4, v1, Lk2/m;->s:I

    .line 441
    .line 442
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 443
    .line 444
    .line 445
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 446
    .line 447
    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 448
    .line 449
    .line 450
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 451
    .line 452
    iget-object v4, v2, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 453
    .line 454
    iget-object v2, v2, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 455
    .line 456
    invoke-virtual {v3, v4, v2}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    .line 457
    .line 458
    .line 459
    iget-object v2, v1, Lk2/m;->x:Ljava/util/ArrayList;

    .line 460
    .line 461
    if-eqz v2, :cond_b

    .line 462
    .line 463
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 464
    .line 465
    .line 466
    move-result v3

    .line 467
    if-nez v3, :cond_b

    .line 468
    .line 469
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 474
    .line 475
    .line 476
    move-result v3

    .line 477
    if-eqz v3, :cond_b

    .line 478
    .line 479
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v3

    .line 483
    check-cast v3, Ljava/lang/String;

    .line 484
    .line 485
    iget-object v4, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 486
    .line 487
    invoke-virtual {v4, v3}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 488
    .line 489
    .line 490
    goto :goto_8

    .line 491
    :cond_b
    iget-object v2, v1, Lk2/m;->d:Ljava/util/ArrayList;

    .line 492
    .line 493
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 494
    .line 495
    .line 496
    move-result v3

    .line 497
    if-lez v3, :cond_15

    .line 498
    .line 499
    iget-object v3, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 500
    .line 501
    if-nez v3, :cond_c

    .line 502
    .line 503
    new-instance v3, Landroid/os/Bundle;

    .line 504
    .line 505
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 506
    .line 507
    .line 508
    iput-object v3, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 509
    .line 510
    :cond_c
    iget-object v3, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 511
    .line 512
    const-string v4, "android.car.EXTENSIONS"

    .line 513
    .line 514
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    if-nez v3, :cond_d

    .line 519
    .line 520
    new-instance v3, Landroid/os/Bundle;

    .line 521
    .line 522
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 523
    .line 524
    .line 525
    :cond_d
    new-instance v5, Landroid/os/Bundle;

    .line 526
    .line 527
    invoke-direct {v5, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 528
    .line 529
    .line 530
    new-instance v7, Landroid/os/Bundle;

    .line 531
    .line 532
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 533
    .line 534
    .line 535
    move v9, v8

    .line 536
    :goto_9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 537
    .line 538
    .line 539
    move-result v10

    .line 540
    if-ge v9, v10, :cond_13

    .line 541
    .line 542
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v10

    .line 546
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v11

    .line 550
    check-cast v11, Lk2/j;

    .line 551
    .line 552
    new-instance v12, Landroid/os/Bundle;

    .line 553
    .line 554
    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 555
    .line 556
    .line 557
    iget-object v13, v11, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 558
    .line 559
    if-nez v13, :cond_e

    .line 560
    .line 561
    iget v13, v11, Lk2/j;->f:I

    .line 562
    .line 563
    if-eqz v13, :cond_e

    .line 564
    .line 565
    const-string v14, ""

    .line 566
    .line 567
    invoke-static {v6, v14, v13}, Landroidx/core/graphics/drawable/IconCompat;->c(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 568
    .line 569
    .line 570
    move-result-object v13

    .line 571
    iput-object v13, v11, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 572
    .line 573
    :cond_e
    iget-object v13, v11, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 574
    .line 575
    if-eqz v13, :cond_f

    .line 576
    .line 577
    invoke-virtual {v13}, Landroidx/core/graphics/drawable/IconCompat;->d()I

    .line 578
    .line 579
    .line 580
    move-result v13

    .line 581
    goto :goto_a

    .line 582
    :cond_f
    move v13, v8

    .line 583
    :goto_a
    const-string v14, "icon"

    .line 584
    .line 585
    invoke-virtual {v12, v14, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 586
    .line 587
    .line 588
    const-string v13, "title"

    .line 589
    .line 590
    iget-object v14, v11, Lk2/j;->g:Ljava/lang/CharSequence;

    .line 591
    .line 592
    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 593
    .line 594
    .line 595
    const-string v13, "actionIntent"

    .line 596
    .line 597
    iget-object v14, v11, Lk2/j;->h:Landroid/app/PendingIntent;

    .line 598
    .line 599
    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 600
    .line 601
    .line 602
    iget-object v13, v11, Lk2/j;->a:Landroid/os/Bundle;

    .line 603
    .line 604
    if-eqz v13, :cond_10

    .line 605
    .line 606
    new-instance v14, Landroid/os/Bundle;

    .line 607
    .line 608
    invoke-direct {v14, v13}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 609
    .line 610
    .line 611
    goto :goto_b

    .line 612
    :cond_10
    new-instance v14, Landroid/os/Bundle;

    .line 613
    .line 614
    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 615
    .line 616
    .line 617
    :goto_b
    const-string v13, "android.support.allowGeneratedReplies"

    .line 618
    .line 619
    iget-boolean v15, v11, Lk2/j;->d:Z

    .line 620
    .line 621
    invoke-virtual {v14, v13, v15}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 622
    .line 623
    .line 624
    const-string v13, "extras"

    .line 625
    .line 626
    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 627
    .line 628
    .line 629
    iget-object v14, v11, Lk2/j;->c:[Lk2/v;

    .line 630
    .line 631
    if-nez v14, :cond_12

    .line 632
    .line 633
    move-object v15, v6

    .line 634
    :cond_11
    move-object/from16 v16, v2

    .line 635
    .line 636
    move/from16 v18, v9

    .line 637
    .line 638
    goto :goto_d

    .line 639
    :cond_12
    array-length v15, v14

    .line 640
    new-array v15, v15, [Landroid/os/Bundle;

    .line 641
    .line 642
    :goto_c
    array-length v6, v14

    .line 643
    if-ge v8, v6, :cond_11

    .line 644
    .line 645
    aget-object v6, v14, v8

    .line 646
    .line 647
    move-object/from16 v16, v2

    .line 648
    .line 649
    new-instance v2, Landroid/os/Bundle;

    .line 650
    .line 651
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 655
    .line 656
    .line 657
    const-string v6, "resultKey"

    .line 658
    .line 659
    move/from16 v17, v8

    .line 660
    .line 661
    const/4 v8, 0x0

    .line 662
    invoke-virtual {v2, v6, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    const-string v6, "label"

    .line 666
    .line 667
    invoke-virtual {v2, v6, v8}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 668
    .line 669
    .line 670
    const-string v6, "choices"

    .line 671
    .line 672
    invoke-virtual {v2, v6, v8}, Landroid/os/Bundle;->putCharSequenceArray(Ljava/lang/String;[Ljava/lang/CharSequence;)V

    .line 673
    .line 674
    .line 675
    const-string v6, "allowFreeFormInput"

    .line 676
    .line 677
    move/from16 v18, v9

    .line 678
    .line 679
    const/4 v9, 0x0

    .line 680
    invoke-virtual {v2, v6, v9}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v2, v13, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 684
    .line 685
    .line 686
    aput-object v2, v15, v17

    .line 687
    .line 688
    add-int/lit8 v8, v17, 0x1

    .line 689
    .line 690
    move-object/from16 v2, v16

    .line 691
    .line 692
    move/from16 v9, v18

    .line 693
    .line 694
    goto :goto_c

    .line 695
    :goto_d
    const-string v2, "remoteInputs"

    .line 696
    .line 697
    invoke-virtual {v12, v2, v15}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 698
    .line 699
    .line 700
    const-string v2, "showsUserInterface"

    .line 701
    .line 702
    iget-boolean v6, v11, Lk2/j;->e:Z

    .line 703
    .line 704
    invoke-virtual {v12, v2, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 705
    .line 706
    .line 707
    const-string v2, "semanticAction"

    .line 708
    .line 709
    const/4 v9, 0x0

    .line 710
    invoke-virtual {v12, v2, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v7, v10, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 714
    .line 715
    .line 716
    add-int/lit8 v9, v18, 0x1

    .line 717
    .line 718
    move-object/from16 v2, v16

    .line 719
    .line 720
    const/4 v6, 0x0

    .line 721
    const/4 v8, 0x0

    .line 722
    goto/16 :goto_9

    .line 723
    .line 724
    :cond_13
    const-string v2, "invisible_actions"

    .line 725
    .line 726
    invoke-virtual {v3, v2, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v5, v2, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 730
    .line 731
    .line 732
    iget-object v2, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 733
    .line 734
    if-nez v2, :cond_14

    .line 735
    .line 736
    new-instance v2, Landroid/os/Bundle;

    .line 737
    .line 738
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 739
    .line 740
    .line 741
    iput-object v2, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 742
    .line 743
    :cond_14
    iget-object v2, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 744
    .line 745
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 746
    .line 747
    .line 748
    iget-object v2, v0, Lk2/p;->c:Landroid/os/Bundle;

    .line 749
    .line 750
    invoke-virtual {v2, v4, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 751
    .line 752
    .line 753
    :cond_15
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 754
    .line 755
    iget-object v3, v1, Lk2/m;->q:Landroid/os/Bundle;

    .line 756
    .line 757
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 758
    .line 759
    .line 760
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 761
    .line 762
    const/4 v8, 0x0

    .line 763
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 764
    .line 765
    .line 766
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 767
    .line 768
    const/4 v9, 0x0

    .line 769
    invoke-virtual {v2, v9}, Landroid/app/Notification$Builder;->setBadgeIconType(I)Landroid/app/Notification$Builder;

    .line 770
    .line 771
    .line 772
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 773
    .line 774
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setSettingsText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 775
    .line 776
    .line 777
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 778
    .line 779
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setShortcutId(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 780
    .line 781
    .line 782
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 783
    .line 784
    const-wide/16 v3, 0x0

    .line 785
    .line 786
    invoke-virtual {v2, v3, v4}, Landroid/app/Notification$Builder;->setTimeoutAfter(J)Landroid/app/Notification$Builder;

    .line 787
    .line 788
    .line 789
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 790
    .line 791
    const/4 v9, 0x0

    .line 792
    invoke-virtual {v2, v9}, Landroid/app/Notification$Builder;->setGroupAlertBehavior(I)Landroid/app/Notification$Builder;

    .line 793
    .line 794
    .line 795
    iget-object v2, v1, Lk2/m;->t:Ljava/lang/String;

    .line 796
    .line 797
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 798
    .line 799
    .line 800
    move-result v2

    .line 801
    if-nez v2, :cond_16

    .line 802
    .line 803
    iget-object v2, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 804
    .line 805
    const/4 v8, 0x0

    .line 806
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 807
    .line 808
    .line 809
    move-result-object v2

    .line 810
    invoke-virtual {v2, v9}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 811
    .line 812
    .line 813
    move-result-object v2

    .line 814
    invoke-virtual {v2, v9, v9, v9}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 815
    .line 816
    .line 817
    move-result-object v2

    .line 818
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 819
    .line 820
    .line 821
    :cond_16
    iget-object v2, v1, Lk2/m;->c:Ljava/util/ArrayList;

    .line 822
    .line 823
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 824
    .line 825
    .line 826
    move-result-object v2

    .line 827
    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 828
    .line 829
    .line 830
    move-result v3

    .line 831
    if-eqz v3, :cond_18

    .line 832
    .line 833
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v3

    .line 837
    check-cast v3, Lk2/t;

    .line 838
    .line 839
    iget-object v4, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 840
    .line 841
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 842
    .line 843
    .line 844
    new-instance v5, Landroid/app/Person$Builder;

    .line 845
    .line 846
    invoke-direct {v5}, Landroid/app/Person$Builder;-><init>()V

    .line 847
    .line 848
    .line 849
    iget-object v6, v3, Lk2/t;->a:Ljava/lang/CharSequence;

    .line 850
    .line 851
    invoke-virtual {v5, v6}, Landroid/app/Person$Builder;->setName(Ljava/lang/CharSequence;)Landroid/app/Person$Builder;

    .line 852
    .line 853
    .line 854
    move-result-object v5

    .line 855
    iget-object v6, v3, Lk2/t;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 856
    .line 857
    if-eqz v6, :cond_17

    .line 858
    .line 859
    invoke-virtual {v6}, Landroidx/core/graphics/drawable/IconCompat;->i()Landroid/graphics/drawable/Icon;

    .line 860
    .line 861
    .line 862
    move-result-object v8

    .line 863
    goto :goto_f

    .line 864
    :cond_17
    const/4 v8, 0x0

    .line 865
    :goto_f
    invoke-virtual {v5, v8}, Landroid/app/Person$Builder;->setIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Person$Builder;

    .line 866
    .line 867
    .line 868
    move-result-object v5

    .line 869
    iget-object v6, v3, Lk2/t;->c:Ljava/lang/String;

    .line 870
    .line 871
    invoke-virtual {v5, v6}, Landroid/app/Person$Builder;->setUri(Ljava/lang/String;)Landroid/app/Person$Builder;

    .line 872
    .line 873
    .line 874
    move-result-object v5

    .line 875
    iget-object v6, v3, Lk2/t;->d:Ljava/lang/String;

    .line 876
    .line 877
    invoke-virtual {v5, v6}, Landroid/app/Person$Builder;->setKey(Ljava/lang/String;)Landroid/app/Person$Builder;

    .line 878
    .line 879
    .line 880
    move-result-object v5

    .line 881
    iget-boolean v6, v3, Lk2/t;->e:Z

    .line 882
    .line 883
    invoke-virtual {v5, v6}, Landroid/app/Person$Builder;->setBot(Z)Landroid/app/Person$Builder;

    .line 884
    .line 885
    .line 886
    move-result-object v5

    .line 887
    iget-boolean v3, v3, Lk2/t;->f:Z

    .line 888
    .line 889
    invoke-virtual {v5, v3}, Landroid/app/Person$Builder;->setImportant(Z)Landroid/app/Person$Builder;

    .line 890
    .line 891
    .line 892
    move-result-object v3

    .line 893
    invoke-virtual {v3}, Landroid/app/Person$Builder;->build()Landroid/app/Person;

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    invoke-virtual {v4, v3}, Landroid/app/Notification$Builder;->addPerson(Landroid/app/Person;)Landroid/app/Notification$Builder;

    .line 898
    .line 899
    .line 900
    goto :goto_e

    .line 901
    :cond_18
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 902
    .line 903
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 904
    .line 905
    iget-boolean v4, v1, Lk2/m;->v:Z

    .line 906
    .line 907
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setAllowSystemGeneratedContextualActions(Z)Landroid/app/Notification$Builder;

    .line 908
    .line 909
    .line 910
    iget-object v3, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 911
    .line 912
    const/4 v8, 0x0

    .line 913
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setBubbleMetadata(Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    .line 914
    .line 915
    .line 916
    const/16 v3, 0x1f

    .line 917
    .line 918
    if-lt v2, v3, :cond_19

    .line 919
    .line 920
    iget v1, v1, Lk2/m;->u:I

    .line 921
    .line 922
    if-eqz v1, :cond_19

    .line 923
    .line 924
    iget-object v0, v0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 925
    .line 926
    invoke-static {v0, v1}, Lk2/p$a;->b(Landroid/app/Notification$Builder;I)V

    .line 927
    .line 928
    .line 929
    :cond_19
    return-void
.end method


# virtual methods
.method public final a(Lk2/j;)V
    .locals 8

    .line 1
    iget-object v0, p1, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget v0, p1, Lk2/j;->f:I

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v2, ""

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, Landroidx/core/graphics/drawable/IconCompat;->c(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p1, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p1, Lk2/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->i()Landroid/graphics/drawable/Icon;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v0, v1

    .line 28
    :goto_0
    new-instance v2, Landroid/app/Notification$Action$Builder;

    .line 29
    .line 30
    iget-object v3, p1, Lk2/j;->g:Ljava/lang/CharSequence;

    .line 31
    .line 32
    iget-object v4, p1, Lk2/j;->h:Landroid/app/PendingIntent;

    .line 33
    .line 34
    invoke-direct {v2, v0, v3, v4}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iget-object v3, p1, Lk2/j;->c:[Lk2/v;

    .line 39
    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    array-length v4, v3

    .line 43
    new-array v4, v4, [Landroid/app/RemoteInput;

    .line 44
    .line 45
    move v5, v0

    .line 46
    :goto_1
    array-length v6, v3

    .line 47
    if-ge v5, v6, :cond_2

    .line 48
    .line 49
    aget-object v6, v3, v5

    .line 50
    .line 51
    new-instance v7, Landroid/app/RemoteInput$Builder;

    .line 52
    .line 53
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-direct {v7, v1}, Landroid/app/RemoteInput$Builder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v1}, Landroid/app/RemoteInput$Builder;->setLabel(Ljava/lang/CharSequence;)Landroid/app/RemoteInput$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v6, v1}, Landroid/app/RemoteInput$Builder;->setChoices([Ljava/lang/CharSequence;)Landroid/app/RemoteInput$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6, v0}, Landroid/app/RemoteInput$Builder;->setAllowFreeFormInput(Z)Landroid/app/RemoteInput$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {v6, v1}, Landroid/app/RemoteInput$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/RemoteInput$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v6, v0}, Landroid/app/RemoteInput$Builder;->setEditChoicesBeforeSending(I)Landroid/app/RemoteInput$Builder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6}, Landroid/app/RemoteInput$Builder;->build()Landroid/app/RemoteInput;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    aput-object v6, v4, v5

    .line 83
    .line 84
    add-int/lit8 v5, v5, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    array-length v1, v4

    .line 88
    move v3, v0

    .line 89
    :goto_2
    if-ge v3, v1, :cond_3

    .line 90
    .line 91
    aget-object v5, v4, v3

    .line 92
    .line 93
    invoke-virtual {v2, v5}, Landroid/app/Notification$Action$Builder;->addRemoteInput(Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    .line 94
    .line 95
    .line 96
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    iget-object v1, p1, Lk2/j;->a:Landroid/os/Bundle;

    .line 100
    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    new-instance v3, Landroid/os/Bundle;

    .line 104
    .line 105
    invoke-direct {v3, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    new-instance v3, Landroid/os/Bundle;

    .line 110
    .line 111
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 112
    .line 113
    .line 114
    :goto_3
    iget-boolean v1, p1, Lk2/j;->d:Z

    .line 115
    .line 116
    const-string v4, "android.support.allowGeneratedReplies"

    .line 117
    .line 118
    invoke-virtual {v3, v4, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 122
    .line 123
    invoke-virtual {v2, v1}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    .line 124
    .line 125
    .line 126
    const-string v1, "android.support.action.semanticAction"

    .line 127
    .line 128
    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v0}, Landroid/app/Notification$Action$Builder;->setSemanticAction(I)Landroid/app/Notification$Action$Builder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v0}, Landroid/app/Notification$Action$Builder;->setContextual(Z)Landroid/app/Notification$Action$Builder;

    .line 135
    .line 136
    .line 137
    const/16 v0, 0x1f

    .line 138
    .line 139
    if-lt v4, v0, :cond_5

    .line 140
    .line 141
    invoke-static {v2}, Lk2/p$a;->a(Landroid/app/Notification$Action$Builder;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    const-string v0, "android.support.action.showsUserInterface"

    .line 145
    .line 146
    iget-boolean p1, p1, Lk2/j;->e:Z

    .line 147
    .line 148
    invoke-virtual {v3, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v3}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object p0, p0, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 161
    .line 162
    .line 163
    return-void
.end method
