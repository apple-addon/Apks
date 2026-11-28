.class public Lcom/auraudio/music/ui/lyric/b$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/PlayLyricView$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->c0(Landroid/view/ViewGroup;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic b:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$e;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/lyric/b$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$e;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/lyric/b;->o(Lcom/auraudio/music/ui/lyric/b;Z)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()V
    .locals 3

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$e;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/b;->p(Lcom/auraudio/music/ui/lyric/b;)Landroid/app/Activity;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->W3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method
