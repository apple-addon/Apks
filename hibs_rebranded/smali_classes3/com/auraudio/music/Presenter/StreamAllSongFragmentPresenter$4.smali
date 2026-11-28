.class Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->fetchData(Lcom/auraudio/subsonicapi/IData;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

.field final synthetic val$data:Lcom/auraudio/subsonicapi/IData;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 5
    .line 6
    const-string v0, ""

    .line 7
    .line 8
    invoke-interface {p1, p2, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 8
    .line 9
    new-instance p2, Ljava/lang/Exception;

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p2, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 31
    .line 32
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 39
    .line 40
    if-eq p1, v0, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 43
    .line 44
    new-instance v0, Ljava/lang/Exception;

    .line 45
    .line 46
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 51
    .line 52
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 66
    .line 67
    iget-object p2, p2, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p1, v0, p2}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 78
    .line 79
    invoke-interface {p1, p2}, Lcom/auraudio/subsonicapi/IData;->onData(Lretrofit2/Response;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method
