.class Lcom/auraudio/music/tools/FileManagementTool$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$802(Lcom/auraudio/music/tools/FileManagementTool;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1000(Lcom/auraudio/music/tools/FileManagementTool;)LP6/A;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->updateDatas()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-boolean p1, p1, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 v0, 0x0

    .line 42
    iput-boolean v0, p1, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$11;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->showChooseDialog(Z)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method
