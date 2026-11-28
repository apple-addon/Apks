.class Lcom/auraudio/music/tools/FileStructure$1;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileStructure;->getFileStructure(Lcom/auraudio/music/tools/FileStructure$FinishScan;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileStructure;

.field final synthetic val$finishScan:Lcom/auraudio/music/tools/FileStructure$FinishScan;

.field final synthetic val$sd_path:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileStructure;Lcom/auraudio/music/tools/FileStructure$FinishScan;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileStructure$1;->this$0:Lcom/auraudio/music/tools/FileStructure;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileStructure$1;->val$finishScan:Lcom/auraudio/music/tools/FileStructure$FinishScan;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/FileStructure$1;->val$sd_path:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileStructure$1;->doInBackground([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method

.method public varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/tools/FileStructure$1;->this$0:Lcom/auraudio/music/tools/FileStructure;

    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$1;->val$sd_path:Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/FileStructure;->access$100(Lcom/auraudio/music/tools/FileStructure;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/FileStructure;->access$002(Lcom/auraudio/music/tools/FileStructure;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileStructure$1;->onPostExecute(Ljava/lang/Void;)V

    return-void
.end method

.method public onPostExecute(Ljava/lang/Void;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/tools/FileStructure$1;->val$finishScan:Lcom/auraudio/music/tools/FileStructure$FinishScan;

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$1;->this$0:Lcom/auraudio/music/tools/FileStructure;

    invoke-static {v0}, Lcom/auraudio/music/tools/FileStructure;->access$000(Lcom/auraudio/music/tools/FileStructure;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/tools/FileStructure$FinishScan;->finishScan(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lcom/auraudio/music/tools/FileStructure$1$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileStructure$1$1;-><init>(Lcom/auraudio/music/tools/FileStructure$1;)V

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public onPreExecute()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$1;->val$finishScan:Lcom/auraudio/music/tools/FileStructure$FinishScan;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/tools/FileStructure$FinishScan;->startScan()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
