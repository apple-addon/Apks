.class public Lcom/auraudio/music/dingfang/libdownload/db/NoOpsDbHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;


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


# virtual methods
.method public clear()V
    .locals 0

    return-void
.end method

.method public find(I)Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getUnwantedModels(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;",
            ">;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public insert(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V
    .locals 0

    return-void
.end method

.method public remove(I)V
    .locals 0

    return-void
.end method

.method public select(II)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;",
            ">;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public update(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V
    .locals 0

    return-void
.end method

.method public updateProgress(IJJ)V
    .locals 0

    return-void
.end method
