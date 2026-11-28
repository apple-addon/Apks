.class public final Lf8/b;
.super Landroidx/recyclerview/widget/m$b;
.source "MusicApp"


# instance fields
.field public final a:LZ6/f;

.field public final b:LZ6/f;

.field public c:I

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>(LZ6/f;LZ6/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m$b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf8/b;->a:LZ6/f;

    .line 5
    .line 6
    iput-object p2, p0, Lf8/b;->b:LZ6/f;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    iput p2, p0, Lf8/b;->c:I

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    :goto_0
    iput p2, p0, Lf8/b;->d:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 6

    .line 1
    iget v0, p0, Lf8/b;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p1, v0, :cond_19

    .line 5
    .line 6
    iget v0, p0, Lf8/b;->d:I

    .line 7
    .line 8
    if-le p1, v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf8/b;->a:LZ6/f;

    .line 13
    .line 14
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lf8/b;->b:LZ6/f;

    .line 19
    .line 20
    invoke-interface {v0, p2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v0, 0x0

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    if-nez p2, :cond_1

    .line 28
    .line 29
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 30
    .line 31
    return v0

    .line 32
    :cond_1
    if-nez p1, :cond_2

    .line 33
    .line 34
    move v2, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move v2, v0

    .line 37
    :goto_0
    if-nez p2, :cond_3

    .line 38
    .line 39
    move v3, v1

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    move v3, v0

    .line 42
    :goto_1
    xor-int/2addr v2, v3

    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    goto/16 :goto_2

    .line 46
    .line 47
    :cond_4
    instance-of v2, p1, Lcom/apple/android/music/download/d$a;

    .line 48
    .line 49
    if-eqz v2, :cond_5

    .line 50
    .line 51
    instance-of v2, p2, Lcom/apple/android/music/download/d$a;

    .line 52
    .line 53
    if-eqz v2, :cond_5

    .line 54
    .line 55
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 56
    .line 57
    return v0

    .line 58
    :cond_5
    instance-of v2, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;

    .line 59
    .line 60
    if-eqz v2, :cond_6

    .line 61
    .line 62
    instance-of v2, p2, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;

    .line 63
    .line 64
    if-eqz v2, :cond_6

    .line 65
    .line 66
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 67
    .line 68
    return v0

    .line 69
    :cond_6
    instance-of v2, p1, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 70
    .line 71
    if-eqz v2, :cond_7

    .line 72
    .line 73
    instance-of v2, p2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 74
    .line 75
    if-eqz v2, :cond_7

    .line 76
    .line 77
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 78
    .line 79
    return v0

    .line 80
    :cond_7
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v2, :cond_8

    .line 85
    .line 86
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_8

    .line 95
    .line 96
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 97
    .line 98
    return v0

    .line 99
    :cond_8
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    if-eqz v2, :cond_9

    .line 104
    .line 105
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_9

    .line 114
    .line 115
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 116
    .line 117
    return v0

    .line 118
    :cond_9
    instance-of v2, p1, Lcom/apple/android/music/model/PageModule;

    .line 119
    .line 120
    if-eqz v2, :cond_b

    .line 121
    .line 122
    instance-of v2, p2, Lcom/apple/android/music/model/PageModule;

    .line 123
    .line 124
    if-eqz v2, :cond_b

    .line 125
    .line 126
    move-object v2, p1

    .line 127
    check-cast v2, Lcom/apple/android/music/model/PageModule;

    .line 128
    .line 129
    move-object v3, p2

    .line 130
    check-cast v3, Lcom/apple/android/music/model/PageModule;

    .line 131
    .line 132
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eq v4, v5, :cond_a

    .line 149
    .line 150
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 151
    .line 152
    return v0

    .line 153
    :cond_a
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/PageModule;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-nez v2, :cond_b

    .line 158
    .line 159
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 160
    .line 161
    return v0

    .line 162
    :cond_b
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    if-eqz v2, :cond_c

    .line 167
    .line 168
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-nez v3, :cond_c

    .line 177
    .line 178
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 179
    .line 180
    return v0

    .line 181
    :cond_c
    if-nez v2, :cond_e

    .line 182
    .line 183
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    if-nez v2, :cond_e

    .line 188
    .line 189
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    if-eqz v2, :cond_d

    .line 198
    .line 199
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-nez v4, :cond_d

    .line 204
    .line 205
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 206
    .line 207
    return v0

    .line 208
    :cond_d
    if-eqz v3, :cond_e

    .line 209
    .line 210
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-nez v2, :cond_e

    .line 215
    .line 216
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 217
    .line 218
    return v0

    .line 219
    :cond_e
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    if-eq v3, v2, :cond_f

    .line 228
    .line 229
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 230
    .line 231
    return v0

    .line 232
    :cond_f
    instance-of v2, p1, Lcom/apple/android/music/model/SocialProfile;

    .line 233
    .line 234
    if-eqz v2, :cond_15

    .line 235
    .line 236
    instance-of v2, p2, Lcom/apple/android/music/model/SocialProfile;

    .line 237
    .line 238
    if-eqz v2, :cond_15

    .line 239
    .line 240
    move-object v2, p1

    .line 241
    check-cast v2, Lcom/apple/android/music/model/SocialProfile;

    .line 242
    .line 243
    iget-object v2, v2, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 244
    .line 245
    move-object v3, p2

    .line 246
    check-cast v3, Lcom/apple/android/music/model/SocialProfile;

    .line 247
    .line 248
    iget-object v3, v3, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 249
    .line 250
    if-eqz v2, :cond_10

    .line 251
    .line 252
    if-eqz v3, :cond_10

    .line 253
    .line 254
    iget-object v2, v2, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 255
    .line 256
    if-eqz v2, :cond_13

    .line 257
    .line 258
    iget-object v3, v3, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 259
    .line 260
    if-eqz v3, :cond_13

    .line 261
    .line 262
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-nez v2, :cond_13

    .line 267
    .line 268
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 269
    .line 270
    return v0

    .line 271
    :cond_10
    if-nez v2, :cond_11

    .line 272
    .line 273
    if-nez v3, :cond_12

    .line 274
    .line 275
    :cond_11
    if-eqz v2, :cond_13

    .line 276
    .line 277
    if-nez v3, :cond_13

    .line 278
    .line 279
    :cond_12
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 280
    .line 281
    return v0

    .line 282
    :cond_13
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    iget-boolean p2, p0, Lf8/b;->e:Z

    .line 287
    .line 288
    if-nez p2, :cond_14

    .line 289
    .line 290
    if-nez p1, :cond_14

    .line 291
    .line 292
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 293
    .line 294
    :cond_14
    return p1

    .line 295
    :cond_15
    instance-of v2, p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 296
    .line 297
    if-eqz v2, :cond_16

    .line 298
    .line 299
    instance-of v2, p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 300
    .line 301
    if-eqz v2, :cond_16

    .line 302
    .line 303
    move-object v2, p1

    .line 304
    check-cast v2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 305
    .line 306
    invoke-virtual {v2}, Lcom/apple/android/music/model/AlbumCollectionItem;->getRepresentativeItemPersistentID()J

    .line 307
    .line 308
    .line 309
    move-result-wide v2

    .line 310
    move-object v4, p2

    .line 311
    check-cast v4, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 312
    .line 313
    invoke-virtual {v4}, Lcom/apple/android/music/model/AlbumCollectionItem;->getRepresentativeItemPersistentID()J

    .line 314
    .line 315
    .line 316
    move-result-wide v4

    .line 317
    cmp-long v2, v2, v4

    .line 318
    .line 319
    if-eqz v2, :cond_16

    .line 320
    .line 321
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 322
    .line 323
    return v0

    .line 324
    :cond_16
    instance-of v2, p1, Lcom/apple/android/music/common/w0;

    .line 325
    .line 326
    if-eqz v2, :cond_17

    .line 327
    .line 328
    instance-of v2, p2, Lcom/apple/android/music/common/w0;

    .line 329
    .line 330
    if-eqz v2, :cond_17

    .line 331
    .line 332
    move-object v2, p1

    .line 333
    check-cast v2, Lcom/apple/android/music/common/w0;

    .line 334
    .line 335
    move-object v3, p2

    .line 336
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 337
    .line 338
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    invoke-virtual {v3}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    if-eq v2, v3, :cond_17

    .line 347
    .line 348
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 349
    .line 350
    return v0

    .line 351
    :cond_17
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    if-eq v2, v3, :cond_18

    .line 360
    .line 361
    return v0

    .line 362
    :cond_18
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 363
    .line 364
    .line 365
    move-result p1

    .line 366
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 367
    .line 368
    .line 369
    move-result p2

    .line 370
    if-eq p1, p2, :cond_19

    .line 371
    .line 372
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 373
    .line 374
    return v0

    .line 375
    :cond_19
    :goto_2
    return v1
.end method

.method public final b(II)Z
    .locals 8

    .line 1
    iget v0, p0, Lf8/b;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p1, v0, :cond_8

    .line 5
    .line 6
    iget v0, p0, Lf8/b;->d:I

    .line 7
    .line 8
    if-le p1, v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_1

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf8/b;->a:LZ6/f;

    .line 13
    .line 14
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lf8/b;->b:LZ6/f;

    .line 19
    .line 20
    invoke-interface {v0, p2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v0, 0x0

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    if-nez p2, :cond_1

    .line 28
    .line 29
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 30
    .line 31
    return v0

    .line 32
    :cond_1
    if-eqz p1, :cond_7

    .line 33
    .line 34
    if-nez p2, :cond_2

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    const-string v3, "0"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_3

    .line 57
    .line 58
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    const-wide/16 v5, 0x0

    .line 74
    .line 75
    cmp-long v5, v3, v5

    .line 76
    .line 77
    if-eqz v5, :cond_4

    .line 78
    .line 79
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 80
    .line 81
    .line 82
    move-result-wide v6

    .line 83
    cmp-long v3, v3, v6

    .line 84
    .line 85
    if-nez v3, :cond_4

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    instance-of v3, p1, Lcom/apple/android/music/model/PageModule;

    .line 89
    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    instance-of v3, p2, Lcom/apple/android/music/model/PageModule;

    .line 93
    .line 94
    if-eqz v3, :cond_5

    .line 95
    .line 96
    move-object v3, p1

    .line 97
    check-cast v3, Lcom/apple/android/music/model/PageModule;

    .line 98
    .line 99
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule;->getRecoId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-eqz v3, :cond_5

    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-nez v4, :cond_5

    .line 110
    .line 111
    move-object v4, p2

    .line 112
    check-cast v4, Lcom/apple/android/music/model/PageModule;

    .line 113
    .line 114
    invoke-virtual {v4}, Lcom/apple/android/music/model/PageModule;->getRecoId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_5

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_5
    if-nez v2, :cond_6

    .line 126
    .line 127
    if-nez v5, :cond_6

    .line 128
    .line 129
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-eqz p1, :cond_6

    .line 134
    .line 135
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 147
    .line 148
    return v0

    .line 149
    :cond_7
    :goto_0
    iput-boolean v1, p0, Lf8/b;->e:Z

    .line 150
    .line 151
    return v0

    .line 152
    :cond_8
    :goto_1
    return v1
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lf8/b;->b:LZ6/f;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, LZ6/f;->getItemCount()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lf8/b;->a:LZ6/f;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, LZ6/f;->getItemCount()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
