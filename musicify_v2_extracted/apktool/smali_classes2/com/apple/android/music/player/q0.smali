.class public final Lcom/apple/android/music/player/q0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionManager"
    f = "MediaSessionManager.kt"
    l = {
        0x1cc
    }
    m = "switchController"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/player/m0;

.field public b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

.field public c:Z

.field public d:I

.field public e:I

.field public f:J

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcom/apple/android/music/player/m0;

.field public j:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/q0;->h:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/q0;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/player/q0;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/player/q0;->j:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/q0;->h:Lcom/apple/android/music/player/m0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/player/m0;->h(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
