.class public final LI9/i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$fetchContainerMediaResponse$1"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x438,
        0x45e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final synthetic c:LI9/d;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/i;->c:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/i;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, LI9/i;

    .line 2
    .line 3
    iget-object v0, p0, LI9/i;->c:LI9/d;

    .line 4
    .line 5
    iget-object p0, p0, LI9/i;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LI9/i;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LI9/i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI9/i;->b:I

    .line 4
    .line 5
    iget-object v4, p0, LI9/i;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    const/4 v9, 0x2

    .line 8
    iget-object v3, p0, LI9/i;->c:LI9/d;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v10, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    if-eq v1, v5, :cond_1

    .line 16
    .line 17
    if-ne v1, v9, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_9

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget v1, p0, LI9/i;->a:I

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_3

    .line 38
    .line 39
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v3, LI9/d;->g:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eq p1, v5, :cond_10

    .line 49
    .line 50
    if-eq p1, v9, :cond_10

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    if-eq p1, v1, :cond_3

    .line 54
    .line 55
    const/4 v1, 0x4

    .line 56
    if-eq p1, v1, :cond_3

    .line 57
    .line 58
    const/4 v1, 0x5

    .line 59
    if-eq p1, v1, :cond_3

    .line 60
    .line 61
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    new-instance p1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v0, "Content Type not supported "

    .line 68
    .line 69
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p0, " "

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iget-object p1, v3, LI9/d;->g:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    invoke-static {p0}, LNj/K;->c(I)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_9

    .line 94
    .line 95
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-wide/16 v6, 0x0

    .line 100
    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v11

    .line 107
    goto :goto_0

    .line 108
    :cond_4
    move-wide v11, v6

    .line 109
    :goto_0
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    const-string v1, "0"

    .line 114
    .line 115
    invoke-static {p1, v1, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_5

    .line 120
    .line 121
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    move p1, v5

    .line 128
    goto :goto_1

    .line 129
    :cond_5
    move p1, v2

    .line 130
    :goto_1
    cmp-long v1, v11, v6

    .line 131
    .line 132
    if-lez v1, :cond_6

    .line 133
    .line 134
    if-eqz p1, :cond_6

    .line 135
    .line 136
    move v1, v5

    .line 137
    goto :goto_2

    .line 138
    :cond_6
    move v1, v2

    .line 139
    :goto_2
    instance-of v6, v4, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 140
    .line 141
    if-eqz v6, :cond_8

    .line 142
    .line 143
    move-object v6, v4

    .line 144
    check-cast v6, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 145
    .line 146
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    if-eqz p1, :cond_8

    .line 150
    .line 151
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->getPlaylistItems()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    array-length p1, p1

    .line 156
    if-nez p1, :cond_8

    .line 157
    .line 158
    iput v1, p0, LI9/i;->a:I

    .line 159
    .line 160
    iput v5, p0, LI9/i;->b:I

    .line 161
    .line 162
    invoke-static {v3, v4, p0}, LI9/d;->L(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_7

    .line 167
    .line 168
    goto/16 :goto_8

    .line 169
    .line 170
    :cond_7
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_8

    .line 177
    .line 178
    move v1, v2

    .line 179
    :cond_8
    if-eqz v1, :cond_9

    .line 180
    .line 181
    new-instance p1, Ljava/lang/Integer;

    .line 182
    .line 183
    invoke-direct {p1, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 184
    .line 185
    .line 186
    filled-new-array {p1}, [Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-static {p1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    goto :goto_4

    .line 195
    :cond_9
    new-instance p1, Ljava/lang/Integer;

    .line 196
    .line 197
    invoke-direct {p1, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 198
    .line 199
    .line 200
    new-instance v6, Ljava/lang/Integer;

    .line 201
    .line 202
    invoke-direct {v6, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 203
    .line 204
    .line 205
    filled-new-array {p1, v6}, [Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-static {p1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    :goto_4
    new-instance v6, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 214
    .line 215
    invoke-direct {v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    invoke-virtual {v6, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    new-instance v6, Ljava/lang/Integer;

    .line 227
    .line 228
    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 229
    .line 230
    .line 231
    new-instance v7, Ljava/lang/Integer;

    .line 232
    .line 233
    invoke-direct {v7, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 234
    .line 235
    .line 236
    filled-new-array {v6, v7}, [Ljava/lang/Integer;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    invoke-static {v6}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    invoke-virtual {p1, v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    move v2, v5

    .line 251
    :cond_a
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    instance-of v1, v4, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 256
    .line 257
    if-eqz v1, :cond_f

    .line 258
    .line 259
    move-object v1, v4

    .line 260
    check-cast v1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 261
    .line 262
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    instance-of v6, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 267
    .line 268
    if-eqz v6, :cond_b

    .line 269
    .line 270
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_b
    move-object v2, v10

    .line 274
    :goto_5
    if-eqz v2, :cond_c

    .line 275
    .line 276
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->isStrictLibraryInstance()Z

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    goto :goto_6

    .line 285
    :cond_c
    move-object v6, v10

    .line 286
    :goto_6
    iget-object v7, v3, LI9/d;->g:Ljava/lang/String;

    .line 287
    .line 288
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 289
    .line 290
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    if-eqz v6, :cond_d

    .line 295
    .line 296
    new-instance v1, LN6/f$a;

    .line 297
    .line 298
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 299
    .line 300
    .line 301
    sget-object v2, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 302
    .line 303
    invoke-virtual {v1, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 304
    .line 305
    .line 306
    sget-object v2, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 307
    .line 308
    invoke-virtual {v1, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 309
    .line 310
    .line 311
    iput-boolean v5, v1, LN6/h$a;->f:Z

    .line 312
    .line 313
    new-instance v2, LN6/f;

    .line 314
    .line 315
    invoke-direct {v2, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 319
    .line 320
    .line 321
    goto :goto_7

    .line 322
    :cond_d
    const-string v6, "albums"

    .line 323
    .line 324
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    if-eqz v2, :cond_e

    .line 328
    .line 329
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getStoreId()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v10

    .line 333
    :cond_e
    invoke-virtual {v1, v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    new-instance v1, Ljava/lang/Integer;

    .line 337
    .line 338
    invoke-direct {v1, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 339
    .line 340
    .line 341
    new-instance v2, Ljava/lang/Integer;

    .line 342
    .line 343
    invoke-direct {v2, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 344
    .line 345
    .line 346
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 355
    .line 356
    .line 357
    :cond_f
    :goto_7
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    if-eqz v1, :cond_11

    .line 362
    .line 363
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 364
    .line 365
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    new-instance v1, LI9/i$a;

    .line 378
    .line 379
    invoke-direct {v1, v3}, LI9/i$a;-><init>(LI9/d;)V

    .line 380
    .line 381
    .line 382
    iput v9, p0, LI9/i;->b:I

    .line 383
    .line 384
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    if-ne p0, v0, :cond_11

    .line 389
    .line 390
    :goto_8
    return-object v0

    .line 391
    :cond_10
    invoke-static {v3}, LI9/d;->Q(LI9/d;)V

    .line 392
    .line 393
    .line 394
    iget-object p0, v3, LI9/d;->j:LNj/j0;

    .line 395
    .line 396
    new-instance v2, LI9/v;

    .line 397
    .line 398
    const/4 v6, 0x1

    .line 399
    const/4 v7, -0x1

    .line 400
    const/4 v5, 0x0

    .line 401
    const/4 v8, 0x0

    .line 402
    invoke-direct/range {v2 .. v8}, LI9/v;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZILkotlin/coroutines/Continuation;)V

    .line 403
    .line 404
    .line 405
    iget-object p1, v3, LI9/d;->o:LUj/d;

    .line 406
    .line 407
    invoke-static {p1, p0, v10, v2, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 408
    .line 409
    .line 410
    :cond_11
    :goto_9
    iget-object p0, v3, LI9/d;->g:Ljava/lang/String;

    .line 411
    .line 412
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 413
    .line 414
    return-object p0
.end method
