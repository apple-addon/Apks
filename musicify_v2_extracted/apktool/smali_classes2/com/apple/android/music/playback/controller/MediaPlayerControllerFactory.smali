.class public Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static createDummyLocalController()Lcom/apple/android/music/playback/controller/MediaPlayerController;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static createLocalController()Lcom/apple/android/music/playback/controller/MediaPlayerController;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-static {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;->createLocalController(Landroid/os/Handler;)Lcom/apple/android/music/playback/controller/MediaPlayerController;

    move-result-object v0

    return-object v0
.end method

.method public static createLocalController(Landroid/os/Handler;)Lcom/apple/android/music/playback/controller/MediaPlayerController;
    .locals 1

    if-eqz p0, :cond_0

    .line 2
    new-instance v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;

    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;-><init>(Landroid/os/Handler;)V

    return-object v0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string v0, "eventHandler cannot be null"

    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static createSimpleController()Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    invoke-direct {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>()V

    return-object v0
.end method

.method public static createSimpleController(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    return-object v0
.end method
