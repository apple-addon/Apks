.class Lcom/auraudio/music/tools/SystemScreenTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/SystemScreenTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/SystemScreenTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/SystemScreenTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$3;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 3

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v0, 0x67

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$3;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/tools/SystemScreenTool;->access$100(Lcom/auraudio/music/tools/SystemScreenTool;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v0, 0x68

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$3;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SystemScreenTool;->updateProgress()Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool$3;->this$0:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/tools/SystemScreenTool;->access$200(Lcom/auraudio/music/tools/SystemScreenTool;)Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-wide/16 v1, 0x7d0

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method
