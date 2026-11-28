.class public interface abstract Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnDownloadListener"
.end annotation


# virtual methods
.method public abstract onCancel(I)V
.end method

.method public abstract onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
.end method

.method public abstract onPause(I)V
.end method

.method public abstract onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
.end method

.method public abstract onStartOrResume(I)V
.end method
