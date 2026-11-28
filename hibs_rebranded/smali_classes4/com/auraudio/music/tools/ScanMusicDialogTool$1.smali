.class Lcom/auraudio/music/tools/ScanMusicDialogTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;->setActivity(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

.field final synthetic val$activity:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->val$activity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onRequestCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onRequestFilesPermissionBefore()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x7f130502

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->val$activity:Landroid/app/Activity;

    .line 13
    .line 14
    const v2, 0x7f1304ff

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;->val$activity:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {v3, v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v2, v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$002(Lcom/auraudio/music/tools/ScanMusicDialogTool;Landroid/view/View;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
