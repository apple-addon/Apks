.class Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;
.super Lcom/apple/android/music/playback/player/BaseMediaPlayerListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MediaPlayerListenerImpl"
.end annotation


# instance fields
.field private final mediaSourceRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerListener;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->mediaSourceRef:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->c(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)I

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->c(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 p2, 0x1

    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->mediaSourceRef:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 23
    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    if-ltz p3, :cond_2

    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->b(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 2
    .line 3
    invoke-static {p1, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->d(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;I)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;->mediaSourceRef:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->b(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 22
    .line 23
    .line 24
    return-void
.end method
