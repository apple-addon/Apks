.class public final synthetic Lׅ/pi1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/pi1;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/pi1;->A:Ljava/lang/Object;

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
    .locals 13

    .line 1
    iget v0, p0, Lׅ/pi1;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    iget-object v6, p0, Lׅ/pi1;->A:Ljava/lang/Object;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v6, Lׅ/p01;

    .line 14
    .line 15
    iget-object v0, v6, Lׅ/p01;->y:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/xy1;

    .line 18
    .line 19
    new-instance v1, Lׅ/X;

    .line 20
    .line 21
    const/16 v2, 0x14

    .line 22
    .line 23
    invoke-direct {v1, v2, v6}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    check-cast v0, Lׅ/nk1;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lׅ/nk1;->Х(Lׅ/wy1;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    check-cast v6, Lׅ/i;

    .line 33
    .line 34
    invoke-virtual {v6}, Lׅ/i;->К()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    check-cast v6, Lcom/maxmpz/audioplayer/preference/UberLevelPref;

    .line 39
    .line 40
    sget v0, Lcom/maxmpz/audioplayer/preference/UberLevelPref;->l:I

    .line 41
    .line 42
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/preference/UberLevelPref;->X()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_2
    check-cast v6, Lׅ/f22;

    .line 47
    .line 48
    const-string v0, "this$0"

    .line 49
    .line 50
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v6, Lׅ/f22;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 54
    .line 55
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget-object v1, v6, Lׅ/f22;->B:Lׅ/ya0;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v1, v6, Lׅ/f22;->В:Lׅ/j22;

    .line 65
    .line 66
    const-string v2, "tracerLite"

    .line 67
    .line 68
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, v1, Lׅ/j22;->x:Lׅ/xz1;

    .line 72
    .line 73
    iget-object v1, v1, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lkotlin/Lazy;

    .line 76
    .line 77
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Lׅ/pw;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    new-instance v2, Lׅ/qw;

    .line 87
    .line 88
    const-string v3, "non_fatal"

    .line 89
    .line 90
    const-string v4, "max_non_fatals_per_session_reached"

    .line 91
    .line 92
    invoke-direct {v2, v3, v4, v0}, Lׅ/qw;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v1, v0}, Lׅ/pw;->В(Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_3
    check-cast v6, Lׅ/ql0;

    .line 104
    .line 105
    iget-object v0, v6, Lׅ/ql0;->A:Lׅ/pg0;

    .line 106
    .line 107
    iget-boolean v1, v6, Lׅ/ql0;->Х:Z

    .line 108
    .line 109
    if-eqz v1, :cond_4

    .line 110
    .line 111
    if-nez v0, :cond_0

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    invoke-virtual {v0}, Lׅ/pg0;->В()F

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iget-boolean v0, v0, Lׅ/pg0;->A:Z

    .line 119
    .line 120
    if-nez v0, :cond_2

    .line 121
    .line 122
    iput v1, v6, Lׅ/ql0;->х:F

    .line 123
    .line 124
    invoke-virtual {v6, v1, v5}, Lׅ/ql0;->H(FZ)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_1

    .line 129
    .line 130
    iget-object v0, v6, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 131
    .line 132
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 133
    .line 134
    invoke-virtual {v0, v4, v4}, Lׅ/ej0;->р(ZZ)V

    .line 135
    .line 136
    .line 137
    :cond_1
    iget-object v0, v6, Lׅ/ql0;->x:Lׅ/pi1;

    .line 138
    .line 139
    iget-object v1, v6, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 140
    .line 141
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_2
    invoke-virtual {v6, v2, v5}, Lׅ/ql0;->H(FZ)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_3

    .line 150
    .line 151
    iget-object v0, v6, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 152
    .line 153
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 154
    .line 155
    invoke-virtual {v0, v4, v4}, Lׅ/ej0;->р(ZZ)V

    .line 156
    .line 157
    .line 158
    :cond_3
    iput v2, v6, Lׅ/ql0;->х:F

    .line 159
    .line 160
    invoke-virtual {v6}, Lׅ/ql0;->x()V

    .line 161
    .line 162
    .line 163
    :cond_4
    :goto_0
    return-void

    .line 164
    :pswitch_4
    check-cast v6, Lׅ/lc0;

    .line 165
    .line 166
    iget-object v0, v6, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v0, Landroid/os/Handler;

    .line 169
    .line 170
    iget-object v1, v6, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v1, Lׅ/pi1;

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 178
    .line 179
    .line 180
    move-result-wide v0

    .line 181
    iput-wide v0, v6, Lׅ/lc0;->А:J

    .line 182
    .line 183
    iget-object v0, v6, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v0, Lׅ/О;

    .line 186
    .line 187
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :pswitch_5
    check-cast v6, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;

    .line 192
    .line 193
    iget-object v0, v6, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->j:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 194
    .line 195
    if-eqz v0, :cond_5

    .line 196
    .line 197
    invoke-virtual {v6}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    const-string v2, "__ThemeManager"

    .line 206
    .line 207
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    check-cast v1, Lׅ/sv1;

    .line 212
    .line 213
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 214
    .line 215
    iget v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 216
    .line 217
    invoke-virtual {v1, v0, v2}, Lׅ/sv1;->p(ILjava/lang/String;)V

    .line 218
    .line 219
    .line 220
    :cond_5
    return-void

    .line 221
    :pswitch_6
    check-cast v6, Lׅ/ou1;

    .line 222
    .line 223
    invoke-virtual {v6}, Lׅ/ou1;->Х()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v6}, Lׅ/ou1;->х()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_7
    check-cast v6, Lׅ/iu1;

    .line 231
    .line 232
    iget-object v0, v6, Lׅ/iu1;->х:Ljava/util/HashSet;

    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-eqz v2, :cond_6

    .line 243
    .line 244
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    check-cast v2, Landroid/content/ServiceConnection;

    .line 249
    .line 250
    iget-object v3, v6, Lׅ/iu1;->Х:Landroid/content/ComponentName;

    .line 251
    .line 252
    invoke-interface {v2, v3}, Landroid/content/ServiceConnection;->onServiceDisconnected(Landroid/content/ComponentName;)V

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_6
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 257
    .line 258
    .line 259
    invoke-static {v6}, Lׅ/ju1;->В(Lׅ/iu1;)V

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :pswitch_8
    check-cast v6, Lׅ/i11;

    .line 264
    .line 265
    iget-object v0, v6, Lׅ/i11;->В:Lׅ/j11;

    .line 266
    .line 267
    invoke-virtual {v0}, Lׅ/j11;->А()V

    .line 268
    .line 269
    .line 270
    iput-object v3, v0, Lׅ/j11;->H:Lׅ/hd0;

    .line 271
    .line 272
    iput-boolean v5, v0, Lׅ/j11;->Р:Z

    .line 273
    .line 274
    return-void

    .line 275
    :pswitch_9
    check-cast v6, Lׅ/au1;

    .line 276
    .line 277
    invoke-interface {v6}, Lׅ/au1;->В()V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :pswitch_a
    check-cast v6, Lcom/maxmpz/audioplayer/preference/SettingsLicenseActivity;

    .line 282
    .line 283
    sget v0, Lcom/maxmpz/audioplayer/preference/SettingsLicenseActivity;->X:I

    .line 284
    .line 285
    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    .line 286
    .line 287
    new-instance v0, Ljava/io/InputStreamReader;

    .line 288
    .line 289
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    const v3, 0x7f140007

    .line 294
    .line 295
    .line 296
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-direct {v0, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 301
    .line 302
    .line 303
    invoke-direct {v1, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 304
    .line 305
    .line 306
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    :goto_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    if-eqz v2, :cond_7

    .line 316
    .line 317
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const/16 v2, 0xa

    .line 321
    .line 322
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 323
    .line 324
    .line 325
    goto :goto_2

    .line 326
    :catchall_0
    move-exception v0

    .line 327
    move-object v2, v0

    .line 328
    goto :goto_3

    .line 329
    :cond_7
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 330
    .line 331
    .line 332
    goto :goto_5

    .line 333
    :goto_3
    :try_start_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 334
    .line 335
    .line 336
    goto :goto_4

    .line 337
    :catchall_1
    move-exception v0

    .line 338
    :try_start_4
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 339
    .line 340
    .line 341
    :goto_4
    throw v2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 342
    :catch_0
    const-string v0, ""

    .line 343
    .line 344
    :goto_5
    iget-object v1, v6, Lcom/maxmpz/audioplayer/preference/SettingsLicenseActivity;->B:Landroid/os/Handler;

    .line 345
    .line 346
    new-instance v2, Lׅ/tq1;

    .line 347
    .line 348
    const/16 v3, 0xc

    .line 349
    .line 350
    invoke-direct {v2, v6, v3, v0}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 354
    .line 355
    .line 356
    return-void

    .line 357
    :pswitch_b
    check-cast v6, Lׅ/lo1;

    .line 358
    .line 359
    invoke-virtual {v6}, Lׅ/yq1;->h()V

    .line 360
    .line 361
    .line 362
    iget-object v0, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 363
    .line 364
    const v1, 0x7f0d015b

    .line 365
    .line 366
    .line 367
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    const v1, 0x7f0d0049

    .line 372
    .line 373
    .line 374
    const-string v2, "settings"

    .line 375
    .line 376
    invoke-interface {v0, v1, v5, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :pswitch_c
    check-cast v6, Lׅ/lo1;

    .line 381
    .line 382
    invoke-virtual {v6, v4}, Lׅ/yq1;->t(Z)V

    .line 383
    .line 384
    .line 385
    iget-boolean v0, v6, Lׅ/yq1;->с:Z

    .line 386
    .line 387
    if-eqz v0, :cond_8

    .line 388
    .line 389
    goto :goto_6

    .line 390
    :cond_8
    invoke-virtual {v6}, Lׅ/lo1;->T()V

    .line 391
    .line 392
    .line 393
    :goto_6
    return-void

    .line 394
    :pswitch_d
    check-cast v6, Lׅ/ko1;

    .line 395
    .line 396
    invoke-virtual {v6, v4}, Lׅ/yq1;->t(Z)V

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :pswitch_e
    check-cast v6, Lׅ/lo1;

    .line 401
    .line 402
    iget-object v0, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 403
    .line 404
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    check-cast v1, Lׅ/sv1;

    .line 409
    .line 410
    iget-object v1, v1, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 411
    .line 412
    iget-object v1, v1, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v1, Lׅ/l42;

    .line 415
    .line 416
    invoke-virtual {v1}, Lׅ/l42;->B()Z

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-eqz v2, :cond_9

    .line 421
    .line 422
    iget v1, v1, Lׅ/l42;->Х:I

    .line 423
    .line 424
    goto :goto_7

    .line 425
    :cond_9
    const/16 v1, 0x64

    .line 426
    .line 427
    :goto_7
    invoke-static {}, Lׅ/my1;->X()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eq v1, v2, :cond_a

    .line 432
    .line 433
    invoke-virtual {v6}, Lׅ/lo1;->N()V

    .line 434
    .line 435
    .line 436
    :cond_a
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    invoke-virtual {v0}, Lׅ/v02;->х()V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v6, v4}, Lׅ/yq1;->l(Z)V

    .line 444
    .line 445
    .line 446
    return-void

    .line 447
    :pswitch_f
    move-object v8, v6

    .line 448
    check-cast v8, Lׅ/lo1;

    .line 449
    .line 450
    iget-object v7, v8, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 451
    .line 452
    sget-object v0, Lׅ/p20;->t:Lׅ/pt1;

    .line 453
    .line 454
    iget v10, v0, Lׅ/zf0;->А:I

    .line 455
    .line 456
    sget-object v0, Lׅ/p20;->u:Lׅ/pt1;

    .line 457
    .line 458
    iget v11, v0, Lׅ/zf0;->А:I

    .line 459
    .line 460
    const/4 v12, 0x0

    .line 461
    const v9, 0x7f0d00d4

    .line 462
    .line 463
    .line 464
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    iget-object v7, v8, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 468
    .line 469
    sget-object v0, Lׅ/p20;->r:Lׅ/pt1;

    .line 470
    .line 471
    iget v10, v0, Lׅ/zf0;->А:I

    .line 472
    .line 473
    sget-object v0, Lׅ/p20;->s:Lׅ/pt1;

    .line 474
    .line 475
    iget v11, v0, Lׅ/zf0;->А:I

    .line 476
    .line 477
    const v9, 0x7f0d00d5

    .line 478
    .line 479
    .line 480
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    return-void

    .line 484
    :pswitch_10
    check-cast v6, Lׅ/lo1;

    .line 485
    .line 486
    invoke-virtual {v6}, Lׅ/yq1;->e()V

    .line 487
    .line 488
    .line 489
    return-void

    .line 490
    :pswitch_11
    check-cast v6, Lׅ/vr1;

    .line 491
    .line 492
    sget-boolean v0, Lׅ/p31;->Х:Z

    .line 493
    .line 494
    if-nez v0, :cond_b

    .line 495
    .line 496
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 497
    .line 498
    if-nez v0, :cond_b

    .line 499
    .line 500
    sget-boolean v0, Lׅ/p31;->х:Z

    .line 501
    .line 502
    if-nez v0, :cond_b

    .line 503
    .line 504
    sget-boolean v0, Lׅ/p31;->А:Z

    .line 505
    .line 506
    if-eqz v0, :cond_c

    .line 507
    .line 508
    :cond_b
    sget-object v0, Lׅ/p20;->o0:Lׅ/mt1;

    .line 509
    .line 510
    invoke-virtual {v0, v5}, Lׅ/hh;->у(Z)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v6}, Lׅ/yq1;->y()V

    .line 514
    .line 515
    .line 516
    :cond_c
    return-void

    .line 517
    :pswitch_12
    check-cast v6, Lׅ/lo1;

    .line 518
    .line 519
    sget-object v0, Lׅ/n20;->H:Lׅ/yf0;

    .line 520
    .line 521
    invoke-virtual {v0, v1}, Lׅ/zf0;->у(I)V

    .line 522
    .line 523
    .line 524
    sget-object v0, Lׅ/n20;->INSTANCE:Lׅ/n20;

    .line 525
    .line 526
    invoke-virtual {v0, v5}, Lׅ/m30;->c(Z)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v6}, Lׅ/yq1;->y()V

    .line 530
    .line 531
    .line 532
    return-void

    .line 533
    :pswitch_13
    check-cast v6, Lׅ/gq1;

    .line 534
    .line 535
    sget-object v0, Lׅ/p20;->W1:Lׅ/pt1;

    .line 536
    .line 537
    invoke-virtual {v0, v5}, Lׅ/zf0;->у(I)V

    .line 538
    .line 539
    .line 540
    sget-object v0, Lׅ/p20;->X1:Lׅ/ot1;

    .line 541
    .line 542
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 543
    .line 544
    .line 545
    sget-object v0, Lׅ/p20;->Y1:Lׅ/pt1;

    .line 546
    .line 547
    invoke-virtual {v0, v5}, Lׅ/zf0;->у(I)V

    .line 548
    .line 549
    .line 550
    sget-object v0, Lׅ/p20;->Z1:Lׅ/ot1;

    .line 551
    .line 552
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 553
    .line 554
    .line 555
    sget-object v0, Lׅ/p20;->Н:Lׅ/p20;

    .line 556
    .line 557
    invoke-virtual {v0, v5}, Lׅ/m30;->c(Z)V

    .line 558
    .line 559
    .line 560
    iget-object v0, v6, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 561
    .line 562
    check-cast v0, Lcom/maxmpz/widget/MsgBus;

    .line 563
    .line 564
    const/high16 v2, 0x42b40000    # 90.0f

    .line 565
    .line 566
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    const v4, 0x7f0d0470

    .line 571
    .line 572
    .line 573
    const/4 v5, -0x2

    .line 574
    invoke-interface {v0, v4, v5, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 575
    .line 576
    .line 577
    const v2, 0x3f4ccccd    # 0.8f

    .line 578
    .line 579
    .line 580
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 581
    .line 582
    .line 583
    move-result v2

    .line 584
    const v6, 0x7f0d0471

    .line 585
    .line 586
    .line 587
    invoke-interface {v0, v6, v5, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 588
    .line 589
    .line 590
    const v2, 0x461c4000    # 10000.0f

    .line 591
    .line 592
    .line 593
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    invoke-interface {v0, v4, v1, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 598
    .line 599
    .line 600
    const v2, 0x3f19999a    # 0.6f

    .line 601
    .line 602
    .line 603
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 604
    .line 605
    .line 606
    move-result v2

    .line 607
    invoke-interface {v0, v6, v1, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    return-void

    .line 611
    :pswitch_14
    check-cast v6, Lׅ/lo1;

    .line 612
    .line 613
    invoke-virtual {v6}, Lׅ/yq1;->f()V

    .line 614
    .line 615
    .line 616
    return-void

    .line 617
    :pswitch_15
    check-cast v6, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 618
    .line 619
    invoke-static {v4}, Lׅ/qz0;->Р(Z)Z

    .line 620
    .line 621
    .line 622
    move-result v0

    .line 623
    iput-boolean v0, v6, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 624
    .line 625
    return-void

    .line 626
    :pswitch_16
    check-cast v6, Lׅ/x10;

    .line 627
    .line 628
    invoke-virtual {v6, v5}, Lׅ/m30;->c(Z)V

    .line 629
    .line 630
    .line 631
    return-void

    .line 632
    :pswitch_17
    check-cast v6, Lׅ/bp1;

    .line 633
    .line 634
    iget-object v0, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 635
    .line 636
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    const-string v1, "__agg"

    .line 641
    .line 642
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    check-cast v0, Lׅ/m3;

    .line 647
    .line 648
    invoke-virtual {v0}, Lׅ/m3;->В()V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v6}, Lׅ/yq1;->f()V

    .line 652
    .line 653
    .line 654
    return-void

    .line 655
    :pswitch_18
    check-cast v6, Lׅ/no1;

    .line 656
    .line 657
    invoke-virtual {v6}, Lׅ/no1;->T()V

    .line 658
    .line 659
    .line 660
    return-void

    .line 661
    :pswitch_19
    check-cast v6, Lׅ/ko1;

    .line 662
    .line 663
    iget-object v0, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 664
    .line 665
    const v1, 0x7f0d015d

    .line 666
    .line 667
    .line 668
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    const v1, 0x7f0d005c

    .line 673
    .line 674
    .line 675
    invoke-interface {v0, v1, v5, v5, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 676
    .line 677
    .line 678
    return-void

    .line 679
    :pswitch_1a
    check-cast v6, Lׅ/jo1;

    .line 680
    .line 681
    iget-object v0, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 682
    .line 683
    const v1, 0x7f0d015c

    .line 684
    .line 685
    .line 686
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    const v1, 0x7f0d003c

    .line 691
    .line 692
    .line 693
    invoke-interface {v0, v1, v5, v5, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    return-void

    .line 697
    :pswitch_1b
    check-cast v6, Lcom/maxmpz/audioplayer/preference/RestorePlayUnlockerPurchasePref;

    .line 698
    .line 699
    sget v0, Lcom/maxmpz/audioplayer/preference/RestorePlayUnlockerPurchasePref;->k:I

    .line 700
    .line 701
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/preference/RestorePlayUnlockerPurchasePref;->X()V

    .line 702
    .line 703
    .line 704
    return-void

    .line 705
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
