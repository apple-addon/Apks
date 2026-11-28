.class public Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->unregistReceiver()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$202(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;Landroid/database/Cursor;)Landroid/database/Cursor;

    .line 24
    .line 25
    .line 26
    return-void
.end method
