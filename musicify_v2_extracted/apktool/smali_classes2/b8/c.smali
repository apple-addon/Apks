.class public final Lb8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/c$a;
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Lb8/c$a;

.field public final b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

.field public final c:Lb8/a;

.field public final d:Lb8/b;

.field public e:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;Lb8/c$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lb8/c;->a:Lb8/c$a;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->setShouldSuppressDrc(Z)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;->createSimpleController(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "let(...)"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideoTrack(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudioTrack(Z)V

    .line 30
    .line 31
    .line 32
    new-instance p2, Lb8/a;

    .line 33
    .line 34
    invoke-direct {p2, p0}, Lb8/a;-><init>(Lb8/c;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lb8/c;->c:Lb8/a;

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lb8/b;

    .line 44
    .line 45
    invoke-direct {v1, p0, v0}, Lb8/b;-><init>(Lb8/c;Landroid/os/Looper;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, p0, Lb8/c;->d:Lb8/b;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->addListener(Lz3/F$c;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->prepare(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/c;->c:Lb8/a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->removeListener(Lz3/F$c;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lb8/c;->d:Lb8/b;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->release()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lb8/c;->c()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb8/c;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LJ4/B;->play()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lb8/c;->e:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method
