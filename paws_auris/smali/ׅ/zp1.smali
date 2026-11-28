.class public final synthetic Lׅ/zp1;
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
    iput p1, p0, Lׅ/zp1;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/zp1;->A:Ljava/lang/Object;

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
    .locals 12

    .line 1
    iget v0, p0, Lׅ/zp1;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    iget-object v5, p0, Lׅ/zp1;->A:Ljava/lang/Object;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v5, Lׅ/s11;

    .line 13
    .line 14
    iget-object v0, v5, Lׅ/s11;->y:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/zy1;

    .line 17
    .line 18
    new-instance v1, Lׅ/X;

    .line 19
    .line 20
    const/16 v2, 0x13

    .line 21
    .line 22
    invoke-direct {v1, v2, v5}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    check-cast v0, Lׅ/zl1;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lׅ/zl1;->Х(Lׅ/yy1;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    check-cast v5, Lׅ/i;

    .line 32
    .line 33
    invoke-virtual {v5}, Lׅ/i;->у()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_1
    check-cast v5, Lcom/auris/audioplayer/preference/UberLevelPref;

    .line 38
    .line 39
    sget v0, Lcom/auris/audioplayer/preference/UberLevelPref;->l:I

    .line 40
    .line 41
    invoke-virtual {v5}, Lcom/auris/audioplayer/preference/UberLevelPref;->X()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_2
    check-cast v5, Lׅ/s22;

    .line 46
    .line 47
    const-string v0, "this$0"

    .line 48
    .line 49
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v5, Lׅ/s22;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v1, v5, Lׅ/s22;->B:Lׅ/lc0;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    iget-object v1, v5, Lׅ/s22;->В:Lׅ/w22;

    .line 64
    .line 65
    const-string v2, "tracerLite"

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, v1, Lׅ/w22;->x:Lׅ/ip1;

    .line 71
    .line 72
    iget-object v1, v1, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lkotlin/Lazy;

    .line 75
    .line 76
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lׅ/cy;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance v2, Lׅ/dy;

    .line 86
    .line 87
    const-string v3, "non_fatal"

    .line 88
    .line 89
    const-string v4, "max_non_fatals_per_session_reached"

    .line 90
    .line 91
    invoke-direct {v2, v3, v4, v0}, Lׅ/dy;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v1, v0}, Lׅ/cy;->В(Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_3
    check-cast v5, Lׅ/km0;

    .line 103
    .line 104
    iget-object v0, v5, Lׅ/km0;->A:Lׅ/gh0;

    .line 105
    .line 106
    iget-boolean v1, v5, Lׅ/km0;->Х:Z

    .line 107
    .line 108
    if-eqz v1, :cond_4

    .line 109
    .line 110
    if-nez v0, :cond_0

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_0
    invoke-virtual {v0}, Lׅ/gh0;->В()F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iget-boolean v0, v0, Lׅ/gh0;->A:Z

    .line 118
    .line 119
    if-nez v0, :cond_2

    .line 120
    .line 121
    iput v1, v5, Lׅ/km0;->х:F

    .line 122
    .line 123
    invoke-virtual {v5, v1, v4}, Lׅ/km0;->H(FZ)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_1

    .line 128
    .line 129
    iget-object v0, v5, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 130
    .line 131
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 132
    .line 133
    invoke-virtual {v0, v3, v3}, Lׅ/vj0;->р(ZZ)V

    .line 134
    .line 135
    .line 136
    :cond_1
    iget-object v0, v5, Lׅ/km0;->x:Lׅ/zp1;

    .line 137
    .line 138
    iget-object v1, v5, Lׅ/km0;->В:Lcom/auris/widget/list/PowerList;

    .line 139
    .line 140
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_2
    invoke-virtual {v5, v2, v4}, Lׅ/km0;->H(FZ)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_3

    .line 149
    .line 150
    iget-object v0, v5, Lׅ/km0;->y:Lcom/auris/widget/list/PowerList;

    .line 151
    .line 152
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 153
    .line 154
    invoke-virtual {v0, v3, v3}, Lׅ/vj0;->р(ZZ)V

    .line 155
    .line 156
    .line 157
    :cond_3
    iput v2, v5, Lׅ/km0;->х:F

    .line 158
    .line 159
    invoke-virtual {v5}, Lׅ/km0;->x()V

    .line 160
    .line 161
    .line 162
    :cond_4
    :goto_0
    return-void

    .line 163
    :pswitch_4
    check-cast v5, Lcom/google/android/material/appbar/MaterialToolbar;

    .line 164
    .line 165
    iget-object v0, v5, Lcom/google/android/material/appbar/MaterialToolbar;->s:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    :goto_1
    if-ge v4, v1, :cond_5

    .line 172
    .line 173
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    add-int/lit8 v4, v4, 0x1

    .line 178
    .line 179
    check-cast v2, Landroid/view/MenuItem;

    .line 180
    .line 181
    invoke-virtual {v5}, Lcom/google/android/material/appbar/MaterialToolbar;->K()Lׅ/ot0;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-interface {v2}, Landroid/view/MenuItem;->getItemId()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    invoke-virtual {v3, v2}, Lׅ/ot0;->removeItem(I)V

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_5
    invoke-virtual {v5}, Lcom/google/android/material/appbar/MaterialToolbar;->K()Lׅ/ot0;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5}, Lcom/google/android/material/appbar/MaterialToolbar;->у()Ljava/util/ArrayList;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    iget-object v1, v5, Lcom/google/android/material/appbar/MaterialToolbar;->r:Lׅ/ft0;

    .line 201
    .line 202
    new-instance v2, Lׅ/ty1;

    .line 203
    .line 204
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-direct {v2, v3}, Lׅ/ty1;-><init>(Landroid/content/Context;)V

    .line 209
    .line 210
    .line 211
    iget-object v1, v1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 214
    .line 215
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    if-eqz v2, :cond_6

    .line 224
    .line 225
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    check-cast v2, Lׅ/hu0;

    .line 230
    .line 231
    check-cast v2, Lׅ/w70;

    .line 232
    .line 233
    iget-object v2, v2, Lׅ/w70;->В:Landroidx/fragment/app/A;

    .line 234
    .line 235
    invoke-virtual {v2}, Landroidx/fragment/app/A;->К()Z

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_6
    invoke-virtual {v5}, Lcom/google/android/material/appbar/MaterialToolbar;->у()Ljava/util/ArrayList;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 244
    .line 245
    .line 246
    iput-object v1, v5, Lcom/google/android/material/appbar/MaterialToolbar;->s:Ljava/util/ArrayList;

    .line 247
    .line 248
    return-void

    .line 249
    :pswitch_5
    check-cast v5, Lׅ/xd0;

    .line 250
    .line 251
    iget-object v0, v5, Lׅ/xd0;->А:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v0, Landroid/os/Handler;

    .line 254
    .line 255
    iget-object v1, v5, Lׅ/xd0;->A:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v1, Lׅ/zp1;

    .line 258
    .line 259
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 260
    .line 261
    .line 262
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 263
    .line 264
    .line 265
    move-result-wide v0

    .line 266
    iput-wide v0, v5, Lׅ/xd0;->В:J

    .line 267
    .line 268
    iget-object v0, v5, Lׅ/xd0;->B:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v0, Lׅ/О;

    .line 271
    .line 272
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :pswitch_6
    check-cast v5, Lcom/auris/audioplayer/preference/SkinSeekbarOptionPreference;

    .line 277
    .line 278
    iget-object v0, v5, Lcom/auris/audioplayer/preference/SkinSeekbarOptionPreference;->f:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 279
    .line 280
    if-eqz v0, :cond_7

    .line 281
    .line 282
    invoke-virtual {v5}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    const-string v2, "__ThemeManager"

    .line 291
    .line 292
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    check-cast v1, Lׅ/wv1;

    .line 297
    .line 298
    iget-object v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 299
    .line 300
    iget v0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 301
    .line 302
    invoke-virtual {v1, v0, v2}, Lׅ/wv1;->р(ILjava/lang/String;)V

    .line 303
    .line 304
    .line 305
    :cond_7
    return-void

    .line 306
    :pswitch_7
    check-cast v5, Lcom/auris/audioplayer/preference/SettingsLicenseActivity;

    .line 307
    .line 308
    sget v0, Lcom/auris/audioplayer/preference/SettingsLicenseActivity;->X:I

    .line 309
    .line 310
    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    .line 311
    .line 312
    new-instance v0, Ljava/io/InputStreamReader;

    .line 313
    .line 314
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    const v3, 0x7f140007

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-direct {v0, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 326
    .line 327
    .line 328
    invoke-direct {v1, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 329
    .line 330
    .line 331
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 334
    .line 335
    .line 336
    :goto_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    if-eqz v2, :cond_8

    .line 341
    .line 342
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    const/16 v2, 0xa

    .line 346
    .line 347
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 348
    .line 349
    .line 350
    goto :goto_3

    .line 351
    :catchall_0
    move-exception v0

    .line 352
    move-object v2, v0

    .line 353
    goto :goto_4

    .line 354
    :cond_8
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 355
    .line 356
    .line 357
    goto :goto_6

    .line 358
    :goto_4
    :try_start_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 359
    .line 360
    .line 361
    goto :goto_5

    .line 362
    :catchall_1
    move-exception v0

    .line 363
    :try_start_4
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 364
    .line 365
    .line 366
    :goto_5
    throw v2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 367
    :catch_0
    const-string v0, ""

    .line 368
    .line 369
    :goto_6
    iget-object v1, v5, Lcom/auris/audioplayer/preference/SettingsLicenseActivity;->B:Landroid/os/Handler;

    .line 370
    .line 371
    new-instance v2, Lׅ/us1;

    .line 372
    .line 373
    const/4 v3, 0x7

    .line 374
    invoke-direct {v2, v5, v3, v0}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 378
    .line 379
    .line 380
    return-void

    .line 381
    :pswitch_8
    check-cast v5, Lׅ/yp1;

    .line 382
    .line 383
    invoke-virtual {v5}, Lׅ/js1;->e()V

    .line 384
    .line 385
    .line 386
    iget-object v0, v5, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 387
    .line 388
    const v1, 0x7f0d015b

    .line 389
    .line 390
    .line 391
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    const v1, 0x7f0d0049

    .line 396
    .line 397
    .line 398
    const-string v2, "settings"

    .line 399
    .line 400
    invoke-interface {v0, v1, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :pswitch_9
    check-cast v5, Lׅ/yp1;

    .line 405
    .line 406
    invoke-virtual {v5, v3}, Lׅ/js1;->q(Z)V

    .line 407
    .line 408
    .line 409
    iget-boolean v0, v5, Lׅ/js1;->С:Z

    .line 410
    .line 411
    if-eqz v0, :cond_9

    .line 412
    .line 413
    goto :goto_7

    .line 414
    :cond_9
    invoke-virtual {v5}, Lׅ/yp1;->Q()V

    .line 415
    .line 416
    .line 417
    :goto_7
    return-void

    .line 418
    :pswitch_a
    check-cast v5, Lׅ/xp1;

    .line 419
    .line 420
    invoke-virtual {v5, v3}, Lׅ/js1;->q(Z)V

    .line 421
    .line 422
    .line 423
    return-void

    .line 424
    :pswitch_b
    check-cast v5, Lׅ/yp1;

    .line 425
    .line 426
    iget-object v0, v5, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 427
    .line 428
    invoke-static {v0}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-virtual {v0}, Lׅ/y02;->х()V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v5, v3}, Lׅ/js1;->i(Z)V

    .line 436
    .line 437
    .line 438
    return-void

    .line 439
    :pswitch_c
    move-object v7, v5

    .line 440
    check-cast v7, Lׅ/yp1;

    .line 441
    .line 442
    iget-object v6, v7, Lׅ/js1;->О:Lcom/auris/widget/MsgBus;

    .line 443
    .line 444
    sget-object v0, Lׅ/b40;->s:Lׅ/av1;

    .line 445
    .line 446
    iget v9, v0, Lׅ/qg0;->А:I

    .line 447
    .line 448
    sget-object v0, Lׅ/b40;->t:Lׅ/av1;

    .line 449
    .line 450
    iget v10, v0, Lׅ/qg0;->А:I

    .line 451
    .line 452
    const/4 v11, 0x0

    .line 453
    const v8, 0x7f0d00d4

    .line 454
    .line 455
    .line 456
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    iget-object v6, v7, Lׅ/js1;->О:Lcom/auris/widget/MsgBus;

    .line 460
    .line 461
    sget-object v0, Lׅ/b40;->q:Lׅ/av1;

    .line 462
    .line 463
    iget v9, v0, Lׅ/qg0;->А:I

    .line 464
    .line 465
    sget-object v0, Lׅ/b40;->r:Lׅ/av1;

    .line 466
    .line 467
    iget v10, v0, Lׅ/qg0;->А:I

    .line 468
    .line 469
    const v8, 0x7f0d00d5

    .line 470
    .line 471
    .line 472
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    return-void

    .line 476
    :pswitch_d
    check-cast v5, Lׅ/yp1;

    .line 477
    .line 478
    invoke-virtual {v5}, Lׅ/js1;->a()V

    .line 479
    .line 480
    .line 481
    return-void

    .line 482
    :pswitch_e
    check-cast v5, Lׅ/ht1;

    .line 483
    .line 484
    sget-boolean v0, Lׅ/s41;->Х:Z

    .line 485
    .line 486
    if-nez v0, :cond_a

    .line 487
    .line 488
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 489
    .line 490
    if-nez v0, :cond_a

    .line 491
    .line 492
    sget-boolean v0, Lׅ/s41;->х:Z

    .line 493
    .line 494
    if-nez v0, :cond_a

    .line 495
    .line 496
    sget-boolean v0, Lׅ/s41;->А:Z

    .line 497
    .line 498
    if-eqz v0, :cond_b

    .line 499
    .line 500
    :cond_a
    sget-object v0, Lׅ/b40;->n0:Lׅ/xu1;

    .line 501
    .line 502
    invoke-virtual {v0, v4}, Lׅ/ih;->у(Z)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v5}, Lׅ/js1;->y()V

    .line 506
    .line 507
    .line 508
    :cond_b
    return-void

    .line 509
    :pswitch_f
    check-cast v5, Lׅ/yp1;

    .line 510
    .line 511
    sget-object v0, Lׅ/z30;->Н:Lׅ/pg0;

    .line 512
    .line 513
    invoke-virtual {v0, v1}, Lׅ/qg0;->у(I)V

    .line 514
    .line 515
    .line 516
    sget-object v0, Lׅ/z30;->INSTANCE:Lׅ/z30;

    .line 517
    .line 518
    invoke-virtual {v0, v4}, Lׅ/y40;->С(Z)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v5}, Lׅ/js1;->y()V

    .line 522
    .line 523
    .line 524
    return-void

    .line 525
    :pswitch_10
    check-cast v5, Lׅ/ur1;

    .line 526
    .line 527
    sget-object v0, Lׅ/b40;->V1:Lׅ/av1;

    .line 528
    .line 529
    invoke-virtual {v0, v4}, Lׅ/qg0;->у(I)V

    .line 530
    .line 531
    .line 532
    sget-object v0, Lׅ/b40;->W1:Lׅ/zu1;

    .line 533
    .line 534
    invoke-virtual {v0, v2}, Lׅ/t50;->у(F)V

    .line 535
    .line 536
    .line 537
    sget-object v0, Lׅ/b40;->X1:Lׅ/av1;

    .line 538
    .line 539
    invoke-virtual {v0, v4}, Lׅ/qg0;->у(I)V

    .line 540
    .line 541
    .line 542
    sget-object v0, Lׅ/b40;->Y1:Lׅ/zu1;

    .line 543
    .line 544
    invoke-virtual {v0, v2}, Lׅ/t50;->у(F)V

    .line 545
    .line 546
    .line 547
    sget-object v0, Lׅ/b40;->K:Lׅ/b40;

    .line 548
    .line 549
    invoke-virtual {v0, v4}, Lׅ/y40;->С(Z)V

    .line 550
    .line 551
    .line 552
    iget-object v0, v5, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 553
    .line 554
    check-cast v0, Lcom/auris/widget/MsgBus;

    .line 555
    .line 556
    const/high16 v2, 0x42b40000    # 90.0f

    .line 557
    .line 558
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 559
    .line 560
    .line 561
    move-result v2

    .line 562
    const v3, 0x7f0d0470

    .line 563
    .line 564
    .line 565
    const/4 v4, -0x2

    .line 566
    const/4 v5, 0x0

    .line 567
    invoke-interface {v0, v3, v4, v2, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 568
    .line 569
    .line 570
    const v2, 0x3f4ccccd    # 0.8f

    .line 571
    .line 572
    .line 573
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    const v6, 0x7f0d0471

    .line 578
    .line 579
    .line 580
    invoke-interface {v0, v6, v4, v2, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    const v2, 0x461c4000    # 10000.0f

    .line 584
    .line 585
    .line 586
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 587
    .line 588
    .line 589
    move-result v2

    .line 590
    invoke-interface {v0, v3, v1, v2, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 591
    .line 592
    .line 593
    const v2, 0x3f19999a    # 0.6f

    .line 594
    .line 595
    .line 596
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    invoke-interface {v0, v6, v1, v2, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    :pswitch_11
    check-cast v5, Lׅ/yp1;

    .line 605
    .line 606
    invoke-virtual {v5}, Lׅ/js1;->b()V

    .line 607
    .line 608
    .line 609
    return-void

    .line 610
    :pswitch_12
    check-cast v5, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 611
    .line 612
    invoke-static {v3}, Lׅ/u01;->Н(Z)Z

    .line 613
    .line 614
    .line 615
    move-result v0

    .line 616
    iput-boolean v0, v5, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 617
    .line 618
    return-void

    .line 619
    :pswitch_13
    check-cast v5, Lׅ/j30;

    .line 620
    .line 621
    invoke-virtual {v5, v4}, Lׅ/y40;->С(Z)V

    .line 622
    .line 623
    .line 624
    return-void

    .line 625
    :pswitch_14
    check-cast v5, Lׅ/pq1;

    .line 626
    .line 627
    iget-object v0, v5, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 628
    .line 629
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    const-string v1, "__agg"

    .line 634
    .line 635
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    check-cast v0, Lׅ/o3;

    .line 640
    .line 641
    invoke-virtual {v0}, Lׅ/o3;->В()V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v5}, Lׅ/js1;->b()V

    .line 645
    .line 646
    .line 647
    return-void

    .line 648
    :pswitch_15
    check-cast v5, Lׅ/bq1;

    .line 649
    .line 650
    invoke-virtual {v5}, Lׅ/bq1;->N()V

    .line 651
    .line 652
    .line 653
    return-void

    .line 654
    nop

    .line 655
    :pswitch_data_0
    .packed-switch 0x0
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
