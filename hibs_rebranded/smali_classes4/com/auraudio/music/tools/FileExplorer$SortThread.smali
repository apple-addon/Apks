.class Lcom/auraudio/music/tools/FileExplorer$SortThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SortThread"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileExplorer;->access$200(Lcom/auraudio/music/tools/FileExplorer;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 13
    .line 14
    iget-object v2, v2, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 29
    .line 30
    iget-object v2, v2, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 46
    .line 47
    iget-object v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 48
    .line 49
    iget-object v0, v0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 55
    .line 56
    iget-object v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$SortThread;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 64
    .line 65
    iget-object v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mHandler:Landroid/os/Handler;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    iget-object v0, v0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 69
    .line 70
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method
