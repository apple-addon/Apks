.class Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetAlbumResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->lambda$onData$1(Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V

    return-void
.end method

.method private synthetic lambda$onData$1(Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Lt5/c0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;->album:Lcom/auraudio/subsonicapi/entity/Album;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/auraudio/subsonicapi/entity/Album;->songList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lt5/c0$a;->f(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Lt5/c0$a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p1, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;->album:Lcom/auraudio/subsonicapi/entity/Album;

    .line 21
    .line 22
    iget-object v2, v1, Lcom/auraudio/subsonicapi/entity/Album;->name:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, v1, Lcom/auraudio/subsonicapi/entity/Album;->artist:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, v1, Lcom/auraudio/subsonicapi/entity/Album;->genre:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;->album:Lcom/auraudio/subsonicapi/entity/Album;

    .line 34
    .line 35
    iget p1, p1, Lcom/auraudio/subsonicapi/entity/Album;->year:I

    .line 36
    .line 37
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, ""

    .line 41
    .line 42
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {v0, v2, v3, v1, p1}, Lt5/c0$a;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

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
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;->album:Lcom/auraudio/subsonicapi/entity/Album;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/subsonicapi/entity/Album;->songList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetAlbumResponse;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lcom/auraudio/music/Presenter/g4;

    .line 51
    .line 52
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/g4;-><init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/h4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/h4;-><init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
