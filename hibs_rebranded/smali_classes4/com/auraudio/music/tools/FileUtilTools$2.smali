.class Lcom/auraudio/music/tools/FileUtilTools$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileUtilTools;->copyAssetsToSD(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/tools/FileUtilTools;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileUtilTools;

.field final synthetic val$sdPath:Ljava/lang/String;

.field final synthetic val$srcPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileUtilTools;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->val$srcPath:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->val$sdPath:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$100(Lcom/auraudio/music/tools/FileUtilTools;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->val$srcPath:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->val$sdPath:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/FileUtilTools;->access$200(Lcom/auraudio/music/tools/FileUtilTools;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$300(Lcom/auraudio/music/tools/FileUtilTools;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$400(Lcom/auraudio/music/tools/FileUtilTools;)Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/tools/FileUtilTools;->access$400(Lcom/auraudio/music/tools/FileUtilTools;)Landroid/os/Handler;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/tools/FileUtilTools$2;->this$0:Lcom/auraudio/music/tools/FileUtilTools;

    .line 44
    .line 45
    invoke-static {v1}, Lcom/auraudio/music/tools/FileUtilTools;->access$500(Lcom/auraudio/music/tools/FileUtilTools;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method
