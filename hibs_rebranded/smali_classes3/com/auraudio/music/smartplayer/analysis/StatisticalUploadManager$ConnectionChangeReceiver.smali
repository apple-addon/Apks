.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ConnectionChangeReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$300(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Landroid/net/ConnectivityManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 15
    .line 16
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->networkChanged(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
