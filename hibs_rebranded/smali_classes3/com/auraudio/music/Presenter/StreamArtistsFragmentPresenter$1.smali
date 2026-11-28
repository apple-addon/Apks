.class Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetArtistsResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->lambda$onData$2()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->lambda$onFailed$3()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method private static synthetic lambda$onData$1(Lcom/auraudio/subsonicapi/entity/Artist;Lcom/auraudio/subsonicapi/entity/Artist;)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/auraudio/subsonicapi/entity/Artist;->letter:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Artist;->letter:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    sub-int/2addr p0, p1

    .line 15
    return p0
.end method

.method private synthetic lambda$onData$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mView:Lt5/f0$a;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mMediaList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lt5/f0$a;->c(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    instance-of v1, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mView:Lt5/f0$a;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-interface {v0, v1}, Lt5/f0$a;->a(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private synthetic lambda$onFailed$3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mView:Lt5/f0$a;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Lt5/f0$a;->a(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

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
            "Lcom/auraudio/subsonicapi/response/GetArtistsResponse;",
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
    move-result-object p1

    .line 10
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetArtistsResponse;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetArtistsResponse;->indexes:Lcom/auraudio/subsonicapi/entity/Indexes;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Indexes;->indexList:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/auraudio/subsonicapi/entity/Index;

    .line 31
    .line 32
    iget-object v1, v1, Lcom/auraudio/subsonicapi/entity/Index;->artists:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 39
    .line 40
    iput-object v0, p1, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mMediaList:Ljava/util/List;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 43
    .line 44
    new-instance v0, Lcom/auraudio/music/Presenter/A4;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/A4;-><init>(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/z4;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/z4;-><init>(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    const-string p2, "Canceled"

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_0

    .line 34
    .line 35
    const-string p2, "Socket closed"

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_0

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/B4;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/B4;-><init>(Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter$1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
