.class public final synthetic Lcom/auraudio/music/dingfang/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/DownloadingFragment3;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/r;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    return-void
.end method


# virtual methods
.method public final onStatusChanged(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/r;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->s1(Lcom/auraudio/music/dingfang/DownloadingFragment3;Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method
