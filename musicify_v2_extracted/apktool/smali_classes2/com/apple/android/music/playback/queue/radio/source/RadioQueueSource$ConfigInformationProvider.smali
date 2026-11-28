.class public interface abstract Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ConfigInformationProvider"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008f\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H&J\u0008\u0010\u0004\u001a\u00020\u0003H&J\u0008\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0008\u0010\u0008\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u000c\u001a\u0004\u0018\u00010\u000bH&J\u0008\u0010\r\u001a\u00020\u000eH&J\u0008\u0010\u000f\u001a\u00020\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH&J\u0008\u0010\u0011\u001a\u00020\u0003H&J\u0008\u0010\u0012\u001a\u00020\u0003H&J\u0008\u0010\u0013\u001a\u00020\u0003H&J\u0008\u0010\u0014\u001a\u00020\u0003H&J\u0008\u0010\u0015\u001a\u00020\u0003H&J\u0008\u0010\u0016\u001a\u00020\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J\u0008\u0010\u0019\u001a\u00020\u000eH&J\u0008\u0010\u001a\u001a\u00020\u0003H&J\u0008\u0010\u001b\u001a\u00020\u001cH&J\u0008\u0010\u001d\u001a\u00020\u000eH&J\u0008\u0010\u001e\u001a\u00020\u000eH&\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;",
        "",
        "getStartItemIndex",
        "",
        "getCurrentIndex",
        "getRemovedTracksCount",
        "getCursor",
        "Landroid/database/Cursor;",
        "getMediaPlayerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "getStationId",
        "",
        "getStationHash",
        "isMatch",
        "",
        "isContinuePlayback",
        "getDeviceForwarded",
        "getInitialReasonType",
        "getReasonType",
        "getMaxRetryCount",
        "getMinTracksToMaintain",
        "getRequestMaxQueueSize",
        "getCancellationContext",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;",
        "getContainerId",
        "shouldFetchMoreTracks",
        "getNumTracksToFetch",
        "playbackQueueManager",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
        "hasStreamItem",
        "isLiveRadio",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getCancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;
.end method

.method public abstract getContainerId()Ljava/lang/String;
.end method

.method public abstract getCurrentIndex()I
.end method

.method public abstract getCursor()Landroid/database/Cursor;
.end method

.method public abstract getDeviceForwarded()Ljava/lang/String;
.end method

.method public abstract getInitialReasonType()I
.end method

.method public abstract getMaxRetryCount()I
.end method

.method public abstract getMediaPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
.end method

.method public abstract getMinTracksToMaintain()I
.end method

.method public abstract getNumTracksToFetch()I
.end method

.method public abstract getReasonType()I
.end method

.method public abstract getRemovedTracksCount()I
.end method

.method public abstract getRequestMaxQueueSize()I
.end method

.method public abstract getStartItemIndex()I
.end method

.method public abstract getStationHash()Ljava/lang/String;
.end method

.method public abstract getStationId()Ljava/lang/String;
.end method

.method public abstract hasStreamItem()Z
.end method

.method public abstract isContinuePlayback()Z
.end method

.method public abstract isLiveRadio()Z
.end method

.method public abstract isMatch()Z
.end method

.method public abstract playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
.end method

.method public abstract shouldFetchMoreTracks()Z
.end method
