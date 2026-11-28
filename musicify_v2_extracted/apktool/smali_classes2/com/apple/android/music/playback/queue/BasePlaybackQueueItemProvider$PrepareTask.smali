.class public final Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "PrepareTask"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;->this$0:Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;->this$0:Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->prepareInternal()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;->this$0:Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-virtual {p0, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
