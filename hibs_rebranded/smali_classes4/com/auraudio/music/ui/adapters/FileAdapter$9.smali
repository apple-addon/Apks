.class Lcom/auraudio/music/ui/adapters/FileAdapter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter;->initFileTool()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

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
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$9$4;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$4;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;)V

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, Landroid/content/Intent;

    .line 43
    .line 44
    const-string p3, "InitView_AudioFragment"

    .line 45
    .line 46
    invoke-direct {p2, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1, p4}, Lcom/auraudio/music/tools/AudioItemUtil;->deleteRelativeDB(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public deletedFinish(Ljava/util/List;Ljava/util/List;)V
    .locals 2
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
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/app/Activity;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    return-void

    .line 33
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;

    .line 41
    .line 42
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 8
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

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v7, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;

    .line 6
    .line 7
    move-object v1, v7

    .line 8
    move-object v2, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    move v5, p4

    .line 12
    move-object v6, p3

    .line 13
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v7}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 17
    .line 18
    .line 19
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
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;)V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$9$1;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$9$1;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
