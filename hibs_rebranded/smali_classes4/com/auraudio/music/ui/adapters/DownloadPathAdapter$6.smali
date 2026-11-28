.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->initFileTool()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public createFolderFinish()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$3;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$3;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public deletdThreadStart()V
    .locals 0

    return-void
.end method

.method public deletedEveryFile(Ljava/util/List;Ljava/io/File;Ljava/lang/Boolean;Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/File;",
            "Ljava/lang/Boolean;",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p2, p4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1, p4}, Lcom/auraudio/music/tools/AudioItemUtil;->deleteRelativeDB(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public deletedFinish(Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$4;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$4;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    return-void
.end method

.method public renameFileFinish()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$2;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
