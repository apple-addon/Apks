.class Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MsgPrepareArgs"
.end annotation


# instance fields
.field playWhenReady:Z

.field playbackQueueInsertionType:I

.field queueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field startPlaybackPosition:I

.field final synthetic this$0:Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;


# direct methods
.method private constructor <init>(Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->this$0:Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;-><init>(Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;)V

    return-void
.end method
