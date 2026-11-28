.class public final Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayer$Listener;
.implements Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u000e\n\u0002\u0010\u0003\n\u0002\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\tJ \u0010\'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016J\u0010\u0010+\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010,\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"H\u0016J \u0010.\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0016J\u0018\u00101\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016J\u001e\u00103\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u000c\u00104\u001a\u0008\u0012\u0004\u0012\u00020605H\u0016J\u001e\u00107\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u000c\u00108\u001a\u0008\u0012\u0004\u0012\u00020$09H\u0016J\u0018\u0010:\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0016J \u0010=\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u001aH\u0016J\u0018\u0010@\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010A\u001a\u00020BH\u0016J\u001a\u0010C\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0008\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010F\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0014H\u0016J\u0018\u0010H\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0014H\u0016J\u001e\u0010J\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u000c\u0010K\u001a\u0008\u0012\u0004\u0012\u00020L09H\u0016J \u0010M\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J \u0010P\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J(\u0010Q\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\u0006\u0010T\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020(2\u0006\u0010W\u001a\u00020\u0014H\u0016J\u0008\u0010X\u001a\u00020(H\u0002J\u0008\u0010Y\u001a\u00020(H\u0002J\u0008\u0010Z\u001a\u00020(H\u0002J\u0010\u0010[\u001a\u00020(2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010\\\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010]\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010^\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010_\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010`\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010a\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0014\u0010b\u001a\u0004\u0018\u00010\u000f2\u0008\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010e\u001a\u0004\u0018\u00010\u000f2\u0008\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010f\u001a\u0004\u0018\u00010\u000f2\u0008\u0010c\u001a\u0004\u0018\u00010dH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082D\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\n \u0010*\u0004\u0018\u00010\u00170\u0017X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006g"
    }
    d2 = {
        "Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;",
        "Lcom/apple/android/music/playback/player/MediaPlayer$Listener;",
        "Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "player",
        "Lcom/apple/android/music/playback/player/MediaPlayer;",
        "listener",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V",
        "getPlayerContext",
        "()Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "getPlayer",
        "()Lcom/apple/android/music/playback/player/MediaPlayer;",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "Ljava/lang/ref/WeakReference;",
        "MIN_SESSION_DURATION_MS",
        "",
        "MIN_SESSION_STALLING_PERIOD_MS",
        "sessionUUID",
        "Ljava/util/UUID;",
        "Ljava/util/UUID;",
        "startTimeMs",
        "",
        "stallStartTimeMs",
        "totalStallDurationMs",
        "stallCount",
        "errorCount",
        "startInterface",
        "tracksCount",
        "hasPlaybackStarted",
        "",
        "currentQueueItem",
        "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
        "currentAssetInfo",
        "Landroid/os/Bundle;",
        "onPlaybackStateChanged",
        "",
        "previousState",
        "currentState",
        "onPlaybackStateUpdated",
        "onBufferingStateChanged",
        "buffering",
        "onPlaybackIndexChanged",
        "previousIndex",
        "currentIndex",
        "onMetadataUpdated",
        "currentItem",
        "onAvailableTracksChanged",
        "tracks",
        "",
        "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "onPlaybackQueueChanged",
        "queueItems",
        "",
        "onPlaybackQueueItemsAdded",
        "playbackQueueItemsAdded",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;",
        "onItemEnded",
        "queueItem",
        "endPosition",
        "onPlayerError",
        "error",
        "Lcom/apple/android/music/playback/model/MediaPlayerException;",
        "onPlaybackModeChanged",
        "playbackModeContainer",
        "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;",
        "onPlaybackRepeatModeChanged",
        "currentRepeatMode",
        "onPlaybackShuffleModeChanged",
        "currentShuffleMode",
        "onPlaybackMetadataChanged",
        "metadataItems",
        "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
        "onSeekBegin",
        "seekStartPosition",
        "seekEndPosition",
        "onSeekEnd",
        "onVideoSizeChanged",
        "videoWidth",
        "videoHeight",
        "videoPixelAspectRatio",
        "",
        "onSkipInProgress",
        "delta",
        "resetStats",
        "maybeCreateReport",
        "createEventReportPayload",
        "createErrorReportPayload",
        "getErrorType",
        "getErrorCode",
        "getComponentErrorCode",
        "getSourceTypeFromError",
        "getSourceUrlFromError",
        "getSourceIdFromError",
        "getSourceTypeFromCause",
        "cause",
        "",
        "getSourceUrlFromCause",
        "getSourceIdFromCause",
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


# instance fields
.field private final MIN_SESSION_DURATION_MS:I

.field private final MIN_SESSION_STALLING_PERIOD_MS:I

.field private final TAG:Ljava/lang/String;

.field private currentAssetInfo:Landroid/os/Bundle;

.field private currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field private errorCount:I

.field private hasPlaybackStarted:Z

.field private final listener:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/MediaPlayer$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final player:Lcom/apple/android/music/playback/player/MediaPlayer;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private sessionUUID:Ljava/util/UUID;

.field private stallCount:I

.field private stallStartTimeMs:J

.field private startInterface:Ljava/lang/String;

.field private startTimeMs:J

.field private totalStallDurationMs:J

.field private tracksCount:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
    .locals 1

    .line 1
    const-string v0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "player"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "listener"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 22
    .line 23
    const-string p2, "PlaybackSessionEventHandler"

    .line 24
    .line 25
    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->TAG:Ljava/lang/String;

    .line 26
    .line 27
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 28
    .line 29
    invoke-direct {p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->listener:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    const/16 p2, 0xfa

    .line 35
    .line 36
    iput p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->MIN_SESSION_DURATION_MS:I

    .line 37
    .line 38
    const/16 p2, 0x32

    .line 39
    .line 40
    iput p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->MIN_SESSION_STALLING_PERIOD_MS:I

    .line 41
    .line 42
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 47
    .line 48
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 49
    .line 50
    .line 51
    move-result-wide p2

    .line 52
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startTimeMs:J

    .line 53
    .line 54
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    .line 56
    .line 57
    move-result-wide p2

    .line 58
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallStartTimeMs:J

    .line 59
    .line 60
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->getNetworkType()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startInterface:Ljava/lang/String;

    .line 69
    .line 70
    return-void
.end method

.method private final createErrorReportPayload(Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 13

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getErrorCode(Lcom/apple/android/music/playback/model/MediaPlayerException;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getComponentErrorCode(Lcom/apple/android/music/playback/model/MediaPlayerException;)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceTypeFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceUrlFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceIdFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 30
    .line 31
    invoke-interface {v6}, Lcom/apple/android/music/playback/player/MediaPlayer;->getOnPlayerErrorPosition()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    const/4 v8, 0x0

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v9, v8

    .line 44
    :goto_0
    if-eqz v9, :cond_1

    .line 45
    .line 46
    invoke-virtual {v9}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    :cond_1
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    iget-object v10, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 63
    .line 64
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    new-instance v10, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    :try_start_0
    const-string v11, "session-id"

    .line 73
    .line 74
    iget-object v12, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 75
    .line 76
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v11, "type"

    .line 87
    .line 88
    invoke-interface {v10, v11, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    const-string v0, "cause"

    .line 92
    .line 93
    invoke-interface {v10, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    const-string v0, "inner-cause"

    .line 97
    .line 98
    invoke-interface {v10, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    const-string v0, "innermost-cause"

    .line 102
    .line 103
    invoke-interface {v10, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v1, "error-code"

    .line 111
    .line 112
    invoke-interface {v10, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v1, "component-error-code"

    .line 120
    .line 121
    invoke-interface {v10, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const-string v0, "source-type"

    .line 125
    .line 126
    invoke-interface {v10, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    const-string v0, "url"

    .line 130
    .line 131
    invoke-interface {v10, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    const-string v0, "id"

    .line 135
    .line 136
    invoke-interface {v10, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    const-string v0, "on-player-error-position"

    .line 144
    .line 145
    invoke-interface {v10, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    const-string p1, "networkType"

    .line 149
    .line 150
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 151
    .line 152
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-interface {v0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->getNetworkType()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-interface {v10, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :catch_0
    move-exception p1

    .line 168
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->listener:Ljava/lang/ref/WeakReference;

    .line 172
    .line 173
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    check-cast p0, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 178
    .line 179
    if-eqz p0, :cond_2

    .line 180
    .line 181
    invoke-interface {p0, v10}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackErrorEventData(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_2
    return-void
.end method

.method private final createEventReportPayload()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentAssetInfo:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->resetStats()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 15
    .line 16
    int-to-long v4, v1

    .line 17
    div-long/2addr v2, v4

    .line 18
    :goto_0
    const-string v1, "id"

    .line 19
    .line 20
    const-string v2, ""

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    :cond_2
    move-object v0, v2

    .line 31
    :cond_3
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentAssetInfo:Landroid/os/Bundle;

    .line 32
    .line 33
    const-string v4, "url"

    .line 34
    .line 35
    if-eqz v3, :cond_4

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-nez v3, :cond_5

    .line 42
    .line 43
    :cond_4
    move-object v3, v2

    .line 44
    :cond_5
    iget-object v5, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentAssetInfo:Landroid/os/Bundle;

    .line 45
    .line 46
    if-eqz v5, :cond_7

    .line 47
    .line 48
    const-string v6, "source"

    .line 49
    .line 50
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    if-nez v5, :cond_6

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_6
    move-object v2, v5

    .line 58
    :cond_7
    :goto_1
    iget-object v5, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 59
    .line 60
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 61
    .line 62
    .line 63
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 64
    .line 65
    invoke-interface {v6}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-interface {v6}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->getNetworkType()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    new-instance v5, Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    :try_start_0
    const-string v6, "session-id"

    .line 81
    .line 82
    iget-object v7, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 83
    .line 84
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    invoke-interface {v5, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    const-string v0, "source-type"

    .line 94
    .line 95
    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    const-string v0, "duration"

    .line 102
    .line 103
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 104
    .line 105
    .line 106
    move-result-wide v1

    .line 107
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startTimeMs:J

    .line 108
    .line 109
    sub-long/2addr v1, v3

    .line 110
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    const-string v0, "stall-duration"

    .line 118
    .line 119
    iget-wide v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 120
    .line 121
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    const-string v0, "stall-count"

    .line 129
    .line 130
    iget v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 131
    .line 132
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const-string v0, "avg-stall-duration"

    .line 140
    .line 141
    iget v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 142
    .line 143
    if-nez v1, :cond_8

    .line 144
    .line 145
    const-wide/16 v1, 0x0

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 149
    .line 150
    int-to-long v6, v1

    .line 151
    div-long v1, v2, v6

    .line 152
    .line 153
    :goto_2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    const-string v0, "error-count"

    .line 161
    .line 162
    iget v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->errorCount:I

    .line 163
    .line 164
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    const-string v0, "stream-count"

    .line 172
    .line 173
    iget v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->tracksCount:I

    .line 174
    .line 175
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    const-string v0, "interface-start"

    .line 183
    .line 184
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startInterface:Ljava/lang/String;

    .line 185
    .line 186
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    const-string v0, "interface-end"

    .line 190
    .line 191
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 192
    .line 193
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v1}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->getNetworkType()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    .line 206
    .line 207
    goto :goto_3

    .line 208
    :catch_0
    move-exception v0

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    :goto_3
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->resetStats()V

    .line 213
    .line 214
    .line 215
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->listener:Ljava/lang/ref/WeakReference;

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    if-eqz v0, :cond_9

    .line 222
    .line 223
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->listener:Ljava/lang/ref/WeakReference;

    .line 224
    .line 225
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    check-cast p0, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 233
    .line 234
    invoke-interface {p0, v5}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackSessionEventData(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_9
    return-void
.end method

.method private final getComponentErrorCode(Lcom/apple/android/music/playback/model/MediaPlayerException;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p0, p0, Lcom/apple/android/music/playback/model/DrmException;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException"

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/playback/model/DrmException;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/DrmException;->getComponentErrorCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method private final getErrorCode(Lcom/apple/android/music/playback/model/MediaPlayerException;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/playback/model/DrmException;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException"

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/playback/model/DrmException;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/DrmException;->getErrorCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/playback/model/AudioRendererDecoderException;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/4 p0, -0x1

    .line 30
    return p0

    .line 31
    :cond_1
    instance-of p0, p0, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 32
    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.playback.model.AudioRendererException"

    .line 40
    .line 41
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/AudioRendererException;->getErrorCode()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0

    .line 51
    :cond_2
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method private final getErrorType(Lcom/apple/android/music/playback/model/MediaPlayerException;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p1, p0, Ljava/io/IOException;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    instance-of p1, p0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    return p0

    .line 17
    :cond_1
    instance-of p1, p0, Ljava/lang/OutOfMemoryError;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    const/4 p0, 0x4

    .line 22
    return p0

    .line 23
    :cond_2
    instance-of p0, p0, Ljava/lang/Exception;

    .line 24
    .line 25
    if-eqz p0, :cond_3

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_3
    const/4 p0, -0x1

    .line 30
    return p0
.end method

.method private final getSourceIdFromCause(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;->getBundle()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string p1, "id"

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method private final getSourceIdFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v1, "id"

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceIdFromCause(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    const-string p0, ""

    .line 30
    .line 31
    :cond_2
    return-object p0
.end method

.method private final getSourceTypeFromCause(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;->getBundle()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string p1, "source"

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method private final getSourceTypeFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v1, "source"

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceTypeFromCause(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    const-string p0, "unknown"

    .line 30
    .line 31
    :cond_2
    return-object p0
.end method

.method private final getSourceUrlFromCause(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;->getBundle()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string p1, "url"

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method private final getSourceUrlFromError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v1, "url"

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->getSourceUrlFromCause(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    const-string p0, ""

    .line 30
    .line 31
    :cond_2
    return-object p0
.end method

.method private final maybeCreateReport()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startTimeMs:J

    .line 10
    .line 11
    sub-long/2addr v0, v2

    .line 12
    iget v2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->MIN_SESSION_DURATION_MS:I

    .line 13
    .line 14
    int-to-long v2, v2

    .line 15
    cmp-long v0, v0, v2

    .line 16
    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->createEventReportPayload()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final resetStats()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->sessionUUID:Ljava/util/UUID;

    .line 6
    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startTimeMs:J

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallStartTimeMs:J

    .line 21
    .line 22
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 28
    .line 29
    iput v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->errorCount:I

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 32
    .line 33
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->getNetworkType()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->startInterface:Ljava/lang/String;

    .line 42
    .line 43
    iput v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->tracksCount:I

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->hasPlaybackStarted:Z

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentAssetInfo:Landroid/os/Bundle;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public final getPlayer()Lcom/apple/android/music/playback/player/MediaPlayer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tracks"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->tracksCount:I

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 27
    .line 28
    .line 29
    :cond_0
    iget p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->tracksCount:I

    .line 30
    .line 31
    if-lez p2, :cond_2

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 36
    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    cmp-long p2, v1, v3

    .line 50
    .line 51
    if-nez p2, :cond_1

    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentMediaAssetInfo()Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->currentAssetInfo:Landroid/os/Bundle;

    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method public onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V
    .locals 2

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->hasPlaybackStarted:Z

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 13
    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iput p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallStartTimeMs:J

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide p1

    .line 33
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallStartTimeMs:J

    .line 34
    .line 35
    sub-long/2addr p1, v0

    .line 36
    iget v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->MIN_SESSION_STALLING_PERIOD_MS:I

    .line 37
    .line 38
    int-to-long v0, v0

    .line 39
    cmp-long v0, p1, v0

    .line 40
    .line 41
    if-ltz v0, :cond_1

    .line 42
    .line 43
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 44
    .line 45
    add-long/2addr v0, p1

    .line 46
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->totalStallDurationMs:J

    .line 47
    .line 48
    iget p0, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 49
    .line 50
    int-to-long p0, p0

    .line 51
    div-long/2addr v0, p0

    .line 52
    return-void

    .line 53
    :cond_1
    iget p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 54
    .line 55
    add-int/lit8 p1, p1, -0x1

    .line 56
    .line 57
    iput p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->stallCount:I

    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    const-string p3, "player"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "queueItem"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->maybeCreateReport()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "currentItem"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    const-string p2, "player"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->maybeCreateReport()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "metadataItems"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getContinuousPlaybackMode()I

    .line 9
    .line 10
    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getRepeatMode()I

    .line 14
    .line 15
    .line 16
    :cond_1
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getShuffleMode()I

    .line 19
    .line 20
    .line 21
    :cond_2
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "queueItems"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "playbackQueueItemsAdded"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionType()I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getItemType()I

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionNotificationMode()I

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    const-string p2, "player"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->hasPlaybackStarted:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    if-ne p3, p1, :cond_0

    .line 12
    .line 13
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->hasPlaybackStarted:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 1

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "error"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of p1, p1, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->errorCount:I

    .line 24
    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    iput p1, p0, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->errorCount:I

    .line 28
    .line 29
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;->createErrorReportPayload(Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSkipInProgress(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V
    .locals 0

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
