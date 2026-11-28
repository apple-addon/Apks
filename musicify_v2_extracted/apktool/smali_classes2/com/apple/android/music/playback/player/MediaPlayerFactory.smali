.class public final Lcom/apple/android/music/playback/player/MediaPlayerFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final LIB_LOADER_CLASS_PATH:Ljava/lang/String; = "com.apple.android.music.util.LibLoader"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static create(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/player/MediaPlayer;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-static {p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayerFactory;->create(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;)Lcom/apple/android/music/playback/player/MediaPlayer;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;)Lcom/apple/android/music/playback/player/MediaPlayer;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;

    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;)V

    return-object v0
.end method
