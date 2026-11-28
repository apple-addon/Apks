.class public Lcom/apple/android/music/model/social/ChildrenTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Lcom/apple/android/music/model/PageModule;",
        ">;"
    }
.end annotation


# instance fields
.field private artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

.field parent:Lcom/apple/android/music/model/PageModule;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->parent:Lcom/apple/android/music/model/PageModule;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->parent:Lcom/apple/android/music/model/PageModule;

    return-void
.end method

.method private readAlternateIds(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/stream/JsonReader;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginArray()V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    .line 39
    .line 40
    .line 41
    return-object p0
.end method

.method private readChildrenArray(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/PageModule;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, LHd/a;->d(Lcom/google/gson/stream/JsonReader;)Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_16

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 39
    .line 40
    .line 41
    new-instance v4, Lcom/apple/android/music/model/PageModule;

    .line 42
    .line 43
    invoke-direct {v4}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v5, Lcom/apple/android/music/model/PageModuleExtras;

    .line 47
    .line 48
    invoke-direct {v5}, Lcom/apple/android/music/model/PageModuleExtras;-><init>()V

    .line 49
    .line 50
    .line 51
    const/4 v6, 0x1

    .line 52
    const/4 v7, -0x1

    .line 53
    move v8, v6

    .line 54
    :cond_1
    :goto_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    if-eqz v9, :cond_10

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    const-string v10, "contentId"

    .line 65
    .line 66
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    if-nez v10, :cond_f

    .line 71
    .line 72
    const-string v10, "id"

    .line 73
    .line 74
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-eqz v10, :cond_2

    .line 79
    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :cond_2
    const-string v10, "children"

    .line 83
    .line 84
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    const/4 v11, 0x0

    .line 89
    if-eqz v10, :cond_3

    .line 90
    .line 91
    invoke-direct {p0, p1, v4}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->readChildrenArray(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/PageModule;)V

    .line 92
    .line 93
    .line 94
    :goto_2
    move v8, v11

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const-string v10, "reason"

    .line 97
    .line 98
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    if-eqz v10, :cond_4

    .line 103
    .line 104
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->readReason(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-virtual {v5, v9}, Lcom/apple/android/music/model/PageModuleExtras;->setReason(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setReason(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_4
    const-string v10, "viewType"

    .line 116
    .line 117
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_6

    .line 122
    .line 123
    invoke-direct {p0, p1, v4}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->readViewType(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/PageModule;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    const/16 v10, 0x38

    .line 131
    .line 132
    if-ne v9, v10, :cond_5

    .line 133
    .line 134
    move v11, v6

    .line 135
    :cond_5
    invoke-virtual {v4, v11}, Lcom/apple/android/music/model/PageModule;->setGroupedCollection(Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_6
    const-string v10, "timestamp"

    .line 140
    .line 141
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_7

    .line 146
    .line 147
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setTimeStamp(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_7
    const-string v10, "isUnavailableInAppleMusic"

    .line 156
    .line 157
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    if-eqz v10, :cond_8

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    const-string v9, "true"

    .line 168
    .line 169
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    invoke-virtual {v4, v8}, Lcom/apple/android/music/model/PageModule;->setUnavailableInAppleMusic(Z)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_8
    const-string v10, "contentType"

    .line 178
    .line 179
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-eqz v10, :cond_9

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextInt()I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    goto/16 :goto_1

    .line 190
    .line 191
    :cond_9
    const-string v10, "artwork"

    .line 192
    .line 193
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    if-eqz v10, :cond_b

    .line 198
    .line 199
    iget-object v9, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 200
    .line 201
    if-nez v9, :cond_a

    .line 202
    .line 203
    new-instance v9, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 204
    .line 205
    invoke-direct {v9}, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;-><init>()V

    .line 206
    .line 207
    .line 208
    iput-object v9, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 209
    .line 210
    :cond_a
    iget-object v9, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 211
    .line 212
    invoke-virtual {v9, p1}, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setImageUrl(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :cond_b
    const-string v10, "source"

    .line 222
    .line 223
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    if-eqz v10, :cond_c

    .line 228
    .line 229
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    invoke-virtual {v5, v9}, Lcom/apple/android/music/model/PageModuleExtras;->setSource(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :cond_c
    const-string v10, "altIds"

    .line 239
    .line 240
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v10

    .line 244
    if-eqz v10, :cond_d

    .line 245
    .line 246
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->readAlternateIds(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setAlternateIds(Ljava/util/List;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :cond_d
    const-string v10, "actionText"

    .line 256
    .line 257
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v9

    .line 261
    if-eqz v9, :cond_e

    .line 262
    .line 263
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setCaption(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_1

    .line 271
    .line 272
    :cond_e
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :cond_f
    :goto_3
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    if-eqz v9, :cond_1

    .line 282
    .line 283
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4, v9}, Lcom/apple/android/music/model/PageModule;->setId(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v5, v9}, Lcom/apple/android/music/model/PageModuleExtras;->setContentId(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    goto/16 :goto_1

    .line 293
    .line 294
    :cond_10
    if-eqz v8, :cond_11

    .line 295
    .line 296
    if-ltz v7, :cond_13

    .line 297
    .line 298
    invoke-virtual {v4, v7}, Lcom/apple/android/music/model/PageModule;->setContentType(I)V

    .line 299
    .line 300
    .line 301
    goto :goto_4

    .line 302
    :cond_11
    if-ltz v7, :cond_12

    .line 303
    .line 304
    invoke-virtual {v4, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 305
    .line 306
    .line 307
    :cond_12
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    :cond_13
    :goto_4
    const/16 v6, 0xd

    .line 311
    .line 312
    if-ne v7, v6, :cond_14

    .line 313
    .line 314
    invoke-virtual {v4}, Lcom/apple/android/music/model/PageModule;->getId()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v4}, Lcom/apple/android/music/model/PageModule;->getId()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    goto :goto_5

    .line 329
    :cond_14
    invoke-virtual {v5}, Lcom/apple/android/music/model/PageModuleExtras;->getContentId()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    if-eqz v4, :cond_15

    .line 334
    .line 335
    invoke-virtual {v5}, Lcom/apple/android/music/model/PageModuleExtras;->getContentId()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    :cond_15
    :goto_5
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_16
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 351
    .line 352
    .line 353
    move-result p0

    .line 354
    if-nez p0, :cond_17

    .line 355
    .line 356
    invoke-virtual {p2, v2}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 357
    .line 358
    .line 359
    :cond_17
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 360
    .line 361
    .line 362
    move-result p0

    .line 363
    if-nez p0, :cond_18

    .line 364
    .line 365
    invoke-virtual {p2, v1}, Lcom/apple/android/music/model/PageModule;->setRecommendedProfilesToSocialNetworks(Ljava/util/Map;)V

    .line 366
    .line 367
    .line 368
    :cond_18
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 369
    .line 370
    .line 371
    move-result p0

    .line 372
    if-nez p0, :cond_19

    .line 373
    .line 374
    invoke-virtual {p2, v0}, Lcom/apple/android/music/model/PageModule;->setStaticContentItems(Ljava/util/Map;)V

    .line 375
    .line 376
    .line 377
    :cond_19
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    if-nez p0, :cond_1a

    .line 382
    .line 383
    invoke-virtual {p2, v3}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    .line 384
    .line 385
    .line 386
    :cond_1a
    return-void
.end method

.method private readReason(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 11
    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "stringForDisplay"

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    move-object v1, p0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 46
    .line 47
    .line 48
    return-object v1
.end method

.method private readViewType(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/PageModule;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;

    .line 6
    .line 7
    invoke-direct {v0, p2, p0}, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;-><init>(Lcom/apple/android/music/model/PageModule;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-virtual {p2, p0}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    const/4 p0, 0x0

    return-object p0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->parent:Lcom/apple/android/music/model/PageModule;

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->readChildrenArray(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/PageModule;)V

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->parent:Lcom/apple/android/music/model/PageModule;

    return-object p0
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;

    move-result-object p0

    return-object p0
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/PageModule;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonWriter;->beginObject()Lcom/google/gson/stream/JsonWriter;

    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonWriter;->endObject()Lcom/google/gson/stream/JsonWriter;

    return-void
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/PageModule;)V

    return-void
.end method
