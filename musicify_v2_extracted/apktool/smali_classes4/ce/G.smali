.class public abstract Lce/G;
.super Lcom/google/android/gms/internal/cast/I;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return v1

    .line 7
    :pswitch_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 8
    .line 9
    .line 10
    const p0, 0xbdfcb8

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    return v0

    .line 17
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, Lce/K;

    .line 33
    .line 34
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lce/i;

    .line 39
    .line 40
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 49
    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lce/i;

    .line 57
    .line 58
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionSuspended(Lce/i;I)V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 62
    .line 63
    .line 64
    return v0

    .line 65
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 78
    .line 79
    .line 80
    check-cast p0, Lce/K;

    .line 81
    .line 82
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Lce/i;

    .line 87
    .line 88
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 97
    .line 98
    if-eqz p0, :cond_1

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lce/i;

    .line 105
    .line 106
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionResumeFailed(Lce/i;I)V

    .line 107
    .line 108
    .line 109
    :cond_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 110
    .line 111
    .line 112
    return v0

    .line 113
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    sget v2, Lcom/google/android/gms/internal/cast/c0;->a:I

    .line 122
    .line 123
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_2

    .line 128
    .line 129
    move v1, v0

    .line 130
    :cond_2
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 131
    .line 132
    .line 133
    check-cast p0, Lce/K;

    .line 134
    .line 135
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Lce/i;

    .line 140
    .line 141
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 142
    .line 143
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-eqz v2, :cond_3

    .line 148
    .line 149
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 150
    .line 151
    if-eqz p0, :cond_3

    .line 152
    .line 153
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Lce/i;

    .line 158
    .line 159
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionResumed(Lce/i;Z)V

    .line 160
    .line 161
    .line 162
    :cond_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 163
    .line 164
    .line 165
    return v0

    .line 166
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 179
    .line 180
    .line 181
    check-cast p0, Lce/K;

    .line 182
    .line 183
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Lce/i;

    .line 188
    .line 189
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 190
    .line 191
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eqz v2, :cond_4

    .line 196
    .line 197
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 198
    .line 199
    if-eqz p0, :cond_4

    .line 200
    .line 201
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    check-cast p1, Lce/i;

    .line 206
    .line 207
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionResuming(Lce/i;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :cond_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 211
    .line 212
    .line 213
    return v0

    .line 214
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 227
    .line 228
    .line 229
    check-cast p0, Lce/K;

    .line 230
    .line 231
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    check-cast p1, Lce/i;

    .line 236
    .line 237
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 238
    .line 239
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_5

    .line 244
    .line 245
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 246
    .line 247
    if-eqz p0, :cond_5

    .line 248
    .line 249
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    check-cast p1, Lce/i;

    .line 254
    .line 255
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionEnded(Lce/i;I)V

    .line 256
    .line 257
    .line 258
    :cond_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 259
    .line 260
    .line 261
    return v0

    .line 262
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 271
    .line 272
    .line 273
    check-cast p0, Lce/K;

    .line 274
    .line 275
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    check-cast p1, Lce/i;

    .line 280
    .line 281
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 282
    .line 283
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_6

    .line 288
    .line 289
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 290
    .line 291
    if-eqz p0, :cond_6

    .line 292
    .line 293
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    check-cast p1, Lce/i;

    .line 298
    .line 299
    invoke-interface {p0, p1}, Lce/k;->onSessionEnding(Lce/i;)V

    .line 300
    .line 301
    .line 302
    :cond_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 303
    .line 304
    .line 305
    return v0

    .line 306
    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 319
    .line 320
    .line 321
    check-cast p0, Lce/K;

    .line 322
    .line 323
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    check-cast p1, Lce/i;

    .line 328
    .line 329
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 330
    .line 331
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_7

    .line 336
    .line 337
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 338
    .line 339
    if-eqz p0, :cond_7

    .line 340
    .line 341
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    check-cast p1, Lce/i;

    .line 346
    .line 347
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionStartFailed(Lce/i;I)V

    .line 348
    .line 349
    .line 350
    :cond_7
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 351
    .line 352
    .line 353
    return v0

    .line 354
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 367
    .line 368
    .line 369
    check-cast p0, Lce/K;

    .line 370
    .line 371
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    check-cast p1, Lce/i;

    .line 376
    .line 377
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 378
    .line 379
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-eqz v2, :cond_8

    .line 384
    .line 385
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 386
    .line 387
    if-eqz p0, :cond_8

    .line 388
    .line 389
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    check-cast p1, Lce/i;

    .line 394
    .line 395
    invoke-interface {p0, p1, v1}, Lce/k;->onSessionStarted(Lce/i;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    :cond_8
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 399
    .line 400
    .line 401
    return v0

    .line 402
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-static {p1}, Lve/a$a;->A(Landroid/os/IBinder;)Lve/a;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 411
    .line 412
    .line 413
    check-cast p0, Lce/K;

    .line 414
    .line 415
    invoke-static {p1}, Lve/b;->j1(Lve/a;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    check-cast p1, Lce/i;

    .line 420
    .line 421
    iget-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 422
    .line 423
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    if-eqz v1, :cond_9

    .line 428
    .line 429
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 430
    .line 431
    if-eqz p0, :cond_9

    .line 432
    .line 433
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    check-cast p1, Lce/i;

    .line 438
    .line 439
    invoke-interface {p0, p1}, Lce/k;->onSessionStarting(Lce/i;)V

    .line 440
    .line 441
    .line 442
    :cond_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 443
    .line 444
    .line 445
    return v0

    .line 446
    :pswitch_a
    check-cast p0, Lce/K;

    .line 447
    .line 448
    new-instance p1, Lve/b;

    .line 449
    .line 450
    iget-object p0, p0, Lce/K;->f:Lce/k;

    .line 451
    .line 452
    invoke-direct {p1, p0}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 456
    .line 457
    .line 458
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/cast/c0;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 459
    .line 460
    .line 461
    return v0

    .line 462
    nop

    .line 463
    :pswitch_data_0
    .packed-switch 0x1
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
