.class public final LEa/b$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LEa/b;->i(Landroid/net/Uri;LEa/b$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/b$e$e;
    }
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
    c = "com.apple.android.music.search.google.VoiceSearchHelper$getInfoForUri$1"
    f = "VoiceSearchHelper.kt"
    l = {
        0x26c,
        0x27f,
        0x28d,
        0x297,
        0x29f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:LEa/b$d;

.field public c:I

.field public d:I

.field public final synthetic e:Landroid/net/Uri;

.field public final synthetic f:LEa/b$a;


# direct methods
.method public constructor <init>(Landroid/net/Uri;LEa/b$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "LEa/b$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LEa/b$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LEa/b$e;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, LEa/b$e;->f:LEa/b$a;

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
    new-instance p1, LEa/b$e;

    .line 2
    .line 3
    iget-object v0, p0, LEa/b$e;->e:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object p0, p0, LEa/b$e;->f:LEa/b$a;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LEa/b$e;-><init>(Landroid/net/Uri;LEa/b$a;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LEa/b$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LEa/b$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LEa/b$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, LEa/b$e;->d:I

    .line 6
    .line 7
    iget-object v1, v5, LEa/b$e;->f:LEa/b$a;

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v2, 0x5

    .line 11
    const/4 v3, 0x4

    .line 12
    const/4 v4, 0x3

    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x1

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    if-eq v0, v9, :cond_2

    .line 18
    .line 19
    if-eq v0, v8, :cond_0

    .line 20
    .line 21
    if-eq v0, v4, :cond_0

    .line 22
    .line 23
    if-eq v0, v3, :cond_0

    .line 24
    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    :cond_0
    iget v0, v5, LEa/b$e;->c:I

    .line 28
    .line 29
    iget-object v2, v5, LEa/b$e;->b:LEa/b$d;

    .line 30
    .line 31
    iget-object v3, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_b

    .line 39
    .line 40
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    iget-object v0, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v1, v0

    .line 51
    check-cast v1, LEa/b$a;

    .line 52
    .line 53
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    move-object/from16 v0, p1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v5, LEa/b$e;->e:Landroid/net/Uri;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    const-string v11, "toString(...)"

    .line 69
    .line 70
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v11

    .line 77
    if-eqz v11, :cond_4

    .line 78
    .line 79
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v12

    .line 83
    if-lez v12, :cond_4

    .line 84
    .line 85
    sput-object v11, LEa/b;->j:Ljava/lang/String;

    .line 86
    .line 87
    :cond_4
    sget-object v11, LEa/b;->j:Ljava/lang/String;

    .line 88
    .line 89
    new-instance v12, Landroid/os/Bundle;

    .line 90
    .line 91
    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 92
    .line 93
    .line 94
    sget-object v13, Lcom/apple/android/music/navigation/deeplink/I;->a:Lcom/apple/android/music/navigation/deeplink/I;

    .line 95
    .line 96
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {v0, v12}, Lcom/apple/android/music/navigation/deeplink/I;->c(Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 100
    .line 101
    .line 102
    const-string v13, "highlightItemId"

    .line 103
    .line 104
    invoke-virtual {v12, v13}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    if-eqz v12, :cond_7

    .line 109
    .line 110
    if-eqz v11, :cond_6

    .line 111
    .line 112
    sget-object v0, LEa/b;->a:LEa/b;

    .line 113
    .line 114
    iput-object v1, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 115
    .line 116
    iput v9, v5, LEa/b$e;->d:I

    .line 117
    .line 118
    invoke-static {v0, v12, v11, v5}, LEa/b;->a(LEa/b;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-ne v0, v6, :cond_5

    .line 123
    .line 124
    goto/16 :goto_10

    .line 125
    .line 126
    :cond_5
    :goto_0
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 127
    .line 128
    invoke-interface {v1, v0}, LEa/b$a;->a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 129
    .line 130
    .line 131
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object v0

    .line 134
    :cond_7
    sget-object v12, LEa/b;->a:LEa/b;

    .line 135
    .line 136
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {v0}, Lcom/apple/android/music/navigation/deeplink/I;->d(Landroid/net/Uri;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v12

    .line 143
    if-nez v12, :cond_8

    .line 144
    .line 145
    goto/16 :goto_3

    .line 146
    .line 147
    :cond_8
    const-string v13, "/"

    .line 148
    .line 149
    invoke-static {v12, v13}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v14

    .line 153
    filled-new-array {v13}, [Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    const/4 v15, 0x6

    .line 158
    invoke-static {v14, v13, v15}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    check-cast v13, Ljava/lang/Iterable;

    .line 163
    .line 164
    new-instance v14, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    :cond_9
    :goto_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v15

    .line 177
    if-eqz v15, :cond_a

    .line 178
    .line 179
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v15

    .line 183
    move-object/from16 v16, v15

    .line 184
    .line 185
    check-cast v16, Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v16

    .line 191
    if-lez v16, :cond_9

    .line 192
    .line 193
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_a
    invoke-static {v7, v14}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v13

    .line 201
    check-cast v13, Ljava/lang/String;

    .line 202
    .line 203
    invoke-static {v9, v14}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    check-cast v14, Ljava/lang/String;

    .line 208
    .line 209
    const-string v15, "/radio"

    .line 210
    .line 211
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v15

    .line 215
    if-nez v15, :cond_16

    .line 216
    .line 217
    const-string v15, "/applemusicradio"

    .line 218
    .line 219
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    if-eqz v12, :cond_b

    .line 224
    .line 225
    goto/16 :goto_7

    .line 226
    .line 227
    :cond_b
    const-string v12, "personal-station"

    .line 228
    .line 229
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v12

    .line 233
    if-nez v12, :cond_15

    .line 234
    .line 235
    const-string v12, "station"

    .line 236
    .line 237
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v15

    .line 241
    if-eqz v15, :cond_c

    .line 242
    .line 243
    const-string v15, "me"

    .line 244
    .line 245
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v15

    .line 249
    if-eqz v15, :cond_c

    .line 250
    .line 251
    goto/16 :goto_6

    .line 252
    .line 253
    :cond_c
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v12

    .line 257
    if-eqz v12, :cond_d

    .line 258
    .line 259
    sget-object v12, LEa/b$d;->STATION:LEa/b$d;

    .line 260
    .line 261
    :goto_2
    move-object v7, v12

    .line 262
    goto :goto_8

    .line 263
    :cond_d
    const-string v12, "genre-stations"

    .line 264
    .line 265
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v12

    .line 269
    if-eqz v12, :cond_e

    .line 270
    .line 271
    sget-object v12, LEa/b$d;->GENRE_STATIONS:LEa/b$d;

    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_e
    const-string v12, "library"

    .line 275
    .line 276
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v15

    .line 280
    const-string v7, "playlist"

    .line 281
    .line 282
    if-eqz v15, :cond_10

    .line 283
    .line 284
    invoke-static {v14, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v15

    .line 288
    if-nez v15, :cond_f

    .line 289
    .line 290
    const-string v15, "playlists"

    .line 291
    .line 292
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v15

    .line 296
    if-eqz v15, :cond_10

    .line 297
    .line 298
    :cond_f
    sget-object v7, LEa/b$d;->LIBRARY_PLAYLIST:LEa/b$d;

    .line 299
    .line 300
    goto :goto_8

    .line 301
    :cond_10
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v7

    .line 305
    if-nez v7, :cond_14

    .line 306
    .line 307
    const-string v7, "personal-mix"

    .line 308
    .line 309
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v7

    .line 313
    if-nez v7, :cond_14

    .line 314
    .line 315
    const-string v7, "library-mix"

    .line 316
    .line 317
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v7

    .line 321
    if-eqz v7, :cond_11

    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_11
    const-string v7, "artist"

    .line 325
    .line 326
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v15

    .line 330
    if-nez v15, :cond_13

    .line 331
    .line 332
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v12

    .line 336
    if-eqz v12, :cond_12

    .line 337
    .line 338
    invoke-static {v14, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v7

    .line 342
    if-eqz v7, :cond_12

    .line 343
    .line 344
    goto :goto_4

    .line 345
    :cond_12
    :goto_3
    const/4 v7, 0x0

    .line 346
    goto :goto_8

    .line 347
    :cond_13
    :goto_4
    sget-object v7, LEa/b$d;->ARTIST:LEa/b$d;

    .line 348
    .line 349
    goto :goto_8

    .line 350
    :cond_14
    :goto_5
    sget-object v7, LEa/b$d;->PLAYLIST:LEa/b$d;

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_15
    :goto_6
    sget-object v7, LEa/b$d;->PERSONAL_STATION:LEa/b$d;

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_16
    :goto_7
    sget-object v7, LEa/b$d;->STATION:LEa/b$d;

    .line 357
    .line 358
    :goto_8
    sget-object v12, LEa/b;->b:Ljava/lang/String;

    .line 359
    .line 360
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    sget-object v13, LEa/b$d;->STATION:LEa/b$d;

    .line 364
    .line 365
    if-ne v7, v13, :cond_17

    .line 366
    .line 367
    move v13, v9

    .line 368
    goto :goto_9

    .line 369
    :cond_17
    const/4 v13, 0x0

    .line 370
    :goto_9
    if-nez v7, :cond_18

    .line 371
    .line 372
    const/4 v14, -0x1

    .line 373
    goto :goto_a

    .line 374
    :cond_18
    sget-object v14, LEa/b$e$e;->a:[I

    .line 375
    .line 376
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 377
    .line 378
    .line 379
    move-result v15

    .line 380
    aget v14, v14, v15

    .line 381
    .line 382
    :goto_a
    if-eq v14, v9, :cond_22

    .line 383
    .line 384
    if-eq v14, v8, :cond_1f

    .line 385
    .line 386
    if-eq v14, v4, :cond_1c

    .line 387
    .line 388
    if-eq v14, v3, :cond_19

    .line 389
    .line 390
    goto/16 :goto_d

    .line 391
    .line 392
    :cond_19
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    if-eqz v3, :cond_1b

    .line 397
    .line 398
    sget-object v0, LEa/b;->a:LEa/b;

    .line 399
    .line 400
    new-instance v17, LEa/b$e$d;

    .line 401
    .line 402
    invoke-static {v0}, LEa/b;->b(LEa/b;)Lw9/a;

    .line 403
    .line 404
    .line 405
    move-result-object v19

    .line 406
    const-string v22, "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    .line 407
    .line 408
    const/16 v23, 0x0

    .line 409
    .line 410
    const/16 v18, 0x3

    .line 411
    .line 412
    const-class v20, Lw9/a;

    .line 413
    .line 414
    const-string v21, "getArtistDefaultPlayableContent"

    .line 415
    .line 416
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 417
    .line 418
    .line 419
    new-instance v4, Ljava/util/HashMap;

    .line 420
    .line 421
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 422
    .line 423
    .line 424
    iput-object v11, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 425
    .line 426
    iput-object v7, v5, LEa/b$e;->b:LEa/b$d;

    .line 427
    .line 428
    iput v13, v5, LEa/b$e;->c:I

    .line 429
    .line 430
    iput v2, v5, LEa/b$e;->d:I

    .line 431
    .line 432
    move-object/from16 v2, v17

    .line 433
    .line 434
    invoke-static/range {v0 .. v5}, LEa/b;->d(LEa/b;LEa/b$a;Lkotlin/jvm/internal/k;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    if-ne v0, v6, :cond_1a

    .line 439
    .line 440
    goto/16 :goto_10

    .line 441
    .line 442
    :cond_1a
    move-object v2, v7

    .line 443
    move-object v3, v11

    .line 444
    move v0, v13

    .line 445
    :goto_b
    move v13, v0

    .line 446
    move-object v7, v2

    .line 447
    move-object v11, v3

    .line 448
    :cond_1b
    :goto_c
    const/4 v0, 0x0

    .line 449
    goto/16 :goto_11

    .line 450
    .line 451
    :cond_1c
    invoke-static {v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->b(Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v2

    .line 455
    if-eqz v2, :cond_1e

    .line 456
    .line 457
    new-instance v4, Ljava/util/HashMap;

    .line 458
    .line 459
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    if-eqz v2, :cond_1d

    .line 467
    .line 468
    const-string v0, "filter[personal-mix]"

    .line 469
    .line 470
    invoke-virtual {v4, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    sget-object v0, LEa/b;->a:LEa/b;

    .line 474
    .line 475
    new-instance v17, LEa/b$e$c;

    .line 476
    .line 477
    invoke-static {v0}, LEa/b;->b(LEa/b;)Lw9/a;

    .line 478
    .line 479
    .line 480
    move-result-object v19

    .line 481
    const-string v22, "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    .line 482
    .line 483
    const/16 v23, 0x0

    .line 484
    .line 485
    const/16 v18, 0x3

    .line 486
    .line 487
    const-class v20, Lw9/a;

    .line 488
    .line 489
    const-string v21, "getEntityByCustomPath"

    .line 490
    .line 491
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 492
    .line 493
    .line 494
    iput-object v11, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 495
    .line 496
    iput-object v7, v5, LEa/b$e;->b:LEa/b$d;

    .line 497
    .line 498
    iput v13, v5, LEa/b$e;->c:I

    .line 499
    .line 500
    iput v3, v5, LEa/b$e;->d:I

    .line 501
    .line 502
    const-string v3, "playlists"

    .line 503
    .line 504
    move-object/from16 v2, v17

    .line 505
    .line 506
    invoke-static/range {v0 .. v5}, LEa/b;->d(LEa/b;LEa/b$a;Lkotlin/jvm/internal/k;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    if-ne v0, v6, :cond_1a

    .line 511
    .line 512
    goto/16 :goto_10

    .line 513
    .line 514
    :cond_1d
    new-instance v2, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    const-string v3, "getInfoForUri: personal-mix uri has no lastPathSegment, skipping request: "

    .line 517
    .line 518
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    invoke-static {v0}, LNj/K;->c(I)V

    .line 533
    .line 534
    .line 535
    goto :goto_c

    .line 536
    :cond_1e
    :goto_d
    move v0, v9

    .line 537
    goto/16 :goto_11

    .line 538
    .line 539
    :cond_1f
    new-instance v2, Ljava/util/HashMap;

    .line 540
    .line 541
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    :cond_20
    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 553
    .line 554
    .line 555
    move-result v8

    .line 556
    if-eqz v8, :cond_21

    .line 557
    .line 558
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v8

    .line 562
    check-cast v8, Ljava/lang/String;

    .line 563
    .line 564
    const-string v10, "filter["

    .line 565
    .line 566
    const-string v12, "]"

    .line 567
    .line 568
    invoke-static {v10, v8, v12}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v10

    .line 572
    invoke-virtual {v0, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v8

    .line 576
    if-eqz v8, :cond_20

    .line 577
    .line 578
    invoke-virtual {v2, v10, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    goto :goto_e

    .line 582
    :cond_21
    const-string v0, "with"

    .line 583
    .line 584
    const-string v3, "broadcastStations"

    .line 585
    .line 586
    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    sget-object v0, LEa/b;->a:LEa/b;

    .line 590
    .line 591
    new-instance v17, LEa/b$e$b;

    .line 592
    .line 593
    invoke-static {v0}, LEa/b;->b(LEa/b;)Lw9/a;

    .line 594
    .line 595
    .line 596
    move-result-object v19

    .line 597
    const-string v22, "getSearchByQueryResults(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    .line 598
    .line 599
    const/16 v23, 0x0

    .line 600
    .line 601
    const/16 v18, 0x2

    .line 602
    .line 603
    const-class v20, Lw9/a;

    .line 604
    .line 605
    const-string v21, "getSearchByQueryResults"

    .line 606
    .line 607
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 608
    .line 609
    .line 610
    move-object/from16 v3, v17

    .line 611
    .line 612
    iput-object v11, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 613
    .line 614
    iput-object v7, v5, LEa/b$e;->b:LEa/b$d;

    .line 615
    .line 616
    iput v13, v5, LEa/b$e;->c:I

    .line 617
    .line 618
    iput v4, v5, LEa/b$e;->d:I

    .line 619
    .line 620
    invoke-static {v0, v1, v3, v2, v5}, LEa/b;->e(LEa/b;LEa/b$a;LEa/b$e$b;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    if-ne v0, v6, :cond_1a

    .line 625
    .line 626
    goto :goto_10

    .line 627
    :cond_22
    new-instance v4, Ljava/util/HashMap;

    .line 628
    .line 629
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->c(Ljava/lang/String;)Z

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    const-string v3, "personal"

    .line 641
    .line 642
    if-eqz v2, :cond_24

    .line 643
    .line 644
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    if-nez v0, :cond_23

    .line 649
    .line 650
    goto :goto_f

    .line 651
    :cond_23
    move-object v3, v0

    .line 652
    :cond_24
    :goto_f
    const-string v0, "filter[identity]"

    .line 653
    .line 654
    invoke-virtual {v4, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    sget-object v0, LEa/b;->a:LEa/b;

    .line 658
    .line 659
    new-instance v17, LEa/b$e$a;

    .line 660
    .line 661
    invoke-static {v0}, LEa/b;->b(LEa/b;)Lw9/a;

    .line 662
    .line 663
    .line 664
    move-result-object v19

    .line 665
    const-string v22, "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    .line 666
    .line 667
    const/16 v23, 0x0

    .line 668
    .line 669
    const/16 v18, 0x3

    .line 670
    .line 671
    const-class v20, Lw9/a;

    .line 672
    .line 673
    const-string v21, "getEntityByCustomPath"

    .line 674
    .line 675
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 676
    .line 677
    .line 678
    iput-object v11, v5, LEa/b$e;->a:Ljava/lang/Object;

    .line 679
    .line 680
    iput-object v7, v5, LEa/b$e;->b:LEa/b$d;

    .line 681
    .line 682
    iput v13, v5, LEa/b$e;->c:I

    .line 683
    .line 684
    iput v8, v5, LEa/b$e;->d:I

    .line 685
    .line 686
    const-string v3, "stations"

    .line 687
    .line 688
    move-object/from16 v2, v17

    .line 689
    .line 690
    invoke-static/range {v0 .. v5}, LEa/b;->d(LEa/b;LEa/b$a;Lkotlin/jvm/internal/k;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    if-ne v0, v6, :cond_1a

    .line 695
    .line 696
    :goto_10
    return-object v6

    .line 697
    :goto_11
    if-eqz v0, :cond_27

    .line 698
    .line 699
    if-eqz v11, :cond_27

    .line 700
    .line 701
    sget-object v0, LEa/b;->a:LEa/b;

    .line 702
    .line 703
    sget-object v2, LEa/b$d;->LIBRARY_PLAYLIST:LEa/b$d;

    .line 704
    .line 705
    if-ne v7, v2, :cond_25

    .line 706
    .line 707
    move v2, v9

    .line 708
    goto :goto_12

    .line 709
    :cond_25
    const/4 v2, 0x0

    .line 710
    :goto_12
    if-eqz v13, :cond_26

    .line 711
    .line 712
    move v7, v9

    .line 713
    goto :goto_13

    .line 714
    :cond_26
    const/4 v7, 0x0

    .line 715
    :goto_13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 716
    .line 717
    .line 718
    invoke-static {v11, v2, v7}, LEa/b;->h(Ljava/lang/String;ZZ)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    invoke-interface {v1, v0}, LEa/b$a;->a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 723
    .line 724
    .line 725
    :cond_27
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 726
    .line 727
    return-object v0
.end method
