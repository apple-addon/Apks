.class public final Lׅ/jn0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/b0;

.field public final B:Landroid/os/Handler;

.field public final H:Lׅ/du1;

.field public K:Z

.field public final P:Lׅ/eu1;

.field public X:Lׅ/ou1;

.field public x:Lׅ/s52;

.field public y:Z

.field public final А:Ljava/lang/String;

.field public final В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public К:Z

.field public Н:Z

.field public final Р:Lׅ/du1;

.field public Х:Z

.field public volatile у:I

.field public х:Lׅ/bs1;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Landroid/os/Handler;Lׅ/bs1;Ljava/lang/String;Lׅ/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/jn0;->А:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/jn0;->A:Lׅ/b0;

    .line 11
    .line 12
    iput-object p3, p0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 13
    .line 14
    new-instance p1, Lׅ/du1;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-direct {p1, p0, p2}, Lׅ/du1;-><init>(Lׅ/jn0;I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lׅ/jn0;->H:Lׅ/du1;

    .line 21
    .line 22
    new-instance p1, Lׅ/du1;

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    invoke-direct {p1, p0, p2}, Lׅ/du1;-><init>(Lׅ/jn0;I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lׅ/jn0;->Р:Lׅ/du1;

    .line 29
    .line 30
    new-instance p1, Lׅ/eu1;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lׅ/eu1;-><init>(Lׅ/jn0;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/jn0;->P:Lׅ/eu1;

    .line 36
    .line 37
    return-void
.end method

.method public static B(Landroid/content/Context;Lׅ/s52;ILjava/util/ArrayList;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    const-string v6, "android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 6
    .line 7
    sget-object p0, Lׅ/i90;->В:Ljava/util/Set;

    .line 8
    .line 9
    const-string v0, "/system/bin/cmd"

    .line 10
    .line 11
    const-string v1, "package"

    .line 12
    .line 13
    const-string v2, "grant"

    .line 14
    .line 15
    const-string v3, "--user"

    .line 16
    .line 17
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string p2, "run FAIL cmd="

    .line 26
    .line 27
    const-string v0, "exit="

    .line 28
    .line 29
    const-string v1, "timeout after 10 s "

    .line 30
    .line 31
    const-string v2, "run TIMEOUT cmd="

    .line 32
    .line 33
    const-string v3, " "

    .line 34
    .line 35
    const/16 v4, 0x3e

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static {p0, v3, v5, v4}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iget-object v4, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v4

    .line 45
    :try_start_0
    iget-boolean v6, p1, Lׅ/s52;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    .line 46
    .line 47
    monitor-exit v4

    .line 48
    if-eqz v6, :cond_0

    .line 49
    .line 50
    const-string p0, "destroyed"

    .line 51
    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :cond_0
    sget-object v4, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 55
    .line 56
    if-nez v4, :cond_1

    .line 57
    .line 58
    const-string p0, "no Shizuku binder"

    .line 59
    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_1
    :try_start_1
    sget v6, Lׅ/be0;->A:I

    .line 63
    .line 64
    const-string v6, "moe.shizuku.server.IShizukuService"

    .line 65
    .line 66
    invoke-interface {v4, v6}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    instance-of v7, v6, Lׅ/ce0;

    .line 73
    .line 74
    if-eqz v7, :cond_2

    .line 75
    .line 76
    check-cast v6, Lׅ/ce0;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    new-instance v6, Lׅ/ae0;

    .line 80
    .line 81
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object v4, v6, Lׅ/ae0;->A:Landroid/os/IBinder;

    .line 85
    .line 86
    :goto_0
    check-cast v6, Lׅ/ae0;

    .line 87
    .line 88
    invoke-virtual {v6, p0}, Lׅ/ae0;->k0([Ljava/lang/String;)Lׅ/xd0;

    .line 89
    .line 90
    .line 91
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_9

    .line 92
    if-nez p0, :cond_3

    .line 93
    .line 94
    const-string p0, "start failed: no process"

    .line 95
    .line 96
    goto/16 :goto_6

    .line 97
    .line 98
    :cond_3
    iget-object v4, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 99
    .line 100
    monitor-enter v4

    .line 101
    :try_start_2
    iget-boolean v6, p1, Lׅ/s52;->В:Z

    .line 102
    .line 103
    if-nez v6, :cond_4

    .line 104
    .line 105
    iput-object p0, p1, Lׅ/s52;->А:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    move-object p0, v0

    .line 110
    goto/16 :goto_5

    .line 111
    .line 112
    :cond_4
    :goto_1
    monitor-exit v4

    .line 113
    if-eqz v6, :cond_5

    .line 114
    .line 115
    :try_start_3
    check-cast p0, Lׅ/vd0;

    .line 116
    .line 117
    invoke-virtual {p0}, Lׅ/vd0;->О()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 118
    .line 119
    .line 120
    :catchall_1
    const-string p0, "destroyed"

    .line 121
    .line 122
    goto/16 :goto_6

    .line 123
    .line 124
    :cond_5
    :try_start_4
    new-instance v4, Lׅ/kz0;

    .line 125
    .line 126
    new-instance v6, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    .line 127
    .line 128
    move-object v7, p0

    .line 129
    check-cast v7, Lׅ/vd0;

    .line 130
    .line 131
    invoke-virtual {v7}, Lׅ/vd0;->k0()Landroid/os/ParcelFileDescriptor;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    invoke-direct {v6, v8}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v4, v6}, Lׅ/kz0;-><init>(Ljava/io/InputStream;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 142
    .line 143
    .line 144
    new-instance v6, Lׅ/kz0;

    .line 145
    .line 146
    new-instance v8, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    .line 147
    .line 148
    invoke-virtual {v7}, Lׅ/vd0;->G()Landroid/os/ParcelFileDescriptor;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    invoke-direct {v8, v9}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 153
    .line 154
    .line 155
    invoke-direct {v6, v8}, Lׅ/kz0;-><init>(Ljava/io/InputStream;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6}, Ljava/lang/Thread;->start()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7}, Lׅ/vd0;->n0()Z

    .line 162
    .line 163
    .line 164
    move-result v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 165
    if-nez v8, :cond_6

    .line 166
    .line 167
    :try_start_5
    check-cast p0, Lׅ/vd0;

    .line 168
    .line 169
    invoke-virtual {p0}, Lׅ/vd0;->О()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 170
    .line 171
    .line 172
    :catchall_2
    :cond_6
    const-wide/16 v9, 0x3e8

    .line 173
    .line 174
    :try_start_6
    invoke-virtual {v4, v9, v10}, Ljava/lang/Thread;->join(J)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6, v9, v10}, Ljava/lang/Thread;->join(J)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4}, Lׅ/kz0;->В()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {v6}, Lׅ/kz0;->В()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    new-instance v6, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string p0, " "

    .line 197
    .line 198
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    if-nez v8, :cond_7

    .line 217
    .line 218
    const-string v0, "ShizukuProcessRunner"

    .line 219
    .line 220
    new-instance v4, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v2, " output="

    .line 229
    .line 230
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    new-instance v0, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 263
    iget-object p2, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 264
    .line 265
    monitor-enter p2

    .line 266
    :try_start_7
    iput-object v5, p1, Lׅ/s52;->А:Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 267
    .line 268
    :goto_2
    monitor-exit p2

    .line 269
    goto/16 :goto_6

    .line 270
    .line 271
    :catchall_3
    move-exception v0

    .line 272
    move-object p0, v0

    .line 273
    monitor-exit p2

    .line 274
    throw p0

    .line 275
    :catchall_4
    move-exception v0

    .line 276
    move-object p0, v0

    .line 277
    goto :goto_4

    .line 278
    :cond_7
    :try_start_8
    invoke-virtual {v7}, Lׅ/vd0;->e()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-nez v1, :cond_8

    .line 283
    .line 284
    move-object p0, v5

    .line 285
    goto :goto_3

    .line 286
    :cond_8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    const-string v0, " "

    .line 295
    .line 296
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 314
    :goto_3
    iget-object p2, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 315
    .line 316
    monitor-enter p2

    .line 317
    :try_start_9
    iput-object v5, p1, Lׅ/s52;->А:Ljava/lang/Object;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 318
    .line 319
    goto :goto_2

    .line 320
    :catchall_5
    move-exception v0

    .line 321
    move-object p0, v0

    .line 322
    monitor-exit p2

    .line 323
    throw p0

    .line 324
    :goto_4
    :try_start_a
    const-string v0, "ShizukuProcessRunner"

    .line 325
    .line 326
    new-instance v1, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object p2

    .line 338
    invoke-static {v0, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 339
    .line 340
    .line 341
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 345
    iget-object p2, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 346
    .line 347
    monitor-enter p2

    .line 348
    :try_start_b
    iput-object v5, p1, Lׅ/s52;->А:Ljava/lang/Object;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 349
    .line 350
    goto :goto_2

    .line 351
    :catchall_6
    move-exception v0

    .line 352
    move-object p0, v0

    .line 353
    monitor-exit p2

    .line 354
    throw p0

    .line 355
    :catchall_7
    move-exception v0

    .line 356
    move-object p0, v0

    .line 357
    iget-object p2, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 358
    .line 359
    monitor-enter p2

    .line 360
    :try_start_c
    iput-object v5, p1, Lׅ/s52;->А:Ljava/lang/Object;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 361
    .line 362
    monitor-exit p2

    .line 363
    throw p0

    .line 364
    :catchall_8
    move-exception v0

    .line 365
    move-object p0, v0

    .line 366
    monitor-exit p2

    .line 367
    throw p0

    .line 368
    :goto_5
    monitor-exit v4

    .line 369
    throw p0

    .line 370
    :catchall_9
    move-exception v0

    .line 371
    move-object p0, v0

    .line 372
    const-string p1, "ShizukuProcessRunner"

    .line 373
    .line 374
    new-instance p2, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    const-string v0, "run FAIL start cmd="

    .line 377
    .line 378
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 389
    .line 390
    .line 391
    new-instance p1, Ljava/lang/StringBuilder;

    .line 392
    .line 393
    const-string p2, "start failed: "

    .line 394
    .line 395
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object p0

    .line 405
    :goto_6
    if-eqz p0, :cond_9

    .line 406
    .line 407
    invoke-virtual {p3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    :cond_9
    return-void

    .line 411
    :catchall_a
    move-exception v0

    .line 412
    move-object p0, v0

    .line 413
    monitor-exit v4

    .line 414
    throw p0
.end method

.method public static А(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-string v2, "android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 10
    .line 11
    invoke-virtual {p0, v2, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/jn0;->H:Lׅ/du1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/jn0;->x:Lׅ/s52;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lׅ/jn0;->x:Lׅ/s52;

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    const/4 v2, 0x1

    .line 19
    :try_start_0
    iput-boolean v2, v0, Lׅ/s52;->В:Z

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/s52;->А:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/xd0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    monitor-exit v1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    :try_start_1
    check-cast v0, Lׅ/vd0;

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/vd0;->О()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    monitor-exit v1

    .line 36
    throw v0

    .line 37
    :catchall_1
    :cond_0
    return-void
.end method

.method public final X()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/jn0;->Х:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lׅ/jn0;->К:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iget v0, p0, Lׅ/jn0;->у:I

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    add-int/2addr v0, v1

    .line 15
    iput v0, p0, Lׅ/jn0;->у:I

    .line 16
    .line 17
    iget v3, p0, Lׅ/jn0;->у:I

    .line 18
    .line 19
    iput-boolean v1, p0, Lׅ/jn0;->К:Z

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lׅ/jn0;->Х(Z)V

    .line 23
    .line 24
    .line 25
    new-instance v7, Lׅ/s52;

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    invoke-direct {v7, v0}, Lׅ/s52;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v7, p0, Lׅ/jn0;->x:Lׅ/s52;

    .line 32
    .line 33
    iget-object v0, p0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    new-instance v0, Ljava/lang/Thread;

    .line 40
    .line 41
    new-instance v2, Lׅ/gr1;

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    move-object v5, p0

    .line 45
    invoke-direct/range {v2 .. v7}, Lׅ/gr1;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "ShizukuGrant"

    .line 49
    .line 50
    invoke-direct {v0, v2, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final x(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/jn0;->X:Lׅ/ou1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ou1;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/jn0;->А:Ljava/lang/String;

    .line 8
    .line 9
    const v2, 0x7f080835

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 13
    .line 14
    iget-object v4, p0, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-direct {v0, v3, v4, v1, v2}, Lׅ/ou1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Landroid/os/Handler;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lׅ/jn0;->X:Lׅ/ou1;

    .line 20
    .line 21
    :cond_0
    const/4 v1, 0x1

    .line 22
    iput-boolean v1, p0, Lׅ/jn0;->y:Z

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lׅ/jn0;->Х(Z)V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lׅ/s21;->Р:Lׅ/x9;

    .line 28
    .line 29
    new-instance v2, Lׅ/qe1;

    .line 30
    .line 31
    const/16 v3, 0xb

    .line 32
    .line 33
    invoke-direct {v2, v3, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1, v1, v2}, Lׅ/ou1;->А(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/jn0;->X()V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/jn0;->X:Lׅ/ou1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/ou1;->Х()V

    .line 7
    .line 8
    .line 9
    iget-boolean v2, v0, Lׅ/ou1;->у:Z

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-boolean v1, v0, Lׅ/ou1;->у:Z

    .line 15
    .line 16
    iget-object v2, v0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 17
    .line 18
    invoke-static {v2}, Lׅ/cu1;->у(Lׅ/lu1;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    const/4 v2, 0x0

    .line 22
    iput-object v2, v0, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 23
    .line 24
    :cond_1
    iget v0, p0, Lׅ/jn0;->у:I

    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    iput v0, p0, Lׅ/jn0;->у:I

    .line 29
    .line 30
    iget-boolean v0, p0, Lׅ/jn0;->К:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iput-boolean v1, p0, Lׅ/jn0;->К:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/jn0;->A()V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Lׅ/jn0;->х()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1}, Lׅ/jn0;->Х(Z)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final Х(Z)V
    .locals 6

    .line 1
    iput-boolean p1, p0, Lׅ/jn0;->K:Z

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/jn0;->Р:Lׅ/du1;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Lׅ/jn0;->P:Lׅ/eu1;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const-wide/16 v4, 0x1388

    .line 29
    .line 30
    invoke-virtual {v0, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    iget-boolean p1, p0, Lׅ/jn0;->Н:Z

    .line 34
    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    iput-boolean p1, p0, Lׅ/jn0;->Н:Z

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-boolean p1, p0, Lׅ/jn0;->Н:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/view/ViewTreeObserver;->removeOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    const/4 p1, 0x0

    .line 64
    iput-boolean p1, p0, Lׅ/jn0;->Н:Z

    .line 65
    .line 66
    :cond_2
    :goto_0
    iget-object p1, p0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    iget-object p1, p1, Lׅ/bs1;->В:Lׅ/cs1;

    .line 71
    .line 72
    iget-boolean v0, p1, Lׅ/yq1;->с:Z

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-virtual {p1}, Lׅ/cs1;->N()V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_1
    return-void
.end method

.method public final х()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/jn0;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/jn0;->X:Lׅ/ou1;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/ou1;->х:Z

    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lׅ/jn0;->y:Z

    .line 18
    .line 19
    iget-object v2, p0, Lׅ/jn0;->A:Lׅ/b0;

    .line 20
    .line 21
    invoke-virtual {v2}, Lׅ/b0;->invoke()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    iget-object v2, p0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-static {v2}, Lׅ/mr;->n(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, Landroid/content/ComponentName;

    .line 47
    .line 48
    const-class v5, Lrikka/shizuku/ShizukuProvider;

    .line 49
    .line 50
    invoke-direct {v4, v2, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v4, v0, v1}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_0
    return-void
.end method
