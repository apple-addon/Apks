.class final Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# static fields
.field private static final NOISY_AUDIO_INTENT_FILTER:Landroid/content/IntentFilter;


# instance fields
.field private final applicationContext:Landroid/content/Context;

.field private final playerController:Lcom/apple/android/music/playback/controller/MediaPlayerController;

.field private registered:Z

.field private final scheduler:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "android.media.AUDIO_BECOMING_NOISY"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->NOISY_AUDIO_INTENT_FILTER:Landroid/content/IntentFilter;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->applicationContext:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->scheduler:Landroid/os/Handler;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->playerController:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-boolean p1, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->registered:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    const-string p1, "android.media.AUDIO_BECOMING_NOISY"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->playerController:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->pause()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public register()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->registered:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->applicationContext:Landroid/content/Context;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->NOISY_AUDIO_INTENT_FILTER:Landroid/content/IntentFilter;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->scheduler:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, p0, v1, v2, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->registered:Z

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public unregister()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->registered:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->applicationContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->registered:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method
