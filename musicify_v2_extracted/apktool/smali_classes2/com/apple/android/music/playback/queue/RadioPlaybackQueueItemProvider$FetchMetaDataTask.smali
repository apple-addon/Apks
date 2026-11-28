.class final Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "FetchMetaDataTask"
.end annotation


# instance fields
.field final adamIdBlob:[B

.field final synthetic this$0:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;[B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;->this$0:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;->adamIdBlob:[B

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;->this$0:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$FetchMetaDataTask;->adamIdBlob:[B

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->h(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;[B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
