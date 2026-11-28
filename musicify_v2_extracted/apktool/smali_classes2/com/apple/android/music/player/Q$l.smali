.class public final Lcom/apple/android/music/player/Q$l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackQueueChanged$1$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/Q;

.field public final synthetic b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field public final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/model/PlayerQueueItem;Ljava/util/List;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/Q;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$l;->a:Lcom/apple/android/music/player/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$l;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$l;->c:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/Q$l;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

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
    new-instance v0, Lcom/apple/android/music/player/Q$l;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/Q$l;->c:Ljava/util/List;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/Q$l;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/Q$l;->a:Lcom/apple/android/music/player/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/Q$l;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/Q$l;-><init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/model/PlayerQueueItem;Ljava/util/List;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance p1, Lcom/apple/android/music/player/Z0;

    .line 7
    .line 8
    invoke-direct {p1}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/Q$l;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 12
    .line 13
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Collection;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/player/Q$l;->c:Ljava/util/List;

    .line 20
    .line 21
    check-cast v1, Ljava/lang/Iterable;

    .line 22
    .line 23
    invoke-static {v1, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 47
    .line 48
    sget-object v3, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/apple/android/music/player/Q$l;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v4, v2}, Lcom/apple/android/music/player/P;->e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iput-object v1, p1, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/player/Q$l;->a:Lcom/apple/android/music/player/Q;

    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lz3/F$c;

    .line 88
    .line 89
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    invoke-interface {v0, v1, v2}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/player/m0;->g()V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 102
    .line 103
    new-instance p1, Landroid/os/Bundle;

    .line 104
    .line 105
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/m0;->j(Landroid/os/Bundle;)V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0
.end method
