.class public final LY7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# instance fields
.field public final synthetic a:LY7/d;


# direct methods
.method public constructor <init>(LY7/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY7/c;->a:LY7/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPlaybackStateChanged(I)V
    .locals 2

    .line 1
    iget-object p0, p0, LY7/c;->a:LY7/d;

    .line 2
    .line 3
    iget-object v0, p0, LY7/d;->d:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    if-ne p1, v0, :cond_2

    .line 7
    .line 8
    iget-boolean p1, p0, LY7/d;->g:Z

    .line 9
    .line 10
    if-nez p1, :cond_2

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, LY7/d;->g:Z

    .line 14
    .line 15
    iget-object p1, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->play()V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, LY7/d;->h:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput-boolean p1, p0, LY7/d;->h:Z

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->pause()V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object p1, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentEndTime(J)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p0, p0, LY7/d;->e:Loi/a;

    .line 43
    .line 44
    if-eqz p0, :cond_2

    .line 45
    .line 46
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY7/c;->a:LY7/d;

    .line 7
    .line 8
    iget-object p1, p0, LY7/d;->d:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p0, p0, LY7/d;->f:LRb/g;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    :cond_0
    return-void
.end method
