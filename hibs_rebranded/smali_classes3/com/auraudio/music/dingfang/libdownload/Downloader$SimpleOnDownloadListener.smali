.class public Lcom/auraudio/music/dingfang/libdownload/Downloader$SimpleOnDownloadListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SimpleOnDownloadListener"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCancel(I)V
    .locals 0

    return-void
.end method

.method public onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    return-void
.end method

.method public onPause(I)V
    .locals 0

    return-void
.end method

.method public onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
    .locals 0

    return-void
.end method

.method public onStartOrResume(I)V
    .locals 0

    return-void
.end method
