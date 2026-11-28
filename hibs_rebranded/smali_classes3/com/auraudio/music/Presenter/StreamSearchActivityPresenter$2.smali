.class Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->fetchData(Ljava/lang/String;Lcom/auraudio/subsonicapi/IData;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

.field final synthetic val$data:Lcom/auraudio/subsonicapi/IData;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Lcom/auraudio/subsonicapi/IData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->val$data:Lcom/auraudio/subsonicapi/IData;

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
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->val$data:Lcom/auraudio/subsonicapi/IData;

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
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
            ">;",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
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
    new-instance v0, Lcom/google/gson/Gson;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 41
    .line 42
    new-instance p2, Ljava/lang/Exception;

    .line 43
    .line 44
    const-string v0, ""

    .line 45
    .line 46
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, p2, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 64
    .line 65
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 72
    .line 73
    if-eq p1, v0, :cond_1

    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 76
    .line 77
    new-instance v0, Ljava/lang/Exception;

    .line 78
    .line 79
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;

    .line 84
    .line 85
    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 86
    .line 87
    invoke-virtual {v1}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;

    .line 99
    .line 100
    iget-object p2, p2, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->error:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/auraudio/subsonicapi/SubsonicError;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-interface {p1, v0, p2}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;->val$data:Lcom/auraudio/subsonicapi/IData;

    .line 111
    .line 112
    invoke-interface {p1, p2}, Lcom/auraudio/subsonicapi/IData;->onData(Lretrofit2/Response;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method
