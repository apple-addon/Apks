.class public final Lcom/apple/android/music/player/fragment/O;
.super Lv5/s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/O;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Lv5/p;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/O;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Q0:Z

    .line 7
    .line 8
    iget-boolean v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-boolean v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->P0:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v0, Lcom/apple/android/music/player/fragment/O$a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/O$a;-><init>(Lcom/apple/android/music/player/fragment/O;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final f(Lv5/p;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/O;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Q0:Z

    .line 7
    .line 8
    return-void
.end method
