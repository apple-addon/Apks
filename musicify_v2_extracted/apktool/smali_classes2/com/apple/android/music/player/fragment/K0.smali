.class public final Lcom/apple/android/music/player/fragment/K0;
.super Lv5/s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/K0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Lv5/p;)V
    .locals 2

    .line 1
    const-string v0, "transition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->h0:Z

    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->i0:Z

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/f;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/f;-><init>(Lcom/apple/android/music/common/fragment/a;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final f(Lv5/p;)V
    .locals 1

    .line 1
    const-string v0, "transition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->h0:Z

    .line 12
    .line 13
    return-void
.end method
