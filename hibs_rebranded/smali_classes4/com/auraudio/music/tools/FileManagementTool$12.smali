.class Lcom/auraudio/music/tools/FileManagementTool$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileManagementTool;->showWorkingDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2300(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2300(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$802(Lcom/auraudio/music/tools/FileManagementTool;Z)Z

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->updateDatas()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2400(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2400(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 61
    .line 62
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$802(Lcom/auraudio/music/tools/FileManagementTool;Z)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$12;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->updateDatas()V

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 75
    return p1
.end method
