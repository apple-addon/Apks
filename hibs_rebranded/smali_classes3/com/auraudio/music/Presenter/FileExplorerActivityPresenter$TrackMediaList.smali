.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;
.super Lcom/auraudio/music/smartplayer/medialist/MediaList;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TrackMediaList"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
        ">;"
    }
.end annotation


# instance fields
.field mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 30
    .line 31
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 1

    if-ltz p1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lt p1, v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    return-object p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public getDataClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsActive()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public ready()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public realSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;->onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public release()V
    .locals 0

    return-void
.end method

.method public bridge synthetic remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    return-object p1
.end method

.method public bridge synthetic remove(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z
    .locals 0

    .line 2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Z

    move-result p1

    return p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Z
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V
    .locals 0

    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$TrackMediaList;->mData:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public waitForLoaded()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    return-void
.end method
