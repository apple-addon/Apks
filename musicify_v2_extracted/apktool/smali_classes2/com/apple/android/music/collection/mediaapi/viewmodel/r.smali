.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/r;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$2$2"
    f = "PlaylistViewModel.kt"
    l = {
        0x281
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->d:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->d:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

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
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    :goto_0
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->a:I

    .line 47
    .line 48
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_3
    :goto_1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;->d:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 79
    .line 80
    invoke-static {v2, v3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$submitPlaylistResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const-string p1, "Skipping library response - catalog already submitted"

    .line 89
    .line 90
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-static {p0}, LNj/K;->c(I)V

    .line 95
    .line 96
    .line 97
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
