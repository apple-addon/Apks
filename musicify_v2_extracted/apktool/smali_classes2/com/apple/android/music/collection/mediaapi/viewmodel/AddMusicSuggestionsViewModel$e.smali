.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedSongsForPlaylist()Landroidx/lifecycle/MutableLiveData;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getSuggestedSongsForPlaylist$1"
    f = "AddMusicSuggestionsViewModel.kt"
    l = {
        0xcd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljk/B;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

.field public final synthetic d:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/LinkedHashMap;Ljk/B;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->b:Ljk/B;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->d:Ljava/util/LinkedHashMap;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->b:Ljk/B;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/LinkedHashMap;Ljk/B;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->b:Ljk/B;

    .line 28
    .line 29
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getMediaApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Lw9/a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->a:I

    .line 34
    .line 35
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$e;->d:Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    invoke-interface {v1, v3, p1, p0}, Lw9/a;->p(Ljava/util/LinkedHashMap;Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    invoke-static {p0}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const/4 p0, 0x0

    .line 79
    :goto_1
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->clearSuggestionsData()V

    .line 89
    .line 90
    .line 91
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
