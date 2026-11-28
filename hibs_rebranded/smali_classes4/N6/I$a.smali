.class public LN6/I$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/I;->x()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN6/I;


# direct methods
.method public constructor <init>(LN6/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/I$a;->a:LN6/I;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioComplete(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p2, p0, LN6/I$a;->a:LN6/I;

    .line 2
    .line 3
    invoke-virtual {p2}, LN6/I;->u0()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2, p1}, LN6/S;->z(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2, p1}, LN6/S;->z(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN6/I$a;->a:LN6/I;

    .line 2
    .line 3
    invoke-virtual {p1}, LN6/I;->u0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN6/I$a;->a:LN6/I;

    .line 2
    .line 3
    invoke-virtual {p1}, LN6/I;->u0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN6/I$a;->a:LN6/I;

    .line 2
    .line 3
    invoke-virtual {p1}, LN6/I;->u0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
