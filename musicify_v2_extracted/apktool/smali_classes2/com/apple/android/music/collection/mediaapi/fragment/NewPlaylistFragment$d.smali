.class public final Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->savePlaylist()V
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
    c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$1"
    f = "NewPlaylistFragment.kt"
    l = {
        0x162,
        0x16b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

.field public b:I

.field public final synthetic c:LNj/O;

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;


# direct methods
.method public constructor <init>(LNj/O;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->c:LNj/O;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->d:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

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
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->c:LNj/O;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->d:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;-><init>(LNj/O;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->d:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 31
    .line 32
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->c:LNj/O;

    .line 42
    .line 43
    invoke-virtual {p1}, LNj/x0;->isActive()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_5

    .line 48
    .line 49
    :try_start_1
    invoke-virtual {v2, v5}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 50
    .line 51
    .line 52
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 53
    .line 54
    iput v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->b:I

    .line 55
    .line 56
    invoke-virtual {p1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    move-object p0, v2

    .line 64
    :goto_0
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 65
    .line 66
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$onPlaylistSaveFinished(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/medialibrary/results/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_7

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_4

    .line 79
    :goto_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 86
    .line 87
    .line 88
    :cond_4
    throw p0

    .line 89
    :cond_5
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 90
    .line 91
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;->b:I

    .line 92
    .line 93
    invoke-virtual {p1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_6

    .line 98
    .line 99
    :goto_2
    return-object v0

    .line 100
    :cond_6
    :goto_3
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 101
    .line 102
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$onPlaylistSaveFinished(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/medialibrary/results/c;)V

    .line 103
    .line 104
    .line 105
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method
