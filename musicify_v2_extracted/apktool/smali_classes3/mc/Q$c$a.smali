.class public final Lmc/Q$c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/Q$c;->onBrowserConnected(LJ4/x;)V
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
    c = "com.apple.android.music.widget.WidgetHelper$playItem$1$3$onBrowserConnected$1"
    f = "WidgetHelper.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:LJ4/x;

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(LJ4/x;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/x;",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/Q$c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/Q$c$a;->a:LJ4/x;

    .line 2
    .line 3
    iput-object p2, p0, Lmc/Q$c$a;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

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
    new-instance p1, Lmc/Q$c$a;

    .line 2
    .line 3
    iget-object v0, p0, Lmc/Q$c$a;->a:LJ4/x;

    .line 4
    .line 5
    iget-object p0, p0, Lmc/Q$c$a;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lmc/Q$c$a;-><init>(LJ4/x;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lmc/Q$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/Q$c$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/Q$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 7
    .line 8
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 9
    .line 10
    iget-object v0, p0, Lmc/Q$c$a;->a:LJ4/x;

    .line 11
    .line 12
    iget-object p0, p0, Lmc/Q$c$a;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 13
    .line 14
    invoke-static {p1, v0, p0}, Lmc/O;->a(Lmc/O;LJ4/x;Landroid/os/Parcelable;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method
