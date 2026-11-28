.class final Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForMediaLibraryToBeInitialized()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $mediaLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field final synthetic this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->$mediaLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 3

    const-string v0, "mediaLibraryState"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->$mediaLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary;

    invoke-interface {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->r()Z

    move-result v0

    .line 3
    sget-object v1, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->Companion:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;

    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;->getTAG()Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForQueryResults()V

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    invoke-static {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->access$getStateObserverDisposable$p(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)LAh/b;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-interface {p0}, LAh/b;->dispose()V

    return-void

    .line 7
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    if-ne v0, p1, :cond_1

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    iget-object p1, p1, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 9
    new-instance v0, Ljava/io/IOException;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Media library encountered an error"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    const/4 v1, 0x2

    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    invoke-static {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->access$getStateObserverDisposable$p(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)LAh/b;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-interface {p0}, LAh/b;->dispose()V

    :cond_1
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;->accept(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    return-void
.end method
