.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private isMmqEncoding:I

.field protected mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field public mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

.field protected mAudioEntrySelectPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntrySelectPolicy;

.field protected mCooker:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

.field protected mExpriedEndTime:J

.field protected mOrigin:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mCooker:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mOrigin:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->sourceList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioEntrySelectPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntrySelectPolicy;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 37
    return-object v0
.end method

.method public abstract detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
.end method

.method public abstract extra()Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public generateExpireEndTime()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->getExpireTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    add-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mExpriedEndTime:J

    .line 11
    .line 12
    return-void
.end method

.method public getCooker()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mCooker:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract getExpireTime()J
.end method

.method public getIsMmqEncoding()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->isMmqEncoding:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract isExpired()Z
.end method

.method public origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mOrigin:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAudioEntrySelectPolicy(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntrySelectPolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioEntrySelectPolicy:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntrySelectPolicy;

    .line 2
    .line 3
    return-void
.end method

.method public setIsMmqEncoding(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->isMmqEncoding:I

    .line 2
    .line 3
    return-void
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

.method public abstract toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract uri()Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method
