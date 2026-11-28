.class Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SmbActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangedError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onListChanged()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/SmbActivityPresenter;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 39
    .line 40
    invoke-static {v2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v2, v3}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$1200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {v0, v1, v2}, Lt5/X$a;->r0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onLoadCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/X$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Landroid/app/Activity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->canBack()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setOnBackPressedCallbackEnable(Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public onLoadStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f13035a

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Lt5/X$a;->j0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
