.class public Lcom/auraudio/music/tools/N6AudioplayTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static audioplayTool:Lcom/auraudio/music/tools/N6AudioplayTool;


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

.method public static get()Lcom/auraudio/music/tools/N6AudioplayTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/N6AudioplayTool;->audioplayTool:Lcom/auraudio/music/tools/N6AudioplayTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/N6AudioplayTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/N6AudioplayTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/N6AudioplayTool;->audioplayTool:Lcom/auraudio/music/tools/N6AudioplayTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/N6AudioplayTool;->audioplayTool:Lcom/auraudio/music/tools/N6AudioplayTool;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public getDurationTimeString()Ljava/lang/String;
    .locals 2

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
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    int-to-long v0, v0

    .line 20
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    const-string v0, "00:00"

    .line 26
    .line 27
    return-object v0
.end method
