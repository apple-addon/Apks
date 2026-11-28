.class Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;Lretrofit2/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->lambda$onData$1(Lretrofit2/Response;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->lambda$onFailed$2()V

    return-void
.end method

.method private synthetic lambda$onData$1(Lretrofit2/Response;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;->songsWrapper:Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;->songsList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 26
    .line 27
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, v1}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iput-object v2, v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lt5/d0$a;->clearData()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0, p1}, Lt5/d0$a;->E(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    instance-of p1, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 63
    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 67
    .line 68
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method private synthetic lambda$onFailed$2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lt5/d0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v0, v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/StreamActivity;

    .line 28
    .line 29
    const-string v2, "loading..."

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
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
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/d0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/o4;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/o4;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;Lretrofit2/Response;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p2, v0}, Lt5/d0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, Lcom/auraudio/music/Presenter/p4;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/p4;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_0

    .line 34
    .line 35
    const-string p2, "Canceled"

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
    const-string p2, "Socket closed"

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-nez p2, :cond_0

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/q4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/q4;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
