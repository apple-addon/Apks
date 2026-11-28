.class Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyRunnable"
.end annotation


# instance fields
.field intent:Landroid/content/Intent;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;->intent:Landroid/content/Intent;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;->intent:Landroid/content/Intent;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$100(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method
