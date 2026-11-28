.class public final LC9/F;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lcom/apple/android/music/model/BasePlaybackItem;)Ljava/util/Map;
    .locals 5

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfiles()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    check-cast p0, Ljava/lang/Iterable;

    .line 14
    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v2, 0xa

    .line 18
    .line 19
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    new-instance v3, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 43
    .line 44
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.model.SocialProfile"

    .line 45
    .line 46
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v2, Lcom/apple/android/music/model/SocialProfile;

    .line 50
    .line 51
    const-string v4, "collaborator"

    .line 52
    .line 53
    invoke-direct {v3, v2, v4}, Lcom/apple/android/music/mediaapi/models/SocialProfile;-><init>(Lcom/apple/android/music/model/SocialProfile;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 p0, 0x0

    .line 61
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move-object p0, v0

    .line 71
    :goto_1
    if-eqz p0, :cond_2

    .line 72
    .line 73
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 74
    .line 75
    const/4 v2, 0x2

    .line 76
    invoke-direct {v1, p0, v0, v2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Association;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 77
    .line 78
    .line 79
    new-instance p0, Lkotlin/Pair;

    .line 80
    .line 81
    const-string v0, "collaborators"

    .line 82
    .line 83
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_2
    return-object v0
.end method

.method public static b(Lcom/apple/android/music/mediaapi/models/Song;Landroid/os/Bundle;)Lcom/apple/android/music/model/Song;
    .locals 10

    .line 1
    new-instance v0, Lcom/apple/android/music/model/Song;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Song;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/Song;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setUrl(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkBGColor(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkJoeColors()[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkJoeColors([Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setExplicit(Z)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Lcom/apple/android/music/model/ContentRating;

    .line 60
    .line 61
    invoke-direct {v1}, Lcom/apple/android/music/model/ContentRating;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/ContentRating;->setExplicit(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setContentRating(Lcom/apple/android/music/model/ContentRating;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/4 v2, 0x0

    .line 79
    if-eqz v1, :cond_0

    .line 80
    .line 81
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    goto :goto_0

    .line 86
    :cond_0
    move v1, v2

    .line 87
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/Song;->setLikeState(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    move v1, v2

    .line 102
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPinAction(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setAvailable(Z)V

    .line 110
    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    if-eqz p1, :cond_2

    .line 114
    .line 115
    const-string v3, "KEY_RECOMMENDATION_ID"

    .line 116
    .line 117
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    move-object v3, v1

    .line 123
    :goto_2
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const-string v3, "albums"

    .line 127
    .line 128
    if-eqz p1, :cond_3

    .line 129
    .line 130
    const-string v4, "KEY_COLLECTION_ID"

    .line 131
    .line 132
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    if-nez v4, :cond_8

    .line 137
    .line 138
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    if-eqz v4, :cond_4

    .line 143
    .line 144
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 149
    .line 150
    if-eqz v4, :cond_4

    .line 151
    .line 152
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v4, :cond_4

    .line 157
    .line 158
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 163
    .line 164
    if-eqz v4, :cond_4

    .line 165
    .line 166
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    goto :goto_3

    .line 171
    :cond_4
    move-object v4, v1

    .line 172
    :goto_3
    if-nez v4, :cond_8

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 179
    .line 180
    if-eqz v5, :cond_5

    .line 181
    .line 182
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_5
    move-object v4, v1

    .line 186
    :goto_4
    if-eqz v4, :cond_6

    .line 187
    .line 188
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAlbumStoreId()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    goto :goto_5

    .line 193
    :cond_6
    move-object v4, v1

    .line 194
    :goto_5
    if-nez v4, :cond_8

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Song;->getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    if-eqz v4, :cond_7

    .line 201
    .line 202
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    goto :goto_6

    .line 207
    :cond_7
    move-object v4, v1

    .line 208
    :cond_8
    :goto_6
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BasePlaybackItem;->setCollectionId(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    if-eqz p1, :cond_9

    .line 212
    .line 213
    const-string v4, "KEY_CONTAINER_ID"

    .line 214
    .line 215
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    goto :goto_7

    .line 220
    :cond_9
    move-object v4, v1

    .line 221
    :goto_7
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BasePlaybackItem;->setContainerId(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContinuousPlayback()Ljava/lang/Boolean;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    if-eqz v4, :cond_a

    .line 229
    .line 230
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    goto :goto_8

    .line 235
    :cond_a
    move v4, v2

    .line 236
    :goto_8
    iput-boolean v4, v0, Lcom/apple/android/music/model/Song;->isContinuousPlayback:Z

    .line 237
    .line 238
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getCollectionId()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getContainerId()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    if-eqz v4, :cond_b

    .line 258
    .line 259
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isVocalAttenuationAllowed()Ljava/lang/Boolean;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    goto :goto_9

    .line 264
    :cond_b
    move-object v4, v1

    .line 265
    :goto_9
    if-nez v4, :cond_d

    .line 266
    .line 267
    :cond_c
    move v4, v2

    .line 268
    goto :goto_a

    .line 269
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    if-eqz v4, :cond_c

    .line 274
    .line 275
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isVocalAttenuationAllowed()Ljava/lang/Boolean;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 280
    .line 281
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    :goto_a
    iput-boolean v4, v0, Lcom/apple/android/music/model/Song;->isVocalAttenuationAllowed:Z

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    if-eqz v4, :cond_e

    .line 292
    .line 293
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDiscNumber()Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    if-eqz v4, :cond_e

    .line 298
    .line 299
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 300
    .line 301
    .line 302
    move-result v4

    .line 303
    goto :goto_b

    .line 304
    :cond_e
    move v4, v2

    .line 305
    :goto_b
    iput v4, v0, Lcom/apple/android/music/model/BasePlaybackItem;->discNumber:I

    .line 306
    .line 307
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    if-eqz v4, :cond_f

    .line 312
    .line 313
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    if-eqz v4, :cond_f

    .line 318
    .line 319
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 320
    .line 321
    .line 322
    move-result v4

    .line 323
    goto :goto_c

    .line 324
    :cond_f
    move v4, v2

    .line 325
    :goto_c
    iput v4, v0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 326
    .line 327
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    if-eqz v4, :cond_10

    .line 332
    .line 333
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    if-eqz v4, :cond_10

    .line 338
    .line 339
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    goto :goto_d

    .line 344
    :cond_10
    move v4, v2

    .line 345
    :goto_d
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BaseContentItem;->setPosition(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    if-eqz v4, :cond_11

    .line 353
    .line 354
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    goto :goto_e

    .line 359
    :cond_11
    move-object v4, v1

    .line 360
    :goto_e
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BasePlaybackItem;->setCollectionName(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    if-eqz v4, :cond_12

    .line 368
    .line 369
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    goto :goto_f

    .line 374
    :cond_12
    move-object v4, v1

    .line 375
    :goto_f
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    const-string v5, "artists"

    .line 383
    .line 384
    if-eqz v4, :cond_13

    .line 385
    .line 386
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v4

    .line 390
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 391
    .line 392
    if-eqz v4, :cond_13

    .line 393
    .line 394
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    if-eqz v4, :cond_13

    .line 399
    .line 400
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 405
    .line 406
    if-eqz v4, :cond_13

    .line 407
    .line 408
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    if-nez v4, :cond_17

    .line 413
    .line 414
    :cond_13
    if-eqz p1, :cond_14

    .line 415
    .line 416
    const-string v4, "KEY_ARTIST_ID"

    .line 417
    .line 418
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    move-object v4, p1

    .line 423
    goto :goto_10

    .line 424
    :cond_14
    move-object v4, v1

    .line 425
    :goto_10
    if-nez v4, :cond_17

    .line 426
    .line 427
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 432
    .line 433
    if-eqz v4, :cond_15

    .line 434
    .line 435
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 436
    .line 437
    goto :goto_11

    .line 438
    :cond_15
    move-object p1, v1

    .line 439
    :goto_11
    if-eqz p1, :cond_16

    .line 440
    .line 441
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getArtistId()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    goto :goto_12

    .line 446
    :cond_16
    move-object v4, v1

    .line 447
    :cond_17
    :goto_12
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/BaseContentItem;->setArtistId(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 451
    .line 452
    .line 453
    move-result-object p1

    .line 454
    if-eqz p1, :cond_18

    .line 455
    .line 456
    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 461
    .line 462
    if-eqz p1, :cond_18

    .line 463
    .line 464
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 465
    .line 466
    .line 467
    move-result-object p1

    .line 468
    if-eqz p1, :cond_18

    .line 469
    .line 470
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 475
    .line 476
    if-eqz p1, :cond_18

    .line 477
    .line 478
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 479
    .line 480
    .line 481
    move-result-object p1

    .line 482
    if-eqz p1, :cond_18

    .line 483
    .line 484
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 485
    .line 486
    .line 487
    move-result-wide v4

    .line 488
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setArtistPersistentId(J)V

    .line 489
    .line 490
    .line 491
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 492
    .line 493
    .line 494
    move-result-object p1

    .line 495
    const-wide/16 v4, 0x0

    .line 496
    .line 497
    if-eqz p1, :cond_19

    .line 498
    .line 499
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 500
    .line 501
    .line 502
    move-result-object p1

    .line 503
    if-eqz p1, :cond_19

    .line 504
    .line 505
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 506
    .line 507
    .line 508
    move-result-wide v6

    .line 509
    goto :goto_13

    .line 510
    :cond_19
    move-wide v6, v4

    .line 511
    :goto_13
    const/16 p1, 0x3e8

    .line 512
    .line 513
    int-to-long v8, p1

    .line 514
    div-long/2addr v6, v8

    .line 515
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackDuration(J)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 519
    .line 520
    .line 521
    move-result-object p1

    .line 522
    if-eqz p1, :cond_1a

    .line 523
    .line 524
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasLyrics()Ljava/lang/Boolean;

    .line 525
    .line 526
    .line 527
    move-result-object p1

    .line 528
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 529
    .line 530
    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result p1

    .line 534
    goto :goto_14

    .line 535
    :cond_1a
    move p1, v2

    .line 536
    :goto_14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasLyrics(Z)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 540
    .line 541
    .line 542
    move-result-object p1

    .line 543
    if-eqz p1, :cond_1b

    .line 544
    .line 545
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasTimeSyncedLyrics()Ljava/lang/Boolean;

    .line 546
    .line 547
    .line 548
    move-result-object p1

    .line 549
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 550
    .line 551
    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result p1

    .line 555
    goto :goto_15

    .line 556
    :cond_1b
    move p1, v2

    .line 557
    :goto_15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setHasTimeSyncedLyrics(Z)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 561
    .line 562
    .line 563
    move-result-object p1

    .line 564
    if-eqz p1, :cond_1c

    .line 565
    .line 566
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPersistentId()J

    .line 567
    .line 568
    .line 569
    move-result-wide v6

    .line 570
    goto :goto_16

    .line 571
    :cond_1c
    move-wide v6, v4

    .line 572
    :goto_16
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 576
    .line 577
    .line 578
    move-result-object p1

    .line 579
    if-eqz p1, :cond_1d

    .line 580
    .line 581
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 582
    .line 583
    .line 584
    move-result p1

    .line 585
    goto :goto_17

    .line 586
    :cond_1d
    move p1, v2

    .line 587
    :goto_17
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Song;->setDownloaded(Z)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 591
    .line 592
    .line 593
    move-result-object p1

    .line 594
    if-eqz p1, :cond_1e

    .line 595
    .line 596
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 597
    .line 598
    .line 599
    move-result p1

    .line 600
    goto :goto_18

    .line 601
    :cond_1e
    move p1, v2

    .line 602
    :goto_18
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 606
    .line 607
    .line 608
    move-result-object p1

    .line 609
    if-eqz p1, :cond_1f

    .line 610
    .line 611
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object p1

    .line 615
    goto :goto_19

    .line 616
    :cond_1f
    move-object p1, v1

    .line 617
    :goto_19
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setFormerIds([Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 621
    .line 622
    .line 623
    move-result-object p1

    .line 624
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 625
    .line 626
    if-eqz v6, :cond_20

    .line 627
    .line 628
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 629
    .line 630
    goto :goto_1a

    .line 631
    :cond_20
    move-object p1, v1

    .line 632
    :goto_1a
    if-eqz p1, :cond_21

    .line 633
    .line 634
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAlbumPersistentId()Ljava/lang/Long;

    .line 635
    .line 636
    .line 637
    move-result-object p1

    .line 638
    if-eqz p1, :cond_21

    .line 639
    .line 640
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 641
    .line 642
    .line 643
    move-result-wide v6

    .line 644
    goto :goto_1b

    .line 645
    :cond_21
    move-wide v6, v4

    .line 646
    :goto_1b
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 650
    .line 651
    .line 652
    move-result-object p1

    .line 653
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 654
    .line 655
    if-eqz v6, :cond_22

    .line 656
    .line 657
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 658
    .line 659
    goto :goto_1c

    .line 660
    :cond_22
    move-object p1, v1

    .line 661
    :goto_1c
    const/4 v6, -0x1

    .line 662
    if-eqz p1, :cond_23

    .line 663
    .line 664
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 665
    .line 666
    .line 667
    move-result p1

    .line 668
    goto :goto_1d

    .line 669
    :cond_23
    move p1, v6

    .line 670
    :goto_1d
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setPositionInPlaylist(I)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 674
    .line 675
    .line 676
    move-result-object p1

    .line 677
    if-eqz p1, :cond_24

    .line 678
    .line 679
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object p1

    .line 683
    goto :goto_1e

    .line 684
    :cond_24
    move-object p1, v1

    .line 685
    :goto_1e
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 689
    .line 690
    .line 691
    move-result-object p1

    .line 692
    if-eqz p1, :cond_25

    .line 693
    .line 694
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 695
    .line 696
    .line 697
    move-result-object p1

    .line 698
    if-eqz p1, :cond_25

    .line 699
    .line 700
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 701
    .line 702
    .line 703
    move-result-object p1

    .line 704
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 705
    .line 706
    .line 707
    move-result-object p1

    .line 708
    :goto_1f
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 709
    .line 710
    .line 711
    move-result v7

    .line 712
    if-eqz v7, :cond_25

    .line 713
    .line 714
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v7

    .line 718
    check-cast v7, Ljava/util/Map$Entry;

    .line 719
    .line 720
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v8

    .line 724
    check-cast v8, Lcom/apple/android/music/model/ArtworkVariantType;

    .line 725
    .line 726
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object v7

    .line 730
    check-cast v7, Ljava/lang/String;

    .line 731
    .line 732
    invoke-virtual {v0, v8, v7}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    .line 733
    .line 734
    .line 735
    goto :goto_1f

    .line 736
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 737
    .line 738
    .line 739
    move-result-object p1

    .line 740
    instance-of v7, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 741
    .line 742
    if-eqz v7, :cond_26

    .line 743
    .line 744
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 745
    .line 746
    goto :goto_20

    .line 747
    :cond_26
    move-object p1, v1

    .line 748
    :goto_20
    const/4 v7, 0x3

    .line 749
    if-eqz p1, :cond_27

    .line 750
    .line 751
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 752
    .line 753
    .line 754
    move-result-object p1

    .line 755
    if-eqz p1, :cond_27

    .line 756
    .line 757
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 758
    .line 759
    .line 760
    move-result p1

    .line 761
    goto :goto_21

    .line 762
    :cond_27
    move p1, v7

    .line 763
    :goto_21
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackEndpointType(I)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->playlistItemPersistentId()J

    .line 767
    .line 768
    .line 769
    move-result-wide v8

    .line 770
    invoke-virtual {v0, v8, v9}, Lcom/apple/android/music/model/BaseContentItem;->setPlaylistItemPersistentId(J)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 774
    .line 775
    .line 776
    move-result-object p1

    .line 777
    instance-of v8, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 778
    .line 779
    if-eqz v8, :cond_28

    .line 780
    .line 781
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 782
    .line 783
    goto :goto_22

    .line 784
    :cond_28
    move-object p1, v1

    .line 785
    :goto_22
    if-eqz p1, :cond_29

    .line 786
    .line 787
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDownloadLocation()Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object p1

    .line 791
    goto :goto_23

    .line 792
    :cond_29
    move-object p1, v1

    .line 793
    :goto_23
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadLocation(Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 797
    .line 798
    .line 799
    move-result-object p1

    .line 800
    instance-of v8, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 801
    .line 802
    if-eqz v8, :cond_2a

    .line 803
    .line 804
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 805
    .line 806
    goto :goto_24

    .line 807
    :cond_2a
    move-object p1, v1

    .line 808
    :goto_24
    if-eqz p1, :cond_2b

    .line 809
    .line 810
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDownloadParams()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object p1

    .line 814
    goto :goto_25

    .line 815
    :cond_2b
    move-object p1, v1

    .line 816
    :goto_25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadParams(Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 820
    .line 821
    .line 822
    move-result-object p1

    .line 823
    if-eqz p1, :cond_2c

    .line 824
    .line 825
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    .line 826
    .line 827
    .line 828
    move-result-object p1

    .line 829
    if-eqz p1, :cond_2c

    .line 830
    .line 831
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 832
    .line 833
    .line 834
    move-result p1

    .line 835
    goto :goto_26

    .line 836
    :cond_2c
    const/4 p1, 0x0

    .line 837
    :goto_26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 841
    .line 842
    .line 843
    move-result-object p1

    .line 844
    if-eqz p1, :cond_2d

    .line 845
    .line 846
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 847
    .line 848
    .line 849
    move-result-object p1

    .line 850
    if-eqz p1, :cond_2d

    .line 851
    .line 852
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 853
    .line 854
    .line 855
    move-result p1

    .line 856
    goto :goto_27

    .line 857
    :cond_2d
    move p1, v2

    .line 858
    :goto_27
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setAudioTraits(I)V

    .line 859
    .line 860
    .line 861
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getIsMasteredForItunes()Z

    .line 862
    .line 863
    .line 864
    move-result p1

    .line 865
    if-nez p1, :cond_2f

    .line 866
    .line 867
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 868
    .line 869
    .line 870
    move-result-object p1

    .line 871
    if-eqz p1, :cond_2e

    .line 872
    .line 873
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isMasteredForItunes()Ljava/lang/Boolean;

    .line 874
    .line 875
    .line 876
    move-result-object p1

    .line 877
    if-eqz p1, :cond_2e

    .line 878
    .line 879
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 880
    .line 881
    .line 882
    move-result p1

    .line 883
    goto :goto_28

    .line 884
    :cond_2e
    move p1, v2

    .line 885
    :goto_28
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setIsMasteredForItunes(Z)V

    .line 886
    .line 887
    .line 888
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 889
    .line 890
    .line 891
    move-result-object p1

    .line 892
    if-eqz p1, :cond_30

    .line 893
    .line 894
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object p1

    .line 898
    goto :goto_29

    .line 899
    :cond_30
    move-object p1, v1

    .line 900
    :goto_29
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setCloudLibraryUniversalId(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 904
    .line 905
    .line 906
    move-result-object p1

    .line 907
    if-eqz p1, :cond_31

    .line 908
    .line 909
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object p1

    .line 913
    goto :goto_2a

    .line 914
    :cond_31
    move-object p1, v1

    .line 915
    :goto_2a
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Song;->setDescription(Ljava/lang/String;)V

    .line 916
    .line 917
    .line 918
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 919
    .line 920
    .line 921
    move-result-object p1

    .line 922
    if-eqz p1, :cond_32

    .line 923
    .line 924
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMovementName()Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object p1

    .line 928
    goto :goto_2b

    .line 929
    :cond_32
    move-object p1, v1

    .line 930
    :goto_2b
    iput-object p1, v0, Lcom/apple/android/music/model/Song;->movementName:Ljava/lang/String;

    .line 931
    .line 932
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 933
    .line 934
    .line 935
    move-result-object p1

    .line 936
    if-eqz p1, :cond_33

    .line 937
    .line 938
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMovementCount()Ljava/lang/Integer;

    .line 939
    .line 940
    .line 941
    move-result-object p1

    .line 942
    if-eqz p1, :cond_33

    .line 943
    .line 944
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 945
    .line 946
    .line 947
    move-result p1

    .line 948
    goto :goto_2c

    .line 949
    :cond_33
    move p1, v6

    .line 950
    :goto_2c
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Song;->setMovementCount(I)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 954
    .line 955
    .line 956
    move-result-object p1

    .line 957
    if-eqz p1, :cond_34

    .line 958
    .line 959
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMovementNumber()Ljava/lang/Integer;

    .line 960
    .line 961
    .line 962
    move-result-object p1

    .line 963
    if-eqz p1, :cond_34

    .line 964
    .line 965
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 966
    .line 967
    .line 968
    move-result v6

    .line 969
    :cond_34
    invoke-virtual {v0, v6}, Lcom/apple/android/music/model/Song;->setMovementNumber(I)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 973
    .line 974
    .line 975
    move-result-object p1

    .line 976
    if-eqz p1, :cond_35

    .line 977
    .line 978
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getWorkName()Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object p1

    .line 982
    goto :goto_2d

    .line 983
    :cond_35
    move-object p1, v1

    .line 984
    :goto_2d
    iput-object p1, v0, Lcom/apple/android/music/model/Song;->workName:Ljava/lang/String;

    .line 985
    .line 986
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 987
    .line 988
    .line 989
    move-result-object p1

    .line 990
    if-eqz p1, :cond_36

    .line 991
    .line 992
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAttribution()Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object p1

    .line 996
    goto :goto_2e

    .line 997
    :cond_36
    move-object p1, v1

    .line 998
    :goto_2e
    iput-object p1, v0, Lcom/apple/android/music/model/Song;->attribution:Ljava/lang/String;

    .line 999
    .line 1000
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1001
    .line 1002
    .line 1003
    move-result-object p1

    .line 1004
    if-eqz p1, :cond_37

    .line 1005
    .line 1006
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasCredits()Ljava/lang/Boolean;

    .line 1007
    .line 1008
    .line 1009
    move-result-object p1

    .line 1010
    if-eqz p1, :cond_37

    .line 1011
    .line 1012
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1013
    .line 1014
    .line 1015
    move-result p1

    .line 1016
    goto :goto_2f

    .line 1017
    :cond_37
    move p1, v2

    .line 1018
    :goto_2f
    iput-boolean p1, v0, Lcom/apple/android/music/model/Song;->hasCredits:Z

    .line 1019
    .line 1020
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1021
    .line 1022
    .line 1023
    move-result-object p1

    .line 1024
    if-eqz p1, :cond_38

    .line 1025
    .line 1026
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasSparkle()Z

    .line 1027
    .line 1028
    .line 1029
    move-result p1

    .line 1030
    goto :goto_30

    .line 1031
    :cond_38
    move p1, v2

    .line 1032
    :goto_30
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setSparkle(Z)V

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1036
    .line 1037
    .line 1038
    move-result-object p1

    .line 1039
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1040
    .line 1041
    if-eqz v6, :cond_39

    .line 1042
    .line 1043
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1044
    .line 1045
    goto :goto_31

    .line 1046
    :cond_39
    move-object p1, v1

    .line 1047
    :goto_31
    if-eqz p1, :cond_3a

    .line 1048
    .line 1049
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer()Z

    .line 1050
    .line 1051
    .line 1052
    move-result p1

    .line 1053
    goto :goto_32

    .line 1054
    :cond_3a
    move p1, v2

    .line 1055
    :goto_32
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setIsFromCollaborativeContainer(Z)V

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1059
    .line 1060
    .line 1061
    move-result-object p1

    .line 1062
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1063
    .line 1064
    if-eqz v6, :cond_3b

    .line 1065
    .line 1066
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1067
    .line 1068
    goto :goto_33

    .line 1069
    :cond_3b
    move-object p1, v1

    .line 1070
    :goto_33
    if-eqz p1, :cond_3c

    .line 1071
    .line 1072
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 1073
    .line 1074
    .line 1075
    move-result p1

    .line 1076
    goto :goto_34

    .line 1077
    :cond_3c
    move p1, v2

    .line 1078
    :goto_34
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setContainerCollaboratorStatus(I)V

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 1082
    .line 1083
    .line 1084
    move-result p1

    .line 1085
    if-eqz p1, :cond_3e

    .line 1086
    .line 1087
    const/4 v6, 0x1

    .line 1088
    if-eq p1, v6, :cond_3e

    .line 1089
    .line 1090
    const/4 v6, 0x2

    .line 1091
    if-eq p1, v6, :cond_3e

    .line 1092
    .line 1093
    if-eq p1, v7, :cond_3d

    .line 1094
    .line 1095
    goto :goto_35

    .line 1096
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1097
    .line 1098
    .line 1099
    move-result-object p1

    .line 1100
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setSubscriptionStoreId(Ljava/lang/String;)V

    .line 1101
    .line 1102
    .line 1103
    goto :goto_35

    .line 1104
    :cond_3e
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 1105
    .line 1106
    .line 1107
    :goto_35
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1108
    .line 1109
    .line 1110
    move-result-object p1

    .line 1111
    if-eqz p1, :cond_3f

    .line 1112
    .line 1113
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1114
    .line 1115
    .line 1116
    move-result-object p1

    .line 1117
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1118
    .line 1119
    if-eqz p1, :cond_3f

    .line 1120
    .line 1121
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1122
    .line 1123
    .line 1124
    move-result-object p1

    .line 1125
    if-eqz p1, :cond_3f

    .line 1126
    .line 1127
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object p1

    .line 1131
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1132
    .line 1133
    if-eqz p1, :cond_3f

    .line 1134
    .line 1135
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1136
    .line 1137
    .line 1138
    move-result-object p1

    .line 1139
    if-eqz p1, :cond_3f

    .line 1140
    .line 1141
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 1142
    .line 1143
    .line 1144
    move-result-object p1

    .line 1145
    if-eqz p1, :cond_3f

    .line 1146
    .line 1147
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Song;->setEditorialVideos(Ljava/util/Map;)V

    .line 1148
    .line 1149
    .line 1150
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1151
    .line 1152
    .line 1153
    move-result-object p1

    .line 1154
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1155
    .line 1156
    if-eqz v3, :cond_40

    .line 1157
    .line 1158
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1159
    .line 1160
    goto :goto_36

    .line 1161
    :cond_40
    move-object p1, v1

    .line 1162
    :goto_36
    if-eqz p1, :cond_41

    .line 1163
    .line 1164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAssetAdamId()J

    .line 1165
    .line 1166
    .line 1167
    move-result-wide v4

    .line 1168
    :cond_41
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setAssetAdamId(J)V

    .line 1169
    .line 1170
    .line 1171
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1172
    .line 1173
    .line 1174
    move-result-object p1

    .line 1175
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1176
    .line 1177
    if-eqz v3, :cond_42

    .line 1178
    .line 1179
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1180
    .line 1181
    goto :goto_37

    .line 1182
    :cond_42
    move-object p1, v1

    .line 1183
    :goto_37
    if-eqz p1, :cond_43

    .line 1184
    .line 1185
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionUUID()Ljava/lang/String;

    .line 1186
    .line 1187
    .line 1188
    move-result-object p1

    .line 1189
    goto :goto_38

    .line 1190
    :cond_43
    move-object p1, v1

    .line 1191
    :goto_38
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setPositionUUID(Ljava/lang/String;)V

    .line 1192
    .line 1193
    .line 1194
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1195
    .line 1196
    .line 1197
    move-result-object p1

    .line 1198
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1199
    .line 1200
    if-eqz v3, :cond_44

    .line 1201
    .line 1202
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1203
    .line 1204
    goto :goto_39

    .line 1205
    :cond_44
    move-object p1, v1

    .line 1206
    :goto_39
    if-eqz p1, :cond_45

    .line 1207
    .line 1208
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getItemUUID()Ljava/lang/String;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v1

    .line 1212
    :cond_45
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setItemUUID(Ljava/lang/String;)V

    .line 1213
    .line 1214
    .line 1215
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1216
    .line 1217
    .line 1218
    move-result-object p1

    .line 1219
    if-eqz p1, :cond_46

    .line 1220
    .line 1221
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasSparkle()Z

    .line 1222
    .line 1223
    .line 1224
    move-result v2

    .line 1225
    :cond_46
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setSparkle(Z)V

    .line 1226
    .line 1227
    .line 1228
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Song;->getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1229
    .line 1230
    .line 1231
    move-result-object p0

    .line 1232
    if-eqz p0, :cond_47

    .line 1233
    .line 1234
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1235
    .line 1236
    .line 1237
    move-result-object p0

    .line 1238
    if-eqz p0, :cond_47

    .line 1239
    .line 1240
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isCompilation()Ljava/lang/Boolean;

    .line 1241
    .line 1242
    .line 1243
    move-result-object p0

    .line 1244
    if-eqz p0, :cond_47

    .line 1245
    .line 1246
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1247
    .line 1248
    .line 1249
    move-result p0

    .line 1250
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/Song;->setIsParentCompilation(Z)V

    .line 1251
    .line 1252
    .line 1253
    :cond_47
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 1254
    .line 1255
    .line 1256
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 1257
    .line 1258
    .line 1259
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getCollectionId()Ljava/lang/String;

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getContainerId()Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    .line 1266
    .line 1267
    .line 1268
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getMovementNumber()I

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 1272
    .line 1273
    .line 1274
    return-object v0
.end method
