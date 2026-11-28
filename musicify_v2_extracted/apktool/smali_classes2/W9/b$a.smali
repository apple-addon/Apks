.class public final LW9/b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW9/b;->b(LNj/G;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.fastplayback.FastPlaybackController$loadMiniSinfsForContainer$1"
    f = "FastPlaybackController.kt"
    l = {
        0x26,
        0x29
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LW9/b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LW9/b$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LW9/b$a;

    .line 2
    .line 3
    iget-object p0, p0, LW9/b$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LW9/b$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LW9/b$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LW9/b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LW9/b$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LW9/b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, LW9/b$a;->a:I

    .line 7
    .line 8
    iget-object v4, v0, LW9/b$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    const/4 v5, 0x2

    .line 11
    if-eqz v3, :cond_2

    .line 12
    .line 13
    if-eq v3, v1, :cond_1

    .line 14
    .line 15
    if-ne v3, v5, :cond_0

    .line 16
    .line 17
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_c

    .line 21
    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    iget-object v3, v0, LW9/b$a;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, LNj/G;

    .line 33
    .line 34
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    move-object/from16 v6, p1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v3, v0, LW9/b$a;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, LNj/G;

    .line 46
    .line 47
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    sget-object v6, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->INSTANCE:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 54
    .line 55
    iput-object v3, v0, LW9/b$a;->b:Ljava/lang/Object;

    .line 56
    .line 57
    iput v1, v0, LW9/b$a;->a:I

    .line 58
    .line 59
    invoke-virtual {v6, v0}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->getMiniSinfsMetadata(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    if-ne v6, v2, :cond_3

    .line 64
    .line 65
    goto/16 :goto_b

    .line 66
    .line 67
    :cond_3
    :goto_0
    check-cast v6, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 68
    .line 69
    sget-object v7, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 70
    .line 71
    invoke-virtual {v6}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->getVersion()I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    invoke-virtual {v7, v8}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->checkVersion(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    if-eqz v8, :cond_4

    .line 83
    .line 84
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getExtendedAssetUrls()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    const/4 v8, 0x0

    .line 90
    :goto_1
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    if-eqz v8, :cond_5

    .line 98
    .line 99
    const-string v10, "tracks"

    .line 100
    .line 101
    invoke-interface {v8, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    const/4 v8, 0x0

    .line 109
    :goto_2
    if-eqz v8, :cond_6

    .line 110
    .line 111
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    goto :goto_3

    .line 116
    :cond_6
    const/4 v8, 0x0

    .line 117
    :goto_3
    new-instance v10, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    const/4 v11, 0x3

    .line 123
    if-eqz v8, :cond_c

    .line 124
    .line 125
    array-length v12, v8

    .line 126
    const/4 v14, 0x0

    .line 127
    :goto_4
    if-ge v14, v12, :cond_c

    .line 128
    .line 129
    aget-object v15, v8, v14

    .line 130
    .line 131
    invoke-static {v3}, LNj/H;->g(LNj/G;)Z

    .line 132
    .line 133
    .line 134
    move-result v16

    .line 135
    if-eqz v16, :cond_b

    .line 136
    .line 137
    move/from16 v16, v1

    .line 138
    .line 139
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 144
    .line 145
    .line 146
    move-result-object v17

    .line 147
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 148
    .line 149
    .line 150
    move-result-object v15

    .line 151
    if-eqz v15, :cond_7

    .line 152
    .line 153
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 154
    .line 155
    .line 156
    move-result v18

    .line 157
    goto :goto_5

    .line 158
    :cond_7
    const/16 v18, 0x0

    .line 159
    .line 160
    :goto_5
    instance-of v13, v15, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 161
    .line 162
    if-eqz v13, :cond_8

    .line 163
    .line 164
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_8
    const/4 v15, 0x0

    .line 168
    :goto_6
    if-eqz v15, :cond_9

    .line 169
    .line 170
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v13

    .line 174
    if-eqz v13, :cond_9

    .line 175
    .line 176
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v13

    .line 180
    goto :goto_7

    .line 181
    :cond_9
    move v13, v11

    .line 182
    :goto_7
    if-eqz v1, :cond_a

    .line 183
    .line 184
    if-nez v18, :cond_a

    .line 185
    .line 186
    if-ne v13, v11, :cond_a

    .line 187
    .line 188
    if-eqz v17, :cond_a

    .line 189
    .line 190
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getExtendedAssetUrls()Ljava/util/Map;

    .line 191
    .line 192
    .line 193
    move-result-object v13

    .line 194
    if-eqz v13, :cond_a

    .line 195
    .line 196
    invoke-interface {v13}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 197
    .line 198
    .line 199
    move-result-object v13

    .line 200
    invoke-interface {v13}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    :goto_8
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v15

    .line 208
    if-eqz v15, :cond_a

    .line 209
    .line 210
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v15

    .line 214
    check-cast v15, Ljava/util/Map$Entry;

    .line 215
    .line 216
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v17

    .line 220
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v18

    .line 224
    invoke-static/range {v17 .. v17}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    invoke-static/range {v18 .. v18}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v17

    .line 234
    check-cast v17, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 235
    .line 236
    invoke-static/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt;->flavorToNameString(Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v17

    .line 244
    move-object/from16 v9, v17

    .line 245
    .line 246
    check-cast v9, Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v7, v1, v5, v9}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->addAssetUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    new-instance v5, Lkotlin/Pair;

    .line 252
    .line 253
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 258
    .line 259
    invoke-static {v9}, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt;->flavorToNameString(Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    invoke-direct {v5, v1, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    const/4 v5, 0x2

    .line 270
    goto :goto_8

    .line 271
    :cond_a
    add-int/lit8 v14, v14, 0x1

    .line 272
    .line 273
    move/from16 v1, v16

    .line 274
    .line 275
    const/4 v5, 0x2

    .line 276
    goto/16 :goto_4

    .line 277
    .line 278
    :cond_b
    new-instance v1, Ljava/util/HashMap;

    .line 279
    .line 280
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 281
    .line 282
    .line 283
    goto :goto_a

    .line 284
    :cond_c
    new-instance v1, Ljava/util/HashMap;

    .line 285
    .line 286
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    const-string v8, "iterator(...)"

    .line 294
    .line 295
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    :cond_d
    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    if-eqz v8, :cond_10

    .line 303
    .line 304
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    const-string v9, "next(...)"

    .line 309
    .line 310
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    check-cast v8, Lkotlin/Pair;

    .line 314
    .line 315
    invoke-static {v3}, LNj/H;->g(LNj/G;)Z

    .line 316
    .line 317
    .line 318
    move-result v9

    .line 319
    if-eqz v9, :cond_10

    .line 320
    .line 321
    invoke-virtual {v8}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    check-cast v9, Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    check-cast v8, Ljava/lang/String;

    .line 332
    .line 333
    :try_start_0
    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 334
    .line 335
    .line 336
    move-result-wide v12
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 337
    sget-object v10, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 338
    .line 339
    invoke-virtual {v10, v12, v13, v11, v8}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    if-eqz v10, :cond_e

    .line 344
    .line 345
    goto :goto_9

    .line 346
    :catch_0
    :cond_e
    invoke-virtual {v7, v9, v8}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->isAvailable(Ljava/lang/String;Ljava/lang/String;)Z

    .line 347
    .line 348
    .line 349
    move-result v10

    .line 350
    if-nez v10, :cond_d

    .line 351
    .line 352
    invoke-virtual {v1, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    if-eqz v10, :cond_f

    .line 357
    .line 358
    invoke-virtual {v1, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    check-cast v9, Ljava/util/ArrayList;

    .line 363
    .line 364
    if-eqz v9, :cond_d

    .line 365
    .line 366
    invoke-static {v8}, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt;->nameStringToFlavor(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 367
    .line 368
    .line 369
    move-result-object v8

    .line 370
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_f
    invoke-static {v8}, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt;->nameStringToFlavor(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 375
    .line 376
    .line 377
    move-result-object v8

    .line 378
    filled-new-array {v8}, [Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 379
    .line 380
    .line 381
    move-result-object v8

    .line 382
    invoke-static {v8}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 383
    .line 384
    .line 385
    move-result-object v8

    .line 386
    invoke-virtual {v1, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_10
    :goto_a
    sget-object v5, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 391
    .line 392
    const/4 v5, 0x0

    .line 393
    iput-object v5, v0, LW9/b$a;->b:Ljava/lang/Object;

    .line 394
    .line 395
    const/4 v5, 0x2

    .line 396
    iput v5, v0, LW9/b$a;->a:I

    .line 397
    .line 398
    invoke-static {v3, v1, v6, v0}, LW9/b;->a(LNj/G;Ljava/util/HashMap;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lgi/c;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-ne v0, v2, :cond_11

    .line 403
    .line 404
    :goto_b
    return-object v2

    .line 405
    :cond_11
    :goto_c
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 412
    .line 413
    return-object v0
.end method
