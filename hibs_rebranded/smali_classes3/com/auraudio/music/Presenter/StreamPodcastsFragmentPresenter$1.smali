.class Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->lambda$onFailed$2()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->lambda$onData$1(Ljava/util/List;)V

    return-void
.end method

.method private synthetic lambda$onData$1(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/l0$a;->clearData()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lt5/l0$a;->c(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    instance-of v0, p1, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private synthetic lambda$onFailed$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 10
    .line 11
    const-string v1, "loading..."

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public onData(Lretrofit2/Response;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;",
            ">;)V"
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
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;

    .line 11
    .line 12
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;->channelsWrapper:Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;->channelsWrapper:Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;->channelsList:Ljava/util/List;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;->channelsWrapper:Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;->channelsList:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-interface {p1, v1}, Lt5/l0$a;->l1(Z)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    iput-object v1, p1, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/Presenter/h5;

    .line 57
    .line 58
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/h5;-><init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, v0}, Lt5/l0$a;->l1(Z)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 10
    .line 11
    iget-object p2, p2, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/Presenter/f5;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/f5;-><init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_0

    .line 30
    .line 31
    const-string p2, "Canceled"

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_0

    .line 42
    .line 43
    const-string p2, "Socket closed"

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_0

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mView:Lt5/l0$a;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Lt5/l0$a;->l1(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/g5;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/g5;-><init>(Lcom/auraudio/music/Presenter/StreamPodcastsFragmentPresenter$1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
