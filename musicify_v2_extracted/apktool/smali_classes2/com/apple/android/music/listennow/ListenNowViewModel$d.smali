.class public final Lcom/apple/android/music/listennow/ListenNowViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowViewModel;->loadRecommendations(Z)Landroidx/lifecycle/H;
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
    c = "com.apple.android.music.listennow.ListenNowViewModel$loadRecommendations$1"
    f = "ListenNowViewModel.kt"
    l = {
        0xe1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/android/music/listennow/ListenNowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->d:Z

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->e:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->d:Z

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->e:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/listennow/ListenNowViewModel$d;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->c:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->c:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v1, p1

    .line 34
    check-cast v1, LNj/G;

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 37
    .line 38
    const-string v3, "listen-now"

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-direct {p1, v4, v3, v2, v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 45
    .line 46
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v3, Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-direct {v3, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {v3}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v3, Ljava/lang/Integer;

    .line 67
    .line 68
    const/16 v4, 0x8

    .line 69
    .line 70
    invoke-direct {v3, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-static {v3}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget-object v3, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->c:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 90
    .line 91
    iput v2, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->b:I

    .line 92
    .line 93
    invoke-virtual {v3, p0}, Lcom/apple/android/music/listennow/RecommendationHelper;->b(Lgi/c;)Ljava/io/Serializable;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-ne v3, v0, :cond_2

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_2
    move-object v0, p1

    .line 101
    move-object p1, v3

    .line 102
    :goto_0
    check-cast p1, Ljava/util/Map;

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->shouldEmitExpiredResponse(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-boolean v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->d:Z

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forceRefresh(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-interface {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$d;->e:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 140
    .line 141
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsSources$p(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/util/Set;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    new-instance v2, Lcom/apple/android/music/listennow/V;

    .line 153
    .line 154
    invoke-direct {v2, v1, p0, p1}, Lcom/apple/android/music/listennow/V;-><init>(LNj/G;Lcom/apple/android/music/listennow/ListenNowViewModel;Landroidx/lifecycle/H;)V

    .line 155
    .line 156
    .line 157
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowViewModel$sam$androidx_lifecycle_Observer$0;

    .line 158
    .line 159
    invoke-direct {p0, v2}, Lcom/apple/android/music/listennow/ListenNowViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, p1, p0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0
.end method
