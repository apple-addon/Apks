.class Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->search(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/subsonicapi/IData<",
        "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

.field final synthetic val$keyword:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->val$keyword:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->lambda$onStart$0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->lambda$onData$1()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->lambda$onFailed$2()V

    return-void
.end method

.method private synthetic lambda$onData$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Lt5/m0$a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-interface {v0, v1}, Lt5/m0$a;->a(Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private synthetic lambda$onFailed$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Lt5/m0$a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-interface {v0, v1}, Lt5/m0$a;->a(Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private synthetic lambda$onStart$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    const-string v1, "loading..."

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public onData(Lretrofit2/Response;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/m5;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/m5;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getSongList()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 39
    .line 40
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2, v1}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, v1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Lt5/m0$a;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getArtistList()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v2, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getAlbumList()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iget-object v3, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 70
    .line 71
    invoke-virtual {v3}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getSongList()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-interface {v0, v1, v2, v3}, Lt5/m0$a;->T(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getArtistList()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    iget-object v0, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getAlbumList()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_2

    .line 101
    .line 102
    iget-object p1, p1, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;->getSongList()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_2

    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 119
    .line 120
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const v1, 0x7f1305a9

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->val$keyword:Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :goto_1
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/l5;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/l5;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    const-string p2, "Canceled"

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p2, :cond_0

    .line 36
    .line 37
    const-string p2, "Socket closed"

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-nez p2, :cond_0

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/k5;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/k5;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
