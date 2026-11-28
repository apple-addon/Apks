.class Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateItemMetadataTask"
.end annotation


# instance fields
.field final itemPersistentId:J

.field final synthetic this$0:Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->this$0:Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->itemPersistentId:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->this$0:Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->m(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;)Lcom/apple/android/medialibrary/results/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->this$0:Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->m(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;)Lcom/apple/android/medialibrary/results/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->i()[J

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    array-length v1, v0

    .line 24
    const/4 v2, 0x0

    .line 25
    move v3, v2

    .line 26
    :goto_0
    if-ge v3, v1, :cond_3

    .line 27
    .line 28
    aget-wide v4, v0, v3

    .line 29
    .line 30
    iget-wide v6, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->itemPersistentId:J

    .line 31
    .line 32
    cmp-long v4, v4, v6

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask;->this$0:Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 39
    .line 40
    const/4 v0, 0x4

    .line 41
    invoke-virtual {p0, v0, v3, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    :goto_1
    return-void
.end method
