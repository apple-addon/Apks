package com.apple.android.music.playback.player;

import ai.C8541r;
import com.apple.android.mediaservices.javanative.common.StdValArray;
import com.apple.android.music.mediaapi.models.AudioAnalysis;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.renderer.javanative.Automation;
import com.apple.android.music.renderer.javanative.AutomationPtrVector;
import com.apple.android.music.renderer.javanative.CrossfadeRecipe;
import com.apple.android.music.renderer.javanative.Feature;
import com.apple.android.music.renderer.javanative.FeatureParams;
import com.apple.android.music.renderer.javanative.LevelComposer;
import com.apple.android.music.renderer.javanative.LevelComposerParams;
import com.apple.android.music.renderer.javanative.Recipe;
import com.apple.android.music.renderer.javanative.RecipeWithScore;
import com.apple.android.music.renderer.javanative.RenderingSpecs;
import com.apple.android.music.renderer.javanative.RenderingSpecsFactory;
import com.apple.android.music.renderer.javanative.TimeRange;
import com.google.android.exoplayer2.AudioFadeControl;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaPeriodHolder;
import com.google.android.exoplayer2.MediaPeriodInfo;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p195J3.C2446B;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p399T1.C6263a;
import p603dc.C18088c;
import p778n9.C20770d;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008a\u0001B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\u001bJ#\u0010%\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u00102J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u00102J\u000f\u00108\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u00104J\u000f\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u00104J\u000f\u0010:\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010\u001bJ+\u0010;\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b;\u0010,J!\u0010=\u001a\u00020<2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020<2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020<H\u0002¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"2\b\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010\"2\b\u0010D\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bI\u0010FJ\u001b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bM\u0010NJ#\u0010O\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bO\u0010&J\u001b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010P\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020U2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020U2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020<0\u0006H\u0002¢\u0006\u0004\bY\u0010ZJ!\u0010^\u001a\u00020]2\b\u0010[\u001a\u0004\u0018\u00010Q2\u0006\u0010\\\u001a\u00020)H\u0002¢\u0006\u0004\b^\u0010_J#\u0010b\u001a\u00020\u00192\b\u0010`\u001a\u0004\u0018\u00010J2\b\u0010a\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bb\u0010cJG\u0010k\u001a\u00020\u00112\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020d2\u0006\u0010g\u001a\u00020)2\u0006\u0010h\u001a\u00020<2\u0006\u0010j\u001a\u00020i2\u0006\u0010`\u001a\u00020J2\u0006\u0010a\u001a\u00020JH\u0002¢\u0006\u0004\bk\u0010lJ#\u0010n\u001a\u00020m2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u0019H\u0002¢\u0006\u0004\bp\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010sR\u0016\u0010t\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010w\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010uR\u0016\u0010z\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R\"\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0080\u0001R\u0019\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010xR\u0018\u0010\u0082\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010xR\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010\u0086\u0001R\u0017\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u0089\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010{¨\u0006\u008b\u0001"}, m26487d2 = {"Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;", "Lcom/google/android/exoplayer2/AudioFadeControl;", "Lcom/apple/android/music/playback/player/MediaPlayer;", "mediaPlayer", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "", "Lcom/google/android/exoplayer2/Renderer;", "renderers", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;)V", "Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;", "fadeOutTransition", "fadeInTransition", "(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V", "", "crossFadeState", "", "setCrossFadeState", "(I)V", "crossFadeDuration", "setCrossFadeDuration", "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "getCrossFadePhase", "()Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "", "isCrossFadeEnabled", "()Z", "Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;", "fadeType", "audioFadeTransition", "setFadeAudioEffect", "(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V", "isCrossFadeInProgress", "Lcom/google/android/exoplayer2/MediaPeriodHolder;", "fadeOutPeriodHolder", "fadeInPeriodHolder", "canFadeBetweenPeriods", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z", "prepareForCrossFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)V", "", "rendererPositionUs", "maybeStartCrossFading", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)Z", "doCrossFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V", "maybeDoFadeOut", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)V", "pauseFadeOut", "()V", "getCrossFadeState", "()I", "getCrossFadeDuration", "resumeFadeOut", "reset", "getFadeOutRendererIndex", "getFadeInRendererIndex", "isSeamlessTransitionEnabled", "setCrossFadeInProgress", "", "doFadeOut", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;J)F", "doFadeIn", "fadeInTimeNormalized", "calculateFadeInLevel", "(F)F", "periodHolder", "transition", "canMediaPeriodFade", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Z", "isCorrectMediaType", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Z", "isMediaPeriodReady", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "getPlayerMediaItemFromPeriodHolder", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;", "getMediaPeriodUid", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;)J", "areTheSameMediaPeriods", "fadeMediaItem", "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "getAudioAnalysis", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;", "integerArray", "", "convertIntegerArrayToFloatArray", "([Ljava/lang/Integer;)[F", "fArray", "convertFloatArrayTofloatArray", "([Ljava/lang/Float;)[F", "audioAnalysis", "duration", "Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;", "prepareFeature", "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;J)Lcom/apple/android/music/renderer/javanative/Feature$FeatureNativePtr;", "fadeOutMediaItem", "fadeInMediaItem", "setComposerTransition", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z", "Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;", "lead", "follow", "leadDuration", "secondTrackOffset", "Lcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;", "renderingSpecs", "setAutomations", "(Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;JFLcom/apple/android/music/renderer/javanative/RenderingSpecs$RenderingSpecsNativePtr;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V", "LNj/r0;", "computeTransitionJob", "(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;", "isTransitionDataAvailable", "Lcom/apple/android/music/playback/player/MediaPlayer;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "[Lcom/google/android/exoplayer2/Renderer;", "msBetweenMessages", "J", "secondTrackOffsetUs", "paused", "Z", "lastMsgTs", "fadeInLevel", "F", "fadeOutLevel", "Ljava/util/HashMap;", "transitionsMap", "Ljava/util/HashMap;", "Lcom/google/android/exoplayer2/MediaPeriodHolder;", "isComputeTransitionJobExecuted", "transitionDataAvailable", "LNj/G;", "fadeAudioControlScope", "LNj/G;", "I", "fadePhase", "Lcom/google/android/exoplayer2/AudioFadeControl$FadePhase;", "crossingTimeUs", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerAudioFadeControl implements AudioFadeControl {
    private static final long CROSS_POINT_TOLERANCE_US = 100000;
    private static final long MAX_MS_BETWEEN_MESSAGES = 500;
    private static final float MAX_VOLUME = 1.0f;
    private static final long MIN_MS_BETWEEN_MESSAGES = 200;
    private static final float MIN_VOLUME = 0.0f;
    private static final int NUM_MESSAGES = 20;
    private static final String TAG = "PlayerAudioFadeControl";
    private int crossFadeDuration;
    private int crossFadeState;
    private float crossingTimeUs;
    private final InterfaceC4052G fadeAudioControlScope;
    private float fadeInLevel;
    private MediaPeriodHolder fadeInPeriodHolder;
    private float fadeOutLevel;
    private MediaPeriodHolder fadeOutPeriodHolder;
    private AudioFadeControl.FadePhase fadePhase;
    private boolean isComputeTransitionJobExecuted;
    private long lastMsgTs;
    private final MediaPlayer mediaPlayer;
    private long msBetweenMessages;
    private boolean paused;
    private final MediaPlayerContext playerContext;
    private final Renderer[] renderers;
    private long secondTrackOffsetUs;
    private volatile boolean transitionDataAvailable;
    private HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> transitionsMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean supportsCrossFade = !C4446c.m6770h().m26787m();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;", "", "<init>", "()V", "TAG", "", "MAX_VOLUME", "", "MIN_VOLUME", "NUM_MESSAGES", "", "MAX_MS_BETWEEN_MESSAGES", "", "MIN_MS_BETWEEN_MESSAGES", "CROSS_POINT_TOLERANCE_US", "areSequentialItems", "", "fadeOutMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fadeInMediaItem", "supportsCrossFade", "getSupportsCrossFade", "()Z", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final boolean areSequentialItems(PlayerMediaItem fadeOutMediaItem, PlayerMediaItem fadeInMediaItem) {
            if (fadeOutMediaItem != null && fadeInMediaItem != null) {
                String albumSubscriptionStoreId = fadeOutMediaItem.getAlbumSubscriptionStoreId();
                String albumSubscriptionStoreId2 = fadeInMediaItem.getAlbumSubscriptionStoreId();
                if (albumSubscriptionStoreId == null || albumSubscriptionStoreId.length() == 0 || albumSubscriptionStoreId2 == null || albumSubscriptionStoreId2.length() == 0) {
                    return false;
                }
                boolean zEqualsIgnoreCase = albumSubscriptionStoreId.equalsIgnoreCase(albumSubscriptionStoreId2);
                boolean z10 = fadeOutMediaItem.getAlbumDiscNumber() == fadeInMediaItem.getAlbumDiscNumber();
                boolean z11 = fadeOutMediaItem.getAlbumTrackNumber() + 1 == fadeInMediaItem.getAlbumTrackNumber();
                if (zEqualsIgnoreCase && z10 && z11) {
                    return true;
                }
            }
            return false;
        }

        public final boolean getSupportsCrossFade() {
            return PlayerAudioFadeControl.supportsCrossFade;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioFadeControl.FadeEffectType.values().length];
            try {
                iArr[AudioFadeControl.FadeEffectType.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioFadeControl.FadeEffectType.CUBIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioFadeControl.FadeEffectType.EXPONENTIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioFadeControl.FadeEffectType.LOGARITHMIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AudioFadeControl.FadeEffectType.CONSTANT_POWER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AudioFadeControl.FadeEffectType.SIGMOID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1", m24904f = "PlayerAudioFadeControl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C134861 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaPeriodHolder $fadeInPeriodHolder;
        final /* synthetic */ MediaPeriodHolder $fadeOutPeriodHolder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134861(MediaPeriodHolder mediaPeriodHolder, MediaPeriodHolder mediaPeriodHolder2, Continuation<? super C134861> continuation) {
            super(2, continuation);
            this.$fadeOutPeriodHolder = mediaPeriodHolder;
            this.$fadeInPeriodHolder = mediaPeriodHolder2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerAudioFadeControl.this.new C134861(this.$fadeOutPeriodHolder, this.$fadeInPeriodHolder, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C134861) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Log.m20250d(PlayerAudioFadeControl.TAG, "computeTransitionJob ready? " + PlayerAudioFadeControl.this.setComposerTransition(PlayerAudioFadeControl.this.getPlayerMediaItemFromPeriodHolder(this.$fadeOutPeriodHolder), PlayerAudioFadeControl.this.getPlayerMediaItemFromPeriodHolder(this.$fadeInPeriodHolder)) + " , time elapsed " + (System.currentTimeMillis() - jCurrentTimeMillis));
            PlayerAudioFadeControl.this.isComputeTransitionJobExecuted = true;
            return Unit.f64582a;
        }
    }

    public PlayerAudioFadeControl(MediaPlayer mediaPlayer, MediaPlayerContext playerContext, Renderer[] renderers) {
        C19981l.m26525g(mediaPlayer, "mediaPlayer");
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(renderers, "renderers");
        this.msBetweenMessages = MAX_MS_BETWEEN_MESSAGES;
        this.secondTrackOffsetUs = Long.MAX_VALUE;
        this.fadeOutLevel = MAX_VOLUME;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.fadeAudioControlScope = C4054H.m6142a(new C4108j0(executorServiceNewSingleThreadExecutor));
        this.crossFadeState = 2;
        AudioFadeControl.FadePhase fadePhase = AudioFadeControl.FadePhase.IDLE;
        this.fadePhase = fadePhase;
        this.mediaPlayer = mediaPlayer;
        this.playerContext = playerContext;
        this.renderers = renderers;
        HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> map = new HashMap<>();
        this.transitionsMap = map;
        map.put(AudioFadeControl.FadeType.FADE_IN, new AudioFadeControl.AudioFadeTransition());
        this.transitionsMap.put(AudioFadeControl.FadeType.FADE_OUT, new AudioFadeControl.AudioFadeTransition());
        this.lastMsgTs = Long.MAX_VALUE;
        this.fadePhase = fadePhase;
    }

    public static final boolean areSequentialItems(PlayerMediaItem playerMediaItem, PlayerMediaItem playerMediaItem2) {
        return INSTANCE.areSequentialItems(playerMediaItem, playerMediaItem2);
    }

    private final boolean areTheSameMediaPeriods(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder) {
        return getMediaPeriodUid(fadeOutPeriodHolder) == getMediaPeriodUid(fadeInPeriodHolder);
    }

    private final float calculateFadeInLevel(float fadeInTimeNormalized) {
        float f10;
        double dPow;
        double dPow2;
        double coefficient;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = this.transitionsMap.get(AudioFadeControl.FadeType.FADE_IN);
        if (audioFadeTransition == null) {
            return MIN_VOLUME;
        }
        AudioFadeControl.FadeEffectType effectType = audioFadeTransition.getEffectType();
        switch (effectType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[effectType.ordinal()]) {
            case 1:
                f10 = 1 - fadeInTimeNormalized;
                break;
            case 2:
                dPow = Math.pow(((double) 1) - ((double) fadeInTimeNormalized), 3.0d);
                f10 = (float) dPow;
                break;
            case 3:
                double d10 = 1;
                dPow2 = Math.pow(audioFadeTransition.getCoefficient(), d10 - ((double) fadeInTimeNormalized)) - d10;
                coefficient = audioFadeTransition.getCoefficient() - d10;
                f10 = (float) (dPow2 / coefficient);
                break;
            case 4:
                dPow2 = Math.log(audioFadeTransition.getCoefficient() + ((((double) 1) - audioFadeTransition.getCoefficient()) * ((double) fadeInTimeNormalized)));
                coefficient = Math.log(audioFadeTransition.getCoefficient());
                f10 = (float) (dPow2 / coefficient);
                break;
            case 5:
                dPow = Math.sqrt(((double) 1) - ((double) fadeInTimeNormalized));
                f10 = (float) dPow;
                break;
            case 6:
                dPow2 = 1;
                coefficient = Math.exp((((double) fadeInTimeNormalized) - 0.5d) * audioFadeTransition.getCoefficient()) + dPow2;
                f10 = (float) (dPow2 / coefficient);
                break;
            default:
                f10 = 1.0f;
                break;
        }
        return Math.max(MIN_VOLUME, Math.min(MAX_VOLUME, f10));
    }

    private final boolean canMediaPeriodFade(MediaPeriodHolder periodHolder, AudioFadeControl.AudioFadeTransition transition) {
        return isCorrectMediaType(periodHolder) && isMediaPeriodReady(periodHolder, transition);
    }

    private final InterfaceC4124r0 computeTransitionJob(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder) {
        return C4101g.m6221c(this.fadeAudioControlScope, null, null, new C134861(fadeOutPeriodHolder, fadeInPeriodHolder, null), 3);
    }

    private final float[] convertFloatArrayTofloatArray(Float[] fArray) {
        float[] fArr = new float[fArray.length];
        int length = fArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            fArr[i10] = fArray[i10].floatValue();
        }
        return fArr;
    }

    private final float[] convertIntegerArrayToFloatArray(Integer[] integerArray) {
        float[] fArr = new float[integerArray.length];
        int length = integerArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            fArr[i10] = integerArray[i10].intValue();
        }
        return fArr;
    }

    private final float doFadeIn(MediaPeriodHolder fadeInPeriodHolder, long rendererPositionUs) throws ExoPlaybackException {
        float periodTime;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = this.transitionsMap.get(AudioFadeControl.FadeType.FADE_IN);
        if (fadeInPeriodHolder == null || audioFadeTransition == null || this.fadeOutPeriodHolder == null) {
            return MIN_VOLUME;
        }
        MediaPeriodInfo mediaPeriodInfo = fadeInPeriodHolder.info;
        if (getTransitionDataAvailable()) {
            MediaPeriodHolder mediaPeriodHolder = this.fadeOutPeriodHolder;
            C19981l.m26522d(mediaPeriodHolder);
            long periodTime2 = mediaPeriodHolder.toPeriodTime(rendererPositionUs);
            if (periodTime2 < audioFadeTransition.getStartUs()) {
                Log.m20250d(TAG, "doFadeIn() EARLY fadeInRendererIdx: " + fadeInPeriodHolder.getRendererIdx() + " fadeInVol: 0.0 positionInPeriodTime: " + periodTime2 + " fadeInStartTime: " + audioFadeTransition.getStartUs());
                return MIN_VOLUME;
            }
            if (periodTime2 > audioFadeTransition.getDurationUs() + audioFadeTransition.getStartUs()) {
                this.renderers[fadeInPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MAX_VOLUME));
                Log.m20250d(TAG, "doFadeIn() LATE fadeInRendererIdx: " + fadeInPeriodHolder.getRendererIdx() + " fadeInVol: 1.0 positionInPeriodTime: " + periodTime2 + " fadeInDuration: " + (audioFadeTransition.getDurationUs() + audioFadeTransition.getStartUs()));
                return MAX_VOLUME;
            }
            periodTime = ((audioFadeTransition.getStartUs() - periodTime2) / audioFadeTransition.getDurationUs()) + MAX_VOLUME;
        } else {
            periodTime = (mediaPeriodInfo.startPositionUs - fadeInPeriodHolder.toPeriodTime(rendererPositionUs)) / audioFadeTransition.getDurationUs();
        }
        float fCalculateFadeInLevel = calculateFadeInLevel(periodTime);
        this.renderers[fadeInPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(fCalculateFadeInLevel));
        Log.m20250d(TAG, "doFadeIn() fadeInRendererIdx: " + fadeInPeriodHolder.getRendererIdx() + " fadeInVol: " + fCalculateFadeInLevel);
        return fCalculateFadeInLevel;
    }

    private final float doFadeOut(MediaPeriodHolder fadeOutPeriodHolder, long rendererPositionUs) throws ExoPlaybackException {
        float durationUs;
        long durationUs2;
        double dPow;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = this.transitionsMap.get(AudioFadeControl.FadeType.FADE_OUT);
        if (fadeOutPeriodHolder == null || audioFadeTransition == null) {
            return MIN_VOLUME;
        }
        MediaPeriodInfo mediaPeriodInfo = fadeOutPeriodHolder.info;
        if (getTransitionDataAvailable()) {
            long periodTime = fadeOutPeriodHolder.toPeriodTime(rendererPositionUs);
            if (periodTime < audioFadeTransition.getStartUs()) {
                Log.m20250d(TAG, "doFadeOut() EARLY fadeOutRendererIdx: " + fadeOutPeriodHolder.getRendererIdx() + " fadeOutVol: 1.0 positionInPeriodTime: " + periodTime + " fadeOutStartTime: " + audioFadeTransition.getStartUs());
                return MAX_VOLUME;
            }
            if (periodTime > audioFadeTransition.getDurationUs() + audioFadeTransition.getStartUs()) {
                this.renderers[fadeOutPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MIN_VOLUME));
                Log.m20250d(TAG, "doFadeOut() LATE fadeOutRendererIdx: " + fadeOutPeriodHolder.getRendererIdx() + " fadeOutVol: 0.0 positionInPeriodTime: " + periodTime + " fadeOutDuration: " + (audioFadeTransition.getDurationUs() + audioFadeTransition.getStartUs()));
                return MIN_VOLUME;
            }
            durationUs = audioFadeTransition.getStartUs() - periodTime;
            durationUs2 = audioFadeTransition.getDurationUs();
        } else {
            durationUs = ((mediaPeriodInfo.startPositionUs + mediaPeriodInfo.durationUs) - audioFadeTransition.getDurationUs()) - fadeOutPeriodHolder.toPeriodTime(rendererPositionUs);
            durationUs2 = audioFadeTransition.getDurationUs();
        }
        float fExp = (durationUs / durationUs2) + MAX_VOLUME;
        AudioFadeControl.FadeEffectType effectType = audioFadeTransition.getEffectType();
        switch (effectType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[effectType.ordinal()]) {
            case 1:
                break;
            case 2:
                dPow = Math.pow(fExp, 3.0d);
                fExp = (float) dPow;
                break;
            case 3:
                double d10 = 1;
                dPow = (Math.pow(audioFadeTransition.getCoefficient(), fExp) - d10) / (audioFadeTransition.getCoefficient() - d10);
                fExp = (float) dPow;
                break;
            case 4:
                double d11 = 1;
                dPow = Math.log(((audioFadeTransition.getCoefficient() - d11) * ((double) fExp)) + d11) / Math.log(audioFadeTransition.getCoefficient());
                fExp = (float) dPow;
                break;
            case 5:
                dPow = Math.sqrt(fExp);
                fExp = (float) dPow;
                break;
            case 6:
                double d12 = 1;
                fExp = (float) (d12 / (Math.exp((((double) fExp) - 0.5d) * (audioFadeTransition.getCoefficient() * ((double) (-1)))) + d12));
                break;
            default:
                fExp = 1.0f;
                break;
        }
        float fMax = Math.max(MIN_VOLUME, Math.min(MAX_VOLUME, fExp));
        this.renderers[fadeOutPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(fMax));
        Log.m20250d(TAG, "doFadeOut() fadeOutRendererIdx: " + fadeOutPeriodHolder.getRendererIdx() + " fadeOutVol: " + fMax);
        return fMax;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    private final AudioAnalysis getAudioAnalysis(PlayerMediaItem fadeMediaItem) {
        AudioAnalysis audioAnalysisM27363e;
        if (fadeMediaItem != null) {
            String subscriptionStoreId = fadeMediaItem.getSubscriptionStoreId();
            if (subscriptionStoreId != null) {
                if (C20770d.f67450d == null) {
                    C20770d.f67450d = new C20770d();
                }
                C19981l.m26522d(C20770d.f67450d);
                audioAnalysisM27363e = C20770d.m27363e(subscriptionStoreId);
            } else {
                Log.m20252e(TAG, "fadeMediaItem subscriptionId is null");
            }
            if (audioAnalysisM27363e == null) {
                Log.m20252e(TAG, "fadeMediaItem audioAnalysis is null");
            }
            return audioAnalysisM27363e;
        }
        Log.m20252e(TAG, "fadeMediaItem is null");
        audioAnalysisM27363e = null;
        if (audioAnalysisM27363e == null) {
            Log.m20252e(TAG, "fadeMediaItem audioAnalysis is null");
        }
        return audioAnalysisM27363e;
    }

    private final long getMediaPeriodUid(MediaPeriodHolder periodHolder) {
        try {
            C19981l.m26522d(periodHolder);
            Object obj = periodHolder.info.f53898id.periodUid;
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Long");
            return ((Long) obj).longValue();
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlayerMediaItem getPlayerMediaItemFromPeriodHolder(MediaPeriodHolder periodHolder) {
        int queueItemIndex;
        PlayerQueueItem queueItemAtIndex;
        long mediaPeriodUid = getMediaPeriodUid(periodHolder);
        if (mediaPeriodUid == -1 || (queueItemIndex = this.mediaPlayer.getQueueItemIndex(mediaPeriodUid)) == -1 || (queueItemAtIndex = this.mediaPlayer.getQueueItemAtIndex(queueItemIndex)) == null) {
            return null;
        }
        return queueItemAtIndex.getItem();
    }

    private final boolean isCorrectMediaType(MediaPeriodHolder periodHolder) {
        PlayerMediaItem playerMediaItemFromPeriodHolder = getPlayerMediaItemFromPeriodHolder(periodHolder);
        return playerMediaItemFromPeriodHolder != null && playerMediaItemFromPeriodHolder.getType() == 1;
    }

    private final boolean isMediaPeriodReady(MediaPeriodHolder periodHolder, AudioFadeControl.AudioFadeTransition transition) {
        if (periodHolder == null || !periodHolder.prepared || transition == null) {
            return false;
        }
        return periodHolder.info.durationUs >= transition.getDurationUs() * ((long) 2) || getTransitionDataAvailable();
    }

    private final boolean isSeamlessTransitionEnabled() {
        return this.crossFadeState == 0;
    }

    /* JADX INFO: renamed from: isTransitionDataAvailable, reason: from getter */
    private final boolean getTransitionDataAvailable() {
        return this.transitionDataAvailable;
    }

    private final Feature.FeatureNativePtr prepareFeature(AudioAnalysis audioAnalysis, long duration) {
        Float[] value;
        FeatureParams.FeatureParamsNativePtr featureParamsNativePtrCreateSRef = FeatureParams.createSRef();
        if (audioAnalysis == null) {
            Log.m20252e(TAG, "Audio analysis is null only setting the duration");
        } else {
            Beats beats = audioAnalysis.getBeats();
            if (beats != null) {
                Integer[] beatsInMilliseconds = beats.getBeatsInMilliseconds();
                if (beatsInMilliseconds != null) {
                    featureParamsNativePtrCreateSRef.get().setBeats(new StdValArray.StdValArrayNative(convertIntegerArrayToFloatArray(beatsInMilliseconds), beatsInMilliseconds.length));
                }
                Integer[] barsInMilliseconds = beats.getBarsInMilliseconds();
                if (barsInMilliseconds != null) {
                    if (!(barsInMilliseconds.length == 0)) {
                        featureParamsNativePtrCreateSRef.get().setDownbeats(new StdValArray.StdValArrayNative(convertIntegerArrayToFloatArray(barsInMilliseconds), barsInMilliseconds.length));
                    }
                }
            }
            LoudnessCurve loudnessCurve = audioAnalysis.getLoudnessCurve();
            if (loudnessCurve != null && (value = loudnessCurve.getValue()) != null) {
                featureParamsNativePtrCreateSRef.get().setLoudnessCurve(new StdValArray.StdValArrayNative(convertFloatArrayTofloatArray(value), value.length));
            }
            Fades fades = audioAnalysis.getFades();
            if (fades != null) {
                Fade fadeIn = fades.getFadeIn();
                if ((fadeIn != null ? fadeIn.getStartInMilliseconds() : null) != null && fadeIn.getEndInMilliseconds() != null) {
                    Integer startInMilliseconds = fadeIn.getStartInMilliseconds();
                    C19981l.m26522d(startInMilliseconds);
                    float fIntValue = (float) (((double) startInMilliseconds.intValue()) / 1000.0d);
                    Integer endInMilliseconds = fadeIn.getEndInMilliseconds();
                    C19981l.m26522d(endInMilliseconds);
                    featureParamsNativePtrCreateSRef.get().setFadeIn(TimeRange.createSRef(fIntValue, (float) (((double) endInMilliseconds.intValue()) / 1000.0d)));
                }
                Fade fadeOut = fades.getFadeOut();
                if ((fadeOut != null ? fadeOut.getStartInMilliseconds() : null) != null && fadeOut.getEndInMilliseconds() != null) {
                    Integer startInMilliseconds2 = fadeOut.getStartInMilliseconds();
                    C19981l.m26522d(startInMilliseconds2);
                    float fIntValue2 = (float) (((double) startInMilliseconds2.intValue()) / 1000.0d);
                    Integer endInMilliseconds2 = fadeOut.getEndInMilliseconds();
                    C19981l.m26522d(endInMilliseconds2);
                    featureParamsNativePtrCreateSRef.get().setFadeOut(TimeRange.createSRef(fIntValue2, (float) (((double) endInMilliseconds2.intValue()) / 1000.0d)));
                }
            } else {
                Log.m20252e(TAG, "fades not available");
            }
        }
        featureParamsNativePtrCreateSRef.get().setDuration((float) (duration / 1000.0d));
        Feature.FeatureNativePtr featureNativePtrCreateSRef = Feature.createSRef(featureParamsNativePtrCreateSRef);
        C19981l.m26524f(featureNativePtrCreateSRef, "createSRef(...)");
        return featureNativePtrCreateSRef;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0109  */
    private final void setAutomations(Automation.AutomationNativePtr lead, Automation.AutomationNativePtr follow, long leadDuration, float secondTrackOffset, RenderingSpecs.RenderingSpecsNativePtr renderingSpecs, PlayerMediaItem fadeOutMediaItem, PlayerMediaItem fadeInMediaItem) {
        float fBegin = follow.get().timeRange().get().begin();
        float fEnd = follow.get().timeRange().get().end();
        float fBegin2 = follow.get().valueRange().get().begin();
        float fEnd2 = follow.get().valueRange().get().end();
        float fBegin3 = lead.get().timeRange().get().begin();
        float fEnd3 = lead.get().timeRange().get().end();
        float fBegin4 = lead.get().valueRange().get().begin();
        float fEnd4 = lead.get().valueRange().get().end();
        float f10 = 1000000;
        this.secondTrackOffsetUs = (long) (secondTrackOffset * f10);
        long j10 = (long) (fBegin3 * f10);
        long j11 = (long) (fEnd3 * f10);
        float f11 = fBegin * f10;
        long j12 = (long) f11;
        long j13 = (long) (fEnd * f10);
        HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> map = this.transitionsMap;
        AudioFadeControl.FadeType fadeType = AudioFadeControl.FadeType.FADE_OUT;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = map.get(fadeType);
        long j14 = j11 - j10;
        C19981l.m26522d(audioFadeTransition);
        setFadeAudioEffect(fadeType, new AudioFadeControl.AudioFadeTransition(audioFadeTransition.getEffectType(), j10, j14));
        HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> map2 = this.transitionsMap;
        AudioFadeControl.FadeType fadeType2 = AudioFadeControl.FadeType.FADE_IN;
        AudioFadeControl.AudioFadeTransition audioFadeTransition2 = map2.get(fadeType2);
        long j15 = j13 - j12;
        C19981l.m26522d(audioFadeTransition2);
        setFadeAudioEffect(fadeType2, new AudioFadeControl.AudioFadeTransition(audioFadeTransition2.getEffectType(), j12, j15));
        float f12 = leadDuration;
        float f13 = f12 - (j12 / 1000000.0f);
        float f14 = fBegin3 - f12;
        if (this.crossingTimeUs != MIN_VOLUME && isSeamlessTransitionEnabled()) {
            float f15 = this.crossingTimeUs;
            float f16 = f15 / 1000000.0f;
            if (fBegin > f16 || f16 > fEnd3) {
                try {
                    float fM29859g = C23539j.m29859g(f15, fEnd3 > fBegin ? fBegin : fEnd3, fEnd3 < fBegin ? fBegin : fEnd3);
                    Log.m20252e(TAG, "crossingTimeUs is out of range, re-position to the transition range from " + this.crossingTimeUs + " to " + fM29859g + " , with values leadTimeEnd: " + fEnd3 + " and followTimeBegin: " + fBegin);
                    this.crossingTimeUs = fM29859g * f10;
                } catch (Exception e10) {
                    Log.m20252e(TAG, "crossingTimeUs is out of range exception " + e10);
                    this.crossingTimeUs = f11;
                }
            } else {
                f14 = f14;
                f13 = f13;
            }
        } else {
            f14 = f14;
            f13 = f13;
        }
        float fBegin5 = renderingSpecs.get().recipe().get().transitionRange().get().begin();
        float fEnd5 = renderingSpecs.get().recipe().get().transitionRange().get().end();
        String title = fadeOutMediaItem.getTitle();
        long duration = fadeOutMediaItem.getDuration();
        String title2 = fadeInMediaItem.getTitle();
        long duration2 = fadeInMediaItem.getDuration();
        float f17 = this.crossingTimeUs;
        float f18 = f17 / f10;
        float f19 = (f17 / f10) - f12;
        StringBuilder sb2 = new StringBuilder("renderingSpec \nsecondTrackOffsetUs ");
        sb2.append(secondTrackOffset);
        sb2.append(" \nTransition Range Begin: ");
        sb2.append(fBegin5);
        sb2.append(" end : ");
        sb2.append(fEnd5);
        sb2.append("\nFade In - Follow Automation begin ");
        sb2.append(fBegin);
        sb2.append("  end ");
        sb2.append(fEnd);
        sb2.append("  \nFollow Value Range  begin ");
        sb2.append(fBegin2);
        sb2.append("  end ");
        sb2.append(fEnd2);
        sb2.append("  \nFade Out - Lead Automation begin ");
        sb2.append(fBegin3);
        sb2.append(" end ");
        sb2.append(fEnd3);
        sb2.append(" \nLead Value Range begin ");
        sb2.append(fBegin4);
        sb2.append(" end ");
        sb2.append(fEnd4);
        sb2.append("  \nduration ");
        sb2.append(leadDuration);
        sb2.append(" \nsecBeforeStartTransition ");
        sb2.append(f13);
        sb2.append("\nfadeOutSecsBeforeEndSong secs ");
        sb2.append(f14);
        C6263a.m8587a(sb2, " \nfade out title and  secs ", title, " duration ");
        sb2.append(duration);
        sb2.append(" \nfade in title and  secs ");
        sb2.append(title2);
        C2446B.m3849c(sb2, " duration ", duration2, " \nlead duration ");
        sb2.append(leadDuration);
        C2446B.m3849c(sb2, " \ndurationUsFadeOut ", j14, " durationUsFadeIn ");
        sb2.append(j15);
        C2446B.m3849c(sb2, " fadeOutStartUs ", j10, " fadeInStartUs ");
        sb2.append(j12);
        sb2.append(" \ncrossingTime (ONLY IN Automatic Mode) secs: ");
        sb2.append(f18);
        sb2.append("\ncrossingTime before song finished ");
        sb2.append(f19);
        Log.m20250d(TAG, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setComposerTransition(PlayerMediaItem fadeOutMediaItem, PlayerMediaItem fadeInMediaItem) {
        AudioAnalysis audioAnalysis;
        AudioAnalysis audioAnalysis2;
        PlayerAudioFadeControl playerAudioFadeControl;
        if (this.isComputeTransitionJobExecuted) {
            Log.m20252e(TAG, "Seamless transition composer job has been executed");
        } else {
            if (fadeOutMediaItem == null || fadeInMediaItem == null) {
                Log.m20252e(TAG, "fadeInMediaItems are null we do not have duration we cannot use composer ");
                return false;
            }
            Log.m20250d(TAG, "fadeOutMediaItem.title  " + fadeOutMediaItem.getTitle());
            Log.m20250d(TAG, "fadeInMediaItemTitle.title  " + fadeInMediaItem.getTitle());
            if (isSeamlessTransitionEnabled()) {
                audioAnalysis = getAudioAnalysis(fadeOutMediaItem);
                audioAnalysis2 = getAudioAnalysis(fadeInMediaItem);
                if (audioAnalysis == null || audioAnalysis2 == null) {
                    Log.m20252e(TAG, " fadeAudioAnalysis are null");
                }
            } else {
                Log.m20250d(TAG, "Seamless mode is not enabled");
                audioAnalysis = null;
                audioAnalysis2 = null;
            }
            LevelComposerParams.LevelComposerParamsNativePtr levelComposerParamsNativePtrCreateSRef = LevelComposerParams.createSRef();
            levelComposerParamsNativePtrCreateSRef.get().setFallbackTransitionDuration(this.playerContext.getCrossFadeDuration());
            LevelComposer levelComposer = new LevelComposer(levelComposerParamsNativePtrCreateSRef);
            long duration = fadeOutMediaItem.getDuration();
            long duration2 = fadeInMediaItem.getDuration();
            long duration3 = fadeOutMediaItem.getDuration();
            AudioAnalysis audioAnalysis3 = audioAnalysis2;
            long duration4 = fadeInMediaItem.getDuration();
            StringBuilder sbM3021g = C1787a.m3021g(duration3, " Lead duration ", " follow duration ");
            sbM3021g.append(duration4);
            Log.m20250d(TAG, sbM3021g.toString());
            if (duration <= 0 || duration2 <= 0) {
                Log.m20252e(TAG, "No duration in media items");
                return false;
            }
            Feature.FeatureNativePtr featureNativePtrPrepareFeature = prepareFeature(audioAnalysis, duration);
            RecipeWithScore.RecipeWithScoreNativePtr recipeWithScoreNativePtrCompose = levelComposer.compose(featureNativePtrPrepareFeature, prepareFeature(audioAnalysis3, duration2));
            Recipe.RecipeNativePtr recipeNativePtrRecipe = recipeWithScoreNativePtrCompose.get().recipe();
            float fSecondTrackOffset = CrossfadeRecipe.castoCrossfadeRecipe(recipeNativePtrRecipe).get().secondTrackOffset();
            this.crossingTimeUs = recipeWithScoreNativePtrCompose.get().crossingTime() * 1000000;
            RenderingSpecs.RenderingSpecsNativePtr renderingSpecsNativePtrCreate = RenderingSpecsFactory.create(recipeNativePtrRecipe);
            if ((renderingSpecsNativePtrCreate != null ? renderingSpecsNativePtrCreate.get() : null) != null) {
                AutomationPtrVector.AutomationPtrVectorNative automationPtrVectorNativeAutomations = renderingSpecsNativePtrCreate.get().automations();
                C19981l.m26524f(automationPtrVectorNativeAutomations, "automations(...)");
                if (automationPtrVectorNativeAutomations.size() > 1) {
                    Automation.AutomationNativePtr automationNativePtr = renderingSpecsNativePtrCreate.get().automations().get(0L);
                    Automation.AutomationNativePtr automationNativePtr2 = renderingSpecsNativePtrCreate.get().automations().get(1L);
                    if (Automation.EnumC14434a.values()[automationNativePtr.get().track()] == Automation.EnumC14434a.LEAD) {
                        Log.m20250d(TAG, "First Automation is Lead ");
                        C19981l.m26522d(automationNativePtr2);
                        setAutomations(automationNativePtr, automationNativePtr2, featureNativePtrPrepareFeature.get().duration(), fSecondTrackOffset, renderingSpecsNativePtrCreate, fadeOutMediaItem, fadeInMediaItem);
                        playerAudioFadeControl = this;
                    } else {
                        C19981l.m26522d(automationNativePtr2);
                        playerAudioFadeControl = this;
                        playerAudioFadeControl.setAutomations(automationNativePtr2, automationNativePtr, featureNativePtrPrepareFeature.get().duration(), fSecondTrackOffset, renderingSpecsNativePtrCreate, fadeOutMediaItem, fadeInMediaItem);
                    }
                    playerAudioFadeControl.transitionDataAvailable = true;
                } else {
                    Log.m20252e(TAG, "There are no automations in FadeControl");
                }
            } else {
                Log.m20252e(TAG, "No rendering specs");
            }
        }
        return true;
    }

    private final boolean setCrossFadeInProgress(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder, long rendererPositionUs) {
        if (fadeOutPeriodHolder == null) {
            return false;
        }
        long periodTime = fadeOutPeriodHolder.toPeriodTime(rendererPositionUs) - this.secondTrackOffsetUs;
        if (1 <= periodTime && periodTime < CROSS_POINT_TOLERANCE_US) {
            Log.m20250d(TAG, "maybeStartCrossFading() THIS IS THE CROSS POINT NEXT periodUid: " + (fadeInPeriodHolder != null ? fadeInPeriodHolder.uid : null) + " prepared: " + (fadeInPeriodHolder != null ? Boolean.valueOf(fadeInPeriodHolder.prepared) : null));
            this.lastMsgTs = System.currentTimeMillis();
            this.fadePhase = AudioFadeControl.FadePhase.FADE_OUT;
        }
        return this.fadePhase != AudioFadeControl.FadePhase.IDLE;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean canFadeBetweenPeriods(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder) {
        if (!isCrossFadeEnabled()) {
            return false;
        }
        if (this.mediaPlayer.getRepeatMode() == 1) {
            return false;
        }
        return canMediaPeriodFade(fadeOutPeriodHolder, this.transitionsMap.get(AudioFadeControl.FadeType.FADE_OUT)) && canMediaPeriodFade(fadeInPeriodHolder, this.transitionsMap.get(AudioFadeControl.FadeType.FADE_IN)) && !areTheSameMediaPeriods(fadeOutPeriodHolder, fadeInPeriodHolder) && !INSTANCE.areSequentialItems(getPlayerMediaItemFromPeriodHolder(fadeOutPeriodHolder), getPlayerMediaItemFromPeriodHolder(fadeInPeriodHolder));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0170  */
    /* JADX WARN: Code duplicated, block: B:53:0x0174 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:11:0x0028, B:16:0x003e, B:18:0x0058, B:23:0x0069, B:25:0x0073, B:28:0x0081, B:30:0x00ac, B:32:0x00b8, B:34:0x00c2, B:36:0x00ce, B:38:0x00ef, B:40:0x00fa, B:42:0x0109, B:44:0x010d, B:46:0x0145, B:48:0x014d, B:50:0x0153, B:80:0x025b, B:82:0x027f, B:86:0x028f, B:53:0x0174, B:55:0x017a, B:56:0x0197, B:58:0x019d, B:59:0x01a5, B:62:0x01b2, B:64:0x01bc, B:70:0x0209, B:72:0x0210, B:74:0x0216, B:77:0x0238, B:79:0x023e, B:67:0x01c6, B:69:0x0201), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x017a A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:11:0x0028, B:16:0x003e, B:18:0x0058, B:23:0x0069, B:25:0x0073, B:28:0x0081, B:30:0x00ac, B:32:0x00b8, B:34:0x00c2, B:36:0x00ce, B:38:0x00ef, B:40:0x00fa, B:42:0x0109, B:44:0x010d, B:46:0x0145, B:48:0x014d, B:50:0x0153, B:80:0x025b, B:82:0x027f, B:86:0x028f, B:53:0x0174, B:55:0x017a, B:56:0x0197, B:58:0x019d, B:59:0x01a5, B:62:0x01b2, B:64:0x01bc, B:70:0x0209, B:72:0x0210, B:74:0x0216, B:77:0x0238, B:79:0x023e, B:67:0x01c6, B:69:0x0201), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0234  */
    /* JADX WARN: Code duplicated, block: B:77:0x0238 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:11:0x0028, B:16:0x003e, B:18:0x0058, B:23:0x0069, B:25:0x0073, B:28:0x0081, B:30:0x00ac, B:32:0x00b8, B:34:0x00c2, B:36:0x00ce, B:38:0x00ef, B:40:0x00fa, B:42:0x0109, B:44:0x010d, B:46:0x0145, B:48:0x014d, B:50:0x0153, B:80:0x025b, B:82:0x027f, B:86:0x028f, B:53:0x0174, B:55:0x017a, B:56:0x0197, B:58:0x019d, B:59:0x01a5, B:62:0x01b2, B:64:0x01bc, B:70:0x0209, B:72:0x0210, B:74:0x0216, B:77:0x0238, B:79:0x023e, B:67:0x01c6, B:69:0x0201), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x023e A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:11:0x0028, B:16:0x003e, B:18:0x0058, B:23:0x0069, B:25:0x0073, B:28:0x0081, B:30:0x00ac, B:32:0x00b8, B:34:0x00c2, B:36:0x00ce, B:38:0x00ef, B:40:0x00fa, B:42:0x0109, B:44:0x010d, B:46:0x0145, B:48:0x014d, B:50:0x0153, B:80:0x025b, B:82:0x027f, B:86:0x028f, B:53:0x0174, B:55:0x017a, B:56:0x0197, B:58:0x019d, B:59:0x01a5, B:62:0x01b2, B:64:0x01bc, B:70:0x0209, B:72:0x0210, B:74:0x0216, B:77:0x0238, B:79:0x023e, B:67:0x01c6, B:69:0x0201), top: B:91:0x0028 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x017a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x023e, please report this as an issue */
    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void doCrossFade(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder, long rendererPositionUs) throws ExoPlaybackException {
        AudioFadeControl.FadePhase fadePhase;
        AudioFadeControl.FadePhase fadePhase2;
        AudioFadeControl.FadePhase fadePhase3;
        AudioFadeControl.FadePhase fadePhase4;
        if (fadeInPeriodHolder == null) {
            return;
        }
        if (fadeOutPeriodHolder == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastMsgTs < this.msBetweenMessages) {
                return;
            }
            int rendererIdx = fadeInPeriodHolder.getRendererIdx();
            int rendererIdx2 = fadeOutPeriodHolder.getRendererIdx();
            MediaClock mediaClock = this.renderers[rendererIdx].getMediaClock();
            Long lValueOf = mediaClock != null ? Long.valueOf(mediaClock.getPositionUs()) : null;
            MediaClock mediaClock2 = this.renderers[rendererIdx2].getMediaClock();
            Log.m20250d(TAG, "doCrossFade() renderPositionUs: " + rendererPositionUs + " fadeInPositionUs: " + lValueOf + " fadeOutPositionUs: " + (mediaClock2 != null ? Long.valueOf(mediaClock2.getPositionUs()) : null));
            MediaClock mediaClock3 = this.renderers[rendererIdx2].getMediaClock();
            Long lValueOf2 = mediaClock3 != null ? Long.valueOf(mediaClock3.getPositionUs() - rendererPositionUs) : null;
            MediaClock mediaClock4 = this.renderers[rendererIdx].getMediaClock();
            Log.m20250d(TAG, "doCrossFade() Out-rend: " + lValueOf2 + " In-rend: " + (mediaClock4 != null ? Long.valueOf(mediaClock4.getPositionUs() - rendererPositionUs) : null));
            MediaClock mediaClock5 = this.renderers[rendererIdx2].getMediaClock();
            Long lValueOf3 = mediaClock5 != null ? Long.valueOf(mediaClock5.getPositionUs()) : null;
            C19981l.m26522d(lValueOf3);
            long jLongValue = lValueOf3.longValue();
            this.lastMsgTs = jCurrentTimeMillis;
            if (this.fadePhase != AudioFadeControl.FadePhase.IDLE && !this.paused) {
                this.fadeInLevel = doFadeIn(fadeInPeriodHolder, jLongValue);
                float fDoFadeOut = doFadeOut(fadeOutPeriodHolder, jLongValue);
                this.fadeOutLevel = fDoFadeOut;
                Log.m20250d(TAG, "doCrossFade() fadeOutLevel: " + fDoFadeOut + " fadeInLevel: " + this.fadeInLevel + " crossingTime " + this.crossingTimeUs);
                if (this.crossingTimeUs == MIN_VOLUME) {
                    float f10 = this.fadeInLevel;
                    float f11 = this.fadeOutLevel;
                    if (f10 < f11) {
                        AudioFadeControl.FadePhase fadePhase5 = this.fadePhase;
                        AudioFadeControl.FadePhase fadePhase6 = AudioFadeControl.FadePhase.FADE_OUT;
                        if (fadePhase5 != fadePhase6) {
                            Log.m20250d(TAG, "doCrossFade() FadeOutPeriod is the dominant period fadeInLevel " + f10 + " fadeOutLevel " + f11);
                            this.fadePhase = fadePhase6;
                        } else if (f10 >= f11) {
                            fadePhase3 = this.fadePhase;
                            fadePhase4 = AudioFadeControl.FadePhase.FADE_IN;
                            if (fadePhase3 != fadePhase4) {
                                Log.m20250d(TAG, "doCrossFade() FadeInPeriod is the dominant period fadeInLevel " + f10 + " fadeOutLevel " + f11);
                                this.fadePhase = fadePhase4;
                            }
                        }
                    } else if (f10 >= f11) {
                        fadePhase3 = this.fadePhase;
                        fadePhase4 = AudioFadeControl.FadePhase.FADE_IN;
                        if (fadePhase3 != fadePhase4) {
                            Log.m20250d(TAG, "doCrossFade() FadeInPeriod is the dominant period fadeInLevel " + f10 + " fadeOutLevel " + f11);
                            this.fadePhase = fadePhase4;
                        }
                    }
                } else {
                    PlayerMediaItem playerMediaItemFromPeriodHolder = getPlayerMediaItemFromPeriodHolder(fadeOutPeriodHolder);
                    Long lValueOf4 = playerMediaItemFromPeriodHolder != null ? Long.valueOf(playerMediaItemFromPeriodHolder.getDuration()) : null;
                    float f12 = this.crossingTimeUs / 1000.0f;
                    if (f12 <= MIN_VOLUME || lValueOf4 == null || lValueOf4.longValue() <= 0 || f12 > lValueOf4.longValue()) {
                        Log.m20252e(TAG, "Crossing point is invalid crossingTimeUs: " + f12 + "  fadeOutItemDuration " + lValueOf4 + " ");
                        StringBuilder sb2 = new StringBuilder("Playback invalid crossingTime ");
                        sb2.append(f12);
                        sb2.append(" and duration ");
                        sb2.append(lValueOf4);
                        C18088c.m24075b(sb2.toString());
                        if (lValueOf4 != null) {
                            this.crossingTimeUs = lValueOf4.longValue() * 1000.0f;
                        }
                    }
                    float f13 = jLongValue;
                    float f14 = this.crossingTimeUs;
                    if (f13 < f14) {
                        AudioFadeControl.FadePhase fadePhase7 = this.fadePhase;
                        AudioFadeControl.FadePhase fadePhase8 = AudioFadeControl.FadePhase.FADE_OUT;
                        if (fadePhase7 != fadePhase8) {
                            Log.m20250d(TAG, "doCrossFade() FadeOutPeriod is the dominant period, it has crossingTimeUs: " + f14 + " and fadeOutPositionUs: " + jLongValue);
                            this.fadePhase = fadePhase8;
                        } else if (f13 >= f14) {
                            fadePhase = this.fadePhase;
                            fadePhase2 = AudioFadeControl.FadePhase.FADE_IN;
                            if (fadePhase != fadePhase2) {
                                Log.m20250d(TAG, "doCrossFade() FadeInPeriod is the dominant period, it has crossingTimeUs: " + f14 + " and fadeOutPositionUs: " + jLongValue);
                                this.fadePhase = fadePhase2;
                            }
                        }
                    } else if (f13 >= f14) {
                        fadePhase = this.fadePhase;
                        fadePhase2 = AudioFadeControl.FadePhase.FADE_IN;
                        if (fadePhase != fadePhase2) {
                            Log.m20250d(TAG, "doCrossFade() FadeInPeriod is the dominant period, it has crossingTimeUs: " + f14 + " and fadeOutPositionUs: " + jLongValue);
                            this.fadePhase = fadePhase2;
                        }
                    }
                }
                boolean zIsEnded = this.renderers[fadeOutPeriodHolder.getRendererIdx()].isEnded();
                boolean zHasReadStreamToEnd = this.renderers[fadeOutPeriodHolder.getRendererIdx()].hasReadStreamToEnd();
                if ((this.fadeOutLevel < 0.05d && this.fadeInLevel > 0.95d) || (zHasReadStreamToEnd && zIsEnded)) {
                    Log.m20250d(TAG, "doCrossFade() complete. EOS: " + zHasReadStreamToEnd + ", isEnded: " + zIsEnded);
                    this.fadePhase = AudioFadeControl.FadePhase.COMPLETED;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeDuration() {
        return this.crossFadeDuration;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    /* JADX INFO: renamed from: getCrossFadePhase, reason: from getter */
    public AudioFadeControl.FadePhase getFadePhase() {
        return this.fadePhase;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getCrossFadeState() {
        return this.crossFadeState;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeInRendererIndex() {
        MediaPeriodHolder mediaPeriodHolder = this.fadeInPeriodHolder;
        if (mediaPeriodHolder != null) {
            return mediaPeriodHolder.getRendererIdx();
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public int getFadeOutRendererIndex() {
        MediaPeriodHolder mediaPeriodHolder = this.fadeOutPeriodHolder;
        if (mediaPeriodHolder != null) {
            return mediaPeriodHolder.getRendererIdx();
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public boolean isCrossFadeEnabled() {
        int i10 = this.crossFadeState;
        return (i10 == 0 || i10 == 1) && supportsCrossFade;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean isCrossFadeInProgress() {
        return this.fadePhase != AudioFadeControl.FadePhase.IDLE;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void maybeDoFadeOut(MediaPeriodHolder fadeOutPeriodHolder, long rendererPositionUs) throws ExoPlaybackException {
        if (getTransitionDataAvailable() && this.fadePhase == AudioFadeControl.FadePhase.IDLE && fadeOutPeriodHolder != null) {
            HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> map = this.transitionsMap;
            AudioFadeControl.FadeType fadeType = AudioFadeControl.FadeType.FADE_OUT;
            if (map.get(fadeType) == null) {
                return;
            }
            long periodTime = fadeOutPeriodHolder.toPeriodTime(rendererPositionUs);
            AudioFadeControl.AudioFadeTransition audioFadeTransition = this.transitionsMap.get(fadeType);
            C19981l.m26522d(audioFadeTransition);
            if (periodTime < audioFadeTransition.getStartUs()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastMsgTs < this.msBetweenMessages) {
                return;
            }
            this.lastMsgTs = jCurrentTimeMillis;
            doFadeOut(fadeOutPeriodHolder, rendererPositionUs);
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized boolean maybeStartCrossFading(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder, long rendererPositionUs) {
        try {
            if (!isCrossFadeEnabled()) {
                return false;
            }
            if (fadeInPeriodHolder == null || fadeOutPeriodHolder == null) {
                return false;
            }
            AudioFadeControl.FadePhase fadePhase = this.fadePhase;
            AudioFadeControl.FadePhase fadePhase2 = AudioFadeControl.FadePhase.IDLE;
            if (fadePhase != fadePhase2) {
                return false;
            }
            if (!canFadeBetweenPeriods(fadeOutPeriodHolder, fadeInPeriodHolder)) {
                return false;
            }
            if (this.isComputeTransitionJobExecuted) {
                setCrossFadeInProgress(fadeOutPeriodHolder, fadeInPeriodHolder, rendererPositionUs);
            } else {
                computeTransitionJob(fadeOutPeriodHolder, fadeInPeriodHolder);
            }
            if (this.fadePhase != fadePhase2) {
                this.fadePhase = AudioFadeControl.FadePhase.FADE_OUT;
            }
            return this.fadePhase != fadePhase2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void pauseFadeOut() throws ExoPlaybackException {
        try {
            if (isCrossFadeEnabled() && this.fadePhase != AudioFadeControl.FadePhase.IDLE) {
                MediaPeriodHolder mediaPeriodHolder = this.fadeOutPeriodHolder;
                if (mediaPeriodHolder == null) {
                    return;
                }
                Log.m20250d(TAG, "pauseFadeOut() Pausing rendererIdx: " + (mediaPeriodHolder != null ? Integer.valueOf(mediaPeriodHolder.getRendererIdx()) : null));
                Renderer[] rendererArr = this.renderers;
                MediaPeriodHolder mediaPeriodHolder2 = this.fadeOutPeriodHolder;
                C19981l.m26522d(mediaPeriodHolder2);
                Renderer renderer = rendererArr[mediaPeriodHolder2.getRendererIdx()];
                if (renderer.getState() == 2) {
                    renderer.stop();
                    this.paused = true;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public void prepareForCrossFade(MediaPeriodHolder fadeOutPeriodHolder, MediaPeriodHolder fadeInPeriodHolder) throws ExoPlaybackException {
        Log.m20250d(TAG, "prepareForCrossFade()");
        if (fadeOutPeriodHolder == null || fadeInPeriodHolder == null) {
            return;
        }
        if (!getTransitionDataAvailable()) {
            this.renderers[fadeOutPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MAX_VOLUME));
        }
        this.renderers[fadeInPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MIN_VOLUME));
        this.fadeOutPeriodHolder = fadeOutPeriodHolder;
        this.fadeInPeriodHolder = fadeInPeriodHolder;
        this.fadeOutLevel = MAX_VOLUME;
        this.fadeInLevel = MIN_VOLUME;
        this.paused = false;
        this.fadePhase = AudioFadeControl.FadePhase.FADE_OUT;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void reset() throws ExoPlaybackException {
        try {
            Log.m20250d(TAG, "reset()");
            try {
                MediaPeriodHolder mediaPeriodHolder = this.fadeInPeriodHolder;
                if (mediaPeriodHolder != null) {
                    this.renderers[mediaPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MAX_VOLUME));
                }
                MediaPeriodHolder mediaPeriodHolder2 = this.fadeOutPeriodHolder;
                if (mediaPeriodHolder2 != null) {
                    this.renderers[mediaPeriodHolder2.getRendererIdx()].handleMessage(2, Float.valueOf(MAX_VOLUME));
                }
            } catch (Exception e10) {
                Log.m20250d(TAG, "reset() exception ex: " + e10);
            }
            this.lastMsgTs = Long.MAX_VALUE;
            this.fadeOutPeriodHolder = null;
            this.fadeInPeriodHolder = null;
            this.fadeOutLevel = MAX_VOLUME;
            this.fadeInLevel = MIN_VOLUME;
            this.isComputeTransitionJobExecuted = false;
            this.transitionDataAvailable = false;
            this.transitionsMap.put(AudioFadeControl.FadeType.FADE_IN, new AudioFadeControl.AudioFadeTransition(AudioFadeControl.FadeEffectType.LOGARITHMIC));
            this.transitionsMap.put(AudioFadeControl.FadeType.FADE_OUT, new AudioFadeControl.AudioFadeTransition(AudioFadeControl.FadeEffectType.EXPONENTIAL));
            this.fadePhase = AudioFadeControl.FadePhase.IDLE;
            this.crossingTimeUs = MIN_VOLUME;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void resumeFadeOut() throws ExoPlaybackException {
        try {
            if (isCrossFadeEnabled() && this.fadePhase != AudioFadeControl.FadePhase.IDLE) {
                MediaPeriodHolder mediaPeriodHolder = this.fadeOutPeriodHolder;
                if (mediaPeriodHolder == null) {
                    return;
                }
                Log.m20250d(TAG, "resumeFadeOut() Resuming rendererIdx: " + (mediaPeriodHolder != null ? Integer.valueOf(mediaPeriodHolder.getRendererIdx()) : null));
                Renderer[] rendererArr = this.renderers;
                MediaPeriodHolder mediaPeriodHolder2 = this.fadeOutPeriodHolder;
                C19981l.m26522d(mediaPeriodHolder2);
                Renderer renderer = rendererArr[mediaPeriodHolder2.getRendererIdx()];
                if (renderer.getState() == 1) {
                    renderer.start();
                }
                this.paused = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setCrossFadeDuration(int crossFadeDuration) {
        this.crossFadeDuration = crossFadeDuration;
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setCrossFadeState(int crossFadeState) {
        try {
            int i10 = this.crossFadeState;
            this.crossFadeState = crossFadeState;
            if (crossFadeState == 1) {
                this.secondTrackOffsetUs = Long.MAX_VALUE;
                MediaPeriodHolder mediaPeriodHolder = this.fadeOutPeriodHolder;
                if (mediaPeriodHolder != null) {
                    this.renderers[mediaPeriodHolder.getRendererIdx()].handleMessage(2, Float.valueOf(MAX_VOLUME));
                }
                this.mediaPlayer.setCrossFadeDuration(this.playerContext.getCrossFadeDuration());
            }
            if (i10 == 2 && (crossFadeState == 1 || crossFadeState == 0)) {
                long duration = this.mediaPlayer.getDuration();
                if (this.mediaPlayer.getCurrentPosition() < duration) {
                    MediaPlayer mediaPlayer = this.mediaPlayer;
                    mediaPlayer.seekToPosition(mediaPlayer.getCurrentPosition() + 1);
                } else {
                    this.mediaPlayer.seekToPosition(duration);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.AudioFadeControl
    public synchronized void setFadeAudioEffect(AudioFadeControl.FadeType fadeType, AudioFadeControl.AudioFadeTransition audioFadeTransition) {
        C19981l.m26525g(fadeType, "fadeType");
        C19981l.m26525g(audioFadeTransition, "audioFadeTransition");
        this.transitionsMap.put(fadeType, audioFadeTransition);
        this.msBetweenMessages = Math.max(Math.min((audioFadeTransition.getDurationUs() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) / ((long) 20), MAX_MS_BETWEEN_MESSAGES), MIN_MS_BETWEEN_MESSAGES);
        Log.m20250d(TAG, "setFadeAudioEffect() new duration: " + audioFadeTransition.getDurationUs() + " msBetweenMsg: " + this.msBetweenMessages);
    }

    public PlayerAudioFadeControl(MediaPlayer mediaPlayer, MediaPlayerContext playerContext, Renderer[] renderers, AudioFadeControl.AudioFadeTransition fadeOutTransition, AudioFadeControl.AudioFadeTransition fadeInTransition) {
        C19981l.m26525g(mediaPlayer, "mediaPlayer");
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(renderers, "renderers");
        C19981l.m26525g(fadeOutTransition, "fadeOutTransition");
        C19981l.m26525g(fadeInTransition, "fadeInTransition");
        this.msBetweenMessages = MAX_MS_BETWEEN_MESSAGES;
        this.secondTrackOffsetUs = Long.MAX_VALUE;
        this.fadeOutLevel = MAX_VOLUME;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.fadeAudioControlScope = C4054H.m6142a(new C4108j0(executorServiceNewSingleThreadExecutor));
        this.crossFadeState = 2;
        AudioFadeControl.FadePhase fadePhase = AudioFadeControl.FadePhase.IDLE;
        this.fadePhase = fadePhase;
        this.mediaPlayer = mediaPlayer;
        this.playerContext = playerContext;
        this.renderers = renderers;
        HashMap<AudioFadeControl.FadeType, AudioFadeControl.AudioFadeTransition> map = new HashMap<>();
        this.transitionsMap = map;
        map.put(AudioFadeControl.FadeType.FADE_IN, fadeInTransition);
        this.transitionsMap.put(AudioFadeControl.FadeType.FADE_OUT, fadeOutTransition);
        this.fadePhase = fadePhase;
    }
}
