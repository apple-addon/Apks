.class interface abstract Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onDownloadCancelled(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
.end method

.method public abstract onDownloadCompleted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
.end method

.method public abstract onDownloadError(Lcom/google/android/exoplayer2/upstream/DataSpec;Ljava/io/IOException;)V
.end method

.method public abstract onDownloadProgressSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V
.end method

.method public abstract onDownloadStarted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
.end method

.method public abstract onDownloadTotalSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V
.end method
