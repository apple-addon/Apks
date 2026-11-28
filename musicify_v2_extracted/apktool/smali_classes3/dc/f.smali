.class public final Ldc/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ldc/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldc/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldc/f;->a:Ldc/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Ldc/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ldc/e;

    .line 7
    .line 8
    iget v1, v0, Ldc/e;->d:I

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
    iput v1, v0, Ldc/e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ldc/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ldc/e;-><init>(Ldc/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Ldc/e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Ldc/e;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Ldc/e;->a:Ljava/util/List;

    .line 37
    .line 38
    move-object p3, p1

    .line 39
    check-cast p3, Ljava/util/List;

    .line 40
    .line 41
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    move-object p0, p3

    .line 66
    check-cast p0, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v1, Ljava/util/ArrayList;

    .line 69
    .line 70
    const/16 v3, 0xa

    .line 71
    .line 72
    invoke-static {p0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_4

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 94
    .line 95
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    new-instance p0, Lkotlin/Pair;

    .line 104
    .line 105
    const-string v3, "fields[albums]"

    .line 106
    .line 107
    const-string v4, "editorialVideo"

    .line 108
    .line 109
    invoke-direct {p0, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    new-instance v3, Lkotlin/Pair;

    .line 113
    .line 114
    const-string v4, "include[songs]"

    .line 115
    .line 116
    const-string v5, "albums"

    .line 117
    .line 118
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    filled-new-array {p0, v3}, [Lkotlin/Pair;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    move-object v4, p3

    .line 134
    check-cast v4, Ljava/util/List;

    .line 135
    .line 136
    iput-object v4, v0, Ldc/e;->a:Ljava/util/List;

    .line 137
    .line 138
    iput v2, v0, Ldc/e;->d:I

    .line 139
    .line 140
    check-cast v3, Lw9/Q;

    .line 141
    .line 142
    invoke-virtual {v3, p2, v1, p0, v0}, Lw9/Q;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-ne p0, p1, :cond_5

    .line 147
    .line 148
    return-object p1

    .line 149
    :cond_5
    :goto_2
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 150
    .line 151
    check-cast p3, Ljava/lang/Iterable;

    .line 152
    .line 153
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    :cond_6
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-eqz p2, :cond_a

    .line 162
    .line 163
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    check-cast p2, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 168
    .line 169
    const/4 p3, 0x0

    .line 170
    if-eqz p0, :cond_8

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-eqz v0, :cond_8

    .line 177
    .line 178
    array-length v1, v0

    .line 179
    const/4 v2, 0x0

    .line 180
    move v3, v2

    .line 181
    :goto_4
    if-ge v3, v1, :cond_8

    .line 182
    .line 183
    aget-object v4, v0, v3

    .line 184
    .line 185
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-static {v5, v6, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_7

    .line 198
    .line 199
    move-object p3, v4

    .line 200
    goto :goto_5

    .line 201
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_8
    :goto_5
    if-eqz p3, :cond_9

    .line 205
    .line 206
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideos()Ljava/util/Map;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_9

    .line 211
    .line 212
    sget-object v1, Lcom/apple/android/music/playback/model/Util;->INSTANCE:Lcom/apple/android/music/playback/model/Util;

    .line 213
    .line 214
    invoke-virtual {v1, p2, v0}, Lcom/apple/android/music/playback/model/Util;->applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 215
    .line 216
    .line 217
    :cond_9
    if-eqz p3, :cond_6

    .line 218
    .line 219
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkJoeColors()[Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    if-eqz p3, :cond_6

    .line 224
    .line 225
    sget-object v0, Lcom/apple/android/music/playback/model/Util;->INSTANCE:Lcom/apple/android/music/playback/model/Util;

    .line 226
    .line 227
    invoke-virtual {v0, p2, p3}, Lcom/apple/android/music/playback/model/Util;->applyArtworkJoeColors(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object p0
.end method
