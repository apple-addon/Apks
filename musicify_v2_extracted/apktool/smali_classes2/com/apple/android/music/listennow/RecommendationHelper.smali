.class public final Lcom/apple/android/music/listennow/RecommendationHelper;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/RecommendationHelper$b;
    }
.end annotation


# static fields
.field public static final c:Lai/t;


# instance fields
.field public a:Ljava/lang/String;

.field public final b:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/h1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LK/h1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO4/C;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, p0, v1}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/listennow/RecommendationHelper;->b:Lai/t;

    .line 15
    .line 16
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/apple/android/music/listennow/RecommendationHelper$a;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/apple/android/music/listennow/RecommendationHelper$a;-><init>(Lcom/apple/android/music/listennow/RecommendationHelper;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    invoke-virtual {v0, p0, v1, p0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/RecommendationHelper;->b:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method public final b(Lgi/c;)Ljava/io/Serializable;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/listennow/X;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/listennow/X;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/listennow/X;->d:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/listennow/X;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/listennow/X;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/listennow/X;-><init>(Lcom/apple/android/music/listennow/RecommendationHelper;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/listennow/X;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/listennow/X;->d:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object v0, v2, Lcom/apple/android/music/listennow/X;->a:Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 41
    .line 42
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, v2, Lcom/apple/android/music/listennow/X;->a:Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 58
    .line 59
    iput v5, v2, Lcom/apple/android/music/listennow/X;->d:I

    .line 60
    .line 61
    invoke-static {v2}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-ne v1, v3, :cond_3

    .line 66
    .line 67
    return-object v3

    .line 68
    :cond_3
    :goto_1
    check-cast v1, Lj8/B;

    .line 69
    .line 70
    invoke-static {v1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, Ljava/util/TimeZone;->getRawOffset()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    int-to-long v2, v2

    .line 102
    sget-object v4, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 103
    .line 104
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 105
    .line 106
    invoke-virtual {v4, v2, v3, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v2

    .line 110
    const-wide/16 v4, 0x0

    .line 111
    .line 112
    cmp-long v4, v2, v4

    .line 113
    .line 114
    if-ltz v4, :cond_4

    .line 115
    .line 116
    const-string v4, "+"

    .line 117
    .line 118
    invoke-static {v2, v3, v4}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    goto :goto_2

    .line 123
    :cond_4
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    :goto_2
    const-string v8, "MusicCircleCoverShelf"

    .line 128
    .line 129
    const-string v9, "MusicConcertsEmptyShelf"

    .line 130
    .line 131
    const-string v3, "MusicNotesHeroShelf"

    .line 132
    .line 133
    const-string v4, "MusicSuperHeroShelf"

    .line 134
    .line 135
    const-string v5, "MusicCoverShelf"

    .line 136
    .line 137
    const-string v6, "MusicUpsellShelf"

    .line 138
    .line 139
    const-string v7, "MusicSocialCardShelf"

    .line 140
    .line 141
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    new-instance v3, Lkotlin/Pair;

    .line 146
    .line 147
    const-string v4, "name"

    .line 148
    .line 149
    const-string v5, "listen-now"

    .line 150
    .line 151
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance v4, Lkotlin/Pair;

    .line 155
    .line 156
    const-string v5, "l"

    .line 157
    .line 158
    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    new-instance v0, Lkotlin/Pair;

    .line 162
    .line 163
    const-string v5, "platform"

    .line 164
    .line 165
    const-string v6, "android"

    .line 166
    .line 167
    invoke-direct {v0, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    new-instance v5, Lkotlin/Pair;

    .line 171
    .line 172
    const-string v6, "timezone"

    .line 173
    .line 174
    invoke-direct {v5, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    new-instance v2, Lkotlin/Pair;

    .line 178
    .line 179
    const-string v6, "relate[editorial-items]"

    .line 180
    .line 181
    const-string v7, "contents"

    .line 182
    .line 183
    invoke-direct {v2, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    new-instance v6, Lkotlin/Pair;

    .line 187
    .line 188
    const-string v7, "with"

    .line 189
    .line 190
    const-string v8, "library,friendsMix,social,generativePlaylist"

    .line 191
    .line 192
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    new-instance v7, Lkotlin/Pair;

    .line 196
    .line 197
    const-string v8, "extend"

    .line 198
    .line 199
    const-string v9, "editorialCard,editorialVideo,editorialArtwork"

    .line 200
    .line 201
    invoke-direct {v7, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    new-instance v8, Lkotlin/Pair;

    .line 205
    .line 206
    const-string v9, "extend[playlists]"

    .line 207
    .line 208
    const-string v11, "artistNames"

    .line 209
    .line 210
    invoke-direct {v8, v9, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    new-instance v9, Lkotlin/Pair;

    .line 214
    .line 215
    const-string v11, "sparse"

    .line 216
    .line 217
    const-string v12, "library-playlists,library-albums"

    .line 218
    .line 219
    invoke-direct {v9, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    new-instance v11, Lkotlin/Pair;

    .line 223
    .line 224
    const-string v12, "omit[resource]"

    .line 225
    .line 226
    const-string v13, "autos"

    .line 227
    .line 228
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    const/4 v13, 0x0

    .line 232
    const/16 v15, 0x3e

    .line 233
    .line 234
    move-object/from16 v20, v11

    .line 235
    .line 236
    const-string v11, ","

    .line 237
    .line 238
    const/4 v12, 0x0

    .line 239
    const/4 v14, 0x0

    .line 240
    invoke-static/range {v10 .. v15}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    new-instance v11, Lkotlin/Pair;

    .line 245
    .line 246
    const-string v12, "displayFilter[kind]"

    .line 247
    .line 248
    invoke-direct {v11, v12, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    new-instance v10, Lkotlin/Pair;

    .line 252
    .line 253
    const-string v12, "relate[albums]"

    .line 254
    .line 255
    const-string v13, "artists"

    .line 256
    .line 257
    invoke-direct {v10, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    new-instance v12, Lkotlin/Pair;

    .line 261
    .line 262
    const-string v13, "relate[playlists]"

    .line 263
    .line 264
    const-string v14, "curator"

    .line 265
    .line 266
    invoke-direct {v12, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    new-instance v13, Lkotlin/Pair;

    .line 270
    .line 271
    const-string v14, "displayFilter[card]"

    .line 272
    .line 273
    const-string v15, "musicSuperHero"

    .line 274
    .line 275
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    new-instance v14, Lkotlin/Pair;

    .line 279
    .line 280
    const-string v15, "include[personal-recommendation]"

    .line 281
    .line 282
    move-object/from16 p0, v0

    .line 283
    .line 284
    const-string v0, "primary-content"

    .line 285
    .line 286
    invoke-direct {v14, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    new-instance v0, Lkotlin/Pair;

    .line 290
    .line 291
    const-string v15, "extend[personal-recommendation]"

    .line 292
    .line 293
    move-object/from16 p1, v2

    .line 294
    .line 295
    const-string v2, "canonicalKind"

    .line 296
    .line 297
    invoke-direct {v0, v15, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    new-instance v2, Lkotlin/Pair;

    .line 301
    .line 302
    const-string v15, "include[concerts]"

    .line 303
    .line 304
    move-object/from16 v26, v0

    .line 305
    .line 306
    const-string v0, "venues,artists"

    .line 307
    .line 308
    invoke-direct {v2, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    new-instance v0, Lkotlin/Pair;

    .line 312
    .line 313
    const-string v15, "extend[concerts]"

    .line 314
    .line 315
    move-object/from16 v27, v2

    .line 316
    .line 317
    const-string v2, "tickets,eventDataProviders"

    .line 318
    .line 319
    invoke-direct {v0, v15, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    move-object/from16 v15, p1

    .line 323
    .line 324
    move-object/from16 v28, v0

    .line 325
    .line 326
    move-object/from16 v16, v6

    .line 327
    .line 328
    move-object/from16 v17, v7

    .line 329
    .line 330
    move-object/from16 v18, v8

    .line 331
    .line 332
    move-object/from16 v19, v9

    .line 333
    .line 334
    move-object/from16 v22, v10

    .line 335
    .line 336
    move-object/from16 v21, v11

    .line 337
    .line 338
    move-object/from16 v23, v12

    .line 339
    .line 340
    move-object/from16 v24, v13

    .line 341
    .line 342
    move-object/from16 v25, v14

    .line 343
    .line 344
    move-object/from16 v13, p0

    .line 345
    .line 346
    move-object v11, v3

    .line 347
    move-object v12, v4

    .line 348
    move-object v14, v5

    .line 349
    filled-new-array/range {v11 .. v28}, [Lkotlin/Pair;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-eqz v1, :cond_5

    .line 358
    .line 359
    const-string v2, "geoHashLocation"

    .line 360
    .line 361
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    :cond_5
    return-object v0
.end method

.method public final c(Ljava/lang/String;)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "recommendationId"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    const-string v2, "listen-now"

    .line 11
    .line 12
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-static {v3}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v0, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v4}, Ljava/util/TimeZone;->getRawOffset()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    int-to-long v4, v4

    .line 62
    sget-object v6, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 63
    .line 64
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 65
    .line 66
    invoke-virtual {v6, v4, v5, v7}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    const-wide/16 v6, 0x0

    .line 71
    .line 72
    cmp-long v6, v4, v6

    .line 73
    .line 74
    if-ltz v6, :cond_0

    .line 75
    .line 76
    const-string v6, "+"

    .line 77
    .line 78
    invoke-static {v4, v5, v6}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    :goto_0
    const-string v5, "MusicCoverShelf"

    .line 88
    .line 89
    const-string v6, "MusicSocialCardShelf"

    .line 90
    .line 91
    const-string v7, "MusicConcertsEmptyShelf"

    .line 92
    .line 93
    filled-new-array {v5, v6, v7}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    new-instance v5, Lkotlin/Pair;

    .line 98
    .line 99
    const-string v6, "name"

    .line 100
    .line 101
    invoke-direct {v5, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    new-instance v2, Lkotlin/Pair;

    .line 105
    .line 106
    const-string v6, "l"

    .line 107
    .line 108
    invoke-direct {v2, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    new-instance v3, Lkotlin/Pair;

    .line 112
    .line 113
    const-string v6, "platform"

    .line 114
    .line 115
    const-string v7, "android"

    .line 116
    .line 117
    invoke-direct {v3, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v6, Lkotlin/Pair;

    .line 121
    .line 122
    const-string v7, "timezone"

    .line 123
    .line 124
    invoke-direct {v6, v7, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v4, Lkotlin/Pair;

    .line 128
    .line 129
    const-string v7, "relate[editorial-items]"

    .line 130
    .line 131
    const-string v9, "contents"

    .line 132
    .line 133
    invoke-direct {v4, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance v14, Lkotlin/Pair;

    .line 137
    .line 138
    const-string v7, "with"

    .line 139
    .line 140
    const-string v9, "library,friendsMix,social"

    .line 141
    .line 142
    invoke-direct {v14, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    new-instance v15, Lkotlin/Pair;

    .line 146
    .line 147
    const-string v7, "extend"

    .line 148
    .line 149
    const-string v9, "editorialCard,editorialVideo"

    .line 150
    .line 151
    invoke-direct {v15, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance v7, Lkotlin/Pair;

    .line 155
    .line 156
    const-string v9, "sparse"

    .line 157
    .line 158
    const-string v10, "library-playlists,library-albums"

    .line 159
    .line 160
    invoke-direct {v7, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    new-instance v9, Lkotlin/Pair;

    .line 164
    .line 165
    const-string v10, "omit[resource]"

    .line 166
    .line 167
    const-string v11, "autos"

    .line 168
    .line 169
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    const/4 v11, 0x0

    .line 173
    const/16 v13, 0x3e

    .line 174
    .line 175
    move-object/from16 v17, v9

    .line 176
    .line 177
    const-string v9, ","

    .line 178
    .line 179
    const/4 v10, 0x0

    .line 180
    const/4 v12, 0x0

    .line 181
    invoke-static/range {v8 .. v13}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    new-instance v9, Lkotlin/Pair;

    .line 186
    .line 187
    const-string v10, "displayFilter[kind]"

    .line 188
    .line 189
    invoke-direct {v9, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    new-instance v8, Lkotlin/Pair;

    .line 193
    .line 194
    const-string v10, "relate[albums]"

    .line 195
    .line 196
    const-string v11, "artists"

    .line 197
    .line 198
    invoke-direct {v8, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    new-instance v10, Lkotlin/Pair;

    .line 202
    .line 203
    const-string v11, "relate[playlists]"

    .line 204
    .line 205
    const-string v12, "curator"

    .line 206
    .line 207
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    new-instance v11, Lkotlin/Pair;

    .line 211
    .line 212
    const-string v12, "displayFilter[card]"

    .line 213
    .line 214
    const-string v13, "musicSuperHero"

    .line 215
    .line 216
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    move-object v13, v4

    .line 220
    move-object v12, v6

    .line 221
    move-object/from16 v16, v7

    .line 222
    .line 223
    move-object/from16 v19, v8

    .line 224
    .line 225
    move-object/from16 v18, v9

    .line 226
    .line 227
    move-object/from16 v20, v10

    .line 228
    .line 229
    move-object/from16 v21, v11

    .line 230
    .line 231
    move-object v10, v2

    .line 232
    move-object v11, v3

    .line 233
    move-object v9, v5

    .line 234
    filled-new-array/range {v9 .. v21}, [Lkotlin/Pair;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-static {v2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    const/4 v2, 0x0

    .line 247
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->shouldEmitExpiredResponse(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forceRefresh(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 264
    .line 265
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-interface {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    new-instance v2, LX/G;

    .line 278
    .line 279
    const/4 v3, 0x1

    .line 280
    move-object/from16 v4, p0

    .line 281
    .line 282
    invoke-direct {v2, v4, v3, v0}, LX/G;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    new-instance v3, Lcom/apple/android/music/listennow/RecommendationHelper$sam$androidx_lifecycle_Observer$0;

    .line 286
    .line 287
    invoke-direct {v3, v2}, Lcom/apple/android/music/listennow/RecommendationHelper$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, v0, v3}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 291
    .line 292
    .line 293
    return-void
.end method
