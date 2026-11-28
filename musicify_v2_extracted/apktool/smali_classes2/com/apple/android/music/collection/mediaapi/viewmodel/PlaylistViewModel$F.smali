.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaylistIfNeeded()V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1"
    f = "PlaylistViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 23
    .line 24
    sget-object v2, LXj/b;->b:LXj/b;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;

    .line 27
    .line 28
    invoke-virtual {v2, p0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F$c;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F$c;-><init>(LM6/d;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    invoke-static {v1, p0, v3, v2, v0}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 48
    .line 49
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F$b;

    .line 50
    .line 51
    invoke-direct {v4, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F$a;

    .line 55
    .line 56
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F$a;-><init>(LNj/O;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1, v4, v3, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 60
    .line 61
    .line 62
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
