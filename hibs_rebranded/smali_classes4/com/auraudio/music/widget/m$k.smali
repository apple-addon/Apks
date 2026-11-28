.class public Lcom/auraudio/music/widget/m$k;
.super LH4/v;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/widget/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/m$k;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m$k;->lambda$onAudioStarted$0()V

    return-void
.end method


# virtual methods
.method public final synthetic lambda$onAudioStarted$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->createShortcuts(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->m(Lcom/auraudio/music/widget/m;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->G0()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    :try_start_0
    new-instance p1, Ljava/lang/Thread;

    .line 20
    .line 21
    new-instance p2, Lcom/auraudio/music/widget/p;

    .line 22
    .line 23
    invoke-direct {p2, p0}, Lcom/auraudio/music/widget/p;-><init>(Lcom/auraudio/music/widget/m$k;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->o(Lcom/auraudio/music/widget/m;)LP6/j2;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->o(Lcom/auraudio/music/widget/m;)LP6/j2;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, LP6/j2;->E()V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 55
    .line 56
    const-string p2, ""

    .line 57
    .line 58
    invoke-static {p1, p2}, Lcom/auraudio/music/widget/m;->p(Lcom/auraudio/music/widget/m;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/widget/m;->t0(Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "###onError, errCode:"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->G0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->m(Lcom/auraudio/music/widget/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->q(Lcom/auraudio/music/widget/m;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->r0()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->m(Lcom/auraudio/music/widget/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->m(Lcom/auraudio/music/widget/m;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->r0()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->r0()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/widget/m$k;->a:Lcom/auraudio/music/widget/m;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->r0()V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_0
    return-void
.end method
