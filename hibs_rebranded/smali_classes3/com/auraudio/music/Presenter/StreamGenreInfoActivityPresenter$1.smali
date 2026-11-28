.class Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;Lretrofit2/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->lambda$onData$1(Lretrofit2/Response;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method private synthetic lambda$onData$1(Lretrofit2/Response;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Lt5/h0$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lt5/h0$a;->clearData()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Lt5/h0$a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;->songsByGenreList:Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;

    .line 31
    .line 32
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;->songsList:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Lt5/h0$a;->f(Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Lt5/h0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lt5/h0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onData(Lretrofit2/Response;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Lt5/h0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/h0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;->songsByGenreList:Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;

    .line 32
    .line 33
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;->songsByGenreList:Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;->songsList:Ljava/util/List;

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;->songsByGenreList:Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;->songsList:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 65
    .line 66
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2, v1}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iput-object v2, v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Landroid/app/Activity;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v1, Lcom/auraudio/music/Presenter/J4;

    .line 84
    .line 85
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/J4;-><init>(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;Lretrofit2/Response;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_1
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
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    const-string p2, "Canceled"

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    const-string p2, "Socket closed"

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-nez p2, :cond_0

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Lt5/h0$a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 p2, 0x0

    .line 60
    invoke-interface {p1, p2}, Lt5/h0$a;->a(Z)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/I4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/I4;-><init>(Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
