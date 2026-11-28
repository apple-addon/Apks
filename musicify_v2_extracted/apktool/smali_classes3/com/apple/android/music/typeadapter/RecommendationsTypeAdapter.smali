.class public Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private readModelObject(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    move-object v2, v1

    .line 23
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_15

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "title"

    .line 34
    .line 35
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const-string v4, "stringForDisplay"

    .line 55
    .line 56
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const-string v4, "viewType"

    .line 79
    .line 80
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_4

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    goto :goto_0

    .line 91
    :cond_4
    const-string v4, "children"

    .line 92
    .line 93
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_5

    .line 98
    .line 99
    new-instance v3, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;

    .line 100
    .line 101
    invoke-direct {v3, v0}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;-><init>(Lcom/apple/android/music/model/PageModule;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/social/ChildrenTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    goto :goto_0

    .line 109
    :cond_5
    const-string v4, "seeAllUrl"

    .line 110
    .line 111
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setRoomUrl(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_6
    const-string v4, "refreshUrl"

    .line 126
    .line 127
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-eqz v4, :cond_7

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setUrl(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_7
    const-string v4, "recoId"

    .line 142
    .line 143
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_8

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setRecoId(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :cond_8
    const-string v4, "maxAge"

    .line 159
    .line 160
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_9

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextLong()J

    .line 167
    .line 168
    .line 169
    move-result-wide v3

    .line 170
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/PageModule;->setMaxAge(J)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_9
    const-string v4, "moduleType"

    .line 176
    .line 177
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-eqz v5, :cond_a

    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setModuleType(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :cond_a
    const-string v5, "artwork"

    .line 193
    .line 194
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_c

    .line 199
    .line 200
    iget-object v3, p0, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 201
    .line 202
    if-nez v3, :cond_b

    .line 203
    .line 204
    new-instance v3, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 205
    .line 206
    invoke-direct {v3}, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;-><init>()V

    .line 207
    .line 208
    .line 209
    iput-object v3, p0, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 210
    .line 211
    :cond_b
    iget-object v3, p0, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->artworkAdapter:Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;

    .line 212
    .line 213
    invoke-virtual {v3, p1}, Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setImageUrl(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_c
    const-string v5, "metrics"

    .line 223
    .line 224
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_14

    .line 229
    .line 230
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 231
    .line 232
    .line 233
    new-instance v3, Lcom/apple/android/music/model/RecoMetricsObject;

    .line 234
    .line 235
    invoke-direct {v3}, Lcom/apple/android/music/model/RecoMetricsObject;-><init>()V

    .line 236
    .line 237
    .line 238
    :goto_2
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_13

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    const-string v6, "timeStamp"

    .line 249
    .line 250
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    if-eqz v6, :cond_d

    .line 255
    .line 256
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setTimeStamp(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    goto :goto_2

    .line 264
    :cond_d
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-eqz v6, :cond_e

    .line 269
    .line 270
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setModuleType(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_e
    const-string v6, "Platform"

    .line 279
    .line 280
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    if-eqz v6, :cond_f

    .line 285
    .line 286
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setPlatform(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    goto :goto_2

    .line 294
    :cond_f
    const-string v6, "algoId"

    .line 295
    .line 296
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    if-eqz v6, :cond_10

    .line 301
    .line 302
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setAlgoId(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    goto :goto_2

    .line 310
    :cond_10
    const-string v6, "eligible"

    .line 311
    .line 312
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v6

    .line 316
    if-eqz v6, :cond_11

    .line 317
    .line 318
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setEligible(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    goto :goto_2

    .line 326
    :cond_11
    const-string v6, "id"

    .line 327
    .line 328
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v5

    .line 332
    if-eqz v5, :cond_12

    .line 333
    .line 334
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/RecoMetricsObject;->setId(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    goto :goto_2

    .line 342
    :cond_12
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 343
    .line 344
    .line 345
    goto :goto_2

    .line 346
    :cond_13
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setRecoMetricsObject(Lcom/apple/android/music/model/RecoMetricsObject;)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_0

    .line 353
    .line 354
    :cond_14
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 355
    .line 356
    .line 357
    goto/16 :goto_0

    .line 358
    .line 359
    :cond_15
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 360
    .line 361
    .line 362
    new-instance p0, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;

    .line 363
    .line 364
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;-><init>(Lcom/apple/android/music/model/PageModule;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/social/PageModuleKindTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 372
    .line 373
    .line 374
    move-result p0

    .line 375
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result p0

    .line 386
    if-eqz p0, :cond_17

    .line 387
    .line 388
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 389
    .line 390
    .line 391
    move-result-object p0

    .line 392
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 393
    .line 394
    .line 395
    move-result p0

    .line 396
    if-eqz p0, :cond_17

    .line 397
    .line 398
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 403
    .line 404
    .line 405
    move-result p0

    .line 406
    if-eqz p0, :cond_17

    .line 407
    .line 408
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 409
    .line 410
    .line 411
    move-result p0

    .line 412
    const/16 p1, 0x70

    .line 413
    .line 414
    if-ne p0, p1, :cond_16

    .line 415
    .line 416
    goto :goto_3

    .line 417
    :cond_16
    return-object v1

    .line 418
    :cond_17
    :goto_3
    return-object v0
.end method


# virtual methods
.method public read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 3
    invoke-static {p1}, LHd/a;->d(Lcom/google/gson/stream/JsonReader;)Ljava/util/ArrayList;

    move-result-object v1

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->readModelObject(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 6
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    .line 8
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    return-object v0
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;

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

    .line 1
    return-void
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/PageModule;)V

    return-void
.end method
