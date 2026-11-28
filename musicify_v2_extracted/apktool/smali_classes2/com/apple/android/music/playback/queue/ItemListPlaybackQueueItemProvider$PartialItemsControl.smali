.class final Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "PartialItemsControl"
.end annotation


# instance fields
.field private currentRequest:LAh/b;

.field private final isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Z)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->lambda$retrieveAll$0(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->lambda$retrieveAll$1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$retrieveAll$0(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    instance-of v0, p1, Lcom/apple/android/music/model/Playlist;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->setItems(Lcom/apple/android/music/model/Playlist;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->updateDatabase()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 37
    .line 38
    const/4 v0, 0x3

    .line 39
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private synthetic lambda$retrieveAll$1(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public isPartial()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->currentRequest:LAh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAh/b;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->currentRequest:LAh/b;

    .line 12
    .line 13
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->c(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ldc/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 25
    .line 26
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->c(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ldc/a;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iget-object p0, p0, Ldc/a;->a:LUj/d;

    .line 31
    .line 32
    const-string v0, "Provider released"

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-static {p0, v0, v1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public retrieveAll()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "playlist-product"

    .line 20
    .line 21
    const-string v2, "itemIds"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    invoke-static {v0, v1, v2}, Lkb/l;->c(Ljava/util/Collection;Ljava/lang/String;I)LMh/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/apple/android/music/playback/queue/a;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/apple/android/music/playback/queue/a;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lcom/apple/android/music/playback/queue/b;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/apple/android/music/playback/queue/b;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->currentRequest:LAh/b;

    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public setIsPartial(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$PartialItemsControl;->isPartial:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
