.class Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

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
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setFilePosition(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 33
    .line 34
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 39
    .line 40
    invoke-static {v2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v1, v0, v2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Ljava/util/List;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onLoadCompleted()V
    .locals 0

    return-void
.end method

.method public onLoadStart()V
    .locals 0

    return-void
.end method
