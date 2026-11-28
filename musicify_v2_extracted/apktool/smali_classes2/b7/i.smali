.class public final Lb7/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Lb7/H;

.field public final b:Lw9/a;

.field public final c:Ljava/util/LinkedHashMap;

.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;Lw9/a;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V
    .locals 0

    .line 1
    const-string p1, "mediaItemGenerator"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "mMediaApi"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "homeRecommendationIdsMap"

    .line 12
    .line 13
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "homePlaylistVersionHashMap"

    .line 17
    .line 18
    invoke-static {p5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lb7/i;->a:Lb7/H;

    .line 25
    .line 26
    iput-object p3, p0, Lb7/i;->b:Lw9/a;

    .line 27
    .line 28
    iput-object p4, p0, Lb7/i;->c:Ljava/util/LinkedHashMap;

    .line 29
    .line 30
    iput-object p5, p0, Lb7/i;->d:Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lb7/i;->e:Ljava/util/LinkedHashMap;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 11

    .line 1
    instance-of v0, p2, Lb7/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/c;

    .line 7
    .line 8
    iget v1, v0, Lb7/c;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/c;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/c;-><init>(Lb7/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/c;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/c;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const-string v4, "getString(...)"

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v5, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lb7/c;->d:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object p1, v0, Lb7/c;->c:Landroid/content/Context;

    .line 42
    .line 43
    iget-object v1, v0, Lb7/c;->b:Ljava/util/List;

    .line 44
    .line 45
    check-cast v1, Ljava/util/List;

    .line 46
    .line 47
    iget-object v0, v0, Lb7/c;->a:Lb7/i;

    .line 48
    .line 49
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    move-object v2, p0

    .line 53
    move-object p0, v0

    .line 54
    move-object v6, v1

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object v6, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 79
    .line 80
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-virtual {v6}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    if-eqz v6, :cond_3

    .line 96
    .line 97
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/BagConfig;->getCountryCode()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    move-object v6, v3

    .line 103
    :goto_1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    if-nez v6, :cond_4

    .line 108
    .line 109
    const-string v6, "us"

    .line 110
    .line 111
    :cond_4
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    const v8, 0x7f1407be

    .line 116
    .line 117
    .line 118
    invoke-virtual {v7, v8, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    iput-object p0, v0, Lb7/c;->a:Lb7/i;

    .line 130
    .line 131
    move-object v8, p1

    .line 132
    check-cast v8, Ljava/util/List;

    .line 133
    .line 134
    iput-object v8, v0, Lb7/c;->b:Ljava/util/List;

    .line 135
    .line 136
    iput-object p2, v0, Lb7/c;->c:Landroid/content/Context;

    .line 137
    .line 138
    iput-object v2, v0, Lb7/c;->d:Ljava/util/ArrayList;

    .line 139
    .line 140
    iput v5, v0, Lb7/c;->g:I

    .line 141
    .line 142
    check-cast v7, Lw9/Q;

    .line 143
    .line 144
    invoke-virtual {v7, v6, v0}, Lw9/Q;->t0(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-ne v0, v1, :cond_5

    .line 149
    .line 150
    return-object v1

    .line 151
    :cond_5
    move-object v6, p1

    .line 152
    move-object p1, p2

    .line 153
    move-object p2, v0

    .line 154
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 155
    .line 156
    if-eqz p2, :cond_a

    .line 157
    .line 158
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_a

    .line 163
    .line 164
    array-length v0, v0

    .line 165
    if-nez v0, :cond_6

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_6
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    const/4 v0, 0x0

    .line 173
    if-eqz p2, :cond_7

    .line 174
    .line 175
    aget-object p2, p2, v0

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_7
    move-object p2, v3

    .line 179
    :goto_3
    if-eqz p2, :cond_a

    .line 180
    .line 181
    new-instance v1, Lcom/apple/android/music/model/RadioStation;

    .line 182
    .line 183
    invoke-direct {v1}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    invoke-virtual {v1, v5}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    if-eqz v5, :cond_8

    .line 198
    .line 199
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUrl()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    goto :goto_4

    .line 204
    :cond_8
    move-object v5, v3

    .line 205
    :goto_4
    invoke-virtual {v1, v5}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    if-eqz p2, :cond_9

    .line 213
    .line 214
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    :cond_9
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    iget-object v5, p0, Lb7/i;->a:Lb7/H;

    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    const-string p2, "personalized_radio_station-"

    .line 228
    .line 229
    invoke-static {p2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userFirstName()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    const p2, 0x7f1407bd

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1, p2, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const/16 v10, 0xe0

    .line 260
    .line 261
    const/4 v9, 0x0

    .line 262
    invoke-static/range {v5 .. v10}, Lb7/H;->f(Lb7/H;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lz3/w;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {v2, v0, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    return-object v2

    .line 270
    :cond_a
    :goto_5
    new-instance p0, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 273
    .line 274
    .line 275
    return-object p0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p5, Lb7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lb7/d;

    .line 7
    .line 8
    iget v1, v0, Lb7/d;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lb7/d;-><init>(Lb7/i;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Lb7/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/d;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v5, :cond_1

    .line 37
    .line 38
    iget-object p3, v0, Lb7/d;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p5, LGj/n;

    .line 57
    .line 58
    const-string v2, "-"

    .line 59
    .line 60
    invoke-direct {p5, v2}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    invoke-virtual {p5, v2, p1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ljava/util/Collection;

    .line 69
    .line 70
    new-array p5, v4, [Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {p1, p5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, [Ljava/lang/String;

    .line 77
    .line 78
    array-length p5, p1

    .line 79
    if-ge p5, v2, :cond_3

    .line 80
    .line 81
    goto/16 :goto_4

    .line 82
    .line 83
    :cond_3
    invoke-static {p1}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    check-cast p5, Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {p1}, Lbi/n;->c0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Ljava/lang/String;

    .line 94
    .line 95
    const-string v6, "personalized_radio_station"

    .line 96
    .line 97
    invoke-static {p5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_4

    .line 102
    .line 103
    new-instance p0, Lcom/apple/android/music/model/RadioStation;

    .line 104
    .line 105
    invoke-direct {p0}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance p1, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 112
    .line 113
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :cond_4
    iget-object p0, p0, Lb7/i;->a:Lb7/H;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {p5}, Lb7/H;->j(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_8

    .line 143
    .line 144
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-nez p0, :cond_5

    .line 149
    .line 150
    goto/16 :goto_4

    .line 151
    .line 152
    :cond_5
    sget-object p1, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 153
    .line 154
    invoke-static {v2, p5}, Lb7/b$a;->b(Ljava/lang/String;Ljava/lang/String;)LM6/d;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 159
    .line 160
    invoke-virtual {p0, p1, v3}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    iput-object p3, v0, Lb7/d;->a:Ljava/lang/String;

    .line 165
    .line 166
    iput v5, v0, Lb7/d;->d:I

    .line 167
    .line 168
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p5

    .line 172
    if-ne p5, v1, :cond_6

    .line 173
    .line 174
    return-object v1

    .line 175
    :cond_6
    :goto_1
    const-string p0, "toSuspendable(...)"

    .line 176
    .line 177
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    check-cast p5, Lcom/apple/android/medialibrary/results/l;

    .line 181
    .line 182
    :try_start_0
    invoke-virtual {p5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    if-lez p0, :cond_7

    .line 187
    .line 188
    invoke-virtual {p5, v4}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    if-eqz p0, :cond_7

    .line 193
    .line 194
    new-instance p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 195
    .line 196
    invoke-virtual {p5, v4}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 208
    .line 209
    .line 210
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    goto :goto_2

    .line 212
    :catchall_0
    move-exception p0

    .line 213
    goto :goto_3

    .line 214
    :cond_7
    :goto_2
    invoke-virtual {p5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 215
    .line 216
    .line 217
    return-object v3

    .line 218
    :goto_3
    invoke-virtual {p5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 219
    .line 220
    .line 221
    throw p0

    .line 222
    :cond_8
    :try_start_1
    invoke-static {p5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    const/16 p5, 0x9

    .line 227
    .line 228
    if-ne p0, p5, :cond_9

    .line 229
    .line 230
    new-instance p0, Lcom/apple/android/music/model/RadioStation;

    .line 231
    .line 232
    invoke-direct {p0}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, v2}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance p1, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 239
    .line 240
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    return-object p0

    .line 260
    :cond_9
    new-instance p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 261
    .line 262
    aget-object p1, p1, v5

    .line 263
    .line 264
    filled-new-array {p1}, [Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    invoke-virtual {p0, p4}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 284
    .line 285
    .line 286
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 287
    return-object p0

    .line 288
    :catch_0
    :goto_4
    return-object v3
.end method

.method public final c(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;
    .locals 9

    .line 1
    instance-of v0, p1, Lb7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/e;

    .line 7
    .line 8
    iget v1, v0, Lb7/e;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/e;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/e;-><init>(Lb7/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/e;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/e;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/e;->e:Landroid/os/Bundle;

    .line 37
    .line 38
    iget-object p2, v0, Lb7/e;->d:Ljava/util/Iterator;

    .line 39
    .line 40
    iget-object p3, v0, Lb7/e;->c:Ljava/util/ArrayList;

    .line 41
    .line 42
    iget-object v2, v0, Lb7/e;->b:Ljava/util/List;

    .line 43
    .line 44
    check-cast v2, Ljava/util/List;

    .line 45
    .line 46
    iget-object v4, v0, Lb7/e;->a:Lb7/i;

    .line 47
    .line 48
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v8, v4

    .line 52
    move-object v4, p0

    .line 53
    move-object p0, v8

    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lb7/i;->e:Ljava/util/LinkedHashMap;

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    array-length p2, p1

    .line 78
    new-instance v2, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 81
    .line 82
    .line 83
    :cond_3
    if-eqz p1, :cond_c

    .line 84
    .line 85
    new-instance p2, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v2, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 91
    .line 92
    const/4 v4, 0x5

    .line 93
    invoke-static {v4, v2}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {p1}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    move-object v8, p2

    .line 102
    move-object p2, p1

    .line 103
    move-object p1, p3

    .line 104
    move-object p3, v8

    .line 105
    :cond_4
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_b

    .line 110
    .line 111
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    const/16 v6, 0xb

    .line 122
    .line 123
    if-eq v5, v6, :cond_4

    .line 124
    .line 125
    const/16 v6, 0xc

    .line 126
    .line 127
    if-eq v5, v6, :cond_4

    .line 128
    .line 129
    const/16 v6, 0xf

    .line 130
    .line 131
    if-eq v5, v6, :cond_4

    .line 132
    .line 133
    const/16 v6, 0x10

    .line 134
    .line 135
    if-eq v5, v6, :cond_4

    .line 136
    .line 137
    const/16 v6, 0x1e

    .line 138
    .line 139
    if-eq v5, v6, :cond_4

    .line 140
    .line 141
    const/16 v6, 0x21

    .line 142
    .line 143
    if-eq v5, v6, :cond_4

    .line 144
    .line 145
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    if-nez v6, :cond_5

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_5
    invoke-static {v4}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eqz v6, :cond_6

    .line 157
    .line 158
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    if-eqz v6, :cond_6

    .line 163
    .line 164
    check-cast v6, Lcom/apple/android/medialibrary/library/a;

    .line 165
    .line 166
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-nez v6, :cond_6

    .line 171
    .line 172
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_6
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    const/4 v6, 0x4

    .line 180
    if-ne v5, v6, :cond_8

    .line 181
    .line 182
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    if-eqz v5, :cond_7

    .line 187
    .line 188
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    if-eqz v5, :cond_7

    .line 193
    .line 194
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getVersionHash()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    goto :goto_2

    .line 199
    :cond_7
    const/4 v5, 0x0

    .line 200
    :goto_2
    iget-object v6, p0, Lb7/i;->a:Lb7/H;

    .line 201
    .line 202
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    invoke-static {v4}, Lb7/H;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    iget-object v7, p0, Lb7/i;->d:Ljava/util/LinkedHashMap;

    .line 210
    .line 211
    invoke-interface {v7, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    :cond_8
    iget-object v5, p0, Lb7/i;->a:Lb7/H;

    .line 215
    .line 216
    iput-object p0, v0, Lb7/e;->a:Lb7/i;

    .line 217
    .line 218
    move-object v6, p1

    .line 219
    check-cast v6, Ljava/util/List;

    .line 220
    .line 221
    iput-object v6, v0, Lb7/e;->b:Ljava/util/List;

    .line 222
    .line 223
    iput-object p3, v0, Lb7/e;->c:Ljava/util/ArrayList;

    .line 224
    .line 225
    iput-object p2, v0, Lb7/e;->d:Ljava/util/Iterator;

    .line 226
    .line 227
    iput-object v2, v0, Lb7/e;->e:Landroid/os/Bundle;

    .line 228
    .line 229
    iput v3, v0, Lb7/e;->h:I

    .line 230
    .line 231
    invoke-virtual {v5, v4, v2, p1, v0}, Lb7/H;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    if-ne v4, v1, :cond_9

    .line 236
    .line 237
    return-object v1

    .line 238
    :cond_9
    move-object v8, v2

    .line 239
    move-object v2, p1

    .line 240
    move-object p1, v4

    .line 241
    move-object v4, v8

    .line 242
    :goto_3
    check-cast p1, Lz3/w;

    .line 243
    .line 244
    if-eqz p1, :cond_a

    .line 245
    .line 246
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    :cond_a
    move-object p1, v2

    .line 250
    move-object v2, v4

    .line 251
    goto/16 :goto_1

    .line 252
    .line 253
    :cond_b
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 254
    .line 255
    .line 256
    move-result p0

    .line 257
    if-nez p0, :cond_c

    .line 258
    .line 259
    return-object p3

    .line 260
    :cond_c
    new-instance p0, Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 263
    .line 264
    .line 265
    return-object p0
.end method

.method public final d(Lgi/c;)Ljava/io/Serializable;
    .locals 8

    .line 1
    instance-of v0, p1, Lb7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/f;

    .line 7
    .line 8
    iget v1, v0, Lb7/f;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/f;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/f;-><init>(Lb7/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/f;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/f;->a:Lb7/i;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ljava/util/TimeZone;->getRawOffset()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    int-to-long v4, p1

    .line 77
    sget-object p1, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 78
    .line 79
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 80
    .line 81
    invoke-virtual {p1, v4, v5, v2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    const-wide/16 v6, 0x0

    .line 86
    .line 87
    cmp-long p1, v4, v6

    .line 88
    .line 89
    if-ltz p1, :cond_3

    .line 90
    .line 91
    const-string p1, "+"

    .line 92
    .line 93
    invoke-static {v4, v5, p1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    :goto_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iput-object p0, v0, Lb7/f;->a:Lb7/i;

    .line 115
    .line 116
    iput v3, v0, Lb7/f;->d:I

    .line 117
    .line 118
    invoke-virtual {p0, v2, p1, v0}, Lb7/i;->e(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v1, :cond_4

    .line 123
    .line 124
    return-object v1

    .line 125
    :cond_4
    :goto_2
    check-cast p1, Ljava/util/List;

    .line 126
    .line 127
    if-eqz p1, :cond_5

    .line 128
    .line 129
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    new-instance v1, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 136
    .line 137
    .line 138
    :cond_5
    const/4 v0, 0x0

    .line 139
    const/4 v1, 0x0

    .line 140
    if-eqz p1, :cond_c

    .line 141
    .line 142
    check-cast p1, Ljava/lang/Iterable;

    .line 143
    .line 144
    new-instance v2, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    :cond_6
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_b

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    move-object v5, v4

    .line 164
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 165
    .line 166
    if-eqz v5, :cond_7

    .line 167
    .line 168
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    goto :goto_4

    .line 173
    :cond_7
    move-object v6, v1

    .line 174
    :goto_4
    const-string v7, "recommended-friends"

    .line 175
    .line 176
    invoke-static {v6, v7, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    if-nez v6, :cond_6

    .line 181
    .line 182
    if-eqz v5, :cond_8

    .line 183
    .line 184
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    goto :goto_5

    .line 189
    :cond_8
    move-object v6, v1

    .line 190
    :goto_5
    const-string v7, "your-favorites"

    .line 191
    .line 192
    invoke-static {v6, v7, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    if-nez v6, :cond_6

    .line 197
    .line 198
    if-eqz v5, :cond_9

    .line 199
    .line 200
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    goto :goto_6

    .line 205
    :cond_9
    move-object v6, v1

    .line 206
    :goto_6
    const-string v7, "concerts-for-you"

    .line 207
    .line 208
    invoke-static {v6, v7, v0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    if-nez v6, :cond_6

    .line 213
    .line 214
    if-eqz v5, :cond_a

    .line 215
    .line 216
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    if-eqz v5, :cond_a

    .line 221
    .line 222
    const-string v6, "concerts"

    .line 223
    .line 224
    invoke-static {v5, v6, v0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-ne v5, v3, :cond_a

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_a
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_b
    invoke-static {v2}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    goto :goto_7

    .line 240
    :cond_c
    move-object p1, v1

    .line 241
    :goto_7
    iget-object v2, p0, Lb7/i;->e:Ljava/util/LinkedHashMap;

    .line 242
    .line 243
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->clear()V

    .line 244
    .line 245
    .line 246
    if-eqz p1, :cond_11

    .line 247
    .line 248
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    :cond_d
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    if-eqz v3, :cond_11

    .line 257
    .line 258
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 263
    .line 264
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    if-eqz v4, :cond_e

    .line 269
    .line 270
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    if-eqz v4, :cond_e

    .line 275
    .line 276
    check-cast v4, Ljava/lang/Iterable;

    .line 277
    .line 278
    invoke-static {v4, v0}, Lbi/v;->Y(Ljava/lang/Iterable;I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 283
    .line 284
    goto :goto_9

    .line 285
    :cond_e
    move-object v4, v1

    .line 286
    :goto_9
    if-eqz v4, :cond_f

    .line 287
    .line 288
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    goto :goto_a

    .line 293
    :cond_f
    move-object v4, v1

    .line 294
    :goto_a
    if-eqz v4, :cond_d

    .line 295
    .line 296
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    if-eqz v3, :cond_10

    .line 301
    .line 302
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 303
    .line 304
    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    const-string v5, "toLowerCase(...)"

    .line 309
    .line 310
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    const-string v5, " "

    .line 314
    .line 315
    const-string v6, "_"

    .line 316
    .line 317
    invoke-static {v3, v5, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    goto :goto_b

    .line 322
    :cond_10
    move-object v3, v1

    .line 323
    :goto_b
    iget-object v5, p0, Lb7/i;->e:Ljava/util/LinkedHashMap;

    .line 324
    .line 325
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_11
    new-instance p0, Ljava/util/ArrayList;

    .line 330
    .line 331
    if-eqz p1, :cond_12

    .line 332
    .line 333
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 334
    .line 335
    .line 336
    invoke-static {p1, p0}, Lbi/v;->J0(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 337
    .line 338
    .line 339
    goto :goto_c

    .line 340
    :cond_12
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 341
    .line 342
    .line 343
    :goto_c
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 344
    .line 345
    .line 346
    return-object p0
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 14

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    instance-of v1, v0, Lb7/g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lb7/g;

    .line 9
    .line 10
    iget v2, v1, Lb7/g;->c:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lb7/g;->c:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lb7/g;

    .line 23
    .line 24
    invoke-direct {v1, p0, v0}, Lb7/g;-><init>(Lb7/i;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, Lb7/g;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lb7/g;->c:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v5, Lkotlin/Pair;

    .line 54
    .line 55
    const-string v0, "name"

    .line 56
    .line 57
    const-string v3, "listen-now"

    .line 58
    .line 59
    invoke-direct {v5, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    new-instance v6, Lkotlin/Pair;

    .line 63
    .line 64
    const-string v0, "l"

    .line 65
    .line 66
    invoke-direct {v6, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance v7, Lkotlin/Pair;

    .line 70
    .line 71
    const-string v0, "platform"

    .line 72
    .line 73
    const-string v3, "android"

    .line 74
    .line 75
    invoke-direct {v7, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v8, Lkotlin/Pair;

    .line 79
    .line 80
    const-string v0, "timezone"

    .line 81
    .line 82
    move-object/from16 v3, p2

    .line 83
    .line 84
    invoke-direct {v8, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    new-instance v9, Lkotlin/Pair;

    .line 88
    .line 89
    const-string v0, "relate[editorial-items]"

    .line 90
    .line 91
    const-string v3, "contents"

    .line 92
    .line 93
    invoke-direct {v9, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance v10, Lkotlin/Pair;

    .line 97
    .line 98
    const-string v0, "include"

    .line 99
    .line 100
    const-string v3, "catalog"

    .line 101
    .line 102
    invoke-direct {v10, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    new-instance v11, Lkotlin/Pair;

    .line 106
    .line 107
    const-string v0, "with"

    .line 108
    .line 109
    const-string v3, "library,friendsMix,social"

    .line 110
    .line 111
    invoke-direct {v11, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    new-instance v12, Lkotlin/Pair;

    .line 115
    .line 116
    const-string v0, "extend"

    .line 117
    .line 118
    const-string v3, "editorialArtwork,editorialCard,editorialVideo"

    .line 119
    .line 120
    invoke-direct {v12, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    new-instance v13, Lkotlin/Pair;

    .line 124
    .line 125
    const-string v0, "extend[playlists]"

    .line 126
    .line 127
    const-string v3, "artistNames"

    .line 128
    .line 129
    invoke-direct {v13, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    filled-new-array/range {v5 .. v13}, [Lkotlin/Pair;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iput v4, v1, Lb7/g;->c:I

    .line 141
    .line 142
    iget-object p0, p0, Lb7/i;->b:Lw9/a;

    .line 143
    .line 144
    invoke-interface {p0, v0, v1}, Lw9/a;->b(Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-ne v0, v2, :cond_3

    .line 149
    .line 150
    return-object v2

    .line 151
    :cond_3
    :goto_1
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 152
    .line 153
    const/4 p0, 0x0

    .line 154
    if-eqz v0, :cond_6

    .line 155
    .line 156
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-eqz v0, :cond_6

    .line 161
    .line 162
    new-instance v1, Ljava/util/ArrayList;

    .line 163
    .line 164
    array-length v2, v0

    .line 165
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 166
    .line 167
    .line 168
    array-length v2, v0

    .line 169
    const/4 v3, 0x0

    .line 170
    :goto_2
    if-ge v3, v2, :cond_5

    .line 171
    .line 172
    aget-object v4, v0, v3

    .line 173
    .line 174
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 175
    .line 176
    if-eqz v5, :cond_4

    .line 177
    .line 178
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_4
    move-object v4, p0

    .line 182
    :goto_3
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    add-int/lit8 v3, v3, 0x1

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_5
    return-object v1

    .line 189
    :cond_6
    return-object p0
.end method

.method public final f(ILgi/c;Ljava/util/List;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    instance-of v4, v2, Lb7/h;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v2

    .line 14
    check-cast v4, Lb7/h;

    .line 15
    .line 16
    iget v5, v4, Lb7/h;->f:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lb7/h;->f:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lb7/h;

    .line 29
    .line 30
    invoke-direct {v4, v0, v2}, Lb7/h;-><init>(Lb7/i;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v2, v4, Lb7/h;->d:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lb7/h;->f:I

    .line 38
    .line 39
    const-string v7, "_"

    .line 40
    .line 41
    const-string v8, " "

    .line 42
    .line 43
    const/4 v9, 0x3

    .line 44
    const/4 v10, 0x2

    .line 45
    const/4 v11, 0x1

    .line 46
    if-eqz v6, :cond_4

    .line 47
    .line 48
    if-eq v6, v11, :cond_3

    .line 49
    .line 50
    if-eq v6, v10, :cond_2

    .line 51
    .line 52
    if-ne v6, v9, :cond_1

    .line 53
    .line 54
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-object v2

    .line 58
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    iget-object v0, v4, Lb7/h;->c:Ljava/util/ArrayList;

    .line 67
    .line 68
    iget-object v1, v4, Lb7/h;->b:Ljava/util/List;

    .line 69
    .line 70
    check-cast v1, Ljava/util/List;

    .line 71
    .line 72
    iget-object v3, v4, Lb7/h;->a:Lb7/i;

    .line 73
    .line 74
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    move-object v10, v1

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    iget-object v0, v4, Lb7/h;->b:Ljava/util/List;

    .line 80
    .line 81
    check-cast v0, Ljava/util/List;

    .line 82
    .line 83
    iget-object v1, v4, Lb7/h;->a:Lb7/i;

    .line 84
    .line 85
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v3, v0

    .line 89
    move-object v0, v1

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-lt v1, v2, :cond_b

    .line 102
    .line 103
    iput-object v0, v4, Lb7/h;->a:Lb7/i;

    .line 104
    .line 105
    move-object v1, v3

    .line 106
    check-cast v1, Ljava/util/List;

    .line 107
    .line 108
    iput-object v1, v4, Lb7/h;->b:Ljava/util/List;

    .line 109
    .line 110
    iput v11, v4, Lb7/h;->f:I

    .line 111
    .line 112
    invoke-virtual {v0, v4}, Lb7/i;->d(Lgi/c;)Ljava/io/Serializable;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-ne v2, v5, :cond_5

    .line 117
    .line 118
    goto/16 :goto_6

    .line 119
    .line 120
    :cond_5
    :goto_1
    move-object v1, v2

    .line 121
    check-cast v1, Ljava/util/ArrayList;

    .line 122
    .line 123
    iput-object v0, v4, Lb7/h;->a:Lb7/i;

    .line 124
    .line 125
    move-object v2, v3

    .line 126
    check-cast v2, Ljava/util/List;

    .line 127
    .line 128
    iput-object v2, v4, Lb7/h;->b:Ljava/util/List;

    .line 129
    .line 130
    iput-object v1, v4, Lb7/h;->c:Ljava/util/ArrayList;

    .line 131
    .line 132
    iput v10, v4, Lb7/h;->f:I

    .line 133
    .line 134
    invoke-virtual {v0, v3, v4}, Lb7/i;->a(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-ne v2, v5, :cond_6

    .line 139
    .line 140
    goto/16 :goto_6

    .line 141
    .line 142
    :cond_6
    move-object v10, v3

    .line 143
    move-object v3, v0

    .line 144
    move-object v0, v1

    .line 145
    :goto_2
    check-cast v2, Ljava/util/ArrayList;

    .line 146
    .line 147
    new-instance v1, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    :cond_7
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-eqz v2, :cond_a

    .line 164
    .line 165
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 170
    .line 171
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    if-eqz v12, :cond_7

    .line 176
    .line 177
    invoke-static {v12}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_8

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_8
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 185
    .line 186
    invoke-virtual {v12, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    const-string v5, "toLowerCase(...)"

    .line 191
    .line 192
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v4, v8, v7}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    iget-object v4, v3, Lb7/i;->a:Lb7/H;

    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    const/4 v9, 0x0

    .line 205
    const/4 v13, 0x2

    .line 206
    const/4 v14, 0x2

    .line 207
    const/4 v15, 0x0

    .line 208
    const/16 v16, 0x0

    .line 209
    .line 210
    invoke-static/range {v9 .. v16}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    if-eqz v2, :cond_9

    .line 219
    .line 220
    iget-object v5, v3, Lb7/i;->c:Ljava/util/LinkedHashMap;

    .line 221
    .line 222
    invoke-interface {v5, v11, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :cond_9
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_a
    return-object v1

    .line 230
    :cond_b
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, Ljava/lang/String;

    .line 235
    .line 236
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    if-ne v1, v6, :cond_c

    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_c
    new-instance v6, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    move-object v2, v3

    .line 249
    check-cast v2, Ljava/lang/Iterable;

    .line 250
    .line 251
    add-int/2addr v1, v11

    .line 252
    invoke-static {v2, v1}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_d

    .line 265
    .line 266
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    check-cast v2, Ljava/lang/String;

    .line 271
    .line 272
    const-string v10, "/"

    .line 273
    .line 274
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_d
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    const-string v2, "compile(...)"

    .line 286
    .line 287
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-virtual {v1, v8}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    const-string v2, "replaceAll(...)"

    .line 299
    .line 300
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :goto_5
    iput v9, v4, Lb7/h;->f:I

    .line 311
    .line 312
    invoke-virtual {v0, v4, v2, v3}, Lb7/i;->c(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    if-ne v0, v5, :cond_e

    .line 317
    .line 318
    :goto_6
    return-object v5

    .line 319
    :cond_e
    return-object v0
.end method
