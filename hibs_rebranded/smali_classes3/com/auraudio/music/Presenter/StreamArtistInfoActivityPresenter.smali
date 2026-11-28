.class public Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/e0;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mView:Lt5/e0$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Lt5/e0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mView:Lt5/e0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private fetchAlbums(Lcom/auraudio/subsonicapi/entity/Artist;Lcom/auraudio/subsonicapi/IData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetArtistResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p2}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Artist;->id:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getArtist(Ljava/lang/String;)Lretrofit2/Call;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$2;

    .line 30
    .line 31
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception p1

    .line 39
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    const-string v0, ""

    .line 43
    .line 44
    invoke-interface {p2, p1, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method


# virtual methods
.method public getState()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getView(Lt5/e0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mView:Lt5/e0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 0

    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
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

    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onResume()V
    .locals 0

    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast v0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;->w3()Lcom/auraudio/subsonicapi/entity/Artist;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->fetchAlbums(Lcom/auraudio/subsonicapi/entity/Artist;Lcom/auraudio/subsonicapi/IData;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method
