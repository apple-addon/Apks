.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->showTracksDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->lambda$onCompleted$2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->lambda$onCompleted$0(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->lambda$onCompleted$1()V

    return-void
.end method

.method private synthetic lambda$onCompleted$0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->showTracksDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCompleted$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->showTracksDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCompleted$2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)LP6/r1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 10
    .line 11
    new-instance v1, LP6/r1;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    iget-object v3, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    invoke-direct {v1, v2, v3, v4}, LP6/r1;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$602(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;LP6/r1;)LP6/r1;

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)LP6/r1;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2}, LP6/r1;->z(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)LP6/r1;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, Lcom/auraudio/music/Presenter/D1;

    .line 42
    .line 43
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/D1;-><init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p2}, LP6/r1;->setOnEncodingListener(LP6/r1$c;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)LP6/r1;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, Lcom/auraudio/music/Presenter/E1;

    .line 56
    .line 57
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/E1;-><init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, LP6/r1;->setOnTracksUIStyleListener(LP6/r1$d;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)LP6/r1;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, LP6/r1;->B()V

    .line 70
    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_4

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 30
    .line 31
    const v1, 0x7f13047f

    .line 32
    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 67
    .line 68
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    invoke-static {}, LP6/r1;->o()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    new-instance v1, Lcom/auraudio/music/Presenter/C1;

    .line 85
    .line 86
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/Presenter/C1;-><init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 94
    .line 95
    const/4 v2, 0x2

    .line 96
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$002(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;I)I

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 100
    .line 101
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 102
    .line 103
    invoke-static {v1, p1, v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Landroid/util/SparseArray;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_4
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    const v0, 0x7f13047f

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
