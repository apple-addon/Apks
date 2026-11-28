.class public final synthetic Lׅ/u70;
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
    iput p1, p0, Lׅ/u70;->B:I

    iput-object p2, p0, Lׅ/u70;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/kw0;Lׅ/iw0;)V
    .locals 0

    .line 2
    const/16 p1, 0x10

    iput p1, p0, Lׅ/u70;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/u70;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/u70;->B:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    const-string v4, ""

    .line 8
    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    iget-object v9, v1, Lׅ/u70;->A:Ljava/lang/Object;

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v9, Lׅ/xp1;

    .line 19
    .line 20
    iget-object v0, v9, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 21
    .line 22
    const v2, 0x7f0d015d

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v2, 0x7f0d005c

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v2, v8, v8, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_0
    check-cast v9, Lׅ/wp1;

    .line 37
    .line 38
    iget-object v0, v9, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    const v2, 0x7f0d015c

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v2, 0x7f0d003c

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v2, v8, v8, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_1
    check-cast v9, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;

    .line 55
    .line 56
    sget v0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->k:I

    .line 57
    .line 58
    invoke-virtual {v9}, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->X()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_2
    check-cast v9, Lׅ/d91;

    .line 63
    .line 64
    iget-object v0, v9, Lׅ/d91;->K:Lׅ/sk0;

    .line 65
    .line 66
    iget v2, v9, Lׅ/d91;->A:I

    .line 67
    .line 68
    if-nez v2, :cond_0

    .line 69
    .line 70
    iput-boolean v7, v9, Lׅ/d91;->X:Z

    .line 71
    .line 72
    sget-object v2, Lׅ/ik0;->ON_PAUSE:Lׅ/ik0;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Lׅ/sk0;->х(Lׅ/ik0;)V

    .line 75
    .line 76
    .line 77
    :cond_0
    iget v2, v9, Lׅ/d91;->B:I

    .line 78
    .line 79
    if-nez v2, :cond_1

    .line 80
    .line 81
    iget-boolean v2, v9, Lׅ/d91;->X:Z

    .line 82
    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    sget-object v2, Lׅ/ik0;->ON_STOP:Lׅ/ik0;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Lׅ/sk0;->х(Lׅ/ik0;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v7, v9, Lׅ/d91;->x:Z

    .line 91
    .line 92
    :cond_1
    return-void

    .line 93
    :pswitch_3
    check-cast v9, Lׅ/uz0;

    .line 94
    .line 95
    invoke-virtual {v9}, Lׅ/uz0;->invoke()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_4
    check-cast v9, Landroid/widget/ListView;

    .line 100
    .line 101
    invoke-virtual {v9, v7}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_5
    check-cast v9, Lׅ/p31;

    .line 106
    .line 107
    invoke-virtual {v9}, Lׅ/p31;->O()V

    .line 108
    .line 109
    .line 110
    iput-boolean v7, v9, Lׅ/p31;->J:Z

    .line 111
    .line 112
    invoke-virtual {v9, v7, v8, v7}, Lׅ/p31;->H(IZZ)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_6
    check-cast v9, Lׅ/f52;

    .line 117
    .line 118
    iget-boolean v0, v9, Lׅ/f52;->А:Z

    .line 119
    .line 120
    if-eqz v0, :cond_2

    .line 121
    .line 122
    iput-boolean v8, v9, Lׅ/f52;->А:Z

    .line 123
    .line 124
    iget-object v0, v9, Lׅ/f52;->B:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v0, v9}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 131
    .line 132
    const-string v2, "bindService must be called before unbind"

    .line 133
    .line 134
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw v0

    .line 138
    :pswitch_7
    check-cast v9, Lׅ/c21;

    .line 139
    .line 140
    iget-boolean v0, v9, Lׅ/c21;->P:Z

    .line 141
    .line 142
    if-eqz v0, :cond_5

    .line 143
    .line 144
    iget-object v0, v9, Lׅ/c21;->H:Lׅ/g21;

    .line 145
    .line 146
    iget-object v2, v0, Lׅ/g21;->А:Lׅ/x8;

    .line 147
    .line 148
    iget-object v3, v0, Lׅ/g21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 149
    .line 150
    invoke-static {v3}, Lׅ/i21;->Х(Lcom/auris/audioplayer/player/PlayerService;)Lׅ/q52;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    if-eqz v3, :cond_3

    .line 155
    .line 156
    iget-object v6, v3, Lׅ/q52;->B:Ljava/lang/String;

    .line 157
    .line 158
    :cond_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    const-string v4, "onExclusiveUsbOutputFailed failedDevicePath=>"

    .line 161
    .line 162
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const-string v4, "PSRouterUsbExclusiveLock"

    .line 173
    .line 174
    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    iput-object v6, v0, Lׅ/g21;->A:Ljava/lang/String;

    .line 178
    .line 179
    if-nez v6, :cond_4

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_4
    invoke-virtual {v2, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 186
    .line 187
    .line 188
    :cond_5
    :goto_0
    return-void

    .line 189
    :pswitch_8
    check-cast v9, Lcom/auris/audioplayer/processing/Pipeline2;

    .line 190
    .line 191
    invoke-virtual {v9, v8}, Lcom/auris/audioplayer/processing/Pipeline2;->a(I)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :pswitch_9
    check-cast v9, Lׅ/p11;

    .line 196
    .line 197
    iget-object v2, v9, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 198
    .line 199
    iget-boolean v0, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->r:Z

    .line 200
    .line 201
    if-nez v0, :cond_9

    .line 202
    .line 203
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eq v0, v7, :cond_8

    .line 208
    .line 209
    iget-object v10, v9, Lׅ/p11;->X:Lׅ/ft0;

    .line 210
    .line 211
    if-eq v0, v7, :cond_8

    .line 212
    .line 213
    if-eqz v10, :cond_8

    .line 214
    .line 215
    :try_start_0
    invoke-virtual {v9, v6, v8}, Lׅ/p11;->B(Lׅ/z22;Z)Landroid/support/v4/media/session/х;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    if-eqz v0, :cond_7

    .line 220
    .line 221
    if-eq v0, v7, :cond_6

    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_6
    const/4 v3, 0x3

    .line 225
    :cond_7
    :goto_1
    iget-object v0, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 226
    .line 227
    invoke-virtual {v0, v6}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    int-to-long v12, v0

    .line 232
    invoke-virtual {v9}, Lׅ/p11;->A()F

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    invoke-virtual {v11, v3, v12, v13, v0}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 237
    .line 238
    .line 239
    iput v8, v11, Landroid/support/v4/media/session/х;->Х:I

    .line 240
    .line 241
    iput-object v6, v11, Landroid/support/v4/media/session/х;->X:Ljava/lang/CharSequence;

    .line 242
    .line 243
    invoke-virtual {v11}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    iput-object v0, v9, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 248
    .line 249
    invoke-virtual {v10, v0}, Lׅ/ft0;->G(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :catchall_0
    move-exception v0

    .line 254
    const-string v3, "PSMediaSessionHelper"

    .line 255
    .line 256
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 257
    .line 258
    .line 259
    :cond_8
    :goto_2
    iget-object v0, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 260
    .line 261
    invoke-virtual {v0}, Lׅ/p21;->Х()Lׅ/z22;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    if-eqz v2, :cond_9

    .line 266
    .line 267
    iget-object v0, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 268
    .line 269
    iget-object v3, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 270
    .line 271
    if-eqz v3, :cond_9

    .line 272
    .line 273
    invoke-virtual {v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 278
    .line 279
    invoke-virtual {v0, v2}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    const/16 v5, 0xb

    .line 284
    .line 285
    invoke-virtual {v3, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v5, v8, v0, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    int-to-long v4, v4

    .line 293
    invoke-virtual {v3, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 294
    .line 295
    .line 296
    :cond_9
    return-void

    .line 297
    :pswitch_a
    check-cast v9, Lׅ/gx0;

    .line 298
    .line 299
    iget-object v0, v9, Lׅ/gx0;->D:Lcom/auris/widget/player/NavbarExtension;

    .line 300
    .line 301
    if-eqz v0, :cond_a

    .line 302
    .line 303
    invoke-virtual {v0, v8, v8}, Lcom/auris/widget/player/NavbarExtension;->d(ZZ)V

    .line 304
    .line 305
    .line 306
    :cond_a
    return-void

    .line 307
    :pswitch_b
    check-cast v9, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 308
    .line 309
    sget-boolean v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 310
    .line 311
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-virtual {v0, v8}, Lcom/auris/widget/base/DialogBehavior;->O(Z)V

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :pswitch_c
    check-cast v9, Lׅ/iw0;

    .line 324
    .line 325
    invoke-static {v9, v8}, Lׅ/kw0;->K(Lׅ/iw0;Z)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :pswitch_d
    check-cast v9, Lׅ/yv0;

    .line 330
    .line 331
    invoke-virtual {v9, v8}, Lׅ/yv0;->А(Z)V

    .line 332
    .line 333
    .line 334
    return-void

    .line 335
    :pswitch_e
    check-cast v9, Lׅ/ls0;

    .line 336
    .line 337
    invoke-virtual {v9}, Lׅ/ls0;->В()V

    .line 338
    .line 339
    .line 340
    return-void

    .line 341
    :pswitch_f
    check-cast v9, Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 342
    .line 343
    sget v0, Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;->I:I

    .line 344
    .line 345
    invoke-virtual {v9, v7}, Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;->K(Z)V

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :pswitch_10
    check-cast v9, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;

    .line 350
    .line 351
    invoke-virtual {v9}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->W1()V

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :pswitch_11
    check-cast v9, Lׅ/lr0;

    .line 356
    .line 357
    iput v2, v9, Lׅ/lr0;->H:I

    .line 358
    .line 359
    return-void

    .line 360
    :pswitch_12
    check-cast v9, Lcom/auris/widget/base/MarqueeFastTextView;

    .line 361
    .line 362
    sget v0, Lcom/auris/widget/base/MarqueeFastTextView;->H0:I

    .line 363
    .line 364
    invoke-virtual {v9}, Lcom/auris/widget/base/MarqueeFastTextView;->Z()V

    .line 365
    .line 366
    .line 367
    return-void

    .line 368
    :pswitch_13
    check-cast v9, Lcom/auris/audioplayer/MainActivity;

    .line 369
    .line 370
    sget-object v0, Lcom/auris/audioplayer/MainActivity;->Companion:Lׅ/tp0;

    .line 371
    .line 372
    :try_start_1
    new-instance v0, Landroid/content/Intent;

    .line 373
    .line 374
    const-string v2, "com.auris.audioplayer.API_COMMAND"

    .line 375
    .line 376
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v9}, Lׅ/yu0;->C(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    const-string v2, "cmd"

    .line 388
    .line 389
    invoke-virtual {v0, v2, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-virtual {v9, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 394
    .line 395
    .line 396
    goto :goto_3

    .line 397
    :catchall_1
    move-exception v0

    .line 398
    const-string v2, "MainActivity"

    .line 399
    .line 400
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 401
    .line 402
    .line 403
    :goto_3
    return-void

    .line 404
    :pswitch_14
    check-cast v9, Lcom/auris/widget/player/list/LyricsItemView;

    .line 405
    .line 406
    sget v0, Lcom/auris/widget/player/list/LyricsItemView;->G:I

    .line 407
    .line 408
    invoke-virtual {v9, v8}, Landroid/view/View;->setPressed(Z)V

    .line 409
    .line 410
    .line 411
    return-void

    .line 412
    :pswitch_15
    check-cast v9, Lׅ/jm0;

    .line 413
    .line 414
    iget-boolean v0, v9, Lׅ/jm0;->С:Z

    .line 415
    .line 416
    if-eqz v0, :cond_b

    .line 417
    .line 418
    invoke-virtual {v9}, Lׅ/jm0;->B()V

    .line 419
    .line 420
    .line 421
    :cond_b
    return-void

    .line 422
    :pswitch_16
    check-cast v9, Lcom/auris/widget/list/ListScrollerView;

    .line 423
    .line 424
    invoke-static {v9}, Lcom/auris/widget/list/ListScrollerView;->о(Lcom/auris/widget/list/ListScrollerView;)V

    .line 425
    .line 426
    .line 427
    return-void

    .line 428
    :pswitch_17
    check-cast v9, Lcom/auris/widget/app/IntentActionButton;

    .line 429
    .line 430
    sget v0, Lcom/auris/widget/app/IntentActionButton;->C0:I

    .line 431
    .line 432
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 433
    .line 434
    .line 435
    :try_start_2
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 440
    .line 441
    .line 442
    move-result-object v10

    .line 443
    iget-object v0, v9, Lcom/auris/widget/app/IntentActionButton;->A0:Ljava/lang/String;

    .line 444
    .line 445
    iget-object v12, v9, Lcom/auris/widget/app/IntentActionButton;->z0:Ljava/lang/String;

    .line 446
    .line 447
    if-eqz v0, :cond_c

    .line 448
    .line 449
    invoke-static {v10, v0}, Lcom/auris/widget/app/В;->X(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName;

    .line 450
    .line 451
    .line 452
    move-result-object v6

    .line 453
    :cond_c
    move-object v11, v6

    .line 454
    if-nez v11, :cond_d

    .line 455
    .line 456
    if-eqz v12, :cond_e

    .line 457
    .line 458
    :cond_d
    const/4 v13, 0x0

    .line 459
    const/4 v14, 0x0

    .line 460
    const/4 v15, 0x0

    .line 461
    const/16 v16, 0x0

    .line 462
    .line 463
    const/16 v17, 0x0

    .line 464
    .line 465
    invoke-static/range {v10 .. v17}, Lcom/auris/widget/app/В;->y(Landroid/content/Context;Landroid/content/ComponentName;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 466
    .line 467
    .line 468
    goto :goto_4

    .line 469
    :catchall_2
    move-exception v0

    .line 470
    const-string v2, "IntentActionButton"

    .line 471
    .line 472
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 473
    .line 474
    .line 475
    :cond_e
    :goto_4
    return-void

    .line 476
    :pswitch_18
    check-cast v9, Lׅ/cf0;

    .line 477
    .line 478
    iget-object v0, v9, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 479
    .line 480
    if-eqz v0, :cond_f

    .line 481
    .line 482
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toNormal()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 483
    .line 484
    .line 485
    :cond_f
    return-void

    .line 486
    :pswitch_19
    check-cast v9, Lcom/auris/widget/base/LoadableBehavior;

    .line 487
    .line 488
    invoke-virtual {v9}, Lcom/auris/widget/base/LoadableBehavior;->х()V

    .line 489
    .line 490
    .line 491
    return-void

    .line 492
    :pswitch_1a
    check-cast v9, Lׅ/sa0;

    .line 493
    .line 494
    iget-object v0, v9, Lׅ/hc;->K:Lׅ/qo1;

    .line 495
    .line 496
    if-nez v0, :cond_10

    .line 497
    .line 498
    goto/16 :goto_e

    .line 499
    .line 500
    :cond_10
    iget v4, v9, Lׅ/hc;->y:I

    .line 501
    .line 502
    if-eq v4, v3, :cond_11

    .line 503
    .line 504
    goto/16 :goto_e

    .line 505
    .line 506
    :cond_11
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 507
    .line 508
    .line 509
    move-result-wide v10

    .line 510
    iget-wide v12, v9, Lׅ/sa0;->k:J

    .line 511
    .line 512
    sub-long v12, v10, v12

    .line 513
    .line 514
    iput-wide v10, v9, Lׅ/sa0;->k:J

    .line 515
    .line 516
    iget v4, v9, Lׅ/sa0;->j:F

    .line 517
    .line 518
    long-to-float v6, v12

    .line 519
    mul-float v4, v4, v6

    .line 520
    .line 521
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 522
    .line 523
    div-float/2addr v4, v6

    .line 524
    instance-of v6, v0, Lׅ/t71;

    .line 525
    .line 526
    const/4 v10, 0x0

    .line 527
    if-eqz v6, :cond_14

    .line 528
    .line 529
    move-object v6, v0

    .line 530
    check-cast v6, Lׅ/t71;

    .line 531
    .line 532
    invoke-interface {v6}, Lׅ/t71;->х()I

    .line 533
    .line 534
    .line 535
    move-result v6

    .line 536
    if-lez v6, :cond_12

    .line 537
    .line 538
    iget v11, v9, Lׅ/sa0;->j:F

    .line 539
    .line 540
    cmpl-float v11, v11, v10

    .line 541
    .line 542
    if-gtz v11, :cond_13

    .line 543
    .line 544
    :cond_12
    if-gez v6, :cond_14

    .line 545
    .line 546
    iget v6, v9, Lׅ/sa0;->j:F

    .line 547
    .line 548
    cmpg-float v6, v6, v10

    .line 549
    .line 550
    if-gez v6, :cond_14

    .line 551
    .line 552
    :cond_13
    invoke-virtual {v9}, Lׅ/sa0;->o()V

    .line 553
    .line 554
    .line 555
    goto/16 :goto_e

    .line 556
    .line 557
    :cond_14
    iget-boolean v6, v9, Lׅ/hc;->x:Z

    .line 558
    .line 559
    if-eqz v6, :cond_15

    .line 560
    .line 561
    goto :goto_5

    .line 562
    :cond_15
    move v10, v4

    .line 563
    const/4 v4, 0x0

    .line 564
    :goto_5
    iget-object v6, v9, Lׅ/sa0;->m:Lׅ/h0;

    .line 565
    .line 566
    if-eqz v6, :cond_16

    .line 567
    .line 568
    iget-object v11, v6, Lׅ/rj0;->y:Lׅ/i61;

    .line 569
    .line 570
    iget-wide v12, v11, Lׅ/i61;->B:D

    .line 571
    .line 572
    iget-wide v14, v11, Lׅ/i61;->В:D

    .line 573
    .line 574
    goto :goto_6

    .line 575
    :cond_16
    const-wide/16 v12, 0x0

    .line 576
    .line 577
    move-wide v14, v12

    .line 578
    :goto_6
    invoke-interface {v0, v4, v10, v8}, Lׅ/qo1;->e(FFZ)Z

    .line 579
    .line 580
    .line 581
    move-result v11

    .line 582
    if-eqz v11, :cond_25

    .line 583
    .line 584
    if-eqz v6, :cond_17

    .line 585
    .line 586
    iget-object v4, v6, Lׅ/rj0;->y:Lׅ/i61;

    .line 587
    .line 588
    iget-wide v10, v4, Lׅ/i61;->B:D

    .line 589
    .line 590
    sub-double/2addr v10, v12

    .line 591
    iget-wide v12, v4, Lׅ/i61;->В:D

    .line 592
    .line 593
    sub-double/2addr v12, v14

    .line 594
    double-to-float v10, v10

    .line 595
    double-to-float v4, v12

    .line 596
    :cond_17
    iget-object v11, v9, Lׅ/sa0;->l:Lׅ/kw0;

    .line 597
    .line 598
    if-eqz v11, :cond_24

    .line 599
    .line 600
    iget-object v6, v11, Lׅ/kw0;->B:Lׅ/h0;

    .line 601
    .line 602
    iget-object v12, v11, Lׅ/kw0;->x:Lׅ/iw0;

    .line 603
    .line 604
    if-eqz v12, :cond_24

    .line 605
    .line 606
    iget v13, v12, Lׅ/iw0;->c:F

    .line 607
    .line 608
    invoke-virtual {v6}, Lׅ/h0;->S()Z

    .line 609
    .line 610
    .line 611
    move-result v14

    .line 612
    if-eqz v14, :cond_18

    .line 613
    .line 614
    move v14, v10

    .line 615
    goto :goto_7

    .line 616
    :cond_18
    move v14, v4

    .line 617
    :goto_7
    add-float/2addr v13, v14

    .line 618
    iput v13, v12, Lׅ/iw0;->c:F

    .line 619
    .line 620
    invoke-static {v13}, Lkotlin/math/MathKt;->А(F)I

    .line 621
    .line 622
    .line 623
    move-result v13

    .line 624
    iget v14, v12, Lׅ/iw0;->c:F

    .line 625
    .line 626
    int-to-float v15, v13

    .line 627
    sub-float/2addr v14, v15

    .line 628
    iput v14, v12, Lׅ/iw0;->c:F

    .line 629
    .line 630
    invoke-virtual {v6}, Lׅ/h0;->S()Z

    .line 631
    .line 632
    .line 633
    move-result v14

    .line 634
    if-eqz v14, :cond_19

    .line 635
    .line 636
    move v15, v13

    .line 637
    const/4 v14, 0x0

    .line 638
    goto :goto_8

    .line 639
    :cond_19
    move v14, v13

    .line 640
    const/4 v15, 0x0

    .line 641
    :goto_8
    if-eqz v13, :cond_23

    .line 642
    .line 643
    iget v13, v12, Lׅ/iw0;->у:I

    .line 644
    .line 645
    if-eqz v13, :cond_24

    .line 646
    .line 647
    if-eq v13, v5, :cond_1a

    .line 648
    .line 649
    const/4 v2, 0x4

    .line 650
    if-eq v13, v2, :cond_24

    .line 651
    .line 652
    goto :goto_c

    .line 653
    :cond_1a
    iget-object v5, v6, Lׅ/rj0;->B:Lׅ/u9;

    .line 654
    .line 655
    iget v5, v5, Lׅ/u9;->В:I

    .line 656
    .line 657
    if-ne v5, v2, :cond_1b

    .line 658
    .line 659
    goto :goto_d

    .line 660
    :cond_1b
    if-nez v5, :cond_1c

    .line 661
    .line 662
    goto :goto_9

    .line 663
    :cond_1c
    const/4 v7, 0x0

    .line 664
    :goto_9
    iget-object v2, v6, Lׅ/h0;->O:Lׅ/el;

    .line 665
    .line 666
    if-eqz v2, :cond_1e

    .line 667
    .line 668
    iget-object v2, v2, Lׅ/el;->H:[Lׅ/x61;

    .line 669
    .line 670
    array-length v5, v2

    .line 671
    const/4 v13, 0x0

    .line 672
    :goto_a
    if-ge v13, v5, :cond_1e

    .line 673
    .line 674
    aget-object v3, v2, v13

    .line 675
    .line 676
    if-eqz v3, :cond_1d

    .line 677
    .line 678
    invoke-virtual {v3, v7}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 679
    .line 680
    .line 681
    move-result-object v3

    .line 682
    if-eqz v3, :cond_1d

    .line 683
    .line 684
    invoke-virtual {v3}, Lׅ/sj0;->A()Z

    .line 685
    .line 686
    .line 687
    move-result v16

    .line 688
    if-nez v16, :cond_1d

    .line 689
    .line 690
    invoke-virtual {v3, v14, v15}, Lׅ/sj0;->Х(II)V

    .line 691
    .line 692
    .line 693
    :cond_1d
    add-int/lit8 v13, v13, 0x1

    .line 694
    .line 695
    const/4 v3, 0x2

    .line 696
    goto :goto_a

    .line 697
    :cond_1e
    invoke-static {v6}, Lׅ/yu0;->с(Lׅ/rj0;)Lׅ/n82;

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    if-eqz v2, :cond_23

    .line 702
    .line 703
    iget-object v2, v2, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 704
    .line 705
    check-cast v2, [Lׅ/x61;

    .line 706
    .line 707
    array-length v3, v2

    .line 708
    const/4 v5, 0x0

    .line 709
    :goto_b
    if-ge v5, v3, :cond_23

    .line 710
    .line 711
    aget-object v6, v2, v5

    .line 712
    .line 713
    if-eqz v6, :cond_22

    .line 714
    .line 715
    iget-boolean v13, v6, Lׅ/x61;->x:Z

    .line 716
    .line 717
    if-nez v13, :cond_22

    .line 718
    .line 719
    invoke-virtual {v6, v7}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 720
    .line 721
    .line 722
    move-result-object v13

    .line 723
    if-eqz v13, :cond_1f

    .line 724
    .line 725
    invoke-virtual {v13}, Lׅ/sj0;->A()Z

    .line 726
    .line 727
    .line 728
    move-result v16

    .line 729
    if-eqz v16, :cond_21

    .line 730
    .line 731
    :cond_1f
    xor-int/lit8 v13, v7, 0x1

    .line 732
    .line 733
    invoke-virtual {v6, v13}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 734
    .line 735
    .line 736
    move-result-object v13

    .line 737
    invoke-virtual {v6, v7}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 738
    .line 739
    .line 740
    move-result-object v6

    .line 741
    if-eqz v13, :cond_20

    .line 742
    .line 743
    invoke-virtual {v6, v13}, Lׅ/sj0;->В(Lׅ/sj0;)V

    .line 744
    .line 745
    .line 746
    :cond_20
    move-object v13, v6

    .line 747
    :cond_21
    invoke-virtual {v13, v14, v15}, Lׅ/sj0;->Х(II)V

    .line 748
    .line 749
    .line 750
    :cond_22
    add-int/lit8 v5, v5, 0x1

    .line 751
    .line 752
    goto :goto_b

    .line 753
    :cond_23
    :goto_c
    iget-object v13, v12, Lׅ/iw0;->В:Lcom/auris/widget/list/PowerList;

    .line 754
    .line 755
    const/4 v15, 0x0

    .line 756
    const/16 v16, 0x1

    .line 757
    .line 758
    const/4 v14, 0x0

    .line 759
    invoke-virtual/range {v11 .. v16}, Lׅ/kw0;->y(Lׅ/iw0;Lcom/auris/widget/list/PowerList;FFZ)V

    .line 760
    .line 761
    .line 762
    :cond_24
    :goto_d
    invoke-interface {v0, v4, v10, v8}, Lׅ/qo1;->j(FFZ)V

    .line 763
    .line 764
    .line 765
    :cond_25
    iget v0, v9, Lׅ/hc;->y:I

    .line 766
    .line 767
    const/4 v2, 0x2

    .line 768
    if-ne v0, v2, :cond_26

    .line 769
    .line 770
    iget-object v0, v9, Lׅ/sa0;->n:Lׅ/u70;

    .line 771
    .line 772
    iget-object v2, v9, Lׅ/hc;->K:Lׅ/qo1;

    .line 773
    .line 774
    if-eqz v2, :cond_26

    .line 775
    .line 776
    invoke-interface {v2, v0}, Lׅ/o22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 777
    .line 778
    .line 779
    :cond_26
    :goto_e
    return-void

    .line 780
    :pswitch_1b
    check-cast v9, Lׅ/aa0;

    .line 781
    .line 782
    invoke-virtual {v9}, Lׅ/aa0;->К()V

    .line 783
    .line 784
    .line 785
    return-void

    .line 786
    :pswitch_1c
    check-cast v9, Landroidx/fragment/app/A;

    .line 787
    .line 788
    iget-object v0, v9, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 789
    .line 790
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 791
    .line 792
    .line 793
    move-result v2

    .line 794
    :goto_f
    if-ge v8, v2, :cond_27

    .line 795
    .line 796
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v3

    .line 800
    add-int/lit8 v8, v8, 0x1

    .line 801
    .line 802
    check-cast v3, Lׅ/z70;

    .line 803
    .line 804
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 805
    .line 806
    .line 807
    goto :goto_f

    .line 808
    :cond_27
    return-void

    .line 809
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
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
