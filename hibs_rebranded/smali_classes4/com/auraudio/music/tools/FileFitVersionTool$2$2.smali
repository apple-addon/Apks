.class Lcom/auraudio/music/tools/FileFitVersionTool$2$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileFitVersionTool$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/FileFitVersionTool$2;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileFitVersionTool$2;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2$2;->this$1:Lcom/auraudio/music/tools/FileFitVersionTool$2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2$2;->val$mDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileFitVersionTool;->getInstance()Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p1, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2$2;->val$mDialog:LP6/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
