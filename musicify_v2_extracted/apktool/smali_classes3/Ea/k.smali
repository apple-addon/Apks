.class public final LEa/k;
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
    c = "com.apple.android.music.search.google.VoiceSearchHelper$search$3"
    f = "VoiceSearchHelper.kt"
    l = {
        0x17d,
        0x17f,
        0x180,
        0x189,
        0x196
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LEa/a$a;

.field public b:Ljava/lang/String;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LEa/a$a;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LEa/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LEa/k;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, LEa/k;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LEa/k;->g:LEa/a$a;

    .line 6
    .line 7
    iput-object p4, p0, LEa/k;->h:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LEa/k;

    .line 2
    .line 3
    iget-object v1, p0, LEa/k;->e:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v3, p0, LEa/k;->g:LEa/a$a;

    .line 6
    .line 7
    iget-object v2, p0, LEa/k;->f:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LEa/k;->h:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LEa/k;-><init>(Landroid/content/Context;Ljava/lang/String;LEa/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LEa/k;->d:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LEa/k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LEa/k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LEa/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v1, LEa/k;->c:I

    .line 6
    .line 7
    iget-object v6, v1, LEa/k;->g:LEa/a$a;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v9, 0x3

    .line 11
    const-string v4, "key_api_token_musicAndroid"

    .line 12
    .line 13
    const/4 v10, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    iget-object v7, v1, LEa/k;->f:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v8, 0x5

    .line 18
    const/4 v11, 0x4

    .line 19
    const/4 v12, 0x2

    .line 20
    iget-object v13, v1, LEa/k;->h:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v0, :cond_5

    .line 23
    .line 24
    if-eq v0, v3, :cond_4

    .line 25
    .line 26
    if-eq v0, v12, :cond_3

    .line 27
    .line 28
    if-eq v0, v9, :cond_2

    .line 29
    .line 30
    if-eq v0, v11, :cond_1

    .line 31
    .line 32
    if-ne v0, v8, :cond_0

    .line 33
    .line 34
    iget-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ltb/g;

    .line 37
    .line 38
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_e

    .line 42
    .line 43
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :cond_1
    iget-object v0, v1, LEa/k;->b:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v11, v1, LEa/k;->a:LEa/a$a;

    .line 54
    .line 55
    iget-object v12, v1, LEa/k;->d:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v12, LNj/G;

    .line 58
    .line 59
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 60
    .line 61
    .line 62
    move/from16 v16, v3

    .line 63
    .line 64
    move-object v3, v0

    .line 65
    move-object/from16 v0, p1

    .line 66
    .line 67
    goto/16 :goto_9

    .line 68
    .line 69
    :catch_0
    move-exception v0

    .line 70
    move/from16 v16, v3

    .line 71
    .line 72
    goto/16 :goto_b

    .line 73
    .line 74
    :cond_2
    iget-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, LNj/G;

    .line 77
    .line 78
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_4

    .line 82
    .line 83
    :cond_3
    iget-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, LNj/G;

    .line 86
    .line 87
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    move-object/from16 v12, p1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    iget-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, LNj/G;

    .line 96
    .line 97
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object/from16 v14, p1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, LNj/G;

    .line 109
    .line 110
    sget-object v14, LEa/b;->a:LEa/b;

    .line 111
    .line 112
    sget-object v14, Lja/T;->a:Lja/T;

    .line 113
    .line 114
    iput-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 115
    .line 116
    iput v3, v1, LEa/k;->c:I

    .line 117
    .line 118
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v14, v4, v1}, Lja/T;->e(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    if-ne v14, v2, :cond_6

    .line 126
    .line 127
    goto/16 :goto_d

    .line 128
    .line 129
    :cond_6
    :goto_0
    check-cast v14, Ljava/lang/String;

    .line 130
    .line 131
    sput-object v14, LEa/b;->g:Ljava/lang/String;

    .line 132
    .line 133
    if-nez v14, :cond_a

    .line 134
    .line 135
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 136
    .line 137
    .line 138
    iput-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 139
    .line 140
    iput v12, v1, LEa/k;->c:I

    .line 141
    .line 142
    new-instance v12, Lzb/e;

    .line 143
    .line 144
    invoke-direct {v12, v3, v10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v12, v1}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v12

    .line 151
    if-ne v12, v2, :cond_7

    .line 152
    .line 153
    goto/16 :goto_d

    .line 154
    .line 155
    :cond_7
    :goto_1
    check-cast v12, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 156
    .line 157
    if-eqz v12, :cond_8

    .line 158
    .line 159
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;->getToken()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    goto :goto_2

    .line 164
    :cond_8
    move-object v12, v10

    .line 165
    :goto_2
    sput-object v12, LEa/b;->g:Ljava/lang/String;

    .line 166
    .line 167
    sget-object v12, Lja/T;->a:Lja/T;

    .line 168
    .line 169
    sget-object v14, LEa/b;->g:Ljava/lang/String;

    .line 170
    .line 171
    iput-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 172
    .line 173
    iput v9, v1, LEa/k;->c:I

    .line 174
    .line 175
    invoke-virtual {v12, v4, v14, v1}, Lja/T;->g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    if-ne v12, v2, :cond_9

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_9
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    :goto_3
    if-ne v12, v2, :cond_a

    .line 185
    .line 186
    goto/16 :goto_d

    .line 187
    .line 188
    :cond_a
    :goto_4
    sget-object v12, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 189
    .line 190
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 191
    .line 192
    .line 193
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    invoke-virtual {v12}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 198
    .line 199
    .line 200
    move-result-object v12

    .line 201
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 202
    .line 203
    .line 204
    move-result-object v12

    .line 205
    if-eqz v12, :cond_b

    .line 206
    .line 207
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/BagConfig;->getCountryCode()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    goto :goto_5

    .line 212
    :cond_b
    move-object v12, v10

    .line 213
    :goto_5
    iget-object v14, v1, LEa/k;->e:Landroid/content/Context;

    .line 214
    .line 215
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object v14

    .line 219
    if-nez v12, :cond_c

    .line 220
    .line 221
    const-string v12, "us"

    .line 222
    .line 223
    :cond_c
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    const v15, 0x7f1408e5

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14, v15, v12}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v12

    .line 234
    const-string v14, "getString(...)"

    .line 235
    .line 236
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    sget-object v14, LEa/b;->a:LEa/b;

    .line 240
    .line 241
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    new-instance v14, Ljava/util/LinkedHashMap;

    .line 245
    .line 246
    invoke-direct {v14}, Ljava/util/LinkedHashMap;-><init>()V

    .line 247
    .line 248
    .line 249
    const-string v15, "with"

    .line 250
    .line 251
    move/from16 v16, v3

    .line 252
    .line 253
    const-string v3, "broadcastStations"

    .line 254
    .line 255
    invoke-interface {v14, v15, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    if-eqz v7, :cond_12

    .line 259
    .line 260
    const-string v3, "ARTIST"

    .line 261
    .line 262
    invoke-virtual {v7, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    if-eqz v3, :cond_d

    .line 267
    .line 268
    const-string v3, "include[artists]"

    .line 269
    .line 270
    const-string v15, "default-playable-content"

    .line 271
    .line 272
    invoke-interface {v14, v3, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move v3, v5

    .line 276
    goto :goto_6

    .line 277
    :cond_d
    move/from16 v3, v16

    .line 278
    .line 279
    :goto_6
    const-string v15, "songs"

    .line 280
    .line 281
    invoke-virtual {v7, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v15

    .line 285
    if-nez v15, :cond_e

    .line 286
    .line 287
    const-string v15, "albums"

    .line 288
    .line 289
    invoke-virtual {v7, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v15

    .line 293
    if-eqz v15, :cond_f

    .line 294
    .line 295
    :cond_e
    sget-object v15, LEa/b;->e:Ljava/lang/String;

    .line 296
    .line 297
    if-eqz v15, :cond_f

    .line 298
    .line 299
    const-string v9, "filter[artists]"

    .line 300
    .line 301
    invoke-interface {v14, v9, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    :cond_f
    const-string v9, "PLAYLIST"

    .line 305
    .line 306
    invoke-virtual {v7, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v9

    .line 310
    if-eqz v9, :cond_11

    .line 311
    .line 312
    sget-object v9, LEa/b;->d:Ljava/lang/String;

    .line 313
    .line 314
    if-eqz v9, :cond_11

    .line 315
    .line 316
    const-string v15, "mix"

    .line 317
    .line 318
    invoke-static {v9, v15, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 319
    .line 320
    .line 321
    move-result v9

    .line 322
    if-eqz v9, :cond_11

    .line 323
    .line 324
    sget-object v3, LEa/b;->c:Ljava/lang/String;

    .line 325
    .line 326
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    invoke-static {v3, v15, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 330
    .line 331
    .line 332
    move-result v9

    .line 333
    if-nez v9, :cond_10

    .line 334
    .line 335
    invoke-virtual {v3, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    :cond_10
    const-string v9, " "

    .line 340
    .line 341
    const-string v8, ""

    .line 342
    .line 343
    invoke-static {v3, v9, v8}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    invoke-static {}, Lcom/apple/android/music/utils/i;->a()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v8

    .line 351
    invoke-static {v3, v15, v8}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    const-string v8, "filter[modules]"

    .line 356
    .line 357
    invoke-interface {v14, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move v3, v5

    .line 361
    move v8, v3

    .line 362
    goto :goto_7

    .line 363
    :cond_11
    move/from16 v8, v16

    .line 364
    .line 365
    :goto_7
    if-eqz v3, :cond_13

    .line 366
    .line 367
    const-string v3, "entity"

    .line 368
    .line 369
    invoke-interface {v14, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    goto :goto_8

    .line 373
    :cond_12
    move/from16 v8, v16

    .line 374
    .line 375
    :cond_13
    :goto_8
    sget-object v3, LEa/b;->c:Ljava/lang/String;

    .line 376
    .line 377
    if-eqz v8, :cond_14

    .line 378
    .line 379
    if-eqz v3, :cond_14

    .line 380
    .line 381
    const-string v8, "term"

    .line 382
    .line 383
    invoke-interface {v14, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    :cond_14
    :try_start_1
    sget-object v3, LEa/b;->g:Ljava/lang/String;

    .line 387
    .line 388
    if-eqz v3, :cond_18

    .line 389
    .line 390
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 391
    .line 392
    .line 393
    iput-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v6, v1, LEa/k;->a:LEa/a$a;

    .line 396
    .line 397
    iput-object v13, v1, LEa/k;->b:Ljava/lang/String;

    .line 398
    .line 399
    iput v11, v1, LEa/k;->c:I

    .line 400
    .line 401
    invoke-static {v12, v3, v14, v1}, LKb/b;->a(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    if-ne v0, v2, :cond_15

    .line 406
    .line 407
    goto :goto_d

    .line 408
    :cond_15
    move-object v11, v6

    .line 409
    move-object v3, v13

    .line 410
    :goto_9
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;

    .line 411
    .line 412
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;->getDataList()Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v8

    .line 416
    check-cast v8, Ljava/util/Collection;

    .line 417
    .line 418
    if-eqz v8, :cond_17

    .line 419
    .line 420
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 421
    .line 422
    .line 423
    move-result v8

    .line 424
    if-eqz v8, :cond_16

    .line 425
    .line 426
    goto :goto_a

    .line 427
    :cond_16
    sget-object v3, LEa/b;->a:LEa/b;

    .line 428
    .line 429
    invoke-static {v3, v0, v11, v5}, LEa/b;->f(LEa/b;Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;LEa/b$b;Z)V

    .line 430
    .line 431
    .line 432
    goto :goto_f

    .line 433
    :catch_1
    move-exception v0

    .line 434
    goto :goto_b

    .line 435
    :cond_17
    :goto_a
    sget-object v0, LEa/b;->a:LEa/b;

    .line 436
    .line 437
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 438
    .line 439
    .line 440
    invoke-static {v3, v11}, LEa/b;->k(Ljava/lang/String;LEa/b$b;)V

    .line 441
    .line 442
    .line 443
    goto :goto_f

    .line 444
    :cond_18
    invoke-virtual {v6, v13}, LEa/a$a;->b(Ljava/lang/String;)V
    :try_end_1
    .catch Ltb/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 445
    .line 446
    .line 447
    goto :goto_f

    .line 448
    :catch_2
    sget-object v0, LEa/b;->a:LEa/b;

    .line 449
    .line 450
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v6, v13}, LEa/a$a;->b(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    goto :goto_f

    .line 457
    :goto_b
    const/16 v3, 0x191

    .line 458
    .line 459
    iget v5, v0, Ltb/g;->a:I

    .line 460
    .line 461
    if-ne v5, v3, :cond_1b

    .line 462
    .line 463
    sget-boolean v3, LEa/b;->f:Z

    .line 464
    .line 465
    if-nez v3, :cond_1b

    .line 466
    .line 467
    sput-boolean v16, LEa/b;->f:Z

    .line 468
    .line 469
    sget-object v3, Lja/T;->a:Lja/T;

    .line 470
    .line 471
    iput-object v0, v1, LEa/k;->d:Ljava/lang/Object;

    .line 472
    .line 473
    iput-object v10, v1, LEa/k;->a:LEa/a$a;

    .line 474
    .line 475
    iput-object v10, v1, LEa/k;->b:Ljava/lang/String;

    .line 476
    .line 477
    const/4 v5, 0x5

    .line 478
    iput v5, v1, LEa/k;->c:I

    .line 479
    .line 480
    invoke-virtual {v3, v4, v10, v1}, Lja/T;->g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 485
    .line 486
    if-ne v0, v1, :cond_19

    .line 487
    .line 488
    goto :goto_c

    .line 489
    :cond_19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 490
    .line 491
    :goto_c
    if-ne v0, v2, :cond_1a

    .line 492
    .line 493
    :goto_d
    return-object v2

    .line 494
    :cond_1a
    :goto_e
    sput-object v10, LEa/b;->g:Ljava/lang/String;

    .line 495
    .line 496
    sget-object v0, LEa/b;->a:LEa/b;

    .line 497
    .line 498
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 499
    .line 500
    .line 501
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 502
    .line 503
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    sget-object v0, LEa/b;->h:LUj/d;

    .line 508
    .line 509
    new-instance v3, LEa/k;

    .line 510
    .line 511
    const/4 v8, 0x0

    .line 512
    move-object v5, v7

    .line 513
    move-object v7, v13

    .line 514
    invoke-direct/range {v3 .. v8}, LEa/k;-><init>(Landroid/content/Context;Ljava/lang/String;LEa/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 515
    .line 516
    .line 517
    const/4 v1, 0x3

    .line 518
    invoke-static {v0, v10, v10, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 519
    .line 520
    .line 521
    goto :goto_f

    .line 522
    :cond_1b
    move-object v7, v13

    .line 523
    sget-object v0, LEa/b;->a:LEa/b;

    .line 524
    .line 525
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v6, v7}, LEa/a$a;->b(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    :goto_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 532
    .line 533
    return-object v0
.end method
