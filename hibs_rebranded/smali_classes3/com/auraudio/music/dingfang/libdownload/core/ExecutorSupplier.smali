.class public interface abstract Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract forBackgroundTasks()Ljava/util/concurrent/Executor;
.end method

.method public abstract forDownloadTasks()Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;
.end method

.method public abstract forMainThreadTasks()Ljava/util/concurrent/Executor;
.end method
