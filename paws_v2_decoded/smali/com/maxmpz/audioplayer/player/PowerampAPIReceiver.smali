.class public final Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;
.super Landroid/content/BroadcastReceiver;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static X:Landroid/content/ComponentName;


# instance fields
.field public A:Lׅ/n8;

.field public B:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 12

    .line 1
    if-eqz p1, :cond_15

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->B:Landroid/content/Context;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const-string p1, "PowerampAPIReceiver"

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v2, "onReceive FAIL app="

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " intent="

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    const-string p1, "PowerampAPIReceiver"

    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v1, "onReceive FAIL !action intent="

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/4 v3, 0x1

    .line 74
    const v4, 0x7f0d0034

    .line 75
    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    sparse-switch v2, :sswitch_data_0

    .line 79
    .line 80
    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :sswitch_0
    const-string p1, "com.maxmpz.audioplayer.ACTION_RELOAD_DATA"

    .line 84
    .line 85
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_3

    .line 90
    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_3
    const-string p1, "pak"

    .line 94
    .line 95
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v1, "table"

    .line 100
    .line 101
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    instance-of v1, v0, Landroid/app/Application;

    .line 106
    .line 107
    if-nez v1, :cond_4

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    move-object v1, v0

    .line 115
    :goto_0
    const-string v2, "RestLibrary"

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lׅ/bf1;

    .line 122
    .line 123
    if-eqz v1, :cond_6

    .line 124
    .line 125
    invoke-virtual {v1, p2}, Lׅ/bf1;->В(Ljava/lang/String;)Lׅ/ie;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-string v2, "PowerampAPIReceiver"

    .line 130
    .line 131
    const-string v3, "ACTION_RELOAD_DATA table="

    .line 132
    .line 133
    const-string v6, " for pak="

    .line 134
    .line 135
    const-string v7, " entity="

    .line 136
    .line 137
    invoke-static {v3, p2, v6, p1, v7}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    instance-of p1, v1, Lׅ/jh1;

    .line 152
    .line 153
    if-eqz p1, :cond_5

    .line 154
    .line 155
    invoke-static {v0, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    const p2, 0x7f0d00d1

    .line 160
    .line 161
    .line 162
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-interface {p1, p2, v5, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_5
    const p1, 0x7f0d015b

    .line 168
    .line 169
    .line 170
    invoke-static {v0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const p2, 0x7f0d0049

    .line 175
    .line 176
    .line 177
    invoke-interface {p1, p2, v5, v5, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_6
    new-instance p1, Ljava/lang/AssertionError;

    .line 182
    .line 183
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :sswitch_1
    const-string v0, "com.maxmpz.audioplayer.ACTION_ASK_FOR_DATA_PERMISSION"

    .line 188
    .line 189
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_7

    .line 194
    .line 195
    goto/16 :goto_3

    .line 196
    .line 197
    :cond_7
    const-string v0, "pak"

    .line 198
    .line 199
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    const-string v0, "PowerampAPIReceiver"

    .line 204
    .line 205
    new-instance v1, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    const-string v2, "ACTION_ASK_FOR_DATA_PERMISSION for pak="

    .line 208
    .line 209
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 220
    .line 221
    .line 222
    if-eqz p2, :cond_10

    .line 223
    .line 224
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_8

    .line 229
    .line 230
    goto/16 :goto_3

    .line 231
    .line 232
    :cond_8
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 233
    .line 234
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 239
    .line 240
    invoke-virtual {p1, p2}, Lcom/maxmpz/app/base/BaseApplication;->o(Ljava/lang/String;)Z

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :sswitch_2
    const-string v0, "com.maxmpz.audioplayer.ACTION_NOTIFICATION_DELETED"

    .line 245
    .line 246
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-nez v0, :cond_9

    .line 251
    .line 252
    goto/16 :goto_3

    .line 253
    .line 254
    :cond_9
    const-string v0, "fromNotification"

    .line 255
    .line 256
    invoke-virtual {p2, v0, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 257
    .line 258
    .line 259
    move-result p2

    .line 260
    if-eqz p2, :cond_10

    .line 261
    .line 262
    const-class p2, Lcom/maxmpz/app/base/BaseApplication;

    .line 263
    .line 264
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 269
    .line 270
    sget-object p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 271
    .line 272
    monitor-enter p2

    .line 273
    :try_start_0
    sget-object v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 274
    .line 275
    if-eqz v0, :cond_a

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :cond_a
    const/4 v3, 0x0

    .line 279
    :goto_1
    monitor-exit p2

    .line 280
    if-eqz v3, :cond_b

    .line 281
    .line 282
    invoke-static {p1, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    const/4 v10, 0x0

    .line 287
    const/4 v11, 0x0

    .line 288
    const/4 v7, 0x0

    .line 289
    const v8, 0x7f0d037e

    .line 290
    .line 291
    .line 292
    const/4 v9, 0x0

    .line 293
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :cond_b
    sput-boolean v5, Lׅ/c01;->H:Z

    .line 298
    .line 299
    return-void

    .line 300
    :catchall_0
    move-exception v0

    .line 301
    move-object p1, v0

    .line 302
    monitor-exit p2

    .line 303
    throw p1

    .line 304
    :sswitch_3
    const-string p1, "android.media.action.MEDIA_PLAY_FROM_SEARCH"

    .line 305
    .line 306
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result p1

    .line 310
    if-nez p1, :cond_c

    .line 311
    .line 312
    goto/16 :goto_3

    .line 313
    .line 314
    :sswitch_4
    const-string p1, "com.maxmpz.audioplayer.API_COMMAND"

    .line 315
    .line 316
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result p1

    .line 320
    if-nez p1, :cond_c

    .line 321
    .line 322
    goto/16 :goto_3

    .line 323
    .line 324
    :cond_c
    :try_start_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 325
    .line 326
    const/16 v1, 0x1a

    .line 327
    .line 328
    if-lt p1, v1, :cond_d

    .line 329
    .line 330
    new-instance p1, Lׅ/n8;

    .line 331
    .line 332
    invoke-direct {p1, v0, p0, p2, v3}, Lׅ/n8;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 333
    .line 334
    .line 335
    iput-object p1, p0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->A:Lׅ/n8;

    .line 336
    .line 337
    invoke-virtual {p1, v5}, Lׅ/c41;->В(Z)V

    .line 338
    .line 339
    .line 340
    return-void

    .line 341
    :catchall_1
    move-exception v0

    .line 342
    move-object p1, v0

    .line 343
    goto :goto_2

    .line 344
    :cond_d
    invoke-static {v0}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    invoke-static {v0, p1, p2}, Lׅ/za0;->х(Landroid/content/Context;Landroid/content/ComponentName;Landroid/content/Intent;)Landroid/content/Intent;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    invoke-virtual {v0, p1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 353
    .line 354
    .line 355
    return-void

    .line 356
    :goto_2
    const-string p2, "PowerampAPIReceiver"

    .line 357
    .line 358
    const-string v0, ""

    .line 359
    .line 360
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 361
    .line 362
    .line 363
    goto/16 :goto_3

    .line 364
    .line 365
    :sswitch_5
    const-string v2, "com.maxmpz.milk.ACTION_SCAN"

    .line 366
    .line 367
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_10

    .line 372
    .line 373
    const-string v2, "pak"

    .line 374
    .line 375
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    const-string v3, "PowerampAPIReceiver"

    .line 380
    .line 381
    new-instance v4, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string v1, " for pak="

    .line 390
    .line 391
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    invoke-static {v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 402
    .line 403
    .line 404
    :try_start_2
    sget-object v1, Lcom/maxmpz/milk/scanner/MilkScanService;->A:Landroid/content/ComponentName;

    .line 405
    .line 406
    if-nez v1, :cond_e

    .line 407
    .line 408
    new-instance v1, Landroid/content/ComponentName;

    .line 409
    .line 410
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    const-class v3, Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 415
    .line 416
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    sput-object v1, Lcom/maxmpz/milk/scanner/MilkScanService;->A:Landroid/content/ComponentName;

    .line 424
    .line 425
    :cond_e
    invoke-static {v0, v1, p2}, Lׅ/za0;->х(Landroid/content/Context;Landroid/content/ComponentName;Landroid/content/Intent;)Landroid/content/Intent;

    .line 426
    .line 427
    .line 428
    move-result-object p2

    .line 429
    invoke-virtual {p1, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 430
    .line 431
    .line 432
    return-void

    .line 433
    :catchall_2
    move-exception v0

    .line 434
    move-object p1, v0

    .line 435
    const-string p2, "PowerampAPIReceiver"

    .line 436
    .line 437
    const-string v0, ""

    .line 438
    .line 439
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 440
    .line 441
    .line 442
    goto :goto_3

    .line 443
    :sswitch_6
    const-string v2, "com.maxmpz.audioplayer.ACTION_SCAN_TAGS"

    .line 444
    .line 445
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    if-nez v2, :cond_f

    .line 450
    .line 451
    goto :goto_3

    .line 452
    :sswitch_7
    const-string v2, "com.maxmpz.audioplayer.ACTION_SCAN_DIRS"

    .line 453
    .line 454
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    if-nez v2, :cond_f

    .line 459
    .line 460
    goto :goto_3

    .line 461
    :cond_f
    const-string v2, "pak"

    .line 462
    .line 463
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    const-string v3, "PowerampAPIReceiver"

    .line 468
    .line 469
    new-instance v4, Ljava/lang/StringBuilder;

    .line 470
    .line 471
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    const-string v1, " for pak="

    .line 478
    .line 479
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    invoke-static {v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 490
    .line 491
    .line 492
    :try_start_3
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 493
    .line 494
    invoke-static {p1}, Lׅ/gb0;->х(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-static {v0, v1, p2}, Lׅ/za0;->х(Landroid/content/Context;Landroid/content/ComponentName;Landroid/content/Intent;)Landroid/content/Intent;

    .line 499
    .line 500
    .line 501
    move-result-object p2

    .line 502
    invoke-virtual {p1, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 503
    .line 504
    .line 505
    return-void

    .line 506
    :catchall_3
    move-exception v0

    .line 507
    move-object p1, v0

    .line 508
    const-string p2, "PowerampAPIReceiver"

    .line 509
    .line 510
    const-string v0, ""

    .line 511
    .line 512
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 513
    .line 514
    .line 515
    goto :goto_3

    .line 516
    :sswitch_8
    const-string p1, "com.maxmpz.audioplayer.ACTION_UPDATE_LYRICS"

    .line 517
    .line 518
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result p1

    .line 522
    if-nez p1, :cond_11

    .line 523
    .line 524
    :cond_10
    :goto_3
    return-void

    .line 525
    :cond_11
    const-string p1, "PowerampAPIReceiver"

    .line 526
    .line 527
    const-string v1, "id"

    .line 528
    .line 529
    const-wide/16 v2, 0x0

    .line 530
    .line 531
    invoke-virtual {p2, v1, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 532
    .line 533
    .line 534
    move-result-wide v4

    .line 535
    const-string v1, "pak"

    .line 536
    .line 537
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    if-eqz v1, :cond_12

    .line 542
    .line 543
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    if-eqz v6, :cond_13

    .line 548
    .line 549
    :cond_12
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    const-string v6, "FAIL !pak intent="

    .line 554
    .line 555
    invoke-static {v6, v1, p1}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    const/4 v1, 0x0

    .line 559
    :cond_13
    cmp-long v6, v4, v2

    .line 560
    .line 561
    if-eqz v6, :cond_14

    .line 562
    .line 563
    if-eqz v1, :cond_14

    .line 564
    .line 565
    const-string p1, "DataCmdExecutor"

    .line 566
    .line 567
    invoke-virtual {v0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    const p1, 0x7f0d0037

    .line 571
    .line 572
    .line 573
    invoke-static {v0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    const/4 v5, 0x0

    .line 578
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 579
    .line 580
    .line 581
    move-result-object v6

    .line 582
    const/4 v2, 0x0

    .line 583
    const v3, 0x7f0d0439

    .line 584
    .line 585
    .line 586
    const/4 v4, 0x0

    .line 587
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 588
    .line 589
    .line 590
    return-void

    .line 591
    :cond_14
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object p2

    .line 595
    new-instance v0, Ljava/lang/StringBuilder;

    .line 596
    .line 597
    const-string v2, "ACTION_UPDATE_LYRICS FAIL trackId="

    .line 598
    .line 599
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    const-string v2, " pak="

    .line 606
    .line 607
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    const-string v1, "\n\tintent="

    .line 614
    .line 615
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object p2

    .line 625
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 626
    .line 627
    .line 628
    return-void

    .line 629
    :cond_15
    :goto_4
    const-string v0, "PowerampAPIReceiver"

    .line 630
    .line 631
    new-instance v1, Ljava/lang/StringBuilder;

    .line 632
    .line 633
    const-string v2, "onReceive FAIL context="

    .line 634
    .line 635
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 639
    .line 640
    .line 641
    const-string p1, " intent="

    .line 642
    .line 643
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object p1

    .line 653
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    return-void

    .line 657
    :sswitch_data_0
    .sparse-switch
        -0x7efe96fa -> :sswitch_8
        -0x2a37ab1c -> :sswitch_7
        -0x2a308489 -> :sswitch_6
        -0x16c0c69f -> :sswitch_5
        -0x1726adf -> :sswitch_4
        0x2484ac9c -> :sswitch_3
        0x3b5e4849 -> :sswitch_2
        0x612608e4 -> :sswitch_1
        0x6dbb4a6c -> :sswitch_0
    .end sparse-switch
.end method

.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->B:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    new-instance v1, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const-string v0, ""

    .line 30
    .line 31
    :cond_0
    const-string v1, "PowerampAPIReceiver"

    .line 32
    .line 33
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->A:Lׅ/n8;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/c41;->B()V

    .line 41
    .line 42
    .line 43
    :cond_2
    const/4 v0, 0x0

    .line 44
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->A:Lׅ/n8;

    .line 45
    .line 46
    return-void
.end method
