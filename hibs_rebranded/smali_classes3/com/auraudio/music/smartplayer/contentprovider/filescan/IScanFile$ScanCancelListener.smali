.class public interface abstract Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ScanCancelListener"
.end annotation


# virtual methods
.method public abstract onCancelComplete()V
.end method

.method public abstract onCancelFail()V
.end method

.method public abstract onTimeout()V
.end method
