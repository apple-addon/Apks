.class public final LI9/d$c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1$1"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:LI9/d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;


# direct methods
.method public constructor <init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/d$c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/d$c$a;->a:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/d$c$a;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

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
    new-instance p1, LI9/d$c$a;

    .line 2
    .line 3
    iget-object v0, p0, LI9/d$c$a;->a:LI9/d;

    .line 4
    .line 5
    iget-object p0, p0, LI9/d$c$a;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LI9/d$c$a;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LI9/d$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LI9/d$c$a;

    .line 13
    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LI9/d$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LI9/d$c$a;->a:LI9/d;

    .line 7
    .line 8
    iget-object v0, p1, LI9/d;->i:LK9/j;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LI9/d$c$a;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 14
    .line 15
    const-string v1, "mediaApiResponse"

    .line 16
    .line 17
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->b()[J

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v3, v2

    .line 33
    :goto_0
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->i()[J

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v1, v2

    .line 41
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/16 v5, 0xe

    .line 46
    .line 47
    iget-object v6, v0, LK9/j;->a:LEe/f;

    .line 48
    .line 49
    if-eqz v4, :cond_1b

    .line 50
    .line 51
    array-length v4, v4

    .line 52
    if-nez v4, :cond_2

    .line 53
    .line 54
    goto/16 :goto_14

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    aget-object p0, p0, v4

    .line 65
    .line 66
    if-eqz p0, :cond_3

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    move-object v7, v2

    .line 74
    :goto_2
    if-eqz v7, :cond_6

    .line 75
    .line 76
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-nez v7, :cond_4

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    if-eqz p0, :cond_5

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    goto :goto_4

    .line 90
    :cond_5
    move-object v7, v2

    .line 91
    goto :goto_4

    .line 92
    :cond_6
    :goto_3
    if-eqz p0, :cond_5

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    :goto_4
    if-eqz v7, :cond_1a

    .line 99
    .line 100
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v8, :cond_7

    .line 105
    .line 106
    goto/16 :goto_13

    .line 107
    .line 108
    :cond_7
    instance-of v8, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 109
    .line 110
    if-eqz v8, :cond_a

    .line 111
    .line 112
    if-eqz v3, :cond_8

    .line 113
    .line 114
    array-length v9, v3

    .line 115
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    goto :goto_5

    .line 120
    :cond_8
    move-object v9, v2

    .line 121
    :goto_5
    if-eqz v1, :cond_9

    .line 122
    .line 123
    array-length v10, v1

    .line 124
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    goto :goto_6

    .line 129
    :cond_9
    move-object v10, v2

    .line 130
    :goto_6
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-nez v9, :cond_a

    .line 135
    .line 136
    if-eqz v6, :cond_1c

    .line 137
    .line 138
    const-string p0, "Ids and Pids are not the same size"

    .line 139
    .line 140
    invoke-static {v6, p0, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_15

    .line 144
    .line 145
    :cond_a
    instance-of v9, p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 146
    .line 147
    if-eqz v9, :cond_b

    .line 148
    .line 149
    if-nez v1, :cond_b

    .line 150
    .line 151
    if-eqz v6, :cond_1c

    .line 152
    .line 153
    const-string p0, "persistentIds are null"

    .line 154
    .line 155
    invoke-static {v6, p0, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_15

    .line 159
    .line 160
    :cond_b
    if-nez v8, :cond_e

    .line 161
    .line 162
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 163
    .line 164
    if-eqz v1, :cond_c

    .line 165
    .line 166
    goto :goto_8

    .line 167
    :cond_c
    if-eqz v3, :cond_d

    .line 168
    .line 169
    array-length p0, v3

    .line 170
    if-nez p0, :cond_d

    .line 171
    .line 172
    if-eqz v6, :cond_19

    .line 173
    .line 174
    const-string p0, "ids cannot be 0  zero from query results"

    .line 175
    .line 176
    invoke-static {v6, p0, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_12

    .line 180
    .line 181
    :cond_d
    if-eqz v3, :cond_19

    .line 182
    .line 183
    array-length p0, v3

    .line 184
    :goto_7
    if-ge v4, p0, :cond_19

    .line 185
    .line 186
    aget-wide v1, v3, v4

    .line 187
    .line 188
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v1, v7}, LK9/j;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    add-int/lit8 v4, v4, 0x1

    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_e
    :goto_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_f

    .line 203
    .line 204
    const-string v8, "tracks"

    .line 205
    .line 206
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 211
    .line 212
    if-eqz v1, :cond_f

    .line 213
    .line 214
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    goto :goto_9

    .line 219
    :cond_f
    move-object v1, v2

    .line 220
    :goto_9
    if-eqz v1, :cond_10

    .line 221
    .line 222
    array-length v8, v1

    .line 223
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    goto :goto_a

    .line 228
    :cond_10
    move-object v8, v2

    .line 229
    :goto_a
    if-eqz v3, :cond_11

    .line 230
    .line 231
    array-length v9, v3

    .line 232
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    goto :goto_b

    .line 237
    :cond_11
    move-object v9, v2

    .line 238
    :goto_b
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    const-string v9, "Id cannot be 0 or empty in an playlist "

    .line 243
    .line 244
    const-string v10, "0"

    .line 245
    .line 246
    if-eqz v8, :cond_15

    .line 247
    .line 248
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 249
    .line 250
    if-nez p0, :cond_15

    .line 251
    .line 252
    if-eqz v3, :cond_19

    .line 253
    .line 254
    array-length p0, v3

    .line 255
    :goto_c
    if-ge v4, p0, :cond_19

    .line 256
    .line 257
    aget-wide v11, v3, v4

    .line 258
    .line 259
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_13

    .line 268
    .line 269
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-eqz v1, :cond_12

    .line 278
    .line 279
    goto :goto_d

    .line 280
    :cond_12
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v0, v1, v7}, LK9/j;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    goto :goto_e

    .line 288
    :cond_13
    :goto_d
    if-eqz v6, :cond_14

    .line 289
    .line 290
    invoke-static {v6, v9, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 291
    .line 292
    .line 293
    :cond_14
    :goto_e
    add-int/lit8 v4, v4, 0x1

    .line 294
    .line 295
    goto :goto_c

    .line 296
    :cond_15
    if-eqz v1, :cond_19

    .line 297
    .line 298
    array-length p0, v1

    .line 299
    :goto_f
    if-ge v4, p0, :cond_19

    .line 300
    .line 301
    aget-object v3, v1, v4

    .line 302
    .line 303
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 308
    .line 309
    .line 310
    move-result v8

    .line 311
    if-nez v8, :cond_17

    .line 312
    .line 313
    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v8

    .line 317
    if-eqz v8, :cond_16

    .line 318
    .line 319
    goto :goto_10

    .line 320
    :cond_16
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    invoke-virtual {v0, v3, v7}, LK9/j;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    goto :goto_11

    .line 328
    :cond_17
    :goto_10
    if-eqz v6, :cond_18

    .line 329
    .line 330
    invoke-static {v6, v9, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 331
    .line 332
    .line 333
    :cond_18
    :goto_11
    add-int/lit8 v4, v4, 0x1

    .line 334
    .line 335
    goto :goto_f

    .line 336
    :cond_19
    :goto_12
    iget-object p0, v0, LK9/j;->d:Ljava/util/HashMap;

    .line 337
    .line 338
    invoke-virtual {p0, v7}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    goto :goto_15

    .line 342
    :cond_1a
    :goto_13
    if-eqz v6, :cond_1c

    .line 343
    .line 344
    const-string p0, "containerId cannot be 0"

    .line 345
    .line 346
    invoke-static {v6, p0, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 347
    .line 348
    .line 349
    goto :goto_15

    .line 350
    :cond_1b
    :goto_14
    if-eqz v6, :cond_1c

    .line 351
    .line 352
    const-string p0, "removeContainer mediaresponse is null or empty"

    .line 353
    .line 354
    invoke-static {v6, p0, v2, v5}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 355
    .line 356
    .line 357
    :cond_1c
    :goto_15
    invoke-virtual {p1}, LI9/d;->Z()V

    .line 358
    .line 359
    .line 360
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 361
    .line 362
    return-object p0
.end method
