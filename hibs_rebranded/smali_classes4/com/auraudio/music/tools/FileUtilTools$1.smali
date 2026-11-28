.class Lcom/auraudio/music/tools/FileUtilTools$1;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileUtilTools;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileUtilTools;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileUtilTools;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileUtilTools$1;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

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
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$1;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$000(Lcom/auraudio/music/tools/FileUtilTools;)Lcom/auraudio/music/tools/FileUtilTools$FileOperateCallback;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p1, Landroid/os/Message;->what:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$1;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$000(Lcom/auraudio/music/tools/FileUtilTools;)Lcom/auraudio/music/tools/FileUtilTools$FileOperateCallback;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Lcom/auraudio/music/tools/FileUtilTools$FileOperateCallback;->onSuccess()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget v0, p1, Landroid/os/Message;->what:I

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$1;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$000(Lcom/auraudio/music/tools/FileUtilTools;)Lcom/auraudio/music/tools/FileUtilTools$FileOperateCallback;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/FileUtilTools$FileOperateCallback;->onFailed(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method
