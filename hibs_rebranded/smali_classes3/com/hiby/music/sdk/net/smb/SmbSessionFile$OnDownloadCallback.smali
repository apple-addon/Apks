.class public interface abstract Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbSessionFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnDownloadCallback"
.end annotation


# virtual methods
.method public abstract onCompleted(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onFailed(Ljava/lang/Throwable;)V
.end method

.method public abstract onProgress(JJLjava/lang/String;)V
.end method
