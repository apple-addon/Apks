.class public Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/l0;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIWhenShow:Z

.field mList_PlaylistName:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mView:Lt5/l0$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsFragmentHidden:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 16
    .line 17
    return-void
.end method

.method private fetchData(Lcom/auraudio/subsonicapi/IData;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "0"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-interface {v0, v2, v1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getPodcasts(ZLjava/lang/String;)Lretrofit2/Call;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$2;

    .line 24
    .line 25
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception v0

    .line 33
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "error"

    .line 37
    .line 38
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method private getStyleNameList(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Genre;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/auraudio/subsonicapi/entity/Genre;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/auraudio/subsonicapi/entity/Genre;->name:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const-string v2, ""

    .line 29
    .line 30
    :goto_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object v0
.end method

.method private registerEventbus()V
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

.method private showPodcastActivity(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/l0$a;->G()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/subsonicapi/entity/PodcastChannel;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->O3(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/PodcastChannel;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private unregisterEventbus()V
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


# virtual methods
.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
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

.method public getView(Lt5/l0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->registerEventbus()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->updateDatas()V

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->showPodcastActivity(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->fetchData(Lcom/auraudio/subsonicapi/IData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/l0$a;->G()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Lt5/l0$a;->c(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
