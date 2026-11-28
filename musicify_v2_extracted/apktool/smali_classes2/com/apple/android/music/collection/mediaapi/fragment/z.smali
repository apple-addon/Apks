.class public final Lcom/apple/android/music/collection/mediaapi/fragment/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/z$a;
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/B;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/z;->a:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 12

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/z;->a:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getPersistentId()Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    sget-object v0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eq p2, v0, :cond_1d

    .line 25
    .line 26
    sget-object v0, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 27
    .line 28
    if-eq p2, v0, :cond_1d

    .line 29
    .line 30
    sget-object v0, Lt8/d;->SERVICE_OUT_OF_STORAGE:Lt8/d;

    .line 31
    .line 32
    if-ne p2, v0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_1
    if-eqz p1, :cond_1c

    .line 37
    .line 38
    iget-boolean v0, p1, Lt8/b;->a:Z

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    const/4 v3, 0x2

    .line 42
    const/4 v4, 0x3

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 46
    .line 47
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v6, "getId(...)"

    .line 52
    .line 53
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 57
    .line 58
    .line 59
    move-result-wide v5

    .line 60
    invoke-interface {v0, v5, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 67
    .line 68
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v0, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_c

    .line 77
    .line 78
    :cond_3
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/z$a;->a:[I

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    aget p1, p1, p2

    .line 85
    .line 86
    packed-switch p1, :pswitch_data_0

    .line 87
    .line 88
    .line 89
    goto/16 :goto_5

    .line 90
    .line 91
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 92
    .line 93
    invoke-interface {p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 97
    .line 98
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 103
    .line 104
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-eqz p1, :cond_4

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 117
    .line 118
    .line 119
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 120
    .line 121
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    invoke-virtual {p1, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 134
    .line 135
    .line 136
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 137
    .line 138
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const/4 p2, 0x0

    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    goto :goto_0

    .line 150
    :cond_6
    move-object p1, p2

    .line 151
    :goto_0
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 152
    .line 153
    if-eqz v0, :cond_7

    .line 154
    .line 155
    move-object p2, p1

    .line 156
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 157
    .line 158
    :cond_7
    if-eqz p2, :cond_8

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 165
    .line 166
    .line 167
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 168
    .line 169
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 174
    .line 175
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-eqz p1, :cond_9

    .line 180
    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_9

    .line 186
    .line 187
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 188
    .line 189
    .line 190
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 191
    .line 192
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :pswitch_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 197
    .line 198
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    if-eqz p1, :cond_a

    .line 203
    .line 204
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    if-eqz p1, :cond_a

    .line 209
    .line 210
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 211
    .line 212
    .line 213
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 214
    .line 215
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 220
    .line 221
    if-eqz p1, :cond_b

    .line 222
    .line 223
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 224
    .line 225
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 230
    .line 231
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 232
    .line 233
    .line 234
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 235
    .line 236
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 241
    .line 242
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-interface {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-eqz p1, :cond_1a

    .line 251
    .line 252
    move-object v0, p1

    .line 253
    check-cast v0, Ljava/lang/Iterable;

    .line 254
    .line 255
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    :cond_d
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-eqz v5, :cond_1a

    .line 264
    .line 265
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    check-cast v5, Ljava/lang/Number;

    .line 270
    .line 271
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 276
    .line 277
    invoke-interface {v6, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    if-eqz v6, :cond_d

    .line 282
    .line 283
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    if-nez v7, :cond_f

    .line 288
    .line 289
    new-instance v7, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 290
    .line 291
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    if-eqz v8, :cond_e

    .line 296
    .line 297
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 298
    .line 299
    .line 300
    move-result-wide v8

    .line 301
    goto :goto_3

    .line 302
    :cond_e
    const-wide/16 v8, 0x0

    .line 303
    .line 304
    :goto_3
    invoke-direct {v7, v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 305
    .line 306
    .line 307
    :cond_f
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 315
    .line 316
    .line 317
    move-result-object v8

    .line 318
    sget-object v9, Lcom/apple/android/music/collection/mediaapi/fragment/z$a;->a:[I

    .line 319
    .line 320
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    aget v9, v9, v10

    .line 325
    .line 326
    const/16 v10, 0x8

    .line 327
    .line 328
    if-eq v9, v2, :cond_17

    .line 329
    .line 330
    if-eq v9, v3, :cond_14

    .line 331
    .line 332
    if-eq v9, v4, :cond_14

    .line 333
    .line 334
    const/4 v11, 0x4

    .line 335
    if-eq v9, v11, :cond_11

    .line 336
    .line 337
    if-eq v9, v10, :cond_10

    .line 338
    .line 339
    const/16 v7, 0x9

    .line 340
    .line 341
    if-eq v9, v7, :cond_10

    .line 342
    .line 343
    goto :goto_4

    .line 344
    :cond_10
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    if-eqz v7, :cond_19

    .line 349
    .line 350
    invoke-virtual {v7, v10}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 351
    .line 352
    .line 353
    goto :goto_4

    .line 354
    :cond_11
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 355
    .line 356
    .line 357
    move-result-object v9

    .line 358
    if-eqz v9, :cond_12

    .line 359
    .line 360
    invoke-virtual {v9, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 361
    .line 362
    .line 363
    :cond_12
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 364
    .line 365
    .line 366
    move-result-object v9

    .line 367
    if-eqz v9, :cond_13

    .line 368
    .line 369
    invoke-virtual {v9, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 370
    .line 371
    .line 372
    :cond_13
    if-eqz v7, :cond_19

    .line 373
    .line 374
    if-eqz v8, :cond_19

    .line 375
    .line 376
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 377
    .line 378
    .line 379
    move-result-wide v8

    .line 380
    invoke-static {p0, v7, v8, v9}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a(Lcom/apple/android/music/collection/mediaapi/fragment/B;Ljava/lang/String;J)Lt8/c;

    .line 381
    .line 382
    .line 383
    move-result-object v7

    .line 384
    invoke-static {v7}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 385
    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_14
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 389
    .line 390
    .line 391
    move-result-object v9

    .line 392
    if-eqz v9, :cond_15

    .line 393
    .line 394
    invoke-virtual {v9, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 395
    .line 396
    .line 397
    :cond_15
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 398
    .line 399
    .line 400
    move-result-object v9

    .line 401
    if-eqz v9, :cond_16

    .line 402
    .line 403
    invoke-virtual {v9, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 404
    .line 405
    .line 406
    :cond_16
    if-eqz v7, :cond_19

    .line 407
    .line 408
    if-eqz v8, :cond_19

    .line 409
    .line 410
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 411
    .line 412
    .line 413
    move-result-wide v8

    .line 414
    invoke-static {p0, v7, v8, v9}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a(Lcom/apple/android/music/collection/mediaapi/fragment/B;Ljava/lang/String;J)Lt8/c;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    invoke-static {v7}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 419
    .line 420
    .line 421
    goto :goto_4

    .line 422
    :cond_17
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 423
    .line 424
    .line 425
    move-result-object v9

    .line 426
    if-eqz v9, :cond_18

    .line 427
    .line 428
    invoke-virtual {v9, v10}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 429
    .line 430
    .line 431
    :cond_18
    if-eqz v7, :cond_19

    .line 432
    .line 433
    if-eqz v8, :cond_19

    .line 434
    .line 435
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 436
    .line 437
    .line 438
    move-result-wide v8

    .line 439
    invoke-static {p0, v7, v8, v9}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a(Lcom/apple/android/music/collection/mediaapi/fragment/B;Ljava/lang/String;J)Lt8/c;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    invoke-static {v7}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 444
    .line 445
    .line 446
    :cond_19
    :goto_4
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 447
    .line 448
    invoke-interface {v7, v6, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_2

    .line 452
    .line 453
    :cond_1a
    check-cast p1, Ljava/util/Collection;

    .line 454
    .line 455
    if-eqz p1, :cond_1c

    .line 456
    .line 457
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 458
    .line 459
    .line 460
    move-result p1

    .line 461
    if-eqz p1, :cond_1b

    .line 462
    .line 463
    goto :goto_5

    .line 464
    :cond_1b
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 465
    .line 466
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 467
    .line 468
    .line 469
    :cond_1c
    :goto_5
    return-void

    .line 470
    :cond_1d
    :goto_6
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 474
    .line 475
    invoke-interface {p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 476
    .line 477
    .line 478
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 479
    .line 480
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 481
    .line 482
    .line 483
    return-void

    .line 484
    nop

    .line 485
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
