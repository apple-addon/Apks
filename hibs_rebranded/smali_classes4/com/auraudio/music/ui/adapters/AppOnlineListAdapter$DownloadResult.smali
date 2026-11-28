.class Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadResult"
.end annotation


# instance fields
.field private MD5:Ljava/lang/String;

.field private mButtontext:Landroid/widget/TextView;

.field private mPackageName:Ljava/lang/String;

.field private mProgressBar:Landroid/widget/ProgressBar;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;Landroid/widget/ProgressBar;Lcom/auraudio/music/tools/AppOnlineInfo;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mProgressBar:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    invoke-virtual {p3}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p3}, Lcom/auraudio/music/tools/AppOnlineInfo;->getMd5()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->MD5:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mButtontext:Landroid/widget/TextView;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public onCompleted()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onCompleted()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mProgressBar:Landroid/widget/ProgressBar;

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mButtontext:Landroid/widget/TextView;

    .line 12
    .line 13
    const v1, 0x7f13033a

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->removeDownloadReq(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setPause()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public onErroe(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onErroe(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setPause()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onLoading(JJ)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    mul-long v0, v0, p1

    .line 4
    .line 5
    div-long/2addr v0, p3

    .line 6
    long-to-int v1, v0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mProgressBar:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 10
    .line 11
    .line 12
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setStop()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/io/FileInputStream;

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->MD5:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;->mPackageName:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->access$300(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    :goto_0
    return-void
.end method
