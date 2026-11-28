.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;
.super LV5/a;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/OperaDownFileManage;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LV5/a<",
        "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;",
        ">;",
        "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/OperaDownFileManage;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field private downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

.field private fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

.field private fileUrlStr:Ljava/lang/String;

.field private isPause:Z

.field private key:Ljava/lang/String;

.field private mDownloadDialog:Landroid/app/AlertDialog;

.field private mProgress:Landroid/widget/ProgressBar;

.field private manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

.field private outUrlStr:Ljava/lang/String;

.field private tvState:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(ZLandroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 8
    invoke-direct {p0}, LV5/a;-><init>()V

    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->context:Landroid/content/Context;

    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->outUrlStr:Ljava/lang/String;

    .line 11
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileUrlStr:Ljava/lang/String;

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->initManage()V

    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV5/a;-><init>()V

    .line 2
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 3
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileUrlStr:Ljava/lang/String;

    .line 4
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->outUrlStr:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->context:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->key:Ljava/lang/String;

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->initManage()V

    return-void
.end method

.method private initManage()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileUrlStr:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->outUrlStr:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setSavePath(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setListener(LV5/a;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->key:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->startDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public deleteDown()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->deleteDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getDownInfo()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->mDownloadDialog:Landroid/app/AlertDialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onCompleted()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onError(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onErroe(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->mDownloadDialog:Landroid/app/AlertDialog;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onNext(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->onNext(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    return-void
.end method

.method public onPuase()V
    .locals 2

    .line 1
    invoke-super {p0}, LV5/a;->onPuase()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onPause()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->tvState:Landroid/widget/TextView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "\u6682\u505c"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->tvState:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "\u5f00\u59cb"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStart()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStop()V
    .locals 5

    .line 1
    invoke-super {p0}, LV5/a;->onStop()V

    .line 2
    .line 3
    .line 4
    const-string v0, "\u505c\u6b62"

    .line 5
    .line 6
    const-string v1, "..."

    .line 7
    .line 8
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->mDownloadDialog:Landroid/app/AlertDialog;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    const-wide/16 v1, 0x0

    .line 21
    .line 22
    const-wide/16 v3, 0x64

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStop()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public setPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->pause(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setRestart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->key:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->startDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->stopDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public stopAll()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->manager:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->stopAllDown()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateProgress(JJ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->fileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->mProgress:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    long-to-int p4, p3

    .line 11
    invoke-virtual {v0, p4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 12
    .line 13
    .line 14
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->mProgress:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    long-to-int p2, p1

    .line 17
    invoke-virtual {p3, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
