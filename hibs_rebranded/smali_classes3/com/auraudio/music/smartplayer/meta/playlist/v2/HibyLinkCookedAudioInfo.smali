.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    return-object v0
.end method

.method public extra()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getExpireTime()J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public isExpired()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public sourceList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method
