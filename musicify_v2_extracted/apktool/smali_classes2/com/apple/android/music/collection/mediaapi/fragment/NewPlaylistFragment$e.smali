.class public final Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;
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
        "Lcom/apple/android/medialibrary/results/c;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$result$1"
    f = "NewPlaylistFragment.kt"
    l = {
        0x15b,
        0x15c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const v1, 0x7f1407f2

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const-string v1, "getString(...)"

    .line 60
    .line 61
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    sget-object v5, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 78
    .line 79
    invoke-interface {v1, v5, p1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 80
    .line 81
    .line 82
    :cond_4
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    sget-object v1, LJ6/f$a;->PLAYLIST_DESCRIPTION:LJ6/f$a;

    .line 93
    .line 94
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistDescription()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-interface {p1, v1, v5}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 103
    .line 104
    .line 105
    :cond_5
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getPlaylistPageController$p(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-eqz p1, :cond_6

    .line 110
    .line 111
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->a:I

    .line 112
    .line 113
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->savePlaylistExpression(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_6

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_6
    :goto_0
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;->a:I

    .line 125
    .line 126
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->savePlaylistSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-ne p0, v0, :cond_7

    .line 131
    .line 132
    :goto_1
    return-object v0

    .line 133
    :cond_7
    return-object p0
.end method
