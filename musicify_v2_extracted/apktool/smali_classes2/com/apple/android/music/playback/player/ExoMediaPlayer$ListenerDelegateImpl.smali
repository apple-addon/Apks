.class Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/ExoMediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ListenerDelegateImpl"
.end annotation


# instance fields
.field mediaPlayerRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/ExoMediaPlayer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/playback/player/ExoMediaPlayer;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/ExoMediaPlayer;Lcom/apple/android/music/playback/player/ExoMediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;->this$0:Lcom/apple/android/music/playback/player/ExoMediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;->mediaPlayerRef:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;->mediaPlayerRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;->mediaPlayerRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->removeListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
