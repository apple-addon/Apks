.class public final Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/AudioFadeControl;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;,
        Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0012\n\u0002\u0010\u0007\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008a\u0001B\'\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nB7\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\t\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008!\u0010\u001bJ#\u0010%\u001a\u00020\u00192\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"H\u0016\u00a2\u0006\u0004\u0008%\u0010&J#\u0010\'\u001a\u00020\u00112\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J+\u0010+\u001a\u00020\u00192\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J+\u0010-\u001a\u00020\u00112\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008-\u0010.J!\u0010/\u001a\u00020\u00112\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00085\u00104J\u000f\u00106\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00086\u00102J\u000f\u00107\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00087\u00102J\u000f\u00108\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00088\u00104J\u000f\u00109\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00089\u00104J\u000f\u0010:\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008:\u0010\u001bJ+\u0010;\u001a\u00020\u00192\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008;\u0010,J!\u0010=\u001a\u00020<2\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008=\u0010>J!\u0010?\u001a\u00020<2\u0008\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008?\u0010>J\u0017\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020<H\u0002\u00a2\u0006\u0004\u0008A\u0010BJ#\u0010E\u001a\u00020\u00192\u0008\u0010C\u001a\u0004\u0018\u00010\"2\u0008\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\u0019\u0010G\u001a\u00020\u00192\u0008\u0010C\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008G\u0010HJ#\u0010I\u001a\u00020\u00192\u0008\u0010C\u001a\u0004\u0018\u00010\"2\u0008\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008I\u0010FJ\u001b\u0010K\u001a\u0004\u0018\u00010J2\u0008\u0010C\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u0019\u0010M\u001a\u00020)2\u0008\u0010C\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ#\u0010O\u001a\u00020\u00192\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008O\u0010&J\u001b\u0010R\u001a\u0004\u0018\u00010Q2\u0008\u0010P\u001a\u0004\u0018\u00010JH\u0002\u00a2\u0006\u0004\u0008R\u0010SJ\u001d\u0010V\u001a\u00020U2\u000c\u0010T\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0006H\u0002\u00a2\u0006\u0004\u0008V\u0010WJ\u001d\u0010Y\u001a\u00020U2\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020<0\u0006H\u0002\u00a2\u0006\u0004\u0008Y\u0010ZJ!\u0010^\u001a\u00020]2\u0008\u0010[\u001a\u0004\u0018\u00010Q2\u0006\u0010\\\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008^\u0010_J#\u0010b\u001a\u00020\u00192\u0008\u0010`\u001a\u0004\u0018\u00010J2\u0008\u0010a\u001a\u0004\u0018\u00010JH\u0002\u00a2\u0006\u0004\u0008b\u0010cJG\u0010k\u001a\u00020\u00112\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020d2\u0006\u0010g\u001a\u00020)2\u0006\u0010h\u001a\u00020<2\u0006\u0010j\u001a\u00020i2\u0006\u0010`\u001a\u00020J2\u0006\u0010a\u001a\u00020JH\u0002\u00a2\u0006\u0004\u0008k\u0010lJ#\u0010n\u001a\u00020m2\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008n\u0010oJ\u000f\u0010p\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008p\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010rR\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010sR\u0016\u0010t\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR\u0016\u0010v\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010uR\u0016\u0010w\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0016\u0010y\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008y\u0010uR\u0016\u0010z\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008z\u0010{R\u0016\u0010|\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008|\u0010{R\"\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0}8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007fR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008#\u0010\u0080\u0001R\u0019\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008$\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010xR\u0018\u0010\u0082\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0082\u0001\u0010xR\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0010\u0010\u0086\u0001R\u0017\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0014\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u0089\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0089\u0001\u0010{\u00a8\u0006\u008b\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;",
        "Lcom/google/android/exoplayer2/AudioFadeControl;",
        "Lcom/apple/android/music/playback/player/MediaPlayer;",
        "mediaPlayer",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "",
        "Lcom/google/android/exoplayer2/Renderer;",
        "renderers",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;)V",
        "Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;",
        "fadeOutTransition",
        "fadeInTransition",
        "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V",
        "",
        "crossFadeState",
        "",
        "setCrossFadeState",
        "(I)V",
        "crossFadeDuration",
        "setCrossFadeDuration",
        "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;",
        "getCrossFadePhase",
        "()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;",
        "",
        "isCrossFadeEnabled",
        "()Z",
        "Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;",
        "fadeType",
        "audioFadeTransition",
        "setFadeAudioEffect",
        "(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V",
        "isCrossFadeInProgress",
        "Lcom/google/android/exoplayer2/MediaPeriodHolder;",
        "fadeOutPeriodHolder",
        "fadeInPeriodHolder",
        "canFadeBetweenPeriods",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z",
        "prepareForCrossFade",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V",
        "",
        "rendererPositionUs",
        "maybeStartCrossFading",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z",
        "doCrossFade",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V",
        "maybeDoFadeOut",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V",
        "pauseFadeOut",
        "()V",
        "getCrossFadeState",
        "()I",
        "getCrossFadeDuration",
        "resumeFadeOut",
        "reset",
        "getFadeOutRendererIndex",
        "getFadeInRendererIndex",
        "isSeamlessTransitionEnabled",
        "setCrossFadeInProgress",
        "",
        "doFadeOut",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F",
        "doFadeIn",
        "fadeInTimeNormalized",
        "calculateFadeInLevel",
        "(F)F",
        "periodHolder",
        "transition",
        "canMediaPeriodFade",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z",
        "isCorrectMediaType",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z",
        "isMediaPeriodReady",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "getPlayerMediaItemFromPeriodHolder",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "getMediaPeriodUid",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J",
        "areTheSameMediaPeriods",
        "fadeMediaItem",
        "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;",
        "getAudioAnalysis",
        "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;",
        "integerArray",
        "",
        "convertIntegerArrayToFloatArray",
        "([Ljava/lang/Integer;)[F",
        "fArray",
        "convertFloatArrayTofloatArray",
        "([Ljava/lang/Float;)[F",
        "audioAnalysis",
        "duration",
        "Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;",
        "prepareFeature",
        "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;",
        "fadeOutMediaItem",
        "fadeInMediaItem",
        "setComposerTransition",
        "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z",
        "Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;",
        "lead",
        "follow",
        "leadDuration",
        "secondTrackOffset",
        "Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;",
        "renderingSpecs",
        "setAutomations",
        "(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V",
        "LNj/r0;",
        "computeTransitionJob",
        "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;",
        "isTransitionDataAvailable",
        "Lcom/apple/android/music/playback/player/MediaPlayer;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "[Lcom/google/android/exoplayer2/Renderer;",
        "msBetweenMessages",
        "J",
        "secondTrackOffsetUs",
        "paused",
        "Z",
        "lastMsgTs",
        "fadeInLevel",
        "F",
        "fadeOutLevel",
        "Ljava/util/HashMap;",
        "transitionsMap",
        "Ljava/util/HashMap;",
        "Lcom/google/android/exoplayer2/MediaPeriodHolder;",
        "isComputeTransitionJobExecuted",
        "transitionDataAvailable",
        "LNj/G;",
        "fadeAudioControlScope",
        "LNj/G;",
        "I",
        "fadePhase",
        "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;",
        "crossingTimeUs",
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
.field private static final CROSS_POINT_TOLERANCE_US:J = 0x186a0L

.field public static final Companion:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

.field private static final MAX_MS_BETWEEN_MESSAGES:J = 0x1f4L

.field private static final MAX_VOLUME:F = 1.0f

.field private static final MIN_MS_BETWEEN_MESSAGES:J = 0xc8L

.field private static final MIN_VOLUME:F = 0.0f

.field private static final NUM_MESSAGES:I = 0x14

.field private static final TAG:Ljava/lang/String; = "PlayerAudioFadeControl"

.field private static final supportsCrossFade:Z


# instance fields
.field private crossFadeDuration:I

.field private crossFadeState:I

.field private crossingTimeUs:F

.field private final fadeAudioControlScope:LNj/G;

.field private fadeInLevel:F

.field private fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

.field private fadeOutLevel:F

.field private fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

.field private fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

.field private isComputeTransitionJobExecuted:Z

.field private lastMsgTs:J

.field private final mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

.field private msBetweenMessages:J

.field private paused:Z

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final renderers:[Lcom/google/android/exoplayer2/Renderer;

.field private secondTrackOffsetUs:J

.field private volatile transitionDataAvailable:Z

.field private transitionsMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;",
            "Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->Companion:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

    .line 8
    .line 9
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    xor-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    sput-boolean v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->supportsCrossFade:Z

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;)V
    .locals 4

    const-string v0, "mediaPlayer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playerContext"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "renderers"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x1f4

    .line 2
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J

    const-wide v0, 0x7fffffffffffffffL

    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->secondTrackOffsetUs:J

    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    iput v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 5
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v2

    const-string v3, "newSingleThreadExecutor(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v3, LNj/j0;

    invoke-direct {v3, v2}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 7
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeAudioControlScope:LNj/G;

    const/4 v2, 0x2

    .line 8
    iput v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 9
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 11
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 12
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 13
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 14
    sget-object p2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    new-instance p3, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    invoke-direct {p3}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>()V

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    sget-object p2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    new-instance p3, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    invoke-direct {p3}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>()V

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 17
    iput-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V
    .locals 2

    const-string v0, "mediaPlayer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playerContext"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "renderers"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fadeOutTransition"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fadeInTransition"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x1f4

    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J

    const-wide v0, 0x7fffffffffffffffL

    .line 20
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->secondTrackOffsetUs:J

    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 22
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    const-string v1, "newSingleThreadExecutor(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    new-instance v1, LNj/j0;

    invoke-direct {v1, v0}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 24
    invoke-static {v1}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeAudioControlScope:LNj/G;

    const/4 v0, 0x2

    .line 25
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 26
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 28
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 29
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 30
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 31
    sget-object p2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    invoke-virtual {p1, p2, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    sget-object p2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    invoke-interface {p1, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    return-void
.end method

.method public static final synthetic access$getPlayerMediaItemFromPeriodHolder(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSupportsCrossFade$cp()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->supportsCrossFade:Z

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$setComposerTransition(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setComposerTransition(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$setComputeTransitionJobExecuted$p(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isComputeTransitionJobExecuted:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final areSequentialItems(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->Companion:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;->areSequentialItems(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private final areTheSameMediaPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getMediaPeriodUid(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getMediaPeriodUid(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    cmp-long p0, v0, p0

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final calculateFadeInLevel(F)F
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object v2, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v1, v2, v1

    .line 30
    .line 31
    :goto_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    packed-switch v1, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    move p0, v2

    .line 38
    goto :goto_3

    .line 39
    :pswitch_0
    int-to-double v3, v3

    .line 40
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    float-to-double p0, p1

    .line 45
    const-wide/high16 v7, 0x3fe0000000000000L    # 0.5

    .line 46
    .line 47
    sub-double/2addr p0, v7

    .line 48
    mul-double/2addr p0, v5

    .line 49
    invoke-static {p0, p1}, Ljava/lang/Math;->exp(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide p0

    .line 53
    add-double/2addr p0, v3

    .line 54
    :goto_1
    div-double/2addr v3, p0

    .line 55
    double-to-float p0, v3

    .line 56
    goto :goto_3

    .line 57
    :pswitch_1
    int-to-double v3, v3

    .line 58
    float-to-double p0, p1

    .line 59
    sub-double/2addr v3, p0

    .line 60
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 61
    .line 62
    .line 63
    move-result-wide p0

    .line 64
    :goto_2
    double-to-float p0, p0

    .line 65
    goto :goto_3

    .line 66
    :pswitch_2
    int-to-double v3, v3

    .line 67
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 68
    .line 69
    .line 70
    move-result-wide v5

    .line 71
    sub-double/2addr v3, v5

    .line 72
    float-to-double v5, p1

    .line 73
    mul-double/2addr v3, v5

    .line 74
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    add-double/2addr v5, v3

    .line 79
    invoke-static {v5, v6}, Ljava/lang/Math;->log(D)D

    .line 80
    .line 81
    .line 82
    move-result-wide v3

    .line 83
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    invoke-static {p0, p1}, Ljava/lang/Math;->log(D)D

    .line 88
    .line 89
    .line 90
    move-result-wide p0

    .line 91
    goto :goto_1

    .line 92
    :pswitch_3
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 93
    .line 94
    .line 95
    move-result-wide v4

    .line 96
    int-to-double v6, v3

    .line 97
    float-to-double v8, p1

    .line 98
    sub-double v8, v6, v8

    .line 99
    .line 100
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    sub-double/2addr v3, v6

    .line 105
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 106
    .line 107
    .line 108
    move-result-wide p0

    .line 109
    sub-double/2addr p0, v6

    .line 110
    goto :goto_1

    .line 111
    :pswitch_4
    int-to-double v3, v3

    .line 112
    float-to-double p0, p1

    .line 113
    sub-double/2addr v3, p0

    .line 114
    const-wide/high16 p0, 0x4008000000000000L    # 3.0

    .line 115
    .line 116
    invoke-static {v3, v4, p0, p1}, Ljava/lang/Math;->pow(DD)D

    .line 117
    .line 118
    .line 119
    move-result-wide p0

    .line 120
    goto :goto_2

    .line 121
    :pswitch_5
    int-to-float p0, v3

    .line 122
    sub-float/2addr p0, p1

    .line 123
    :goto_3
    invoke-static {v2, p0}, Ljava/lang/Math;->min(FF)F

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    return p0

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final canMediaPeriodFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isCorrectMediaType(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isMediaPeriodReady(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final computeTransitionJob(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeAudioControlScope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;-><init>(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private final convertFloatArrayTofloatArray([Ljava/lang/Float;)[F
    .locals 3

    .line 1
    array-length p0, p1

    .line 2
    new-array p0, p0, [F

    .line 3
    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 7
    .line 8
    aget-object v2, p1, v1

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    aput v2, p0, v1

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object p0
.end method

.method private final convertIntegerArrayToFloatArray([Ljava/lang/Integer;)[F
    .locals 3

    .line 1
    array-length p0, p1

    .line 2
    new-array p0, p0, [F

    .line 3
    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 7
    .line 8
    aget-object v2, p1, v1

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    aput v2, p0, v1

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method private final doFadeIn(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_0
    iget-object v2, p1, Lcom/google/android/exoplayer2/MediaPeriodHolder;->info:Lcom/google/android/exoplayer2/MediaPeriodInfo;

    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isTransitionDataAvailable()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x2

    .line 29
    const-string v5, "PlayerAudioFadeControl"

    .line 30
    .line 31
    if-eqz v3, :cond_3

    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 34
    .line 35
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, p2, p3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide p2

    .line 42
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    cmp-long v2, p2, v2

    .line 47
    .line 48
    if-gez v2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    new-instance p1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v0, "doFadeIn() EARLY fadeInRendererIdx: "

    .line 61
    .line 62
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string p0, " fadeInVol: 0.0 positionInPeriodTime: "

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p0, " fadeInStartTime: "

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 93
    .line 94
    .line 95
    move-result-wide v1

    .line 96
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 97
    .line 98
    .line 99
    move-result-wide v6

    .line 100
    add-long/2addr v6, v1

    .line 101
    cmp-long v1, p2, v6

    .line 102
    .line 103
    const/high16 v2, 0x3f800000    # 1.0f

    .line 104
    .line 105
    if-lez v1, :cond_2

    .line 106
    .line 107
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    aget-object p0, p0, v1

    .line 114
    .line 115
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {p0, v4, v1}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 127
    .line 128
    .line 129
    move-result-wide v3

    .line 130
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    add-long/2addr v0, v3

    .line 135
    new-instance p1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    const-string v3, "doFadeIn() LATE fadeInRendererIdx: "

    .line 138
    .line 139
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string p0, " fadeInVol: 1.0 positionInPeriodTime: "

    .line 146
    .line 147
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string p0, " fadeInDuration: "

    .line 154
    .line 155
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    return v2

    .line 169
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 170
    .line 171
    .line 172
    move-result-wide v6

    .line 173
    sub-long/2addr v6, p2

    .line 174
    long-to-float p2, v6

    .line 175
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 176
    .line 177
    .line 178
    move-result-wide v0

    .line 179
    long-to-float p3, v0

    .line 180
    div-float/2addr p2, p3

    .line 181
    add-float/2addr p2, v2

    .line 182
    goto :goto_0

    .line 183
    :cond_3
    iget-wide v1, v2, Lcom/google/android/exoplayer2/MediaPeriodInfo;->startPositionUs:J

    .line 184
    .line 185
    invoke-virtual {p1, p2, p3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 186
    .line 187
    .line 188
    move-result-wide p2

    .line 189
    sub-long/2addr v1, p2

    .line 190
    long-to-float p2, v1

    .line 191
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 192
    .line 193
    .line 194
    move-result-wide v0

    .line 195
    long-to-float p3, v0

    .line 196
    div-float/2addr p2, p3

    .line 197
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->calculateFadeInLevel(F)F

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 204
    .line 205
    .line 206
    move-result p3

    .line 207
    aget-object p0, p0, p3

    .line 208
    .line 209
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    invoke-interface {p0, v4, p3}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    new-instance p1, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string p3, "doFadeIn() fadeInRendererIdx: "

    .line 223
    .line 224
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string p0, " fadeInVol: "

    .line 231
    .line 232
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    return p2

    .line 246
    :cond_4
    :goto_1
    return v1
.end method

.method private final doFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p1, :cond_5

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_0
    iget-object v2, p1, Lcom/google/android/exoplayer2/MediaPeriodHolder;->info:Lcom/google/android/exoplayer2/MediaPeriodInfo;

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isTransitionDataAvailable()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x2

    .line 25
    const-string v5, "PlayerAudioFadeControl"

    .line 26
    .line 27
    const/high16 v6, 0x3f800000    # 1.0f

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, p2, p3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide p2

    .line 35
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    cmp-long v2, p2, v2

    .line 40
    .line 41
    if-gez v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v2, "doFadeOut() EARLY fadeOutRendererIdx: "

    .line 54
    .line 55
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p0, " fadeOutVol: 1.0 positionInPeriodTime: "

    .line 62
    .line 63
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p0, " fadeOutStartTime: "

    .line 70
    .line 71
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return v6

    .line 85
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 86
    .line 87
    .line 88
    move-result-wide v2

    .line 89
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 90
    .line 91
    .line 92
    move-result-wide v7

    .line 93
    add-long/2addr v7, v2

    .line 94
    cmp-long v2, p2, v7

    .line 95
    .line 96
    if-lez v2, :cond_2

    .line 97
    .line 98
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    aget-object p0, p0, v2

    .line 105
    .line 106
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {p0, v4, v2}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 122
    .line 123
    .line 124
    move-result-wide v6

    .line 125
    add-long/2addr v6, v2

    .line 126
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v0, "doFadeOut() LATE fadeOutRendererIdx: "

    .line 129
    .line 130
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p0, " fadeOutVol: 0.0 positionInPeriodTime: "

    .line 137
    .line 138
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p0, " fadeOutDuration: "

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    return v1

    .line 160
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 161
    .line 162
    .line 163
    move-result-wide v2

    .line 164
    sub-long/2addr v2, p2

    .line 165
    long-to-float p2, v2

    .line 166
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 167
    .line 168
    .line 169
    move-result-wide v2

    .line 170
    :goto_0
    long-to-float p3, v2

    .line 171
    div-float/2addr p2, p3

    .line 172
    add-float/2addr p2, v6

    .line 173
    goto :goto_1

    .line 174
    :cond_3
    iget-wide v7, v2, Lcom/google/android/exoplayer2/MediaPeriodInfo;->startPositionUs:J

    .line 175
    .line 176
    iget-wide v2, v2, Lcom/google/android/exoplayer2/MediaPeriodInfo;->durationUs:J

    .line 177
    .line 178
    add-long/2addr v7, v2

    .line 179
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 180
    .line 181
    .line 182
    move-result-wide v2

    .line 183
    sub-long/2addr v7, v2

    .line 184
    invoke-virtual {p1, p2, p3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 185
    .line 186
    .line 187
    move-result-wide p2

    .line 188
    sub-long/2addr v7, p2

    .line 189
    long-to-float p2, v7

    .line 190
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 191
    .line 192
    .line 193
    move-result-wide v2

    .line 194
    goto :goto_0

    .line 195
    :goto_1
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 196
    .line 197
    .line 198
    move-result-object p3

    .line 199
    const/4 v2, -0x1

    .line 200
    if-nez p3, :cond_4

    .line 201
    .line 202
    move p3, v2

    .line 203
    goto :goto_2

    .line 204
    :cond_4
    sget-object v3, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 205
    .line 206
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 207
    .line 208
    .line 209
    move-result p3

    .line 210
    aget p3, v3, p3

    .line 211
    .line 212
    :goto_2
    const/4 v3, 0x1

    .line 213
    packed-switch p3, :pswitch_data_0

    .line 214
    .line 215
    .line 216
    move p2, v6

    .line 217
    goto :goto_4

    .line 218
    :pswitch_0
    int-to-double v7, v3

    .line 219
    int-to-double v2, v2

    .line 220
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 221
    .line 222
    .line 223
    move-result-wide v9

    .line 224
    mul-double/2addr v9, v2

    .line 225
    float-to-double p2, p2

    .line 226
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 227
    .line 228
    sub-double/2addr p2, v2

    .line 229
    mul-double/2addr p2, v9

    .line 230
    invoke-static {p2, p3}, Ljava/lang/Math;->exp(D)D

    .line 231
    .line 232
    .line 233
    move-result-wide p2

    .line 234
    add-double/2addr p2, v7

    .line 235
    div-double/2addr v7, p2

    .line 236
    double-to-float p2, v7

    .line 237
    goto :goto_4

    .line 238
    :pswitch_1
    float-to-double p2, p2

    .line 239
    invoke-static {p2, p3}, Ljava/lang/Math;->sqrt(D)D

    .line 240
    .line 241
    .line 242
    move-result-wide p2

    .line 243
    :goto_3
    double-to-float p2, p2

    .line 244
    goto :goto_4

    .line 245
    :pswitch_2
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 246
    .line 247
    .line 248
    move-result-wide v7

    .line 249
    int-to-double v2, v3

    .line 250
    sub-double/2addr v7, v2

    .line 251
    float-to-double p2, p2

    .line 252
    mul-double/2addr v7, p2

    .line 253
    add-double/2addr v7, v2

    .line 254
    invoke-static {v7, v8}, Ljava/lang/Math;->log(D)D

    .line 255
    .line 256
    .line 257
    move-result-wide p2

    .line 258
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 259
    .line 260
    .line 261
    move-result-wide v2

    .line 262
    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    .line 263
    .line 264
    .line 265
    move-result-wide v2

    .line 266
    div-double/2addr p2, v2

    .line 267
    goto :goto_3

    .line 268
    :pswitch_3
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 269
    .line 270
    .line 271
    move-result-wide v7

    .line 272
    float-to-double p2, p2

    .line 273
    invoke-static {v7, v8, p2, p3}, Ljava/lang/Math;->pow(DD)D

    .line 274
    .line 275
    .line 276
    move-result-wide p2

    .line 277
    int-to-double v2, v3

    .line 278
    sub-double/2addr p2, v2

    .line 279
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 280
    .line 281
    .line 282
    move-result-wide v7

    .line 283
    sub-double/2addr v7, v2

    .line 284
    div-double/2addr p2, v7

    .line 285
    goto :goto_3

    .line 286
    :pswitch_4
    float-to-double p2, p2

    .line 287
    const-wide/high16 v2, 0x4008000000000000L    # 3.0

    .line 288
    .line 289
    invoke-static {p2, p3, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 290
    .line 291
    .line 292
    move-result-wide p2

    .line 293
    goto :goto_3

    .line 294
    :goto_4
    :pswitch_5
    invoke-static {v6, p2}, Ljava/lang/Math;->min(FF)F

    .line 295
    .line 296
    .line 297
    move-result p2

    .line 298
    invoke-static {v1, p2}, Ljava/lang/Math;->max(FF)F

    .line 299
    .line 300
    .line 301
    move-result p2

    .line 302
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 303
    .line 304
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 305
    .line 306
    .line 307
    move-result p3

    .line 308
    aget-object p0, p0, p3

    .line 309
    .line 310
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 311
    .line 312
    .line 313
    move-result-object p3

    .line 314
    invoke-interface {p0, v4, p3}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 318
    .line 319
    .line 320
    move-result p0

    .line 321
    new-instance p1, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    const-string p3, "doFadeOut() fadeOutRendererIdx: "

    .line 324
    .line 325
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    const-string p0, " fadeOutVol: "

    .line 332
    .line 333
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    invoke-static {v5, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    return p2

    .line 347
    :cond_5
    :goto_5
    return v1

    .line 348
    nop

    .line 349
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final getAudioAnalysis(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;
    .locals 1

    .line 1
    const-string p0, "PlayerAudioFadeControl"

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    sget-object v0, Ln9/d;->d:Ln9/d;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ln9/d;

    .line 16
    .line 17
    invoke-direct {v0}, Ln9/d;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Ln9/d;->d:Ln9/d;

    .line 21
    .line 22
    :cond_0
    sget-object v0, Ln9/d;->d:Ln9/d;

    .line 23
    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Ln9/d;->e(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-string p1, "fadeMediaItem subscriptionId is null"

    .line 33
    .line 34
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const-string p1, "fadeMediaItem is null"

    .line 39
    .line 40
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    const/4 p1, 0x0

    .line 44
    :goto_1
    if-nez p1, :cond_3

    .line 45
    .line 46
    const-string v0, "fadeMediaItem audioAnalysis is null"

    .line 47
    .line 48
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-object p1
.end method

.method private final getMediaPeriodUid(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, Lcom/google/android/exoplayer2/MediaPeriodHolder;->info:Lcom/google/android/exoplayer2/MediaPeriodInfo;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/exoplayer2/MediaPeriodInfo;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 9
    .line 10
    const-string p1, "null cannot be cast to non-null type kotlin.Long"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p0, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-wide p0

    .line 22
    :catch_0
    const-wide/16 p0, -0x1

    .line 23
    .line 24
    return-wide p0
.end method

.method private final getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getMediaPeriodUid(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 14
    .line 15
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemIndex(J)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, -0x1

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private final isCorrectMediaType(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 p1, 0x1

    .line 12
    if-ne p0, p1, :cond_0

    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final isMediaPeriodReady(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    iget-boolean v1, p1, Lcom/google/android/exoplayer2/MediaPeriodHolder;->prepared:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    if-nez p2, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    iget-object p1, p1, Lcom/google/android/exoplayer2/MediaPeriodHolder;->info:Lcom/google/android/exoplayer2/MediaPeriodInfo;

    .line 13
    .line 14
    iget-wide v1, p1, Lcom/google/android/exoplayer2/MediaPeriodInfo;->durationUs:J

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    int-to-long v3, p1

    .line 18
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    mul-long/2addr p1, v3

    .line 23
    cmp-long p1, v1, p1

    .line 24
    .line 25
    if-gez p1, :cond_3

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isTransitionDataAvailable()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return v0

    .line 35
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_4
    :goto_1
    return v0
.end method

.method private final isSeamlessTransitionEnabled()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private final isTransitionDataAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionDataAvailable:Z

    .line 2
    .line 3
    return p0
.end method

.method private final prepareFeature(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->createSRef()Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "PlayerAudioFadeControl"

    .line 6
    .line 7
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const-string p0, "Audio analysis is null only setting the duration"

    .line 15
    .line 16
    invoke-static {v1, p0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->getBeats()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_3

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;->getBeatsInMilliseconds()[Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    invoke-direct {p0, v5}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->convertIntegerArrayToFloatArray([Ljava/lang/Integer;)[F

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    new-instance v7, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;

    .line 38
    .line 39
    array-length v5, v5

    .line 40
    int-to-long v8, v5

    .line 41
    invoke-direct {v7, v6, v8, v9}, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;-><init>([FJ)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5, v7}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setBeats(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;->getBarsInMilliseconds()[Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    array-length v5, v4

    .line 58
    if-nez v5, :cond_2

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v5, 0x0

    .line 63
    :goto_0
    if-nez v5, :cond_3

    .line 64
    .line 65
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->convertIntegerArrayToFloatArray([Ljava/lang/Integer;)[F

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    new-instance v6, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;

    .line 70
    .line 71
    array-length v4, v4

    .line 72
    int-to-long v7, v4

    .line 73
    invoke-direct {v6, v5, v7, v8}, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;-><init>([FJ)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4, v6}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setDownbeats(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->getLoudnessCurve()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->getValue()[Ljava/lang/Float;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->convertFloatArrayTofloatArray([Ljava/lang/Float;)[F

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    new-instance v5, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;

    .line 100
    .line 101
    array-length v4, v4

    .line 102
    int-to-long v6, v4

    .line 103
    invoke-direct {v5, p0, v6, v7}, Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;-><init>([FJ)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0, v5}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setLoudnessCurve(Lcom/apple/android/mediaservices/javanative/common/StdValArray$StdValArrayNative;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->getFades()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_8

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;->getFadeIn()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const/4 v1, 0x0

    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getStartInMilliseconds()Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    move-object v4, v1

    .line 132
    :goto_1
    if-eqz v4, :cond_6

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getEndInMilliseconds()Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-eqz v4, :cond_6

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getStartInMilliseconds()Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    int-to-double v4, v4

    .line 152
    div-double/2addr v4, v2

    .line 153
    double-to-float v4, v4

    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getEndInMilliseconds()Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    int-to-double v5, p1

    .line 166
    div-double/2addr v5, v2

    .line 167
    double-to-float p1, v5

    .line 168
    invoke-static {v4, p1}, Lcom/apple/android/music/renderer/javanative/TimeRange;->createSRef(FF)Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {v4, p1}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setFadeIn(Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;)V

    .line 177
    .line 178
    .line 179
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;->getFadeOut()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    if-eqz p0, :cond_7

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getStartInMilliseconds()Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    :cond_7
    if-eqz v1, :cond_9

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getEndInMilliseconds()Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    if-eqz p1, :cond_9

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getStartInMilliseconds()Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    int-to-double v4, p1

    .line 209
    div-double/2addr v4, v2

    .line 210
    double-to-float p1, v4

    .line 211
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->getEndInMilliseconds()Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    int-to-double v4, p0

    .line 223
    div-double/2addr v4, v2

    .line 224
    double-to-float p0, v4

    .line 225
    invoke-static {p1, p0}, Lcom/apple/android/music/renderer/javanative/TimeRange;->createSRef(FF)Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {p1, p0}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setFadeOut(Lcom/apple/android/music/renderer/javanative/TimeRange$TimeRangeNativePtr;)V

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_8
    const-string p0, "fades not available"

    .line 238
    .line 239
    invoke-static {v1, p0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    :cond_9
    :goto_2
    long-to-double p0, p2

    .line 243
    div-double/2addr p0, v2

    .line 244
    double-to-float p0, p0

    .line 245
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/FeatureParams;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {p1, p0}, Lcom/apple/android/music/renderer/javanative/FeatureParams;->setDuration(F)V

    .line 250
    .line 251
    .line 252
    invoke-static {v0}, Lcom/apple/android/music/renderer/javanative/Feature;->createSRef(Lcom/apple/android/music/renderer/javanative/FeatureParams$FeatureParamsNativePtr;)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    const-string p1, "createSRef(...)"

    .line 257
    .line 258
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    return-object p0
.end method

.method private final setAutomations(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p3

    .line 4
    .line 5
    move/from16 v4, p5

    .line 6
    .line 7
    const-string v0, "crossingTimeUs is out of range, re-position to the transition range from "

    .line 8
    .line 9
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-virtual {v5}, Lcom/apple/android/music/renderer/javanative/Automation;->timeRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    invoke-virtual {v5}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v5}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/Automation;->timeRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v7}, Lcom/apple/android/music/renderer/javanative/Automation;->valueRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {v7}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v7}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    invoke-virtual {v8}, Lcom/apple/android/music/renderer/javanative/Automation;->valueRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    invoke-virtual {v8}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-virtual {v8}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    invoke-virtual {v9}, Lcom/apple/android/music/renderer/javanative/Automation;->timeRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    invoke-virtual {v9}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-virtual {v9}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    invoke-virtual {v10}, Lcom/apple/android/music/renderer/javanative/Automation;->timeRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    invoke-virtual {v10}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    invoke-virtual {v10}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/Automation;->valueRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    invoke-virtual {v12}, Lcom/apple/android/music/renderer/javanative/Automation;->valueRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 126
    .line 127
    .line 128
    move-result-object v12

    .line 129
    invoke-virtual {v12}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 130
    .line 131
    .line 132
    move-result-object v12

    .line 133
    invoke-virtual {v12}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 134
    .line 135
    .line 136
    move-result v12

    .line 137
    const v13, 0xf4240

    .line 138
    .line 139
    .line 140
    int-to-float v13, v13

    .line 141
    mul-float v14, v4, v13

    .line 142
    .line 143
    float-to-long v14, v14

    .line 144
    iput-wide v14, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->secondTrackOffsetUs:J

    .line 145
    .line 146
    mul-float v14, v9, v13

    .line 147
    .line 148
    float-to-long v14, v14

    .line 149
    move/from16 p1, v13

    .line 150
    .line 151
    mul-float v13, v10, p1

    .line 152
    .line 153
    move-wide/from16 v17, v14

    .line 154
    .line 155
    float-to-long v13, v13

    .line 156
    mul-float v15, v5, p1

    .line 157
    .line 158
    move-wide/from16 v19, v13

    .line 159
    .line 160
    float-to-long v13, v15

    .line 161
    move-wide/from16 v21, v13

    .line 162
    .line 163
    mul-float v13, v6, p1

    .line 164
    .line 165
    float-to-long v13, v13

    .line 166
    move-wide/from16 v23, v13

    .line 167
    .line 168
    iget-object v13, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 169
    .line 170
    sget-object v14, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 171
    .line 172
    invoke-virtual {v13, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    check-cast v13, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 177
    .line 178
    sub-long v19, v19, v17

    .line 179
    .line 180
    move/from16 v16, v15

    .line 181
    .line 182
    new-instance v15, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 183
    .line 184
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v13}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 188
    .line 189
    .line 190
    move-result-object v13

    .line 191
    move/from16 v31, v16

    .line 192
    .line 193
    move-object/from16 v16, v13

    .line 194
    .line 195
    move/from16 v13, v31

    .line 196
    .line 197
    invoke-direct/range {v15 .. v20}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JJ)V

    .line 198
    .line 199
    .line 200
    move-wide/from16 v25, v17

    .line 201
    .line 202
    move-wide/from16 v27, v19

    .line 203
    .line 204
    invoke-virtual {v1, v14, v15}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V

    .line 205
    .line 206
    .line 207
    iget-object v14, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 208
    .line 209
    sget-object v15, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 210
    .line 211
    invoke-virtual {v14, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    check-cast v14, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 216
    .line 217
    sub-long v23, v23, v21

    .line 218
    .line 219
    new-instance v19, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 220
    .line 221
    invoke-static {v14}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v14}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 225
    .line 226
    .line 227
    move-result-object v20

    .line 228
    invoke-direct/range {v19 .. v24}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JJ)V

    .line 229
    .line 230
    .line 231
    move/from16 p2, v11

    .line 232
    .line 233
    move/from16 v16, v12

    .line 234
    .line 235
    move-object/from16 v14, v19

    .line 236
    .line 237
    move-wide/from16 v11, v21

    .line 238
    .line 239
    move-wide/from16 v29, v23

    .line 240
    .line 241
    invoke-virtual {v1, v15, v14}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V

    .line 242
    .line 243
    .line 244
    long-to-float v14, v2

    .line 245
    long-to-float v15, v11

    .line 246
    const v17, 0x49742400    # 1000000.0f

    .line 247
    .line 248
    .line 249
    div-float v15, v15, v17

    .line 250
    .line 251
    sub-float v15, v14, v15

    .line 252
    .line 253
    move/from16 v18, v14

    .line 254
    .line 255
    sub-float v14, v9, v18

    .line 256
    .line 257
    iget v11, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 258
    .line 259
    const/4 v12, 0x0

    .line 260
    cmpg-float v11, v11, v12

    .line 261
    .line 262
    const-string v12, "PlayerAudioFadeControl"

    .line 263
    .line 264
    if-nez v11, :cond_1

    .line 265
    .line 266
    :cond_0
    :goto_0
    move/from16 v17, v14

    .line 267
    .line 268
    move/from16 v19, v15

    .line 269
    .line 270
    goto/16 :goto_3

    .line 271
    .line 272
    :cond_1
    invoke-direct {v1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isSeamlessTransitionEnabled()Z

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    if-eqz v11, :cond_0

    .line 277
    .line 278
    iget v11, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 279
    .line 280
    div-float v17, v11, v17

    .line 281
    .line 282
    cmpg-float v19, v5, v17

    .line 283
    .line 284
    if-gtz v19, :cond_2

    .line 285
    .line 286
    cmpg-float v17, v17, v10

    .line 287
    .line 288
    if-gtz v17, :cond_2

    .line 289
    .line 290
    goto :goto_0

    .line 291
    :cond_2
    cmpl-float v17, v10, v5

    .line 292
    .line 293
    if-lez v17, :cond_3

    .line 294
    .line 295
    move/from16 v17, v14

    .line 296
    .line 297
    move v14, v5

    .line 298
    goto :goto_1

    .line 299
    :cond_3
    move/from16 v17, v14

    .line 300
    .line 301
    move v14, v10

    .line 302
    :goto_1
    cmpg-float v19, v10, v5

    .line 303
    .line 304
    if-gez v19, :cond_4

    .line 305
    .line 306
    move/from16 v19, v15

    .line 307
    .line 308
    move v15, v5

    .line 309
    goto :goto_2

    .line 310
    :cond_4
    move/from16 v19, v15

    .line 311
    .line 312
    move v15, v10

    .line 313
    :goto_2
    :try_start_0
    invoke-static {v11, v14, v15}, Lui/j;->g(FFF)F

    .line 314
    .line 315
    .line 316
    move-result v11

    .line 317
    iget v14, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 318
    .line 319
    new-instance v15, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v15, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v0, " to "

    .line 328
    .line 329
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    const-string v0, " , with values leadTimeEnd: "

    .line 336
    .line 337
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    const-string v0, " and followTimeBegin: "

    .line 344
    .line 345
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-static {v12, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    mul-float v11, v11, p1

    .line 359
    .line 360
    iput v11, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 361
    .line 362
    goto :goto_3

    .line 363
    :catch_0
    move-exception v0

    .line 364
    new-instance v11, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    const-string v14, "crossingTimeUs is out of range exception "

    .line 367
    .line 368
    invoke-direct {v11, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-static {v12, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    iput v13, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 382
    .line 383
    :goto_3
    invoke-virtual/range {p6 .. p6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->recipe()Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Recipe;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/Recipe;->transitionRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    invoke-virtual/range {p6 .. p6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 408
    .line 409
    .line 410
    move-result-object v11

    .line 411
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->recipe()Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;

    .line 412
    .line 413
    .line 414
    move-result-object v11

    .line 415
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Recipe;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/Recipe;->transitionRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 420
    .line 421
    .line 422
    move-result-object v11

    .line 423
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    invoke-virtual {v11}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 428
    .line 429
    .line 430
    move-result v11

    .line 431
    invoke-interface/range {p7 .. p7}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v13

    .line 435
    invoke-interface/range {p7 .. p7}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 436
    .line 437
    .line 438
    move-result-wide v14

    .line 439
    move-object/from16 v20, v12

    .line 440
    .line 441
    invoke-interface/range {p8 .. p8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v12

    .line 445
    move-wide/from16 p6, v14

    .line 446
    .line 447
    invoke-interface/range {p8 .. p8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 448
    .line 449
    .line 450
    move-result-wide v14

    .line 451
    iget v1, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 452
    .line 453
    move/from16 v23, v1

    .line 454
    .line 455
    div-float v1, v23, p1

    .line 456
    .line 457
    div-float v23, v23, p1

    .line 458
    .line 459
    move/from16 p0, v1

    .line 460
    .line 461
    sub-float v1, v23, v18

    .line 462
    .line 463
    move/from16 p1, v1

    .line 464
    .line 465
    new-instance v1, Ljava/lang/StringBuilder;

    .line 466
    .line 467
    move-wide/from16 v23, v14

    .line 468
    .line 469
    const-string v14, "renderingSpec \nsecondTrackOffsetUs "

    .line 470
    .line 471
    invoke-direct {v1, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    const-string v4, " \nTransition Range Begin: "

    .line 478
    .line 479
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    const-string v0, " end : "

    .line 486
    .line 487
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    const-string v0, "\nFade In - Follow Automation begin "

    .line 494
    .line 495
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    const-string v0, "  end "

    .line 502
    .line 503
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    const-string v4, "  \nFollow Value Range  begin "

    .line 510
    .line 511
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    const-string v0, "  \nFade Out - Lead Automation begin "

    .line 524
    .line 525
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    const-string v0, " end "

    .line 532
    .line 533
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    const-string v4, " \nLead Value Range begin "

    .line 540
    .line 541
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    move/from16 v4, p2

    .line 545
    .line 546
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    move/from16 v4, v16

    .line 553
    .line 554
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    const-string v0, "  \nduration "

    .line 558
    .line 559
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    const-string v0, " \nsecBeforeStartTransition "

    .line 566
    .line 567
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    move/from16 v14, v19

    .line 571
    .line 572
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 573
    .line 574
    .line 575
    const-string v0, "\nfadeOutSecsBeforeEndSong secs "

    .line 576
    .line 577
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    move/from16 v9, v17

    .line 581
    .line 582
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    const-string v0, " \nfade out title and  secs "

    .line 586
    .line 587
    const-string v4, " duration "

    .line 588
    .line 589
    invoke-static {v1, v0, v13, v4}, LT1/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    move-wide/from16 v5, p6

    .line 593
    .line 594
    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    const-string v0, " \nfade in title and  secs "

    .line 598
    .line 599
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    const-string v0, " \nlead duration "

    .line 606
    .line 607
    move-wide/from16 v5, v23

    .line 608
    .line 609
    invoke-static {v1, v4, v5, v6, v0}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    const-string v0, " \ndurationUsFadeOut "

    .line 616
    .line 617
    const-string v2, " durationUsFadeIn "

    .line 618
    .line 619
    move-wide/from16 v13, v27

    .line 620
    .line 621
    invoke-static {v1, v0, v13, v14, v2}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 622
    .line 623
    .line 624
    move-wide/from16 v13, v29

    .line 625
    .line 626
    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 627
    .line 628
    .line 629
    const-string v0, " fadeOutStartUs "

    .line 630
    .line 631
    const-string v2, " fadeInStartUs "

    .line 632
    .line 633
    move-wide/from16 v3, v25

    .line 634
    .line 635
    invoke-static {v1, v0, v3, v4, v2}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 636
    .line 637
    .line 638
    move-wide/from16 v11, v21

    .line 639
    .line 640
    invoke-virtual {v1, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    const-string v0, " \ncrossingTime (ONLY IN Automatic Mode) secs: "

    .line 644
    .line 645
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 646
    .line 647
    .line 648
    move/from16 v0, p0

    .line 649
    .line 650
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 651
    .line 652
    .line 653
    const-string v0, "\ncrossingTime before song finished "

    .line 654
    .line 655
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 656
    .line 657
    .line 658
    move/from16 v0, p1

    .line 659
    .line 660
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 661
    .line 662
    .line 663
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    move-object/from16 v1, v20

    .line 668
    .line 669
    invoke-static {v1, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    return-void
.end method

.method private final setComposerTransition(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isComputeTransitionJobExecuted:Z

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    const-string v2, "PlayerAudioFadeControl"

    .line 9
    .line 10
    if-nez v1, :cond_b

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    if-nez v8, :cond_1

    .line 15
    .line 16
    :cond_0
    const/16 v17, 0x0

    .line 17
    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :cond_1
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    new-instance v4, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v5, "fadeOutMediaItem.title  "

    .line 27
    .line 28
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v5, "fadeInMediaItemTitle.title  "

    .line 48
    .line 49
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isSeamlessTransitionEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getAudioAnalysis(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-direct {v0, v8}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getAudioAnalysis(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    if-nez v5, :cond_4

    .line 79
    .line 80
    :cond_2
    const-string v6, " fadeAudioAnalysis are null"

    .line 81
    .line 82
    invoke-static {v2, v6}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    const-string v3, "Seamless mode is not enabled"

    .line 87
    .line 88
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    const/4 v5, 0x0

    .line 93
    :cond_4
    :goto_0
    invoke-static {}, Lcom/apple/android/music/renderer/javanative/LevelComposerParams;->createSRef()Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/LevelComposerParams;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    iget-object v10, v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 102
    .line 103
    invoke-interface {v10}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeDuration()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    int-to-float v10, v10

    .line 108
    invoke-virtual {v7, v10}, Lcom/apple/android/music/renderer/javanative/LevelComposerParams;->setFallbackTransitionDuration(F)V

    .line 109
    .line 110
    .line 111
    new-instance v7, Lcom/apple/android/music/renderer/javanative/LevelComposer;

    .line 112
    .line 113
    invoke-direct {v7, v6}, Lcom/apple/android/music/renderer/javanative/LevelComposer;-><init>(Lcom/apple/android/music/renderer/javanative/LevelComposerParams$LevelComposerParamsNativePtr;)V

    .line 114
    .line 115
    .line 116
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 117
    .line 118
    .line 119
    move-result-wide v10

    .line 120
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 121
    .line 122
    .line 123
    move-result-wide v12

    .line 124
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 125
    .line 126
    .line 127
    move-result-wide v14

    .line 128
    move-object/from16 v16, v5

    .line 129
    .line 130
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    const-string v1, " Lead duration "

    .line 137
    .line 138
    const-string v6, " follow duration "

    .line 139
    .line 140
    invoke-static {v14, v15, v1, v6}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-static {v2, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-wide/16 v4, 0x0

    .line 155
    .line 156
    cmp-long v1, v10, v4

    .line 157
    .line 158
    if-lez v1, :cond_a

    .line 159
    .line 160
    cmp-long v1, v12, v4

    .line 161
    .line 162
    if-gtz v1, :cond_5

    .line 163
    .line 164
    goto/16 :goto_3

    .line 165
    .line 166
    :cond_5
    invoke-direct {v0, v3, v10, v11}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->prepareFeature(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    move-object/from16 v3, v16

    .line 171
    .line 172
    invoke-direct {v0, v3, v12, v13}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->prepareFeature(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v7, v1, v3}, Lcom/apple/android/music/renderer/javanative/LevelComposer;->compose(Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;)Lcom/apple/android/music/renderer/javanative/RecipeWithScore$RecipeWithScoreNativePtr;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/RecipeWithScore$RecipeWithScoreNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RecipeWithScore;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RecipeWithScore;->recipe()Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-static {v6}, Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe;->castoCrossfadeRecipe(Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;)Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNativePtr;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-virtual {v7}, Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNative;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    invoke-virtual {v7}, Lcom/apple/android/music/renderer/javanative/BaseRecipe;->secondTrackOffset()F

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/RecipeWithScore$RecipeWithScoreNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RecipeWithScore;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/RecipeWithScore;->crossingTime()F

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    const v10, 0xf4240

    .line 209
    .line 210
    .line 211
    int-to-float v10, v10

    .line 212
    mul-float/2addr v3, v10

    .line 213
    iput v3, v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 214
    .line 215
    invoke-static {v6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecsFactory;->create(Lcom/apple/android/music/renderer/javanative/Recipe$RecipeNativePtr;)Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    if-eqz v6, :cond_6

    .line 220
    .line 221
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    move-object/from16 v18, v3

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_6
    const/16 v18, 0x0

    .line 229
    .line 230
    :goto_1
    if-eqz v18, :cond_9

    .line 231
    .line 232
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->automations()Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    const-string v10, "automations(...)"

    .line 241
    .line 242
    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->size()J

    .line 246
    .line 247
    .line 248
    move-result-wide v10

    .line 249
    const-wide/16 v12, 0x1

    .line 250
    .line 251
    cmp-long v3, v10, v12

    .line 252
    .line 253
    if-lez v3, :cond_8

    .line 254
    .line 255
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->automations()Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->get(J)Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-virtual {v6}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RenderingSpecs;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-virtual {v4}, Lcom/apple/android/music/renderer/javanative/RenderingSpecs;->automations()Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    invoke-virtual {v4, v12, v13}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->get(J)Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    invoke-virtual {v3}, Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Automation;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    invoke-virtual {v5}, Lcom/apple/android/music/renderer/javanative/Automation;->track()I

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    invoke-static {}, Lcom/apple/android/music/renderer/javanative/Automation$a;->values()[Lcom/apple/android/music/renderer/javanative/Automation$a;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    aget-object v5, v10, v5

    .line 292
    .line 293
    sget-object v10, Lcom/apple/android/music/renderer/javanative/Automation$a;->LEAD:Lcom/apple/android/music/renderer/javanative/Automation$a;

    .line 294
    .line 295
    if-ne v5, v10, :cond_7

    .line 296
    .line 297
    const-string v5, "First Automation is Lead "

    .line 298
    .line 299
    invoke-static {v2, v5}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Feature;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v1}, Lcom/apple/android/music/renderer/javanative/Feature;->duration()J

    .line 310
    .line 311
    .line 312
    move-result-wide v1

    .line 313
    move v5, v7

    .line 314
    move-object/from16 v7, p1

    .line 315
    .line 316
    move-wide/from16 v19, v1

    .line 317
    .line 318
    move-object v1, v3

    .line 319
    move-object v2, v4

    .line 320
    move-wide/from16 v3, v19

    .line 321
    .line 322
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setAutomations(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 323
    .line 324
    .line 325
    move-object/from16 v0, p0

    .line 326
    .line 327
    goto :goto_2

    .line 328
    :cond_7
    move-object v0, v1

    .line 329
    move-object v2, v3

    .line 330
    move-object v1, v4

    .line 331
    move v5, v7

    .line 332
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;->get()Lcom/apple/android/music/renderer/javanative/Feature;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/Feature;->duration()J

    .line 340
    .line 341
    .line 342
    move-result-wide v3

    .line 343
    move-object/from16 v0, p0

    .line 344
    .line 345
    move-object/from16 v7, p1

    .line 346
    .line 347
    move-object/from16 v8, p2

    .line 348
    .line 349
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setAutomations(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 350
    .line 351
    .line 352
    :goto_2
    iput-boolean v9, v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionDataAvailable:Z

    .line 353
    .line 354
    goto :goto_5

    .line 355
    :cond_8
    const-string v0, "There are no automations in FadeControl"

    .line 356
    .line 357
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    goto :goto_5

    .line 361
    :cond_9
    const-string v0, "No rendering specs"

    .line 362
    .line 363
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    goto :goto_5

    .line 367
    :cond_a
    :goto_3
    const-string v0, "No duration in media items"

    .line 368
    .line 369
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    return v17

    .line 373
    :goto_4
    const-string v0, "fadeInMediaItems are null we do not have duration we cannot use composer "

    .line 374
    .line 375
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    return v17

    .line 379
    :cond_b
    const-string v0, "Seamless transition composer job has been executed"

    .line 380
    .line 381
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    :goto_5
    return v9
.end method

.method private final setCrossFadeInProgress(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1, p3, p4}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p3

    .line 9
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->secondTrackOffsetUs:J

    .line 10
    .line 11
    sub-long/2addr p3, v1

    .line 12
    const-wide/16 v1, 0x1

    .line 13
    .line 14
    cmp-long p1, v1, p3

    .line 15
    .line 16
    if-gtz p1, :cond_3

    .line 17
    .line 18
    const-wide/32 v1, 0x186a0

    .line 19
    .line 20
    .line 21
    cmp-long p1, p3, v1

    .line 22
    .line 23
    if-gez p1, :cond_3

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    iget-object p3, p2, Lcom/google/android/exoplayer2/MediaPeriodHolder;->uid:Ljava/lang/Object;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object p3, p1

    .line 32
    :goto_0
    if-eqz p2, :cond_2

    .line 33
    .line 34
    iget-boolean p1, p2, Lcom/google/android/exoplayer2/MediaPeriodHolder;->prepared:Z

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string p4, "maybeStartCrossFading() THIS IS THE CROSS POINT NEXT periodUid: "

    .line 43
    .line 44
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p3, " prepared: "

    .line 51
    .line 52
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string p2, "PlayerAudioFadeControl"

    .line 63
    .line 64
    invoke-static {p2, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    .line 69
    .line 70
    move-result-wide p1

    .line 71
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 72
    .line 73
    sget-object p1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 74
    .line 75
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 76
    .line 77
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 78
    .line 79
    sget-object p1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 80
    .line 81
    if-eq p0, p1, :cond_4

    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :cond_4
    return v0
.end method


# virtual methods
.method public declared-synchronized canFadeBetweenPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isCrossFadeEnabled()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getRepeatMode()I

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return v1

    .line 22
    :cond_1
    :try_start_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 23
    .line 24
    sget-object v3, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 31
    .line 32
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->canMediaPeriodFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 39
    .line 40
    sget-object v3, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 47
    .line 48
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->canMediaPeriodFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->areTheSameMediaPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    sget-object v0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->Companion:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

    .line 61
    .line 62
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;->areSequentialItems(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 71
    .line 72
    .line 73
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    monitor-exit p0

    .line 77
    return v2

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    monitor-exit p0

    .line 81
    return v1

    .line 82
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 83
    throw p1
.end method

.method public declared-synchronized doCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .locals 25
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    .line 9
    const-string v5, "doCrossFade() complete. EOS: "

    .line 10
    .line 11
    const-string v6, "doCrossFade() FadeInPeriod is the dominant period, it has crossingTimeUs: "

    .line 12
    .line 13
    const-string v7, "doCrossFade() FadeOutPeriod is the dominant period, it has crossingTimeUs: "

    .line 14
    .line 15
    const-string v8, "Playback invalid crossingTime "

    .line 16
    .line 17
    const-string v9, "Crossing point is invalid crossingTimeUs: "

    .line 18
    .line 19
    const-string v10, "doCrossFade() FadeInPeriod is the dominant period fadeInLevel "

    .line 20
    .line 21
    const-string v11, "doCrossFade() FadeOutPeriod is the dominant period fadeInLevel "

    .line 22
    .line 23
    const-string v12, "doCrossFade() fadeOutLevel: "

    .line 24
    .line 25
    const-string v13, "doCrossFade() Out-rend: "

    .line 26
    .line 27
    const-string v14, "doCrossFade() renderPositionUs: "

    .line 28
    .line 29
    monitor-enter p0

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :cond_0
    if-nez v0, :cond_1

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :cond_1
    move-object v15, v5

    .line 39
    move-object/from16 v16, v6

    .line 40
    .line 41
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    move-object/from16 v17, v7

    .line 46
    .line 47
    move-object/from16 v18, v8

    .line 48
    .line 49
    iget-wide v7, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 50
    .line 51
    sub-long v7, v5, v7

    .line 52
    .line 53
    move-wide/from16 v19, v7

    .line 54
    .line 55
    iget-wide v7, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    cmp-long v7, v19, v7

    .line 58
    .line 59
    if-gez v7, :cond_2

    .line 60
    .line 61
    monitor-exit p0

    .line 62
    return-void

    .line 63
    :cond_2
    :try_start_1
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    move/from16 v19, v7

    .line 72
    .line 73
    const-string v7, "PlayerAudioFadeControl"

    .line 74
    .line 75
    move/from16 v20, v8

    .line 76
    .line 77
    iget-object v8, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 78
    .line 79
    aget-object v8, v8, v19

    .line 80
    .line 81
    invoke-interface {v8}, Lcom/google/android/exoplayer2/Renderer;->getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    const/16 v21, 0x0

    .line 86
    .line 87
    if-eqz v8, :cond_3

    .line 88
    .line 89
    invoke-interface {v8}, Lcom/google/android/exoplayer2/util/MediaClock;->getPositionUs()J

    .line 90
    .line 91
    .line 92
    move-result-wide v22

    .line 93
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    :goto_0
    move-object/from16 v22, v15

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto/16 :goto_9

    .line 102
    .line 103
    :cond_3
    move-object/from16 v8, v21

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :goto_1
    iget-object v15, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 107
    .line 108
    aget-object v15, v15, v20

    .line 109
    .line 110
    invoke-interface {v15}, Lcom/google/android/exoplayer2/Renderer;->getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    if-eqz v15, :cond_4

    .line 115
    .line 116
    invoke-interface {v15}, Lcom/google/android/exoplayer2/util/MediaClock;->getPositionUs()J

    .line 117
    .line 118
    .line 119
    move-result-wide v23

    .line 120
    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    .line 122
    .line 123
    move-result-object v15

    .line 124
    :goto_2
    move-object/from16 v23, v9

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    move-object/from16 v15, v21

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :goto_3
    new-instance v9, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v9, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v9, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v14, " fadeInPositionUs: "

    .line 139
    .line 140
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v8, " fadeOutPositionUs: "

    .line 147
    .line 148
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    invoke-static {v7, v8}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string v7, "PlayerAudioFadeControl"

    .line 162
    .line 163
    iget-object v8, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 164
    .line 165
    aget-object v8, v8, v20

    .line 166
    .line 167
    invoke-interface {v8}, Lcom/google/android/exoplayer2/Renderer;->getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    if-eqz v8, :cond_5

    .line 172
    .line 173
    invoke-interface {v8}, Lcom/google/android/exoplayer2/util/MediaClock;->getPositionUs()J

    .line 174
    .line 175
    .line 176
    move-result-wide v8

    .line 177
    sub-long/2addr v8, v3

    .line 178
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    goto :goto_4

    .line 183
    :cond_5
    move-object/from16 v8, v21

    .line 184
    .line 185
    :goto_4
    iget-object v9, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 186
    .line 187
    aget-object v9, v9, v19

    .line 188
    .line 189
    invoke-interface {v9}, Lcom/google/android/exoplayer2/Renderer;->getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    if-eqz v9, :cond_6

    .line 194
    .line 195
    invoke-interface {v9}, Lcom/google/android/exoplayer2/util/MediaClock;->getPositionUs()J

    .line 196
    .line 197
    .line 198
    move-result-wide v14

    .line 199
    sub-long/2addr v14, v3

    .line 200
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    goto :goto_5

    .line 205
    :cond_6
    move-object/from16 v3, v21

    .line 206
    .line 207
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v4, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v8, " In-rend: "

    .line 216
    .line 217
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-static {v7, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    iget-object v3, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 231
    .line 232
    aget-object v3, v3, v20

    .line 233
    .line 234
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Renderer;->getMediaClock()Lcom/google/android/exoplayer2/util/MediaClock;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    if-eqz v3, :cond_7

    .line 239
    .line 240
    invoke-interface {v3}, Lcom/google/android/exoplayer2/util/MediaClock;->getPositionUs()J

    .line 241
    .line 242
    .line 243
    move-result-wide v3

    .line 244
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    goto :goto_6

    .line 249
    :cond_7
    move-object/from16 v3, v21

    .line 250
    .line 251
    :goto_6
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 255
    .line 256
    .line 257
    move-result-wide v3

    .line 258
    iput-wide v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 259
    .line 260
    iget-object v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 261
    .line 262
    sget-object v6, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 263
    .line 264
    if-eq v5, v6, :cond_11

    .line 265
    .line 266
    iget-boolean v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->paused:Z

    .line 267
    .line 268
    if-nez v5, :cond_11

    .line 269
    .line 270
    invoke-direct {v1, v2, v3, v4}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->doFadeIn(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    iput v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 275
    .line 276
    invoke-direct {v1, v0, v3, v4}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->doFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    iput v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 281
    .line 282
    const-string v5, "PlayerAudioFadeControl"

    .line 283
    .line 284
    iget v6, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 285
    .line 286
    iget v7, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 287
    .line 288
    new-instance v8, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v2, " fadeInLevel: "

    .line 297
    .line 298
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    const-string v2, " crossingTime "

    .line 305
    .line 306
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v5, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    iget v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 320
    .line 321
    const/4 v5, 0x0

    .line 322
    cmpg-float v2, v2, v5

    .line 323
    .line 324
    if-nez v2, :cond_9

    .line 325
    .line 326
    iget v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 327
    .line 328
    iget v3, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 329
    .line 330
    cmpg-float v4, v2, v3

    .line 331
    .line 332
    if-gez v4, :cond_8

    .line 333
    .line 334
    iget-object v4, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 335
    .line 336
    sget-object v5, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 337
    .line 338
    if-eq v4, v5, :cond_8

    .line 339
    .line 340
    const-string v4, "PlayerAudioFadeControl"

    .line 341
    .line 342
    new-instance v6, Ljava/lang/StringBuilder;

    .line 343
    .line 344
    invoke-direct {v6, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    const-string v2, " fadeOutLevel "

    .line 351
    .line 352
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    invoke-static {v4, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    iput-object v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 366
    .line 367
    goto/16 :goto_8

    .line 368
    .line 369
    :cond_8
    cmpl-float v4, v2, v3

    .line 370
    .line 371
    if-ltz v4, :cond_e

    .line 372
    .line 373
    iget-object v4, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 374
    .line 375
    sget-object v5, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 376
    .line 377
    if-eq v4, v5, :cond_e

    .line 378
    .line 379
    const-string v4, "PlayerAudioFadeControl"

    .line 380
    .line 381
    new-instance v6, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string v2, " fadeOutLevel "

    .line 390
    .line 391
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    invoke-static {v4, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    iput-object v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 405
    .line 406
    goto/16 :goto_8

    .line 407
    .line 408
    :cond_9
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->getPlayerMediaItemFromPeriodHolder(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    if-eqz v2, :cond_a

    .line 413
    .line 414
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 415
    .line 416
    .line 417
    move-result-wide v6

    .line 418
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 419
    .line 420
    .line 421
    move-result-object v21

    .line 422
    :cond_a
    move-object/from16 v2, v21

    .line 423
    .line 424
    iget v6, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 425
    .line 426
    const/high16 v7, 0x447a0000    # 1000.0f

    .line 427
    .line 428
    div-float/2addr v6, v7

    .line 429
    cmpl-float v5, v6, v5

    .line 430
    .line 431
    if-lez v5, :cond_b

    .line 432
    .line 433
    if-eqz v2, :cond_b

    .line 434
    .line 435
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 436
    .line 437
    .line 438
    move-result-wide v8

    .line 439
    const-wide/16 v10, 0x0

    .line 440
    .line 441
    cmp-long v5, v8, v10

    .line 442
    .line 443
    if-lez v5, :cond_b

    .line 444
    .line 445
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 446
    .line 447
    .line 448
    move-result-wide v8

    .line 449
    long-to-float v5, v8

    .line 450
    cmpg-float v5, v6, v5

    .line 451
    .line 452
    if-gtz v5, :cond_b

    .line 453
    .line 454
    goto :goto_7

    .line 455
    :cond_b
    const-string v5, "PlayerAudioFadeControl"

    .line 456
    .line 457
    new-instance v8, Ljava/lang/StringBuilder;

    .line 458
    .line 459
    move-object/from16 v9, v23

    .line 460
    .line 461
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    const-string v9, "  fadeOutItemDuration "

    .line 468
    .line 469
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    const-string v9, " "

    .line 476
    .line 477
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    invoke-static {v5, v8}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    new-instance v5, Ljava/lang/StringBuilder;

    .line 488
    .line 489
    move-object/from16 v8, v18

    .line 490
    .line 491
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    const-string v6, " and duration "

    .line 498
    .line 499
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    invoke-static {v5}, Ldc/c;->b(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    if-eqz v2, :cond_c

    .line 513
    .line 514
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 515
    .line 516
    .line 517
    move-result-wide v5

    .line 518
    long-to-float v2, v5

    .line 519
    mul-float/2addr v2, v7

    .line 520
    iput v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 521
    .line 522
    :cond_c
    :goto_7
    long-to-float v2, v3

    .line 523
    iget v5, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F

    .line 524
    .line 525
    cmpg-float v6, v2, v5

    .line 526
    .line 527
    if-gez v6, :cond_d

    .line 528
    .line 529
    iget-object v6, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 530
    .line 531
    sget-object v7, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 532
    .line 533
    if-eq v6, v7, :cond_d

    .line 534
    .line 535
    const-string v2, "PlayerAudioFadeControl"

    .line 536
    .line 537
    new-instance v6, Ljava/lang/StringBuilder;

    .line 538
    .line 539
    move-object/from16 v8, v17

    .line 540
    .line 541
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    const-string v5, " and fadeOutPositionUs: "

    .line 548
    .line 549
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    iput-object v7, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 563
    .line 564
    goto :goto_8

    .line 565
    :cond_d
    cmpl-float v2, v2, v5

    .line 566
    .line 567
    if-ltz v2, :cond_e

    .line 568
    .line 569
    iget-object v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 570
    .line 571
    sget-object v6, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 572
    .line 573
    if-eq v2, v6, :cond_e

    .line 574
    .line 575
    const-string v2, "PlayerAudioFadeControl"

    .line 576
    .line 577
    new-instance v7, Ljava/lang/StringBuilder;

    .line 578
    .line 579
    move-object/from16 v8, v16

    .line 580
    .line 581
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    const-string v5, " and fadeOutPositionUs: "

    .line 588
    .line 589
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    invoke-static {v2, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    iput-object v6, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 603
    .line 604
    :cond_e
    :goto_8
    iget-object v2, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 605
    .line 606
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 607
    .line 608
    .line 609
    move-result v3

    .line 610
    aget-object v2, v2, v3

    .line 611
    .line 612
    invoke-interface {v2}, Lcom/google/android/exoplayer2/Renderer;->isEnded()Z

    .line 613
    .line 614
    .line 615
    move-result v2

    .line 616
    iget-object v3, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 617
    .line 618
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    aget-object v0, v3, v0

    .line 623
    .line 624
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Renderer;->hasReadStreamToEnd()Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    iget v3, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 629
    .line 630
    float-to-double v3, v3

    .line 631
    const-wide v5, 0x3fa999999999999aL    # 0.05

    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    cmpg-double v3, v3, v5

    .line 637
    .line 638
    if-gez v3, :cond_f

    .line 639
    .line 640
    iget v3, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 641
    .line 642
    float-to-double v3, v3

    .line 643
    const-wide v5, 0x3fee666666666666L    # 0.95

    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    cmpl-double v3, v3, v5

    .line 649
    .line 650
    if-gtz v3, :cond_10

    .line 651
    .line 652
    :cond_f
    if-eqz v0, :cond_11

    .line 653
    .line 654
    if-eqz v2, :cond_11

    .line 655
    .line 656
    :cond_10
    const-string v3, "PlayerAudioFadeControl"

    .line 657
    .line 658
    new-instance v4, Ljava/lang/StringBuilder;

    .line 659
    .line 660
    move-object/from16 v15, v22

    .line 661
    .line 662
    invoke-direct {v4, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    const-string v0, ", isEnded: "

    .line 669
    .line 670
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    invoke-static {v3, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->COMPLETED:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 684
    .line 685
    iput-object v0, v1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 686
    .line 687
    :cond_11
    monitor-exit p0

    .line 688
    return-void

    .line 689
    :goto_9
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 690
    throw v0
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeDuration:I

    .line 2
    .line 3
    return p0
.end method

.method public getCrossFadePhase()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getFadeInRendererIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, -0x1

    .line 11
    return p0
.end method

.method public getFadeOutRendererIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, -0x1

    .line 11
    return p0
.end method

.method public isCrossFadeEnabled()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    if-ne p0, v0, :cond_1

    .line 7
    .line 8
    :cond_0
    sget-boolean p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->supportsCrossFade:Z

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    return v0

    .line 13
    :cond_1
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public declared-synchronized isCrossFadeInProgress()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 3
    .line 4
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
.end method

.method public maybeDoFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isTransitionDataAvailable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 8
    .line 9
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-eqz p1, :cond_4

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 17
    .line 18
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p1, p2, p3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->toPeriodTime(J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    check-cast v0, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getStartUs()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    cmp-long v0, v2, v0

    .line 47
    .line 48
    if-gez v0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 56
    .line 57
    sub-long v2, v0, v2

    .line 58
    .line 59
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J

    .line 60
    .line 61
    cmp-long v2, v2, v4

    .line 62
    .line 63
    if-gez v2, :cond_3

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 67
    .line 68
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->doFadeOut(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_0
    return-void
.end method

.method public declared-synchronized maybeStartCrossFading(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isCrossFadeEnabled()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    if-eqz p2, :cond_7

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 17
    .line 18
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    if-eq v0, v2, :cond_2

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return v1

    .line 24
    :cond_2
    :try_start_2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->canFadeBetweenPeriods(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z

    .line 25
    .line 26
    .line 27
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return v1

    .line 32
    :cond_3
    :try_start_3
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isComputeTransitionJobExecuted:Z

    .line 33
    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->computeTransitionJob(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :cond_4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->setCrossFadeInProgress(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 46
    .line 47
    if-eq p1, v2, :cond_5

    .line 48
    .line 49
    sget-object p1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 52
    .line 53
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    .line 55
    if-eq p1, v2, :cond_6

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    :cond_6
    monitor-exit p0

    .line 59
    return v1

    .line 60
    :cond_7
    :goto_1
    monitor-exit p0

    .line 61
    return v1

    .line 62
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 63
    throw p1
.end method

.method public declared-synchronized pauseFadeOut()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    const-string v0, "pauseFadeOut() Pausing rendererIdx: "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isCrossFadeEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 11
    .line 12
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :cond_1
    :try_start_1
    const-string v2, "PlayerAudioFadeControl"

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/4 v1, 0x0

    .line 39
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 57
    .line 58
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    aget-object v0, v0, v1

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    const/4 v2, 0x2

    .line 72
    if-ne v1, v2, :cond_3

    .line 73
    .line 74
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Renderer;->stop()V

    .line 75
    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->paused:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    .line 80
    :cond_3
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :cond_4
    :goto_1
    monitor-exit p0

    .line 83
    return-void

    .line 84
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    throw v0
.end method

.method public prepareForCrossFade(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    const-string v0, "PlayerAudioFadeControl"

    .line 2
    .line 3
    const-string v1, "prepareForCrossFade()"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isTransitionDataAvailable()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/high16 v1, 0x3f800000    # 1.0f

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aget-object v0, v0, v3

    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v0, v2, v3}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    aget-object v0, v0, v3

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-interface {v0, v2, v4}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 54
    .line 55
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 56
    .line 57
    iput v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 58
    .line 59
    iput v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->paused:Z

    .line 63
    .line 64
    sget-object p1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 65
    .line 66
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 67
    .line 68
    :cond_2
    :goto_0
    return-void
.end method

.method public declared-synchronized reset()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    const-string v0, "reset() exception ex: "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    const-string v1, "PlayerAudioFadeControl"

    .line 5
    .line 6
    const-string v2, "reset()"

    .line 7
    .line 8
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    .line 13
    :try_start_1
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    aget-object v2, v4, v2

    .line 25
    .line 26
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v2, v3, v4}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_3

    .line 36
    :catch_0
    move-exception v2

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    aget-object v2, v4, v2

    .line 49
    .line 50
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-interface {v2, v3, v4}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :goto_1
    :try_start_2
    const-string v3, "PlayerAudioFadeControl"

    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v3, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_2
    const-wide v2, 0x7fffffffffffffffL

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->lastMsgTs:J

    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 86
    .line 87
    iput v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutLevel:F

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeInLevel:F

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    iput-boolean v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isComputeTransitionJobExecuted:Z

    .line 94
    .line 95
    iput-boolean v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionDataAvailable:Z

    .line 96
    .line 97
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 98
    .line 99
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 100
    .line 101
    new-instance v3, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 102
    .line 103
    sget-object v4, Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;->LOGARITHMIC:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 104
    .line 105
    invoke-direct {v3, v4}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 112
    .line 113
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 114
    .line 115
    new-instance v3, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 116
    .line 117
    sget-object v4, Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;->EXPONENTIAL:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 118
    .line 119
    invoke-direct {v3, v4}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    sget-object v1, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 126
    .line 127
    iput-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 128
    .line 129
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossingTimeUs:F
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 130
    .line 131
    monitor-exit p0

    .line 132
    return-void

    .line 133
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 134
    throw v0
.end method

.method public declared-synchronized resumeFadeOut()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    const-string v0, "resumeFadeOut() Resuming rendererIdx: "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->isCrossFadeEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadePhase:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 11
    .line 12
    sget-object v2, Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;->IDLE:Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :cond_1
    :try_start_1
    const-string v2, "PlayerAudioFadeControl"

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/4 v1, 0x0

    .line 39
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 57
    .line 58
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    aget-object v0, v0, v1

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    const/4 v2, 0x1

    .line 72
    if-ne v1, v2, :cond_3

    .line 73
    .line 74
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Renderer;->start()V

    .line 75
    .line 76
    .line 77
    :cond_3
    const/4 v0, 0x0

    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->paused:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    .line 80
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :cond_4
    :goto_1
    monitor-exit p0

    .line 83
    return-void

    .line 84
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    throw v0
.end method

.method public declared-synchronized setCrossFadeDuration(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeDuration:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized setCrossFadeState(I)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->crossFadeState:I

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq p1, v2, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const-wide v3, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->secondTrackOffsetUs:J

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/MediaPeriodHolder;->getRendererIdx()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aget-object v3, v4, v3

    .line 29
    .line 30
    const/high16 v4, 0x3f800000    # 1.0f

    .line 31
    .line 32
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v3, v1, v4}, Lcom/google/android/exoplayer2/PlayerMessage$Target;->handleMessage(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_3

    .line 42
    :cond_1
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 45
    .line 46
    invoke-interface {v4}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeDuration()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-interface {v3, v4}, Lcom/apple/android/music/playback/player/MediaPlayer;->setCrossFadeDuration(I)V

    .line 51
    .line 52
    .line 53
    :goto_1
    if-ne v0, v1, :cond_4

    .line 54
    .line 55
    if-eq p1, v2, :cond_2

    .line 56
    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getDuration()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 66
    .line 67
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 68
    .line 69
    .line 70
    move-result-wide v2

    .line 71
    cmp-long p1, v2, v0

    .line 72
    .line 73
    if-gez p1, :cond_3

    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 76
    .line 77
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    const-wide/16 v2, 0x1

    .line 82
    .line 83
    add-long/2addr v0, v2

    .line 84
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->seekToPosition(J)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 89
    .line 90
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->seekToPosition(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    :cond_4
    :goto_2
    monitor-exit p0

    .line 94
    return-void

    .line 95
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    throw p1
.end method

.method public declared-synchronized setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V
    .locals 5

    .line 1
    const-string v0, "setFadeAudioEffect() new duration: "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    const-string v1, "fadeType"

    .line 5
    .line 6
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "audioFadeTransition"

    .line 10
    .line 11
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->transitionsMap:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    const/16 p1, 0x3e8

    .line 24
    .line 25
    int-to-long v3, p1

    .line 26
    div-long/2addr v1, v3

    .line 27
    const/16 p1, 0x14

    .line 28
    .line 29
    int-to-long v3, p1

    .line 30
    div-long/2addr v1, v3

    .line 31
    const-wide/16 v3, 0x1f4

    .line 32
    .line 33
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 34
    .line 35
    .line 36
    move-result-wide v1

    .line 37
    const-wide/16 v3, 0xc8

    .line 38
    .line 39
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J

    .line 44
    .line 45
    const-string p1, "PlayerAudioFadeControl"

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getDurationUs()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->msBetweenMessages:J

    .line 52
    .line 53
    new-instance p2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v0, " msBetweenMsg: "

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    monitor-exit p0

    .line 77
    return-void

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    throw p1
.end method
