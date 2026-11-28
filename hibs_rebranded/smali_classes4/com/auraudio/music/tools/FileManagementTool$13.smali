.class Lcom/auraudio/music/tools/FileManagementTool$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileManagementTool;->deleteDialog(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;

.field final synthetic val$mSelectedList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->val$mSelectedList:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const v0, 0x7f1301f0

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iput-object p2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 30
    .line 31
    iget-object p2, p2, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 37
    .line 38
    const/4 p2, 0x0

    .line 39
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$802(Lcom/auraudio/music/tools/FileManagementTool;Z)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 43
    .line 44
    new-instance p2, Ljava/lang/Thread;

    .line 45
    .line 46
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->val$mSelectedList:Ljava/util/List;

    .line 51
    .line 52
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$2402(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$13;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2400(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 68
    .line 69
    .line 70
    return-void
.end method
