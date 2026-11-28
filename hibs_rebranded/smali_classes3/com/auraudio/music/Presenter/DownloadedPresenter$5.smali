.class Lcom/auraudio/music/Presenter/DownloadedPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/DownloadedPresenter;->showTracksDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->lambda$onCompleted$2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->lambda$onCompleted$0(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->lambda$onCompleted$1()V

    return-void
.end method

.method private synthetic lambda$onCompleted$0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showTracksDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCompleted$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->showTracksDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCompleted$2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 10
    .line 11
    new-instance v1, LP6/r1;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 18
    .line 19
    invoke-static {v3}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-direct {v1, v2, v3, v4}, LP6/r1;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Z)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$702(Lcom/auraudio/music/Presenter/DownloadedPresenter;LP6/r1;)LP6/r1;

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {v0, p1, p2}, LP6/r1;->z(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance p2, Lcom/auraudio/music/Presenter/u1;

    .line 48
    .line 49
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/u1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, LP6/r1;->setOnEncodingListener(LP6/r1$c;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance p2, Lcom/auraudio/music/Presenter/v1;

    .line 62
    .line 63
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/v1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, p2}, LP6/r1;->setOnTracksUIStyleListener(LP6/r1$d;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 70
    .line 71
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$700(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/r1;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, LP6/r1;->B()V

    .line 76
    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$500(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 40
    .line 41
    const v1, 0x7f13047f

    .line 42
    .line 43
    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$600(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 77
    .line 78
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_2

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 91
    .line 92
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    new-instance v1, Lcom/auraudio/music/Presenter/t1;

    .line 105
    .line 106
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/Presenter/t1;-><init>(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "error:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f13047f

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$500(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$400(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
