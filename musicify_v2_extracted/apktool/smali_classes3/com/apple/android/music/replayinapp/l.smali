.class public final Lcom/apple/android/music/replayinapp/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lcom/apple/android/music/replayinapp/b;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LN8/d;

.field public final synthetic e:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lwa/B0;

.field public final synthetic h:Lwa/E0;

.field public final synthetic j:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/android/music/replayinapp/a;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lcom/apple/android/music/replayinapp/b;Loi/p;LN8/d;Loi/q;Loi/q;Lwa/B0;Lwa/E0;Loi/p;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/l;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/l;->b:Lcom/apple/android/music/replayinapp/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/l;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/replayinapp/l;->d:LN8/d;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/replayinapp/l;->e:Loi/q;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/replayinapp/l;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/replayinapp/l;->g:Lwa/B0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/replayinapp/l;->h:Lwa/E0;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/replayinapp/l;->j:Loi/p;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/replayinapp/l;->k:Loi/l;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, LU/d;

    .line 6
    .line 7
    move-object/from16 v3, p2

    .line 8
    .line 9
    check-cast v3, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    move-object/from16 v13, p3

    .line 16
    .line 17
    check-cast v13, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v2, v3, 0x30

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-interface {v13, v6}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v2

    .line 48
    :cond_1
    and-int/lit16 v2, v3, 0x91

    .line 49
    .line 50
    const/16 v5, 0x90

    .line 51
    .line 52
    if-ne v2, v5, :cond_3

    .line 53
    .line 54
    invoke-interface {v13}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v13}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_28

    .line 65
    .line 66
    :cond_3
    :goto_1
    iget-object v2, v0, Lcom/apple/android/music/replayinapp/l;->a:Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    move-object v8, v2

    .line 73
    check-cast v8, Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 80
    .line 81
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 82
    .line 83
    const v7, -0x6f36471f

    .line 84
    .line 85
    .line 86
    iget-object v11, v0, Lcom/apple/android/music/replayinapp/l;->f:Loi/q;

    .line 87
    .line 88
    iget-object v9, v0, Lcom/apple/android/music/replayinapp/l;->b:Lcom/apple/android/music/replayinapp/b;

    .line 89
    .line 90
    iget-object v12, v0, Lcom/apple/android/music/replayinapp/l;->e:Loi/q;

    .line 91
    .line 92
    iget-object v15, v0, Lcom/apple/android/music/replayinapp/l;->d:LN8/d;

    .line 93
    .line 94
    const/16 v26, 0x0

    .line 95
    .line 96
    const/4 v10, 0x0

    .line 97
    if-eq v2, v7, :cond_e

    .line 98
    .line 99
    const v7, 0x1eca56c5

    .line 100
    .line 101
    .line 102
    if-eq v2, v7, :cond_7

    .line 103
    .line 104
    const v7, 0x42a1e406

    .line 105
    .line 106
    .line 107
    if-eq v2, v7, :cond_5

    .line 108
    .line 109
    :cond_4
    :goto_2
    move-object v2, v10

    .line 110
    goto/16 :goto_6

    .line 111
    .line 112
    :cond_5
    const-string v2, "minutes_listened"

    .line 113
    .line 114
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-nez v2, :cond_6

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const v0, -0xcdc587c

    .line 122
    .line 123
    .line 124
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v13}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    goto/16 :goto_28

    .line 133
    .line 134
    :cond_7
    const-string v2, "highlight_reel"

    .line 135
    .line 136
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_4

    .line 141
    .line 142
    const v1, -0xcf135cf

    .line 143
    .line 144
    .line 145
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 146
    .line 147
    .line 148
    check-cast v9, Lcom/apple/android/music/replayinapp/b$d;

    .line 149
    .line 150
    iget-object v1, v9, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    if-eqz v1, :cond_8

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getHighlightReel()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    goto :goto_3

    .line 163
    :cond_8
    move-object v1, v10

    .line 164
    :goto_3
    if-eqz v1, :cond_9

    .line 165
    .line 166
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;->getUrl()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    goto :goto_4

    .line 171
    :cond_9
    move-object v2, v10

    .line 172
    :goto_4
    if-eqz v1, :cond_d

    .line 173
    .line 174
    if-eqz v2, :cond_d

    .line 175
    .line 176
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;->getTitle()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;->getCtaTitle()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;->getArtwork()Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    if-eqz v1, :cond_a

    .line 189
    .line 190
    const-string v3, "mobileFlavor"

    .line 191
    .line 192
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;

    .line 197
    .line 198
    if-eqz v1, :cond_a

    .line 199
    .line 200
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;->getUrl()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    move-object v11, v1

    .line 205
    goto :goto_5

    .line 206
    :cond_a
    move-object v11, v10

    .line 207
    :goto_5
    iget-object v12, v0, Lcom/apple/android/music/replayinapp/l;->c:Loi/p;

    .line 208
    .line 209
    const/4 v14, 0x0

    .line 210
    const/4 v7, 0x0

    .line 211
    move-object/from16 v29, v10

    .line 212
    .line 213
    move-object v10, v2

    .line 214
    move-object/from16 v2, v29

    .line 215
    .line 216
    invoke-static/range {v7 .. v14}, Lwa/h;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;Lz0/n;I)V

    .line 217
    .line 218
    .line 219
    const v0, 0x7f140894

    .line 220
    .line 221
    .line 222
    invoke-static {v13, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    const v1, 0x49e81f68    # 1901549.0f

    .line 227
    .line 228
    .line 229
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v13, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    invoke-interface {v13, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    or-int/2addr v1, v3

    .line 241
    invoke-interface {v13, v15}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    or-int/2addr v1, v3

    .line 246
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    if-nez v1, :cond_b

    .line 251
    .line 252
    if-ne v3, v5, :cond_c

    .line 253
    .line 254
    :cond_b
    new-instance v3, Lwa/e0;

    .line 255
    .line 256
    invoke-direct {v3, v0, v8, v15, v2}, Lwa/e0;-><init>(Ljava/lang/String;Ljava/lang/String;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v13, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_c
    check-cast v3, Loi/p;

    .line 263
    .line 264
    invoke-interface {v13}, Lz0/n;->J()V

    .line 265
    .line 266
    .line 267
    invoke-static {v0, v3, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 268
    .line 269
    .line 270
    :cond_d
    invoke-interface {v13}, Lz0/n;->J()V

    .line 271
    .line 272
    .line 273
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 274
    .line 275
    goto/16 :goto_28

    .line 276
    .line 277
    :cond_e
    move-object v2, v10

    .line 278
    const-string v7, "playlists"

    .line 279
    .line 280
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-nez v7, :cond_41

    .line 285
    .line 286
    :goto_6
    const v7, -0xcb1bae8

    .line 287
    .line 288
    .line 289
    invoke-interface {v13, v7}, Lz0/n;->P(I)V

    .line 290
    .line 291
    .line 292
    check-cast v9, Lcom/apple/android/music/replayinapp/b$d;

    .line 293
    .line 294
    iget-object v7, v9, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 295
    .line 296
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    if-eqz v7, :cond_f

    .line 301
    .line 302
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v7

    .line 306
    move-object v10, v7

    .line 307
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 308
    .line 309
    move-object v7, v10

    .line 310
    goto :goto_7

    .line 311
    :cond_f
    move-object v7, v2

    .line 312
    :goto_7
    if-eqz v7, :cond_10

    .line 313
    .line 314
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    if-eqz v9, :cond_10

    .line 319
    .line 320
    invoke-static {v9}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 321
    .line 322
    .line 323
    move-result-object v10

    .line 324
    move-object v9, v10

    .line 325
    goto :goto_8

    .line 326
    :cond_10
    move-object v9, v2

    .line 327
    :goto_8
    move-object v10, v9

    .line 328
    check-cast v10, Ljava/util/Collection;

    .line 329
    .line 330
    if-eqz v10, :cond_40

    .line 331
    .line 332
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 333
    .line 334
    .line 335
    move-result v10

    .line 336
    if-eqz v10, :cond_11

    .line 337
    .line 338
    goto/16 :goto_20

    .line 339
    .line 340
    :cond_11
    iget-object v10, v0, Lcom/apple/android/music/replayinapp/l;->g:Lwa/B0;

    .line 341
    .line 342
    invoke-interface {v10}, Lwa/B0;->getId()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    const-string v1, "-"

    .line 347
    .line 348
    invoke-static {v2, v1, v8}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    const-string v2, "top-genres"

    .line 353
    .line 354
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    iget-object v4, v0, Lcom/apple/android/music/replayinapp/l;->h:Lwa/E0;

    .line 359
    .line 360
    move-object/from16 p3, v1

    .line 361
    .line 362
    iget-object v1, v0, Lcom/apple/android/music/replayinapp/l;->j:Loi/p;

    .line 363
    .line 364
    if-eqz v2, :cond_18

    .line 365
    .line 366
    const v2, -0xcaf0a9c

    .line 367
    .line 368
    .line 369
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 370
    .line 371
    .line 372
    check-cast v9, Ljava/lang/Iterable;

    .line 373
    .line 374
    move-object v2, v10

    .line 375
    new-instance v10, Ljava/util/ArrayList;

    .line 376
    .line 377
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 378
    .line 379
    .line 380
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 381
    .line 382
    .line 383
    move-result-object v8

    .line 384
    :cond_12
    :goto_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 385
    .line 386
    .line 387
    move-result v9

    .line 388
    if-eqz v9, :cond_14

    .line 389
    .line 390
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v9

    .line 394
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 395
    .line 396
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    if-eqz v9, :cond_13

    .line 401
    .line 402
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreName()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v9

    .line 406
    goto :goto_a

    .line 407
    :cond_13
    const/4 v9, 0x0

    .line 408
    :goto_a
    if-eqz v9, :cond_12

    .line 409
    .line 410
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    goto :goto_9

    .line 414
    :cond_14
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    iget-object v11, v4, Lwa/E0;->a:Ljava/util/List;

    .line 423
    .line 424
    const v4, 0x49ea1bf5

    .line 425
    .line 426
    .line 427
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 428
    .line 429
    .line 430
    invoke-interface {v13, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    and-int/lit8 v8, v3, 0x70

    .line 435
    .line 436
    const/16 v12, 0x20

    .line 437
    .line 438
    if-ne v8, v12, :cond_15

    .line 439
    .line 440
    const/4 v8, 0x1

    .line 441
    goto :goto_b

    .line 442
    :cond_15
    move/from16 v8, v26

    .line 443
    .line 444
    :goto_b
    or-int/2addr v4, v8

    .line 445
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v8

    .line 449
    or-int/2addr v4, v8

    .line 450
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v8

    .line 454
    if-nez v4, :cond_16

    .line 455
    .line 456
    if-ne v8, v5, :cond_17

    .line 457
    .line 458
    :cond_16
    new-instance v8, Lwa/Z;

    .line 459
    .line 460
    invoke-direct {v8, v1, v7, v6}, Lwa/Z;-><init>(Loi/p;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V

    .line 461
    .line 462
    .line 463
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    :cond_17
    move-object v12, v8

    .line 467
    check-cast v12, Loi/a;

    .line 468
    .line 469
    invoke-interface {v13}, Lz0/n;->J()V

    .line 470
    .line 471
    .line 472
    const/4 v8, 0x0

    .line 473
    move-object/from16 v29, v7

    .line 474
    .line 475
    move v7, v2

    .line 476
    move-object/from16 v2, v29

    .line 477
    .line 478
    invoke-static/range {v7 .. v13}, Lwa/N0;->b(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V

    .line 479
    .line 480
    .line 481
    invoke-interface {v13}, Lz0/n;->J()V

    .line 482
    .line 483
    .line 484
    move/from16 v28, v3

    .line 485
    .line 486
    move-object v4, v5

    .line 487
    move-object v1, v14

    .line 488
    move-object v3, v15

    .line 489
    :goto_c
    move-object/from16 v5, p3

    .line 490
    .line 491
    goto/16 :goto_1e

    .line 492
    .line 493
    :cond_18
    move-object v2, v10

    .line 494
    const-string v10, "year-summary-comparison"

    .line 495
    .line 496
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v10

    .line 500
    if-eqz v10, :cond_22

    .line 501
    .line 502
    const v8, -0xc9ca67c

    .line 503
    .line 504
    .line 505
    invoke-interface {v13, v8}, Lz0/n;->P(I)V

    .line 506
    .line 507
    .line 508
    if-eqz v7, :cond_19

    .line 509
    .line 510
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 511
    .line 512
    .line 513
    move-result-object v8

    .line 514
    if-eqz v8, :cond_19

    .line 515
    .line 516
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getComparisonOrder()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 517
    .line 518
    .line 519
    move-result-object v8

    .line 520
    if-eqz v8, :cond_19

    .line 521
    .line 522
    invoke-static {v8}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 523
    .line 524
    .line 525
    move-result-object v10

    .line 526
    move-object v8, v10

    .line 527
    goto :goto_d

    .line 528
    :cond_19
    const/4 v8, 0x0

    .line 529
    :goto_d
    move-object v10, v8

    .line 530
    check-cast v10, Ljava/util/Collection;

    .line 531
    .line 532
    if-eqz v10, :cond_1a

    .line 533
    .line 534
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 535
    .line 536
    .line 537
    move-result v10

    .line 538
    if-eqz v10, :cond_1b

    .line 539
    .line 540
    :cond_1a
    move/from16 v28, v3

    .line 541
    .line 542
    move-object v4, v7

    .line 543
    move-object v1, v14

    .line 544
    move-object v3, v15

    .line 545
    goto/16 :goto_10

    .line 546
    .line 547
    :cond_1b
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v10

    .line 551
    move-object v11, v10

    .line 552
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 553
    .line 554
    .line 555
    move-result v10

    .line 556
    move-object v2, v11

    .line 557
    iget-object v11, v4, Lwa/E0;->a:Ljava/util/List;

    .line 558
    .line 559
    move-object/from16 p1, v2

    .line 560
    .line 561
    const v2, 0x49eace6a    # 1923533.2f

    .line 562
    .line 563
    .line 564
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 565
    .line 566
    .line 567
    invoke-interface {v13, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v2

    .line 571
    move/from16 p4, v2

    .line 572
    .line 573
    and-int/lit8 v2, v3, 0x70

    .line 574
    .line 575
    move/from16 v28, v3

    .line 576
    .line 577
    const/16 v3, 0x20

    .line 578
    .line 579
    if-ne v2, v3, :cond_1c

    .line 580
    .line 581
    const/4 v3, 0x1

    .line 582
    goto :goto_e

    .line 583
    :cond_1c
    move/from16 v3, v26

    .line 584
    .line 585
    :goto_e
    or-int v3, p4, v3

    .line 586
    .line 587
    invoke-interface {v13, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v16

    .line 591
    or-int v3, v3, v16

    .line 592
    .line 593
    move/from16 p4, v3

    .line 594
    .line 595
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    if-nez p4, :cond_1d

    .line 600
    .line 601
    if-ne v3, v5, :cond_1e

    .line 602
    .line 603
    :cond_1d
    new-instance v3, Lwa/a0;

    .line 604
    .line 605
    invoke-direct {v3, v12, v7, v6}, Lwa/a0;-><init>(Loi/q;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V

    .line 606
    .line 607
    .line 608
    invoke-interface {v13, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    :cond_1e
    check-cast v3, Loi/l;

    .line 612
    .line 613
    invoke-interface {v13}, Lz0/n;->J()V

    .line 614
    .line 615
    .line 616
    const v12, 0x49eb14aa    # 1925781.2f

    .line 617
    .line 618
    .line 619
    invoke-interface {v13, v12}, Lz0/n;->P(I)V

    .line 620
    .line 621
    .line 622
    invoke-interface {v13, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v12

    .line 626
    move-object/from16 p4, v3

    .line 627
    .line 628
    const/16 v3, 0x20

    .line 629
    .line 630
    if-ne v2, v3, :cond_1f

    .line 631
    .line 632
    const/4 v2, 0x1

    .line 633
    goto :goto_f

    .line 634
    :cond_1f
    move/from16 v2, v26

    .line 635
    .line 636
    :goto_f
    or-int/2addr v2, v12

    .line 637
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    or-int/2addr v2, v3

    .line 642
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v3

    .line 646
    if-nez v2, :cond_20

    .line 647
    .line 648
    if-ne v3, v5, :cond_21

    .line 649
    .line 650
    :cond_20
    new-instance v3, LK/j1;

    .line 651
    .line 652
    invoke-direct {v3, v1, v7, v6}, LK/j1;-><init>(Loi/p;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V

    .line 653
    .line 654
    .line 655
    invoke-interface {v13, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 656
    .line 657
    .line 658
    :cond_21
    check-cast v3, Loi/l;

    .line 659
    .line 660
    invoke-interface {v13}, Lz0/n;->J()V

    .line 661
    .line 662
    .line 663
    iget-object v12, v4, Lwa/E0;->b:Ljava/util/List;

    .line 664
    .line 665
    const/16 v16, 0x0

    .line 666
    .line 667
    move-object v4, v7

    .line 668
    move-object v1, v14

    .line 669
    move-object/from16 v7, p1

    .line 670
    .line 671
    move-object v14, v3

    .line 672
    move-object v3, v15

    .line 673
    move-object v15, v13

    .line 674
    move-object/from16 v13, p4

    .line 675
    .line 676
    invoke-static/range {v7 .. v16}, Lwa/v;->d(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;Lz0/n;I)V

    .line 677
    .line 678
    .line 679
    move-object v13, v15

    .line 680
    :goto_10
    invoke-interface {v13}, Lz0/n;->J()V

    .line 681
    .line 682
    .line 683
    move-object v2, v4

    .line 684
    move-object v4, v5

    .line 685
    goto/16 :goto_c

    .line 686
    .line 687
    :cond_22
    move/from16 v28, v3

    .line 688
    .line 689
    move-object v4, v7

    .line 690
    move-object v1, v14

    .line 691
    move-object v3, v15

    .line 692
    const v7, -0xc7d31df

    .line 693
    .line 694
    .line 695
    invoke-interface {v13, v7}, Lz0/n;->P(I)V

    .line 696
    .line 697
    .line 698
    move v7, v6

    .line 699
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v6

    .line 703
    invoke-static {v9}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v10

    .line 707
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 708
    .line 709
    if-eqz v10, :cond_23

    .line 710
    .line 711
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v10

    .line 715
    goto :goto_11

    .line 716
    :cond_23
    const/4 v10, 0x0

    .line 717
    :goto_11
    sget-object v14, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 718
    .line 719
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v14

    .line 723
    invoke-static {v10, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v14

    .line 727
    if-nez v14, :cond_25

    .line 728
    .line 729
    sget-object v14, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 730
    .line 731
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v14

    .line 735
    invoke-static {v10, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    move-result v14

    .line 739
    if-nez v14, :cond_25

    .line 740
    .line 741
    sget-object v14, Lcom/apple/android/music/mediaapi/models/Type;->MONTHLY_SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 742
    .line 743
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v14

    .line 747
    invoke-static {v10, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    move-result v10

    .line 751
    if-eqz v10, :cond_24

    .line 752
    .line 753
    goto :goto_12

    .line 754
    :cond_24
    move/from16 v14, v26

    .line 755
    .line 756
    goto :goto_13

    .line 757
    :cond_25
    :goto_12
    const/4 v14, 0x1

    .line 758
    :goto_13
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v15

    .line 762
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 763
    .line 764
    .line 765
    move-result v10

    .line 766
    move-object/from16 p4, v4

    .line 767
    .line 768
    const-string v4, "top-songs"

    .line 769
    .line 770
    move/from16 v16, v7

    .line 771
    .line 772
    const-string v7, "top-songs-for-months"

    .line 773
    .line 774
    move/from16 p1, v10

    .line 775
    .line 776
    const-string v10, "top-song-by-month"

    .line 777
    .line 778
    sparse-switch p1, :sswitch_data_0

    .line 779
    .line 780
    .line 781
    move/from16 p1, v14

    .line 782
    .line 783
    goto/16 :goto_15

    .line 784
    .line 785
    :sswitch_0
    move/from16 p1, v14

    .line 786
    .line 787
    const-string v14, "top-albums"

    .line 788
    .line 789
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v14

    .line 793
    if-nez v14, :cond_26

    .line 794
    .line 795
    goto/16 :goto_15

    .line 796
    .line 797
    :cond_26
    sget-object v14, LW8/c;->b:LW8/c;

    .line 798
    .line 799
    :goto_14
    move-object/from16 v17, v14

    .line 800
    .line 801
    goto/16 :goto_16

    .line 802
    .line 803
    :sswitch_1
    move/from16 p1, v14

    .line 804
    .line 805
    const-string v14, "achieved-milestones"

    .line 806
    .line 807
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    move-result v14

    .line 811
    if-nez v14, :cond_28

    .line 812
    .line 813
    goto/16 :goto_15

    .line 814
    .line 815
    :sswitch_2
    move/from16 p1, v14

    .line 816
    .line 817
    const-string v14, "top-artists"

    .line 818
    .line 819
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result v14

    .line 823
    if-nez v14, :cond_27

    .line 824
    .line 825
    goto/16 :goto_15

    .line 826
    .line 827
    :cond_27
    sget-object v14, LW8/c;->d:LW8/c;

    .line 828
    .line 829
    goto :goto_14

    .line 830
    :sswitch_3
    move/from16 p1, v14

    .line 831
    .line 832
    const-string v14, "achieved-and-in-progress-milestones"

    .line 833
    .line 834
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 835
    .line 836
    .line 837
    move-result v14

    .line 838
    if-nez v14, :cond_28

    .line 839
    .line 840
    goto/16 :goto_15

    .line 841
    .line 842
    :cond_28
    sget-object v14, LW8/c;->d:LW8/c;

    .line 843
    .line 844
    goto :goto_14

    .line 845
    :sswitch_4
    move/from16 p1, v14

    .line 846
    .line 847
    const-string v14, "top-stations"

    .line 848
    .line 849
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 850
    .line 851
    .line 852
    move-result v14

    .line 853
    if-nez v14, :cond_29

    .line 854
    .line 855
    goto :goto_15

    .line 856
    :cond_29
    sget-object v14, LW8/c;->b:LW8/c;

    .line 857
    .line 858
    goto :goto_14

    .line 859
    :sswitch_5
    move/from16 p1, v14

    .line 860
    .line 861
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 862
    .line 863
    .line 864
    move-result v14

    .line 865
    if-nez v14, :cond_2a

    .line 866
    .line 867
    goto :goto_15

    .line 868
    :cond_2a
    sget-object v14, LW8/c;->a:LW8/c;

    .line 869
    .line 870
    goto :goto_14

    .line 871
    :sswitch_6
    move/from16 p1, v14

    .line 872
    .line 873
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    move-result v14

    .line 877
    if-nez v14, :cond_2b

    .line 878
    .line 879
    goto :goto_15

    .line 880
    :cond_2b
    sget-object v14, LW8/c;->a:LW8/c;

    .line 881
    .line 882
    goto :goto_14

    .line 883
    :sswitch_7
    move/from16 p1, v14

    .line 884
    .line 885
    const-string v14, "top-playlists"

    .line 886
    .line 887
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v14

    .line 891
    if-nez v14, :cond_2c

    .line 892
    .line 893
    goto :goto_15

    .line 894
    :cond_2c
    sget-object v14, LW8/c;->b:LW8/c;

    .line 895
    .line 896
    goto :goto_14

    .line 897
    :sswitch_8
    move/from16 p1, v14

    .line 898
    .line 899
    const-string v14, "top-artist-by-month"

    .line 900
    .line 901
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 902
    .line 903
    .line 904
    move-result v14

    .line 905
    if-nez v14, :cond_2d

    .line 906
    .line 907
    goto :goto_15

    .line 908
    :cond_2d
    sget-object v14, LW8/c;->b:LW8/c;

    .line 909
    .line 910
    goto :goto_14

    .line 911
    :sswitch_9
    move/from16 p1, v14

    .line 912
    .line 913
    const-string v14, "top-album-by-month"

    .line 914
    .line 915
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 916
    .line 917
    .line 918
    move-result v14

    .line 919
    if-nez v14, :cond_2e

    .line 920
    .line 921
    goto :goto_15

    .line 922
    :cond_2e
    sget-object v14, LW8/c;->b:LW8/c;

    .line 923
    .line 924
    goto :goto_14

    .line 925
    :sswitch_a
    move/from16 p1, v14

    .line 926
    .line 927
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 928
    .line 929
    .line 930
    move-result v14

    .line 931
    if-nez v14, :cond_2f

    .line 932
    .line 933
    :goto_15
    sget-object v14, LW8/c;->d:LW8/c;

    .line 934
    .line 935
    goto/16 :goto_14

    .line 936
    .line 937
    :cond_2f
    sget-object v14, LW8/c;->a:LW8/c;

    .line 938
    .line 939
    goto/16 :goto_14

    .line 940
    .line 941
    :goto_16
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 942
    .line 943
    .line 944
    move-result v14

    .line 945
    move-object/from16 v18, v15

    .line 946
    .line 947
    const v15, -0x4e4e907a

    .line 948
    .line 949
    .line 950
    if-eq v14, v15, :cond_32

    .line 951
    .line 952
    const v4, 0x2d90f41e

    .line 953
    .line 954
    .line 955
    if-eq v14, v4, :cond_31

    .line 956
    .line 957
    const v4, 0x45f194ca

    .line 958
    .line 959
    .line 960
    if-eq v14, v4, :cond_30

    .line 961
    .line 962
    goto :goto_17

    .line 963
    :cond_30
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 964
    .line 965
    .line 966
    move-result v4

    .line 967
    if-nez v4, :cond_34

    .line 968
    .line 969
    goto :goto_17

    .line 970
    :cond_31
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 971
    .line 972
    .line 973
    move-result v4

    .line 974
    if-eqz v4, :cond_33

    .line 975
    .line 976
    goto :goto_18

    .line 977
    :cond_32
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 978
    .line 979
    .line 980
    move-result v4

    .line 981
    if-nez v4, :cond_34

    .line 982
    .line 983
    :cond_33
    :goto_17
    const/4 v14, 0x1

    .line 984
    goto :goto_19

    .line 985
    :cond_34
    :goto_18
    const/4 v4, 0x4

    .line 986
    move v14, v4

    .line 987
    :goto_19
    const v4, 0x49ebd033

    .line 988
    .line 989
    .line 990
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 991
    .line 992
    .line 993
    invoke-interface {v13, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v4

    .line 997
    invoke-interface {v13, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 998
    .line 999
    .line 1000
    move-result v7

    .line 1001
    or-int/2addr v4, v7

    .line 1002
    invoke-interface {v13, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v2

    .line 1006
    or-int/2addr v2, v4

    .line 1007
    invoke-interface {v13, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v4

    .line 1011
    or-int/2addr v2, v4

    .line 1012
    and-int/lit8 v15, v28, 0x70

    .line 1013
    .line 1014
    const/16 v4, 0x20

    .line 1015
    .line 1016
    if-ne v15, v4, :cond_35

    .line 1017
    .line 1018
    const/4 v7, 0x1

    .line 1019
    goto :goto_1a

    .line 1020
    :cond_35
    move/from16 v7, v26

    .line 1021
    .line 1022
    :goto_1a
    or-int/2addr v2, v7

    .line 1023
    iget-object v7, v0, Lcom/apple/android/music/replayinapp/l;->k:Loi/l;

    .line 1024
    .line 1025
    invoke-interface {v13, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    or-int/2addr v2, v7

    .line 1030
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v7

    .line 1034
    if-nez v2, :cond_36

    .line 1035
    .line 1036
    if-ne v7, v5, :cond_37

    .line 1037
    .line 1038
    :cond_36
    move v2, v4

    .line 1039
    goto :goto_1b

    .line 1040
    :cond_37
    move-object/from16 v2, p4

    .line 1041
    .line 1042
    move/from16 p2, v14

    .line 1043
    .line 1044
    move/from16 v6, v16

    .line 1045
    .line 1046
    move-object v14, v5

    .line 1047
    goto :goto_1c

    .line 1048
    :goto_1b
    new-instance v4, Lwa/b0;

    .line 1049
    .line 1050
    iget-object v7, v0, Lcom/apple/android/music/replayinapp/l;->g:Lwa/B0;

    .line 1051
    .line 1052
    iget-object v10, v0, Lcom/apple/android/music/replayinapp/l;->k:Loi/l;

    .line 1053
    .line 1054
    move-object/from16 v2, p4

    .line 1055
    .line 1056
    move/from16 p2, v14

    .line 1057
    .line 1058
    move-object v14, v5

    .line 1059
    move-object v5, v9

    .line 1060
    move/from16 v9, v16

    .line 1061
    .line 1062
    invoke-direct/range {v4 .. v10}, Lwa/b0;-><init>(Ljava/util/List;Ljava/lang/String;Lwa/B0;Ljava/lang/String;ILoi/l;)V

    .line 1063
    .line 1064
    .line 1065
    move v6, v9

    .line 1066
    move-object v9, v5

    .line 1067
    invoke-interface {v13, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1068
    .line 1069
    .line 1070
    move-object v7, v4

    .line 1071
    :goto_1c
    check-cast v7, Loi/a;

    .line 1072
    .line 1073
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1074
    .line 1075
    .line 1076
    const v4, 0x49ecbd7b

    .line 1077
    .line 1078
    .line 1079
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 1080
    .line 1081
    .line 1082
    invoke-interface {v13, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1083
    .line 1084
    .line 1085
    move-result v4

    .line 1086
    const/16 v5, 0x20

    .line 1087
    .line 1088
    if-ne v15, v5, :cond_38

    .line 1089
    .line 1090
    const/4 v5, 0x1

    .line 1091
    goto :goto_1d

    .line 1092
    :cond_38
    move/from16 v5, v26

    .line 1093
    .line 1094
    :goto_1d
    or-int/2addr v4, v5

    .line 1095
    invoke-interface {v13, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1096
    .line 1097
    .line 1098
    move-result v5

    .line 1099
    or-int/2addr v4, v5

    .line 1100
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v5

    .line 1104
    if-nez v4, :cond_39

    .line 1105
    .line 1106
    if-ne v5, v14, :cond_3a

    .line 1107
    .line 1108
    :cond_39
    new-instance v5, Lwa/c0;

    .line 1109
    .line 1110
    invoke-direct {v5, v12, v2, v6}, Lwa/c0;-><init>(Loi/q;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V

    .line 1111
    .line 1112
    .line 1113
    invoke-interface {v13, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1114
    .line 1115
    .line 1116
    :cond_3a
    move-object/from16 v19, v5

    .line 1117
    .line 1118
    check-cast v19, Loi/q;

    .line 1119
    .line 1120
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1121
    .line 1122
    .line 1123
    const v4, 0x49ed0f80    # 1942000.0f

    .line 1124
    .line 1125
    .line 1126
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 1127
    .line 1128
    .line 1129
    invoke-interface {v13, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1130
    .line 1131
    .line 1132
    move-result v4

    .line 1133
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v5

    .line 1137
    if-nez v4, :cond_3b

    .line 1138
    .line 1139
    if-ne v5, v14, :cond_3c

    .line 1140
    .line 1141
    :cond_3b
    new-instance v5, Lwa/d0;

    .line 1142
    .line 1143
    invoke-direct {v5, v11}, Lwa/d0;-><init>(Loi/q;)V

    .line 1144
    .line 1145
    .line 1146
    invoke-interface {v13, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1147
    .line 1148
    .line 1149
    :cond_3c
    move-object/from16 v20, v5

    .line 1150
    .line 1151
    check-cast v20, Loi/p;

    .line 1152
    .line 1153
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1154
    .line 1155
    .line 1156
    const/16 v24, 0x0

    .line 1157
    .line 1158
    const v25, 0x890d

    .line 1159
    .line 1160
    .line 1161
    move-object/from16 v8, v18

    .line 1162
    .line 1163
    move-object/from16 v18, v7

    .line 1164
    .line 1165
    const/4 v7, 0x0

    .line 1166
    move-object v5, v9

    .line 1167
    const/4 v9, 0x0

    .line 1168
    move-object v4, v14

    .line 1169
    const/4 v14, 0x0

    .line 1170
    move-object/from16 v11, v17

    .line 1171
    .line 1172
    const/16 v17, 0x0

    .line 1173
    .line 1174
    const/16 v21, 0x0

    .line 1175
    .line 1176
    const/16 v23, 0x0

    .line 1177
    .line 1178
    move/from16 v15, p1

    .line 1179
    .line 1180
    move/from16 v12, p2

    .line 1181
    .line 1182
    move-object/from16 v16, p3

    .line 1183
    .line 1184
    move-object v10, v5

    .line 1185
    move-object/from16 v22, v13

    .line 1186
    .line 1187
    move/from16 v13, p1

    .line 1188
    .line 1189
    invoke-static/range {v7 .. v25}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 1190
    .line 1191
    .line 1192
    move-object/from16 v5, v16

    .line 1193
    .line 1194
    move-object/from16 v13, v22

    .line 1195
    .line 1196
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1197
    .line 1198
    .line 1199
    :goto_1e
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 1200
    .line 1201
    invoke-interface {v13, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v7

    .line 1205
    check-cast v7, Lbc/l;

    .line 1206
    .line 1207
    iget v7, v7, Lbc/l;->h:F

    .line 1208
    .line 1209
    invoke-static {v1, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v1

    .line 1213
    invoke-static {v1, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1214
    .line 1215
    .line 1216
    if-eqz v3, :cond_40

    .line 1217
    .line 1218
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v1

    .line 1222
    const v7, 0x49ed5107

    .line 1223
    .line 1224
    .line 1225
    invoke-interface {v13, v7}, Lz0/n;->P(I)V

    .line 1226
    .line 1227
    .line 1228
    invoke-interface {v13, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v7

    .line 1232
    and-int/lit8 v8, v28, 0x70

    .line 1233
    .line 1234
    const/16 v12, 0x20

    .line 1235
    .line 1236
    if-ne v8, v12, :cond_3d

    .line 1237
    .line 1238
    const/16 v27, 0x1

    .line 1239
    .line 1240
    goto :goto_1f

    .line 1241
    :cond_3d
    move/from16 v27, v26

    .line 1242
    .line 1243
    :goto_1f
    or-int v7, v7, v27

    .line 1244
    .line 1245
    invoke-interface {v13, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v8

    .line 1249
    or-int/2addr v7, v8

    .line 1250
    invoke-interface {v13, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1251
    .line 1252
    .line 1253
    move-result v3

    .line 1254
    or-int/2addr v3, v7

    .line 1255
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v7

    .line 1259
    if-nez v3, :cond_3e

    .line 1260
    .line 1261
    if-ne v7, v4, :cond_3f

    .line 1262
    .line 1263
    :cond_3e
    new-instance v4, Lwa/f0;

    .line 1264
    .line 1265
    const/4 v9, 0x0

    .line 1266
    iget-object v8, v0, Lcom/apple/android/music/replayinapp/l;->d:LN8/d;

    .line 1267
    .line 1268
    move-object v7, v2

    .line 1269
    invoke-direct/range {v4 .. v9}, Lwa/f0;-><init>(Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1270
    .line 1271
    .line 1272
    invoke-interface {v13, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1273
    .line 1274
    .line 1275
    move-object v7, v4

    .line 1276
    :cond_3f
    check-cast v7, Loi/p;

    .line 1277
    .line 1278
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1279
    .line 1280
    .line 1281
    invoke-static {v5, v1, v7, v13}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1282
    .line 1283
    .line 1284
    :cond_40
    :goto_20
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1285
    .line 1286
    .line 1287
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1288
    .line 1289
    goto/16 :goto_28

    .line 1290
    .line 1291
    :cond_41
    move/from16 v28, v3

    .line 1292
    .line 1293
    move-object v4, v5

    .line 1294
    move-object v1, v14

    .line 1295
    move-object v3, v15

    .line 1296
    const v0, -0xcd670df

    .line 1297
    .line 1298
    .line 1299
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 1300
    .line 1301
    .line 1302
    check-cast v9, Lcom/apple/android/music/replayinapp/b$d;

    .line 1303
    .line 1304
    iget-object v0, v9, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1305
    .line 1306
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v0

    .line 1310
    const-string v2, "playlist"

    .line 1311
    .line 1312
    if-eqz v0, :cond_42

    .line 1313
    .line 1314
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v0

    .line 1318
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1319
    .line 1320
    if-eqz v0, :cond_42

    .line 1321
    .line 1322
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1323
    .line 1324
    .line 1325
    move-result-object v0

    .line 1326
    if-eqz v0, :cond_42

    .line 1327
    .line 1328
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getTitle()Ljava/lang/String;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v10

    .line 1332
    move-object v8, v10

    .line 1333
    goto :goto_21

    .line 1334
    :cond_42
    const/4 v8, 0x0

    .line 1335
    :goto_21
    iget-object v0, v9, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1336
    .line 1337
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v0

    .line 1341
    if-eqz v0, :cond_43

    .line 1342
    .line 1343
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v0

    .line 1347
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1348
    .line 1349
    if-eqz v0, :cond_43

    .line 1350
    .line 1351
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v0

    .line 1355
    if-eqz v0, :cond_43

    .line 1356
    .line 1357
    invoke-static {v0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v10

    .line 1361
    goto :goto_22

    .line 1362
    :cond_43
    const/4 v10, 0x0

    .line 1363
    :goto_22
    move-object v0, v10

    .line 1364
    check-cast v0, Ljava/util/Collection;

    .line 1365
    .line 1366
    if-eqz v0, :cond_4d

    .line 1367
    .line 1368
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 1369
    .line 1370
    .line 1371
    move-result v0

    .line 1372
    if-eqz v0, :cond_44

    .line 1373
    .line 1374
    goto/16 :goto_27

    .line 1375
    .line 1376
    :cond_44
    sget-object v0, LW8/c;->full:LW8/c;

    .line 1377
    .line 1378
    const v2, 0x49e8eab6    # 1908054.8f

    .line 1379
    .line 1380
    .line 1381
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 1382
    .line 1383
    .line 1384
    invoke-interface {v13, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v2

    .line 1388
    and-int/lit8 v5, v28, 0x70

    .line 1389
    .line 1390
    const/16 v7, 0x20

    .line 1391
    .line 1392
    if-ne v5, v7, :cond_45

    .line 1393
    .line 1394
    const/4 v7, 0x1

    .line 1395
    goto :goto_23

    .line 1396
    :cond_45
    move/from16 v7, v26

    .line 1397
    .line 1398
    :goto_23
    or-int/2addr v2, v7

    .line 1399
    invoke-interface {v13, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1400
    .line 1401
    .line 1402
    move-result v7

    .line 1403
    or-int/2addr v2, v7

    .line 1404
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v7

    .line 1408
    if-nez v2, :cond_46

    .line 1409
    .line 1410
    if-ne v7, v4, :cond_47

    .line 1411
    .line 1412
    :cond_46
    new-instance v7, Lwa/Y;

    .line 1413
    .line 1414
    invoke-direct {v7, v12, v8, v6}, Lwa/Y;-><init>(Loi/q;Ljava/lang/String;I)V

    .line 1415
    .line 1416
    .line 1417
    invoke-interface {v13, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1418
    .line 1419
    .line 1420
    :cond_47
    move-object/from16 v19, v7

    .line 1421
    .line 1422
    check-cast v19, Loi/q;

    .line 1423
    .line 1424
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1425
    .line 1426
    .line 1427
    const v2, 0x49e93350    # 1910378.0f

    .line 1428
    .line 1429
    .line 1430
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 1431
    .line 1432
    .line 1433
    invoke-interface {v13, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1434
    .line 1435
    .line 1436
    move-result v2

    .line 1437
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v7

    .line 1441
    if-nez v2, :cond_49

    .line 1442
    .line 1443
    if-ne v7, v4, :cond_48

    .line 1444
    .line 1445
    goto :goto_24

    .line 1446
    :cond_48
    const/4 v2, 0x1

    .line 1447
    goto :goto_25

    .line 1448
    :cond_49
    :goto_24
    new-instance v7, Lk8/f;

    .line 1449
    .line 1450
    const/4 v2, 0x1

    .line 1451
    invoke-direct {v7, v11, v2}, Lk8/f;-><init>(Loi/q;I)V

    .line 1452
    .line 1453
    .line 1454
    invoke-interface {v13, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1455
    .line 1456
    .line 1457
    :goto_25
    move-object/from16 v20, v7

    .line 1458
    .line 1459
    check-cast v20, Loi/p;

    .line 1460
    .line 1461
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1462
    .line 1463
    .line 1464
    const/16 v24, 0x6

    .line 1465
    .line 1466
    const v25, 0x9bcd

    .line 1467
    .line 1468
    .line 1469
    const/4 v7, 0x0

    .line 1470
    const/4 v9, 0x0

    .line 1471
    const/4 v12, 0x0

    .line 1472
    move-object/from16 v22, v13

    .line 1473
    .line 1474
    const/4 v13, 0x0

    .line 1475
    const/4 v14, 0x0

    .line 1476
    const/4 v15, 0x0

    .line 1477
    const-string v16, "seeAll"

    .line 1478
    .line 1479
    const/16 v17, 0x0

    .line 1480
    .line 1481
    const/16 v18, 0x0

    .line 1482
    .line 1483
    const/16 v21, 0x0

    .line 1484
    .line 1485
    const/high16 v23, 0x30000

    .line 1486
    .line 1487
    move-object v11, v0

    .line 1488
    invoke-static/range {v7 .. v25}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 1489
    .line 1490
    .line 1491
    move-object/from16 v13, v22

    .line 1492
    .line 1493
    const v0, 0x7f0705d7

    .line 1494
    .line 1495
    .line 1496
    invoke-static {v13, v0}, LE1/M;->f(Lz0/n;I)F

    .line 1497
    .line 1498
    .line 1499
    move-result v0

    .line 1500
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v0

    .line 1504
    invoke-static {v0, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1505
    .line 1506
    .line 1507
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v0

    .line 1511
    const v1, 0x49e96040    # 1911816.0f

    .line 1512
    .line 1513
    .line 1514
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1515
    .line 1516
    .line 1517
    const/16 v12, 0x20

    .line 1518
    .line 1519
    if-ne v5, v12, :cond_4a

    .line 1520
    .line 1521
    move v1, v2

    .line 1522
    goto :goto_26

    .line 1523
    :cond_4a
    move/from16 v1, v26

    .line 1524
    .line 1525
    :goto_26
    invoke-interface {v13, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1526
    .line 1527
    .line 1528
    move-result v2

    .line 1529
    or-int/2addr v1, v2

    .line 1530
    invoke-interface {v13, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1531
    .line 1532
    .line 1533
    move-result v2

    .line 1534
    or-int/2addr v1, v2

    .line 1535
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v2

    .line 1539
    if-nez v1, :cond_4b

    .line 1540
    .line 1541
    if-ne v2, v4, :cond_4c

    .line 1542
    .line 1543
    :cond_4b
    new-instance v2, Lwa/g0;

    .line 1544
    .line 1545
    const/4 v1, 0x0

    .line 1546
    invoke-direct {v2, v6, v8, v3, v1}, Lwa/g0;-><init>(ILjava/lang/String;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1547
    .line 1548
    .line 1549
    invoke-interface {v13, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1550
    .line 1551
    .line 1552
    :cond_4c
    check-cast v2, Loi/p;

    .line 1553
    .line 1554
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1555
    .line 1556
    .line 1557
    invoke-static {v0, v2, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1558
    .line 1559
    .line 1560
    :cond_4d
    :goto_27
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1561
    .line 1562
    .line 1563
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1564
    .line 1565
    :goto_28
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1566
    .line 1567
    return-object v0

    .line 1568
    nop

    :sswitch_data_0
    .sparse-switch
        -0x4e4e907a -> :sswitch_a
        -0x1ab45160 -> :sswitch_9
        -0xa643f28 -> :sswitch_8
        0xf267669 -> :sswitch_7
        0x2d90f41e -> :sswitch_6
        0x45f194ca -> :sswitch_5
        0x4a659737 -> :sswitch_4
        0x560fc68b -> :sswitch_3
        0x58578994 -> :sswitch_2
        0x62e432dd -> :sswitch_1
        0x6595bf5c -> :sswitch_0
    .end sparse-switch
.end method
