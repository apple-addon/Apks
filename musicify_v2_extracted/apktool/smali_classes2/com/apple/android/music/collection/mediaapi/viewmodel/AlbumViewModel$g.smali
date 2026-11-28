.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->submitResponse()V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$submitResponse$2"
    f = "AlbumViewModel.kt"
    l = {
        0x196
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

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
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    :try_start_1
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;->a:I

    .line 35
    .line 36
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 40
    if-ne p0, v0, :cond_2

    .line 41
    .line 42
    return-object v0

    .line 43
    :catch_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-nez p0, :cond_4

    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getResult()Landroidx/lifecycle/H;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance v0, Lkotlin/Pair;

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getSelectedItemSateLiveData$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Ljava/util/Set;

    .line 90
    .line 91
    if-nez v2, :cond_3

    .line 92
    .line 93
    sget-object v2, Lbi/z;->a:Lbi/z;

    .line 94
    .line 95
    :cond_3
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const-string p1, "submitResponse()() Ignoring library album response. Catalog album already submitted.}"

    .line 110
    .line 111
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    invoke-static {p0}, LNj/K;->c(I)V

    .line 116
    .line 117
    .line 118
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :catch_1
    move-exception p0

    .line 122
    throw p0
.end method
