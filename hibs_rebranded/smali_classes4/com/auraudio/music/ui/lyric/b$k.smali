.class public Lcom/auraudio/music/ui/lyric/b$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/PlayLyricView$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->a0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$k;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$k;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/lyric/b;->o(Lcom/auraudio/music/ui/lyric/b;Z)Z

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, LH4/h;

    .line 11
    .line 12
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/16 v1, 0x1f

    .line 17
    .line 18
    invoke-direct {v0, v1, v1, p2}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public b()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$k;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/b;->p(Lcom/auraudio/music/ui/lyric/b;)Landroid/app/Activity;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->W3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method
