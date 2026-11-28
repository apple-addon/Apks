.class Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyDataSetObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V

    return-void
.end method


# virtual methods
.method public onChanged()V
    .locals 0

    return-void
.end method
