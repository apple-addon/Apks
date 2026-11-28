.class public final synthetic Lcom/auraudio/music/dingfang/libdownload/internal/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStatusChanged(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->a(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method
