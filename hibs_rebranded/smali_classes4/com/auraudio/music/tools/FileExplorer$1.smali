.class Lcom/auraudio/music/tools/FileExplorer$1;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileExplorer$1;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/os/Message;->what:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "meverything:"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/tools/FileExplorer$1;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "TAG"

    .line 34
    .line 35
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$1;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/tools/FileExplorer;->access$000(Lcom/auraudio/music/tools/FileExplorer;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer$1;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/tools/FileExplorer;->access$100(Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/SortCallback;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/SortCallback;->UpdateDate(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/tools/FileExplorer$1;->this$0:Lcom/auraudio/music/tools/FileExplorer;

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    iput-boolean v0, p1, Lcom/auraudio/music/tools/FileExplorer;->LOADING_END:Z

    .line 64
    .line 65
    :cond_0
    return-void
.end method
