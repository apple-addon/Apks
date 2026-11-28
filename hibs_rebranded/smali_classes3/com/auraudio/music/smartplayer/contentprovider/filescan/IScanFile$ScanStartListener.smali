.class public interface abstract Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ScanStartListener"
.end annotation


# virtual methods
.method public abstract onStartFail()V
.end method

.method public abstract onStartReady()V
.end method

.method public abstract onTimeOut()V
.end method
