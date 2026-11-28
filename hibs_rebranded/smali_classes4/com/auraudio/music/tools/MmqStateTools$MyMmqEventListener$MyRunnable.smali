.class Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyRunnable"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;->this$1:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;Lcom/auraudio/music/tools/MmqStateTools$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;-><init>(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;->this$1:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->access$400(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;->this$1:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;

    .line 8
    .line 9
    iget-boolean v2, v1, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->ismmq:Z

    .line 10
    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, v1, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->this$0:Lcom/auraudio/music/tools/MmqStateTools;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/MmqStateTools;->notifyMmqStateChange(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;->this$1:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;

    .line 19
    .line 20
    iget-boolean v1, v0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->ismmq:Z

    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->access$402(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;Z)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
