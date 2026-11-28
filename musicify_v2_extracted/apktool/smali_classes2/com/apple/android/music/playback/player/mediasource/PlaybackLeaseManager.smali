.class public interface abstract Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;,
        Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$ErrorCode;
    }
.end annotation


# virtual methods
.method public abstract addListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V
.end method

.method public abstract cancelPendingAssetRequests()V
.end method

.method public abstract endLease()V
.end method

.method public abstract getCurrentLeaseInformation()Ljava/lang/String;
.end method

.method public abstract isCurrentLeaseExpired()Z
.end method

.method public abstract isLeaseInProgress()Z
.end method

.method public abstract notifyLeaseEnded(ILjava/lang/String;)V
.end method

.method public abstract notifyLeaseErrorCondition(ILjava/lang/String;)V
.end method

.method public abstract refreshLeaseAutomatically(Z)V
.end method

.method public abstract release()V
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V
.end method

.method public abstract requestAsset(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V
.end method

.method public abstract requestLeaseAwait(Ljava/lang/String;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract resetPlaybackInitiationMode()V
.end method

.method public abstract setLeaseInProgress(Z)V
.end method

.method public abstract setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V
.end method

.method public abstract setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
.end method

.method public abstract shouldForceLeaseAcquisition()Z
.end method
