.class Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->updateDatas()V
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
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;Lretrofit2/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->lambda$onData$0(Lretrofit2/Response;)V

    return-void
.end method

.method private synthetic lambda$onData$0(Lretrofit2/Response;)V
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mView:Lt5/i0$a;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lt5/i0$a;->Y0(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/Presenter/X4;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/X4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;Lretrofit2/Response;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method
