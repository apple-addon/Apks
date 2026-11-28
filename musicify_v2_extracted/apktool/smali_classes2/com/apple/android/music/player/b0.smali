.class public final Lcom/apple/android/music/player/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEa/b$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/e0;

.field public final synthetic b:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e0;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/b0;->a:Lcom/apple/android/music/player/e0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/b0;->b:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/b0;->a:Lcom/apple/android/music/player/e0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-interface {p0, p1, v0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/b0;->b:Landroid/net/Uri;

    .line 15
    .line 16
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method
