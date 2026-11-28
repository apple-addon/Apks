.class Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;->fetchDataOfRecommendToday(Lcom/auraudio/subsonicapi/IData;)V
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
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

.field final synthetic val$data:Lcom/auraudio/subsonicapi/IData;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->val$data:Lcom/auraudio/subsonicapi/IData;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    invoke-interface {p1, p2, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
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
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "resp:"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 32
    .line 33
    new-instance p2, Ljava/lang/Exception;

    .line 34
    .line 35
    const-string v0, ""

    .line 36
    .line 37
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, p2, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 49
    .line 50
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 55
    .line 56
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 63
    .line 64
    if-eq p1, v0, :cond_1

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 67
    .line 68
    new-instance v0, Ljava/lang/Exception;

    .line 69
    .line 70
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 75
    .line 76
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;

    .line 90
    .line 91
    iget-object p2, p2, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 92
    .line 93
    invoke-virtual {p2}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-interface {p1, v0, p2}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamHomeFragmentPresenter$6;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 102
    .line 103
    invoke-interface {p1, p2}, Lcom/auraudio/subsonicapi/IData;->onData(Lretrofit2/Response;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method
