.class public final Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;-><init>(Ljava/lang/String;Lgb/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/songcredits2/viewmodel/a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$2$1"
    f = "SongCreditsViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->b:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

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
    new-instance v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->b:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;-><init>(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v3, v2

    .line 29
    :goto_0
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    array-length v4, v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    :goto_1
    move-object v6, v2

    .line 42
    goto/16 :goto_1c

    .line 43
    .line 44
    :cond_2
    :goto_2
    if-nez v3, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-static {v1}, LF3/m;->c(I)J

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    new-instance v1, LV0/y;

    .line 66
    .line 67
    invoke-direct {v1, v4, v5}, LV0/y;-><init>(J)V

    .line 68
    .line 69
    .line 70
    move-object v7, v1

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    move-object v7, v2

    .line 73
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    move-object v10, v1

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    move-object v10, v2

    .line 94
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_6

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    move-object v11, v1

    .line 105
    goto :goto_5

    .line 106
    :cond_6
    move-object v11, v2

    .line 107
    :goto_5
    new-instance v5, Lib/d;

    .line 108
    .line 109
    invoke-direct/range {v5 .. v11}, Lib/d;-><init>(Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-eqz v1, :cond_7

    .line 117
    .line 118
    const-string v4, "credits"

    .line 119
    .line 120
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 125
    .line 126
    if-eqz v1, :cond_7

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-eqz v1, :cond_7

    .line 133
    .line 134
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto :goto_6

    .line 139
    :cond_7
    move-object v1, v2

    .line 140
    :goto_6
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    if-eqz v4, :cond_8

    .line 145
    .line 146
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasLyrics()Ljava/lang/Boolean;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    if-eqz v4, :cond_8

    .line 151
    .line 152
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    goto :goto_7

    .line 157
    :cond_8
    const/4 v4, 0x0

    .line 158
    :goto_7
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    if-eqz v7, :cond_9

    .line 163
    .line 164
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    goto :goto_8

    .line 169
    :cond_9
    move-object v7, v2

    .line 170
    :goto_8
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    if-eqz v8, :cond_a

    .line 175
    .line 176
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAiTraits()[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    goto :goto_9

    .line 181
    :cond_a
    move-object v8, v2

    .line 182
    :goto_9
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v12

    .line 186
    if-nez v12, :cond_b

    .line 187
    .line 188
    new-instance v0, Lcom/apple/android/music/songcredits2/viewmodel/a$a;

    .line 189
    .line 190
    invoke-direct {v0, v2}, Lcom/apple/android/music/songcredits2/viewmodel/a$a;-><init>(Ljava/util/List;)V

    .line 191
    .line 192
    .line 193
    return-object v0

    .line 194
    :cond_b
    iget-object v0, v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$d;->b:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 195
    .line 196
    invoke-static {v0, v3}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->access$setSongCredits$p(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 197
    .line 198
    .line 199
    new-instance v0, Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 202
    .line 203
    .line 204
    if-eqz v1, :cond_16

    .line 205
    .line 206
    check-cast v1, Ljava/lang/Iterable;

    .line 207
    .line 208
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    if-eqz v3, :cond_16

    .line 217
    .line 218
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 223
    .line 224
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    if-eqz v9, :cond_c

    .line 229
    .line 230
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitleInTitleCase()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    if-nez v9, :cond_e

    .line 235
    .line 236
    :cond_c
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    if-eqz v9, :cond_d

    .line 241
    .line 242
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 243
    .line 244
    .line 245
    move-result-object v9

    .line 246
    if-eqz v9, :cond_d

    .line 247
    .line 248
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v9

    .line 252
    goto :goto_b

    .line 253
    :cond_d
    move-object v9, v2

    .line 254
    :cond_e
    :goto_b
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    if-eqz v3, :cond_f

    .line 259
    .line 260
    const-string v10, "credit-artists"

    .line 261
    .line 262
    invoke-interface {v3, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 267
    .line 268
    if-eqz v3, :cond_f

    .line 269
    .line 270
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    if-eqz v3, :cond_f

    .line 275
    .line 276
    invoke-static {v3}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    goto :goto_c

    .line 281
    :cond_f
    move-object v3, v2

    .line 282
    :goto_c
    if-eqz v3, :cond_15

    .line 283
    .line 284
    check-cast v3, Ljava/lang/Iterable;

    .line 285
    .line 286
    new-instance v10, Ljava/util/ArrayList;

    .line 287
    .line 288
    const/16 v11, 0xa

    .line 289
    .line 290
    invoke-static {v3, v11}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 291
    .line 292
    .line 293
    move-result v11

    .line 294
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    if-eqz v11, :cond_14

    .line 306
    .line 307
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 312
    .line 313
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 314
    .line 315
    .line 316
    move-result-object v13

    .line 317
    if-eqz v13, :cond_10

    .line 318
    .line 319
    const-string v14, "artists"

    .line 320
    .line 321
    invoke-interface {v13, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v13

    .line 325
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 326
    .line 327
    if-eqz v13, :cond_10

    .line 328
    .line 329
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 330
    .line 331
    .line 332
    move-result-object v13

    .line 333
    if-eqz v13, :cond_10

    .line 334
    .line 335
    invoke-static {v13}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v13

    .line 339
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 340
    .line 341
    :goto_e
    move-object v14, v10

    .line 342
    goto :goto_f

    .line 343
    :cond_10
    move-object v13, v2

    .line 344
    goto :goto_e

    .line 345
    :goto_f
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v10

    .line 349
    move-object v15, v13

    .line 350
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v13

    .line 354
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v16

    .line 358
    if-eqz v16, :cond_11

    .line 359
    .line 360
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 361
    .line 362
    .line 363
    move-result v16

    .line 364
    move-object/from16 v17, v7

    .line 365
    .line 366
    invoke-static/range {v16 .. v16}, LF3/m;->c(I)J

    .line 367
    .line 368
    .line 369
    move-result-wide v6

    .line 370
    new-instance v2, LV0/y;

    .line 371
    .line 372
    invoke-direct {v2, v6, v7}, LV0/y;-><init>(J)V

    .line 373
    .line 374
    .line 375
    move-object v6, v14

    .line 376
    move-object v14, v2

    .line 377
    move-object v2, v6

    .line 378
    :goto_10
    move-object v6, v15

    .line 379
    goto :goto_11

    .line 380
    :cond_11
    move-object/from16 v17, v7

    .line 381
    .line 382
    move-object v2, v14

    .line 383
    const/4 v14, 0x0

    .line 384
    goto :goto_10

    .line 385
    :goto_11
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v15

    .line 389
    instance-of v7, v11, Lcom/apple/android/music/mediaapi/models/CreditArtist;

    .line 390
    .line 391
    if-eqz v7, :cond_12

    .line 392
    .line 393
    move-object v7, v11

    .line 394
    check-cast v7, Lcom/apple/android/music/mediaapi/models/CreditArtist;

    .line 395
    .line 396
    goto :goto_12

    .line 397
    :cond_12
    const/4 v7, 0x0

    .line 398
    :goto_12
    if-eqz v7, :cond_13

    .line 399
    .line 400
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/CreditArtist;->getRoleNames()[Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v18

    .line 404
    if-eqz v18, :cond_13

    .line 405
    .line 406
    const/16 v21, 0x0

    .line 407
    .line 408
    const/16 v22, 0x0

    .line 409
    .line 410
    const-string v19, ", "

    .line 411
    .line 412
    const/16 v20, 0x0

    .line 413
    .line 414
    const/16 v23, 0x3e

    .line 415
    .line 416
    invoke-static/range {v18 .. v23}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    move-object/from16 v16, v7

    .line 421
    .line 422
    :goto_13
    move-object v7, v9

    .line 423
    goto :goto_14

    .line 424
    :cond_13
    const/16 v16, 0x0

    .line 425
    .line 426
    goto :goto_13

    .line 427
    :goto_14
    new-instance v9, Lib/b$c;

    .line 428
    .line 429
    move-object v11, v6

    .line 430
    invoke-direct/range {v9 .. v16}, Lib/b$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-object v10, v2

    .line 437
    move-object v9, v7

    .line 438
    move-object/from16 v7, v17

    .line 439
    .line 440
    const/4 v2, 0x0

    .line 441
    goto/16 :goto_d

    .line 442
    .line 443
    :cond_14
    move-object v2, v10

    .line 444
    :goto_15
    move-object/from16 v17, v7

    .line 445
    .line 446
    move-object v7, v9

    .line 447
    goto :goto_16

    .line 448
    :cond_15
    const/4 v10, 0x0

    .line 449
    goto :goto_15

    .line 450
    :goto_16
    new-instance v2, Lib/c;

    .line 451
    .line 452
    const/4 v3, 0x0

    .line 453
    invoke-direct {v2, v7, v10, v3}, Lib/c;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-object/from16 v7, v17

    .line 460
    .line 461
    const/4 v2, 0x0

    .line 462
    goto/16 :goto_a

    .line 463
    .line 464
    :cond_16
    move-object/from16 v17, v7

    .line 465
    .line 466
    if-eqz v17, :cond_1b

    .line 467
    .line 468
    new-instance v1, Lib/c;

    .line 469
    .line 470
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 471
    .line 472
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    const v3, 0x7f14021a

    .line 477
    .line 478
    .line 479
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    new-instance v3, Ljava/util/ArrayList;

    .line 484
    .line 485
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 486
    .line 487
    .line 488
    sget-object v6, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 489
    .line 490
    move-object/from16 v7, v17

    .line 491
    .line 492
    invoke-static {v7, v6}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 493
    .line 494
    .line 495
    move-result v6

    .line 496
    const v9, 0x7f08083f

    .line 497
    .line 498
    .line 499
    if-eqz v6, :cond_17

    .line 500
    .line 501
    new-instance v6, Lib/b$b;

    .line 502
    .line 503
    const v10, 0x7f1407e8

    .line 504
    .line 505
    .line 506
    const v11, 0x7f14082e

    .line 507
    .line 508
    .line 509
    invoke-direct {v6, v9, v10, v11}, Lib/b$b;-><init>(III)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    goto :goto_17

    .line 516
    :cond_17
    sget-object v6, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 517
    .line 518
    invoke-static {v7, v6}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 519
    .line 520
    .line 521
    move-result v6

    .line 522
    if-eqz v6, :cond_18

    .line 523
    .line 524
    new-instance v6, Lib/b$b;

    .line 525
    .line 526
    const v10, 0x7f1407e9

    .line 527
    .line 528
    .line 529
    const v11, 0x7f140830

    .line 530
    .line 531
    .line 532
    invoke-direct {v6, v9, v10, v11}, Lib/b$b;-><init>(III)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    :cond_18
    :goto_17
    sget-object v6, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 539
    .line 540
    invoke-static {v7, v6}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 541
    .line 542
    .line 543
    move-result v6

    .line 544
    const v9, 0x7f08083e

    .line 545
    .line 546
    .line 547
    if-eqz v6, :cond_1a

    .line 548
    .line 549
    new-instance v6, Lib/b$b;

    .line 550
    .line 551
    const v7, 0x7f14082a

    .line 552
    .line 553
    .line 554
    const v10, 0x7f140829

    .line 555
    .line 556
    .line 557
    invoke-direct {v6, v9, v7, v10}, Lib/b$b;-><init>(III)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 561
    .line 562
    .line 563
    :cond_19
    :goto_18
    const/4 v6, 0x0

    .line 564
    goto :goto_19

    .line 565
    :cond_1a
    sget-object v6, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 566
    .line 567
    invoke-static {v7, v6}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 568
    .line 569
    .line 570
    move-result v6

    .line 571
    if-eqz v6, :cond_19

    .line 572
    .line 573
    new-instance v6, Lib/b$b;

    .line 574
    .line 575
    const v7, 0x7f14082c

    .line 576
    .line 577
    .line 578
    const v10, 0x7f14082b

    .line 579
    .line 580
    .line 581
    invoke-direct {v6, v9, v7, v10}, Lib/b$b;-><init>(III)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    goto :goto_18

    .line 588
    :goto_19
    invoke-direct {v1, v2, v3, v6}, Lib/c;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    :cond_1b
    if-eqz v8, :cond_1e

    .line 595
    .line 596
    array-length v1, v8

    .line 597
    if-nez v1, :cond_1c

    .line 598
    .line 599
    goto :goto_1b

    .line 600
    :cond_1c
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 601
    .line 602
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    const v2, 0x7f140189

    .line 607
    .line 608
    .line 609
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v1

    .line 613
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    const v3, 0x7f140188

    .line 618
    .line 619
    .line 620
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    new-instance v3, Ljava/util/ArrayList;

    .line 625
    .line 626
    array-length v6, v8

    .line 627
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 628
    .line 629
    .line 630
    array-length v6, v8

    .line 631
    const/4 v7, 0x0

    .line 632
    :goto_1a
    if-ge v7, v6, :cond_1d

    .line 633
    .line 634
    aget-object v9, v8, v7

    .line 635
    .line 636
    new-instance v10, Lib/b$a;

    .line 637
    .line 638
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/AiTrait;->getKind()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v11

    .line 642
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/AiTrait;->getName()Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v13

    .line 646
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/AiTrait;->getDescription()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v9

    .line 650
    invoke-direct {v10, v11, v13, v9}, Lib/b$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 654
    .line 655
    .line 656
    add-int/lit8 v7, v7, 0x1

    .line 657
    .line 658
    goto :goto_1a

    .line 659
    :cond_1d
    new-instance v6, Lib/c;

    .line 660
    .line 661
    invoke-direct {v6, v1, v3, v2}, Lib/c;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 665
    .line 666
    .line 667
    :cond_1e
    :goto_1b
    new-instance v1, Lcom/apple/android/music/songcredits2/viewmodel/a$c;

    .line 668
    .line 669
    invoke-direct {v1, v5, v4, v0, v12}, Lcom/apple/android/music/songcredits2/viewmodel/a$c;-><init>(Lib/d;ZLjava/util/ArrayList;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    return-object v1

    .line 673
    :goto_1c
    new-instance v0, Lcom/apple/android/music/songcredits2/viewmodel/a$a;

    .line 674
    .line 675
    if-eqz v1, :cond_1f

    .line 676
    .line 677
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    if-eqz v1, :cond_1f

    .line 682
    .line 683
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    goto :goto_1d

    .line 688
    :cond_1f
    move-object v2, v6

    .line 689
    :goto_1d
    invoke-direct {v0, v2}, Lcom/apple/android/music/songcredits2/viewmodel/a$a;-><init>(Ljava/util/List;)V

    .line 690
    .line 691
    .line 692
    return-object v0
.end method
