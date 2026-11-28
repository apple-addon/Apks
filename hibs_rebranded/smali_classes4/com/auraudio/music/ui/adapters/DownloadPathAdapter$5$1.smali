.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->val$exitAppDialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

    .line 2
    .line 3
    iget p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mpos:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mFile:Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$400(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Lcom/auraudio/music/tools/FileManagementTool;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/util/List;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;->val$exitAppDialog:LP6/A;

    .line 36
    .line 37
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 38
    .line 39
    .line 40
    return-void
.end method
