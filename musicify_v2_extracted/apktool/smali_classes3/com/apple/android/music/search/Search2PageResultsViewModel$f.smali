.class public final Lcom/apple/android/music/search/Search2PageResultsViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/Search2PageResultsViewModel;->fetchEntities(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V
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
    c = "com.apple.android.music.search.Search2PageResultsViewModel$fetchEntities$1"
    f = "Search2PageResultsViewModel.kt"
    l = {
        0x168
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lz9/f;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field public final synthetic d:Lcom/apple/android/music/search/Search2PageResultsViewModel;


# direct methods
.method public constructor <init>(Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/search/Search2PageResultsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz9/f;",
            "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->b:Lz9/f;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->c:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->d:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->c:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->d:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->b:Lz9/f;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;-><init>(Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/search/Search2PageResultsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->d:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->b:Lz9/f;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    iget-object v6, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->c:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-ne v1, v4, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    if-eqz v6, :cond_2

    .line 40
    .line 41
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object p1, v5

    .line 47
    :goto_0
    move-object v1, p1

    .line 48
    check-cast v1, Ljava/util/Collection;

    .line 49
    .line 50
    if-eqz v1, :cond_11

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    goto/16 :goto_8

    .line 59
    .line 60
    :cond_3
    move-object v1, p1

    .line 61
    check-cast v1, Ljava/lang/Iterable;

    .line 62
    .line 63
    new-instance v7, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-eqz v8, :cond_5

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    if-eqz v8, :cond_4

    .line 89
    .line 90
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_5
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    move-object p1, v5

    .line 108
    :goto_2
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    if-eqz p1, :cond_10

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_7

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_7
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    sget-object v8, LIa/g;->d:Ljava/lang/Object;

    .line 127
    .line 128
    iput v4, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$f;->a:I

    .line 129
    .line 130
    invoke-interface {v1, p1, v7, v8, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getEntitiesWithIds(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-ne p1, v0, :cond_8

    .line 135
    .line 136
    return-object v0

    .line 137
    :cond_8
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 138
    .line 139
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    if-eqz p1, :cond_9

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    goto :goto_4

    .line 155
    :cond_9
    move-object p0, v5

    .line 156
    :goto_4
    if-eqz p0, :cond_c

    .line 157
    .line 158
    array-length p0, p0

    .line 159
    if-nez p0, :cond_a

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    if-eqz p0, :cond_b

    .line 167
    .line 168
    invoke-static {p0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    goto :goto_5

    .line 173
    :cond_b
    move-object p0, v5

    .line 174
    :goto_5
    invoke-virtual {v6, p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 175
    .line 176
    .line 177
    :cond_c
    :goto_6
    sget-object p0, Lz9/f;->PLAYLISTS:Lz9/f;

    .line 178
    .line 179
    if-ne v3, p0, :cond_f

    .line 180
    .line 181
    invoke-static {v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getSharedPlaylists(Lcom/apple/android/music/search/Search2PageResultsViewModel;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    if-eqz p0, :cond_f

    .line 186
    .line 187
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-eqz p1, :cond_d

    .line 192
    .line 193
    check-cast p1, Ljava/util/Collection;

    .line 194
    .line 195
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    :cond_d
    if-eqz v5, :cond_e

    .line 200
    .line 201
    check-cast p0, Ljava/util/Collection;

    .line 202
    .line 203
    invoke-interface {v5, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 204
    .line 205
    .line 206
    :cond_e
    invoke-virtual {v6, v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 207
    .line 208
    .line 209
    :cond_f
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-static {v2, p0, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$cacheEntities(Lcom/apple/android/music/search/Search2PageResultsViewModel;Ljava/util/List;Lz9/f;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v2, v6, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$notifyFetchedEntitiesResults(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v2, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$addFetchedSection(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lz9/f;)V

    .line 220
    .line 221
    .line 222
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :cond_10
    :goto_7
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    invoke-static {v2, p0, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$cacheEntities(Lcom/apple/android/music/search/Search2PageResultsViewModel;Ljava/util/List;Lz9/f;)V

    .line 233
    .line 234
    .line 235
    invoke-static {v2, v6, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$notifyFetchedEntitiesResults(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V

    .line 236
    .line 237
    .line 238
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 239
    .line 240
    return-object p0

    .line 241
    :cond_11
    :goto_8
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object p0
.end method
