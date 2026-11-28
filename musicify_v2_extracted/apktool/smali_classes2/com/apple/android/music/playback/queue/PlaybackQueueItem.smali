.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/PlayerQueueItem;


# instance fields
.field private final isInQueueSection:Z

.field private final item:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field private final queueId:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->item:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->queueId:J

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->isInQueueSection:Z

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;JZ)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->item:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    iput-wide p2, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->queueId:J

    .line 8
    iput-boolean p4, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->isInQueueSection:Z

    return-void
.end method


# virtual methods
.method public getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->item:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->queueId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public isInQueueSection()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItem;->isInQueueSection:Z

    .line 2
    .line 3
    return p0
.end method
