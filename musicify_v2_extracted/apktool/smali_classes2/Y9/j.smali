.class public final synthetic LY9/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/player/X$a;


# instance fields
.field public final synthetic a:LY9/f;

.field public final synthetic b:Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;


# direct methods
.method public synthetic constructor <init>(LY9/f;Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY9/j;->a:LY9/f;

    .line 5
    .line 6
    iput-object p2, p0, LY9/j;->b:Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/player/X$a;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY9/j;->a:LY9/f;

    .line 2
    .line 3
    iget-object v0, v0, LY9/f;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LY9/j;->b:Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 9
    .line 10
    invoke-interface {p2, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/X;->a:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method
