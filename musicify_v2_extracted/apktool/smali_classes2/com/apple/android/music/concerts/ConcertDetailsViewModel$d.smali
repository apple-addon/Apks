.class public final Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertDetailsViewModel;-><init>(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V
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
        "Lcom/apple/android/music/concerts/l;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$2$1"
    f = "ConcertDetailsViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/concerts/ConcertDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/concerts/ConcertDetailsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->b:Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->b:Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;-><init>(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x0

    .line 28
    :goto_0
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v3, 0x0

    .line 36
    :goto_1
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-eqz v4, :cond_3

    .line 43
    .line 44
    array-length v4, v4

    .line 45
    if-nez v4, :cond_2

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_2
    :goto_2
    const/4 v2, 0x0

    .line 49
    goto/16 :goto_b

    .line 50
    .line 51
    :cond_3
    :goto_3
    if-nez v3, :cond_4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getEndLocalDateTime()Ljava/time/LocalDateTime;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    iget-object v0, v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$d;->b:Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 75
    .line 76
    if-eqz v7, :cond_d

    .line 77
    .line 78
    if-eqz v8, :cond_d

    .line 79
    .line 80
    if-eqz v9, :cond_d

    .line 81
    .line 82
    if-eqz v10, :cond_d

    .line 83
    .line 84
    if-nez v11, :cond_5

    .line 85
    .line 86
    goto/16 :goto_a

    .line 87
    .line 88
    :cond_5
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_6

    .line 93
    .line 94
    const-string v4, "default-playable-content"

    .line 95
    .line 96
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 101
    .line 102
    if-eqz v1, :cond_6

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_6

    .line 109
    .line 110
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 115
    .line 116
    move-object v12, v1

    .line 117
    goto :goto_4

    .line 118
    :cond_6
    const/4 v12, 0x0

    .line 119
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-eqz v1, :cond_7

    .line 124
    .line 125
    const-string v4, "playlists"

    .line 126
    .line 127
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 132
    .line 133
    if-eqz v1, :cond_7

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-eqz v1, :cond_7

    .line 140
    .line 141
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 146
    .line 147
    move-object v13, v1

    .line 148
    goto :goto_5

    .line 149
    :cond_7
    const/4 v13, 0x0

    .line 150
    :goto_5
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    if-eqz v1, :cond_8

    .line 155
    .line 156
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTickets()[Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    if-eqz v1, :cond_8

    .line 161
    .line 162
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    move-object v14, v1

    .line 167
    goto :goto_6

    .line 168
    :cond_8
    const/4 v14, 0x0

    .line 169
    :goto_6
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    if-eqz v1, :cond_9

    .line 174
    .line 175
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEventDataProviders()[Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    if-eqz v1, :cond_9

    .line 180
    .line 181
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 186
    .line 187
    move-object v15, v1

    .line 188
    goto :goto_7

    .line 189
    :cond_9
    const/4 v15, 0x0

    .line 190
    :goto_7
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    new-instance v4, Ljava/util/ArrayList;

    .line 195
    .line 196
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-eqz v5, :cond_c

    .line 204
    .line 205
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    if-eqz v5, :cond_c

    .line 210
    .line 211
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    if-eqz v5, :cond_c

    .line 216
    .line 217
    array-length v6, v5

    .line 218
    const/16 v16, 0x0

    .line 219
    .line 220
    move/from16 v2, v16

    .line 221
    .line 222
    :goto_8
    if-ge v2, v6, :cond_c

    .line 223
    .line 224
    move/from16 v16, v2

    .line 225
    .line 226
    aget-object v2, v5, v16

    .line 227
    .line 228
    if-eqz v1, :cond_a

    .line 229
    .line 230
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v17

    .line 234
    check-cast v17, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 235
    .line 236
    move-object/from16 p0, v1

    .line 237
    .line 238
    move-object/from16 v1, v17

    .line 239
    .line 240
    goto :goto_9

    .line 241
    :cond_a
    move-object/from16 p0, v1

    .line 242
    .line 243
    const/4 v1, 0x0

    .line 244
    :goto_9
    move-object/from16 v17, v5

    .line 245
    .line 246
    if-eqz v1, :cond_b

    .line 247
    .line 248
    new-instance v5, Lkotlin/Pair;

    .line 249
    .line 250
    invoke-direct {v5, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    :cond_b
    add-int/lit8 v2, v16, 0x1

    .line 257
    .line 258
    move-object/from16 v1, p0

    .line 259
    .line 260
    move-object/from16 v5, v17

    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_c
    invoke-static {v0, v3}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->access$setConcert$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 264
    .line 265
    .line 266
    new-instance v5, Lcom/apple/android/music/concerts/l$c;

    .line 267
    .line 268
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    invoke-static {v0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->access$getConcertId$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v16

    .line 276
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v17

    .line 280
    move-object/from16 v18, v4

    .line 281
    .line 282
    invoke-direct/range {v5 .. v18}, Lcom/apple/android/music/concerts/l$c;-><init>(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/DataProvider;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 283
    .line 284
    .line 285
    return-object v5

    .line 286
    :cond_d
    :goto_a
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    invoke-static {v0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->access$getConcertId$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    new-instance v0, Lcom/apple/android/music/concerts/l$a;

    .line 308
    .line 309
    const/4 v2, 0x0

    .line 310
    invoke-direct {v0, v2}, Lcom/apple/android/music/concerts/l$a;-><init>(Ljava/util/List;)V

    .line 311
    .line 312
    .line 313
    return-object v0

    .line 314
    :goto_b
    new-instance v0, Lcom/apple/android/music/concerts/l$a;

    .line 315
    .line 316
    if-eqz v1, :cond_e

    .line 317
    .line 318
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    if-eqz v1, :cond_e

    .line 323
    .line 324
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    :cond_e
    invoke-direct {v0, v2}, Lcom/apple/android/music/concerts/l$a;-><init>(Ljava/util/List;)V

    .line 329
    .line 330
    .line 331
    return-object v0
.end method
