.class Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileManagementTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MoveRunnable"
.end annotation


# instance fields
.field private list_selection:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;

.field private toFileDirectoryPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->list_selection:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->list_selection:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$100(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$002(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$202(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->list_selection:Ljava/util/List;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool;->moveFiles2(Ljava/util/List;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 28
    .line 29
    const/4 v1, 0x7

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 44
    .line 45
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 46
    .line 47
    const-wide/16 v2, 0x12c

    .line 48
    .line 49
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->list_selection:Ljava/util/List;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 61
    .line 62
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$600(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
