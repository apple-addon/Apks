.class Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateScanTask"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$200(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
