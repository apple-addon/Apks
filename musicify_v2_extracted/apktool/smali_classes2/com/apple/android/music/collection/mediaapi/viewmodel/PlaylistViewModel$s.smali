.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUserPlaylistSuggestions(ZZ)Landroidx/lifecycle/MutableLiveData;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getUserPlaylistSuggestions$2"
    f = "PlaylistViewModel.kt"
    l = {
        0x3f3,
        0x76f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

.field public b:Ljava/util/ArrayList;

.field public c:LZj/a;

.field public d:I

.field public final synthetic e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic f:Ljava/util/LinkedHashMap;

.field public final synthetic g:Ljk/B;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->f:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->g:Ljk/B;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->h:Z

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->g:Ljk/B;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->f:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->h:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->d:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->c:LZj/a;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->b:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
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
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMediaApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Lw9/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->d:I

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->f:Ljava/util/LinkedHashMap;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->g:Ljk/B;

    .line 51
    .line 52
    invoke-interface {p1, v1, v4, p0}, Lw9/a;->p(Ljava/util/LinkedHashMap;Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    move-object v1, v5

    .line 69
    :goto_1
    if-eqz v1, :cond_b

    .line 70
    .line 71
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move-object v1, v5

    .line 89
    :goto_2
    if-eqz v1, :cond_b

    .line 90
    .line 91
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->h:Z

    .line 92
    .line 93
    if-eqz v1, :cond_9

    .line 94
    .line 95
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ljava/util/List;

    .line 104
    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    check-cast v1, Ljava/util/Collection;

    .line 108
    .line 109
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_3

    .line 114
    :cond_6
    move-object v1, v5

    .line 115
    :goto_3
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMutex$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)LZj/a;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 120
    .line 121
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->b:Ljava/util/ArrayList;

    .line 122
    .line 123
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->c:LZj/a;

    .line 124
    .line 125
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;->d:I

    .line 126
    .line 127
    invoke-interface {v4, p0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-ne p0, v0, :cond_7

    .line 132
    .line 133
    :goto_4
    return-object v0

    .line 134
    :cond_7
    move-object p0, p1

    .line 135
    move-object v0, v4

    .line 136
    :goto_5
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-eqz p0, :cond_8

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-eqz p0, :cond_8

    .line 147
    .line 148
    invoke-static {p0}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz v1, :cond_8

    .line 153
    .line 154
    invoke-interface {v1, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :catchall_0
    move-exception p0

    .line 159
    goto :goto_7

    .line 160
    :cond_8
    :goto_6
    invoke-interface {v0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    goto :goto_8

    .line 171
    :goto_7
    invoke-interface {v0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    throw p0

    .line 175
    :cond_9
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p1, :cond_a

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-eqz p1, :cond_a

    .line 190
    .line 191
    invoke-static {p1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    :cond_a
    invoke-virtual {p0, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-eqz p0, :cond_b

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->clearSuggestionsData()V

    .line 205
    .line 206
    .line 207
    :cond_b
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object p0
.end method
