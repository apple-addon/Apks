.class public final synthetic Lׅ/x8;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/Application;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/Application;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/x8;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/x8;->A:Lcom/maxmpz/audioplayer/Application;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/x8;->B:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/x8;->A:Lcom/maxmpz/audioplayer/Application;

    .line 9
    .line 10
    :try_start_0
    const-class v3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;

    .line 11
    .line 12
    sget-boolean v4, Lׅ/r92;->В:Z

    .line 13
    .line 14
    new-instance v4, Landroid/content/ComponentName;

    .line 15
    .line 16
    invoke-direct {v4, v0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3, v4}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    const/16 v6, 0x1e

    .line 28
    .line 29
    if-ne v5, v2, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    if-lt v5, v6, :cond_1

    .line 35
    .line 36
    const/4 v5, 0x3

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v5, 0x1

    .line 39
    :goto_0
    invoke-virtual {v3, v4, v2, v5}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V

    .line 40
    .line 41
    .line 42
    :goto_1
    const-class v3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;

    .line 43
    .line 44
    new-instance v4, Landroid/content/ComponentName;

    .line 45
    .line 46
    invoke-direct {v4, v0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v4}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-ne v3, v2, :cond_2

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_2
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    if-lt v3, v6, :cond_3

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    const/4 v1, 0x1

    .line 66
    :goto_2
    invoke-virtual {v0, v4, v2, v1}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V

    .line 67
    .line 68
    .line 69
    :goto_3
    sget-object v0, Lׅ/q20;->S0:Lׅ/gh;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Lׅ/hh;->у(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_4

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    const-string v1, "WidgetCoverSupport"

    .line 77
    .line 78
    const-string v2, "Widget registration incomplete"

    .line 79
    .line 80
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    :goto_4
    return-void

    .line 84
    :pswitch_0
    iget-object v0, p0, Lׅ/x8;->A:Lcom/maxmpz/audioplayer/Application;

    .line 85
    .line 86
    sget-object v3, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 87
    .line 88
    const-string v3, "notification"

    .line 89
    .line 90
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const-string v4, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 95
    .line 96
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    check-cast v3, Landroid/app/NotificationManager;

    .line 100
    .line 101
    :try_start_1
    sget-object v4, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 102
    .line 103
    monitor-enter v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 104
    :try_start_2
    invoke-virtual {v3, v2}, Landroid/app/NotificationManager;->cancel(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 105
    .line 106
    .line 107
    :try_start_3
    monitor-exit v4

    .line 108
    goto :goto_6

    .line 109
    :catch_0
    move-exception v2

    .line 110
    goto :goto_5

    .line 111
    :catchall_1
    move-exception v2

    .line 112
    monitor-exit v4

    .line 113
    throw v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 114
    :goto_5
    const-string v3, "NotificationHelperBase"

    .line 115
    .line 116
    const-string v4, ""

    .line 117
    .line 118
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 119
    .line 120
    .line 121
    :goto_6
    new-instance v2, Landroid/content/IntentFilter;

    .line 122
    .line 123
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v3, "android.intent.action.SCREEN_ON"

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string v3, "android.intent.action.SCREEN_OFF"

    .line 132
    .line 133
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    const-string v3, "android.intent.action.ACTION_SHUTDOWN"

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const-string v3, "android.intent.action.QUICKBOOT_POWEROFF"

    .line 142
    .line 143
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string v3, "com.microntek.bootcheck"

    .line 147
    .line 148
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string v3, "com.glsx.boot.ACCOFF"

    .line 152
    .line 153
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v3, v0, Lcom/maxmpz/app/base/BaseApplication;->n:Lׅ/rc;

    .line 157
    .line 158
    invoke-static {v0, v3, v2}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 159
    .line 160
    .line 161
    sget-object v2, Lׅ/p20;->L1:Lׅ/st1;

    .line 162
    .line 163
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 164
    .line 165
    if-eqz v2, :cond_4

    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/4 v5, 0x4

    .line 172
    if-le v4, v5, :cond_4

    .line 173
    .line 174
    new-instance v4, Landroid/content/IntentFilter;

    .line 175
    .line 176
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :try_start_4
    invoke-static {v0, v3, v4}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 183
    .line 184
    .line 185
    goto :goto_7

    .line 186
    :catchall_2
    move-exception v2

    .line 187
    const-string v3, "audioplayer.Application"

    .line 188
    .line 189
    const-string v4, ""

    .line 190
    .line 191
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 192
    .line 193
    .line 194
    :cond_4
    :goto_7
    :try_start_5
    sget-object v2, Lׅ/p20;->r0:Lׅ/mt1;

    .line 195
    .line 196
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 197
    .line 198
    if-nez v2, :cond_5

    .line 199
    .line 200
    sget-object v2, Lׅ/p20;->s0:Lׅ/mt1;

    .line 201
    .line 202
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 203
    .line 204
    if-nez v2, :cond_5

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :catchall_3
    move-exception v2

    .line 208
    goto :goto_8

    .line 209
    :cond_5
    sget v2, Lcom/maxmpz/audioplayer/player/HeadsetMicroService;->B:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 210
    .line 211
    :try_start_6
    new-instance v2, Landroid/content/Intent;

    .line 212
    .line 213
    const-class v3, Lcom/maxmpz/audioplayer/player/HeadsetMicroService;

    .line 214
    .line 215
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 219
    .line 220
    .line 221
    goto :goto_9

    .line 222
    :catchall_4
    move-exception v2

    .line 223
    :try_start_7
    const-string v3, "HeadsetMicroService"

    .line 224
    .line 225
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    if-nez v2, :cond_6

    .line 230
    .line 231
    const-string v2, ""

    .line 232
    .line 233
    :cond_6
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 234
    .line 235
    .line 236
    goto :goto_9

    .line 237
    :goto_8
    const-string v3, "BaseApplication"

    .line 238
    .line 239
    const-string v4, ""

    .line 240
    .line 241
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 242
    .line 243
    .line 244
    :goto_9
    invoke-static {v0}, Lׅ/my1;->Н(Landroid/content/Context;)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-nez v2, :cond_7

    .line 249
    .line 250
    goto :goto_a

    .line 251
    :cond_7
    invoke-virtual {v0}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    invoke-static {v0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-eq v2, v3, :cond_9

    .line 260
    .line 261
    sget-object v2, Lׅ/q20;->S0:Lׅ/gh;

    .line 262
    .line 263
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 264
    .line 265
    if-eqz v2, :cond_8

    .line 266
    .line 267
    goto :goto_a

    .line 268
    :cond_8
    const-string v2, "__Executors"

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    check-cast v2, Lׅ/e10;

    .line 275
    .line 276
    invoke-virtual {v2}, Lׅ/e10;->А()Lׅ/hd;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    new-instance v3, Lׅ/x8;

    .line 281
    .line 282
    invoke-direct {v3, v0, v1}, Lׅ/x8;-><init>(Lcom/maxmpz/audioplayer/Application;I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v3}, Lׅ/jd;->execute(Ljava/lang/Runnable;)V

    .line 286
    .line 287
    .line 288
    :cond_9
    :goto_a
    return-void

    .line 289
    :pswitch_1
    iget-object v0, p0, Lׅ/x8;->A:Lcom/maxmpz/audioplayer/Application;

    .line 290
    .line 291
    new-instance v1, Landroid/content/IntentFilter;

    .line 292
    .line 293
    const-string v3, "com.maxmpz.audioplayer.ACTION_ASK_FOR_DATA_PERMISSION"

    .line 294
    .line 295
    invoke-direct {v1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    const-string v3, "com.maxmpz.audioplayer.ACTION_RELOAD_DATA"

    .line 299
    .line 300
    invoke-virtual {v1, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    iget-object v3, v0, Lcom/maxmpz/app/base/BaseApplication;->q:Lׅ/rc;

    .line 304
    .line 305
    invoke-static {v0, v3, v1}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 306
    .line 307
    .line 308
    sget v1, Lׅ/da0;->х:I

    .line 309
    .line 310
    new-instance v1, Landroid/content/IntentFilter;

    .line 311
    .line 312
    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    .line 313
    .line 314
    .line 315
    const-string v3, "android.intent.action.HEADSET_PLUG"

    .line 316
    .line 317
    invoke-virtual {v1, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    const-string v3, "android.media.AUDIO_BECOMING_NOISY"

    .line 321
    .line 322
    invoke-virtual {v1, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    new-instance v3, Lׅ/da0;

    .line 326
    .line 327
    const/4 v4, 0x0

    .line 328
    invoke-direct {v3, v4}, Lׅ/da0;-><init>(I)V

    .line 329
    .line 330
    .line 331
    const/4 v5, 0x2

    .line 332
    const/4 v6, 0x0

    .line 333
    invoke-static {v0, v3, v1, v6, v5}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    if-eqz v1, :cond_a

    .line 338
    .line 339
    const-string v3, "state"

    .line 340
    .line 341
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    sput v1, Lׅ/da0;->B:I

    .line 346
    .line 347
    :cond_a
    sput-boolean v2, Lcom/maxmpz/audioplayer/player/ManifestHeadsetPlugReceiver;->В:Z

    .line 348
    .line 349
    iget-object v0, v0, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 350
    .line 351
    if-eqz v0, :cond_b

    .line 352
    .line 353
    iget-object v1, v0, Lׅ/w8;->В:Lcom/maxmpz/audioplayer/Application;

    .line 354
    .line 355
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    :try_start_8
    sget-object v4, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 360
    .line 361
    iget-object v5, v0, Lׅ/w8;->y:Lׅ/u8;

    .line 362
    .line 363
    invoke-virtual {v3, v4, v2, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 364
    .line 365
    .line 366
    goto :goto_b

    .line 367
    :catchall_5
    move-exception v2

    .line 368
    const-string v3, "AppScannerSupport"

    .line 369
    .line 370
    const-string v4, ""

    .line 371
    .line 372
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 373
    .line 374
    .line 375
    :goto_b
    new-instance v2, Landroid/content/IntentFilter;

    .line 376
    .line 377
    const-string v3, "android.intent.action.MEDIA_SCANNER_FINISHED"

    .line 378
    .line 379
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    const-string v3, "file"

    .line 383
    .line 384
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    iget-object v0, v0, Lׅ/w8;->у:Lׅ/q6;

    .line 388
    .line 389
    invoke-static {v1, v0, v2}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 390
    .line 391
    .line 392
    :cond_b
    return-void

    .line 393
    :pswitch_2
    iget-object v0, p0, Lׅ/x8;->A:Lcom/maxmpz/audioplayer/Application;

    .line 394
    .line 395
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 396
    .line 397
    const/16 v2, 0x21

    .line 398
    .line 399
    if-lt v1, v2, :cond_c

    .line 400
    .line 401
    const-string v1, "notification"

    .line 402
    .line 403
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    check-cast v1, Landroid/app/NotificationManager;

    .line 408
    .line 409
    sget-object v2, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 410
    .line 411
    invoke-static {v0, v1}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 412
    .line 413
    .line 414
    :cond_c
    return-void

    .line 415
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
