.class public final synthetic Lcom/apple/android/music/player/mediarouter/cast/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->a:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->b:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->c:Z

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->d:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->a:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->b:J

    .line 4
    .line 5
    iget-boolean v3, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->c:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/g;->d:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->c(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
