.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# instance fields
.field private mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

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
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 9
    .line 10
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 11
    .line 12
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 16
    .line 17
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mEntryList:Ljava/util/List;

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
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mEntryList:Ljava/util/List;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 25
    .line 26
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mEntryList:Ljava/util/List;

    .line 36
    .line 37
    return-object v0
.end method

.method public toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method
