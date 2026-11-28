.class public final Lׅ/ih2;
.super Lׅ/fd;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/ed;


# direct methods
.method public constructor <init>(Lׅ/ed;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ih2;->B:Lׅ/ed;

    .line 2
    .line 3
    const/4 p1, 0x6

    .line 4
    invoke-direct {p0, p2, p1}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ih2;->B:Lׅ/ed;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ed;->С:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p1, Landroid/os/Message;->arg1:I

    .line 10
    .line 11
    const/4 v3, 0x7

    .line 12
    const/4 v4, 0x2

    .line 13
    const/4 v5, 0x1

    .line 14
    if-eq v1, v2, :cond_2

    .line 15
    .line 16
    iget v0, p1, Landroid/os/Message;->what:I

    .line 17
    .line 18
    if-eq v0, v4, :cond_1

    .line 19
    .line 20
    if-eq v0, v5, :cond_1

    .line 21
    .line 22
    if-ne v0, v3, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lׅ/pd2;

    .line 29
    .line 30
    if-eqz p1, :cond_1b

    .line 31
    .line 32
    invoke-virtual {p1}, Lׅ/pd2;->А()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    iget v1, p1, Landroid/os/Message;->what:I

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    const/4 v6, 0x5

    .line 40
    if-eq v1, v5, :cond_4

    .line 41
    .line 42
    if-eq v1, v3, :cond_4

    .line 43
    .line 44
    if-ne v1, v2, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    if-ne v1, v6, :cond_5

    .line 48
    .line 49
    :cond_4
    :goto_1
    invoke-virtual {v0}, Lׅ/ed;->Р()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1a

    .line 54
    .line 55
    :cond_5
    iget v1, p1, Landroid/os/Message;->what:I

    .line 56
    .line 57
    const/16 v7, 0x8

    .line 58
    .line 59
    const/4 v8, 0x3

    .line 60
    const/4 v9, 0x0

    .line 61
    if-ne v1, v2, :cond_b

    .line 62
    .line 63
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 64
    .line 65
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 66
    .line 67
    invoke-direct {v1, p1}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 68
    .line 69
    .line 70
    iput-object v1, v0, Lׅ/ed;->о:Lcom/google/android/gms/common/ConnectionResult;

    .line 71
    .line 72
    iget-boolean p1, v0, Lׅ/ed;->o:Z

    .line 73
    .line 74
    if-eqz p1, :cond_6

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_6
    invoke-virtual {v0}, Lׅ/ed;->К()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_7

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_7
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_8

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_8
    :try_start_0
    invoke-virtual {v0}, Lׅ/ed;->К()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    iget-boolean p1, v0, Lׅ/ed;->o:Z

    .line 103
    .line 104
    if-eqz p1, :cond_9

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_9
    invoke-virtual {v0, v8, v9}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :catch_0
    nop

    .line 112
    :goto_2
    iget-object p1, v0, Lׅ/ed;->о:Lcom/google/android/gms/common/ConnectionResult;

    .line 113
    .line 114
    if-eqz p1, :cond_a

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_a
    new-instance p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 118
    .line 119
    invoke-direct {p1, v7}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 120
    .line 121
    .line 122
    :goto_3
    iget-object v1, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 123
    .line 124
    invoke-interface {v1, p1}, Lׅ/dd;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p1}, Lׅ/ed;->P(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_b
    if-ne v1, v6, :cond_d

    .line 132
    .line 133
    iget-object p1, v0, Lׅ/ed;->о:Lcom/google/android/gms/common/ConnectionResult;

    .line 134
    .line 135
    if-eqz p1, :cond_c

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_c
    new-instance p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 139
    .line 140
    invoke-direct {p1, v7}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 141
    .line 142
    .line 143
    :goto_4
    iget-object v1, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 144
    .line 145
    invoke-interface {v1, p1}, Lׅ/dd;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, p1}, Lׅ/ed;->P(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_d
    if-ne v1, v8, :cond_f

    .line 153
    .line 154
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 155
    .line 156
    instance-of v2, v1, Landroid/app/PendingIntent;

    .line 157
    .line 158
    if-eqz v2, :cond_e

    .line 159
    .line 160
    move-object v9, v1

    .line 161
    check-cast v9, Landroid/app/PendingIntent;

    .line 162
    .line 163
    :cond_e
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 164
    .line 165
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 166
    .line 167
    invoke-direct {v1, p1, v9}, Lcom/google/android/gms/common/ConnectionResult;-><init>(ILandroid/app/PendingIntent;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 171
    .line 172
    invoke-interface {p1, v1}, Lׅ/dd;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1}, Lׅ/ed;->P(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_f
    const/4 v2, 0x6

    .line 180
    if-ne v1, v2, :cond_11

    .line 181
    .line 182
    invoke-virtual {v0, v6, v9}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 183
    .line 184
    .line 185
    iget-object v1, v0, Lׅ/ed;->Р:Lׅ/xz1;

    .line 186
    .line 187
    if-eqz v1, :cond_10

    .line 188
    .line 189
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 190
    .line 191
    iget-object v1, v1, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v1, Lׅ/y80;

    .line 194
    .line 195
    invoke-interface {v1, p1}, Lׅ/y80;->О(I)V

    .line 196
    .line 197
    .line 198
    :cond_10
    invoke-virtual {v0, v6, v5, v9}, Lׅ/ed;->О(IILandroid/os/IInterface;)Z

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_11
    if-ne v1, v4, :cond_13

    .line 203
    .line 204
    invoke-virtual {v0}, Lׅ/ed;->H()Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_12

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_12
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast p1, Lׅ/pd2;

    .line 214
    .line 215
    if-eqz p1, :cond_1b

    .line 216
    .line 217
    invoke-virtual {p1}, Lׅ/pd2;->А()V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_13
    :goto_5
    iget v0, p1, Landroid/os/Message;->what:I

    .line 222
    .line 223
    if-eq v0, v4, :cond_15

    .line 224
    .line 225
    if-eq v0, v5, :cond_15

    .line 226
    .line 227
    if-ne v0, v3, :cond_14

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_14
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    new-instance v1, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    add-int/lit8 p1, p1, 0x22

    .line 241
    .line 242
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 243
    .line 244
    .line 245
    const-string p1, "Don\'t know how to handle message: "

    .line 246
    .line 247
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    new-instance v0, Ljava/lang/Exception;

    .line 258
    .line 259
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 260
    .line 261
    .line 262
    const-string v1, "GmsClient"

    .line 263
    .line 264
    invoke-static {v1, p1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_15
    :goto_6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 269
    .line 270
    move-object v0, p1

    .line 271
    check-cast v0, Lׅ/pd2;

    .line 272
    .line 273
    const-string p1, " being reused. This is not safe."

    .line 274
    .line 275
    const-string v1, "Callback proxy "

    .line 276
    .line 277
    monitor-enter v0

    .line 278
    :try_start_1
    iget-object v2, v0, Lׅ/pd2;->В:Ljava/lang/Boolean;

    .line 279
    .line 280
    iget-boolean v3, v0, Lׅ/pd2;->B:Z

    .line 281
    .line 282
    if-eqz v3, :cond_16

    .line 283
    .line 284
    const-string v3, "GmsClient"

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    add-int/lit8 v6, v6, 0x2f

    .line 295
    .line 296
    new-instance v8, Ljava/lang/StringBuilder;

    .line 297
    .line 298
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 315
    .line 316
    .line 317
    goto :goto_7

    .line 318
    :catchall_0
    move-exception p1

    .line 319
    goto :goto_9

    .line 320
    :cond_16
    :goto_7
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 321
    if-eqz v2, :cond_19

    .line 322
    .line 323
    iget-object p1, v0, Lׅ/pd2;->Х:Lׅ/ed;

    .line 324
    .line 325
    iget v1, v0, Lׅ/pd2;->A:I

    .line 326
    .line 327
    if-nez v1, :cond_17

    .line 328
    .line 329
    invoke-virtual {v0}, Lׅ/pd2;->В()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-nez v1, :cond_19

    .line 334
    .line 335
    invoke-virtual {p1, v5, v9}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 336
    .line 337
    .line 338
    new-instance p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 339
    .line 340
    invoke-direct {p1, v7, v9}, Lcom/google/android/gms/common/ConnectionResult;-><init>(ILandroid/app/PendingIntent;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v0, p1}, Lׅ/pd2;->B(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 344
    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_17
    invoke-virtual {p1, v5, v9}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 348
    .line 349
    .line 350
    iget-object p1, v0, Lׅ/pd2;->х:Landroid/os/Bundle;

    .line 351
    .line 352
    if-eqz p1, :cond_18

    .line 353
    .line 354
    const-string v2, "pendingIntent"

    .line 355
    .line 356
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    move-object v9, p1

    .line 361
    check-cast v9, Landroid/app/PendingIntent;

    .line 362
    .line 363
    :cond_18
    new-instance p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 364
    .line 365
    invoke-direct {p1, v1, v9}, Lcom/google/android/gms/common/ConnectionResult;-><init>(ILandroid/app/PendingIntent;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v0, p1}, Lׅ/pd2;->B(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 369
    .line 370
    .line 371
    :cond_19
    :goto_8
    monitor-enter v0

    .line 372
    :try_start_2
    iput-boolean v5, v0, Lׅ/pd2;->B:Z

    .line 373
    .line 374
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 375
    invoke-virtual {v0}, Lׅ/pd2;->А()V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :catchall_1
    move-exception p1

    .line 380
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 381
    throw p1

    .line 382
    :goto_9
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 383
    throw p1

    .line 384
    :cond_1a
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast p1, Lׅ/pd2;

    .line 387
    .line 388
    if-eqz p1, :cond_1b

    .line 389
    .line 390
    invoke-virtual {p1}, Lׅ/pd2;->А()V

    .line 391
    .line 392
    .line 393
    :cond_1b
    return-void
.end method
