.class public final Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->loadSocialBadgingMap()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
    c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$loadSocialBadgingMap$1"
    f = "SocialBadgingViewModel.kt"
    l = {
        0x57,
        0x5d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->c:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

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
    new-instance v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->c:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->c:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x2

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, LNj/G;

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, LNj/G;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v1, p1

    .line 45
    check-cast v1, LNj/G;

    .line 46
    .line 47
    iput-object v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 48
    .line 49
    iput v3, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->a:I

    .line 50
    .line 51
    invoke-static {p0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_4
    invoke-static {}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMMediaApi(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Lw9/a;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    iput-object v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->b:Ljava/lang/Object;

    .line 89
    .line 90
    iput v4, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;->a:I

    .line 91
    .line 92
    invoke-interface {v3, p1, p0}, Lw9/a;->A(Ljava/lang/String;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_5

    .line 97
    .line 98
    :goto_1
    return-object v0

    .line 99
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;

    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    if-eqz p1, :cond_d

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_d

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;->getBadgingMap()Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_d

    .line 115
    .line 116
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {p1}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 129
    .line 130
    .line 131
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMProfileIdToAdamIdsBackMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 136
    .line 137
    .line 138
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Ljava/lang/Iterable;

    .line 143
    .line 144
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_c

    .line 157
    .line 158
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Ljava/util/Map$Entry;

    .line 163
    .line 164
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    check-cast v4, Ljava/util/List;

    .line 173
    .line 174
    if-eqz v4, :cond_7

    .line 175
    .line 176
    check-cast v4, Ljava/lang/Iterable;

    .line 177
    .line 178
    const/16 v5, 0xa

    .line 179
    .line 180
    invoke-static {v4, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    invoke-static {v5}, Lbi/G;->n(I)I

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    const/16 v6, 0x10

    .line 189
    .line 190
    if-ge v5, v6, :cond_6

    .line 191
    .line 192
    move v5, v6

    .line 193
    :cond_6
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 194
    .line 195
    invoke-direct {v6, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-eqz v5, :cond_8

    .line 207
    .line 208
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    check-cast v5, Lcom/apple/android/music/utils/t0;

    .line 213
    .line 214
    iget-object v7, v5, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v7, Ljava/lang/String;

    .line 217
    .line 218
    iget-object v5, v5, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 219
    .line 220
    check-cast v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 221
    .line 222
    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_7
    move-object v6, p0

    .line 227
    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    .line 228
    .line 229
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    check-cast v5, [Ljava/lang/Object;

    .line 237
    .line 238
    array-length v7, v5

    .line 239
    const/4 v8, 0x0

    .line 240
    :goto_5
    if-ge v8, v7, :cond_b

    .line 241
    .line 242
    aget-object v9, v5, v8

    .line 243
    .line 244
    check-cast v9, Ljava/lang/String;

    .line 245
    .line 246
    new-instance v10, Lcom/apple/android/music/utils/t0;

    .line 247
    .line 248
    if-eqz v6, :cond_9

    .line 249
    .line 250
    invoke-interface {v6, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v11

    .line 254
    check-cast v11, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_9
    move-object v11, p0

    .line 258
    :goto_6
    invoke-direct {v10, v11, v9}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMProfileIdToAdamIdsBackMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v11

    .line 272
    if-nez v11, :cond_a

    .line 273
    .line 274
    new-instance v11, Ljava/util/ArrayList;

    .line 275
    .line 276
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 277
    .line 278
    .line 279
    invoke-interface {v10, v9, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    :cond_a
    check-cast v11, Ljava/util/List;

    .line 283
    .line 284
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    invoke-interface {v11, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    add-int/lit8 v8, v8, 0x1

    .line 292
    .line 293
    goto :goto_5

    .line 294
    :cond_b
    new-instance v5, Lkotlin/Pair;

    .line 295
    .line 296
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    goto/16 :goto_3

    .line 315
    .line 316
    :cond_c
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingResult(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 321
    .line 322
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 323
    .line 324
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-direct {v0, v1, v2, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    goto :goto_7

    .line 335
    :cond_d
    new-instance v0, Ljava/lang/Exception;

    .line 336
    .line 337
    if-eqz p1, :cond_e

    .line 338
    .line 339
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    :cond_e
    new-instance p1, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    const-string v1, "Unable to find a badging map in the response: "

    .line 346
    .line 347
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-static {}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingResult(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 371
    .line 372
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 373
    .line 374
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 375
    .line 376
    invoke-direct {p1, v1, v2, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    return-object p0
.end method
