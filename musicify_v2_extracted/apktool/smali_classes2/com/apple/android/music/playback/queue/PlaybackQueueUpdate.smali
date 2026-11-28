.class public Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;
    }
.end annotation


# instance fields
.field private contentRestrictionsChanged:Z

.field private shuffleModeChanged:Z

.field private final updateType:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEMS_UPDATED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->shuffleModeChanged:Z

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->contentRestrictionsChanged:Z

    return-void
.end method


# virtual methods
.method public getInsertionType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isShuffleModeChanged()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->shuffleModeChanged:Z

    .line 2
    .line 3
    return p0
.end method

.method public setShuffleModeChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->shuffleModeChanged:Z

    .line 2
    .line 3
    return-void
.end method

.method public updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    return-object p0
.end method
