.class public Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/O;


# instance fields
.field private currentState:I

.field private mActivity:Landroid/app/Activity;

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

.field private mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

.field private mMap_OffsetCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMap_PositionCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mTrackFileIndex:I

.field private mView:Lt5/O$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method private checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getFirstPositionInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private getOffsetInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private initBaiduData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->readHistoryPath()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private initExplorer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "media_explorer"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->registerExplorerListener()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 8
    .line 9
    invoke-interface {v0}, Lt5/O$a;->l()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 26
    .line 27
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->play(I)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p2, p1}, Lt5/O$a;->o(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method private onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private onClickTrackAudio(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v1, v0}, Lt5/O$a;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->registerMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private resetRecyclerViewPosition()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/O$a;->d()Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getFirstPositionInCache()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getOffsetInCache()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private saveRecyclerViewPositionCache(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->removeMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/O$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 9
    .line 10
    invoke-interface {p1}, Lt5/O$a;->updateUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->resetRecyclerViewPosition()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {p1, v0}, Lt5/O$a;->h(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/O$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lt5/O$a;->h(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->k(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;->back()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->refresh()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Baidu:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    :cond_0
    :goto_0
    move-object v7, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->TrackAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :goto_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 25
    .line 26
    invoke-interface {v0}, Lt5/O$a;->e()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/O$a;->g()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;

    .line 37
    .line 38
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 45
    .line 46
    invoke-interface {v0}, Lt5/O$a;->updateUI()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-interface {v0, v1}, Lt5/O$a;->i(I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllButton()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->playRamdomForFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    const v2, 0x7f13047e

    .line 21
    .line 22
    .line 23
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 1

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 10
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/O$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->OneDrive:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 2
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->refresh()V

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_3

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickTrackAudio(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    const/4 v1, 0x7

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public onLongClickInInvalidPosition()V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getPosition(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->saveRecyclerViewPositionCache(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setView(Lt5/O$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mView:Lt5/O$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->initBaiduData()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->registerEventBus()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
