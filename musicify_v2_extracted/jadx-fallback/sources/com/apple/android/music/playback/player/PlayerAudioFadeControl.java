package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008a\u0001B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\u001bJ#\u0010%\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u00102J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u00102J\u000f\u00108\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u00104J\u000f\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u00104J\u000f\u0010:\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010\u001bJ+\u0010;\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b;\u0010,J!\u0010=\u001a\u00020<2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020<2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020<H\u0002¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"2\b\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"2\b\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bI\u0010FJ\u001b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bM\u0010NJ#\u0010O\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bO\u0010&J\u001b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010P\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020U2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020U2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020<0\u0006H\u0002¢\u0006\u0004\bY\u0010ZJ!\u0010^\u001a\u00020]2\b\u0010[\u001a\u0004\u0018\u00010Q2\u0006\u0010\\\u001a\u00020)H\u0002¢\u0006\u0004\b^\u0010_J#\u0010b\u001a\u00020\u00192\b\u0010`\u001a\u0004\u0018\u00010J2\b\u0010a\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bb\u0010cJG\u0010k\u001a\u00020\u00112\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020d2\u0006\u0010g\u001a\u00020)2\u0006\u0010h\u001a\u00020<2\u0006\u0010j\u001a\u00020i2\u0006\u0010`\u001a\u00020J2\u0006\u0010a\u001a\u00020JH\u0002¢\u0006\u0004\bk\u0010lJ#\u0010n\u001a\u00020m2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u0019H\u0002¢\u0006\u0004\bp\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010sR\u0016\u0010t\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010w\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010uR\u0016\u0010z\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R\"\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0080\u0001R\u0019\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010xR\u0018\u0010\u0082\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010xR\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010\u0086\u0001R\u0017\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u0089\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010{¨\u0006\u008b\u0001"}, d2 = {"Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;", "Lcom/google/android/exoplayer2/AudioFadeControl;", "Lcom/apple/android/music/playback/player/MediaPlayer;", "mediaPlayer", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "", "Lcom/google/android/exoplayer2/Renderer;", "renderers", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;)V", "Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;", "fadeOutTransition", "fadeInTransition", "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V", "", "crossFadeState", "", "setCrossFadeState", "(I)V", "crossFadeDuration", "setCrossFadeDuration", "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "getCrossFadePhase", "()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "", "isCrossFadeEnabled", "()Z", "Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;", "fadeType", "audioFadeTransition", "setFadeAudioEffect", "(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V", "isCrossFadeInProgress", "Lcom/google/android/exoplayer2/MediaPeriodHolder;", "fadeOutPeriodHolder", "fadeInPeriodHolder", "canFadeBetweenPeriods", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z", "prepareForCrossFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V", "", "rendererPositionUs", "maybeStartCrossFading", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z", "doCrossFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V", "maybeDoFadeOut", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V", "pauseFadeOut", "()V", "getCrossFadeState", "()I", "getCrossFadeDuration", "resumeFadeOut", "reset", "getFadeOutRendererIndex", "getFadeInRendererIndex", "isSeamlessTransitionEnabled", "setCrossFadeInProgress", "", "doFadeOut", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F", "doFadeIn", "fadeInTimeNormalized", "calculateFadeInLevel", "(F)F", "periodHolder", "transition", "canMediaPeriodFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z", "isCorrectMediaType", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z", "isMediaPeriodReady", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "getPlayerMediaItemFromPeriodHolder", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;", "getMediaPeriodUid", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J", "areTheSameMediaPeriods", "fadeMediaItem", "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "getAudioAnalysis", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "integerArray", "", "convertIntegerArrayToFloatArray", "([Ljava/lang/Integer;)[F", "fArray", "convertFloatArrayTofloatArray", "([Ljava/lang/Float;)[F", "audioAnalysis", "duration", "Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;", "prepareFeature", "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;", "fadeOutMediaItem", "fadeInMediaItem", "setComposerTransition", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z", "Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;", "lead", "follow", "leadDuration", "secondTrackOffset", "Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;", "renderingSpecs", "setAutomations", "(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V", "LNj/r0;", "computeTransitionJob", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;", "isTransitionDataAvailable", "Lcom/apple/android/music/playback/player/MediaPlayer;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "[Lcom/google/android/exoplayer2/Renderer;", "msBetweenMessages", "J", "secondTrackOffsetUs", "paused", "Z", "lastMsgTs", "fadeInLevel", "F", "fadeOutLevel", "Ljava/util/HashMap;", "transitionsMap", "Ljava/util/HashMap;", "Lcom/google/android/exoplayer2/MediaPeriodHolder;", "isComputeTransitionJobExecuted", "transitionDataAvailable", "LNj/G;", "fadeAudioControlScope", "LNj/G;", "I", "fadePhase", "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "crossingTimeUs", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerAudioFadeControl implements com.google.android.exoplayer2.AudioFadeControl {
    private static final long CROSS_POINT_TOLERANCE_US = 100000;
    public static final com.apple.android.music.playback.player.PlayerAudioFadeControl.Companion Companion = null;
    private static final long MAX_MS_BETWEEN_MESSAGES = 500;
    private static final float MAX_VOLUME = 1.0f;
    private static final long MIN_MS_BETWEEN_MESSAGES = 200;
    private static final float MIN_VOLUME = 0.0f;
    private static final int NUM_MESSAGES = 20;
    private static final java.lang.String TAG = "PlayerAudioFadeControl";
    private static final boolean supportsCrossFade = false;
    private int crossFadeDuration;
    private int crossFadeState;
    private float crossingTimeUs;
    private final Nj.G fadeAudioControlScope;
    private float fadeInLevel;
    private com.google.android.exoplayer2.MediaPeriodHolder fadeInPeriodHolder;
    private float fadeOutLevel;
    private com.google.android.exoplayer2.MediaPeriodHolder fadeOutPeriodHolder;
    private com.google.android.exoplayer2.AudioFadeControl.FadePhase fadePhase;
    private boolean isComputeTransitionJobExecuted;
    private long lastMsgTs;
    private final com.apple.android.music.playback.player.MediaPlayer mediaPlayer;
    private long msBetweenMessages;
    private boolean paused;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private long secondTrackOffsetUs;
    private volatile boolean transitionDataAvailable;
    private java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl.FadeType, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition> transitionsMap;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;", "", "<init>", "()V", "TAG", "", "MAX_VOLUME", "", "MIN_VOLUME", "NUM_MESSAGES", "", "MAX_MS_BETWEEN_MESSAGES", "", "MIN_MS_BETWEEN_MESSAGES", "CROSS_POINT_TOLERANCE_US", "areSequentialItems", "", "fadeOutMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fadeInMediaItem", "supportsCrossFade", "getSupportsCrossFade", "()Z", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean areSequentialItems(com.apple.android.music.playback.model.PlayerMediaItem r5, com.apple.android.music.playback.model.PlayerMediaItem r6) {
                r4 = this;
                r4 = 0
                if (r5 == 0) goto L46
                if (r6 == 0) goto L46
                java.lang.String r0 = r5.getAlbumSubscriptionStoreId()
                java.lang.String r1 = r6.getAlbumSubscriptionStoreId()
                if (r0 == 0) goto L46
                int r2 = r0.length()
                if (r2 != 0) goto L16
                return r4
            L16:
                if (r1 == 0) goto L46
                int r2 = r1.length()
                if (r2 != 0) goto L1f
                return r4
            L1f:
                boolean r0 = r0.equalsIgnoreCase(r1)
                int r1 = r5.getAlbumDiscNumber()
                int r2 = r6.getAlbumDiscNumber()
                r3 = 1
                if (r1 != r2) goto L30
                r1 = r3
                goto L31
            L30:
                r1 = r4
            L31:
                int r5 = r5.getAlbumTrackNumber()
                int r5 = r5 + r3
                int r6 = r6.getAlbumTrackNumber()
                if (r5 != r6) goto L3e
                r5 = r3
                goto L3f
            L3e:
                r5 = r4
            L3f:
                if (r0 == 0) goto L46
                if (r1 == 0) goto L46
                if (r5 == 0) goto L46
                return r3
            L46:
                return r4
        }

        public final boolean getSupportsCrossFade() {
                r0 = this;
                boolean r0 = com.apple.android.music.playback.player.PlayerAudioFadeControl.access$getSupportsCrossFade$cp()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LINEAR     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CUBIC     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CONSTANT_POWER     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.SIGMOID     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.playback.player.PlayerAudioFadeControl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1", f = "PlayerAudioFadeControl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.google.android.exoplayer2.MediaPeriodHolder $fadeInPeriodHolder;
        final /* synthetic */ com.google.android.exoplayer2.MediaPeriodHolder $fadeOutPeriodHolder;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.PlayerAudioFadeControl this$0;

        public AnonymousClass1(com.apple.android.music.playback.player.PlayerAudioFadeControl r1, com.google.android.exoplayer2.MediaPeriodHolder r2, com.google.android.exoplayer2.MediaPeriodHolder r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.PlayerAudioFadeControl.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$fadeOutPeriodHolder = r2
                r0.$fadeInPeriodHolder = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1 r3 = new com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1
                com.apple.android.music.playback.player.PlayerAudioFadeControl r0 = r2.this$0
                com.google.android.exoplayer2.MediaPeriodHolder r1 = r2.$fadeOutPeriodHolder
                com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.$fadeInPeriodHolder
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1 r0 = (com.apple.android.music.playback.player.PlayerAudioFadeControl.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r4.label
                if (r0 != 0) goto L4c
                p020ai.r.b(r5)
                long r0 = java.lang.System.currentTimeMillis()
                com.apple.android.music.playback.player.PlayerAudioFadeControl r5 = r4.this$0
                com.google.android.exoplayer2.MediaPeriodHolder r2 = r4.$fadeOutPeriodHolder
                com.apple.android.music.playback.model.PlayerMediaItem r5 = com.apple.android.music.playback.player.PlayerAudioFadeControl.access$getPlayerMediaItemFromPeriodHolder(r5, r2)
                com.apple.android.music.playback.player.PlayerAudioFadeControl r2 = r4.this$0
                com.google.android.exoplayer2.MediaPeriodHolder r3 = r4.$fadeInPeriodHolder
                com.apple.android.music.playback.model.PlayerMediaItem r2 = com.apple.android.music.playback.player.PlayerAudioFadeControl.access$getPlayerMediaItemFromPeriodHolder(r2, r3)
                com.apple.android.music.playback.player.PlayerAudioFadeControl r3 = r4.this$0
                boolean r5 = com.apple.android.music.playback.player.PlayerAudioFadeControl.access$setComposerTransition(r3, r5, r2)
                long r2 = java.lang.System.currentTimeMillis()
                long r2 = r2 - r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "computeTransitionJob ready? "
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r5 = " , time elapsed "
                r0.append(r5)
                r0.append(r2)
                java.lang.String r5 = r0.toString()
                java.lang.String r0 = "PlayerAudioFadeControl"
                com.google.android.exoplayer2.util.Log.d(r0, r5)
                com.apple.android.music.playback.player.PlayerAudioFadeControl r4 = r4.this$0
                r5 = 1
                com.apple.android.music.playback.player.PlayerAudioFadeControl.access$setComputeTransitionJobExecuted$p(r4, r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L4c:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
        }
    }

    static {
            com.apple.android.music.playback.player.PlayerAudioFadeControl$Companion r0 = new com.apple.android.music.playback.player.PlayerAudioFadeControl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.PlayerAudioFadeControl.Companion = r0
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            r0 = r0 ^ 1
            com.apple.android.music.playback.player.PlayerAudioFadeControl.supportsCrossFade = r0
            return
    }

    public PlayerAudioFadeControl(com.apple.android.music.playback.player.MediaPlayer r5, com.apple.android.music.playback.player.MediaPlayerContext r6, com.google.android.exoplayer2.Renderer[] r7) {
            r4 = this;
            java.lang.String r0 = "mediaPlayer"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "renderers"
            kotlin.jvm.internal.l.g(r7, r0)
            r4.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            r4.msBetweenMessages = r0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4.secondTrackOffsetUs = r0
            r2 = 1065353216(0x3f800000, float:1.0)
            r4.fadeOutLevel = r2
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r3 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Nj.j0 r3 = new Nj.j0
            r3.<init>(r2)
            Uj.d r2 = Nj.H.a(r3)
            r4.fadeAudioControlScope = r2
            r2 = 2
            r4.crossFadeState = r2
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE
            r4.fadePhase = r2
            r4.mediaPlayer = r5
            r4.playerContext = r6
            r4.renderers = r7
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.transitionsMap = r5
            com.google.android.exoplayer2.AudioFadeControl$FadeType r6 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r7 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            r7.<init>()
            r5.put(r6, r7)
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r5 = r4.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r6 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r7 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            r7.<init>()
            r5.put(r6, r7)
            r4.lastMsgTs = r0
            r4.fadePhase = r2
            return
    }

    public PlayerAudioFadeControl(com.apple.android.music.playback.player.MediaPlayer r3, com.apple.android.music.playback.player.MediaPlayerContext r4, com.google.android.exoplayer2.Renderer[] r5, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r6, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r7) {
            r2 = this;
            java.lang.String r0 = "mediaPlayer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "renderers"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "fadeOutTransition"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "fadeInTransition"
            kotlin.jvm.internal.l.g(r7, r0)
            r2.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            r2.msBetweenMessages = r0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.secondTrackOffsetUs = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.fadeOutLevel = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r1 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Nj.j0 r1 = new Nj.j0
            r1.<init>(r0)
            Uj.d r0 = Nj.H.a(r1)
            r2.fadeAudioControlScope = r0
            r0 = 2
            r2.crossFadeState = r0
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE
            r2.fadePhase = r0
            r2.mediaPlayer = r3
            r2.playerContext = r4
            r2.renderers = r5
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.transitionsMap = r3
            com.google.android.exoplayer2.AudioFadeControl$FadeType r4 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            r3.put(r4, r7)
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r3 = r2.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r4 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            r3.put(r4, r6)
            r2.fadePhase = r0
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.model.PlayerMediaItem access$getPlayerMediaItemFromPeriodHolder(com.apple.android.music.playback.player.PlayerAudioFadeControl r0, com.google.android.exoplayer2.MediaPeriodHolder r1) {
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getPlayerMediaItemFromPeriodHolder(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$getSupportsCrossFade$cp() {
            boolean r0 = com.apple.android.music.playback.player.PlayerAudioFadeControl.supportsCrossFade
            return r0
    }

    public static final /* synthetic */ boolean access$setComposerTransition(com.apple.android.music.playback.player.PlayerAudioFadeControl r0, com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.PlayerMediaItem r2) {
            boolean r0 = r0.setComposerTransition(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setComputeTransitionJobExecuted$p(com.apple.android.music.playback.player.PlayerAudioFadeControl r0, boolean r1) {
            r0.isComputeTransitionJobExecuted = r1
            return
    }

    public static final boolean areSequentialItems(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.PlayerMediaItem r2) {
            com.apple.android.music.playback.player.PlayerAudioFadeControl$Companion r0 = com.apple.android.music.playback.player.PlayerAudioFadeControl.Companion
            boolean r1 = r0.areSequentialItems(r1, r2)
            return r1
    }

    private final boolean areTheSameMediaPeriods(com.google.android.exoplayer2.MediaPeriodHolder r3, com.google.android.exoplayer2.MediaPeriodHolder r4) {
            r2 = this;
            long r0 = r2.getMediaPeriodUid(r3)
            long r2 = r2.getMediaPeriodUid(r4)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            r2 = 1
            return r2
        Le:
            r2 = 0
            return r2
    }

    private final float calculateFadeInLevel(float r11) {
            r10 = this;
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r10 = r10.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            java.lang.Object r10 = r10.get(r0)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r10 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r10
            r0 = 0
            if (r10 != 0) goto Le
            return r0
        Le:
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = r10.getEffectType()
            if (r1 != 0) goto L16
            r1 = -1
            goto L1e
        L16:
            int[] r2 = com.apple.android.music.playback.player.PlayerAudioFadeControl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L1e:
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            switch(r1) {
                case 1: goto L78;
                case 2: goto L6e;
                case 3: goto L5b;
                case 4: goto L41;
                case 5: goto L38;
                case 6: goto L26;
                default: goto L24;
            }
        L24:
            r10 = r2
            goto L7a
        L26:
            double r3 = (double) r3
            double r5 = r10.getCoefficient()
            double r10 = (double) r11
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r10 = r10 - r7
            double r10 = r10 * r5
            double r10 = java.lang.Math.exp(r10)
            double r10 = r10 + r3
        L35:
            double r3 = r3 / r10
            float r10 = (float) r3
            goto L7a
        L38:
            double r3 = (double) r3
            double r10 = (double) r11
            double r3 = r3 - r10
            double r10 = java.lang.Math.sqrt(r3)
        L3f:
            float r10 = (float) r10
            goto L7a
        L41:
            double r3 = (double) r3
            double r5 = r10.getCoefficient()
            double r3 = r3 - r5
            double r5 = (double) r11
            double r3 = r3 * r5
            double r5 = r10.getCoefficient()
            double r5 = r5 + r3
            double r3 = java.lang.Math.log(r5)
            double r10 = r10.getCoefficient()
            double r10 = java.lang.Math.log(r10)
            goto L35
        L5b:
            double r4 = r10.getCoefficient()
            double r6 = (double) r3
            double r8 = (double) r11
            double r8 = r6 - r8
            double r3 = java.lang.Math.pow(r4, r8)
            double r3 = r3 - r6
            double r10 = r10.getCoefficient()
            double r10 = r10 - r6
            goto L35
        L6e:
            double r3 = (double) r3
            double r10 = (double) r11
            double r3 = r3 - r10
            r10 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r10 = java.lang.Math.pow(r3, r10)
            goto L3f
        L78:
            float r10 = (float) r3
            float r10 = r10 - r11
        L7a:
            float r10 = java.lang.Math.min(r2, r10)
            float r10 = java.lang.Math.max(r0, r10)
            return r10
    }

    private final boolean canMediaPeriodFade(com.google.android.exoplayer2.MediaPeriodHolder r2, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r3) {
            r1 = this;
            boolean r0 = r1.isCorrectMediaType(r2)
            if (r0 == 0) goto Le
            boolean r1 = r1.isMediaPeriodReady(r2, r3)
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    private final Nj.InterfaceC1721r0 computeTransitionJob(com.google.android.exoplayer2.MediaPeriodHolder r4, com.google.android.exoplayer2.MediaPeriodHolder r5) {
            r3 = this;
            Nj.G r0 = r3.fadeAudioControlScope
            com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1 r1 = new com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            return r3
    }

    private final float[] convertFloatArrayTofloatArray(java.lang.Float[] r4) {
            r3 = this;
            int r3 = r4.length
            float[] r3 = new float[r3]
            int r0 = r4.length
            r1 = 0
        L5:
            if (r1 >= r0) goto L12
            r2 = r4[r1]
            float r2 = r2.floatValue()
            r3[r1] = r2
            int r1 = r1 + 1
            goto L5
        L12:
            return r3
    }

    private final float[] convertIntegerArrayToFloatArray(java.lang.Integer[] r4) {
            r3 = this;
            int r3 = r4.length
            float[] r3 = new float[r3]
            int r0 = r4.length
            r1 = 0
        L5:
            if (r1 >= r0) goto L13
            r2 = r4[r1]
            int r2 = r2.intValue()
            float r2 = (float) r2
            r3[r1] = r2
            int r1 = r1 + 1
            goto L5
        L13:
            return r3
    }

    private final float doFadeIn(com.google.android.exoplayer2.MediaPeriodHolder r9, long r10) throws com.google.android.exoplayer2.ExoPlaybackException {
            r8 = this;
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r8.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r0
            r1 = 0
            if (r9 == 0) goto Lf5
            if (r0 == 0) goto Lf5
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r8.fadeOutPeriodHolder
            if (r2 != 0) goto L15
            goto Lf5
        L15:
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r9.info
            boolean r3 = r8.isTransitionDataAvailable()
            r4 = 2
            java.lang.String r5 = "PlayerAudioFadeControl"
            if (r3 == 0) goto Lb6
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r8.fadeOutPeriodHolder
            kotlin.jvm.internal.l.d(r2)
            long r10 = r2.toPeriodTime(r10)
            long r2 = r0.getStartUs()
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 >= 0) goto L5b
            int r8 = r9.getRendererIdx()
            long r2 = r0.getStartUs()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "doFadeIn() EARLY fadeInRendererIdx: "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r8 = " fadeInVol: 0.0 positionInPeriodTime: "
            r9.append(r8)
            r9.append(r10)
            java.lang.String r8 = " fadeInStartTime: "
            r9.append(r8)
            r9.append(r2)
            java.lang.String r8 = r9.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r8)
            return r1
        L5b:
            long r1 = r0.getStartUs()
            long r6 = r0.getDurationUs()
            long r6 = r6 + r1
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto La8
            com.google.android.exoplayer2.Renderer[] r8 = r8.renderers
            int r1 = r9.getRendererIdx()
            r8 = r8[r1]
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
            r8.handleMessage(r4, r1)
            int r8 = r9.getRendererIdx()
            long r3 = r0.getStartUs()
            long r0 = r0.getDurationUs()
            long r0 = r0 + r3
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r3 = "doFadeIn() LATE fadeInRendererIdx: "
            r9.<init>(r3)
            r9.append(r8)
            java.lang.String r8 = " fadeInVol: 1.0 positionInPeriodTime: "
            r9.append(r8)
            r9.append(r10)
            java.lang.String r8 = " fadeInDuration: "
            r9.append(r8)
            r9.append(r0)
            java.lang.String r8 = r9.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r8)
            return r2
        La8:
            long r6 = r0.getStartUs()
            long r6 = r6 - r10
            float r10 = (float) r6
            long r0 = r0.getDurationUs()
            float r11 = (float) r0
            float r10 = r10 / r11
            float r10 = r10 + r2
            goto Lc4
        Lb6:
            long r1 = r2.startPositionUs
            long r10 = r9.toPeriodTime(r10)
            long r1 = r1 - r10
            float r10 = (float) r1
            long r0 = r0.getDurationUs()
            float r11 = (float) r0
            float r10 = r10 / r11
        Lc4:
            float r10 = r8.calculateFadeInLevel(r10)
            com.google.android.exoplayer2.Renderer[] r8 = r8.renderers
            int r11 = r9.getRendererIdx()
            r8 = r8[r11]
            java.lang.Float r11 = java.lang.Float.valueOf(r10)
            r8.handleMessage(r4, r11)
            int r8 = r9.getRendererIdx()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "doFadeIn() fadeInRendererIdx: "
            r9.<init>(r11)
            r9.append(r8)
            java.lang.String r8 = " fadeInVol: "
            r9.append(r8)
            r9.append(r10)
            java.lang.String r8 = r9.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r8)
            return r10
        Lf5:
            return r1
    }

    private final float doFadeOut(com.google.android.exoplayer2.MediaPeriodHolder r12, long r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r11 = this;
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r11.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r0
            r1 = 0
            if (r12 == 0) goto L15a
            if (r0 != 0) goto L11
            goto L15a
        L11:
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r12.info
            boolean r3 = r11.isTransitionDataAvailable()
            r4 = 2
            java.lang.String r5 = "PlayerAudioFadeControl"
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto Lad
            long r13 = r12.toPeriodTime(r13)
            long r2 = r0.getStartUs()
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 >= 0) goto L54
            int r11 = r12.getRendererIdx()
            long r0 = r0.getStartUs()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "doFadeOut() EARLY fadeOutRendererIdx: "
            r12.<init>(r2)
            r12.append(r11)
            java.lang.String r11 = " fadeOutVol: 1.0 positionInPeriodTime: "
            r12.append(r11)
            r12.append(r13)
            java.lang.String r11 = " fadeOutStartTime: "
            r12.append(r11)
            r12.append(r0)
            java.lang.String r11 = r12.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r11)
            return r6
        L54:
            long r2 = r0.getStartUs()
            long r7 = r0.getDurationUs()
            long r7 = r7 + r2
            int r2 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r2 <= 0) goto L9f
            com.google.android.exoplayer2.Renderer[] r11 = r11.renderers
            int r2 = r12.getRendererIdx()
            r11 = r11[r2]
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            r11.handleMessage(r4, r2)
            int r11 = r12.getRendererIdx()
            long r2 = r0.getStartUs()
            long r6 = r0.getDurationUs()
            long r6 = r6 + r2
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "doFadeOut() LATE fadeOutRendererIdx: "
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r11 = " fadeOutVol: 0.0 positionInPeriodTime: "
            r12.append(r11)
            r12.append(r13)
            java.lang.String r11 = " fadeOutDuration: "
            r12.append(r11)
            r12.append(r6)
            java.lang.String r11 = r12.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r11)
            return r1
        L9f:
            long r2 = r0.getStartUs()
            long r2 = r2 - r13
            float r13 = (float) r2
            long r2 = r0.getDurationUs()
        La9:
            float r14 = (float) r2
            float r13 = r13 / r14
            float r13 = r13 + r6
            goto Lc2
        Lad:
            long r7 = r2.startPositionUs
            long r2 = r2.durationUs
            long r7 = r7 + r2
            long r2 = r0.getDurationUs()
            long r7 = r7 - r2
            long r13 = r12.toPeriodTime(r13)
            long r7 = r7 - r13
            float r13 = (float) r7
            long r2 = r0.getDurationUs()
            goto La9
        Lc2:
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r14 = r0.getEffectType()
            r2 = -1
            if (r14 != 0) goto Lcb
            r14 = r2
            goto Ld3
        Lcb:
            int[] r3 = com.apple.android.music.playback.player.PlayerAudioFadeControl.WhenMappings.$EnumSwitchMapping$0
            int r14 = r14.ordinal()
            r14 = r3[r14]
        Ld3:
            r3 = 1
            switch(r14) {
                case 1: goto L125;
                case 2: goto L11d;
                case 3: goto L10b;
                case 4: goto Lf4;
                case 5: goto Led;
                case 6: goto Ld9;
                default: goto Ld7;
            }
        Ld7:
            r13 = r6
            goto L125
        Ld9:
            double r7 = (double) r3
            double r2 = (double) r2
            double r9 = r0.getCoefficient()
            double r9 = r9 * r2
            double r13 = (double) r13
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r13 = r13 - r2
            double r13 = r13 * r9
            double r13 = java.lang.Math.exp(r13)
            double r13 = r13 + r7
            double r7 = r7 / r13
            float r13 = (float) r7
            goto L125
        Led:
            double r13 = (double) r13
            double r13 = java.lang.Math.sqrt(r13)
        Lf2:
            float r13 = (float) r13
            goto L125
        Lf4:
            double r7 = r0.getCoefficient()
            double r2 = (double) r3
            double r7 = r7 - r2
            double r13 = (double) r13
            double r7 = r7 * r13
            double r7 = r7 + r2
            double r13 = java.lang.Math.log(r7)
            double r2 = r0.getCoefficient()
            double r2 = java.lang.Math.log(r2)
            double r13 = r13 / r2
            goto Lf2
        L10b:
            double r7 = r0.getCoefficient()
            double r13 = (double) r13
            double r13 = java.lang.Math.pow(r7, r13)
            double r2 = (double) r3
            double r13 = r13 - r2
            double r7 = r0.getCoefficient()
            double r7 = r7 - r2
            double r13 = r13 / r7
            goto Lf2
        L11d:
            double r13 = (double) r13
            r2 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r13 = java.lang.Math.pow(r13, r2)
            goto Lf2
        L125:
            float r13 = java.lang.Math.min(r6, r13)
            float r13 = java.lang.Math.max(r1, r13)
            com.google.android.exoplayer2.Renderer[] r11 = r11.renderers
            int r14 = r12.getRendererIdx()
            r11 = r11[r14]
            java.lang.Float r14 = java.lang.Float.valueOf(r13)
            r11.handleMessage(r4, r14)
            int r11 = r12.getRendererIdx()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "doFadeOut() fadeOutRendererIdx: "
            r12.<init>(r14)
            r12.append(r11)
            java.lang.String r11 = " fadeOutVol: "
            r12.append(r11)
            r12.append(r13)
            java.lang.String r11 = r12.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r11)
            return r13
        L15a:
            return r1
    }

    private final com.apple.android.music.mediaapi.models.AudioAnalysis getAudioAnalysis(com.apple.android.music.playback.model.PlayerMediaItem r2) {
            r1 = this;
            java.lang.String r1 = "PlayerAudioFadeControl"
            if (r2 == 0) goto L25
            java.lang.String r2 = r2.getSubscriptionStoreId()
            if (r2 == 0) goto L1f
            n9.d r0 = p279n9.d.f65794d
            if (r0 != 0) goto L15
            n9.d r0 = new n9.d
            r0.<init>()
            p279n9.d.f65794d = r0
        L15:
            n9.d r0 = p279n9.d.f65794d
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.mediaapi.models.AudioAnalysis r2 = p279n9.d.e(r2)
            goto L2b
        L1f:
            java.lang.String r2 = "fadeMediaItem subscriptionId is null"
            com.google.android.exoplayer2.util.Log.e(r1, r2)
            goto L2a
        L25:
            java.lang.String r2 = "fadeMediaItem is null"
            com.google.android.exoplayer2.util.Log.e(r1, r2)
        L2a:
            r2 = 0
        L2b:
            if (r2 != 0) goto L32
            java.lang.String r0 = "fadeMediaItem audioAnalysis is null"
            com.google.android.exoplayer2.util.Log.e(r1, r0)
        L32:
            return r2
    }

    private final long getMediaPeriodUid(com.google.android.exoplayer2.MediaPeriodHolder r1) {
            r0 = this;
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L15
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r1.info     // Catch: java.lang.Exception -> L15
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52481id     // Catch: java.lang.Exception -> L15
            java.lang.Object r0 = r0.periodUid     // Catch: java.lang.Exception -> L15
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Long"
            kotlin.jvm.internal.l.e(r0, r1)     // Catch: java.lang.Exception -> L15
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> L15
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L15
            return r0
        L15:
            r0 = -1
            return r0
    }

    private final com.apple.android.music.playback.model.PlayerMediaItem getPlayerMediaItemFromPeriodHolder(com.google.android.exoplayer2.MediaPeriodHolder r5) {
            r4 = this;
            long r0 = r4.getMediaPeriodUid(r5)
            r2 = -1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = 0
            if (r5 != 0) goto Lc
            return r2
        Lc:
            com.apple.android.music.playback.player.MediaPlayer r5 = r4.mediaPlayer
            int r5 = r5.getQueueItemIndex(r0)
            r0 = -1
            if (r5 != r0) goto L16
            return r2
        L16:
            com.apple.android.music.playback.player.MediaPlayer r4 = r4.mediaPlayer
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r4.getQueueItemAtIndex(r5)
            if (r4 != 0) goto L1f
            return r2
        L1f:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItem()
            return r4
    }

    private final boolean isCorrectMediaType(com.google.android.exoplayer2.MediaPeriodHolder r1) {
            r0 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getPlayerMediaItemFromPeriodHolder(r1)
            if (r0 == 0) goto Le
            int r0 = r0.getType()
            r1 = 1
            if (r0 != r1) goto Le
            return r1
        Le:
            r0 = 0
            return r0
    }

    private final boolean isMediaPeriodReady(com.google.android.exoplayer2.MediaPeriodHolder r6, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r7) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L24
            boolean r1 = r6.prepared
            if (r1 != 0) goto L8
            goto L24
        L8:
            if (r7 != 0) goto Lb
            return r0
        Lb:
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r6.info
            long r1 = r6.durationUs
            r6 = 2
            long r3 = (long) r6
            long r6 = r7.getDurationUs()
            long r6 = r6 * r3
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L22
            boolean r5 = r5.isTransitionDataAvailable()
            if (r5 == 0) goto L21
            goto L22
        L21:
            return r0
        L22:
            r5 = 1
            return r5
        L24:
            return r0
    }

    private final boolean isSeamlessTransitionEnabled() {
            r0 = this;
            int r0 = r0.crossFadeState
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private final boolean isTransitionDataAvailable() {
            r0 = this;
            boolean r0 = r0.transitionDataAvailable
            return r0
    }

    private final com.apple.android.music.renderer.javanative.Feature.FeatureNativePtr prepareFeature(com.apple.android.music.mediaapi.models.AudioAnalysis r11, long r12) {
            r10 = this;
            com.apple.android.music.renderer.javanative.FeatureParams$FeatureParamsNativePtr r0 = com.apple.android.music.renderer.javanative.FeatureParams.createSRef()
            java.lang.String r1 = "PlayerAudioFadeControl"
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            if (r11 != 0) goto L14
            java.lang.String r10 = "Audio analysis is null only setting the duration"
            com.google.android.exoplayer2.util.Log.e(r1, r10)
            goto Lf1
        L14:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats r4 = r11.getBeats()
            if (r4 == 0) goto L52
            java.lang.Integer[] r5 = r4.getBeatsInMilliseconds()
            if (r5 == 0) goto L32
            float[] r6 = r10.convertIntegerArrayToFloatArray(r5)
            com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative r7 = new com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative
            int r5 = r5.length
            long r8 = (long) r5
            r7.<init>(r6, r8)
            com.apple.android.music.renderer.javanative.FeatureParams r5 = r0.get()
            r5.setBeats(r7)
        L32:
            java.lang.Integer[] r4 = r4.getBarsInMilliseconds()
            if (r4 == 0) goto L52
            int r5 = r4.length
            if (r5 != 0) goto L3d
            r5 = 1
            goto L3e
        L3d:
            r5 = 0
        L3e:
            if (r5 != 0) goto L52
            float[] r5 = r10.convertIntegerArrayToFloatArray(r4)
            com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative r6 = new com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative
            int r4 = r4.length
            long r7 = (long) r4
            r6.<init>(r5, r7)
            com.apple.android.music.renderer.javanative.FeatureParams r4 = r0.get()
            r4.setDownbeats(r6)
        L52:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve r4 = r11.getLoudnessCurve()
            if (r4 == 0) goto L70
            java.lang.Float[] r4 = r4.getValue()
            if (r4 == 0) goto L70
            float[] r10 = r10.convertFloatArrayTofloatArray(r4)
            com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative r5 = new com.apple.android.mediaservices.javanative.common.StdValArray$StdValArrayNative
            int r4 = r4.length
            long r6 = (long) r4
            r5.<init>(r10, r6)
            com.apple.android.music.renderer.javanative.FeatureParams r10 = r0.get()
            r10.setLoudnessCurve(r5)
        L70:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades r10 = r11.getFades()
            if (r10 == 0) goto Lec
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r11 = r10.getFadeIn()
            r1 = 0
            if (r11 == 0) goto L82
            java.lang.Integer r4 = r11.getStartInMilliseconds()
            goto L83
        L82:
            r4 = r1
        L83:
            if (r4 == 0) goto Lb2
            java.lang.Integer r4 = r11.getEndInMilliseconds()
            if (r4 == 0) goto Lb2
            java.lang.Integer r4 = r11.getStartInMilliseconds()
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            double r4 = (double) r4
            double r4 = r4 / r2
            float r4 = (float) r4
            java.lang.Integer r11 = r11.getEndInMilliseconds()
            kotlin.jvm.internal.l.d(r11)
            int r11 = r11.intValue()
            double r5 = (double) r11
            double r5 = r5 / r2
            float r11 = (float) r5
            com.apple.android.music.renderer.javanative.TimeRange$TimeRangeNativePtr r11 = com.apple.android.music.renderer.javanative.TimeRange.createSRef(r4, r11)
            com.apple.android.music.renderer.javanative.FeatureParams r4 = r0.get()
            r4.setFadeIn(r11)
        Lb2:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r10 = r10.getFadeOut()
            if (r10 == 0) goto Lbc
            java.lang.Integer r1 = r10.getStartInMilliseconds()
        Lbc:
            if (r1 == 0) goto Lf1
            java.lang.Integer r11 = r10.getEndInMilliseconds()
            if (r11 == 0) goto Lf1
            java.lang.Integer r11 = r10.getStartInMilliseconds()
            kotlin.jvm.internal.l.d(r11)
            int r11 = r11.intValue()
            double r4 = (double) r11
            double r4 = r4 / r2
            float r11 = (float) r4
            java.lang.Integer r10 = r10.getEndInMilliseconds()
            kotlin.jvm.internal.l.d(r10)
            int r10 = r10.intValue()
            double r4 = (double) r10
            double r4 = r4 / r2
            float r10 = (float) r4
            com.apple.android.music.renderer.javanative.TimeRange$TimeRangeNativePtr r10 = com.apple.android.music.renderer.javanative.TimeRange.createSRef(r11, r10)
            com.apple.android.music.renderer.javanative.FeatureParams r11 = r0.get()
            r11.setFadeOut(r10)
            goto Lf1
        Lec:
            java.lang.String r10 = "fades not available"
            com.google.android.exoplayer2.util.Log.e(r1, r10)
        Lf1:
            double r10 = (double) r12
            double r10 = r10 / r2
            float r10 = (float) r10
            com.apple.android.music.renderer.javanative.FeatureParams r11 = r0.get()
            r11.setDuration(r10)
            com.apple.android.music.renderer.javanative.Feature$FeatureNativePtr r10 = com.apple.android.music.renderer.javanative.Feature.createSRef(r0)
            java.lang.String r11 = "createSRef(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            return r10
    }

    private final void setAutomations(com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr r33, com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr r34, long r35, float r37, com.apple.android.music.renderer.javanative.RenderingSpecs.RenderingSpecsNativePtr r38, com.apple.android.music.playback.model.PlayerMediaItem r39, com.apple.android.music.playback.model.PlayerMediaItem r40) {
            r32 = this;
            r1 = r32
            r2 = r35
            r4 = r37
            java.lang.String r0 = "crossingTimeUs is out of range, re-position to the transition range from "
            com.apple.android.music.renderer.javanative.Automation r5 = r34.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r5 = r5.timeRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r5 = r5.get()
            float r5 = r5.begin()
            com.apple.android.music.renderer.javanative.Automation r6 = r34.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r6 = r6.timeRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r6 = r6.get()
            float r6 = r6.end()
            com.apple.android.music.renderer.javanative.Automation r7 = r34.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r7 = r7.valueRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r7 = r7.get()
            float r7 = r7.begin()
            com.apple.android.music.renderer.javanative.Automation r8 = r34.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r8 = r8.valueRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r8 = r8.get()
            float r8 = r8.end()
            com.apple.android.music.renderer.javanative.Automation r9 = r33.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r9 = r9.timeRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r9 = r9.get()
            float r9 = r9.begin()
            com.apple.android.music.renderer.javanative.Automation r10 = r33.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r10 = r10.timeRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r10 = r10.get()
            float r10 = r10.end()
            com.apple.android.music.renderer.javanative.Automation r11 = r33.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r11 = r11.valueRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r11 = r11.get()
            float r11 = r11.begin()
            com.apple.android.music.renderer.javanative.Automation r12 = r33.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r12 = r12.valueRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r12 = r12.get()
            float r12 = r12.end()
            r13 = 1000000(0xf4240, float:1.401298E-39)
            float r13 = (float) r13
            float r14 = r4 * r13
            long r14 = (long) r14
            r1.secondTrackOffsetUs = r14
            float r14 = r9 * r13
            long r14 = (long) r14
            r33 = r13
            float r13 = r10 * r33
            r17 = r14
            long r13 = (long) r13
            float r15 = r5 * r33
            r19 = r13
            long r13 = (long) r15
            r21 = r13
            float r13 = r6 * r33
            long r13 = (long) r13
            r23 = r13
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r13 = r1.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r14 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            java.lang.Object r13 = r13.get(r14)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r13 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r13
            long r19 = r19 - r17
            r16 = r15
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r15 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            kotlin.jvm.internal.l.d(r13)
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r13 = r13.getEffectType()
            r31 = r16
            r16 = r13
            r13 = r31
            r15.<init>(r16, r17, r19)
            r25 = r17
            r27 = r19
            r1.setFadeAudioEffect(r14, r15)
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r14 = r1.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r15 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            java.lang.Object r14 = r14.get(r15)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r14 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r14
            long r23 = r23 - r21
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r19 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            kotlin.jvm.internal.l.d(r14)
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r20 = r14.getEffectType()
            r19.<init>(r20, r21, r23)
            r34 = r11
            r16 = r12
            r14 = r19
            r11 = r21
            r29 = r23
            r1.setFadeAudioEffect(r15, r14)
            float r14 = (float) r2
            float r15 = (float) r11
            r17 = 1232348160(0x49742400, float:1000000.0)
            float r15 = r15 / r17
            float r15 = r14 - r15
            r18 = r14
            float r14 = r9 - r18
            float r11 = r1.crossingTimeUs
            r12 = 0
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            java.lang.String r12 = "PlayerAudioFadeControl"
            if (r11 != 0) goto L10f
        L109:
            r17 = r14
            r19 = r15
            goto L17e
        L10f:
            boolean r11 = r1.isSeamlessTransitionEnabled()
            if (r11 == 0) goto L109
            float r11 = r1.crossingTimeUs
            float r17 = r11 / r17
            int r19 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r19 > 0) goto L122
            int r17 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            if (r17 > 0) goto L122
            goto L109
        L122:
            int r17 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r17 <= 0) goto L12a
            r17 = r14
            r14 = r5
            goto L12d
        L12a:
            r17 = r14
            r14 = r10
        L12d:
            int r19 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r19 >= 0) goto L135
            r19 = r15
            r15 = r5
            goto L138
        L135:
            r19 = r15
            r15 = r10
        L138:
            float r11 = p425ui.j.g(r11, r14, r15)     // Catch: java.lang.Exception -> L16a
            float r14 = r1.crossingTimeUs     // Catch: java.lang.Exception -> L16a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L16a
            r15.<init>(r0)     // Catch: java.lang.Exception -> L16a
            r15.append(r14)     // Catch: java.lang.Exception -> L16a
            java.lang.String r0 = " to "
            r15.append(r0)     // Catch: java.lang.Exception -> L16a
            r15.append(r11)     // Catch: java.lang.Exception -> L16a
            java.lang.String r0 = " , with values leadTimeEnd: "
            r15.append(r0)     // Catch: java.lang.Exception -> L16a
            r15.append(r10)     // Catch: java.lang.Exception -> L16a
            java.lang.String r0 = " and followTimeBegin: "
            r15.append(r0)     // Catch: java.lang.Exception -> L16a
            r15.append(r5)     // Catch: java.lang.Exception -> L16a
            java.lang.String r0 = r15.toString()     // Catch: java.lang.Exception -> L16a
            com.google.android.exoplayer2.util.Log.e(r12, r0)     // Catch: java.lang.Exception -> L16a
            float r11 = r11 * r33
            r1.crossingTimeUs = r11     // Catch: java.lang.Exception -> L16a
            goto L17e
        L16a:
            r0 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r14 = "crossingTimeUs is out of range exception "
            r11.<init>(r14)
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            com.google.android.exoplayer2.util.Log.e(r12, r0)
            r1.crossingTimeUs = r13
        L17e:
            com.apple.android.music.renderer.javanative.RenderingSpecs r0 = r38.get()
            com.apple.android.music.renderer.javanative.Recipe$RecipeNativePtr r0 = r0.recipe()
            com.apple.android.music.renderer.javanative.Recipe r0 = r0.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r0 = r0.transitionRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r0 = r0.get()
            float r0 = r0.begin()
            com.apple.android.music.renderer.javanative.RenderingSpecs r11 = r38.get()
            com.apple.android.music.renderer.javanative.Recipe$RecipeNativePtr r11 = r11.recipe()
            com.apple.android.music.renderer.javanative.Recipe r11 = r11.get()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNativePtr r11 = r11.transitionRange()
            com.apple.android.music.renderer.javanative.RangeFloat$RangeNative r11 = r11.get()
            float r11 = r11.end()
            java.lang.String r13 = r39.getTitle()
            long r14 = r39.getDuration()
            r20 = r12
            java.lang.String r12 = r40.getTitle()
            r38 = r14
            long r14 = r40.getDuration()
            float r1 = r1.crossingTimeUs
            r23 = r1
            float r1 = r23 / r33
            float r23 = r23 / r33
            r32 = r1
            float r1 = r23 - r18
            r33 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r23 = r14
            java.lang.String r14 = "renderingSpec \nsecondTrackOffsetUs "
            r1.<init>(r14)
            r1.append(r4)
            java.lang.String r4 = " \nTransition Range Begin: "
            r1.append(r4)
            r1.append(r0)
            java.lang.String r0 = " end : "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = "\nFade In - Follow Automation begin "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "  end "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r4 = "  \nFollow Value Range  begin "
            r1.append(r4)
            r1.append(r7)
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "  \nFade Out - Lead Automation begin "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " end "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r4 = " \nLead Value Range begin "
            r1.append(r4)
            r4 = r34
            r1.append(r4)
            r1.append(r0)
            r4 = r16
            r1.append(r4)
            java.lang.String r0 = "  \nduration "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " \nsecBeforeStartTransition "
            r1.append(r0)
            r14 = r19
            r1.append(r14)
            java.lang.String r0 = "\nfadeOutSecsBeforeEndSong secs "
            r1.append(r0)
            r9 = r17
            r1.append(r9)
            java.lang.String r0 = " \nfade out title and  secs "
            java.lang.String r4 = " duration "
            T1.a.a(r1, r0, r13, r4)
            r5 = r38
            r1.append(r5)
            java.lang.String r0 = " \nfade in title and  secs "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = " \nlead duration "
            r5 = r23
            J3.B.c(r1, r4, r5, r0)
            r1.append(r2)
            java.lang.String r0 = " \ndurationUsFadeOut "
            java.lang.String r2 = " durationUsFadeIn "
            r13 = r27
            J3.B.c(r1, r0, r13, r2)
            r13 = r29
            r1.append(r13)
            java.lang.String r0 = " fadeOutStartUs "
            java.lang.String r2 = " fadeInStartUs "
            r3 = r25
            J3.B.c(r1, r0, r3, r2)
            r11 = r21
            r1.append(r11)
            java.lang.String r0 = " \ncrossingTime (ONLY IN Automatic Mode) secs: "
            r1.append(r0)
            r0 = r32
            r1.append(r0)
            java.lang.String r0 = "\ncrossingTime before song finished "
            r1.append(r0)
            r0 = r33
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r20
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            return
    }

    private final boolean setComposerTransition(com.apple.android.music.playback.model.PlayerMediaItem r22, com.apple.android.music.playback.model.PlayerMediaItem r23) {
            r21 = this;
            r0 = r21
            r8 = r23
            boolean r1 = r0.isComputeTransitionJobExecuted
            r9 = 1
            java.lang.String r2 = "PlayerAudioFadeControl"
            if (r1 != 0) goto L17a
            if (r22 == 0) goto Lf
            if (r8 != 0) goto L13
        Lf:
            r17 = 0
            goto L174
        L13:
            java.lang.String r3 = r22.getTitle()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "fadeOutMediaItem.title  "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            java.lang.String r3 = r8.getTitle()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "fadeInMediaItemTitle.title  "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            boolean r3 = r0.isSeamlessTransitionEnabled()
            if (r3 == 0) goto L55
            com.apple.android.music.mediaapi.models.AudioAnalysis r3 = r21.getAudioAnalysis(r22)
            com.apple.android.music.mediaapi.models.AudioAnalysis r5 = r0.getAudioAnalysis(r8)
            if (r3 == 0) goto L4f
            if (r5 != 0) goto L5c
        L4f:
            java.lang.String r6 = " fadeAudioAnalysis are null"
            com.google.android.exoplayer2.util.Log.e(r2, r6)
            goto L5c
        L55:
            java.lang.String r3 = "Seamless mode is not enabled"
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            r3 = 0
            r5 = 0
        L5c:
            com.apple.android.music.renderer.javanative.LevelComposerParams$LevelComposerParamsNativePtr r6 = com.apple.android.music.renderer.javanative.LevelComposerParams.createSRef()
            com.apple.android.music.renderer.javanative.LevelComposerParams r7 = r6.get()
            com.apple.android.music.playback.player.MediaPlayerContext r10 = r0.playerContext
            int r10 = r10.getCrossFadeDuration()
            float r10 = (float) r10
            r7.setFallbackTransitionDuration(r10)
            com.apple.android.music.renderer.javanative.LevelComposer r7 = new com.apple.android.music.renderer.javanative.LevelComposer
            r7.<init>(r6)
            long r10 = r22.getDuration()
            long r12 = r8.getDuration()
            long r14 = r22.getDuration()
            r16 = r5
            long r4 = r8.getDuration()
            r17 = 0
            java.lang.String r1 = " Lead duration "
            java.lang.String r6 = " follow duration "
            java.lang.StringBuilder r1 = H.C1151a.g(r14, r1, r6)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            r4 = 0
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 <= 0) goto L16e
            int r1 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r1 > 0) goto La5
            goto L16e
        La5:
            com.apple.android.music.renderer.javanative.Feature$FeatureNativePtr r1 = r0.prepareFeature(r3, r10)
            r3 = r16
            com.apple.android.music.renderer.javanative.Feature$FeatureNativePtr r3 = r0.prepareFeature(r3, r12)
            com.apple.android.music.renderer.javanative.RecipeWithScore$RecipeWithScoreNativePtr r3 = r7.compose(r1, r3)
            com.apple.android.music.renderer.javanative.RecipeWithScore r6 = r3.get()
            com.apple.android.music.renderer.javanative.Recipe$RecipeNativePtr r6 = r6.recipe()
            com.apple.android.music.renderer.javanative.CrossfadeRecipe$CrossfadeRecipeNativePtr r7 = com.apple.android.music.renderer.javanative.CrossfadeRecipe.castoCrossfadeRecipe(r6)
            com.apple.android.music.renderer.javanative.CrossfadeRecipe$CrossfadeRecipeNative r7 = r7.get()
            float r7 = r7.secondTrackOffset()
            com.apple.android.music.renderer.javanative.RecipeWithScore r3 = r3.get()
            float r3 = r3.crossingTime()
            r10 = 1000000(0xf4240, float:1.401298E-39)
            float r10 = (float) r10
            float r3 = r3 * r10
            r0.crossingTimeUs = r3
            com.apple.android.music.renderer.javanative.RenderingSpecs$RenderingSpecsNativePtr r6 = com.apple.android.music.renderer.javanative.RenderingSpecsFactory.create(r6)
            if (r6 == 0) goto Le3
            com.apple.android.music.renderer.javanative.RenderingSpecs r3 = r6.get()
            r18 = r3
            goto Le5
        Le3:
            r18 = 0
        Le5:
            if (r18 == 0) goto L168
            com.apple.android.music.renderer.javanative.RenderingSpecs r3 = r6.get()
            com.apple.android.music.renderer.javanative.AutomationPtrVector$AutomationPtrVectorNative r3 = r3.automations()
            java.lang.String r10 = "automations(...)"
            kotlin.jvm.internal.l.f(r3, r10)
            long r10 = r3.size()
            r12 = 1
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r3 <= 0) goto L162
            com.apple.android.music.renderer.javanative.RenderingSpecs r3 = r6.get()
            com.apple.android.music.renderer.javanative.AutomationPtrVector$AutomationPtrVectorNative r3 = r3.automations()
            com.apple.android.music.renderer.javanative.Automation$AutomationNativePtr r3 = r3.get(r4)
            com.apple.android.music.renderer.javanative.RenderingSpecs r4 = r6.get()
            com.apple.android.music.renderer.javanative.AutomationPtrVector$AutomationPtrVectorNative r4 = r4.automations()
            com.apple.android.music.renderer.javanative.Automation$AutomationNativePtr r4 = r4.get(r12)
            com.apple.android.music.renderer.javanative.Automation r5 = r3.get()
            int r5 = r5.track()
            com.apple.android.music.renderer.javanative.Automation$a[] r10 = com.apple.android.music.renderer.javanative.Automation.a.values()
            r5 = r10[r5]
            com.apple.android.music.renderer.javanative.Automation$a r10 = com.apple.android.music.renderer.javanative.Automation.a.LEAD
            if (r5 != r10) goto L147
            java.lang.String r5 = "First Automation is Lead "
            com.google.android.exoplayer2.util.Log.d(r2, r5)
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.renderer.javanative.Feature r1 = r1.get()
            long r1 = r1.duration()
            r5 = r7
            r7 = r22
            r19 = r1
            r1 = r3
            r2 = r4
            r3 = r19
            r0.setAutomations(r1, r2, r3, r5, r6, r7, r8)
            r0 = r21
            goto L15f
        L147:
            r0 = r1
            r2 = r3
            r1 = r4
            r5 = r7
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.renderer.javanative.Feature r0 = r0.get()
            long r3 = r0.duration()
            r0 = r21
            r7 = r22
            r8 = r23
            r0.setAutomations(r1, r2, r3, r5, r6, r7, r8)
        L15f:
            r0.transitionDataAvailable = r9
            goto L17f
        L162:
            java.lang.String r0 = "There are no automations in FadeControl"
            com.google.android.exoplayer2.util.Log.e(r2, r0)
            goto L17f
        L168:
            java.lang.String r0 = "No rendering specs"
            com.google.android.exoplayer2.util.Log.e(r2, r0)
            goto L17f
        L16e:
            java.lang.String r0 = "No duration in media items"
            com.google.android.exoplayer2.util.Log.e(r2, r0)
            return r17
        L174:
            java.lang.String r0 = "fadeInMediaItems are null we do not have duration we cannot use composer "
            com.google.android.exoplayer2.util.Log.e(r2, r0)
            return r17
        L17a:
            java.lang.String r0 = "Seamless transition composer job has been executed"
            com.google.android.exoplayer2.util.Log.e(r2, r0)
        L17f:
            return r9
    }

    private final boolean setCrossFadeInProgress(com.google.android.exoplayer2.MediaPeriodHolder r4, com.google.android.exoplayer2.MediaPeriodHolder r5, long r6) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            long r6 = r4.toPeriodTime(r6)
            long r1 = r3.secondTrackOffsetUs
            long r6 = r6 - r1
            r1 = 1
            int r4 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r4 > 0) goto L4c
            r1 = 100000(0x186a0, double:4.94066E-319)
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 >= 0) goto L4c
            r4 = 0
            if (r5 == 0) goto L1e
            java.lang.Object r6 = r5.uid
            goto L1f
        L1e:
            r6 = r4
        L1f:
            if (r5 == 0) goto L27
            boolean r4 = r5.prepared
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
        L27:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "maybeStartCrossFading() THIS IS THE CROSS POINT NEXT periodUid: "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r6 = " prepared: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "PlayerAudioFadeControl"
            com.google.android.exoplayer2.util.Log.d(r5, r4)
            long r4 = java.lang.System.currentTimeMillis()
            r3.lastMsgTs = r4
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT
            r3.fadePhase = r4
        L4c:
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r3 = r3.fadePhase
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE
            if (r3 == r4) goto L54
            r3 = 1
            return r3
        L54:
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean canFadeBetweenPeriods(com.google.android.exoplayer2.MediaPeriodHolder r5, com.google.android.exoplayer2.MediaPeriodHolder r6) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.isCrossFadeEnabled()     // Catch: java.lang.Throwable -> L4d
            r1 = 0
            if (r0 != 0) goto La
            monitor-exit(r4)
            return r1
        La:
            com.apple.android.music.playback.player.MediaPlayer r0 = r4.mediaPlayer     // Catch: java.lang.Throwable -> L4d
            int r0 = r0.getRepeatMode()     // Catch: java.lang.Throwable -> L4d
            r2 = 1
            if (r0 != r2) goto L15
            monitor-exit(r4)
            return r1
        L15:
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r4.transitionsMap     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.AudioFadeControl$FadeType r3 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r0     // Catch: java.lang.Throwable -> L4d
            boolean r0 = r4.canMediaPeriodFade(r5, r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L4f
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r4.transitionsMap     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.AudioFadeControl$FadeType r3 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r0     // Catch: java.lang.Throwable -> L4d
            boolean r0 = r4.canMediaPeriodFade(r6, r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L4f
            boolean r0 = r4.areTheSameMediaPeriods(r5, r6)     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L4f
            com.apple.android.music.playback.player.PlayerAudioFadeControl$Companion r0 = com.apple.android.music.playback.player.PlayerAudioFadeControl.Companion     // Catch: java.lang.Throwable -> L4d
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.getPlayerMediaItemFromPeriodHolder(r5)     // Catch: java.lang.Throwable -> L4d
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r4.getPlayerMediaItemFromPeriodHolder(r6)     // Catch: java.lang.Throwable -> L4d
            boolean r5 = r0.areSequentialItems(r5, r6)     // Catch: java.lang.Throwable -> L4d
            if (r5 != 0) goto L4f
            monitor-exit(r4)
            return r2
        L4d:
            r5 = move-exception
            goto L51
        L4f:
            monitor-exit(r4)
            return r1
        L51:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4d
            throw r5
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void doCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r26, com.google.android.exoplayer2.MediaPeriodHolder r27, long r28) throws com.google.android.exoplayer2.ExoPlaybackException {
            r25 = this;
            r1 = r25
            r0 = r26
            r2 = r27
            r3 = r28
            java.lang.String r5 = "doCrossFade() complete. EOS: "
            java.lang.String r6 = "doCrossFade() FadeInPeriod is the dominant period, it has crossingTimeUs: "
            java.lang.String r7 = "doCrossFade() FadeOutPeriod is the dominant period, it has crossingTimeUs: "
            java.lang.String r8 = "Playback invalid crossingTime "
            java.lang.String r9 = "Crossing point is invalid crossingTimeUs: "
            java.lang.String r10 = "doCrossFade() FadeInPeriod is the dominant period fadeInLevel "
            java.lang.String r11 = "doCrossFade() FadeOutPeriod is the dominant period fadeInLevel "
            java.lang.String r12 = "doCrossFade() fadeOutLevel: "
            java.lang.String r13 = "doCrossFade() Out-rend: "
            java.lang.String r14 = "doCrossFade() renderPositionUs: "
            monitor-enter(r25)
            if (r2 != 0) goto L21
            monitor-exit(r25)
            return
        L21:
            if (r0 != 0) goto L25
            monitor-exit(r25)
            return
        L25:
            r15 = r5
            r16 = r6
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L63
            r17 = r7
            r18 = r8
            long r7 = r1.lastMsgTs     // Catch: java.lang.Throwable -> L63
            long r7 = r5 - r7
            r19 = r7
            long r7 = r1.msBetweenMessages     // Catch: java.lang.Throwable -> L63
            int r7 = (r19 > r7 ? 1 : (r19 == r7 ? 0 : -1))
            if (r7 >= 0) goto L3e
            monitor-exit(r25)
            return
        L3e:
            int r7 = r2.getRendererIdx()     // Catch: java.lang.Throwable -> L63
            int r8 = r0.getRendererIdx()     // Catch: java.lang.Throwable -> L63
            r19 = r7
            java.lang.String r7 = "PlayerAudioFadeControl"
            r20 = r8
            com.google.android.exoplayer2.Renderer[] r8 = r1.renderers     // Catch: java.lang.Throwable -> L63
            r8 = r8[r19]     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.MediaClock r8 = r8.getMediaClock()     // Catch: java.lang.Throwable -> L63
            r21 = 0
            if (r8 == 0) goto L66
            long r22 = r8.getPositionUs()     // Catch: java.lang.Throwable -> L63
            java.lang.Long r8 = java.lang.Long.valueOf(r22)     // Catch: java.lang.Throwable -> L63
        L60:
            r22 = r15
            goto L69
        L63:
            r0 = move-exception
            goto L2b0
        L66:
            r8 = r21
            goto L60
        L69:
            com.google.android.exoplayer2.Renderer[] r15 = r1.renderers     // Catch: java.lang.Throwable -> L63
            r15 = r15[r20]     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.MediaClock r15 = r15.getMediaClock()     // Catch: java.lang.Throwable -> L63
            if (r15 == 0) goto L7e
            long r23 = r15.getPositionUs()     // Catch: java.lang.Throwable -> L63
            java.lang.Long r15 = java.lang.Long.valueOf(r23)     // Catch: java.lang.Throwable -> L63
        L7b:
            r23 = r9
            goto L81
        L7e:
            r15 = r21
            goto L7b
        L81:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r9.<init>(r14)     // Catch: java.lang.Throwable -> L63
            r9.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r14 = " fadeInPositionUs: "
            r9.append(r14)     // Catch: java.lang.Throwable -> L63
            r9.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = " fadeOutPositionUs: "
            r9.append(r8)     // Catch: java.lang.Throwable -> L63
            r9.append(r15)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r7, r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r7 = "PlayerAudioFadeControl"
            com.google.android.exoplayer2.Renderer[] r8 = r1.renderers     // Catch: java.lang.Throwable -> L63
            r8 = r8[r20]     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.MediaClock r8 = r8.getMediaClock()     // Catch: java.lang.Throwable -> L63
            if (r8 == 0) goto Lb6
            long r8 = r8.getPositionUs()     // Catch: java.lang.Throwable -> L63
            long r8 = r8 - r3
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L63
            goto Lb8
        Lb6:
            r8 = r21
        Lb8:
            com.google.android.exoplayer2.Renderer[] r9 = r1.renderers     // Catch: java.lang.Throwable -> L63
            r9 = r9[r19]     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.MediaClock r9 = r9.getMediaClock()     // Catch: java.lang.Throwable -> L63
            if (r9 == 0) goto Lcc
            long r14 = r9.getPositionUs()     // Catch: java.lang.Throwable -> L63
            long r14 = r14 - r3
            java.lang.Long r3 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L63
            goto Lce
        Lcc:
            r3 = r21
        Lce:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r4.<init>(r13)     // Catch: java.lang.Throwable -> L63
            r4.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = " In-rend: "
            r4.append(r8)     // Catch: java.lang.Throwable -> L63
            r4.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r7, r3)     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.Renderer[] r3 = r1.renderers     // Catch: java.lang.Throwable -> L63
            r3 = r3[r20]     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.MediaClock r3 = r3.getMediaClock()     // Catch: java.lang.Throwable -> L63
            if (r3 == 0) goto Lf8
            long r3 = r3.getPositionUs()     // Catch: java.lang.Throwable -> L63
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L63
            goto Lfa
        Lf8:
            r3 = r21
        Lfa:
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L63
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L63
            r1.lastMsgTs = r5     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r5 = r1.fadePhase     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r6 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> L63
            if (r5 == r6) goto L2ae
            boolean r5 = r1.paused     // Catch: java.lang.Throwable -> L63
            if (r5 != 0) goto L2ae
            float r2 = r1.doFadeIn(r2, r3)     // Catch: java.lang.Throwable -> L63
            r1.fadeInLevel = r2     // Catch: java.lang.Throwable -> L63
            float r2 = r1.doFadeOut(r0, r3)     // Catch: java.lang.Throwable -> L63
            r1.fadeOutLevel = r2     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = "PlayerAudioFadeControl"
            float r6 = r1.fadeInLevel     // Catch: java.lang.Throwable -> L63
            float r7 = r1.crossingTimeUs     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r8.<init>(r12)     // Catch: java.lang.Throwable -> L63
            r8.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " fadeInLevel: "
            r8.append(r2)     // Catch: java.lang.Throwable -> L63
            r8.append(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " crossingTime "
            r8.append(r2)     // Catch: java.lang.Throwable -> L63
            r8.append(r7)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r8.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r5, r2)     // Catch: java.lang.Throwable -> L63
            float r2 = r1.crossingTimeUs     // Catch: java.lang.Throwable -> L63
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L197
            float r2 = r1.fadeInLevel     // Catch: java.lang.Throwable -> L63
            float r3 = r1.fadeOutLevel     // Catch: java.lang.Throwable -> L63
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 >= 0) goto L170
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = r1.fadePhase     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r5 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT     // Catch: java.lang.Throwable -> L63
            if (r4 == r5) goto L170
            java.lang.String r4 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r6.<init>(r11)     // Catch: java.lang.Throwable -> L63
            r6.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " fadeOutLevel "
            r6.append(r2)     // Catch: java.lang.Throwable -> L63
            r6.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r4, r2)     // Catch: java.lang.Throwable -> L63
            r1.fadePhase = r5     // Catch: java.lang.Throwable -> L63
            goto L25b
        L170:
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 < 0) goto L25b
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = r1.fadePhase     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r5 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN     // Catch: java.lang.Throwable -> L63
            if (r4 == r5) goto L25b
            java.lang.String r4 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L63
            r6.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " fadeOutLevel "
            r6.append(r2)     // Catch: java.lang.Throwable -> L63
            r6.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r4, r2)     // Catch: java.lang.Throwable -> L63
            r1.fadePhase = r5     // Catch: java.lang.Throwable -> L63
            goto L25b
        L197:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r25.getPlayerMediaItemFromPeriodHolder(r26)     // Catch: java.lang.Throwable -> L63
            if (r2 == 0) goto L1a5
            long r6 = r2.getDuration()     // Catch: java.lang.Throwable -> L63
            java.lang.Long r21 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L63
        L1a5:
            r2 = r21
            float r6 = r1.crossingTimeUs     // Catch: java.lang.Throwable -> L63
            r7 = 1148846080(0x447a0000, float:1000.0)
            float r6 = r6 / r7
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L1c6
            if (r2 == 0) goto L1c6
            long r8 = r2.longValue()     // Catch: java.lang.Throwable -> L63
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 <= 0) goto L1c6
            long r8 = r2.longValue()     // Catch: java.lang.Throwable -> L63
            float r5 = (float) r8     // Catch: java.lang.Throwable -> L63
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L1c6
            goto L209
        L1c6:
            java.lang.String r5 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r9 = r23
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L63
            r8.append(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.String r9 = "  fadeOutItemDuration "
            r8.append(r9)     // Catch: java.lang.Throwable -> L63
            r8.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r9 = " "
            r8.append(r9)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.e(r5, r8)     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r8 = r18
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L63
            r5.append(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.String r6 = " and duration "
            r5.append(r6)     // Catch: java.lang.Throwable -> L63
            r5.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L63
            p080dc.c.b(r5)     // Catch: java.lang.Throwable -> L63
            if (r2 == 0) goto L209
            long r5 = r2.longValue()     // Catch: java.lang.Throwable -> L63
            float r2 = (float) r5     // Catch: java.lang.Throwable -> L63
            float r2 = r2 * r7
            r1.crossingTimeUs = r2     // Catch: java.lang.Throwable -> L63
        L209:
            float r2 = (float) r3     // Catch: java.lang.Throwable -> L63
            float r5 = r1.crossingTimeUs     // Catch: java.lang.Throwable -> L63
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r6 >= 0) goto L234
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r6 = r1.fadePhase     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r7 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT     // Catch: java.lang.Throwable -> L63
            if (r6 == r7) goto L234
            java.lang.String r2 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r8 = r17
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L63
            r6.append(r5)     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = " and fadeOutPositionUs: "
            r6.append(r5)     // Catch: java.lang.Throwable -> L63
            r6.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r2, r3)     // Catch: java.lang.Throwable -> L63
            r1.fadePhase = r7     // Catch: java.lang.Throwable -> L63
            goto L25b
        L234:
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L25b
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = r1.fadePhase     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r6 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN     // Catch: java.lang.Throwable -> L63
            if (r2 == r6) goto L25b
            java.lang.String r2 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r8 = r16
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L63
            r7.append(r5)     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = " and fadeOutPositionUs: "
            r7.append(r5)     // Catch: java.lang.Throwable -> L63
            r7.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r7.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r2, r3)     // Catch: java.lang.Throwable -> L63
            r1.fadePhase = r6     // Catch: java.lang.Throwable -> L63
        L25b:
            com.google.android.exoplayer2.Renderer[] r2 = r1.renderers     // Catch: java.lang.Throwable -> L63
            int r3 = r0.getRendererIdx()     // Catch: java.lang.Throwable -> L63
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L63
            boolean r2 = r2.isEnded()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.Renderer[] r3 = r1.renderers     // Catch: java.lang.Throwable -> L63
            int r0 = r0.getRendererIdx()     // Catch: java.lang.Throwable -> L63
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L63
            boolean r0 = r0.hasReadStreamToEnd()     // Catch: java.lang.Throwable -> L63
            float r3 = r1.fadeOutLevel     // Catch: java.lang.Throwable -> L63
            double r3 = (double) r3     // Catch: java.lang.Throwable -> L63
            r5 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L28b
            float r3 = r1.fadeInLevel     // Catch: java.lang.Throwable -> L63
            double r3 = (double) r3     // Catch: java.lang.Throwable -> L63
            r5 = 4606732058837280358(0x3fee666666666666, double:0.95)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L28f
        L28b:
            if (r0 == 0) goto L2ae
            if (r2 == 0) goto L2ae
        L28f:
            java.lang.String r3 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r15 = r22
            r4.<init>(r15)     // Catch: java.lang.Throwable -> L63
            r4.append(r0)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = ", isEnded: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L63
            r4.append(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.util.Log.d(r3, r0)     // Catch: java.lang.Throwable -> L63
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.COMPLETED     // Catch: java.lang.Throwable -> L63
            r1.fadePhase = r0     // Catch: java.lang.Throwable -> L63
        L2ae:
            monitor-exit(r25)
            return
        L2b0:
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L63
            throw r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeDuration() {
            r0 = this;
            int r0 = r0.crossFadeDuration
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public com.google.android.exoplayer2.AudioFadeControl.FadePhase getCrossFadePhase() {
            r0 = this;
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = r0.fadePhase
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeState() {
            r0 = this;
            int r0 = r0.crossFadeState
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeInRendererIndex() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.fadeInPeriodHolder
            if (r0 == 0) goto L9
            int r0 = r0.getRendererIdx()
            return r0
        L9:
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeOutRendererIndex() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.fadeOutPeriodHolder
            if (r0 == 0) goto L9
            int r0 = r0.getRendererIdx()
            return r0
        L9:
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeEnabled() {
            r1 = this;
            int r1 = r1.crossFadeState
            r0 = 1
            if (r1 == 0) goto L7
            if (r1 != r0) goto Lc
        L7:
            boolean r1 = com.apple.android.music.playback.player.PlayerAudioFadeControl.supportsCrossFade
            if (r1 == 0) goto Lc
            return r0
        Lc:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean isCrossFadeInProgress() {
            r2 = this;
            monitor-enter(r2)
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = r2.fadePhase     // Catch: java.lang.Throwable -> Lc
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> Lc
            if (r0 == r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            monitor-exit(r2)
            return r0
        Lc:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void maybeDoFadeOut(com.google.android.exoplayer2.MediaPeriodHolder r7, long r8) throws com.google.android.exoplayer2.ExoPlaybackException {
            r6 = this;
            boolean r0 = r6.isTransitionDataAvailable()
            if (r0 == 0) goto L46
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = r6.fadePhase
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE
            if (r0 == r1) goto Ld
            goto L46
        Ld:
            if (r7 == 0) goto L46
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r6.transitionsMap
            com.google.android.exoplayer2.AudioFadeControl$FadeType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L1a
            goto L46
        L1a:
            long r2 = r7.toPeriodTime(r8)
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r0 = r6.transitionsMap
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.internal.l.d(r0)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = (com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition) r0
            long r0 = r0.getStartUs()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L32
            goto L46
        L32:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.lastMsgTs
            long r2 = r0 - r2
            long r4 = r6.msBetweenMessages
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L41
            goto L46
        L41:
            r6.lastMsgTs = r0
            r6.doFadeOut(r7, r8)
        L46:
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean maybeStartCrossFading(com.google.android.exoplayer2.MediaPeriodHolder r4, com.google.android.exoplayer2.MediaPeriodHolder r5, long r6) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.isCrossFadeEnabled()     // Catch: java.lang.Throwable -> L27
            r1 = 0
            if (r0 != 0) goto La
            monitor-exit(r3)
            return r1
        La:
            if (r5 == 0) goto L3b
            if (r4 != 0) goto Lf
            goto L3b
        Lf:
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = r3.fadePhase     // Catch: java.lang.Throwable -> L27
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> L27
            if (r0 == r2) goto L17
            monitor-exit(r3)
            return r1
        L17:
            boolean r0 = r3.canFadeBetweenPeriods(r4, r5)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L1f
            monitor-exit(r3)
            return r1
        L1f:
            boolean r0 = r3.isComputeTransitionJobExecuted     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L29
            r3.computeTransitionJob(r4, r5)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r4 = move-exception
            goto L3d
        L29:
            r3.setCrossFadeInProgress(r4, r5, r6)     // Catch: java.lang.Throwable -> L27
        L2c:
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = r3.fadePhase     // Catch: java.lang.Throwable -> L27
            if (r4 == r2) goto L34
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT     // Catch: java.lang.Throwable -> L27
            r3.fadePhase = r4     // Catch: java.lang.Throwable -> L27
        L34:
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = r3.fadePhase     // Catch: java.lang.Throwable -> L27
            if (r4 == r2) goto L39
            r1 = 1
        L39:
            monitor-exit(r3)
            return r1
        L3b:
            monitor-exit(r3)
            return r1
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void pauseFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.String r0 = "pauseFadeOut() Pausing rendererIdx: "
            monitor-enter(r4)
            boolean r1 = r4.isCrossFadeEnabled()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L51
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = r4.fadePhase     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> L23
            if (r1 != r2) goto L10
            goto L51
        L10:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r4.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L16
            monitor-exit(r4)
            return
        L16:
            java.lang.String r2 = "PlayerAudioFadeControl"
            if (r1 == 0) goto L25
            int r1 = r1.getRendererIdx()     // Catch: java.lang.Throwable -> L23
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r0 = move-exception
            goto L53
        L25:
            r1 = 0
        L26:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L23
            r3.append(r1)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.util.Log.d(r2, r0)     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.Renderer[] r0 = r4.renderers     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r4.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L23
            int r1 = r1.getRendererIdx()     // Catch: java.lang.Throwable -> L23
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L23
            int r1 = r0.getState()     // Catch: java.lang.Throwable -> L23
            r2 = 2
            if (r1 != r2) goto L4f
            r0.stop()     // Catch: java.lang.Throwable -> L23
            r0 = 1
            r4.paused = r0     // Catch: java.lang.Throwable -> L23
        L4f:
            monitor-exit(r4)
            return
        L51:
            monitor-exit(r4)
            return
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void prepareForCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r6, com.google.android.exoplayer2.MediaPeriodHolder r7) throws com.google.android.exoplayer2.ExoPlaybackException {
            r5 = this;
            java.lang.String r0 = "PlayerAudioFadeControl"
            java.lang.String r1 = "prepareForCrossFade()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            if (r6 == 0) goto L43
            if (r7 != 0) goto Lc
            goto L43
        Lc:
            boolean r0 = r5.isTransitionDataAvailable()
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 2
            if (r0 != 0) goto L24
            com.google.android.exoplayer2.Renderer[] r0 = r5.renderers
            int r3 = r6.getRendererIdx()
            r0 = r0[r3]
            java.lang.Float r3 = java.lang.Float.valueOf(r1)
            r0.handleMessage(r2, r3)
        L24:
            com.google.android.exoplayer2.Renderer[] r0 = r5.renderers
            int r3 = r7.getRendererIdx()
            r0 = r0[r3]
            r3 = 0
            java.lang.Float r4 = java.lang.Float.valueOf(r3)
            r0.handleMessage(r2, r4)
            r5.fadeOutPeriodHolder = r6
            r5.fadeInPeriodHolder = r7
            r5.fadeOutLevel = r1
            r5.fadeInLevel = r3
            r6 = 0
            r5.paused = r6
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r6 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT
            r5.fadePhase = r6
        L43:
            return
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void reset() throws com.google.android.exoplayer2.ExoPlaybackException {
            r5 = this;
            java.lang.String r0 = "reset() exception ex: "
            monitor-enter(r5)
            java.lang.String r1 = "PlayerAudioFadeControl"
            java.lang.String r2 = "reset()"
            com.google.android.exoplayer2.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> L21
            r1 = 1065353216(0x3f800000, float:1.0)
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r5.fadeInPeriodHolder     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r3 = 2
            if (r2 == 0) goto L25
            com.google.android.exoplayer2.Renderer[] r4 = r5.renderers     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            int r2 = r2.getRendererIdx()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2 = r4[r2]     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.Float r4 = java.lang.Float.valueOf(r1)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2.handleMessage(r3, r4)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            goto L25
        L21:
            r0 = move-exception
            goto L84
        L23:
            r2 = move-exception
            goto L39
        L25:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r5.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r2 == 0) goto L4a
            com.google.android.exoplayer2.Renderer[] r4 = r5.renderers     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            int r2 = r2.getRendererIdx()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2 = r4[r2]     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.Float r4 = java.lang.Float.valueOf(r1)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2.handleMessage(r3, r4)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            goto L4a
        L39:
            java.lang.String r3 = "PlayerAudioFadeControl"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L21
            r4.append(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.util.Log.d(r3, r0)     // Catch: java.lang.Throwable -> L21
        L4a:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5.lastMsgTs = r2     // Catch: java.lang.Throwable -> L21
            r0 = 0
            r5.fadeOutPeriodHolder = r0     // Catch: java.lang.Throwable -> L21
            r5.fadeInPeriodHolder = r0     // Catch: java.lang.Throwable -> L21
            r5.fadeOutLevel = r1     // Catch: java.lang.Throwable -> L21
            r0 = 0
            r5.fadeInLevel = r0     // Catch: java.lang.Throwable -> L21
            r1 = 0
            r5.isComputeTransitionJobExecuted = r1     // Catch: java.lang.Throwable -> L21
            r5.transitionDataAvailable = r1     // Catch: java.lang.Throwable -> L21
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r1 = r5.transitionsMap     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$FadeType r2 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r3 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r4 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC     // Catch: java.lang.Throwable -> L21
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L21
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L21
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r1 = r5.transitionsMap     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$FadeType r2 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r3 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r4 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL     // Catch: java.lang.Throwable -> L21
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L21
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> L21
            r5.fadePhase = r1     // Catch: java.lang.Throwable -> L21
            r5.crossingTimeUs = r0     // Catch: java.lang.Throwable -> L21
            monitor-exit(r5)
            return
        L84:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L21
            throw r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void resumeFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.String r0 = "resumeFadeOut() Resuming rendererIdx: "
            monitor-enter(r4)
            boolean r1 = r4.isCrossFadeEnabled()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L51
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = r4.fadePhase     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE     // Catch: java.lang.Throwable -> L23
            if (r1 != r2) goto L10
            goto L51
        L10:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r4.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L16
            monitor-exit(r4)
            return
        L16:
            java.lang.String r2 = "PlayerAudioFadeControl"
            if (r1 == 0) goto L25
            int r1 = r1.getRendererIdx()     // Catch: java.lang.Throwable -> L23
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r0 = move-exception
            goto L53
        L25:
            r1 = 0
        L26:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L23
            r3.append(r1)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.util.Log.d(r2, r0)     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.Renderer[] r0 = r4.renderers     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r4.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L23
            int r1 = r1.getRendererIdx()     // Catch: java.lang.Throwable -> L23
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L23
            int r1 = r0.getState()     // Catch: java.lang.Throwable -> L23
            r2 = 1
            if (r1 != r2) goto L4c
            r0.start()     // Catch: java.lang.Throwable -> L23
        L4c:
            r0 = 0
            r4.paused = r0     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)
            return
        L51:
            monitor-exit(r4)
            return
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r0
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setCrossFadeDuration(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.crossFadeDuration = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setCrossFadeState(int r6) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.crossFadeState     // Catch: java.lang.Throwable -> L27
            r5.crossFadeState = r6     // Catch: java.lang.Throwable -> L27
            r1 = 2
            r2 = 1
            if (r6 == r2) goto La
            goto L34
        La:
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5.secondTrackOffsetUs = r3     // Catch: java.lang.Throwable -> L27
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r5.fadeOutPeriodHolder     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L29
            com.google.android.exoplayer2.Renderer[] r4 = r5.renderers     // Catch: java.lang.Throwable -> L27
            int r3 = r3.getRendererIdx()     // Catch: java.lang.Throwable -> L27
            r3 = r4[r3]     // Catch: java.lang.Throwable -> L27
            r4 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch: java.lang.Throwable -> L27
            r3.handleMessage(r1, r4)     // Catch: java.lang.Throwable -> L27
            goto L29
        L27:
            r6 = move-exception
            goto L5e
        L29:
            com.apple.android.music.playback.player.MediaPlayer r3 = r5.mediaPlayer     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r5.playerContext     // Catch: java.lang.Throwable -> L27
            int r4 = r4.getCrossFadeDuration()     // Catch: java.lang.Throwable -> L27
            r3.setCrossFadeDuration(r4)     // Catch: java.lang.Throwable -> L27
        L34:
            if (r0 != r1) goto L5c
            if (r6 == r2) goto L3a
            if (r6 != 0) goto L5c
        L3a:
            com.apple.android.music.playback.player.MediaPlayer r6 = r5.mediaPlayer     // Catch: java.lang.Throwable -> L27
            long r0 = r6.getDuration()     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.playback.player.MediaPlayer r6 = r5.mediaPlayer     // Catch: java.lang.Throwable -> L27
            long r2 = r6.getCurrentPosition()     // Catch: java.lang.Throwable -> L27
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 >= 0) goto L57
            com.apple.android.music.playback.player.MediaPlayer r6 = r5.mediaPlayer     // Catch: java.lang.Throwable -> L27
            long r0 = r6.getCurrentPosition()     // Catch: java.lang.Throwable -> L27
            r2 = 1
            long r0 = r0 + r2
            r6.seekToPosition(r0)     // Catch: java.lang.Throwable -> L27
            goto L5c
        L57:
            com.apple.android.music.playback.player.MediaPlayer r6 = r5.mediaPlayer     // Catch: java.lang.Throwable -> L27
            r6.seekToPosition(r0)     // Catch: java.lang.Throwable -> L27
        L5c:
            monitor-exit(r5)
            return
        L5e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            throw r6
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setFadeAudioEffect(com.google.android.exoplayer2.AudioFadeControl.FadeType r6, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r7) {
            r5 = this;
            java.lang.String r0 = "setFadeAudioEffect() new duration: "
            monitor-enter(r5)
            java.lang.String r1 = "fadeType"
            kotlin.jvm.internal.l.g(r6, r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = "audioFadeTransition"
            kotlin.jvm.internal.l.g(r7, r1)     // Catch: java.lang.Throwable -> L4d
            java.util.HashMap<com.google.android.exoplayer2.AudioFadeControl$FadeType, com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition> r1 = r5.transitionsMap     // Catch: java.lang.Throwable -> L4d
            r1.put(r6, r7)     // Catch: java.lang.Throwable -> L4d
            long r1 = r7.getDurationUs()     // Catch: java.lang.Throwable -> L4d
            r6 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r6     // Catch: java.lang.Throwable -> L4d
            long r1 = r1 / r3
            r6 = 20
            long r3 = (long) r6     // Catch: java.lang.Throwable -> L4d
            long r1 = r1 / r3
            r3 = 500(0x1f4, double:2.47E-321)
            long r1 = java.lang.Math.min(r1, r3)     // Catch: java.lang.Throwable -> L4d
            r3 = 200(0xc8, double:9.9E-322)
            long r1 = java.lang.Math.max(r1, r3)     // Catch: java.lang.Throwable -> L4d
            r5.msBetweenMessages = r1     // Catch: java.lang.Throwable -> L4d
            java.lang.String r6 = "PlayerAudioFadeControl"
            long r1 = r7.getDurationUs()     // Catch: java.lang.Throwable -> L4d
            long r3 = r5.msBetweenMessages     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L4d
            r7.append(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = " msBetweenMsg: "
            r7.append(r0)     // Catch: java.lang.Throwable -> L4d
            r7.append(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.util.Log.d(r6, r7)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r5)
            return
        L4d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4d
            throw r6
    }
}
