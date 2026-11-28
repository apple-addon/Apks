.class public final synthetic Lcom/apple/android/music/listennow/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowViewModel;

.field public final synthetic c:Landroidx/lifecycle/H;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lcom/apple/android/music/listennow/ListenNowViewModel;Landroidx/lifecycle/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/V;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/V;->b:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/V;->c:Landroidx/lifecycle/H;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/listennow/V;->b:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz p1, :cond_5

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-eqz v3, :cond_5

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    array-length v4, v3

    .line 19
    new-instance v5, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    :goto_0
    if-ge v6, v4, :cond_1

    .line 26
    .line 27
    aget-object v7, v3, v6

    .line 28
    .line 29
    const-string v8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation"

    .line 30
    .line 31
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 35
    .line 36
    const-string v8, "recently-played"

    .line 37
    .line 38
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_0

    .line 47
    .line 48
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    sget-object v8, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    iput-object v9, v8, Lcom/apple/android/music/listennow/RecommendationHelper;->a:Ljava/lang/String;

    .line 65
    .line 66
    :cond_0
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    add-int/2addr v6, v0

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_2

    .line 76
    .line 77
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 82
    .line 83
    sget-object v6, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 84
    .line 85
    invoke-direct {v4, v6, v5, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_a

    .line 92
    .line 93
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_3

    .line 98
    .line 99
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAccount()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    move-object v3, v2

    .line 105
    :goto_1
    const-string v4, "OnboardingRequired"

    .line 106
    .line 107
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_4

    .line 112
    .line 113
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    new-instance v5, Lcom/apple/android/music/common/T0;

    .line 118
    .line 119
    sget-object v6, Lcom/apple/android/music/common/U0;->NONE:Lcom/apple/android/music/common/U0;

    .line 120
    .line 121
    new-instance v7, Lcom/apple/android/music/listennow/W;

    .line 122
    .line 123
    invoke-direct {v7, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-direct {v5, v6, v2, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_a

    .line 133
    .line 134
    :cond_4
    new-instance v3, Ljava/lang/Throwable;

    .line 135
    .line 136
    const-string v4, "Recommendations response is empty!"

    .line 137
    .line 138
    invoke-direct {v3, v4}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    new-instance v5, Lcom/apple/android/music/common/T0;

    .line 149
    .line 150
    sget-object v6, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 151
    .line 152
    invoke-direct {v5, v6, v2, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_a

    .line 159
    .line 160
    :cond_5
    new-instance v3, Ljava/lang/Exception;

    .line 161
    .line 162
    if-eqz p1, :cond_6

    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    goto :goto_2

    .line 169
    :cond_6
    move-object v4, v2

    .line 170
    :goto_2
    if-eqz p1, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    if-eqz v5, :cond_7

    .line 177
    .line 178
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Error;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_7
    move-object v5, v2

    .line 186
    :goto_3
    new-instance v6, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    const-string v7, "Unable to find Recommendations in the response: "

    .line 189
    .line 190
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string v4, "   Error: "

    .line 197
    .line 198
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-direct {v3, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    if-eqz p1, :cond_d

    .line 218
    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    if-eqz v4, :cond_d

    .line 224
    .line 225
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Error;

    .line 230
    .line 231
    if-eqz v4, :cond_d

    .line 232
    .line 233
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    if-nez v4, :cond_8

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_8
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    const/16 v6, 0x1f4

    .line 245
    .line 246
    if-eq v5, v6, :cond_c

    .line 247
    .line 248
    :goto_4
    if-nez v4, :cond_9

    .line 249
    .line 250
    goto :goto_5

    .line 251
    :cond_9
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    const/16 v6, 0x198

    .line 256
    .line 257
    if-eq v5, v6, :cond_c

    .line 258
    .line 259
    :goto_5
    if-nez v4, :cond_a

    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_a
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    const/16 v5, 0x1f8

    .line 267
    .line 268
    if-ne v4, v5, :cond_b

    .line 269
    .line 270
    goto :goto_7

    .line 271
    :cond_b
    :goto_6
    sget-object v4, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 272
    .line 273
    goto :goto_8

    .line 274
    :cond_c
    :goto_7
    sget-object v4, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 275
    .line 276
    :goto_8
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    new-instance v6, Lcom/apple/android/music/common/T0;

    .line 281
    .line 282
    invoke-direct {v6, v4, v2, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v5, v6}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    goto :goto_a

    .line 289
    :cond_d
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    new-instance v5, Lcom/apple/android/music/common/T0;

    .line 294
    .line 295
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$canLoadContent(Lcom/apple/android/music/listennow/ListenNowViewModel;)Z

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    if-eqz v6, :cond_e

    .line 300
    .line 301
    sget-object v6, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 302
    .line 303
    goto :goto_9

    .line 304
    :cond_e
    sget-object v6, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 305
    .line 306
    :goto_9
    invoke-direct {v5, v6, v2, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    :goto_a
    if-eqz p1, :cond_f

    .line 313
    .line 314
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 315
    .line 316
    .line 317
    move-result p1

    .line 318
    if-ne p1, v0, :cond_f

    .line 319
    .line 320
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    iget-object p0, p0, Lcom/apple/android/music/listennow/V;->c:Landroidx/lifecycle/H;

    .line 325
    .line 326
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 327
    .line 328
    .line 329
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsSources$p(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/util/Set;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    invoke-interface {p1, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    :cond_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 337
    .line 338
    return-object p0
.end method
