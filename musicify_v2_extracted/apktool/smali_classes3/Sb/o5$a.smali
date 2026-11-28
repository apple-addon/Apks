.class public final LSb/o5$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/o5;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:LSb/i5;


# direct methods
.method public constructor <init>(LNj/G;LSb/i5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/o5$a;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, LSb/o5$a;->b:LSb/i5;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LP9/d;

    .line 2
    .line 3
    iget-object p2, p0, LSb/o5$a;->a:LNj/G;

    .line 4
    .line 5
    invoke-static {p2}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, LSb/o5$a;->b:LSb/i5;

    .line 15
    .line 16
    iget-object p1, p1, LP9/d;->b:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p2, LSb/i5;->o:Ljava/util/Set;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    check-cast p1, LE9/b;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_22

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1}, LSb/i5;->l(IZ)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    check-cast p1, LE9/b;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_22

    .line 54
    .line 55
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-virtual {p0, v1, v2}, LSb/i5;->l(IZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, LSb/i5;->n(Z)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_3

    .line 77
    .line 78
    :cond_3
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 79
    .line 80
    if-eqz p2, :cond_5

    .line 81
    .line 82
    check-cast p1, LE9/b;

    .line 83
    .line 84
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_22

    .line 89
    .line 90
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-nez p1, :cond_4

    .line 95
    .line 96
    goto/16 :goto_3

    .line 97
    .line 98
    :cond_4
    invoke-virtual {p0, p1}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_3

    .line 102
    .line 103
    :cond_5
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    if-eqz p2, :cond_8

    .line 107
    .line 108
    check-cast p1, LE9/b;

    .line 109
    .line 110
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-nez p2, :cond_6

    .line 115
    .line 116
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_22

    .line 121
    .line 122
    :cond_6
    iget-object p1, p0, LSb/i5;->l:LNj/J0;

    .line 123
    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 127
    .line 128
    .line 129
    :cond_7
    invoke-virtual {p0, v0, v1}, LSb/i5;->l(IZ)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_3

    .line 133
    .line 134
    :cond_8
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 135
    .line 136
    if-eqz p2, :cond_12

    .line 137
    .line 138
    check-cast p1, LE9/b;

    .line 139
    .line 140
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    if-nez p2, :cond_9

    .line 145
    .line 146
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_22

    .line 151
    .line 152
    :cond_9
    iget-object p1, p0, LSb/i5;->l:LNj/J0;

    .line 153
    .line 154
    if-eqz p1, :cond_a

    .line 155
    .line 156
    invoke-virtual {p1, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 157
    .line 158
    .line 159
    :cond_a
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    if-eqz p1, :cond_b

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-eqz p1, :cond_b

    .line 170
    .line 171
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 172
    .line 173
    .line 174
    :cond_b
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    if-eqz p1, :cond_c

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_c

    .line 185
    .line 186
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 187
    .line 188
    .line 189
    :cond_c
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 194
    .line 195
    if-eqz p1, :cond_d

    .line 196
    .line 197
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    if-eqz p1, :cond_d

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    if-eqz p1, :cond_d

    .line 208
    .line 209
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaylistItemsDownloadedCount(Ljava/lang/Integer;)V

    .line 214
    .line 215
    .line 216
    :cond_d
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    if-eqz p1, :cond_e

    .line 221
    .line 222
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    goto :goto_0

    .line 227
    :cond_e
    move-object p1, v3

    .line 228
    :goto_0
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 229
    .line 230
    if-eqz p2, :cond_f

    .line 231
    .line 232
    move-object v3, p1

    .line 233
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 234
    .line 235
    :cond_f
    if-eqz v3, :cond_10

    .line 236
    .line 237
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryItemCount(I)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 241
    .line 242
    .line 243
    :cond_10
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    const-wide/16 v0, 0x0

    .line 248
    .line 249
    if-eqz p1, :cond_11

    .line 250
    .line 251
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    if-eqz p1, :cond_11

    .line 256
    .line 257
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 258
    .line 259
    .line 260
    :cond_11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    iget-object p2, p0, LSb/i5;->d:Lz0/C0;

    .line 265
    .line 266
    invoke-virtual {p2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    iput-wide v0, p0, LSb/i5;->h:J

    .line 270
    .line 271
    invoke-virtual {p0, v2, v2}, LSb/i5;->l(IZ)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_3

    .line 275
    .line 276
    :cond_12
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 277
    .line 278
    if-eqz p2, :cond_15

    .line 279
    .line 280
    check-cast p1, LE9/b;

    .line 281
    .line 282
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 283
    .line 284
    .line 285
    move-result p2

    .line 286
    if-nez p2, :cond_13

    .line 287
    .line 288
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_22

    .line 293
    .line 294
    :cond_13
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    if-nez p1, :cond_14

    .line 299
    .line 300
    goto/16 :goto_3

    .line 301
    .line 302
    :cond_14
    invoke-virtual {p0, p1}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 303
    .line 304
    .line 305
    goto/16 :goto_3

    .line 306
    .line 307
    :cond_15
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 308
    .line 309
    if-eqz p2, :cond_17

    .line 310
    .line 311
    check-cast p1, LE9/b;

    .line 312
    .line 313
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 314
    .line 315
    .line 316
    move-result p2

    .line 317
    if-nez p2, :cond_16

    .line 318
    .line 319
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    if-eqz p1, :cond_22

    .line 324
    .line 325
    :cond_16
    invoke-virtual {p0, v0, v1}, LSb/i5;->l(IZ)V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_3

    .line 329
    .line 330
    :cond_17
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 331
    .line 332
    if-eqz p2, :cond_1f

    .line 333
    .line 334
    check-cast p1, LE9/b;

    .line 335
    .line 336
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 337
    .line 338
    .line 339
    move-result p2

    .line 340
    if-nez p2, :cond_18

    .line 341
    .line 342
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 343
    .line 344
    .line 345
    move-result p1

    .line 346
    if-eqz p1, :cond_22

    .line 347
    .line 348
    :cond_18
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    if-eqz p1, :cond_19

    .line 353
    .line 354
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    if-eqz p1, :cond_19

    .line 359
    .line 360
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 361
    .line 362
    .line 363
    :cond_19
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    if-eqz p1, :cond_1a

    .line 368
    .line 369
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    if-eqz p1, :cond_1a

    .line 374
    .line 375
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 376
    .line 377
    .line 378
    :cond_1a
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 379
    .line 380
    .line 381
    move-result-object p1

    .line 382
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 383
    .line 384
    if-eqz p2, :cond_1d

    .line 385
    .line 386
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    if-eqz p1, :cond_1b

    .line 391
    .line 392
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    goto :goto_1

    .line 397
    :cond_1b
    move-object p1, v3

    .line 398
    :goto_1
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 399
    .line 400
    if-eqz p2, :cond_1c

    .line 401
    .line 402
    move-object v3, p1

    .line 403
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 404
    .line 405
    :cond_1c
    if-eqz v3, :cond_1e

    .line 406
    .line 407
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 408
    .line 409
    .line 410
    goto :goto_2

    .line 411
    :cond_1d
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 412
    .line 413
    if-eqz p1, :cond_1e

    .line 414
    .line 415
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    if-eqz p1, :cond_1e

    .line 420
    .line 421
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    if-eqz p1, :cond_1e

    .line 426
    .line 427
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 428
    .line 429
    .line 430
    move-result-object p2

    .line 431
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaylistItemsDownloadedCount(Ljava/lang/Integer;)V

    .line 432
    .line 433
    .line 434
    :cond_1e
    :goto_2
    invoke-virtual {p0, v1, v2}, LSb/i5;->l(IZ)V

    .line 435
    .line 436
    .line 437
    goto :goto_3

    .line 438
    :cond_1f
    instance-of p2, p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 439
    .line 440
    if-eqz p2, :cond_22

    .line 441
    .line 442
    check-cast p1, LE9/b;

    .line 443
    .line 444
    invoke-virtual {p0, p1}, LSb/i5;->h(LE9/b;)Z

    .line 445
    .line 446
    .line 447
    move-result p2

    .line 448
    if-nez p2, :cond_20

    .line 449
    .line 450
    invoke-virtual {p0, p1}, LSb/i5;->g(LE9/b;)Z

    .line 451
    .line 452
    .line 453
    move-result p1

    .line 454
    if-eqz p1, :cond_22

    .line 455
    .line 456
    :cond_20
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    if-nez p1, :cond_21

    .line 461
    .line 462
    goto :goto_3

    .line 463
    :cond_21
    invoke-virtual {p0, p1}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 464
    .line 465
    .line 466
    :cond_22
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 467
    .line 468
    return-object p0
.end method
