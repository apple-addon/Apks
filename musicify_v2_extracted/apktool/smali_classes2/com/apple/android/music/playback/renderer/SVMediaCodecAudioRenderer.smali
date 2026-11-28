.class public final Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;
.super Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000c\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0012\u0010\u0012\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J.\u0010\"\u001a\u00020#2\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010$\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010%2\u0008\u0010\'\u001a\u0004\u0018\u00010(H\u0014R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;",
        "Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;",
        "context",
        "Landroid/content/Context;",
        "mediaCodecSelector",
        "Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;",
        "eventHandler",
        "Landroid/os/Handler;",
        "eventListener",
        "Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;",
        "decryptorWrapper",
        "Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;",
        "drmManager",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;",
        "audioCapabilities",
        "Lcom/google/android/exoplayer2/audio/AudioCapabilities;",
        "enableDelayOnAudioTrackReconfiguration",
        "",
        "audioProcessors",
        "",
        "Lcom/google/android/exoplayer2/audio/AudioProcessor;",
        "<init>",
        "(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V",
        "getEnableDelayOnAudioTrackReconfiguration",
        "()Z",
        "onInputFormatChanged",
        "",
        "formatHolder",
        "Lcom/google/android/exoplayer2/FormatHolder;",
        "invalidatePeriodId",
        "stream",
        "Lcom/google/android/exoplayer2/source/SampleStream;",
        "periodId",
        "",
        "supportsFormat",
        "",
        "drmSessionManager",
        "Lcom/google/android/exoplayer2/drm/DrmSessionManager;",
        "Lcom/google/android/exoplayer2/drm/FrameworkMediaCrypto;",
        "format",
        "Lcom/google/android/exoplayer2/Format;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final enableDelayOnAudioTrackReconfiguration:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;->Companion:Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer$Companion;

    .line 8
    .line 9
    const-string v0, "SVMediaCodecAudioRenderer"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public varargs constructor <init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V
    .locals 12

    move-object/from16 v0, p9

    const-string v1, "context"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "mediaCodecSelector"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "eventHandler"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "eventListener"

    move-object/from16 v6, p4

    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "decryptorWrapper"

    move-object/from16 v8, p5

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "drmManager"

    move-object/from16 v7, p6

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "audioCapabilities"

    move-object/from16 v9, p7

    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "audioProcessors"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move/from16 v10, p8

    .line 3
    invoke-direct/range {v2 .. v11}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V

    .line 4
    iput-boolean v10, p0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;->enableDelayOnAudioTrackReconfiguration:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;ILkotlin/jvm/internal/g;)V
    .locals 11

    move/from16 v0, p10

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move v9, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v10, p9

    goto :goto_1

    :cond_0
    move/from16 v9, p8

    goto :goto_0

    .line 1
    :goto_1
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V

    return-void
.end method


# virtual methods
.method public final getEnableDelayOnAudioTrackReconfiguration()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;->enableDelayOnAudioTrackReconfiguration:Z

    .line 2
    .line 3
    return p0
.end method

.method public invalidatePeriodId(Lcom/google/android/exoplayer2/source/SampleStream;J)V
    .locals 0

    .line 1
    const-string p0, "stream"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->getAssetInfo()Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setPeriodId(J)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onInputFormatChanged(Lcom/google/android/exoplayer2/FormatHolder;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    const-string v0, "formatHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->onInputFormatChanged(Lcom/google/android/exoplayer2/FormatHolder;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/BaseRenderer;->getStream()Lcom/google/android/exoplayer2/source/SampleStream;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v1

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->getAssetInfo()Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_1
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getPeriodId()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    :goto_1
    iget-object p1, p0, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->eventDispatcher:Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 38
    .line 39
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->getInputFormat()Lcom/google/android/exoplayer2/Format;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p1, v0, p0}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->inputFormatChanged(Ljava/lang/Object;Lcom/google/android/exoplayer2/Format;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public supportsFormat(Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Lcom/google/android/exoplayer2/drm/DrmSessionManager;Lcom/google/android/exoplayer2/Format;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;",
            "Lcom/google/android/exoplayer2/drm/DrmSessionManager<",
            "Lcom/google/android/exoplayer2/drm/FrameworkMediaCrypto;",
            ">;",
            "Lcom/google/android/exoplayer2/Format;",
            ")I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;->enableDelayOnAudioTrackReconfiguration:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p3, Lcom/google/android/exoplayer2/Format;->iTunesEncryptionScheme:Z

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {p3}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    invoke-static {p0}, Lcom/google/android/exoplayer2/RendererCapabilities;->create(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->supportsFormat(Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Lcom/google/android/exoplayer2/drm/DrmSessionManager;Lcom/google/android/exoplayer2/Format;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method
