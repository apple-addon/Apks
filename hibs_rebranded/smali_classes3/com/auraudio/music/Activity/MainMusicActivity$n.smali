.class public Lcom/auraudio/music/Activity/MainMusicActivity$n;
.super Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->K3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$t;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-direct {v1, v2, v0, p2}, Lcom/auraudio/music/Activity/MainMusicActivity$t;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLandroid/graphics/Bitmap;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 3

    .line 1
    const/16 p1, 0x202

    .line 2
    .line 3
    if-eq p2, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->I3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v0, v1, p2, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance p2, Lcom/auraudio/music/Activity/MainMusicActivity$s;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v2, 0x7f130308

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-direct {p2, v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity$s;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {p2, v0, v1, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;->onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p2, v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->K3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/Util;->checkIsPlayCloud()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {p2, v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->z3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 20
    .line 21
    invoke-static {p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->y3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$n$a;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$n$a;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity$n;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget-object p2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x7f130310

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-direct {p2, v0, v2, v1}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v1, 0xbb8

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
