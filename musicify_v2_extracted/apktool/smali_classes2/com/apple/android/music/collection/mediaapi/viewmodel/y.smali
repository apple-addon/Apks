.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/y;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.SuggestedSongRepo$getSuggestedSongsForPlaylist$1"
    f = "SuggestedSongsRepo.kt"
    l = {
        0x3d,
        0x65
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:Ljava/util/ArrayList;

.field public c:LZj/c;

.field public d:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

.field public final synthetic g:Ljava/util/LinkedHashMap;

.field public final synthetic h:Ljk/B;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/z;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->g:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->h:Ljk/B;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->j:Z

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->h:Ljk/B;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->g:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->j:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/z;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->e:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->c:LZj/c;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->b:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->a:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->f:Lw9/a;

    .line 45
    .line 46
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->e:I

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->g:Ljava/util/LinkedHashMap;

    .line 49
    .line 50
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->h:Ljk/B;

    .line 51
    .line 52
    invoke-interface {p1, v1, v3, p0}, Lw9/a;->p(Ljava/util/LinkedHashMap;Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 60
    .line 61
    if-eqz p1, :cond_9

    .line 62
    .line 63
    sget v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->h:I

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_9

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-static {p1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    move-object p1, v5

    .line 89
    :goto_1
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->j:Z

    .line 90
    .line 91
    if-eqz v1, :cond_5

    .line 92
    .line 93
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->e:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 101
    .line 102
    if-eqz p0, :cond_9

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->clearSuggestionsData()V

    .line 105
    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_5
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Ljava/util/List;

    .line 117
    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    check-cast v1, Ljava/util/Collection;

    .line 121
    .line 122
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    :goto_2
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->a:Ljava/util/ArrayList;

    .line 133
    .line 134
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->b:Ljava/util/ArrayList;

    .line 135
    .line 136
    iget-object v3, v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->d:LZj/c;

    .line 137
    .line 138
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->c:LZj/c;

    .line 139
    .line 140
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 141
    .line 142
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;->e:I

    .line 143
    .line 144
    invoke-virtual {v3, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-ne p0, v0, :cond_7

    .line 149
    .line 150
    :goto_3
    return-object v0

    .line 151
    :cond_7
    move-object p0, p1

    .line 152
    move-object v0, v3

    .line 153
    :goto_4
    if-eqz p0, :cond_8

    .line 154
    .line 155
    :try_start_0
    invoke-interface {v1, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_5

    .line 159
    :catchall_0
    move-exception p0

    .line 160
    goto :goto_6

    .line 161
    :cond_8
    :goto_5
    sget p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->h:I

    .line 162
    .line 163
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 171
    .line 172
    invoke-interface {v0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    goto :goto_7

    .line 176
    :goto_6
    invoke-interface {v0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    throw p0

    .line 180
    :cond_9
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0
.end method
