.class public final Lcom/apple/android/music/search/Search2PageResultsViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/Search2PageResultsViewModel;->refreshSearchResultsData()V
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
    c = "com.apple.android.music.search.Search2PageResultsViewModel$refreshSearchResultsData$1"
    f = "Search2PageResultsViewModel.kt"
    l = {
        0x12f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroidx/lifecycle/MutableLiveData;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/search/Search2PageResultsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->c:Lcom/apple/android/music/search/Search2PageResultsViewModel;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->c:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;-><init>(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->c:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->a:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$isSearchResultsCacheResponseExist(Lcom/apple/android/music/search/Search2PageResultsViewModel;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/search/Search2ViewModel;->getLastSearchedTerm()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/apple/android/music/search/Search2ViewModel;->getLastSearchedTerm()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-static {v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getPageResultsLiveData$p(Lcom/apple/android/music/search/Search2PageResultsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getCachedSearchResultsResponse(Lcom/apple/android/music/search/Search2PageResultsViewModel;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->Companion:Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 53
    .line 54
    invoke-static {v2}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->a:Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    iput v3, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$h;->b:I

    .line 61
    .line 62
    invoke-virtual {v4, v1, v5, p0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->mergeStoreResultsWithLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-ne p0, v0, :cond_2

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_2
    move-object v6, p1

    .line 70
    move-object p1, p0

    .line 71
    move-object p0, v6

    .line 72
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 73
    .line 74
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 75
    .line 76
    new-instance v1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 77
    .line 78
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 79
    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    const/4 p1, 0x0

    .line 88
    :goto_1
    invoke-direct {v3, p1}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;-><init>(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    .line 89
    .line 90
    .line 91
    invoke-direct {v1, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;-><init>(Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v2, p0, v0, v1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$postToLiveData(Lcom/apple/android/music/search/Search2PageResultsViewModel;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2PageResultsViewModel$d;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
