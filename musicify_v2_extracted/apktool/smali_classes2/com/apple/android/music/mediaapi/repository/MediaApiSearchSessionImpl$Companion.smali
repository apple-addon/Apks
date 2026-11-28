.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/medialibrary/results/n;",
        "searchQueryResults",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "transformSearchResultsToMediaApi",
        "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final transformSearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "searchQueryResults"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    long-to-int v2, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v3

    .line 25
    :goto_0
    move v4, v3

    .line 26
    :goto_1
    if-ge v4, v2, :cond_17

    .line 27
    .line 28
    invoke-virtual {v0, v4}, Lcom/apple/android/medialibrary/results/n;->a(I)Lcom/apple/android/medialibrary/results/l;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    if-eqz v5, :cond_16

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x6

    .line 36
    invoke-static {v5, v3, v6, v7}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    new-instance v8, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 41
    .line 42
    const/4 v13, 0x0

    .line 43
    const/4 v14, 0x0

    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v10, 0x0

    .line 46
    const/4 v11, 0x0

    .line 47
    const/4 v12, 0x0

    .line 48
    const/16 v15, 0x3f

    .line 49
    .line 50
    const/16 v16, 0x0

    .line 51
    .line 52
    invoke-direct/range {v8 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 53
    .line 54
    .line 55
    if-eqz v7, :cond_1

    .line 56
    .line 57
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    if-eqz v9, :cond_1

    .line 62
    .line 63
    invoke-static {v9}, Lla/f0;->d([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    move-object v9, v6

    .line 69
    :goto_2
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 76
    .line 77
    .line 78
    if-eqz v7, :cond_2

    .line 79
    .line 80
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    :cond_2
    iget-object v9, v5, Lcom/apple/android/medialibrary/results/l;->a:Lcom/apple/android/medialibrary/results/l$a;

    .line 85
    .line 86
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    if-nez v9, :cond_3

    .line 93
    .line 94
    const/4 v10, -0x1

    .line 95
    goto :goto_3

    .line 96
    :cond_3
    sget-object v10, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 97
    .line 98
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    aget v10, v10, v11

    .line 103
    .line 104
    :goto_3
    packed-switch v10, :pswitch_data_0

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    :goto_4
    :pswitch_0
    move/from16 v17, v2

    .line 114
    .line 115
    goto/16 :goto_8

    .line 116
    .line 117
    :pswitch_1
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setTop(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :pswitch_2
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setComposer(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 122
    .line 123
    .line 124
    goto :goto_4

    .line 125
    :pswitch_3
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setGenre(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :pswitch_4
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setArtist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :pswitch_5
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setPlaylist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :pswitch_6
    invoke-virtual {v1, v8}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setAlbum(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :pswitch_7
    if-eqz v7, :cond_11

    .line 142
    .line 143
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    if-eqz v7, :cond_11

    .line 148
    .line 149
    array-length v9, v7

    .line 150
    move-object v10, v6

    .line 151
    move-object v11, v10

    .line 152
    move-object v12, v11

    .line 153
    move-object v13, v12

    .line 154
    move-object v14, v13

    .line 155
    move-object v15, v14

    .line 156
    move-object/from16 v16, v15

    .line 157
    .line 158
    :goto_5
    if-ge v3, v9, :cond_10

    .line 159
    .line 160
    aget-object v8, v7, v3

    .line 161
    .line 162
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    move/from16 v17, v2

    .line 167
    .line 168
    const/4 v2, 0x1

    .line 169
    if-eq v0, v2, :cond_d

    .line 170
    .line 171
    const/4 v2, 0x2

    .line 172
    if-eq v0, v2, :cond_a

    .line 173
    .line 174
    const/16 v2, 0x1b

    .line 175
    .line 176
    if-eq v0, v2, :cond_7

    .line 177
    .line 178
    const/16 v2, 0x1e

    .line 179
    .line 180
    if-eq v0, v2, :cond_4

    .line 181
    .line 182
    goto/16 :goto_6

    .line 183
    .line 184
    :cond_4
    if-nez v12, :cond_5

    .line 185
    .line 186
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 187
    .line 188
    const/16 v23, 0x0

    .line 189
    .line 190
    const/16 v24, 0x0

    .line 191
    .line 192
    const/16 v19, 0x0

    .line 193
    .line 194
    const/16 v20, 0x0

    .line 195
    .line 196
    const/16 v21, 0x0

    .line 197
    .line 198
    const/16 v22, 0x0

    .line 199
    .line 200
    const/16 v25, 0x3f

    .line 201
    .line 202
    const/16 v26, 0x0

    .line 203
    .line 204
    invoke-direct/range {v18 .. v26}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 205
    .line 206
    .line 207
    move-object/from16 v12, v18

    .line 208
    .line 209
    :cond_5
    if-nez v16, :cond_6

    .line 210
    .line 211
    new-instance v16, Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    .line 214
    .line 215
    .line 216
    :cond_6
    move-object/from16 v0, v16

    .line 217
    .line 218
    invoke-virtual {v12, v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-object/from16 v16, v0

    .line 225
    .line 226
    goto/16 :goto_6

    .line 227
    .line 228
    :cond_7
    if-nez v11, :cond_8

    .line 229
    .line 230
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 231
    .line 232
    const/16 v23, 0x0

    .line 233
    .line 234
    const/16 v24, 0x0

    .line 235
    .line 236
    const/16 v19, 0x0

    .line 237
    .line 238
    const/16 v20, 0x0

    .line 239
    .line 240
    const/16 v21, 0x0

    .line 241
    .line 242
    const/16 v22, 0x0

    .line 243
    .line 244
    const/16 v25, 0x3f

    .line 245
    .line 246
    const/16 v26, 0x0

    .line 247
    .line 248
    invoke-direct/range {v18 .. v26}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 249
    .line 250
    .line 251
    move-object/from16 v11, v18

    .line 252
    .line 253
    :cond_8
    if-nez v15, :cond_9

    .line 254
    .line 255
    new-instance v15, Ljava/util/ArrayList;

    .line 256
    .line 257
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 258
    .line 259
    .line 260
    :cond_9
    invoke-virtual {v11, v15}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v15, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    goto :goto_6

    .line 267
    :cond_a
    if-nez v10, :cond_b

    .line 268
    .line 269
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 270
    .line 271
    const/16 v23, 0x0

    .line 272
    .line 273
    const/16 v24, 0x0

    .line 274
    .line 275
    const/16 v19, 0x0

    .line 276
    .line 277
    const/16 v20, 0x0

    .line 278
    .line 279
    const/16 v21, 0x0

    .line 280
    .line 281
    const/16 v22, 0x0

    .line 282
    .line 283
    const/16 v25, 0x3f

    .line 284
    .line 285
    const/16 v26, 0x0

    .line 286
    .line 287
    invoke-direct/range {v18 .. v26}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 288
    .line 289
    .line 290
    move-object/from16 v10, v18

    .line 291
    .line 292
    :cond_b
    if-nez v14, :cond_c

    .line 293
    .line 294
    new-instance v14, Ljava/util/ArrayList;

    .line 295
    .line 296
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 297
    .line 298
    .line 299
    :cond_c
    invoke-virtual {v10, v14}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_d
    if-nez v6, :cond_e

    .line 307
    .line 308
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 309
    .line 310
    const/16 v23, 0x0

    .line 311
    .line 312
    const/16 v24, 0x0

    .line 313
    .line 314
    const/16 v19, 0x0

    .line 315
    .line 316
    const/16 v20, 0x0

    .line 317
    .line 318
    const/16 v21, 0x0

    .line 319
    .line 320
    const/16 v22, 0x0

    .line 321
    .line 322
    const/16 v25, 0x3f

    .line 323
    .line 324
    const/16 v26, 0x0

    .line 325
    .line 326
    invoke-direct/range {v18 .. v26}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 327
    .line 328
    .line 329
    move-object/from16 v6, v18

    .line 330
    .line 331
    :cond_e
    if-nez v13, :cond_f

    .line 332
    .line 333
    new-instance v13, Ljava/util/ArrayList;

    .line 334
    .line 335
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 336
    .line 337
    .line 338
    :cond_f
    invoke-virtual {v6, v13}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 345
    .line 346
    move-object/from16 v0, p1

    .line 347
    .line 348
    move/from16 v2, v17

    .line 349
    .line 350
    goto/16 :goto_5

    .line 351
    .line 352
    :cond_10
    move/from16 v17, v2

    .line 353
    .line 354
    goto :goto_7

    .line 355
    :cond_11
    move/from16 v17, v2

    .line 356
    .line 357
    move-object v10, v6

    .line 358
    move-object v11, v10

    .line 359
    move-object v12, v11

    .line 360
    :goto_7
    if-eqz v6, :cond_12

    .line 361
    .line 362
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    if-eqz v0, :cond_12

    .line 367
    .line 368
    check-cast v0, Ljava/util/Collection;

    .line 369
    .line 370
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    const/4 v2, 0x1

    .line 375
    xor-int/2addr v0, v2

    .line 376
    if-ne v0, v2, :cond_12

    .line 377
    .line 378
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setSong(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 379
    .line 380
    .line 381
    :cond_12
    if-eqz v10, :cond_13

    .line 382
    .line 383
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-eqz v0, :cond_13

    .line 388
    .line 389
    check-cast v0, Ljava/util/Collection;

    .line 390
    .line 391
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    const/4 v2, 0x1

    .line 396
    xor-int/2addr v0, v2

    .line 397
    if-ne v0, v2, :cond_13

    .line 398
    .line 399
    invoke-virtual {v1, v10}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setMusic_video(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 400
    .line 401
    .line 402
    :cond_13
    if-eqz v11, :cond_14

    .line 403
    .line 404
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-eqz v0, :cond_14

    .line 409
    .line 410
    check-cast v0, Ljava/util/Collection;

    .line 411
    .line 412
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    const/4 v2, 0x1

    .line 417
    xor-int/2addr v0, v2

    .line 418
    if-ne v0, v2, :cond_14

    .line 419
    .line 420
    invoke-virtual {v1, v11}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setEpisode(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 421
    .line 422
    .line 423
    :cond_14
    if-eqz v12, :cond_15

    .line 424
    .line 425
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    if-eqz v0, :cond_15

    .line 430
    .line 431
    check-cast v0, Ljava/util/Collection;

    .line 432
    .line 433
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    const/4 v2, 0x1

    .line 438
    xor-int/2addr v0, v2

    .line 439
    if-ne v0, v2, :cond_15

    .line 440
    .line 441
    invoke-virtual {v1, v12}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setTv_movies(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 442
    .line 443
    .line 444
    :cond_15
    :goto_8
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 445
    .line 446
    .line 447
    goto :goto_9

    .line 448
    :cond_16
    move/from16 v17, v2

    .line 449
    .line 450
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    :goto_9
    add-int/lit8 v4, v4, 0x1

    .line 454
    .line 455
    move-object/from16 v0, p1

    .line 456
    .line 457
    move/from16 v2, v17

    .line 458
    .line 459
    const/4 v3, 0x0

    .line 460
    goto/16 :goto_1

    .line 461
    .line 462
    :cond_17
    return-object v1

    .line 463
    :pswitch_data_0
    .packed-switch 0x1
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
