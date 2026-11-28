.class public interface abstract Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "DownloadStartListener"
.end annotation


# virtual methods
.method public abstract callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZZ)V
.end method

.method public abstract onDownloadCompleted(Ljava/lang/String;)V
.end method

.method public abstract onDownloadFiled(Ljava/lang/String;)V
.end method

.method public abstract onDownloadPause(Ljava/lang/String;)V
.end method

.method public abstract onStartDownload(Ljava/lang/String;J)V
.end method
