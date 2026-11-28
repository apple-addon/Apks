.class Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetArtistResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;Lretrofit2/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->lambda$onData$1(Lretrofit2/Response;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method private synthetic lambda$onData$1(Lretrofit2/Response;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Lt5/e0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetArtistResponse;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetArtistResponse;->artist:Lcom/auraudio/subsonicapi/entity/Artist;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Artist;->albumsList:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lt5/e0$a;->f(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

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
    return-void
.end method


# virtual methods
.method public onData(Lretrofit2/Response;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetArtistResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/s4;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/s4;-><init>(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;Lretrofit2/Response;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    const-string p2, "Canceled"

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    const-string p2, "Socket closed"

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_0

    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/r4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/r4;-><init>(Lcom/auraudio/music/Presenter/StreamArtistInfoActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
