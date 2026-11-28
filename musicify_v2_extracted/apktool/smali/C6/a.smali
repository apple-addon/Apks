.class public final LC6/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(J)Ljava/util/Date;
    .locals 2

    .line 1
    const-wide/32 v0, 0x3a4fc880

    .line 2
    .line 3
    .line 4
    add-long/2addr p0, v0

    .line 5
    const-wide/16 v0, 0x3e8

    .line 6
    .line 7
    mul-long/2addr p0, v0

    .line 8
    new-instance v0, Ljava/util/Date;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public static b(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Album;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_13

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Album;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Album;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/16 v2, 0x320

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/16 v2, 0x321

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v2, ""

    .line 67
    .line 68
    if-eqz v1, :cond_1

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-eqz v3, :cond_1

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/AlbumCollectionItem;->setNonRepresentativeAlbumTitle(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    move-object v3, v2

    .line 92
    :goto_0
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const/16 v4, 0x322

    .line 103
    .line 104
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    if-eqz v4, :cond_2

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 123
    .line 124
    .line 125
    :cond_2
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/AlbumCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const/16 v3, 0xcc

    .line 133
    .line 134
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const/16 v4, 0xce

    .line 146
    .line 147
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloadedItemCount(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    sget-object v4, LB6/f$a;->DOWNLOADED:LB6/f$a;

    .line 163
    .line 164
    invoke-virtual {v4}, LB6/f$a;->e()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    const/4 v5, 0x0

    .line 169
    const/4 v6, 0x1

    .line 170
    if-ne v1, v4, :cond_3

    .line 171
    .line 172
    move v1, v6

    .line 173
    goto :goto_1

    .line 174
    :cond_3
    move v1, v5

    .line 175
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    sget-object v4, LB6/f$a;->DOWNLOADING:LB6/f$a;

    .line 187
    .line 188
    invoke-virtual {v4}, LB6/f$a;->e()I

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-ne v1, v4, :cond_4

    .line 193
    .line 194
    move v1, v6

    .line 195
    goto :goto_2

    .line 196
    :cond_4
    move v1, v5

    .line 197
    :goto_2
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setLikeState(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    const/16 v4, 0x324

    .line 216
    .line 217
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-wide/16 v7, 0x0

    .line 222
    .line 223
    if-eqz v1, :cond_5

    .line 224
    .line 225
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    if-eqz v4, :cond_5

    .line 230
    .line 231
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 236
    .line 237
    .line 238
    move-result-wide v9

    .line 239
    cmp-long v4, v9, v7

    .line 240
    .line 241
    if-lez v4, :cond_5

    .line 242
    .line 243
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 252
    .line 253
    .line 254
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-lez v1, :cond_6

    .line 263
    .line 264
    move v1, v6

    .line 265
    goto :goto_3

    .line 266
    :cond_6
    move v1, v5

    .line 267
    :goto_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {v1, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 275
    .line 276
    .line 277
    move-result-wide v9

    .line 278
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setCloudId(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    const/16 v2, 0x8

    .line 293
    .line 294
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 295
    .line 296
    .line 297
    move-result-wide v9

    .line 298
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 303
    .line 304
    .line 305
    move-result-wide v11

    .line 306
    cmp-long v1, v11, v7

    .line 307
    .line 308
    if-eqz v1, :cond_7

    .line 309
    .line 310
    invoke-static {v9, v10}, LC6/a;->a(J)Ljava/util/Date;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setReleaseDate(Ljava/util/Date;)V

    .line 315
    .line 316
    .line 317
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    const/16 v4, 0xc9

    .line 322
    .line 323
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setReleaseYear(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    const/4 v4, 0x3

    .line 335
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 336
    .line 337
    .line 338
    move-result-wide v7

    .line 339
    invoke-virtual {v0, v7, v8}, Lcom/apple/android/music/model/BaseContentItem;->setArtistPersistentId(J)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    const/16 v4, 0x192

    .line 347
    .line 348
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    xor-int/2addr v1, v6

    .line 353
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Album;->setHasPrimaryArtist(Z)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    const/4 v4, 0x5

    .line 365
    if-eqz v1, :cond_8

    .line 366
    .line 367
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/AlbumCollectionItem;->setContentType(I)V

    .line 368
    .line 369
    .line 370
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    const/16 v7, 0xca

    .line 375
    .line 376
    invoke-virtual {v1, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 381
    .line 382
    .line 383
    move-result-object v7

    .line 384
    invoke-virtual {v7, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    const/4 v7, 0x6

    .line 389
    if-ne v1, v2, :cond_9

    .line 390
    .line 391
    goto :goto_4

    .line 392
    :cond_9
    const/16 v2, 0x408

    .line 393
    .line 394
    if-ne v1, v2, :cond_a

    .line 395
    .line 396
    if-ne v3, v6, :cond_d

    .line 397
    .line 398
    move v5, v6

    .line 399
    goto :goto_4

    .line 400
    :cond_a
    const/16 v2, 0x200

    .line 401
    .line 402
    if-ne v1, v2, :cond_b

    .line 403
    .line 404
    move v5, v4

    .line 405
    goto :goto_4

    .line 406
    :cond_b
    const/16 v2, 0x800

    .line 407
    .line 408
    if-ne v1, v2, :cond_c

    .line 409
    .line 410
    const/4 v5, 0x4

    .line 411
    goto :goto_4

    .line 412
    :cond_c
    move v5, v7

    .line 413
    :cond_d
    :goto_4
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/AlbumCollectionItem;->setAlbumMediaType(I)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    invoke-virtual {v1, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 421
    .line 422
    .line 423
    move-result-wide v1

    .line 424
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setRepresentativeItemPersistentID(J)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v6}, Lcom/apple/android/music/model/BaseContentItem;->setStrictLibraryInstance(Z)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    const/16 v2, 0x323

    .line 435
    .line 436
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    if-eqz v1, :cond_e

    .line 441
    .line 442
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    if-eqz v2, :cond_e

    .line 447
    .line 448
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v2

    .line 456
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setGenreName(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 460
    .line 461
    .line 462
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    const/16 v2, 0x9

    .line 467
    .line 468
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 469
    .line 470
    .line 471
    move-result-wide v1

    .line 472
    const-wide/16 v5, 0x3e8

    .line 473
    .line 474
    mul-long/2addr v1, v5

    .line 475
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setFileSize(J)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    const/16 v2, 0x326

    .line 483
    .line 484
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    if-eqz v1, :cond_f

    .line 493
    .line 494
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 495
    .line 496
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    const/16 v2, 0x327

    .line 504
    .line 505
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    if-eqz v1, :cond_10

    .line 514
    .line 515
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 516
    .line 517
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    const/16 v2, 0x328

    .line 525
    .line 526
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    if-eqz v1, :cond_11

    .line 535
    .line 536
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 537
    .line 538
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    const/16 v2, 0x329

    .line 546
    .line 547
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    if-eqz v1, :cond_12

    .line 556
    .line 557
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 558
    .line 559
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    const/16 v2, 0xd3

    .line 567
    .line 568
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setAudioTraits(I)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    const/16 v2, 0x19b

    .line 580
    .line 581
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 582
    .line 583
    .line 584
    move-result v1

    .line 585
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setIsMasteredForItunes(Z)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    const/16 v2, 0xd

    .line 593
    .line 594
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 595
    .line 596
    .line 597
    move-result-wide v1

    .line 598
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setReportingAdamId(J)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    const/16 v2, 0xcf

    .line 606
    .line 607
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 608
    .line 609
    .line 610
    move-result v1

    .line 611
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setAvailableItemCount(I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 619
    .line 620
    .line 621
    move-result-wide v1

    .line 622
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setLatestItemDateAdded(Ljava/util/Date;)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    invoke-virtual {v1, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 634
    .line 635
    .line 636
    move-result-wide v1

    .line 637
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setLatestItemDateDownloaded(Ljava/util/Date;)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    const/4 v2, 0x7

    .line 649
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 650
    .line 651
    .line 652
    move-result-wide v1

    .line 653
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 654
    .line 655
    .line 656
    move-result-object v1

    .line 657
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setLatestItemDatePlayed(Ljava/util/Date;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    const/16 v2, 0xa

    .line 665
    .line 666
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 667
    .line 668
    .line 669
    move-result-wide v1

    .line 670
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setItemPlayCount(J)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 674
    .line 675
    .line 676
    move-result-object v1

    .line 677
    const/16 v2, 0xd0

    .line 678
    .line 679
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 680
    .line 681
    .line 682
    move-result v1

    .line 683
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setPinAction(I)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    const/16 v2, 0x258

    .line 691
    .line 692
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkVariantsInfo(Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    const/16 v2, 0x193

    .line 704
    .line 705
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setPrerelease(Z)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 713
    .line 714
    .line 715
    move-result-object v1

    .line 716
    const/16 v2, 0x194

    .line 717
    .line 718
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 719
    .line 720
    .line 721
    move-result v1

    .line 722
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setCountdownEnabled(Z)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 726
    .line 727
    .line 728
    move-result-object v1

    .line 729
    const/16 v2, 0xd1

    .line 730
    .line 731
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setAlbumType(I)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    const/16 v2, 0xb

    .line 743
    .line 744
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 745
    .line 746
    .line 747
    move-result-wide v1

    .line 748
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->setExpectedReleaseDate(J)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 752
    .line 753
    .line 754
    move-result-object v1

    .line 755
    const/16 v2, 0x259

    .line 756
    .line 757
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v1

    .line 761
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->setChannelId(Ljava/lang/String;)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 765
    .line 766
    .line 767
    move-result-object p0

    .line 768
    const/16 v1, 0x195

    .line 769
    .line 770
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 771
    .line 772
    .line 773
    move-result p0

    .line 774
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/AlbumCollectionItem;->setIsFollowed(Z)V

    .line 775
    .line 776
    .line 777
    return-object v0

    .line 778
    :cond_13
    new-instance p0, LA6/b;

    .line 779
    .line 780
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 781
    .line 782
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 783
    .line 784
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 785
    .line 786
    .line 787
    const-string v1, "ERROR Invalid SVAlbum shared_ptr"

    .line 788
    .line 789
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 790
    .line 791
    .line 792
    throw p0
.end method

.method public static c(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/ArtistCollectionItem;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v6, 0x2

    .line 30
    invoke-virtual {v2, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v8, 0x3

    .line 39
    invoke-virtual {v2, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 40
    .line 41
    .line 42
    move-result-wide v8

    .line 43
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/4 v10, 0x4

    .line 48
    invoke-virtual {v2, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v10

    .line 52
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v12, 0x5

    .line 57
    invoke-virtual {v2, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 58
    .line 59
    .line 60
    move-result-wide v12

    .line 61
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const/16 v14, 0xc8

    .line 66
    .line 67
    invoke-virtual {v2, v14}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 72
    .line 73
    .line 74
    move-result-object v14

    .line 75
    const/16 v15, 0xcd

    .line 76
    .line 77
    invoke-virtual {v14, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 78
    .line 79
    .line 80
    move-result v14

    .line 81
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 82
    .line 83
    .line 84
    move-result-object v15

    .line 85
    const/16 v3, 0x320

    .line 86
    .line 87
    invoke-virtual {v15, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-eqz v3, :cond_0

    .line 96
    .line 97
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    const-string v15, ""

    .line 106
    .line 107
    :goto_0
    new-instance v3, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 108
    .line 109
    invoke-direct {v3}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 110
    .line 111
    .line 112
    move-wide/from16 v16, v0

    .line 113
    .line 114
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const/16 v1, 0x322

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_1

    .line 129
    .line 130
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 131
    .line 132
    invoke-virtual {v3, v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const/16 v1, 0x324

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_2

    .line 150
    .line 151
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 152
    .line 153
    invoke-virtual {v3, v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const/16 v1, 0x325

    .line 161
    .line 162
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {v0}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    if-eqz v0, :cond_3

    .line 171
    .line 172
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 173
    .line 174
    invoke-virtual {v3, v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    const/16 v1, 0x326

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {v0}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-eqz v0, :cond_4

    .line 192
    .line 193
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 194
    .line 195
    invoke-virtual {v3, v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 203
    .line 204
    .line 205
    move-result-wide v0

    .line 206
    invoke-virtual {v3, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, v15}, Lcom/apple/android/music/model/ArtistCollectionItem;->setArtistName(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x1

    .line 220
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setInLibrary(Z)V

    .line 221
    .line 222
    .line 223
    const-wide/16 v0, 0x3e8

    .line 224
    .line 225
    mul-long/2addr v4, v0

    .line 226
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/model/ArtistCollectionItem;->setFileSize(J)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3, v14}, Lcom/apple/android/music/model/BaseContentItem;->setLibraryItemCount(I)V

    .line 233
    .line 234
    .line 235
    invoke-static {v6, v7}, LC6/a;->a(J)Ljava/util/Date;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setLatestItemDateAdded(Ljava/util/Date;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v8, v9}, LC6/a;->a(J)Ljava/util/Date;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setLatestItemDateDownloaded(Ljava/util/Date;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v10, v11}, LC6/a;->a(J)Ljava/util/Date;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setLatestItemDatePlayed(Ljava/util/Date;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v3, v12, v13}, Lcom/apple/android/music/model/ArtistCollectionItem;->setItemPlayCount(J)V

    .line 257
    .line 258
    .line 259
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    const/16 v1, 0x323

    .line 264
    .line 265
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    if-eqz v0, :cond_5

    .line 270
    .line 271
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    if-eqz v1, :cond_5

    .line 276
    .line 277
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 286
    .line 287
    .line 288
    goto :goto_1

    .line 289
    :cond_5
    const/4 v1, 0x0

    .line 290
    :goto_1
    invoke-virtual {v3, v1}, Lcom/apple/android/music/model/ArtistCollectionItem;->setCloudId(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    const/4 v1, 0x6

    .line 298
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 299
    .line 300
    .line 301
    move-result-wide v0

    .line 302
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    const/16 v4, 0xcb

    .line 307
    .line 308
    invoke-virtual {v2, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/ArtistCollectionItem;->setFavoriteState(I)V

    .line 313
    .line 314
    .line 315
    const-wide/16 v4, 0x0

    .line 316
    .line 317
    cmp-long v2, v0, v4

    .line 318
    .line 319
    if-eqz v2, :cond_6

    .line 320
    .line 321
    invoke-static {v0, v1}, LC6/a;->a(J)Ljava/util/Date;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setDateFavorited(Ljava/util/Date;)V

    .line 326
    .line 327
    .line 328
    :cond_6
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    const/16 v1, 0xcc

    .line 333
    .line 334
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setPinAction(I)V

    .line 339
    .line 340
    .line 341
    return-object v3

    .line 342
    :cond_7
    new-instance v0, LA6/b;

    .line 343
    .line 344
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 345
    .line 346
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 347
    .line 348
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 349
    .line 350
    .line 351
    const-string v2, "ERROR Invalid SVArtist shared_ptr"

    .line 352
    .line 353
    invoke-direct {v0, v2, v1}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 354
    .line 355
    .line 356
    throw v0
.end method

.method public static d(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Collaborator;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Collaborator;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Collaborator;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Collaborator;->setPersistentID(J)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Collaborator;->setPlaylistPersistentID(J)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Collaborator;->setPlaylistStoreCloudID(J)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Collaborator;->setPersonPersistentID(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/16 v2, 0x64

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Collaborator;->setRole(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const/16 v2, 0xc8

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Collaborator;->setDaapLightProfile(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const/16 v2, 0x320

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_0

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-eqz v2, :cond_0

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Collaborator;->setSocialProfileId(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 115
    .line 116
    .line 117
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const/16 v2, 0x321

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v1, :cond_1

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-eqz v2, :cond_1

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Collaborator;->setHandle(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 147
    .line 148
    .line 149
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    const/16 v2, 0x322

    .line 154
    .line 155
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    if-eqz v1, :cond_2

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    if-eqz v2, :cond_2

    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Collaborator;->setName(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 179
    .line 180
    .line 181
    :cond_2
    new-instance v1, Lcom/apple/android/music/model/Artwork;

    .line 182
    .line 183
    invoke-direct {v1}, Lcom/apple/android/music/model/Artwork;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    const/16 v2, 0x323

    .line 191
    .line 192
    invoke-virtual {p0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    if-eqz p0, :cond_3

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    if-eqz v2, :cond_3

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    iput-object v2, v1, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 215
    .line 216
    .line 217
    :cond_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Collaborator;->setArtwork(Lcom/apple/android/music/model/Artwork;)V

    .line 218
    .line 219
    .line 220
    return-object v0

    .line 221
    :cond_4
    new-instance p0, LA6/b;

    .line 222
    .line 223
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 224
    .line 225
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 226
    .line 227
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 228
    .line 229
    .line 230
    const-string v1, "ERROR Invalid SVCollaborator"

    .line 231
    .line 232
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 233
    .line 234
    .line 235
    throw p0
.end method

.method public static e(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Composer;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Composer;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Composer;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const/16 v1, 0x320

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 v1, 0x0

    .line 58
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Composer;->setTitle(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_1
    new-instance p0, LA6/b;

    .line 63
    .line 64
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 65
    .line 66
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 69
    .line 70
    .line 71
    const-string v1, "ERROR Invalid SVComposer"

    .line 72
    .line 73
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 74
    .line 75
    .line 76
    throw p0
.end method

.method public static f(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Genre;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Genre;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Genre;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Genre;->setPersistentId(J)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/16 v1, 0x320

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Genre;->setLabel(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-object v0

    .line 56
    :cond_1
    new-instance p0, LA6/b;

    .line 57
    .line 58
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 59
    .line 60
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 61
    .line 62
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "ERROR Invalid SVGenre"

    .line 66
    .line 67
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 68
    .line 69
    .line 70
    throw p0
.end method

.method public static g(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/BasePlaybackItem;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/16 v1, 0xce

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/model/Song;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/apple/android/music/model/Song;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, p0}, LC6/a;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 v1, 0x408

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/model/MusicVideo;

    .line 37
    .line 38
    invoke-direct {v1}, Lcom/apple/android/music/model/MusicVideo;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-static {v1, p0}, LC6/a;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/16 v1, 0x200

    .line 46
    .line 47
    if-ne v0, v1, :cond_2

    .line 48
    .line 49
    new-instance v1, Lcom/apple/android/music/model/TvEpisode;

    .line 50
    .line 51
    invoke-direct {v1}, Lcom/apple/android/music/model/TvEpisode;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-static {v1, p0}, LC6/a;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/16 v1, 0x800

    .line 59
    .line 60
    if-ne v0, v1, :cond_3

    .line 61
    .line 62
    new-instance v1, Lcom/apple/android/music/model/Movie;

    .line 63
    .line 64
    invoke-direct {v1}, Lcom/apple/android/music/model/Movie;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-static {v1, p0}, LC6/a;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const/4 v1, 0x0

    .line 72
    :goto_0
    if-eqz v1, :cond_4

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_4
    new-instance p0, LA6/b;

    .line 76
    .line 77
    const-string v1, "ERROR Invalid SVItem mediaType: "

    .line 78
    .line 79
    invoke-static {v0, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 84
    .line 85
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 86
    .line 87
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, v0, v1}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :cond_5
    new-instance p0, LA6/b;

    .line 95
    .line 96
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 97
    .line 98
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 99
    .line 100
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 101
    .line 102
    .line 103
    const-string v1, "ERROR Invalid SVItem shared_ptr"

    .line 104
    .line 105
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 106
    .line 107
    .line 108
    throw p0
.end method

.method public static h(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/SocialProfile;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/SocialProfile;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0x321

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/16 v3, 0x320

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/16 v4, 0x323

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const/16 v5, 0x322

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/SocialProfile;->setHandle(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 72
    .line 73
    .line 74
    :cond_0
    if-eqz v2, :cond_1

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v3, :cond_2

    .line 97
    .line 98
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_2

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 116
    .line 117
    .line 118
    :cond_2
    if-eqz v4, :cond_3

    .line 119
    .line 120
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    if-eqz v1, :cond_3

    .line 125
    .line 126
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 138
    .line 139
    .line 140
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 145
    .line 146
    .line 147
    move-result-wide v1

    .line 148
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :cond_4
    new-instance p0, LA6/b;

    .line 153
    .line 154
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 155
    .line 156
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 157
    .line 158
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 159
    .line 160
    .line 161
    const-string v1, "ERROR Invalid SVPerson"

    .line 162
    .line 163
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 164
    .line 165
    .line 166
    throw p0
.end method

.method public static i(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Playlist;
    .locals 42
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    const/4 v1, 0x4

    .line 2
    const/4 v2, 0x0

    .line 3
    const/4 v3, 0x2

    .line 4
    const/4 v4, 0x1

    .line 5
    const/4 v5, 0x6

    .line 6
    const/4 v6, 0x3

    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 8
    .line 9
    .line 10
    move-result-object v7

    .line 11
    if-eqz v7, :cond_18

    .line 12
    .line 13
    new-instance v7, Lcom/apple/android/music/model/Playlist;

    .line 14
    .line 15
    invoke-direct {v7}, Lcom/apple/android/music/model/Playlist;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 23
    .line 24
    .line 25
    move-result-wide v8

    .line 26
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    const/16 v9, 0x322

    .line 34
    .line 35
    invoke-virtual {v8, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    if-eqz v8, :cond_0

    .line 44
    .line 45
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v10, 0x0

    .line 54
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {v8, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 59
    .line 60
    .line 61
    move-result-wide v11

    .line 62
    const-wide/16 v13, 0x0

    .line 63
    .line 64
    cmp-long v6, v11, v13

    .line 65
    .line 66
    if-eqz v6, :cond_1

    .line 67
    .line 68
    invoke-static {v11, v12}, LC6/a;->a(J)Ljava/util/Date;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {v7, v6}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLastDatePlayed(Ljava/util/Date;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v6, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 80
    .line 81
    .line 82
    move-result-wide v11

    .line 83
    cmp-long v6, v11, v13

    .line 84
    .line 85
    if-eqz v6, :cond_2

    .line 86
    .line 87
    invoke-virtual {v7, v11, v12}, Lcom/apple/android/music/model/BaseContentItem;->setPlayCount(J)V

    .line 88
    .line 89
    .line 90
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 95
    .line 96
    .line 97
    move-result-wide v11

    .line 98
    cmp-long v6, v11, v13

    .line 99
    .line 100
    if-eqz v6, :cond_3

    .line 101
    .line 102
    invoke-static {v11, v12}, LC6/a;->a(J)Ljava/util/Date;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v7, v6}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setDateCreated(Ljava/util/Date;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {v6, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 114
    .line 115
    .line 116
    move-result-wide v15

    .line 117
    cmp-long v3, v15, v13

    .line 118
    .line 119
    if-eqz v3, :cond_4

    .line 120
    .line 121
    invoke-static/range {v15 .. v16}, LC6/a;->a(J)Ljava/util/Date;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLastModifiedDate(Ljava/util/Date;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    const/16 v6, 0x323

    .line 133
    .line 134
    invoke-virtual {v3, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_5
    const/4 v6, 0x0

    .line 153
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    const/16 v8, 0x190

    .line 158
    .line 159
    invoke-virtual {v3, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    const/16 v9, 0x191

    .line 168
    .line 169
    invoke-virtual {v8, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-virtual {v9, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 178
    .line 179
    .line 180
    move-result-wide v17

    .line 181
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    move-wide/from16 v19, v13

    .line 186
    .line 187
    invoke-virtual {v9, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 188
    .line 189
    .line 190
    move-result-wide v13

    .line 191
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    const/16 v9, 0x320

    .line 196
    .line 197
    invoke-virtual {v1, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-eqz v1, :cond_6

    .line 206
    .line 207
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_6
    const/4 v9, 0x0

    .line 216
    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    const/16 v2, 0x321

    .line 221
    .line 222
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    if-eqz v1, :cond_7

    .line 227
    .line 228
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    if-eqz v2, :cond_7

    .line 233
    .line 234
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 239
    .line 240
    .line 241
    move-result-wide v21

    .line 242
    cmp-long v2, v21, v19

    .line 243
    .line 244
    if-lez v2, :cond_7

    .line 245
    .line 246
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 255
    .line 256
    .line 257
    :cond_7
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    const/16 v2, 0x258

    .line 262
    .line 263
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    const/16 v4, 0x192

    .line 272
    .line 273
    invoke-virtual {v2, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    const/16 v5, 0x193

    .line 282
    .line 283
    invoke-virtual {v4, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    const/16 v0, 0x19d

    .line 292
    .line 293
    invoke-virtual {v5, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    move-object/from16 v24, v6

    .line 302
    .line 303
    const/16 v6, 0xcd

    .line 304
    .line 305
    invoke-virtual {v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    move-object/from16 v25, v10

    .line 314
    .line 315
    const/4 v10, 0x7

    .line 316
    move-wide/from16 v26, v11

    .line 317
    .line 318
    invoke-virtual {v6, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 319
    .line 320
    .line 321
    move-result-wide v10

    .line 322
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 323
    .line 324
    .line 325
    move-result-object v6

    .line 326
    const/16 v12, 0x194

    .line 327
    .line 328
    invoke-virtual {v6, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 333
    .line 334
    .line 335
    move-result-object v12

    .line 336
    move-wide/from16 v28, v15

    .line 337
    .line 338
    const/16 v15, 0x198

    .line 339
    .line 340
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 341
    .line 342
    .line 343
    move-result v12

    .line 344
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 345
    .line 346
    .line 347
    move-result-object v15

    .line 348
    move-wide/from16 v30, v10

    .line 349
    .line 350
    const/16 v10, 0x19b

    .line 351
    .line 352
    invoke-virtual {v15, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    const/16 v15, 0x195

    .line 361
    .line 362
    invoke-virtual {v11, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 363
    .line 364
    .line 365
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 366
    .line 367
    .line 368
    move-result-object v11

    .line 369
    const/16 v15, 0xc8

    .line 370
    .line 371
    invoke-virtual {v11, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 372
    .line 373
    .line 374
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 375
    .line 376
    .line 377
    move-result-object v11

    .line 378
    const/16 v15, 0x196

    .line 379
    .line 380
    invoke-virtual {v11, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 381
    .line 382
    .line 383
    move-result v11

    .line 384
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 385
    .line 386
    .line 387
    move-result-object v15

    .line 388
    invoke-virtual {v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->isShareable()Z

    .line 389
    .line 390
    .line 391
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 392
    .line 393
    .line 394
    move-result-object v15

    .line 395
    move/from16 v16, v5

    .line 396
    .line 397
    const/16 v5, 0x259

    .line 398
    .line 399
    invoke-virtual {v15, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 404
    .line 405
    .line 406
    move-result-object v15

    .line 407
    invoke-virtual {v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 408
    .line 409
    .line 410
    move-result v15

    .line 411
    invoke-static {v15}, LB6/f$a;->a(I)V

    .line 412
    .line 413
    .line 414
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 415
    .line 416
    .line 417
    move-result-object v15

    .line 418
    invoke-virtual {v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 419
    .line 420
    .line 421
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 422
    .line 423
    .line 424
    move-result-object v15

    .line 425
    move/from16 v32, v0

    .line 426
    .line 427
    const/16 v0, 0x197

    .line 428
    .line 429
    invoke-virtual {v15, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 434
    .line 435
    .line 436
    move-result-object v15

    .line 437
    move/from16 v33, v0

    .line 438
    .line 439
    const/16 v0, 0x199

    .line 440
    .line 441
    invoke-virtual {v15, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 446
    .line 447
    .line 448
    move-result-object v15

    .line 449
    move/from16 v34, v10

    .line 450
    .line 451
    const/16 v10, 0x25a

    .line 452
    .line 453
    invoke-virtual {v15, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v10

    .line 457
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 458
    .line 459
    .line 460
    move-result-object v15

    .line 461
    move/from16 v35, v12

    .line 462
    .line 463
    const/4 v12, 0x5

    .line 464
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 465
    .line 466
    .line 467
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 468
    .line 469
    .line 470
    move-result-object v12

    .line 471
    const/16 v15, 0x19a

    .line 472
    .line 473
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 474
    .line 475
    .line 476
    move-result v12

    .line 477
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 478
    .line 479
    .line 480
    move-result-object v15

    .line 481
    move/from16 v23, v12

    .line 482
    .line 483
    const/16 v12, 0xc9

    .line 484
    .line 485
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 486
    .line 487
    .line 488
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 489
    .line 490
    .line 491
    move-result-object v12

    .line 492
    const/16 v15, 0xca

    .line 493
    .line 494
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 495
    .line 496
    .line 497
    move-result v12

    .line 498
    const/4 v15, 0x6

    .line 499
    new-array v15, v15, [I

    .line 500
    .line 501
    fill-array-data v15, :array_0

    .line 502
    .line 503
    .line 504
    move-object/from16 v22, v15

    .line 505
    .line 506
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 507
    .line 508
    .line 509
    move-result-object v15

    .line 510
    move/from16 v36, v12

    .line 511
    .line 512
    const/16 v12, 0xcb

    .line 513
    .line 514
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 515
    .line 516
    .line 517
    move-result v12

    .line 518
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 519
    .line 520
    .line 521
    move-result-object v15

    .line 522
    move/from16 v37, v12

    .line 523
    .line 524
    const/16 v12, 0x25b

    .line 525
    .line 526
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v12

    .line 530
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 531
    .line 532
    .line 533
    move-result-object v15

    .line 534
    move-object/from16 v38, v12

    .line 535
    .line 536
    const/16 v12, 0x19c

    .line 537
    .line 538
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 539
    .line 540
    .line 541
    move-result v12

    .line 542
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 543
    .line 544
    .line 545
    move-result-object v15

    .line 546
    move/from16 v39, v12

    .line 547
    .line 548
    const/16 v12, 0x25c

    .line 549
    .line 550
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v12

    .line 554
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 555
    .line 556
    .line 557
    move-result-object v15

    .line 558
    move-object/from16 v40, v12

    .line 559
    .line 560
    const/16 v12, 0x19e

    .line 561
    .line 562
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 563
    .line 564
    .line 565
    move-result v12

    .line 566
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 567
    .line 568
    .line 569
    move-result-object v15

    .line 570
    move/from16 v41, v12

    .line 571
    .line 572
    const/16 v12, 0x325

    .line 573
    .line 574
    invoke-virtual {v15, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 575
    .line 576
    .line 577
    move-result-object v12

    .line 578
    invoke-static {v12}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v12

    .line 582
    if-eqz v12, :cond_8

    .line 583
    .line 584
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 585
    .line 586
    invoke-virtual {v7, v15, v12}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    :cond_8
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 590
    .line 591
    .line 592
    move-result-object v12

    .line 593
    const/16 v15, 0x327

    .line 594
    .line 595
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 596
    .line 597
    .line 598
    move-result-object v12

    .line 599
    invoke-static {v12}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v12

    .line 603
    if-eqz v12, :cond_9

    .line 604
    .line 605
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 606
    .line 607
    invoke-virtual {v7, v15, v12}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    :cond_9
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 611
    .line 612
    .line 613
    move-result-object v12

    .line 614
    const/16 v15, 0x328

    .line 615
    .line 616
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 617
    .line 618
    .line 619
    move-result-object v12

    .line 620
    invoke-static {v12}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v12

    .line 624
    if-eqz v12, :cond_a

    .line 625
    .line 626
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 627
    .line 628
    invoke-virtual {v7, v15, v12}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    :cond_a
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 632
    .line 633
    .line 634
    move-result-object v12

    .line 635
    const/16 v15, 0x329

    .line 636
    .line 637
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 638
    .line 639
    .line 640
    move-result-object v12

    .line 641
    invoke-static {v12}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v12

    .line 645
    if-eqz v12, :cond_b

    .line 646
    .line 647
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 648
    .line 649
    invoke-virtual {v7, v15, v12}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 650
    .line 651
    .line 652
    :cond_b
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 653
    .line 654
    .line 655
    move-result-object v12

    .line 656
    const/16 v15, 0x326

    .line 657
    .line 658
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 659
    .line 660
    .line 661
    move-result-object v12

    .line 662
    if-eqz v12, :cond_c

    .line 663
    .line 664
    invoke-virtual {v12}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 665
    .line 666
    .line 667
    move-result-object v15

    .line 668
    if-eqz v15, :cond_c

    .line 669
    .line 670
    invoke-virtual {v12}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 671
    .line 672
    .line 673
    move-result-object v15

    .line 674
    invoke-virtual {v15}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v15

    .line 678
    invoke-virtual {v12}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 679
    .line 680
    .line 681
    goto :goto_3

    .line 682
    :cond_c
    const/4 v15, 0x0

    .line 683
    :goto_3
    if-eqz v15, :cond_d

    .line 684
    .line 685
    sget-object v12, Lcom/apple/android/music/model/CoverArtworkRecipe;->Companion:Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;

    .line 686
    .line 687
    invoke-virtual {v12, v15}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;->createCoverArtworkRecipe(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 688
    .line 689
    .line 690
    move-result-object v12

    .line 691
    invoke-virtual {v7, v12}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 692
    .line 693
    .line 694
    :cond_d
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 695
    .line 696
    .line 697
    move-result-object v12

    .line 698
    const/16 v15, 0x25e

    .line 699
    .line 700
    invoke-virtual {v12, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v12

    .line 704
    invoke-virtual {v7, v12}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkVariantsInfo(Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v7, v10}, Lcom/apple/android/music/model/Playlist;->setCloudLibraryUniversalId(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/Playlist;->setGlobalId(Ljava/lang/String;)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v1

    .line 720
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 721
    .line 722
    .line 723
    move-result v1

    .line 724
    if-eqz v1, :cond_f

    .line 725
    .line 726
    if-nez v4, :cond_e

    .line 727
    .line 728
    if-nez v34, :cond_e

    .line 729
    .line 730
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 735
    .line 736
    .line 737
    goto :goto_4

    .line 738
    :cond_e
    invoke-static/range {v17 .. v18}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    :cond_f
    :goto_4
    invoke-static/range {v17 .. v18}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    move-result-object v1

    .line 749
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/Playlist;->setCloudId(Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    if-eqz v25, :cond_10

    .line 753
    .line 754
    invoke-virtual/range {v25 .. v25}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 755
    .line 756
    .line 757
    move-result-object v10

    .line 758
    goto :goto_5

    .line 759
    :cond_10
    move-object/from16 v10, v25

    .line 760
    .line 761
    :goto_5
    invoke-virtual {v7, v10}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 762
    .line 763
    .line 764
    if-eqz v24, :cond_11

    .line 765
    .line 766
    new-instance v1, Lcom/apple/android/music/model/Notes;

    .line 767
    .line 768
    invoke-direct {v1}, Lcom/apple/android/music/model/Notes;-><init>()V

    .line 769
    .line 770
    .line 771
    invoke-virtual/range {v24 .. v24}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v10

    .line 775
    invoke-virtual {v1, v10}, Lcom/apple/android/music/model/Notes;->setStandardNotes(Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/BaseContentItem;->setNotes(Lcom/apple/android/music/model/Notes;)V

    .line 779
    .line 780
    .line 781
    :cond_11
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    const/16 v10, 0x25d

    .line 786
    .line 787
    invoke-virtual {v1, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v1

    .line 791
    invoke-virtual {v7, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteUrl(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 795
    .line 796
    .line 797
    move-result-object v1

    .line 798
    const/16 v10, 0xce

    .line 799
    .line 800
    invoke-virtual {v1, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    move v10, v0

    .line 805
    int-to-long v0, v1

    .line 806
    invoke-virtual {v7, v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteExpiry(J)V

    .line 807
    .line 808
    .line 809
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 810
    .line 811
    .line 812
    move-result-object v0

    .line 813
    const/16 v1, 0xcc

    .line 814
    .line 815
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 816
    .line 817
    .line 818
    move-result v0

    .line 819
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteType(I)V

    .line 820
    .line 821
    .line 822
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    const/16 v1, 0xcf

    .line 827
    .line 828
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 829
    .line 830
    .line 831
    move-result v0

    .line 832
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPinAction(I)V

    .line 833
    .line 834
    .line 835
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 836
    .line 837
    .line 838
    move-result-object v0

    .line 839
    const/16 v1, 0x8

    .line 840
    .line 841
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 842
    .line 843
    .line 844
    move-result-wide v0

    .line 845
    long-to-int v0, v0

    .line 846
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 847
    .line 848
    .line 849
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 850
    .line 851
    .line 852
    move-result-object v0

    .line 853
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 854
    .line 855
    .line 856
    move-result v0

    .line 857
    sget-object v1, LB6/f$a;->DOWNLOADED:LB6/f$a;

    .line 858
    .line 859
    invoke-virtual {v1}, LB6/f$a;->e()I

    .line 860
    .line 861
    .line 862
    move-result v1

    .line 863
    if-ne v0, v1, :cond_12

    .line 864
    .line 865
    const/4 v0, 0x1

    .line 866
    goto :goto_6

    .line 867
    :cond_12
    const/4 v0, 0x0

    .line 868
    :goto_6
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 869
    .line 870
    .line 871
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 876
    .line 877
    .line 878
    move-result v0

    .line 879
    sget-object v1, LB6/f$a;->DOWNLOADING:LB6/f$a;

    .line 880
    .line 881
    invoke-virtual {v1}, LB6/f$a;->e()I

    .line 882
    .line 883
    .line 884
    move-result v1

    .line 885
    if-ne v0, v1, :cond_13

    .line 886
    .line 887
    const/4 v0, 0x1

    .line 888
    goto :goto_7

    .line 889
    :cond_13
    const/4 v0, 0x0

    .line 890
    :goto_7
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {v7, v9}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCuratorName(Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    cmp-long v0, v17, v19

    .line 897
    .line 898
    if-nez v0, :cond_15

    .line 899
    .line 900
    if-nez v33, :cond_14

    .line 901
    .line 902
    goto :goto_8

    .line 903
    :cond_14
    const/4 v0, 0x0

    .line 904
    goto :goto_9

    .line 905
    :cond_15
    :goto_8
    const/4 v0, 0x1

    .line 906
    :goto_9
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 907
    .line 908
    .line 909
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 910
    .line 911
    .line 912
    move-result-object v0

    .line 913
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 914
    .line 915
    .line 916
    move-result v0

    .line 917
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLikeState(I)V

    .line 918
    .line 919
    .line 920
    if-eqz v32, :cond_16

    .line 921
    .line 922
    invoke-virtual {v7, v6}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 923
    .line 924
    .line 925
    goto :goto_b

    .line 926
    :cond_16
    if-eqz v6, :cond_17

    .line 927
    .line 928
    if-eqz v2, :cond_17

    .line 929
    .line 930
    const/4 v0, 0x1

    .line 931
    goto :goto_a

    .line 932
    :cond_17
    const/4 v0, 0x0

    .line 933
    :goto_a
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 934
    .line 935
    .line 936
    :goto_b
    invoke-virtual {v7, v8}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSmart(Z)V

    .line 937
    .line 938
    .line 939
    invoke-virtual {v7, v11}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsFolder(Z)V

    .line 940
    .line 941
    .line 942
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsSmartGenius(Z)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v7, v13, v14}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setParentPersistentId(J)V

    .line 946
    .line 947
    .line 948
    invoke-virtual {v7, v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setOwner(Z)V

    .line 949
    .line 950
    .line 951
    invoke-virtual {v7, v5}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v7, v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setHasCloudArtwork(Z)V

    .line 955
    .line 956
    .line 957
    const/4 v0, 0x1

    .line 958
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setStrictLibraryInstance(Z)V

    .line 959
    .line 960
    .line 961
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->isShareable()Z

    .line 966
    .line 967
    .line 968
    move-result v0

    .line 969
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setShareable(Z)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {v7, v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSubscribed(Z)V

    .line 973
    .line 974
    .line 975
    move/from16 v0, v35

    .line 976
    .line 977
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSharedPlaylist(Z)V

    .line 978
    .line 979
    .line 980
    move/from16 v0, v23

    .line 981
    .line 982
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setChart(Z)V

    .line 983
    .line 984
    .line 985
    move-object/from16 v0, v38

    .line 986
    .line 987
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setVersionHash(Ljava/lang/String;)V

    .line 988
    .line 989
    .line 990
    move/from16 v0, v34

    .line 991
    .line 992
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsPublic(Z)V

    .line 993
    .line 994
    .line 995
    move/from16 v0, v39

    .line 996
    .line 997
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPersonalMix(Z)V

    .line 998
    .line 999
    .line 1000
    move-object/from16 v0, v40

    .line 1001
    .line 1002
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPersonalMixSortKey(Ljava/lang/String;)V

    .line 1003
    .line 1004
    .line 1005
    move/from16 v0, v36

    .line 1006
    .line 1007
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSortDescriptor(I)V

    .line 1008
    .line 1009
    .line 1010
    move/from16 v0, v37

    .line 1011
    .line 1012
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSortOrder(I)V

    .line 1013
    .line 1014
    .line 1015
    move-object/from16 v0, v22

    .line 1016
    .line 1017
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setAvailableSortDescriptors([I)V

    .line 1018
    .line 1019
    .line 1020
    move/from16 v0, v32

    .line 1021
    .line 1022
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsCollaborative(Z)V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsCollaborativeInCatalog(Z)V

    .line 1026
    .line 1027
    .line 1028
    move/from16 v0, v16

    .line 1029
    .line 1030
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/BaseContentItem;->setContainerCollaboratorStatus(I)V

    .line 1031
    .line 1032
    .line 1033
    move/from16 v0, v41

    .line 1034
    .line 1035
    invoke-virtual {v7, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setFavoritesPlaylist(Z)V

    .line 1036
    .line 1037
    .line 1038
    move-wide/from16 v0, v30

    .line 1039
    .line 1040
    invoke-virtual {v7, v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setNonCollaborativeTracksCount(J)V

    .line 1041
    .line 1042
    .line 1043
    invoke-virtual {v7}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLikeState()I

    .line 1044
    .line 1045
    .line 1046
    invoke-virtual {v7}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v7}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist()Z

    .line 1050
    .line 1051
    .line 1052
    invoke-static/range {v28 .. v29}, LC6/a;->a(J)Ljava/util/Date;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    invoke-static/range {v26 .. v27}, LC6/a;->a(J)Ljava/util/Date;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1064
    .line 1065
    .line 1066
    return-object v7

    .line 1067
    :cond_18
    new-instance v0, LA6/b;

    .line 1068
    .line 1069
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 1070
    .line 1071
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 1072
    .line 1073
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 1074
    .line 1075
    .line 1076
    const-string v2, "ERROR Invalid SVPlaylist"

    .line 1077
    .line 1078
    invoke-direct {v0, v2, v1}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 1079
    .line 1080
    .line 1081
    throw v0

    .line 1082
    nop

    .line 1083
    :array_0
    .array-data 4
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
    .end array-data
.end method

.method public static j(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Reaction;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Reaction;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Reaction;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Reaction;->setPersistentID(J)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Reaction;->setPlaylistItemPersistentID(J)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Reaction;->setPersonPersistentID(J)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Reaction;->setReactionDate(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x3

    .line 64
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v1

    .line 68
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/Reaction;->setPlaylistPersistentID(J)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/16 v2, 0x64

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_0

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eqz v2, :cond_0

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Reaction;->setReaction(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 101
    .line 102
    .line 103
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const/16 v2, 0x65

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_1

    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    if-eqz v2, :cond_1

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Reaction;->setPersonName(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 133
    .line 134
    .line 135
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    const/16 v2, 0x66

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-eqz v1, :cond_2

    .line 146
    .line 147
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-eqz v2, :cond_2

    .line 152
    .line 153
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/Reaction;->setPersonCloudIdentifier(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 165
    .line 166
    .line 167
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const/16 v1, 0x67

    .line 172
    .line 173
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-eqz p0, :cond_3

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    if-eqz v1, :cond_3

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Reaction;->setPersonArtworkURL(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 197
    .line 198
    .line 199
    :cond_3
    return-object v0

    .line 200
    :cond_4
    new-instance p0, LA6/b;

    .line 201
    .line 202
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 203
    .line 204
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 205
    .line 206
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 207
    .line 208
    .line 209
    const-string v1, "ERROR Invalid SVReaction"

    .line 210
    .line 211
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 212
    .line 213
    .line 214
    throw p0
.end method

.method public static k(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/TvSeason;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_7

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/model/TvSeason;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/model/TvSeason;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/16 v2, 0x320

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const/16 v2, 0x321

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-eqz v2, :cond_2

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_1

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const/16 v4, 0x322

    .line 94
    .line 95
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_1

    .line 100
    .line 101
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-eqz v4, :cond_1

    .line 106
    .line 107
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 116
    .line 117
    .line 118
    :cond_1
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 122
    .line 123
    .line 124
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    const/16 v2, 0xcc

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    sget-object v3, LB6/f$a;->DOWNLOADED:LB6/f$a;

    .line 146
    .line 147
    invoke-virtual {v3}, LB6/f$a;->e()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    const/4 v4, 0x0

    .line 152
    const/4 v5, 0x1

    .line 153
    if-ne v1, v3, :cond_3

    .line 154
    .line 155
    move v1, v5

    .line 156
    goto :goto_0

    .line 157
    :cond_3
    move v1, v4

    .line 158
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    sget-object v3, LB6/f$a;->DOWNLOADING:LB6/f$a;

    .line 170
    .line 171
    invoke-virtual {v3}, LB6/f$a;->e()I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-ne v1, v3, :cond_4

    .line 176
    .line 177
    move v1, v5

    .line 178
    goto :goto_1

    .line 179
    :cond_4
    move v1, v4

    .line 180
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setLikeState(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    const/16 v3, 0x324

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    if-eqz v1, :cond_5

    .line 205
    .line 206
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    if-eqz v3, :cond_5

    .line 211
    .line 212
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 217
    .line 218
    .line 219
    move-result-wide v6

    .line 220
    const-wide/16 v8, 0x0

    .line 221
    .line 222
    cmp-long v3, v6, v8

    .line 223
    .line 224
    if-lez v3, :cond_5

    .line 225
    .line 226
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 235
    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_5
    const-string v3, ""

    .line 239
    .line 240
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-lez v1, :cond_6

    .line 249
    .line 250
    move v1, v5

    .line 251
    goto :goto_3

    .line 252
    :cond_6
    move v1, v4

    .line 253
    :goto_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 261
    .line 262
    .line 263
    move-result-wide v1

    .line 264
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    xor-int/2addr v1, v5

    .line 276
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 284
    .line 285
    .line 286
    move-result-wide v1

    .line 287
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    new-instance v1, Ljava/util/Date;

    .line 295
    .line 296
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    const/16 v3, 0x8

    .line 301
    .line 302
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 303
    .line 304
    .line 305
    move-result-wide v2

    .line 306
    invoke-direct {v1, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/TvSeason;->setReleaseDate(Ljava/util/Date;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/BaseContentItem;->setStrictLibraryInstance(Z)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    const/16 v1, 0x9

    .line 320
    .line 321
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 322
    .line 323
    .line 324
    move-result-wide v1

    .line 325
    const-wide/16 v3, 0x3e8

    .line 326
    .line 327
    mul-long/2addr v1, v3

    .line 328
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setFileSize(J)V

    .line 329
    .line 330
    .line 331
    return-object v0

    .line 332
    :cond_7
    new-instance p0, LA6/b;

    .line 333
    .line 334
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 335
    .line 336
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 337
    .line 338
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 339
    .line 340
    .line 341
    const-string v1, "ERROR Invalid SVAlbum shared_ptr"

    .line 342
    .line 343
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 344
    .line 345
    .line 346
    throw p0
.end method

.method public static l(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Show;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Show;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Show;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x2

    .line 37
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    const/4 v6, 0x1

    .line 46
    invoke-virtual {v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v7

    .line 50
    long-to-int v5, v7

    .line 51
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const/16 v7, 0x320

    .line 56
    .line 57
    invoke-virtual {p0, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const-string v7, ""

    .line 76
    .line 77
    :goto_0
    invoke-virtual {v0, v7}, Lcom/apple/android/music/model/Show;->setArtistName(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v6}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 91
    .line 92
    .line 93
    const-wide/16 v1, 0x3e8

    .line 94
    .line 95
    mul-long/2addr v3, v1

    .line 96
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/BasePlaybackItem;->setFileSize(J)V

    .line 97
    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_1
    new-instance p0, LA6/b;

    .line 101
    .line 102
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 103
    .line 104
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 105
    .line 106
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 107
    .line 108
    .line 109
    const-string v1, "ERROR Invalid SVItemArtist shared_ptr"

    .line 110
    .line 111
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 112
    .line 113
    .line 114
    throw p0
.end method

.method public static m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_1
    :try_start_1
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public static n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 12
    .line 13
    .line 14
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 24
    .line 25
    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const/16 v3, 0xc8

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/4 v4, 0x1

    .line 41
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const/4 v7, 0x0

    .line 50
    invoke-virtual {v3, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 51
    .line 52
    .line 53
    move-result-wide v8

    .line 54
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v10, 0x2

    .line 59
    invoke-virtual {v3, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 60
    .line 61
    .line 62
    move-result-wide v11

    .line 63
    const-wide/16 v13, 0x0

    .line 64
    .line 65
    const/4 v3, 0x3

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    if-eq v1, v4, :cond_2

    .line 69
    .line 70
    if-eq v1, v10, :cond_1

    .line 71
    .line 72
    if-eq v1, v3, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-virtual {v0, v8}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    invoke-virtual {v0, v8}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    invoke-virtual {v0, v8}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    cmp-long v1, v11, v13

    .line 100
    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    move v1, v10

    .line 111
    goto :goto_0

    .line 112
    :cond_4
    cmp-long v1, v8, v13

    .line 113
    .line 114
    if-eqz v1, :cond_5

    .line 115
    .line 116
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    move v1, v4

    .line 124
    goto :goto_0

    .line 125
    :cond_5
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    move v1, v3

    .line 133
    :goto_0
    cmp-long v8, v5, v13

    .line 134
    .line 135
    if-eqz v8, :cond_6

    .line 136
    .line 137
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v0, v5}, Lcom/apple/android/music/model/BasePlaybackItem;->setSubscriptionStoreId(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    const/16 v6, 0x3e8

    .line 149
    .line 150
    invoke-virtual {v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getEntity(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    const/16 v6, 0x322

    .line 155
    .line 156
    const/16 v8, 0x323

    .line 157
    .line 158
    const/16 v9, 0x320

    .line 159
    .line 160
    const/16 v15, 0x321

    .line 161
    .line 162
    const/16 v16, 0x0

    .line 163
    .line 164
    if-eqz v5, :cond_f

    .line 165
    .line 166
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 167
    .line 168
    .line 169
    move-result-object v17

    .line 170
    if-eqz v17, :cond_f

    .line 171
    .line 172
    move/from16 v17, v7

    .line 173
    .line 174
    new-instance v7, Lcom/apple/android/music/model/SocialProfile;

    .line 175
    .line 176
    invoke-direct {v7}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 177
    .line 178
    .line 179
    move-wide/from16 v18, v13

    .line 180
    .line 181
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 182
    .line 183
    .line 184
    move-result-object v13

    .line 185
    invoke-virtual {v13, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    invoke-virtual {v14, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 194
    .line 195
    .line 196
    move-result-object v14

    .line 197
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-virtual {v4, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 206
    .line 207
    .line 208
    move-result-object v10

    .line 209
    invoke-virtual {v10, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 210
    .line 211
    .line 212
    move-result-object v10

    .line 213
    if-eqz v13, :cond_7

    .line 214
    .line 215
    invoke-virtual {v13}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 216
    .line 217
    .line 218
    move-result-object v20

    .line 219
    if-eqz v20, :cond_7

    .line 220
    .line 221
    invoke-virtual {v13}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 222
    .line 223
    .line 224
    move-result-object v20

    .line 225
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v20

    .line 229
    move-object/from16 v3, v20

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_7
    move-object/from16 v3, v16

    .line 233
    .line 234
    :goto_1
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/SocialProfile;->setHandle(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    if-eqz v14, :cond_8

    .line 238
    .line 239
    invoke-virtual {v14}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    if-eqz v3, :cond_8

    .line 244
    .line 245
    invoke-virtual {v14}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    goto :goto_2

    .line 254
    :cond_8
    move-object/from16 v3, v16

    .line 255
    .line 256
    :goto_2
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    if-eqz v4, :cond_9

    .line 260
    .line 261
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    if-eqz v3, :cond_9

    .line 266
    .line 267
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    goto :goto_3

    .line 276
    :cond_9
    move-object/from16 v3, v16

    .line 277
    .line 278
    :goto_3
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    if-eqz v10, :cond_a

    .line 282
    .line 283
    invoke-virtual {v10}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    if-eqz v3, :cond_a

    .line 288
    .line 289
    invoke-virtual {v10}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    goto :goto_4

    .line 298
    :cond_a
    move-object/from16 v3, v16

    .line 299
    .line 300
    :goto_4
    invoke-virtual {v7, v3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 308
    .line 309
    .line 310
    move-result-wide v8

    .line 311
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v7}, Lcom/apple/android/music/model/BaseContentItem;->addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 315
    .line 316
    .line 317
    if-eqz v13, :cond_b

    .line 318
    .line 319
    invoke-virtual {v13}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    if-eqz v3, :cond_b

    .line 324
    .line 325
    invoke-virtual {v13}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 326
    .line 327
    .line 328
    :cond_b
    if-eqz v14, :cond_c

    .line 329
    .line 330
    invoke-virtual {v14}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    if-eqz v3, :cond_c

    .line 335
    .line 336
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 337
    .line 338
    .line 339
    :cond_c
    if-eqz v4, :cond_d

    .line 340
    .line 341
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    if-eqz v3, :cond_d

    .line 346
    .line 347
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 348
    .line 349
    .line 350
    :cond_d
    if-eqz v10, :cond_e

    .line 351
    .line 352
    invoke-virtual {v10}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    if-eqz v3, :cond_e

    .line 357
    .line 358
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 359
    .line 360
    .line 361
    :cond_e
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 362
    .line 363
    .line 364
    goto :goto_5

    .line 365
    :cond_f
    move/from16 v17, v7

    .line 366
    .line 367
    move-wide/from16 v18, v13

    .line 368
    .line 369
    :goto_5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackEndPointType(I)V

    .line 370
    .line 371
    .line 372
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    invoke-virtual {v1, v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    if-eqz v1, :cond_10

    .line 381
    .line 382
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    if-eqz v3, :cond_10

    .line 387
    .line 388
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 400
    .line 401
    .line 402
    :cond_10
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    const/16 v3, 0x329

    .line 407
    .line 408
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    if-eqz v1, :cond_11

    .line 413
    .line 414
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    if-eqz v3, :cond_11

    .line 419
    .line 420
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 432
    .line 433
    .line 434
    :cond_11
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 435
    .line 436
    .line 437
    move-result-object v1

    .line 438
    const/16 v3, 0x194

    .line 439
    .line 440
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setExplicit(Z)V

    .line 445
    .line 446
    .line 447
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    const/4 v3, 0x5

    .line 452
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 453
    .line 454
    .line 455
    move-result-wide v4

    .line 456
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setCollectionId(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 468
    .line 469
    .line 470
    move-result-wide v1

    .line 471
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 472
    .line 473
    .line 474
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 475
    .line 476
    .line 477
    move-result-object v1

    .line 478
    const/16 v2, 0x320

    .line 479
    .line 480
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    if-eqz v1, :cond_12

    .line 485
    .line 486
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    if-eqz v2, :cond_12

    .line 491
    .line 492
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setCollectionName(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 504
    .line 505
    .line 506
    :cond_12
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    const/16 v2, 0x191

    .line 511
    .line 512
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setAvailable(Z)V

    .line 517
    .line 518
    .line 519
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    const/16 v2, 0xd4

    .line 524
    .line 525
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 526
    .line 527
    .line 528
    move-result-wide v1

    .line 529
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setIsArtistUploadedContent(J)V

    .line 530
    .line 531
    .line 532
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 537
    .line 538
    .line 539
    move-result v1

    .line 540
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setLikeState(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    const/16 v2, 0x192

    .line 548
    .line 549
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 550
    .line 551
    .line 552
    move-result v1

    .line 553
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 554
    .line 555
    .line 556
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    const/16 v2, 0xc9

    .line 561
    .line 562
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setTrackNumber(I)V

    .line 567
    .line 568
    .line 569
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    const/4 v2, 0x7

    .line 574
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 575
    .line 576
    .line 577
    move-result-wide v1

    .line 578
    cmp-long v4, v1, v18

    .line 579
    .line 580
    const/16 v5, 0x8

    .line 581
    .line 582
    if-nez v4, :cond_13

    .line 583
    .line 584
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    invoke-virtual {v1, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 589
    .line 590
    .line 591
    move-result-wide v1

    .line 592
    :cond_13
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtistId(Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    const/4 v2, 0x6

    .line 604
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 605
    .line 606
    .line 607
    move-result-wide v1

    .line 608
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setArtistPersistentId(J)V

    .line 609
    .line 610
    .line 611
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 612
    .line 613
    .line 614
    move-result-object v1

    .line 615
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    sget-object v2, LB6/f$a;->DOWNLOADED:LB6/f$a;

    .line 620
    .line 621
    invoke-virtual {v2}, LB6/f$a;->e()I

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    if-ne v1, v2, :cond_14

    .line 626
    .line 627
    const/4 v1, 0x1

    .line 628
    goto :goto_6

    .line 629
    :cond_14
    move/from16 v1, v17

    .line 630
    .line 631
    :goto_6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 632
    .line 633
    .line 634
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 639
    .line 640
    .line 641
    move-result v1

    .line 642
    sget-object v2, LB6/f$a;->DOWNLOADING:LB6/f$a;

    .line 643
    .line 644
    invoke-virtual {v2}, LB6/f$a;->e()I

    .line 645
    .line 646
    .line 647
    move-result v2

    .line 648
    if-ne v1, v2, :cond_15

    .line 649
    .line 650
    const/4 v1, 0x1

    .line 651
    goto :goto_7

    .line 652
    :cond_15
    move/from16 v1, v17

    .line 653
    .line 654
    :goto_7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 655
    .line 656
    .line 657
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 658
    .line 659
    .line 660
    move-result-object v1

    .line 661
    const/16 v2, 0x259

    .line 662
    .line 663
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadParams(Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 671
    .line 672
    .line 673
    move-result-object v1

    .line 674
    const/16 v2, 0x195

    .line 675
    .line 676
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 677
    .line 678
    .line 679
    move-result v1

    .line 680
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setReportPlayActivity(Z)V

    .line 681
    .line 682
    .line 683
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-virtual {v1, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    if-eqz v1, :cond_16

    .line 692
    .line 693
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    if-eqz v2, :cond_16

    .line 698
    .line 699
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 700
    .line 701
    .line 702
    move-result-object v2

    .line 703
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v2

    .line 707
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadLocation(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 711
    .line 712
    .line 713
    :cond_16
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    const/16 v2, 0x197

    .line 718
    .line 719
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 720
    .line 721
    .line 722
    move-result v1

    .line 723
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setBookmarkPlayPosition(Z)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v0, v11, v12}, Lcom/apple/android/music/model/BasePlaybackItem;->setCloudId(J)V

    .line 727
    .line 728
    .line 729
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 730
    .line 731
    .line 732
    move-result-object v1

    .line 733
    const/16 v2, 0x198

    .line 734
    .line 735
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 736
    .line 737
    .line 738
    move-result v1

    .line 739
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasLyrics(Z)V

    .line 740
    .line 741
    .line 742
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 743
    .line 744
    .line 745
    move-result-object v1

    .line 746
    const/16 v2, 0x199

    .line 747
    .line 748
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 749
    .line 750
    .line 751
    move-result v1

    .line 752
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasCustomLyrics(Z)V

    .line 753
    .line 754
    .line 755
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 756
    .line 757
    .line 758
    move-result-object v1

    .line 759
    const/16 v2, 0x323

    .line 760
    .line 761
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    if-eqz v1, :cond_17

    .line 766
    .line 767
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 768
    .line 769
    .line 770
    move-result-object v2

    .line 771
    if-eqz v2, :cond_17

    .line 772
    .line 773
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 774
    .line 775
    .line 776
    move-result-object v2

    .line 777
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v2

    .line 781
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseCollectionItemView;->setWorkName(Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 785
    .line 786
    .line 787
    :cond_17
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 788
    .line 789
    .line 790
    move-result-object v1

    .line 791
    const/16 v2, 0x324

    .line 792
    .line 793
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    if-eqz v1, :cond_18

    .line 798
    .line 799
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 800
    .line 801
    .line 802
    move-result-object v2

    .line 803
    if-eqz v2, :cond_18

    .line 804
    .line 805
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v2

    .line 813
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseCollectionItemView;->setMovementName(Ljava/lang/String;)V

    .line 814
    .line 815
    .line 816
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 817
    .line 818
    .line 819
    :cond_18
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    const/16 v2, 0xcc

    .line 824
    .line 825
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 826
    .line 827
    .line 828
    move-result v1

    .line 829
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setMovementNumber(I)V

    .line 830
    .line 831
    .line 832
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    const/16 v2, 0x19c

    .line 837
    .line 838
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setIsVocalAttenuationAllowed(Z)V

    .line 843
    .line 844
    .line 845
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    const/4 v2, 0x3

    .line 850
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 851
    .line 852
    .line 853
    move-result-wide v6

    .line 854
    const-wide/16 v1, 0x3e8

    .line 855
    .line 856
    div-long/2addr v6, v1

    .line 857
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackDuration(J)V

    .line 858
    .line 859
    .line 860
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    const/16 v6, 0xa

    .line 865
    .line 866
    invoke-virtual {v4, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 867
    .line 868
    .line 869
    move-result-wide v6

    .line 870
    mul-long/2addr v6, v1

    .line 871
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BasePlaybackItem;->setFileSize(J)V

    .line 872
    .line 873
    .line 874
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 875
    .line 876
    .line 877
    move-result-object v1

    .line 878
    const/16 v2, 0x258

    .line 879
    .line 880
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v1

    .line 884
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setCloudLibraryUniversalId(Ljava/lang/String;)V

    .line 885
    .line 886
    .line 887
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 888
    .line 889
    .line 890
    move-result-object v1

    .line 891
    const/16 v2, 0xb

    .line 892
    .line 893
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 894
    .line 895
    .line 896
    move-result-wide v1

    .line 897
    long-to-int v1, v1

    .line 898
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPositionInPlaylist(I)V

    .line 899
    .line 900
    .line 901
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 902
    .line 903
    .line 904
    move-result-object v1

    .line 905
    const/16 v2, 0xc

    .line 906
    .line 907
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 908
    .line 909
    .line 910
    move-result-wide v1

    .line 911
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPlaylistItemPersistentId(J)V

    .line 912
    .line 913
    .line 914
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    const/16 v2, 0x196

    .line 919
    .line 920
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 921
    .line 922
    .line 923
    move-result v1

    .line 924
    if-eqz v1, :cond_19

    .line 925
    .line 926
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 927
    .line 928
    .line 929
    move-result-object v1

    .line 930
    const/16 v4, 0x325

    .line 931
    .line 932
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 933
    .line 934
    .line 935
    move-result-object v1

    .line 936
    if-eqz v1, :cond_19

    .line 937
    .line 938
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 939
    .line 940
    .line 941
    move-result-object v4

    .line 942
    if-eqz v4, :cond_19

    .line 943
    .line 944
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 945
    .line 946
    .line 947
    move-result-object v4

    .line 948
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v4

    .line 952
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BaseContentItem;->setDescription(Ljava/lang/String;)V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 956
    .line 957
    .line 958
    :cond_19
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getWorkName()Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    if-eqz v1, :cond_1a

    .line 963
    .line 964
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 965
    .line 966
    .line 967
    move-result-object v1

    .line 968
    const/16 v4, 0xcd

    .line 969
    .line 970
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 971
    .line 972
    .line 973
    move-result v1

    .line 974
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setShowWorkAsDisplayName(I)V

    .line 975
    .line 976
    .line 977
    :cond_1a
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 978
    .line 979
    .line 980
    move-result v1

    .line 981
    const/16 v4, 0x1e

    .line 982
    .line 983
    const/16 v6, 0x1b

    .line 984
    .line 985
    if-eq v1, v4, :cond_1b

    .line 986
    .line 987
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 988
    .line 989
    .line 990
    move-result v1

    .line 991
    if-ne v1, v6, :cond_1c

    .line 992
    .line 993
    :cond_1b
    new-instance v1, Lcom/apple/android/music/model/ContentRating;

    .line 994
    .line 995
    invoke-direct {v1}, Lcom/apple/android/music/model/ContentRating;-><init>()V

    .line 996
    .line 997
    .line 998
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 999
    .line 1000
    .line 1001
    move-result-object v4

    .line 1002
    const/16 v7, 0xcf

    .line 1003
    .line 1004
    invoke-virtual {v4, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1005
    .line 1006
    .line 1007
    move-result v4

    .line 1008
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v4

    .line 1012
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/ContentRating;->setValue(Ljava/lang/Integer;)V

    .line 1013
    .line 1014
    .line 1015
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setContentRating(Lcom/apple/android/music/model/ContentRating;)V

    .line 1016
    .line 1017
    .line 1018
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v1

    .line 1022
    const/4 v4, 0x3

    .line 1023
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1024
    .line 1025
    .line 1026
    move-result-wide v7

    .line 1027
    invoke-virtual {v0, v7, v8}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackDuration(J)V

    .line 1028
    .line 1029
    .line 1030
    :cond_1c
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 1031
    .line 1032
    .line 1033
    move-result v1

    .line 1034
    const/4 v4, 0x2

    .line 1035
    if-ne v1, v4, :cond_1d

    .line 1036
    .line 1037
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v1

    .line 1041
    const/16 v4, 0xd1

    .line 1042
    .line 1043
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1044
    .line 1045
    .line 1046
    move-result v1

    .line 1047
    move-object v4, v0

    .line 1048
    check-cast v4, Lcom/apple/android/music/model/MusicVideo;

    .line 1049
    .line 1050
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v1

    .line 1054
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/MusicVideo;->setReleaseYear(Ljava/lang/String;)V

    .line 1055
    .line 1056
    .line 1057
    const-string v1, "0"

    .line 1058
    .line 1059
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v4

    .line 1063
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1064
    .line 1065
    .line 1066
    move-result v1

    .line 1067
    if-eqz v1, :cond_1d

    .line 1068
    .line 1069
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v1

    .line 1073
    invoke-virtual {v1, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1074
    .line 1075
    .line 1076
    move-result-wide v4

    .line 1077
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v1

    .line 1081
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtistId(Ljava/lang/String;)V

    .line 1082
    .line 1083
    .line 1084
    :cond_1d
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 1085
    .line 1086
    .line 1087
    move-result v1

    .line 1088
    if-ne v1, v6, :cond_1e

    .line 1089
    .line 1090
    instance-of v1, v0, Lcom/apple/android/music/model/TvEpisode;

    .line 1091
    .line 1092
    if-eqz v1, :cond_1e

    .line 1093
    .line 1094
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v1

    .line 1098
    const/16 v4, 0x328

    .line 1099
    .line 1100
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    if-eqz v1, :cond_1e

    .line 1105
    .line 1106
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v4

    .line 1110
    if-eqz v4, :cond_1e

    .line 1111
    .line 1112
    move-object v4, v0

    .line 1113
    check-cast v4, Lcom/apple/android/music/model/TvEpisode;

    .line 1114
    .line 1115
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v5

    .line 1119
    invoke-virtual {v5}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v5

    .line 1123
    invoke-virtual {v4, v5}, Lcom/apple/android/music/model/TvEpisode;->setEpisodeTypeDisplayName(Ljava/lang/String;)V

    .line 1124
    .line 1125
    .line 1126
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 1127
    .line 1128
    .line 1129
    :cond_1e
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->hasCustomLyrics()Z

    .line 1130
    .line 1131
    .line 1132
    move-result v1

    .line 1133
    if-eqz v1, :cond_1f

    .line 1134
    .line 1135
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v1

    .line 1139
    const/16 v4, 0x32a

    .line 1140
    .line 1141
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v1

    .line 1145
    if-eqz v1, :cond_1f

    .line 1146
    .line 1147
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v4

    .line 1151
    if-eqz v4, :cond_1f

    .line 1152
    .line 1153
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v4

    .line 1157
    invoke-virtual {v4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v4

    .line 1161
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BasePlaybackItem;->setCustomLyrics(Ljava/lang/String;)V

    .line 1162
    .line 1163
    .line 1164
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 1165
    .line 1166
    .line 1167
    :cond_1f
    const/4 v1, 0x1

    .line 1168
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setStrictLibraryInstance(Z)V

    .line 1169
    .line 1170
    .line 1171
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v1

    .line 1175
    const/16 v4, 0x32c

    .line 1176
    .line 1177
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v1

    .line 1181
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v1

    .line 1185
    if-eqz v1, :cond_20

    .line 1186
    .line 1187
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 1188
    .line 1189
    invoke-virtual {v0, v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 1190
    .line 1191
    .line 1192
    :cond_20
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v1

    .line 1196
    const/16 v4, 0x32d

    .line 1197
    .line 1198
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v1

    .line 1202
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v1

    .line 1206
    if-eqz v1, :cond_21

    .line 1207
    .line 1208
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 1209
    .line 1210
    invoke-virtual {v0, v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 1211
    .line 1212
    .line 1213
    :cond_21
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v1

    .line 1217
    const/16 v4, 0x32e

    .line 1218
    .line 1219
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v1

    .line 1223
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v1

    .line 1227
    if-eqz v1, :cond_22

    .line 1228
    .line 1229
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 1230
    .line 1231
    invoke-virtual {v0, v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 1232
    .line 1233
    .line 1234
    :cond_22
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v1

    .line 1238
    const/16 v4, 0x32f

    .line 1239
    .line 1240
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v1

    .line 1244
    invoke-static {v1}, LC6/a;->m(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)Ljava/lang/String;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v1

    .line 1248
    if-eqz v1, :cond_23

    .line 1249
    .line 1250
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 1251
    .line 1252
    invoke-virtual {v0, v4, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 1253
    .line 1254
    .line 1255
    :cond_23
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v1

    .line 1259
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 1260
    .line 1261
    .line 1262
    move-result v1

    .line 1263
    instance-of v2, v0, Lcom/apple/android/music/model/Song;

    .line 1264
    .line 1265
    if-eqz v2, :cond_24

    .line 1266
    .line 1267
    move-object v2, v0

    .line 1268
    check-cast v2, Lcom/apple/android/music/model/Song;

    .line 1269
    .line 1270
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/Song;->setShowComposer(Z)V

    .line 1271
    .line 1272
    .line 1273
    :cond_24
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v1

    .line 1277
    const/16 v2, 0xd3

    .line 1278
    .line 1279
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1280
    .line 1281
    .line 1282
    move-result v1

    .line 1283
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setAudioTraits(I)V

    .line 1284
    .line 1285
    .line 1286
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v1

    .line 1290
    const/16 v2, 0x19a

    .line 1291
    .line 1292
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v1

    .line 1296
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaylistEditorialSpatial(Z)V

    .line 1297
    .line 1298
    .line 1299
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v1

    .line 1303
    const/16 v2, 0x19b

    .line 1304
    .line 1305
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 1306
    .line 1307
    .line 1308
    move-result v1

    .line 1309
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setIsMasteredForItunes(Z)V

    .line 1310
    .line 1311
    .line 1312
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v1

    .line 1316
    const/16 v2, 0xd

    .line 1317
    .line 1318
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1319
    .line 1320
    .line 1321
    move-result-wide v1

    .line 1322
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setReportingAdamId(J)V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v1

    .line 1329
    const/16 v2, 0xd5

    .line 1330
    .line 1331
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1332
    .line 1333
    .line 1334
    move-result v1

    .line 1335
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setCachedAudioTraits(I)V

    .line 1336
    .line 1337
    .line 1338
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v1

    .line 1342
    const/16 v2, 0xd6

    .line 1343
    .line 1344
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1345
    .line 1346
    .line 1347
    move-result v1

    .line 1348
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloadedAudioTrait(I)V

    .line 1349
    .line 1350
    .line 1351
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v1

    .line 1355
    const/16 v2, 0xe

    .line 1356
    .line 1357
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1358
    .line 1359
    .line 1360
    move-result-wide v1

    .line 1361
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPlayCount(J)V

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v1

    .line 1368
    const/16 v2, 0xf

    .line 1369
    .line 1370
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1371
    .line 1372
    .line 1373
    move-result-wide v1

    .line 1374
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v1

    .line 1378
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDatePlayed(Ljava/util/Date;)V

    .line 1379
    .line 1380
    .line 1381
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v1

    .line 1385
    const/16 v2, 0x10

    .line 1386
    .line 1387
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1388
    .line 1389
    .line 1390
    move-result-wide v1

    .line 1391
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v1

    .line 1395
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDateDownloaded(Ljava/util/Date;)V

    .line 1396
    .line 1397
    .line 1398
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v1

    .line 1402
    const/16 v2, 0x11

    .line 1403
    .line 1404
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1405
    .line 1406
    .line 1407
    move-result-wide v1

    .line 1408
    invoke-static {v1, v2}, LC6/a;->a(J)Ljava/util/Date;

    .line 1409
    .line 1410
    .line 1411
    move-result-object v1

    .line 1412
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDateAdded(Ljava/util/Date;)V

    .line 1413
    .line 1414
    .line 1415
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v1

    .line 1419
    const/16 v2, 0x25a

    .line 1420
    .line 1421
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v1

    .line 1425
    if-eqz v1, :cond_26

    .line 1426
    .line 1427
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v2

    .line 1431
    if-nez v2, :cond_26

    .line 1432
    .line 1433
    const-string v2, ","

    .line 1434
    .line 1435
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v1

    .line 1439
    array-length v2, v1

    .line 1440
    if-eq v2, v3, :cond_25

    .line 1441
    .line 1442
    move-object/from16 v1, v16

    .line 1443
    .line 1444
    :cond_25
    if-eqz v1, :cond_26

    .line 1445
    .line 1446
    aget-object v2, v1, v17

    .line 1447
    .line 1448
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkBGColor(Ljava/lang/String;)V

    .line 1449
    .line 1450
    .line 1451
    const/4 v2, 0x1

    .line 1452
    invoke-static {v1, v2, v3}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v1

    .line 1456
    check-cast v1, [Ljava/lang/String;

    .line 1457
    .line 1458
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkJoeColors([Ljava/lang/String;)V

    .line 1459
    .line 1460
    .line 1461
    :cond_26
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v1

    .line 1465
    const/16 v2, 0x19d

    .line 1466
    .line 1467
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 1468
    .line 1469
    .line 1470
    move-result v1

    .line 1471
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setIsFromCollaborativeContainer(Z)V

    .line 1472
    .line 1473
    .line 1474
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v1

    .line 1478
    const/16 v2, 0xd7

    .line 1479
    .line 1480
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1481
    .line 1482
    .line 1483
    move-result v1

    .line 1484
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setContainerCollaboratorStatus(I)V

    .line 1485
    .line 1486
    .line 1487
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v1

    .line 1491
    const/16 v2, 0x12

    .line 1492
    .line 1493
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1494
    .line 1495
    .line 1496
    move-result-wide v1

    .line 1497
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setAssetAdamId(J)V

    .line 1498
    .line 1499
    .line 1500
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v1

    .line 1504
    const/16 v2, 0x13

    .line 1505
    .line 1506
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1507
    .line 1508
    .line 1509
    move-result-wide v1

    .line 1510
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setReactionCount(J)V

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v1

    .line 1517
    const/16 v2, 0x25c

    .line 1518
    .line 1519
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v1

    .line 1523
    if-eqz v1, :cond_27

    .line 1524
    .line 1525
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 1526
    .line 1527
    .line 1528
    move-result v2

    .line 1529
    if-nez v2, :cond_27

    .line 1530
    .line 1531
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setItemUUID(Ljava/lang/String;)V

    .line 1532
    .line 1533
    .line 1534
    :cond_27
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v1

    .line 1538
    const/16 v2, 0x25b

    .line 1539
    .line 1540
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v1

    .line 1544
    if-eqz v1, :cond_28

    .line 1545
    .line 1546
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 1547
    .line 1548
    .line 1549
    move-result v2

    .line 1550
    if-nez v2, :cond_28

    .line 1551
    .line 1552
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPositionUUID(Ljava/lang/String;)V

    .line 1553
    .line 1554
    .line 1555
    :cond_28
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v1

    .line 1559
    const/16 v2, 0xd8

    .line 1560
    .line 1561
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 1562
    .line 1563
    .line 1564
    move-result v1

    .line 1565
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPinAction(I)V

    .line 1566
    .line 1567
    .line 1568
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v1

    .line 1572
    const/16 v2, 0x25d

    .line 1573
    .line 1574
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v1

    .line 1578
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setOfflineLyricsFilePath(Ljava/lang/String;)V

    .line 1579
    .line 1580
    .line 1581
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v1

    .line 1585
    const/16 v2, 0x14

    .line 1586
    .line 1587
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 1588
    .line 1589
    .line 1590
    move-result-wide v1

    .line 1591
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setOfflineLyricsExpirationDateMillis(J)V

    .line 1592
    .line 1593
    .line 1594
    return-void
.end method
