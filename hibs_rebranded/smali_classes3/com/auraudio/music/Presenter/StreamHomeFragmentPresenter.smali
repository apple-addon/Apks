.class public Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/i0;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field mView:Lt5/i0$a;

.field private updateCount:I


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

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->lambda$onUpdateStart$0()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->onUpdateSuccess()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->onUpdateDataFailed(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->lambda$onUpdateSuccess$2()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->lambda$onUpdateDataFailed$1()V

    return-void
.end method

.method private fetchDataOfAlbumsNewest(Lcom/auraudio/subsonicapi/IData;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lcom/auraudio/subsonicapi/entity/AlbumListType;->NEWEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 28
    .line 29
    const-string v7, ""

    .line 30
    .line 31
    const-string v8, ""

    .line 32
    .line 33
    const/16 v3, 0x14

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-interface/range {v1 .. v8}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbumList(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$5;

    .line 43
    .line 44
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$5;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception v0

    .line 52
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    const-string v1, "err"

    .line 56
    .line 57
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method private fetchDataOfAlbumsRandom(Lcom/auraudio/subsonicapi/IData;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RANDOM:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 28
    .line 29
    const-string v7, ""

    .line 30
    .line 31
    const-string v8, ""

    .line 32
    .line 33
    const/16 v3, 0x14

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-interface/range {v1 .. v8}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbumList(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$8;

    .line 43
    .line 44
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$8;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception v0

    .line 52
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    const-string v1, "err"

    .line 56
    .line 57
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method private fetchDataOfMostPlayed(Lcom/auraudio/subsonicapi/IData;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v3, ""

    .line 28
    .line 29
    const-string v6, ""

    .line 30
    .line 31
    const/16 v2, 0x14

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getRandomSongs(ILjava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$7;

    .line 40
    .line 41
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$7;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    const-string v1, "err"

    .line 53
    .line 54
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method private fetchDataOfRecommendToday(Lcom/auraudio/subsonicapi/IData;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v3, ""

    .line 28
    .line 29
    const-string v6, ""

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getRandomSongs(ILjava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    const-string v1, "err"

    .line 52
    .line 53
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method private synthetic lambda$onUpdateDataFailed$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mView:Lt5/i0$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {v0, v1}, Lt5/i0$a;->a(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private synthetic lambda$onUpdateStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 8
    .line 9
    const-string v1, "loading..."

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private synthetic lambda$onUpdateSuccess$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mView:Lt5/i0$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {v0, v1}, Lt5/i0$a;->a(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private onUpdateDataFailed(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateCount:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateCount:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-gt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Presenter/U4;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/U4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    const-string v0, "Canceled"

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    const-string v0, "Socket closed"

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method private onUpdateStart()V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateCount:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/Presenter/T4;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/T4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private onUpdateSuccess()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateCount:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateCount:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-gt v0, v1, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/Presenter/V4;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/V4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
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
.method public getView(Lt5/i0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mView:Lt5/i0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->registerEventbus()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateDatas()V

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

    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->onUpdateStart()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->fetchDataOfAlbumsNewest(Lcom/auraudio/subsonicapi/IData;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->fetchDataOfRecommendToday(Lcom/auraudio/subsonicapi/IData;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$3;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->fetchDataOfMostPlayed(Lcom/auraudio/subsonicapi/IData;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->fetchDataOfAlbumsRandom(Lcom/auraudio/subsonicapi/IData;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method
