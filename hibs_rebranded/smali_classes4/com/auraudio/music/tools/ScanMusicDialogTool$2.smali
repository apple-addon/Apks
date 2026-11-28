.class Lcom/auraudio/music/tools/ScanMusicDialogTool$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

.field final synthetic val$isclickScanAll:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;->val$isclickScanAll:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 0

    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;->val$isclickScanAll:Z

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$100(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
