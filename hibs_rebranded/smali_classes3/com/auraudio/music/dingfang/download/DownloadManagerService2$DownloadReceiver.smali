.class public Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$000(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$000(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 22
    .line 23
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$002(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$000(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)Ljava/util/concurrent/ExecutorService;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 47
    .line 48
    invoke-direct {v0, v1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;-><init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
