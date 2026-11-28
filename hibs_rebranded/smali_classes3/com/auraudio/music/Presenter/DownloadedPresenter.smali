.class public Lcom/auraudio/music/Presenter/DownloadedPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/DownloadedPresenter$TrackMediaList;
    }
.end annotation


# static fields
.field public static final STATE_LOADING:I = 0x2

.field public static final STATE_NORMAL:I = 0x1


# instance fields
.field private final TAG:Ljava/lang/String;

.field private currentState:I

.field private currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field private mActivity:Landroid/app/Activity;

.field private mCurrentState:I

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

.field private mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

.field private mLastShowLoadingAt:J

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mTrackDialog:LP6/g;

.field private mView:Lt5/s$a;

.field private playfirstAudioTrackDialog:LP6/r1;

.field private final showLoadingViewRunnable:Ljava/lang/Runnable;

.field private tracks:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private updateRunnable:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "DownloadedPresenter"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mCurrentState:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/Presenter/r1;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/r1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showLoadingViewRunnable:Ljava/lang/Runnable;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/Presenter/s1;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/s1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateRunnable:Ljava/lang/Runnable;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->lambda$updateDatas$1()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mTrackDialog:LP6/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/Presenter/DownloadedPresenter;LP6/g;)LP6/g;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mTrackDialog:LP6/g;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showLoadingViewAtDelay()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->dismissLoadingView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/Presenter/DownloadedPresenter;LP6/r1;)LP6/r1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/DownloadedPresenter;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mLastShowLoadingAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/Presenter/DownloadedPresenter;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mLastShowLoadingAt:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateState(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->lambda$new$0()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->lambda$new$3()V

    return-void
.end method

.method private checkIsTrackFile(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsHasEmbeddedCue(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method private createMediaList(Landroid/util/SparseArray;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/DownloadedPresenter$TrackMediaList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter$TrackMediaList;-><init>(Landroid/util/SparseArray;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/DownloadedPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->lambda$updateTrackList$2(Ljava/lang/String;)V

    return-void
.end method

.method private dismissLoadingView()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showLoadingViewRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 15
    .line 16
    invoke-interface {v0}, Lt5/s$a;->F()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private getDownloadPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "media_explorer"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->registerExplorerListener()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private synthetic lambda$new$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/s$a;->c1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$new$3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->initExplorer()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateDatas()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$updateDatas$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/s$a;->h(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$updateTrackList$2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/s$a;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private onClickFile(I)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mLastShowLoadingAt:J

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->checkIsTrackFile(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 22
    .line 23
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showTracksDialog()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 38
    .line 39
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;

    .line 46
    .line 47
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfosAsync(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;

    .line 61
    .line 62
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 70
    .line 71
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 79
    .line 80
    invoke-virtual {v0, p1, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->play(IZLcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {v0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->play(IZ)V

    .line 85
    .line 86
    .line 87
    :goto_0
    return-void
.end method

.method private playTrack(Landroid/util/SparseArray;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 20
    .line 21
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getOrderBy()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 33
    .line 34
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getContainSubDir()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    move-object v4, p1

    .line 41
    move v5, p2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p2, 0x0

    .line 44
    move-object v4, v0

    .line 45
    const/4 v5, 0x0

    .line 46
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 47
    .line 48
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 49
    .line 50
    if-eqz p2, :cond_2

    .line 51
    .line 52
    move-object v0, p1

    .line 53
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 54
    .line 55
    :cond_2
    move-object v6, v0

    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    new-instance v7, Lcom/auraudio/music/Presenter/DownloadedPresenter$2;

    .line 75
    .line 76
    invoke-direct {v7, p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$2;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 77
    .line 78
    .line 79
    move-object v1, p2

    .line 80
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    :goto_1
    const-string p1, "###tracks is null or empty"

    .line 88
    .line 89
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method private recreatePlaylist()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v7, v0

    .line 8
    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getOrderBy()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    new-instance v8, Lcom/auraudio/music/Presenter/DownloadedPresenter$7;

    .line 33
    .line 34
    invoke-direct {v8, p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$7;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    move-object v2, v1

    .line 39
    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method private regisetEventBus()V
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

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->registerMediaExplorerEventListenerWithoutRefreshNow(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private showLoadingViewAtDelay()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showLoadingViewRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showLoadingViewRunnable:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x3e8

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private unregisetEventBus()V
    .locals 2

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
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateRunnable:Ljava/lang/Runnable;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->removeMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateState(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "Unsupported state "

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, " ."

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "DownloadedPresenter"

    .line 30
    .line 31
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iput p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mCurrentState:I

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 38
    .line 39
    invoke-interface {p1}, Lt5/s$a;->c1()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iput p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mCurrentState:I

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 46
    .line 47
    invoke-interface {p1}, Lt5/s$a;->F()V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method


# virtual methods
.method public getCurrentState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mCurrentState:I

    .line 2
    .line 3
    return v0
.end method

.method public onBackPressed()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v2, 0x2

    .line 8
    if-ne v0, v2, :cond_1

    .line 9
    .line 10
    iput v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    .line 11
    .line 12
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateDatas()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/s$a;->s()V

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
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "mExplorer.currentAudioList() is null"

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 15
    .line 16
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Presenter/DownloadedPresenter$1;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfosAsync(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 38
    .line 39
    .line 40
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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->unregisetEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 5
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/s$a;->b(I)V

    return-void

    .line 7
    :cond_0
    iget p1, p1, LH4/D;->b:I

    const/16 v0, 0x1d

    if-eq p1, v0, :cond_1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_2

    .line 8
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateRunnable:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateRunnable:Ljava/lang/Runnable;

    const-wide/16 v1, 0x3e8

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Downloaded:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne p1, v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateDatas()V

    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->recreatePlaylist()V

    :cond_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->onClickFile(I)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 43
    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->tracks:Landroid/util/SparseArray;

    .line 47
    .line 48
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->playTrack(Landroid/util/SparseArray;I)V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    :try_start_0
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    const/16 v2, 0xe

    .line 25
    .line 26
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    const/16 v1, 0x16

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 8
    .line 9
    const-string v1, "order_by_last_modified_time"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setOrderBy(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 15
    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setContainSubDir(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 23
    .line 24
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setFolderSkip(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateDatas()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->shutdownTaskThreadPool()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setOrderBy(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setContainSubDir(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 21
    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setFolderSkip(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public setView(Lt5/s$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->regisetEventBus()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public showTracksDialog()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 10
    .line 11
    new-instance v2, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public updateDatas()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaExplorer;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    .line 2
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->getDownloadPath()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsUseNewDownloadManagerForDingFan()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    const-string v1, "order_by_last_modified_time"

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setOrderBy(Ljava/lang/String;)V

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    if-eqz v1, :cond_2

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->setContainSubDir(Z)V

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->getDownloadPath()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    goto :goto_0

    .line 7
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v0, v1, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->getDownloadPath()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    :goto_0
    return-void
.end method

.method public updateDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    if-eqz p1, :cond_0

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    invoke-interface {v0, p1}, Lt5/s$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    new-instance v0, Lcom/auraudio/music/Presenter/p1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/p1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->currentState:I

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->tracks:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->createMediaList(Landroid/util/SparseArray;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mView:Lt5/s$a;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lt5/s$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/Presenter/q1;

    .line 20
    .line 21
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/q1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
