.class public final Lwa/Q;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabContentResponse$2"
    f = "ReplayInAppViewModel.kt"
    l = {
        0x152,
        0x153
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:I

.field public final synthetic c:Lwa/B0;


# direct methods
.method public constructor <init>(Lwa/B0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lwa/B0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lwa/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lwa/Q;->c:Lwa/B0;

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
    .locals 0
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
    new-instance p1, Lwa/Q;

    .line 2
    .line 3
    iget-object p0, p0, Lwa/Q;->c:Lwa/B0;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lwa/Q;-><init>(Lwa/B0;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lwa/Q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lwa/Q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lwa/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lwa/Q;->b:I

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    if-eq v2, v4, :cond_1

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lwa/Q;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    move-object/from16 v2, p1

    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, v0, Lwa/Q;->c:Lwa/B0;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-interface {v2}, Lwa/B0;->getId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    new-instance v6, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    instance-of v7, v2, Lwa/Q0;

    .line 54
    .line 55
    const-string v8, "limit[achieved-milestones]"

    .line 56
    .line 57
    const-string v9, "limit[achieved-and-in-progress-milestones]"

    .line 58
    .line 59
    const-string v10, "meta"

    .line 60
    .line 61
    const-string v11, "12"

    .line 62
    .line 63
    const-string v12, "limit[top-artists]"

    .line 64
    .line 65
    const-string v13, "10"

    .line 66
    .line 67
    const-string v14, "limit[top-albums]"

    .line 68
    .line 69
    const-string v15, "views"

    .line 70
    .line 71
    if-eqz v7, :cond_5

    .line 72
    .line 73
    sget-object v7, Lwa/t0;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lwa/Q0;

    .line 76
    .line 77
    iget-boolean v2, v2, Lwa/Q0;->c:Z

    .line 78
    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const-string v7, "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-and-in-progress-milestones,year-summary-comparison"

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    const-string v7, "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-milestones,year-summary-comparison"

    .line 85
    .line 86
    :goto_0
    new-instance v3, Lkotlin/Pair;

    .line 87
    .line 88
    invoke-direct {v3, v15, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance v7, Lkotlin/Pair;

    .line 92
    .line 93
    invoke-direct {v7, v14, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance v14, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-direct {v14, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance v12, Lkotlin/Pair;

    .line 102
    .line 103
    const-string v15, "limit[top-playlists]"

    .line 104
    .line 105
    invoke-direct {v12, v15, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    new-instance v15, Lkotlin/Pair;

    .line 109
    .line 110
    const-string v4, "limit[top-stations]"

    .line 111
    .line 112
    invoke-direct {v15, v4, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    new-instance v4, Lkotlin/Pair;

    .line 116
    .line 117
    move/from16 p1, v2

    .line 118
    .line 119
    const-string v2, "limit[top-songs]"

    .line 120
    .line 121
    invoke-direct {v4, v2, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    new-instance v2, Lkotlin/Pair;

    .line 125
    .line 126
    move-object/from16 v16, v3

    .line 127
    .line 128
    const-string v3, "limit[top-album-by-month]"

    .line 129
    .line 130
    invoke-direct {v2, v3, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    new-instance v3, Lkotlin/Pair;

    .line 134
    .line 135
    move-object/from16 v22, v2

    .line 136
    .line 137
    const-string v2, "limit[top-artist-by-month]"

    .line 138
    .line 139
    invoke-direct {v3, v2, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    new-instance v2, Lkotlin/Pair;

    .line 143
    .line 144
    move-object/from16 v23, v3

    .line 145
    .line 146
    const-string v3, "limit[top-song-by-month]"

    .line 147
    .line 148
    invoke-direct {v2, v3, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    new-instance v3, Lkotlin/Pair;

    .line 152
    .line 153
    const-string v11, "highlightReel,replayPlaylist"

    .line 154
    .line 155
    invoke-direct {v3, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    move-object/from16 v24, v2

    .line 159
    .line 160
    move-object/from16 v25, v3

    .line 161
    .line 162
    move-object/from16 v21, v4

    .line 163
    .line 164
    move-object/from16 v17, v7

    .line 165
    .line 166
    move-object/from16 v19, v12

    .line 167
    .line 168
    move-object/from16 v18, v14

    .line 169
    .line 170
    move-object/from16 v20, v15

    .line 171
    .line 172
    filled-new-array/range {v16 .. v25}, [Lkotlin/Pair;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-static {v2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    if-eqz p1, :cond_4

    .line 181
    .line 182
    invoke-static {v9, v13}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    goto :goto_1

    .line 187
    :cond_4
    invoke-static {v8, v13}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    :goto_1
    invoke-static {v2, v3}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_5
    instance-of v3, v2, Lwa/m;

    .line 200
    .line 201
    if-eqz v3, :cond_8

    .line 202
    .line 203
    sget-object v3, Lwa/t0;->a:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v2, Lwa/m;

    .line 206
    .line 207
    iget-boolean v2, v2, Lwa/m;->c:Z

    .line 208
    .line 209
    if-eqz v2, :cond_6

    .line 210
    .line 211
    const-string v3, "top-artists,top-songs-for-months,top-albums,achieved-and-in-progress-milestones"

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_6
    const-string v3, "top-artists,top-songs-for-months,top-albums,achieved-milestones"

    .line 215
    .line 216
    :goto_2
    new-instance v4, Lkotlin/Pair;

    .line 217
    .line 218
    invoke-direct {v4, v15, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    new-instance v3, Lkotlin/Pair;

    .line 222
    .line 223
    invoke-direct {v3, v14, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    new-instance v7, Lkotlin/Pair;

    .line 227
    .line 228
    invoke-direct {v7, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    new-instance v12, Lkotlin/Pair;

    .line 232
    .line 233
    const-string v14, "limit[top-songs-for-months]"

    .line 234
    .line 235
    invoke-direct {v12, v14, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    new-instance v11, Lkotlin/Pair;

    .line 239
    .line 240
    const-string v14, "replayPlaylist"

    .line 241
    .line 242
    invoke-direct {v11, v10, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    filled-new-array {v4, v3, v7, v12, v11}, [Lkotlin/Pair;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    if-eqz v2, :cond_7

    .line 254
    .line 255
    invoke-static {v9, v13}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    goto :goto_3

    .line 260
    :cond_7
    invoke-static {v8, v13}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    :goto_3
    invoke-static {v3, v2}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 269
    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_8
    instance-of v2, v2, Lwa/a;

    .line 273
    .line 274
    if-eqz v2, :cond_b

    .line 275
    .line 276
    sget-object v2, Lwa/t0;->b:Ljava/lang/Object;

    .line 277
    .line 278
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 279
    .line 280
    .line 281
    :goto_4
    sget-object v2, Lwa/t0;->c:Ljava/lang/Object;

    .line 282
    .line 283
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 284
    .line 285
    .line 286
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 287
    .line 288
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    const/4 v3, 0x1

    .line 293
    iput v3, v0, Lwa/Q;->b:I

    .line 294
    .line 295
    invoke-interface {v2, v5, v6, v0}, Lw9/a;->c(Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    if-ne v2, v1, :cond_9

    .line 300
    .line 301
    goto :goto_6

    .line 302
    :cond_9
    :goto_5
    move-object v3, v2

    .line 303
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 304
    .line 305
    iput-object v2, v0, Lwa/Q;->a:Ljava/lang/Object;

    .line 306
    .line 307
    const/4 v4, 0x2

    .line 308
    iput v4, v0, Lwa/Q;->b:I

    .line 309
    .line 310
    invoke-static {v3, v0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-ne v0, v1, :cond_a

    .line 315
    .line 316
    :goto_6
    return-object v1

    .line 317
    :cond_a
    return-object v2

    .line 318
    :cond_b
    new-instance v0, Lai/n;

    .line 319
    .line 320
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 321
    .line 322
    .line 323
    throw v0
.end method
