.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# instance fields
.field public mEntryList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 4
    invoke-direct {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v3, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 59
    .line 60
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;

    .line 61
    .line 62
    invoke-direct {v3, v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 69
    .line 70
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

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "PathbaseCookedAudioInfo{mAudio="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "&isMmqEncoding="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 22
    .line 23
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/16 v1, 0x7d

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method
