.class public final Lׅ/eu0;
.super Landroid/os/Handler;
.source "_"

# interfaces
.implements Lׅ/zn0;


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Looper;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/eu0;->B:I

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Looper;Lcom/maxmpz/milk/MilkRenderer;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/eu0;->B:I

    .line 2
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 3
    iput-object p2, p0, Lׅ/eu0;->X:Ljava/lang/Object;

    .line 4
    iput-boolean p3, p0, Lׅ/eu0;->A:Z

    return-void
.end method


# virtual methods
.method public B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/eu0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;

    .line 4
    .line 5
    const-string p2, "MusixmatchLyricsHelper"

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const-string p1, "!act"

    .line 10
    .line 11
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    :try_start_0
    new-instance p3, Landroid/content/Intent;

    .line 16
    .line 17
    const-string p4, "android.intent.action.VIEW"

    .line 18
    .line 19
    invoke-direct {p3, p4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p4, "com.musixmatch.android.lyrify"

    .line 23
    .line 24
    invoke-virtual {p3, p4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    const-string p4, "mxm://view/nowplaying"

    .line 28
    .line 29
    invoke-static {p4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    invoke-virtual {p3, p4}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p3}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p3

    .line 41
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-static {p1, p4, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 51
    .line 52
    .line 53
    const-string p1, ""

    .line 54
    .line 55
    invoke-static {p2, p1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/eu0;->B:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-boolean v2, v0, Lׅ/eu0;->A:Z

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/eu0;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, Lcom/maxmpz/milk/MilkRenderer;

    .line 19
    .line 20
    const-string v4, "MilkRenderer"

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v3, "msg for null renderer="

    .line 27
    .line 28
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    goto/16 :goto_7

    .line 42
    .line 43
    :cond_0
    iget-object v5, v3, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 44
    .line 45
    iget-object v6, v3, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 46
    .line 47
    iget v7, v1, Landroid/os/Message;->what:I

    .line 48
    .line 49
    const/4 v8, -0x1

    .line 50
    if-eq v7, v8, :cond_13

    .line 51
    .line 52
    const/4 v12, 0x1

    .line 53
    if-eq v7, v12, :cond_f

    .line 54
    .line 55
    const/4 v4, 0x2

    .line 56
    if-eq v7, v4, :cond_e

    .line 57
    .line 58
    const/4 v4, 0x3

    .line 59
    const/4 v8, 0x0

    .line 60
    if-eq v7, v4, :cond_d

    .line 61
    .line 62
    const/4 v4, 0x4

    .line 63
    if-eq v7, v4, :cond_2

    .line 64
    .line 65
    const/4 v9, 0x5

    .line 66
    if-ne v7, v9, :cond_1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 70
    .line 71
    new-instance v3, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    const-string v4, "bad msg="

    .line 74
    .line 75
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v2

    .line 89
    :cond_2
    :goto_0
    if-ne v7, v4, :cond_3

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const/4 v12, 0x0

    .line 93
    :goto_1
    iget-object v4, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 94
    .line 95
    instance-of v7, v4, Lׅ/du0;

    .line 96
    .line 97
    if-eqz v7, :cond_7

    .line 98
    .line 99
    check-cast v4, Lׅ/du0;

    .line 100
    .line 101
    if-eqz v12, :cond_4

    .line 102
    .line 103
    iget-object v7, v3, Lcom/maxmpz/milk/MilkRenderer;->P:Ljava/util/concurrent/atomic/AtomicReference;

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    iget-object v7, v3, Lcom/maxmpz/milk/MilkRenderer;->р:Ljava/util/concurrent/atomic/AtomicReference;

    .line 107
    .line 108
    :cond_5
    :goto_2
    invoke-virtual {v7, v4, v8}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    if-eq v9, v4, :cond_5

    .line 120
    .line 121
    goto/16 :goto_7

    .line 122
    .line 123
    :cond_7
    :goto_3
    iget v4, v1, Landroid/os/Message;->arg1:I

    .line 124
    .line 125
    iget v7, v1, Landroid/os/Message;->arg2:I

    .line 126
    .line 127
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 128
    .line 129
    if-nez v1, :cond_8

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_8
    instance-of v9, v1, Lׅ/du0;

    .line 133
    .line 134
    if-eqz v9, :cond_a

    .line 135
    .line 136
    check-cast v1, Lׅ/du0;

    .line 137
    .line 138
    iget-object v9, v1, Lׅ/du0;->В:Lׅ/bm;

    .line 139
    .line 140
    if-eqz v9, :cond_9

    .line 141
    .line 142
    move-object v8, v9

    .line 143
    :cond_9
    iget-object v1, v1, Lׅ/du0;->B:Lׅ/rt0;

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_a
    :goto_4
    sget-object v1, Lׅ/rt0;->A:Lׅ/rt0;

    .line 147
    .line 148
    :goto_5
    invoke-virtual {v6, v8, v1}, Lcom/maxmpz/milk/MilkLoader;->A(Lׅ/bm;Lׅ/rt0;)Lcom/maxmpz/milk/В;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_15

    .line 153
    .line 154
    if-eqz v2, :cond_c

    .line 155
    .line 156
    if-eqz v12, :cond_b

    .line 157
    .line 158
    const/16 v2, 0xe

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_b
    const/16 v2, 0xf

    .line 162
    .line 163
    :goto_6
    invoke-virtual {v5, v2, v4, v7, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_7

    .line 171
    .line 172
    :cond_c
    invoke-virtual {v3, v1, v12, v4, v7}, Lcom/maxmpz/milk/MilkRenderer;->Р(Lcom/maxmpz/milk/В;ZII)V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_7

    .line 176
    .line 177
    :cond_d
    invoke-virtual {v6}, Lcom/maxmpz/milk/MilkLoader;->Х()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iput-object v8, v0, Lׅ/eu0;->X:Ljava/lang/Object;

    .line 184
    .line 185
    if-eqz v2, :cond_15

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v1}, Landroid/os/Looper;->quit()V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :cond_e
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v1, Ljava/lang/Long;

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 201
    .line 202
    .line 203
    move-result-wide v1

    .line 204
    iget-object v3, v3, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 205
    .line 206
    invoke-virtual {v3, v1, v2}, Lcom/maxmpz/milk/MilkLoader;->x(J)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_7

    .line 210
    .line 211
    :cond_f
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v1, Lׅ/fu0;

    .line 214
    .line 215
    iget-object v7, v1, Lׅ/fu0;->В:Ljava/lang/String;

    .line 216
    .line 217
    iget-object v8, v1, Lׅ/fu0;->B:Ljava/lang/String;

    .line 218
    .line 219
    iget v9, v3, Lcom/maxmpz/milk/MilkRenderer;->Н:I

    .line 220
    .line 221
    iget v10, v3, Lcom/maxmpz/milk/MilkRenderer;->H:I

    .line 222
    .line 223
    iget-boolean v11, v1, Lׅ/fu0;->А:Z

    .line 224
    .line 225
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/milk/MilkLoader;->х(Ljava/lang/String;Ljava/lang/String;IIZ)Lcom/maxmpz/milk/MilkPresetRef;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    const/16 v6, 0x8

    .line 230
    .line 231
    if-eqz v2, :cond_11

    .line 232
    .line 233
    iget-object v1, v3, Lcom/maxmpz/milk/MilkRenderer;->A:Landroid/os/HandlerThread;

    .line 234
    .line 235
    iget-object v4, v3, Lcom/maxmpz/milk/MilkRenderer;->А:Landroid/os/HandlerThread;

    .line 236
    .line 237
    if-ne v1, v4, :cond_10

    .line 238
    .line 239
    invoke-virtual {v3, v2}, Lcom/maxmpz/milk/MilkRenderer;->K(Lcom/maxmpz/milk/MilkPresetRef;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_7

    .line 243
    .line 244
    :cond_10
    invoke-virtual {v5, v6, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_7

    .line 252
    .line 253
    :cond_11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    const-string v7, "preset=null, failed to load="

    .line 256
    .line 257
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    iget-object v7, v1, Lׅ/fu0;->В:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    const-string v7, " frag="

    .line 266
    .line 267
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    iget-object v1, v1, Lׅ/fu0;->B:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string v1, " trying=Poweramp - spectrum-centered"

    .line 276
    .line 277
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 285
    .line 286
    .line 287
    iget-boolean v1, v3, Lcom/maxmpz/milk/MilkRenderer;->a:Z

    .line 288
    .line 289
    if-nez v1, :cond_15

    .line 290
    .line 291
    iput-boolean v12, v3, Lcom/maxmpz/milk/MilkRenderer;->a:Z

    .line 292
    .line 293
    iget-object v13, v3, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 294
    .line 295
    iget v1, v3, Lcom/maxmpz/milk/MilkRenderer;->Н:I

    .line 296
    .line 297
    iget v2, v3, Lcom/maxmpz/milk/MilkRenderer;->H:I

    .line 298
    .line 299
    const/16 v18, 0x0

    .line 300
    .line 301
    const-string v14, "builtin:"

    .line 302
    .line 303
    const-string v15, "Poweramp - spectrum-centered"

    .line 304
    .line 305
    move/from16 v16, v1

    .line 306
    .line 307
    move/from16 v17, v2

    .line 308
    .line 309
    invoke-virtual/range {v13 .. v18}, Lcom/maxmpz/milk/MilkLoader;->х(Ljava/lang/String;Ljava/lang/String;IIZ)Lcom/maxmpz/milk/MilkPresetRef;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    if-nez v1, :cond_12

    .line 314
    .line 315
    const-string v1, "failed to load default preset=Poweramp - spectrum-centered"

    .line 316
    .line 317
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 318
    .line 319
    .line 320
    goto :goto_7

    .line 321
    :cond_12
    invoke-virtual {v5, v6, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 326
    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_13
    iget-object v1, v3, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 330
    .line 331
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    iget-object v6, v2, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 336
    .line 337
    iget v2, v3, Lcom/maxmpz/milk/MilkRenderer;->F:I

    .line 338
    .line 339
    invoke-static {v2}, Lׅ/hw1;->A(I)I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    invoke-static {v1}, Lcom/maxmpz/milk/MilkRenderer;->X(Landroid/content/Context;)Z

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    if-eqz v5, :cond_14

    .line 348
    .line 349
    or-int/lit8 v4, v4, 0x20

    .line 350
    .line 351
    :cond_14
    move v8, v4

    .line 352
    iget-object v4, v3, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 353
    .line 354
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v1}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-virtual {v3}, Lcom/maxmpz/milk/MilkRenderer;->Х()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v7

    .line 366
    invoke-static {v2}, Lׅ/hw1;->х(I)I

    .line 367
    .line 368
    .line 369
    move-result v9

    .line 370
    invoke-static {v2}, Lׅ/hw1;->Х(I)I

    .line 371
    .line 372
    .line 373
    move-result v10

    .line 374
    invoke-virtual/range {v4 .. v10}, Lcom/maxmpz/milk/MilkLoader;->А(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;III)V

    .line 375
    .line 376
    .line 377
    :cond_15
    :goto_7
    return-void

    .line 378
    nop

    .line 379
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public А(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/eu0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public В(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/eu0;->A:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v2, "com.musixmatch.android.lyrify"

    .line 13
    .line 14
    invoke-virtual {p1, v2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iput-boolean v1, p0, Lׅ/eu0;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    return v1

    .line 23
    :catchall_0
    :cond_1
    return v0
.end method
