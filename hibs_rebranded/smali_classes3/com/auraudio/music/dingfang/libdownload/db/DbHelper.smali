.class public interface abstract Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract clear()V
.end method

.method public abstract find(I)Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;
.end method

.method public abstract getUnwantedModels(I)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;",
            ">;"
        }
    .end annotation
.end method

.method public abstract insert(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V
.end method

.method public abstract remove(I)V
.end method

.method public abstract select(II)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;",
            ">;"
        }
    .end annotation
.end method

.method public abstract update(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V
.end method

.method public abstract updateProgress(IJJ)V
.end method
