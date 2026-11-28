.class public final Lcom/apple/android/music/player/y0;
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
    c = "com.apple.android.music.player.MetadataEnrichmentApplicator$enrichSong$2$1"
    f = "MetadataEnrichmentApplicator.kt"
    l = {
        0x80
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/player/w0;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/model/Song;

.field public final synthetic f:LSa/v;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/w0;Ljava/lang/String;Lcom/apple/android/music/model/Song;LSa/v;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/y0;->c:Lcom/apple/android/music/player/w0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/y0;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/y0;->e:Lcom/apple/android/music/model/Song;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/y0;->f:LSa/v;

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
    new-instance v0, Lcom/apple/android/music/player/y0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/y0;->e:Lcom/apple/android/music/model/Song;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/y0;->f:LSa/v;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/y0;->c:Lcom/apple/android/music/player/w0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/y0;->d:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/y0;-><init>(Lcom/apple/android/music/player/w0;Ljava/lang/String;Lcom/apple/android/music/model/Song;LSa/v;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/player/y0;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/y0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/y0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/y0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/player/y0;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/player/y0;->c:Lcom/apple/android/music/player/w0;

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-ne v2, v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/y0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/player/y0;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LNj/G;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/player/y0;->d:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    new-instance v2, Ljava/lang/Long;

    .line 46
    .line 47
    invoke-direct {v2, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/player/y0;->b:Ljava/lang/Object;

    .line 55
    .line 56
    iput v0, p0, Lcom/apple/android/music/player/y0;->a:I

    .line 57
    .line 58
    sget-object v4, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 64
    .line 65
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v2, Ljava/lang/Iterable;

    .line 70
    .line 71
    new-instance v5, Ljava/util/ArrayList;

    .line 72
    .line 73
    const/16 v6, 0xa

    .line 74
    .line 75
    invoke-static {v2, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    check-cast v6, Ljava/lang/Number;

    .line 97
    .line 98
    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    .line 99
    .line 100
    .line 101
    move-result-wide v6

    .line 102
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    new-instance v2, Lkotlin/Pair;

    .line 111
    .line 112
    const-string v6, "fields[albums]"

    .line 113
    .line 114
    const-string v7, "editorialVideo"

    .line 115
    .line 116
    invoke-direct {v2, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v6, Lkotlin/Pair;

    .line 120
    .line 121
    const-string v7, "include[songs]"

    .line 122
    .line 123
    const-string v8, "albums"

    .line 124
    .line 125
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    filled-new-array {v2, v6}, [Lkotlin/Pair;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {v2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    const-string v6, "songs"

    .line 137
    .line 138
    invoke-interface {v4, v6, v5, v2, p0}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-ne v2, v1, :cond_3

    .line 143
    .line 144
    return-object v1

    .line 145
    :cond_3
    move-object v1, p1

    .line 146
    move-object p1, v2

    .line 147
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 148
    .line 149
    sget-object v2, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    sget-object v2, Lcom/apple/android/music/player/w0;->c:Landroid/util/LruCache;

    .line 155
    .line 156
    iget-object v3, p0, Lcom/apple/android/music/player/y0;->e:Lcom/apple/android/music/model/Song;

    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-virtual {v2, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    check-cast v4, Lcom/apple/android/music/player/w0$a;

    .line 167
    .line 168
    sget-object v5, Lbi/y;->a:Lbi/y;

    .line 169
    .line 170
    const/4 v6, 0x0

    .line 171
    if-eqz p1, :cond_7

    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    if-eqz v7, :cond_7

    .line 178
    .line 179
    array-length v8, v7

    .line 180
    move v9, v6

    .line 181
    :goto_2
    if-ge v9, v8, :cond_5

    .line 182
    .line 183
    aget-object v10, v7, v9

    .line 184
    .line 185
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-eqz v11, :cond_4

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_4
    add-int/2addr v9, v0

    .line 201
    goto :goto_2

    .line 202
    :cond_5
    const/4 v10, 0x0

    .line 203
    :goto_3
    if-eqz v10, :cond_7

    .line 204
    .line 205
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideos()Ljava/util/Map;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    if-nez p1, :cond_6

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_6
    move-object v5, p1

    .line 213
    :goto_4
    iput-object v5, v4, Lcom/apple/android/music/player/w0$a;->a:Ljava/util/Map;

    .line 214
    .line 215
    iput-boolean v6, v4, Lcom/apple/android/music/player/w0$a;->b:Z

    .line 216
    .line 217
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideos()Ljava/util/Map;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-eqz p1, :cond_9

    .line 222
    .line 223
    invoke-static {v3, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/model/Song;Ljava/util/Map;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v1}, LNj/H;->g(LNj/G;)Z

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    if-eqz p1, :cond_9

    .line 231
    .line 232
    iget-object p0, p0, Lcom/apple/android/music/player/y0;->f:LSa/v;

    .line 233
    .line 234
    invoke-virtual {p0, v3}, LSa/v;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_7
    if-eqz p1, :cond_8

    .line 239
    .line 240
    iput-object v5, v4, Lcom/apple/android/music/player/w0$a;->a:Ljava/util/Map;

    .line 241
    .line 242
    iput-boolean v6, v4, Lcom/apple/android/music/player/w0$a;->b:Z

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_8
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    invoke-virtual {v2, p0}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    :cond_9
    :goto_5
    sget-object p0, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 253
    .line 254
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    sget-object p0, Lcom/apple/android/music/player/w0;->c:Landroid/util/LruCache;

    .line 258
    .line 259
    invoke-virtual {p0}, Landroid/util/LruCache;->size()I

    .line 260
    .line 261
    .line 262
    invoke-virtual {v3}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 270
    .line 271
    return-object p0
.end method
