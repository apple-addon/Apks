.class public interface abstract Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnDownloadListener"
.end annotation


# virtual methods
.method public abstract onComplete(Ljava/lang/String;)V
.end method

.method public abstract onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
.end method

.method public abstract onProgress(JJLjava/lang/String;I)V
.end method

.method public abstract onStart(Ljava/lang/String;J)V
.end method

.method public abstract onSuccess(Ljava/lang/String;)V
.end method
