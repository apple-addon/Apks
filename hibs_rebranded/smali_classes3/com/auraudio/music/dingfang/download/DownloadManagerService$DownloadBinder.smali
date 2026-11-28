.class public Lcom/auraudio/music/dingfang/download/DownloadManagerService$DownloadBinder;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadManagerService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadBinder"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService$DownloadBinder;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getService()Lcom/auraudio/music/dingfang/download/DownloadManagerService;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService$DownloadBinder;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService;

    .line 2
    .line 3
    return-object v0
.end method
