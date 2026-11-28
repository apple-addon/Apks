.class public interface abstract Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract createRecord(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;
.end method

.method public abstract getRecordCounts()I
.end method

.method public abstract getRecords(II)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;",
            ">;"
        }
    .end annotation
.end method

.method public abstract increaseAudioCount(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V
.end method

.method public abstract saveRecord(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)Z
.end method
