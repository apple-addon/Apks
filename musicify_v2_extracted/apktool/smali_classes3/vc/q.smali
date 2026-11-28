.class public final Lvc/q;
.super Lmc/h;
.source "MusicApp"


# static fields
.field public static final c:Lvc/q;

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lvc/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lvc/q;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvc/q;->c:Lvc/q;

    .line 7
    .line 8
    const-string v0, "recommendations-widget-recommendation"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lvc/q;->d:LO2/e$a;

    .line 15
    .line 16
    const-string v1, "recommendations-widget-recommendation-id"

    .line 17
    .line 18
    invoke-static {v1}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sput-object v1, Lvc/q;->e:LO2/e$a;

    .line 23
    .line 24
    sput-object v0, Lvc/q;->f:LO2/e$a;

    .line 25
    .line 26
    sput-object v1, Lvc/q;->g:LO2/e$a;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getEntries()Lhi/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    move-object v3, v2

    .line 52
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 53
    .line 54
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->RECENTLY_PLAYED:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 55
    .line 56
    if-eq v3, v4, :cond_0

    .line 57
    .line 58
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->APPWIDGET_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 59
    .line 60
    if-eq v3, v4, :cond_0

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    sput-object v1, Lvc/q;->h:Ljava/util/ArrayList;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmc/h;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static j(Lcom/apple/android/music/mediaapi/models/Recommendation;)Ljava/util/ArrayList;
    .locals 17

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    const-string v3, "contents"

    .line 9
    .line 10
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    new-instance v3, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    array-length v4, v1

    .line 30
    const/4 v5, 0x0

    .line 31
    :goto_0
    if-ge v5, v4, :cond_3

    .line 32
    .line 33
    aget-object v6, v1, v5

    .line 34
    .line 35
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/Album;

    .line 36
    .line 37
    if-nez v7, :cond_0

    .line 38
    .line 39
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 40
    .line 41
    if-nez v7, :cond_0

    .line 42
    .line 43
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 44
    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    :cond_0
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/2addr v5, v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v3, 0x0

    .line 53
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCanonicalKind()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    const/4 v1, 0x0

    .line 65
    :goto_1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getEntries()Lhi/a;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_6

    .line 78
    .line 79
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    move-object v6, v5

    .line 84
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 85
    .line 86
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_5

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_6
    const/4 v5, 0x0

    .line 98
    :goto_2
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 99
    .line 100
    if-nez v5, :cond_7

    .line 101
    .line 102
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->TOP_PICKS:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 103
    .line 104
    :cond_7
    if-eqz v3, :cond_1e

    .line 105
    .line 106
    new-instance v1, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    :cond_8
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_1d

    .line 120
    .line 121
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    move-object v10, v4

    .line 126
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    if-nez v7, :cond_9

    .line 133
    .line 134
    const/4 v6, 0x0

    .line 135
    const/16 v16, 0x0

    .line 136
    .line 137
    goto/16 :goto_d

    .line 138
    .line 139
    :cond_9
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    if-eqz v4, :cond_b

    .line 144
    .line 145
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-nez v6, :cond_a

    .line 150
    .line 151
    move-object v8, v4

    .line 152
    goto :goto_4

    .line 153
    :cond_a
    const/4 v8, 0x0

    .line 154
    :goto_4
    if-nez v8, :cond_c

    .line 155
    .line 156
    :cond_b
    const/16 v16, 0x0

    .line 157
    .line 158
    goto/16 :goto_c

    .line 159
    .line 160
    :cond_c
    sget-object v4, Lvc/q;->c:Lvc/q;

    .line 161
    .line 162
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 166
    .line 167
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    instance-of v6, v10, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 172
    .line 173
    if-eqz v6, :cond_d

    .line 174
    .line 175
    const/4 v13, 0x0

    .line 176
    goto :goto_8

    .line 177
    :cond_d
    instance-of v6, v10, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 178
    .line 179
    if-eqz v6, :cond_11

    .line 180
    .line 181
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    if-eqz v6, :cond_e

    .line 186
    .line 187
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLastModifiedDate()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    if-eqz v6, :cond_e

    .line 192
    .line 193
    sget v9, Lcom/apple/android/music/utils/J;->b:I

    .line 194
    .line 195
    invoke-static {v6}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-static {v6}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_e
    const/4 v6, 0x0

    .line 208
    :goto_5
    invoke-static {v4, v6}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    if-eqz v4, :cond_10

    .line 213
    .line 214
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-eqz v6, :cond_f

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_f
    :goto_6
    move-object v13, v4

    .line 222
    goto :goto_8

    .line 223
    :cond_10
    :goto_7
    move-object v4, v10

    .line 224
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Playlist;->getSubtitle()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    goto :goto_6

    .line 231
    :cond_11
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    goto :goto_6

    .line 236
    :goto_8
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->NEW_RELEASES:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 237
    .line 238
    if-ne v5, v4, :cond_1c

    .line 239
    .line 240
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    if-eqz v6, :cond_1b

    .line 249
    .line 250
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    if-eqz v6, :cond_1b

    .line 255
    .line 256
    new-instance v9, Ljava/util/Date;

    .line 257
    .line 258
    invoke-direct {v9}, Ljava/util/Date;-><init>()V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v9}, Ljava/util/Date;->getTime()J

    .line 262
    .line 263
    .line 264
    move-result-wide v11

    .line 265
    invoke-virtual {v6}, Ljava/util/Date;->getTime()J

    .line 266
    .line 267
    .line 268
    move-result-wide v14

    .line 269
    sub-long/2addr v11, v14

    .line 270
    const/16 v6, 0x3e8

    .line 271
    .line 272
    int-to-long v14, v6

    .line 273
    div-long/2addr v11, v14

    .line 274
    long-to-double v11, v11

    .line 275
    const-wide/16 v14, 0x0

    .line 276
    .line 277
    cmpg-double v6, v11, v14

    .line 278
    .line 279
    if-gez v6, :cond_12

    .line 280
    .line 281
    move-wide v11, v14

    .line 282
    :cond_12
    const-wide v14, 0x40f5180000000000L    # 86400.0

    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    cmpg-double v6, v11, v14

    .line 288
    .line 289
    if-gez v6, :cond_14

    .line 290
    .line 291
    const-wide v14, 0x40ac200000000000L    # 3600.0

    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    div-double/2addr v11, v14

    .line 297
    invoke-static {v11, v12}, Ljava/lang/Math;->floor(D)D

    .line 298
    .line 299
    .line 300
    move-result-wide v11

    .line 301
    double-to-int v6, v11

    .line 302
    if-ge v6, v0, :cond_13

    .line 303
    .line 304
    move v6, v0

    .line 305
    :cond_13
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v9

    .line 317
    const v11, 0x7f120006

    .line 318
    .line 319
    .line 320
    invoke-virtual {v4, v11, v6, v9}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    move-object v14, v4

    .line 325
    const/16 v16, 0x0

    .line 326
    .line 327
    goto/16 :goto_b

    .line 328
    .line 329
    :cond_14
    div-double v14, v11, v14

    .line 330
    .line 331
    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    .line 332
    .line 333
    .line 334
    move-result-wide v14

    .line 335
    double-to-int v6, v14

    .line 336
    const-wide v14, 0x4122750000000000L    # 604800.0

    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    cmpg-double v9, v11, v14

    .line 342
    .line 343
    const/16 v16, 0x0

    .line 344
    .line 345
    const/4 v2, 0x2

    .line 346
    if-gez v9, :cond_17

    .line 347
    .line 348
    if-eq v6, v0, :cond_16

    .line 349
    .line 350
    if-eq v6, v2, :cond_15

    .line 351
    .line 352
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    const v9, 0x7f120005

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2, v9, v6, v4}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    :goto_9
    move-object v14, v4

    .line 372
    goto/16 :goto_b

    .line 373
    .line 374
    :cond_15
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    const v4, 0x7f1401fe

    .line 379
    .line 380
    .line 381
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    goto :goto_9

    .line 386
    :cond_16
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    const v4, 0x7f1401fd

    .line 391
    .line 392
    .line 393
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    goto :goto_9

    .line 398
    :cond_17
    div-double v14, v11, v14

    .line 399
    .line 400
    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    .line 401
    .line 402
    .line 403
    move-result-wide v14

    .line 404
    double-to-int v6, v14

    .line 405
    const-wide v14, 0x414409fffbc80000L    # 2626559.9670410156

    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    cmpg-double v9, v11, v14

    .line 411
    .line 412
    if-gez v9, :cond_1a

    .line 413
    .line 414
    if-eq v6, v0, :cond_19

    .line 415
    .line 416
    if-eq v6, v2, :cond_18

    .line 417
    .line 418
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    const v9, 0x7f120007

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2, v9, v6, v4}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    goto :goto_9

    .line 438
    :cond_18
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    const v4, 0x7f140203

    .line 443
    .line 444
    .line 445
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    goto :goto_9

    .line 450
    :cond_19
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    const v4, 0x7f140202

    .line 455
    .line 456
    .line 457
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v4

    .line 461
    goto :goto_9

    .line 462
    :cond_1a
    :goto_a
    move-object/from16 v14, v16

    .line 463
    .line 464
    goto :goto_b

    .line 465
    :cond_1b
    const/16 v16, 0x0

    .line 466
    .line 467
    goto :goto_a

    .line 468
    :cond_1c
    const/16 v16, 0x0

    .line 469
    .line 470
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    if-eqz v2, :cond_1a

    .line 475
    .line 476
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getReason()Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    if-eqz v2, :cond_1a

    .line 481
    .line 482
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Reason;->getStringForDisplay()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    goto :goto_9

    .line 487
    :goto_b
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v9

    .line 491
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 492
    .line 493
    .line 494
    move-result v12

    .line 495
    new-instance v6, Lmc/I;

    .line 496
    .line 497
    const/4 v11, 0x0

    .line 498
    const/4 v15, 0x0

    .line 499
    invoke-direct/range {v6 .. v15}, Lmc/I;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    goto :goto_d

    .line 503
    :goto_c
    move-object/from16 v6, v16

    .line 504
    .line 505
    :goto_d
    if-eqz v6, :cond_8

    .line 506
    .line 507
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    goto/16 :goto_3

    .line 511
    .line 512
    :cond_1d
    return-object v1

    .line 513
    :cond_1e
    const/16 v16, 0x0

    .line 514
    .line 515
    return-object v16
.end method


# virtual methods
.method public final c()LO2/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lvc/q;->f:LO2/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LO2/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lvc/q;->g:LO2/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LZ2/f0;
    .locals 0

    .line 1
    sget-object p0, Lvc/g;->c:Lvc/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(Ljava/lang/String;Lmc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lvc/q;->k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final h(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lja/h1;->c()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lja/h1;->c:LO2/e$a;

    .line 6
    .line 7
    iget-object v0, v0, LO2/e$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, p1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getEntries()Lhi/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p0, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 52
    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-nez p0, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    return-object p0

    .line 63
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->TOP_PICKS:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, Lvc/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lvc/m;

    .line 7
    .line 8
    iget v1, v0, Lvc/m;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lvc/m;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lvc/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lvc/m;-><init>(Lvc/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lvc/m;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lvc/m;->f:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lvc/m;->a:Ljava/io/Serializable;

    .line 41
    .line 42
    check-cast p1, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, Lvc/m;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 58
    .line 59
    iget-object v1, v0, Lvc/m;->b:Lkotlin/jvm/internal/F;

    .line 60
    .line 61
    iget-object v4, v0, Lvc/m;->a:Ljava/io/Serializable;

    .line 62
    .line 63
    check-cast v4, Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    if-nez p1, :cond_4

    .line 73
    .line 74
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->TOP_PICKS:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :cond_4
    new-instance p0, Lkotlin/jvm/internal/F;

    .line 81
    .line 82
    invoke-direct {p0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 86
    .line 87
    const-string v5, "listen-now"

    .line 88
    .line 89
    invoke-direct {v1, v3, v5, v4, v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 90
    .line 91
    .line 92
    new-instance v5, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 93
    .line 94
    invoke-direct {v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    new-instance v5, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-direct {v5, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v5}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v5, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 115
    .line 116
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    iput-object p1, v0, Lvc/m;->a:Ljava/io/Serializable;

    .line 121
    .line 122
    iput-object p0, v0, Lvc/m;->b:Lkotlin/jvm/internal/F;

    .line 123
    .line 124
    iput-object v1, v0, Lvc/m;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 125
    .line 126
    iput v4, v0, Lvc/m;->f:I

    .line 127
    .line 128
    invoke-virtual {v5, v0}, Lcom/apple/android/music/listennow/RecommendationHelper;->b(Lgi/c;)Ljava/io/Serializable;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-ne v4, p2, :cond_5

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    move-object v6, v1

    .line 136
    move-object v1, p0

    .line 137
    move-object p0, v4

    .line 138
    move-object v4, p1

    .line 139
    move-object p1, v6

    .line 140
    :goto_1
    check-cast p0, Ljava/util/Map;

    .line 141
    .line 142
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-interface {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    new-instance p1, Lvc/n;

    .line 161
    .line 162
    invoke-direct {p1, v4, v1}, Lvc/n;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/F;)V

    .line 163
    .line 164
    .line 165
    iput-object v1, v0, Lvc/m;->a:Ljava/io/Serializable;

    .line 166
    .line 167
    iput-object v3, v0, Lvc/m;->b:Lkotlin/jvm/internal/F;

    .line 168
    .line 169
    iput-object v3, v0, Lvc/m;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 170
    .line 171
    iput v2, v0, Lvc/m;->f:I

    .line 172
    .line 173
    invoke-interface {p0, p1, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-ne p0, p2, :cond_6

    .line 178
    .line 179
    :goto_2
    return-object p2

    .line 180
    :cond_6
    move-object p1, v1

    .line 181
    :goto_3
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 182
    .line 183
    return-object p0
.end method

.method public final l(Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, Lvc/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lvc/o;

    .line 7
    .line 8
    iget v1, v0, Lvc/o;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lvc/o;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lvc/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lvc/o;-><init>(Lvc/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lvc/o;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lvc/o;->f:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lvc/o;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, Lvc/o;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 58
    .line 59
    iget-object v1, v0, Lvc/o;->b:Lkotlin/jvm/internal/F;

    .line 60
    .line 61
    iget-object v4, v0, Lvc/o;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v4, Ljava/util/List;

    .line 64
    .line 65
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 74
    .line 75
    const-string v5, "listen-now"

    .line 76
    .line 77
    invoke-direct {v1, v3, v5, v4, v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 81
    .line 82
    invoke-direct {v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    new-instance v5, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-direct {v5, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v5}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    sget-object v5, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 103
    .line 104
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    iput-object p1, v0, Lvc/o;->a:Ljava/lang/Object;

    .line 109
    .line 110
    iput-object p0, v0, Lvc/o;->b:Lkotlin/jvm/internal/F;

    .line 111
    .line 112
    iput-object v1, v0, Lvc/o;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 113
    .line 114
    iput v4, v0, Lvc/o;->f:I

    .line 115
    .line 116
    invoke-virtual {v5, v0}, Lcom/apple/android/music/listennow/RecommendationHelper;->b(Lgi/c;)Ljava/io/Serializable;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    if-ne v4, p2, :cond_4

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    move-object v6, v1

    .line 124
    move-object v1, p0

    .line 125
    move-object p0, v4

    .line 126
    move-object v4, p1

    .line 127
    move-object p1, v6

    .line 128
    :goto_1
    check-cast p0, Ljava/util/Map;

    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-interface {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    new-instance p1, Lvc/p;

    .line 149
    .line 150
    invoke-direct {p1, v4, v1}, Lvc/p;-><init>(Ljava/util/List;Lkotlin/jvm/internal/F;)V

    .line 151
    .line 152
    .line 153
    iput-object v1, v0, Lvc/o;->a:Ljava/lang/Object;

    .line 154
    .line 155
    iput-object v3, v0, Lvc/o;->b:Lkotlin/jvm/internal/F;

    .line 156
    .line 157
    iput-object v3, v0, Lvc/o;->c:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 158
    .line 159
    iput v2, v0, Lvc/o;->f:I

    .line 160
    .line 161
    invoke-interface {p0, p1, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    if-ne p0, p2, :cond_5

    .line 166
    .line 167
    :goto_2
    return-object p2

    .line 168
    :cond_5
    move-object p1, v1

    .line 169
    :goto_3
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast p0, Ljava/util/List;

    .line 172
    .line 173
    if-eqz p0, :cond_7

    .line 174
    .line 175
    check-cast p0, Ljava/lang/Iterable;

    .line 176
    .line 177
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    :cond_6
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    if-eqz p2, :cond_7

    .line 186
    .line 187
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    check-cast p2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 192
    .line 193
    sget-object v0, Lvc/q;->c:Lvc/q;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    if-eqz p2, :cond_6

    .line 203
    .line 204
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCanonicalKind()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_7
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 209
    .line 210
    return-object p0
.end method
