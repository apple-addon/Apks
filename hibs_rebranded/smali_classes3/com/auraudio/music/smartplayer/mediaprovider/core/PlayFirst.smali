.class public Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "_playfirst_"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->clear()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(I)Z

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :catch_0
    move-exception p0

    .line 41
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method
