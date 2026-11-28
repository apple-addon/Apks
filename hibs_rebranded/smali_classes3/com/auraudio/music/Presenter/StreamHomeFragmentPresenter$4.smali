.class Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;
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
        "Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->lambda$onData$0(Ljava/util/List;)V

    return-void
.end method

.method private synthetic lambda$onData$0(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mView:Lt5/i0$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/i0$a;->u0(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onData(Lretrofit2/Response;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;->albumWrapper:Lcom/auraudio/subsonicapi/response/GetAlbumListResponse$AlbumWrapper;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/GetAlbumListResponse$AlbumWrapper;->albumList:Ljava/util/List;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Presenter/Z4;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/Z4;-><init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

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
