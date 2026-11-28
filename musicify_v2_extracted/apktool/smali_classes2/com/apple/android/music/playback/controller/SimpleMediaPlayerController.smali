.class public final Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\n*\u0001>\u0008\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0006J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0012\u0010\u0006J\r\u0010\u0013\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0006J\r\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0014\u0010\u0006J\r\u0010\u0015\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0006J\r\u0010\u0017\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\u0008\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u0008\"\u0010#J\u001d\u0010\'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020$\u00a2\u0006\u0004\u0008)\u0010*J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020$\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e\u00a2\u0006\u0004\u00081\u00100J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00084\u00105J\u0015\u00106\u001a\u00020\n2\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00086\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00107\u001a\u0004\u00088\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010D\u00a8\u0006G"
    }
    d2 = {
        "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;",
        "",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V",
        "()V",
        "Landroidx/media3/exoplayer/ExoPlayer;",
        "createPlayer",
        "()Landroidx/media3/exoplayer/ExoPlayer;",
        "",
        "updateTrackSelectionParams",
        "",
        "uri",
        "",
        "playWhenReady",
        "prepare",
        "(Ljava/lang/String;Z)V",
        "play",
        "pause",
        "stop",
        "reset",
        "release",
        "isPlaying",
        "()Z",
        "",
        "getCurrentPosition",
        "()J",
        "getDuration",
        "position",
        "seekTo",
        "(J)V",
        "Landroid/view/Surface;",
        "surface",
        "setVideoOutputSurface",
        "(Landroid/view/Surface;)V",
        "",
        "width",
        "height",
        "setMaxVideoSize",
        "(II)V",
        "getRepeatMode",
        "()I",
        "mode",
        "setRepeatMode",
        "(I)V",
        "enable",
        "enableVideoTrack",
        "(Z)V",
        "enableAudioTrack",
        "Lz3/F$c;",
        "listener",
        "addListener",
        "(Lz3/F$c;)V",
        "removeListener",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "getPlayerContext",
        "()Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "LG3/r;",
        "cache$1",
        "LG3/r;",
        "cache",
        "com/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1",
        "tracksChangedListener",
        "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;",
        "player",
        "Landroidx/media3/exoplayer/ExoPlayer;",
        "enableVideo",
        "Z",
        "enableAudio",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;

.field private static final MAX_CACHE_SIZE:J = 0x6400000L

.field private static final TAG:Ljava/lang/String;

.field private static volatile cache:LG3/r;

.field private static volatile databaseProvider:LE3/b;


# instance fields
.field private final cache$1:LG3/r;

.field private enableAudio:Z

.field private enableVideo:Z

.field private final player:Landroidx/media3/exoplayer/ExoPlayer;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final tracksChangedListener:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->Companion:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;

    .line 8
    .line 9
    const-string v0, "SimpleMediaPlayerController"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 7
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    move-result-object v0

    const-string v1, "createPlayerContext(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 1

    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    sget-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->Companion:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;

    invoke-static {v0, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;->access$getCache(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->cache$1:LG3/r;

    .line 3
    new-instance p1, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;

    invoke-direct {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->tracksChangedListener:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->createPlayer()Landroidx/media3/exoplayer/ExoPlayer;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideo:Z

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudio:Z

    return-void
.end method

.method public static final synthetic access$getCache$cp()LG3/r;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->cache:LG3/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getDatabaseProvider$cp()LE3/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->databaseProvider:LE3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setCache$cp(LG3/r;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->cache:LG3/r;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setDatabaseProvider$cp(LE3/b;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->databaseProvider:LE3/b;

    .line 2
    .line 3
    return-void
.end method

.method private final createPlayer()Landroidx/media3/exoplayer/ExoPlayer;
    .locals 4

    .line 1
    new-instance v0, LF3/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, LF3/p$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LG3/c$a;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, LF3/s$a;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v2, v1, LG3/c$a;->b:LF3/s$a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->cache$1:LG3/r;

    .line 19
    .line 20
    iput-object v2, v1, LG3/c$a;->a:LG3/a;

    .line 21
    .line 22
    iput-object v0, v1, LG3/c$a;->c:LF3/p$a;

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    iput v0, v1, LG3/c$a;->d:I

    .line 26
    .line 27
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 30
    .line 31
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    new-instance v2, LR3/n;

    .line 39
    .line 40
    new-instance v3, LZ3/k;

    .line 41
    .line 42
    invoke-direct {v3}, LZ3/k;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-direct {v2, v1, v3}, LR3/n;-><init>(LF3/f$a;LZ3/k;)V

    .line 46
    .line 47
    .line 48
    iget-boolean v1, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->A:Z

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    xor-int/2addr v1, v3

    .line 52
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 53
    .line 54
    .line 55
    new-instance v1, LI3/l;

    .line 56
    .line 57
    invoke-direct {v1, v2}, LI3/l;-><init>(LR3/n;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->d:LTf/r;

    .line 61
    .line 62
    iget-boolean v1, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->A:Z

    .line 63
    .line 64
    xor-int/2addr v1, v3

    .line 65
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 66
    .line 67
    .line 68
    iput-boolean v3, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->A:Z

    .line 69
    .line 70
    new-instance v1, Landroidx/media3/exoplayer/c;

    .line 71
    .line 72
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/c;-><init>(Landroidx/media3/exoplayer/ExoPlayer$b;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->tracksChangedListener:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$tracksChangedListener$1;

    .line 76
    .line 77
    invoke-virtual {v1, p0}, Landroidx/media3/exoplayer/c;->Y(Lz3/F$c;)V

    .line 78
    .line 79
    .line 80
    return-object v1
.end method

.method private final updateTrackSelectionParams()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lz3/F;->H()Lz3/P;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lz3/P;->a()Lz3/P$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-boolean v2, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideo:Z

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    xor-int/2addr v2, v3

    .line 15
    const/4 v4, 0x2

    .line 16
    invoke-virtual {v1, v4, v2}, Lz3/P$b;->h(IZ)Lz3/P$b;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-boolean p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudio:Z

    .line 21
    .line 22
    xor-int/2addr p0, v3

    .line 23
    invoke-virtual {v1, v3, p0}, Lz3/P$b;->h(IZ)Lz3/P$b;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lz3/P$b;->b()Lz3/P;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {v0, p0}, Lz3/F;->M(Lz3/P;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final addListener(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz3/F;->Y(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final enableAudioTrack(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudio:Z

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->updateTrackSelectionParams()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final enableVideoTrack(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideo:Z

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->updateTrackSelectionParams()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getCurrentPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->getCurrentPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->getDuration()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->getRepeatMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isPlaying()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final pause()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->pause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final play()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->play()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final prepare(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lz3/w;->c(Ljava/lang/String;)Lz3/w;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lz3/F;->r(Lz3/w;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 16
    .line 17
    invoke-interface {p1, p2}, Lz3/F;->setPlayWhenReady(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 21
    .line 22
    invoke-interface {p0}, Lz3/F;->prepare()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeListener(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz3/F;->m(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final reset()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lz3/F;->stop()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 7
    .line 8
    invoke-interface {p0}, Lz3/F;->l()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final seekTo(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F;->seekTo(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setMaxVideoSize(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->H()Lz3/P;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lz3/P;->a()Lz3/P$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1, p2}, Lz3/P$b;->g(II)Lz3/P$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lz3/P$b;->b()Lz3/P;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p0, p1}, Lz3/F;->M(Lz3/P;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F;->setRepeatMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F;->setVideoSurface(Landroid/view/Surface;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final stop()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->player:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F;->stop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
