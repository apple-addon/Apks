.class final Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForMediaLibraryToBeInstantiated()V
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
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;->accept(Z)V

    return-void
.end method

.method public final accept(Z)V
    .locals 2

    .line 2
    sget-object v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->Companion:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;

    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;->getTAG()Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    invoke-static {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->access$waitForMediaLibraryToBeInitialized(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V

    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;->this$0:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;

    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 5
    new-instance p1, Ljava/io/IOException;

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ERROR Invalid Media library Instance"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    const/4 v0, 0x2

    .line 6
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method
