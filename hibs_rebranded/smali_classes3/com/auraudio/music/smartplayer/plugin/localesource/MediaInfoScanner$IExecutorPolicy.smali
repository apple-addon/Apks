.class public interface abstract Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IExecutorPolicy"
.end annotation


# virtual methods
.method public abstract isSplitCUE()Z
.end method

.method public abstract onProgress(F)V
.end method

.method public abstract onScanAudioFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
.end method

.method public abstract onScanCueAudioList(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onScanError(Ljava/io/File;Ljava/lang/String;)V
.end method

.method public abstract onScanMediaFile(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V
.end method

.method public abstract onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V
.end method

.method public abstract useMediaFile()Z
.end method
