.class public interface abstract Lcom/huawei/hmsauto/intelligence/appmanager/MediaPlayerCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract onChange(Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onDownload(Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onFavorite(ZLcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onFollow(ZLcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onFullScreen(ZLcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onGetMediaInfo(Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)Lcom/huawei/hmsauto/intelligence/utils/MediaInfo;
.end method

.method public abstract onGetPlayingStatusInfo(Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)Lcom/huawei/hmsauto/intelligence/utils/PlayStatusType;
.end method

.method public abstract onMediaCustomAction(Ljava/lang/String;Ljava/lang/String;)I
.end method

.method public abstract onNext(Lcom/huawei/hmsauto/intelligence/utils/TargetType;Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onPause(Lcom/huawei/hmsauto/intelligence/utils/TargetType;Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onPlay(Lcom/huawei/hmsauto/intelligence/utils/TargetType;Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onPlayMode(ILcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onPlayPause(Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onPlayWithContent(Ljava/util/Map;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)I"
        }
    .end annotation
.end method

.method public abstract onPrevious(Lcom/huawei/hmsauto/intelligence/utils/TargetType;Lcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method

.method public abstract onSeek(IILcom/huawei/hmsauto/intelligence/utils/EventSourceType;)I
.end method
