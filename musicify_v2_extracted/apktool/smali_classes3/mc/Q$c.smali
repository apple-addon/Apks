.class public final Lmc/Q$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/Q$c;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onBrowserConnected(LJ4/x;)V
    .locals 3

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lmc/O;->t:LUj/d;

    .line 7
    .line 8
    new-instance v1, Lmc/Q$c$a;

    .line 9
    .line 10
    iget-object p0, p0, Lmc/Q$c;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, p0, v2}, Lmc/Q$c$a;-><init>(LJ4/x;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method
