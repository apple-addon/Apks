.class public Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/t;


# instance fields
.field private currentState:I

.field private mActivity:Landroid/app/Activity;

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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

.field private mView:Lt5/t$a;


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
    iput v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)Lt5/t$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->saveRecyclerViewPositionCache(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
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
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsTrackFile(Ljava/lang/String;)Z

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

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

.method private initDropBoxData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->readHistoryPath()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/t$a;->l1()V

    .line 9
    .line 10
    .line 11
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
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->registerExplorerListener()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private initListViewListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/t$a;->d()Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 8
    .line 9
    invoke-interface {v0}, Lt5/t$a;->l1()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$2;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 26
    .line 27
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->play(I)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p2, p1}, Lt5/t$a;->o(Ljava/lang/String;)V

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private onClickTrackAudio(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v1, v0}, Lt5/t$a;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$3;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;I)V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/t$a;->d()Landroidx/recyclerview/widget/RecyclerView;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getFirstPositionInCache()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getOffsetInCache()I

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 7
    .line 8
    invoke-interface {p1}, Lt5/t$a;->l1()V

    .line 9
    .line 10
    .line 11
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/t$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 9
    .line 10
    invoke-interface {p1}, Lt5/t$a;->updateUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->resetRecyclerViewPosition()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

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
    invoke-interface {p1, v0}, Lt5/t$a;->h(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/t$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lt5/t$a;->h(Ljava/lang/String;)V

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

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->back()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 15
    .line 16
    invoke-interface {v0}, Lt5/t$a;->l1()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->refresh()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 39
    .line 40
    invoke-interface {v0}, Lt5/t$a;->l1()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->DropBox:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 25
    .line 26
    invoke-interface {v0}, Lt5/t$a;->e()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/t$a;->g()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$1;

    .line 37
    .line 38
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 45
    .line 46
    invoke-interface {v0}, Lt5/t$a;->updateUI()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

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
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 21
    .line 22
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->playRamdomForFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 31
    .line 32
    const v2, 0x7f13047e

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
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

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->DropBox:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f1301ec

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->refresh()V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 33
    .line 34
    invoke-interface {p1}, Lt5/t$a;->l1()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const v1, 0x7f1301e8

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_3

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->onClickTrackAudio(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    const/16 v2, 0x9

    .line 26
    .line 27
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->registerEventBus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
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

.method public setView(Lt5/t$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mView:Lt5/t$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->initDropBoxData()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->initListViewListener()V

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
