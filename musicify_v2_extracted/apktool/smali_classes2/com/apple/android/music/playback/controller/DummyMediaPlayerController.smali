.class public final Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u001a\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0010!\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u0007H\u0016J(\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0008\u0010\u0010\u001a\u00020\u0005H\u0016J\u0008\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0008\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0008\u0010\u0018\u001a\u00020\u0005H\u0016J\u0008\u0010\u0019\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016J\u0008\u0010\u001e\u001a\u00020\u0005H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\u0008\u0010 \u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J \u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000eH\u0016J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u000eH\u0016J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000eH\u0016J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020\u00052\u0008\u00104\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020\u00052\u0008\u00107\u001a\u0004\u0018\u0001082\u0008\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u00020\u00052\u0008\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010>\u001a\u00020\u00052\u0008\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u000eH\u0016J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0007H\u0016J\u0008\u0010E\u001a\u00020\u000eH\u0016J\u0008\u0010F\u001a\u00020\u000eH\u0016J\u0008\u0010G\u001a\u00020\u0017H\u0016J\u0008\u0010H\u001a\u00020\u0017H\u0016J\u0008\u0010I\u001a\u00020\u0017H\u0016J\u0008\u0010J\u001a\u00020\u0017H\u0016J\u000e\u0010K\u001a\u0008\u0012\u0004\u0012\u00020=0LH\u0016J\n\u0010M\u001a\u0004\u0018\u00010NH\u0016J\u0008\u0010O\u001a\u00020\u000eH\u0016J\u0008\u0010P\u001a\u00020\u000eH\u0016J\u0008\u0010Q\u001a\u00020\u000eH\u0016J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0008\u0010T\u001a\u00020\u0017H\u0016J\n\u0010U\u001a\u0004\u0018\u00010SH\u0016J\n\u0010V\u001a\u0004\u0018\u00010SH\u0016J\u0008\u0010W\u001a\u00020\u000eH\u0016J\u0008\u0010X\u001a\u00020\u000eH\u0016J\n\u0010Y\u001a\u0004\u0018\u00010SH\u0016J\u0008\u0010Z\u001a\u00020\u0007H\u0016J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u000eH\u0016J\u000e\u0010]\u001a\u0008\u0012\u0004\u0012\u00020N0^H\u0016J\u000e\u0010_\u001a\u0008\u0012\u0004\u0012\u00020N0^H\u0016J\u0008\u0010`\u001a\u00020\u0007H\u0016J\u0008\u0010a\u001a\u000202H\u0016J\u0008\u0010b\u001a\u00020\u0007H\u0016J\u0008\u0010c\u001a\u00020\u000eH\u0016J\u0008\u0010d\u001a\u00020\u000eH\u0016J\u0008\u0010e\u001a\u00020\u000eH\u0016J\u0008\u0010f\u001a\u00020\u000eH\u0016J\u0008\u0010g\u001a\u00020\u000eH\u0016J\u0008\u0010h\u001a\u000202H\u0016J\u0008\u0010i\u001a\u00020\u000eH\u0016J\u0008\u0010j\u001a\u00020\u000eH\u0016J\u0008\u0010k\u001a\u00020\u000eH\u0016J\u0008\u0010l\u001a\u00020\u000eH\u0016J\u0008\u0010m\u001a\u000202H\u0016J\u0008\u0010n\u001a\u00020\u000eH\u0016J\u0008\u0010o\u001a\u00020\u0007H\u0016J\u0008\u0010p\u001a\u00020\u0007H\u0016J\u0008\u0010q\u001a\u00020\u0007H\u0016J\u0008\u0010r\u001a\u00020\u0007H\u0016J\u0008\u0010s\u001a\u00020\u0007H\u0016J\u0008\u0010t\u001a\u00020\u0007H\u0016J\u0008\u0010u\u001a\u00020\u0007H\u0016J\u0008\u0010v\u001a\u00020\u0007H\u0016J\u0008\u0010w\u001a\u00020\u0007H\u0016J\u0008\u0010x\u001a\u00020\u0007H\u0016J\u0008\u0010y\u001a\u00020\u0007H\u0016J\u0008\u0010z\u001a\u00020\u0007H\u0016J\u0008\u0010{\u001a\u00020\u0007H\u0016J\u0008\u0010|\u001a\u00020}H\u0016J\u0010\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020\u0017H\u0016J\u000c\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\u0013\u0010\u0082\u0001\u001a\u00020\u00052\u0008\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\u0013\u0010\u0085\u0001\u001a\u00020\u00052\u0008\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0005H\u0016J\t\u0010\u0087\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010\u0088\u0001\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u000202H\u0016\u00a8\u0006\u008a\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;",
        "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
        "<init>",
        "()V",
        "restoreState",
        "",
        "requestLease",
        "",
        "block",
        "prepare",
        "queueProvider",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
        "playWhenReady",
        "playbackQueueInsertionType",
        "",
        "startPlaybackPosition",
        "play",
        "pause",
        "setPauseReason",
        "pauseReason",
        "stop",
        "seekToPosition",
        "position",
        "",
        "skipToPreviousItem",
        "skipToNextItem",
        "skipToQueueItemWithId",
        "playbackQueueId",
        "addQueueItems",
        "insertionType",
        "clearQueueSection",
        "removeProvider",
        "providerToRemove",
        "removeQueueItemWithId",
        "moveQueueItemWithId",
        "sourcePlaybackQueueId",
        "targetPlaybackQueueId",
        "moveTargetType",
        "setRepeatMode",
        "repeatMode",
        "setShuffleMode",
        "shuffleMode",
        "setCrossFadeState",
        "crossFadeState",
        "setCrossFadeDuration",
        "crossFadeDuration",
        "setVocalAttenuationMode",
        "vocalAttenuationState",
        "setVocalAttenuationLevel",
        "attenuationLevel",
        "",
        "setVideoOutputSurface",
        "videoOutputSurface",
        "Landroid/view/Surface;",
        "setTimedTextOutputHandler",
        "timedTextOutput",
        "Lcom/apple/android/music/playback/player/TimedTextOutput;",
        "handler",
        "Landroid/os/Handler;",
        "setTimedTextTrackSelection",
        "trackSelection",
        "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "setItemPositionProvider",
        "itemPositionProvider",
        "Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;",
        "setRadioLikeState",
        "radioLikeState",
        "setContinuousPlaybackState",
        "enabled",
        "getContinuousPlaybackState",
        "getPlaybackState",
        "getCurrentPosition",
        "getSavedPlaybackPosition",
        "getBufferedPosition",
        "getDuration",
        "getAvailableTracks",
        "",
        "getCurrentItem",
        "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
        "getPlaybackQueueIndex",
        "getPlaybackQueueItemCount",
        "getPlaybackQueueRepeatableItemCount",
        "getCurrentContainerStoreId",
        "",
        "getCurrentContainerPersistentId",
        "getContainerArtworkToken",
        "getCurrentContainerHashId",
        "getCurrentContainerType",
        "getCurrentContainerIndex",
        "getSourceContainerTitle",
        "getQueueHasMultipleContainers",
        "setQueueUpcomingItemsMaxCount",
        "maxCount",
        "getAllQueueItems",
        "",
        "getQueueItems",
        "isBuffering",
        "getPlaybackRate",
        "isLiveStream",
        "getRepeatMode",
        "getShuffleMode",
        "getCrossFadeMode",
        "getCrossFadeState",
        "getCrossFadeDuration",
        "getVocalAttenuationLevel",
        "getVocalAttenuationMode",
        "getVocalAttenuationState",
        "getVideoWidth",
        "getVideoHeight",
        "getVideoPixelAspectRatio",
        "getAudioVariant",
        "canSkipToNextItem",
        "canSkipToPreviousItem",
        "canSkipToQueueItem",
        "canSeek",
        "canSetRepeatMode",
        "canSetShuffleMode",
        "canSetContinuousPlaybackMode",
        "canSetCrossFadeMode",
        "canAppendToPlaybackQueue",
        "canPrependToPlaybackQueue",
        "canAddToQueueSection",
        "canEditPlaybackQueue",
        "canSetRadioLikeState",
        "getCurrentPlaybackFormat",
        "Lcom/apple/android/music/playback/player/PlaybackFormat;",
        "getTargetedPlaybackFormat",
        "itemSubscriptionId",
        "getPlaybackStoreConfiguration",
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;",
        "addListener",
        "listener",
        "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;",
        "removeListener",
        "setMediaAssetCacheUpdateWhenReady",
        "release",
        "setVolume",
        "newVolume",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    const-string p0, "listener"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    const-string p0, "queueProvider"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canAddToQueueSection()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canAppendToPlaybackQueue()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canEditPlaybackQueue()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canPrependToPlaybackQueue()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSeek()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetContinuousPlaybackMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetCrossFadeMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetRadioLikeState()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetRepeatMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSetShuffleMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSkipToNextItem()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSkipToPreviousItem()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public canSkipToQueueItem()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public clearQueueSection()V
    .locals 0

    .line 1
    return-void
.end method

.method public getAllQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public getAudioVariant()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getAvailableTracks()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public getBufferedPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContinuousPlaybackState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCrossFadeMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public getCurrentContainerHashId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentContainerIndex()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCurrentContainerPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCurrentContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentContainerType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public getCurrentPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaybackQueueIndex()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPlaybackQueueItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPlaybackQueueRepeatableItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPlaybackState()I
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    return p0
.end method

.method public getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getQueueHasMultipleContainers()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public getRepeatMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getSavedPlaybackPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getSourceContainerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public getVideoHeight()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVideoPixelAspectRatio()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVideoWidth()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationLevel()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getVocalAttenuationState()I
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    return p0
.end method

.method public isBuffering()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isLiveStream()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public moveQueueItemWithId(JJI)V
    .locals 0

    .line 1
    return-void
.end method

.method public pause()V
    .locals 0

    .line 1
    return-void
.end method

.method public play()V
    .locals 0

    .line 1
    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    const-string p0, "queueProvider"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V
    .locals 0

    .line 2
    const-string p0, "queueProvider"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 0

    .line 3
    const-string p0, "queueProvider"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 0

    .line 4
    const-string p0, "queueProvider"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    const-string p0, "listener"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    return-void
.end method

.method public removeQueueItemWithId(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public restoreState(ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public seekToPosition(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public setContinuousPlaybackState(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setCrossFadeDuration(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setCrossFadeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setMediaAssetCacheUpdateWhenReady()V
    .locals 0

    .line 1
    return-void
.end method

.method public setPauseReason(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setQueueUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setShuffleMode(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVocalAttenuationLevel(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVocalAttenuationMode(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setVolume(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic setVolume(Ljava/lang/Float;)V
    .locals 0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;->setVolume(F)V

    return-void
.end method

.method public skipToNextItem()V
    .locals 0

    .line 1
    return-void
.end method

.method public skipToPreviousItem()V
    .locals 0

    .line 1
    return-void
.end method

.method public skipToQueueItemWithId(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public stop()V
    .locals 0

    .line 1
    return-void
.end method
