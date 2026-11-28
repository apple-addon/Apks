.class Lcom/auraudio/music/tools/FileManagementTool$10;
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
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$10;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$10;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2100(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$10;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-boolean p1, p1, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$10;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p1, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$10;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->showChooseDialog(Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method
