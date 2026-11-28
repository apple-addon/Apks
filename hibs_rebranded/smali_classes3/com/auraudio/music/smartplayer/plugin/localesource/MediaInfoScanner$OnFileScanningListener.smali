.class public interface abstract Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnFileScanningListener"
.end annotation


# virtual methods
.method public abstract onScanDone()V
.end method

.method public abstract onScanStart()V
.end method

.method public abstract onScanning(Ljava/io/File;)V
.end method
